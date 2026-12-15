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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class tjd extends z55 {
    public final GoogleSignInOptions F;

    public tjd(Context context, Looper looper, hh4 hh4Var, GoogleSignInOptions googleSignInOptions, g65 g65Var, h65 h65Var) {
        super(91, hh4Var, g65Var, h65Var, context, looper);
        z65 z65Var;
        Set<Scope> set = (Set) hh4Var.c;
        if (googleSignInOptions != null) {
            z65Var = new z65();
            z65Var.a = new HashSet();
            z65Var.h = new HashMap();
            z65Var.a = new HashSet(googleSignInOptions.b);
            z65Var.b = googleSignInOptions.e;
            z65Var.c = googleSignInOptions.f;
            z65Var.d = googleSignInOptions.d;
            z65Var.e = googleSignInOptions.h;
            z65Var.f = googleSignInOptions.c;
            z65Var.g = googleSignInOptions.n;
            z65Var.h = GoogleSignInOptions.c(googleSignInOptions.r);
            z65Var.i = googleSignInOptions.s;
        } else {
            z65Var = new z65();
            z65Var.a = new HashSet();
            z65Var.h = new HashMap();
        }
        z65Var.i = mjd.a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = z65Var.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = z65Var.a;
        if (hashSet2.contains(GoogleSignInOptions.F)) {
            Scope scope2 = GoogleSignInOptions.E;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (z65Var.d && (z65Var.f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.y);
        }
        this.F = new GoogleSignInOptions(3, new ArrayList(hashSet2), z65Var.f, z65Var.d, z65Var.b, z65Var.c, z65Var.e, z65Var.g, z65Var.h, z65Var.i);
    }

    @Override // rh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return queryLocalInterface instanceof dkd ? (dkd) queryLocalInterface : new dkd(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 2);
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
        return bkd.a(this.h, this.F);
    }

    @Override // rh0
    public final String n() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
