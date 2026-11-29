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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class nd5 extends FrameLayout implements tqb {
    public yoa a;
    public yoa b;
    public ImageView c;
    public ImageView d;
    public byte e;
    public boolean f;
    public int h;
    public byte n;
    public Paint r;

    public final void a(int i, int i2) {
        yoa yoaVar = this.a;
        asb.q(yoaVar);
        ImageView imageView = this.c;
        asb.q(imageView);
        yoaVar.setTextColor(i2);
        yoaVar.setTag(null);
        imageView.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
        imageView.setTag(null);
    }

    public final void b(int i, String str, boolean z) {
        this.a.l(str, false);
        yoa yoaVar = this.b;
        yoaVar.l(null, false);
        ImageView imageView = this.c;
        imageView.setImageResource(i);
        imageView.setVisibility(0);
        yoaVar.setVisibility(8);
        this.d.setVisibility(8);
        imageView.setPadding(0, hm.L(7.0f), 0, 0);
        this.f = z;
        setWillNotDraw(!z);
    }

    public yoa getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.d;
    }

    public yoa getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float L;
        int i;
        ImageView imageView = this.c;
        if (this.f) {
            if (nd6.a0) {
                L = 0.0f;
            } else {
                L = hm.L(imageView.getVisibility() == 0 ? 68.0f : 20.0f);
            }
            float f = L;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (nd6.a0) {
                i = hm.L(imageView.getVisibility() == 0 ? 68.0f : 20.0f);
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
        int L;
        byte b = this.n;
        byte b2 = this.e;
        yoa yoaVar = this.a;
        ImageView imageView = this.d;
        ImageView imageView2 = this.c;
        int i5 = i4 - i2;
        int i6 = i3 - i;
        yoa yoaVar2 = this.b;
        int textHeight = (i5 - yoaVar2.getTextHeight()) / 2;
        int L2 = nd6.a0 ? hm.L(b2) : 0;
        yoaVar2.layout(L2, textHeight, yoaVar2.getMeasuredWidth() + L2, yoaVar2.getMeasuredHeight() + textHeight);
        int textHeight2 = (i5 - yoaVar.getTextHeight()) / 2;
        if (nd6.a0) {
            L = (getMeasuredWidth() - yoaVar.getMeasuredWidth()) - hm.L(imageView2.getVisibility() == 0 ? this.h : b2);
        } else {
            L = hm.L(imageView2.getVisibility() == 0 ? this.h : b2);
        }
        yoaVar.layout(L, textHeight2, yoaVar.getMeasuredWidth() + L, yoaVar.getMeasuredHeight() + textHeight2);
        if (imageView2.getVisibility() == 0) {
            int L3 = hm.L(5.0f);
            int L4 = !nd6.a0 ? hm.L(b) : (i6 - imageView2.getMeasuredWidth()) - hm.L(b);
            imageView2.layout(L4, L3, imageView2.getMeasuredWidth() + L4, imageView2.getMeasuredHeight() + L3);
        }
        if (imageView.getVisibility() == 0) {
            int measuredHeight = (i5 - imageView.getMeasuredHeight()) / 2;
            int L5 = nd6.a0 ? hm.L(23.0f) : (i6 - imageView.getMeasuredWidth()) - hm.L(23.0f);
            imageView.layout(L5, measuredHeight, imageView.getMeasuredWidth() + L5, imageView.getMeasuredHeight() + measuredHeight);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        ImageView imageView = this.d;
        int size = View.MeasureSpec.getSize(i);
        int L = hm.L(48.0f);
        yoa yoaVar = this.b;
        yoaVar.measure(um8.f(this.e, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), TLObject.FLAG_30));
        this.a.measure(View.MeasureSpec.makeMeasureSpec((size - hm.L(r2 + 71)) - yoaVar.getTextWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), TLObject.FLAG_30));
        ImageView imageView2 = this.c;
        if (imageView2.getVisibility() == 0) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(L, TLObject.FLAG_31));
        }
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(L, TLObject.FLAG_31));
        }
        setMeasuredDimension(size, hm.L(50.0f) + (this.f ? 1 : 0));
    }

    public void setOffsetFromImage(int i) {
        this.h = i;
    }

    public void setTextColor(int i) {
        yoa yoaVar = this.a;
        asb.q(yoaVar);
        yoaVar.setTextColor(i);
    }

    @Override // tqb
    public final void updateColors() {
        try {
            this.r.setColor(brb.w0(null, brb.Xg, false));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
