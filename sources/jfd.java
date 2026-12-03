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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class jfd extends n35 {
    public final GoogleSignInOptions F;

    public jfd(Context context, Looper looper, zf4 zf4Var, GoogleSignInOptions googleSignInOptions, u35 u35Var, v35 v35Var) {
        super(91, zf4Var, u35Var, v35Var, context, looper);
        n45 n45Var;
        Set<Scope> set = (Set) zf4Var.c;
        if (googleSignInOptions != null) {
            n45Var = new n45();
            n45Var.a = new HashSet();
            n45Var.h = new HashMap();
            n45Var.a = new HashSet(googleSignInOptions.b);
            n45Var.b = googleSignInOptions.e;
            n45Var.c = googleSignInOptions.f;
            n45Var.d = googleSignInOptions.d;
            n45Var.e = googleSignInOptions.h;
            n45Var.f = googleSignInOptions.c;
            n45Var.g = googleSignInOptions.n;
            n45Var.h = GoogleSignInOptions.c(googleSignInOptions.r);
            n45Var.i = googleSignInOptions.s;
        } else {
            n45Var = new n45();
            n45Var.a = new HashSet();
            n45Var.h = new HashMap();
        }
        n45Var.i = cfd.a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = n45Var.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = n45Var.a;
        if (hashSet2.contains(GoogleSignInOptions.F)) {
            Scope scope2 = GoogleSignInOptions.E;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (n45Var.d && (n45Var.f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.y);
        }
        this.F = new GoogleSignInOptions(3, new ArrayList(hashSet2), n45Var.f, n45Var.d, n45Var.b, n45Var.c, n45Var.e, n45Var.g, n45Var.h, n45Var.i);
    }

    @Override // fh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return queryLocalInterface instanceof tfd ? (tfd) queryLocalInterface : new tfd(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 2);
    }

    @Override // fh0
    public final int i() {
        return 12451000;
    }

    @Override // fh0
    public final String l() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // fh0
    public final Intent m() {
        return rfd.a(this.h, this.F);
    }

    @Override // fh0
    public final String n() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
