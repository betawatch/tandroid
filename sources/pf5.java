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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class pf5 extends FrameLayout implements tue {
    public kpa a;
    public kpa b;
    public ImageView c;
    public ImageView d;
    public byte e;
    public boolean f;
    public int h;
    public byte n;
    public Paint r;

    public final void a(int i, int i2) {
        kpa kpaVar = this.a;
        bwe.q(kpaVar);
        ImageView imageView = this.c;
        bwe.q(imageView);
        kpaVar.setTextColor(i2);
        kpaVar.setTag(null);
        imageView.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
        imageView.setTag(null);
    }

    public final void b(int i, String str, boolean z) {
        this.a.l(str, false);
        kpa kpaVar = this.b;
        kpaVar.l(null, false);
        ImageView imageView = this.c;
        imageView.setImageResource(i);
        imageView.setVisibility(0);
        kpaVar.setVisibility(8);
        this.d.setVisibility(8);
        imageView.setPadding(0, pm.M(7.0f), 0, 0);
        this.f = z;
        setWillNotDraw(!z);
    }

    public kpa getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.d;
    }

    public kpa getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        ImageView imageView = this.c;
        if (this.f) {
            if (rf6.a0) {
                M = 0.0f;
            } else {
                M = pm.M(imageView.getVisibility() == 0 ? 68.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (rf6.a0) {
                i = pm.M(imageView.getVisibility() == 0 ? 68.0f : 20.0f);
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
        kpa kpaVar = this.a;
        ImageView imageView = this.d;
        ImageView imageView2 = this.c;
        int i5 = i4 - i2;
        int i6 = i3 - i;
        kpa kpaVar2 = this.b;
        int textHeight = (i5 - kpaVar2.getTextHeight()) / 2;
        int M2 = rf6.a0 ? pm.M(b2) : 0;
        kpaVar2.layout(M2, textHeight, kpaVar2.getMeasuredWidth() + M2, kpaVar2.getMeasuredHeight() + textHeight);
        int textHeight2 = (i5 - kpaVar.getTextHeight()) / 2;
        if (rf6.a0) {
            M = (getMeasuredWidth() - kpaVar.getMeasuredWidth()) - pm.M(imageView2.getVisibility() == 0 ? this.h : b2);
        } else {
            M = pm.M(imageView2.getVisibility() == 0 ? this.h : b2);
        }
        kpaVar.layout(M, textHeight2, kpaVar.getMeasuredWidth() + M, kpaVar.getMeasuredHeight() + textHeight2);
        if (imageView2.getVisibility() == 0) {
            int M3 = pm.M(5.0f);
            int M4 = !rf6.a0 ? pm.M(b) : (i6 - imageView2.getMeasuredWidth()) - pm.M(b);
            imageView2.layout(M4, M3, imageView2.getMeasuredWidth() + M4, imageView2.getMeasuredHeight() + M3);
        }
        if (imageView.getVisibility() == 0) {
            int measuredHeight = (i5 - imageView.getMeasuredHeight()) / 2;
            int M5 = rf6.a0 ? pm.M(23.0f) : (i6 - imageView.getMeasuredWidth()) - pm.M(23.0f);
            imageView.layout(M5, measuredHeight, imageView.getMeasuredWidth() + M5, imageView.getMeasuredHeight() + measuredHeight);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        ImageView imageView = this.d;
        int size = View.MeasureSpec.getSize(i);
        int M = pm.M(48.0f);
        kpa kpaVar = this.b;
        kpaVar.measure(qp8.g(this.e, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
        this.a.measure(View.MeasureSpec.makeMeasureSpec((size - pm.M(r2 + 71)) - kpaVar.getTextWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
        ImageView imageView2 = this.c;
        if (imageView2.getVisibility() == 0) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        setMeasuredDimension(size, pm.M(50.0f) + (this.f ? 1 : 0));
    }

    public void setOffsetFromImage(int i) {
        this.h = i;
    }

    public void setTextColor(int i) {
        kpa kpaVar = this.a;
        bwe.q(kpaVar);
        kpaVar.setTextColor(i);
    }

    @Override // tue
    public final void updateColors() {
        try {
            this.r.setColor(ave.v0(null, ave.Pg, false));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
