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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class gh5 extends FrameLayout implements bwb {
    public kua a;
    public kua b;
    public ImageView c;
    public ImageView d;
    public byte e;
    public boolean f;
    public int h;
    public byte n;
    public Paint r;

    public final void a(int i, int i2) {
        kua kuaVar = this.a;
        hxb.q(kuaVar);
        ImageView imageView = this.c;
        hxb.q(imageView);
        kuaVar.setTextColor(i2);
        kuaVar.setTag(null);
        imageView.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
        imageView.setTag(null);
    }

    public final void b(int i, String str, boolean z) {
        this.a.l(str, false);
        kua kuaVar = this.b;
        kuaVar.l(null, false);
        ImageView imageView = this.c;
        imageView.setImageResource(i);
        imageView.setVisibility(0);
        kuaVar.setVisibility(8);
        this.d.setVisibility(8);
        imageView.setPadding(0, am.M(7.0f), 0, 0);
        this.f = z;
        setWillNotDraw(!z);
    }

    public kua getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.d;
    }

    public kua getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        ImageView imageView = this.c;
        if (this.f) {
            if (jh6.a0) {
                M = 0.0f;
            } else {
                M = am.M(imageView.getVisibility() == 0 ? 68.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (jh6.a0) {
                i = am.M(imageView.getVisibility() == 0 ? 68.0f : 20.0f);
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
        kua kuaVar = this.a;
        ImageView imageView = this.d;
        ImageView imageView2 = this.c;
        int i5 = i4 - i2;
        int i6 = i3 - i;
        kua kuaVar2 = this.b;
        int textHeight = (i5 - kuaVar2.getTextHeight()) / 2;
        int M2 = jh6.a0 ? am.M(b2) : 0;
        kuaVar2.layout(M2, textHeight, kuaVar2.getMeasuredWidth() + M2, kuaVar2.getMeasuredHeight() + textHeight);
        int textHeight2 = (i5 - kuaVar.getTextHeight()) / 2;
        if (jh6.a0) {
            M = (getMeasuredWidth() - kuaVar.getMeasuredWidth()) - am.M(imageView2.getVisibility() == 0 ? this.h : b2);
        } else {
            M = am.M(imageView2.getVisibility() == 0 ? this.h : b2);
        }
        kuaVar.layout(M, textHeight2, kuaVar.getMeasuredWidth() + M, kuaVar.getMeasuredHeight() + textHeight2);
        if (imageView2.getVisibility() == 0) {
            int M3 = am.M(5.0f);
            int M4 = !jh6.a0 ? am.M(b) : (i6 - imageView2.getMeasuredWidth()) - am.M(b);
            imageView2.layout(M4, M3, imageView2.getMeasuredWidth() + M4, imageView2.getMeasuredHeight() + M3);
        }
        if (imageView.getVisibility() == 0) {
            int measuredHeight = (i5 - imageView.getMeasuredHeight()) / 2;
            int M5 = jh6.a0 ? am.M(23.0f) : (i6 - imageView.getMeasuredWidth()) - am.M(23.0f);
            imageView.layout(M5, measuredHeight, imageView.getMeasuredWidth() + M5, imageView.getMeasuredHeight() + measuredHeight);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        ImageView imageView = this.d;
        int size = View.MeasureSpec.getSize(i);
        int M = am.M(48.0f);
        kua kuaVar = this.b;
        kuaVar.measure(zr8.f(this.e, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), TLObject.FLAG_30));
        this.a.measure(View.MeasureSpec.makeMeasureSpec((size - am.M(r2 + 71)) - kuaVar.getTextWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), TLObject.FLAG_30));
        ImageView imageView2 = this.c;
        if (imageView2.getVisibility() == 0) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        setMeasuredDimension(size, am.M(50.0f) + (this.f ? 1 : 0));
    }

    public void setOffsetFromImage(int i) {
        this.h = i;
    }

    public void setTextColor(int i) {
        kua kuaVar = this.a;
        hxb.q(kuaVar);
        kuaVar.setTextColor(i);
    }

    @Override // bwb
    public final void updateColors() {
        try {
            this.r.setColor(jwb.x0(null, jwb.Vg, false));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
