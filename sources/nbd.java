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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class nbd extends a15 {
    public final GoogleSignInOptions F;

    public nbd(Context context, Looper looper, f0c f0cVar, GoogleSignInOptions googleSignInOptions, h15 h15Var, i15 i15Var) {
        super(91, h15Var, i15Var, f0cVar, context, looper);
        a25 a25Var;
        Set<Scope> set = (Set) f0cVar.b;
        if (googleSignInOptions != null) {
            a25Var = new a25();
            a25Var.a = new HashSet();
            a25Var.h = new HashMap();
            a25Var.a = new HashSet(googleSignInOptions.b);
            a25Var.b = googleSignInOptions.e;
            a25Var.c = googleSignInOptions.f;
            a25Var.d = googleSignInOptions.d;
            a25Var.e = googleSignInOptions.h;
            a25Var.f = googleSignInOptions.c;
            a25Var.g = googleSignInOptions.n;
            a25Var.h = GoogleSignInOptions.c(googleSignInOptions.r);
            a25Var.i = googleSignInOptions.s;
        } else {
            a25Var = new a25();
            a25Var.a = new HashSet();
            a25Var.h = new HashMap();
        }
        a25Var.i = gbd.a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = a25Var.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = a25Var.a;
        if (hashSet2.contains(GoogleSignInOptions.F)) {
            Scope scope2 = GoogleSignInOptions.E;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (a25Var.d && (a25Var.f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.y);
        }
        this.F = new GoogleSignInOptions(3, new ArrayList(hashSet2), a25Var.f, a25Var.d, a25Var.b, a25Var.c, a25Var.e, a25Var.g, a25Var.h, a25Var.i);
    }

    @Override // hg0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return queryLocalInterface instanceof xbd ? (xbd) queryLocalInterface : new xbd(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 2);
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
        return vbd.a(this.h, this.F);
    }

    @Override // hg0
    public final String n() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
