// default package

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class f04 extends View {
    public pn a;
    public ValueAnimator b;
    public float c;

    public TLRPC.Document getDocument() {
        pn pnVar = this.a;
        if (pnVar == null) {
            return null;
        }
        TLRPC.Document document = pnVar.document;
        if (document != null) {
            return document;
        }
        return en.e(zhf.w0, pnVar.getDocumentId());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(pm.M(2.0f), pm.M(2.0f), pm.M(2.0f), pm.M(2.0f));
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
                ofFloat.addUpdateListener(new ls1(this, (byte) 24));
                this.b.addListener(new qf2((Object) this, (byte) 20));
                c50.p(5.0f, this.b);
                this.b.setDuration(350L);
                this.b.start();
            }
        }
    }
}
