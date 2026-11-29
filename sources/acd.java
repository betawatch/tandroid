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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class acd extends w15 {
    public final GoogleSignInOptions F;

    public acd(Context context, Looper looper, q0c q0cVar, GoogleSignInOptions googleSignInOptions, c25 c25Var, d25 d25Var) {
        super(91, c25Var, d25Var, q0cVar, context, looper);
        v25 v25Var;
        Set<Scope> set = (Set) q0cVar.b;
        if (googleSignInOptions != null) {
            v25Var = new v25();
            v25Var.a = new HashSet();
            v25Var.h = new HashMap();
            v25Var.a = new HashSet(googleSignInOptions.b);
            v25Var.b = googleSignInOptions.e;
            v25Var.c = googleSignInOptions.f;
            v25Var.d = googleSignInOptions.d;
            v25Var.e = googleSignInOptions.h;
            v25Var.f = googleSignInOptions.c;
            v25Var.g = googleSignInOptions.n;
            v25Var.h = GoogleSignInOptions.c(googleSignInOptions.r);
            v25Var.i = googleSignInOptions.s;
        } else {
            v25Var = new v25();
            v25Var.a = new HashSet();
            v25Var.h = new HashMap();
        }
        v25Var.i = tbd.a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = v25Var.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = v25Var.a;
        if (hashSet2.contains(GoogleSignInOptions.F)) {
            Scope scope2 = GoogleSignInOptions.E;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (v25Var.d && (v25Var.f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.y);
        }
        this.F = new GoogleSignInOptions(3, new ArrayList(hashSet2), v25Var.f, v25Var.d, v25Var.b, v25Var.c, v25Var.e, v25Var.g, v25Var.h, v25Var.i);
    }

    @Override // ih0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return queryLocalInterface instanceof kcd ? (kcd) queryLocalInterface : new kcd(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 2);
    }

    @Override // ih0
    public final int i() {
        return 12451000;
    }

    @Override // ih0
    public final String l() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // ih0
    public final Intent m() {
        return icd.a(this.h, this.F);
    }

    @Override // ih0
    public final String n() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
