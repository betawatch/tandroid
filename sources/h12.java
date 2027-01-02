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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class h12 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h12(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // yjf
    public final Object a(Object obj) {
        bd1 bd1Var;
        byte b = this.a;
        byte b2 = 6;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                n57 n57Var = (n57) obj;
                ((p12) obj2).g0 = n57Var;
                return Boolean.valueOf(MediaController.x().m0(tm6.u(n57Var), n57Var, 0L, true, null, 0L));
            case 1:
                vj8 vj8Var = (vj8) obj2;
                View view = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view);
                aeb c = iuh.c((eve.I.o() ? (byte) 3 : (byte) 6) * 0.12f, eve.Ac);
                c.s = true;
                c.l = eve.bf;
                imageReceiver.Y(vo5.p(k6g.b(vj8Var.b.geo, jq7.W4, jq7.x2, 15, Math.min(2, (int) Math.ceil(pm.p)))), null, null, null, new ui2(c), null, 0);
                view.addOnAttachStateChangeListener(new uj8(imageReceiver, (byte) 0));
                imageReceiver.o0(pm.M(14.0f));
                return new ub1(imageReceiver, view.getContext().getResources().getDrawable(R.drawable.map_pin).mutate(), r6, (byte) 4);
            case 2:
                return ((View) obj).getParent() != ((i45) obj2).c ? Boolean.FALSE : Boolean.valueOf(!jgf.K(r0.W(r1).f));
            case 3:
                Paint[] paintArr = ((ah5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                g06 g06Var = (g06) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    f12 f12Var = new f12(g06Var.getContext(), new bh1(g06Var), false, false, false, g06Var.v1);
                    f12Var.Y0(md6.M0(2131754421, null));
                    f12Var.g3 = new nf3((Object) g06Var, (Object) f12Var, (byte) 17);
                    f12Var.setOnDismissListener(new j5((byte) 5));
                    f12Var.X0(1, false);
                    f12Var.v0();
                    MediaController.Q1 = true;
                    f12Var.s1.getClass();
                    ChatAttachAlertPhotoLayout.D0();
                    f12Var.show();
                } else if (num.intValue() == 6 && (bd1Var = g06Var.E1) != null) {
                    bd1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                zi6 zi6Var = (zi6) obj2;
                bvb bvbVar = (bvb) obj;
                if (bvbVar == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(bvbVar.text)) {
                    return Boolean.FALSE;
                }
                pm.h3(new vi6(zi6Var, r3));
                return Boolean.TRUE;
            case 6:
                hw7 hw7Var = (hw7) obj2;
                if (!"STARGIFT_ONCHAIN_PRICE_CHANGED".equals((String) obj)) {
                    return Boolean.FALSE;
                }
                hw7Var.run();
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
                n57 n57Var2 = (n57) obj;
                ((h1a) obj2).j2 = n57Var2;
                return Boolean.valueOf(MediaController.x().m0(tm6.u(n57Var2), n57Var2, 0L, true, null, 0L));
            case 10:
                uwa uwaVar = (uwa) obj2;
                return uwaVar.r[((Integer) obj).intValue() % uwaVar.r.length];
            case 11:
                cpe cpeVar = (cpe) obj2;
                return cpeVar.r[((Integer) obj).intValue() % cpeVar.r.length];
            case 12:
                return ((View) obj).getParent() != ((ogf) obj2) ? Boolean.FALSE : Boolean.valueOf(!jgf.K(r0.W(r1).f));
            default:
                return new i2g((gv) obj2, (Integer) obj, b2);
        }
    }
}
