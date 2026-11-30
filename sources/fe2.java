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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fe2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x0190  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Bitmap bitmap;
        hsa hsaVar;
        n74 n74Var;
        byte b = this.a;
        Bitmap bitmap2 = null;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ge2 ge2Var = (ge2) ((al6) obj).b;
                ee2 ee2Var = ge2Var.b;
                if (ee2Var != null) {
                    ee2Var.a(true);
                }
                ge2Var.a.K5(true);
                break;
            case 1:
                ((le) obj).a(0);
                break;
            case 2:
                ng2 ng2Var = (ng2) obj;
                jdc jdcVar = ng2Var.Z1;
                if (jdcVar != null) {
                    jdcVar.O(true);
                }
                ng2Var.Z0(true);
                break;
            case 3:
                wg2 wg2Var = (wg2) ((pdd) obj).b;
                wg2Var.c.g3.O(true);
                wg2Var.f0();
                break;
            case 4:
                ((nh2) obj).invalidateSelf();
                break;
            case 5:
                ((ij2) obj).dismiss();
                break;
            case 6:
                ((tl2) obj).g = -1L;
                break;
            case 7:
                ((vl2) obj).a();
                break;
            case 8:
                ((bq2) obj).a();
                break;
            case 9:
                ((zq2) obj).invalidateOptionsMenu();
                break;
            case 10:
                xq2 xq2Var = (xq2) obj;
                Runnable runnable = xq2Var.b;
                if (runnable != null) {
                    runnable.run();
                    xq2Var.b = null;
                    break;
                }
                break;
            case 11:
                br2.b((br2) obj);
                break;
            case 12:
                ir2 ir2Var = (ir2) obj;
                ArrayList arrayList = ir2Var.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((View) obj2).invalidate();
                }
                ir2Var.invalidateSelf();
                break;
            case 13:
                ((rr2) obj).invalidateSelf();
                break;
            case 14:
                sr2 sr2Var = (sr2) obj;
                StringBuilder sb = new StringBuilder("emoji/compound/0_");
                sr2Var.getClass();
                sb.append(sr2Var.a);
                sb.append("_");
                String k = jl9.k(sb, sr2Var.b ? 1 : 0, ".png");
                HashMap hashMap = bw3.a;
                try {
                    int i2 = hl.p > 1.0f ? 1 : 2;
                    try {
                        InputStream open = a.b.getAssets().open(k);
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = false;
                        options.inSampleSize = i2;
                        bitmap = BitmapFactory.decodeStream(open, null, options);
                        try {
                            open.close();
                        } catch (Throwable th) {
                            th = th;
                            ed4.g(th, true);
                            bitmap2 = bitmap;
                            if (bitmap2 != null) {
                            }
                            sr2.f.remove(Integer.valueOf(sr2Var.c));
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bitmap = null;
                    }
                    bitmap2 = bitmap;
                } catch (Throwable th3) {
                    if (g11.a) {
                        ed4.e("Error loading emoji", th3);
                    }
                }
                if (bitmap2 != null) {
                    sr2.e.put(sr2Var.c, bitmap2);
                    wm3 wm3Var = bw3.l;
                    hl.r(wm3Var);
                    hl.d3(wm3Var);
                }
                sr2.f.remove(Integer.valueOf(sr2Var.c));
            case 15:
                ((c30) obj).o(true);
                break;
            case 16:
                ((yw2) obj).a.d();
                break;
            case 17:
                my2 my2Var = (my2) obj;
                long j = my2Var.b;
                if (j > 0) {
                    long j2 = j - 1;
                    my2Var.b = j2;
                    my2Var.a.o(j2);
                }
                if (my2Var.b <= 0) {
                    my2Var.c = false;
                }
                if (my2Var.c) {
                    hl.e3(my2Var.d, 1000L);
                    break;
                }
                break;
            case 18:
                ((cz2) obj).Y1.O(true);
                break;
            case 19:
                r13 r13Var = ((q13) obj).c;
                TLRPC.Peer peer = r13Var.Y1;
                e eVar = r13Var.a2;
                i23 i23Var = new i23(eVar, peer, r13Var.b2, r13Var.T1.size() > 1, r13Var.S1);
                if (eVar.getParentActivity() == null) {
                    i23Var.show();
                    break;
                } else {
                    eVar.showDialog(i23Var);
                    break;
                }
            case 20:
                ((z23) obj).e().a(new pw4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            case 21:
                b43 b43Var = (b43) obj;
                s44 s44Var = b43Var.b.J;
                if (s44Var != null) {
                    s44Var.b();
                }
                b43Var.b.k();
                break;
            case 22:
                ((ValueAnimator) obj).start();
                break;
            case 23:
                e eVar2 = ((l53) obj).h2.s;
                if (!(eVar2 instanceof cv1)) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new io8(eVar2, 11, false));
                        break;
                    }
                } else {
                    eVar2.showDialog(new io8(eVar2, 11, false));
                    break;
                }
                break;
            case 24:
                qa3 qa3Var = (qa3) obj;
                uj Q2 = qa3Var.Q();
                qa3Var.V(Q2, 1028, new ma3(Q2, (byte) 9));
                qa3Var.f.d();
                break;
            case 25:
                va3 va3Var = (va3) obj;
                if (va3Var.d0 >= 300000) {
                    va3Var.n.z();
                    va3Var.d0 = 0L;
                    break;
                }
                break;
            case 26:
                hb3 hb3Var = (hb3) obj;
                if (!hb3Var.c) {
                    wr3 wr3Var = hb3Var.b;
                    if (wr3Var != null) {
                        wr3Var.c(hb3Var.a);
                    }
                    hb3Var.d.y.remove(hb3Var);
                    hb3Var.c = true;
                    break;
                }
                break;
            case 27:
                ((fb3) obj).c(null);
                break;
            case 28:
                xd3 xd3Var = (xd3) obj;
                if (xd3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (hsaVar = xd3Var.i) != null && hsaVar.b && (n74Var = xd3Var.a) != null) {
                    n74Var.h.c(10, null).b();
                    break;
                }
                break;
            default:
                ((be3) obj).i.D();
                break;
        }
    }
}
