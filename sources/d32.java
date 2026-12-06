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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class d32 implements nkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d32(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nkc
    public final Object a(Object obj) {
        ld1 ld1Var;
        byte b = this.a;
        byte b2 = 3;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                k97 k97Var = (k97) obj;
                ((l32) obj2).d0 = k97Var;
                return Boolean.valueOf(MediaController.z().q0(xg4.t(k97Var), k97Var, 0L, true, null, 0L));
            case 1:
                ao8 ao8Var = (ao8) obj2;
                View view = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view);
                xnb c = sr3.c((svb.I.o() ? 3 : 6) * 0.12f, svb.Gc);
                c.t = true;
                c.m = svb.hf;
                imageReceiver.a0(sr5.p(x5d.b(ao8Var.b.geo, yt7.W4, yt7.x2, 15, Math.min(2, (int) Math.ceil(ul.p)))), null, null, null, new dl2(c), null, 0);
                view.addOnAttachStateChangeListener(new zn8(imageReceiver, objArr == true ? 1 : 0));
                imageReceiver.q0(ul.M(14.0f));
                return new ec1(imageReceiver, view.getContext().getResources().getDrawable(R.drawable.map_pin).mutate(), (byte) 4);
            case 2:
                return ((View) obj).getParent() != ((l55) obj2).c ? Boolean.FALSE : Boolean.valueOf(!hhc.K(r0.U(r1).f));
            case 3:
                Paint[] paintArr = ((uj5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                i36 i36Var = (i36) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    b32 b32Var = new b32(i36Var.getContext(), new x26(i36Var), false, false, false, i36Var.q1);
                    b32Var.Y0(fg6.M0(2131754421, null));
                    byte b3 = 5;
                    b32Var.d3 = new xp4(i36Var, b32Var, objArr2 == true ? 1 : 0, b3);
                    b32Var.setOnDismissListener(new h5(b3));
                    b32Var.X0(1, false);
                    b32Var.v0();
                    MediaController.Z1 = true;
                    b32Var.p1.getClass();
                    ChatAttachAlertPhotoLayout.x0();
                    b32Var.show();
                } else if (num.intValue() == 6 && (ld1Var = i36Var.z1) != null) {
                    ld1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                rl6 rl6Var = (rl6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    return Boolean.FALSE;
                }
                ul.e3(new ml6(rl6Var, b2));
                return Boolean.TRUE;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                RectF rectF = ProfileActivity.s7;
                profileActivity.getClass();
                if (uRLSpan == null) {
                    return Boolean.FALSE;
                }
                profileActivity.p3(uRLSpan.getURL(), null);
                return Boolean.TRUE;
            case 7:
                int i = ((SparseIntArray) obj2).get(((Integer) obj).intValue(), -1);
                if (i == -1) {
                    return Boolean.TRUE;
                }
                return Boolean.valueOf(i == 1);
            case 8:
                k97 k97Var2 = (k97) obj;
                ((v8a) obj2).g2 = k97Var2;
                return Boolean.valueOf(MediaController.z().q0(xg4.t(k97Var2), k97Var2, 0L, true, null, 0L));
            case 9:
                h6b h6bVar = (h6b) obj2;
                return h6bVar.r[((Integer) obj).intValue() % h6bVar.r.length];
            case 10:
                ipb ipbVar = (ipb) obj2;
                return ipbVar.r[((Integer) obj).intValue() % ipbVar.r.length];
            case 11:
                return ((View) obj).getParent() != ((mhc) obj2) ? Boolean.FALSE : Boolean.valueOf(!hhc.K(r0.U(r1).f));
            default:
                return new pxc((ou) obj2, (Integer) obj, (byte) 17);
        }
    }
}
