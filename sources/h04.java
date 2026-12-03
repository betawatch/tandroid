// default package

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class h04 extends View {
    public er5[] a;
    public ul b;
    public om c;
    public ValueAnimator d;
    public float e;

    public TLRPC.Document getDocument() {
        om omVar = this.c;
        if (omVar == null) {
            return null;
        }
        TLRPC.Document document = omVar.document;
        if (document != null) {
            return document;
        }
        return dm.e(xgc.t0, omVar.getDocumentId());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(ol.M(2.0f), ol.M(2.0f), ol.M(2.0f), ol.M(2.0f));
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
                z00.o(5.0f, this.d);
                this.d.setDuration(350L);
                this.d.start();
            }
        }
    }
}
