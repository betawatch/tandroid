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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l22 implements thc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l22(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // thc
    public final Object a(Object obj) {
        tc1 tc1Var;
        byte b = this.a;
        byte b2 = 5;
        byte b3 = 6;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                a87 a87Var = (a87) obj;
                ((t22) obj2).d0 = a87Var;
                return Boolean.valueOf(MediaController.z().q0(of4.u(a87Var), a87Var, 0L, true, null, 0L));
            case 1:
                vl8 vl8Var = (vl8) obj2;
                View view = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view);
                ilb c = sq3.c((ctb.I.o() ? (byte) 3 : (byte) 6) * 0.12f, ctb.Gc);
                c.t = true;
                c.m = ctb.hf;
                imageReceiver.a0(jq5.p(b3d.b(vl8Var.b.geo, nr7.W4, nr7.x2, 15, Math.min(2, (int) Math.ceil(gl.p)))), null, null, null, new lk2(c), null, 0);
                view.addOnAttachStateChangeListener(new ul8(imageReceiver, objArr == true ? 1 : 0));
                imageReceiver.q0(gl.M(14.0f));
                return new mb1(imageReceiver, view.getContext().getResources().getDrawable(R.drawable.map_pin).mutate(), (byte) 4);
            case 2:
                return ((View) obj).getParent() != ((c45) obj2).c ? Boolean.FALSE : Boolean.valueOf(!oec.K(r0.U(r1).f));
            case 3:
                Paint[] paintArr = ((li5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                z16 z16Var = (z16) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    j22 j22Var = new j22(z16Var.getContext(), new o16(z16Var), false, false, false, z16Var.G1);
                    j22Var.Y0(ve6.M0(2131754421, null));
                    j22Var.d3 = new jl4(z16Var, j22Var, objArr2 == true ? 1 : 0, b3);
                    j22Var.setOnDismissListener(new h5(b2));
                    j22Var.X0(1, false);
                    j22Var.v0();
                    MediaController.Z1 = true;
                    j22Var.p1.getClass();
                    ChatAttachAlertPhotoLayout.x0();
                    j22Var.show();
                } else if (num.intValue() == 6 && (tc1Var = z16Var.P1) != null) {
                    tc1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                gk6 gk6Var = (gk6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    return Boolean.FALSE;
                }
                gl.d3(new ck6(gk6Var, r3));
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
                a87 a87Var2 = (a87) obj;
                ((l6a) obj2).g2 = a87Var2;
                return Boolean.valueOf(MediaController.z().q0(of4.u(a87Var2), a87Var2, 0L, true, null, 0L));
            case 9:
                s3b s3bVar = (s3b) obj2;
                return s3bVar.r[((Integer) obj).intValue() % s3bVar.r.length];
            case 10:
                tmb tmbVar = (tmb) obj2;
                return tmbVar.r[((Integer) obj).intValue() % tmbVar.r.length];
            case 11:
                return ((View) obj).getParent() != ((tec) obj2) ? Boolean.FALSE : Boolean.valueOf(!oec.K(r0.U(r1).f));
            default:
                return new xzc((vt) obj2, (Integer) obj, b2);
        }
    }
}
