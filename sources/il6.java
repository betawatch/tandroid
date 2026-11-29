// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class il6 extends FrameLayout {
    public final yoa a;
    public final yoa b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;

    public il6(Context context) {
        super(context);
        this.e = 0;
        this.f = 71;
        yoa yoaVar = new yoa(context);
        this.a = yoaVar;
        asb.W(yoaVar, brb.G6, null);
        yoaVar.setTextSize(16);
        yoaVar.setGravity(nd6.a0 ? 5 : 3);
        addView(yoaVar);
        yoa yoaVar2 = new yoa(context);
        this.b = yoaVar2;
        asb.W(yoaVar2, brb.I6, null);
        yoaVar2.setTextSize(16);
        yoaVar2.setGravity(nd6.a0 ? 3 : 5);
        addView(yoaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        asb.s(imageView, brb.m6, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        yoa yoaVar = this.a;
        asb.W(yoaVar, i2, null);
        yoaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        asb.s(imageView, i, null, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int L = hm.L(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, L, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return hm.L(56.0f);
    }

    public yoa getTextView() {
        return this.a;
    }

    public yoa getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            int i = this.e;
            if (i != 0) {
                brb.k0.setColor(brb.w0(null, i, false));
            }
            canvas.drawLine(hm.L(this.f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, this.e != 0 ? brb.k0 : brb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = i3 - i;
        yoa yoaVar = this.b;
        int textHeight = (i5 - yoaVar.getTextHeight()) / 2;
        int L = nd6.a0 ? hm.L(24.0f) : 0;
        yoaVar.layout(L, textHeight, yoaVar.getMeasuredWidth() + L, yoaVar.getMeasuredHeight() + textHeight);
        yoa yoaVar2 = this.a;
        int textHeight2 = (i5 - yoaVar2.getTextHeight()) / 2;
        int L2 = !nd6.a0 ? hm.L(this.f) : hm.L(24.0f);
        yoaVar2.layout(L2, textHeight2, yoaVar2.getMeasuredWidth() + L2, yoaVar2.getMeasuredHeight() + textHeight2);
        int L3 = hm.L(9.0f);
        boolean z2 = nd6.a0;
        ImageView imageView = this.c;
        int L4 = !z2 ? hm.L(21.0f) : (i6 - imageView.getMeasuredWidth()) - hm.L(21.0f);
        imageView.layout(L4, L3, imageView.getMeasuredWidth() + L4, imageView.getMeasuredHeight() + L3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int L = hm.L(48.0f);
        this.b.measure(um8.f(24.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), TLObject.FLAG_30));
        this.a.measure(um8.f(this.f + 24, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), TLObject.FLAG_30));
        this.c.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(L, TLObject.FLAG_31));
        setMeasuredDimension(size, getFullHeight() + (this.d ? 1 : 0));
    }

    public void setDividerColor(int i) {
        this.e = i;
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }

    public void setTextLeft(int i) {
        this.f = i;
        requestLayout();
    }
}
