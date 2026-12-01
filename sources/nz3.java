// default package

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class nz3 extends View {
    public lq5[] a;
    public ml b;
    public gm c;
    public ValueAnimator d;
    public float e;

    public TLRPC.Document getDocument() {
        gm gmVar = this.c;
        if (gmVar == null) {
            return null;
        }
        TLRPC.Document document = gmVar.document;
        if (document != null) {
            return document;
        }
        return vl.e(bgc.t0, gmVar.getDocumentId());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(2.0f));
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
                ofFloat.addUpdateListener(new ts1(this, (byte) 23));
                this.d.addListener(new rh2(this, (byte) 18));
                m00.o(5.0f, this.d);
                this.d.setDuration(350L);
                this.d.start();
            }
        }
    }
}
