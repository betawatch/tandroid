// default package

import android.os.Bundle;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class hd8 {
    public static final cv3 a = new cv3("UNDEFINED", (byte) 3);
    public static final cv3 b = new cv3("REUSABLE_CLAIMED", (byte) 3);

    public static mxc a(Bundle bundle) {
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable("android.support.v4.media.session.SESSION_TOKEN2");
            if (bundle2 == null) {
                return null;
            }
            bundle2.setClassLoader(hd8.class.getClassLoader());
            Parcelable parcelable = bundle2.getParcelable("a");
            if (parcelable instanceof ParcelImpl) {
                return ((ParcelImpl) parcelable).a;
            }
            throw new IllegalArgumentException("Invalid parcel");
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public static final void b(v03 v03Var, Object obj) {
        if (!(v03Var instanceof nu3)) {
            v03Var.resumeWith(obj);
            return;
        }
        nu3 nu3Var = (nu3) v03Var;
        l13 l13Var = nu3Var.d;
        w03 w03Var = nu3Var.e;
        Throwable a2 = du9.a(obj);
        Object ot2Var = a2 == null ? obj : new ot2(a2, false);
        if (l13Var.d(w03Var.getContext())) {
            nu3Var.f = ot2Var;
            nu3Var.c = 1;
            l13Var.c(w03Var.getContext(), nu3Var);
            return;
        }
        ua4 a3 = t9c.a();
        if (a3.c >= 4294967296L) {
            nu3Var.f = ot2Var;
            nu3Var.c = 1;
            lt ltVar = a3.e;
            if (ltVar == null) {
                ltVar = new lt();
                a3.e = ltVar;
            }
            ltVar.addLast(nu3Var);
            return;
        }
        a3.i(true);
        try {
            z66 z66Var = (z66) w03Var.getContext().get(bt7.b);
            if (z66Var == null || z66Var.isActive()) {
                Object obj2 = nu3Var.h;
                i13 context = w03Var.getContext();
                Object c = r3e.c(context, obj2);
                wrc c2 = c != r3e.a ? l0f.c(w03Var, context, c) : null;
                try {
                    w03Var.resumeWith(obj);
                } finally {
                    if (c2 == null || c2.S()) {
                        r3e.a(context, c);
                    }
                }
            } else {
                nu3Var.resumeWith(wjf.a(z66Var.getCancellationException()));
            }
            while (a3.l()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }
}
