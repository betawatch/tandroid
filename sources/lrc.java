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
import org.telegram.tlgen.TLMethod_account_cancelPasswordEmail;
import org.telegram.tlgen.TLMethod_account_confirmPasswordEmail;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_account_getPasswordSettings;
import org.telegram.tlgen.TLMethod_account_resendPasswordEmail;
import org.telegram.tlgen.TLMethod_account_updatePasswordSettings;
import org.telegram.tlgen.TLMethod_auth_checkRecoveryPassword;
import org.telegram.tlgen.TLMethod_auth_recoverPassword;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class lrc extends e {
    public y3b H;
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
    public yi9 a;
    public byte[] a0;
    public TextView b;
    public boolean b0;
    public TextView c;
    public boolean c0;
    public f8b d;
    public String d0;
    public TextView e;
    public ka3 e0;
    public TextView f;
    public vi9[] f0;
    public crc g0;
    public TextView h;
    public final Runnable h0;
    public final Runnable i0;
    public bj6 j0;
    public EditTextBoldCursor n;
    public FrameLayout r;
    public ks6 s;
    public tfa w;
    public t1 x;
    public qua y;

    /* JADX WARN: Multi-variable type inference failed */
    public lrc(int i, int i2, TL_account.Password password) {
        super(null);
        this.L = false;
        this.M = -1;
        this.O = new ArrayList();
        this.Y = new byte[0];
        this.h0 = new crc(this, (byte) 8);
        this.i0 = new crc(this, (byte) 0);
        this.currentAccount = i;
        this.R = i2;
        this.X = password;
        this.W = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
        if (this.X == null) {
            if (i2 == 6 || i2 == 8) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_getPassword(), new erc(this, (byte) 0), 10);
            }
        }
    }

    public static TextView l0(Context context) {
        TextView k = hd9.k(context, 1, 16.0f);
        k.setGravity((uo6.a0 ? 5 : 3) | 16);
        k.setPadding(cn.M(21.0f), 0, cn.M(21.0f), 0);
        k.setSingleLine(true);
        k.setEllipsize(TextUtils.TruncateAt.END);
        f8c.X(k, d7c.k6, null);
        k.setBackground(d7c.L0(false));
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
        v28.f(this.currentAccount).k(v28.s0, this.X);
        bj6 bj6Var = this.j0;
        if (bj6Var != null) {
            cn.g3(bj6Var);
            this.j0 = null;
        }
    }

    public final void B0(TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        TL_account.Password password;
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_getPassword(), new tb1((byte) 11, this, z), 8);
            return;
        }
        E0();
        int i = v28.r0;
        ArrayList arrayList = this.O;
        if (tL_error != null) {
            if (!"EMAIL_UNCONFIRMED".equals(tL_error.text) && !tL_error.text.startsWith("EMAIL_UNCONFIRMED_")) {
                if ("EMAIL_INVALID".equals(tL_error.text)) {
                    O0(uo6.M0(R.string.AppName, null), uo6.M0(2131747010, null));
                    return;
                }
                if ("EMAIL_NOT_ALLOWED".equals(tL_error.text)) {
                    O0(uo6.M0(R.string.AppName, null), uo6.M0(2131751123, null));
                    return;
                } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                    O0(uo6.M0(R.string.AppName, null), tL_error.text);
                    return;
                } else {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    O0(uo6.M0(R.string.AppName, null), uo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? uo6.G(intValue, "Seconds", new Object[0]) : uo6.G(intValue / 60, "Minutes", new Object[0])));
                    return;
                }
            }
            v28.f(this.currentAccount).k(i, new Object[0]);
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((e) arrayList.get(i2)).removeSelfFromStack();
            }
            v28 f = v28.f(this.currentAccount);
            TLRPC.PasswordKdfAlgo passwordKdfAlgo = passwordinputsettings.new_algo;
            TL_account.Password password2 = this.X;
            TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = password2.new_secure_algo;
            byte[] bArr2 = password2.secure_random;
            String str2 = this.U;
            f.k(i, bArr, passwordKdfAlgo, securePasswordKdfAlgo, bArr2, str2, this.T, str2, this.S);
            TL_account.Password password3 = this.X;
            password3.email_unconfirmed_pattern = this.U;
            lrc lrcVar = new lrc(5, password3);
            lrcVar.N = this.N;
            lrcVar.L0(bArr != null ? bArr : this.Y, this.Z, this.a0, this.c0);
            lrcVar.b0 = this.b0;
            lrcVar.M = this.M;
            presentFragment(lrcVar, true);
            return;
        }
        if ((tLObject instanceof TLRPC.TL_boolTrue) || (tLObject instanceof TLRPC.auth_Authorization)) {
            getMessagesController().B4(0L, "VALIDATE_PASSWORD");
            int i3 = v28.s0;
            if (z) {
                int size2 = arrayList.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    ((e) arrayList.get(i4)).removeSelfFromStack();
                }
                v28.f(this.currentAccount).k(v28.t0, new Object[0]);
                v28.f(this.currentAccount).k(i3, new Object[0]);
                finishFragment();
                return;
            }
            if (getParentActivity() != null) {
                if (this.X.has_password) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder.j(uo6.M0(2131747396, null), new l8a((Object) this, (Object) bArr, (byte) 22));
                    ef efVar = alertDialog$Builder.a;
                    if (str == null && (password = this.X) != null && password.has_password) {
                        efVar.X = uo6.M0(2131742159, null);
                    } else {
                        efVar.X = uo6.M0(2131742150, null);
                    }
                    efVar.V = uo6.M0(2131742144, null);
                    Dialog showDialog = showDialog(efVar);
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
                    v28.f(this.currentAccount).k(i, new Object[0]);
                }
                lrc lrcVar2 = new lrc(7, this.X);
                lrcVar2.N = this.N;
                lrcVar2.L0(bArr != null ? bArr : this.Y, this.Z, this.a0, this.c0);
                lrcVar2.b0 = this.b0;
                lrcVar2.M = this.M;
                presentFragment(lrcVar2, true);
                v28.f(this.currentAccount).k(i3, this.X);
            }
        }
    }

    public final void C0(TLMethod tLMethod, boolean z, String str, TL_account.passwordInputSettings passwordinputsettings) {
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        if (tLMethod instanceof TLMethod_account_updatePasswordSettings) {
            TLMethod_account_updatePasswordSettings tLMethod_account_updatePasswordSettings = (TLMethod_account_updatePasswordSettings) tLMethod;
            if (tLMethod_account_updatePasswordSettings.password == null) {
                TL_account.Password password = this.X;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
                tLMethod_account_updatePasswordSettings.password = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow ? e9a.d(this.Y, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
            }
        }
        if (z || str == null) {
            bArr = null;
            bArr2 = null;
        } else {
            byte[] k1 = cn.k1(str);
            TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = this.X.new_algo;
            if (passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                bArr2 = k1;
                bArr = e9a.c(k1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
            } else {
                bArr2 = k1;
                bArr = null;
            }
        }
        vk2 vk2Var = new vk2((Object) this, z, (Object) bArr, (Object) str, (Object) passwordinputsettings, (byte) 6);
        if (z) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, vk2Var, 10);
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
            vk2Var.run(null, tL_error);
            return;
        }
        if (str != null) {
            byte[] b = e9a.b(bArr2, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo3);
            passwordinputsettings.new_password_hash = b;
            if (b == null) {
                TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                tL_error2.text = "ALGO_INVALID";
                vk2Var.run(null, tL_error2);
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, vk2Var, 10);
    }

    public final /* synthetic */ void D0(ValueAnimator valueAnimator) {
        this.simpleActionBar.setTitlesAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void E0() {
        y3b y3bVar = this.H;
        if (y3bVar != null) {
            y3bVar.b(false);
        }
    }

    public final void F0() {
        y3b y3bVar;
        if (getParentActivity() == null || getParentActivity().isFinishing() || (y3bVar = this.H) == null) {
            return;
        }
        y3bVar.b(true);
    }

    public final void G0() {
        for (cp2 cp2Var : this.s.f) {
            cp2Var.setText("");
            cp2Var.B(1.0f);
        }
        this.s.f[0].requestFocus();
        cn.E3(8.0f, this.s, new crc(this, (byte) 5));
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
        cn.E3(5.0f, this.r, null);
    }

    public final void I0() {
        TL_account.Password password = this.X;
        if (password.has_recovery) {
            this.U = "";
            M0(false);
            return;
        }
        lrc lrcVar = new lrc(this.currentAccount, 3, password);
        lrcVar.N = this.N;
        lrcVar.L0(this.Y, this.Z, this.a0, this.c0);
        lrcVar.S = this.S;
        lrcVar.T = this.T;
        ArrayList arrayList = this.O;
        ArrayList arrayList2 = lrcVar.O;
        arrayList2.addAll(arrayList);
        arrayList2.add(this);
        lrcVar.b0 = this.b0;
        lrcVar.M = this.M;
        presentFragment(lrcVar);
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
                        lrc lrcVar = new lrc(this.currentAccount, this.R == 0 ? (byte) 1 : (byte) 2, this.X);
                        lrcVar.N = this.N;
                        lrcVar.S = this.n.getText().toString();
                        lrcVar.L0(this.Y, this.Z, this.a0, this.c0);
                        lrcVar.d0 = this.d0;
                        lrcVar.O.addAll(this.O);
                        lrcVar.O.add(this);
                        lrcVar.b0 = this.b0;
                        lrcVar.M = this.M;
                        presentFragment(lrcVar);
                        break;
                    } else {
                        cn.E3(5.0f, this.r, null);
                        try {
                            this.r.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        try {
                            Toast.makeText(getParentActivity(), uo6.M0(2131747011, null), 0).show();
                            break;
                        } catch (Exception e) {
                            rk4.g(e, true);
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
                            Toast.makeText(getParentActivity(), uo6.M0(2131747013, null), 0).show();
                        } catch (Exception e2) {
                            rk4.g(e2, true);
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
                    TLMethod_auth_checkRecoveryPassword tLMethod_auth_checkRecoveryPassword = new TLMethod_auth_checkRecoveryPassword();
                    tLMethod_auth_checkRecoveryPassword.code = code;
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_auth_checkRecoveryPassword, new g3b(this, code, (byte) 23), 10);
                    break;
                case 5:
                    TLMethod_account_confirmPasswordEmail tLMethod_account_confirmPasswordEmail = new TLMethod_account_confirmPasswordEmail();
                    tLMethod_account_confirmPasswordEmail.code = this.s.getCode();
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_confirmPasswordEmail, new erc(this, r1), 10);
                    F0();
                    break;
                case 6:
                    TL_account.Password password = this.X;
                    if (password != null) {
                        lrc lrcVar2 = new lrc(this.currentAccount, 0, password);
                        lrcVar2.N = this.N;
                        lrcVar2.b0 = this.b0;
                        lrcVar2.M = this.M;
                        presentFragment(lrcVar2, true);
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
                            bj6 bj6Var = this.j0;
                            if (bj6Var != null) {
                                cn.g3(bj6Var);
                                this.j0 = null;
                                break;
                            }
                        } else {
                            Bundle m = yw2.m("afterSignup", true);
                            pw6 pw6Var = new pw6();
                            pw6Var.B0(m);
                            presentFragment(pw6Var, true);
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
                            byte[] k1 = cn.k1(obj3);
                            F0();
                            Utilities.e.b(new frc(this, k1, b));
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
        TLMethod_account_updatePasswordSettings tLMethod_account_updatePasswordSettings;
        byte b = 3;
        if (z && this.W && this.X.has_password) {
            F0();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_cancelPasswordEmail(), new erc(this, b));
            return;
        }
        String str = this.S;
        TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
        String str2 = "";
        if (z) {
            yuc.h(this.currentAccount).t();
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
            TLMethod_auth_recoverPassword tLMethod_auth_recoverPassword = new TLMethod_auth_recoverPassword();
            tLMethod_auth_recoverPassword.code = this.d0;
            tLMethod_auth_recoverPassword.new_settings = passwordinputsettings;
            tLMethod_account_updatePasswordSettings = tLMethod_auth_recoverPassword;
        } else {
            TLMethod_account_updatePasswordSettings tLMethod_account_updatePasswordSettings2 = new TLMethod_account_updatePasswordSettings();
            byte[] bArr = this.Y;
            if (bArr == null || bArr.length == 0 || (z && this.W)) {
                tLMethod_account_updatePasswordSettings2.password = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            tLMethod_account_updatePasswordSettings2.new_settings = passwordinputsettings;
            tLMethod_account_updatePasswordSettings = tLMethod_account_updatePasswordSettings2;
        }
        TLMethod_account_updatePasswordSettings tLMethod_account_updatePasswordSettings3 = tLMethod_account_updatePasswordSettings;
        F0();
        Utilities.e.b(new bo7((Object) this, (Object) tLMethod_account_updatePasswordSettings3, z, (Object) str, (Object) passwordinputsettings, (byte) 24));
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
        crc crcVar = this.g0;
        if (crcVar != null) {
            cn.r(crcVar);
        }
        vi9 animatedDrawable = this.a.getAnimatedDrawable();
        if (!z) {
            vi9[] vi9VarArr = this.f0;
            if (animatedDrawable != vi9VarArr[0]) {
                if (animatedDrawable != vi9VarArr[1]) {
                    if (this.n.length() == 0) {
                        if (animatedDrawable != null) {
                        }
                    }
                    crc crcVar2 = new crc(this, (byte) 3);
                    this.g0 = crcVar2;
                    cn.h3(crcVar2, Utilities.b.nextInt(2000) + 5000);
                }
            }
        }
        int nextInt = Utilities.b.nextInt() % 2;
        yi9 yi9Var = this.a;
        vi9[] vi9VarArr2 = this.f0;
        if (nextInt == 0) {
            yi9Var.setAnimation(vi9VarArr2[0]);
            this.f0[0].P(true, 0.0f);
        } else {
            yi9Var.setAnimation(vi9VarArr2[1]);
            this.f0[1].P(true, 0.0f);
        }
        if (!z) {
            this.a.d();
        }
        crc crcVar22 = new crc(this, (byte) 3);
        this.g0 = crcVar22;
        cn.h3(crcVar22, Utilities.b.nextInt(2000) + 5000);
    }

    public final void O0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = str;
        efVar.X = str2;
        showDialog(efVar);
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = uo6.M0(2131742294, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.G(this.M, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(uo6.M0(2131743382, null), null);
        alertDialog$Builder.g(uo6.M0(2131750512, null), new drc(this, (byte) 0));
        f8c.X((TextView) alertDialog$Builder.o().d(-2), d7c.k7, null);
    }

    public final void Q0() {
        if (this.c == null || this.simpleActionBar == null) {
            return;
        }
        boolean z = this.w.getScrollY() > this.c.getBottom() - cn.M(8.0f);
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
            ofFloat.addUpdateListener(new grb(this, (byte) 19));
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
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        char c;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new jrc(this));
        final byte b = 1;
        final byte b2 = 0;
        byte b3 = this.R;
        if (b3 == 5) {
            this.simpleActionBar.F().a(0, R.drawable.ic_ab_other).g(1, uo6.M0(2131754943, null));
        }
        final byte b4 = 2;
        if (!n0()) {
            y3b E = this.simpleActionBar.E(2, uo6.M0(2131747819, null), null, null);
            this.H = E;
            if (b3 == 5 || b3 == 4) {
                E.c(false, false);
            } else if (b3 != 2) {
                E.a(false, false);
            }
        }
        TextView l0 = l0(context);
        this.h = l0;
        l0.setVisibility(8);
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: brc
            public final /* synthetic */ lrc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b2;
                byte b6 = 1;
                lrc lrcVar = this.b;
                switch (b5) {
                    case 0:
                        byte b7 = lrcVar.R;
                        if (b7 != 0) {
                            if (b7 != 3) {
                                if (b7 == 2) {
                                    lrcVar.I0();
                                    break;
                                }
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lrcVar.getParentActivity());
                                String M0 = uo6.M0(2131742161, null);
                                ef efVar = alertDialog$Builder.a;
                                efVar.X = M0;
                                efVar.V = uo6.M0(2131742162, null);
                                alertDialog$Builder.j(uo6.M0(2131742163, null), new drc(lrcVar, (byte) 2));
                                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                lrcVar.showDialog(efVar);
                                TextView textView = (TextView) efVar.d(-1);
                                if (textView != null) {
                                    f8c.X(textView, d7c.k7, null);
                                    break;
                                }
                            }
                        } else {
                            lrcVar.F0();
                            TLMethod_auth_recoverPassword tLMethod_auth_recoverPassword = new TLMethod_auth_recoverPassword();
                            tLMethod_auth_recoverPassword.code = lrcVar.d0;
                            lrcVar.getConnectionsManager().sendRequest(tLMethod_auth_recoverPassword, new erc(lrcVar, b6));
                            break;
                        }
                        break;
                    case 1:
                        if (lrcVar.R == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.a0 = true;
                            twoStepVerificationActivity.H = lrcVar.X;
                            twoStepVerificationActivity.I = false;
                            twoStepVerificationActivity.b0 = lrcVar.M;
                            lrcVar.presentFragment(twoStepVerificationActivity, true);
                            bj6 bj6Var = lrcVar.j0;
                            if (bj6Var != null) {
                                cn.g3(bj6Var);
                                lrcVar.j0 = null;
                                break;
                            }
                        }
                        break;
                    case 2:
                        lrcVar.K0();
                        break;
                    case 3:
                        byte b8 = lrcVar.R;
                        lrcVar.P = true;
                        TransformationMethod transformationMethod = lrcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = lrcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            f8c.s(lrcVar.K, d7c.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && lrcVar.n.length() > 0 && lrcVar.n.hasFocus()) {
                                lrcVar.f0[3].L(-1);
                                vi9 animatedDrawable = lrcVar.a.getAnimatedDrawable();
                                vi9 vi9Var = lrcVar.f0[3];
                                if (animatedDrawable != vi9Var) {
                                    lrcVar.a.setAnimation(vi9Var);
                                    lrcVar.f0[3].J(18, false, false);
                                }
                                lrcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            f8c.s(lrcVar.K, d7c.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && lrcVar.n.length() > 0 && lrcVar.n.hasFocus()) {
                                lrcVar.f0[3].L(18);
                                vi9 animatedDrawable2 = lrcVar.a.getAnimatedDrawable();
                                vi9 vi9Var2 = lrcVar.f0[3];
                                if (animatedDrawable2 != vi9Var2) {
                                    lrcVar.a.setAnimation(vi9Var2);
                                }
                                lrcVar.f0[3].P(false, 0.0f);
                                lrcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = lrcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        lrcVar.P = false;
                        break;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(lrcVar.getParentActivity());
                        alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                        alertDialog$Builder2.j(uo6.M0(2131745679, null), new drc(lrcVar, (byte) 1));
                        String M02 = uo6.M0(2131745654, null);
                        ef efVar2 = alertDialog$Builder2.a;
                        efVar2.V = M02;
                        efVar2.X = uo6.M0(2131745635, null);
                        lrcVar.showDialog(efVar2);
                        break;
                    default:
                        lrcVar.o0();
                        break;
                }
            }
        });
        yi9 yi9Var = new yi9(context);
        this.a = yi9Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        yi9Var.setScaleType(scaleType);
        this.a.setTag(-33024);
        if (b3 == 2 && cn.Q1()) {
            this.a.setVisibility(8);
        } else if (!n0()) {
            yi9 yi9Var2 = this.a;
            Point point = cn.q;
            yi9Var2.setVisibility(point.x > point.y ? 8 : 0);
        }
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTag(-33024);
        TextView textView2 = this.c;
        int i = d7c.A6;
        f8c.X(textView2, i, null);
        this.c.setGravity(1);
        this.c.setPadding(cn.M(20.0f), 0, cn.M(20.0f), 0);
        f8b f8bVar = new f8b(context);
        this.d = f8bVar;
        f8bVar.setTag(-33024);
        f8c.X(this.d, d7c.x6, null);
        this.d.setGravity(1);
        this.d.setLineSpacing(cn.M(2.0f), 1.0f);
        this.d.setTextSize(1, 15.0f);
        this.d.setVisibility(8);
        this.d.setPadding(cn.M(20.0f), 0, cn.M(20.0f), 0);
        TextView l02 = l0(context);
        this.e = l02;
        l02.setVisibility(8);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: brc
            public final /* synthetic */ lrc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b;
                byte b6 = 1;
                lrc lrcVar = this.b;
                switch (b5) {
                    case 0:
                        byte b7 = lrcVar.R;
                        if (b7 != 0) {
                            if (b7 != 3) {
                                if (b7 == 2) {
                                    lrcVar.I0();
                                    break;
                                }
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lrcVar.getParentActivity());
                                String M0 = uo6.M0(2131742161, null);
                                ef efVar = alertDialog$Builder.a;
                                efVar.X = M0;
                                efVar.V = uo6.M0(2131742162, null);
                                alertDialog$Builder.j(uo6.M0(2131742163, null), new drc(lrcVar, (byte) 2));
                                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                lrcVar.showDialog(efVar);
                                TextView textView3 = (TextView) efVar.d(-1);
                                if (textView3 != null) {
                                    f8c.X(textView3, d7c.k7, null);
                                    break;
                                }
                            }
                        } else {
                            lrcVar.F0();
                            TLMethod_auth_recoverPassword tLMethod_auth_recoverPassword = new TLMethod_auth_recoverPassword();
                            tLMethod_auth_recoverPassword.code = lrcVar.d0;
                            lrcVar.getConnectionsManager().sendRequest(tLMethod_auth_recoverPassword, new erc(lrcVar, b6));
                            break;
                        }
                        break;
                    case 1:
                        if (lrcVar.R == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.a0 = true;
                            twoStepVerificationActivity.H = lrcVar.X;
                            twoStepVerificationActivity.I = false;
                            twoStepVerificationActivity.b0 = lrcVar.M;
                            lrcVar.presentFragment(twoStepVerificationActivity, true);
                            bj6 bj6Var = lrcVar.j0;
                            if (bj6Var != null) {
                                cn.g3(bj6Var);
                                lrcVar.j0 = null;
                                break;
                            }
                        }
                        break;
                    case 2:
                        lrcVar.K0();
                        break;
                    case 3:
                        byte b8 = lrcVar.R;
                        lrcVar.P = true;
                        TransformationMethod transformationMethod = lrcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = lrcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            f8c.s(lrcVar.K, d7c.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && lrcVar.n.length() > 0 && lrcVar.n.hasFocus()) {
                                lrcVar.f0[3].L(-1);
                                vi9 animatedDrawable = lrcVar.a.getAnimatedDrawable();
                                vi9 vi9Var = lrcVar.f0[3];
                                if (animatedDrawable != vi9Var) {
                                    lrcVar.a.setAnimation(vi9Var);
                                    lrcVar.f0[3].J(18, false, false);
                                }
                                lrcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            f8c.s(lrcVar.K, d7c.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && lrcVar.n.length() > 0 && lrcVar.n.hasFocus()) {
                                lrcVar.f0[3].L(18);
                                vi9 animatedDrawable2 = lrcVar.a.getAnimatedDrawable();
                                vi9 vi9Var2 = lrcVar.f0[3];
                                if (animatedDrawable2 != vi9Var2) {
                                    lrcVar.a.setAnimation(vi9Var2);
                                }
                                lrcVar.f0[3].P(false, 0.0f);
                                lrcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = lrcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        lrcVar.P = false;
                        break;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(lrcVar.getParentActivity());
                        alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                        alertDialog$Builder2.j(uo6.M0(2131745679, null), new drc(lrcVar, (byte) 1));
                        String M02 = uo6.M0(2131745654, null);
                        ef efVar2 = alertDialog$Builder2.a;
                        efVar2.V = M02;
                        efVar2.X = uo6.M0(2131745635, null);
                        lrcVar.showDialog(efVar2);
                        break;
                    default:
                        lrcVar.o0();
                        break;
                }
            }
        });
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        this.b.setGravity(17);
        f8c.X(this.b, d7c.Bi, null);
        this.b.setTextSize(1, 15.0f);
        this.b.setTypeface(cn.o());
        this.b.setBackground(v6c.f(d7c.xi, 25.0f));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: brc
            public final /* synthetic */ lrc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b4;
                byte b6 = 1;
                lrc lrcVar = this.b;
                switch (b5) {
                    case 0:
                        byte b7 = lrcVar.R;
                        if (b7 != 0) {
                            if (b7 != 3) {
                                if (b7 == 2) {
                                    lrcVar.I0();
                                    break;
                                }
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lrcVar.getParentActivity());
                                String M0 = uo6.M0(2131742161, null);
                                ef efVar = alertDialog$Builder.a;
                                efVar.X = M0;
                                efVar.V = uo6.M0(2131742162, null);
                                alertDialog$Builder.j(uo6.M0(2131742163, null), new drc(lrcVar, (byte) 2));
                                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                lrcVar.showDialog(efVar);
                                TextView textView32 = (TextView) efVar.d(-1);
                                if (textView32 != null) {
                                    f8c.X(textView32, d7c.k7, null);
                                    break;
                                }
                            }
                        } else {
                            lrcVar.F0();
                            TLMethod_auth_recoverPassword tLMethod_auth_recoverPassword = new TLMethod_auth_recoverPassword();
                            tLMethod_auth_recoverPassword.code = lrcVar.d0;
                            lrcVar.getConnectionsManager().sendRequest(tLMethod_auth_recoverPassword, new erc(lrcVar, b6));
                            break;
                        }
                        break;
                    case 1:
                        if (lrcVar.R == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.a0 = true;
                            twoStepVerificationActivity.H = lrcVar.X;
                            twoStepVerificationActivity.I = false;
                            twoStepVerificationActivity.b0 = lrcVar.M;
                            lrcVar.presentFragment(twoStepVerificationActivity, true);
                            bj6 bj6Var = lrcVar.j0;
                            if (bj6Var != null) {
                                cn.g3(bj6Var);
                                lrcVar.j0 = null;
                                break;
                            }
                        }
                        break;
                    case 2:
                        lrcVar.K0();
                        break;
                    case 3:
                        byte b8 = lrcVar.R;
                        lrcVar.P = true;
                        TransformationMethod transformationMethod = lrcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = lrcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            f8c.s(lrcVar.K, d7c.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && lrcVar.n.length() > 0 && lrcVar.n.hasFocus()) {
                                lrcVar.f0[3].L(-1);
                                vi9 animatedDrawable = lrcVar.a.getAnimatedDrawable();
                                vi9 vi9Var = lrcVar.f0[3];
                                if (animatedDrawable != vi9Var) {
                                    lrcVar.a.setAnimation(vi9Var);
                                    lrcVar.f0[3].J(18, false, false);
                                }
                                lrcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            f8c.s(lrcVar.K, d7c.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && lrcVar.n.length() > 0 && lrcVar.n.hasFocus()) {
                                lrcVar.f0[3].L(18);
                                vi9 animatedDrawable2 = lrcVar.a.getAnimatedDrawable();
                                vi9 vi9Var2 = lrcVar.f0[3];
                                if (animatedDrawable2 != vi9Var2) {
                                    lrcVar.a.setAnimation(vi9Var2);
                                }
                                lrcVar.f0[3].P(false, 0.0f);
                                lrcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = lrcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        lrcVar.P = false;
                        break;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(lrcVar.getParentActivity());
                        alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                        alertDialog$Builder2.j(uo6.M0(2131745679, null), new drc(lrcVar, (byte) 1));
                        String M02 = uo6.M0(2131745654, null);
                        ef efVar2 = alertDialog$Builder2.a;
                        efVar2.V = M02;
                        efVar2.X = uo6.M0(2131745635, null);
                        lrcVar.showDialog(efVar2);
                        break;
                    default:
                        lrcVar.o0();
                        break;
                }
            }
        });
        byte b5 = 6;
        if (b3 == 6 || b3 == 7 || b3 == 9) {
            c = 2;
            this.c.setTypeface(cn.o());
            this.c.setTextSize(1, 24.0f);
        } else {
            c = 2;
            this.c.setTypeface(cn.o());
            this.c.setTextSize(1, 20.0f);
        }
        t1 t1Var = new t1(context, (byte) 9);
        this.x = t1Var;
        t1Var.setOrientation(1);
        tfa tfaVar = new tfa(context, this.x, this.resourceProvider, false);
        this.w = tfaVar;
        tfaVar.setFillViewport(true);
        this.w.setDrawBackground(true);
        this.w.setVerticalScrollBarEnabled(false);
        this.w.setOverScrollMode(0);
        this.w.addView(this.x, new FrameLayout.LayoutParams(-1, -2));
        if (n0()) {
            this.x.setGravity(17);
            this.x.addView(this.a, eff.r(-2, -2, 1));
            this.x.addView(this.c, eff.t(-1, -2, 1, 0, 16, 0, 0));
            this.x.addView(this.d, eff.t(-1, -2, 1, 0, 12, 0, 0));
            this.x.addView(new Space(context), eff.o(-1, 82));
            irb irbVar = new irb(b5, context, this);
            irbVar.addView(this.w, eff.c(-1.0f, -1));
            irbVar.addView(this.b, eff.d(-1, 50.0f, 80, 16.0f, 0.0f, 16.0f, 16.0f));
            this.fragmentView = irbVar;
        } else {
            yb1 yb1Var = new yb1((byte) 10, context, this);
            yb1Var.addView(this.w);
            this.w.P.add(new crc(this, b5));
            this.x.addView(this.a, eff.t(-2, -2, 49, 0, 8, 0, 0));
            this.x.addView(this.c, eff.t(-1, -2, 49, 0, 12, 0, 0));
            this.x.addView(this.d, eff.t(-1, -2, 49, 0, 8, 0, 0));
            byte b6 = 20;
            this.x.addView(new Space(context), eff.o(-1, 20));
            this.r = new FrameLayout(context);
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.n = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 17.0f);
            this.n.setPadding(0, 0, 0, 0);
            f8c.v(this.n, d7c.f6, null);
            f8c.X(this.n, i, null);
            f8c.D(this.n, d7c.B6, null);
            this.n.setBackground(null);
            this.n.setMaxLines(1);
            this.n.setLines(1);
            this.n.setGravity(19);
            this.n.setCursorSize(cn.M(20.0f));
            this.n.setSingleLine(true);
            this.n.setCursorWidth(1.5f);
            this.n.setOnEditorActionListener(new irc(this, b2));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.addView(this.n, eff.q(0, -2, 1.0f, 16, 21, 15, 0, 15));
            e7 e7Var = new e7((byte) 4, context, this);
            this.K = e7Var;
            e7Var.setImageResource(R.drawable.msg_message);
            this.K.setScaleType(scaleType);
            this.K.setContentDescription(uo6.M0(2131743381, null));
            e7 e7Var2 = this.K;
            int i2 = d7c.c6;
            f8c.R(e7Var2, d7c.d0(d7c.v0(null, i2, false), 1, -1), null, f8c.M(i2), null);
            f8c.s(this.K, d7c.Ie, null, PorterDuff.Mode.MULTIPLY);
            cn.X3(this.K, false, 0.1f, true, false);
            final byte b7 = 3;
            this.K.setOnClickListener(new View.OnClickListener(this) { // from class: brc
                public final /* synthetic */ lrc b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b7;
                    byte b62 = 1;
                    lrc lrcVar = this.b;
                    switch (b52) {
                        case 0:
                            byte b72 = lrcVar.R;
                            if (b72 != 0) {
                                if (b72 != 3) {
                                    if (b72 == 2) {
                                        lrcVar.I0();
                                        break;
                                    }
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lrcVar.getParentActivity());
                                    String M0 = uo6.M0(2131742161, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.X = M0;
                                    efVar.V = uo6.M0(2131742162, null);
                                    alertDialog$Builder.j(uo6.M0(2131742163, null), new drc(lrcVar, (byte) 2));
                                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                    lrcVar.showDialog(efVar);
                                    TextView textView32 = (TextView) efVar.d(-1);
                                    if (textView32 != null) {
                                        f8c.X(textView32, d7c.k7, null);
                                        break;
                                    }
                                }
                            } else {
                                lrcVar.F0();
                                TLMethod_auth_recoverPassword tLMethod_auth_recoverPassword = new TLMethod_auth_recoverPassword();
                                tLMethod_auth_recoverPassword.code = lrcVar.d0;
                                lrcVar.getConnectionsManager().sendRequest(tLMethod_auth_recoverPassword, new erc(lrcVar, b62));
                                break;
                            }
                            break;
                        case 1:
                            if (lrcVar.R == 8) {
                                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                twoStepVerificationActivity.a0 = true;
                                twoStepVerificationActivity.H = lrcVar.X;
                                twoStepVerificationActivity.I = false;
                                twoStepVerificationActivity.b0 = lrcVar.M;
                                lrcVar.presentFragment(twoStepVerificationActivity, true);
                                bj6 bj6Var = lrcVar.j0;
                                if (bj6Var != null) {
                                    cn.g3(bj6Var);
                                    lrcVar.j0 = null;
                                    break;
                                }
                            }
                            break;
                        case 2:
                            lrcVar.K0();
                            break;
                        case 3:
                            byte b8 = lrcVar.R;
                            lrcVar.P = true;
                            TransformationMethod transformationMethod = lrcVar.n.getTransformationMethod();
                            EditTextBoldCursor editTextBoldCursor2 = lrcVar.n;
                            if (transformationMethod == null) {
                                editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                f8c.s(lrcVar.K, d7c.Ie, null, PorterDuff.Mode.MULTIPLY);
                                if (b8 == 0 && lrcVar.n.length() > 0 && lrcVar.n.hasFocus()) {
                                    lrcVar.f0[3].L(-1);
                                    vi9 animatedDrawable = lrcVar.a.getAnimatedDrawable();
                                    vi9 vi9Var = lrcVar.f0[3];
                                    if (animatedDrawable != vi9Var) {
                                        lrcVar.a.setAnimation(vi9Var);
                                        lrcVar.f0[3].J(18, false, false);
                                    }
                                    lrcVar.a.d();
                                }
                            } else {
                                editTextBoldCursor2.setTransformationMethod(null);
                                f8c.s(lrcVar.K, d7c.Je, null, PorterDuff.Mode.MULTIPLY);
                                if (b8 == 0 && lrcVar.n.length() > 0 && lrcVar.n.hasFocus()) {
                                    lrcVar.f0[3].L(18);
                                    vi9 animatedDrawable2 = lrcVar.a.getAnimatedDrawable();
                                    vi9 vi9Var2 = lrcVar.f0[3];
                                    if (animatedDrawable2 != vi9Var2) {
                                        lrcVar.a.setAnimation(vi9Var2);
                                    }
                                    lrcVar.f0[3].P(false, 0.0f);
                                    lrcVar.a.d();
                                }
                            }
                            EditTextBoldCursor editTextBoldCursor22 = lrcVar.n;
                            editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                            lrcVar.P = false;
                            break;
                        case 4:
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(lrcVar.getParentActivity());
                            alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                            alertDialog$Builder2.j(uo6.M0(2131745679, null), new drc(lrcVar, (byte) 1));
                            String M02 = uo6.M0(2131745654, null);
                            ef efVar2 = alertDialog$Builder2.a;
                            efVar2.V = M02;
                            efVar2.X = uo6.M0(2131745635, null);
                            lrcVar.showDialog(efVar2);
                            break;
                        default:
                            lrcVar.o0();
                            break;
                    }
                }
            });
            linearLayout.addView(this.K, eff.t(36, 36, 16, 6, 0, 12, 0));
            this.n.addTextChangedListener(new krc(this, b2));
            this.r.addView(linearLayout, eff.e(-1, -2, 16));
            this.x.addView(this.r, eff.o(-1, -2));
            ka3 ka3Var = new ka3(context);
            this.e0 = ka3Var;
            ka3Var.setVisibility(8);
            yb1Var.addView(this.e0);
            ks6 ks6Var = new ks6((byte) 3, context, this);
            this.s = ks6Var;
            ks6Var.setTag(-33024);
            this.s.b(6, 1);
            for (cp2 cp2Var : this.s.f) {
                cp2Var.setShowSoftInputOnFocusCompat(!m0());
                cp2Var.addTextChangedListener(new gd2(this));
                cp2Var.setOnFocusChangeListener(new pv0(this, b6));
            }
            this.s.setVisibility(8);
            this.x.addView(this.s, eff.t(-2, -2, 1, 0, 4, 0, 8));
            qua quaVar = new qua(context, (hd9) null);
            this.y = quaVar;
            this.x.addView(quaVar, eff.o(-1, -2));
            this.x.addView(this.e, eff.o(-1, 50));
            if (b3 == 4) {
                TextView l03 = l0(context);
                this.f = l03;
                l03.setText(uo6.M0(2131745637, null));
                this.x.addView(this.f, eff.o(-1, 50));
                final byte b8 = 4;
                this.f.setOnClickListener(new View.OnClickListener(this) { // from class: brc
                    public final /* synthetic */ lrc b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b8;
                        byte b62 = 1;
                        lrc lrcVar = this.b;
                        switch (b52) {
                            case 0:
                                byte b72 = lrcVar.R;
                                if (b72 != 0) {
                                    if (b72 != 3) {
                                        if (b72 == 2) {
                                            lrcVar.I0();
                                            break;
                                        }
                                    } else {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lrcVar.getParentActivity());
                                        String M0 = uo6.M0(2131742161, null);
                                        ef efVar = alertDialog$Builder.a;
                                        efVar.X = M0;
                                        efVar.V = uo6.M0(2131742162, null);
                                        alertDialog$Builder.j(uo6.M0(2131742163, null), new drc(lrcVar, (byte) 2));
                                        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                        lrcVar.showDialog(efVar);
                                        TextView textView32 = (TextView) efVar.d(-1);
                                        if (textView32 != null) {
                                            f8c.X(textView32, d7c.k7, null);
                                            break;
                                        }
                                    }
                                } else {
                                    lrcVar.F0();
                                    TLMethod_auth_recoverPassword tLMethod_auth_recoverPassword = new TLMethod_auth_recoverPassword();
                                    tLMethod_auth_recoverPassword.code = lrcVar.d0;
                                    lrcVar.getConnectionsManager().sendRequest(tLMethod_auth_recoverPassword, new erc(lrcVar, b62));
                                    break;
                                }
                                break;
                            case 1:
                                if (lrcVar.R == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.a0 = true;
                                    twoStepVerificationActivity.H = lrcVar.X;
                                    twoStepVerificationActivity.I = false;
                                    twoStepVerificationActivity.b0 = lrcVar.M;
                                    lrcVar.presentFragment(twoStepVerificationActivity, true);
                                    bj6 bj6Var = lrcVar.j0;
                                    if (bj6Var != null) {
                                        cn.g3(bj6Var);
                                        lrcVar.j0 = null;
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                lrcVar.K0();
                                break;
                            case 3:
                                byte b82 = lrcVar.R;
                                lrcVar.P = true;
                                TransformationMethod transformationMethod = lrcVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor2 = lrcVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    f8c.s(lrcVar.K, d7c.Ie, null, PorterDuff.Mode.MULTIPLY);
                                    if (b82 == 0 && lrcVar.n.length() > 0 && lrcVar.n.hasFocus()) {
                                        lrcVar.f0[3].L(-1);
                                        vi9 animatedDrawable = lrcVar.a.getAnimatedDrawable();
                                        vi9 vi9Var = lrcVar.f0[3];
                                        if (animatedDrawable != vi9Var) {
                                            lrcVar.a.setAnimation(vi9Var);
                                            lrcVar.f0[3].J(18, false, false);
                                        }
                                        lrcVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor2.setTransformationMethod(null);
                                    f8c.s(lrcVar.K, d7c.Je, null, PorterDuff.Mode.MULTIPLY);
                                    if (b82 == 0 && lrcVar.n.length() > 0 && lrcVar.n.hasFocus()) {
                                        lrcVar.f0[3].L(18);
                                        vi9 animatedDrawable2 = lrcVar.a.getAnimatedDrawable();
                                        vi9 vi9Var2 = lrcVar.f0[3];
                                        if (animatedDrawable2 != vi9Var2) {
                                            lrcVar.a.setAnimation(vi9Var2);
                                        }
                                        lrcVar.f0[3].P(false, 0.0f);
                                        lrcVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor22 = lrcVar.n;
                                editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                                lrcVar.P = false;
                                break;
                            case 4:
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(lrcVar.getParentActivity());
                                alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                                alertDialog$Builder2.j(uo6.M0(2131745679, null), new drc(lrcVar, (byte) 1));
                                String M02 = uo6.M0(2131745654, null);
                                ef efVar2 = alertDialog$Builder2.a;
                                efVar2.V = M02;
                                efVar2.X = uo6.M0(2131745635, null);
                                lrcVar.showDialog(efVar2);
                                break;
                            default:
                                lrcVar.o0();
                                break;
                        }
                    }
                });
            }
            this.x.addView(this.h, eff.o(-1, 50));
            this.fragmentView = yb1Var;
        }
        f8c.h(d7c.U6, null, this.fragmentView);
        switch (b3) {
            case 0:
            case 1:
                if (this.X.has_password) {
                    this.simpleActionBar.setTitle(uo6.M0(2131746775, null));
                    this.c.setText(uo6.M0(2131746775, null));
                } else {
                    String M0 = uo6.M0(b3 == 0 ? 2131751628 : 2131745977, null);
                    this.simpleActionBar.setTitle(M0);
                    this.c.setText(M0);
                }
                if (!TextUtils.isEmpty(this.d0)) {
                    this.h.setVisibility(0);
                    this.h.setText(uo6.M0(2131742163, null));
                }
                this.n.setHint(uo6.M0(b3 == 0 ? 2131751039 : 2131745977, null));
                this.n.setContentDescription(uo6.M0(b3 == 0 ? 2131751039 : 2131745977, null));
                this.n.setImeOptions(268435461);
                this.n.setInputType(v28.M1);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                this.L = b3 == 0;
                cn.X3(this.K, false, 0.1f, true, false);
                vi9[] vi9VarArr = new vi9[7];
                this.f0 = vi9VarArr;
                vi9VarArr[0] = new vi9(R.raw.tsv_setup_monkey_idle1, cn.M(120.0f), cn.M(120.0f), true, null);
                this.f0[1] = new vi9(R.raw.tsv_setup_monkey_idle2, cn.M(120.0f), cn.M(120.0f), true, null);
                this.f0[c] = new vi9(R.raw.tsv_monkey_close, cn.M(120.0f), cn.M(120.0f), true, null);
                this.f0[3] = new vi9(R.raw.tsv_setup_monkey_peek, cn.M(120.0f), cn.M(120.0f), true, null);
                this.f0[4] = new vi9(R.raw.tsv_setup_monkey_close_and_peek_to_idle, cn.M(120.0f), cn.M(120.0f), true, null);
                this.f0[5] = new vi9(R.raw.tsv_setup_monkey_close_and_peek, cn.M(120.0f), cn.M(120.0f), true, null);
                this.f0[6] = new vi9(R.raw.tsv_setup_monkey_tracking, cn.M(120.0f), cn.M(120.0f), true, null);
                vi9 vi9Var = this.f0[6];
                vi9Var.h = true;
                vi9Var.L(19);
                this.f0[c].O(97, this.i0);
                N0(true);
                if (b3 == 1) {
                    crc crcVar = this.g0;
                    if (crcVar != null) {
                        cn.r(crcVar);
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
                this.simpleActionBar.setTitle(uo6.M0(2131747009, null));
                this.h.setVisibility(0);
                this.h.setText(uo6.M0(2131742163, null));
                this.c.setText(uo6.M0(2131747009, null));
                this.d.setText(uo6.M0(2131747008, null));
                this.d.setVisibility(0);
                this.n.setHint(uo6.M0(2131747007, null));
                this.n.setContentDescription(uo6.M0(2131747007, null));
                this.n.setImeOptions(268435461);
                this.a.f(R.raw.tsv_setup_hint, v28.E1, v28.E1, null);
                this.a.d();
                break;
            case 3:
                this.simpleActionBar.setTitle(uo6.M0(2131745908, null));
                if (!this.c0) {
                    this.h.setText(uo6.M0(2131742163, null));
                }
                this.c.setText(uo6.M0(2131745908, null));
                this.d.setText(uo6.M0(2131745909, null));
                this.d.setVisibility(0);
                this.n.setHint(uo6.M0(2131746941, null));
                this.n.setContentDescription(uo6.M0(2131746941, null));
                this.n.setImeOptions(268435461);
                this.n.setInputType(33);
                this.a.f(R.raw.tsv_setup_email_sent, v28.E1, v28.E1, null);
                this.a.d();
                break;
            case 4:
                this.simpleActionBar.setTitle(uo6.M0(2131747002, null));
                this.c.setText(uo6.M0(2131747002, null));
                this.e0.setVisibility(0);
                this.r.setVisibility(8);
                String str = this.X.email_unconfirmed_pattern;
                String str2 = str != null ? str : "";
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str2);
                int indexOf = str2.indexOf(42);
                int lastIndexOf = str2.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    v5c v5cVar = new v5c();
                    v5cVar.a |= 256;
                    v5cVar.b = indexOf;
                    int i4 = lastIndexOf + 1;
                    v5cVar.c = i4;
                    valueOf.setSpan(new w5c(v5cVar, 0), indexOf, i4, 0);
                }
                this.d.setText(cn.n0(uo6.M0(2131745641, null), valueOf));
                this.d.setVisibility(0);
                this.s.setVisibility(0);
                this.a.f(R.raw.tsv_setup_mail, v28.E1, v28.E1, null);
                this.a.d();
                break;
            case 5:
                this.simpleActionBar.setTitle(uo6.M0(2131743068, null));
                this.c.setText(uo6.M0(2131743068, null));
                this.r.setVisibility(8);
                this.e0.setVisibility(0);
                f8b f8bVar2 = this.d;
                String str3 = this.X.email_unconfirmed_pattern;
                f8bVar2.setText(uo6.a0("EmailPasswordConfirmText2", null, 2131751122, str3 != null ? str3 : ""));
                this.d.setVisibility(0);
                this.h.setVisibility(0);
                this.h.setText(uo6.M0(2131745682, null));
                final byte b9 = 5;
                this.h.setOnClickListener(new View.OnClickListener(this) { // from class: brc
                    public final /* synthetic */ lrc b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b9;
                        byte b62 = 1;
                        lrc lrcVar = this.b;
                        switch (b52) {
                            case 0:
                                byte b72 = lrcVar.R;
                                if (b72 != 0) {
                                    if (b72 != 3) {
                                        if (b72 == 2) {
                                            lrcVar.I0();
                                            break;
                                        }
                                    } else {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lrcVar.getParentActivity());
                                        String M02 = uo6.M0(2131742161, null);
                                        ef efVar = alertDialog$Builder.a;
                                        efVar.X = M02;
                                        efVar.V = uo6.M0(2131742162, null);
                                        alertDialog$Builder.j(uo6.M0(2131742163, null), new drc(lrcVar, (byte) 2));
                                        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                        lrcVar.showDialog(efVar);
                                        TextView textView32 = (TextView) efVar.d(-1);
                                        if (textView32 != null) {
                                            f8c.X(textView32, d7c.k7, null);
                                            break;
                                        }
                                    }
                                } else {
                                    lrcVar.F0();
                                    TLMethod_auth_recoverPassword tLMethod_auth_recoverPassword = new TLMethod_auth_recoverPassword();
                                    tLMethod_auth_recoverPassword.code = lrcVar.d0;
                                    lrcVar.getConnectionsManager().sendRequest(tLMethod_auth_recoverPassword, new erc(lrcVar, b62));
                                    break;
                                }
                                break;
                            case 1:
                                if (lrcVar.R == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.a0 = true;
                                    twoStepVerificationActivity.H = lrcVar.X;
                                    twoStepVerificationActivity.I = false;
                                    twoStepVerificationActivity.b0 = lrcVar.M;
                                    lrcVar.presentFragment(twoStepVerificationActivity, true);
                                    bj6 bj6Var = lrcVar.j0;
                                    if (bj6Var != null) {
                                        cn.g3(bj6Var);
                                        lrcVar.j0 = null;
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                lrcVar.K0();
                                break;
                            case 3:
                                byte b82 = lrcVar.R;
                                lrcVar.P = true;
                                TransformationMethod transformationMethod = lrcVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor22 = lrcVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor22.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    f8c.s(lrcVar.K, d7c.Ie, null, PorterDuff.Mode.MULTIPLY);
                                    if (b82 == 0 && lrcVar.n.length() > 0 && lrcVar.n.hasFocus()) {
                                        lrcVar.f0[3].L(-1);
                                        vi9 animatedDrawable = lrcVar.a.getAnimatedDrawable();
                                        vi9 vi9Var2 = lrcVar.f0[3];
                                        if (animatedDrawable != vi9Var2) {
                                            lrcVar.a.setAnimation(vi9Var2);
                                            lrcVar.f0[3].J(18, false, false);
                                        }
                                        lrcVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor22.setTransformationMethod(null);
                                    f8c.s(lrcVar.K, d7c.Je, null, PorterDuff.Mode.MULTIPLY);
                                    if (b82 == 0 && lrcVar.n.length() > 0 && lrcVar.n.hasFocus()) {
                                        lrcVar.f0[3].L(18);
                                        vi9 animatedDrawable2 = lrcVar.a.getAnimatedDrawable();
                                        vi9 vi9Var22 = lrcVar.f0[3];
                                        if (animatedDrawable2 != vi9Var22) {
                                            lrcVar.a.setAnimation(vi9Var22);
                                        }
                                        lrcVar.f0[3].P(false, 0.0f);
                                        lrcVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor222 = lrcVar.n;
                                editTextBoldCursor222.setSelection(editTextBoldCursor222.length());
                                lrcVar.P = false;
                                break;
                            case 4:
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(lrcVar.getParentActivity());
                                alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                                alertDialog$Builder2.j(uo6.M0(2131745679, null), new drc(lrcVar, (byte) 1));
                                String M022 = uo6.M0(2131745654, null);
                                ef efVar2 = alertDialog$Builder2.a;
                                efVar2.V = M022;
                                efVar2.X = uo6.M0(2131745635, null);
                                lrcVar.showDialog(efVar2);
                                break;
                            default:
                                lrcVar.o0();
                                break;
                        }
                    }
                });
                this.s.setVisibility(0);
                this.a.f(R.raw.tsv_setup_mail, v28.E1, v28.E1, null);
                this.a.d();
                break;
            case 6:
                this.c.setText(uo6.M0(2131743380, null));
                this.d.setText(uo6.M0(2131745104, null));
                this.b.setText(uo6.M0(2131743382, null));
                this.d.setVisibility(0);
                this.a.f(R.raw.tsv_setup_intro, v28.V1, v28.V1, null);
                this.a.d();
                break;
            case 7:
                this.c.setText(uo6.M0(2131743384, null));
                this.d.setText(uo6.M0(2131743383, null));
                if (this.b0) {
                    this.b.setText(uo6.M0(2131743386, null));
                } else {
                    boolean z = this.N;
                    TextView textView4 = this.b;
                    if (z) {
                        textView4.setText(uo6.M0(2131751694, null));
                    } else {
                        textView4.setText(uo6.M0(2131743385, null));
                    }
                }
                this.d.setVisibility(0);
                this.a.f(R.raw.wallet_allset, v28.p2, v28.p2, null);
                this.a.d();
                break;
            case 8:
                this.simpleActionBar.setTitle(uo6.M0(2131746781, null));
                this.c.setText(uo6.M0(2131746781, null));
                this.d.setText(uo6.M0(2131752083, null));
                this.d.setVisibility(0);
                this.e.setText(uo6.M0(2131750509, null));
                this.e.setVisibility(0);
                this.n.setHint(uo6.M0(2131748365, null));
                this.n.setContentDescription(uo6.M0(2131748365, null));
                this.n.setImeOptions(268435462);
                this.n.setInputType(v28.M1);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                this.a.f(R.raw.wallet_science, v28.E1, v28.E1, null);
                this.a.d();
                break;
            case 9:
                this.c.setText(uo6.M0(2131752082, null));
                this.d.setText(uo6.M0(2131752081, null));
                this.b.setText(uo6.M0(2131752084, null));
                this.d.setVisibility(0);
                this.a.f(R.raw.wallet_perfect, v28.V1, v28.V1, null);
                this.a.d();
                break;
        }
        EditTextBoldCursor editTextBoldCursor3 = this.n;
        if (editTextBoldCursor3 != null) {
            editTextBoldCursor3.addTextChangedListener(new krc(this, b));
        }
        R0();
        v3b v3bVar = this.simpleActionBar;
        if (v3bVar != null) {
            v3bVar.setTitlesAlpha(0.0f);
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        if (this.M < 0 || this.parentLayout.getFragmentStack().size() != 1) {
            super.finishFragment();
            return;
        }
        Bundle m = yw2.m("afterSignup", true);
        pw6 pw6Var = new pw6();
        pw6Var.B0(m);
        presentFragment(pw6Var, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final tfa getScrollViewForSimpleGlass() {
        return this.w;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.n, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.B6));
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
            ks6 ks6Var = this.s;
            cp2[] cp2VarArr = ks6Var.f;
            if (i >= cp2VarArr.length) {
                ks6Var.postDelayed(new wbc((Object) this, (Object) runnable, (byte) 19), (cp2VarArr.length * 75) + 350);
                return;
            } else {
                cp2 cp2Var = cp2VarArr[i];
                cp2Var.postDelayed(new he8(cp2Var, (byte) 1), i * 75);
                i++;
            }
        }
    }

    public final boolean m0() {
        byte b = this.R;
        if ((b != 5 && b != 4) || cn.S1()) {
            return false;
        }
        Point point = cn.q;
        return point.x < point.y && !cn.E1();
    }

    public final boolean n0() {
        byte b = this.R;
        return b == 6 || b == 9 || b == 7;
    }

    public final void o0() {
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_resendPasswordEmail(), new jj2((byte) 0));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = uo6.M0(2131745681, null);
        ef efVar = alertDialog$Builder.a;
        efVar.X = M0;
        efVar.V = uo6.M0(2131743380, null);
        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
        showDialog(efVar);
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
            if (this.R == 2 && cn.Q1()) {
                this.a.setVisibility(8);
            } else if (!n0()) {
                yi9 yi9Var = this.a;
                Point point = cn.q;
                yi9Var.setVisibility(point.x > point.y ? 8 : 0);
            }
        }
        ka3 ka3Var = this.e0;
        if (ka3Var != null) {
            ka3Var.setVisibility(m0() ? 0 : 8);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.Q = false;
        crc crcVar = this.g0;
        if (crcVar != null) {
            cn.r(crcVar);
            this.g0 = null;
        }
        if (this.f0 != null) {
            int i = 0;
            while (true) {
                vi9[] vi9VarArr = this.f0;
                if (i >= vi9VarArr.length) {
                    break;
                }
                vi9VarArr[i].y(false);
                i++;
            }
            this.f0 = null;
        }
        cn.C2(getParentActivity(), this.classGuid);
        if (m0()) {
            cn.D2(getParentActivity(), this.classGuid);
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
        cn.Z2(getParentActivity(), this.classGuid);
        if (m0()) {
            cn.a3(getParentActivity(), this.classGuid);
            cn.x1(this.fragmentView);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            if (this.n != null && !m0()) {
                cn.h3(new crc(this, (byte) 1), 200L);
            }
            ks6 ks6Var = this.s;
            if (ks6Var == null || ks6Var.getVisibility() != 0) {
                return;
            }
            cn.h3(new crc(this, (byte) 2), 200L);
        }
    }

    public final /* synthetic */ void p0() {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        v28.f(this.currentAccount).k(v28.r0, new Object[0]);
        finishFragment();
    }

    public final void q0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.X = password;
            if (!TwoStepVerificationActivity.i0(password, false)) {
                el.u0(getParentActivity(), uo6.M0(2131743269, null), true);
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
                        v28.f(this.currentAccount).k(v28.r0, null, passwordKdfAlgo, securePasswordKdfAlgo, bArr, str, str2, null, null);
                        finishFragment();
                    }
                }
            }
            if (this.Q) {
                E0();
                K0();
            }
            v28.f(this.currentAccount).k(v28.s0, this.X);
        }
    }

    public final /* synthetic */ void r0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.X = password;
            TwoStepVerificationActivity.m0(password);
            v28.f(this.currentAccount).k(v28.s0, this.X);
            K0();
        }
    }

    public final void s0(TLRPC.TL_error tL_error) {
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_getPassword(), new erc(this, (byte) 4), 8);
            return;
        }
        E0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            this.d.setText(uo6.M0(2131752080, null));
            f8c.X(this.d, d7c.j7, null);
            H0(true);
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            O0(uo6.M0(R.string.AppName, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            O0(uo6.M0(R.string.AppName, null), uo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? uo6.G(intValue, "Seconds", new Object[0]) : uo6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    public final /* synthetic */ void t0(byte[] bArr) {
        TLMethod_account_getPasswordSettings tLMethod_account_getPasswordSettings = new TLMethod_account_getPasswordSettings();
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = this.X.current_algo;
        byte[] c = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow ? e9a.c(bArr, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
        g3b g3bVar = new g3b(this, c, (byte) 24);
        TL_account.Password password = this.X;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = password.current_algo;
        if (!(passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            g3bVar.run(null, tL_error);
            return;
        }
        TLRPC.TL_inputCheckPasswordSRP d = e9a.d(c, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
        tLMethod_account_getPasswordSettings.password = d;
        if (d != null) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_getPasswordSettings, g3bVar, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "ALGO_INVALID";
        g3bVar.run(null, tL_error2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(String str) {
        lrc lrcVar = new lrc(this.currentAccount, 0, this.X);
        lrcVar.N = this.N;
        lrcVar.O.addAll(this.O);
        lrcVar.O.add(this);
        lrcVar.d0 = str;
        lrcVar.M = this.M;
        presentFragment(lrcVar, true);
    }

    public final void w0() {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        v28 f = v28.f(this.currentAccount);
        byte[] bArr = this.Y;
        TL_account.Password password = this.X;
        f.k(v28.r0, bArr, password.new_algo, password.new_secure_algo, password.secure_random, this.U, this.T, null, this.S);
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        TL_account.Password password2 = this.X;
        password2.has_password = true;
        password2.has_recovery = true;
        password2.email_unconfirmed_pattern = "";
        twoStepVerificationActivity.I0(password2, this.Y, this.Z, this.a0);
        twoStepVerificationActivity.b0 = this.M;
        presentFragment(twoStepVerificationActivity, true);
        v28.f(this.currentAccount).k(v28.s0, this.X);
        bj6 bj6Var = this.j0;
        if (bj6Var != null) {
            cn.g3(bj6Var);
            this.j0 = null;
        }
    }

    public final void x0() {
        byte b = 4;
        if (this.X.has_password) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(uo6.M0(2131747396, null), new drc(this, b));
            boolean z = this.X.has_recovery;
            ef efVar = alertDialog$Builder.a;
            if (z) {
                efVar.X = uo6.M0(2131742160, null);
            } else {
                efVar.X = uo6.M0(2131742159, null);
            }
            efVar.V = uo6.M0(2131742144, null);
            Dialog showDialog = showDialog(efVar);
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
        lrc lrcVar = new lrc(7, password);
        lrcVar.N = this.N;
        lrcVar.L0(this.Y, this.Z, this.a0, this.c0);
        lrcVar.O.addAll(arrayList);
        lrcVar.b0 = this.b0;
        lrcVar.M = this.M;
        presentFragment(lrcVar, true);
        v28 f = v28.f(this.currentAccount);
        byte[] bArr = this.Y;
        TL_account.Password password2 = this.X;
        f.k(v28.r0, bArr, password2.new_algo, password2.new_secure_algo, password2.secure_random, this.U, this.T, null, this.S);
        v28.f(this.currentAccount).k(v28.s0, this.X);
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
            v28.f(this.currentAccount).k(v28.t0, new Object[0]);
            bj6 bj6Var = this.j0;
            if (bj6Var != null) {
                cn.g3(bj6Var);
                this.j0 = null;
            }
        }
    }

    public final /* synthetic */ void z0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.X = password;
            TwoStepVerificationActivity.m0(password);
            M0(z);
            v28.f(this.currentAccount).k(v28.s0, this.X);
        }
    }

    public void J0() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public lrc(int i, TL_account.Password password) {
        super(null);
        this.L = false;
        this.M = -1;
        this.O = new ArrayList();
        this.Y = new byte[0];
        this.h0 = new crc(this, (byte) 8);
        this.i0 = new crc(this, (byte) 0);
        this.R = i;
        this.X = password;
        if (password == null && (i == 6 || i == 8)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_getPassword(), new erc(this, (byte) 0), 10);
        } else {
            this.W = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
        }
    }
}
