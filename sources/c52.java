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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c52 implements lyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c52(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lyc
    public final Object a(Object obj) {
        kf1 kf1Var;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                fi7 fi7Var = (fi7) obj;
                ((k52) obj2).g0 = fi7Var;
                return Boolean.valueOf(MediaController.x().m0(yz6.r(fi7Var), fi7Var, 0L, true, null, 0L));
            case 1:
                hy8 hy8Var = (hy8) obj2;
                View view = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view);
                q0c c = hw3.c((l8c.I.o() ? 3 : 6) * 0.12f, l8c.Ac);
                c.s = true;
                c.l = l8c.bf;
                imageReceiver.Z(xz5.p(kld.b(hy8Var.b.geo, j38.W4, j38.x2, 15, Math.min(2, (int) Math.ceil(cn.p)))), null, null, null, new zn2(c), null, 0);
                view.addOnAttachStateChangeListener(new gy8(imageReceiver, objArr2 == true ? 1 : 0));
                imageReceiver.p0(cn.M(14.0f));
                return new ce1(imageReceiver, view.getContext().getResources().getDrawable(R.drawable.map_pin).mutate(), objArr == true ? 1 : 0, (byte) 4);
            case 2:
                return ((View) obj).getParent() != ((hd5) obj2).c ? Boolean.FALSE : Boolean.valueOf(!suc.K(r0.W(r1).f));
            case 3:
                Paint[] paintArr = ((wr5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                zb6 zb6Var = (zb6) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    a52 a52Var = new a52(zb6Var.getContext(), new ob6(zb6Var), false, false, false, zb6Var.v1);
                    a52Var.Y0(xo6.M0(2131754421, null));
                    a52Var.g3 = new ct4(zb6Var, a52Var, objArr3 == true ? 1 : 0, (byte) 7);
                    a52Var.setOnDismissListener(new h5((byte) 5));
                    a52Var.X0(1, false);
                    a52Var.u0();
                    MediaController.Q1 = true;
                    a52Var.s1.getClass();
                    ChatAttachAlertPhotoLayout.D0();
                    a52Var.show();
                } else if (num.intValue() == 6 && (kf1Var = zb6Var.E1) != null) {
                    kf1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                nu6 nu6Var = (nu6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    return Boolean.FALSE;
                }
                cn.g3(new ju6(nu6Var, b2));
                return Boolean.TRUE;
            case 6:
                i98 i98Var = (i98) obj2;
                if (!"STARGIFT_ONCHAIN_PRICE_CHANGED".equals((String) obj)) {
                    return Boolean.FALSE;
                }
                i98Var.run();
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
                fi7 fi7Var2 = (fi7) obj;
                ((cka) obj2).j2 = fi7Var2;
                return Boolean.valueOf(MediaController.x().m0(yz6.r(fi7Var2), fi7Var2, 0L, true, null, 0L));
            case 10:
                iib iibVar = (iib) obj2;
                return iibVar.r[((Integer) obj).intValue() % iibVar.r.length];
            case 11:
                b2c b2cVar = (b2c) obj2;
                return b2cVar.r[((Integer) obj).intValue() % b2cVar.r.length];
            case 12:
                return ((View) obj).getParent() != ((yuc) obj2) ? Boolean.FALSE : Boolean.valueOf(!suc.K(r0.W(r1).f));
            default:
                return new ykd((vv) obj2, (Integer) obj, b3);
        }
    }
}
