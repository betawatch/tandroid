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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ijd extends w55 {
    public final GoogleSignInOptions F;

    public ijd(Context context, Looper looper, eh4 eh4Var, GoogleSignInOptions googleSignInOptions, d65 d65Var, e65 e65Var) {
        super(91, eh4Var, d65Var, e65Var, context, looper);
        w65 w65Var;
        Set<Scope> set = (Set) eh4Var.c;
        if (googleSignInOptions != null) {
            w65Var = new w65();
            w65Var.a = new HashSet();
            w65Var.h = new HashMap();
            w65Var.a = new HashSet(googleSignInOptions.b);
            w65Var.b = googleSignInOptions.e;
            w65Var.c = googleSignInOptions.f;
            w65Var.d = googleSignInOptions.d;
            w65Var.e = googleSignInOptions.h;
            w65Var.f = googleSignInOptions.c;
            w65Var.g = googleSignInOptions.n;
            w65Var.h = GoogleSignInOptions.c(googleSignInOptions.r);
            w65Var.i = googleSignInOptions.s;
        } else {
            w65Var = new w65();
            w65Var.a = new HashSet();
            w65Var.h = new HashMap();
        }
        w65Var.i = bjd.a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = w65Var.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = w65Var.a;
        if (hashSet2.contains(GoogleSignInOptions.F)) {
            Scope scope2 = GoogleSignInOptions.E;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (w65Var.d && (w65Var.f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.y);
        }
        this.F = new GoogleSignInOptions(3, new ArrayList(hashSet2), w65Var.f, w65Var.d, w65Var.b, w65Var.c, w65Var.e, w65Var.g, w65Var.h, w65Var.i);
    }

    @Override // rh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return queryLocalInterface instanceof sjd ? (sjd) queryLocalInterface : new sjd(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 2);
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
        return qjd.a(this.h, this.F);
    }

    @Override // rh0
    public final String n() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
