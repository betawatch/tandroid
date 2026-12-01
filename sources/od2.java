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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class od2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ od2(Object obj, byte b) {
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
                ((qd2) obj).i();
                break;
            case 1:
                ((je2) obj).setVisibility(8);
                break;
            case 2:
                ze2 ze2Var = (ze2) ((tr9) obj).b;
                ye2 ye2Var = ze2Var.b;
                if (ye2Var != null) {
                    ye2Var.a(true);
                }
                ze2Var.a.K5(true);
                break;
            case 3:
                ((ke) obj).a(0);
                break;
            case 4:
                gh2 gh2Var = (gh2) obj;
                oec oecVar = gh2Var.V1;
                if (oecVar != null) {
                    oecVar.O(true);
                }
                gh2Var.T0(true);
                break;
            case 5:
                oh2 oh2Var = (oh2) ((m25) obj).a;
                oh2Var.c.g3.O(true);
                oh2Var.f0();
                break;
            case 6:
                ((gi2) obj).invalidateSelf();
                break;
            case 7:
                ((bk2) obj).dismiss();
                break;
            case 8:
                ((mm2) obj).g = -1L;
                break;
            case 9:
                ((om2) obj).a();
                break;
            case 10:
                ((uq2) obj).a();
                break;
            case 11:
                ((sr2) obj).invalidateOptionsMenu();
                break;
            case 12:
                qr2 qr2Var = (qr2) obj;
                Runnable runnable = qr2Var.b;
                if (runnable != null) {
                    runnable.run();
                    qr2Var.b = null;
                    break;
                }
                break;
            case 13:
                ur2.b((ur2) obj);
                break;
            case 14:
                bs2 bs2Var = (bs2) obj;
                ArrayList arrayList = bs2Var.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((View) obj2).invalidate();
                }
                bs2Var.invalidateSelf();
                break;
            case 15:
                ((ks2) obj).invalidateSelf();
                break;
            case 16:
                ls2 ls2Var = (ls2) obj;
                StringBuilder sb = new StringBuilder("emoji/compound/0_");
                ls2Var.getClass();
                sb.append(ls2Var.a);
                sb.append("_");
                String k = mm9.k(sb, ls2Var.b ? 1 : 0, ".png");
                HashMap hashMap = zw3.a;
                try {
                    int i2 = gl.p > 1.0f ? 1 : 2;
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
                            ae4.g(th, true);
                            bitmap2 = bitmap;
                            if (bitmap2 != null) {
                            }
                            ls2.f.remove(Integer.valueOf(ls2Var.c));
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bitmap = null;
                    }
                    bitmap2 = bitmap;
                } catch (Throwable th3) {
                    if (r11.a) {
                        ae4.e("Error loading emoji", th3);
                    }
                }
                if (bitmap2 != null) {
                    ls2.e.put(ls2Var.c, bitmap2);
                    pn3 pn3Var = zw3.l;
                    gl.r(pn3Var);
                    gl.d3(pn3Var);
                }
                ls2.f.remove(Integer.valueOf(ls2Var.c));
            case 17:
                ((m30) obj).o(true);
                break;
            case 18:
                ((rx2) obj).a.d();
                break;
            case 19:
                fz2 fz2Var = (fz2) obj;
                long j = fz2Var.b;
                if (j > 0) {
                    long j2 = j - 1;
                    fz2Var.b = j2;
                    fz2Var.a.m(j2);
                }
                if (fz2Var.b <= 0) {
                    fz2Var.c = false;
                }
                if (fz2Var.c) {
                    gl.e3(fz2Var.d, 1000L);
                    break;
                }
                break;
            case 20:
                ((vz2) obj).U1.O(true);
                break;
            case 21:
                l23 l23Var = ((k23) obj).c;
                TLRPC.Peer peer = l23Var.U1;
                e eVar = l23Var.W1;
                c33 c33Var = new c33(eVar, peer, l23Var.X1, l23Var.P1.size() > 1, l23Var.O1);
                if (eVar.getParentActivity() == null) {
                    c33Var.show();
                    break;
                } else {
                    eVar.showDialog(c33Var);
                    break;
                }
            case 22:
                ((t33) obj).e().a(new mx4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            case 23:
                w43 w43Var = (w43) obj;
                o54 o54Var = w43Var.b.J;
                if (o54Var != null) {
                    o54Var.b();
                }
                w43Var.b.k();
                break;
            case 24:
                ((ValueAnimator) obj).start();
                break;
            case 25:
                e eVar2 = ((g63) obj).h2.s;
                if (!(eVar2 instanceof ov1)) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new np8(eVar2, 11, false));
                        break;
                    }
                } else {
                    eVar2.showDialog(new np8(eVar2, 11, false));
                    break;
                }
                break;
            case 26:
                kb3 kb3Var = (kb3) obj;
                tj Q2 = kb3Var.Q();
                kb3Var.V(Q2, 1028, new gb3(Q2, (byte) 9));
                kb3Var.f.d();
                break;
            case 27:
                pb3 pb3Var = (pb3) obj;
                if (pb3Var.d0 >= 300000) {
                    pb3Var.n.y();
                    pb3Var.d0 = 0L;
                    break;
                }
                break;
            case 28:
                bc3 bc3Var = (bc3) obj;
                if (!bc3Var.c) {
                    rs3 rs3Var = bc3Var.b;
                    if (rs3Var != null) {
                        rs3Var.c(bc3Var.a);
                    }
                    bc3Var.d.y.remove(bc3Var);
                    bc3Var.c = true;
                    break;
                }
                break;
            default:
                ((zb3) obj).c(null);
                break;
        }
    }
}
