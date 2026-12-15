// default package

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class f14 extends View {
    public vt5[] a;
    public hm b;
    public bn c;
    public ValueAnimator d;
    public float e;

    public TLRPC.Document getDocument() {
        bn bnVar = this.c;
        if (bnVar == null) {
            return null;
        }
        TLRPC.Document document = bnVar.document;
        if (document != null) {
            return document;
        }
        return qm.e(glc.t0, bnVar.getDocumentId());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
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
                ofFloat.addUpdateListener(new h02(this, (byte) 22));
                this.d.addListener(new zi2(this, (byte) 18));
                o40.p(5.0f, this.d);
                this.d.setDuration(350L);
                this.d.start();
            }
        }
    }
}
