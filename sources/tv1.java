// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.util.Pair;
import java.util.List;
import java.util.Random;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tv1 implements ResultCallback, fe {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ tv1(xv1 xv1Var, j04 j04Var, boolean z, lj7 lj7Var, int i) {
        this.c = xv1Var;
        this.d = j04Var;
        this.b = z;
        this.e = lj7Var;
        this.a = i;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        xv1 xv1Var = (xv1) this.c;
        j04 j04Var = (j04) this.d;
        lj7 lj7Var = (lj7) this.e;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = ((fyc) pair.second).a;
            j04 j04Var2 = xv1Var.f;
            if (j04Var2 == null || longValue != j04Var2.h(xv1Var.q ? 1 : 0) || bitmap == null) {
                return;
            }
            ValueAnimator valueAnimator = xv1Var.i;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i = j04Var.j(this.b ? 1 : 0).settings.intensity;
            List list = ((fyc) pair.second).b;
            lj7Var.R = list;
            long j = xv1Var.G.pb;
            if (list != null) {
                lj7Var.S = new Random(j).nextInt(lj7Var.R.size());
            }
            lj7Var.r(i, bitmap);
            lj7Var.s(this.a);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            xv1Var.i = ofFloat;
            ofFloat.addUpdateListener(new sv1(lj7Var, (byte) 2));
            xv1Var.i.setDuration(250L);
            xv1Var.i.start();
        }
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        t94 t94Var = (t94) this.c;
        p94 p94Var = (p94) this.d;
        s67 s67Var = (s67) this.e;
        if (p94Var.getText().toString().length() > this.a) {
            hm.z3(p94Var);
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {p94Var.getText()};
        tL_textWithEntities.entities = iu6.d0(t94Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        t94Var.a(s67Var, tL_textWithEntities, this.b);
        ieVar.dismiss();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ tv1(t94 t94Var, p94 p94Var, int i, s67 s67Var, boolean z) {
        this.c = t94Var;
        this.d = p94Var;
        this.a = i;
        this.e = s67Var;
        this.b = z;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
