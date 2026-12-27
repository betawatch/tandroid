// default package

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class dgf extends sb5 {
    public final GoogleSignInOptions F;

    public dgf(Context context, Looper looper, tl4 tl4Var, GoogleSignInOptions googleSignInOptions, yb5 yb5Var, zb5 zb5Var) {
        super(91, tl4Var, yb5Var, zb5Var, context, looper);
        sc5 sc5Var;
        Set<Scope> set = (Set) tl4Var.c;
        if (googleSignInOptions != null) {
            sc5Var = new sc5();
            sc5Var.a = new HashSet();
            sc5Var.h = new HashMap();
            sc5Var.a = new HashSet(googleSignInOptions.b);
            sc5Var.b = googleSignInOptions.e;
            sc5Var.c = googleSignInOptions.f;
            sc5Var.d = googleSignInOptions.d;
            sc5Var.e = googleSignInOptions.h;
            sc5Var.f = googleSignInOptions.c;
            sc5Var.g = googleSignInOptions.n;
            sc5Var.h = GoogleSignInOptions.d(googleSignInOptions.r);
            sc5Var.i = googleSignInOptions.s;
        } else {
            sc5Var = new sc5();
            sc5Var.a = new HashSet();
            sc5Var.h = new HashMap();
        }
        sc5Var.i = wff.a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = sc5Var.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = sc5Var.a;
        if (hashSet2.contains(GoogleSignInOptions.I)) {
            Scope scope2 = GoogleSignInOptions.H;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (sc5Var.d && (sc5Var.f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.y);
        }
        this.F = new GoogleSignInOptions(3, new ArrayList(hashSet2), sc5Var.f, sc5Var.d, sc5Var.b, sc5Var.c, sc5Var.e, sc5Var.g, sc5Var.h, sc5Var.i);
    }

    @Override // aj0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return queryLocalInterface instanceof ngf ? (ngf) queryLocalInterface : new ngf(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 2);
    }

    @Override // aj0
    public final int i() {
        return 12451000;
    }

    @Override // aj0
    public final String l() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // aj0
    public final Intent m() {
        return lgf.a(this.h, this.F);
    }

    @Override // aj0
    public final String n() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
