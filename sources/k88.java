// default package

import android.os.Bundle;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class k88 {
    public static final kf3 a = new kf3("UNDEFINED", (byte) 2);
    public static final kf3 b = new kf3("REUSABLE_CLAIMED", (byte) 2);

    public static qrc a(Bundle bundle) {
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable("android.support.v4.media.session.SESSION_TOKEN2");
            if (bundle2 == null) {
                return null;
            }
            bundle2.setClassLoader(k88.class.getClassLoader());
            Parcelable parcelable = bundle2.getParcelable("a");
            if (parcelable instanceof ParcelImpl) {
                return ((ParcelImpl) parcelable).a;
            }
            throw new IllegalArgumentException("Invalid parcel");
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public static final void b(nz2 nz2Var, Object obj) {
        if (!(nz2Var instanceof bs3)) {
            nz2Var.resumeWith(obj);
            return;
        }
        bs3 bs3Var = (bs3) nz2Var;
        d03 d03Var = bs3Var.d;
        oz2 oz2Var = bs3Var.e;
        Throwable a2 = bp9.a(obj);
        Object hs2Var = a2 == null ? obj : new hs2(a2, false);
        if (d03Var.e(oz2Var.getContext())) {
            bs3Var.f = hs2Var;
            bs3Var.c = 1;
            d03Var.d(oz2Var.getContext(), bs3Var);
            return;
        }
        v74 a3 = y3c.a();
        if (a3.c >= 4294967296L) {
            bs3Var.f = hs2Var;
            bs3Var.c = 1;
            kt ktVar = a3.e;
            if (ktVar == null) {
                ktVar = new kt();
                a3.e = ktVar;
            }
            ktVar.addLast(bs3Var);
            return;
        }
        a3.h(true);
        try {
            f26 f26Var = (f26) oz2Var.getContext().get(nm5.c);
            if (f26Var == null || f26Var.isActive()) {
                Object obj2 = bs3Var.h;
                a03 context = oz2Var.getContext();
                Object c = qwd.c(context, obj2);
                vlc c2 = c != qwd.a ? ese.c(oz2Var, context, c) : null;
                try {
                    oz2Var.resumeWith(obj);
                } finally {
                    if (c2 == null || c2.S()) {
                        qwd.a(context, c);
                    }
                }
            } else {
                bs3Var.resumeWith(icf.a(f26Var.getCancellationException()));
            }
            while (a3.j()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }
}
