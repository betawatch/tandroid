// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.util.Pair;
import java.util.Random;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class qx1 implements ResultCallback, we {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qx1(ux1 ux1Var, f64 f64Var, boolean z, pu7 pu7Var, int i) {
        this.c = ux1Var;
        this.d = f64Var;
        this.b = z;
        this.e = pu7Var;
        this.a = i;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        ux1 ux1Var = (ux1) this.c;
        f64 f64Var = (f64) this.d;
        pu7 pu7Var = (pu7) this.e;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = ((ohd) pair.second).a;
            f64 f64Var2 = ux1Var.f;
            if (f64Var2 == null || longValue != f64Var2.i(ux1Var.j ? 1 : 0) || bitmap == null) {
                return;
            }
            ValueAnimator valueAnimator = ux1Var.i;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i = f64Var.k(this.b ? 1 : 0).settings.intensity;
            pu7Var.J = ((ohd) pair.second).b;
            pu7Var.i();
            long j = ux1Var.B.zb;
            if (pu7Var.J != null) {
                pu7Var.K = new Random(j).nextInt(pu7Var.J.size());
                pu7Var.i();
            }
            pu7Var.v(i, bitmap);
            pu7Var.w(this.a);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ux1Var.i = ofFloat;
            ofFloat.addUpdateListener(new px1(pu7Var, (byte) 2));
            ux1Var.i.setDuration(250L);
            ux1Var.i.start();
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        dg4 dg4Var = (dg4) this.c;
        zf4 zf4Var = (zf4) this.d;
        qh7 qh7Var = (qh7) this.e;
        if (zf4Var.getText().toString().length() > this.a) {
            cn.D3(zf4Var);
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {zf4Var.getText()};
        tL_textWithEntities.entities = i57.e0(dg4Var.a).Z(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        dg4Var.a(qh7Var, tL_textWithEntities, this.b);
        efVar.dismiss();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ qx1(dg4 dg4Var, zf4 zf4Var, int i, qh7 qh7Var, boolean z) {
        this.c = dg4Var;
        this.d = zf4Var;
        this.a = i;
        this.e = qh7Var;
        this.b = z;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
