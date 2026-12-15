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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class di5 extends FrameLayout implements vxb {
    public vva a;
    public vva b;
    public ImageView c;
    public ImageView d;
    public byte e;
    public boolean f;
    public int h;
    public byte n;
    public Paint r;

    public final void a(int i, int i2) {
        vva vvaVar = this.a;
        ezb.q(vvaVar);
        ImageView imageView = this.c;
        ezb.q(imageView);
        vvaVar.setTextColor(i2);
        vvaVar.setTag(null);
        imageView.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
        imageView.setTag(null);
    }

    public final void b(int i, String str, boolean z) {
        this.a.l(str, false);
        vva vvaVar = this.b;
        vvaVar.l(null, false);
        ImageView imageView = this.c;
        imageView.setImageResource(i);
        imageView.setVisibility(0);
        vvaVar.setVisibility(8);
        this.d.setVisibility(8);
        imageView.setPadding(0, bm.M(7.0f), 0, 0);
        this.f = z;
        setWillNotDraw(!z);
    }

    public vva getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.d;
    }

    public vva getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        ImageView imageView = this.c;
        if (this.f) {
            if (hi6.a0) {
                M = 0.0f;
            } else {
                M = bm.M(imageView.getVisibility() == 0 ? 68.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (hi6.a0) {
                i = bm.M(imageView.getVisibility() == 0 ? 68.0f : 20.0f);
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
        vva vvaVar = this.a;
        ImageView imageView = this.d;
        ImageView imageView2 = this.c;
        int i5 = i4 - i2;
        int i6 = i3 - i;
        vva vvaVar2 = this.b;
        int textHeight = (i5 - vvaVar2.getTextHeight()) / 2;
        int M2 = hi6.a0 ? bm.M(b2) : 0;
        vvaVar2.layout(M2, textHeight, vvaVar2.getMeasuredWidth() + M2, vvaVar2.getMeasuredHeight() + textHeight);
        int textHeight2 = (i5 - vvaVar.getTextHeight()) / 2;
        if (hi6.a0) {
            M = (getMeasuredWidth() - vvaVar.getMeasuredWidth()) - bm.M(imageView2.getVisibility() == 0 ? this.h : b2);
        } else {
            M = bm.M(imageView2.getVisibility() == 0 ? this.h : b2);
        }
        vvaVar.layout(M, textHeight2, vvaVar.getMeasuredWidth() + M, vvaVar.getMeasuredHeight() + textHeight2);
        if (imageView2.getVisibility() == 0) {
            int M3 = bm.M(5.0f);
            int M4 = !hi6.a0 ? bm.M(b) : (i6 - imageView2.getMeasuredWidth()) - bm.M(b);
            imageView2.layout(M4, M3, imageView2.getMeasuredWidth() + M4, imageView2.getMeasuredHeight() + M3);
        }
        if (imageView.getVisibility() == 0) {
            int measuredHeight = (i5 - imageView.getMeasuredHeight()) / 2;
            int M5 = hi6.a0 ? bm.M(23.0f) : (i6 - imageView.getMeasuredWidth()) - bm.M(23.0f);
            imageView.layout(M5, measuredHeight, imageView.getMeasuredWidth() + M5, imageView.getMeasuredHeight() + measuredHeight);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        ImageView imageView = this.d;
        int size = View.MeasureSpec.getSize(i);
        int M = bm.M(48.0f);
        vva vvaVar = this.b;
        vvaVar.measure(ct8.f(this.e, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        this.a.measure(View.MeasureSpec.makeMeasureSpec((size - bm.M(r2 + 71)) - vvaVar.getTextWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        ImageView imageView2 = this.c;
        if (imageView2.getVisibility() == 0) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        setMeasuredDimension(size, bm.M(50.0f) + (this.f ? 1 : 0));
    }

    public void setOffsetFromImage(int i) {
        this.h = i;
    }

    public void setTextColor(int i) {
        vva vvaVar = this.a;
        ezb.q(vvaVar);
        vvaVar.setTextColor(i);
    }

    @Override // vxb
    public final void updateColors() {
        try {
            this.r.setColor(cyb.v0(null, cyb.Pg, false));
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
