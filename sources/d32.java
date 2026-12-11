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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class d32 implements ykc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d32(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ykc
    public final Object a(Object obj) {
        qd1 qd1Var;
        byte b = this.a;
        byte b2 = 3;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ca7 ca7Var = (ca7) obj;
                ((l32) obj2).d0 = ca7Var;
                return Boolean.valueOf(MediaController.y().n0(ah4.t(ca7Var), ca7Var, 0L, true, null, 0L));
            case 1:
                xo8 xo8Var = (xo8) obj2;
                View view = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view);
                pob c = ur3.c((jwb.I.o() ? 3 : 6) * 0.12f, jwb.Gc);
                c.t = true;
                c.m = jwb.hf;
                imageReceiver.a0(vs5.p(g6d.b(xo8Var.b.geo, ru7.W4, ru7.x2, 15, Math.min(2, (int) Math.ceil(am.p)))), null, null, null, new hl2(c), null, 0);
                view.addOnAttachStateChangeListener(new wo8(imageReceiver, objArr == true ? 1 : 0));
                imageReceiver.q0(am.M(14.0f));
                return new jc1(imageReceiver, view.getContext().getResources().getDrawable(R.drawable.map_pin).mutate(), (byte) 4);
            case 2:
                return ((View) obj).getParent() != ((p65) obj2).c ? Boolean.FALSE : Boolean.valueOf(!rhc.K(r0.U(r1).f));
            case 3:
                Paint[] paintArr = ((xk5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                l46 l46Var = (l46) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    b32 b32Var = new b32(l46Var.getContext(), new a46(l46Var), false, false, false, l46Var.q1);
                    b32Var.Y0(jh6.M0(2131754421, null));
                    byte b3 = 5;
                    b32Var.d3 = new bq4(l46Var, b32Var, objArr2 == true ? 1 : 0, b3);
                    b32Var.setOnDismissListener(new h5(b3));
                    b32Var.X0(1, false);
                    b32Var.v0();
                    MediaController.M1 = true;
                    b32Var.p1.getClass();
                    ChatAttachAlertPhotoLayout.x0();
                    b32Var.show();
                } else if (num.intValue() == 6 && (qd1Var = l46Var.z1) != null) {
                    qd1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                wm6 wm6Var = (wm6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    return Boolean.FALSE;
                }
                am.f3(new rm6(wm6Var, b2));
                return Boolean.TRUE;
            case 6:
                nh1 nh1Var = (nh1) obj2;
                if (!"STARGIFT_ONCHAIN_PRICE_CHANGED".equals((String) obj)) {
                    return Boolean.FALSE;
                }
                nh1Var.run();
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
                ca7 ca7Var2 = (ca7) obj;
                ((i9a) obj2).g2 = ca7Var2;
                return Boolean.valueOf(MediaController.y().n0(ah4.t(ca7Var2), ca7Var2, 0L, true, null, 0L));
            case 10:
                z6b z6bVar = (z6b) obj2;
                return z6bVar.r[((Integer) obj).intValue() % z6bVar.r.length];
            case 11:
                aqb aqbVar = (aqb) obj2;
                return aqbVar.r[((Integer) obj).intValue() % aqbVar.r.length];
            case 12:
                return ((View) obj).getParent() != ((whc) obj2) ? Boolean.FALSE : Boolean.valueOf(!rhc.K(r0.U(r1).f));
            default:
                return new xvc((su) obj2, (Integer) obj, (byte) 27);
        }
    }
}
