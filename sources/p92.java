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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class p92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p92(Object obj, byte b) {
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
                u92 u92Var = ((q92) obj).a;
                u92Var.e.setImageDrawable(u92Var.r);
                u92Var.g0.o(R.drawable.msg_addphoto, rf6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
                s8d s8dVar = u92Var.H0;
                if (s8dVar != null) {
                    s8dVar.photo = null;
                    u92Var.getMessagesController().n4(u92Var.H0, true, false);
                }
                u92Var.T0 = true;
                if (u92Var.W0 == null) {
                    u92Var.W0 = new a79(R.raw.camera_outline, pm.M(50.0f), pm.M(50.0f), false, null);
                }
                u92Var.g0.e.setTranslationX(-pm.M(8.0f));
                u92Var.g0.e.setAnimation(u92Var.W0);
                break;
            case 1:
                ac2 ac2Var = ((oc2) obj).e;
                if (ac2Var != null) {
                    ac2Var.m();
                    break;
                }
                break;
            case 2:
                ((xc2) obj).A();
                break;
            case 3:
                ((sd2) obj).setVisibility(8);
                break;
            case 4:
                ie2 ie2Var = (ie2) ((dig) obj).a;
                he2 he2Var = ie2Var.b;
                if (he2Var != null) {
                    he2Var.a(true);
                }
                ie2Var.a.S5(true);
                break;
            case 5:
                ((wf) obj).a(0);
                break;
            case 6:
                mg2 mg2Var = (mg2) obj;
                kgf kgfVar = mg2Var.Y1;
                if (kgfVar != null) {
                    kgfVar.O(true);
                }
                mg2Var.U0(true);
                break;
            case 7:
                vg2 vg2Var = (vg2) ((tm6) obj).b;
                vg2Var.c.j3.O(true);
                vg2Var.n0();
                break;
            case 8:
                ((mh2) obj).invalidateSelf();
                break;
            case 9:
                ((gj2) obj).dismiss();
                break;
            case 10:
                ((ql2) obj).g = -1L;
                break;
            case 11:
                ((sl2) obj).a();
                break;
            case 12:
                ((yp2) obj).a();
                break;
            case 13:
                ((wq2) obj).invalidateOptionsMenu();
                break;
            case 14:
                uq2 uq2Var = (uq2) obj;
                Runnable runnable = uq2Var.b;
                if (runnable != null) {
                    runnable.run();
                    uq2Var.b = null;
                    break;
                }
                break;
            case 15:
                yq2.b((yq2) obj);
                break;
            case 16:
                fr2 fr2Var = (fr2) obj;
                ArrayList arrayList = fr2Var.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((View) obj2).invalidate();
                }
                fr2Var.invalidateSelf();
                break;
            case 17:
                ((ur2) obj).invalidateSelf();
                break;
            case 18:
                vr2 vr2Var = (vr2) obj;
                StringBuilder sb = new StringBuilder("emoji/compound/0_");
                vr2Var.getClass();
                sb.append(vr2Var.a);
                sb.append("_");
                String l = loa.l(sb, vr2Var.b ? 1 : 0, ".png");
                HashMap hashMap = wx3.a;
                try {
                    int i2 = pm.p > 1.0f ? 1 : 2;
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
                    if (n21.a) {
                        qe4.e("Error loading emoji", th2);
                    }
                }
                try {
                    open.close();
                } catch (Throwable th3) {
                    th = th3;
                    qe4.g(th, true);
                    bitmap2 = bitmap;
                    if (bitmap2 != null) {
                    }
                    vr2.f.remove(Integer.valueOf(vr2Var.c));
                    return;
                }
                bitmap2 = bitmap;
                if (bitmap2 != null) {
                    vr2.e.put(vr2Var.c, bitmap2);
                    hp3 hp3Var = wx3.l;
                    pm.r(hp3Var);
                    pm.h3(hp3Var);
                }
                vr2.f.remove(Integer.valueOf(vr2Var.c));
            case 19:
                ((y40) obj).o(true);
                break;
            case 20:
                ((ww2) obj).a.d();
                break;
            case 21:
                jy2 jy2Var = (jy2) obj;
                long j = jy2Var.b;
                if (j > 0) {
                    long j2 = j - 1;
                    jy2Var.b = j2;
                    jy2Var.a.l(j2);
                }
                if (jy2Var.b <= 0) {
                    jy2Var.c = false;
                }
                if (jy2Var.c) {
                    pm.i3(jy2Var.d, 1000L);
                    break;
                }
                break;
            case 22:
                ((zy2) obj).X1.O(true);
                break;
            case 23:
                p13 p13Var = (p13) ((xc) obj).d;
                bnc bncVar = p13Var.X1;
                e eVar = p13Var.Z1;
                g23 g23Var = new g23(eVar, bncVar, p13Var.a2, p13Var.S1.size() > 1, p13Var.R1);
                if (eVar.getParentActivity() == null) {
                    g23Var.show();
                    break;
                } else {
                    eVar.showDialog(g23Var);
                    break;
                }
            case 24:
                ((w23) obj).e().f(new ay4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            case 25:
                z33 z33Var = (z33) obj;
                o54 o54Var = z33Var.b.M;
                if (o54Var != null) {
                    o54Var.b();
                }
                z33Var.b.k();
                break;
            case 26:
                ((ValueAnimator) obj).start();
                break;
            case 27:
                e eVar2 = ((j53) obj).k2.s;
                if (!(eVar2 instanceof wu1)) {
                    e R = LaunchActivity.R();
                    if (R != null) {
                        R.showDialog(new gq8(eVar2, 11, false));
                        break;
                    }
                } else {
                    eVar2.showDialog(new gq8(eVar2, 11, false));
                    break;
                }
                break;
            case 28:
                ua3 ua3Var = (ua3) obj;
                cl Q = ua3Var.Q();
                ua3Var.V(Q, 1028, new qa3(Q));
                ua3Var.f.d();
                break;
            default:
                db3 db3Var = (db3) obj;
                if (db3Var.d0 >= 300000) {
                    db3Var.n.E();
                    db3Var.d0 = 0L;
                    break;
                }
                break;
        }
    }
}
