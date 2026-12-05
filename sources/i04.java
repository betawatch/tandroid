// default package

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class i04 extends View {
    public nr5[] a;
    public vl b;
    public pm c;
    public ValueAnimator d;
    public float e;

    public TLRPC.Document getDocument() {
        pm pmVar = this.c;
        if (pmVar == null) {
            return null;
        }
        TLRPC.Document document = pmVar.document;
        if (document != null) {
            return document;
        }
        return em.e(nic.t0, pmVar.getDocumentId());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(pl.M(2.0f), pl.M(2.0f), pl.M(2.0f), pl.M(2.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        ValueAnimator valueAnimator;
        if (isPressed() != z) {
            super.setPressed(z);
            invalidate();
            if (z && (valueAnimator = this.d) != null) {
                valueAnimator.removeAllListeners();
                this.d.cancel();
            }
            if (z) {
                return;
            }
            float f = this.e;
            if (f != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                this.d = ofFloat;
                ofFloat.addUpdateListener(new gt1(this, (byte) 23));
                this.d.addListener(new ei2(this, (byte) 18));
                a10.o(5.0f, this.d);
                this.d.setDuration(350L);
                this.d.start();
            }
        }
    }
}
