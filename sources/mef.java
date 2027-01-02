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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class mef extends e {
    public vja H;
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
    public oed X;
    public byte[] Y;
    public long Z;
    public p39 a;
    public byte[] a0;
    public TextView b;
    public boolean b0;
    public TextView c;
    public boolean c0;
    public coa d;
    public String d0;
    public TextView e;
    public o43 e0;
    public TextView f;
    public n39[] f0;
    public eef g0;
    public TextView h;
    public final Runnable h0;
    public final Runnable i0;
    public g76 j0;
    public EditTextBoldCursor n;
    public FrameLayout r;
    public xg6 s;
    public by9 w;
    public t1 x;
    public uba y;

    /* JADX WARN: Multi-variable type inference failed */
    public mef(int i, int i2, oed oedVar) {
        super(null);
        this.L = false;
        this.M = -1;
        this.O = new ArrayList();
        this.Y = new byte[0];
        this.h0 = new eef(this, (byte) 2);
        this.i0 = new eef(this, (byte) 3);
        this.currentAccount = i;
        this.R = i2;
        this.X = oedVar;
        this.W = !TextUtils.isEmpty(oedVar.email_unconfirmed_pattern);
        if (this.X == null) {
            if (i2 == 6 || i2 == 8) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new ywd(), new gef(this, (byte) 0), 10);
            }
        }
    }

    public static TextView k0(Context context) {
        TextView k = s98.k(context, 1, 16.0f);
        k.setGravity((md6.a0 ? 5 : 3) | 16);
        k.setPadding(pm.M(21.0f), 0, pm.M(21.0f), 0);
        k.setSingleLine(true);
        k.setEllipsize(TextUtils.TruncateAt.END);
        fwe.X(k, eve.k6, null);
        k.setBackground(eve.L0(false));
        return k;
    }

    public final void A0(byte[] bArr) {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        oed oedVar = this.X;
        oedVar.has_password = true;
        if (!oedVar.has_recovery) {
            oedVar.has_recovery = !TextUtils.isEmpty(oedVar.email_unconfirmed_pattern);
        }
        oed oedVar2 = this.X;
        if (bArr == null) {
            bArr = this.Y;
        }
        twoStepVerificationActivity.I0(oedVar2, bArr, this.Z, this.a0);
        twoStepVerificationActivity.b0 = this.M;
        presentFragment(twoStepVerificationActivity, true);
        jq7.f(this.currentAccount).k(jq7.s0, this.X);
        g76 g76Var = this.j0;
        if (g76Var != null) {
            pm.h3(g76Var);
            this.j0 = null;
        }
    }

    public final void B0(bvb bvbVar, boolean z, TLObject tLObject, byte[] bArr, String str, ped pedVar) {
        oed oedVar;
        if (bvbVar != null && "SRP_ID_INVALID".equals(bvbVar.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new ywd(), new r91(this, z, (byte) 11), 8);
            return;
        }
        E0();
        int i = jq7.r0;
        ArrayList arrayList = this.O;
        if (bvbVar != null) {
            if (!"EMAIL_UNCONFIRMED".equals(bvbVar.text) && !bvbVar.text.startsWith("EMAIL_UNCONFIRMED_")) {
                if ("EMAIL_INVALID".equals(bvbVar.text)) {
                    O0(md6.M0(R.string.AppName, null), md6.M0(2131746977, null));
                    return;
                }
                if ("EMAIL_NOT_ALLOWED".equals(bvbVar.text)) {
                    O0(md6.M0(R.string.AppName, null), md6.M0(2131751123, null));
                    return;
                } else if (!bvbVar.text.startsWith("FLOOD_WAIT")) {
                    O0(md6.M0(R.string.AppName, null), bvbVar.text);
                    return;
                } else {
                    int intValue = Utilities.A(bvbVar.text).intValue();
                    O0(md6.M0(R.string.AppName, null), md6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? md6.G(intValue, "Seconds", new Object[0]) : md6.G(intValue / 60, "Minutes", new Object[0])));
                    return;
                }
            }
            jq7.f(this.currentAccount).k(i, new Object[0]);
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((e) arrayList.get(i2)).removeSelfFromStack();
            }
            jq7 f = jq7.f(this.currentAccount);
            rlc rlcVar = pedVar.new_algo;
            oed oedVar2 = this.X;
            ntc ntcVar = oedVar2.new_secure_algo;
            byte[] bArr2 = oedVar2.secure_random;
            String str2 = this.U;
            f.k(i, bArr, rlcVar, ntcVar, bArr2, str2, this.T, str2, this.S);
            oed oedVar3 = this.X;
            oedVar3.email_unconfirmed_pattern = this.U;
            mef mefVar = new mef(5, oedVar3);
            mefVar.N = this.N;
            mefVar.L0(bArr != null ? bArr : this.Y, this.Z, this.a0, this.c0);
            mefVar.b0 = this.b0;
            mefVar.M = this.M;
            presentFragment(mefVar, true);
            return;
        }
        if (dja.b(xfb.b, tLObject) || (tLObject instanceof hgd)) {
            getMessagesController().A4(0L, "VALIDATE_PASSWORD");
            int i3 = jq7.s0;
            if (z) {
                int size2 = arrayList.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    ((e) arrayList.get(i4)).removeSelfFromStack();
                }
                jq7.f(this.currentAccount).k(jq7.t0, new Object[0]);
                jq7.f(this.currentAccount).k(i3, new Object[0]);
                finishFragment();
                return;
            }
            if (getParentActivity() != null) {
                if (this.X.has_password) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder.j(md6.M0(2131747363, null), new qo9((Object) this, (Object) bArr, (byte) 23));
                    bf bfVar = alertDialog$Builder.a;
                    if (str == null && (oedVar = this.X) != null && oedVar.has_password) {
                        bfVar.X = md6.M0(2131742060, null);
                    } else {
                        bfVar.X = md6.M0(2131742051, null);
                    }
                    bfVar.V = md6.M0(2131742045, null);
                    Dialog showDialog = showDialog(bfVar);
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
                oed oedVar4 = this.X;
                oedVar4.has_password = true;
                if (!oedVar4.has_recovery) {
                    oedVar4.has_recovery = !TextUtils.isEmpty(oedVar4.email_unconfirmed_pattern);
                }
                if (this.b0) {
                    jq7.f(this.currentAccount).k(i, new Object[0]);
                }
                mef mefVar2 = new mef(7, this.X);
                mefVar2.N = this.N;
                mefVar2.L0(bArr != null ? bArr : this.Y, this.Z, this.a0, this.c0);
                mefVar2.b0 = this.b0;
                mefVar2.M = this.M;
                presentFragment(mefVar2, true);
                jq7.f(this.currentAccount).k(i3, this.X);
            }
        }
    }

    public final void C0(TLMethod tLMethod, boolean z, String str, ped pedVar) {
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        if (tLMethod instanceof kzd) {
            kzd kzdVar = (kzd) tLMethod;
            if (kzdVar.password == null) {
                oed oedVar = this.X;
                rlc rlcVar = oedVar.current_algo;
                kzdVar.password = rlcVar instanceof slc ? x8i.d(this.Y, oedVar.srp_id, oedVar.srp_B, (slc) rlcVar) : null;
            }
        }
        if (z || str == null) {
            bArr = null;
            bArr2 = null;
        } else {
            byte[] k1 = pm.k1(str);
            rlc rlcVar2 = this.X.new_algo;
            if (rlcVar2 instanceof slc) {
                bArr2 = k1;
                bArr = x8i.c(k1, (slc) rlcVar2);
            } else {
                bArr2 = k1;
                bArr = null;
            }
        }
        uf2 uf2Var = new uf2((Object) this, z, (Object) bArr, (Object) str, (Object) pedVar, (byte) 6);
        if (z) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, uf2Var, 10);
            return;
        }
        if (str != null && (bArr3 = this.a0) != null && bArr3.length == 32) {
            ntc ntcVar = this.X.new_secure_algo;
            if (ntcVar instanceof otc) {
                otc otcVar = (otc) ntcVar;
                byte[] m = Utilities.m(bArr2, otcVar.salt);
                byte[] bArr4 = new byte[32];
                System.arraycopy(m, 0, bArr4, 0, 32);
                byte[] bArr5 = new byte[16];
                System.arraycopy(m, 32, bArr5, 0, 16);
                byte[] bArr6 = new byte[32];
                System.arraycopy(this.a0, 0, bArr6, 0, 32);
                Utilities.b(bArr6, bArr4, bArr5, 0, 32, 0, 1);
                xtc xtcVar = new xtc();
                pedVar.new_secure_settings = xtcVar;
                xtcVar.secure_algo = otcVar;
                xtcVar.secure_secret = bArr6;
                xtcVar.secure_secret_id = this.Z;
            }
        }
        rlc rlcVar3 = this.X.new_algo;
        if (!(rlcVar3 instanceof slc)) {
            bvb bvbVar = new bvb();
            bvbVar.text = "PASSWORD_HASH_INVALID";
            uf2Var.run(null, bvbVar);
            return;
        }
        if (str != null) {
            byte[] b = x8i.b(bArr2, (slc) rlcVar3);
            pedVar.new_password_hash = b;
            if (b == null) {
                bvb bvbVar2 = new bvb();
                bvbVar2.text = "ALGO_INVALID";
                uf2Var.run(null, bvbVar2);
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, uf2Var, 10);
    }

    public final /* synthetic */ void D0(ValueAnimator valueAnimator) {
        this.simpleActionBar.setTitlesAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void E0() {
        vja vjaVar = this.H;
        if (vjaVar != null) {
            vjaVar.b(false);
        }
    }

    public final void F0() {
        vja vjaVar;
        if (getParentActivity() == null || getParentActivity().isFinishing() || (vjaVar = this.H) == null) {
            return;
        }
        vjaVar.b(true);
    }

    public final void G0() {
        for (zj2 zj2Var : this.s.f) {
            zj2Var.setText("");
            zj2Var.B(1.0f);
        }
        this.s.f[0].requestFocus();
        pm.F3(8.0f, this.s, new eef(this, (byte) 6));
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
        pm.F3(5.0f, this.r, null);
    }

    public final void I0() {
        oed oedVar = this.X;
        if (oedVar.has_recovery) {
            this.U = "";
            M0(false);
            return;
        }
        mef mefVar = new mef(this.currentAccount, 3, oedVar);
        mefVar.N = this.N;
        mefVar.L0(this.Y, this.Z, this.a0, this.c0);
        mefVar.S = this.S;
        mefVar.T = this.T;
        ArrayList arrayList = this.O;
        ArrayList arrayList2 = mefVar.O;
        arrayList2.addAll(arrayList);
        arrayList2.add(this);
        mefVar.b0 = this.b0;
        mefVar.M = this.M;
        presentFragment(mefVar);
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
                        mef mefVar = new mef(this.currentAccount, this.R == 0 ? (byte) 1 : (byte) 2, this.X);
                        mefVar.N = this.N;
                        mefVar.S = this.n.getText().toString();
                        mefVar.L0(this.Y, this.Z, this.a0, this.c0);
                        mefVar.d0 = this.d0;
                        mefVar.O.addAll(this.O);
                        mefVar.O.add(this);
                        mefVar.b0 = this.b0;
                        mefVar.M = this.M;
                        presentFragment(mefVar);
                        break;
                    } else {
                        pm.F3(5.0f, this.r, null);
                        try {
                            this.r.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        try {
                            Toast.makeText(getParentActivity(), md6.M0(2131746978, null), 0).show();
                            break;
                        } catch (Exception e) {
                            xc4.g(e, true);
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
                            Toast.makeText(getParentActivity(), md6.M0(2131746980, null), 0).show();
                        } catch (Exception e2) {
                            xc4.g(e2, true);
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
                    p0e p0eVar = new p0e();
                    p0eVar.code = code;
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(p0eVar, new fja(this, code, (byte) 24), 10);
                    break;
                case 5:
                    yvd yvdVar = new yvd();
                    yvdVar.code = this.s.getCode();
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(yvdVar, new gef(this, r1), 10);
                    F0();
                    break;
                case 6:
                    oed oedVar = this.X;
                    if (oedVar != null) {
                        mef mefVar2 = new mef(this.currentAccount, 0, oedVar);
                        mefVar2.N = this.N;
                        mefVar2.b0 = this.b0;
                        mefVar2.M = this.M;
                        presentFragment(mefVar2, true);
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
                            g76 g76Var = this.j0;
                            if (g76Var != null) {
                                pm.h3(g76Var);
                                this.j0 = null;
                                break;
                            }
                        } else {
                            Bundle m = sr2.m("afterSignup", true);
                            dl6 dl6Var = new dl6();
                            dl6Var.B0(m);
                            presentFragment(dl6Var, true);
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
                            byte[] k1 = pm.k1(obj3);
                            F0();
                            Utilities.e.b(new hef(this, k1, b));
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
        oed oedVar;
        kzd kzdVar;
        byte b = 3;
        if (z && this.W && this.X.has_password) {
            F0();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new svd(), new gef(this, b));
            return;
        }
        String str = this.S;
        ped pedVar = new ped();
        String str2 = "";
        if (z) {
            yhf.h(this.currentAccount).t();
            this.a0 = null;
            if (this.W) {
                pedVar.flags = 2;
                pedVar.email = "";
            } else {
                pedVar.flags = 3;
                pedVar.hint = "";
                pedVar.new_password_hash = new byte[0];
                pedVar.new_algo = new tlc();
                pedVar.email = "";
            }
        } else {
            String str3 = this.T;
            if (str3 == null && (oedVar = this.X) != null) {
                str3 = oedVar.hint;
                this.T = str3;
            }
            if (str3 == null) {
                this.T = "";
            } else {
                str2 = str3;
            }
            if (str != null) {
                pedVar.flags |= 1;
                pedVar.hint = str2;
                pedVar.new_algo = this.X.new_algo;
            }
            if (this.U.length() > 0) {
                pedVar.email = this.U.trim();
            }
        }
        if (this.d0 != null) {
            v0e v0eVar = new v0e();
            v0eVar.code = this.d0;
            v0eVar.new_settings = pedVar;
            kzdVar = v0eVar;
        } else {
            kzd kzdVar2 = new kzd();
            byte[] bArr = this.Y;
            if (bArr == null || bArr.length == 0 || (z && this.W)) {
                kzdVar2.password = new xyb();
            }
            kzdVar2.new_settings = pedVar;
            kzdVar = kzdVar2;
        }
        kzd kzdVar3 = kzdVar;
        F0();
        Utilities.e.b(new fb7((Object) this, (Object) kzdVar3, z, (Object) str, (Object) pedVar, (byte) 24));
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
        eef eefVar = this.g0;
        if (eefVar != null) {
            pm.r(eefVar);
        }
        n39 animatedDrawable = this.a.getAnimatedDrawable();
        if (!z) {
            n39[] n39VarArr = this.f0;
            if (animatedDrawable != n39VarArr[0]) {
                if (animatedDrawable != n39VarArr[1]) {
                    if (this.n.length() == 0) {
                        if (animatedDrawable != null) {
                        }
                    }
                    eef eefVar2 = new eef(this, (byte) 4);
                    this.g0 = eefVar2;
                    pm.i3(eefVar2, Utilities.b.nextInt(2000) + 5000);
                }
            }
        }
        int nextInt = Utilities.b.nextInt() % 2;
        p39 p39Var = this.a;
        n39[] n39VarArr2 = this.f0;
        if (nextInt == 0) {
            p39Var.setAnimation(n39VarArr2[0]);
            this.f0[0].P(true, 0.0f);
        } else {
            p39Var.setAnimation(n39VarArr2[1]);
            this.f0[1].P(true, 0.0f);
        }
        if (!z) {
            this.a.d();
        }
        eef eefVar22 = new eef(this, (byte) 4);
        this.g0 = eefVar22;
        pm.i3(eefVar22, Utilities.b.nextInt(2000) + 5000);
    }

    public final void O0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(md6.M0(2131747363, null), null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = str;
        bfVar.X = str2;
        showDialog(bfVar);
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = md6.M0(2131742195, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.G(this.M, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(md6.M0(2131743284, null), null);
        alertDialog$Builder.g(md6.M0(2131750512, null), new fef(this, (byte) 4));
        fwe.X((TextView) alertDialog$Builder.o().d(-2), eve.k7, null);
    }

    public final void Q0() {
        if (this.c == null || this.simpleActionBar == null) {
            return;
        }
        boolean z = this.w.getScrollY() > this.c.getBottom() - pm.M(8.0f);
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
            ofFloat.addUpdateListener(new w5b(this, (byte) 19));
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
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        char c;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new d0f(this, (byte) 5));
        final byte b = 1;
        final byte b2 = 0;
        byte b3 = this.R;
        if (b3 == 5) {
            this.simpleActionBar.E().a(0, R.drawable.ic_ab_other).g(1, md6.M0(2131754943, null));
        }
        final byte b4 = 2;
        if (!m0()) {
            vja D = this.simpleActionBar.D(2, md6.M0(2131747786, null), null, null);
            this.H = D;
            if (b3 == 5 || b3 == 4) {
                D.c(false, false);
            } else if (b3 != 2) {
                D.a(false, false);
            }
        }
        TextView k0 = k0(context);
        this.h = k0;
        k0.setVisibility(8);
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: def
            public final /* synthetic */ mef b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b2;
                byte b6 = 1;
                mef mefVar = this.b;
                switch (b5) {
                    case 0:
                        byte b7 = mefVar.R;
                        if (b7 != 0) {
                            if (b7 != 3) {
                                if (b7 == 2) {
                                    mefVar.I0();
                                    break;
                                }
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mefVar.getParentActivity());
                                String M0 = md6.M0(2131742062, null);
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.X = M0;
                                bfVar.V = md6.M0(2131742063, null);
                                alertDialog$Builder.j(md6.M0(2131742064, null), new fef(mefVar, (byte) 1));
                                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                mefVar.showDialog(bfVar);
                                TextView textView = (TextView) bfVar.d(-1);
                                if (textView != null) {
                                    fwe.X(textView, eve.k7, null);
                                    break;
                                }
                            }
                        } else {
                            mefVar.F0();
                            v0e v0eVar = new v0e();
                            v0eVar.code = mefVar.d0;
                            mefVar.getConnectionsManager().sendRequest(v0eVar, new gef(mefVar, b6));
                            break;
                        }
                        break;
                    case 1:
                        if (mefVar.R == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.a0 = true;
                            twoStepVerificationActivity.H = mefVar.X;
                            twoStepVerificationActivity.I = false;
                            twoStepVerificationActivity.b0 = mefVar.M;
                            mefVar.presentFragment(twoStepVerificationActivity, true);
                            g76 g76Var = mefVar.j0;
                            if (g76Var != null) {
                                pm.h3(g76Var);
                                mefVar.j0 = null;
                                break;
                            }
                        }
                        break;
                    case 2:
                        mefVar.K0();
                        break;
                    case 3:
                        byte b8 = mefVar.R;
                        mefVar.P = true;
                        TransformationMethod transformationMethod = mefVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = mefVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            fwe.s(mefVar.K, eve.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && mefVar.n.length() > 0 && mefVar.n.hasFocus()) {
                                mefVar.f0[3].L(-1);
                                n39 animatedDrawable = mefVar.a.getAnimatedDrawable();
                                n39 n39Var = mefVar.f0[3];
                                if (animatedDrawable != n39Var) {
                                    mefVar.a.setAnimation(n39Var);
                                    mefVar.f0[3].J(18, false, false);
                                }
                                mefVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            fwe.s(mefVar.K, eve.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && mefVar.n.length() > 0 && mefVar.n.hasFocus()) {
                                mefVar.f0[3].L(18);
                                n39 animatedDrawable2 = mefVar.a.getAnimatedDrawable();
                                n39 n39Var2 = mefVar.f0[3];
                                if (animatedDrawable2 != n39Var2) {
                                    mefVar.a.setAnimation(n39Var2);
                                }
                                mefVar.f0[3].P(false, 0.0f);
                                mefVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = mefVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        mefVar.P = false;
                        break;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(mefVar.getParentActivity());
                        alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                        alertDialog$Builder2.j(md6.M0(2131745646, null), new fef(mefVar, (byte) 0));
                        String M02 = md6.M0(2131745621, null);
                        bf bfVar2 = alertDialog$Builder2.a;
                        bfVar2.V = M02;
                        bfVar2.X = md6.M0(2131745602, null);
                        mefVar.showDialog(bfVar2);
                        break;
                    default:
                        mefVar.n0();
                        break;
                }
            }
        });
        p39 p39Var = new p39(context);
        this.a = p39Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        p39Var.setScaleType(scaleType);
        this.a.setTag(-33024);
        if (b3 == 2 && pm.Q1()) {
            this.a.setVisibility(8);
        } else if (!m0()) {
            p39 p39Var2 = this.a;
            Point point = pm.q;
            p39Var2.setVisibility(point.x > point.y ? 8 : 0);
        }
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTag(-33024);
        TextView textView2 = this.c;
        int i = eve.A6;
        fwe.X(textView2, i, null);
        this.c.setGravity(1);
        this.c.setPadding(pm.M(20.0f), 0, pm.M(20.0f), 0);
        coa coaVar = new coa(context);
        this.d = coaVar;
        coaVar.setTag(-33024);
        fwe.X(this.d, eve.x6, null);
        this.d.setGravity(1);
        this.d.setLineSpacing(pm.M(2.0f), 1.0f);
        this.d.setTextSize(1, 15.0f);
        this.d.setVisibility(8);
        this.d.setPadding(pm.M(20.0f), 0, pm.M(20.0f), 0);
        TextView k02 = k0(context);
        this.e = k02;
        k02.setVisibility(8);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: def
            public final /* synthetic */ mef b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b;
                byte b6 = 1;
                mef mefVar = this.b;
                switch (b5) {
                    case 0:
                        byte b7 = mefVar.R;
                        if (b7 != 0) {
                            if (b7 != 3) {
                                if (b7 == 2) {
                                    mefVar.I0();
                                    break;
                                }
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mefVar.getParentActivity());
                                String M0 = md6.M0(2131742062, null);
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.X = M0;
                                bfVar.V = md6.M0(2131742063, null);
                                alertDialog$Builder.j(md6.M0(2131742064, null), new fef(mefVar, (byte) 1));
                                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                mefVar.showDialog(bfVar);
                                TextView textView3 = (TextView) bfVar.d(-1);
                                if (textView3 != null) {
                                    fwe.X(textView3, eve.k7, null);
                                    break;
                                }
                            }
                        } else {
                            mefVar.F0();
                            v0e v0eVar = new v0e();
                            v0eVar.code = mefVar.d0;
                            mefVar.getConnectionsManager().sendRequest(v0eVar, new gef(mefVar, b6));
                            break;
                        }
                        break;
                    case 1:
                        if (mefVar.R == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.a0 = true;
                            twoStepVerificationActivity.H = mefVar.X;
                            twoStepVerificationActivity.I = false;
                            twoStepVerificationActivity.b0 = mefVar.M;
                            mefVar.presentFragment(twoStepVerificationActivity, true);
                            g76 g76Var = mefVar.j0;
                            if (g76Var != null) {
                                pm.h3(g76Var);
                                mefVar.j0 = null;
                                break;
                            }
                        }
                        break;
                    case 2:
                        mefVar.K0();
                        break;
                    case 3:
                        byte b8 = mefVar.R;
                        mefVar.P = true;
                        TransformationMethod transformationMethod = mefVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = mefVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            fwe.s(mefVar.K, eve.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && mefVar.n.length() > 0 && mefVar.n.hasFocus()) {
                                mefVar.f0[3].L(-1);
                                n39 animatedDrawable = mefVar.a.getAnimatedDrawable();
                                n39 n39Var = mefVar.f0[3];
                                if (animatedDrawable != n39Var) {
                                    mefVar.a.setAnimation(n39Var);
                                    mefVar.f0[3].J(18, false, false);
                                }
                                mefVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            fwe.s(mefVar.K, eve.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && mefVar.n.length() > 0 && mefVar.n.hasFocus()) {
                                mefVar.f0[3].L(18);
                                n39 animatedDrawable2 = mefVar.a.getAnimatedDrawable();
                                n39 n39Var2 = mefVar.f0[3];
                                if (animatedDrawable2 != n39Var2) {
                                    mefVar.a.setAnimation(n39Var2);
                                }
                                mefVar.f0[3].P(false, 0.0f);
                                mefVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = mefVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        mefVar.P = false;
                        break;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(mefVar.getParentActivity());
                        alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                        alertDialog$Builder2.j(md6.M0(2131745646, null), new fef(mefVar, (byte) 0));
                        String M02 = md6.M0(2131745621, null);
                        bf bfVar2 = alertDialog$Builder2.a;
                        bfVar2.V = M02;
                        bfVar2.X = md6.M0(2131745602, null);
                        mefVar.showDialog(bfVar2);
                        break;
                    default:
                        mefVar.n0();
                        break;
                }
            }
        });
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        this.b.setGravity(17);
        fwe.X(this.b, eve.Bi, null);
        this.b.setTextSize(1, 15.0f);
        this.b.setTypeface(pm.o());
        this.b.setBackground(wue.f(eve.xi, 25.0f));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: def
            public final /* synthetic */ mef b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b4;
                byte b6 = 1;
                mef mefVar = this.b;
                switch (b5) {
                    case 0:
                        byte b7 = mefVar.R;
                        if (b7 != 0) {
                            if (b7 != 3) {
                                if (b7 == 2) {
                                    mefVar.I0();
                                    break;
                                }
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mefVar.getParentActivity());
                                String M0 = md6.M0(2131742062, null);
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.X = M0;
                                bfVar.V = md6.M0(2131742063, null);
                                alertDialog$Builder.j(md6.M0(2131742064, null), new fef(mefVar, (byte) 1));
                                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                mefVar.showDialog(bfVar);
                                TextView textView32 = (TextView) bfVar.d(-1);
                                if (textView32 != null) {
                                    fwe.X(textView32, eve.k7, null);
                                    break;
                                }
                            }
                        } else {
                            mefVar.F0();
                            v0e v0eVar = new v0e();
                            v0eVar.code = mefVar.d0;
                            mefVar.getConnectionsManager().sendRequest(v0eVar, new gef(mefVar, b6));
                            break;
                        }
                        break;
                    case 1:
                        if (mefVar.R == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.a0 = true;
                            twoStepVerificationActivity.H = mefVar.X;
                            twoStepVerificationActivity.I = false;
                            twoStepVerificationActivity.b0 = mefVar.M;
                            mefVar.presentFragment(twoStepVerificationActivity, true);
                            g76 g76Var = mefVar.j0;
                            if (g76Var != null) {
                                pm.h3(g76Var);
                                mefVar.j0 = null;
                                break;
                            }
                        }
                        break;
                    case 2:
                        mefVar.K0();
                        break;
                    case 3:
                        byte b8 = mefVar.R;
                        mefVar.P = true;
                        TransformationMethod transformationMethod = mefVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = mefVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            fwe.s(mefVar.K, eve.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && mefVar.n.length() > 0 && mefVar.n.hasFocus()) {
                                mefVar.f0[3].L(-1);
                                n39 animatedDrawable = mefVar.a.getAnimatedDrawable();
                                n39 n39Var = mefVar.f0[3];
                                if (animatedDrawable != n39Var) {
                                    mefVar.a.setAnimation(n39Var);
                                    mefVar.f0[3].J(18, false, false);
                                }
                                mefVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            fwe.s(mefVar.K, eve.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && mefVar.n.length() > 0 && mefVar.n.hasFocus()) {
                                mefVar.f0[3].L(18);
                                n39 animatedDrawable2 = mefVar.a.getAnimatedDrawable();
                                n39 n39Var2 = mefVar.f0[3];
                                if (animatedDrawable2 != n39Var2) {
                                    mefVar.a.setAnimation(n39Var2);
                                }
                                mefVar.f0[3].P(false, 0.0f);
                                mefVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = mefVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        mefVar.P = false;
                        break;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(mefVar.getParentActivity());
                        alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                        alertDialog$Builder2.j(md6.M0(2131745646, null), new fef(mefVar, (byte) 0));
                        String M02 = md6.M0(2131745621, null);
                        bf bfVar2 = alertDialog$Builder2.a;
                        bfVar2.V = M02;
                        bfVar2.X = md6.M0(2131745602, null);
                        mefVar.showDialog(bfVar2);
                        break;
                    default:
                        mefVar.n0();
                        break;
                }
            }
        });
        byte b5 = 7;
        if (b3 == 6 || b3 == 7 || b3 == 9) {
            c = 2;
            this.c.setTypeface(pm.o());
            this.c.setTextSize(1, 24.0f);
        } else {
            c = 2;
            this.c.setTypeface(pm.o());
            this.c.setTextSize(1, 20.0f);
        }
        t1 t1Var = new t1(context, (byte) 13);
        this.x = t1Var;
        t1Var.setOrientation(1);
        by9 by9Var = new by9(context, this.x, this.resourceProvider, false);
        this.w = by9Var;
        by9Var.setFillViewport(true);
        this.w.setDrawBackground(true);
        this.w.setVerticalScrollBarEnabled(false);
        this.w.setOverScrollMode(0);
        this.w.addView(this.x, new FrameLayout.LayoutParams(-1, -2));
        if (m0()) {
            this.x.setGravity(17);
            this.x.addView(this.a, f2i.r(-2, -2, 1));
            this.x.addView(this.c, f2i.t(-1, -2, 1, 0, 16, 0, 0));
            this.x.addView(this.d, f2i.t(-1, -2, 1, 0, 12, 0, 0));
            this.x.addView(new Space(context), f2i.o(-1, 82));
            nia niaVar = new nia((byte) 12, context, this);
            niaVar.addView(this.w, f2i.c(-1.0f, -1));
            niaVar.addView(this.b, f2i.d(-1, 50.0f, 80, 16.0f, 0.0f, 16.0f, 16.0f));
            this.fragmentView = niaVar;
        } else {
            w91 w91Var = new w91((byte) 10, context, this);
            w91Var.addView(this.w);
            this.w.P.add(new eef(this, b5));
            this.x.addView(this.a, f2i.t(-2, -2, 49, 0, 8, 0, 0));
            this.x.addView(this.c, f2i.t(-1, -2, 49, 0, 12, 0, 0));
            this.x.addView(this.d, f2i.t(-1, -2, 49, 0, 8, 0, 0));
            byte b6 = 20;
            this.x.addView(new Space(context), f2i.o(-1, 20));
            this.r = new FrameLayout(context);
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.n = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 17.0f);
            this.n.setPadding(0, 0, 0, 0);
            fwe.v(this.n, eve.f6, null);
            fwe.X(this.n, i, null);
            fwe.D(this.n, eve.B6, null);
            this.n.setBackground(null);
            this.n.setMaxLines(1);
            this.n.setLines(1);
            this.n.setGravity(19);
            this.n.setCursorSize(pm.M(20.0f));
            this.n.setSingleLine(true);
            this.n.setCursorWidth(1.5f);
            this.n.setOnEditorActionListener(new kef(this, b2));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.addView(this.n, f2i.q(0, -2, 1.0f, 16, 21, 15, 0, 15));
            e7 e7Var = new e7((byte) 5, context, this);
            this.K = e7Var;
            e7Var.setImageResource(R.drawable.msg_message);
            this.K.setScaleType(scaleType);
            this.K.setContentDescription(md6.M0(2131743283, null));
            e7 e7Var2 = this.K;
            int i2 = eve.c6;
            fwe.R(e7Var2, eve.d0(eve.v0(null, i2, false), 1, -1), null, fwe.M(i2), null);
            fwe.s(this.K, eve.Ie, null, PorterDuff.Mode.MULTIPLY);
            pm.Y3(this.K, false, 0.1f, true, false);
            final byte b7 = 3;
            this.K.setOnClickListener(new View.OnClickListener(this) { // from class: def
                public final /* synthetic */ mef b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b7;
                    byte b62 = 1;
                    mef mefVar = this.b;
                    switch (b52) {
                        case 0:
                            byte b72 = mefVar.R;
                            if (b72 != 0) {
                                if (b72 != 3) {
                                    if (b72 == 2) {
                                        mefVar.I0();
                                        break;
                                    }
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mefVar.getParentActivity());
                                    String M0 = md6.M0(2131742062, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.X = M0;
                                    bfVar.V = md6.M0(2131742063, null);
                                    alertDialog$Builder.j(md6.M0(2131742064, null), new fef(mefVar, (byte) 1));
                                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                    mefVar.showDialog(bfVar);
                                    TextView textView32 = (TextView) bfVar.d(-1);
                                    if (textView32 != null) {
                                        fwe.X(textView32, eve.k7, null);
                                        break;
                                    }
                                }
                            } else {
                                mefVar.F0();
                                v0e v0eVar = new v0e();
                                v0eVar.code = mefVar.d0;
                                mefVar.getConnectionsManager().sendRequest(v0eVar, new gef(mefVar, b62));
                                break;
                            }
                            break;
                        case 1:
                            if (mefVar.R == 8) {
                                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                twoStepVerificationActivity.a0 = true;
                                twoStepVerificationActivity.H = mefVar.X;
                                twoStepVerificationActivity.I = false;
                                twoStepVerificationActivity.b0 = mefVar.M;
                                mefVar.presentFragment(twoStepVerificationActivity, true);
                                g76 g76Var = mefVar.j0;
                                if (g76Var != null) {
                                    pm.h3(g76Var);
                                    mefVar.j0 = null;
                                    break;
                                }
                            }
                            break;
                        case 2:
                            mefVar.K0();
                            break;
                        case 3:
                            byte b8 = mefVar.R;
                            mefVar.P = true;
                            TransformationMethod transformationMethod = mefVar.n.getTransformationMethod();
                            EditTextBoldCursor editTextBoldCursor2 = mefVar.n;
                            if (transformationMethod == null) {
                                editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                fwe.s(mefVar.K, eve.Ie, null, PorterDuff.Mode.MULTIPLY);
                                if (b8 == 0 && mefVar.n.length() > 0 && mefVar.n.hasFocus()) {
                                    mefVar.f0[3].L(-1);
                                    n39 animatedDrawable = mefVar.a.getAnimatedDrawable();
                                    n39 n39Var = mefVar.f0[3];
                                    if (animatedDrawable != n39Var) {
                                        mefVar.a.setAnimation(n39Var);
                                        mefVar.f0[3].J(18, false, false);
                                    }
                                    mefVar.a.d();
                                }
                            } else {
                                editTextBoldCursor2.setTransformationMethod(null);
                                fwe.s(mefVar.K, eve.Je, null, PorterDuff.Mode.MULTIPLY);
                                if (b8 == 0 && mefVar.n.length() > 0 && mefVar.n.hasFocus()) {
                                    mefVar.f0[3].L(18);
                                    n39 animatedDrawable2 = mefVar.a.getAnimatedDrawable();
                                    n39 n39Var2 = mefVar.f0[3];
                                    if (animatedDrawable2 != n39Var2) {
                                        mefVar.a.setAnimation(n39Var2);
                                    }
                                    mefVar.f0[3].P(false, 0.0f);
                                    mefVar.a.d();
                                }
                            }
                            EditTextBoldCursor editTextBoldCursor22 = mefVar.n;
                            editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                            mefVar.P = false;
                            break;
                        case 4:
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(mefVar.getParentActivity());
                            alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                            alertDialog$Builder2.j(md6.M0(2131745646, null), new fef(mefVar, (byte) 0));
                            String M02 = md6.M0(2131745621, null);
                            bf bfVar2 = alertDialog$Builder2.a;
                            bfVar2.V = M02;
                            bfVar2.X = md6.M0(2131745602, null);
                            mefVar.showDialog(bfVar2);
                            break;
                        default:
                            mefVar.n0();
                            break;
                    }
                }
            });
            linearLayout.addView(this.K, f2i.t(36, 36, 16, 6, 0, 12, 0));
            this.n.addTextChangedListener(new lef(this, b2));
            this.r.addView(linearLayout, f2i.e(-1, -2, 16));
            this.x.addView(this.r, f2i.o(-1, -2));
            o43 o43Var = new o43(context);
            this.e0 = o43Var;
            o43Var.setVisibility(8);
            w91Var.addView(this.e0);
            xg6 xg6Var = new xg6((byte) 3, context, this);
            this.s = xg6Var;
            xg6Var.setTag(-33024);
            this.s.b(6, 1);
            for (zj2 zj2Var : this.s.f) {
                zj2Var.setShowSoftInputOnFocusCompat(!l0());
                zj2Var.addTextChangedListener(new z82(this));
                zj2Var.setOnFocusChangeListener(new xt0(this, b6));
            }
            this.s.setVisibility(8);
            this.x.addView(this.s, f2i.t(-2, -2, 1, 0, 4, 0, 8));
            uba ubaVar = new uba(context, (s98) null);
            this.y = ubaVar;
            this.x.addView(ubaVar, f2i.o(-1, -2));
            this.x.addView(this.e, f2i.o(-1, 50));
            if (b3 == 4) {
                TextView k03 = k0(context);
                this.f = k03;
                k03.setText(md6.M0(2131745604, null));
                this.x.addView(this.f, f2i.o(-1, 50));
                final byte b8 = 4;
                this.f.setOnClickListener(new View.OnClickListener(this) { // from class: def
                    public final /* synthetic */ mef b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b8;
                        byte b62 = 1;
                        mef mefVar = this.b;
                        switch (b52) {
                            case 0:
                                byte b72 = mefVar.R;
                                if (b72 != 0) {
                                    if (b72 != 3) {
                                        if (b72 == 2) {
                                            mefVar.I0();
                                            break;
                                        }
                                    } else {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mefVar.getParentActivity());
                                        String M0 = md6.M0(2131742062, null);
                                        bf bfVar = alertDialog$Builder.a;
                                        bfVar.X = M0;
                                        bfVar.V = md6.M0(2131742063, null);
                                        alertDialog$Builder.j(md6.M0(2131742064, null), new fef(mefVar, (byte) 1));
                                        alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                        mefVar.showDialog(bfVar);
                                        TextView textView32 = (TextView) bfVar.d(-1);
                                        if (textView32 != null) {
                                            fwe.X(textView32, eve.k7, null);
                                            break;
                                        }
                                    }
                                } else {
                                    mefVar.F0();
                                    v0e v0eVar = new v0e();
                                    v0eVar.code = mefVar.d0;
                                    mefVar.getConnectionsManager().sendRequest(v0eVar, new gef(mefVar, b62));
                                    break;
                                }
                                break;
                            case 1:
                                if (mefVar.R == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.a0 = true;
                                    twoStepVerificationActivity.H = mefVar.X;
                                    twoStepVerificationActivity.I = false;
                                    twoStepVerificationActivity.b0 = mefVar.M;
                                    mefVar.presentFragment(twoStepVerificationActivity, true);
                                    g76 g76Var = mefVar.j0;
                                    if (g76Var != null) {
                                        pm.h3(g76Var);
                                        mefVar.j0 = null;
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                mefVar.K0();
                                break;
                            case 3:
                                byte b82 = mefVar.R;
                                mefVar.P = true;
                                TransformationMethod transformationMethod = mefVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor2 = mefVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    fwe.s(mefVar.K, eve.Ie, null, PorterDuff.Mode.MULTIPLY);
                                    if (b82 == 0 && mefVar.n.length() > 0 && mefVar.n.hasFocus()) {
                                        mefVar.f0[3].L(-1);
                                        n39 animatedDrawable = mefVar.a.getAnimatedDrawable();
                                        n39 n39Var = mefVar.f0[3];
                                        if (animatedDrawable != n39Var) {
                                            mefVar.a.setAnimation(n39Var);
                                            mefVar.f0[3].J(18, false, false);
                                        }
                                        mefVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor2.setTransformationMethod(null);
                                    fwe.s(mefVar.K, eve.Je, null, PorterDuff.Mode.MULTIPLY);
                                    if (b82 == 0 && mefVar.n.length() > 0 && mefVar.n.hasFocus()) {
                                        mefVar.f0[3].L(18);
                                        n39 animatedDrawable2 = mefVar.a.getAnimatedDrawable();
                                        n39 n39Var2 = mefVar.f0[3];
                                        if (animatedDrawable2 != n39Var2) {
                                            mefVar.a.setAnimation(n39Var2);
                                        }
                                        mefVar.f0[3].P(false, 0.0f);
                                        mefVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor22 = mefVar.n;
                                editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                                mefVar.P = false;
                                break;
                            case 4:
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(mefVar.getParentActivity());
                                alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                                alertDialog$Builder2.j(md6.M0(2131745646, null), new fef(mefVar, (byte) 0));
                                String M02 = md6.M0(2131745621, null);
                                bf bfVar2 = alertDialog$Builder2.a;
                                bfVar2.V = M02;
                                bfVar2.X = md6.M0(2131745602, null);
                                mefVar.showDialog(bfVar2);
                                break;
                            default:
                                mefVar.n0();
                                break;
                        }
                    }
                });
            }
            this.x.addView(this.h, f2i.o(-1, 50));
            this.fragmentView = w91Var;
        }
        fwe.h(eve.U6, null, this.fragmentView);
        switch (b3) {
            case 0:
            case 1:
                if (this.X.has_password) {
                    this.simpleActionBar.setTitle(md6.M0(2131746742, null));
                    this.c.setText(md6.M0(2131746742, null));
                } else {
                    String M0 = md6.M0(b3 == 0 ? 2131751628 : 2131745944, null);
                    this.simpleActionBar.setTitle(M0);
                    this.c.setText(M0);
                }
                if (!TextUtils.isEmpty(this.d0)) {
                    this.h.setVisibility(0);
                    this.h.setText(md6.M0(2131742064, null));
                }
                this.n.setHint(md6.M0(b3 == 0 ? 2131751039 : 2131745944, null));
                this.n.setContentDescription(md6.M0(b3 == 0 ? 2131751039 : 2131745944, null));
                this.n.setImeOptions(268435461);
                this.n.setInputType(jq7.M1);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                this.L = b3 == 0;
                pm.Y3(this.K, false, 0.1f, true, false);
                n39[] n39VarArr = new n39[7];
                this.f0 = n39VarArr;
                n39VarArr[0] = new n39(R.raw.tsv_setup_monkey_idle1, pm.M(120.0f), pm.M(120.0f), true, null);
                this.f0[1] = new n39(R.raw.tsv_setup_monkey_idle2, pm.M(120.0f), pm.M(120.0f), true, null);
                this.f0[c] = new n39(R.raw.tsv_monkey_close, pm.M(120.0f), pm.M(120.0f), true, null);
                this.f0[3] = new n39(R.raw.tsv_setup_monkey_peek, pm.M(120.0f), pm.M(120.0f), true, null);
                this.f0[4] = new n39(R.raw.tsv_setup_monkey_close_and_peek_to_idle, pm.M(120.0f), pm.M(120.0f), true, null);
                this.f0[5] = new n39(R.raw.tsv_setup_monkey_close_and_peek, pm.M(120.0f), pm.M(120.0f), true, null);
                this.f0[6] = new n39(R.raw.tsv_setup_monkey_tracking, pm.M(120.0f), pm.M(120.0f), true, null);
                n39 n39Var = this.f0[6];
                n39Var.h = true;
                n39Var.L(19);
                this.f0[c].O(97, this.i0);
                N0(true);
                if (b3 == 1) {
                    eef eefVar = this.g0;
                    if (eefVar != null) {
                        pm.r(eefVar);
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
                this.simpleActionBar.setTitle(md6.M0(2131746976, null));
                this.h.setVisibility(0);
                this.h.setText(md6.M0(2131742064, null));
                this.c.setText(md6.M0(2131746976, null));
                this.d.setText(md6.M0(2131746975, null));
                this.d.setVisibility(0);
                this.n.setHint(md6.M0(2131746974, null));
                this.n.setContentDescription(md6.M0(2131746974, null));
                this.n.setImeOptions(268435461);
                this.a.f(R.raw.tsv_setup_hint, jq7.E1, jq7.E1, null);
                this.a.d();
                break;
            case 3:
                this.simpleActionBar.setTitle(md6.M0(2131745875, null));
                if (!this.c0) {
                    this.h.setText(md6.M0(2131742064, null));
                }
                this.c.setText(md6.M0(2131745875, null));
                this.d.setText(md6.M0(2131745876, null));
                this.d.setVisibility(0);
                this.n.setHint(md6.M0(2131746908, null));
                this.n.setContentDescription(md6.M0(2131746908, null));
                this.n.setImeOptions(268435461);
                this.n.setInputType(33);
                this.a.f(R.raw.tsv_setup_email_sent, jq7.E1, jq7.E1, null);
                this.a.d();
                break;
            case 4:
                this.simpleActionBar.setTitle(md6.M0(2131746969, null));
                this.c.setText(md6.M0(2131746969, null));
                this.e0.setVisibility(0);
                this.r.setVisibility(8);
                String str = this.X.email_unconfirmed_pattern;
                String str2 = str != null ? str : "";
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str2);
                int indexOf = str2.indexOf(42);
                int lastIndexOf = str2.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ute uteVar = new ute();
                    uteVar.a |= 256;
                    uteVar.b = indexOf;
                    int i4 = lastIndexOf + 1;
                    uteVar.c = i4;
                    valueOf.setSpan(new vte(uteVar, 0), indexOf, i4, 0);
                }
                this.d.setText(pm.n0(md6.M0(2131745608, null), valueOf));
                this.d.setVisibility(0);
                this.s.setVisibility(0);
                this.a.f(R.raw.tsv_setup_mail, jq7.E1, jq7.E1, null);
                this.a.d();
                break;
            case 5:
                this.simpleActionBar.setTitle(md6.M0(2131742970, null));
                this.c.setText(md6.M0(2131742970, null));
                this.r.setVisibility(8);
                this.e0.setVisibility(0);
                coa coaVar2 = this.d;
                String str3 = this.X.email_unconfirmed_pattern;
                coaVar2.setText(md6.a0("EmailPasswordConfirmText2", null, 2131751122, str3 != null ? str3 : ""));
                this.d.setVisibility(0);
                this.h.setVisibility(0);
                this.h.setText(md6.M0(2131745649, null));
                final byte b9 = 5;
                this.h.setOnClickListener(new View.OnClickListener(this) { // from class: def
                    public final /* synthetic */ mef b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b9;
                        byte b62 = 1;
                        mef mefVar = this.b;
                        switch (b52) {
                            case 0:
                                byte b72 = mefVar.R;
                                if (b72 != 0) {
                                    if (b72 != 3) {
                                        if (b72 == 2) {
                                            mefVar.I0();
                                            break;
                                        }
                                    } else {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mefVar.getParentActivity());
                                        String M02 = md6.M0(2131742062, null);
                                        bf bfVar = alertDialog$Builder.a;
                                        bfVar.X = M02;
                                        bfVar.V = md6.M0(2131742063, null);
                                        alertDialog$Builder.j(md6.M0(2131742064, null), new fef(mefVar, (byte) 1));
                                        alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                        mefVar.showDialog(bfVar);
                                        TextView textView32 = (TextView) bfVar.d(-1);
                                        if (textView32 != null) {
                                            fwe.X(textView32, eve.k7, null);
                                            break;
                                        }
                                    }
                                } else {
                                    mefVar.F0();
                                    v0e v0eVar = new v0e();
                                    v0eVar.code = mefVar.d0;
                                    mefVar.getConnectionsManager().sendRequest(v0eVar, new gef(mefVar, b62));
                                    break;
                                }
                                break;
                            case 1:
                                if (mefVar.R == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.a0 = true;
                                    twoStepVerificationActivity.H = mefVar.X;
                                    twoStepVerificationActivity.I = false;
                                    twoStepVerificationActivity.b0 = mefVar.M;
                                    mefVar.presentFragment(twoStepVerificationActivity, true);
                                    g76 g76Var = mefVar.j0;
                                    if (g76Var != null) {
                                        pm.h3(g76Var);
                                        mefVar.j0 = null;
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                mefVar.K0();
                                break;
                            case 3:
                                byte b82 = mefVar.R;
                                mefVar.P = true;
                                TransformationMethod transformationMethod = mefVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor22 = mefVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor22.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    fwe.s(mefVar.K, eve.Ie, null, PorterDuff.Mode.MULTIPLY);
                                    if (b82 == 0 && mefVar.n.length() > 0 && mefVar.n.hasFocus()) {
                                        mefVar.f0[3].L(-1);
                                        n39 animatedDrawable = mefVar.a.getAnimatedDrawable();
                                        n39 n39Var2 = mefVar.f0[3];
                                        if (animatedDrawable != n39Var2) {
                                            mefVar.a.setAnimation(n39Var2);
                                            mefVar.f0[3].J(18, false, false);
                                        }
                                        mefVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor22.setTransformationMethod(null);
                                    fwe.s(mefVar.K, eve.Je, null, PorterDuff.Mode.MULTIPLY);
                                    if (b82 == 0 && mefVar.n.length() > 0 && mefVar.n.hasFocus()) {
                                        mefVar.f0[3].L(18);
                                        n39 animatedDrawable2 = mefVar.a.getAnimatedDrawable();
                                        n39 n39Var22 = mefVar.f0[3];
                                        if (animatedDrawable2 != n39Var22) {
                                            mefVar.a.setAnimation(n39Var22);
                                        }
                                        mefVar.f0[3].P(false, 0.0f);
                                        mefVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor222 = mefVar.n;
                                editTextBoldCursor222.setSelection(editTextBoldCursor222.length());
                                mefVar.P = false;
                                break;
                            case 4:
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(mefVar.getParentActivity());
                                alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                                alertDialog$Builder2.j(md6.M0(2131745646, null), new fef(mefVar, (byte) 0));
                                String M022 = md6.M0(2131745621, null);
                                bf bfVar2 = alertDialog$Builder2.a;
                                bfVar2.V = M022;
                                bfVar2.X = md6.M0(2131745602, null);
                                mefVar.showDialog(bfVar2);
                                break;
                            default:
                                mefVar.n0();
                                break;
                        }
                    }
                });
                this.s.setVisibility(0);
                this.a.f(R.raw.tsv_setup_mail, jq7.E1, jq7.E1, null);
                this.a.d();
                break;
            case 6:
                this.c.setText(md6.M0(2131743282, null));
                this.d.setText(md6.M0(2131745071, null));
                this.b.setText(md6.M0(2131743284, null));
                this.d.setVisibility(0);
                this.a.f(R.raw.tsv_setup_intro, jq7.V1, jq7.V1, null);
                this.a.d();
                break;
            case 7:
                this.c.setText(md6.M0(2131743286, null));
                this.d.setText(md6.M0(2131743285, null));
                if (this.b0) {
                    this.b.setText(md6.M0(2131743288, null));
                } else {
                    boolean z = this.N;
                    TextView textView4 = this.b;
                    if (z) {
                        textView4.setText(md6.M0(2131751694, null));
                    } else {
                        textView4.setText(md6.M0(2131743287, null));
                    }
                }
                this.d.setVisibility(0);
                this.a.f(R.raw.wallet_allset, jq7.p2, jq7.p2, null);
                this.a.d();
                break;
            case 8:
                this.simpleActionBar.setTitle(md6.M0(2131746748, null));
                this.c.setText(md6.M0(2131746748, null));
                this.d.setText(md6.M0(2131752083, null));
                this.d.setVisibility(0);
                this.e.setText(md6.M0(2131750509, null));
                this.e.setVisibility(0);
                this.n.setHint(md6.M0(2131748332, null));
                this.n.setContentDescription(md6.M0(2131748332, null));
                this.n.setImeOptions(268435462);
                this.n.setInputType(jq7.M1);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                this.a.f(R.raw.wallet_science, jq7.E1, jq7.E1, null);
                this.a.d();
                break;
            case 9:
                this.c.setText(md6.M0(2131752082, null));
                this.d.setText(md6.M0(2131752081, null));
                this.b.setText(md6.M0(2131752084, null));
                this.d.setVisibility(0);
                this.a.f(R.raw.wallet_perfect, jq7.V1, jq7.V1, null);
                this.a.d();
                break;
        }
        EditTextBoldCursor editTextBoldCursor3 = this.n;
        if (editTextBoldCursor3 != null) {
            editTextBoldCursor3.addTextChangedListener(new lef(this, b));
        }
        R0();
        sja sjaVar = this.simpleActionBar;
        if (sjaVar != null) {
            sjaVar.setTitlesAlpha(0.0f);
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        if (this.M < 0 || this.parentLayout.getFragmentStack().size() != 1) {
            super.finishFragment();
            return;
        }
        Bundle m = sr2.m("afterSignup", true);
        dl6 dl6Var = new dl6();
        dl6Var.B0(m);
        presentFragment(dl6Var, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final by9 getScrollViewForSimpleGlass() {
        return this.w;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.n, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.B6));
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

    public final void j0(Runnable runnable) {
        int i = 0;
        while (true) {
            xg6 xg6Var = this.s;
            zj2[] zj2VarArr = xg6Var.f;
            if (i >= zj2VarArr.length) {
                xg6Var.postDelayed(new qwe((Object) this, (Object) runnable, (byte) 24), (zj2VarArr.length * 75) + 350);
                return;
            } else {
                zj2 zj2Var = zj2VarArr[i];
                zj2Var.postDelayed(new a28(zj2Var, (byte) 1), i * 75);
                i++;
            }
        }
    }

    public final boolean l0() {
        byte b = this.R;
        if ((b != 5 && b != 4) || pm.S1()) {
            return false;
        }
        Point point = pm.q;
        return point.x < point.y && !pm.E1();
    }

    public final boolean m0() {
        byte b = this.R;
        return b == 6 || b == 9 || b == 7;
    }

    public final void n0() {
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new vxd(), new gf1((byte) 2));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = md6.M0(2131745648, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.X = M0;
        bfVar.V = md6.M0(2131743282, null);
        alertDialog$Builder.j(md6.M0(2131747363, null), null);
        showDialog(bfVar);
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
            if (this.R == 2 && pm.Q1()) {
                this.a.setVisibility(8);
            } else if (!m0()) {
                p39 p39Var = this.a;
                Point point = pm.q;
                p39Var.setVisibility(point.x > point.y ? 8 : 0);
            }
        }
        o43 o43Var = this.e0;
        if (o43Var != null) {
            o43Var.setVisibility(l0() ? 0 : 8);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.Q = false;
        eef eefVar = this.g0;
        if (eefVar != null) {
            pm.r(eefVar);
            this.g0 = null;
        }
        if (this.f0 != null) {
            int i = 0;
            while (true) {
                n39[] n39VarArr = this.f0;
                if (i >= n39VarArr.length) {
                    break;
                }
                n39VarArr[i].y(false);
                i++;
            }
            this.f0 = null;
        }
        pm.C2(getParentActivity(), this.classGuid);
        if (l0()) {
            pm.D2(getParentActivity(), this.classGuid);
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
        pm.a3(getParentActivity(), this.classGuid);
        if (l0()) {
            pm.b3(getParentActivity(), this.classGuid);
            pm.x1(this.fragmentView);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            if (this.n != null && !l0()) {
                pm.i3(new eef(this, (byte) 0), 200L);
            }
            xg6 xg6Var = this.s;
            if (xg6Var == null || xg6Var.getVisibility() != 0) {
                return;
            }
            pm.i3(new eef(this, (byte) 1), 200L);
        }
    }

    public final /* synthetic */ void p0() {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        jq7.f(this.currentAccount).k(jq7.r0, new Object[0]);
        finishFragment();
    }

    public final void r0(bvb bvbVar, TLObject tLObject) {
        if (bvbVar == null) {
            oed oedVar = (oed) tLObject;
            this.X = oedVar;
            if (!TwoStepVerificationActivity.h0(oedVar, false)) {
                sk.u0(getParentActivity(), md6.M0(2131743171, null), true);
                return;
            }
            this.W = !TextUtils.isEmpty(this.X.email_unconfirmed_pattern);
            TwoStepVerificationActivity.l0(this.X);
            if (!this.V && this.b0) {
                oed oedVar2 = this.X;
                if (oedVar2.has_password) {
                    rlc rlcVar = oedVar2.current_algo;
                    ntc ntcVar = oedVar2.new_secure_algo;
                    byte[] bArr = oedVar2.secure_random;
                    String str = oedVar2.has_recovery ? "1" : null;
                    String str2 = oedVar2.hint;
                    if (str2 == null) {
                        str2 = "";
                    }
                    if (!this.W && rlcVar != null) {
                        jq7.f(this.currentAccount).k(jq7.r0, null, rlcVar, ntcVar, bArr, str, str2, null, null);
                        finishFragment();
                    }
                }
            }
            if (this.Q) {
                E0();
                K0();
            }
            jq7.f(this.currentAccount).k(jq7.s0, this.X);
        }
    }

    public final /* synthetic */ void s0(bvb bvbVar, TLObject tLObject) {
        if (bvbVar == null) {
            oed oedVar = (oed) tLObject;
            this.X = oedVar;
            TwoStepVerificationActivity.l0(oedVar);
            jq7.f(this.currentAccount).k(jq7.s0, this.X);
            K0();
        }
    }

    public final void t0(bvb bvbVar) {
        if ("SRP_ID_INVALID".equals(bvbVar.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new ywd(), new gef(this, (byte) 4), 8);
            return;
        }
        E0();
        if ("PASSWORD_HASH_INVALID".equals(bvbVar.text)) {
            this.d.setText(md6.M0(2131752080, null));
            fwe.X(this.d, eve.j7, null);
            H0(true);
        } else if (!bvbVar.text.startsWith("FLOOD_WAIT")) {
            O0(md6.M0(R.string.AppName, null), bvbVar.text);
        } else {
            int intValue = Utilities.A(bvbVar.text).intValue();
            O0(md6.M0(R.string.AppName, null), md6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? md6.G(intValue, "Seconds", new Object[0]) : md6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    public final void u0(byte[] bArr) {
        zwd zwdVar = new zwd();
        rlc rlcVar = this.X.current_algo;
        byte[] c = rlcVar instanceof slc ? x8i.c(bArr, (slc) rlcVar) : null;
        fja fjaVar = new fja(this, c, (byte) 25);
        oed oedVar = this.X;
        rlc rlcVar2 = oedVar.current_algo;
        if (!(rlcVar2 instanceof slc)) {
            bvb bvbVar = new bvb();
            bvbVar.text = "PASSWORD_HASH_INVALID";
            fjaVar.run(null, bvbVar);
            return;
        }
        yyb d = x8i.d(c, oedVar.srp_id, oedVar.srp_B, (slc) rlcVar2);
        zwdVar.password = d;
        if (d != null) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(zwdVar, fjaVar, 10);
            return;
        }
        bvb bvbVar2 = new bvb();
        bvbVar2.text = "ALGO_INVALID";
        fjaVar.run(null, bvbVar2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(String str) {
        mef mefVar = new mef(this.currentAccount, 0, this.X);
        mefVar.N = this.N;
        mefVar.O.addAll(this.O);
        mefVar.O.add(this);
        mefVar.d0 = str;
        mefVar.M = this.M;
        presentFragment(mefVar, true);
    }

    public final void w0() {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        jq7 f = jq7.f(this.currentAccount);
        byte[] bArr = this.Y;
        oed oedVar = this.X;
        f.k(jq7.r0, bArr, oedVar.new_algo, oedVar.new_secure_algo, oedVar.secure_random, this.U, this.T, null, this.S);
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        oed oedVar2 = this.X;
        oedVar2.has_password = true;
        oedVar2.has_recovery = true;
        oedVar2.email_unconfirmed_pattern = "";
        twoStepVerificationActivity.I0(oedVar2, this.Y, this.Z, this.a0);
        twoStepVerificationActivity.b0 = this.M;
        presentFragment(twoStepVerificationActivity, true);
        jq7.f(this.currentAccount).k(jq7.s0, this.X);
        g76 g76Var = this.j0;
        if (g76Var != null) {
            pm.h3(g76Var);
            this.j0 = null;
        }
    }

    public final void x0() {
        byte b = 3;
        if (this.X.has_password) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(md6.M0(2131747363, null), new fef(this, b));
            boolean z = this.X.has_recovery;
            bf bfVar = alertDialog$Builder.a;
            if (z) {
                bfVar.X = md6.M0(2131742061, null);
            } else {
                bfVar.X = md6.M0(2131742060, null);
            }
            bfVar.V = md6.M0(2131742045, null);
            Dialog showDialog = showDialog(bfVar);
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
        oed oedVar = this.X;
        oedVar.has_password = true;
        oedVar.has_recovery = true;
        oedVar.email_unconfirmed_pattern = "";
        mef mefVar = new mef(7, oedVar);
        mefVar.N = this.N;
        mefVar.L0(this.Y, this.Z, this.a0, this.c0);
        mefVar.O.addAll(arrayList);
        mefVar.b0 = this.b0;
        mefVar.M = this.M;
        presentFragment(mefVar, true);
        jq7 f = jq7.f(this.currentAccount);
        byte[] bArr = this.Y;
        oed oedVar2 = this.X;
        f.k(jq7.r0, bArr, oedVar2.new_algo, oedVar2.new_secure_algo, oedVar2.secure_random, this.U, this.T, null, this.S);
        jq7.f(this.currentAccount).k(jq7.s0, this.X);
    }

    public final void y0(bvb bvbVar) {
        E0();
        if (bvbVar == null) {
            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
            oed oedVar = this.X;
            oedVar.has_recovery = false;
            oedVar.email_unconfirmed_pattern = "";
            twoStepVerificationActivity.I0(oedVar, this.Y, this.Z, this.a0);
            twoStepVerificationActivity.b0 = this.M;
            presentFragment(twoStepVerificationActivity, true);
            jq7.f(this.currentAccount).k(jq7.t0, new Object[0]);
            g76 g76Var = this.j0;
            if (g76Var != null) {
                pm.h3(g76Var);
                this.j0 = null;
            }
        }
    }

    public final /* synthetic */ void z0(TLObject tLObject, bvb bvbVar, boolean z) {
        if (bvbVar == null) {
            oed oedVar = (oed) tLObject;
            this.X = oedVar;
            TwoStepVerificationActivity.l0(oedVar);
            M0(z);
            jq7.f(this.currentAccount).k(jq7.s0, this.X);
        }
    }

    public void J0() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public mef(int i, oed oedVar) {
        super(null);
        this.L = false;
        this.M = -1;
        this.O = new ArrayList();
        this.Y = new byte[0];
        this.h0 = new eef(this, (byte) 2);
        this.i0 = new eef(this, (byte) 3);
        this.R = i;
        this.X = oedVar;
        if (oedVar == null && (i == 6 || i == 8)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new ywd(), new gef(this, (byte) 0), 10);
        } else {
            this.W = !TextUtils.isEmpty(oedVar.email_unconfirmed_pattern);
        }
    }
}
