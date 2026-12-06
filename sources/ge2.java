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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ge2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ge2(Object obj, byte b) {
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
                ((ie2) obj).i();
                break;
            case 1:
                ((bf2) obj).setVisibility(8);
                break;
            case 2:
                rf2 rf2Var = (rf2) ((mhd) obj).a;
                qf2 qf2Var = rf2Var.b;
                if (qf2Var != null) {
                    qf2Var.a(true);
                }
                rf2Var.a.L5(true);
                break;
            case 3:
                ((ze) obj).a(0);
                break;
            case 4:
                yh2 yh2Var = (yh2) obj;
                hhc hhcVar = yh2Var.V1;
                if (hhcVar != null) {
                    hhcVar.O(true);
                }
                yh2Var.T0(true);
                break;
            case 5:
                gi2 gi2Var = (gi2) ((bu9) obj).b;
                gi2Var.c.h3.O(true);
                gi2Var.g0();
                break;
            case 6:
                ((yi2) obj).invalidateSelf();
                break;
            case 7:
                ((tk2) obj).dismiss();
                break;
            case 8:
                ((en2) obj).g = -1L;
                break;
            case 9:
                ((gn2) obj).a();
                break;
            case 10:
                ((mr2) obj).a();
                break;
            case 11:
                ((ks2) obj).invalidateOptionsMenu();
                break;
            case 12:
                is2 is2Var = (is2) obj;
                Runnable runnable = is2Var.b;
                if (runnable != null) {
                    runnable.run();
                    is2Var.b = null;
                    break;
                }
                break;
            case 13:
                ms2.b((ms2) obj);
                break;
            case 14:
                ts2 ts2Var = (ts2) obj;
                ArrayList arrayList = ts2Var.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((View) obj2).invalidate();
                }
                ts2Var.invalidateSelf();
                break;
            case 15:
                ((ht2) obj).invalidateSelf();
                break;
            case 16:
                it2 it2Var = (it2) obj;
                StringBuilder sb = new StringBuilder("emoji/compound/0_");
                it2Var.getClass();
                sb.append(it2Var.a);
                sb.append("_");
                String l = to9.l(sb, it2Var.b ? 1 : 0, ".png");
                HashMap hashMap = yx3.a;
                try {
                    int i2 = ul.p > 1.0f ? 1 : 2;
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
                            if4.g(th, true);
                            bitmap2 = bitmap;
                            if (bitmap2 != null) {
                            }
                            it2.f.remove(Integer.valueOf(it2Var.c));
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bitmap = null;
                    }
                    bitmap2 = bitmap;
                } catch (Throwable th3) {
                    if (j21.a) {
                        if4.e("Error loading emoji", th3);
                    }
                }
                if (bitmap2 != null) {
                    it2.e.put(it2Var.c, bitmap2);
                    no3 no3Var = yx3.l;
                    ul.r(no3Var);
                    ul.e3(no3Var);
                }
                it2.f.remove(Integer.valueOf(it2Var.c));
            case 17:
                ((f40) obj).o(true);
                break;
            case 18:
                ((py2) obj).a.d();
                break;
            case 19:
                d03 d03Var = (d03) obj;
                long j = d03Var.b;
                if (j > 0) {
                    long j2 = j - 1;
                    d03Var.b = j2;
                    d03Var.a.i(j2);
                }
                if (d03Var.b <= 0) {
                    d03Var.c = false;
                }
                if (d03Var.c) {
                    ul.f3(d03Var.d, 1000L);
                    break;
                }
                break;
            case 20:
                ((t03) obj).U1.O(true);
                break;
            case 21:
                j33 j33Var = ((i33) obj).c;
                TLRPC.Peer peer = j33Var.U1;
                e eVar = j33Var.W1;
                a43 a43Var = new a43(eVar, peer, j33Var.X1, j33Var.P1.size() > 1, j33Var.O1);
                if (eVar.getParentActivity() == null) {
                    a43Var.show();
                    break;
                } else {
                    eVar.showDialog(a43Var);
                    break;
                }
            case 22:
                ((q43) obj).e().F(new vy4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            case 23:
                t53 t53Var = (t53) obj;
                m64 m64Var = t53Var.b.J;
                if (m64Var != null) {
                    m64Var.b();
                }
                t53Var.b.k();
                break;
            case 24:
                ((ValueAnimator) obj).start();
                break;
            case 25:
                e eVar2 = ((d73) obj).h2.s;
                if (!(eVar2 instanceof gw1)) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new tr8(eVar2, 11, false));
                        break;
                    }
                } else {
                    eVar2.showDialog(new tr8(eVar2, 11, false));
                    break;
                }
                break;
            case 26:
                ic3 ic3Var = (ic3) obj;
                ik Q2 = ic3Var.Q();
                ic3Var.V(Q2, 1028, new ec3(Q2, (byte) 9));
                ic3Var.f.d();
                break;
            case 27:
                nc3 nc3Var = (nc3) obj;
                if (nc3Var.d0 >= 300000) {
                    nc3Var.n.E();
                    nc3Var.d0 = 0L;
                    break;
                }
                break;
            case 28:
                zc3 zc3Var = (zc3) obj;
                if (!zc3Var.c) {
                    qt3 qt3Var = zc3Var.b;
                    if (qt3Var != null) {
                        qt3Var.c(zc3Var.a);
                    }
                    zc3Var.d.y.remove(zc3Var);
                    zc3Var.c = true;
                    break;
                }
                break;
            default:
                ((xc3) obj).c(null);
                break;
        }
    }
}
