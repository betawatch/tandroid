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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v42 implements rhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v42(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rhe
    public final Object a(Object obj) {
        ef1 ef1Var;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                vh7 vh7Var = (vh7) obj;
                ((d52) obj2).g0 = vh7Var;
                return Boolean.valueOf(MediaController.x().m0(qz6.s(vh7Var), vh7Var, 0L, true, null, 0L));
            case 1:
                cy8 cy8Var = (cy8) obj2;
                View view = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view);
                j0c c = bw3.c((ord.I.o() ? 3 : 6) * 0.12f, ord.Ac);
                c.s = true;
                c.l = ord.bf;
                imageReceiver.Z(oz5.p(r4f.b(cy8Var.b.geo, e38.W4, e38.x2, 15, Math.min(2, (int) Math.ceil(an.p)))), null, null, null, new rn2(c), null, 0);
                view.addOnAttachStateChangeListener(new by8(imageReceiver, objArr2 == true ? 1 : 0));
                imageReceiver.p0(an.M(14.0f));
                return new wd1(imageReceiver, view.getContext().getResources().getDrawable(R.drawable.map_pin).mutate(), objArr == true ? 1 : 0, (byte) 4);
            case 2:
                return ((View) obj).getParent() != ((bd5) obj2).c ? Boolean.FALSE : Boolean.valueOf(!wde.K(r0.W(r1).f));
            case 3:
                Paint[] paintArr = ((nr5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                rb6 rb6Var = (rb6) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    t42 t42Var = new t42(rb6Var.getContext(), new gb6(rb6Var), false, false, false, rb6Var.v1);
                    t42Var.Y0(qo6.M0(2131754421, null));
                    t42Var.g3 = new us4(rb6Var, t42Var, objArr3 == true ? 1 : 0, (byte) 7);
                    t42Var.setOnDismissListener(new h5((byte) 5));
                    t42Var.X0(1, false);
                    t42Var.v0();
                    MediaController.Q1 = true;
                    t42Var.s1.getClass();
                    ChatAttachAlertPhotoLayout.D0();
                    t42Var.show();
                } else if (num.intValue() == 6 && (ef1Var = rb6Var.E1) != null) {
                    ef1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                hu6 hu6Var = (hu6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    return Boolean.FALSE;
                }
                an.h3(new du6(hu6Var, b2));
                return Boolean.TRUE;
            case 6:
                d98 d98Var = (d98) obj2;
                if (!"STARGIFT_ONCHAIN_PRICE_CHANGED".equals((String) obj)) {
                    return Boolean.FALSE;
                }
                d98Var.run();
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
                vh7 vh7Var2 = (vh7) obj;
                ((vja) obj2).j2 = vh7Var2;
                return Boolean.valueOf(MediaController.x().m0(qz6.s(vh7Var2), vh7Var2, 0L, true, null, 0L));
            case 10:
                cib cibVar = (cib) obj2;
                return cibVar.r[((Integer) obj).intValue() % cibVar.r.length];
            case 11:
                gld gldVar = (gld) obj2;
                return gldVar.r[((Integer) obj).intValue() % gldVar.r.length];
            case 12:
                return ((View) obj).getParent() != ((cee) obj2) ? Boolean.FALSE : Boolean.valueOf(!wde.K(r0.W(r1).f));
            default:
                return new f4f((tv) obj2, (Integer) obj, b3);
        }
    }
}
