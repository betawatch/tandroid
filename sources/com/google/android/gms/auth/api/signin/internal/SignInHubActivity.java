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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class SignInHubActivity extends ay4 {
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

    @Override // ay4, zu2, android.app.Activity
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
                xef d1 = xef.d1(this);
                GoogleSignInOptions googleSignInOptions = this.T.b;
                synchronized (d1) {
                    ((knb) d1.b).c(googleSignInAccount, googleSignInOptions);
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

    @Override // ay4, zu2, yu2, android.app.Activity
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

    @Override // ay4, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        X = false;
    }

    @Override // zu2, yu2, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("signingInGoogleApiClients", this.U);
        if (this.U) {
            bundle.putInt("signInResultCode", this.V);
            bundle.putParcelable("signInResultData", this.W);
        }
    }

    public final void v() {
        sn6 sn6Var = (sn6) new qr8(f(), sn6.d).U0(sn6.class);
        hde hdeVar = new hde((Object) this, (byte) 6);
        boolean z = sn6Var.c;
        p6b p6bVar = sn6Var.b;
        if (z) {
            ujd.b("Called while creating a loader");
            return;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            ujd.b("initLoader must be called on the main thread");
            return;
        }
        p6bVar.getClass();
        rn6 rn6Var = (rn6) ynf.a(p6bVar, 0);
        if (rn6Var == null) {
            try {
                sn6Var.c = true;
                Set set = zb5.a;
                synchronized (set) {
                }
                kef kefVar = new kef(this, set);
                if (kef.class.isMemberClass() && !Modifier.isStatic(kef.class.getModifiers())) {
                    throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + kefVar);
                }
                rn6 rn6Var2 = new rn6(kefVar);
                p6bVar.c(0, rn6Var2);
                sn6Var.c = false;
                g61 g61Var = new g61(rn6Var2.l, hdeVar);
                rn6Var2.d(this, g61Var);
                g61 g61Var2 = rn6Var2.n;
                if (g61Var2 != null) {
                    rn6Var2.h(g61Var2);
                }
                rn6Var2.m = this;
                rn6Var2.n = g61Var;
            } catch (Throwable th) {
                sn6Var.c = false;
                throw th;
            }
        } else {
            g61 g61Var3 = new g61(rn6Var.l, hdeVar);
            rn6Var.d(this, g61Var3);
            g61 g61Var4 = rn6Var.n;
            if (g61Var4 != null) {
                rn6Var.h(g61Var4);
            }
            rn6Var.m = this;
            rn6Var.n = g61Var3;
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
