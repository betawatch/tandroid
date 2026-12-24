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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mg2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x015a  */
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
                xf2 xf2Var = ((ng2) obj).e;
                if (xf2Var != null) {
                    xf2Var.j();
                    break;
                }
                break;
            case 1:
                ((xg2) obj).q();
                break;
            case 2:
                ((th2) obj).setVisibility(8);
                break;
            case 3:
                ji2 ji2Var = (ji2) ((ew6) obj).a;
                ii2 ii2Var = ji2Var.b;
                if (ii2Var != null) {
                    ii2Var.a(true);
                }
                ji2Var.a.R5(true);
                break;
            case 4:
                ((hg) obj).a(0);
                break;
            case 5:
                uk2 uk2Var = (uk2) obj;
                suc sucVar = uk2Var.Y1;
                if (sucVar != null) {
                    sucVar.O(true);
                }
                uk2Var.U0(true);
                break;
            case 6:
                dl2 dl2Var = (dl2) ((fxd) obj).b;
                dl2Var.c.j3.O(true);
                dl2Var.n0();
                break;
            case 7:
                ((ul2) obj).invalidateSelf();
                break;
            case 8:
                ((pn2) obj).dismiss();
                break;
            case 9:
                ((aq2) obj).g = -1L;
                break;
            case 10:
                ((cq2) obj).a();
                break;
            case 11:
                ((ku2) obj).a();
                break;
            case 12:
                ((iv2) obj).invalidateOptionsMenu();
                break;
            case 13:
                gv2 gv2Var = (gv2) obj;
                Runnable runnable = gv2Var.b;
                if (runnable != null) {
                    runnable.run();
                    gv2Var.b = null;
                    break;
                }
                break;
            case 14:
                kv2.b((kv2) obj);
                break;
            case 15:
                rv2 rv2Var = (rv2) obj;
                ArrayList arrayList = rv2Var.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((View) obj2).invalidate();
                }
                rv2Var.invalidateSelf();
                break;
            case 16:
                ((gw2) obj).invalidateSelf();
                break;
            case 17:
                hw2 hw2Var = (hw2) obj;
                StringBuilder sb = new StringBuilder("emoji/compound/0_");
                hw2Var.getClass();
                sb.append(hw2Var.a);
                sb.append("_");
                String i2 = xyb.i(sb, hw2Var.b ? 1 : 0, ".png");
                HashMap hashMap = u24.a;
                try {
                    int i3 = cn.p > 1.0f ? 1 : 2;
                    try {
                        InputStream open = a.b.getAssets().open(i2);
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = false;
                        options.inSampleSize = i3;
                        bitmap = BitmapFactory.decodeStream(open, null, options);
                        try {
                            open.close();
                        } catch (Throwable th) {
                            th = th;
                            tk4.g(th, true);
                            bitmap2 = bitmap;
                            if (bitmap2 != null) {
                            }
                            hw2.f.remove(Integer.valueOf(hw2Var.c));
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bitmap = null;
                    }
                    bitmap2 = bitmap;
                } catch (Throwable th3) {
                    if (g41.a) {
                        tk4.e("Error loading emoji", th3);
                    }
                }
                if (bitmap2 != null) {
                    hw2.e.put(hw2Var.c, bitmap2);
                    xs3 xs3Var = u24.l;
                    cn.r(xs3Var);
                    cn.g3(xs3Var);
                }
                hw2.f.remove(Integer.valueOf(hw2Var.c));
            case 18:
                ((u50) obj).o(true);
                break;
            case 19:
                ((l13) obj).a.d();
                break;
            case 20:
                z23 z23Var = (z23) obj;
                long j = z23Var.b;
                if (j > 0) {
                    long j2 = j - 1;
                    z23Var.b = j2;
                    z23Var.a.l(j2);
                }
                if (z23Var.b <= 0) {
                    z23Var.c = false;
                }
                if (z23Var.c) {
                    cn.h3(z23Var.d, 1000L);
                    break;
                }
                break;
            case 21:
                ((p33) obj).X1.O(true);
                break;
            case 22:
                h63 h63Var = ((g63) obj).c;
                TLRPC.Peer peer = h63Var.X1;
                e eVar = h63Var.Z1;
                y63 y63Var = new y63(eVar, peer, h63Var.a2, h63Var.S1.size() > 1, h63Var.R1);
                if (eVar.getParentActivity() == null) {
                    y63Var.show();
                    break;
                } else {
                    eVar.showDialog(y63Var);
                    break;
                }
            case 23:
                ((q73) obj).e().b(new v45("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            case 24:
                s83 s83Var = (s83) obj;
                ib4 ib4Var = s83Var.b.M;
                if (ib4Var != null) {
                    ib4Var.b();
                }
                s83Var.b.k();
                break;
            case 25:
                ((ValueAnimator) obj).start();
                break;
            case 26:
                e eVar2 = ((ca3) obj).k2.s;
                if (!(eVar2 instanceof yx1)) {
                    e R = LaunchActivity.R();
                    if (R != null) {
                        R.showDialog(new z19(eVar2, 11, false));
                        break;
                    }
                } else {
                    eVar2.showDialog(new z19(eVar2, 11, false));
                    break;
                }
                break;
            case 27:
                nf3 nf3Var = (nf3) obj;
                pl Q = nf3Var.Q();
                nf3Var.V(Q, 1028, new jf3(Q));
                nf3Var.f.d();
                break;
            case 28:
                wf3 wf3Var = (wf3) obj;
                if (wf3Var.d0 >= 300000) {
                    wf3Var.n.z();
                    wf3Var.d0 = 0L;
                    break;
                }
                break;
            default:
                jg3 jg3Var = (jg3) obj;
                if (!jg3Var.c) {
                    fy3 fy3Var = jg3Var.b;
                    if (fy3Var != null) {
                        fy3Var.c(jg3Var.a);
                    }
                    jg3Var.d.y.remove(jg3Var);
                    jg3Var.c = true;
                    break;
                }
                break;
        }
    }
}
