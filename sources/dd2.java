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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class dd2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dd2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0141  */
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
                id2 id2Var = ((ed2) obj).a;
                id2Var.e.setImageDrawable(id2Var.r);
                id2Var.g0.o(R.drawable.msg_addphoto, uo6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = id2Var.H0;
                if (user != null) {
                    user.photo = null;
                    id2Var.getMessagesController().o4(id2Var.H0, true, false);
                }
                id2Var.T0 = true;
                if (id2Var.W0 == null) {
                    id2Var.W0 = new vi9(R.raw.camera_outline, cn.M(50.0f), cn.M(50.0f), false, null);
                }
                id2Var.g0.e.setTranslationX(-cn.M(8.0f));
                id2Var.g0.e.setAnimation(id2Var.W0);
                break;
            case 1:
                wf2 wf2Var = ((lg2) obj).e;
                if (wf2Var != null) {
                    wf2Var.j();
                    break;
                }
                break;
            case 2:
                ((vg2) obj).q();
                break;
            case 3:
                ((rh2) obj).setVisibility(8);
                break;
            case 4:
                hi2 hi2Var = (hi2) ((bw6) obj).a;
                gi2 gi2Var = hi2Var.b;
                if (gi2Var != null) {
                    gi2Var.a(true);
                }
                hi2Var.a.R5(true);
                break;
            case 5:
                ((hg) obj).a(0);
                break;
            case 6:
                sk2 sk2Var = (sk2) obj;
                jtc jtcVar = sk2Var.Y1;
                if (jtcVar != null) {
                    jtcVar.O(true);
                }
                sk2Var.U0(true);
                break;
            case 7:
                bl2 bl2Var = (bl2) ((wvd) obj).b;
                bl2Var.c.j3.O(true);
                bl2Var.n0();
                break;
            case 8:
                ((sl2) obj).invalidateSelf();
                break;
            case 9:
                ((nn2) obj).dismiss();
                break;
            case 10:
                ((yp2) obj).g = -1L;
                break;
            case 11:
                ((aq2) obj).a();
                break;
            case 12:
                ((iu2) obj).a();
                break;
            case 13:
                ((gv2) obj).invalidateOptionsMenu();
                break;
            case 14:
                ev2 ev2Var = (ev2) obj;
                Runnable runnable = ev2Var.b;
                if (runnable != null) {
                    runnable.run();
                    ev2Var.b = null;
                    break;
                }
                break;
            case 15:
                iv2.b((iv2) obj);
                break;
            case 16:
                pv2 pv2Var = (pv2) obj;
                ArrayList arrayList = pv2Var.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((View) obj2).invalidate();
                }
                pv2Var.invalidateSelf();
                break;
            case 17:
                ((ew2) obj).invalidateSelf();
                break;
            case 18:
                fw2 fw2Var = (fw2) obj;
                StringBuilder sb = new StringBuilder("emoji/compound/0_");
                fw2Var.getClass();
                sb.append(fw2Var.a);
                sb.append("_");
                String j = bxb.j(sb, fw2Var.b ? 1 : 0, ".png");
                HashMap hashMap = s24.a;
                try {
                    int i2 = cn.p > 1.0f ? 1 : 2;
                    try {
                        InputStream open = a.b.getAssets().open(j);
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = false;
                        options.inSampleSize = i2;
                        bitmap = BitmapFactory.decodeStream(open, null, options);
                        try {
                            open.close();
                        } catch (Throwable th) {
                            th = th;
                            rk4.g(th, true);
                            bitmap2 = bitmap;
                            if (bitmap2 != null) {
                            }
                            fw2.f.remove(Integer.valueOf(fw2Var.c));
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bitmap = null;
                    }
                    bitmap2 = bitmap;
                } catch (Throwable th3) {
                    if (e41.a) {
                        rk4.e("Error loading emoji", th3);
                    }
                }
                if (bitmap2 != null) {
                    fw2.e.put(fw2Var.c, bitmap2);
                    vs3 vs3Var = s24.l;
                    cn.r(vs3Var);
                    cn.g3(vs3Var);
                }
                fw2.f.remove(Integer.valueOf(fw2Var.c));
            case 19:
                ((u50) obj).o(true);
                break;
            case 20:
                ((j13) obj).a.d();
                break;
            case 21:
                x23 x23Var = (x23) obj;
                long j2 = x23Var.b;
                if (j2 > 0) {
                    long j3 = j2 - 1;
                    x23Var.b = j3;
                    x23Var.a.l(j3);
                }
                if (x23Var.b <= 0) {
                    x23Var.c = false;
                }
                if (x23Var.c) {
                    cn.h3(x23Var.d, 1000L);
                    break;
                }
                break;
            case 22:
                ((n33) obj).X1.O(true);
                break;
            case 23:
                f63 f63Var = ((e63) obj).c;
                TLRPC.Peer peer = f63Var.X1;
                e eVar = f63Var.Z1;
                w63 w63Var = new w63(eVar, peer, f63Var.a2, f63Var.S1.size() > 1, f63Var.R1);
                if (eVar.getParentActivity() == null) {
                    w63Var.show();
                    break;
                } else {
                    eVar.showDialog(w63Var);
                    break;
                }
            case 24:
                ((o73) obj).e().b(new t45("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            case 25:
                q83 q83Var = (q83) obj;
                gb4 gb4Var = q83Var.b.M;
                if (gb4Var != null) {
                    gb4Var.b();
                }
                q83Var.b.k();
                break;
            case 26:
                ((ValueAnimator) obj).start();
                break;
            case 27:
                e eVar2 = ((aa3) obj).k2.s;
                if (!(eVar2 instanceof wx1)) {
                    e R = LaunchActivity.R();
                    if (R != null) {
                        R.showDialog(new a19(eVar2, 11, false));
                        break;
                    }
                } else {
                    eVar2.showDialog(new a19(eVar2, 11, false));
                    break;
                }
                break;
            case 28:
                lf3 lf3Var = (lf3) obj;
                pl Q = lf3Var.Q();
                lf3Var.V(Q, 1028, new hf3(Q));
                lf3Var.f.d();
                break;
            default:
                uf3 uf3Var = (uf3) obj;
                if (uf3Var.d0 >= 300000) {
                    uf3Var.n.z();
                    uf3Var.d0 = 0L;
                    break;
                }
                break;
        }
    }
}
