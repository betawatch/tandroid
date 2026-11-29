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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rd2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rd2(Object obj, byte b) {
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
                ((td2) obj).m();
                break;
            case 1:
                ((me2) obj).setVisibility(8);
                break;
            case 2:
                cf2 cf2Var = (cf2) ((rk6) obj).b;
                bf2 bf2Var = cf2Var.b;
                if (bf2Var != null) {
                    bf2Var.a(true);
                }
                cf2Var.a.L5(true);
                break;
            case 3:
                ((mf) obj).a(0);
                break;
            case 4:
                jh2 jh2Var = (jh2) obj;
                ncc nccVar = jh2Var.Z1;
                if (nccVar != null) {
                    nccVar.O(true);
                }
                jh2Var.Z0(true);
                break;
            case 5:
                sh2 sh2Var = (sh2) ((jcd) obj).b;
                sh2Var.c.g3.O(true);
                sh2Var.g0();
                break;
            case 6:
                ((li2) obj).invalidateSelf();
                break;
            case 7:
                ((gk2) obj).dismiss();
                break;
            case 8:
                ((qm2) obj).g = -1L;
                break;
            case 9:
                ((sm2) obj).a();
                break;
            case 10:
                ((xq2) obj).a();
                break;
            case 11:
                ((vr2) obj).invalidateOptionsMenu();
                break;
            case 12:
                tr2 tr2Var = (tr2) obj;
                Runnable runnable = tr2Var.b;
                if (runnable != null) {
                    runnable.run();
                    tr2Var.b = null;
                    break;
                }
                break;
            case 13:
                xr2.b((xr2) obj);
                break;
            case 14:
                es2 es2Var = (es2) obj;
                ArrayList arrayList = es2Var.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((View) obj2).invalidate();
                }
                es2Var.invalidateSelf();
                break;
            case 15:
                ((ns2) obj).invalidateSelf();
                break;
            case 16:
                os2 os2Var = (os2) obj;
                StringBuilder sb = new StringBuilder("emoji/compound/0_");
                os2Var.getClass();
                sb.append(os2Var.a);
                sb.append("_");
                String l = mk9.l(sb, os2Var.b ? 1 : 0, ".png");
                HashMap hashMap = uw3.a;
                try {
                    int i2 = hm.p > 1.0f ? 1 : 2;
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
                            fd4.g(th, true);
                            bitmap2 = bitmap;
                            if (bitmap2 != null) {
                            }
                            os2.f.remove(Integer.valueOf(os2Var.c));
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bitmap = null;
                    }
                    bitmap2 = bitmap;
                } catch (Throwable th3) {
                    if (f21.a) {
                        fd4.e("Error loading emoji", th3);
                    }
                }
                if (bitmap2 != null) {
                    os2.e.put(os2Var.c, bitmap2);
                    qn3 qn3Var = uw3.l;
                    hm.r(qn3Var);
                    hm.c3(qn3Var);
                }
                os2.f.remove(Integer.valueOf(os2Var.c));
            case 17:
                ((c40) obj).o(true);
                break;
            case 18:
                ((tx2) obj).a.d();
                break;
            case 19:
                hz2 hz2Var = (hz2) obj;
                long j = hz2Var.b;
                if (j > 0) {
                    long j2 = j - 1;
                    hz2Var.b = j2;
                    hz2Var.a.o(j2);
                }
                if (hz2Var.b <= 0) {
                    hz2Var.c = false;
                }
                if (hz2Var.c) {
                    hm.d3(hz2Var.d, 1000L);
                    break;
                }
                break;
            case 20:
                ((xz2) obj).Y1.O(true);
                break;
            case 21:
                n23 n23Var = ((m23) obj).c;
                TLRPC.Peer peer = n23Var.Y1;
                e eVar = n23Var.a2;
                e33 e33Var = new e33(eVar, peer, n23Var.b2, n23Var.T1.size() > 1, n23Var.S1);
                if (eVar.getParentActivity() == null) {
                    e33Var.show();
                    break;
                } else {
                    eVar.showDialog(e33Var);
                    break;
                }
            case 22:
                ((v33) obj).e().a(new pw4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            case 23:
                x43 x43Var = (x43) obj;
                l54 l54Var = x43Var.b.J;
                if (l54Var != null) {
                    l54Var.b();
                }
                x43Var.b.k();
                break;
            case 24:
                ((ValueAnimator) obj).start();
                break;
            case 25:
                e eVar2 = ((h63) obj).h2.s;
                if (!(eVar2 instanceof zv1)) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new jn8(eVar2, 11, false));
                        break;
                    }
                } else {
                    eVar2.showDialog(new jn8(eVar2, 11, false));
                    break;
                }
                break;
            case 26:
                mb3 mb3Var = (mb3) obj;
                uk Q2 = mb3Var.Q();
                mb3Var.V(Q2, 1028, new ib3(Q2, (byte) 9));
                mb3Var.f.d();
                break;
            case 27:
                rb3 rb3Var = (rb3) obj;
                if (rb3Var.d0 >= 300000) {
                    rb3Var.n.z();
                    rb3Var.d0 = 0L;
                    break;
                }
                break;
            case 28:
                dc3 dc3Var = (dc3) obj;
                if (!dc3Var.c) {
                    rs3 rs3Var = dc3Var.b;
                    if (rs3Var != null) {
                        rs3Var.c(dc3Var.a);
                    }
                    dc3Var.d.y.remove(dc3Var);
                    dc3Var.c = true;
                    break;
                }
                break;
            default:
                ((bc3) obj).c(null);
                break;
        }
    }
}
