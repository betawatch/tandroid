// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.Utilities;
import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ag8 implements jof {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ ag8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0059, code lost:
    
        if (r0.C() != null) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        qab qabVar;
        Drawable[] drawableArr = PhotoViewer.m9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.s7 == null) {
            return;
        }
        dof dofVar = photoViewer.o7;
        boolean z = true;
        boolean z2 = (dofVar == null || (qabVar = dofVar.b) == null || qabVar.f == null) ? false : true;
        boolean z3 = z2 && dofVar.d;
        photoViewer.s0.R(ws7.J1, z2);
        photoViewer.t7.a(z3, true);
        photoViewer.s7.setSubtext(rf6.M0(z3 ? 2131742998 : 2131742999, null));
        if (z3) {
            dof dofVar2 = photoViewer.o7;
            if (dofVar2.d) {
                if (LocalTranslate.h()) {
                    qab qabVar2 = dofVar2.b;
                    if (qabVar2 != null) {
                    }
                }
            }
        }
        z = false;
        photoViewer.s0.R(ws7.M1, z);
        if (z) {
            dof dofVar3 = photoViewer.o7;
            dofVar3.getClass();
            String d = dof.d();
            qab qabVar3 = dofVar3.b;
            String C = qabVar3 == null ? null : qabVar3.C();
            if (d == null || d.equals(C)) {
                d = null;
            }
            photoViewer.u7.setSubtext(d != null ? paf.A0(paf.H0(d, null, null)) : rf6.M0(2131742999, null));
        }
        photoViewer.J2();
    }

    @Override // jof
    public final void g(float f) {
        uh8 uh8Var;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.J2 != null || ((uh8Var = photoViewer.j0) != null && uh8Var.y)) {
            if (!photoViewer.P8 && photoViewer.f8.getVisibility() == 0) {
                f = ((photoViewer.g8.getRightProgress() - photoViewer.g8.getLeftProgress()) * f) + photoViewer.g8.getLeftProgress();
            }
            if (photoViewer.y0() == -9223372036854775807L) {
                photoViewer.d3 = f;
            } else {
                photoViewer.D1((int) (f * r0));
            }
            photoViewer.m2(false);
            photoViewer.x3 = false;
        }
    }

    @Override // jof
    public final void h(float f) {
        gh8 gh8Var;
        gh8 gh8Var2;
        PhotoViewer photoViewer = this.a;
        uh8 uh8Var = photoViewer.j0;
        if (uh8Var != null && uh8Var.y && (gh8Var2 = photoViewer.v3) != null) {
            int i = photoViewer.t3.h - kof.S;
            gh8Var2.R = uh8Var;
            if (gh8Var2.d0 != 0) {
                gh8Var2.d0 = 0L;
                gh8Var2.j0 = null;
                gh8Var2.i0 = null;
                gh8Var2.h0 = null;
                gh8Var2.b(-1);
            }
            if (i != 0) {
                gh8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (gh8Var2.n != i2) {
                    gh8Var2.n = i2;
                }
            }
            gh8Var2.H = pm.h0((int) (((long) (uh8Var.getVideoDuration() * f)) / 1000), false, false);
            gh8Var2.I = (int) Math.ceil(gh8Var2.J.measureText(r0));
            gh8Var2.invalidate();
            if (gh8Var2.f != null) {
                Utilities.e.a(gh8Var2.f);
            }
            double videoDuration = (f * uh8Var.getVideoDuration()) / 1000.0d;
            gh8Var2.S = videoDuration;
            String b = uh8Var.b((int) videoDuration);
            if (b != null) {
                gh8Var2.U.c0(b, null, null, null, 0L);
            }
        } else if (photoViewer.J2 != null && (gh8Var = photoViewer.v3) != null) {
            gh8Var.e(photoViewer.V4, f, photoViewer.t3.h - kof.S);
        }
        this.a.m2(true);
        this.a.T2();
    }
}
