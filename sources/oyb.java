// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class oyb extends d6 {
    public final /* synthetic */ zyb a;

    public oyb(zyb zybVar) {
        this.a = zybVar;
    }

    @Override // d6
    public final void b(int i) {
        File file;
        String b;
        int i2;
        zyb zybVar = this.a;
        if (i == -1) {
            if (zybVar.S0(true)) {
                zybVar.Q0(false);
                return;
            }
            return;
        }
        if (i >= 1 && i <= 3) {
            zybVar.e1(i, true);
            return;
        }
        if (i == 4) {
            if (zybVar.x) {
                jwb.v1(false);
            }
            hwb hwbVar = zybVar.w;
            TLRPC.TL_wallPaper tL_wallPaper = zybVar.Y0;
            hwbVar.o = tL_wallPaper != null ? tL_wallPaper.slug : "";
            hwbVar.p = zybVar.n1;
            hwbVar.q = zybVar.G1;
            if (((int) hwbVar.j) == 0) {
                hwbVar.j = 4294967296L;
            }
            if (((int) hwbVar.k) == 0) {
                hwbVar.k = 4294967296L;
            }
            if (((int) hwbVar.l) == 0) {
                hwbVar.l = 4294967296L;
            }
            if (((int) hwbVar.m) == 0) {
                hwbVar.m = 4294967296L;
            }
            zybVar.c1();
            ru7.e().n(zybVar, ru7.j4);
            jwb.z1(zybVar.g0, true, false, false, true, false);
            jwb.o();
            ru7.e().k(ru7.y4, zybVar.g0, Boolean.valueOf(zybVar.h0), null, -1);
            zybVar.finishFragment();
            return;
        }
        if (i == 5) {
            if (zybVar.getParentActivity() != null) {
                StringBuilder sb = new StringBuilder();
                if (zybVar.H1) {
                    sb.append("blur");
                }
                if (zybVar.G1) {
                    if (sb.length() > 0) {
                        sb.append("+");
                    }
                    sb.append("motion");
                }
                Object obj = zybVar.D1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    StringBuilder sb2 = new StringBuilder("https://");
                    i2 = ((e) zybVar).currentAccount;
                    sb2.append(li7.s1(i2).P2);
                    sb2.append("/bg/");
                    sb2.append(((TLRPC.TL_wallPaper) obj).slug);
                    b = sb2.toString();
                    if (sb.length() > 0) {
                        StringBuilder l = j10.l(b, "?mode=");
                        l.append(sb.toString());
                        b = l.toString();
                    }
                } else {
                    if (!(obj instanceof w4d)) {
                        boolean z = o21.a;
                        return;
                    }
                    TLRPC.TL_wallPaper tL_wallPaper2 = zybVar.Y0;
                    w4d w4dVar = new w4d(tL_wallPaper2 != null ? tL_wallPaper2.slug : "c", zybVar.b1, zybVar.d1, zybVar.e1, zybVar.f1, zybVar.j1, zybVar.n1, zybVar.G1);
                    w4dVar.g = tL_wallPaper2;
                    b = w4dVar.b();
                }
                zybVar.showDialog(new myb(this, zybVar.getParentActivity(), b, b));
                return;
            }
            return;
        }
        if (i != 6) {
            if (i == 7) {
                Object obj2 = zybVar.D1;
                if (!(obj2 instanceof x4d) || (file = ((x4d) obj2).e) == null) {
                    return;
                }
                vt6 vt6Var = new vt6(0, file.getAbsolutePath(), 0, false, 0, 0);
                vt6Var.b = false;
                vt6Var.c = null;
                ArrayList arrayList = new ArrayList();
                arrayList.add(vt6Var);
                PhotoViewer.r0().T1(zybVar.getParentActivity(), null, null);
                PhotoViewer.r0().o1(arrayList, 0, 3, false, new nyb(this, vt6Var), null);
                return;
            }
            return;
        }
        if (uma.R <= 3) {
            uma.R = 10;
            SharedPreferences.Editor edit = li7.e1().edit();
            int i3 = uma.R + 1;
            uma.R = i3;
            edit.putInt("dayNightWallpaperSwitchHint", i3);
            edit.apply();
        }
        boolean b2 = zybVar.r1.b();
        ryb rybVar = zybVar.r1;
        if (rybVar != null) {
            if (!rybVar.t()) {
                zybVar.m1();
                return;
            }
            zybVar.r1.y(true);
            z99 z99Var = zybVar.P1;
            z99Var.h = true;
            if (b2) {
                z99Var.L(0);
            } else {
                z99Var.L(36);
            }
            zybVar.P1.start();
            if (zybVar.O1) {
                ryb rybVar2 = zybVar.r1;
                if (rybVar2 == null || !rybVar2.b()) {
                    zybVar.T1.a(0.0f);
                } else {
                    zybVar.T1.setVisibility(0);
                    zybVar.T1.a(zybVar.p1);
                }
                ValueAnimator valueAnimator = zybVar.R1;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    zybVar.R1.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(zybVar.q1, zybVar.r1.b() ? 1.0f : 0.0f);
                zybVar.R1 = ofFloat;
                ofFloat.addUpdateListener(new pmb(this, (byte) 3));
                zybVar.R1.addListener(new ocb(this, (byte) 9));
                zybVar.R1.setDuration(250L);
                zybVar.R1.setInterpolator(r63.f);
                zybVar.R1.start();
            }
        }
    }
}
