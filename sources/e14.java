// default package

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class e14 extends View {
    public bn a;
    public ValueAnimator b;
    public float c;

    public TLRPC.Document getDocument() {
        bn bnVar = this.a;
        if (bnVar == null) {
            return null;
        }
        TLRPC.Document document = bnVar.document;
        if (document != null) {
            return document;
        }
        return qm.e(znc.t0, bnVar.getDocumentId());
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
                ofFloat.addUpdateListener(new a02(this, (byte) 22));
                this.b.addListener(new zi2(this, (byte) 18));
                o40.p(5.0f, this.b);
                this.b.setDuration(350L);
                this.b.start();
            }
        }
    }
}
