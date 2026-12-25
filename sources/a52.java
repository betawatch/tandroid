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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class a52 implements dxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a52(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dxc
    public final Object a(Object obj) {
        if1 if1Var;
        byte b = this.a;
        byte b2 = 3;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                qh7 qh7Var = (qh7) obj;
                ((i52) obj2).g0 = qh7Var;
                return Boolean.valueOf(MediaController.x().m0(jz6.s(qh7Var), qh7Var, 0L, true, null, 0L));
            case 1:
                hx8 hx8Var = (hx8) obj2;
                View view = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view);
                jzb c = fw3.c((d7c.I.o() ? 3 : 6) * 0.12f, d7c.Ac);
                c.s = true;
                c.l = d7c.bf;
                imageReceiver.Z(tz5.p(bkd.b(hx8Var.b.geo, v28.W4, v28.x2, 15, Math.min(2, (int) Math.ceil(cn.p)))), null, null, null, new xn2(c), null, 0);
                view.addOnAttachStateChangeListener(new gx8(imageReceiver, objArr2 == true ? 1 : 0));
                imageReceiver.p0(cn.M(14.0f));
                return new ae1(imageReceiver, view.getContext().getResources().getDrawable(R.drawable.map_pin).mutate(), objArr == true ? 1 : 0, (byte) 4);
            case 2:
                return ((View) obj).getParent() != ((ed5) obj2).c ? Boolean.FALSE : Boolean.valueOf(!jtc.K(r0.W(r1).f));
            case 3:
                Paint[] paintArr = ((sr5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                wb6 wb6Var = (wb6) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    y42 y42Var = new y42(wb6Var.getContext(), new lb6(wb6Var), false, false, false, wb6Var.v1);
                    y42Var.Y0(uo6.M0(2131754421, null));
                    y42Var.g3 = new at4(wb6Var, y42Var, objArr3 == true ? 1 : 0, (byte) 7);
                    y42Var.setOnDismissListener(new h5((byte) 5));
                    y42Var.X0(1, false);
                    y42Var.v0();
                    MediaController.Q1 = true;
                    y42Var.s1.getClass();
                    ChatAttachAlertPhotoLayout.D0();
                    y42Var.show();
                } else if (num.intValue() == 6 && (if1Var = wb6Var.E1) != null) {
                    if1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                ku6 ku6Var = (ku6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    return Boolean.FALSE;
                }
                cn.g3(new gu6(ku6Var, b2));
                return Boolean.TRUE;
            case 6:
                l88 l88Var = (l88) obj2;
                if (!"STARGIFT_ONCHAIN_PRICE_CHANGED".equals((String) obj)) {
                    return Boolean.FALSE;
                }
                l88Var.run();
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
                qh7 qh7Var2 = (qh7) obj;
                ((cja) obj2).j2 = qh7Var2;
                return Boolean.valueOf(MediaController.x().m0(jz6.s(qh7Var2), qh7Var2, 0L, true, null, 0L));
            case 10:
                jhb jhbVar = (jhb) obj2;
                return jhbVar.r[((Integer) obj).intValue() % jhbVar.r.length];
            case 11:
                v0c v0cVar = (v0c) obj2;
                return v0cVar.r[((Integer) obj).intValue() % v0cVar.r.length];
            case 12:
                return ((View) obj).getParent() != ((ptc) obj2) ? Boolean.FALSE : Boolean.valueOf(!jtc.K(r0.W(r1).f));
            default:
                return new l9d((vv) obj2, (Integer) obj, (byte) 28);
        }
    }
}
