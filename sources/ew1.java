// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.util.Pair;
import java.util.Random;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ew1 implements ResultCallback, vd {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ew1(iw1 iw1Var, r14 r14Var, boolean z, kn7 kn7Var, int i) {
        this.c = iw1Var;
        this.d = r14Var;
        this.b = z;
        this.e = kn7Var;
        this.a = i;
    }

    @Override // vd
    public final void m(de deVar, int i) {
        ya4 ya4Var = (ya4) this.c;
        ua4 ua4Var = (ua4) this.d;
        pa7 pa7Var = (pa7) this.e;
        if (ua4Var.getText().toString().length() > this.a) {
            bm.C3(ua4Var);
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {ua4Var.getText()};
        tL_textWithEntities.entities = dy6.d0(ya4Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        ya4Var.a(pa7Var, tL_textWithEntities, this.b);
        deVar.dismiss();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        iw1 iw1Var = (iw1) this.c;
        r14 r14Var = (r14) this.d;
        kn7 kn7Var = (kn7) this.e;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = ((e4d) pair.second).a;
            r14 r14Var2 = iw1Var.f;
            if (r14Var2 == null || longValue != r14Var2.h(iw1Var.q ? 1 : 0) || bitmap == null) {
                return;
            }
            ValueAnimator valueAnimator = iw1Var.i;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i = r14Var.j(this.b ? 1 : 0).settings.intensity;
            kn7Var.J = ((e4d) pair.second).b;
            kn7Var.h();
            long j = iw1Var.G.qb;
            if (kn7Var.J != null) {
                kn7Var.K = new Random(j).nextInt(kn7Var.J.size());
                kn7Var.h();
            }
            kn7Var.u(i, bitmap);
            kn7Var.v(this.a);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            iw1Var.i = ofFloat;
            ofFloat.addUpdateListener(new dw1(kn7Var, (byte) 2));
            iw1Var.i.setDuration(250L);
            iw1Var.i.start();
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ ew1(ya4 ya4Var, ua4 ua4Var, int i, pa7 pa7Var, boolean z) {
        this.c = ya4Var;
        this.d = ua4Var;
        this.a = i;
        this.e = pa7Var;
        this.b = z;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
