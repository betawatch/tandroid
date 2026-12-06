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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class dhd extends c45 {
    public final GoogleSignInOptions F;

    public dhd(Context context, Looper looper, ng4 ng4Var, GoogleSignInOptions googleSignInOptions, j45 j45Var, k45 k45Var) {
        super(91, ng4Var, j45Var, k45Var, context, looper);
        c55 c55Var;
        Set<Scope> set = (Set) ng4Var.c;
        if (googleSignInOptions != null) {
            c55Var = new c55();
            c55Var.a = new HashSet();
            c55Var.h = new HashMap();
            c55Var.a = new HashSet(googleSignInOptions.b);
            c55Var.b = googleSignInOptions.e;
            c55Var.c = googleSignInOptions.f;
            c55Var.d = googleSignInOptions.d;
            c55Var.e = googleSignInOptions.h;
            c55Var.f = googleSignInOptions.c;
            c55Var.g = googleSignInOptions.n;
            c55Var.h = GoogleSignInOptions.c(googleSignInOptions.r);
            c55Var.i = googleSignInOptions.s;
        } else {
            c55Var = new c55();
            c55Var.a = new HashSet();
            c55Var.h = new HashMap();
        }
        c55Var.i = wgd.a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = c55Var.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = c55Var.a;
        if (hashSet2.contains(GoogleSignInOptions.F)) {
            Scope scope2 = GoogleSignInOptions.E;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (c55Var.d && (c55Var.f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.y);
        }
        this.F = new GoogleSignInOptions(3, new ArrayList(hashSet2), c55Var.f, c55Var.d, c55Var.b, c55Var.c, c55Var.e, c55Var.g, c55Var.h, c55Var.i);
    }

    @Override // kh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return queryLocalInterface instanceof nhd ? (nhd) queryLocalInterface : new nhd(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 2);
    }

    @Override // kh0
    public final int i() {
        return 12451000;
    }

    @Override // kh0
    public final String l() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // kh0
    public final Intent m() {
        return lhd.a(this.h, this.F);
    }

    @Override // kh0
    public final String n() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
