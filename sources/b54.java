// default package

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class b54 extends View {
    public ao a;
    public ValueAnimator b;
    public float c;

    public TLRPC.Document getDocument() {
        ao aoVar = this.a;
        if (aoVar == null) {
            return null;
        }
        TLRPC.Document document = aoVar.document;
        if (document != null) {
            return document;
        }
        return pn.e(mfe.w0, aoVar.getDocumentId());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(an.M(2.0f), an.M(2.0f), an.M(2.0f), an.M(2.0f));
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
                ofFloat.addUpdateListener(new vu1(this, (byte) 24));
                this.b.addListener(new qi2((Object) this, (byte) 21));
                w50.p(5.0f, this.b);
                this.b.setDuration(350L);
                this.b.start();
            }
        }
    }
}
