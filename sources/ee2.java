// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.view.View;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ee2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ee2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x018f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Bitmap bitmap;
        zqa zqaVar;
        l74 l74Var;
        byte b = this.a;
        Bitmap bitmap2 = null;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                fe2 fe2Var = (fe2) ((wj6) obj).b;
                de2 de2Var = fe2Var.b;
                if (de2Var != null) {
                    de2Var.a(true);
                }
                fe2Var.a.K5(true);
                break;
            case 1:
                ((ke) obj).a(0);
                break;
            case 2:
                mg2 mg2Var = (mg2) obj;
                ccc cccVar = mg2Var.Z1;
                if (cccVar != null) {
                    cccVar.O(true);
                }
                mg2Var.Z0(true);
                break;
            case 3:
                vg2 vg2Var = (vg2) ((wbd) obj).b;
                vg2Var.c.g3.O(true);
                vg2Var.e0();
                break;
            case 4:
                ((mh2) obj).invalidateSelf();
                break;
            case 5:
                ((hj2) obj).dismiss();
                break;
            case 6:
                ((sl2) obj).g = -1L;
                break;
            case 7:
                ((ul2) obj).a();
                break;
            case 8:
                ((aq2) obj).a();
                break;
            case 9:
                ((yq2) obj).invalidateOptionsMenu();
                break;
            case 10:
                wq2 wq2Var = (wq2) obj;
                Runnable runnable = wq2Var.b;
                if (runnable != null) {
                    runnable.run();
                    wq2Var.b = null;
                    break;
                }
                break;
            case 11:
                ar2.b((ar2) obj);
                break;
            case 12:
                hr2 hr2Var = (hr2) obj;
                ArrayList arrayList = hr2Var.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((View) obj2).invalidate();
                }
                hr2Var.invalidateSelf();
                break;
            case 13:
                ((qr2) obj).invalidateSelf();
                break;
            case 14:
                rr2 rr2Var = (rr2) obj;
                StringBuilder sb = new StringBuilder("emoji/compound/0_");
                rr2Var.getClass();
                sb.append(rr2Var.a);
                sb.append("_");
                String l = ck9.l(sb, rr2Var.b ? 1 : 0, ".png");
                HashMap hashMap = yv3.a;
                try {
                    int i2 = gl.p > 1.0f ? 1 : 2;
                    try {
                        InputStream open = a.b.getAssets().open(l);
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = false;
                        options.inSampleSize = i2;
                        bitmap = BitmapFactory.decodeStream(open, null, options);
                        try {
                            open.close();
                        } catch (Throwable th) {
                            th = th;
                            yc4.g(th, true);
                            bitmap2 = bitmap;
                            if (bitmap2 != null) {
                            }
                            rr2.f.remove(Integer.valueOf(rr2Var.c));
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bitmap = null;
                    }
                    bitmap2 = bitmap;
                } catch (Throwable th3) {
                    if (g11.a) {
                        yc4.e("Error loading emoji", th3);
                    }
                }
                if (bitmap2 != null) {
                    rr2.e.put(rr2Var.c, bitmap2);
                    tm3 tm3Var = yv3.l;
                    gl.r(tm3Var);
                    gl.d3(tm3Var);
                }
                rr2.f.remove(Integer.valueOf(rr2Var.c));
            case 15:
                ((c30) obj).o(true);
                break;
            case 16:
                ((ww2) obj).a.d();
                break;
            case 17:
                ky2 ky2Var = (ky2) obj;
                long j = ky2Var.b;
                if (j > 0) {
                    long j2 = j - 1;
                    ky2Var.b = j2;
                    ky2Var.a.l(j2);
                }
                if (ky2Var.b <= 0) {
                    ky2Var.c = false;
                }
                if (ky2Var.c) {
                    gl.e3(ky2Var.d, 1000L);
                    break;
                }
                break;
            case 18:
                ((az2) obj).Y1.O(true);
                break;
            case 19:
                q13 q13Var = ((p13) obj).c;
                TLRPC.Peer peer = q13Var.Y1;
                e eVar = q13Var.a2;
                h23 h23Var = new h23(eVar, peer, q13Var.b2, q13Var.T1.size() > 1, q13Var.S1);
                if (eVar.getParentActivity() == null) {
                    h23Var.show();
                    break;
                } else {
                    eVar.showDialog(h23Var);
                    break;
                }
            case 20:
                ((x23) obj).e().B(new uv4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            case 21:
                z33 z33Var = (z33) obj;
                p44 p44Var = z33Var.b.J;
                if (p44Var != null) {
                    p44Var.b();
                }
                z33Var.b.k();
                break;
            case 22:
                ((ValueAnimator) obj).start();
                break;
            case 23:
                e eVar2 = ((j53) obj).h2.s;
                if (!(eVar2 instanceof cv1)) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new an8(eVar2, 11, false));
                        break;
                    }
                } else {
                    eVar2.showDialog(new an8(eVar2, 11, false));
                    break;
                }
                break;
            case 24:
                na3 na3Var = (na3) obj;
                tj Q2 = na3Var.Q();
                na3Var.V(Q2, 1028, new ja3(Q2, (byte) 7));
                na3Var.f.d();
                break;
            case 25:
                sa3 sa3Var = (sa3) obj;
                if (sa3Var.d0 >= 300000) {
                    sa3Var.n.z();
                    sa3Var.d0 = 0L;
                    break;
                }
                break;
            case 26:
                eb3 eb3Var = (eb3) obj;
                if (!eb3Var.c) {
                    tr3 tr3Var = eb3Var.b;
                    if (tr3Var != null) {
                        tr3Var.c(eb3Var.a);
                    }
                    eb3Var.d.y.remove(eb3Var);
                    eb3Var.c = true;
                    break;
                }
                break;
            case 27:
                ((cb3) obj).c(null);
                break;
            case 28:
                ud3 ud3Var = (ud3) obj;
                if (ud3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (zqaVar = ud3Var.i) != null && zqaVar.b && (l74Var = ud3Var.a) != null) {
                    l74Var.h.c(10, null).b();
                    break;
                }
                break;
            default:
                ((yd3) obj).i.w();
                break;
        }
    }
}
