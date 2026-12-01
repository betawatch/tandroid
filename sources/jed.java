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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class jed extends s25 {
    public final GoogleSignInOptions F;

    public jed(Context context, Looper looper, df4 df4Var, GoogleSignInOptions googleSignInOptions, z25 z25Var, a35 a35Var) {
        super(91, df4Var, z25Var, a35Var, context, looper);
        s35 s35Var;
        Set<Scope> set = (Set) df4Var.c;
        if (googleSignInOptions != null) {
            s35Var = new s35();
            s35Var.a = new HashSet();
            s35Var.h = new HashMap();
            s35Var.a = new HashSet(googleSignInOptions.b);
            s35Var.b = googleSignInOptions.e;
            s35Var.c = googleSignInOptions.f;
            s35Var.d = googleSignInOptions.d;
            s35Var.e = googleSignInOptions.h;
            s35Var.f = googleSignInOptions.c;
            s35Var.g = googleSignInOptions.n;
            s35Var.h = GoogleSignInOptions.c(googleSignInOptions.r);
            s35Var.i = googleSignInOptions.s;
        } else {
            s35Var = new s35();
            s35Var.a = new HashSet();
            s35Var.h = new HashMap();
        }
        s35Var.i = ced.a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = s35Var.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = s35Var.a;
        if (hashSet2.contains(GoogleSignInOptions.F)) {
            Scope scope2 = GoogleSignInOptions.E;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (s35Var.d && (s35Var.f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.y);
        }
        this.F = new GoogleSignInOptions(3, new ArrayList(hashSet2), s35Var.f, s35Var.d, s35Var.b, s35Var.c, s35Var.e, s35Var.g, s35Var.h, s35Var.i);
    }

    @Override // sg0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return queryLocalInterface instanceof ted ? (ted) queryLocalInterface : new ted(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 2);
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
        return red.a(this.h, this.F);
    }

    @Override // sg0
    public final String n() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
