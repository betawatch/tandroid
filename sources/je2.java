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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class je2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ je2(Object obj, byte b) {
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
                ((le2) obj).m();
                break;
            case 1:
                ((ef2) obj).setVisibility(8);
                break;
            case 2:
                uf2 uf2Var = (uf2) ((ou9) obj).b;
                tf2 tf2Var = uf2Var.b;
                if (tf2Var != null) {
                    tf2Var.a(true);
                }
                uf2Var.a.M5(true);
                break;
            case 3:
                ((ef) obj).a(0);
                break;
            case 4:
                bi2 bi2Var = (bi2) obj;
                rhc rhcVar = bi2Var.V1;
                if (rhcVar != null) {
                    rhcVar.O(true);
                }
                bi2Var.T0(true);
                break;
            case 5:
                ki2 ki2Var = (ki2) ((a55) obj).a;
                ki2Var.c.h3.O(true);
                ki2Var.h0();
                break;
            case 6:
                ((cj2) obj).invalidateSelf();
                break;
            case 7:
                ((xk2) obj).dismiss();
                break;
            case 8:
                ((jn2) obj).g = -1L;
                break;
            case 9:
                ((ln2) obj).a();
                break;
            case 10:
                ((qr2) obj).a();
                break;
            case 11:
                ((os2) obj).invalidateOptionsMenu();
                break;
            case 12:
                ms2 ms2Var = (ms2) obj;
                Runnable runnable = ms2Var.b;
                if (runnable != null) {
                    runnable.run();
                    ms2Var.b = null;
                    break;
                }
                break;
            case 13:
                qs2.b((qs2) obj);
                break;
            case 14:
                xs2 xs2Var = (xs2) obj;
                ArrayList arrayList = xs2Var.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((View) obj2).invalidate();
                }
                xs2Var.invalidateSelf();
                break;
            case 15:
                ((lt2) obj).invalidateSelf();
                break;
            case 16:
                mt2 mt2Var = (mt2) obj;
                StringBuilder sb = new StringBuilder("emoji/compound/0_");
                mt2Var.getClass();
                sb.append(mt2Var.a);
                sb.append("_");
                String l = gp9.l(sb, mt2Var.b ? 1 : 0, ".png");
                HashMap hashMap = ay3.a;
                try {
                    int i2 = am.p > 1.0f ? 1 : 2;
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
                            lf4.g(th, true);
                            bitmap2 = bitmap;
                            if (bitmap2 != null) {
                            }
                            mt2.f.remove(Integer.valueOf(mt2Var.c));
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bitmap = null;
                    }
                    bitmap2 = bitmap;
                } catch (Throwable th3) {
                    if (o21.a) {
                        lf4.e("Error loading emoji", th3);
                    }
                }
                if (bitmap2 != null) {
                    mt2.e.put(mt2Var.c, bitmap2);
                    po3 po3Var = ay3.l;
                    am.r(po3Var);
                    am.f3(po3Var);
                }
                mt2.f.remove(Integer.valueOf(mt2Var.c));
            case 17:
                ((k40) obj).o(true);
                break;
            case 18:
                ((ry2) obj).a.d();
                break;
            case 19:
                f03 f03Var = (f03) obj;
                long j = f03Var.b;
                if (j > 0) {
                    long j2 = j - 1;
                    f03Var.b = j2;
                    f03Var.a.l(j2);
                }
                if (f03Var.b <= 0) {
                    f03Var.c = false;
                }
                if (f03Var.c) {
                    am.g3(f03Var.d, 1000L);
                    break;
                }
                break;
            case 20:
                ((v03) obj).U1.O(true);
                break;
            case 21:
                n33 n33Var = ((m33) obj).c;
                TLRPC.Peer peer = n33Var.U1;
                e eVar = n33Var.W1;
                e43 e43Var = new e43(eVar, peer, n33Var.X1, n33Var.P1.size() > 1, n33Var.O1);
                if (eVar.getParentActivity() == null) {
                    e43Var.show();
                    break;
                } else {
                    eVar.showDialog(e43Var);
                    break;
                }
            case 22:
                ((u43) obj).e().D(new xy4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            case 23:
                x53 x53Var = (x53) obj;
                o64 o64Var = x53Var.b.J;
                if (o64Var != null) {
                    o64Var.b();
                }
                x53Var.b.k();
                break;
            case 24:
                ((ValueAnimator) obj).start();
                break;
            case 25:
                e eVar2 = ((h73) obj).h2.s;
                if (!(eVar2 instanceof hw1)) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new os8(eVar2, 11, false));
                        break;
                    }
                } else {
                    eVar2.showDialog(new os8(eVar2, 11, false));
                    break;
                }
                break;
            case 26:
                lc3 lc3Var = (lc3) obj;
                nk Q2 = lc3Var.Q();
                lc3Var.V(Q2, 1028, new hc3(Q2, (byte) 9));
                lc3Var.f.d();
                break;
            case 27:
                qc3 qc3Var = (qc3) obj;
                if (qc3Var.d0 >= 300000) {
                    qc3Var.n.B();
                    qc3Var.d0 = 0L;
                    break;
                }
                break;
            case 28:
                cd3 cd3Var = (cd3) obj;
                if (!cd3Var.c) {
                    st3 st3Var = cd3Var.b;
                    if (st3Var != null) {
                        st3Var.c(cd3Var.a);
                    }
                    cd3Var.d.y.remove(cd3Var);
                    cd3Var.c = true;
                    break;
                }
                break;
            default:
                ((ad3) obj).c(null);
                break;
        }
    }
}
