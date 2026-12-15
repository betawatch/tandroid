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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d32 implements anc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d32(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // anc
    public final Object a(Object obj) {
        td1 td1Var;
        byte b = this.a;
        byte b2 = 3;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                bb7 bb7Var = (bb7) obj;
                ((l32) obj2).d0 = bb7Var;
                return Boolean.valueOf(MediaController.y().m0(jo4.t(bb7Var), bb7Var, 0L, true, null, 0L));
            case 1:
                bq8 bq8Var = (bq8) obj2;
                View view = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view);
                lqb c = ls3.c((eyb.I.o() ? 3 : 6) * 0.12f, eyb.Ac);
                c.t = true;
                c.m = eyb.bf;
                imageReceiver.a0(tt5.p(n8d.b(bq8Var.b.geo, sv7.W4, sv7.x2, 15, Math.min(2, (int) Math.ceil(bm.p)))), null, null, null, new tl2(c), null, 0);
                view.addOnAttachStateChangeListener(new aq8(imageReceiver, objArr == true ? 1 : 0));
                imageReceiver.q0(bm.M(14.0f));
                return new mc1(imageReceiver, view.getContext().getResources().getDrawable(R.drawable.map_pin).mutate(), (byte) 4);
            case 2:
                return ((View) obj).getParent() != ((i75) obj2).c ? Boolean.FALSE : Boolean.valueOf(!tjc.K(r0.V(r1).f));
            case 3:
                Paint[] paintArr = ((vl5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                k56 k56Var = (k56) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    b32 b32Var = new b32(k56Var.getContext(), new z46(k56Var), false, false, false, k56Var.r1);
                    b32Var.Y0(ii6.M0(2131754421, null));
                    byte b3 = 5;
                    b32Var.d3 = new rq4(k56Var, b32Var, objArr2 == true ? 1 : 0, b3);
                    b32Var.setOnDismissListener(new h5(b3));
                    b32Var.X0(1, false);
                    b32Var.v0();
                    MediaController.N1 = true;
                    b32Var.p1.getClass();
                    ChatAttachAlertPhotoLayout.E0();
                    b32Var.show();
                } else if (num.intValue() == 6 && (td1Var = k56Var.A1) != null) {
                    td1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                vn6 vn6Var = (vn6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    return Boolean.FALSE;
                }
                bm.f3(new qn6(vn6Var, b2));
                return Boolean.TRUE;
            case 6:
                g18 g18Var = (g18) obj2;
                if (!"STARGIFT_ONCHAIN_PRICE_CHANGED".equals((String) obj)) {
                    return Boolean.FALSE;
                }
                g18Var.run();
                return Boolean.TRUE;
            case 7:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                RectF rectF = ProfileActivity.s7;
                profileActivity.getClass();
                if (uRLSpan == null) {
                    return Boolean.FALSE;
                }
                profileActivity.q3(uRLSpan.getURL(), null);
                return Boolean.TRUE;
            case 8:
                int i = ((SparseIntArray) obj2).get(((Integer) obj).intValue(), -1);
                if (i == -1) {
                    return Boolean.TRUE;
                }
                return Boolean.valueOf(i == 1);
            case 9:
                bb7 bb7Var2 = (bb7) obj;
                ((raa) obj2).g2 = bb7Var2;
                return Boolean.valueOf(MediaController.y().m0(jo4.t(bb7Var2), bb7Var2, 0L, true, null, 0L));
            case 10:
                p8b p8bVar = (p8b) obj2;
                return p8bVar.r[((Integer) obj).intValue() % p8bVar.r.length];
            case 11:
                wrb wrbVar = (wrb) obj2;
                return wrbVar.r[((Integer) obj).intValue() % wrbVar.r.length];
            case 12:
                return ((View) obj).getParent() != ((yjc) obj2) ? Boolean.FALSE : Boolean.valueOf(!tjc.K(r0.V(r1).f));
            default:
                return new iwc((tu) obj2, (Integer) obj, (byte) 28);
        }
    }
}
