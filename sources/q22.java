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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q22 implements sfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q22(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sfc
    public final Object a(Object obj) {
        id1 id1Var;
        byte b = this.a;
        byte b2 = 6;
        byte b3 = 2;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                s67 s67Var = (s67) obj;
                ((y22) obj2).P = s67Var;
                return Boolean.valueOf(MediaController.z().q0(te4.t(s67Var), s67Var, 0L, true, null, 0L));
            case 1:
                sj8 sj8Var = (sj8) obj2;
                View view = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view);
                gjb c = sq3.c((brb.I.o() ? (byte) 3 : (byte) 6) * 0.12f, brb.Gc);
                c.t = true;
                c.m = brb.hf;
                imageReceiver.a0(ep5.p(r0d.b(sj8Var.b.geo, op7.W4, op7.x2, 15, Math.min(2, (int) Math.ceil(hm.p)))), null, null, null, new qk2(c), null, 0);
                view.addOnAttachStateChangeListener(new rj8(imageReceiver, objArr == true ? 1 : 0));
                imageReceiver.q0(hm.L(14.0f));
                return new ac1(imageReceiver, view.getContext().getResources().getDrawable(R.drawable.map_pin).mutate(), (byte) 4);
            case 2:
                return ((View) obj).getParent() != ((e35) obj2).c ? Boolean.FALSE : Boolean.valueOf(!ncc.K(r0.U(r1).f));
            case 3:
                Paint[] paintArr = ((eh5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                t06 t06Var = (t06) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    o22 o22Var = new o22(t06Var.getContext(), new i06(t06Var), false, false, false, t06Var.G1);
                    o22Var.n = true;
                    o22Var.w1(nd6.M0(2131754421, null));
                    o22Var.W3 = new pk4(t06Var, o22Var, objArr2 == true ? 1 : 0, b2);
                    o22Var.setOnDismissListener(new h5((byte) 5));
                    o22Var.u1(1, false);
                    o22Var.a1();
                    MediaController.Z1 = true;
                    o22Var.d2.getClass();
                    ChatAttachAlertPhotoLayout.i0();
                    o22Var.show();
                } else if (num.intValue() == 6 && (id1Var = t06Var.P1) != null) {
                    id1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                bj6 bj6Var = (bj6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    return Boolean.FALSE;
                }
                hm.c3(new wi6(bj6Var, r2));
                return Boolean.TRUE;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                RectF rectF = ProfileActivity.e7;
                profileActivity.getClass();
                if (uRLSpan == null) {
                    return Boolean.FALSE;
                }
                profileActivity.i3(uRLSpan.getURL(), null);
                return Boolean.TRUE;
            case 7:
                int i = ((SparseIntArray) obj2).get(((Integer) obj).intValue(), -1);
                if (i == -1) {
                    return Boolean.TRUE;
                }
                return Boolean.valueOf(i == 1);
            case 8:
                s67 s67Var2 = (s67) obj;
                ((k4a) obj2).k2 = s67Var2;
                return Boolean.valueOf(MediaController.z().q0(te4.t(s67Var2), s67Var2, 0L, true, null, 0L));
            case 9:
                o1b o1bVar = (o1b) obj2;
                return o1bVar.r[((Integer) obj).intValue() % o1bVar.r.length];
            case 10:
                rkb rkbVar = (rkb) obj2;
                return rkbVar.r[((Integer) obj).intValue() % rkbVar.r.length];
            case 11:
                return ((View) obj).getParent() != ((scc) obj2) ? Boolean.FALSE : Boolean.valueOf(!ncc.K(r0.U(r1).f));
            default:
                return new hzc((wu) obj2, (Integer) obj, b3);
        }
    }
}
