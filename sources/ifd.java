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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ifd extends m35 {
    public final GoogleSignInOptions F;

    public ifd(Context context, Looper looper, yf4 yf4Var, GoogleSignInOptions googleSignInOptions, t35 t35Var, u35 u35Var) {
        super(91, yf4Var, t35Var, u35Var, context, looper);
        m45 m45Var;
        Set<Scope> set = (Set) yf4Var.c;
        if (googleSignInOptions != null) {
            m45Var = new m45();
            m45Var.a = new HashSet();
            m45Var.h = new HashMap();
            m45Var.a = new HashSet(googleSignInOptions.b);
            m45Var.b = googleSignInOptions.e;
            m45Var.c = googleSignInOptions.f;
            m45Var.d = googleSignInOptions.d;
            m45Var.e = googleSignInOptions.h;
            m45Var.f = googleSignInOptions.c;
            m45Var.g = googleSignInOptions.n;
            m45Var.h = GoogleSignInOptions.c(googleSignInOptions.r);
            m45Var.i = googleSignInOptions.s;
        } else {
            m45Var = new m45();
            m45Var.a = new HashSet();
            m45Var.h = new HashMap();
        }
        m45Var.i = bfd.a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = m45Var.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = m45Var.a;
        if (hashSet2.contains(GoogleSignInOptions.F)) {
            Scope scope2 = GoogleSignInOptions.E;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (m45Var.d && (m45Var.f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.y);
        }
        this.F = new GoogleSignInOptions(3, new ArrayList(hashSet2), m45Var.f, m45Var.d, m45Var.b, m45Var.c, m45Var.e, m45Var.g, m45Var.h, m45Var.i);
    }

    @Override // fh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return queryLocalInterface instanceof sfd ? (sfd) queryLocalInterface : new sfd(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 2);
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
        return qfd.a(this.h, this.F);
    }

    @Override // fh0
    public final String n() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
