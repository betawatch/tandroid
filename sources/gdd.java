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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class gdd extends v15 {
    public final GoogleSignInOptions F;

    public gdd(Context context, Looper looper, ie4 ie4Var, GoogleSignInOptions googleSignInOptions, b25 b25Var, c25 c25Var) {
        super(91, ie4Var, b25Var, c25Var, context, looper);
        v25 v25Var;
        Set<Scope> set = (Set) ie4Var.c;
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
        v25Var.i = zcd.a();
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

    @Override // hg0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return queryLocalInterface instanceof qdd ? (qdd) queryLocalInterface : new qdd(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 2);
    }

    @Override // hg0
    public final int i() {
        return 12451000;
    }

    @Override // hg0
    public final String l() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // hg0
    public final Intent m() {
        return odd.a(this.h, this.F);
    }

    @Override // hg0
    public final String n() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
