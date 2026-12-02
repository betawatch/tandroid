// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public abstract class te5 extends FrameLayout implements xsb {
    public era a;
    public era b;
    public ImageView c;
    public ImageView d;
    public byte e;
    public boolean f;
    public int h;
    public byte n;
    public Paint r;

    public final void a(int i, int i2) {
        era eraVar = this.a;
        cub.q(eraVar);
        ImageView imageView = this.c;
        cub.q(imageView);
        eraVar.setTextColor(i2);
        eraVar.setTag(null);
        imageView.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
        imageView.setTag(null);
    }

    public final void b(int i, String str, boolean z) {
        this.a.l(str, false);
        era eraVar = this.b;
        eraVar.l(null, false);
        ImageView imageView = this.c;
        imageView.setImageResource(i);
        imageView.setVisibility(0);
        eraVar.setVisibility(8);
        this.d.setVisibility(8);
        imageView.setPadding(0, gl.M(7.0f), 0, 0);
        this.f = z;
        setWillNotDraw(!z);
    }

    public era getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.d;
    }

    public era getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        ImageView imageView = this.c;
        if (this.f) {
            if (ue6.a0) {
                M = 0.0f;
            } else {
                M = gl.M(imageView.getVisibility() == 0 ? 68.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ue6.a0) {
                i = gl.M(imageView.getVisibility() == 0 ? 68.0f : 20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, this.r);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CharSequence text = this.a.getText();
        if (TextUtils.isEmpty(text)) {
            return;
        }
        CharSequence text2 = this.b.getText();
        if (TextUtils.isEmpty(text2)) {
            accessibilityNodeInfo.setText(text);
            return;
        }
        accessibilityNodeInfo.setText(((Object) text) + ": " + ((Object) text2));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        byte b = this.n;
        byte b2 = this.e;
        era eraVar = this.a;
        ImageView imageView = this.d;
        ImageView imageView2 = this.c;
        int i5 = i4 - i2;
        int i6 = i3 - i;
        era eraVar2 = this.b;
        int textHeight = (i5 - eraVar2.getTextHeight()) / 2;
        int M2 = ue6.a0 ? gl.M(b2) : 0;
        eraVar2.layout(M2, textHeight, eraVar2.getMeasuredWidth() + M2, eraVar2.getMeasuredHeight() + textHeight);
        int textHeight2 = (i5 - eraVar.getTextHeight()) / 2;
        if (ue6.a0) {
            M = (getMeasuredWidth() - eraVar.getMeasuredWidth()) - gl.M(imageView2.getVisibility() == 0 ? this.h : b2);
        } else {
            M = gl.M(imageView2.getVisibility() == 0 ? this.h : b2);
        }
        eraVar.layout(M, textHeight2, eraVar.getMeasuredWidth() + M, eraVar.getMeasuredHeight() + textHeight2);
        if (imageView2.getVisibility() == 0) {
            int M3 = gl.M(5.0f);
            int M4 = !ue6.a0 ? gl.M(b) : (i6 - imageView2.getMeasuredWidth()) - gl.M(b);
            imageView2.layout(M4, M3, imageView2.getMeasuredWidth() + M4, imageView2.getMeasuredHeight() + M3);
        }
        if (imageView.getVisibility() == 0) {
            int measuredHeight = (i5 - imageView.getMeasuredHeight()) / 2;
            int M5 = ue6.a0 ? gl.M(23.0f) : (i6 - imageView.getMeasuredWidth()) - gl.M(23.0f);
            imageView.layout(M5, measuredHeight, imageView.getMeasuredWidth() + M5, imageView.getMeasuredHeight() + measuredHeight);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        ImageView imageView = this.d;
        int size = View.MeasureSpec.getSize(i);
        int M = gl.M(48.0f);
        era eraVar = this.b;
        eraVar.measure(zo8.f(this.e, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
        this.a.measure(View.MeasureSpec.makeMeasureSpec((size - gl.M(r2 + 71)) - eraVar.getTextWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
        ImageView imageView2 = this.c;
        if (imageView2.getVisibility() == 0) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        setMeasuredDimension(size, gl.M(50.0f) + (this.f ? 1 : 0));
    }

    public void setOffsetFromImage(int i) {
        this.h = i;
    }

    public void setTextColor(int i) {
        era eraVar = this.a;
        cub.q(eraVar);
        eraVar.setTextColor(i);
    }

    @Override // xsb
    public final void updateColors() {
        try {
            this.r.setColor(etb.w0(null, etb.Xg, false));
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
