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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ce2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ce2(Object obj, byte b) {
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
                ((ee2) obj).j();
                break;
            case 1:
                ((xe2) obj).setVisibility(8);
                break;
            case 2:
                nf2 nf2Var = (nf2) ((ls9) obj).b;
                mf2 mf2Var = nf2Var.b;
                if (mf2Var != null) {
                    mf2Var.a(true);
                }
                nf2Var.a.L5(true);
                break;
            case 3:
                ((te) obj).a(0);
                break;
            case 4:
                uh2 uh2Var = (uh2) obj;
                lfc lfcVar = uh2Var.V1;
                if (lfcVar != null) {
                    lfcVar.O(true);
                }
                uh2Var.T0(true);
                break;
            case 5:
                ci2 ci2Var = (ci2) ((vu2) obj).a;
                ci2Var.c.g3.O(true);
                ci2Var.g0();
                break;
            case 6:
                ((ui2) obj).invalidateSelf();
                break;
            case 7:
                ((pk2) obj).dismiss();
                break;
            case 8:
                ((bn2) obj).g = -1L;
                break;
            case 9:
                ((dn2) obj).a();
                break;
            case 10:
                ((ir2) obj).a();
                break;
            case 11:
                ((gs2) obj).invalidateOptionsMenu();
                break;
            case 12:
                es2 es2Var = (es2) obj;
                Runnable runnable = es2Var.b;
                if (runnable != null) {
                    runnable.run();
                    es2Var.b = null;
                    break;
                }
                break;
            case 13:
                is2.b((is2) obj);
                break;
            case 14:
                ps2 ps2Var = (ps2) obj;
                ArrayList arrayList = ps2Var.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((View) obj2).invalidate();
                }
                ps2Var.invalidateSelf();
                break;
            case 15:
                ((dt2) obj).invalidateSelf();
                break;
            case 16:
                et2 et2Var = (et2) obj;
                StringBuilder sb = new StringBuilder("emoji/compound/0_");
                et2Var.getClass();
                sb.append(et2Var.a);
                sb.append("_");
                String k = ep9.k(sb, et2Var.b ? 1 : 0, ".png");
                HashMap hashMap = tx3.a;
                try {
                    int i2 = pl.p > 1.0f ? 1 : 2;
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
                            ve4.g(th, true);
                            bitmap2 = bitmap;
                            if (bitmap2 != null) {
                            }
                            et2.f.remove(Integer.valueOf(et2Var.c));
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bitmap = null;
                    }
                    bitmap2 = bitmap;
                } catch (Throwable th3) {
                    if (e21.a) {
                        ve4.e("Error loading emoji", th3);
                    }
                }
                if (bitmap2 != null) {
                    et2.e.put(et2Var.c, bitmap2);
                    ho3 ho3Var = tx3.l;
                    pl.r(ho3Var);
                    pl.e3(ho3Var);
                }
                et2.f.remove(Integer.valueOf(et2Var.c));
            case 17:
                ((a40) obj).o(true);
                break;
            case 18:
                ((ly2) obj).a.d();
                break;
            case 19:
                zz2 zz2Var = (zz2) obj;
                long j = zz2Var.b;
                if (j > 0) {
                    long j2 = j - 1;
                    zz2Var.b = j2;
                    zz2Var.a.k(j2);
                }
                if (zz2Var.b <= 0) {
                    zz2Var.c = false;
                }
                if (zz2Var.c) {
                    pl.f3(zz2Var.d, 1000L);
                    break;
                }
                break;
            case 20:
                ((p03) obj).U1.O(true);
                break;
            case 21:
                f33 f33Var = ((e33) obj).c;
                TLRPC.Peer peer = f33Var.U1;
                e eVar = f33Var.W1;
                w33 w33Var = new w33(eVar, peer, f33Var.X1, f33Var.P1.size() > 1, f33Var.O1);
                if (eVar.getParentActivity() == null) {
                    w33Var.show();
                    break;
                } else {
                    eVar.showDialog(w33Var);
                    break;
                }
            case 22:
                ((n43) obj).e().a(new hy4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            case 23:
                q53 q53Var = (q53) obj;
                j64 j64Var = q53Var.b.J;
                if (j64Var != null) {
                    j64Var.b();
                }
                q53Var.b.k();
                break;
            case 24:
                ((ValueAnimator) obj).start();
                break;
            case 25:
                e eVar2 = ((a73) obj).h2.s;
                if (!(eVar2 instanceof cw1)) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new dq8(eVar2, 11, false));
                        break;
                    }
                } else {
                    eVar2.showDialog(new dq8(eVar2, 11, false));
                    break;
                }
                break;
            case 26:
                ec3 ec3Var = (ec3) obj;
                ck Q2 = ec3Var.Q();
                ec3Var.V(Q2, 1028, new ac3(Q2, (byte) 9));
                ec3Var.f.d();
                break;
            case 27:
                jc3 jc3Var = (jc3) obj;
                if (jc3Var.d0 >= 300000) {
                    jc3Var.n.z();
                    jc3Var.d0 = 0L;
                    break;
                }
                break;
            case 28:
                vc3 vc3Var = (vc3) obj;
                if (!vc3Var.c) {
                    lt3 lt3Var = vc3Var.b;
                    if (lt3Var != null) {
                        lt3Var.c(vc3Var.a);
                    }
                    vc3Var.d.y.remove(vc3Var);
                    vc3Var.c = true;
                    break;
                }
                break;
            default:
                ((tc3) obj).c(null);
                break;
        }
    }
}
