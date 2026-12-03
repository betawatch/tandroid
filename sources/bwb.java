// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class bwb extends d6 {
    public final /* synthetic */ mwb a;

    public bwb(mwb mwbVar) {
        this.a = mwbVar;
    }

    @Override // d6
    public final void b(int i) {
        File file;
        String b;
        int i2;
        mwb mwbVar = this.a;
        if (i == -1) {
            if (mwbVar.R0(true)) {
                mwbVar.P0(false);
                return;
            }
            return;
        }
        if (i >= 1 && i <= 3) {
            mwbVar.d1(i, true);
            return;
        }
        if (i == 4) {
            if (mwbVar.x) {
                wtb.t1(false);
            }
            utb utbVar = mwbVar.w;
            TLRPC.TL_wallPaper tL_wallPaper = mwbVar.Y0;
            utbVar.o = tL_wallPaper != null ? tL_wallPaper.slug : "";
            utbVar.p = mwbVar.n1;
            utbVar.q = mwbVar.G1;
            if (((int) utbVar.j) == 0) {
                utbVar.j = 4294967296L;
            }
            if (((int) utbVar.k) == 0) {
                utbVar.k = 4294967296L;
            }
            if (((int) utbVar.l) == 0) {
                utbVar.l = 4294967296L;
            }
            if (((int) utbVar.m) == 0) {
                utbVar.m = 4294967296L;
            }
            mwbVar.b1();
            es7.e().n(mwbVar, es7.h4);
            wtb.x1(mwbVar.g0, true, false, false, true, false);
            wtb.o();
            es7.e().k(es7.w4, mwbVar.g0, Boolean.valueOf(mwbVar.h0), null, -1);
            mwbVar.finishFragment();
            return;
        }
        if (i == 5) {
            if (mwbVar.getParentActivity() != null) {
                StringBuilder sb = new StringBuilder();
                if (mwbVar.H1) {
                    sb.append("blur");
                }
                if (mwbVar.G1) {
                    if (sb.length() > 0) {
                        sb.append("+");
                    }
                    sb.append("motion");
                }
                Object obj = mwbVar.D1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    StringBuilder sb2 = new StringBuilder("https://");
                    i2 = ((e) mwbVar).currentAccount;
                    sb2.append(ah7.s1(i2).P2);
                    sb2.append("/bg/");
                    sb2.append(((TLRPC.TL_wallPaper) obj).slug);
                    b = sb2.toString();
                    if (sb.length() > 0) {
                        StringBuilder l = a10.l(b, "?mode=");
                        l.append(sb.toString());
                        b = l.toString();
                    }
                } else {
                    if (!(obj instanceof o2d)) {
                        boolean z = e21.a;
                        return;
                    }
                    TLRPC.TL_wallPaper tL_wallPaper2 = mwbVar.Y0;
                    o2d o2dVar = new o2d(tL_wallPaper2 != null ? tL_wallPaper2.slug : "c", mwbVar.b1, mwbVar.d1, mwbVar.e1, mwbVar.f1, mwbVar.j1, mwbVar.n1, mwbVar.G1);
                    o2dVar.g = tL_wallPaper2;
                    b = o2dVar.b();
                }
                mwbVar.showDialog(new zvb(this, mwbVar.getParentActivity(), b, b));
                return;
            }
            return;
        }
        if (i != 6) {
            if (i == 7) {
                Object obj2 = mwbVar.D1;
                if (!(obj2 instanceof p2d) || (file = ((p2d) obj2).e) == null) {
                    return;
                }
                ms6 ms6Var = new ms6(0, file.getAbsolutePath(), 0, false, 0, 0);
                ms6Var.b = false;
                ms6Var.c = null;
                ArrayList arrayList = new ArrayList();
                arrayList.add(ms6Var);
                PhotoViewer.r0().T1(mwbVar.getParentActivity(), null, null);
                PhotoViewer.r0().o1(arrayList, 0, 3, false, new awb(this, ms6Var), null);
                return;
            }
            return;
        }
        if (mka.Q <= 3) {
            mka.Q = 10;
            SharedPreferences.Editor edit = ah7.e1().edit();
            int i3 = mka.Q + 1;
            mka.Q = i3;
            edit.putInt("dayNightWallpaperSwitchHint", i3);
            edit.apply();
        }
        boolean b2 = mwbVar.r1.b();
        ewb ewbVar = mwbVar.r1;
        if (ewbVar != null) {
            if (!ewbVar.p()) {
                mwbVar.l1();
                return;
            }
            mwbVar.r1.E(true);
            l79 l79Var = mwbVar.P1;
            l79Var.h = true;
            if (b2) {
                l79Var.L(0);
            } else {
                l79Var.L(36);
            }
            mwbVar.P1.start();
            if (mwbVar.O1) {
                ewb ewbVar2 = mwbVar.r1;
                if (ewbVar2 == null || !ewbVar2.b()) {
                    mwbVar.T1.a(0.0f);
                } else {
                    mwbVar.T1.setVisibility(0);
                    mwbVar.T1.a(mwbVar.p1);
                }
                ValueAnimator valueAnimator = mwbVar.R1;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    mwbVar.R1.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(mwbVar.q1, mwbVar.r1.b() ? 1.0f : 0.0f);
                mwbVar.R1 = ofFloat;
                ofFloat.addUpdateListener(new dja(this, (byte) 27));
                mwbVar.R1.addListener(new kfb(this, (byte) 3));
                mwbVar.R1.setDuration(250L);
                mwbVar.R1.setInterpolator(k63.f);
                mwbVar.R1.start();
            }
        }
    }
}
