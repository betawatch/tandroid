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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class nvd extends vb5 {
    public final GoogleSignInOptions F;

    public nvd(Context context, Looper looper, yl4 yl4Var, GoogleSignInOptions googleSignInOptions, bc5 bc5Var, cc5 cc5Var) {
        super(91, yl4Var, bc5Var, cc5Var, context, looper);
        vc5 vc5Var;
        Set<Scope> set = (Set) yl4Var.c;
        if (googleSignInOptions != null) {
            vc5Var = new vc5();
            vc5Var.a = new HashSet();
            vc5Var.h = new HashMap();
            vc5Var.a = new HashSet(googleSignInOptions.b);
            vc5Var.b = googleSignInOptions.e;
            vc5Var.c = googleSignInOptions.f;
            vc5Var.d = googleSignInOptions.d;
            vc5Var.e = googleSignInOptions.h;
            vc5Var.f = googleSignInOptions.c;
            vc5Var.g = googleSignInOptions.n;
            vc5Var.h = GoogleSignInOptions.d(googleSignInOptions.r);
            vc5Var.i = googleSignInOptions.s;
        } else {
            vc5Var = new vc5();
            vc5Var.a = new HashSet();
            vc5Var.h = new HashMap();
        }
        vc5Var.i = gvd.a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = vc5Var.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = vc5Var.a;
        if (hashSet2.contains(GoogleSignInOptions.I)) {
            Scope scope2 = GoogleSignInOptions.H;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (vc5Var.d && (vc5Var.f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.y);
        }
        this.F = new GoogleSignInOptions(3, new ArrayList(hashSet2), vc5Var.f, vc5Var.d, vc5Var.b, vc5Var.c, vc5Var.e, vc5Var.g, vc5Var.h, vc5Var.i);
    }

    @Override // dj0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return queryLocalInterface instanceof xvd ? (xvd) queryLocalInterface : new xvd(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 2);
    }

    @Override // dj0
    public final int i() {
        return 12451000;
    }

    @Override // dj0
    public final String l() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // dj0
    public final Intent m() {
        return vvd.a(this.h, this.F);
    }

    @Override // dj0
    public final String n() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
