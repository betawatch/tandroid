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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ifd extends o35 {
    public final GoogleSignInOptions F;

    public ifd(Context context, Looper looper, ag4 ag4Var, GoogleSignInOptions googleSignInOptions, v35 v35Var, w35 w35Var) {
        super(91, ag4Var, v35Var, w35Var, context, looper);
        o45 o45Var;
        Set<Scope> set = (Set) ag4Var.c;
        if (googleSignInOptions != null) {
            o45Var = new o45();
            o45Var.a = new HashSet();
            o45Var.h = new HashMap();
            o45Var.a = new HashSet(googleSignInOptions.b);
            o45Var.b = googleSignInOptions.e;
            o45Var.c = googleSignInOptions.f;
            o45Var.d = googleSignInOptions.d;
            o45Var.e = googleSignInOptions.h;
            o45Var.f = googleSignInOptions.c;
            o45Var.g = googleSignInOptions.n;
            o45Var.h = GoogleSignInOptions.c(googleSignInOptions.r);
            o45Var.i = googleSignInOptions.s;
        } else {
            o45Var = new o45();
            o45Var.a = new HashSet();
            o45Var.h = new HashMap();
        }
        o45Var.i = bfd.a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = o45Var.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = o45Var.a;
        if (hashSet2.contains(GoogleSignInOptions.F)) {
            Scope scope2 = GoogleSignInOptions.E;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (o45Var.d && (o45Var.f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.y);
        }
        this.F = new GoogleSignInOptions(3, new ArrayList(hashSet2), o45Var.f, o45Var.d, o45Var.b, o45Var.c, o45Var.e, o45Var.g, o45Var.h, o45Var.i);
    }

    @Override // gh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return queryLocalInterface instanceof sfd ? (sfd) queryLocalInterface : new sfd(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 2);
    }

    @Override // gh0
    public final int i() {
        return 12451000;
    }

    @Override // gh0
    public final String l() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // gh0
    public final Intent m() {
        return qfd.a(this.h, this.F);
    }

    @Override // gh0
    public final String n() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
