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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class l6g extends p75 {
    public final GoogleSignInOptions F;

    public l6g(Context context, Looper looper, ai4 ai4Var, GoogleSignInOptions googleSignInOptions, w75 w75Var, x75 x75Var) {
        super(91, ai4Var, w75Var, x75Var, context, looper);
        p85 p85Var;
        Set<Scope> set = (Set) ai4Var.c;
        if (googleSignInOptions != null) {
            p85Var = new p85();
            p85Var.a = new HashSet();
            p85Var.h = new HashMap();
            p85Var.a = new HashSet(googleSignInOptions.b);
            p85Var.b = googleSignInOptions.e;
            p85Var.c = googleSignInOptions.f;
            p85Var.d = googleSignInOptions.d;
            p85Var.e = googleSignInOptions.h;
            p85Var.f = googleSignInOptions.c;
            p85Var.g = googleSignInOptions.n;
            p85Var.h = GoogleSignInOptions.d(googleSignInOptions.r);
            p85Var.i = googleSignInOptions.s;
        } else {
            p85Var = new p85();
            p85Var.a = new HashSet();
            p85Var.h = new HashMap();
        }
        p85Var.i = e6g.a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = p85Var.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = p85Var.a;
        if (hashSet2.contains(GoogleSignInOptions.I)) {
            Scope scope2 = GoogleSignInOptions.H;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (p85Var.d && (p85Var.f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.y);
        }
        this.F = new GoogleSignInOptions(3, new ArrayList(hashSet2), p85Var.f, p85Var.d, p85Var.b, p85Var.c, p85Var.e, p85Var.g, p85Var.h, p85Var.i);
    }

    @Override // hi0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return queryLocalInterface instanceof v6g ? (v6g) queryLocalInterface : new v6g(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 2);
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
        return t6g.a(this.h, this.F);
    }

    @Override // hi0
    public final String n() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
