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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class oef extends rb5 {
    public final GoogleSignInOptions F;

    public oef(Context context, Looper looper, sl4 sl4Var, GoogleSignInOptions googleSignInOptions, xb5 xb5Var, yb5 yb5Var) {
        super(91, sl4Var, xb5Var, yb5Var, context, looper);
        rc5 rc5Var;
        Set<Scope> set = (Set) sl4Var.c;
        if (googleSignInOptions != null) {
            rc5Var = new rc5();
            rc5Var.a = new HashSet();
            rc5Var.h = new HashMap();
            rc5Var.a = new HashSet(googleSignInOptions.b);
            rc5Var.b = googleSignInOptions.e;
            rc5Var.c = googleSignInOptions.f;
            rc5Var.d = googleSignInOptions.d;
            rc5Var.e = googleSignInOptions.h;
            rc5Var.f = googleSignInOptions.c;
            rc5Var.g = googleSignInOptions.n;
            rc5Var.h = GoogleSignInOptions.d(googleSignInOptions.r);
            rc5Var.i = googleSignInOptions.s;
        } else {
            rc5Var = new rc5();
            rc5Var.a = new HashSet();
            rc5Var.h = new HashMap();
        }
        rc5Var.i = hef.a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = rc5Var.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = rc5Var.a;
        if (hashSet2.contains(GoogleSignInOptions.I)) {
            Scope scope2 = GoogleSignInOptions.H;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (rc5Var.d && (rc5Var.f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.y);
        }
        this.F = new GoogleSignInOptions(3, new ArrayList(hashSet2), rc5Var.f, rc5Var.d, rc5Var.b, rc5Var.c, rc5Var.e, rc5Var.g, rc5Var.h, rc5Var.i);
    }

    @Override // aj0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return queryLocalInterface instanceof yef ? (yef) queryLocalInterface : new yef(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 2);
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
        return wef.a(this.h, this.F);
    }

    @Override // aj0
    public final String n() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
