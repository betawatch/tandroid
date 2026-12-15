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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d32 implements rmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d32(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rmc
    public final Object a(Object obj) {
        td1 td1Var;
        byte b = this.a;
        byte b2 = 3;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                xa7 xa7Var = (xa7) obj;
                ((l32) obj2).d0 = xa7Var;
                return Boolean.valueOf(MediaController.y().m0(go4.t(xa7Var), xa7Var, 0L, true, null, 0L));
            case 1:
                xp8 xp8Var = (xp8) obj2;
                View view = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view);
                aqb c = is3.c((vxb.I.o() ? 3 : 6) * 0.12f, vxb.Ac);
                c.t = true;
                c.m = vxb.bf;
                imageReceiver.a0(qt5.p(b8d.b(xp8Var.b.geo, ov7.W4, ov7.x2, 15, Math.min(2, (int) Math.ceil(bm.p)))), null, null, null, new tl2(c), null, 0);
                view.addOnAttachStateChangeListener(new wp8(imageReceiver, objArr == true ? 1 : 0));
                imageReceiver.q0(bm.M(14.0f));
                return new mc1(imageReceiver, view.getContext().getResources().getDrawable(R.drawable.map_pin).mutate(), (byte) 4);
            case 2:
                return ((View) obj).getParent() != ((f75) obj2).c ? Boolean.FALSE : Boolean.valueOf(!kjc.K(r0.V(r1).f));
            case 3:
                Paint[] paintArr = ((sl5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                h56 h56Var = (h56) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    b32 b32Var = new b32(h56Var.getContext(), new w46(h56Var), false, false, false, h56Var.r1);
                    b32Var.Y0(fi6.M0(2131754421, null));
                    byte b3 = 5;
                    b32Var.d3 = new oq4(h56Var, b32Var, objArr2 == true ? 1 : 0, b3);
                    b32Var.setOnDismissListener(new h5(b3));
                    b32Var.X0(1, false);
                    b32Var.v0();
                    MediaController.M1 = true;
                    b32Var.p1.getClass();
                    ChatAttachAlertPhotoLayout.E0();
                    b32Var.show();
                } else if (num.intValue() == 6 && (td1Var = h56Var.A1) != null) {
                    td1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                sn6 sn6Var = (sn6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    return Boolean.FALSE;
                }
                bm.f3(new nn6(sn6Var, b2));
                return Boolean.TRUE;
            case 6:
                c18 c18Var = (c18) obj2;
                if (!"STARGIFT_ONCHAIN_PRICE_CHANGED".equals((String) obj)) {
                    return Boolean.FALSE;
                }
                c18Var.run();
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
                xa7 xa7Var2 = (xa7) obj;
                ((naa) obj2).g2 = xa7Var2;
                return Boolean.valueOf(MediaController.y().m0(go4.t(xa7Var2), xa7Var2, 0L, true, null, 0L));
            case 10:
                l8b l8bVar = (l8b) obj2;
                return l8bVar.r[((Integer) obj).intValue() % l8bVar.r.length];
            case 11:
                lrb lrbVar = (lrb) obj2;
                return lrbVar.r[((Integer) obj).intValue() % lrbVar.r.length];
            case 12:
                return ((View) obj).getParent() != ((pjc) obj2) ? Boolean.FALSE : Boolean.valueOf(!kjc.K(r0.V(r1).f));
            default:
                return new qxc((tu) obj2, (Integer) obj, (byte) 27);
        }
    }
}
