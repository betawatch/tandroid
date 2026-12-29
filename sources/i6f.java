// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class i6f extends e {
    public jva H;
    public ValueAnimator I;
    public boolean J;
    public c7 K;
    public boolean L;
    public int M;
    public boolean N;
    public final ArrayList O;
    public boolean P;
    public boolean Q;
    public final byte R;
    public String S;
    public String T;
    public String U;
    public boolean V;
    public boolean W;
    public j6d X;
    public byte[] Y;
    public long Z;
    public lc9 a;
    public byte[] a0;
    public TextView b;
    public boolean b0;
    public TextView c;
    public boolean c0;
    public qza d;
    public String d0;
    public TextView e;
    public i73 e0;
    public TextView f;
    public ic9[] f0;
    public a6f g0;
    public TextView h;
    public final Runnable h0;
    public final Runnable i0;
    public xc6 j0;
    public EditTextBoldCursor n;
    public FrameLayout r;
    public tm6 s;
    public m8a w;
    public t1 x;
    public tma y;

    /* JADX WARN: Multi-variable type inference failed */
    public i6f(int i, int i2, j6d j6dVar) {
        super(null);
        this.L = false;
        this.M = -1;
        this.O = new ArrayList();
        this.Y = new byte[0];
        this.h0 = new a6f(this, (byte) 2);
        this.i0 = new a6f(this, (byte) 3);
        this.currentAccount = i;
        this.R = i2;
        this.X = j6dVar;
        this.W = !TextUtils.isEmpty(j6dVar.email_unconfirmed_pattern);
        if (this.X == null) {
            if (i2 == 6 || i2 == 8) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new rnd(), new c6f(this, (byte) 0), 10);
            }
        }
    }

    public static TextView m0(Context context) {
        TextView k = y69.k(context, 1, 16.0f);
        k.setGravity((fj6.a0 ? 5 : 3) | 16);
        k.setPadding(nm.M(21.0f), 0, nm.M(21.0f), 0);
        k.setSingleLine(true);
        k.setEllipsize(TextUtils.TruncateAt.END);
        ane.X(k, yle.k6, null);
        k.setBackground(yle.L0(false));
        return k;
    }

    public final void A0(byte[] bArr) {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        j6d j6dVar = this.X;
        j6dVar.has_password = true;
        if (!j6dVar.has_recovery) {
            j6dVar.has_recovery = !TextUtils.isEmpty(j6dVar.email_unconfirmed_pattern);
        }
        j6d j6dVar2 = this.X;
        if (bArr == null) {
            bArr = this.Y;
        }
        twoStepVerificationActivity.I0(j6dVar2, bArr, this.Z, this.a0);
        twoStepVerificationActivity.b0 = this.M;
        presentFragment(twoStepVerificationActivity, true);
        ex7.f(this.currentAccount).k(ex7.s0, this.X);
        xc6 xc6Var = this.j0;
        if (xc6Var != null) {
            nm.h3(xc6Var);
            this.j0 = null;
        }
    }

    public final void B0(TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, k6d k6dVar) {
        j6d j6dVar;
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new rnd(), new la1(this, z, (byte) 11), 8);
            return;
        }
        E0();
        int i = ex7.r0;
        ArrayList arrayList = this.O;
        if (tL_error != null) {
            if (!"EMAIL_UNCONFIRMED".equals(tL_error.text) && !tL_error.text.startsWith("EMAIL_UNCONFIRMED_")) {
                if ("EMAIL_INVALID".equals(tL_error.text)) {
                    O0(fj6.M0(R.string.AppName, null), fj6.M0(2131746977, null));
                    return;
                }
                if ("EMAIL_NOT_ALLOWED".equals(tL_error.text)) {
                    O0(fj6.M0(R.string.AppName, null), fj6.M0(2131751123, null));
                    return;
                } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                    O0(fj6.M0(R.string.AppName, null), tL_error.text);
                    return;
                } else {
                    int intValue = Utilities.A(tL_error.text).intValue();
                    O0(fj6.M0(R.string.AppName, null), fj6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? fj6.G(intValue, "Seconds", new Object[0]) : fj6.G(intValue / 60, "Minutes", new Object[0])));
                    return;
                }
            }
            ex7.f(this.currentAccount).k(i, new Object[0]);
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((e) arrayList.get(i2)).removeSelfFromStack();
            }
            ex7 f = ex7.f(this.currentAccount);
            nkc nkcVar = k6dVar.new_algo;
            j6d j6dVar2 = this.X;
            mpc mpcVar = j6dVar2.new_secure_algo;
            byte[] bArr2 = j6dVar2.secure_random;
            String str2 = this.U;
            f.k(i, bArr, nkcVar, mpcVar, bArr2, str2, this.T, str2, this.S);
            j6d j6dVar3 = this.X;
            j6dVar3.email_unconfirmed_pattern = this.U;
            i6f i6fVar = new i6f(5, j6dVar3);
            i6fVar.N = this.N;
            i6fVar.L0(bArr != null ? bArr : this.Y, this.Z, this.a0, this.c0);
            i6fVar.b0 = this.b0;
            i6fVar.M = this.M;
            presentFragment(i6fVar, true);
            return;
        }
        if (mob.d(psb.b, tLObject) || (tLObject instanceof c8d)) {
            getMessagesController().A4(0L, "VALIDATE_PASSWORD");
            int i3 = ex7.s0;
            if (z) {
                int size2 = arrayList.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    ((e) arrayList.get(i4)).removeSelfFromStack();
                }
                ex7.f(this.currentAccount).k(ex7.t0, new Object[0]);
                ex7.f(this.currentAccount).k(i3, new Object[0]);
                finishFragment();
                return;
            }
            if (getParentActivity() != null) {
                if (this.X.has_password) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder.j(fj6.M0(2131747363, null), new hv9((Object) this, (Object) bArr, (byte) 24));
                    ze zeVar = alertDialog$Builder.a;
                    if (str == null && (j6dVar = this.X) != null && j6dVar.has_password) {
                        zeVar.X = fj6.M0(2131742124, null);
                    } else {
                        zeVar.X = fj6.M0(2131742115, null);
                    }
                    zeVar.V = fj6.M0(2131742109, null);
                    Dialog showDialog = showDialog(zeVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                }
                int size3 = arrayList.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    ((e) arrayList.get(i5)).removeSelfFromStack();
                }
                j6d j6dVar4 = this.X;
                j6dVar4.has_password = true;
                if (!j6dVar4.has_recovery) {
                    j6dVar4.has_recovery = !TextUtils.isEmpty(j6dVar4.email_unconfirmed_pattern);
                }
                if (this.b0) {
                    ex7.f(this.currentAccount).k(i, new Object[0]);
                }
                i6f i6fVar2 = new i6f(7, this.X);
                i6fVar2.N = this.N;
                i6fVar2.L0(bArr != null ? bArr : this.Y, this.Z, this.a0, this.c0);
                i6fVar2.b0 = this.b0;
                i6fVar2.M = this.M;
                presentFragment(i6fVar2, true);
                ex7.f(this.currentAccount).k(i3, this.X);
            }
        }
    }

    public final void C0(TLMethod tLMethod, boolean z, String str, k6d k6dVar) {
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        if (tLMethod instanceof dqd) {
            dqd dqdVar = (dqd) tLMethod;
            if (dqdVar.password == null) {
                j6d j6dVar = this.X;
                nkc nkcVar = j6dVar.current_algo;
                dqdVar.password = nkcVar instanceof okc ? i0i.d(this.Y, j6dVar.srp_id, j6dVar.srp_B, (okc) nkcVar) : null;
            }
        }
        if (z || str == null) {
            bArr = null;
            bArr2 = null;
        } else {
            byte[] k1 = nm.k1(str);
            nkc nkcVar2 = this.X.new_algo;
            if (nkcVar2 instanceof okc) {
                bArr2 = k1;
                bArr = i0i.c(k1, (okc) nkcVar2);
            } else {
                bArr2 = k1;
                bArr = null;
            }
        }
        ci2 ci2Var = new ci2((Object) this, z, (Object) bArr, (Object) str, (Object) k6dVar, (byte) 6);
        if (z) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, ci2Var, 10);
            return;
        }
        if (str != null && (bArr3 = this.a0) != null && bArr3.length == 32) {
            mpc mpcVar = this.X.new_secure_algo;
            if (mpcVar instanceof npc) {
                npc npcVar = (npc) mpcVar;
                byte[] m = Utilities.m(bArr2, npcVar.salt);
                byte[] bArr4 = new byte[32];
                System.arraycopy(m, 0, bArr4, 0, 32);
                byte[] bArr5 = new byte[16];
                System.arraycopy(m, 32, bArr5, 0, 16);
                byte[] bArr6 = new byte[32];
                System.arraycopy(this.a0, 0, bArr6, 0, 32);
                Utilities.b(bArr6, bArr4, bArr5, 0, 32, 0, 1);
                wpc wpcVar = new wpc();
                k6dVar.new_secure_settings = wpcVar;
                wpcVar.secure_algo = npcVar;
                wpcVar.secure_secret = bArr6;
                wpcVar.secure_secret_id = this.Z;
                k6dVar.flags |= 4;
            }
        }
        nkc nkcVar3 = this.X.new_algo;
        if (!(nkcVar3 instanceof okc)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            ci2Var.run(null, tL_error);
            return;
        }
        if (str != null) {
            byte[] b = i0i.b(bArr2, (okc) nkcVar3);
            k6dVar.new_password_hash = b;
            if (b == null) {
                TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                tL_error2.text = "ALGO_INVALID";
                ci2Var.run(null, tL_error2);
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, ci2Var, 10);
    }

    public final /* synthetic */ void D0(ValueAnimator valueAnimator) {
        this.simpleActionBar.setTitlesAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void E0() {
        jva jvaVar = this.H;
        if (jvaVar != null) {
            jvaVar.b(false);
        }
    }

    public final void F0() {
        jva jvaVar;
        if (getParentActivity() == null || getParentActivity().isFinishing() || (jvaVar = this.H) == null) {
            return;
        }
        jvaVar.b(true);
    }

    public final void G0() {
        for (im2 im2Var : this.s.f) {
            im2Var.setText("");
            im2Var.B(1.0f);
        }
        this.s.f[0].requestFocus();
        nm.F3(8.0f, this.s, new a6f(this, (byte) 6));
    }

    public final void H0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        try {
            this.n.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            this.n.setText("");
        }
        nm.F3(5.0f, this.r, null);
    }

    public final void I0() {
        j6d j6dVar = this.X;
        if (j6dVar.has_recovery) {
            this.U = "";
            M0(false);
            return;
        }
        i6f i6fVar = new i6f(this.currentAccount, 3, j6dVar);
        i6fVar.N = this.N;
        i6fVar.L0(this.Y, this.Z, this.a0, this.c0);
        i6fVar.S = this.S;
        i6fVar.T = this.T;
        ArrayList arrayList = this.O;
        ArrayList arrayList2 = i6fVar.O;
        arrayList2.addAll(arrayList);
        arrayList2.add(this);
        i6fVar.b0 = this.b0;
        i6fVar.M = this.M;
        presentFragment(i6fVar);
    }

    public final void K0() {
        if (getParentActivity() != null) {
            byte b = 0;
            switch (this.R) {
                case 0:
                case 1:
                    if (this.n.length() == 0) {
                        H0(false);
                        break;
                    } else if (this.n.getText().toString().equals(this.S) || this.R != 1) {
                        i6f i6fVar = new i6f(this.currentAccount, this.R == 0 ? (byte) 1 : (byte) 2, this.X);
                        i6fVar.N = this.N;
                        i6fVar.S = this.n.getText().toString();
                        i6fVar.L0(this.Y, this.Z, this.a0, this.c0);
                        i6fVar.d0 = this.d0;
                        i6fVar.O.addAll(this.O);
                        i6fVar.O.add(this);
                        i6fVar.b0 = this.b0;
                        i6fVar.M = this.M;
                        presentFragment(i6fVar);
                        break;
                    } else {
                        nm.F3(5.0f, this.r, null);
                        try {
                            this.r.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        try {
                            Toast.makeText(getParentActivity(), fj6.M0(2131746978, null), 0).show();
                            break;
                        } catch (Exception e) {
                            ug4.g(e, true);
                            return;
                        }
                    }
                case 2:
                    String obj = this.n.getText().toString();
                    this.T = obj;
                    if (!obj.equalsIgnoreCase(this.S)) {
                        I0();
                        break;
                    } else {
                        try {
                            Toast.makeText(getParentActivity(), fj6.M0(2131746980, null), 0).show();
                        } catch (Exception e2) {
                            ug4.g(e2, true);
                        }
                        H0(false);
                        break;
                    }
                case 3:
                    if (!this.c0 && this.h.getVisibility() != 0) {
                        this.h.setVisibility(0);
                        R0();
                    }
                    String obj2 = this.n.getText().toString();
                    this.U = obj2;
                    if (obj2 != null && obj2.length() >= 3) {
                        int lastIndexOf = obj2.lastIndexOf(46);
                        int lastIndexOf2 = obj2.lastIndexOf(64);
                        if (lastIndexOf2 >= 0 && lastIndexOf >= lastIndexOf2) {
                            M0(false);
                            break;
                        }
                    }
                    H0(false);
                    break;
                case 4:
                    String code = this.s.getCode();
                    ird irdVar = new ird();
                    irdVar.code = code;
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(irdVar, new sua(this, code, (byte) 24), 10);
                    break;
                case 5:
                    rmd rmdVar = new rmd();
                    rmdVar.code = this.s.getCode();
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(rmdVar, new c6f(this, r1), 10);
                    F0();
                    break;
                case 6:
                    j6d j6dVar = this.X;
                    if (j6dVar != null) {
                        i6f i6fVar2 = new i6f(this.currentAccount, 0, j6dVar);
                        i6fVar2.N = this.N;
                        i6fVar2.b0 = this.b0;
                        i6fVar2.M = this.M;
                        presentFragment(i6fVar2, true);
                        break;
                    } else {
                        F0();
                        this.Q = true;
                        break;
                    }
                case 7:
                    if (!this.b0) {
                        if (!this.N) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.I0(this.X, this.Y, this.Z, this.a0);
                            twoStepVerificationActivity.b0 = this.M;
                            presentFragment(twoStepVerificationActivity, true);
                            xc6 xc6Var = this.j0;
                            if (xc6Var != null) {
                                nm.h3(xc6Var);
                                this.j0 = null;
                                break;
                            }
                        } else {
                            Bundle m = eu2.m("afterSignup", true);
                            yq6 yq6Var = new yq6();
                            yq6Var.B0(m);
                            presentFragment(yq6Var, true);
                            break;
                        }
                    } else {
                        finishFragment();
                        break;
                    }
                    break;
                case 8:
                    if (this.X != null) {
                        String obj3 = this.n.getText().toString();
                        if (obj3.length() != 0) {
                            byte[] k1 = nm.k1(obj3);
                            F0();
                            Utilities.e.b(new d6f(this, k1, b));
                            break;
                        } else {
                            H0(false);
                            break;
                        }
                    } else {
                        F0();
                        this.Q = true;
                        break;
                    }
                case 9:
                    finishFragment();
                    break;
            }
        }
    }

    public final void L0(byte[] bArr, long j, byte[] bArr2, boolean z) {
        this.Y = bArr;
        this.a0 = bArr2;
        this.Z = j;
        this.c0 = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M0(boolean z) {
        j6d j6dVar;
        dqd dqdVar;
        byte b = 3;
        if (z && this.W && this.X.has_password) {
            F0();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new lmd(), new c6f(this, b));
            return;
        }
        String str = this.S;
        k6d k6dVar = new k6d();
        String str2 = "";
        if (z) {
            t9f.h(this.currentAccount).t();
            this.a0 = null;
            if (this.W) {
                k6dVar.flags = 2;
                k6dVar.email = "";
            } else {
                k6dVar.flags = 3;
                k6dVar.hint = "";
                k6dVar.new_password_hash = new byte[0];
                k6dVar.new_algo = new pkc();
                k6dVar.email = "";
            }
        } else {
            String str3 = this.T;
            if (str3 == null && (j6dVar = this.X) != null) {
                str3 = j6dVar.hint;
                this.T = str3;
            }
            if (str3 == null) {
                this.T = "";
            } else {
                str2 = str3;
            }
            if (str != null) {
                k6dVar.flags |= 1;
                k6dVar.hint = str2;
                k6dVar.new_algo = this.X.new_algo;
            }
            if (this.U.length() > 0) {
                k6dVar.flags |= 2;
                k6dVar.email = this.U.trim();
            }
        }
        if (this.d0 != null) {
            ord ordVar = new ord();
            ordVar.code = this.d0;
            ordVar.new_settings = k6dVar;
            dqdVar = ordVar;
        } else {
            dqd dqdVar2 = new dqd();
            byte[] bArr = this.Y;
            if (bArr == null || bArr.length == 0 || (z && this.W)) {
                dqdVar2.password = new o5c();
            }
            dqdVar2.new_settings = k6dVar;
            dqdVar = dqdVar2;
        }
        dqd dqdVar3 = dqdVar;
        F0();
        Utilities.e.b(new li7((Object) this, (Object) dqdVar3, z, (Object) str, (Object) k6dVar, (byte) 24));
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x002c, code lost:
    
        if (r0.m0 != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N0(boolean z) {
        if (this.R != 0) {
            return;
        }
        a6f a6fVar = this.g0;
        if (a6fVar != null) {
            nm.r(a6fVar);
        }
        ic9 animatedDrawable = this.a.getAnimatedDrawable();
        if (!z) {
            ic9[] ic9VarArr = this.f0;
            if (animatedDrawable != ic9VarArr[0]) {
                if (animatedDrawable != ic9VarArr[1]) {
                    if (this.n.length() == 0) {
                        if (animatedDrawable != null) {
                        }
                    }
                    a6f a6fVar2 = new a6f(this, (byte) 4);
                    this.g0 = a6fVar2;
                    nm.i3(a6fVar2, Utilities.b.nextInt(2000) + 5000);
                }
            }
        }
        int nextInt = Utilities.b.nextInt() % 2;
        lc9 lc9Var = this.a;
        ic9[] ic9VarArr2 = this.f0;
        if (nextInt == 0) {
            lc9Var.setAnimation(ic9VarArr2[0]);
            this.f0[0].P(true, 0.0f);
        } else {
            lc9Var.setAnimation(ic9VarArr2[1]);
            this.f0[1].P(true, 0.0f);
        }
        if (!z) {
            this.a.d();
        }
        a6f a6fVar22 = new a6f(this, (byte) 4);
        this.g0 = a6fVar22;
        nm.i3(a6fVar22, Utilities.b.nextInt(2000) + 5000);
    }

    public final void O0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = str;
        zeVar.X = str2;
        showDialog(zeVar);
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = fj6.M0(2131742259, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.G(this.M, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(fj6.M0(2131743348, null), null);
        alertDialog$Builder.g(fj6.M0(2131750512, null), new b6f(this, (byte) 4));
        ane.X((TextView) alertDialog$Builder.o().d(-2), yle.k7, null);
    }

    public final void Q0() {
        if (this.c == null || this.simpleActionBar == null) {
            return;
        }
        boolean z = this.w.getScrollY() > this.c.getBottom() - nm.M(8.0f);
        if (z != this.J) {
            this.J = z;
            ValueAnimator valueAnimator = this.I;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = 1.0f;
            float f2 = 0.0f;
            if (!z) {
                f2 = 1.0f;
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.I = ofFloat;
            ofFloat.addUpdateListener(new jib(this, (byte) 19));
            this.I.setDuration(150L);
            this.I.start();
        }
    }

    public final void R0() {
        TextView textView;
        if (this.y == null) {
            return;
        }
        this.y.setVisibility(this.e.getVisibility() == 0 || this.h.getVisibility() == 0 || ((textView = this.f) != null && textView.getVisibility() == 0) ? 0 : 8);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        char c;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new sv8(this, (byte) 29));
        final byte b = 1;
        final byte b2 = 0;
        byte b3 = this.R;
        if (b3 == 5) {
            this.simpleActionBar.E().a(0, R.drawable.ic_ab_other).g(1, fj6.M0(2131754943, null));
        }
        final byte b4 = 2;
        if (!o0()) {
            jva D = this.simpleActionBar.D(2, fj6.M0(2131747786, null), null, null);
            this.H = D;
            if (b3 == 5 || b3 == 4) {
                D.c(false, false);
            } else if (b3 != 2) {
                D.a(false, false);
            }
        }
        TextView m0 = m0(context);
        this.h = m0;
        m0.setVisibility(8);
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: z5f
            public final /* synthetic */ i6f b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b2;
                byte b6 = 1;
                i6f i6fVar = this.b;
                switch (b5) {
                    case 0:
                        byte b7 = i6fVar.R;
                        if (b7 != 0) {
                            if (b7 != 3) {
                                if (b7 == 2) {
                                    i6fVar.I0();
                                    break;
                                }
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i6fVar.getParentActivity());
                                String M0 = fj6.M0(2131742126, null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.X = M0;
                                zeVar.V = fj6.M0(2131742127, null);
                                alertDialog$Builder.j(fj6.M0(2131742128, null), new b6f(i6fVar, (byte) 1));
                                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                i6fVar.showDialog(zeVar);
                                TextView textView = (TextView) zeVar.d(-1);
                                if (textView != null) {
                                    ane.X(textView, yle.k7, null);
                                    break;
                                }
                            }
                        } else {
                            i6fVar.F0();
                            ord ordVar = new ord();
                            ordVar.code = i6fVar.d0;
                            i6fVar.getConnectionsManager().sendRequest(ordVar, new c6f(i6fVar, b6));
                            break;
                        }
                        break;
                    case 1:
                        if (i6fVar.R == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.a0 = true;
                            twoStepVerificationActivity.H = i6fVar.X;
                            twoStepVerificationActivity.I = false;
                            twoStepVerificationActivity.b0 = i6fVar.M;
                            i6fVar.presentFragment(twoStepVerificationActivity, true);
                            xc6 xc6Var = i6fVar.j0;
                            if (xc6Var != null) {
                                nm.h3(xc6Var);
                                i6fVar.j0 = null;
                                break;
                            }
                        }
                        break;
                    case 2:
                        i6fVar.K0();
                        break;
                    case 3:
                        byte b8 = i6fVar.R;
                        i6fVar.P = true;
                        TransformationMethod transformationMethod = i6fVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = i6fVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            ane.s(i6fVar.K, yle.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && i6fVar.n.length() > 0 && i6fVar.n.hasFocus()) {
                                i6fVar.f0[3].L(-1);
                                ic9 animatedDrawable = i6fVar.a.getAnimatedDrawable();
                                ic9 ic9Var = i6fVar.f0[3];
                                if (animatedDrawable != ic9Var) {
                                    i6fVar.a.setAnimation(ic9Var);
                                    i6fVar.f0[3].J(18, false, false);
                                }
                                i6fVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            ane.s(i6fVar.K, yle.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && i6fVar.n.length() > 0 && i6fVar.n.hasFocus()) {
                                i6fVar.f0[3].L(18);
                                ic9 animatedDrawable2 = i6fVar.a.getAnimatedDrawable();
                                ic9 ic9Var2 = i6fVar.f0[3];
                                if (animatedDrawable2 != ic9Var2) {
                                    i6fVar.a.setAnimation(ic9Var2);
                                }
                                i6fVar.f0[3].P(false, 0.0f);
                                i6fVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = i6fVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        i6fVar.P = false;
                        break;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(i6fVar.getParentActivity());
                        alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                        alertDialog$Builder2.j(fj6.M0(2131745646, null), new b6f(i6fVar, (byte) 0));
                        String M02 = fj6.M0(2131745621, null);
                        ze zeVar2 = alertDialog$Builder2.a;
                        zeVar2.V = M02;
                        zeVar2.X = fj6.M0(2131745602, null);
                        i6fVar.showDialog(zeVar2);
                        break;
                    default:
                        i6fVar.p0();
                        break;
                }
            }
        });
        lc9 lc9Var = new lc9(context);
        this.a = lc9Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        lc9Var.setScaleType(scaleType);
        this.a.setTag(-33024);
        if (b3 == 2 && nm.Q1()) {
            this.a.setVisibility(8);
        } else if (!o0()) {
            lc9 lc9Var2 = this.a;
            Point point = nm.q;
            lc9Var2.setVisibility(point.x > point.y ? 8 : 0);
        }
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTag(-33024);
        TextView textView2 = this.c;
        int i = yle.A6;
        ane.X(textView2, i, null);
        this.c.setGravity(1);
        this.c.setPadding(nm.M(20.0f), 0, nm.M(20.0f), 0);
        qza qzaVar = new qza(context);
        this.d = qzaVar;
        qzaVar.setTag(-33024);
        ane.X(this.d, yle.x6, null);
        this.d.setGravity(1);
        this.d.setLineSpacing(nm.M(2.0f), 1.0f);
        this.d.setTextSize(1, 15.0f);
        this.d.setVisibility(8);
        this.d.setPadding(nm.M(20.0f), 0, nm.M(20.0f), 0);
        TextView m02 = m0(context);
        this.e = m02;
        m02.setVisibility(8);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: z5f
            public final /* synthetic */ i6f b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b;
                byte b6 = 1;
                i6f i6fVar = this.b;
                switch (b5) {
                    case 0:
                        byte b7 = i6fVar.R;
                        if (b7 != 0) {
                            if (b7 != 3) {
                                if (b7 == 2) {
                                    i6fVar.I0();
                                    break;
                                }
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i6fVar.getParentActivity());
                                String M0 = fj6.M0(2131742126, null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.X = M0;
                                zeVar.V = fj6.M0(2131742127, null);
                                alertDialog$Builder.j(fj6.M0(2131742128, null), new b6f(i6fVar, (byte) 1));
                                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                i6fVar.showDialog(zeVar);
                                TextView textView3 = (TextView) zeVar.d(-1);
                                if (textView3 != null) {
                                    ane.X(textView3, yle.k7, null);
                                    break;
                                }
                            }
                        } else {
                            i6fVar.F0();
                            ord ordVar = new ord();
                            ordVar.code = i6fVar.d0;
                            i6fVar.getConnectionsManager().sendRequest(ordVar, new c6f(i6fVar, b6));
                            break;
                        }
                        break;
                    case 1:
                        if (i6fVar.R == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.a0 = true;
                            twoStepVerificationActivity.H = i6fVar.X;
                            twoStepVerificationActivity.I = false;
                            twoStepVerificationActivity.b0 = i6fVar.M;
                            i6fVar.presentFragment(twoStepVerificationActivity, true);
                            xc6 xc6Var = i6fVar.j0;
                            if (xc6Var != null) {
                                nm.h3(xc6Var);
                                i6fVar.j0 = null;
                                break;
                            }
                        }
                        break;
                    case 2:
                        i6fVar.K0();
                        break;
                    case 3:
                        byte b8 = i6fVar.R;
                        i6fVar.P = true;
                        TransformationMethod transformationMethod = i6fVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = i6fVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            ane.s(i6fVar.K, yle.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && i6fVar.n.length() > 0 && i6fVar.n.hasFocus()) {
                                i6fVar.f0[3].L(-1);
                                ic9 animatedDrawable = i6fVar.a.getAnimatedDrawable();
                                ic9 ic9Var = i6fVar.f0[3];
                                if (animatedDrawable != ic9Var) {
                                    i6fVar.a.setAnimation(ic9Var);
                                    i6fVar.f0[3].J(18, false, false);
                                }
                                i6fVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            ane.s(i6fVar.K, yle.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && i6fVar.n.length() > 0 && i6fVar.n.hasFocus()) {
                                i6fVar.f0[3].L(18);
                                ic9 animatedDrawable2 = i6fVar.a.getAnimatedDrawable();
                                ic9 ic9Var2 = i6fVar.f0[3];
                                if (animatedDrawable2 != ic9Var2) {
                                    i6fVar.a.setAnimation(ic9Var2);
                                }
                                i6fVar.f0[3].P(false, 0.0f);
                                i6fVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = i6fVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        i6fVar.P = false;
                        break;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(i6fVar.getParentActivity());
                        alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                        alertDialog$Builder2.j(fj6.M0(2131745646, null), new b6f(i6fVar, (byte) 0));
                        String M02 = fj6.M0(2131745621, null);
                        ze zeVar2 = alertDialog$Builder2.a;
                        zeVar2.V = M02;
                        zeVar2.X = fj6.M0(2131745602, null);
                        i6fVar.showDialog(zeVar2);
                        break;
                    default:
                        i6fVar.p0();
                        break;
                }
            }
        });
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
        this.b.setGravity(17);
        ane.X(this.b, yle.Bi, null);
        this.b.setTextSize(1, 15.0f);
        this.b.setTypeface(nm.o());
        this.b.setBackground(qle.f(yle.xi, 25.0f));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: z5f
            public final /* synthetic */ i6f b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b4;
                byte b6 = 1;
                i6f i6fVar = this.b;
                switch (b5) {
                    case 0:
                        byte b7 = i6fVar.R;
                        if (b7 != 0) {
                            if (b7 != 3) {
                                if (b7 == 2) {
                                    i6fVar.I0();
                                    break;
                                }
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i6fVar.getParentActivity());
                                String M0 = fj6.M0(2131742126, null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.X = M0;
                                zeVar.V = fj6.M0(2131742127, null);
                                alertDialog$Builder.j(fj6.M0(2131742128, null), new b6f(i6fVar, (byte) 1));
                                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                i6fVar.showDialog(zeVar);
                                TextView textView32 = (TextView) zeVar.d(-1);
                                if (textView32 != null) {
                                    ane.X(textView32, yle.k7, null);
                                    break;
                                }
                            }
                        } else {
                            i6fVar.F0();
                            ord ordVar = new ord();
                            ordVar.code = i6fVar.d0;
                            i6fVar.getConnectionsManager().sendRequest(ordVar, new c6f(i6fVar, b6));
                            break;
                        }
                        break;
                    case 1:
                        if (i6fVar.R == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.a0 = true;
                            twoStepVerificationActivity.H = i6fVar.X;
                            twoStepVerificationActivity.I = false;
                            twoStepVerificationActivity.b0 = i6fVar.M;
                            i6fVar.presentFragment(twoStepVerificationActivity, true);
                            xc6 xc6Var = i6fVar.j0;
                            if (xc6Var != null) {
                                nm.h3(xc6Var);
                                i6fVar.j0 = null;
                                break;
                            }
                        }
                        break;
                    case 2:
                        i6fVar.K0();
                        break;
                    case 3:
                        byte b8 = i6fVar.R;
                        i6fVar.P = true;
                        TransformationMethod transformationMethod = i6fVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = i6fVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            ane.s(i6fVar.K, yle.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && i6fVar.n.length() > 0 && i6fVar.n.hasFocus()) {
                                i6fVar.f0[3].L(-1);
                                ic9 animatedDrawable = i6fVar.a.getAnimatedDrawable();
                                ic9 ic9Var = i6fVar.f0[3];
                                if (animatedDrawable != ic9Var) {
                                    i6fVar.a.setAnimation(ic9Var);
                                    i6fVar.f0[3].J(18, false, false);
                                }
                                i6fVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            ane.s(i6fVar.K, yle.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && i6fVar.n.length() > 0 && i6fVar.n.hasFocus()) {
                                i6fVar.f0[3].L(18);
                                ic9 animatedDrawable2 = i6fVar.a.getAnimatedDrawable();
                                ic9 ic9Var2 = i6fVar.f0[3];
                                if (animatedDrawable2 != ic9Var2) {
                                    i6fVar.a.setAnimation(ic9Var2);
                                }
                                i6fVar.f0[3].P(false, 0.0f);
                                i6fVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = i6fVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        i6fVar.P = false;
                        break;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(i6fVar.getParentActivity());
                        alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                        alertDialog$Builder2.j(fj6.M0(2131745646, null), new b6f(i6fVar, (byte) 0));
                        String M02 = fj6.M0(2131745621, null);
                        ze zeVar2 = alertDialog$Builder2.a;
                        zeVar2.V = M02;
                        zeVar2.X = fj6.M0(2131745602, null);
                        i6fVar.showDialog(zeVar2);
                        break;
                    default:
                        i6fVar.p0();
                        break;
                }
            }
        });
        byte b5 = 7;
        if (b3 == 6 || b3 == 7 || b3 == 9) {
            c = 2;
            this.c.setTypeface(nm.o());
            this.c.setTextSize(1, 24.0f);
        } else {
            c = 2;
            this.c.setTypeface(nm.o());
            this.c.setTextSize(1, 20.0f);
        }
        t1 t1Var = new t1(context, (byte) 12);
        this.x = t1Var;
        t1Var.setOrientation(1);
        m8a m8aVar = new m8a(context, this.x, this.resourceProvider, false);
        this.w = m8aVar;
        m8aVar.setFillViewport(true);
        this.w.setDrawBackground(true);
        this.w.setVerticalScrollBarEnabled(false);
        this.w.setOverScrollMode(0);
        this.w.addView(this.x, new FrameLayout.LayoutParams(-1, -2));
        byte b6 = 10;
        if (o0()) {
            this.x.setGravity(17);
            this.x.addView(this.a, euh.r(-2, -2, 1));
            this.x.addView(this.c, euh.t(-1, -2, 1, 0, 16, 0, 0));
            this.x.addView(this.d, euh.t(-1, -2, 1, 0, 12, 0, 0));
            this.x.addView(new Space(context), euh.o(-1, 82));
            c3b c3bVar = new c3b(b6, context, this);
            c3bVar.addView(this.w, euh.c(-1.0f, -1));
            c3bVar.addView(this.b, euh.d(-1, 50.0f, 80, 16.0f, 0.0f, 16.0f, 16.0f));
            this.fragmentView = c3bVar;
        } else {
            qa1 qa1Var = new qa1(b6, context, this);
            qa1Var.addView(this.w);
            this.w.P.add(new a6f(this, b5));
            this.x.addView(this.a, euh.t(-2, -2, 49, 0, 8, 0, 0));
            this.x.addView(this.c, euh.t(-1, -2, 49, 0, 12, 0, 0));
            this.x.addView(this.d, euh.t(-1, -2, 49, 0, 8, 0, 0));
            byte b7 = 20;
            this.x.addView(new Space(context), euh.o(-1, 20));
            this.r = new FrameLayout(context);
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.n = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 17.0f);
            this.n.setPadding(0, 0, 0, 0);
            ane.v(this.n, yle.f6, null);
            ane.X(this.n, i, null);
            ane.D(this.n, yle.B6, null);
            this.n.setBackground(null);
            this.n.setMaxLines(1);
            this.n.setLines(1);
            this.n.setGravity(19);
            this.n.setCursorSize(nm.M(20.0f));
            this.n.setSingleLine(true);
            this.n.setCursorWidth(1.5f);
            this.n.setOnEditorActionListener(new g6f(this, b2));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.addView(this.n, euh.q(0, -2, 1.0f, 16, 21, 15, 0, 15));
            c7 c7Var = new c7((byte) 5, context, this);
            this.K = c7Var;
            c7Var.setImageResource(R.drawable.msg_message);
            this.K.setScaleType(scaleType);
            this.K.setContentDescription(fj6.M0(2131743347, null));
            c7 c7Var2 = this.K;
            int i2 = yle.c6;
            ane.R(c7Var2, yle.d0(yle.v0(null, i2, false), 1, -1), null, ane.M(i2), null);
            ane.s(this.K, yle.Ie, null, PorterDuff.Mode.MULTIPLY);
            nm.Y3(this.K, false, 0.1f, true, false);
            final byte b8 = 3;
            this.K.setOnClickListener(new View.OnClickListener(this) { // from class: z5f
                public final /* synthetic */ i6f b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b8;
                    byte b62 = 1;
                    i6f i6fVar = this.b;
                    switch (b52) {
                        case 0:
                            byte b72 = i6fVar.R;
                            if (b72 != 0) {
                                if (b72 != 3) {
                                    if (b72 == 2) {
                                        i6fVar.I0();
                                        break;
                                    }
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i6fVar.getParentActivity());
                                    String M0 = fj6.M0(2131742126, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.X = M0;
                                    zeVar.V = fj6.M0(2131742127, null);
                                    alertDialog$Builder.j(fj6.M0(2131742128, null), new b6f(i6fVar, (byte) 1));
                                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                    i6fVar.showDialog(zeVar);
                                    TextView textView32 = (TextView) zeVar.d(-1);
                                    if (textView32 != null) {
                                        ane.X(textView32, yle.k7, null);
                                        break;
                                    }
                                }
                            } else {
                                i6fVar.F0();
                                ord ordVar = new ord();
                                ordVar.code = i6fVar.d0;
                                i6fVar.getConnectionsManager().sendRequest(ordVar, new c6f(i6fVar, b62));
                                break;
                            }
                            break;
                        case 1:
                            if (i6fVar.R == 8) {
                                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                twoStepVerificationActivity.a0 = true;
                                twoStepVerificationActivity.H = i6fVar.X;
                                twoStepVerificationActivity.I = false;
                                twoStepVerificationActivity.b0 = i6fVar.M;
                                i6fVar.presentFragment(twoStepVerificationActivity, true);
                                xc6 xc6Var = i6fVar.j0;
                                if (xc6Var != null) {
                                    nm.h3(xc6Var);
                                    i6fVar.j0 = null;
                                    break;
                                }
                            }
                            break;
                        case 2:
                            i6fVar.K0();
                            break;
                        case 3:
                            byte b82 = i6fVar.R;
                            i6fVar.P = true;
                            TransformationMethod transformationMethod = i6fVar.n.getTransformationMethod();
                            EditTextBoldCursor editTextBoldCursor2 = i6fVar.n;
                            if (transformationMethod == null) {
                                editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                ane.s(i6fVar.K, yle.Ie, null, PorterDuff.Mode.MULTIPLY);
                                if (b82 == 0 && i6fVar.n.length() > 0 && i6fVar.n.hasFocus()) {
                                    i6fVar.f0[3].L(-1);
                                    ic9 animatedDrawable = i6fVar.a.getAnimatedDrawable();
                                    ic9 ic9Var = i6fVar.f0[3];
                                    if (animatedDrawable != ic9Var) {
                                        i6fVar.a.setAnimation(ic9Var);
                                        i6fVar.f0[3].J(18, false, false);
                                    }
                                    i6fVar.a.d();
                                }
                            } else {
                                editTextBoldCursor2.setTransformationMethod(null);
                                ane.s(i6fVar.K, yle.Je, null, PorterDuff.Mode.MULTIPLY);
                                if (b82 == 0 && i6fVar.n.length() > 0 && i6fVar.n.hasFocus()) {
                                    i6fVar.f0[3].L(18);
                                    ic9 animatedDrawable2 = i6fVar.a.getAnimatedDrawable();
                                    ic9 ic9Var2 = i6fVar.f0[3];
                                    if (animatedDrawable2 != ic9Var2) {
                                        i6fVar.a.setAnimation(ic9Var2);
                                    }
                                    i6fVar.f0[3].P(false, 0.0f);
                                    i6fVar.a.d();
                                }
                            }
                            EditTextBoldCursor editTextBoldCursor22 = i6fVar.n;
                            editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                            i6fVar.P = false;
                            break;
                        case 4:
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(i6fVar.getParentActivity());
                            alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                            alertDialog$Builder2.j(fj6.M0(2131745646, null), new b6f(i6fVar, (byte) 0));
                            String M02 = fj6.M0(2131745621, null);
                            ze zeVar2 = alertDialog$Builder2.a;
                            zeVar2.V = M02;
                            zeVar2.X = fj6.M0(2131745602, null);
                            i6fVar.showDialog(zeVar2);
                            break;
                        default:
                            i6fVar.p0();
                            break;
                    }
                }
            });
            linearLayout.addView(this.K, euh.t(36, 36, 16, 6, 0, 12, 0));
            this.n.addTextChangedListener(new h6f(this, b2));
            this.r.addView(linearLayout, euh.e(-1, -2, 16));
            this.x.addView(this.r, euh.o(-1, -2));
            i73 i73Var = new i73(context);
            this.e0 = i73Var;
            i73Var.setVisibility(8);
            qa1Var.addView(this.e0);
            tm6 tm6Var = new tm6((byte) 3, context, this);
            this.s = tm6Var;
            tm6Var.setTag(-33024);
            this.s.b(6, 1);
            for (im2 im2Var : this.s.f) {
                im2Var.setShowSoftInputOnFocusCompat(!n0());
                im2Var.addTextChangedListener(new za2(this));
                im2Var.setOnFocusChangeListener(new lu0(this, b7));
            }
            this.s.setVisibility(8);
            this.x.addView(this.s, euh.t(-2, -2, 1, 0, 4, 0, 8));
            tma tmaVar = new tma(context, (y69) null);
            this.y = tmaVar;
            this.x.addView(tmaVar, euh.o(-1, -2));
            this.x.addView(this.e, euh.o(-1, 50));
            if (b3 == 4) {
                TextView m03 = m0(context);
                this.f = m03;
                m03.setText(fj6.M0(2131745604, null));
                this.x.addView(this.f, euh.o(-1, 50));
                final byte b9 = 4;
                this.f.setOnClickListener(new View.OnClickListener(this) { // from class: z5f
                    public final /* synthetic */ i6f b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b9;
                        byte b62 = 1;
                        i6f i6fVar = this.b;
                        switch (b52) {
                            case 0:
                                byte b72 = i6fVar.R;
                                if (b72 != 0) {
                                    if (b72 != 3) {
                                        if (b72 == 2) {
                                            i6fVar.I0();
                                            break;
                                        }
                                    } else {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i6fVar.getParentActivity());
                                        String M0 = fj6.M0(2131742126, null);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.X = M0;
                                        zeVar.V = fj6.M0(2131742127, null);
                                        alertDialog$Builder.j(fj6.M0(2131742128, null), new b6f(i6fVar, (byte) 1));
                                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                        i6fVar.showDialog(zeVar);
                                        TextView textView32 = (TextView) zeVar.d(-1);
                                        if (textView32 != null) {
                                            ane.X(textView32, yle.k7, null);
                                            break;
                                        }
                                    }
                                } else {
                                    i6fVar.F0();
                                    ord ordVar = new ord();
                                    ordVar.code = i6fVar.d0;
                                    i6fVar.getConnectionsManager().sendRequest(ordVar, new c6f(i6fVar, b62));
                                    break;
                                }
                                break;
                            case 1:
                                if (i6fVar.R == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.a0 = true;
                                    twoStepVerificationActivity.H = i6fVar.X;
                                    twoStepVerificationActivity.I = false;
                                    twoStepVerificationActivity.b0 = i6fVar.M;
                                    i6fVar.presentFragment(twoStepVerificationActivity, true);
                                    xc6 xc6Var = i6fVar.j0;
                                    if (xc6Var != null) {
                                        nm.h3(xc6Var);
                                        i6fVar.j0 = null;
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                i6fVar.K0();
                                break;
                            case 3:
                                byte b82 = i6fVar.R;
                                i6fVar.P = true;
                                TransformationMethod transformationMethod = i6fVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor2 = i6fVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    ane.s(i6fVar.K, yle.Ie, null, PorterDuff.Mode.MULTIPLY);
                                    if (b82 == 0 && i6fVar.n.length() > 0 && i6fVar.n.hasFocus()) {
                                        i6fVar.f0[3].L(-1);
                                        ic9 animatedDrawable = i6fVar.a.getAnimatedDrawable();
                                        ic9 ic9Var = i6fVar.f0[3];
                                        if (animatedDrawable != ic9Var) {
                                            i6fVar.a.setAnimation(ic9Var);
                                            i6fVar.f0[3].J(18, false, false);
                                        }
                                        i6fVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor2.setTransformationMethod(null);
                                    ane.s(i6fVar.K, yle.Je, null, PorterDuff.Mode.MULTIPLY);
                                    if (b82 == 0 && i6fVar.n.length() > 0 && i6fVar.n.hasFocus()) {
                                        i6fVar.f0[3].L(18);
                                        ic9 animatedDrawable2 = i6fVar.a.getAnimatedDrawable();
                                        ic9 ic9Var2 = i6fVar.f0[3];
                                        if (animatedDrawable2 != ic9Var2) {
                                            i6fVar.a.setAnimation(ic9Var2);
                                        }
                                        i6fVar.f0[3].P(false, 0.0f);
                                        i6fVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor22 = i6fVar.n;
                                editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                                i6fVar.P = false;
                                break;
                            case 4:
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(i6fVar.getParentActivity());
                                alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                                alertDialog$Builder2.j(fj6.M0(2131745646, null), new b6f(i6fVar, (byte) 0));
                                String M02 = fj6.M0(2131745621, null);
                                ze zeVar2 = alertDialog$Builder2.a;
                                zeVar2.V = M02;
                                zeVar2.X = fj6.M0(2131745602, null);
                                i6fVar.showDialog(zeVar2);
                                break;
                            default:
                                i6fVar.p0();
                                break;
                        }
                    }
                });
            }
            this.x.addView(this.h, euh.o(-1, 50));
            this.fragmentView = qa1Var;
        }
        ane.h(yle.U6, null, this.fragmentView);
        switch (b3) {
            case 0:
            case 1:
                if (this.X.has_password) {
                    this.simpleActionBar.setTitle(fj6.M0(2131746742, null));
                    this.c.setText(fj6.M0(2131746742, null));
                } else {
                    String M0 = fj6.M0(b3 == 0 ? 2131751628 : 2131745944, null);
                    this.simpleActionBar.setTitle(M0);
                    this.c.setText(M0);
                }
                if (!TextUtils.isEmpty(this.d0)) {
                    this.h.setVisibility(0);
                    this.h.setText(fj6.M0(2131742128, null));
                }
                this.n.setHint(fj6.M0(b3 == 0 ? 2131751039 : 2131745944, null));
                this.n.setContentDescription(fj6.M0(b3 == 0 ? 2131751039 : 2131745944, null));
                this.n.setImeOptions(268435461);
                this.n.setInputType(ex7.M1);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                this.L = b3 == 0;
                nm.Y3(this.K, false, 0.1f, true, false);
                ic9[] ic9VarArr = new ic9[7];
                this.f0 = ic9VarArr;
                ic9VarArr[0] = new ic9(R.raw.tsv_setup_monkey_idle1, nm.M(120.0f), nm.M(120.0f), true, null);
                this.f0[1] = new ic9(R.raw.tsv_setup_monkey_idle2, nm.M(120.0f), nm.M(120.0f), true, null);
                this.f0[c] = new ic9(R.raw.tsv_monkey_close, nm.M(120.0f), nm.M(120.0f), true, null);
                this.f0[3] = new ic9(R.raw.tsv_setup_monkey_peek, nm.M(120.0f), nm.M(120.0f), true, null);
                this.f0[4] = new ic9(R.raw.tsv_setup_monkey_close_and_peek_to_idle, nm.M(120.0f), nm.M(120.0f), true, null);
                this.f0[5] = new ic9(R.raw.tsv_setup_monkey_close_and_peek, nm.M(120.0f), nm.M(120.0f), true, null);
                this.f0[6] = new ic9(R.raw.tsv_setup_monkey_tracking, nm.M(120.0f), nm.M(120.0f), true, null);
                ic9 ic9Var = this.f0[6];
                ic9Var.h = true;
                ic9Var.L(19);
                this.f0[c].O(97, this.i0);
                N0(true);
                if (b3 == 1) {
                    a6f a6fVar = this.g0;
                    if (a6fVar != null) {
                        nm.r(a6fVar);
                    }
                    this.a.setAnimation(this.f0[6]);
                    this.a.d();
                    break;
                } else {
                    EditTextBoldCursor editTextBoldCursor2 = this.n;
                    ArrayList arrayList = editTextBoldCursor2.j1;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        TextWatcher textWatcher = (TextWatcher) obj;
                        textWatcher.beforeTextChanged("", 0, editTextBoldCursor2.length(), editTextBoldCursor2.length());
                        textWatcher.onTextChanged(editTextBoldCursor2.getText(), 0, editTextBoldCursor2.length(), editTextBoldCursor2.length());
                        textWatcher.afterTextChanged(editTextBoldCursor2.getText());
                    }
                    N0(true);
                    break;
                }
            case 2:
                this.simpleActionBar.setTitle(fj6.M0(2131746976, null));
                this.h.setVisibility(0);
                this.h.setText(fj6.M0(2131742128, null));
                this.c.setText(fj6.M0(2131746976, null));
                this.d.setText(fj6.M0(2131746975, null));
                this.d.setVisibility(0);
                this.n.setHint(fj6.M0(2131746974, null));
                this.n.setContentDescription(fj6.M0(2131746974, null));
                this.n.setImeOptions(268435461);
                this.a.f(R.raw.tsv_setup_hint, ex7.E1, ex7.E1, null);
                this.a.d();
                break;
            case 3:
                this.simpleActionBar.setTitle(fj6.M0(2131745875, null));
                if (!this.c0) {
                    this.h.setText(fj6.M0(2131742128, null));
                }
                this.c.setText(fj6.M0(2131745875, null));
                this.d.setText(fj6.M0(2131745876, null));
                this.d.setVisibility(0);
                this.n.setHint(fj6.M0(2131746908, null));
                this.n.setContentDescription(fj6.M0(2131746908, null));
                this.n.setImeOptions(268435461);
                this.n.setInputType(33);
                this.a.f(R.raw.tsv_setup_email_sent, ex7.E1, ex7.E1, null);
                this.a.d();
                break;
            case 4:
                this.simpleActionBar.setTitle(fj6.M0(2131746969, null));
                this.c.setText(fj6.M0(2131746969, null));
                this.e0.setVisibility(0);
                this.r.setVisibility(8);
                String str = this.X.email_unconfirmed_pattern;
                String str2 = str != null ? str : "";
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str2);
                int indexOf = str2.indexOf(42);
                int lastIndexOf = str2.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    oke okeVar = new oke();
                    okeVar.a |= 256;
                    okeVar.b = indexOf;
                    int i4 = lastIndexOf + 1;
                    okeVar.c = i4;
                    valueOf.setSpan(new pke(okeVar, 0), indexOf, i4, 0);
                }
                this.d.setText(nm.n0(fj6.M0(2131745608, null), valueOf));
                this.d.setVisibility(0);
                this.s.setVisibility(0);
                this.a.f(R.raw.tsv_setup_mail, ex7.E1, ex7.E1, null);
                this.a.d();
                break;
            case 5:
                this.simpleActionBar.setTitle(fj6.M0(2131743034, null));
                this.c.setText(fj6.M0(2131743034, null));
                this.r.setVisibility(8);
                this.e0.setVisibility(0);
                qza qzaVar2 = this.d;
                String str3 = this.X.email_unconfirmed_pattern;
                qzaVar2.setText(fj6.a0("EmailPasswordConfirmText2", null, 2131751122, str3 != null ? str3 : ""));
                this.d.setVisibility(0);
                this.h.setVisibility(0);
                this.h.setText(fj6.M0(2131745649, null));
                final byte b10 = 5;
                this.h.setOnClickListener(new View.OnClickListener(this) { // from class: z5f
                    public final /* synthetic */ i6f b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b10;
                        byte b62 = 1;
                        i6f i6fVar = this.b;
                        switch (b52) {
                            case 0:
                                byte b72 = i6fVar.R;
                                if (b72 != 0) {
                                    if (b72 != 3) {
                                        if (b72 == 2) {
                                            i6fVar.I0();
                                            break;
                                        }
                                    } else {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i6fVar.getParentActivity());
                                        String M02 = fj6.M0(2131742126, null);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.X = M02;
                                        zeVar.V = fj6.M0(2131742127, null);
                                        alertDialog$Builder.j(fj6.M0(2131742128, null), new b6f(i6fVar, (byte) 1));
                                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                        i6fVar.showDialog(zeVar);
                                        TextView textView32 = (TextView) zeVar.d(-1);
                                        if (textView32 != null) {
                                            ane.X(textView32, yle.k7, null);
                                            break;
                                        }
                                    }
                                } else {
                                    i6fVar.F0();
                                    ord ordVar = new ord();
                                    ordVar.code = i6fVar.d0;
                                    i6fVar.getConnectionsManager().sendRequest(ordVar, new c6f(i6fVar, b62));
                                    break;
                                }
                                break;
                            case 1:
                                if (i6fVar.R == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.a0 = true;
                                    twoStepVerificationActivity.H = i6fVar.X;
                                    twoStepVerificationActivity.I = false;
                                    twoStepVerificationActivity.b0 = i6fVar.M;
                                    i6fVar.presentFragment(twoStepVerificationActivity, true);
                                    xc6 xc6Var = i6fVar.j0;
                                    if (xc6Var != null) {
                                        nm.h3(xc6Var);
                                        i6fVar.j0 = null;
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                i6fVar.K0();
                                break;
                            case 3:
                                byte b82 = i6fVar.R;
                                i6fVar.P = true;
                                TransformationMethod transformationMethod = i6fVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor22 = i6fVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor22.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    ane.s(i6fVar.K, yle.Ie, null, PorterDuff.Mode.MULTIPLY);
                                    if (b82 == 0 && i6fVar.n.length() > 0 && i6fVar.n.hasFocus()) {
                                        i6fVar.f0[3].L(-1);
                                        ic9 animatedDrawable = i6fVar.a.getAnimatedDrawable();
                                        ic9 ic9Var2 = i6fVar.f0[3];
                                        if (animatedDrawable != ic9Var2) {
                                            i6fVar.a.setAnimation(ic9Var2);
                                            i6fVar.f0[3].J(18, false, false);
                                        }
                                        i6fVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor22.setTransformationMethod(null);
                                    ane.s(i6fVar.K, yle.Je, null, PorterDuff.Mode.MULTIPLY);
                                    if (b82 == 0 && i6fVar.n.length() > 0 && i6fVar.n.hasFocus()) {
                                        i6fVar.f0[3].L(18);
                                        ic9 animatedDrawable2 = i6fVar.a.getAnimatedDrawable();
                                        ic9 ic9Var22 = i6fVar.f0[3];
                                        if (animatedDrawable2 != ic9Var22) {
                                            i6fVar.a.setAnimation(ic9Var22);
                                        }
                                        i6fVar.f0[3].P(false, 0.0f);
                                        i6fVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor222 = i6fVar.n;
                                editTextBoldCursor222.setSelection(editTextBoldCursor222.length());
                                i6fVar.P = false;
                                break;
                            case 4:
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(i6fVar.getParentActivity());
                                alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                                alertDialog$Builder2.j(fj6.M0(2131745646, null), new b6f(i6fVar, (byte) 0));
                                String M022 = fj6.M0(2131745621, null);
                                ze zeVar2 = alertDialog$Builder2.a;
                                zeVar2.V = M022;
                                zeVar2.X = fj6.M0(2131745602, null);
                                i6fVar.showDialog(zeVar2);
                                break;
                            default:
                                i6fVar.p0();
                                break;
                        }
                    }
                });
                this.s.setVisibility(0);
                this.a.f(R.raw.tsv_setup_mail, ex7.E1, ex7.E1, null);
                this.a.d();
                break;
            case 6:
                this.c.setText(fj6.M0(2131743346, null));
                this.d.setText(fj6.M0(2131745071, null));
                this.b.setText(fj6.M0(2131743348, null));
                this.d.setVisibility(0);
                this.a.f(R.raw.tsv_setup_intro, ex7.V1, ex7.V1, null);
                this.a.d();
                break;
            case 7:
                this.c.setText(fj6.M0(2131743350, null));
                this.d.setText(fj6.M0(2131743349, null));
                if (this.b0) {
                    this.b.setText(fj6.M0(2131743352, null));
                } else {
                    boolean z = this.N;
                    TextView textView4 = this.b;
                    if (z) {
                        textView4.setText(fj6.M0(2131751694, null));
                    } else {
                        textView4.setText(fj6.M0(2131743351, null));
                    }
                }
                this.d.setVisibility(0);
                this.a.f(R.raw.wallet_allset, ex7.p2, ex7.p2, null);
                this.a.d();
                break;
            case 8:
                this.simpleActionBar.setTitle(fj6.M0(2131746748, null));
                this.c.setText(fj6.M0(2131746748, null));
                this.d.setText(fj6.M0(2131752083, null));
                this.d.setVisibility(0);
                this.e.setText(fj6.M0(2131750509, null));
                this.e.setVisibility(0);
                this.n.setHint(fj6.M0(2131748332, null));
                this.n.setContentDescription(fj6.M0(2131748332, null));
                this.n.setImeOptions(268435462);
                this.n.setInputType(ex7.M1);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                this.a.f(R.raw.wallet_science, ex7.E1, ex7.E1, null);
                this.a.d();
                break;
            case 9:
                this.c.setText(fj6.M0(2131752082, null));
                this.d.setText(fj6.M0(2131752081, null));
                this.b.setText(fj6.M0(2131752084, null));
                this.d.setVisibility(0);
                this.a.f(R.raw.wallet_perfect, ex7.V1, ex7.V1, null);
                this.a.d();
                break;
        }
        EditTextBoldCursor editTextBoldCursor3 = this.n;
        if (editTextBoldCursor3 != null) {
            editTextBoldCursor3.addTextChangedListener(new h6f(this, b));
        }
        R0();
        gva gvaVar = this.simpleActionBar;
        if (gvaVar != null) {
            gvaVar.setTitlesAlpha(0.0f);
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        if (this.M < 0 || this.parentLayout.getFragmentStack().size() != 1) {
            super.finishFragment();
            return;
        }
        Bundle m = eu2.m("afterSignup", true);
        yq6 yq6Var = new yq6();
        yq6Var.B0(m);
        presentFragment(yq6Var, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final m8a getScrollViewForSimpleGlass() {
        return this.w;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.n, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.B6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hideKeyboardOnShow() {
        byte b = this.R;
        return b == 7 || b == 9;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.M < 0 || this.parentLayout.getFragmentStack().size() != 1) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final void l0(Runnable runnable) {
        int i = 0;
        while (true) {
            tm6 tm6Var = this.s;
            im2[] im2VarArr = tm6Var.f;
            if (i >= im2VarArr.length) {
                tm6Var.postDelayed(new lne((Object) this, (Object) runnable, (byte) 24), (im2VarArr.length * 75) + 350);
                return;
            } else {
                im2 im2Var = im2VarArr[i];
                im2Var.postDelayed(new a98(im2Var, (byte) 1), i * 75);
                i++;
            }
        }
    }

    public final boolean n0() {
        byte b = this.R;
        if ((b != 5 && b != 4) || nm.S1()) {
            return false;
        }
        Point point = nm.q;
        return point.x < point.y && !nm.E1();
    }

    public final boolean o0() {
        byte b = this.R;
        return b == 6 || b == 9 || b == 7;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.M < 0 || this.parentLayout.getFragmentStack().size() != 1) {
            if (z) {
                finishFragment();
            }
            return true;
        }
        if (!z) {
            return false;
        }
        P0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.a != null) {
            if (this.R == 2 && nm.Q1()) {
                this.a.setVisibility(8);
            } else if (!o0()) {
                lc9 lc9Var = this.a;
                Point point = nm.q;
                lc9Var.setVisibility(point.x > point.y ? 8 : 0);
            }
        }
        i73 i73Var = this.e0;
        if (i73Var != null) {
            i73Var.setVisibility(n0() ? 0 : 8);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.Q = false;
        a6f a6fVar = this.g0;
        if (a6fVar != null) {
            nm.r(a6fVar);
            this.g0 = null;
        }
        if (this.f0 != null) {
            int i = 0;
            while (true) {
                ic9[] ic9VarArr = this.f0;
                if (i >= ic9VarArr.length) {
                    break;
                }
                ic9VarArr[i].y(false);
                i++;
            }
            this.f0 = null;
        }
        nm.C2(getParentActivity(), this.classGuid);
        if (n0()) {
            nm.D2(getParentActivity(), this.classGuid);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        this.V = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        this.V = false;
        nm.a3(getParentActivity(), this.classGuid);
        if (n0()) {
            nm.b3(getParentActivity(), this.classGuid);
            nm.x1(this.fragmentView);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            if (this.n != null && !n0()) {
                nm.i3(new a6f(this, (byte) 0), 200L);
            }
            tm6 tm6Var = this.s;
            if (tm6Var == null || tm6Var.getVisibility() != 0) {
                return;
            }
            nm.i3(new a6f(this, (byte) 1), 200L);
        }
    }

    public final void p0() {
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new ood(), new bg1((byte) 2));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = fj6.M0(2131745648, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.X = M0;
        zeVar.V = fj6.M0(2131743346, null);
        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
        showDialog(zeVar);
    }

    public final /* synthetic */ void q0() {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        ex7.f(this.currentAccount).k(ex7.r0, new Object[0]);
        finishFragment();
    }

    public final void r0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            j6d j6dVar = (j6d) tLObject;
            this.X = j6dVar;
            if (!TwoStepVerificationActivity.j0(j6dVar, false)) {
                qk.u0(getParentActivity(), fj6.M0(2131743235, null), true);
                return;
            }
            this.W = !TextUtils.isEmpty(this.X.email_unconfirmed_pattern);
            TwoStepVerificationActivity.n0(this.X);
            if (!this.V && this.b0) {
                j6d j6dVar2 = this.X;
                if (j6dVar2.has_password) {
                    nkc nkcVar = j6dVar2.current_algo;
                    mpc mpcVar = j6dVar2.new_secure_algo;
                    byte[] bArr = j6dVar2.secure_random;
                    String str = j6dVar2.has_recovery ? "1" : null;
                    String str2 = j6dVar2.hint;
                    if (str2 == null) {
                        str2 = "";
                    }
                    if (!this.W && nkcVar != null) {
                        ex7.f(this.currentAccount).k(ex7.r0, null, nkcVar, mpcVar, bArr, str, str2, null, null);
                        finishFragment();
                    }
                }
            }
            if (this.Q) {
                E0();
                K0();
            }
            ex7.f(this.currentAccount).k(ex7.s0, this.X);
        }
    }

    public final /* synthetic */ void s0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            j6d j6dVar = (j6d) tLObject;
            this.X = j6dVar;
            TwoStepVerificationActivity.n0(j6dVar);
            ex7.f(this.currentAccount).k(ex7.s0, this.X);
            K0();
        }
    }

    public final void t0(TLRPC.TL_error tL_error) {
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new rnd(), new c6f(this, (byte) 4), 8);
            return;
        }
        E0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            this.d.setText(fj6.M0(2131752080, null));
            ane.X(this.d, yle.j7, null);
            H0(true);
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            O0(fj6.M0(R.string.AppName, null), tL_error.text);
        } else {
            int intValue = Utilities.A(tL_error.text).intValue();
            O0(fj6.M0(R.string.AppName, null), fj6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? fj6.G(intValue, "Seconds", new Object[0]) : fj6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    public final void u0(byte[] bArr) {
        snd sndVar = new snd();
        nkc nkcVar = this.X.current_algo;
        byte[] c = nkcVar instanceof okc ? i0i.c(bArr, (okc) nkcVar) : null;
        sua suaVar = new sua(this, c, (byte) 25);
        j6d j6dVar = this.X;
        nkc nkcVar2 = j6dVar.current_algo;
        if (!(nkcVar2 instanceof okc)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            suaVar.run(null, tL_error);
            return;
        }
        p5c d = i0i.d(c, j6dVar.srp_id, j6dVar.srp_B, (okc) nkcVar2);
        sndVar.password = d;
        if (d != null) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(sndVar, suaVar, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "ALGO_INVALID";
        suaVar.run(null, tL_error2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(String str) {
        i6f i6fVar = new i6f(this.currentAccount, 0, this.X);
        i6fVar.N = this.N;
        i6fVar.O.addAll(this.O);
        i6fVar.O.add(this);
        i6fVar.d0 = str;
        i6fVar.M = this.M;
        presentFragment(i6fVar, true);
    }

    public final void w0() {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        ex7 f = ex7.f(this.currentAccount);
        byte[] bArr = this.Y;
        j6d j6dVar = this.X;
        f.k(ex7.r0, bArr, j6dVar.new_algo, j6dVar.new_secure_algo, j6dVar.secure_random, this.U, this.T, null, this.S);
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        j6d j6dVar2 = this.X;
        j6dVar2.has_password = true;
        j6dVar2.has_recovery = true;
        j6dVar2.email_unconfirmed_pattern = "";
        twoStepVerificationActivity.I0(j6dVar2, this.Y, this.Z, this.a0);
        twoStepVerificationActivity.b0 = this.M;
        presentFragment(twoStepVerificationActivity, true);
        ex7.f(this.currentAccount).k(ex7.s0, this.X);
        xc6 xc6Var = this.j0;
        if (xc6Var != null) {
            nm.h3(xc6Var);
            this.j0 = null;
        }
    }

    public final void x0() {
        byte b = 3;
        if (this.X.has_password) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(fj6.M0(2131747363, null), new b6f(this, b));
            boolean z = this.X.has_recovery;
            ze zeVar = alertDialog$Builder.a;
            if (z) {
                zeVar.X = fj6.M0(2131742125, null);
            } else {
                zeVar.X = fj6.M0(2131742124, null);
            }
            zeVar.V = fj6.M0(2131742109, null);
            Dialog showDialog = showDialog(zeVar);
            if (showDialog != null) {
                showDialog.setCanceledOnTouchOutside(false);
                showDialog.setCancelable(false);
                return;
            }
            return;
        }
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        j6d j6dVar = this.X;
        j6dVar.has_password = true;
        j6dVar.has_recovery = true;
        j6dVar.email_unconfirmed_pattern = "";
        i6f i6fVar = new i6f(7, j6dVar);
        i6fVar.N = this.N;
        i6fVar.L0(this.Y, this.Z, this.a0, this.c0);
        i6fVar.O.addAll(arrayList);
        i6fVar.b0 = this.b0;
        i6fVar.M = this.M;
        presentFragment(i6fVar, true);
        ex7 f = ex7.f(this.currentAccount);
        byte[] bArr = this.Y;
        j6d j6dVar2 = this.X;
        f.k(ex7.r0, bArr, j6dVar2.new_algo, j6dVar2.new_secure_algo, j6dVar2.secure_random, this.U, this.T, null, this.S);
        ex7.f(this.currentAccount).k(ex7.s0, this.X);
    }

    public final void y0(TLRPC.TL_error tL_error) {
        E0();
        if (tL_error == null) {
            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
            j6d j6dVar = this.X;
            j6dVar.has_recovery = false;
            j6dVar.email_unconfirmed_pattern = "";
            twoStepVerificationActivity.I0(j6dVar, this.Y, this.Z, this.a0);
            twoStepVerificationActivity.b0 = this.M;
            presentFragment(twoStepVerificationActivity, true);
            ex7.f(this.currentAccount).k(ex7.t0, new Object[0]);
            xc6 xc6Var = this.j0;
            if (xc6Var != null) {
                nm.h3(xc6Var);
                this.j0 = null;
            }
        }
    }

    public final /* synthetic */ void z0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        if (tL_error == null) {
            j6d j6dVar = (j6d) tLObject;
            this.X = j6dVar;
            TwoStepVerificationActivity.n0(j6dVar);
            M0(z);
            ex7.f(this.currentAccount).k(ex7.s0, this.X);
        }
    }

    public void J0() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i6f(int i, j6d j6dVar) {
        super(null);
        this.L = false;
        this.M = -1;
        this.O = new ArrayList();
        this.Y = new byte[0];
        this.h0 = new a6f(this, (byte) 2);
        this.i0 = new a6f(this, (byte) 3);
        this.R = i;
        this.X = j6dVar;
        if (j6dVar == null && (i == 6 || i == 8)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new rnd(), new c6f(this, (byte) 0), 10);
        } else {
            this.W = !TextUtils.isEmpty(j6dVar.email_unconfirmed_pattern);
        }
    }
}
