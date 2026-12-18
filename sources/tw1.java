// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.util.Pair;
import java.util.Random;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tw1 implements ResultCallback, wd {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ tw1(xw1 xw1Var, a54 a54Var, boolean z, rt7 rt7Var, int i) {
        this.c = xw1Var;
        this.d = a54Var;
        this.b = z;
        this.e = rt7Var;
        this.a = i;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        xw1 xw1Var = (xw1) this.c;
        a54 a54Var = (a54) this.d;
        rt7 rt7Var = (rt7) this.e;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = ((jgd) pair.second).a;
            a54 a54Var2 = xw1Var.f;
            if (a54Var2 == null || longValue != a54Var2.h(xw1Var.j ? 1 : 0) || bitmap == null) {
                return;
            }
            ValueAnimator valueAnimator = xw1Var.i;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i = a54Var.j(this.b ? 1 : 0).settings.intensity;
            rt7Var.J = ((jgd) pair.second).b;
            rt7Var.i();
            long j = xw1Var.z.xb;
            if (rt7Var.J != null) {
                rt7Var.K = new Random(j).nextInt(rt7Var.J.size());
                rt7Var.i();
            }
            rt7Var.v(i, bitmap);
            rt7Var.w(this.a);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            xw1Var.i = ofFloat;
            ofFloat.addUpdateListener(new sw1(rt7Var, (byte) 2));
            xw1Var.i.setDuration(250L);
            xw1Var.i.start();
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        bf4 bf4Var = (bf4) this.c;
        xe4 xe4Var = (xe4) this.d;
        ug7 ug7Var = (ug7) this.e;
        if (xe4Var.getText().toString().length() > this.a) {
            cm.C3(xe4Var);
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {xe4Var.getText()};
        tL_textWithEntities.entities = l47.d0(bf4Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        bf4Var.a(ug7Var, tL_textWithEntities, this.b);
        eeVar.dismiss();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ tw1(bf4 bf4Var, xe4 xe4Var, int i, ug7 ug7Var, boolean z) {
        this.c = bf4Var;
        this.d = xe4Var;
        this.a = i;
        this.e = ug7Var;
        this.b = z;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
