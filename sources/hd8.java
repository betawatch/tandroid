// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.Utilities;
import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hd8 implements iof {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ hd8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0059, code lost:
    
        if (r0.B() != null) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        j5b j5bVar;
        Drawable[] drawableArr = PhotoViewer.m9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.s7 == null) {
            return;
        }
        cof cofVar = photoViewer.o7;
        boolean z = true;
        boolean z2 = (cofVar == null || (j5bVar = cofVar.b) == null || j5bVar.f == null) ? false : true;
        boolean z3 = z2 && cofVar.d;
        photoViewer.s0.R(jq7.J1, z2);
        photoViewer.t7.a(z3, true);
        photoViewer.s7.setSubtext(md6.M0(z3 ? 2131742936 : 2131742937, null));
        if (z3) {
            cof cofVar2 = photoViewer.o7;
            if (cofVar2.d) {
                if (LocalTranslate.h()) {
                    j5b j5bVar2 = cofVar2.b;
                    if (j5bVar2 != null) {
                    }
                }
            }
        }
        z = false;
        photoViewer.s0.R(jq7.M1, z);
        if (z) {
            cof cofVar3 = photoViewer.o7;
            cofVar3.getClass();
            String d = cof.d();
            j5b j5bVar3 = cofVar3.b;
            String B = j5bVar3 == null ? null : j5bVar3.B();
            if (d == null || d.equals(B)) {
                d = null;
            }
            photoViewer.u7.setSubtext(d != null ? qaf.B0(qaf.H0(d, null, null)) : md6.M0(2131742937, null));
        }
        photoViewer.J2();
    }

    @Override // iof
    public final void e(float f) {
        af8 af8Var;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.J2 != null || ((af8Var = photoViewer.j0) != null && af8Var.y)) {
            if (!photoViewer.P8 && photoViewer.f8.getVisibility() == 0) {
                f = ((photoViewer.g8.getRightProgress() - photoViewer.g8.getLeftProgress()) * f) + photoViewer.g8.getLeftProgress();
            }
            if (photoViewer.A0() == -9223372036854775807L) {
                photoViewer.d3 = f;
            } else {
                photoViewer.D1((int) (f * r0));
            }
            photoViewer.m2(false);
            photoViewer.x3 = false;
        }
    }

    @Override // iof
    public final void h(float f) {
        me8 me8Var;
        me8 me8Var2;
        PhotoViewer photoViewer = this.a;
        af8 af8Var = photoViewer.j0;
        if (af8Var != null && af8Var.y && (me8Var2 = photoViewer.v3) != null) {
            int i = photoViewer.t3.h - jof.S;
            me8Var2.R = af8Var;
            if (me8Var2.d0 != 0) {
                me8Var2.d0 = 0L;
                me8Var2.j0 = null;
                me8Var2.i0 = null;
                me8Var2.h0 = null;
                me8Var2.b(-1);
            }
            if (i != 0) {
                me8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (me8Var2.n != i2) {
                    me8Var2.n = i2;
                }
            }
            me8Var2.H = pm.h0((int) (((long) (af8Var.getVideoDuration() * f)) / 1000), false, false);
            me8Var2.I = (int) Math.ceil(me8Var2.J.measureText(r0));
            me8Var2.invalidate();
            if (me8Var2.f != null) {
                Utilities.e.a(me8Var2.f);
            }
            double videoDuration = (f * af8Var.getVideoDuration()) / 1000.0d;
            me8Var2.S = videoDuration;
            String b = af8Var.b((int) videoDuration);
            if (b != null) {
                me8Var2.U.c0(b, null, null, null, 0L);
            }
        } else if (photoViewer.J2 != null && (me8Var = photoViewer.v3) != null) {
            me8Var.e(photoViewer.V4, f, photoViewer.t3.h - jof.S);
        }
        this.a.m2(true);
        this.a.T2();
    }
}
