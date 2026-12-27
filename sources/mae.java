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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class mae extends e {
    public r3b H;
    public ValueAnimator I;
    public boolean J;
    public e7 K;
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
    public TL_account.Password X;
    public byte[] Y;
    public long Z;
    public ti9 a;
    public byte[] a0;
    public TextView b;
    public boolean b0;
    public TextView c;
    public boolean c0;
    public y7b d;
    public String d0;
    public TextView e;
    public ca3 e0;
    public TextView f;
    public qi9[] f0;
    public dae g0;
    public TextView h;
    public final Runnable h0;
    public final Runnable i0;
    public vi6 j0;
    public EditTextBoldCursor n;
    public FrameLayout r;
    public es6 s;
    public mfa w;
    public t1 x;
    public iua y;

    /* JADX WARN: Multi-variable type inference failed */
    public mae(int i, int i2, TL_account.Password password) {
        super(null);
        this.L = false;
        this.M = -1;
        this.O = new ArrayList();
        this.Y = new byte[0];
        this.h0 = new dae(this, (byte) 8);
        this.i0 = new dae(this, (byte) 0);
        this.currentAccount = i;
        this.R = i2;
        this.X = password;
        this.W = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
        if (this.X == null) {
            if (i2 == 6 || i2 == 8) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new hrc(), new fae(this, (byte) 0), 10);
            }
        }
    }

    public static TextView m0(Context context) {
        TextView k = dd9.k(context, 1, 16.0f);
        k.setGravity((oo6.a0 ? 5 : 3) | 16);
        k.setPadding(an.M(21.0f), 0, an.M(21.0f), 0);
        k.setSingleLine(true);
        k.setEllipsize(TextUtils.TruncateAt.END);
        hrd.X(k, fqd.k6, null);
        k.setBackground(fqd.L0(false));
        return k;
    }

    public final void A0(byte[] bArr) {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        TL_account.Password password = this.X;
        password.has_password = true;
        if (!password.has_recovery) {
            password.has_recovery = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
        }
        TL_account.Password password2 = this.X;
        if (bArr == null) {
            bArr = this.Y;
        }
        twoStepVerificationActivity.I0(password2, bArr, this.Z, this.a0);
        twoStepVerificationActivity.b0 = this.M;
        presentFragment(twoStepVerificationActivity, true);
        q28.f(this.currentAccount).k(q28.s0, this.X);
        vi6 vi6Var = this.j0;
        if (vi6Var != null) {
            an.h3(vi6Var);
            this.j0 = null;
        }
    }

    public final void B0(TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        TL_account.Password password;
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new hrc(), new ob1((byte) 11, this, z), 8);
            return;
        }
        E0();
        int i = q28.r0;
        ArrayList arrayList = this.O;
        if (tL_error != null) {
            if (!"EMAIL_UNCONFIRMED".equals(tL_error.text) && !tL_error.text.startsWith("EMAIL_UNCONFIRMED_")) {
                if ("EMAIL_INVALID".equals(tL_error.text)) {
                    O0(oo6.M0(R.string.AppName, null), oo6.M0(2131747010, null));
                    return;
                }
                if ("EMAIL_NOT_ALLOWED".equals(tL_error.text)) {
                    O0(oo6.M0(R.string.AppName, null), oo6.M0(2131751123, null));
                    return;
                } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                    O0(oo6.M0(R.string.AppName, null), tL_error.text);
                    return;
                } else {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    O0(oo6.M0(R.string.AppName, null), oo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? oo6.G(intValue, "Seconds", new Object[0]) : oo6.G(intValue / 60, "Minutes", new Object[0])));
                    return;
                }
            }
            q28.f(this.currentAccount).k(i, new Object[0]);
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((e) arrayList.get(i2)).removeSelfFromStack();
            }
            q28 f = q28.f(this.currentAccount);
            f5c f5cVar = passwordinputsettings.new_algo;
            TL_account.Password password2 = this.X;
            o6c o6cVar = password2.new_secure_algo;
            byte[] bArr2 = password2.secure_random;
            String str2 = this.U;
            f.k(i, bArr, f5cVar, o6cVar, bArr2, str2, this.T, str2, this.S);
            TL_account.Password password3 = this.X;
            password3.email_unconfirmed_pattern = this.U;
            mae maeVar = new mae(5, password3);
            maeVar.N = this.N;
            maeVar.L0(bArr != null ? bArr : this.Y, this.Z, this.a0, this.c0);
            maeVar.b0 = this.b0;
            maeVar.M = this.M;
            presentFragment(maeVar, true);
            return;
        }
        if ((tLObject instanceof TLRPC.TL_boolTrue) || (tLObject instanceof TLRPC.auth_Authorization)) {
            getMessagesController().C4(0L, "VALIDATE_PASSWORD");
            int i3 = q28.s0;
            if (z) {
                int size2 = arrayList.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    ((e) arrayList.get(i4)).removeSelfFromStack();
                }
                q28.f(this.currentAccount).k(q28.t0, new Object[0]);
                q28.f(this.currentAccount).k(i3, new Object[0]);
                finishFragment();
                return;
            }
            if (getParentActivity() != null) {
                if (this.X.has_password) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder.j(oo6.M0(2131747396, null), new m5a((Object) this, (Object) bArr, (byte) 23));
                    df dfVar = alertDialog$Builder.a;
                    if (str == null && (password = this.X) != null && password.has_password) {
                        dfVar.X = oo6.M0(2131742159, null);
                    } else {
                        dfVar.X = oo6.M0(2131742150, null);
                    }
                    dfVar.V = oo6.M0(2131742144, null);
                    Dialog showDialog = showDialog(dfVar);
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
                TL_account.Password password4 = this.X;
                password4.has_password = true;
                if (!password4.has_recovery) {
                    password4.has_recovery = !TextUtils.isEmpty(password4.email_unconfirmed_pattern);
                }
                if (this.b0) {
                    q28.f(this.currentAccount).k(i, new Object[0]);
                }
                mae maeVar2 = new mae(7, this.X);
                maeVar2.N = this.N;
                maeVar2.L0(bArr != null ? bArr : this.Y, this.Z, this.a0, this.c0);
                maeVar2.b0 = this.b0;
                maeVar2.M = this.M;
                presentFragment(maeVar2, true);
                q28.f(this.currentAccount).k(i3, this.X);
            }
        }
    }

    public final void C0(TLMethod tLMethod, boolean z, String str, TL_account.passwordInputSettings passwordinputsettings) {
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        if (tLMethod instanceof vtc) {
            vtc vtcVar = (vtc) tLMethod;
            if (vtcVar.password == null) {
                TL_account.Password password = this.X;
                f5c f5cVar = password.current_algo;
                vtcVar.password = f5cVar instanceof g5c ? o4h.d(this.Y, password.srp_id, password.srp_B, (g5c) f5cVar) : null;
            }
        }
        if (z || str == null) {
            bArr = null;
            bArr2 = null;
        } else {
            byte[] k1 = an.k1(str);
            f5c f5cVar2 = this.X.new_algo;
            if (f5cVar2 instanceof g5c) {
                bArr2 = k1;
                bArr = o4h.c(k1, (g5c) f5cVar2);
            } else {
                bArr2 = k1;
                bArr = null;
            }
        }
        nk2 nk2Var = new nk2((Object) this, z, (Object) bArr, (Object) str, (Object) passwordinputsettings, (byte) 6);
        if (z) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, nk2Var, 10);
            return;
        }
        if (str != null && (bArr3 = this.a0) != null && bArr3.length == 32) {
            o6c o6cVar = this.X.new_secure_algo;
            if (o6cVar instanceof p6c) {
                p6c p6cVar = (p6c) o6cVar;
                byte[] m = Utilities.m(bArr2, p6cVar.salt);
                byte[] bArr4 = new byte[32];
                System.arraycopy(m, 0, bArr4, 0, 32);
                byte[] bArr5 = new byte[16];
                System.arraycopy(m, 32, bArr5, 0, 16);
                byte[] bArr6 = new byte[32];
                System.arraycopy(this.a0, 0, bArr6, 0, 32);
                Utilities.b(bArr6, bArr4, bArr5, 0, 32, 0, 1);
                y6c y6cVar = new y6c();
                passwordinputsettings.new_secure_settings = y6cVar;
                y6cVar.secure_algo = p6cVar;
                y6cVar.secure_secret = bArr6;
                y6cVar.secure_secret_id = this.Z;
                passwordinputsettings.flags |= 4;
            }
        }
        f5c f5cVar3 = this.X.new_algo;
        if (!(f5cVar3 instanceof g5c)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            nk2Var.run(null, tL_error);
            return;
        }
        if (str != null) {
            byte[] b = o4h.b(bArr2, (g5c) f5cVar3);
            passwordinputsettings.new_password_hash = b;
            if (b == null) {
                TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                tL_error2.text = "ALGO_INVALID";
                nk2Var.run(null, tL_error2);
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, nk2Var, 10);
    }

    public final /* synthetic */ void D0(ValueAnimator valueAnimator) {
        this.simpleActionBar.setTitlesAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void E0() {
        r3b r3bVar = this.H;
        if (r3bVar != null) {
            r3bVar.b(false);
        }
    }

    public final void F0() {
        r3b r3bVar;
        if (getParentActivity() == null || getParentActivity().isFinishing() || (r3bVar = this.H) == null) {
            return;
        }
        r3bVar.b(true);
    }

    public final void G0() {
        for (vo2 vo2Var : this.s.f) {
            vo2Var.setText("");
            vo2Var.B(1.0f);
        }
        this.s.f[0].requestFocus();
        an.F3(8.0f, this.s, new dae(this, (byte) 5));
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
        an.F3(5.0f, this.r, null);
    }

    public final void I0() {
        TL_account.Password password = this.X;
        if (password.has_recovery) {
            this.U = "";
            M0(false);
            return;
        }
        mae maeVar = new mae(this.currentAccount, 3, password);
        maeVar.N = this.N;
        maeVar.L0(this.Y, this.Z, this.a0, this.c0);
        maeVar.S = this.S;
        maeVar.T = this.T;
        ArrayList arrayList = this.O;
        ArrayList arrayList2 = maeVar.O;
        arrayList2.addAll(arrayList);
        arrayList2.add(this);
        maeVar.b0 = this.b0;
        maeVar.M = this.M;
        presentFragment(maeVar);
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
                        mae maeVar = new mae(this.currentAccount, this.R == 0 ? (byte) 1 : (byte) 2, this.X);
                        maeVar.N = this.N;
                        maeVar.S = this.n.getText().toString();
                        maeVar.L0(this.Y, this.Z, this.a0, this.c0);
                        maeVar.d0 = this.d0;
                        maeVar.O.addAll(this.O);
                        maeVar.O.add(this);
                        maeVar.b0 = this.b0;
                        maeVar.M = this.M;
                        presentFragment(maeVar);
                        break;
                    } else {
                        an.F3(5.0f, this.r, null);
                        try {
                            this.r.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        try {
                            Toast.makeText(getParentActivity(), oo6.M0(2131747011, null), 0).show();
                            break;
                        } catch (Exception e) {
                            lk4.g(e, true);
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
                            Toast.makeText(getParentActivity(), oo6.M0(2131747013, null), 0).show();
                        } catch (Exception e2) {
                            lk4.g(e2, true);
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
                    bvc bvcVar = new bvc();
                    bvcVar.code = code;
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(bvcVar, new z2b(this, code, (byte) 23), 10);
                    break;
                case 5:
                    eqc eqcVar = new eqc();
                    eqcVar.code = this.s.getCode();
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(eqcVar, new fae(this, r1), 10);
                    F0();
                    break;
                case 6:
                    TL_account.Password password = this.X;
                    if (password != null) {
                        mae maeVar2 = new mae(this.currentAccount, 0, password);
                        maeVar2.N = this.N;
                        maeVar2.b0 = this.b0;
                        maeVar2.M = this.M;
                        presentFragment(maeVar2, true);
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
                            vi6 vi6Var = this.j0;
                            if (vi6Var != null) {
                                an.h3(vi6Var);
                                this.j0 = null;
                                break;
                            }
                        } else {
                            Bundle m = rw2.m("afterSignup", true);
                            jw6 jw6Var = new jw6();
                            jw6Var.B0(m);
                            presentFragment(jw6Var, true);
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
                            byte[] k1 = an.k1(obj3);
                            F0();
                            Utilities.e.b(new gae(this, k1, b));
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
        TL_account.Password password;
        vtc vtcVar;
        byte b = 3;
        if (z && this.W && this.X.has_password) {
            F0();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new ypc(), new fae(this, b));
            return;
        }
        String str = this.S;
        TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
        String str2 = "";
        if (z) {
            aee.h(this.currentAccount).t();
            this.a0 = null;
            if (this.W) {
                passwordinputsettings.flags = 2;
                passwordinputsettings.email = "";
            } else {
                passwordinputsettings.flags = 3;
                passwordinputsettings.hint = "";
                passwordinputsettings.new_password_hash = new byte[0];
                passwordinputsettings.new_algo = new h5c();
                passwordinputsettings.email = "";
            }
        } else {
            String str3 = this.T;
            if (str3 == null && (password = this.X) != null) {
                str3 = password.hint;
                this.T = str3;
            }
            if (str3 == null) {
                this.T = "";
            } else {
                str2 = str3;
            }
            if (str != null) {
                passwordinputsettings.flags |= 1;
                passwordinputsettings.hint = str2;
                passwordinputsettings.new_algo = this.X.new_algo;
            }
            if (this.U.length() > 0) {
                passwordinputsettings.flags |= 2;
                passwordinputsettings.email = this.U.trim();
            }
        }
        if (this.d0 != null) {
            ivc ivcVar = new ivc();
            ivcVar.code = this.d0;
            ivcVar.new_settings = passwordinputsettings;
            vtcVar = ivcVar;
        } else {
            vtc vtcVar2 = new vtc();
            byte[] bArr = this.Y;
            if (bArr == null || bArr.length == 0 || (z && this.W)) {
                vtcVar2.password = new v2c();
            }
            vtcVar2.new_settings = passwordinputsettings;
            vtcVar = vtcVar2;
        }
        vtc vtcVar3 = vtcVar;
        F0();
        Utilities.e.b(new un7((Object) this, (Object) vtcVar3, z, (Object) str, (Object) passwordinputsettings, (byte) 24));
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
        dae daeVar = this.g0;
        if (daeVar != null) {
            an.r(daeVar);
        }
        qi9 animatedDrawable = this.a.getAnimatedDrawable();
        if (!z) {
            qi9[] qi9VarArr = this.f0;
            if (animatedDrawable != qi9VarArr[0]) {
                if (animatedDrawable != qi9VarArr[1]) {
                    if (this.n.length() == 0) {
                        if (animatedDrawable != null) {
                        }
                    }
                    dae daeVar2 = new dae(this, (byte) 3);
                    this.g0 = daeVar2;
                    an.i3(daeVar2, Utilities.b.nextInt(2000) + 5000);
                }
            }
        }
        int nextInt = Utilities.b.nextInt() % 2;
        ti9 ti9Var = this.a;
        qi9[] qi9VarArr2 = this.f0;
        if (nextInt == 0) {
            ti9Var.setAnimation(qi9VarArr2[0]);
            this.f0[0].P(true, 0.0f);
        } else {
            ti9Var.setAnimation(qi9VarArr2[1]);
            this.f0[1].P(true, 0.0f);
        }
        if (!z) {
            this.a.d();
        }
        dae daeVar22 = new dae(this, (byte) 3);
        this.g0 = daeVar22;
        an.i3(daeVar22, Utilities.b.nextInt(2000) + 5000);
    }

    public final void O0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(oo6.M0(2131747396, null), null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = str;
        dfVar.X = str2;
        showDialog(dfVar);
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = oo6.M0(2131742294, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.G(this.M, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(oo6.M0(2131743382, null), null);
        alertDialog$Builder.g(oo6.M0(2131750512, null), new eae(this, (byte) 0));
        hrd.X((TextView) alertDialog$Builder.o().d(-2), fqd.k7, null);
    }

    public final void Q0() {
        if (this.c == null || this.simpleActionBar == null) {
            return;
        }
        boolean z = this.w.getScrollY() > this.c.getBottom() - an.M(8.0f);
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
            ofFloat.addUpdateListener(new zqb(this, (byte) 19));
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
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        char c;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new kae(this));
        final byte b = 1;
        final byte b2 = 0;
        byte b3 = this.R;
        if (b3 == 5) {
            this.simpleActionBar.E().a(0, R.drawable.ic_ab_other).g(1, oo6.M0(2131754943, null));
        }
        final byte b4 = 2;
        if (!o0()) {
            r3b D = this.simpleActionBar.D(2, oo6.M0(2131747819, null), null, null);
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
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: cae
            public final /* synthetic */ mae b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b2;
                byte b6 = 1;
                mae maeVar = this.b;
                switch (b5) {
                    case 0:
                        byte b7 = maeVar.R;
                        if (b7 != 0) {
                            if (b7 != 3) {
                                if (b7 == 2) {
                                    maeVar.I0();
                                    break;
                                }
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(maeVar.getParentActivity());
                                String M0 = oo6.M0(2131742161, null);
                                df dfVar = alertDialog$Builder.a;
                                dfVar.X = M0;
                                dfVar.V = oo6.M0(2131742162, null);
                                alertDialog$Builder.j(oo6.M0(2131742163, null), new eae(maeVar, (byte) 2));
                                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                                maeVar.showDialog(dfVar);
                                TextView textView = (TextView) dfVar.d(-1);
                                if (textView != null) {
                                    hrd.X(textView, fqd.k7, null);
                                    break;
                                }
                            }
                        } else {
                            maeVar.F0();
                            ivc ivcVar = new ivc();
                            ivcVar.code = maeVar.d0;
                            maeVar.getConnectionsManager().sendRequest(ivcVar, new fae(maeVar, b6));
                            break;
                        }
                        break;
                    case 1:
                        if (maeVar.R == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.a0 = true;
                            twoStepVerificationActivity.H = maeVar.X;
                            twoStepVerificationActivity.I = false;
                            twoStepVerificationActivity.b0 = maeVar.M;
                            maeVar.presentFragment(twoStepVerificationActivity, true);
                            vi6 vi6Var = maeVar.j0;
                            if (vi6Var != null) {
                                an.h3(vi6Var);
                                maeVar.j0 = null;
                                break;
                            }
                        }
                        break;
                    case 2:
                        maeVar.K0();
                        break;
                    case 3:
                        byte b8 = maeVar.R;
                        maeVar.P = true;
                        TransformationMethod transformationMethod = maeVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = maeVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            hrd.s(maeVar.K, fqd.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && maeVar.n.length() > 0 && maeVar.n.hasFocus()) {
                                maeVar.f0[3].L(-1);
                                qi9 animatedDrawable = maeVar.a.getAnimatedDrawable();
                                qi9 qi9Var = maeVar.f0[3];
                                if (animatedDrawable != qi9Var) {
                                    maeVar.a.setAnimation(qi9Var);
                                    maeVar.f0[3].J(18, false, false);
                                }
                                maeVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            hrd.s(maeVar.K, fqd.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && maeVar.n.length() > 0 && maeVar.n.hasFocus()) {
                                maeVar.f0[3].L(18);
                                qi9 animatedDrawable2 = maeVar.a.getAnimatedDrawable();
                                qi9 qi9Var2 = maeVar.f0[3];
                                if (animatedDrawable2 != qi9Var2) {
                                    maeVar.a.setAnimation(qi9Var2);
                                }
                                maeVar.f0[3].P(false, 0.0f);
                                maeVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = maeVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        maeVar.P = false;
                        break;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(maeVar.getParentActivity());
                        alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
                        alertDialog$Builder2.j(oo6.M0(2131745679, null), new eae(maeVar, (byte) 1));
                        String M02 = oo6.M0(2131745654, null);
                        df dfVar2 = alertDialog$Builder2.a;
                        dfVar2.V = M02;
                        dfVar2.X = oo6.M0(2131745635, null);
                        maeVar.showDialog(dfVar2);
                        break;
                    default:
                        maeVar.p0();
                        break;
                }
            }
        });
        ti9 ti9Var = new ti9(context);
        this.a = ti9Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        ti9Var.setScaleType(scaleType);
        this.a.setTag(-33024);
        if (b3 == 2 && an.Q1()) {
            this.a.setVisibility(8);
        } else if (!o0()) {
            ti9 ti9Var2 = this.a;
            Point point = an.q;
            ti9Var2.setVisibility(point.x > point.y ? 8 : 0);
        }
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTag(-33024);
        TextView textView2 = this.c;
        int i = fqd.A6;
        hrd.X(textView2, i, null);
        this.c.setGravity(1);
        this.c.setPadding(an.M(20.0f), 0, an.M(20.0f), 0);
        y7b y7bVar = new y7b(context);
        this.d = y7bVar;
        y7bVar.setTag(-33024);
        hrd.X(this.d, fqd.x6, null);
        this.d.setGravity(1);
        this.d.setLineSpacing(an.M(2.0f), 1.0f);
        this.d.setTextSize(1, 15.0f);
        this.d.setVisibility(8);
        this.d.setPadding(an.M(20.0f), 0, an.M(20.0f), 0);
        TextView m02 = m0(context);
        this.e = m02;
        m02.setVisibility(8);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: cae
            public final /* synthetic */ mae b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b;
                byte b6 = 1;
                mae maeVar = this.b;
                switch (b5) {
                    case 0:
                        byte b7 = maeVar.R;
                        if (b7 != 0) {
                            if (b7 != 3) {
                                if (b7 == 2) {
                                    maeVar.I0();
                                    break;
                                }
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(maeVar.getParentActivity());
                                String M0 = oo6.M0(2131742161, null);
                                df dfVar = alertDialog$Builder.a;
                                dfVar.X = M0;
                                dfVar.V = oo6.M0(2131742162, null);
                                alertDialog$Builder.j(oo6.M0(2131742163, null), new eae(maeVar, (byte) 2));
                                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                                maeVar.showDialog(dfVar);
                                TextView textView3 = (TextView) dfVar.d(-1);
                                if (textView3 != null) {
                                    hrd.X(textView3, fqd.k7, null);
                                    break;
                                }
                            }
                        } else {
                            maeVar.F0();
                            ivc ivcVar = new ivc();
                            ivcVar.code = maeVar.d0;
                            maeVar.getConnectionsManager().sendRequest(ivcVar, new fae(maeVar, b6));
                            break;
                        }
                        break;
                    case 1:
                        if (maeVar.R == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.a0 = true;
                            twoStepVerificationActivity.H = maeVar.X;
                            twoStepVerificationActivity.I = false;
                            twoStepVerificationActivity.b0 = maeVar.M;
                            maeVar.presentFragment(twoStepVerificationActivity, true);
                            vi6 vi6Var = maeVar.j0;
                            if (vi6Var != null) {
                                an.h3(vi6Var);
                                maeVar.j0 = null;
                                break;
                            }
                        }
                        break;
                    case 2:
                        maeVar.K0();
                        break;
                    case 3:
                        byte b8 = maeVar.R;
                        maeVar.P = true;
                        TransformationMethod transformationMethod = maeVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = maeVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            hrd.s(maeVar.K, fqd.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && maeVar.n.length() > 0 && maeVar.n.hasFocus()) {
                                maeVar.f0[3].L(-1);
                                qi9 animatedDrawable = maeVar.a.getAnimatedDrawable();
                                qi9 qi9Var = maeVar.f0[3];
                                if (animatedDrawable != qi9Var) {
                                    maeVar.a.setAnimation(qi9Var);
                                    maeVar.f0[3].J(18, false, false);
                                }
                                maeVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            hrd.s(maeVar.K, fqd.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && maeVar.n.length() > 0 && maeVar.n.hasFocus()) {
                                maeVar.f0[3].L(18);
                                qi9 animatedDrawable2 = maeVar.a.getAnimatedDrawable();
                                qi9 qi9Var2 = maeVar.f0[3];
                                if (animatedDrawable2 != qi9Var2) {
                                    maeVar.a.setAnimation(qi9Var2);
                                }
                                maeVar.f0[3].P(false, 0.0f);
                                maeVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = maeVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        maeVar.P = false;
                        break;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(maeVar.getParentActivity());
                        alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
                        alertDialog$Builder2.j(oo6.M0(2131745679, null), new eae(maeVar, (byte) 1));
                        String M02 = oo6.M0(2131745654, null);
                        df dfVar2 = alertDialog$Builder2.a;
                        dfVar2.V = M02;
                        dfVar2.X = oo6.M0(2131745635, null);
                        maeVar.showDialog(dfVar2);
                        break;
                    default:
                        maeVar.p0();
                        break;
                }
            }
        });
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
        this.b.setGravity(17);
        hrd.X(this.b, fqd.Bi, null);
        this.b.setTextSize(1, 15.0f);
        this.b.setTypeface(an.o());
        this.b.setBackground(xpd.f(fqd.xi, 25.0f));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: cae
            public final /* synthetic */ mae b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b4;
                byte b6 = 1;
                mae maeVar = this.b;
                switch (b5) {
                    case 0:
                        byte b7 = maeVar.R;
                        if (b7 != 0) {
                            if (b7 != 3) {
                                if (b7 == 2) {
                                    maeVar.I0();
                                    break;
                                }
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(maeVar.getParentActivity());
                                String M0 = oo6.M0(2131742161, null);
                                df dfVar = alertDialog$Builder.a;
                                dfVar.X = M0;
                                dfVar.V = oo6.M0(2131742162, null);
                                alertDialog$Builder.j(oo6.M0(2131742163, null), new eae(maeVar, (byte) 2));
                                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                                maeVar.showDialog(dfVar);
                                TextView textView32 = (TextView) dfVar.d(-1);
                                if (textView32 != null) {
                                    hrd.X(textView32, fqd.k7, null);
                                    break;
                                }
                            }
                        } else {
                            maeVar.F0();
                            ivc ivcVar = new ivc();
                            ivcVar.code = maeVar.d0;
                            maeVar.getConnectionsManager().sendRequest(ivcVar, new fae(maeVar, b6));
                            break;
                        }
                        break;
                    case 1:
                        if (maeVar.R == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.a0 = true;
                            twoStepVerificationActivity.H = maeVar.X;
                            twoStepVerificationActivity.I = false;
                            twoStepVerificationActivity.b0 = maeVar.M;
                            maeVar.presentFragment(twoStepVerificationActivity, true);
                            vi6 vi6Var = maeVar.j0;
                            if (vi6Var != null) {
                                an.h3(vi6Var);
                                maeVar.j0 = null;
                                break;
                            }
                        }
                        break;
                    case 2:
                        maeVar.K0();
                        break;
                    case 3:
                        byte b8 = maeVar.R;
                        maeVar.P = true;
                        TransformationMethod transformationMethod = maeVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = maeVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            hrd.s(maeVar.K, fqd.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && maeVar.n.length() > 0 && maeVar.n.hasFocus()) {
                                maeVar.f0[3].L(-1);
                                qi9 animatedDrawable = maeVar.a.getAnimatedDrawable();
                                qi9 qi9Var = maeVar.f0[3];
                                if (animatedDrawable != qi9Var) {
                                    maeVar.a.setAnimation(qi9Var);
                                    maeVar.f0[3].J(18, false, false);
                                }
                                maeVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            hrd.s(maeVar.K, fqd.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && maeVar.n.length() > 0 && maeVar.n.hasFocus()) {
                                maeVar.f0[3].L(18);
                                qi9 animatedDrawable2 = maeVar.a.getAnimatedDrawable();
                                qi9 qi9Var2 = maeVar.f0[3];
                                if (animatedDrawable2 != qi9Var2) {
                                    maeVar.a.setAnimation(qi9Var2);
                                }
                                maeVar.f0[3].P(false, 0.0f);
                                maeVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = maeVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        maeVar.P = false;
                        break;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(maeVar.getParentActivity());
                        alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
                        alertDialog$Builder2.j(oo6.M0(2131745679, null), new eae(maeVar, (byte) 1));
                        String M02 = oo6.M0(2131745654, null);
                        df dfVar2 = alertDialog$Builder2.a;
                        dfVar2.V = M02;
                        dfVar2.X = oo6.M0(2131745635, null);
                        maeVar.showDialog(dfVar2);
                        break;
                    default:
                        maeVar.p0();
                        break;
                }
            }
        });
        byte b5 = 6;
        if (b3 == 6 || b3 == 7 || b3 == 9) {
            c = 2;
            this.c.setTypeface(an.o());
            this.c.setTextSize(1, 24.0f);
        } else {
            c = 2;
            this.c.setTypeface(an.o());
            this.c.setTextSize(1, 20.0f);
        }
        t1 t1Var = new t1(context, (byte) 9);
        this.x = t1Var;
        t1Var.setOrientation(1);
        mfa mfaVar = new mfa(context, this.x, this.resourceProvider, false);
        this.w = mfaVar;
        mfaVar.setFillViewport(true);
        this.w.setDrawBackground(true);
        this.w.setVerticalScrollBarEnabled(false);
        this.w.setOverScrollMode(0);
        this.w.addView(this.x, new FrameLayout.LayoutParams(-1, -2));
        if (o0()) {
            this.x.setGravity(17);
            this.x.addView(this.a, hyg.r(-2, -2, 1));
            this.x.addView(this.c, hyg.t(-1, -2, 1, 0, 16, 0, 0));
            this.x.addView(this.d, hyg.t(-1, -2, 1, 0, 12, 0, 0));
            this.x.addView(new Space(context), hyg.o(-1, 82));
            brb brbVar = new brb(b5, context, this);
            brbVar.addView(this.w, hyg.c(-1.0f, -1));
            brbVar.addView(this.b, hyg.d(-1, 50.0f, 80, 16.0f, 0.0f, 16.0f, 16.0f));
            this.fragmentView = brbVar;
        } else {
            tb1 tb1Var = new tb1((byte) 10, context, this);
            tb1Var.addView(this.w);
            this.w.P.add(new dae(this, b5));
            this.x.addView(this.a, hyg.t(-2, -2, 49, 0, 8, 0, 0));
            this.x.addView(this.c, hyg.t(-1, -2, 49, 0, 12, 0, 0));
            this.x.addView(this.d, hyg.t(-1, -2, 49, 0, 8, 0, 0));
            byte b6 = 20;
            this.x.addView(new Space(context), hyg.o(-1, 20));
            this.r = new FrameLayout(context);
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.n = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 17.0f);
            this.n.setPadding(0, 0, 0, 0);
            hrd.v(this.n, fqd.f6, null);
            hrd.X(this.n, i, null);
            hrd.D(this.n, fqd.B6, null);
            this.n.setBackground(null);
            this.n.setMaxLines(1);
            this.n.setLines(1);
            this.n.setGravity(19);
            this.n.setCursorSize(an.M(20.0f));
            this.n.setSingleLine(true);
            this.n.setCursorWidth(1.5f);
            this.n.setOnEditorActionListener(new jae(this, b2));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.addView(this.n, hyg.q(0, -2, 1.0f, 16, 21, 15, 0, 15));
            e7 e7Var = new e7((byte) 4, context, this);
            this.K = e7Var;
            e7Var.setImageResource(R.drawable.msg_message);
            this.K.setScaleType(scaleType);
            this.K.setContentDescription(oo6.M0(2131743381, null));
            e7 e7Var2 = this.K;
            int i2 = fqd.c6;
            hrd.R(e7Var2, fqd.d0(fqd.v0(null, i2, false), 1, -1), null, hrd.M(i2), null);
            hrd.s(this.K, fqd.Ie, null, PorterDuff.Mode.MULTIPLY);
            an.Y3(this.K, false, 0.1f, true, false);
            final byte b7 = 3;
            this.K.setOnClickListener(new View.OnClickListener(this) { // from class: cae
                public final /* synthetic */ mae b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b7;
                    byte b62 = 1;
                    mae maeVar = this.b;
                    switch (b52) {
                        case 0:
                            byte b72 = maeVar.R;
                            if (b72 != 0) {
                                if (b72 != 3) {
                                    if (b72 == 2) {
                                        maeVar.I0();
                                        break;
                                    }
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(maeVar.getParentActivity());
                                    String M0 = oo6.M0(2131742161, null);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.X = M0;
                                    dfVar.V = oo6.M0(2131742162, null);
                                    alertDialog$Builder.j(oo6.M0(2131742163, null), new eae(maeVar, (byte) 2));
                                    alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                                    maeVar.showDialog(dfVar);
                                    TextView textView32 = (TextView) dfVar.d(-1);
                                    if (textView32 != null) {
                                        hrd.X(textView32, fqd.k7, null);
                                        break;
                                    }
                                }
                            } else {
                                maeVar.F0();
                                ivc ivcVar = new ivc();
                                ivcVar.code = maeVar.d0;
                                maeVar.getConnectionsManager().sendRequest(ivcVar, new fae(maeVar, b62));
                                break;
                            }
                            break;
                        case 1:
                            if (maeVar.R == 8) {
                                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                twoStepVerificationActivity.a0 = true;
                                twoStepVerificationActivity.H = maeVar.X;
                                twoStepVerificationActivity.I = false;
                                twoStepVerificationActivity.b0 = maeVar.M;
                                maeVar.presentFragment(twoStepVerificationActivity, true);
                                vi6 vi6Var = maeVar.j0;
                                if (vi6Var != null) {
                                    an.h3(vi6Var);
                                    maeVar.j0 = null;
                                    break;
                                }
                            }
                            break;
                        case 2:
                            maeVar.K0();
                            break;
                        case 3:
                            byte b8 = maeVar.R;
                            maeVar.P = true;
                            TransformationMethod transformationMethod = maeVar.n.getTransformationMethod();
                            EditTextBoldCursor editTextBoldCursor2 = maeVar.n;
                            if (transformationMethod == null) {
                                editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                hrd.s(maeVar.K, fqd.Ie, null, PorterDuff.Mode.MULTIPLY);
                                if (b8 == 0 && maeVar.n.length() > 0 && maeVar.n.hasFocus()) {
                                    maeVar.f0[3].L(-1);
                                    qi9 animatedDrawable = maeVar.a.getAnimatedDrawable();
                                    qi9 qi9Var = maeVar.f0[3];
                                    if (animatedDrawable != qi9Var) {
                                        maeVar.a.setAnimation(qi9Var);
                                        maeVar.f0[3].J(18, false, false);
                                    }
                                    maeVar.a.d();
                                }
                            } else {
                                editTextBoldCursor2.setTransformationMethod(null);
                                hrd.s(maeVar.K, fqd.Je, null, PorterDuff.Mode.MULTIPLY);
                                if (b8 == 0 && maeVar.n.length() > 0 && maeVar.n.hasFocus()) {
                                    maeVar.f0[3].L(18);
                                    qi9 animatedDrawable2 = maeVar.a.getAnimatedDrawable();
                                    qi9 qi9Var2 = maeVar.f0[3];
                                    if (animatedDrawable2 != qi9Var2) {
                                        maeVar.a.setAnimation(qi9Var2);
                                    }
                                    maeVar.f0[3].P(false, 0.0f);
                                    maeVar.a.d();
                                }
                            }
                            EditTextBoldCursor editTextBoldCursor22 = maeVar.n;
                            editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                            maeVar.P = false;
                            break;
                        case 4:
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(maeVar.getParentActivity());
                            alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
                            alertDialog$Builder2.j(oo6.M0(2131745679, null), new eae(maeVar, (byte) 1));
                            String M02 = oo6.M0(2131745654, null);
                            df dfVar2 = alertDialog$Builder2.a;
                            dfVar2.V = M02;
                            dfVar2.X = oo6.M0(2131745635, null);
                            maeVar.showDialog(dfVar2);
                            break;
                        default:
                            maeVar.p0();
                            break;
                    }
                }
            });
            linearLayout.addView(this.K, hyg.t(36, 36, 16, 6, 0, 12, 0));
            this.n.addTextChangedListener(new lae(this, b2));
            this.r.addView(linearLayout, hyg.e(-1, -2, 16));
            this.x.addView(this.r, hyg.o(-1, -2));
            ca3 ca3Var = new ca3(context);
            this.e0 = ca3Var;
            ca3Var.setVisibility(8);
            tb1Var.addView(this.e0);
            es6 es6Var = new es6((byte) 3, context, this);
            this.s = es6Var;
            es6Var.setTag(-33024);
            this.s.b(6, 1);
            for (vo2 vo2Var : this.s.f) {
                vo2Var.setShowSoftInputOnFocusCompat(!n0());
                vo2Var.addTextChangedListener(new zc2(this));
                vo2Var.setOnFocusChangeListener(new lv0(this, b6));
            }
            this.s.setVisibility(8);
            this.x.addView(this.s, hyg.t(-2, -2, 1, 0, 4, 0, 8));
            iua iuaVar = new iua(context, (dd9) null);
            this.y = iuaVar;
            this.x.addView(iuaVar, hyg.o(-1, -2));
            this.x.addView(this.e, hyg.o(-1, 50));
            if (b3 == 4) {
                TextView m03 = m0(context);
                this.f = m03;
                m03.setText(oo6.M0(2131745637, null));
                this.x.addView(this.f, hyg.o(-1, 50));
                final byte b8 = 4;
                this.f.setOnClickListener(new View.OnClickListener(this) { // from class: cae
                    public final /* synthetic */ mae b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b8;
                        byte b62 = 1;
                        mae maeVar = this.b;
                        switch (b52) {
                            case 0:
                                byte b72 = maeVar.R;
                                if (b72 != 0) {
                                    if (b72 != 3) {
                                        if (b72 == 2) {
                                            maeVar.I0();
                                            break;
                                        }
                                    } else {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(maeVar.getParentActivity());
                                        String M0 = oo6.M0(2131742161, null);
                                        df dfVar = alertDialog$Builder.a;
                                        dfVar.X = M0;
                                        dfVar.V = oo6.M0(2131742162, null);
                                        alertDialog$Builder.j(oo6.M0(2131742163, null), new eae(maeVar, (byte) 2));
                                        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                                        maeVar.showDialog(dfVar);
                                        TextView textView32 = (TextView) dfVar.d(-1);
                                        if (textView32 != null) {
                                            hrd.X(textView32, fqd.k7, null);
                                            break;
                                        }
                                    }
                                } else {
                                    maeVar.F0();
                                    ivc ivcVar = new ivc();
                                    ivcVar.code = maeVar.d0;
                                    maeVar.getConnectionsManager().sendRequest(ivcVar, new fae(maeVar, b62));
                                    break;
                                }
                                break;
                            case 1:
                                if (maeVar.R == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.a0 = true;
                                    twoStepVerificationActivity.H = maeVar.X;
                                    twoStepVerificationActivity.I = false;
                                    twoStepVerificationActivity.b0 = maeVar.M;
                                    maeVar.presentFragment(twoStepVerificationActivity, true);
                                    vi6 vi6Var = maeVar.j0;
                                    if (vi6Var != null) {
                                        an.h3(vi6Var);
                                        maeVar.j0 = null;
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                maeVar.K0();
                                break;
                            case 3:
                                byte b82 = maeVar.R;
                                maeVar.P = true;
                                TransformationMethod transformationMethod = maeVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor2 = maeVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    hrd.s(maeVar.K, fqd.Ie, null, PorterDuff.Mode.MULTIPLY);
                                    if (b82 == 0 && maeVar.n.length() > 0 && maeVar.n.hasFocus()) {
                                        maeVar.f0[3].L(-1);
                                        qi9 animatedDrawable = maeVar.a.getAnimatedDrawable();
                                        qi9 qi9Var = maeVar.f0[3];
                                        if (animatedDrawable != qi9Var) {
                                            maeVar.a.setAnimation(qi9Var);
                                            maeVar.f0[3].J(18, false, false);
                                        }
                                        maeVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor2.setTransformationMethod(null);
                                    hrd.s(maeVar.K, fqd.Je, null, PorterDuff.Mode.MULTIPLY);
                                    if (b82 == 0 && maeVar.n.length() > 0 && maeVar.n.hasFocus()) {
                                        maeVar.f0[3].L(18);
                                        qi9 animatedDrawable2 = maeVar.a.getAnimatedDrawable();
                                        qi9 qi9Var2 = maeVar.f0[3];
                                        if (animatedDrawable2 != qi9Var2) {
                                            maeVar.a.setAnimation(qi9Var2);
                                        }
                                        maeVar.f0[3].P(false, 0.0f);
                                        maeVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor22 = maeVar.n;
                                editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                                maeVar.P = false;
                                break;
                            case 4:
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(maeVar.getParentActivity());
                                alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
                                alertDialog$Builder2.j(oo6.M0(2131745679, null), new eae(maeVar, (byte) 1));
                                String M02 = oo6.M0(2131745654, null);
                                df dfVar2 = alertDialog$Builder2.a;
                                dfVar2.V = M02;
                                dfVar2.X = oo6.M0(2131745635, null);
                                maeVar.showDialog(dfVar2);
                                break;
                            default:
                                maeVar.p0();
                                break;
                        }
                    }
                });
            }
            this.x.addView(this.h, hyg.o(-1, 50));
            this.fragmentView = tb1Var;
        }
        hrd.h(fqd.U6, null, this.fragmentView);
        switch (b3) {
            case 0:
            case 1:
                if (this.X.has_password) {
                    this.simpleActionBar.setTitle(oo6.M0(2131746775, null));
                    this.c.setText(oo6.M0(2131746775, null));
                } else {
                    String M0 = oo6.M0(b3 == 0 ? 2131751628 : 2131745977, null);
                    this.simpleActionBar.setTitle(M0);
                    this.c.setText(M0);
                }
                if (!TextUtils.isEmpty(this.d0)) {
                    this.h.setVisibility(0);
                    this.h.setText(oo6.M0(2131742163, null));
                }
                this.n.setHint(oo6.M0(b3 == 0 ? 2131751039 : 2131745977, null));
                this.n.setContentDescription(oo6.M0(b3 == 0 ? 2131751039 : 2131745977, null));
                this.n.setImeOptions(268435461);
                this.n.setInputType(q28.M1);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                this.L = b3 == 0;
                an.Y3(this.K, false, 0.1f, true, false);
                qi9[] qi9VarArr = new qi9[7];
                this.f0 = qi9VarArr;
                qi9VarArr[0] = new qi9(R.raw.tsv_setup_monkey_idle1, an.M(120.0f), an.M(120.0f), true, null);
                this.f0[1] = new qi9(R.raw.tsv_setup_monkey_idle2, an.M(120.0f), an.M(120.0f), true, null);
                this.f0[c] = new qi9(R.raw.tsv_monkey_close, an.M(120.0f), an.M(120.0f), true, null);
                this.f0[3] = new qi9(R.raw.tsv_setup_monkey_peek, an.M(120.0f), an.M(120.0f), true, null);
                this.f0[4] = new qi9(R.raw.tsv_setup_monkey_close_and_peek_to_idle, an.M(120.0f), an.M(120.0f), true, null);
                this.f0[5] = new qi9(R.raw.tsv_setup_monkey_close_and_peek, an.M(120.0f), an.M(120.0f), true, null);
                this.f0[6] = new qi9(R.raw.tsv_setup_monkey_tracking, an.M(120.0f), an.M(120.0f), true, null);
                qi9 qi9Var = this.f0[6];
                qi9Var.h = true;
                qi9Var.L(19);
                this.f0[c].O(97, this.i0);
                N0(true);
                if (b3 == 1) {
                    dae daeVar = this.g0;
                    if (daeVar != null) {
                        an.r(daeVar);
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
                this.simpleActionBar.setTitle(oo6.M0(2131747009, null));
                this.h.setVisibility(0);
                this.h.setText(oo6.M0(2131742163, null));
                this.c.setText(oo6.M0(2131747009, null));
                this.d.setText(oo6.M0(2131747008, null));
                this.d.setVisibility(0);
                this.n.setHint(oo6.M0(2131747007, null));
                this.n.setContentDescription(oo6.M0(2131747007, null));
                this.n.setImeOptions(268435461);
                this.a.f(R.raw.tsv_setup_hint, q28.E1, q28.E1, null);
                this.a.d();
                break;
            case 3:
                this.simpleActionBar.setTitle(oo6.M0(2131745908, null));
                if (!this.c0) {
                    this.h.setText(oo6.M0(2131742163, null));
                }
                this.c.setText(oo6.M0(2131745908, null));
                this.d.setText(oo6.M0(2131745909, null));
                this.d.setVisibility(0);
                this.n.setHint(oo6.M0(2131746941, null));
                this.n.setContentDescription(oo6.M0(2131746941, null));
                this.n.setImeOptions(268435461);
                this.n.setInputType(33);
                this.a.f(R.raw.tsv_setup_email_sent, q28.E1, q28.E1, null);
                this.a.d();
                break;
            case 4:
                this.simpleActionBar.setTitle(oo6.M0(2131747002, null));
                this.c.setText(oo6.M0(2131747002, null));
                this.e0.setVisibility(0);
                this.r.setVisibility(8);
                String str = this.X.email_unconfirmed_pattern;
                String str2 = str != null ? str : "";
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str2);
                int indexOf = str2.indexOf(42);
                int lastIndexOf = str2.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    xod xodVar = new xod();
                    xodVar.a |= 256;
                    xodVar.b = indexOf;
                    int i4 = lastIndexOf + 1;
                    xodVar.c = i4;
                    valueOf.setSpan(new yod(xodVar, 0), indexOf, i4, 0);
                }
                this.d.setText(an.n0(oo6.M0(2131745641, null), valueOf));
                this.d.setVisibility(0);
                this.s.setVisibility(0);
                this.a.f(R.raw.tsv_setup_mail, q28.E1, q28.E1, null);
                this.a.d();
                break;
            case 5:
                this.simpleActionBar.setTitle(oo6.M0(2131743068, null));
                this.c.setText(oo6.M0(2131743068, null));
                this.r.setVisibility(8);
                this.e0.setVisibility(0);
                y7b y7bVar2 = this.d;
                String str3 = this.X.email_unconfirmed_pattern;
                y7bVar2.setText(oo6.a0("EmailPasswordConfirmText2", null, 2131751122, str3 != null ? str3 : ""));
                this.d.setVisibility(0);
                this.h.setVisibility(0);
                this.h.setText(oo6.M0(2131745682, null));
                final byte b9 = 5;
                this.h.setOnClickListener(new View.OnClickListener(this) { // from class: cae
                    public final /* synthetic */ mae b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b9;
                        byte b62 = 1;
                        mae maeVar = this.b;
                        switch (b52) {
                            case 0:
                                byte b72 = maeVar.R;
                                if (b72 != 0) {
                                    if (b72 != 3) {
                                        if (b72 == 2) {
                                            maeVar.I0();
                                            break;
                                        }
                                    } else {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(maeVar.getParentActivity());
                                        String M02 = oo6.M0(2131742161, null);
                                        df dfVar = alertDialog$Builder.a;
                                        dfVar.X = M02;
                                        dfVar.V = oo6.M0(2131742162, null);
                                        alertDialog$Builder.j(oo6.M0(2131742163, null), new eae(maeVar, (byte) 2));
                                        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                                        maeVar.showDialog(dfVar);
                                        TextView textView32 = (TextView) dfVar.d(-1);
                                        if (textView32 != null) {
                                            hrd.X(textView32, fqd.k7, null);
                                            break;
                                        }
                                    }
                                } else {
                                    maeVar.F0();
                                    ivc ivcVar = new ivc();
                                    ivcVar.code = maeVar.d0;
                                    maeVar.getConnectionsManager().sendRequest(ivcVar, new fae(maeVar, b62));
                                    break;
                                }
                                break;
                            case 1:
                                if (maeVar.R == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.a0 = true;
                                    twoStepVerificationActivity.H = maeVar.X;
                                    twoStepVerificationActivity.I = false;
                                    twoStepVerificationActivity.b0 = maeVar.M;
                                    maeVar.presentFragment(twoStepVerificationActivity, true);
                                    vi6 vi6Var = maeVar.j0;
                                    if (vi6Var != null) {
                                        an.h3(vi6Var);
                                        maeVar.j0 = null;
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                maeVar.K0();
                                break;
                            case 3:
                                byte b82 = maeVar.R;
                                maeVar.P = true;
                                TransformationMethod transformationMethod = maeVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor22 = maeVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor22.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    hrd.s(maeVar.K, fqd.Ie, null, PorterDuff.Mode.MULTIPLY);
                                    if (b82 == 0 && maeVar.n.length() > 0 && maeVar.n.hasFocus()) {
                                        maeVar.f0[3].L(-1);
                                        qi9 animatedDrawable = maeVar.a.getAnimatedDrawable();
                                        qi9 qi9Var2 = maeVar.f0[3];
                                        if (animatedDrawable != qi9Var2) {
                                            maeVar.a.setAnimation(qi9Var2);
                                            maeVar.f0[3].J(18, false, false);
                                        }
                                        maeVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor22.setTransformationMethod(null);
                                    hrd.s(maeVar.K, fqd.Je, null, PorterDuff.Mode.MULTIPLY);
                                    if (b82 == 0 && maeVar.n.length() > 0 && maeVar.n.hasFocus()) {
                                        maeVar.f0[3].L(18);
                                        qi9 animatedDrawable2 = maeVar.a.getAnimatedDrawable();
                                        qi9 qi9Var22 = maeVar.f0[3];
                                        if (animatedDrawable2 != qi9Var22) {
                                            maeVar.a.setAnimation(qi9Var22);
                                        }
                                        maeVar.f0[3].P(false, 0.0f);
                                        maeVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor222 = maeVar.n;
                                editTextBoldCursor222.setSelection(editTextBoldCursor222.length());
                                maeVar.P = false;
                                break;
                            case 4:
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(maeVar.getParentActivity());
                                alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
                                alertDialog$Builder2.j(oo6.M0(2131745679, null), new eae(maeVar, (byte) 1));
                                String M022 = oo6.M0(2131745654, null);
                                df dfVar2 = alertDialog$Builder2.a;
                                dfVar2.V = M022;
                                dfVar2.X = oo6.M0(2131745635, null);
                                maeVar.showDialog(dfVar2);
                                break;
                            default:
                                maeVar.p0();
                                break;
                        }
                    }
                });
                this.s.setVisibility(0);
                this.a.f(R.raw.tsv_setup_mail, q28.E1, q28.E1, null);
                this.a.d();
                break;
            case 6:
                this.c.setText(oo6.M0(2131743380, null));
                this.d.setText(oo6.M0(2131745104, null));
                this.b.setText(oo6.M0(2131743382, null));
                this.d.setVisibility(0);
                this.a.f(R.raw.tsv_setup_intro, q28.V1, q28.V1, null);
                this.a.d();
                break;
            case 7:
                this.c.setText(oo6.M0(2131743384, null));
                this.d.setText(oo6.M0(2131743383, null));
                if (this.b0) {
                    this.b.setText(oo6.M0(2131743386, null));
                } else {
                    boolean z = this.N;
                    TextView textView4 = this.b;
                    if (z) {
                        textView4.setText(oo6.M0(2131751694, null));
                    } else {
                        textView4.setText(oo6.M0(2131743385, null));
                    }
                }
                this.d.setVisibility(0);
                this.a.f(R.raw.wallet_allset, q28.p2, q28.p2, null);
                this.a.d();
                break;
            case 8:
                this.simpleActionBar.setTitle(oo6.M0(2131746781, null));
                this.c.setText(oo6.M0(2131746781, null));
                this.d.setText(oo6.M0(2131752083, null));
                this.d.setVisibility(0);
                this.e.setText(oo6.M0(2131750509, null));
                this.e.setVisibility(0);
                this.n.setHint(oo6.M0(2131748365, null));
                this.n.setContentDescription(oo6.M0(2131748365, null));
                this.n.setImeOptions(268435462);
                this.n.setInputType(q28.M1);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                this.a.f(R.raw.wallet_science, q28.E1, q28.E1, null);
                this.a.d();
                break;
            case 9:
                this.c.setText(oo6.M0(2131752082, null));
                this.d.setText(oo6.M0(2131752081, null));
                this.b.setText(oo6.M0(2131752084, null));
                this.d.setVisibility(0);
                this.a.f(R.raw.wallet_perfect, q28.V1, q28.V1, null);
                this.a.d();
                break;
        }
        EditTextBoldCursor editTextBoldCursor3 = this.n;
        if (editTextBoldCursor3 != null) {
            editTextBoldCursor3.addTextChangedListener(new lae(this, b));
        }
        R0();
        o3b o3bVar = this.simpleActionBar;
        if (o3bVar != null) {
            o3bVar.setTitlesAlpha(0.0f);
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        if (this.M < 0 || this.parentLayout.getFragmentStack().size() != 1) {
            super.finishFragment();
            return;
        }
        Bundle m = rw2.m("afterSignup", true);
        jw6 jw6Var = new jw6();
        jw6Var.B0(m);
        presentFragment(jw6Var, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mfa getScrollViewForSimpleGlass() {
        return this.w;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jrd(this.n, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.B6));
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
            es6 es6Var = this.s;
            vo2[] vo2VarArr = es6Var.f;
            if (i >= vo2VarArr.length) {
                es6Var.postDelayed(new vvd((Object) this, (Object) runnable, (byte) 18), (vo2VarArr.length * 75) + 350);
                return;
            } else {
                vo2 vo2Var = vo2VarArr[i];
                vo2Var.postDelayed(new ce8(vo2Var, (byte) 1), i * 75);
                i++;
            }
        }
    }

    public final boolean n0() {
        byte b = this.R;
        if ((b != 5 && b != 4) || an.S1()) {
            return false;
        }
        Point point = an.q;
        return point.x < point.y && !an.E1();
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
            if (this.R == 2 && an.Q1()) {
                this.a.setVisibility(8);
            } else if (!o0()) {
                ti9 ti9Var = this.a;
                Point point = an.q;
                ti9Var.setVisibility(point.x > point.y ? 8 : 0);
            }
        }
        ca3 ca3Var = this.e0;
        if (ca3Var != null) {
            ca3Var.setVisibility(n0() ? 0 : 8);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.Q = false;
        dae daeVar = this.g0;
        if (daeVar != null) {
            an.r(daeVar);
            this.g0 = null;
        }
        if (this.f0 != null) {
            int i = 0;
            while (true) {
                qi9[] qi9VarArr = this.f0;
                if (i >= qi9VarArr.length) {
                    break;
                }
                qi9VarArr[i].y(false);
                i++;
            }
            this.f0 = null;
        }
        an.C2(getParentActivity(), this.classGuid);
        if (n0()) {
            an.D2(getParentActivity(), this.classGuid);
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
        an.a3(getParentActivity(), this.classGuid);
        if (n0()) {
            an.b3(getParentActivity(), this.classGuid);
            an.x1(this.fragmentView);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            if (this.n != null && !n0()) {
                an.i3(new dae(this, (byte) 1), 200L);
            }
            es6 es6Var = this.s;
            if (es6Var == null || es6Var.getVisibility() != 0) {
                return;
            }
            an.i3(new dae(this, (byte) 2), 200L);
        }
    }

    public final void p0() {
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new gsc(), new bj2((byte) 0));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = oo6.M0(2131745681, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.X = M0;
        dfVar.V = oo6.M0(2131743380, null);
        alertDialog$Builder.j(oo6.M0(2131747396, null), null);
        showDialog(dfVar);
    }

    public final /* synthetic */ void q0() {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        q28.f(this.currentAccount).k(q28.r0, new Object[0]);
        finishFragment();
    }

    public final void r0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.X = password;
            if (!TwoStepVerificationActivity.j0(password, false)) {
                dl.u0(getParentActivity(), oo6.M0(2131743269, null), true);
                return;
            }
            this.W = !TextUtils.isEmpty(this.X.email_unconfirmed_pattern);
            TwoStepVerificationActivity.n0(this.X);
            if (!this.V && this.b0) {
                TL_account.Password password2 = this.X;
                if (password2.has_password) {
                    f5c f5cVar = password2.current_algo;
                    o6c o6cVar = password2.new_secure_algo;
                    byte[] bArr = password2.secure_random;
                    String str = password2.has_recovery ? "1" : null;
                    String str2 = password2.hint;
                    if (str2 == null) {
                        str2 = "";
                    }
                    if (!this.W && f5cVar != null) {
                        q28.f(this.currentAccount).k(q28.r0, null, f5cVar, o6cVar, bArr, str, str2, null, null);
                        finishFragment();
                    }
                }
            }
            if (this.Q) {
                E0();
                K0();
            }
            q28.f(this.currentAccount).k(q28.s0, this.X);
        }
    }

    public final /* synthetic */ void s0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.X = password;
            TwoStepVerificationActivity.n0(password);
            q28.f(this.currentAccount).k(q28.s0, this.X);
            K0();
        }
    }

    public final void t0(TLRPC.TL_error tL_error) {
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new hrc(), new fae(this, (byte) 4), 8);
            return;
        }
        E0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            this.d.setText(oo6.M0(2131752080, null));
            hrd.X(this.d, fqd.j7, null);
            H0(true);
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            O0(oo6.M0(R.string.AppName, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            O0(oo6.M0(R.string.AppName, null), oo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? oo6.G(intValue, "Seconds", new Object[0]) : oo6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    public final void u0(byte[] bArr) {
        irc ircVar = new irc();
        f5c f5cVar = this.X.current_algo;
        byte[] c = f5cVar instanceof g5c ? o4h.c(bArr, (g5c) f5cVar) : null;
        z2b z2bVar = new z2b(this, c, (byte) 24);
        TL_account.Password password = this.X;
        f5c f5cVar2 = password.current_algo;
        if (!(f5cVar2 instanceof g5c)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            z2bVar.run(null, tL_error);
            return;
        }
        w2c d = o4h.d(c, password.srp_id, password.srp_B, (g5c) f5cVar2);
        ircVar.password = d;
        if (d != null) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(ircVar, z2bVar, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "ALGO_INVALID";
        z2bVar.run(null, tL_error2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(String str) {
        mae maeVar = new mae(this.currentAccount, 0, this.X);
        maeVar.N = this.N;
        maeVar.O.addAll(this.O);
        maeVar.O.add(this);
        maeVar.d0 = str;
        maeVar.M = this.M;
        presentFragment(maeVar, true);
    }

    public final void w0() {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        q28 f = q28.f(this.currentAccount);
        byte[] bArr = this.Y;
        TL_account.Password password = this.X;
        f.k(q28.r0, bArr, password.new_algo, password.new_secure_algo, password.secure_random, this.U, this.T, null, this.S);
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        TL_account.Password password2 = this.X;
        password2.has_password = true;
        password2.has_recovery = true;
        password2.email_unconfirmed_pattern = "";
        twoStepVerificationActivity.I0(password2, this.Y, this.Z, this.a0);
        twoStepVerificationActivity.b0 = this.M;
        presentFragment(twoStepVerificationActivity, true);
        q28.f(this.currentAccount).k(q28.s0, this.X);
        vi6 vi6Var = this.j0;
        if (vi6Var != null) {
            an.h3(vi6Var);
            this.j0 = null;
        }
    }

    public final void x0() {
        byte b = 4;
        if (this.X.has_password) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(oo6.M0(2131747396, null), new eae(this, b));
            boolean z = this.X.has_recovery;
            df dfVar = alertDialog$Builder.a;
            if (z) {
                dfVar.X = oo6.M0(2131742160, null);
            } else {
                dfVar.X = oo6.M0(2131742159, null);
            }
            dfVar.V = oo6.M0(2131742144, null);
            Dialog showDialog = showDialog(dfVar);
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
        TL_account.Password password = this.X;
        password.has_password = true;
        password.has_recovery = true;
        password.email_unconfirmed_pattern = "";
        mae maeVar = new mae(7, password);
        maeVar.N = this.N;
        maeVar.L0(this.Y, this.Z, this.a0, this.c0);
        maeVar.O.addAll(arrayList);
        maeVar.b0 = this.b0;
        maeVar.M = this.M;
        presentFragment(maeVar, true);
        q28 f = q28.f(this.currentAccount);
        byte[] bArr = this.Y;
        TL_account.Password password2 = this.X;
        f.k(q28.r0, bArr, password2.new_algo, password2.new_secure_algo, password2.secure_random, this.U, this.T, null, this.S);
        q28.f(this.currentAccount).k(q28.s0, this.X);
    }

    public final void y0(TLRPC.TL_error tL_error) {
        E0();
        if (tL_error == null) {
            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
            TL_account.Password password = this.X;
            password.has_recovery = false;
            password.email_unconfirmed_pattern = "";
            twoStepVerificationActivity.I0(password, this.Y, this.Z, this.a0);
            twoStepVerificationActivity.b0 = this.M;
            presentFragment(twoStepVerificationActivity, true);
            q28.f(this.currentAccount).k(q28.t0, new Object[0]);
            vi6 vi6Var = this.j0;
            if (vi6Var != null) {
                an.h3(vi6Var);
                this.j0 = null;
            }
        }
    }

    public final /* synthetic */ void z0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.X = password;
            TwoStepVerificationActivity.n0(password);
            M0(z);
            q28.f(this.currentAccount).k(q28.s0, this.X);
        }
    }

    public void J0() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public mae(int i, TL_account.Password password) {
        super(null);
        this.L = false;
        this.M = -1;
        this.O = new ArrayList();
        this.Y = new byte[0];
        this.h0 = new dae(this, (byte) 8);
        this.i0 = new dae(this, (byte) 0);
        this.R = i;
        this.X = password;
        if (password == null && (i == 6 || i == 8)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new hrc(), new fae(this, (byte) 0), 10);
        } else {
            this.W = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
        }
    }
}
