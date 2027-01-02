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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class phg extends a35 {
    public final GoogleSignInOptions F;

    public phg(Context context, Looper looper, ee4 ee4Var, GoogleSignInOptions googleSignInOptions, g35 g35Var, h35 h35Var) {
        super(91, ee4Var, g35Var, h35Var, context, looper);
        z35 z35Var;
        Set<Scope> set = (Set) ee4Var.c;
        if (googleSignInOptions != null) {
            z35Var = new z35();
            z35Var.a = new HashSet();
            z35Var.h = new HashMap();
            z35Var.a = new HashSet(googleSignInOptions.b);
            z35Var.b = googleSignInOptions.e;
            z35Var.c = googleSignInOptions.f;
            z35Var.d = googleSignInOptions.d;
            z35Var.e = googleSignInOptions.h;
            z35Var.f = googleSignInOptions.c;
            z35Var.g = googleSignInOptions.n;
            z35Var.h = GoogleSignInOptions.d(googleSignInOptions.r);
            z35Var.i = googleSignInOptions.s;
        } else {
            z35Var = new z35();
            z35Var.a = new HashSet();
            z35Var.h = new HashMap();
        }
        z35Var.i = ihg.a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = z35Var.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = z35Var.a;
        if (hashSet2.contains(GoogleSignInOptions.I)) {
            Scope scope2 = GoogleSignInOptions.H;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (z35Var.d && (z35Var.f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.y);
        }
        this.F = new GoogleSignInOptions(3, new ArrayList(hashSet2), z35Var.f, z35Var.d, z35Var.b, z35Var.c, z35Var.e, z35Var.g, z35Var.h, z35Var.i);
    }

    @Override // ai0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return queryLocalInterface instanceof zhg ? (zhg) queryLocalInterface : new zhg(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 2);
    }

    @Override // ai0
    public final int i() {
        return 12451000;
    }

    @Override // ai0
    public final String l() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // ai0
    public final Intent m() {
        return xhg.a(this.h, this.F);
    }

    @Override // ai0
    public final String n() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
