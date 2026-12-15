// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class l0c extends d6 {
    public final /* synthetic */ w0c a;

    public l0c(w0c w0cVar) {
        this.a = w0cVar;
    }

    @Override // d6
    public final void b(int i) {
        File file;
        String b;
        int i2;
        w0c w0cVar = this.a;
        if (i == -1) {
            if (w0cVar.S0(true)) {
                w0cVar.Q0(false);
                return;
            }
            return;
        }
        if (i >= 1 && i <= 3) {
            w0cVar.e1(i, true);
            return;
        }
        if (i == 4) {
            if (w0cVar.x) {
                cyb.t1(false);
            }
            ayb aybVar = w0cVar.w;
            TLRPC.TL_wallPaper tL_wallPaper = w0cVar.Y0;
            aybVar.o = tL_wallPaper != null ? tL_wallPaper.slug : "";
            aybVar.p = w0cVar.n1;
            aybVar.q = w0cVar.G1;
            if (((int) aybVar.j) == 0) {
                aybVar.j = 4294967296L;
            }
            if (((int) aybVar.k) == 0) {
                aybVar.k = 4294967296L;
            }
            if (((int) aybVar.l) == 0) {
                aybVar.l = 4294967296L;
            }
            if (((int) aybVar.m) == 0) {
                aybVar.m = 4294967296L;
            }
            w0cVar.c1();
            rv7.e().n(w0cVar, rv7.j4);
            cyb.x1(w0cVar.g0, true, false, false, true, false);
            cyb.o();
            rv7.e().k(rv7.y4, w0cVar.g0, Boolean.valueOf(w0cVar.h0), null, -1);
            w0cVar.finishFragment();
            return;
        }
        if (i == 5) {
            if (w0cVar.getParentActivity() != null) {
                StringBuilder sb = new StringBuilder();
                if (w0cVar.H1) {
                    sb.append("blur");
                }
                if (w0cVar.G1) {
                    if (sb.length() > 0) {
                        sb.append("+");
                    }
                    sb.append("motion");
                }
                Object obj = w0cVar.D1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    StringBuilder sb2 = new StringBuilder("https://");
                    i2 = ((e) w0cVar).currentAccount;
                    sb2.append(lj7.s1(i2).P2);
                    sb2.append("/bg/");
                    sb2.append(((TLRPC.TL_wallPaper) obj).slug);
                    b = sb2.toString();
                    if (sb.length() > 0) {
                        StringBuilder m = o40.m(b, "?mode=");
                        m.append(sb.toString());
                        b = m.toString();
                    }
                } else {
                    if (!(obj instanceof z6d)) {
                        boolean z = o21.a;
                        return;
                    }
                    TLRPC.TL_wallPaper tL_wallPaper2 = w0cVar.Y0;
                    z6d z6dVar = new z6d(tL_wallPaper2 != null ? tL_wallPaper2.slug : "c", w0cVar.b1, w0cVar.d1, w0cVar.e1, w0cVar.f1, w0cVar.j1, w0cVar.n1, w0cVar.G1);
                    z6dVar.g = tL_wallPaper2;
                    b = z6dVar.b();
                }
                w0cVar.showDialog(new j0c(this, w0cVar.getParentActivity(), b, b));
                return;
            }
            return;
        }
        if (i != 6) {
            if (i == 7) {
                Object obj2 = w0cVar.D1;
                if (!(obj2 instanceof a7d) || (file = ((a7d) obj2).e) == null) {
                    return;
                }
                tu6 tu6Var = new tu6(0, file.getAbsolutePath(), 0, false, 0, 0);
                tu6Var.b = false;
                tu6Var.c = null;
                ArrayList arrayList = new ArrayList();
                arrayList.add(tu6Var);
                PhotoViewer.r0().T1(w0cVar.getParentActivity(), null, null);
                PhotoViewer.r0().o1(arrayList, 0, 3, false, new k0c(this, tu6Var), null);
                return;
            }
            return;
        }
        if (goa.R <= 3) {
            goa.R = 10;
            SharedPreferences.Editor edit = lj7.e1().edit();
            int i3 = goa.R + 1;
            goa.R = i3;
            edit.putInt("dayNightWallpaperSwitchHint", i3);
            edit.apply();
        }
        boolean a = w0cVar.r1.a();
        o0c o0cVar = w0cVar.r1;
        if (o0cVar != null) {
            if (!o0cVar.p()) {
                w0cVar.m1();
                return;
            }
            w0cVar.r1.N(true);
            db9 db9Var = w0cVar.P1;
            db9Var.h = true;
            if (a) {
                db9Var.L(0);
            } else {
                db9Var.L(36);
            }
            w0cVar.P1.start();
            if (w0cVar.O1) {
                o0c o0cVar2 = w0cVar.r1;
                if (o0cVar2 == null || !o0cVar2.a()) {
                    w0cVar.T1.a(0.0f);
                } else {
                    w0cVar.T1.setVisibility(0);
                    w0cVar.T1.a(w0cVar.p1);
                }
                ValueAnimator valueAnimator = w0cVar.R1;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    w0cVar.R1.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(w0cVar.q1, w0cVar.r1.a() ? 1.0f : 0.0f);
                w0cVar.R1 = ofFloat;
                ofFloat.addUpdateListener(new tjb(this, (byte) 5));
                w0cVar.R1.addListener(new hcb(this, (byte) 11));
                w0cVar.R1.setDuration(250L);
                w0cVar.R1.setInterpolator(f73.f);
                w0cVar.R1.start();
            }
        }
    }
}
