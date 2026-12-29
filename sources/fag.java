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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fag extends q75 {
    public final GoogleSignInOptions F;

    public fag(Context context, Looper looper, bi4 bi4Var, GoogleSignInOptions googleSignInOptions, x75 x75Var, y75 y75Var) {
        super(91, bi4Var, x75Var, y75Var, context, looper);
        q85 q85Var;
        Set<Scope> set = (Set) bi4Var.c;
        if (googleSignInOptions != null) {
            q85Var = new q85();
            q85Var.a = new HashSet();
            q85Var.h = new HashMap();
            q85Var.a = new HashSet(googleSignInOptions.b);
            q85Var.b = googleSignInOptions.e;
            q85Var.c = googleSignInOptions.f;
            q85Var.d = googleSignInOptions.d;
            q85Var.e = googleSignInOptions.h;
            q85Var.f = googleSignInOptions.c;
            q85Var.g = googleSignInOptions.n;
            q85Var.h = GoogleSignInOptions.d(googleSignInOptions.r);
            q85Var.i = googleSignInOptions.s;
        } else {
            q85Var = new q85();
            q85Var.a = new HashSet();
            q85Var.h = new HashMap();
        }
        q85Var.i = y9g.a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = q85Var.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = q85Var.a;
        if (hashSet2.contains(GoogleSignInOptions.I)) {
            Scope scope2 = GoogleSignInOptions.H;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (q85Var.d && (q85Var.f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.y);
        }
        this.F = new GoogleSignInOptions(3, new ArrayList(hashSet2), q85Var.f, q85Var.d, q85Var.b, q85Var.c, q85Var.e, q85Var.g, q85Var.h, q85Var.i);
    }

    @Override // hi0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return queryLocalInterface instanceof pag ? (pag) queryLocalInterface : new pag(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 2);
    }

    @Override // hi0
    public final int i() {
        return 12451000;
    }

    @Override // hi0
    public final String l() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // hi0
    public final Intent m() {
        return nag.a(this.h, this.F);
    }

    @Override // hi0
    public final String n() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
