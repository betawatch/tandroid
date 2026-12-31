// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.URLSpan;
import android.util.SparseIntArray;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class u12 implements zjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u12(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // zjf
    public final Object a(Object obj) {
        hd1 hd1Var;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 4;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                z77 z77Var = (z77) obj;
                ((c22) obj2).g0 = z77Var;
                return Boolean.valueOf(MediaController.x().m0(zo6.t(z77Var), z77Var, 0L, true, null, 0L));
            case 1:
                qm8 qm8Var = (qm8) obj2;
                View view = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view);
                ijb c = lr3.c((ave.I.o() ? 3 : 6) * 0.12f, ave.Ac);
                c.s = true;
                c.l = ave.bf;
                imageReceiver.Y(tq5.p(o6g.b(qm8Var.b.geo, ws7.W4, ws7.x2, 15, Math.min(2, (int) Math.ceil(pm.p)))), null, null, null, new qj2(c), null, 0);
                view.addOnAttachStateChangeListener(new pm8(imageReceiver, (byte) 0));
                imageReceiver.o0(pm.M(14.0f));
                return new ac1(imageReceiver, view.getContext().getResources().getDrawable(R.drawable.map_pin).mutate(), r7, b3);
            case 2:
                return ((View) obj).getParent() != ((e65) obj2).c ? Boolean.FALSE : Boolean.valueOf(!kgf.K(r0.W(r1).f));
            case 3:
                Paint[] paintArr = ((wi5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                j26 j26Var = (j26) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    s12 s12Var = new s12(j26Var.getContext(), new hh1(j26Var), false, false, false, j26Var.v1);
                    s12Var.Y0(rf6.M0(2131754421, null));
                    s12Var.g3 = new nw3(j26Var, s12Var, r7, (byte) 13);
                    s12Var.setOnDismissListener(new j5((byte) 5));
                    s12Var.X0(1, false);
                    s12Var.u0();
                    MediaController.Q1 = true;
                    s12Var.s1.getClass();
                    ChatAttachAlertPhotoLayout.C0();
                    s12Var.show();
                } else if (num.intValue() == 6 && (hd1Var = j26Var.E1) != null) {
                    hd1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                dl6 dl6Var = (dl6) obj2;
                jxb jxbVar = (jxb) obj;
                if (jxbVar == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(jxbVar.text)) {
                    return Boolean.FALSE;
                }
                pm.h3(new zk6(dl6Var, b2));
                return Boolean.TRUE;
            case 6:
                wy7 wy7Var = (wy7) obj2;
                if (!"STARGIFT_ONCHAIN_PRICE_CHANGED".equals((String) obj)) {
                    return Boolean.FALSE;
                }
                wy7Var.run();
                return Boolean.TRUE;
            case 7:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                RectF rectF = ProfileActivity.o7;
                profileActivity.getClass();
                if (uRLSpan == null) {
                    return Boolean.FALSE;
                }
                profileActivity.C3(uRLSpan.getURL(), null);
                return Boolean.TRUE;
            case 8:
                int i = ((SparseIntArray) obj2).get(((Integer) obj).intValue(), -1);
                if (i == -1) {
                    return Boolean.TRUE;
                }
                return Boolean.valueOf(i == 1);
            case 9:
                z77 z77Var2 = (z77) obj;
                ((u5a) obj2).j2 = z77Var2;
                return Boolean.valueOf(MediaController.x().m0(zo6.t(z77Var2), z77Var2, 0L, true, null, 0L));
            case 10:
                t1b t1bVar = (t1b) obj2;
                return t1bVar.r[((Integer) obj).intValue() % t1bVar.r.length];
            case 11:
                xoe xoeVar = (xoe) obj2;
                return xoeVar.r[((Integer) obj).intValue() % xoeVar.r.length];
            case 12:
                return ((View) obj).getParent() != ((pgf) obj2) ? Boolean.FALSE : Boolean.valueOf(!kgf.K(r0.W(r1).f));
            default:
                return new d5g((gv) obj2, (Integer) obj, b3);
        }
    }
}
