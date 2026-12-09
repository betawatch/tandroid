// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class syb extends d6 {
    public final /* synthetic */ dzb a;

    public syb(dzb dzbVar) {
        this.a = dzbVar;
    }

    @Override // d6
    public final void b(int i) {
        File file;
        String b;
        int i2;
        dzb dzbVar = this.a;
        if (i == -1) {
            if (dzbVar.R0(true)) {
                dzbVar.P0(false);
                return;
            }
            return;
        }
        if (i >= 1 && i <= 3) {
            dzbVar.d1(i, true);
            return;
        }
        if (i == 4) {
            if (dzbVar.x) {
                nwb.v1(false);
            }
            lwb lwbVar = dzbVar.w;
            TLRPC.TL_wallPaper tL_wallPaper = dzbVar.Y0;
            lwbVar.o = tL_wallPaper != null ? tL_wallPaper.slug : "";
            lwbVar.p = dzbVar.n1;
            lwbVar.q = dzbVar.G1;
            if (((int) lwbVar.j) == 0) {
                lwbVar.j = 4294967296L;
            }
            if (((int) lwbVar.k) == 0) {
                lwbVar.k = 4294967296L;
            }
            if (((int) lwbVar.l) == 0) {
                lwbVar.l = 4294967296L;
            }
            if (((int) lwbVar.m) == 0) {
                lwbVar.m = 4294967296L;
            }
            dzbVar.b1();
            dv7.e().n(dzbVar, dv7.j4);
            nwb.z1(dzbVar.g0, true, false, false, true, false);
            nwb.o();
            dv7.e().k(dv7.y4, dzbVar.g0, Boolean.valueOf(dzbVar.h0), null, -1);
            dzbVar.finishFragment();
            return;
        }
        if (i == 5) {
            if (dzbVar.getParentActivity() != null) {
                StringBuilder sb = new StringBuilder();
                if (dzbVar.H1) {
                    sb.append("blur");
                }
                if (dzbVar.G1) {
                    if (sb.length() > 0) {
                        sb.append("+");
                    }
                    sb.append("motion");
                }
                Object obj = dzbVar.D1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    StringBuilder sb2 = new StringBuilder("https://");
                    i2 = ((e) dzbVar).currentAccount;
                    sb2.append(xi7.s1(i2).P2);
                    sb2.append("/bg/");
                    sb2.append(((TLRPC.TL_wallPaper) obj).slug);
                    b = sb2.toString();
                    if (sb.length() > 0) {
                        StringBuilder l = k10.l(b, "?mode=");
                        l.append(sb.toString());
                        b = l.toString();
                    }
                } else {
                    if (!(obj instanceof g5d)) {
                        boolean z = o21.a;
                        return;
                    }
                    TLRPC.TL_wallPaper tL_wallPaper2 = dzbVar.Y0;
                    g5d g5dVar = new g5d(tL_wallPaper2 != null ? tL_wallPaper2.slug : "c", dzbVar.b1, dzbVar.d1, dzbVar.e1, dzbVar.f1, dzbVar.j1, dzbVar.n1, dzbVar.G1);
                    g5dVar.g = tL_wallPaper2;
                    b = g5dVar.b();
                }
                dzbVar.showDialog(new qyb(this, dzbVar.getParentActivity(), b, b));
                return;
            }
            return;
        }
        if (i != 6) {
            if (i == 7) {
                Object obj2 = dzbVar.D1;
                if (!(obj2 instanceof h5d) || (file = ((h5d) obj2).e) == null) {
                    return;
                }
                hu6 hu6Var = new hu6(0, file.getAbsolutePath(), 0, false, 0, 0);
                hu6Var.b = false;
                hu6Var.c = null;
                ArrayList arrayList = new ArrayList();
                arrayList.add(hu6Var);
                PhotoViewer.r0().T1(dzbVar.getParentActivity(), null, null);
                PhotoViewer.r0().o1(arrayList, 0, 3, false, new ryb(this, hu6Var), null);
                return;
            }
            return;
        }
        if (bna.R <= 3) {
            bna.R = 10;
            SharedPreferences.Editor edit = xi7.e1().edit();
            int i3 = bna.R + 1;
            bna.R = i3;
            edit.putInt("dayNightWallpaperSwitchHint", i3);
            edit.apply();
        }
        boolean b2 = dzbVar.r1.b();
        vyb vybVar = dzbVar.r1;
        if (vybVar != null) {
            if (!vybVar.s()) {
                dzbVar.l1();
                return;
            }
            dzbVar.r1.C(true);
            ia9 ia9Var = dzbVar.P1;
            ia9Var.h = true;
            if (b2) {
                ia9Var.L(0);
            } else {
                ia9Var.L(36);
            }
            dzbVar.P1.start();
            if (dzbVar.O1) {
                vyb vybVar2 = dzbVar.r1;
                if (vybVar2 == null || !vybVar2.b()) {
                    dzbVar.T1.a(0.0f);
                } else {
                    dzbVar.T1.setVisibility(0);
                    dzbVar.T1.a(dzbVar.p1);
                }
                ValueAnimator valueAnimator = dzbVar.R1;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    dzbVar.R1.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(dzbVar.q1, dzbVar.r1.b() ? 1.0f : 0.0f);
                dzbVar.R1 = ofFloat;
                ofFloat.addUpdateListener(new whb(this, (byte) 5));
                dzbVar.R1.addListener(new tcb(this, (byte) 9));
                dzbVar.R1.setDuration(250L);
                dzbVar.R1.setInterpolator(t63.f);
                dzbVar.R1.start();
            }
        }
    }
}
