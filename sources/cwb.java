// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class cwb extends d6 {
    public final /* synthetic */ nwb a;

    public cwb(nwb nwbVar) {
        this.a = nwbVar;
    }

    @Override // d6
    public final void b(int i) {
        File file;
        String b;
        int i2;
        nwb nwbVar = this.a;
        if (i == -1) {
            if (nwbVar.R0(true)) {
                nwbVar.P0(false);
                return;
            }
            return;
        }
        if (i >= 1 && i <= 3) {
            nwbVar.d1(i, true);
            return;
        }
        if (i == 4) {
            if (nwbVar.x) {
                xtb.t1(false);
            }
            vtb vtbVar = nwbVar.w;
            TLRPC.TL_wallPaper tL_wallPaper = nwbVar.Y0;
            vtbVar.o = tL_wallPaper != null ? tL_wallPaper.slug : "";
            vtbVar.p = nwbVar.n1;
            vtbVar.q = nwbVar.G1;
            if (((int) vtbVar.j) == 0) {
                vtbVar.j = 4294967296L;
            }
            if (((int) vtbVar.k) == 0) {
                vtbVar.k = 4294967296L;
            }
            if (((int) vtbVar.l) == 0) {
                vtbVar.l = 4294967296L;
            }
            if (((int) vtbVar.m) == 0) {
                vtbVar.m = 4294967296L;
            }
            nwbVar.b1();
            es7.e().n(nwbVar, es7.h4);
            xtb.x1(nwbVar.g0, true, false, false, true, false);
            xtb.o();
            es7.e().k(es7.w4, nwbVar.g0, Boolean.valueOf(nwbVar.h0), null, -1);
            nwbVar.finishFragment();
            return;
        }
        if (i == 5) {
            if (nwbVar.getParentActivity() != null) {
                StringBuilder sb = new StringBuilder();
                if (nwbVar.H1) {
                    sb.append("blur");
                }
                if (nwbVar.G1) {
                    if (sb.length() > 0) {
                        sb.append("+");
                    }
                    sb.append("motion");
                }
                Object obj = nwbVar.D1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    StringBuilder sb2 = new StringBuilder("https://");
                    i2 = ((e) nwbVar).currentAccount;
                    sb2.append(zg7.s1(i2).N2);
                    sb2.append("/bg/");
                    sb2.append(((TLRPC.TL_wallPaper) obj).slug);
                    b = sb2.toString();
                    if (sb.length() > 0) {
                        StringBuilder l = z00.l(b, "?mode=");
                        l.append(sb.toString());
                        b = l.toString();
                    }
                } else {
                    if (!(obj instanceof o2d)) {
                        boolean z = d21.a;
                        return;
                    }
                    TLRPC.TL_wallPaper tL_wallPaper2 = nwbVar.Y0;
                    o2d o2dVar = new o2d(tL_wallPaper2 != null ? tL_wallPaper2.slug : "c", nwbVar.b1, nwbVar.d1, nwbVar.e1, nwbVar.f1, nwbVar.j1, nwbVar.n1, nwbVar.G1);
                    o2dVar.g = tL_wallPaper2;
                    b = o2dVar.b();
                }
                nwbVar.showDialog(new awb(this, nwbVar.getParentActivity(), b, b));
                return;
            }
            return;
        }
        if (i != 6) {
            if (i == 7) {
                Object obj2 = nwbVar.D1;
                if (!(obj2 instanceof p2d) || (file = ((p2d) obj2).e) == null) {
                    return;
                }
                ls6 ls6Var = new ls6(0, file.getAbsolutePath(), 0, false, 0, 0);
                ls6Var.b = false;
                ls6Var.c = null;
                ArrayList arrayList = new ArrayList();
                arrayList.add(ls6Var);
                PhotoViewer.r0().T1(nwbVar.getParentActivity(), null, null);
                PhotoViewer.r0().o1(arrayList, 0, 3, false, new bwb(this, ls6Var), null);
                return;
            }
            return;
        }
        if (mka.Q <= 3) {
            mka.Q = 10;
            SharedPreferences.Editor edit = zg7.e1().edit();
            int i3 = mka.Q + 1;
            mka.Q = i3;
            edit.putInt("dayNightWallpaperSwitchHint", i3);
            edit.apply();
        }
        boolean b2 = nwbVar.r1.b();
        fwb fwbVar = nwbVar.r1;
        if (fwbVar != null) {
            if (!fwbVar.p()) {
                nwbVar.l1();
                return;
            }
            nwbVar.r1.E(true);
            l79 l79Var = nwbVar.P1;
            l79Var.h = true;
            if (b2) {
                l79Var.K(0);
            } else {
                l79Var.K(36);
            }
            nwbVar.P1.start();
            if (nwbVar.O1) {
                fwb fwbVar2 = nwbVar.r1;
                if (fwbVar2 == null || !fwbVar2.b()) {
                    nwbVar.T1.a(0.0f);
                } else {
                    nwbVar.T1.setVisibility(0);
                    nwbVar.T1.a(nwbVar.p1);
                }
                ValueAnimator valueAnimator = nwbVar.R1;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    nwbVar.R1.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(nwbVar.q1, nwbVar.r1.b() ? 1.0f : 0.0f);
                nwbVar.R1 = ofFloat;
                ofFloat.addUpdateListener(new dja(this, (byte) 27));
                nwbVar.R1.addListener(new kfb(this, (byte) 3));
                nwbVar.R1.setDuration(250L);
                nwbVar.R1.setInterpolator(j63.f);
                nwbVar.R1.start();
            }
        }
    }
}
