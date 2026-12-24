// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pe2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pe2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0162  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Bitmap bitmap;
        byte b = this.a;
        Bitmap bitmap2 = null;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((re2) obj).l();
                break;
            case 1:
                ((nf2) obj).setVisibility(8);
                break;
            case 2:
                dg2 dg2Var = (dg2) ((cq6) obj).b;
                cg2 cg2Var = dg2Var.b;
                if (cg2Var != null) {
                    cg2Var.a(true);
                }
                dg2Var.a.K5(true);
                break;
            case 3:
                ((ff) obj).a(0);
                break;
            case 4:
                ni2 ni2Var = (ni2) obj;
                jmc jmcVar = ni2Var.V1;
                if (jmcVar != null) {
                    jmcVar.O(true);
                }
                ni2Var.U0(true);
                break;
            case 5:
                wi2 wi2Var = (wi2) ((mnd) obj).b;
                wi2Var.c.g3.O(true);
                wi2Var.g0();
                break;
            case 6:
                ((oj2) obj).invalidateSelf();
                break;
            case 7:
                ((jl2) obj).dismiss();
                break;
            case 8:
                ((tn2) obj).g = -1L;
                break;
            case 9:
                ((vn2) obj).a();
                break;
            case 10:
                ((as2) obj).a();
                break;
            case 11:
                ((ys2) obj).invalidateOptionsMenu();
                break;
            case 12:
                ws2 ws2Var = (ws2) obj;
                Runnable runnable = ws2Var.b;
                if (runnable != null) {
                    runnable.run();
                    ws2Var.b = null;
                    break;
                }
                break;
            case 13:
                at2.b((at2) obj);
                break;
            case 14:
                ht2 ht2Var = (ht2) obj;
                ArrayList arrayList = ht2Var.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((View) obj2).invalidate();
                }
                ht2Var.invalidateSelf();
                break;
            case 15:
                ((vt2) obj).invalidateSelf();
                break;
            case 16:
                wt2 wt2Var = (wt2) obj;
                StringBuilder sb = new StringBuilder("emoji/compound/0_");
                wt2Var.getClass();
                sb.append(wt2Var.a);
                sb.append("_");
                String l = nu9.l(sb, wt2Var.b ? 1 : 0, ".png");
                HashMap hashMap = sy3.a;
                try {
                    int i2 = bm.p > 1.0f ? 1 : 2;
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
                            zf4.g(th, true);
                            bitmap2 = bitmap;
                            if (bitmap2 != null) {
                            }
                            wt2.f.remove(Integer.valueOf(wt2Var.c));
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bitmap = null;
                    }
                    bitmap2 = bitmap;
                } catch (Throwable th3) {
                    if (l21.a) {
                        zf4.e("Error loading emoji", th3);
                    }
                }
                if (bitmap2 != null) {
                    wt2.e.put(wt2Var.c, bitmap2);
                    fp3 fp3Var = sy3.l;
                    bm.r(fp3Var);
                    bm.g3(fp3Var);
                }
                wt2.f.remove(Integer.valueOf(wt2Var.c));
            case 17:
                ((k40) obj).o(true);
                break;
            case 18:
                ((bz2) obj).a.d();
                break;
            case 19:
                p03 p03Var = (p03) obj;
                long j = p03Var.b;
                if (j > 0) {
                    long j2 = j - 1;
                    p03Var.b = j2;
                    p03Var.a.k(j2);
                }
                if (p03Var.b <= 0) {
                    p03Var.c = false;
                }
                if (p03Var.c) {
                    bm.h3(p03Var.d, 1000L);
                    break;
                }
                break;
            case 20:
                ((f13) obj).U1.O(true);
                break;
            case 21:
                w33 w33Var = ((v33) obj).c;
                TLRPC.Peer peer = w33Var.U1;
                e eVar = w33Var.W1;
                n43 n43Var = new n43(eVar, peer, w33Var.X1, w33Var.P1.size() > 1, w33Var.O1);
                if (eVar.getParentActivity() == null) {
                    n43Var.show();
                    break;
                } else {
                    eVar.showDialog(n43Var);
                    break;
                }
            case 22:
                ((e53) obj).e().b(new uz4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            case 23:
                g63 g63Var = (g63) obj;
                d74 d74Var = g63Var.b.J;
                if (d74Var != null) {
                    d74Var.b();
                }
                g63Var.b.k();
                break;
            case 24:
                ((ValueAnimator) obj).start();
                break;
            case 25:
                e eVar2 = ((q73) obj).h2.s;
                if (!(eVar2 instanceof zv1)) {
                    e R = LaunchActivity.R();
                    if (R != null) {
                        R.showDialog(new lv8(eVar2, 11, false));
                        break;
                    }
                } else {
                    eVar2.showDialog(new lv8(eVar2, 11, false));
                    break;
                }
                break;
            case 26:
                uc3 uc3Var = (uc3) obj;
                ok Q = uc3Var.Q();
                uc3Var.V(Q, 1028, new qc3(Q, (byte) 9));
                uc3Var.f.d();
                break;
            case 27:
                zc3 zc3Var = (zc3) obj;
                if (zc3Var.d0 >= 300000) {
                    zc3Var.n.q();
                    zc3Var.d0 = 0L;
                    break;
                }
                break;
            case 28:
                ld3 ld3Var = (ld3) obj;
                if (!ld3Var.c) {
                    ku3 ku3Var = ld3Var.b;
                    if (ku3Var != null) {
                        ku3Var.c(ld3Var.a);
                    }
                    ld3Var.d.y.remove(ld3Var);
                    ld3Var.c = true;
                    break;
                }
                break;
            default:
                ((jd3) obj).c(null);
                break;
        }
    }
}
