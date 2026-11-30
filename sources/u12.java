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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u12 implements ogc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u12(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ogc
    public final Object a(Object obj) {
        ic1 ic1Var;
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 3;
        byte b4 = 5;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                a77 a77Var = (a77) obj;
                ((c22) obj2).P = a77Var;
                return Boolean.valueOf(MediaController.z().q0(se4.u(a77Var), a77Var, 0L, true, null, 0L));
            case 1:
                rk8 rk8Var = (rk8) obj2;
                View view = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view);
                dkb c = yp3.c((xrb.I.o() ? 3 : 6) * 0.12f, xrb.Gc);
                c.t = true;
                c.m = xrb.hf;
                imageReceiver.a0(mp5.p(y1d.b(rk8Var.b.geo, lq7.W4, lq7.x2, 15, Math.min(2, (int) Math.ceil(hl.p)))), null, null, null, new sj2(c), null, 0);
                view.addOnAttachStateChangeListener(new qk8(imageReceiver, objArr == true ? 1 : 0));
                imageReceiver.q0(hl.M(14.0f));
                return new ab1(imageReceiver, view.getContext().getResources().getDrawable(R.drawable.map_pin).mutate(), b2);
            case 2:
                return ((View) obj).getParent() != ((e35) obj2).c ? Boolean.FALSE : Boolean.valueOf(!jdc.K(r0.U(r1).f));
            case 3:
                Paint[] paintArr = ((nh5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                b16 b16Var = (b16) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    s12 s12Var = new s12(b16Var.getContext(), new q06(b16Var), false, false, false, b16Var.G1);
                    s12Var.n = true;
                    s12Var.w1(xd6.M0(2131754421, null));
                    s12Var.W3 = new ao4(b16Var, s12Var, objArr2 == true ? 1 : 0, b2);
                    s12Var.setOnDismissListener(new h5(b4));
                    s12Var.u1(1, false);
                    s12Var.a1();
                    MediaController.Z1 = true;
                    s12Var.d2.getClass();
                    ChatAttachAlertPhotoLayout.i0();
                    s12Var.show();
                } else if (num.intValue() == 6 && (ic1Var = b16Var.P1) != null) {
                    ic1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                jj6 jj6Var = (jj6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    return Boolean.FALSE;
                }
                hl.d3(new ej6(jj6Var, b3));
                return Boolean.TRUE;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.getClass();
                if (uRLSpan == null) {
                    return Boolean.FALSE;
                }
                profileActivity.e3(uRLSpan.getURL(), null);
                return Boolean.TRUE;
            case 7:
                int i = ((SparseIntArray) obj2).get(((Integer) obj).intValue(), -1);
                if (i == -1) {
                    return Boolean.TRUE;
                }
                return Boolean.valueOf(i == 1);
            case 8:
                a77 a77Var2 = (a77) obj;
                ((j5a) obj2).k2 = a77Var2;
                return Boolean.valueOf(MediaController.z().q0(se4.u(a77Var2), a77Var2, 0L, true, null, 0L));
            case 9:
                o2b o2bVar = (o2b) obj2;
                return o2bVar.r[((Integer) obj).intValue() % o2bVar.r.length];
            case 10:
                olb olbVar = (olb) obj2;
                return olbVar.r[((Integer) obj).intValue() % olbVar.r.length];
            case 11:
                return ((View) obj).getParent() != ((odc) obj2) ? Boolean.FALSE : Boolean.valueOf(!jdc.K(r0.U(r1).f));
            default:
                return new uyc((wt) obj2, (Integer) obj, b4);
        }
    }
}
