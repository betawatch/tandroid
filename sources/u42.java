// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.URLSpan;
import android.util.SparseIntArray;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u42 implements fge {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u42(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fge
    public final Object a(Object obj) {
        df1 df1Var;
        byte b = this.a;
        byte b2 = 3;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                hh7 hh7Var = (hh7) obj;
                ((c52) obj2).g0 = hh7Var;
                return Boolean.valueOf(MediaController.x().m0(cz6.s(hh7Var), hh7Var, 0L, true, null, 0L));
            case 1:
                cx8 cx8Var = (cx8) obj2;
                View view = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view);
                czb c = aw3.c((fqd.I.o() ? 3 : 6) * 0.12f, fqd.Ac);
                c.s = true;
                c.l = fqd.bf;
                imageReceiver.Z(mz5.p(b3f.b(cx8Var.b.geo, q28.W4, q28.x2, 15, Math.min(2, (int) Math.ceil(an.p)))), null, null, null, new qn2(c), null, 0);
                view.addOnAttachStateChangeListener(new bx8(imageReceiver, objArr2 == true ? 1 : 0));
                imageReceiver.p0(an.M(14.0f));
                return new vd1(imageReceiver, view.getContext().getResources().getDrawable(R.drawable.map_pin).mutate(), objArr == true ? 1 : 0, (byte) 4);
            case 2:
                return ((View) obj).getParent() != ((ad5) obj2).c ? Boolean.FALSE : Boolean.valueOf(!kce.K(r0.W(r1).f));
            case 3:
                Paint[] paintArr = ((lr5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                pb6 pb6Var = (pb6) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    s42 s42Var = new s42(pb6Var.getContext(), new eb6(pb6Var), false, false, false, pb6Var.v1);
                    s42Var.Y0(oo6.M0(2131754421, null));
                    s42Var.g3 = new ts4(pb6Var, s42Var, objArr3 == true ? 1 : 0, (byte) 7);
                    s42Var.setOnDismissListener(new h5((byte) 5));
                    s42Var.X0(1, false);
                    s42Var.v0();
                    MediaController.Q1 = true;
                    s42Var.s1.getClass();
                    ChatAttachAlertPhotoLayout.D0();
                    s42Var.show();
                } else if (num.intValue() == 6 && (df1Var = pb6Var.E1) != null) {
                    df1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                fu6 fu6Var = (fu6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    return Boolean.FALSE;
                }
                an.h3(new bu6(fu6Var, b2));
                return Boolean.TRUE;
            case 6:
                g88 g88Var = (g88) obj2;
                if (!"STARGIFT_ONCHAIN_PRICE_CHANGED".equals((String) obj)) {
                    return Boolean.FALSE;
                }
                g88Var.run();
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
                hh7 hh7Var2 = (hh7) obj;
                ((uia) obj2).j2 = hh7Var2;
                return Boolean.valueOf(MediaController.x().m0(cz6.s(hh7Var2), hh7Var2, 0L, true, null, 0L));
            case 10:
                dhb dhbVar = (dhb) obj2;
                return dhbVar.r[((Integer) obj).intValue() % dhbVar.r.length];
            case 11:
                xjd xjdVar = (xjd) obj2;
                return xjdVar.r[((Integer) obj).intValue() % xjdVar.r.length];
            case 12:
                return ((View) obj).getParent() != ((qce) obj2) ? Boolean.FALSE : Boolean.valueOf(!kce.K(r0.W(r1).f));
            default:
                return new pse((tv) obj2, (Integer) obj, (byte) 27);
        }
    }
}
