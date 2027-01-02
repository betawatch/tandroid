// default package

import android.os.Bundle;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class p18 {
    public static final za4 a = new za4("UNDEFINED", (byte) 2);
    public static final za4 b = new za4("REUSABLE_CLAIMED", (byte) 2);

    public static klf a(Bundle bundle) {
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable("android.support.v4.media.session.SESSION_TOKEN2");
            if (bundle2 == null) {
                return null;
            }
            bundle2.setClassLoader(p18.class.getClassLoader());
            Parcelable parcelable = bundle2.getParcelable("a");
            if (parcelable instanceof ParcelImpl) {
                return ((ParcelImpl) parcelable).a;
            }
            throw new IllegalArgumentException("Invalid parcel");
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public static final void b(iw2 iw2Var, Object obj) {
        if (!(iw2Var instanceof pp3)) {
            iw2Var.resumeWith(obj);
            return;
        }
        pp3 pp3Var = (pp3) iw2Var;
        xw2 xw2Var = pp3Var.d;
        jw2 jw2Var = pp3Var.e;
        Throwable a2 = ue9.a(obj);
        Object jp2Var = a2 == null ? obj : new jp2(a2, false);
        if (xw2Var.e(jw2Var.getContext())) {
            pp3Var.f = jp2Var;
            pp3Var.c = 1;
            xw2Var.d(jw2Var.getContext(), pp3Var);
            return;
        }
        n44 a3 = cye.a();
        if (a3.c >= 4294967296L) {
            pp3Var.f = jp2Var;
            pp3Var.c = 1;
            wt wtVar = a3.e;
            if (wtVar == null) {
                wtVar = new wt();
                a3.e = wtVar;
            }
            wtVar.addLast(pp3Var);
            return;
        }
        a3.j(true);
        try {
            vw5 vw5Var = (vw5) jw2Var.getContext().get(qh7.c);
            if (vw5Var == null || vw5Var.isActive()) {
                Object obj2 = pp3Var.h;
                uw2 context = jw2Var.getContext();
                Object c = arg.c(context, obj2);
                vff c2 = c != arg.a ? oqh.c(jw2Var, context, c) : null;
                try {
                    jw2Var.resumeWith(obj);
                } finally {
                    if (c2 == null || c2.S()) {
                        arg.a(context, c);
                    }
                }
            } else {
                pp3Var.resumeWith(d8i.a(vw5Var.getCancellationException()));
            }
            while (a3.m()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }
}
