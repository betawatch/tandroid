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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class oi5 extends FrameLayout implements rle {
    public bwa a;
    public bwa b;
    public ImageView c;
    public ImageView d;
    public byte e;
    public boolean f;
    public int h;
    public byte n;
    public Paint r;

    public final void a(int i, int i2) {
        bwa bwaVar = this.a;
        ane.q(bwaVar);
        ImageView imageView = this.c;
        ane.q(imageView);
        bwaVar.setTextColor(i2);
        bwaVar.setTag(null);
        imageView.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
        imageView.setTag(null);
    }

    public final void b(int i, String str, boolean z) {
        this.a.l(str, false);
        bwa bwaVar = this.b;
        bwaVar.l(null, false);
        ImageView imageView = this.c;
        imageView.setImageResource(i);
        imageView.setVisibility(0);
        bwaVar.setVisibility(8);
        this.d.setVisibility(8);
        imageView.setPadding(0, nm.M(7.0f), 0, 0);
        this.f = z;
        setWillNotDraw(!z);
    }

    public bwa getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.d;
    }

    public bwa getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        ImageView imageView = this.c;
        if (this.f) {
            if (fj6.a0) {
                M = 0.0f;
            } else {
                M = nm.M(imageView.getVisibility() == 0 ? 68.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fj6.a0) {
                i = nm.M(imageView.getVisibility() == 0 ? 68.0f : 20.0f);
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
        bwa bwaVar = this.a;
        ImageView imageView = this.d;
        ImageView imageView2 = this.c;
        int i5 = i4 - i2;
        int i6 = i3 - i;
        bwa bwaVar2 = this.b;
        int textHeight = (i5 - bwaVar2.getTextHeight()) / 2;
        int M2 = fj6.a0 ? nm.M(b2) : 0;
        bwaVar2.layout(M2, textHeight, bwaVar2.getMeasuredWidth() + M2, bwaVar2.getMeasuredHeight() + textHeight);
        int textHeight2 = (i5 - bwaVar.getTextHeight()) / 2;
        if (fj6.a0) {
            M = (getMeasuredWidth() - bwaVar.getMeasuredWidth()) - nm.M(imageView2.getVisibility() == 0 ? this.h : b2);
        } else {
            M = nm.M(imageView2.getVisibility() == 0 ? this.h : b2);
        }
        bwaVar.layout(M, textHeight2, bwaVar.getMeasuredWidth() + M, bwaVar.getMeasuredHeight() + textHeight2);
        if (imageView2.getVisibility() == 0) {
            int M3 = nm.M(5.0f);
            int M4 = !fj6.a0 ? nm.M(b) : (i6 - imageView2.getMeasuredWidth()) - nm.M(b);
            imageView2.layout(M4, M3, imageView2.getMeasuredWidth() + M4, imageView2.getMeasuredHeight() + M3);
        }
        if (imageView.getVisibility() == 0) {
            int measuredHeight = (i5 - imageView.getMeasuredHeight()) / 2;
            int M5 = fj6.a0 ? nm.M(23.0f) : (i6 - imageView.getMeasuredWidth()) - nm.M(23.0f);
            imageView.layout(M5, measuredHeight, imageView.getMeasuredWidth() + M5, imageView.getMeasuredHeight() + measuredHeight);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        ImageView imageView = this.d;
        int size = View.MeasureSpec.getSize(i);
        int M = nm.M(48.0f);
        bwa bwaVar = this.b;
        bwaVar.measure(nu8.g(this.e, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
        this.a.measure(View.MeasureSpec.makeMeasureSpec((size - nm.M(r2 + 71)) - bwaVar.getTextWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
        ImageView imageView2 = this.c;
        if (imageView2.getVisibility() == 0) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        setMeasuredDimension(size, nm.M(50.0f) + (this.f ? 1 : 0));
    }

    public void setOffsetFromImage(int i) {
        this.h = i;
    }

    public void setTextColor(int i) {
        bwa bwaVar = this.a;
        ane.q(bwaVar);
        bwaVar.setTextColor(i);
    }

    @Override // rle
    public final void updateColors() {
        try {
            this.r.setColor(yle.v0(null, yle.Pg, false));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
