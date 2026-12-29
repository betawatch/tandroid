package com.google.android.gms.auth.api.signin.internal;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.api.Status;
import java.lang.reflect.Modifier;
import java.util.Set;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class SignInHubActivity extends du4 {
    public static boolean X = false;
    public boolean S = false;
    public SignInConfiguration T;
    public boolean U;
    public int V;
    public Intent W;

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return true;
    }

    @Override // du4, ms2, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        GoogleSignInAccount googleSignInAccount;
        if (this.S) {
            return;
        }
        setResult(0);
        if (i != 40962) {
            return;
        }
        if (intent != null) {
            SignInAccount signInAccount = (SignInAccount) intent.getParcelableExtra("signInAccount");
            if (signInAccount != null && (googleSignInAccount = signInAccount.b) != null) {
                oag u1 = oag.u1(this);
                GoogleSignInOptions googleSignInOptions = this.T.b;
                synchronized (u1) {
                    ((teb) u1.a).c(googleSignInAccount, googleSignInOptions);
                }
                intent.removeExtra("signInAccount");
                intent.putExtra("googleSignInAccount", googleSignInAccount);
                this.U = true;
                this.V = i2;
                this.W = intent;
                v();
                return;
            }
            if (intent.hasExtra("errorCode")) {
                int intExtra = intent.getIntExtra("errorCode", 8);
                if (intExtra == 13) {
                    intExtra = 12501;
                }
                x(intExtra);
                return;
            }
        }
        x(8);
    }

    @Override // du4, ms2, ls2, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        String action = intent.getAction();
        if (action == null) {
            Log.e("AuthSignInClient", "Null action");
            x(12500);
            return;
        }
        if (action.equals("com.google.android.gms.auth.NO_IMPL")) {
            Log.e("AuthSignInClient", "Action not implemented");
            x(12500);
            return;
        }
        if (!action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") && !action.equals("com.google.android.gms.auth.APPAUTH_SIGN_IN")) {
            Log.e("AuthSignInClient", "Unknown action: ".concat(String.valueOf(intent.getAction())));
            finish();
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra("config");
        if (bundleExtra == null) {
            Log.e("AuthSignInClient", "Activity started with no configuration.");
            setResult(0);
            finish();
            return;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) bundleExtra.getParcelable("config");
        if (signInConfiguration == null) {
            Log.e("AuthSignInClient", "Activity started with invalid configuration.");
            setResult(0);
            finish();
            return;
        }
        this.T = signInConfiguration;
        if (bundle != null) {
            boolean z = bundle.getBoolean("signingInGoogleApiClients");
            this.U = z;
            if (z) {
                this.V = bundle.getInt("signInResultCode");
                Intent intent2 = (Intent) bundle.getParcelable("signInResultData");
                if (intent2 != null) {
                    this.W = intent2;
                    v();
                    return;
                } else {
                    Log.e("AuthSignInClient", "Sign in result data cannot be null");
                    setResult(0);
                    finish();
                    return;
                }
            }
            return;
        }
        if (X) {
            setResult(0);
            x(12502);
            return;
        }
        X = true;
        Intent intent3 = new Intent(action);
        if (action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN")) {
            intent3.setPackage("com.google.android.gms");
        } else {
            intent3.setPackage(getPackageName());
        }
        intent3.putExtra("config", this.T);
        try {
            startActivityForResult(intent3, 40962);
        } catch (ActivityNotFoundException unused) {
            this.S = true;
            Log.w("AuthSignInClient", "Could not launch sign in Intent. Google Play Service is probably being updated...");
            x(17);
        }
    }

    @Override // du4, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        X = false;
    }

    @Override // ms2, ls2, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("signingInGoogleApiClients", this.U);
        if (this.U) {
            bundle.putInt("signInResultCode", this.V);
            bundle.putParcelable("signInResultData", this.W);
        }
    }

    public final void v() {
        sh6 sh6Var = (sh6) new hj8(f(), sh6.d).L1(sh6.class);
        q8b q8bVar = new q8b((Object) this, (byte) 14);
        boolean z = sh6Var.c;
        hya hyaVar = sh6Var.b;
        if (z) {
            rfe.b("Called while creating a loader");
            return;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            rfe.b("initLoader must be called on the main thread");
            return;
        }
        hyaVar.getClass();
        rh6 rh6Var = (rh6) kjg.a(hyaVar, 0);
        if (rh6Var == null) {
            try {
                sh6Var.c = true;
                Set set = z75.a;
                synchronized (set) {
                }
                bag bagVar = new bag(this, set);
                if (bag.class.isMemberClass() && !Modifier.isStatic(bag.class.getModifiers())) {
                    throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + bagVar);
                }
                rh6 rh6Var2 = new rh6(bagVar);
                hyaVar.c(0, rh6Var2);
                sh6Var.c = false;
                f51 f51Var = new f51(rh6Var2.l, q8bVar);
                rh6Var2.d(this, f51Var);
                f51 f51Var2 = rh6Var2.n;
                if (f51Var2 != null) {
                    rh6Var2.h(f51Var2);
                }
                rh6Var2.m = this;
                rh6Var2.n = f51Var;
            } catch (Throwable th) {
                sh6Var.c = false;
                throw th;
            }
        } else {
            f51 f51Var3 = new f51(rh6Var.l, q8bVar);
            rh6Var.d(this, f51Var3);
            f51 f51Var4 = rh6Var.n;
            if (f51Var4 != null) {
                rh6Var.h(f51Var4);
            }
            rh6Var.m = this;
            rh6Var.n = f51Var3;
        }
        X = false;
    }

    public final void x(int i) {
        Status status = new Status(i, null, null, null);
        Intent intent = new Intent();
        intent.putExtra("googleSignInStatus", status);
        setResult(0, intent);
        finish();
        X = false;
    }
}
