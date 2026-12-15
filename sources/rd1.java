// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rd1 implements k1d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TextPaint b;

    public /* synthetic */ rd1(TextPaint textPaint, byte b) {
        this.a = b;
        this.b = textPaint;
    }

    public final float a(CharSequence charSequence) {
        byte b = this.a;
        TextPaint textPaint = this.b;
        switch (b) {
        }
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    @Override // k1d
    public final void d(float f, float f2, int i) {
        this.b.setShadowLayer(f, 0.0f, f2, i);
    }
}
