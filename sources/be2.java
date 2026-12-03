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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class be2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ be2(Object obj, byte b) {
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
                ((de2) obj).j();
                break;
            case 1:
                ((we2) obj).setVisibility(8);
                break;
            case 2:
                mf2 mf2Var = (mf2) ((ks9) obj).b;
                lf2 lf2Var = mf2Var.b;
                if (lf2Var != null) {
                    lf2Var.a(true);
                }
                mf2Var.a.L5(true);
                break;
            case 3:
                ((se) obj).a(0);
                break;
            case 4:
                th2 th2Var = (th2) obj;
                kfc kfcVar = th2Var.V1;
                if (kfcVar != null) {
                    kfcVar.O(true);
                }
                th2Var.T0(true);
                break;
            case 5:
                bi2 bi2Var = (bi2) ((uu2) obj).a;
                bi2Var.c.g3.O(true);
                bi2Var.g0();
                break;
            case 6:
                ((ti2) obj).invalidateSelf();
                break;
            case 7:
                ((ok2) obj).dismiss();
                break;
            case 8:
                ((an2) obj).g = -1L;
                break;
            case 9:
                ((cn2) obj).a();
                break;
            case 10:
                ((hr2) obj).a();
                break;
            case 11:
                ((fs2) obj).invalidateOptionsMenu();
                break;
            case 12:
                ds2 ds2Var = (ds2) obj;
                Runnable runnable = ds2Var.b;
                if (runnable != null) {
                    runnable.run();
                    ds2Var.b = null;
                    break;
                }
                break;
            case 13:
                hs2.b((hs2) obj);
                break;
            case 14:
                os2 os2Var = (os2) obj;
                ArrayList arrayList = os2Var.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((View) obj2).invalidate();
                }
                os2Var.invalidateSelf();
                break;
            case 15:
                ((ct2) obj).invalidateSelf();
                break;
            case 16:
                dt2 dt2Var = (dt2) obj;
                StringBuilder sb = new StringBuilder("emoji/compound/0_");
                dt2Var.getClass();
                sb.append(dt2Var.a);
                sb.append("_");
                String l = cn9.l(sb, dt2Var.b ? 1 : 0, ".png");
                HashMap hashMap = sx3.a;
                try {
                    int i2 = ol.p > 1.0f ? 1 : 2;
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
                            ue4.g(th, true);
                            bitmap2 = bitmap;
                            if (bitmap2 != null) {
                            }
                            dt2.f.remove(Integer.valueOf(dt2Var.c));
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bitmap = null;
                    }
                    bitmap2 = bitmap;
                } catch (Throwable th3) {
                    if (d21.a) {
                        ue4.e("Error loading emoji", th3);
                    }
                }
                if (bitmap2 != null) {
                    dt2.e.put(dt2Var.c, bitmap2);
                    go3 go3Var = sx3.l;
                    ol.r(go3Var);
                    ol.d3(go3Var);
                }
                dt2.f.remove(Integer.valueOf(dt2Var.c));
            case 17:
                ((z30) obj).o(true);
                break;
            case 18:
                ((ky2) obj).a.d();
                break;
            case 19:
                yz2 yz2Var = (yz2) obj;
                long j = yz2Var.b;
                if (j > 0) {
                    long j2 = j - 1;
                    yz2Var.b = j2;
                    yz2Var.a.k(j2);
                }
                if (yz2Var.b <= 0) {
                    yz2Var.c = false;
                }
                if (yz2Var.c) {
                    ol.e3(yz2Var.d, 1000L);
                    break;
                }
                break;
            case 20:
                ((o03) obj).U1.O(true);
                break;
            case 21:
                e33 e33Var = ((d33) obj).c;
                TLRPC.Peer peer = e33Var.U1;
                e eVar = e33Var.W1;
                v33 v33Var = new v33(eVar, peer, e33Var.X1, e33Var.P1.size() > 1, e33Var.O1);
                if (eVar.getParentActivity() == null) {
                    v33Var.show();
                    break;
                } else {
                    eVar.showDialog(v33Var);
                    break;
                }
            case 22:
                ((m43) obj).e().a(new fy4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            case 23:
                p53 p53Var = (p53) obj;
                i64 i64Var = p53Var.b.J;
                if (i64Var != null) {
                    i64Var.b();
                }
                p53Var.b.k();
                break;
            case 24:
                ((ValueAnimator) obj).start();
                break;
            case 25:
                e eVar2 = ((z63) obj).h2.s;
                if (!(eVar2 instanceof bw1)) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new cq8(eVar2, 11, false));
                        break;
                    }
                } else {
                    eVar2.showDialog(new cq8(eVar2, 11, false));
                    break;
                }
                break;
            case 26:
                dc3 dc3Var = (dc3) obj;
                bk Q2 = dc3Var.Q();
                dc3Var.V(Q2, 1028, new zb3(Q2, (byte) 9));
                dc3Var.f.d();
                break;
            case 27:
                ic3 ic3Var = (ic3) obj;
                if (ic3Var.d0 >= 300000) {
                    ic3Var.n.z();
                    ic3Var.d0 = 0L;
                    break;
                }
                break;
            case 28:
                uc3 uc3Var = (uc3) obj;
                if (!uc3Var.c) {
                    kt3 kt3Var = uc3Var.b;
                    if (kt3Var != null) {
                        kt3Var.c(uc3Var.a);
                    }
                    uc3Var.d.y.remove(uc3Var);
                    uc3Var.c = true;
                    break;
                }
                break;
            default:
                ((sc3) obj).c(null);
                break;
        }
    }
}
