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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jud extends oa5 {
    public final GoogleSignInOptions F;

    public jud(Context context, Looper looper, wk4 wk4Var, GoogleSignInOptions googleSignInOptions, wa5 wa5Var, xa5 xa5Var) {
        super(91, wk4Var, wa5Var, xa5Var, context, looper);
        pb5 pb5Var;
        Set<Scope> set = (Set) wk4Var.c;
        if (googleSignInOptions != null) {
            pb5Var = new pb5();
            pb5Var.a = new HashSet();
            pb5Var.h = new HashMap();
            pb5Var.a = new HashSet(googleSignInOptions.b);
            pb5Var.b = googleSignInOptions.e;
            pb5Var.c = googleSignInOptions.f;
            pb5Var.d = googleSignInOptions.d;
            pb5Var.e = googleSignInOptions.h;
            pb5Var.f = googleSignInOptions.c;
            pb5Var.g = googleSignInOptions.n;
            pb5Var.h = GoogleSignInOptions.c(googleSignInOptions.r);
            pb5Var.i = googleSignInOptions.s;
        } else {
            pb5Var = new pb5();
            pb5Var.a = new HashSet();
            pb5Var.h = new HashMap();
        }
        pb5Var.i = cud.a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = pb5Var.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = pb5Var.a;
        if (hashSet2.contains(GoogleSignInOptions.I)) {
            Scope scope2 = GoogleSignInOptions.H;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (pb5Var.d && (pb5Var.f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.y);
        }
        this.F = new GoogleSignInOptions(3, new ArrayList(hashSet2), pb5Var.f, pb5Var.d, pb5Var.b, pb5Var.c, pb5Var.e, pb5Var.g, pb5Var.h, pb5Var.i);
    }

    @Override // di0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return queryLocalInterface instanceof tud ? (tud) queryLocalInterface : new tud(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 2);
    }

    @Override // di0
    public final int i() {
        return 12451000;
    }

    @Override // di0
    public final String l() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // di0
    public final Intent m() {
        return rud.a(this.h, this.F);
    }

    @Override // di0
    public final String n() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
