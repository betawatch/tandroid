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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class dnd extends k65 {
    public final GoogleSignInOptions F;

    public dnd(Context context, Looper looper, eh4 eh4Var, GoogleSignInOptions googleSignInOptions, q65 q65Var, r65 r65Var) {
        super(91, eh4Var, q65Var, r65Var, context, looper);
        j75 j75Var;
        Set<Scope> set = (Set) eh4Var.c;
        if (googleSignInOptions != null) {
            j75Var = new j75();
            j75Var.a = new HashSet();
            j75Var.h = new HashMap();
            j75Var.a = new HashSet(googleSignInOptions.b);
            j75Var.b = googleSignInOptions.e;
            j75Var.c = googleSignInOptions.f;
            j75Var.d = googleSignInOptions.d;
            j75Var.e = googleSignInOptions.h;
            j75Var.f = googleSignInOptions.c;
            j75Var.g = googleSignInOptions.n;
            j75Var.h = GoogleSignInOptions.d(googleSignInOptions.r);
            j75Var.i = googleSignInOptions.s;
        } else {
            j75Var = new j75();
            j75Var.a = new HashSet();
            j75Var.h = new HashMap();
        }
        j75Var.i = wmd.a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = j75Var.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = j75Var.a;
        if (hashSet2.contains(GoogleSignInOptions.F)) {
            Scope scope2 = GoogleSignInOptions.E;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (j75Var.d && (j75Var.f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.y);
        }
        this.F = new GoogleSignInOptions(3, new ArrayList(hashSet2), j75Var.f, j75Var.d, j75Var.b, j75Var.c, j75Var.e, j75Var.g, j75Var.h, j75Var.i);
    }

    @Override // rh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return queryLocalInterface instanceof nnd ? (nnd) queryLocalInterface : new nnd(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 2);
    }

    @Override // rh0
    public final int i() {
        return 12451000;
    }

    @Override // rh0
    public final String l() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // rh0
    public final Intent m() {
        return lnd.a(this.h, this.F);
    }

    @Override // rh0
    public final String n() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
