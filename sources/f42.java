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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f42 implements zvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f42(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zvc
    public final Object a(Object obj) {
        ke1 ke1Var;
        byte b = this.a;
        byte b2 = 3;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ug7 ug7Var = (ug7) obj;
                ((n42) obj2).g0 = ug7Var;
                return Boolean.valueOf(MediaController.x().m0(ny6.r(ug7Var), ug7Var, 0L, true, null, 0L));
            case 1:
                uw8 uw8Var = (uw8) obj2;
                View view = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view);
                oyb c = av3.c((j6c.I.o() ? 3 : 6) * 0.12f, j6c.Ac);
                c.s = true;
                c.l = j6c.bf;
                imageReceiver.Z(qy5.p(vid.b(uw8Var.b.geo, v18.W4, v18.x2, 15, Math.min(2, (int) Math.ceil(cm.p)))), null, null, null, new wm2(c), null, 0);
                view.addOnAttachStateChangeListener(new tw8(imageReceiver, objArr2 == true ? 1 : 0));
                imageReceiver.p0(cm.M(14.0f));
                return new dd1(imageReceiver, view.getContext().getResources().getDrawable(R.drawable.map_pin).mutate(), objArr == true ? 1 : 0, (byte) 4);
            case 2:
                return ((View) obj).getParent() != ((yb5) obj2).c ? Boolean.FALSE : Boolean.valueOf(!ksc.K(r0.W(r1).f));
            case 3:
                Paint[] paintArr = ((pq5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                ra6 ra6Var = (ra6) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    d42 d42Var = new d42(ra6Var.getContext(), new fa6(ra6Var), false, false, false, ra6Var.u1);
                    d42Var.Y0(on6.M0(2131754421, null));
                    d42Var.g3 = new lu4(ra6Var, d42Var, objArr3 == true ? 1 : 0, (byte) 7);
                    d42Var.setOnDismissListener(new h5((byte) 5));
                    d42Var.X0(1, false);
                    d42Var.u0();
                    MediaController.Q1 = true;
                    d42Var.s1.getClass();
                    ChatAttachAlertPhotoLayout.D0();
                    d42Var.show();
                } else if (num.intValue() == 6 && (ke1Var = ra6Var.D1) != null) {
                    ke1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                dt6 dt6Var = (dt6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    return Boolean.FALSE;
                }
                cm.f3(new zs6(dt6Var, b2));
                return Boolean.TRUE;
            case 6:
                t78 t78Var = (t78) obj2;
                if (!"STARGIFT_ONCHAIN_PRICE_CHANGED".equals((String) obj)) {
                    return Boolean.FALSE;
                }
                t78Var.run();
                return Boolean.TRUE;
            case 7:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                RectF rectF = ProfileActivity.v7;
                profileActivity.getClass();
                if (uRLSpan == null) {
                    return Boolean.FALSE;
                }
                profileActivity.x3(uRLSpan.getURL(), null);
                return Boolean.TRUE;
            case 8:
                int i = ((SparseIntArray) obj2).get(((Integer) obj).intValue(), -1);
                if (i == -1) {
                    return Boolean.TRUE;
                }
                return Boolean.valueOf(i == 1);
            case 9:
                ug7 ug7Var2 = (ug7) obj;
                ((mia) obj2).j2 = ug7Var2;
                return Boolean.valueOf(MediaController.x().m0(ny6.r(ug7Var2), ug7Var2, 0L, true, null, 0L));
            case 10:
                lgb lgbVar = (lgb) obj2;
                return lgbVar.r[((Integer) obj).intValue() % lgbVar.r.length];
            case 11:
                a0c a0cVar = (a0c) obj2;
                return a0cVar.r[((Integer) obj).intValue() % a0cVar.r.length];
            case 12:
                return ((View) obj).getParent() != ((qsc) obj2) ? Boolean.FALSE : Boolean.valueOf(!ksc.K(r0.W(r1).f));
            default:
                return new mad((vu) obj2, (Integer) obj, (byte) 19);
        }
    }
}
