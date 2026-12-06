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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class cg5 extends FrameLayout implements kvb {
    public tta a;
    public tta b;
    public ImageView c;
    public ImageView d;
    public byte e;
    public boolean f;
    public int h;
    public byte n;
    public Paint r;

    public final void a(int i, int i2) {
        tta ttaVar = this.a;
        qwb.q(ttaVar);
        ImageView imageView = this.c;
        qwb.q(imageView);
        ttaVar.setTextColor(i2);
        ttaVar.setTag(null);
        imageView.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
        imageView.setTag(null);
    }

    public final void b(int i, String str, boolean z) {
        this.a.l(str, false);
        tta ttaVar = this.b;
        ttaVar.l(null, false);
        ImageView imageView = this.c;
        imageView.setImageResource(i);
        imageView.setVisibility(0);
        ttaVar.setVisibility(8);
        this.d.setVisibility(8);
        imageView.setPadding(0, ul.M(7.0f), 0, 0);
        this.f = z;
        setWillNotDraw(!z);
    }

    public tta getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.d;
    }

    public tta getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        ImageView imageView = this.c;
        if (this.f) {
            if (fg6.a0) {
                M = 0.0f;
            } else {
                M = ul.M(imageView.getVisibility() == 0 ? 68.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fg6.a0) {
                i = ul.M(imageView.getVisibility() == 0 ? 68.0f : 20.0f);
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
        tta ttaVar = this.a;
        ImageView imageView = this.d;
        ImageView imageView2 = this.c;
        int i5 = i4 - i2;
        int i6 = i3 - i;
        tta ttaVar2 = this.b;
        int textHeight = (i5 - ttaVar2.getTextHeight()) / 2;
        int M2 = fg6.a0 ? ul.M(b2) : 0;
        ttaVar2.layout(M2, textHeight, ttaVar2.getMeasuredWidth() + M2, ttaVar2.getMeasuredHeight() + textHeight);
        int textHeight2 = (i5 - ttaVar.getTextHeight()) / 2;
        if (fg6.a0) {
            M = (getMeasuredWidth() - ttaVar.getMeasuredWidth()) - ul.M(imageView2.getVisibility() == 0 ? this.h : b2);
        } else {
            M = ul.M(imageView2.getVisibility() == 0 ? this.h : b2);
        }
        ttaVar.layout(M, textHeight2, ttaVar.getMeasuredWidth() + M, ttaVar.getMeasuredHeight() + textHeight2);
        if (imageView2.getVisibility() == 0) {
            int M3 = ul.M(5.0f);
            int M4 = !fg6.a0 ? ul.M(b) : (i6 - imageView2.getMeasuredWidth()) - ul.M(b);
            imageView2.layout(M4, M3, imageView2.getMeasuredWidth() + M4, imageView2.getMeasuredHeight() + M3);
        }
        if (imageView.getVisibility() == 0) {
            int measuredHeight = (i5 - imageView.getMeasuredHeight()) / 2;
            int M5 = fg6.a0 ? ul.M(23.0f) : (i6 - imageView.getMeasuredWidth()) - ul.M(23.0f);
            imageView.layout(M5, measuredHeight, imageView.getMeasuredWidth() + M5, imageView.getMeasuredHeight() + measuredHeight);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        ImageView imageView = this.d;
        int size = View.MeasureSpec.getSize(i);
        int M = ul.M(48.0f);
        tta ttaVar = this.b;
        ttaVar.measure(er8.f(this.e, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_30));
        this.a.measure(View.MeasureSpec.makeMeasureSpec((size - ul.M(r2 + 71)) - ttaVar.getTextWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_30));
        ImageView imageView2 = this.c;
        if (imageView2.getVisibility() == 0) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        setMeasuredDimension(size, ul.M(50.0f) + (this.f ? 1 : 0));
    }

    public void setOffsetFromImage(int i) {
        this.h = i;
    }

    public void setTextColor(int i) {
        tta ttaVar = this.a;
        qwb.q(ttaVar);
        ttaVar.setTextColor(i);
    }

    @Override // kvb
    public final void updateColors() {
        try {
            this.r.setColor(svb.x0(null, svb.Vg, false));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
