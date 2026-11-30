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
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u12 implements hfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u12(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // hfc
    public final Object a(Object obj) {
        ic1 ic1Var;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 4;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                y57 y57Var = (y57) obj;
                ((c22) obj2).P = y57Var;
                return Boolean.valueOf(MediaController.z().r0(me4.t(y57Var), y57Var, 0L, true, null, 0L));
            case 1:
                ij8 ij8Var = (ij8) obj2;
                View view = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view);
                wib c = vp3.c((pqb.I.o() ? 3 : 6) * 0.12f, pqb.Gc);
                c.t = true;
                c.m = pqb.hf;
                imageReceiver.a0(io5.p(g0d.b(ij8Var.b.geo, ep7.W4, ep7.x2, 15, Math.min(2, (int) Math.ceil(gl.p)))), null, null, null, new rj2(c), null, 0);
                view.addOnAttachStateChangeListener(new hj8(imageReceiver, objArr == true ? 1 : 0));
                imageReceiver.q0(gl.M(14.0f));
                return new ab1(imageReceiver, view.getContext().getResources().getDrawable(R.drawable.map_pin).mutate(), b3);
            case 2:
                return ((View) obj).getParent() != ((j25) obj2).c ? Boolean.FALSE : Boolean.valueOf(!ccc.K(r0.U(r1).f));
            case 3:
                Paint[] paintArr = ((jg5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                yz5 yz5Var = (yz5) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    s12 s12Var = new s12(yz5Var.getContext(), new nz5(yz5Var), false, false, false, yz5Var.A1);
                    s12Var.n = true;
                    s12Var.w1(sc6.M0(2131754421, null));
                    s12Var.W3 = new vn4(yz5Var, s12Var, objArr2 == true ? 1 : 0, b3);
                    s12Var.setOnDismissListener(new h5((byte) 5));
                    s12Var.u1(1, false);
                    s12Var.a1();
                    MediaController.m2 = true;
                    s12Var.d2.g0();
                    s12Var.show();
                } else if (num.intValue() == 6 && (ic1Var = yz5Var.J1) != null) {
                    ic1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                ei6 ei6Var = (ei6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    return Boolean.FALSE;
                }
                gl.d3(new zh6(ei6Var, b2));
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
                y57 y57Var2 = (y57) obj;
                ((c4a) obj2).k2 = y57Var2;
                return Boolean.valueOf(MediaController.z().r0(me4.t(y57Var2), y57Var2, 0L, true, null, 0L));
            case 9:
                i1b i1bVar = (i1b) obj2;
                return i1bVar.r[((Integer) obj).intValue() % i1bVar.r.length];
            case 10:
                gkb gkbVar = (gkb) obj2;
                return gkbVar.r[((Integer) obj).intValue() % gkbVar.r.length];
            case 11:
                return ((View) obj).getParent() != ((hcc) obj2) ? Boolean.FALSE : Boolean.valueOf(!ccc.K(r0.U(r1).f));
            default:
                return new ryc((wt) obj2, (Integer) obj, b3);
        }
    }
}
