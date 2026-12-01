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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ied extends t25 {
    public final GoogleSignInOptions F;

    public ied(Context context, Looper looper, ef4 ef4Var, GoogleSignInOptions googleSignInOptions, a35 a35Var, b35 b35Var) {
        super(91, ef4Var, a35Var, b35Var, context, looper);
        t35 t35Var;
        Set<Scope> set = (Set) ef4Var.c;
        if (googleSignInOptions != null) {
            t35Var = new t35();
            t35Var.a = new HashSet();
            t35Var.h = new HashMap();
            t35Var.a = new HashSet(googleSignInOptions.b);
            t35Var.b = googleSignInOptions.e;
            t35Var.c = googleSignInOptions.f;
            t35Var.d = googleSignInOptions.d;
            t35Var.e = googleSignInOptions.h;
            t35Var.f = googleSignInOptions.c;
            t35Var.g = googleSignInOptions.n;
            t35Var.h = GoogleSignInOptions.c(googleSignInOptions.r);
            t35Var.i = googleSignInOptions.s;
        } else {
            t35Var = new t35();
            t35Var.a = new HashSet();
            t35Var.h = new HashMap();
        }
        t35Var.i = bed.a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = t35Var.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = t35Var.a;
        if (hashSet2.contains(GoogleSignInOptions.F)) {
            Scope scope2 = GoogleSignInOptions.E;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (t35Var.d && (t35Var.f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.y);
        }
        this.F = new GoogleSignInOptions(3, new ArrayList(hashSet2), t35Var.f, t35Var.d, t35Var.b, t35Var.c, t35Var.e, t35Var.g, t35Var.h, t35Var.i);
    }

    @Override // sg0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return queryLocalInterface instanceof sed ? (sed) queryLocalInterface : new sed(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 2);
    }

    @Override // sg0
    public final int i() {
        return 12451000;
    }

    @Override // sg0
    public final String l() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // sg0
    public final Intent m() {
        return qed.a(this.h, this.F);
    }

    @Override // sg0
    public final String n() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
