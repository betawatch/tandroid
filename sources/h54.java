// default package

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class h54 extends View {
    public co a;
    public ValueAnimator b;
    public float c;

    public TLRPC.Document getDocument() {
        co coVar = this.a;
        if (coVar == null) {
            return null;
        }
        TLRPC.Document document = coVar.document;
        if (document != null) {
            return document;
        }
        return rn.e(hwc.w0, coVar.getDocumentId());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(cn.M(2.0f), cn.M(2.0f), cn.M(2.0f), cn.M(2.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        ValueAnimator valueAnimator;
        if (isPressed() != z) {
            super.setPressed(z);
            invalidate();
            if (z && (valueAnimator = this.b) != null) {
                valueAnimator.removeAllListeners();
                this.b.cancel();
            }
            if (z) {
                return;
            }
            float f = this.c;
            if (f != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                this.b = ofFloat;
                ofFloat.addUpdateListener(new cv1(this, (byte) 24));
                this.b.addListener(new zi2((Object) this, (byte) 21));
                y50.p(5.0f, this.b);
                this.b.setDuration(350L);
                this.b.start();
            }
        }
    }
}
