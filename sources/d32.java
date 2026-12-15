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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d32 implements dnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d32(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dnc
    public final Object a(Object obj) {
        td1 td1Var;
        byte b = this.a;
        byte b2 = 3;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                db7 db7Var = (db7) obj;
                ((l32) obj2).d0 = db7Var;
                return Boolean.valueOf(MediaController.y().m0(jo4.t(db7Var), db7Var, 0L, true, null, 0L));
            case 1:
                dq8 dq8Var = (dq8) obj2;
                View view = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view);
                nqb c = ls3.c((gyb.I.o() ? 3 : 6) * 0.12f, gyb.Ac);
                c.t = true;
                c.m = gyb.bf;
                imageReceiver.a0(vt5.p(p8d.b(dq8Var.b.geo, uv7.W4, uv7.x2, 15, Math.min(2, (int) Math.ceil(bm.p)))), null, null, null, new tl2(c), null, 0);
                view.addOnAttachStateChangeListener(new cq8(imageReceiver, objArr == true ? 1 : 0));
                imageReceiver.q0(bm.M(14.0f));
                return new mc1(imageReceiver, view.getContext().getResources().getDrawable(R.drawable.map_pin).mutate(), (byte) 4);
            case 2:
                return ((View) obj).getParent() != ((k75) obj2).c ? Boolean.FALSE : Boolean.valueOf(!vjc.K(r0.V(r1).f));
            case 3:
                Paint[] paintArr = ((xl5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                m56 m56Var = (m56) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    b32 b32Var = new b32(m56Var.getContext(), new b56(m56Var), false, false, false, m56Var.r1);
                    b32Var.Y0(ki6.M0(2131754421, null));
                    byte b3 = 5;
                    b32Var.d3 = new rq4(m56Var, b32Var, objArr2 == true ? 1 : 0, b3);
                    b32Var.setOnDismissListener(new h5(b3));
                    b32Var.X0(1, false);
                    b32Var.v0();
                    MediaController.N1 = true;
                    b32Var.p1.getClass();
                    ChatAttachAlertPhotoLayout.E0();
                    b32Var.show();
                } else if (num.intValue() == 6 && (td1Var = m56Var.A1) != null) {
                    td1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                xn6 xn6Var = (xn6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    return Boolean.FALSE;
                }
                bm.f3(new sn6(xn6Var, b2));
                return Boolean.TRUE;
            case 6:
                i18 i18Var = (i18) obj2;
                if (!"STARGIFT_ONCHAIN_PRICE_CHANGED".equals((String) obj)) {
                    return Boolean.FALSE;
                }
                i18Var.run();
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
                db7 db7Var2 = (db7) obj;
                ((taa) obj2).g2 = db7Var2;
                return Boolean.valueOf(MediaController.y().m0(jo4.t(db7Var2), db7Var2, 0L, true, null, 0L));
            case 10:
                s8b s8bVar = (s8b) obj2;
                return s8bVar.r[((Integer) obj).intValue() % s8bVar.r.length];
            case 11:
                zrb zrbVar = (zrb) obj2;
                return zrbVar.r[((Integer) obj).intValue() % zrbVar.r.length];
            case 12:
                return ((View) obj).getParent() != ((akc) obj2) ? Boolean.FALSE : Boolean.valueOf(!vjc.K(r0.V(r1).f));
            default:
                return new kwc((tu) obj2, (Integer) obj, (byte) 28);
        }
    }
}
