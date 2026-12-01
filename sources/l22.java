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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l22 implements whc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l22(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // whc
    public final Object a(Object obj) {
        tc1 tc1Var;
        byte b = this.a;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        byte b2 = 6;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                z77 z77Var = (z77) obj;
                ((t22) obj2).d0 = z77Var;
                return Boolean.valueOf(MediaController.z().q0(nf4.u(z77Var), z77Var, 0L, true, null, 0L));
            case 1:
                wl8 wl8Var = (wl8) obj2;
                View view = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view);
                jlb c = rq3.c((etb.I.o() ? (byte) 3 : (byte) 6) * 0.12f, etb.Gc);
                c.t = true;
                c.m = etb.hf;
                imageReceiver.a0(iq5.p(c3d.b(wl8Var.b.geo, or7.W4, or7.x2, 15, Math.min(2, (int) Math.ceil(gl.p)))), null, null, null, new lk2(c), null, 0);
                view.addOnAttachStateChangeListener(new vl8(imageReceiver, objArr == true ? 1 : 0));
                imageReceiver.q0(gl.M(14.0f));
                return new mb1(imageReceiver, view.getContext().getResources().getDrawable(R.drawable.map_pin).mutate(), (byte) 4);
            case 2:
                return ((View) obj).getParent() != ((b45) obj2).c ? Boolean.FALSE : Boolean.valueOf(!qec.K(r0.U(r1).f));
            case 3:
                Paint[] paintArr = ((ki5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                y16 y16Var = (y16) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    j22 j22Var = new j22(y16Var.getContext(), new n16(y16Var), false, false, false, y16Var.G1);
                    j22Var.Y0(ue6.M0(2131754421, null));
                    j22Var.d3 = new jl4(y16Var, j22Var, objArr2 == true ? 1 : 0, b2);
                    j22Var.setOnDismissListener(new h5((byte) 5));
                    j22Var.X0(1, false);
                    j22Var.v0();
                    MediaController.Z1 = true;
                    j22Var.p1.getClass();
                    ChatAttachAlertPhotoLayout.x0();
                    j22Var.show();
                } else if (num.intValue() == 6 && (tc1Var = y16Var.P1) != null) {
                    tc1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                fk6 fk6Var = (fk6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    return Boolean.FALSE;
                }
                gl.d3(new bk6(fk6Var, r3));
                return Boolean.TRUE;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.getClass();
                if (uRLSpan == null) {
                    return Boolean.FALSE;
                }
                profileActivity.f3(uRLSpan.getURL(), null);
                return Boolean.TRUE;
            case 7:
                int i = ((SparseIntArray) obj2).get(((Integer) obj).intValue(), -1);
                if (i == -1) {
                    return Boolean.TRUE;
                }
                return Boolean.valueOf(i == 1);
            case 8:
                z77 z77Var2 = (z77) obj;
                ((m6a) obj2).g2 = z77Var2;
                return Boolean.valueOf(MediaController.z().q0(nf4.u(z77Var2), z77Var2, 0L, true, null, 0L));
            case 9:
                t3b t3bVar = (t3b) obj2;
                return t3bVar.r[((Integer) obj).intValue() % t3bVar.r.length];
            case 10:
                umb umbVar = (umb) obj2;
                return umbVar.r[((Integer) obj).intValue() % umbVar.r.length];
            case 11:
                return ((View) obj).getParent() != ((vec) obj2) ? Boolean.FALSE : Boolean.valueOf(!qec.K(r0.U(r1).f));
            default:
                return new vyc((vt) obj2, (Integer) obj, b2);
        }
    }
}
