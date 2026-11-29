// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class htb extends d6 {
    public final /* synthetic */ stb a;

    public htb(stb stbVar) {
        this.a = stbVar;
    }

    @Override // d6
    public final void b(int i) {
        File file;
        String b;
        int i2;
        stb stbVar = this.a;
        if (i == -1) {
            if (stbVar.R0(true)) {
                stbVar.P0(false);
                return;
            }
            return;
        }
        if (i >= 1 && i <= 3) {
            stbVar.d1(i, true);
            return;
        }
        if (i == 4) {
            if (stbVar.x) {
                brb.t1(false);
            }
            zqb zqbVar = stbVar.w;
            TLRPC.TL_wallPaper tL_wallPaper = stbVar.Y0;
            zqbVar.o = tL_wallPaper != null ? tL_wallPaper.slug : "";
            zqbVar.p = stbVar.n1;
            zqbVar.q = stbVar.G1;
            if (((int) zqbVar.j) == 0) {
                zqbVar.j = 4294967296L;
            }
            if (((int) zqbVar.k) == 0) {
                zqbVar.k = 4294967296L;
            }
            if (((int) zqbVar.l) == 0) {
                zqbVar.l = 4294967296L;
            }
            if (((int) zqbVar.m) == 0) {
                zqbVar.m = 4294967296L;
            }
            stbVar.b1();
            op7.e().n(stbVar, op7.h4);
            brb.x1(stbVar.g0, true, false, false, true, false);
            brb.o();
            op7.e().k(op7.w4, stbVar.g0, Boolean.valueOf(stbVar.h0), null, -1);
            stbVar.finishFragment();
            return;
        }
        if (i == 5) {
            if (stbVar.getParentActivity() != null) {
                StringBuilder sb = new StringBuilder();
                if (stbVar.H1) {
                    sb.append("blur");
                }
                if (stbVar.G1) {
                    if (sb.length() > 0) {
                        sb.append("+");
                    }
                    sb.append("motion");
                }
                Object obj = stbVar.D1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    StringBuilder sb2 = new StringBuilder("https://");
                    i2 = ((e) stbVar).currentAccount;
                    sb2.append(ye7.t1(i2).N2);
                    sb2.append("/bg/");
                    sb2.append(((TLRPC.TL_wallPaper) obj).slug);
                    b = sb2.toString();
                    if (sb.length() > 0) {
                        StringBuilder l = b10.l(b, "?mode=");
                        l.append(sb.toString());
                        b = l.toString();
                    }
                } else {
                    if (!(obj instanceof ezc)) {
                        boolean z = f21.a;
                        return;
                    }
                    TLRPC.TL_wallPaper tL_wallPaper2 = stbVar.Y0;
                    ezc ezcVar = new ezc(tL_wallPaper2 != null ? tL_wallPaper2.slug : "c", stbVar.b1, stbVar.d1, stbVar.e1, stbVar.f1, stbVar.j1, stbVar.n1, stbVar.G1);
                    ezcVar.g = tL_wallPaper2;
                    b = ezcVar.b();
                }
                stbVar.showDialog(new ftb(this, stbVar.getParentActivity(), b, b));
                return;
            }
            return;
        }
        if (i != 6) {
            if (i == 7) {
                Object obj2 = stbVar.D1;
                if (!(obj2 instanceof fzc) || (file = ((fzc) obj2).e) == null) {
                    return;
                }
                lq6 lq6Var = new lq6(0, file.getAbsolutePath(), 0, false, 0, 0);
                lq6Var.b = false;
                lq6Var.c = null;
                ArrayList arrayList = new ArrayList();
                arrayList.add(lq6Var);
                PhotoViewer.r0().T1(stbVar.getParentActivity(), null, null);
                PhotoViewer.r0().o1(arrayList, 0, 3, false, new gtb(this, lq6Var), null);
                return;
            }
            return;
        }
        if (rha.R <= 3) {
            rha.R = 10;
            SharedPreferences.Editor edit = ye7.f1().edit();
            int i3 = rha.R + 1;
            rha.R = i3;
            edit.putInt("dayNightWallpaperSwitchHint", i3);
            edit.apply();
        }
        boolean a = stbVar.r1.a();
        ktb ktbVar = stbVar.r1;
        if (ktbVar != null) {
            if (!ktbVar.s()) {
                stbVar.l1();
                return;
            }
            stbVar.r1.w(true);
            q49 q49Var = stbVar.P1;
            q49Var.h = true;
            if (a) {
                q49Var.K(0);
            } else {
                q49Var.K(36);
            }
            stbVar.P1.start();
            if (stbVar.O1) {
                ktb ktbVar2 = stbVar.r1;
                if (ktbVar2 == null || !ktbVar2.a()) {
                    stbVar.T1.a(0.0f);
                } else {
                    stbVar.T1.setVisibility(0);
                    stbVar.T1.a(stbVar.p1);
                }
                ValueAnimator valueAnimator = stbVar.R1;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    stbVar.R1.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(stbVar.q1, stbVar.r1.a() ? 1.0f : 0.0f);
                stbVar.R1 = ofFloat;
                ofFloat.addUpdateListener(new pia(this, (byte) 25));
                stbVar.R1.addListener(new ocb(this, (byte) 3));
                stbVar.R1.setDuration(250L);
                stbVar.R1.setInterpolator(r53.f);
                stbVar.R1.start();
            }
        }
    }
}
