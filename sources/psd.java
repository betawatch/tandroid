// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class psd extends d6 {
    public final /* synthetic */ atd a;

    public psd(atd atdVar) {
        this.a = atdVar;
    }

    @Override // d6
    public final void b(int i) {
        File file;
        String b;
        int i2;
        atd atdVar = this.a;
        if (i == -1) {
            if (atdVar.Z0(true)) {
                atdVar.X0(false);
                return;
            }
            return;
        }
        if (i >= 1 && i <= 3) {
            atdVar.l1(i, true);
            return;
        }
        if (i == 4) {
            if (atdVar.x) {
                fqd.u1(false);
            }
            dqd dqdVar = atdVar.w;
            TLRPC.TL_wallPaper tL_wallPaper = atdVar.b1;
            dqdVar.o = tL_wallPaper != null ? tL_wallPaper.slug : "";
            dqdVar.p = atdVar.q1;
            dqdVar.q = atdVar.J1;
            if (((int) dqdVar.j) == 0) {
                dqdVar.j = 4294967296L;
            }
            if (((int) dqdVar.k) == 0) {
                dqdVar.k = 4294967296L;
            }
            if (((int) dqdVar.l) == 0) {
                dqdVar.l = 4294967296L;
            }
            if (((int) dqdVar.m) == 0) {
                dqdVar.m = 4294967296L;
            }
            atdVar.j1();
            q28.e().n(atdVar, q28.n4);
            fqd.y1(atdVar.j0, true, false, false, true, false);
            fqd.o();
            q28.e().k(q28.C4, atdVar.j0, Boolean.valueOf(atdVar.k0), null, -1);
            atdVar.finishFragment();
            return;
        }
        if (i == 5) {
            if (atdVar.getParentActivity() != null) {
                StringBuilder sb = new StringBuilder();
                if (atdVar.K1) {
                    sb.append("blur");
                }
                if (atdVar.J1) {
                    if (sb.length() > 0) {
                        sb.append("+");
                    }
                    sb.append("motion");
                }
                Object obj = atdVar.G1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    StringBuilder sb2 = new StringBuilder("https://");
                    i2 = ((e) atdVar).currentAccount;
                    sb2.append(wp7.w1(i2).S2);
                    sb2.append("/bg/");
                    sb2.append(((TLRPC.TL_wallPaper) obj).slug);
                    b = sb2.toString();
                    if (sb.length() > 0) {
                        StringBuilder l = w50.l(b, "?mode=");
                        l.append(sb.toString());
                        b = l.toString();
                    }
                } else {
                    if (!(obj instanceof r1f)) {
                        boolean z = z31.a;
                        return;
                    }
                    TLRPC.TL_wallPaper tL_wallPaper2 = atdVar.b1;
                    r1f r1fVar = new r1f(tL_wallPaper2 != null ? tL_wallPaper2.slug : "c", atdVar.e1, atdVar.g1, atdVar.h1, atdVar.i1, atdVar.m1, atdVar.q1, atdVar.J1);
                    r1fVar.g = tL_wallPaper2;
                    b = r1fVar.b();
                }
                atdVar.showDialog(new nsd(this, atdVar.getParentActivity(), b, b));
                return;
            }
            return;
        }
        if (i != 6) {
            if (i == 7) {
                Object obj2 = atdVar.G1;
                if (!(obj2 instanceof s1f) || (file = ((s1f) obj2).e) == null) {
                    return;
                }
                f17 f17Var = new f17(0, file.getAbsolutePath(), 0, false, 0, 0);
                f17Var.b = false;
                f17Var.c = null;
                ArrayList arrayList = new ArrayList();
                arrayList.add(f17Var);
                PhotoViewer.s0().U1(atdVar.getParentActivity(), null, null);
                PhotoViewer.s0().p1(arrayList, 0, 3, false, new osd(this, f17Var), null);
                return;
            }
            return;
        }
        if (pwa.Q <= 3) {
            pwa.Q = 10;
            SharedPreferences.Editor edit = wp7.g1().edit();
            int i3 = pwa.Q + 1;
            pwa.Q = i3;
            edit.putInt("dayNightWallpaperSwitchHint", i3);
            edit.apply();
        }
        boolean a = atdVar.u1.a();
        ssd ssdVar = atdVar.u1;
        if (ssdVar != null) {
            if (!ssdVar.c0()) {
                atdVar.t1();
                return;
            }
            atdVar.u1.M0(true);
            qi9 qi9Var = atdVar.S1;
            qi9Var.h = true;
            if (a) {
                qi9Var.L(0);
            } else {
                qi9Var.L(36);
            }
            atdVar.S1.start();
            if (atdVar.R1) {
                ssd ssdVar2 = atdVar.u1;
                if (ssdVar2 == null || !ssdVar2.a()) {
                    atdVar.W1.a(0.0f);
                } else {
                    atdVar.W1.setVisibility(0);
                    atdVar.W1.a(atdVar.s1);
                }
                ValueAnimator valueAnimator = atdVar.U1;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    atdVar.U1.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(atdVar.t1, atdVar.u1.a() ? 1.0f : 0.0f);
                atdVar.U1 = ofFloat;
                ofFloat.addUpdateListener(new zqb(this, (byte) 8));
                atdVar.U1.addListener(new xbb(this, (byte) 14));
                atdVar.U1.setDuration(250L);
                atdVar.U1.setInterpolator(c93.f);
                atdVar.U1.start();
            }
        }
    }
}
