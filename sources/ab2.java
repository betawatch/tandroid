// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ab2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ab2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0143  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Bitmap bitmap;
        InputStream open;
        byte b = this.a;
        Bitmap bitmap2 = null;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                eb2 eb2Var = ((bb2) obj).a;
                eb2Var.e.setImageDrawable(eb2Var.r);
                eb2Var.c0.o(R.drawable.msg_addphoto, kh6.M0(2131752170, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = eb2Var.D0;
                if (user != null) {
                    user.photo = null;
                    eb2Var.getMessagesController().j4(eb2Var.D0, true, false);
                }
                eb2Var.P0 = true;
                if (eb2Var.S0 == null) {
                    eb2Var.S0 = new ia9(R.raw.camera_outline, bm.M(50.0f), bm.M(50.0f), false, null);
                }
                eb2Var.c0.e.setTranslationX(-bm.M(8.0f));
                eb2Var.c0.e.setAnimation(eb2Var.S0);
                break;
            case 1:
                pd2 pd2Var = ((de2) obj).e;
                if (pd2Var != null) {
                    pd2Var.g();
                    break;
                }
                break;
            case 2:
                ((me2) obj).l();
                break;
            case 3:
                ((ff2) obj).setVisibility(8);
                break;
            case 4:
                vf2 vf2Var = (vf2) ((fid) obj).b;
                uf2 uf2Var = vf2Var.b;
                if (uf2Var != null) {
                    uf2Var.a(true);
                }
                vf2Var.a.L5(true);
                break;
            case 5:
                ((ff) obj).a(0);
                break;
            case 6:
                ci2 ci2Var = (ci2) obj;
                bic bicVar = ci2Var.V1;
                if (bicVar != null) {
                    bicVar.O(true);
                }
                ci2Var.T0(true);
                break;
            case 7:
                ki2 ki2Var = (ki2) ((xu9) obj).b;
                ki2Var.c.h3.O(true);
                ki2Var.g0();
                break;
            case 8:
                ((cj2) obj).invalidateSelf();
                break;
            case 9:
                ((xk2) obj).dismiss();
                break;
            case 10:
                ((jn2) obj).g = -1L;
                break;
            case 11:
                ((ln2) obj).a();
                break;
            case 12:
                ((rr2) obj).a();
                break;
            case 13:
                ((ps2) obj).invalidateOptionsMenu();
                break;
            case 14:
                ns2 ns2Var = (ns2) obj;
                Runnable runnable = ns2Var.b;
                if (runnable != null) {
                    runnable.run();
                    ns2Var.b = null;
                    break;
                }
                break;
            case 15:
                rs2.b((rs2) obj);
                break;
            case 16:
                ys2 ys2Var = (ys2) obj;
                ArrayList arrayList = ys2Var.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((View) obj2).invalidate();
                }
                ys2Var.invalidateSelf();
                break;
            case 17:
                ((mt2) obj).invalidateSelf();
                break;
            case 18:
                nt2 nt2Var = (nt2) obj;
                StringBuilder sb = new StringBuilder("emoji/compound/0_");
                nt2Var.getClass();
                sb.append(nt2Var.a);
                sb.append("_");
                String l = op9.l(sb, nt2Var.b ? 1 : 0, ".png");
                HashMap hashMap = dy3.a;
                try {
                    int i2 = bm.p > 1.0f ? 1 : 2;
                    try {
                        open = a.b.getAssets().open(l);
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = false;
                        options.inSampleSize = i2;
                        bitmap = BitmapFactory.decodeStream(open, null, options);
                    } catch (Throwable th) {
                        th = th;
                        bitmap = null;
                    }
                } catch (Throwable th2) {
                    if (o21.a) {
                        mf4.e("Error loading emoji", th2);
                    }
                }
                try {
                    open.close();
                } catch (Throwable th3) {
                    th = th3;
                    mf4.g(th, true);
                    bitmap2 = bitmap;
                    if (bitmap2 != null) {
                    }
                    nt2.f.remove(Integer.valueOf(nt2Var.c));
                    return;
                }
                bitmap2 = bitmap;
                if (bitmap2 != null) {
                    nt2.e.put(nt2Var.c, bitmap2);
                    qo3 qo3Var = dy3.l;
                    bm.r(qo3Var);
                    bm.f3(qo3Var);
                }
                nt2.f.remove(Integer.valueOf(nt2Var.c));
            case 19:
                ((k40) obj).o(true);
                break;
            case 20:
                ((uy2) obj).a.d();
                break;
            case 21:
                i03 i03Var = (i03) obj;
                long j = i03Var.b;
                if (j > 0) {
                    long j2 = j - 1;
                    i03Var.b = j2;
                    i03Var.a.k(j2);
                }
                if (i03Var.b <= 0) {
                    i03Var.c = false;
                }
                if (i03Var.c) {
                    bm.g3(i03Var.d, 1000L);
                    break;
                }
                break;
            case 22:
                ((y03) obj).U1.O(true);
                break;
            case 23:
                p33 p33Var = ((o33) obj).c;
                TLRPC.Peer peer = p33Var.U1;
                e eVar = p33Var.W1;
                g43 g43Var = new g43(eVar, peer, p33Var.X1, p33Var.P1.size() > 1, p33Var.O1);
                if (eVar.getParentActivity() == null) {
                    g43Var.show();
                    break;
                } else {
                    eVar.showDialog(g43Var);
                    break;
                }
            case 24:
                ((w43) obj).e().F(new zy4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            case 25:
                z53 z53Var = (z53) obj;
                q64 q64Var = z53Var.b.J;
                if (q64Var != null) {
                    q64Var.b();
                }
                z53Var.b.k();
                break;
            case 26:
                ((ValueAnimator) obj).start();
                break;
            case 27:
                e eVar2 = ((j73) obj).h2.s;
                if (!(eVar2 instanceof kw1)) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new ys8(eVar2, 11, false));
                        break;
                    }
                } else {
                    eVar2.showDialog(new ys8(eVar2, 11, false));
                    break;
                }
                break;
            case 28:
                nc3 nc3Var = (nc3) obj;
                ok Q2 = nc3Var.Q();
                nc3Var.V(Q2, 1028, new jc3(Q2, (byte) 9));
                nc3Var.f.d();
                break;
            default:
                sc3 sc3Var = (sc3) obj;
                if (sc3Var.d0 >= 300000) {
                    sc3Var.n.E();
                    sc3Var.d0 = 0L;
                    break;
                }
                break;
        }
    }
}
