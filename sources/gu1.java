// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.util.Pair;
import java.util.Random;
import org.telegram.tgnet.ResultCallback;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gu1 implements ResultCallback, te {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ gu1(iu1 iu1Var, oz3 oz3Var, boolean z, gi7 gi7Var, int i) {
        this.c = iu1Var;
        this.d = oz3Var;
        this.b = z;
        this.e = gi7Var;
        this.a = i;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        iu1 iu1Var = (iu1) this.c;
        oz3 oz3Var = (oz3) this.d;
        gi7 gi7Var = (gi7) this.e;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = ((b4g) pair.second).a;
            oz3 oz3Var2 = iu1Var.f;
            if (oz3Var2 == null || longValue != oz3Var2.i(iu1Var.j ? 1 : 0) || bitmap == null) {
                return;
            }
            ValueAnimator valueAnimator = iu1Var.i;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i = oz3Var.k(this.b ? 1 : 0).settings.intensity;
            gi7Var.J = ((b4g) pair.second).b;
            gi7Var.i();
            long j = iu1Var.B.Ab;
            if (gi7Var.J != null) {
                gi7Var.K = new Random(j).nextInt(gi7Var.J.size());
                gi7Var.i();
            }
            gi7Var.v(i, bitmap);
            gi7Var.w(this.a);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            iu1Var.i = ofFloat;
            ofFloat.addUpdateListener(new eu1(gi7Var, (byte) 2));
            iu1Var.i.setDuration(250L);
            iu1Var.i.start();
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        q84 q84Var = (q84) this.c;
        m84 m84Var = (m84) this.d;
        n57 n57Var = (n57) this.e;
        if (m84Var.getText().toString().length() > this.a) {
            pm.E3(m84Var);
            return;
        }
        h1d h1dVar = new h1d();
        CharSequence[] charSequenceArr = {m84Var.getText()};
        h1dVar.entities = ut6.e0(q84Var.a).Z(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        h1dVar.text = charSequence == null ? "" : charSequence.toString();
        q84Var.a(n57Var, h1dVar, this.b);
        bfVar.dismiss();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }

    public /* synthetic */ gu1(q84 q84Var, m84 m84Var, int i, n57 n57Var, boolean z) {
        this.c = q84Var;
        this.d = m84Var;
        this.a = i;
        this.e = n57Var;
        this.b = z;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(bvb bvbVar) {
    }
}
