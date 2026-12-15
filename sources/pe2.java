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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                ((re2) obj).k();
                break;
            case 1:
                ((nf2) obj).setVisibility(8);
                break;
            case 2:
                dg2 dg2Var = (dg2) ((pv2) obj).a;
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
                rjc rjcVar = ni2Var.V1;
                if (rjcVar != null) {
                    rjcVar.O(true);
                }
                ni2Var.T0(true);
                break;
            case 5:
                wi2 wi2Var = (wi2) ((xi9) obj).a;
                wi2Var.c.h3.O(true);
                wi2Var.h0();
                break;
            case 6:
                ((oj2) obj).invalidateSelf();
                break;
            case 7:
                ((jl2) obj).dismiss();
                break;
            case 8:
                ((vn2) obj).g = -1L;
                break;
            case 9:
                ((xn2) obj).a();
                break;
            case 10:
                ((cs2) obj).a();
                break;
            case 11:
                ((at2) obj).invalidateOptionsMenu();
                break;
            case 12:
                ys2 ys2Var = (ys2) obj;
                Runnable runnable = ys2Var.b;
                if (runnable != null) {
                    runnable.run();
                    ys2Var.b = null;
                    break;
                }
                break;
            case 13:
                ct2.b((ct2) obj);
                break;
            case 14:
                jt2 jt2Var = (jt2) obj;
                ArrayList arrayList = jt2Var.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((View) obj2).invalidate();
                }
                jt2Var.invalidateSelf();
                break;
            case 15:
                ((xt2) obj).invalidateSelf();
                break;
            case 16:
                yt2 yt2Var = (yt2) obj;
                StringBuilder sb = new StringBuilder("emoji/compound/0_");
                yt2Var.getClass();
                sb.append(yt2Var.a);
                sb.append("_");
                String k = ps9.k(sb, yt2Var.b ? 1 : 0, ".png");
                HashMap hashMap = qy3.a;
                try {
                    int i2 = bm.p > 1.0f ? 1 : 2;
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
                            bg4.g(th, true);
                            bitmap2 = bitmap;
                            if (bitmap2 != null) {
                            }
                            yt2.f.remove(Integer.valueOf(yt2Var.c));
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bitmap = null;
                    }
                    bitmap2 = bitmap;
                } catch (Throwable th3) {
                    if (o21.a) {
                        bg4.e("Error loading emoji", th3);
                    }
                }
                if (bitmap2 != null) {
                    yt2.e.put(yt2Var.c, bitmap2);
                    fp3 fp3Var = qy3.l;
                    bm.r(fp3Var);
                    bm.f3(fp3Var);
                }
                yt2.f.remove(Integer.valueOf(yt2Var.c));
            case 17:
                ((k40) obj).o(true);
                break;
            case 18:
                ((ez2) obj).a.d();
                break;
            case 19:
                s03 s03Var = (s03) obj;
                long j = s03Var.b;
                if (j > 0) {
                    long j2 = j - 1;
                    s03Var.b = j2;
                    s03Var.a.m(j2);
                }
                if (s03Var.b <= 0) {
                    s03Var.c = false;
                }
                if (s03Var.c) {
                    bm.g3(s03Var.d, 1000L);
                    break;
                }
                break;
            case 20:
                ((i13) obj).U1.O(true);
                break;
            case 21:
                a43 a43Var = ((z33) obj).c;
                TLRPC.Peer peer = a43Var.U1;
                e eVar = a43Var.W1;
                r43 r43Var = new r43(eVar, peer, a43Var.X1, a43Var.P1.size() > 1, a43Var.O1);
                if (eVar.getParentActivity() == null) {
                    r43Var.show();
                    break;
                } else {
                    eVar.showDialog(r43Var);
                    break;
                }
            case 22:
                ((i53) obj).e().M(new nz4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            case 23:
                l63 l63Var = (l63) obj;
                f74 f74Var = l63Var.b.J;
                if (f74Var != null) {
                    f74Var.b();
                }
                l63Var.b.k();
                break;
            case 24:
                ((ValueAnimator) obj).start();
                break;
            case 25:
                e eVar2 = ((v73) obj).h2.s;
                if (!(eVar2 instanceof gw1)) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new rt8(eVar2, 11, false));
                        break;
                    }
                } else {
                    eVar2.showDialog(new rt8(eVar2, 11, false));
                    break;
                }
                break;
            case 26:
                zc3 zc3Var = (zc3) obj;
                ok Q2 = zc3Var.Q();
                zc3Var.V(Q2, 1028, new vc3(Q2, (byte) 9));
                zc3Var.f.d();
                break;
            case 27:
                ed3 ed3Var = (ed3) obj;
                if (ed3Var.d0 >= 300000) {
                    ed3Var.n.L();
                    ed3Var.d0 = 0L;
                    break;
                }
                break;
            case 28:
                rd3 rd3Var = (rd3) obj;
                if (!rd3Var.c) {
                    iu3 iu3Var = rd3Var.b;
                    if (iu3Var != null) {
                        iu3Var.c(rd3Var.a);
                    }
                    rd3Var.d.y.remove(rd3Var);
                    rd3Var.c = true;
                    break;
                }
                break;
            default:
                ((od3) obj).c(null);
                break;
        }
    }
}
