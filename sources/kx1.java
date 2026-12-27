// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.util.Pair;
import java.util.Random;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kx1 implements ResultCallback, ve {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ kx1(ox1 ox1Var, a64 a64Var, boolean z, lu7 lu7Var, int i) {
        this.c = ox1Var;
        this.d = a64Var;
        this.b = z;
        this.e = lu7Var;
        this.a = i;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        xf4 xf4Var = (xf4) this.c;
        tf4 tf4Var = (tf4) this.d;
        hh7 hh7Var = (hh7) this.e;
        if (tf4Var.getText().toString().length() > this.a) {
            an.E3(tf4Var);
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {tf4Var.getText()};
        tL_textWithEntities.entities = c57.e0(xf4Var.a).Z(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        xf4Var.a(hh7Var, tL_textWithEntities, this.b);
        dfVar.dismiss();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        ox1 ox1Var = (ox1) this.c;
        a64 a64Var = (a64) this.d;
        lu7 lu7Var = (lu7) this.e;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = ((q0f) pair.second).a;
            a64 a64Var2 = ox1Var.f;
            if (a64Var2 == null || longValue != a64Var2.i(ox1Var.j ? 1 : 0) || bitmap == null) {
                return;
            }
            ValueAnimator valueAnimator = ox1Var.i;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i = a64Var.k(this.b ? 1 : 0).settings.intensity;
            lu7Var.J = ((q0f) pair.second).b;
            lu7Var.i();
            long j = ox1Var.B.Ab;
            if (lu7Var.J != null) {
                lu7Var.K = new Random(j).nextInt(lu7Var.J.size());
                lu7Var.i();
            }
            lu7Var.v(i, bitmap);
            lu7Var.w(this.a);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ox1Var.i = ofFloat;
            ofFloat.addUpdateListener(new jx1(lu7Var, (byte) 2));
            ox1Var.i.setDuration(250L);
            ox1Var.i.start();
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ kx1(xf4 xf4Var, tf4 tf4Var, int i, hh7 hh7Var, boolean z) {
        this.c = xf4Var;
        this.d = tf4Var;
        this.a = i;
        this.e = hh7Var;
        this.b = z;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
