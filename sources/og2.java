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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class og2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ og2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x0186  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Bitmap bitmap;
        b6b b6bVar;
        fd4 fd4Var;
        byte b = this.a;
        Bitmap bitmap2 = null;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((qg2) obj).setVisibility(8);
                break;
            case 1:
                gh2 gh2Var = (gh2) ((uu6) obj).a;
                fh2 fh2Var = gh2Var.b;
                if (fh2Var != null) {
                    fh2Var.a(true);
                }
                gh2Var.a.R5(true);
                break;
            case 2:
                ((gf) obj).a(0);
                break;
            case 3:
                qj2 qj2Var = (qj2) obj;
                ksc kscVar = qj2Var.Y1;
                if (kscVar != null) {
                    kscVar.O(true);
                }
                qj2Var.T0(true);
                break;
            case 4:
                zj2 zj2Var = (zj2) ((sud) obj).b;
                zj2Var.c.k3.O(true);
                zj2Var.n0();
                break;
            case 5:
                ((rk2) obj).invalidateSelf();
                break;
            case 6:
                ((mm2) obj).dismiss();
                break;
            case 7:
                ((yo2) obj).g = -1L;
                break;
            case 8:
                ((ap2) obj).a();
                break;
            case 9:
                ((ht2) obj).a();
                break;
            case 10:
                ((fu2) obj).invalidateOptionsMenu();
                break;
            case 11:
                du2 du2Var = (du2) obj;
                Runnable runnable = du2Var.b;
                if (runnable != null) {
                    runnable.run();
                    du2Var.b = null;
                    break;
                }
                break;
            case 12:
                hu2.b((hu2) obj);
                break;
            case 13:
                ou2 ou2Var = (ou2) obj;
                ArrayList arrayList = ou2Var.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((View) obj2).invalidate();
                }
                ou2Var.invalidateSelf();
                break;
            case 14:
                ((dv2) obj).invalidateSelf();
                break;
            case 15:
                ev2 ev2Var = (ev2) obj;
                StringBuilder sb = new StringBuilder("emoji/compound/0_");
                ev2Var.getClass();
                sb.append(ev2Var.a);
                sb.append("_");
                String h = cyb.h(sb, ev2Var.b ? 1 : 0, ".png");
                HashMap hashMap = m14.a;
                try {
                    int i2 = cm.p > 1.0f ? 1 : 2;
                    try {
                        InputStream open = a.b.getAssets().open(h);
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = false;
                        options.inSampleSize = i2;
                        bitmap = BitmapFactory.decodeStream(open, null, options);
                        try {
                            open.close();
                        } catch (Throwable th) {
                            th = th;
                            pj4.g(th, true);
                            bitmap2 = bitmap;
                            if (bitmap2 != null) {
                            }
                            ev2.f.remove(Integer.valueOf(ev2Var.c));
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bitmap = null;
                    }
                    bitmap2 = bitmap;
                } catch (Throwable th3) {
                    if (g31.a) {
                        pj4.e("Error loading emoji", th3);
                    }
                }
                if (bitmap2 != null) {
                    ev2.e.put(ev2Var.c, bitmap2);
                    ur3 ur3Var = m14.l;
                    cm.r(ur3Var);
                    cm.f3(ur3Var);
                }
                ev2.f.remove(Integer.valueOf(ev2Var.c));
            case 16:
                ((u40) obj).o(true);
                break;
            case 17:
                ((j03) obj).a.d();
                break;
            case 18:
                x13 x13Var = (x13) obj;
                long j = x13Var.b;
                if (j > 0) {
                    long j2 = j - 1;
                    x13Var.b = j2;
                    x13Var.a.n(j2);
                }
                if (x13Var.b <= 0) {
                    x13Var.c = false;
                }
                if (x13Var.c) {
                    cm.g3(x13Var.d, 1000L);
                    break;
                }
                break;
            case 19:
                ((n23) obj).X1.O(true);
                break;
            case 20:
                e53 e53Var = ((d53) obj).c;
                TLRPC.Peer peer = e53Var.X1;
                e eVar = e53Var.Z1;
                v53 v53Var = new v53(eVar, peer, e53Var.a2, e53Var.S1.size() > 1, e53Var.R1);
                if (eVar.getParentActivity() == null) {
                    v53Var.show();
                    break;
                } else {
                    eVar.showDialog(v53Var);
                    break;
                }
            case 21:
                ((m63) obj).e().b(new r35("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            case 22:
                o73 o73Var = (o73) obj;
                ba4 ba4Var = o73Var.b.M;
                if (ba4Var != null) {
                    ba4Var.b();
                }
                o73Var.b.k();
                break;
            case 23:
                ((ValueAnimator) obj).start();
                break;
            case 24:
                e eVar2 = ((y83) obj).k2.s;
                if (!(eVar2 instanceof zw1)) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new m09(eVar2, 11, false));
                        break;
                    }
                } else {
                    eVar2.showDialog(new m09(eVar2, 11, false));
                    break;
                }
                break;
            case 25:
                je3 je3Var = (je3) obj;
                pk Q2 = je3Var.Q();
                je3Var.V(Q2, 1028, new fe3(Q2));
                je3Var.f.d();
                break;
            case 26:
                te3 te3Var = (te3) obj;
                if (te3Var.d0 >= 300000) {
                    te3Var.n.A();
                    te3Var.d0 = 0L;
                    break;
                }
                break;
            case 27:
                gf3 gf3Var = (gf3) obj;
                if (!gf3Var.c) {
                    xw3 xw3Var = gf3Var.b;
                    if (xw3Var != null) {
                        xw3Var.c(gf3Var.a);
                    }
                    gf3Var.d.y.remove(gf3Var);
                    gf3Var.c = true;
                    break;
                }
                break;
            case 28:
                ((ef3) obj).c(null);
                break;
            default:
                fi3 fi3Var = (fi3) obj;
                if (fi3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (b6bVar = fi3Var.i) != null && b6bVar.b && (fd4Var = fi3Var.a) != null) {
                    fd4Var.h.c(10, null).b();
                    break;
                }
                break;
        }
    }
}
