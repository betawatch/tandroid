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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class mqc extends e {
    public c3b H;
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
    public ei9 a;
    public byte[] a0;
    public TextView b;
    public boolean b0;
    public TextView c;
    public boolean c0;
    public h7b d;
    public String d0;
    public TextView e;
    public i93 e0;
    public TextView f;
    public bi9[] f0;
    public eqc g0;
    public TextView h;
    public final Runnable h0;
    public final Runnable i0;
    public uh6 j0;
    public EditTextBoldCursor n;
    public FrameLayout r;
    public dr6 s;
    public cfa w;
    public t1 x;
    public aua y;

    /* JADX WARN: Multi-variable type inference failed */
    public mqc(int i, int i2, TL_account.Password password) {
        super(null);
        this.L = false;
        this.M = -1;
        this.O = new ArrayList();
        this.Y = new byte[0];
        this.h0 = new eqc(this, (byte) 8);
        this.i0 = new eqc(this, (byte) 0);
        this.currentAccount = i;
        this.R = i2;
        this.X = password;
        this.W = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
        if (this.X == null) {
            if (i2 == 6 || i2 == 8) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new gqc(this, (byte) 0), 10);
            }
        }
    }

    public static TextView l0(Context context) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((on6.a0 ? 5 : 3) | 16);
        textView.setPadding(cm.M(21.0f), 0, cm.M(21.0f), 0);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        m7c.X(textView, j6c.k6, null);
        textView.setBackground(j6c.K0(false));
        return textView;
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
        v18.f(this.currentAccount).k(v18.s0, this.X);
        uh6 uh6Var = this.j0;
        if (uh6Var != null) {
            cm.f3(uh6Var);
            this.j0 = null;
        }
    }

    public final void B0(TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        TL_account.Password password;
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new wa1((byte) 11, this, z), 8);
            return;
        }
        E0();
        int i = v18.r0;
        ArrayList arrayList = this.O;
        if (tL_error != null) {
            if (!"EMAIL_UNCONFIRMED".equals(tL_error.text) && !tL_error.text.startsWith("EMAIL_UNCONFIRMED_")) {
                if ("EMAIL_INVALID".equals(tL_error.text)) {
                    O0(on6.M0(R.string.AppName, null), on6.M0(2131747051, null));
                    return;
                }
                if ("EMAIL_NOT_ALLOWED".equals(tL_error.text)) {
                    O0(on6.M0(R.string.AppName, null), on6.M0(2131751159, null));
                    return;
                } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                    O0(on6.M0(R.string.AppName, null), tL_error.text);
                    return;
                } else {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    O0(on6.M0(R.string.AppName, null), on6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? on6.G(intValue, "Seconds", new Object[0]) : on6.G(intValue / 60, "Minutes", new Object[0])));
                    return;
                }
            }
            v18.f(this.currentAccount).k(i, new Object[0]);
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((e) arrayList.get(i2)).removeSelfFromStack();
            }
            v18 f = v18.f(this.currentAccount);
            TLRPC.PasswordKdfAlgo passwordKdfAlgo = passwordinputsettings.new_algo;
            TL_account.Password password2 = this.X;
            TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = password2.new_secure_algo;
            byte[] bArr2 = password2.secure_random;
            String str2 = this.U;
            f.k(i, bArr, passwordKdfAlgo, securePasswordKdfAlgo, bArr2, str2, this.T, str2, this.S);
            TL_account.Password password3 = this.X;
            password3.email_unconfirmed_pattern = this.U;
            mqc mqcVar = new mqc(5, password3);
            mqcVar.N = this.N;
            mqcVar.L0(bArr != null ? bArr : this.Y, this.Z, this.a0, this.c0);
            mqcVar.b0 = this.b0;
            mqcVar.M = this.M;
            presentFragment(mqcVar, true);
            return;
        }
        if ((tLObject instanceof TLRPC.TL_boolTrue) || (tLObject instanceof TLRPC.auth_Authorization)) {
            getMessagesController().w4(0L, "VALIDATE_PASSWORD");
            int i3 = v18.s0;
            if (z) {
                int size2 = arrayList.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    ((e) arrayList.get(i4)).removeSelfFromStack();
                }
                v18.f(this.currentAccount).k(v18.t0, new Object[0]);
                v18.f(this.currentAccount).k(i3, new Object[0]);
                finishFragment();
                return;
            }
            if (getParentActivity() != null) {
                if (this.X.has_password) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder.j(on6.M0(2131747437, null), new g8a((Object) this, (Object) bArr, (byte) 22));
                    ee eeVar = alertDialog$Builder.a;
                    if (str == null && (password = this.X) != null && password.has_password) {
                        eeVar.X = on6.M0(2131742232, null);
                    } else {
                        eeVar.X = on6.M0(2131742223, null);
                    }
                    eeVar.V = on6.M0(2131742217, null);
                    Dialog showDialog = showDialog(eeVar);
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
                    v18.f(this.currentAccount).k(i, new Object[0]);
                }
                mqc mqcVar2 = new mqc(7, this.X);
                mqcVar2.N = this.N;
                mqcVar2.L0(bArr != null ? bArr : this.Y, this.Z, this.a0, this.c0);
                mqcVar2.b0 = this.b0;
                mqcVar2.M = this.M;
                presentFragment(mqcVar2, true);
                v18.f(this.currentAccount).k(i3, this.X);
            }
        }
    }

    public final void C0(TLObject tLObject, boolean z, String str, TL_account.passwordInputSettings passwordinputsettings) {
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        if (tLObject instanceof TL_account.updatePasswordSettings) {
            TL_account.updatePasswordSettings updatepasswordsettings = (TL_account.updatePasswordSettings) tLObject;
            if (updatepasswordsettings.password == null) {
                TL_account.Password password = this.X;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
                updatepasswordsettings.password = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow ? q8a.d(this.Y, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
            }
        }
        if (z || str == null) {
            bArr = null;
            bArr2 = null;
        } else {
            byte[] j1 = cm.j1(str);
            TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = this.X.new_algo;
            if (passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                bArr2 = j1;
                bArr = q8a.c(j1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
            } else {
                bArr2 = j1;
                bArr = null;
            }
        }
        tj2 tj2Var = new tj2(this, z, bArr, str, passwordinputsettings, (byte) 5);
        if (z) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLObject, tj2Var, 10);
            return;
        }
        if (str != null && (bArr3 = this.a0) != null && bArr3.length == 32) {
            TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = this.X.new_secure_algo;
            if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                byte[] m = Utilities.m(bArr2, tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                byte[] bArr4 = new byte[32];
                System.arraycopy(m, 0, bArr4, 0, 32);
                byte[] bArr5 = new byte[16];
                System.arraycopy(m, 32, bArr5, 0, 16);
                byte[] bArr6 = new byte[32];
                System.arraycopy(this.a0, 0, bArr6, 0, 32);
                Utilities.b(bArr6, bArr4, bArr5, 0, 32, 0, 1);
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = new TLRPC.TL_secureSecretSettings();
                passwordinputsettings.new_secure_settings = tL_secureSecretSettings;
                tL_secureSecretSettings.secure_algo = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000;
                tL_secureSecretSettings.secure_secret = bArr6;
                tL_secureSecretSettings.secure_secret_id = this.Z;
                passwordinputsettings.flags |= 4;
            }
        }
        TLRPC.PasswordKdfAlgo passwordKdfAlgo3 = this.X.new_algo;
        if (!(passwordKdfAlgo3 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            tj2Var.run(null, tL_error);
            return;
        }
        if (str != null) {
            byte[] b = q8a.b(bArr2, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo3);
            passwordinputsettings.new_password_hash = b;
            if (b == null) {
                TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                tL_error2.text = "ALGO_INVALID";
                tj2Var.run(null, tL_error2);
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLObject, tj2Var, 10);
    }

    public final /* synthetic */ void D0(ValueAnimator valueAnimator) {
        this.simpleActionBar.setTitlesAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void E0() {
        c3b c3bVar = this.H;
        if (c3bVar != null) {
            c3bVar.b(false);
        }
    }

    public final void F0() {
        c3b c3bVar;
        if (getParentActivity() == null || getParentActivity().isFinishing() || (c3bVar = this.H) == null) {
            return;
        }
        c3bVar.b(true);
    }

    public final void G0() {
        for (co2 co2Var : this.s.f) {
            co2Var.setText("");
            co2Var.B(1.0f);
        }
        this.s.f[0].requestFocus();
        cm.D3(8.0f, this.s, new eqc(this, (byte) 5));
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
        cm.D3(5.0f, this.r, null);
    }

    public final void I0() {
        TL_account.Password password = this.X;
        if (password.has_recovery) {
            this.U = "";
            M0(false);
            return;
        }
        mqc mqcVar = new mqc(this.currentAccount, 3, password);
        mqcVar.N = this.N;
        mqcVar.L0(this.Y, this.Z, this.a0, this.c0);
        mqcVar.S = this.S;
        mqcVar.T = this.T;
        ArrayList arrayList = this.O;
        ArrayList arrayList2 = mqcVar.O;
        arrayList2.addAll(arrayList);
        arrayList2.add(this);
        mqcVar.b0 = this.b0;
        mqcVar.M = this.M;
        presentFragment(mqcVar);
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
                        mqc mqcVar = new mqc(this.currentAccount, this.R == 0 ? (byte) 1 : (byte) 2, this.X);
                        mqcVar.N = this.N;
                        mqcVar.S = this.n.getText().toString();
                        mqcVar.L0(this.Y, this.Z, this.a0, this.c0);
                        mqcVar.d0 = this.d0;
                        mqcVar.O.addAll(this.O);
                        mqcVar.O.add(this);
                        mqcVar.b0 = this.b0;
                        mqcVar.M = this.M;
                        presentFragment(mqcVar);
                        break;
                    } else {
                        cm.D3(5.0f, this.r, null);
                        try {
                            this.r.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        try {
                            Toast.makeText(getParentActivity(), on6.M0(2131747052, null), 0).show();
                            break;
                        } catch (Exception e) {
                            pj4.g(e, true);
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
                            Toast.makeText(getParentActivity(), on6.M0(2131747054, null), 0).show();
                        } catch (Exception e2) {
                            pj4.g(e2, true);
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
                    TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
                    tL_auth_checkRecoveryPassword.code = code;
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_checkRecoveryPassword, new x9b(this, code, (byte) 19), 10);
                    break;
                case 5:
                    TL_account.confirmPasswordEmail confirmpasswordemail = new TL_account.confirmPasswordEmail();
                    confirmpasswordemail.code = this.s.getCode();
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(confirmpasswordemail, new gqc(this, r1), 10);
                    F0();
                    break;
                case 6:
                    TL_account.Password password = this.X;
                    if (password != null) {
                        mqc mqcVar2 = new mqc(this.currentAccount, 0, password);
                        mqcVar2.N = this.N;
                        mqcVar2.b0 = this.b0;
                        mqcVar2.M = this.M;
                        presentFragment(mqcVar2, true);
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
                            uh6 uh6Var = this.j0;
                            if (uh6Var != null) {
                                cm.f3(uh6Var);
                                this.j0 = null;
                                break;
                            }
                        } else {
                            Bundle m = xv2.m("afterSignup", true);
                            iv6 iv6Var = new iv6();
                            iv6Var.B0(m);
                            presentFragment(iv6Var, true);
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
                            byte[] j1 = cm.j1(obj3);
                            F0();
                            Utilities.e.b(new hqc(this, j1, b));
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
        TL_account.updatePasswordSettings updatepasswordsettings;
        byte b = 3;
        if (z && this.W && this.X.has_password) {
            F0();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.cancelPasswordEmail(), new gqc(this, b));
            return;
        }
        String str = this.S;
        TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
        String str2 = "";
        if (z) {
            ztc.h(this.currentAccount).t();
            this.a0 = null;
            if (this.W) {
                passwordinputsettings.flags = 2;
                passwordinputsettings.email = "";
            } else {
                passwordinputsettings.flags = 3;
                passwordinputsettings.hint = "";
                passwordinputsettings.new_password_hash = new byte[0];
                passwordinputsettings.new_algo = new TLRPC.TL_passwordKdfAlgoUnknown();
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
            TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
            tL_auth_recoverPassword.code = this.d0;
            tL_auth_recoverPassword.new_settings = passwordinputsettings;
            tL_auth_recoverPassword.flags |= 1;
            updatepasswordsettings = tL_auth_recoverPassword;
        } else {
            TL_account.updatePasswordSettings updatepasswordsettings2 = new TL_account.updatePasswordSettings();
            byte[] bArr = this.Y;
            if (bArr == null || bArr.length == 0 || (z && this.W)) {
                updatepasswordsettings2.password = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            updatepasswordsettings2.new_settings = passwordinputsettings;
            updatepasswordsettings = updatepasswordsettings2;
        }
        TL_account.updatePasswordSettings updatepasswordsettings3 = updatepasswordsettings;
        F0();
        Utilities.e.b(new bn7((Object) this, (Object) updatepasswordsettings3, z, (Object) str, (Object) passwordinputsettings, (byte) 23));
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
        eqc eqcVar = this.g0;
        if (eqcVar != null) {
            cm.r(eqcVar);
        }
        bi9 animatedDrawable = this.a.getAnimatedDrawable();
        if (!z) {
            bi9[] bi9VarArr = this.f0;
            if (animatedDrawable != bi9VarArr[0]) {
                if (animatedDrawable != bi9VarArr[1]) {
                    if (this.n.length() == 0) {
                        if (animatedDrawable != null) {
                        }
                    }
                    eqc eqcVar2 = new eqc(this, (byte) 3);
                    this.g0 = eqcVar2;
                    cm.g3(eqcVar2, Utilities.b.nextInt(2000) + 5000);
                }
            }
        }
        int nextInt = Utilities.b.nextInt() % 2;
        ei9 ei9Var = this.a;
        bi9[] bi9VarArr2 = this.f0;
        if (nextInt == 0) {
            ei9Var.setAnimation(bi9VarArr2[0]);
            this.f0[0].P(true, 0.0f);
        } else {
            ei9Var.setAnimation(bi9VarArr2[1]);
            this.f0[1].P(true, 0.0f);
        }
        if (!z) {
            this.a.d();
        }
        eqc eqcVar22 = new eqc(this, (byte) 3);
        this.g0 = eqcVar22;
        cm.g3(eqcVar22, Utilities.b.nextInt(2000) + 5000);
    }

    public final void O0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(on6.M0(2131747437, null), null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = str;
        eeVar.X = str2;
        showDialog(eeVar);
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = on6.M0(2131742367, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.G(this.M, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(on6.M0(2131743455, null), null);
        alertDialog$Builder.g(on6.M0(2131750548, null), new fqc(this, (byte) 0));
        m7c.X((TextView) alertDialog$Builder.o().d(-2), j6c.k7, null);
    }

    public final void Q0() {
        if (this.c == null || this.simpleActionBar == null) {
            return;
        }
        boolean z = this.w.getScrollY() > this.c.getBottom() - cm.M(8.0f);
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
            ofFloat.addUpdateListener(new grb(this, (byte) 17));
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
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        char c;
        String str;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new kqc(this));
        final byte b = 1;
        final byte b2 = 0;
        byte b3 = this.R;
        if (b3 == 5) {
            this.simpleActionBar.C().a(0, R.drawable.ic_ab_other).g(1, on6.M0(2131754943, null));
        }
        final byte b4 = 2;
        if (!n0()) {
            c3b B = this.simpleActionBar.B(2, on6.M0(2131747860, null), null, null);
            this.H = B;
            if (b3 == 5 || b3 == 4) {
                B.c(false, false);
            } else if (b3 != 2) {
                B.a(false, false);
            }
        }
        TextView l0 = l0(context);
        this.h = l0;
        l0.setVisibility(8);
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: dqc
            public final /* synthetic */ mqc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b2;
                byte b6 = 1;
                mqc mqcVar = this.b;
                switch (b5) {
                    case 0:
                        byte b7 = mqcVar.R;
                        if (b7 != 0) {
                            if (b7 != 3) {
                                if (b7 == 2) {
                                    mqcVar.I0();
                                    break;
                                }
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mqcVar.getParentActivity());
                                String M0 = on6.M0(2131742234, null);
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.X = M0;
                                eeVar.V = on6.M0(2131742235, null);
                                alertDialog$Builder.j(on6.M0(2131742236, null), new fqc(mqcVar, (byte) 2));
                                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                mqcVar.showDialog(eeVar);
                                TextView textView = (TextView) eeVar.d(-1);
                                if (textView != null) {
                                    m7c.X(textView, j6c.k7, null);
                                    break;
                                }
                            }
                        } else {
                            mqcVar.F0();
                            TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                            tL_auth_recoverPassword.code = mqcVar.d0;
                            mqcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new gqc(mqcVar, b6));
                            break;
                        }
                        break;
                    case 1:
                        if (mqcVar.R == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.a0 = true;
                            twoStepVerificationActivity.H = mqcVar.X;
                            twoStepVerificationActivity.I = false;
                            twoStepVerificationActivity.b0 = mqcVar.M;
                            mqcVar.presentFragment(twoStepVerificationActivity, true);
                            uh6 uh6Var = mqcVar.j0;
                            if (uh6Var != null) {
                                cm.f3(uh6Var);
                                mqcVar.j0 = null;
                                break;
                            }
                        }
                        break;
                    case 2:
                        mqcVar.K0();
                        break;
                    case 3:
                        byte b8 = mqcVar.R;
                        mqcVar.P = true;
                        TransformationMethod transformationMethod = mqcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = mqcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            m7c.s(mqcVar.K, j6c.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && mqcVar.n.length() > 0 && mqcVar.n.hasFocus()) {
                                mqcVar.f0[3].L(-1);
                                bi9 animatedDrawable = mqcVar.a.getAnimatedDrawable();
                                bi9 bi9Var = mqcVar.f0[3];
                                if (animatedDrawable != bi9Var) {
                                    mqcVar.a.setAnimation(bi9Var);
                                    mqcVar.f0[3].J(18, false, false);
                                }
                                mqcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            m7c.s(mqcVar.K, j6c.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && mqcVar.n.length() > 0 && mqcVar.n.hasFocus()) {
                                mqcVar.f0[3].L(18);
                                bi9 animatedDrawable2 = mqcVar.a.getAnimatedDrawable();
                                bi9 bi9Var2 = mqcVar.f0[3];
                                if (animatedDrawable2 != bi9Var2) {
                                    mqcVar.a.setAnimation(bi9Var2);
                                }
                                mqcVar.f0[3].P(false, 0.0f);
                                mqcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = mqcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        mqcVar.P = false;
                        break;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(mqcVar.getParentActivity());
                        alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                        alertDialog$Builder2.j(on6.M0(2131745721, null), new fqc(mqcVar, (byte) 1));
                        String M02 = on6.M0(2131745696, null);
                        ee eeVar2 = alertDialog$Builder2.a;
                        eeVar2.V = M02;
                        eeVar2.X = on6.M0(2131745677, null);
                        mqcVar.showDialog(eeVar2);
                        break;
                    default:
                        mqcVar.o0();
                        break;
                }
            }
        });
        ei9 ei9Var = new ei9(context);
        this.a = ei9Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        ei9Var.setScaleType(scaleType);
        this.a.setTag(-33024);
        if (b3 == 2 && cm.P1()) {
            this.a.setVisibility(8);
        } else if (!n0()) {
            ei9 ei9Var2 = this.a;
            Point point = cm.q;
            ei9Var2.setVisibility(point.x > point.y ? 8 : 0);
        }
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTag(-33024);
        TextView textView2 = this.c;
        int i = j6c.A6;
        m7c.X(textView2, i, null);
        this.c.setGravity(1);
        this.c.setPadding(cm.M(20.0f), 0, cm.M(20.0f), 0);
        h7b h7bVar = new h7b(context);
        this.d = h7bVar;
        h7bVar.setTag(-33024);
        m7c.X(this.d, j6c.x6, null);
        this.d.setGravity(1);
        this.d.setLineSpacing(cm.M(2.0f), 1.0f);
        this.d.setTextSize(1, 15.0f);
        this.d.setVisibility(8);
        this.d.setPadding(cm.M(20.0f), 0, cm.M(20.0f), 0);
        TextView l02 = l0(context);
        this.e = l02;
        l02.setVisibility(8);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: dqc
            public final /* synthetic */ mqc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b;
                byte b6 = 1;
                mqc mqcVar = this.b;
                switch (b5) {
                    case 0:
                        byte b7 = mqcVar.R;
                        if (b7 != 0) {
                            if (b7 != 3) {
                                if (b7 == 2) {
                                    mqcVar.I0();
                                    break;
                                }
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mqcVar.getParentActivity());
                                String M0 = on6.M0(2131742234, null);
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.X = M0;
                                eeVar.V = on6.M0(2131742235, null);
                                alertDialog$Builder.j(on6.M0(2131742236, null), new fqc(mqcVar, (byte) 2));
                                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                mqcVar.showDialog(eeVar);
                                TextView textView3 = (TextView) eeVar.d(-1);
                                if (textView3 != null) {
                                    m7c.X(textView3, j6c.k7, null);
                                    break;
                                }
                            }
                        } else {
                            mqcVar.F0();
                            TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                            tL_auth_recoverPassword.code = mqcVar.d0;
                            mqcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new gqc(mqcVar, b6));
                            break;
                        }
                        break;
                    case 1:
                        if (mqcVar.R == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.a0 = true;
                            twoStepVerificationActivity.H = mqcVar.X;
                            twoStepVerificationActivity.I = false;
                            twoStepVerificationActivity.b0 = mqcVar.M;
                            mqcVar.presentFragment(twoStepVerificationActivity, true);
                            uh6 uh6Var = mqcVar.j0;
                            if (uh6Var != null) {
                                cm.f3(uh6Var);
                                mqcVar.j0 = null;
                                break;
                            }
                        }
                        break;
                    case 2:
                        mqcVar.K0();
                        break;
                    case 3:
                        byte b8 = mqcVar.R;
                        mqcVar.P = true;
                        TransformationMethod transformationMethod = mqcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = mqcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            m7c.s(mqcVar.K, j6c.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && mqcVar.n.length() > 0 && mqcVar.n.hasFocus()) {
                                mqcVar.f0[3].L(-1);
                                bi9 animatedDrawable = mqcVar.a.getAnimatedDrawable();
                                bi9 bi9Var = mqcVar.f0[3];
                                if (animatedDrawable != bi9Var) {
                                    mqcVar.a.setAnimation(bi9Var);
                                    mqcVar.f0[3].J(18, false, false);
                                }
                                mqcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            m7c.s(mqcVar.K, j6c.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && mqcVar.n.length() > 0 && mqcVar.n.hasFocus()) {
                                mqcVar.f0[3].L(18);
                                bi9 animatedDrawable2 = mqcVar.a.getAnimatedDrawable();
                                bi9 bi9Var2 = mqcVar.f0[3];
                                if (animatedDrawable2 != bi9Var2) {
                                    mqcVar.a.setAnimation(bi9Var2);
                                }
                                mqcVar.f0[3].P(false, 0.0f);
                                mqcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = mqcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        mqcVar.P = false;
                        break;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(mqcVar.getParentActivity());
                        alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                        alertDialog$Builder2.j(on6.M0(2131745721, null), new fqc(mqcVar, (byte) 1));
                        String M02 = on6.M0(2131745696, null);
                        ee eeVar2 = alertDialog$Builder2.a;
                        eeVar2.V = M02;
                        eeVar2.X = on6.M0(2131745677, null);
                        mqcVar.showDialog(eeVar2);
                        break;
                    default:
                        mqcVar.o0();
                        break;
                }
            }
        });
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
        this.b.setGravity(17);
        m7c.X(this.b, j6c.Bi, null);
        this.b.setTextSize(1, 15.0f);
        this.b.setTypeface(cm.o());
        this.b.setBackground(b6c.f(j6c.xi, 25.0f));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: dqc
            public final /* synthetic */ mqc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b4;
                byte b6 = 1;
                mqc mqcVar = this.b;
                switch (b5) {
                    case 0:
                        byte b7 = mqcVar.R;
                        if (b7 != 0) {
                            if (b7 != 3) {
                                if (b7 == 2) {
                                    mqcVar.I0();
                                    break;
                                }
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mqcVar.getParentActivity());
                                String M0 = on6.M0(2131742234, null);
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.X = M0;
                                eeVar.V = on6.M0(2131742235, null);
                                alertDialog$Builder.j(on6.M0(2131742236, null), new fqc(mqcVar, (byte) 2));
                                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                mqcVar.showDialog(eeVar);
                                TextView textView32 = (TextView) eeVar.d(-1);
                                if (textView32 != null) {
                                    m7c.X(textView32, j6c.k7, null);
                                    break;
                                }
                            }
                        } else {
                            mqcVar.F0();
                            TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                            tL_auth_recoverPassword.code = mqcVar.d0;
                            mqcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new gqc(mqcVar, b6));
                            break;
                        }
                        break;
                    case 1:
                        if (mqcVar.R == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.a0 = true;
                            twoStepVerificationActivity.H = mqcVar.X;
                            twoStepVerificationActivity.I = false;
                            twoStepVerificationActivity.b0 = mqcVar.M;
                            mqcVar.presentFragment(twoStepVerificationActivity, true);
                            uh6 uh6Var = mqcVar.j0;
                            if (uh6Var != null) {
                                cm.f3(uh6Var);
                                mqcVar.j0 = null;
                                break;
                            }
                        }
                        break;
                    case 2:
                        mqcVar.K0();
                        break;
                    case 3:
                        byte b8 = mqcVar.R;
                        mqcVar.P = true;
                        TransformationMethod transformationMethod = mqcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = mqcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            m7c.s(mqcVar.K, j6c.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && mqcVar.n.length() > 0 && mqcVar.n.hasFocus()) {
                                mqcVar.f0[3].L(-1);
                                bi9 animatedDrawable = mqcVar.a.getAnimatedDrawable();
                                bi9 bi9Var = mqcVar.f0[3];
                                if (animatedDrawable != bi9Var) {
                                    mqcVar.a.setAnimation(bi9Var);
                                    mqcVar.f0[3].J(18, false, false);
                                }
                                mqcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            m7c.s(mqcVar.K, j6c.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && mqcVar.n.length() > 0 && mqcVar.n.hasFocus()) {
                                mqcVar.f0[3].L(18);
                                bi9 animatedDrawable2 = mqcVar.a.getAnimatedDrawable();
                                bi9 bi9Var2 = mqcVar.f0[3];
                                if (animatedDrawable2 != bi9Var2) {
                                    mqcVar.a.setAnimation(bi9Var2);
                                }
                                mqcVar.f0[3].P(false, 0.0f);
                                mqcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = mqcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        mqcVar.P = false;
                        break;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(mqcVar.getParentActivity());
                        alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                        alertDialog$Builder2.j(on6.M0(2131745721, null), new fqc(mqcVar, (byte) 1));
                        String M02 = on6.M0(2131745696, null);
                        ee eeVar2 = alertDialog$Builder2.a;
                        eeVar2.V = M02;
                        eeVar2.X = on6.M0(2131745677, null);
                        mqcVar.showDialog(eeVar2);
                        break;
                    default:
                        mqcVar.o0();
                        break;
                }
            }
        });
        byte b5 = 7;
        byte b6 = 6;
        if (b3 == 6 || b3 == 7 || b3 == 9) {
            c = 2;
            this.c.setTypeface(cm.o());
            this.c.setTextSize(1, 24.0f);
        } else {
            c = 2;
            this.c.setTypeface(cm.o());
            this.c.setTextSize(1, 20.0f);
        }
        t1 t1Var = new t1(context, (byte) 9);
        this.x = t1Var;
        t1Var.setOrientation(1);
        cfa cfaVar = new cfa(context, this.x, this.resourceProvider, false);
        this.w = cfaVar;
        cfaVar.setFillViewport(true);
        this.w.setDrawBackground(true);
        this.w.setVerticalScrollBarEnabled(false);
        this.w.setOverScrollMode(0);
        this.w.addView(this.x, new FrameLayout.LayoutParams(-1, -2));
        if (n0()) {
            this.x.setGravity(17);
            this.x.addView(this.a, zdf.r(-2, -2, 1));
            this.x.addView(this.c, zdf.t(-1, -2, 1, 0, 16, 0, 0));
            this.x.addView(this.d, zdf.t(-1, -2, 1, 0, 12, 0, 0));
            this.x.addView(new Space(context), zdf.o(-1, 82));
            ylb ylbVar = new ylb(b5, context, this);
            ylbVar.addView(this.w, zdf.c(-1.0f, -1));
            ylbVar.addView(this.b, zdf.d(-1, 50.0f, 80, 16.0f, 0.0f, 16.0f, 16.0f));
            this.fragmentView = ylbVar;
        } else {
            bb1 bb1Var = new bb1((byte) 10, context, this);
            bb1Var.addView(this.w);
            this.w.P.add(new eqc(this, b6));
            this.x.addView(this.a, zdf.t(-2, -2, 49, 0, 8, 0, 0));
            this.x.addView(this.c, zdf.t(-1, -2, 49, 0, 12, 0, 0));
            this.x.addView(this.d, zdf.t(-1, -2, 49, 0, 8, 0, 0));
            byte b7 = 20;
            this.x.addView(new Space(context), zdf.o(-1, 20));
            this.r = new FrameLayout(context);
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.n = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 17.0f);
            this.n.setPadding(0, 0, 0, 0);
            m7c.v(this.n, j6c.f6, null);
            m7c.X(this.n, i, null);
            m7c.D(this.n, j6c.B6, null);
            this.n.setBackground(null);
            this.n.setMaxLines(1);
            this.n.setLines(1);
            this.n.setGravity(19);
            this.n.setCursorSize(cm.M(20.0f));
            this.n.setSingleLine(true);
            this.n.setCursorWidth(1.5f);
            this.n.setOnEditorActionListener(new t6(this, (byte) 29));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.addView(this.n, zdf.q(0, -2, 1.0f, 16, 21, 15, 0, 15));
            e7 e7Var = new e7((byte) 4, context, this);
            this.K = e7Var;
            e7Var.setImageResource(R.drawable.msg_message);
            this.K.setScaleType(scaleType);
            this.K.setContentDescription(on6.M0(2131743454, null));
            e7 e7Var2 = this.K;
            int i2 = j6c.c6;
            m7c.R(e7Var2, j6c.c0(j6c.v0(null, i2, false), 1, -1), null, m7c.M(i2), null);
            m7c.s(this.K, j6c.Ie, null, PorterDuff.Mode.MULTIPLY);
            cm.W3(this.K, false, 0.1f, true, false);
            final byte b8 = 3;
            this.K.setOnClickListener(new View.OnClickListener(this) { // from class: dqc
                public final /* synthetic */ mqc b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b8;
                    byte b62 = 1;
                    mqc mqcVar = this.b;
                    switch (b52) {
                        case 0:
                            byte b72 = mqcVar.R;
                            if (b72 != 0) {
                                if (b72 != 3) {
                                    if (b72 == 2) {
                                        mqcVar.I0();
                                        break;
                                    }
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mqcVar.getParentActivity());
                                    String M0 = on6.M0(2131742234, null);
                                    ee eeVar = alertDialog$Builder.a;
                                    eeVar.X = M0;
                                    eeVar.V = on6.M0(2131742235, null);
                                    alertDialog$Builder.j(on6.M0(2131742236, null), new fqc(mqcVar, (byte) 2));
                                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                    mqcVar.showDialog(eeVar);
                                    TextView textView32 = (TextView) eeVar.d(-1);
                                    if (textView32 != null) {
                                        m7c.X(textView32, j6c.k7, null);
                                        break;
                                    }
                                }
                            } else {
                                mqcVar.F0();
                                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                tL_auth_recoverPassword.code = mqcVar.d0;
                                mqcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new gqc(mqcVar, b62));
                                break;
                            }
                            break;
                        case 1:
                            if (mqcVar.R == 8) {
                                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                twoStepVerificationActivity.a0 = true;
                                twoStepVerificationActivity.H = mqcVar.X;
                                twoStepVerificationActivity.I = false;
                                twoStepVerificationActivity.b0 = mqcVar.M;
                                mqcVar.presentFragment(twoStepVerificationActivity, true);
                                uh6 uh6Var = mqcVar.j0;
                                if (uh6Var != null) {
                                    cm.f3(uh6Var);
                                    mqcVar.j0 = null;
                                    break;
                                }
                            }
                            break;
                        case 2:
                            mqcVar.K0();
                            break;
                        case 3:
                            byte b82 = mqcVar.R;
                            mqcVar.P = true;
                            TransformationMethod transformationMethod = mqcVar.n.getTransformationMethod();
                            EditTextBoldCursor editTextBoldCursor2 = mqcVar.n;
                            if (transformationMethod == null) {
                                editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                m7c.s(mqcVar.K, j6c.Ie, null, PorterDuff.Mode.MULTIPLY);
                                if (b82 == 0 && mqcVar.n.length() > 0 && mqcVar.n.hasFocus()) {
                                    mqcVar.f0[3].L(-1);
                                    bi9 animatedDrawable = mqcVar.a.getAnimatedDrawable();
                                    bi9 bi9Var = mqcVar.f0[3];
                                    if (animatedDrawable != bi9Var) {
                                        mqcVar.a.setAnimation(bi9Var);
                                        mqcVar.f0[3].J(18, false, false);
                                    }
                                    mqcVar.a.d();
                                }
                            } else {
                                editTextBoldCursor2.setTransformationMethod(null);
                                m7c.s(mqcVar.K, j6c.Je, null, PorterDuff.Mode.MULTIPLY);
                                if (b82 == 0 && mqcVar.n.length() > 0 && mqcVar.n.hasFocus()) {
                                    mqcVar.f0[3].L(18);
                                    bi9 animatedDrawable2 = mqcVar.a.getAnimatedDrawable();
                                    bi9 bi9Var2 = mqcVar.f0[3];
                                    if (animatedDrawable2 != bi9Var2) {
                                        mqcVar.a.setAnimation(bi9Var2);
                                    }
                                    mqcVar.f0[3].P(false, 0.0f);
                                    mqcVar.a.d();
                                }
                            }
                            EditTextBoldCursor editTextBoldCursor22 = mqcVar.n;
                            editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                            mqcVar.P = false;
                            break;
                        case 4:
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(mqcVar.getParentActivity());
                            alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                            alertDialog$Builder2.j(on6.M0(2131745721, null), new fqc(mqcVar, (byte) 1));
                            String M02 = on6.M0(2131745696, null);
                            ee eeVar2 = alertDialog$Builder2.a;
                            eeVar2.V = M02;
                            eeVar2.X = on6.M0(2131745677, null);
                            mqcVar.showDialog(eeVar2);
                            break;
                        default:
                            mqcVar.o0();
                            break;
                    }
                }
            });
            linearLayout.addView(this.K, zdf.t(36, 36, 16, 6, 0, 12, 0));
            this.n.addTextChangedListener(new lqc(this, b2));
            this.r.addView(linearLayout, zdf.e(-1, -2, 16));
            this.x.addView(this.r, zdf.o(-1, -2));
            i93 i93Var = new i93(context);
            this.e0 = i93Var;
            i93Var.setVisibility(8);
            bb1Var.addView(this.e0);
            dr6 dr6Var = new dr6((byte) 3, context, this);
            this.s = dr6Var;
            dr6Var.setTag(-33024);
            this.s.b(6, 1);
            for (co2 co2Var : this.s.f) {
                co2Var.setShowSoftInputOnFocusCompat(!m0());
                co2Var.addTextChangedListener(new gc2(this));
                co2Var.setOnFocusChangeListener(new qu0(this, b7));
            }
            this.s.setVisibility(8);
            this.x.addView(this.s, zdf.t(-2, -2, 1, 0, 4, 0, 8));
            aua auaVar = new aua(context, (le9) null);
            this.y = auaVar;
            this.x.addView(auaVar, zdf.o(-1, -2));
            this.x.addView(this.e, zdf.o(-1, 50));
            if (b3 == 4) {
                TextView l03 = l0(context);
                this.f = l03;
                l03.setText(on6.M0(2131745679, null));
                this.x.addView(this.f, zdf.o(-1, 50));
                final byte b9 = 4;
                this.f.setOnClickListener(new View.OnClickListener(this) { // from class: dqc
                    public final /* synthetic */ mqc b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b9;
                        byte b62 = 1;
                        mqc mqcVar = this.b;
                        switch (b52) {
                            case 0:
                                byte b72 = mqcVar.R;
                                if (b72 != 0) {
                                    if (b72 != 3) {
                                        if (b72 == 2) {
                                            mqcVar.I0();
                                            break;
                                        }
                                    } else {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mqcVar.getParentActivity());
                                        String M0 = on6.M0(2131742234, null);
                                        ee eeVar = alertDialog$Builder.a;
                                        eeVar.X = M0;
                                        eeVar.V = on6.M0(2131742235, null);
                                        alertDialog$Builder.j(on6.M0(2131742236, null), new fqc(mqcVar, (byte) 2));
                                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                        mqcVar.showDialog(eeVar);
                                        TextView textView32 = (TextView) eeVar.d(-1);
                                        if (textView32 != null) {
                                            m7c.X(textView32, j6c.k7, null);
                                            break;
                                        }
                                    }
                                } else {
                                    mqcVar.F0();
                                    TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                    tL_auth_recoverPassword.code = mqcVar.d0;
                                    mqcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new gqc(mqcVar, b62));
                                    break;
                                }
                                break;
                            case 1:
                                if (mqcVar.R == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.a0 = true;
                                    twoStepVerificationActivity.H = mqcVar.X;
                                    twoStepVerificationActivity.I = false;
                                    twoStepVerificationActivity.b0 = mqcVar.M;
                                    mqcVar.presentFragment(twoStepVerificationActivity, true);
                                    uh6 uh6Var = mqcVar.j0;
                                    if (uh6Var != null) {
                                        cm.f3(uh6Var);
                                        mqcVar.j0 = null;
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                mqcVar.K0();
                                break;
                            case 3:
                                byte b82 = mqcVar.R;
                                mqcVar.P = true;
                                TransformationMethod transformationMethod = mqcVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor2 = mqcVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    m7c.s(mqcVar.K, j6c.Ie, null, PorterDuff.Mode.MULTIPLY);
                                    if (b82 == 0 && mqcVar.n.length() > 0 && mqcVar.n.hasFocus()) {
                                        mqcVar.f0[3].L(-1);
                                        bi9 animatedDrawable = mqcVar.a.getAnimatedDrawable();
                                        bi9 bi9Var = mqcVar.f0[3];
                                        if (animatedDrawable != bi9Var) {
                                            mqcVar.a.setAnimation(bi9Var);
                                            mqcVar.f0[3].J(18, false, false);
                                        }
                                        mqcVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor2.setTransformationMethod(null);
                                    m7c.s(mqcVar.K, j6c.Je, null, PorterDuff.Mode.MULTIPLY);
                                    if (b82 == 0 && mqcVar.n.length() > 0 && mqcVar.n.hasFocus()) {
                                        mqcVar.f0[3].L(18);
                                        bi9 animatedDrawable2 = mqcVar.a.getAnimatedDrawable();
                                        bi9 bi9Var2 = mqcVar.f0[3];
                                        if (animatedDrawable2 != bi9Var2) {
                                            mqcVar.a.setAnimation(bi9Var2);
                                        }
                                        mqcVar.f0[3].P(false, 0.0f);
                                        mqcVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor22 = mqcVar.n;
                                editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                                mqcVar.P = false;
                                break;
                            case 4:
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(mqcVar.getParentActivity());
                                alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                                alertDialog$Builder2.j(on6.M0(2131745721, null), new fqc(mqcVar, (byte) 1));
                                String M02 = on6.M0(2131745696, null);
                                ee eeVar2 = alertDialog$Builder2.a;
                                eeVar2.V = M02;
                                eeVar2.X = on6.M0(2131745677, null);
                                mqcVar.showDialog(eeVar2);
                                break;
                            default:
                                mqcVar.o0();
                                break;
                        }
                    }
                });
            }
            this.x.addView(this.h, zdf.o(-1, 50));
            this.fragmentView = bb1Var;
        }
        m7c.h(j6c.U6, null, this.fragmentView);
        switch (b3) {
            case 0:
            case 1:
                if (this.X.has_password) {
                    this.simpleActionBar.setTitle(on6.M0(2131746817, null));
                    this.c.setText(on6.M0(2131746817, null));
                } else {
                    String M0 = on6.M0(b3 == 0 ? 2131751664 : 2131746019, null);
                    this.simpleActionBar.setTitle(M0);
                    this.c.setText(M0);
                }
                if (TextUtils.isEmpty(this.d0)) {
                    str = null;
                } else {
                    this.h.setVisibility(0);
                    str = null;
                    this.h.setText(on6.M0(2131742236, null));
                }
                this.n.setHint(on6.M0(b3 == 0 ? 2131751075 : 2131746019, str));
                this.n.setContentDescription(on6.M0(b3 == 0 ? 2131751075 : 2131746019, str));
                this.n.setImeOptions(268435461);
                this.n.setInputType(v18.M1);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                this.L = b3 == 0;
                cm.W3(this.K, false, 0.1f, true, false);
                bi9[] bi9VarArr = new bi9[7];
                this.f0 = bi9VarArr;
                bi9VarArr[0] = new bi9(R.raw.tsv_setup_monkey_idle1, cm.M(120.0f), cm.M(120.0f), true, null);
                this.f0[1] = new bi9(R.raw.tsv_setup_monkey_idle2, cm.M(120.0f), cm.M(120.0f), true, null);
                this.f0[c] = new bi9(R.raw.tsv_monkey_close, cm.M(120.0f), cm.M(120.0f), true, null);
                this.f0[3] = new bi9(R.raw.tsv_setup_monkey_peek, cm.M(120.0f), cm.M(120.0f), true, null);
                this.f0[4] = new bi9(R.raw.tsv_setup_monkey_close_and_peek_to_idle, cm.M(120.0f), cm.M(120.0f), true, null);
                this.f0[5] = new bi9(R.raw.tsv_setup_monkey_close_and_peek, cm.M(120.0f), cm.M(120.0f), true, null);
                this.f0[6] = new bi9(R.raw.tsv_setup_monkey_tracking, cm.M(120.0f), cm.M(120.0f), true, null);
                bi9 bi9Var = this.f0[6];
                bi9Var.h = true;
                bi9Var.L(19);
                this.f0[c].O(97, this.i0);
                N0(true);
                if (b3 == 1) {
                    eqc eqcVar = this.g0;
                    if (eqcVar != null) {
                        cm.r(eqcVar);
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
                this.simpleActionBar.setTitle(on6.M0(2131747050, null));
                this.h.setVisibility(0);
                this.h.setText(on6.M0(2131742236, null));
                this.c.setText(on6.M0(2131747050, null));
                this.d.setText(on6.M0(2131747049, null));
                this.d.setVisibility(0);
                this.n.setHint(on6.M0(2131747048, null));
                this.n.setContentDescription(on6.M0(2131747048, null));
                this.n.setImeOptions(268435461);
                this.a.f(R.raw.tsv_setup_hint, v18.E1, v18.E1, null);
                this.a.d();
                break;
            case 3:
                this.simpleActionBar.setTitle(on6.M0(2131745950, null));
                if (!this.c0) {
                    this.h.setText(on6.M0(2131742236, null));
                }
                this.c.setText(on6.M0(2131745950, null));
                this.d.setText(on6.M0(2131745951, null));
                this.d.setVisibility(0);
                this.n.setHint(on6.M0(2131746982, null));
                this.n.setContentDescription(on6.M0(2131746982, null));
                this.n.setImeOptions(268435461);
                this.n.setInputType(33);
                this.a.f(R.raw.tsv_setup_email_sent, v18.E1, v18.E1, null);
                this.a.d();
                break;
            case 4:
                this.simpleActionBar.setTitle(on6.M0(2131747043, null));
                this.c.setText(on6.M0(2131747043, null));
                this.e0.setVisibility(0);
                this.r.setVisibility(8);
                String str2 = this.X.email_unconfirmed_pattern;
                String str3 = str2 != null ? str2 : "";
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str3);
                int indexOf = str3.indexOf(42);
                int lastIndexOf = str3.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    a5c a5cVar = new a5c();
                    a5cVar.a |= 256;
                    a5cVar.b = indexOf;
                    int i4 = lastIndexOf + 1;
                    a5cVar.c = i4;
                    valueOf.setSpan(new b5c(a5cVar, 0), indexOf, i4, 0);
                }
                this.d.setText(cm.n0(on6.M0(2131745683, null), valueOf));
                this.d.setVisibility(0);
                this.s.setVisibility(0);
                this.a.f(R.raw.tsv_setup_mail, v18.E1, v18.E1, null);
                this.a.d();
                break;
            case 5:
                this.simpleActionBar.setTitle(on6.M0(2131743141, null));
                this.c.setText(on6.M0(2131743141, null));
                this.r.setVisibility(8);
                this.e0.setVisibility(0);
                h7b h7bVar2 = this.d;
                String str4 = this.X.email_unconfirmed_pattern;
                h7bVar2.setText(on6.a0("EmailPasswordConfirmText2", null, 2131751158, str4 != null ? str4 : ""));
                this.d.setVisibility(0);
                this.h.setVisibility(0);
                this.h.setText(on6.M0(2131745724, null));
                final byte b10 = 5;
                this.h.setOnClickListener(new View.OnClickListener(this) { // from class: dqc
                    public final /* synthetic */ mqc b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b10;
                        byte b62 = 1;
                        mqc mqcVar = this.b;
                        switch (b52) {
                            case 0:
                                byte b72 = mqcVar.R;
                                if (b72 != 0) {
                                    if (b72 != 3) {
                                        if (b72 == 2) {
                                            mqcVar.I0();
                                            break;
                                        }
                                    } else {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mqcVar.getParentActivity());
                                        String M02 = on6.M0(2131742234, null);
                                        ee eeVar = alertDialog$Builder.a;
                                        eeVar.X = M02;
                                        eeVar.V = on6.M0(2131742235, null);
                                        alertDialog$Builder.j(on6.M0(2131742236, null), new fqc(mqcVar, (byte) 2));
                                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                        mqcVar.showDialog(eeVar);
                                        TextView textView32 = (TextView) eeVar.d(-1);
                                        if (textView32 != null) {
                                            m7c.X(textView32, j6c.k7, null);
                                            break;
                                        }
                                    }
                                } else {
                                    mqcVar.F0();
                                    TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                    tL_auth_recoverPassword.code = mqcVar.d0;
                                    mqcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new gqc(mqcVar, b62));
                                    break;
                                }
                                break;
                            case 1:
                                if (mqcVar.R == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.a0 = true;
                                    twoStepVerificationActivity.H = mqcVar.X;
                                    twoStepVerificationActivity.I = false;
                                    twoStepVerificationActivity.b0 = mqcVar.M;
                                    mqcVar.presentFragment(twoStepVerificationActivity, true);
                                    uh6 uh6Var = mqcVar.j0;
                                    if (uh6Var != null) {
                                        cm.f3(uh6Var);
                                        mqcVar.j0 = null;
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                mqcVar.K0();
                                break;
                            case 3:
                                byte b82 = mqcVar.R;
                                mqcVar.P = true;
                                TransformationMethod transformationMethod = mqcVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor22 = mqcVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor22.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    m7c.s(mqcVar.K, j6c.Ie, null, PorterDuff.Mode.MULTIPLY);
                                    if (b82 == 0 && mqcVar.n.length() > 0 && mqcVar.n.hasFocus()) {
                                        mqcVar.f0[3].L(-1);
                                        bi9 animatedDrawable = mqcVar.a.getAnimatedDrawable();
                                        bi9 bi9Var2 = mqcVar.f0[3];
                                        if (animatedDrawable != bi9Var2) {
                                            mqcVar.a.setAnimation(bi9Var2);
                                            mqcVar.f0[3].J(18, false, false);
                                        }
                                        mqcVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor22.setTransformationMethod(null);
                                    m7c.s(mqcVar.K, j6c.Je, null, PorterDuff.Mode.MULTIPLY);
                                    if (b82 == 0 && mqcVar.n.length() > 0 && mqcVar.n.hasFocus()) {
                                        mqcVar.f0[3].L(18);
                                        bi9 animatedDrawable2 = mqcVar.a.getAnimatedDrawable();
                                        bi9 bi9Var22 = mqcVar.f0[3];
                                        if (animatedDrawable2 != bi9Var22) {
                                            mqcVar.a.setAnimation(bi9Var22);
                                        }
                                        mqcVar.f0[3].P(false, 0.0f);
                                        mqcVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor222 = mqcVar.n;
                                editTextBoldCursor222.setSelection(editTextBoldCursor222.length());
                                mqcVar.P = false;
                                break;
                            case 4:
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(mqcVar.getParentActivity());
                                alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                                alertDialog$Builder2.j(on6.M0(2131745721, null), new fqc(mqcVar, (byte) 1));
                                String M022 = on6.M0(2131745696, null);
                                ee eeVar2 = alertDialog$Builder2.a;
                                eeVar2.V = M022;
                                eeVar2.X = on6.M0(2131745677, null);
                                mqcVar.showDialog(eeVar2);
                                break;
                            default:
                                mqcVar.o0();
                                break;
                        }
                    }
                });
                this.s.setVisibility(0);
                this.a.f(R.raw.tsv_setup_mail, v18.E1, v18.E1, null);
                this.a.d();
                break;
            case 6:
                this.c.setText(on6.M0(2131743453, null));
                this.d.setText(on6.M0(2131745146, null));
                this.b.setText(on6.M0(2131743455, null));
                this.d.setVisibility(0);
                this.a.f(R.raw.tsv_setup_intro, v18.V1, v18.V1, null);
                this.a.d();
                break;
            case 7:
                this.c.setText(on6.M0(2131743457, null));
                this.d.setText(on6.M0(2131743456, null));
                if (this.b0) {
                    this.b.setText(on6.M0(2131743459, null));
                } else {
                    boolean z = this.N;
                    TextView textView4 = this.b;
                    if (z) {
                        textView4.setText(on6.M0(2131751730, null));
                    } else {
                        textView4.setText(on6.M0(2131743458, null));
                    }
                }
                this.d.setVisibility(0);
                this.a.f(R.raw.wallet_allset, v18.p2, v18.p2, null);
                this.a.d();
                break;
            case 8:
                this.simpleActionBar.setTitle(on6.M0(2131746823, null));
                this.c.setText(on6.M0(2131746823, null));
                this.d.setText(on6.M0(2131752119, null));
                this.d.setVisibility(0);
                this.e.setText(on6.M0(2131750545, null));
                this.e.setVisibility(0);
                this.n.setHint(on6.M0(2131748408, null));
                this.n.setContentDescription(on6.M0(2131748408, null));
                this.n.setImeOptions(268435462);
                this.n.setInputType(v18.M1);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                this.a.f(R.raw.wallet_science, v18.E1, v18.E1, null);
                this.a.d();
                break;
            case 9:
                this.c.setText(on6.M0(2131752118, null));
                this.d.setText(on6.M0(2131752117, null));
                this.b.setText(on6.M0(2131752120, null));
                this.d.setVisibility(0);
                this.a.f(R.raw.wallet_perfect, v18.V1, v18.V1, null);
                this.a.d();
                break;
        }
        EditTextBoldCursor editTextBoldCursor3 = this.n;
        if (editTextBoldCursor3 != null) {
            editTextBoldCursor3.addTextChangedListener(new lqc(this, b));
        }
        R0();
        z2b z2bVar = this.simpleActionBar;
        if (z2bVar != null) {
            z2bVar.setTitlesAlpha(0.0f);
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        if (this.M < 0 || this.parentLayout.getFragmentStack().size() != 1) {
            super.finishFragment();
            return;
        }
        Bundle m = xv2.m("afterSignup", true);
        iv6 iv6Var = new iv6();
        iv6Var.B0(m);
        presentFragment(iv6Var, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final cfa getScrollViewForSimpleGlass() {
        return this.w;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.n, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.B6));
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

    public final void k0(Runnable runnable) {
        int i = 0;
        while (true) {
            dr6 dr6Var = this.s;
            co2[] co2VarArr = dr6Var.f;
            if (i >= co2VarArr.length) {
                dr6Var.postDelayed(new nic((Object) this, (Object) runnable, (byte) 13), (co2VarArr.length * 75) + 350);
                return;
            } else {
                co2 co2Var = co2VarArr[i];
                co2Var.postDelayed(new sd8(co2Var, (byte) 1), i * 75);
                i++;
            }
        }
    }

    public final boolean m0() {
        byte b = this.R;
        if ((b != 5 && b != 4) || cm.R1()) {
            return false;
        }
        Point point = cm.q;
        return point.x < point.y && !cm.D1();
    }

    public final boolean n0() {
        byte b = this.R;
        return b == 6 || b == 9 || b == 7;
    }

    public final void o0() {
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.resendPasswordEmail(), new hi2((byte) 0));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = on6.M0(2131745723, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.X = M0;
        eeVar.V = on6.M0(2131743453, null);
        alertDialog$Builder.j(on6.M0(2131747437, null), null);
        showDialog(eeVar);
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
            if (this.R == 2 && cm.P1()) {
                this.a.setVisibility(8);
            } else if (!n0()) {
                ei9 ei9Var = this.a;
                Point point = cm.q;
                ei9Var.setVisibility(point.x > point.y ? 8 : 0);
            }
        }
        i93 i93Var = this.e0;
        if (i93Var != null) {
            i93Var.setVisibility(m0() ? 0 : 8);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.Q = false;
        eqc eqcVar = this.g0;
        if (eqcVar != null) {
            cm.r(eqcVar);
            this.g0 = null;
        }
        if (this.f0 != null) {
            int i = 0;
            while (true) {
                bi9[] bi9VarArr = this.f0;
                if (i >= bi9VarArr.length) {
                    break;
                }
                bi9VarArr[i].y(false);
                i++;
            }
            this.f0 = null;
        }
        cm.B2(getParentActivity(), this.classGuid);
        if (m0()) {
            cm.C2(getParentActivity(), this.classGuid);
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
        cm.Y2(getParentActivity(), this.classGuid);
        if (m0()) {
            cm.Z2(getParentActivity(), this.classGuid);
            cm.w1(this.fragmentView);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            if (this.n != null && !m0()) {
                cm.g3(new eqc(this, (byte) 1), 200L);
            }
            dr6 dr6Var = this.s;
            if (dr6Var == null || dr6Var.getVisibility() != 0) {
                return;
            }
            cm.g3(new eqc(this, (byte) 2), 200L);
        }
    }

    public final /* synthetic */ void p0() {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        v18.f(this.currentAccount).k(v18.r0, new Object[0]);
        finishFragment();
    }

    public final void q0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.X = password;
            if (!TwoStepVerificationActivity.i0(password, false)) {
                ek.u0(getParentActivity(), on6.M0(2131743342, null), true);
                return;
            }
            this.W = !TextUtils.isEmpty(this.X.email_unconfirmed_pattern);
            TwoStepVerificationActivity.m0(this.X);
            if (!this.V && this.b0) {
                TL_account.Password password2 = this.X;
                if (password2.has_password) {
                    TLRPC.PasswordKdfAlgo passwordKdfAlgo = password2.current_algo;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = password2.new_secure_algo;
                    byte[] bArr = password2.secure_random;
                    String str = password2.has_recovery ? "1" : null;
                    String str2 = password2.hint;
                    if (str2 == null) {
                        str2 = "";
                    }
                    if (!this.W && passwordKdfAlgo != null) {
                        v18.f(this.currentAccount).k(v18.r0, null, passwordKdfAlgo, securePasswordKdfAlgo, bArr, str, str2, null, null);
                        finishFragment();
                    }
                }
            }
            if (this.Q) {
                E0();
                K0();
            }
            v18.f(this.currentAccount).k(v18.s0, this.X);
        }
    }

    public final /* synthetic */ void r0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.X = password;
            TwoStepVerificationActivity.m0(password);
            v18.f(this.currentAccount).k(v18.s0, this.X);
            K0();
        }
    }

    public final void s0(TLRPC.TL_error tL_error) {
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new gqc(this, (byte) 4), 8);
            return;
        }
        E0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            this.d.setText(on6.M0(2131752116, null));
            m7c.X(this.d, j6c.j7, null);
            H0(true);
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            O0(on6.M0(R.string.AppName, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            O0(on6.M0(R.string.AppName, null), on6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? on6.G(intValue, "Seconds", new Object[0]) : on6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    public final /* synthetic */ void t0(byte[] bArr) {
        TL_account.getPasswordSettings getpasswordsettings = new TL_account.getPasswordSettings();
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = this.X.current_algo;
        byte[] c = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow ? q8a.c(bArr, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
        x9b x9bVar = new x9b(this, c, (byte) 20);
        TL_account.Password password = this.X;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = password.current_algo;
        if (!(passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            x9bVar.run(null, tL_error);
            return;
        }
        TLRPC.TL_inputCheckPasswordSRP d = q8a.d(c, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
        getpasswordsettings.password = d;
        if (d != null) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(getpasswordsettings, x9bVar, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "ALGO_INVALID";
        x9bVar.run(null, tL_error2);
    }

    public final void u0(String str) {
        mqc mqcVar = new mqc(this.currentAccount, 0, this.X);
        mqcVar.N = this.N;
        mqcVar.O.addAll(this.O);
        mqcVar.O.add(this);
        mqcVar.d0 = str;
        mqcVar.M = this.M;
        presentFragment(mqcVar, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        v18 f = v18.f(this.currentAccount);
        byte[] bArr = this.Y;
        TL_account.Password password = this.X;
        f.k(v18.r0, bArr, password.new_algo, password.new_secure_algo, password.secure_random, this.U, this.T, null, this.S);
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        TL_account.Password password2 = this.X;
        password2.has_password = true;
        password2.has_recovery = true;
        password2.email_unconfirmed_pattern = "";
        twoStepVerificationActivity.I0(password2, this.Y, this.Z, this.a0);
        twoStepVerificationActivity.b0 = this.M;
        presentFragment(twoStepVerificationActivity, true);
        v18.f(this.currentAccount).k(v18.s0, this.X);
        uh6 uh6Var = this.j0;
        if (uh6Var != null) {
            cm.f3(uh6Var);
            this.j0 = null;
        }
    }

    public final void w0() {
        byte b = 4;
        if (this.X.has_password) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(on6.M0(2131747437, null), new fqc(this, b));
            boolean z = this.X.has_recovery;
            ee eeVar = alertDialog$Builder.a;
            if (z) {
                eeVar.X = on6.M0(2131742233, null);
            } else {
                eeVar.X = on6.M0(2131742232, null);
            }
            eeVar.V = on6.M0(2131742217, null);
            Dialog showDialog = showDialog(eeVar);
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
        mqc mqcVar = new mqc(7, password);
        mqcVar.N = this.N;
        mqcVar.L0(this.Y, this.Z, this.a0, this.c0);
        mqcVar.O.addAll(arrayList);
        mqcVar.b0 = this.b0;
        mqcVar.M = this.M;
        presentFragment(mqcVar, true);
        v18 f = v18.f(this.currentAccount);
        byte[] bArr = this.Y;
        TL_account.Password password2 = this.X;
        f.k(v18.r0, bArr, password2.new_algo, password2.new_secure_algo, password2.secure_random, this.U, this.T, null, this.S);
        v18.f(this.currentAccount).k(v18.s0, this.X);
    }

    public final void x0(TLRPC.TL_error tL_error) {
        E0();
        if (tL_error == null) {
            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
            TL_account.Password password = this.X;
            password.has_recovery = false;
            password.email_unconfirmed_pattern = "";
            twoStepVerificationActivity.I0(password, this.Y, this.Z, this.a0);
            twoStepVerificationActivity.b0 = this.M;
            presentFragment(twoStepVerificationActivity, true);
            v18.f(this.currentAccount).k(v18.t0, new Object[0]);
            uh6 uh6Var = this.j0;
            if (uh6Var != null) {
                cm.f3(uh6Var);
                this.j0 = null;
            }
        }
    }

    public final /* synthetic */ void y0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.X = password;
            TwoStepVerificationActivity.m0(password);
            M0(z);
            v18.f(this.currentAccount).k(v18.s0, this.X);
        }
    }

    public void J0() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public mqc(int i, TL_account.Password password) {
        super(null);
        this.L = false;
        this.M = -1;
        this.O = new ArrayList();
        this.Y = new byte[0];
        this.h0 = new eqc(this, (byte) 8);
        this.i0 = new eqc(this, (byte) 0);
        this.R = i;
        this.X = password;
        if (password == null && (i == 6 || i == 8)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new gqc(this, (byte) 0), 10);
        } else {
            this.W = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
        }
    }
}
