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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class uhg extends w45 {
    public final GoogleSignInOptions F;

    public uhg(Context context, Looper looper, xf4 xf4Var, GoogleSignInOptions googleSignInOptions, c55 c55Var, d55 d55Var) {
        super(91, xf4Var, c55Var, d55Var, context, looper);
        v55 v55Var;
        Set<Scope> set = (Set) xf4Var.c;
        if (googleSignInOptions != null) {
            v55Var = new v55();
            v55Var.a = new HashSet();
            v55Var.h = new HashMap();
            v55Var.a = new HashSet(googleSignInOptions.b);
            v55Var.b = googleSignInOptions.e;
            v55Var.c = googleSignInOptions.f;
            v55Var.d = googleSignInOptions.d;
            v55Var.e = googleSignInOptions.h;
            v55Var.f = googleSignInOptions.c;
            v55Var.g = googleSignInOptions.n;
            v55Var.h = GoogleSignInOptions.d(googleSignInOptions.r);
            v55Var.i = googleSignInOptions.s;
        } else {
            v55Var = new v55();
            v55Var.a = new HashSet();
            v55Var.h = new HashMap();
        }
        v55Var.i = nhg.a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = v55Var.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = v55Var.a;
        if (hashSet2.contains(GoogleSignInOptions.I)) {
            Scope scope2 = GoogleSignInOptions.H;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (v55Var.d && (v55Var.f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.y);
        }
        this.F = new GoogleSignInOptions(3, new ArrayList(hashSet2), v55Var.f, v55Var.d, v55Var.b, v55Var.c, v55Var.e, v55Var.g, v55Var.h, v55Var.i);
    }

    @Override // bi0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return queryLocalInterface instanceof eig ? (eig) queryLocalInterface : new eig(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 2);
    }

    @Override // bi0
    public final int i() {
        return 12451000;
    }

    @Override // bi0
    public final String l() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // bi0
    public final Intent m() {
        return cig.a(this.h, this.F);
    }

    @Override // bi0
    public final String n() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
