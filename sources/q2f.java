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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class q2f extends e {
    public pta H;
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
    public p3d X;
    public byte[] Y;
    public long Z;
    public sa9 a;
    public byte[] a0;
    public TextView b;
    public boolean b0;
    public TextView c;
    public boolean c0;
    public vxa d;
    public String d0;
    public TextView e;
    public h73 e0;
    public TextView f;
    public pa9[] f0;
    public i2f g0;
    public TextView h;
    public final Runnable h0;
    public final Runnable i0;
    public tc6 j0;
    public EditTextBoldCursor n;
    public FrameLayout r;
    public zl6 s;
    public q6a w;
    public t1 x;
    public yka y;

    /* JADX WARN: Multi-variable type inference failed */
    public q2f(int i, int i2, p3d p3dVar) {
        super(null);
        this.L = false;
        this.M = -1;
        this.O = new ArrayList();
        this.Y = new byte[0];
        this.h0 = new i2f(this, (byte) 2);
        this.i0 = new i2f(this, (byte) 3);
        this.currentAccount = i;
        this.R = i2;
        this.X = p3dVar;
        this.W = !TextUtils.isEmpty(p3dVar.email_unconfirmed_pattern);
        if (this.X == null) {
            if (i2 == 6 || i2 == 8) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new wkd(), new k2f(this, (byte) 0), 10);
            }
        }
    }

    public static TextView m0(Context context) {
        TextView k = g59.k(context, 1, 16.0f);
        k.setGravity((ki6.a0 ? 5 : 3) | 16);
        k.setPadding(nm.M(21.0f), 0, nm.M(21.0f), 0);
        k.setSingleLine(true);
        k.setEllipsize(TextUtils.TruncateAt.END);
        cke.X(k, aje.k6, null);
        k.setBackground(aje.L0(false));
        return k;
    }

    public final void A0(byte[] bArr) {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        p3d p3dVar = this.X;
        p3dVar.has_password = true;
        if (!p3dVar.has_recovery) {
            p3dVar.has_recovery = !TextUtils.isEmpty(p3dVar.email_unconfirmed_pattern);
        }
        p3d p3dVar2 = this.X;
        if (bArr == null) {
            bArr = this.Y;
        }
        twoStepVerificationActivity.I0(p3dVar2, bArr, this.Z, this.a0);
        twoStepVerificationActivity.b0 = this.M;
        presentFragment(twoStepVerificationActivity, true);
        yv7.f(this.currentAccount).k(yv7.s0, this.X);
        tc6 tc6Var = this.j0;
        if (tc6Var != null) {
            nm.h3(tc6Var);
            this.j0 = null;
        }
    }

    public final void B0(TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, q3d q3dVar) {
        p3d p3dVar;
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new wkd(), new ka1(this, z, (byte) 11), 8);
            return;
        }
        E0();
        int i = yv7.r0;
        ArrayList arrayList = this.O;
        if (tL_error != null) {
            if (!"EMAIL_UNCONFIRMED".equals(tL_error.text) && !tL_error.text.startsWith("EMAIL_UNCONFIRMED_")) {
                if ("EMAIL_INVALID".equals(tL_error.text)) {
                    O0(ki6.M0(R.string.AppName, null), ki6.M0(2131747010, null));
                    return;
                }
                if ("EMAIL_NOT_ALLOWED".equals(tL_error.text)) {
                    O0(ki6.M0(R.string.AppName, null), ki6.M0(2131751123, null));
                    return;
                } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                    O0(ki6.M0(R.string.AppName, null), tL_error.text);
                    return;
                } else {
                    int intValue = Utilities.A(tL_error.text).intValue();
                    O0(ki6.M0(R.string.AppName, null), ki6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? ki6.G(intValue, "Seconds", new Object[0]) : ki6.G(intValue / 60, "Minutes", new Object[0])));
                    return;
                }
            }
            yv7.f(this.currentAccount).k(i, new Object[0]);
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((e) arrayList.get(i2)).removeSelfFromStack();
            }
            yv7 f = yv7.f(this.currentAccount);
            vhc vhcVar = q3dVar.new_algo;
            p3d p3dVar2 = this.X;
            umc umcVar = p3dVar2.new_secure_algo;
            byte[] bArr2 = p3dVar2.secure_random;
            String str2 = this.U;
            f.k(i, bArr, vhcVar, umcVar, bArr2, str2, this.T, str2, this.S);
            p3d p3dVar3 = this.X;
            p3dVar3.email_unconfirmed_pattern = this.U;
            q2f q2fVar = new q2f(5, p3dVar3);
            q2fVar.N = this.N;
            q2fVar.L0(bArr != null ? bArr : this.Y, this.Z, this.a0, this.c0);
            q2fVar.b0 = this.b0;
            q2fVar.M = this.M;
            presentFragment(q2fVar, true);
            return;
        }
        if (emb.d(hqb.b, tLObject) || (tLObject instanceof i5d)) {
            getMessagesController().C4(0L, "VALIDATE_PASSWORD");
            int i3 = yv7.s0;
            if (z) {
                int size2 = arrayList.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    ((e) arrayList.get(i4)).removeSelfFromStack();
                }
                yv7.f(this.currentAccount).k(yv7.t0, new Object[0]);
                yv7.f(this.currentAccount).k(i3, new Object[0]);
                finishFragment();
                return;
            }
            if (getParentActivity() != null) {
                if (this.X.has_password) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder.j(ki6.M0(2131747396, null), new dx9((Object) this, (Object) bArr, (byte) 23));
                    ze zeVar = alertDialog$Builder.a;
                    if (str == null && (p3dVar = this.X) != null && p3dVar.has_password) {
                        zeVar.X = ki6.M0(2131742159, null);
                    } else {
                        zeVar.X = ki6.M0(2131742150, null);
                    }
                    zeVar.V = ki6.M0(2131742144, null);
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
                p3d p3dVar4 = this.X;
                p3dVar4.has_password = true;
                if (!p3dVar4.has_recovery) {
                    p3dVar4.has_recovery = !TextUtils.isEmpty(p3dVar4.email_unconfirmed_pattern);
                }
                if (this.b0) {
                    yv7.f(this.currentAccount).k(i, new Object[0]);
                }
                q2f q2fVar2 = new q2f(7, this.X);
                q2fVar2.N = this.N;
                q2fVar2.L0(bArr != null ? bArr : this.Y, this.Z, this.a0, this.c0);
                q2fVar2.b0 = this.b0;
                q2fVar2.M = this.M;
                presentFragment(q2fVar2, true);
                yv7.f(this.currentAccount).k(i3, this.X);
            }
        }
    }

    public final void C0(TLMethod tLMethod, boolean z, String str, q3d q3dVar) {
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        if (tLMethod instanceof ind) {
            ind indVar = (ind) tLMethod;
            if (indVar.password == null) {
                p3d p3dVar = this.X;
                vhc vhcVar = p3dVar.current_algo;
                indVar.password = vhcVar instanceof whc ? qwh.d(this.Y, p3dVar.srp_id, p3dVar.srp_B, (whc) vhcVar) : null;
            }
        }
        if (z || str == null) {
            bArr = null;
            bArr2 = null;
        } else {
            byte[] k1 = nm.k1(str);
            vhc vhcVar2 = this.X.new_algo;
            if (vhcVar2 instanceof whc) {
                bArr2 = k1;
                bArr = qwh.c(k1, (whc) vhcVar2);
            } else {
                bArr2 = k1;
                bArr = null;
            }
        }
        bi2 bi2Var = new bi2((Object) this, z, (Object) bArr, (Object) str, (Object) q3dVar, (byte) 6);
        if (z) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, bi2Var, 10);
            return;
        }
        if (str != null && (bArr3 = this.a0) != null && bArr3.length == 32) {
            umc umcVar = this.X.new_secure_algo;
            if (umcVar instanceof vmc) {
                vmc vmcVar = (vmc) umcVar;
                byte[] m = Utilities.m(bArr2, vmcVar.salt);
                byte[] bArr4 = new byte[32];
                System.arraycopy(m, 0, bArr4, 0, 32);
                byte[] bArr5 = new byte[16];
                System.arraycopy(m, 32, bArr5, 0, 16);
                byte[] bArr6 = new byte[32];
                System.arraycopy(this.a0, 0, bArr6, 0, 32);
                Utilities.b(bArr6, bArr4, bArr5, 0, 32, 0, 1);
                enc encVar = new enc();
                q3dVar.new_secure_settings = encVar;
                encVar.secure_algo = vmcVar;
                encVar.secure_secret = bArr6;
                encVar.secure_secret_id = this.Z;
                q3dVar.flags |= 4;
            }
        }
        vhc vhcVar3 = this.X.new_algo;
        if (!(vhcVar3 instanceof whc)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            bi2Var.run(null, tL_error);
            return;
        }
        if (str != null) {
            byte[] b = qwh.b(bArr2, (whc) vhcVar3);
            q3dVar.new_password_hash = b;
            if (b == null) {
                TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                tL_error2.text = "ALGO_INVALID";
                bi2Var.run(null, tL_error2);
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, bi2Var, 10);
    }

    public final /* synthetic */ void D0(ValueAnimator valueAnimator) {
        this.simpleActionBar.setTitlesAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void E0() {
        pta ptaVar = this.H;
        if (ptaVar != null) {
            ptaVar.b(false);
        }
    }

    public final void F0() {
        pta ptaVar;
        if (getParentActivity() == null || getParentActivity().isFinishing() || (ptaVar = this.H) == null) {
            return;
        }
        ptaVar.b(true);
    }

    public final void G0() {
        for (hm2 hm2Var : this.s.f) {
            hm2Var.setText("");
            hm2Var.B(1.0f);
        }
        this.s.f[0].requestFocus();
        nm.F3(8.0f, this.s, new i2f(this, (byte) 6));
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
        p3d p3dVar = this.X;
        if (p3dVar.has_recovery) {
            this.U = "";
            M0(false);
            return;
        }
        q2f q2fVar = new q2f(this.currentAccount, 3, p3dVar);
        q2fVar.N = this.N;
        q2fVar.L0(this.Y, this.Z, this.a0, this.c0);
        q2fVar.S = this.S;
        q2fVar.T = this.T;
        ArrayList arrayList = this.O;
        ArrayList arrayList2 = q2fVar.O;
        arrayList2.addAll(arrayList);
        arrayList2.add(this);
        q2fVar.b0 = this.b0;
        q2fVar.M = this.M;
        presentFragment(q2fVar);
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
                        q2f q2fVar = new q2f(this.currentAccount, this.R == 0 ? (byte) 1 : (byte) 2, this.X);
                        q2fVar.N = this.N;
                        q2fVar.S = this.n.getText().toString();
                        q2fVar.L0(this.Y, this.Z, this.a0, this.c0);
                        q2fVar.d0 = this.d0;
                        q2fVar.O.addAll(this.O);
                        q2fVar.O.add(this);
                        q2fVar.b0 = this.b0;
                        q2fVar.M = this.M;
                        presentFragment(q2fVar);
                        break;
                    } else {
                        nm.F3(5.0f, this.r, null);
                        try {
                            this.r.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        try {
                            Toast.makeText(getParentActivity(), ki6.M0(2131747011, null), 0).show();
                            break;
                        } catch (Exception e) {
                            tg4.g(e, true);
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
                            Toast.makeText(getParentActivity(), ki6.M0(2131747013, null), 0).show();
                        } catch (Exception e2) {
                            tg4.g(e2, true);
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
                    nod nodVar = new nod();
                    nodVar.code = code;
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(nodVar, new ata(this, code, (byte) 23), 10);
                    break;
                case 5:
                    wjd wjdVar = new wjd();
                    wjdVar.code = this.s.getCode();
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(wjdVar, new k2f(this, r1), 10);
                    F0();
                    break;
                case 6:
                    p3d p3dVar = this.X;
                    if (p3dVar != null) {
                        q2f q2fVar2 = new q2f(this.currentAccount, 0, p3dVar);
                        q2fVar2.N = this.N;
                        q2fVar2.b0 = this.b0;
                        q2fVar2.M = this.M;
                        presentFragment(q2fVar2, true);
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
                            tc6 tc6Var = this.j0;
                            if (tc6Var != null) {
                                nm.h3(tc6Var);
                                this.j0 = null;
                                break;
                            }
                        } else {
                            Bundle m = du2.m("afterSignup", true);
                            dq6 dq6Var = new dq6();
                            dq6Var.B0(m);
                            presentFragment(dq6Var, true);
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
                            Utilities.e.b(new l2f(this, k1, b));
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
        p3d p3dVar;
        ind indVar;
        byte b = 3;
        if (z && this.W && this.X.has_password) {
            F0();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new qjd(), new k2f(this, b));
            return;
        }
        String str = this.S;
        q3d q3dVar = new q3d();
        String str2 = "";
        if (z) {
            b6f.h(this.currentAccount).t();
            this.a0 = null;
            if (this.W) {
                q3dVar.flags = 2;
                q3dVar.email = "";
            } else {
                q3dVar.flags = 3;
                q3dVar.hint = "";
                q3dVar.new_password_hash = new byte[0];
                q3dVar.new_algo = new xhc();
                q3dVar.email = "";
            }
        } else {
            String str3 = this.T;
            if (str3 == null && (p3dVar = this.X) != null) {
                str3 = p3dVar.hint;
                this.T = str3;
            }
            if (str3 == null) {
                this.T = "";
            } else {
                str2 = str3;
            }
            if (str != null) {
                q3dVar.flags |= 1;
                q3dVar.hint = str2;
                q3dVar.new_algo = this.X.new_algo;
            }
            if (this.U.length() > 0) {
                q3dVar.flags |= 2;
                q3dVar.email = this.U.trim();
            }
        }
        if (this.d0 != null) {
            tod todVar = new tod();
            todVar.code = this.d0;
            todVar.new_settings = q3dVar;
            indVar = todVar;
        } else {
            ind indVar2 = new ind();
            byte[] bArr = this.Y;
            if (bArr == null || bArr.length == 0 || (z && this.W)) {
                indVar2.password = new x2c();
            }
            indVar2.new_settings = q3dVar;
            indVar = indVar2;
        }
        ind indVar3 = indVar;
        F0();
        Utilities.e.b(new gh7((Object) this, (Object) indVar3, z, (Object) str, (Object) q3dVar, (byte) 24));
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
        i2f i2fVar = this.g0;
        if (i2fVar != null) {
            nm.r(i2fVar);
        }
        pa9 animatedDrawable = this.a.getAnimatedDrawable();
        if (!z) {
            pa9[] pa9VarArr = this.f0;
            if (animatedDrawable != pa9VarArr[0]) {
                if (animatedDrawable != pa9VarArr[1]) {
                    if (this.n.length() == 0) {
                        if (animatedDrawable != null) {
                        }
                    }
                    i2f i2fVar2 = new i2f(this, (byte) 4);
                    this.g0 = i2fVar2;
                    nm.i3(i2fVar2, Utilities.b.nextInt(2000) + 5000);
                }
            }
        }
        int nextInt = Utilities.b.nextInt() % 2;
        sa9 sa9Var = this.a;
        pa9[] pa9VarArr2 = this.f0;
        if (nextInt == 0) {
            sa9Var.setAnimation(pa9VarArr2[0]);
            this.f0[0].P(true, 0.0f);
        } else {
            sa9Var.setAnimation(pa9VarArr2[1]);
            this.f0[1].P(true, 0.0f);
        }
        if (!z) {
            this.a.d();
        }
        i2f i2fVar22 = new i2f(this, (byte) 4);
        this.g0 = i2fVar22;
        nm.i3(i2fVar22, Utilities.b.nextInt(2000) + 5000);
    }

    public final void O0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = str;
        zeVar.X = str2;
        showDialog(zeVar);
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(2131742294, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.G(this.M, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(ki6.M0(2131743382, null), null);
        alertDialog$Builder.g(ki6.M0(2131750512, null), new j2f(this, (byte) 4));
        cke.X((TextView) alertDialog$Builder.o().d(-2), aje.k7, null);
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
            ofFloat.addUpdateListener(new ogb(this, (byte) 19));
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
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        char c;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv8(this, (byte) 28));
        final byte b = 1;
        final byte b2 = 0;
        byte b3 = this.R;
        if (b3 == 5) {
            this.simpleActionBar.E().a(0, R.drawable.ic_ab_other).g(1, ki6.M0(2131754943, null));
        }
        final byte b4 = 2;
        if (!o0()) {
            pta D = this.simpleActionBar.D(2, ki6.M0(2131747819, null), null, null);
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
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: h2f
            public final /* synthetic */ q2f b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b2;
                byte b6 = 1;
                q2f q2fVar = this.b;
                switch (b5) {
                    case 0:
                        byte b7 = q2fVar.R;
                        if (b7 != 0) {
                            if (b7 != 3) {
                                if (b7 == 2) {
                                    q2fVar.I0();
                                    break;
                                }
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(q2fVar.getParentActivity());
                                String M0 = ki6.M0(2131742161, null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.X = M0;
                                zeVar.V = ki6.M0(2131742162, null);
                                alertDialog$Builder.j(ki6.M0(2131742163, null), new j2f(q2fVar, (byte) 1));
                                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                q2fVar.showDialog(zeVar);
                                TextView textView = (TextView) zeVar.d(-1);
                                if (textView != null) {
                                    cke.X(textView, aje.k7, null);
                                    break;
                                }
                            }
                        } else {
                            q2fVar.F0();
                            tod todVar = new tod();
                            todVar.code = q2fVar.d0;
                            q2fVar.getConnectionsManager().sendRequest(todVar, new k2f(q2fVar, b6));
                            break;
                        }
                        break;
                    case 1:
                        if (q2fVar.R == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.a0 = true;
                            twoStepVerificationActivity.H = q2fVar.X;
                            twoStepVerificationActivity.I = false;
                            twoStepVerificationActivity.b0 = q2fVar.M;
                            q2fVar.presentFragment(twoStepVerificationActivity, true);
                            tc6 tc6Var = q2fVar.j0;
                            if (tc6Var != null) {
                                nm.h3(tc6Var);
                                q2fVar.j0 = null;
                                break;
                            }
                        }
                        break;
                    case 2:
                        q2fVar.K0();
                        break;
                    case 3:
                        byte b8 = q2fVar.R;
                        q2fVar.P = true;
                        TransformationMethod transformationMethod = q2fVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = q2fVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            cke.s(q2fVar.K, aje.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && q2fVar.n.length() > 0 && q2fVar.n.hasFocus()) {
                                q2fVar.f0[3].L(-1);
                                pa9 animatedDrawable = q2fVar.a.getAnimatedDrawable();
                                pa9 pa9Var = q2fVar.f0[3];
                                if (animatedDrawable != pa9Var) {
                                    q2fVar.a.setAnimation(pa9Var);
                                    q2fVar.f0[3].J(18, false, false);
                                }
                                q2fVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            cke.s(q2fVar.K, aje.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && q2fVar.n.length() > 0 && q2fVar.n.hasFocus()) {
                                q2fVar.f0[3].L(18);
                                pa9 animatedDrawable2 = q2fVar.a.getAnimatedDrawable();
                                pa9 pa9Var2 = q2fVar.f0[3];
                                if (animatedDrawable2 != pa9Var2) {
                                    q2fVar.a.setAnimation(pa9Var2);
                                }
                                q2fVar.f0[3].P(false, 0.0f);
                                q2fVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = q2fVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        q2fVar.P = false;
                        break;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(q2fVar.getParentActivity());
                        alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                        alertDialog$Builder2.j(ki6.M0(2131745679, null), new j2f(q2fVar, (byte) 0));
                        String M02 = ki6.M0(2131745654, null);
                        ze zeVar2 = alertDialog$Builder2.a;
                        zeVar2.V = M02;
                        zeVar2.X = ki6.M0(2131745635, null);
                        q2fVar.showDialog(zeVar2);
                        break;
                    default:
                        q2fVar.p0();
                        break;
                }
            }
        });
        sa9 sa9Var = new sa9(context);
        this.a = sa9Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        sa9Var.setScaleType(scaleType);
        this.a.setTag(-33024);
        if (b3 == 2 && nm.Q1()) {
            this.a.setVisibility(8);
        } else if (!o0()) {
            sa9 sa9Var2 = this.a;
            Point point = nm.q;
            sa9Var2.setVisibility(point.x > point.y ? 8 : 0);
        }
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTag(-33024);
        TextView textView2 = this.c;
        int i = aje.A6;
        cke.X(textView2, i, null);
        this.c.setGravity(1);
        this.c.setPadding(nm.M(20.0f), 0, nm.M(20.0f), 0);
        vxa vxaVar = new vxa(context);
        this.d = vxaVar;
        vxaVar.setTag(-33024);
        cke.X(this.d, aje.x6, null);
        this.d.setGravity(1);
        this.d.setLineSpacing(nm.M(2.0f), 1.0f);
        this.d.setTextSize(1, 15.0f);
        this.d.setVisibility(8);
        this.d.setPadding(nm.M(20.0f), 0, nm.M(20.0f), 0);
        TextView m02 = m0(context);
        this.e = m02;
        m02.setVisibility(8);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: h2f
            public final /* synthetic */ q2f b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b;
                byte b6 = 1;
                q2f q2fVar = this.b;
                switch (b5) {
                    case 0:
                        byte b7 = q2fVar.R;
                        if (b7 != 0) {
                            if (b7 != 3) {
                                if (b7 == 2) {
                                    q2fVar.I0();
                                    break;
                                }
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(q2fVar.getParentActivity());
                                String M0 = ki6.M0(2131742161, null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.X = M0;
                                zeVar.V = ki6.M0(2131742162, null);
                                alertDialog$Builder.j(ki6.M0(2131742163, null), new j2f(q2fVar, (byte) 1));
                                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                q2fVar.showDialog(zeVar);
                                TextView textView3 = (TextView) zeVar.d(-1);
                                if (textView3 != null) {
                                    cke.X(textView3, aje.k7, null);
                                    break;
                                }
                            }
                        } else {
                            q2fVar.F0();
                            tod todVar = new tod();
                            todVar.code = q2fVar.d0;
                            q2fVar.getConnectionsManager().sendRequest(todVar, new k2f(q2fVar, b6));
                            break;
                        }
                        break;
                    case 1:
                        if (q2fVar.R == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.a0 = true;
                            twoStepVerificationActivity.H = q2fVar.X;
                            twoStepVerificationActivity.I = false;
                            twoStepVerificationActivity.b0 = q2fVar.M;
                            q2fVar.presentFragment(twoStepVerificationActivity, true);
                            tc6 tc6Var = q2fVar.j0;
                            if (tc6Var != null) {
                                nm.h3(tc6Var);
                                q2fVar.j0 = null;
                                break;
                            }
                        }
                        break;
                    case 2:
                        q2fVar.K0();
                        break;
                    case 3:
                        byte b8 = q2fVar.R;
                        q2fVar.P = true;
                        TransformationMethod transformationMethod = q2fVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = q2fVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            cke.s(q2fVar.K, aje.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && q2fVar.n.length() > 0 && q2fVar.n.hasFocus()) {
                                q2fVar.f0[3].L(-1);
                                pa9 animatedDrawable = q2fVar.a.getAnimatedDrawable();
                                pa9 pa9Var = q2fVar.f0[3];
                                if (animatedDrawable != pa9Var) {
                                    q2fVar.a.setAnimation(pa9Var);
                                    q2fVar.f0[3].J(18, false, false);
                                }
                                q2fVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            cke.s(q2fVar.K, aje.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && q2fVar.n.length() > 0 && q2fVar.n.hasFocus()) {
                                q2fVar.f0[3].L(18);
                                pa9 animatedDrawable2 = q2fVar.a.getAnimatedDrawable();
                                pa9 pa9Var2 = q2fVar.f0[3];
                                if (animatedDrawable2 != pa9Var2) {
                                    q2fVar.a.setAnimation(pa9Var2);
                                }
                                q2fVar.f0[3].P(false, 0.0f);
                                q2fVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = q2fVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        q2fVar.P = false;
                        break;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(q2fVar.getParentActivity());
                        alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                        alertDialog$Builder2.j(ki6.M0(2131745679, null), new j2f(q2fVar, (byte) 0));
                        String M02 = ki6.M0(2131745654, null);
                        ze zeVar2 = alertDialog$Builder2.a;
                        zeVar2.V = M02;
                        zeVar2.X = ki6.M0(2131745635, null);
                        q2fVar.showDialog(zeVar2);
                        break;
                    default:
                        q2fVar.p0();
                        break;
                }
            }
        });
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
        this.b.setGravity(17);
        cke.X(this.b, aje.Bi, null);
        this.b.setTextSize(1, 15.0f);
        this.b.setTypeface(nm.o());
        this.b.setBackground(sie.f(aje.xi, 25.0f));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: h2f
            public final /* synthetic */ q2f b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b4;
                byte b6 = 1;
                q2f q2fVar = this.b;
                switch (b5) {
                    case 0:
                        byte b7 = q2fVar.R;
                        if (b7 != 0) {
                            if (b7 != 3) {
                                if (b7 == 2) {
                                    q2fVar.I0();
                                    break;
                                }
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(q2fVar.getParentActivity());
                                String M0 = ki6.M0(2131742161, null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.X = M0;
                                zeVar.V = ki6.M0(2131742162, null);
                                alertDialog$Builder.j(ki6.M0(2131742163, null), new j2f(q2fVar, (byte) 1));
                                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                q2fVar.showDialog(zeVar);
                                TextView textView32 = (TextView) zeVar.d(-1);
                                if (textView32 != null) {
                                    cke.X(textView32, aje.k7, null);
                                    break;
                                }
                            }
                        } else {
                            q2fVar.F0();
                            tod todVar = new tod();
                            todVar.code = q2fVar.d0;
                            q2fVar.getConnectionsManager().sendRequest(todVar, new k2f(q2fVar, b6));
                            break;
                        }
                        break;
                    case 1:
                        if (q2fVar.R == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.a0 = true;
                            twoStepVerificationActivity.H = q2fVar.X;
                            twoStepVerificationActivity.I = false;
                            twoStepVerificationActivity.b0 = q2fVar.M;
                            q2fVar.presentFragment(twoStepVerificationActivity, true);
                            tc6 tc6Var = q2fVar.j0;
                            if (tc6Var != null) {
                                nm.h3(tc6Var);
                                q2fVar.j0 = null;
                                break;
                            }
                        }
                        break;
                    case 2:
                        q2fVar.K0();
                        break;
                    case 3:
                        byte b8 = q2fVar.R;
                        q2fVar.P = true;
                        TransformationMethod transformationMethod = q2fVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = q2fVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            cke.s(q2fVar.K, aje.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && q2fVar.n.length() > 0 && q2fVar.n.hasFocus()) {
                                q2fVar.f0[3].L(-1);
                                pa9 animatedDrawable = q2fVar.a.getAnimatedDrawable();
                                pa9 pa9Var = q2fVar.f0[3];
                                if (animatedDrawable != pa9Var) {
                                    q2fVar.a.setAnimation(pa9Var);
                                    q2fVar.f0[3].J(18, false, false);
                                }
                                q2fVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            cke.s(q2fVar.K, aje.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && q2fVar.n.length() > 0 && q2fVar.n.hasFocus()) {
                                q2fVar.f0[3].L(18);
                                pa9 animatedDrawable2 = q2fVar.a.getAnimatedDrawable();
                                pa9 pa9Var2 = q2fVar.f0[3];
                                if (animatedDrawable2 != pa9Var2) {
                                    q2fVar.a.setAnimation(pa9Var2);
                                }
                                q2fVar.f0[3].P(false, 0.0f);
                                q2fVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = q2fVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        q2fVar.P = false;
                        break;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(q2fVar.getParentActivity());
                        alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                        alertDialog$Builder2.j(ki6.M0(2131745679, null), new j2f(q2fVar, (byte) 0));
                        String M02 = ki6.M0(2131745654, null);
                        ze zeVar2 = alertDialog$Builder2.a;
                        zeVar2.V = M02;
                        zeVar2.X = ki6.M0(2131745635, null);
                        q2fVar.showDialog(zeVar2);
                        break;
                    default:
                        q2fVar.p0();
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
        q6a q6aVar = new q6a(context, this.x, this.resourceProvider, false);
        this.w = q6aVar;
        q6aVar.setFillViewport(true);
        this.w.setDrawBackground(true);
        this.w.setVerticalScrollBarEnabled(false);
        this.w.setOverScrollMode(0);
        this.w.addView(this.x, new FrameLayout.LayoutParams(-1, -2));
        byte b6 = 10;
        if (o0()) {
            this.x.setGravity(17);
            this.x.addView(this.a, nqh.r(-2, -2, 1));
            this.x.addView(this.c, nqh.t(-1, -2, 1, 0, 16, 0, 0));
            this.x.addView(this.d, nqh.t(-1, -2, 1, 0, 12, 0, 0));
            this.x.addView(new Space(context), nqh.o(-1, 82));
            j1b j1bVar = new j1b(b6, context, this);
            j1bVar.addView(this.w, nqh.c(-1.0f, -1));
            j1bVar.addView(this.b, nqh.d(-1, 50.0f, 80, 16.0f, 0.0f, 16.0f, 16.0f));
            this.fragmentView = j1bVar;
        } else {
            pa1 pa1Var = new pa1(b6, context, this);
            pa1Var.addView(this.w);
            this.w.P.add(new i2f(this, b5));
            this.x.addView(this.a, nqh.t(-2, -2, 49, 0, 8, 0, 0));
            this.x.addView(this.c, nqh.t(-1, -2, 49, 0, 12, 0, 0));
            this.x.addView(this.d, nqh.t(-1, -2, 49, 0, 8, 0, 0));
            byte b7 = 20;
            this.x.addView(new Space(context), nqh.o(-1, 20));
            this.r = new FrameLayout(context);
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.n = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 17.0f);
            this.n.setPadding(0, 0, 0, 0);
            cke.v(this.n, aje.f6, null);
            cke.X(this.n, i, null);
            cke.D(this.n, aje.B6, null);
            this.n.setBackground(null);
            this.n.setMaxLines(1);
            this.n.setLines(1);
            this.n.setGravity(19);
            this.n.setCursorSize(nm.M(20.0f));
            this.n.setSingleLine(true);
            this.n.setCursorWidth(1.5f);
            this.n.setOnEditorActionListener(new o2f(this, b2));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.addView(this.n, nqh.q(0, -2, 1.0f, 16, 21, 15, 0, 15));
            c7 c7Var = new c7((byte) 5, context, this);
            this.K = c7Var;
            c7Var.setImageResource(R.drawable.msg_message);
            this.K.setScaleType(scaleType);
            this.K.setContentDescription(ki6.M0(2131743381, null));
            c7 c7Var2 = this.K;
            int i2 = aje.c6;
            cke.R(c7Var2, aje.d0(aje.v0(null, i2, false), 1, -1), null, cke.M(i2), null);
            cke.s(this.K, aje.Ie, null, PorterDuff.Mode.MULTIPLY);
            nm.Y3(this.K, false, 0.1f, true, false);
            final byte b8 = 3;
            this.K.setOnClickListener(new View.OnClickListener(this) { // from class: h2f
                public final /* synthetic */ q2f b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b8;
                    byte b62 = 1;
                    q2f q2fVar = this.b;
                    switch (b52) {
                        case 0:
                            byte b72 = q2fVar.R;
                            if (b72 != 0) {
                                if (b72 != 3) {
                                    if (b72 == 2) {
                                        q2fVar.I0();
                                        break;
                                    }
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(q2fVar.getParentActivity());
                                    String M0 = ki6.M0(2131742161, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.X = M0;
                                    zeVar.V = ki6.M0(2131742162, null);
                                    alertDialog$Builder.j(ki6.M0(2131742163, null), new j2f(q2fVar, (byte) 1));
                                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                    q2fVar.showDialog(zeVar);
                                    TextView textView32 = (TextView) zeVar.d(-1);
                                    if (textView32 != null) {
                                        cke.X(textView32, aje.k7, null);
                                        break;
                                    }
                                }
                            } else {
                                q2fVar.F0();
                                tod todVar = new tod();
                                todVar.code = q2fVar.d0;
                                q2fVar.getConnectionsManager().sendRequest(todVar, new k2f(q2fVar, b62));
                                break;
                            }
                            break;
                        case 1:
                            if (q2fVar.R == 8) {
                                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                twoStepVerificationActivity.a0 = true;
                                twoStepVerificationActivity.H = q2fVar.X;
                                twoStepVerificationActivity.I = false;
                                twoStepVerificationActivity.b0 = q2fVar.M;
                                q2fVar.presentFragment(twoStepVerificationActivity, true);
                                tc6 tc6Var = q2fVar.j0;
                                if (tc6Var != null) {
                                    nm.h3(tc6Var);
                                    q2fVar.j0 = null;
                                    break;
                                }
                            }
                            break;
                        case 2:
                            q2fVar.K0();
                            break;
                        case 3:
                            byte b82 = q2fVar.R;
                            q2fVar.P = true;
                            TransformationMethod transformationMethod = q2fVar.n.getTransformationMethod();
                            EditTextBoldCursor editTextBoldCursor2 = q2fVar.n;
                            if (transformationMethod == null) {
                                editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                cke.s(q2fVar.K, aje.Ie, null, PorterDuff.Mode.MULTIPLY);
                                if (b82 == 0 && q2fVar.n.length() > 0 && q2fVar.n.hasFocus()) {
                                    q2fVar.f0[3].L(-1);
                                    pa9 animatedDrawable = q2fVar.a.getAnimatedDrawable();
                                    pa9 pa9Var = q2fVar.f0[3];
                                    if (animatedDrawable != pa9Var) {
                                        q2fVar.a.setAnimation(pa9Var);
                                        q2fVar.f0[3].J(18, false, false);
                                    }
                                    q2fVar.a.d();
                                }
                            } else {
                                editTextBoldCursor2.setTransformationMethod(null);
                                cke.s(q2fVar.K, aje.Je, null, PorterDuff.Mode.MULTIPLY);
                                if (b82 == 0 && q2fVar.n.length() > 0 && q2fVar.n.hasFocus()) {
                                    q2fVar.f0[3].L(18);
                                    pa9 animatedDrawable2 = q2fVar.a.getAnimatedDrawable();
                                    pa9 pa9Var2 = q2fVar.f0[3];
                                    if (animatedDrawable2 != pa9Var2) {
                                        q2fVar.a.setAnimation(pa9Var2);
                                    }
                                    q2fVar.f0[3].P(false, 0.0f);
                                    q2fVar.a.d();
                                }
                            }
                            EditTextBoldCursor editTextBoldCursor22 = q2fVar.n;
                            editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                            q2fVar.P = false;
                            break;
                        case 4:
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(q2fVar.getParentActivity());
                            alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                            alertDialog$Builder2.j(ki6.M0(2131745679, null), new j2f(q2fVar, (byte) 0));
                            String M02 = ki6.M0(2131745654, null);
                            ze zeVar2 = alertDialog$Builder2.a;
                            zeVar2.V = M02;
                            zeVar2.X = ki6.M0(2131745635, null);
                            q2fVar.showDialog(zeVar2);
                            break;
                        default:
                            q2fVar.p0();
                            break;
                    }
                }
            });
            linearLayout.addView(this.K, nqh.t(36, 36, 16, 6, 0, 12, 0));
            this.n.addTextChangedListener(new p2f(this, b2));
            this.r.addView(linearLayout, nqh.e(-1, -2, 16));
            this.x.addView(this.r, nqh.o(-1, -2));
            h73 h73Var = new h73(context);
            this.e0 = h73Var;
            h73Var.setVisibility(8);
            pa1Var.addView(this.e0);
            zl6 zl6Var = new zl6((byte) 3, context, this);
            this.s = zl6Var;
            zl6Var.setTag(-33024);
            this.s.b(6, 1);
            for (hm2 hm2Var : this.s.f) {
                hm2Var.setShowSoftInputOnFocusCompat(!n0());
                hm2Var.addTextChangedListener(new ya2(this));
                hm2Var.setOnFocusChangeListener(new lu0(this, b7));
            }
            this.s.setVisibility(8);
            this.x.addView(this.s, nqh.t(-2, -2, 1, 0, 4, 0, 8));
            yka ykaVar = new yka(context, (g59) null);
            this.y = ykaVar;
            this.x.addView(ykaVar, nqh.o(-1, -2));
            this.x.addView(this.e, nqh.o(-1, 50));
            if (b3 == 4) {
                TextView m03 = m0(context);
                this.f = m03;
                m03.setText(ki6.M0(2131745637, null));
                this.x.addView(this.f, nqh.o(-1, 50));
                final byte b9 = 4;
                this.f.setOnClickListener(new View.OnClickListener(this) { // from class: h2f
                    public final /* synthetic */ q2f b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b9;
                        byte b62 = 1;
                        q2f q2fVar = this.b;
                        switch (b52) {
                            case 0:
                                byte b72 = q2fVar.R;
                                if (b72 != 0) {
                                    if (b72 != 3) {
                                        if (b72 == 2) {
                                            q2fVar.I0();
                                            break;
                                        }
                                    } else {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(q2fVar.getParentActivity());
                                        String M0 = ki6.M0(2131742161, null);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.X = M0;
                                        zeVar.V = ki6.M0(2131742162, null);
                                        alertDialog$Builder.j(ki6.M0(2131742163, null), new j2f(q2fVar, (byte) 1));
                                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                        q2fVar.showDialog(zeVar);
                                        TextView textView32 = (TextView) zeVar.d(-1);
                                        if (textView32 != null) {
                                            cke.X(textView32, aje.k7, null);
                                            break;
                                        }
                                    }
                                } else {
                                    q2fVar.F0();
                                    tod todVar = new tod();
                                    todVar.code = q2fVar.d0;
                                    q2fVar.getConnectionsManager().sendRequest(todVar, new k2f(q2fVar, b62));
                                    break;
                                }
                                break;
                            case 1:
                                if (q2fVar.R == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.a0 = true;
                                    twoStepVerificationActivity.H = q2fVar.X;
                                    twoStepVerificationActivity.I = false;
                                    twoStepVerificationActivity.b0 = q2fVar.M;
                                    q2fVar.presentFragment(twoStepVerificationActivity, true);
                                    tc6 tc6Var = q2fVar.j0;
                                    if (tc6Var != null) {
                                        nm.h3(tc6Var);
                                        q2fVar.j0 = null;
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                q2fVar.K0();
                                break;
                            case 3:
                                byte b82 = q2fVar.R;
                                q2fVar.P = true;
                                TransformationMethod transformationMethod = q2fVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor2 = q2fVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    cke.s(q2fVar.K, aje.Ie, null, PorterDuff.Mode.MULTIPLY);
                                    if (b82 == 0 && q2fVar.n.length() > 0 && q2fVar.n.hasFocus()) {
                                        q2fVar.f0[3].L(-1);
                                        pa9 animatedDrawable = q2fVar.a.getAnimatedDrawable();
                                        pa9 pa9Var = q2fVar.f0[3];
                                        if (animatedDrawable != pa9Var) {
                                            q2fVar.a.setAnimation(pa9Var);
                                            q2fVar.f0[3].J(18, false, false);
                                        }
                                        q2fVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor2.setTransformationMethod(null);
                                    cke.s(q2fVar.K, aje.Je, null, PorterDuff.Mode.MULTIPLY);
                                    if (b82 == 0 && q2fVar.n.length() > 0 && q2fVar.n.hasFocus()) {
                                        q2fVar.f0[3].L(18);
                                        pa9 animatedDrawable2 = q2fVar.a.getAnimatedDrawable();
                                        pa9 pa9Var2 = q2fVar.f0[3];
                                        if (animatedDrawable2 != pa9Var2) {
                                            q2fVar.a.setAnimation(pa9Var2);
                                        }
                                        q2fVar.f0[3].P(false, 0.0f);
                                        q2fVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor22 = q2fVar.n;
                                editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                                q2fVar.P = false;
                                break;
                            case 4:
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(q2fVar.getParentActivity());
                                alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                                alertDialog$Builder2.j(ki6.M0(2131745679, null), new j2f(q2fVar, (byte) 0));
                                String M02 = ki6.M0(2131745654, null);
                                ze zeVar2 = alertDialog$Builder2.a;
                                zeVar2.V = M02;
                                zeVar2.X = ki6.M0(2131745635, null);
                                q2fVar.showDialog(zeVar2);
                                break;
                            default:
                                q2fVar.p0();
                                break;
                        }
                    }
                });
            }
            this.x.addView(this.h, nqh.o(-1, 50));
            this.fragmentView = pa1Var;
        }
        cke.h(aje.U6, null, this.fragmentView);
        switch (b3) {
            case 0:
            case 1:
                if (this.X.has_password) {
                    this.simpleActionBar.setTitle(ki6.M0(2131746775, null));
                    this.c.setText(ki6.M0(2131746775, null));
                } else {
                    String M0 = ki6.M0(b3 == 0 ? 2131751628 : 2131745977, null);
                    this.simpleActionBar.setTitle(M0);
                    this.c.setText(M0);
                }
                if (!TextUtils.isEmpty(this.d0)) {
                    this.h.setVisibility(0);
                    this.h.setText(ki6.M0(2131742163, null));
                }
                this.n.setHint(ki6.M0(b3 == 0 ? 2131751039 : 2131745977, null));
                this.n.setContentDescription(ki6.M0(b3 == 0 ? 2131751039 : 2131745977, null));
                this.n.setImeOptions(268435461);
                this.n.setInputType(yv7.M1);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                this.L = b3 == 0;
                nm.Y3(this.K, false, 0.1f, true, false);
                pa9[] pa9VarArr = new pa9[7];
                this.f0 = pa9VarArr;
                pa9VarArr[0] = new pa9(R.raw.tsv_setup_monkey_idle1, nm.M(120.0f), nm.M(120.0f), true, null);
                this.f0[1] = new pa9(R.raw.tsv_setup_monkey_idle2, nm.M(120.0f), nm.M(120.0f), true, null);
                this.f0[c] = new pa9(R.raw.tsv_monkey_close, nm.M(120.0f), nm.M(120.0f), true, null);
                this.f0[3] = new pa9(R.raw.tsv_setup_monkey_peek, nm.M(120.0f), nm.M(120.0f), true, null);
                this.f0[4] = new pa9(R.raw.tsv_setup_monkey_close_and_peek_to_idle, nm.M(120.0f), nm.M(120.0f), true, null);
                this.f0[5] = new pa9(R.raw.tsv_setup_monkey_close_and_peek, nm.M(120.0f), nm.M(120.0f), true, null);
                this.f0[6] = new pa9(R.raw.tsv_setup_monkey_tracking, nm.M(120.0f), nm.M(120.0f), true, null);
                pa9 pa9Var = this.f0[6];
                pa9Var.h = true;
                pa9Var.L(19);
                this.f0[c].O(97, this.i0);
                N0(true);
                if (b3 == 1) {
                    i2f i2fVar = this.g0;
                    if (i2fVar != null) {
                        nm.r(i2fVar);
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
                this.simpleActionBar.setTitle(ki6.M0(2131747009, null));
                this.h.setVisibility(0);
                this.h.setText(ki6.M0(2131742163, null));
                this.c.setText(ki6.M0(2131747009, null));
                this.d.setText(ki6.M0(2131747008, null));
                this.d.setVisibility(0);
                this.n.setHint(ki6.M0(2131747007, null));
                this.n.setContentDescription(ki6.M0(2131747007, null));
                this.n.setImeOptions(268435461);
                this.a.f(R.raw.tsv_setup_hint, yv7.E1, yv7.E1, null);
                this.a.d();
                break;
            case 3:
                this.simpleActionBar.setTitle(ki6.M0(2131745908, null));
                if (!this.c0) {
                    this.h.setText(ki6.M0(2131742163, null));
                }
                this.c.setText(ki6.M0(2131745908, null));
                this.d.setText(ki6.M0(2131745909, null));
                this.d.setVisibility(0);
                this.n.setHint(ki6.M0(2131746941, null));
                this.n.setContentDescription(ki6.M0(2131746941, null));
                this.n.setImeOptions(268435461);
                this.n.setInputType(33);
                this.a.f(R.raw.tsv_setup_email_sent, yv7.E1, yv7.E1, null);
                this.a.d();
                break;
            case 4:
                this.simpleActionBar.setTitle(ki6.M0(2131747002, null));
                this.c.setText(ki6.M0(2131747002, null));
                this.e0.setVisibility(0);
                this.r.setVisibility(8);
                String str = this.X.email_unconfirmed_pattern;
                String str2 = str != null ? str : "";
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str2);
                int indexOf = str2.indexOf(42);
                int lastIndexOf = str2.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    she sheVar = new she();
                    sheVar.a |= 256;
                    sheVar.b = indexOf;
                    int i4 = lastIndexOf + 1;
                    sheVar.c = i4;
                    valueOf.setSpan(new the(sheVar, 0), indexOf, i4, 0);
                }
                this.d.setText(nm.n0(ki6.M0(2131745641, null), valueOf));
                this.d.setVisibility(0);
                this.s.setVisibility(0);
                this.a.f(R.raw.tsv_setup_mail, yv7.E1, yv7.E1, null);
                this.a.d();
                break;
            case 5:
                this.simpleActionBar.setTitle(ki6.M0(2131743068, null));
                this.c.setText(ki6.M0(2131743068, null));
                this.r.setVisibility(8);
                this.e0.setVisibility(0);
                vxa vxaVar2 = this.d;
                String str3 = this.X.email_unconfirmed_pattern;
                vxaVar2.setText(ki6.a0("EmailPasswordConfirmText2", null, 2131751122, str3 != null ? str3 : ""));
                this.d.setVisibility(0);
                this.h.setVisibility(0);
                this.h.setText(ki6.M0(2131745682, null));
                final byte b10 = 5;
                this.h.setOnClickListener(new View.OnClickListener(this) { // from class: h2f
                    public final /* synthetic */ q2f b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b10;
                        byte b62 = 1;
                        q2f q2fVar = this.b;
                        switch (b52) {
                            case 0:
                                byte b72 = q2fVar.R;
                                if (b72 != 0) {
                                    if (b72 != 3) {
                                        if (b72 == 2) {
                                            q2fVar.I0();
                                            break;
                                        }
                                    } else {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(q2fVar.getParentActivity());
                                        String M02 = ki6.M0(2131742161, null);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.X = M02;
                                        zeVar.V = ki6.M0(2131742162, null);
                                        alertDialog$Builder.j(ki6.M0(2131742163, null), new j2f(q2fVar, (byte) 1));
                                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                        q2fVar.showDialog(zeVar);
                                        TextView textView32 = (TextView) zeVar.d(-1);
                                        if (textView32 != null) {
                                            cke.X(textView32, aje.k7, null);
                                            break;
                                        }
                                    }
                                } else {
                                    q2fVar.F0();
                                    tod todVar = new tod();
                                    todVar.code = q2fVar.d0;
                                    q2fVar.getConnectionsManager().sendRequest(todVar, new k2f(q2fVar, b62));
                                    break;
                                }
                                break;
                            case 1:
                                if (q2fVar.R == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.a0 = true;
                                    twoStepVerificationActivity.H = q2fVar.X;
                                    twoStepVerificationActivity.I = false;
                                    twoStepVerificationActivity.b0 = q2fVar.M;
                                    q2fVar.presentFragment(twoStepVerificationActivity, true);
                                    tc6 tc6Var = q2fVar.j0;
                                    if (tc6Var != null) {
                                        nm.h3(tc6Var);
                                        q2fVar.j0 = null;
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                q2fVar.K0();
                                break;
                            case 3:
                                byte b82 = q2fVar.R;
                                q2fVar.P = true;
                                TransformationMethod transformationMethod = q2fVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor22 = q2fVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor22.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    cke.s(q2fVar.K, aje.Ie, null, PorterDuff.Mode.MULTIPLY);
                                    if (b82 == 0 && q2fVar.n.length() > 0 && q2fVar.n.hasFocus()) {
                                        q2fVar.f0[3].L(-1);
                                        pa9 animatedDrawable = q2fVar.a.getAnimatedDrawable();
                                        pa9 pa9Var2 = q2fVar.f0[3];
                                        if (animatedDrawable != pa9Var2) {
                                            q2fVar.a.setAnimation(pa9Var2);
                                            q2fVar.f0[3].J(18, false, false);
                                        }
                                        q2fVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor22.setTransformationMethod(null);
                                    cke.s(q2fVar.K, aje.Je, null, PorterDuff.Mode.MULTIPLY);
                                    if (b82 == 0 && q2fVar.n.length() > 0 && q2fVar.n.hasFocus()) {
                                        q2fVar.f0[3].L(18);
                                        pa9 animatedDrawable2 = q2fVar.a.getAnimatedDrawable();
                                        pa9 pa9Var22 = q2fVar.f0[3];
                                        if (animatedDrawable2 != pa9Var22) {
                                            q2fVar.a.setAnimation(pa9Var22);
                                        }
                                        q2fVar.f0[3].P(false, 0.0f);
                                        q2fVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor222 = q2fVar.n;
                                editTextBoldCursor222.setSelection(editTextBoldCursor222.length());
                                q2fVar.P = false;
                                break;
                            case 4:
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(q2fVar.getParentActivity());
                                alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                                alertDialog$Builder2.j(ki6.M0(2131745679, null), new j2f(q2fVar, (byte) 0));
                                String M022 = ki6.M0(2131745654, null);
                                ze zeVar2 = alertDialog$Builder2.a;
                                zeVar2.V = M022;
                                zeVar2.X = ki6.M0(2131745635, null);
                                q2fVar.showDialog(zeVar2);
                                break;
                            default:
                                q2fVar.p0();
                                break;
                        }
                    }
                });
                this.s.setVisibility(0);
                this.a.f(R.raw.tsv_setup_mail, yv7.E1, yv7.E1, null);
                this.a.d();
                break;
            case 6:
                this.c.setText(ki6.M0(2131743380, null));
                this.d.setText(ki6.M0(2131745104, null));
                this.b.setText(ki6.M0(2131743382, null));
                this.d.setVisibility(0);
                this.a.f(R.raw.tsv_setup_intro, yv7.V1, yv7.V1, null);
                this.a.d();
                break;
            case 7:
                this.c.setText(ki6.M0(2131743384, null));
                this.d.setText(ki6.M0(2131743383, null));
                if (this.b0) {
                    this.b.setText(ki6.M0(2131743386, null));
                } else {
                    boolean z = this.N;
                    TextView textView4 = this.b;
                    if (z) {
                        textView4.setText(ki6.M0(2131751694, null));
                    } else {
                        textView4.setText(ki6.M0(2131743385, null));
                    }
                }
                this.d.setVisibility(0);
                this.a.f(R.raw.wallet_allset, yv7.p2, yv7.p2, null);
                this.a.d();
                break;
            case 8:
                this.simpleActionBar.setTitle(ki6.M0(2131746781, null));
                this.c.setText(ki6.M0(2131746781, null));
                this.d.setText(ki6.M0(2131752083, null));
                this.d.setVisibility(0);
                this.e.setText(ki6.M0(2131750509, null));
                this.e.setVisibility(0);
                this.n.setHint(ki6.M0(2131748365, null));
                this.n.setContentDescription(ki6.M0(2131748365, null));
                this.n.setImeOptions(268435462);
                this.n.setInputType(yv7.M1);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                this.a.f(R.raw.wallet_science, yv7.E1, yv7.E1, null);
                this.a.d();
                break;
            case 9:
                this.c.setText(ki6.M0(2131752082, null));
                this.d.setText(ki6.M0(2131752081, null));
                this.b.setText(ki6.M0(2131752084, null));
                this.d.setVisibility(0);
                this.a.f(R.raw.wallet_perfect, yv7.V1, yv7.V1, null);
                this.a.d();
                break;
        }
        EditTextBoldCursor editTextBoldCursor3 = this.n;
        if (editTextBoldCursor3 != null) {
            editTextBoldCursor3.addTextChangedListener(new p2f(this, b));
        }
        R0();
        mta mtaVar = this.simpleActionBar;
        if (mtaVar != null) {
            mtaVar.setTitlesAlpha(0.0f);
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        if (this.M < 0 || this.parentLayout.getFragmentStack().size() != 1) {
            super.finishFragment();
            return;
        }
        Bundle m = du2.m("afterSignup", true);
        dq6 dq6Var = new dq6();
        dq6Var.B0(m);
        presentFragment(dq6Var, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final q6a getScrollViewForSimpleGlass() {
        return this.w;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.n, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.B6));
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
            zl6 zl6Var = this.s;
            hm2[] hm2VarArr = zl6Var.f;
            if (i >= hm2VarArr.length) {
                zl6Var.postDelayed(new joe((Object) this, (Object) runnable, (byte) 18), (hm2VarArr.length * 75) + 350);
                return;
            } else {
                hm2 hm2Var = hm2VarArr[i];
                hm2Var.postDelayed(new i78(hm2Var, (byte) 1), i * 75);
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
                sa9 sa9Var = this.a;
                Point point = nm.q;
                sa9Var.setVisibility(point.x > point.y ? 8 : 0);
            }
        }
        h73 h73Var = this.e0;
        if (h73Var != null) {
            h73Var.setVisibility(n0() ? 0 : 8);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.Q = false;
        i2f i2fVar = this.g0;
        if (i2fVar != null) {
            nm.r(i2fVar);
            this.g0 = null;
        }
        if (this.f0 != null) {
            int i = 0;
            while (true) {
                pa9[] pa9VarArr = this.f0;
                if (i >= pa9VarArr.length) {
                    break;
                }
                pa9VarArr[i].y(false);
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
                nm.i3(new i2f(this, (byte) 0), 200L);
            }
            zl6 zl6Var = this.s;
            if (zl6Var == null || zl6Var.getVisibility() != 0) {
                return;
            }
            nm.i3(new i2f(this, (byte) 1), 200L);
        }
    }

    public final void p0() {
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new tld(), new ag1((byte) 2));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(2131745681, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.X = M0;
        zeVar.V = ki6.M0(2131743380, null);
        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
        showDialog(zeVar);
    }

    public final /* synthetic */ void q0() {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        yv7.f(this.currentAccount).k(yv7.r0, new Object[0]);
        finishFragment();
    }

    public final void r0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            p3d p3dVar = (p3d) tLObject;
            this.X = p3dVar;
            if (!TwoStepVerificationActivity.j0(p3dVar, false)) {
                qk.u0(getParentActivity(), ki6.M0(2131743269, null), true);
                return;
            }
            this.W = !TextUtils.isEmpty(this.X.email_unconfirmed_pattern);
            TwoStepVerificationActivity.n0(this.X);
            if (!this.V && this.b0) {
                p3d p3dVar2 = this.X;
                if (p3dVar2.has_password) {
                    vhc vhcVar = p3dVar2.current_algo;
                    umc umcVar = p3dVar2.new_secure_algo;
                    byte[] bArr = p3dVar2.secure_random;
                    String str = p3dVar2.has_recovery ? "1" : null;
                    String str2 = p3dVar2.hint;
                    if (str2 == null) {
                        str2 = "";
                    }
                    if (!this.W && vhcVar != null) {
                        yv7.f(this.currentAccount).k(yv7.r0, null, vhcVar, umcVar, bArr, str, str2, null, null);
                        finishFragment();
                    }
                }
            }
            if (this.Q) {
                E0();
                K0();
            }
            yv7.f(this.currentAccount).k(yv7.s0, this.X);
        }
    }

    public final /* synthetic */ void s0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            p3d p3dVar = (p3d) tLObject;
            this.X = p3dVar;
            TwoStepVerificationActivity.n0(p3dVar);
            yv7.f(this.currentAccount).k(yv7.s0, this.X);
            K0();
        }
    }

    public final void t0(TLRPC.TL_error tL_error) {
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new wkd(), new k2f(this, (byte) 4), 8);
            return;
        }
        E0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            this.d.setText(ki6.M0(2131752080, null));
            cke.X(this.d, aje.j7, null);
            H0(true);
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            O0(ki6.M0(R.string.AppName, null), tL_error.text);
        } else {
            int intValue = Utilities.A(tL_error.text).intValue();
            O0(ki6.M0(R.string.AppName, null), ki6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? ki6.G(intValue, "Seconds", new Object[0]) : ki6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    public final void u0(byte[] bArr) {
        xkd xkdVar = new xkd();
        vhc vhcVar = this.X.current_algo;
        byte[] c = vhcVar instanceof whc ? qwh.c(bArr, (whc) vhcVar) : null;
        ata ataVar = new ata(this, c, (byte) 24);
        p3d p3dVar = this.X;
        vhc vhcVar2 = p3dVar.current_algo;
        if (!(vhcVar2 instanceof whc)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            ataVar.run(null, tL_error);
            return;
        }
        y2c d = qwh.d(c, p3dVar.srp_id, p3dVar.srp_B, (whc) vhcVar2);
        xkdVar.password = d;
        if (d != null) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(xkdVar, ataVar, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "ALGO_INVALID";
        ataVar.run(null, tL_error2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(String str) {
        q2f q2fVar = new q2f(this.currentAccount, 0, this.X);
        q2fVar.N = this.N;
        q2fVar.O.addAll(this.O);
        q2fVar.O.add(this);
        q2fVar.d0 = str;
        q2fVar.M = this.M;
        presentFragment(q2fVar, true);
    }

    public final void w0() {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        yv7 f = yv7.f(this.currentAccount);
        byte[] bArr = this.Y;
        p3d p3dVar = this.X;
        f.k(yv7.r0, bArr, p3dVar.new_algo, p3dVar.new_secure_algo, p3dVar.secure_random, this.U, this.T, null, this.S);
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        p3d p3dVar2 = this.X;
        p3dVar2.has_password = true;
        p3dVar2.has_recovery = true;
        p3dVar2.email_unconfirmed_pattern = "";
        twoStepVerificationActivity.I0(p3dVar2, this.Y, this.Z, this.a0);
        twoStepVerificationActivity.b0 = this.M;
        presentFragment(twoStepVerificationActivity, true);
        yv7.f(this.currentAccount).k(yv7.s0, this.X);
        tc6 tc6Var = this.j0;
        if (tc6Var != null) {
            nm.h3(tc6Var);
            this.j0 = null;
        }
    }

    public final void x0() {
        byte b = 3;
        if (this.X.has_password) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(ki6.M0(2131747396, null), new j2f(this, b));
            boolean z = this.X.has_recovery;
            ze zeVar = alertDialog$Builder.a;
            if (z) {
                zeVar.X = ki6.M0(2131742160, null);
            } else {
                zeVar.X = ki6.M0(2131742159, null);
            }
            zeVar.V = ki6.M0(2131742144, null);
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
        p3d p3dVar = this.X;
        p3dVar.has_password = true;
        p3dVar.has_recovery = true;
        p3dVar.email_unconfirmed_pattern = "";
        q2f q2fVar = new q2f(7, p3dVar);
        q2fVar.N = this.N;
        q2fVar.L0(this.Y, this.Z, this.a0, this.c0);
        q2fVar.O.addAll(arrayList);
        q2fVar.b0 = this.b0;
        q2fVar.M = this.M;
        presentFragment(q2fVar, true);
        yv7 f = yv7.f(this.currentAccount);
        byte[] bArr = this.Y;
        p3d p3dVar2 = this.X;
        f.k(yv7.r0, bArr, p3dVar2.new_algo, p3dVar2.new_secure_algo, p3dVar2.secure_random, this.U, this.T, null, this.S);
        yv7.f(this.currentAccount).k(yv7.s0, this.X);
    }

    public final void y0(TLRPC.TL_error tL_error) {
        E0();
        if (tL_error == null) {
            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
            p3d p3dVar = this.X;
            p3dVar.has_recovery = false;
            p3dVar.email_unconfirmed_pattern = "";
            twoStepVerificationActivity.I0(p3dVar, this.Y, this.Z, this.a0);
            twoStepVerificationActivity.b0 = this.M;
            presentFragment(twoStepVerificationActivity, true);
            yv7.f(this.currentAccount).k(yv7.t0, new Object[0]);
            tc6 tc6Var = this.j0;
            if (tc6Var != null) {
                nm.h3(tc6Var);
                this.j0 = null;
            }
        }
    }

    public final /* synthetic */ void z0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        if (tL_error == null) {
            p3d p3dVar = (p3d) tLObject;
            this.X = p3dVar;
            TwoStepVerificationActivity.n0(p3dVar);
            M0(z);
            yv7.f(this.currentAccount).k(yv7.s0, this.X);
        }
    }

    public void J0() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public q2f(int i, p3d p3dVar) {
        super(null);
        this.L = false;
        this.M = -1;
        this.O = new ArrayList();
        this.Y = new byte[0];
        this.h0 = new i2f(this, (byte) 2);
        this.i0 = new i2f(this, (byte) 3);
        this.R = i;
        this.X = p3dVar;
        if (p3dVar == null && (i == 6 || i == 8)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new wkd(), new k2f(this, (byte) 0), 10);
        } else {
            this.W = !TextUtils.isEmpty(p3dVar.email_unconfirmed_pattern);
        }
    }
}
