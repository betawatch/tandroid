// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class usb extends d6 {
    public final /* synthetic */ ftb a;

    public usb(ftb ftbVar) {
        this.a = ftbVar;
    }

    @Override // d6
    public final void b(int i) {
        File file;
        String b;
        int i2;
        ftb ftbVar = this.a;
        if (i == -1) {
            if (ftbVar.Q0(true)) {
                ftbVar.O0(false);
                return;
            }
            return;
        }
        if (i >= 1 && i <= 3) {
            ftbVar.c1(i, true);
            return;
        }
        if (i == 4) {
            if (ftbVar.x) {
                pqb.t1(false);
            }
            nqb nqbVar = ftbVar.w;
            TLRPC.TL_wallPaper tL_wallPaper = ftbVar.Y0;
            nqbVar.o = tL_wallPaper != null ? tL_wallPaper.slug : "";
            nqbVar.p = ftbVar.n1;
            nqbVar.q = ftbVar.G1;
            if (((int) nqbVar.j) == 0) {
                nqbVar.j = 4294967296L;
            }
            if (((int) nqbVar.k) == 0) {
                nqbVar.k = 4294967296L;
            }
            if (((int) nqbVar.l) == 0) {
                nqbVar.l = 4294967296L;
            }
            if (((int) nqbVar.m) == 0) {
                nqbVar.m = 4294967296L;
            }
            ftbVar.a1();
            ep7.e().n(ftbVar, ep7.h4);
            pqb.x1(ftbVar.g0, true, false, false, true, false);
            pqb.o();
            ep7.e().k(ep7.w4, ftbVar.g0, Boolean.valueOf(ftbVar.h0), null, -1);
            ftbVar.finishFragment();
            return;
        }
        if (i == 5) {
            if (ftbVar.getParentActivity() != null) {
                StringBuilder sb = new StringBuilder();
                if (ftbVar.H1) {
                    sb.append("blur");
                }
                if (ftbVar.G1) {
                    if (sb.length() > 0) {
                        sb.append("+");
                    }
                    sb.append("motion");
                }
                Object obj = ftbVar.D1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    StringBuilder sb2 = new StringBuilder("https://");
                    i2 = ((e) ftbVar).currentAccount;
                    sb2.append(ce7.s1(i2).N2);
                    sb2.append("/bg/");
                    sb2.append(((TLRPC.TL_wallPaper) obj).slug);
                    b = sb2.toString();
                    if (sb.length() > 0) {
                        StringBuilder l = b00.l(b, "?mode=");
                        l.append(sb.toString());
                        b = l.toString();
                    }
                } else {
                    if (!(obj instanceof uyc)) {
                        boolean z = g11.a;
                        return;
                    }
                    TLRPC.TL_wallPaper tL_wallPaper2 = ftbVar.Y0;
                    uyc uycVar = new uyc(tL_wallPaper2 != null ? tL_wallPaper2.slug : "c", ftbVar.b1, ftbVar.d1, ftbVar.e1, ftbVar.f1, ftbVar.j1, ftbVar.n1, ftbVar.G1);
                    uycVar.g = tL_wallPaper2;
                    b = uycVar.b();
                }
                ftbVar.showDialog(new ssb(this, ftbVar.getParentActivity(), b, b));
                return;
            }
            return;
        }
        if (i != 6) {
            if (i == 7) {
                Object obj2 = ftbVar.D1;
                if (!(obj2 instanceof vyc) || (file = ((vyc) obj2).e) == null) {
                    return;
                }
                rp6 rp6Var = new rp6(0, file.getAbsolutePath(), 0, false, 0, 0);
                rp6Var.b = false;
                rp6Var.c = null;
                ArrayList arrayList = new ArrayList();
                arrayList.add(rp6Var);
                PhotoViewer.q0().T1(ftbVar.getParentActivity(), null, null);
                PhotoViewer.q0().o1(arrayList, 0, 3, false, new tsb(this, rp6Var), null);
                return;
            }
            return;
        }
        if (kha.R <= 3) {
            kha.R = 10;
            SharedPreferences.Editor edit = ce7.e1().edit();
            int i3 = kha.R + 1;
            kha.R = i3;
            edit.putInt("dayNightWallpaperSwitchHint", i3);
            edit.apply();
        }
        boolean a = ftbVar.r1.a();
        xsb xsbVar = ftbVar.r1;
        if (xsbVar != null) {
            if (!xsbVar.s()) {
                ftbVar.k1();
                return;
            }
            ftbVar.r1.w(true);
            j49 j49Var = ftbVar.P1;
            j49Var.h = true;
            if (a) {
                j49Var.K(0);
            } else {
                j49Var.K(36);
            }
            ftbVar.P1.start();
            if (ftbVar.O1) {
                xsb xsbVar2 = ftbVar.r1;
                if (xsbVar2 == null || !xsbVar2.a()) {
                    ftbVar.T1.a(0.0f);
                } else {
                    ftbVar.T1.setVisibility(0);
                    ftbVar.T1.a(ftbVar.p1);
                }
                ValueAnimator valueAnimator = ftbVar.R1;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    ftbVar.R1.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(ftbVar.q1, ftbVar.r1.a() ? 1.0f : 0.0f);
                ftbVar.R1 = ofFloat;
                ofFloat.addUpdateListener(new hoa(this, (byte) 23));
                ftbVar.R1.addListener(new epb(this, (byte) 1));
                ftbVar.R1.setDuration(250L);
                ftbVar.R1.setInterpolator(t43.f);
                ftbVar.R1.start();
            }
        }
    }
}
