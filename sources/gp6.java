// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class gp6 extends FrameLayout {
    public final qua a;
    public final qua b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final iwb h;

    public gp6(Context context, iwb iwbVar) {
        super(context);
        this.e = 0;
        this.f = 71;
        this.h = iwbVar;
        qua quaVar = new qua(context);
        this.a = quaVar;
        lxb.W(quaVar, nwb.G6, iwbVar);
        quaVar.setTextSize(16);
        quaVar.setGravity(kh6.a0 ? 5 : 3);
        addView(quaVar);
        qua quaVar2 = new qua(context);
        this.b = quaVar2;
        lxb.W(quaVar2, nwb.I6, iwbVar);
        quaVar2.setTextSize(16);
        quaVar2.setGravity(kh6.a0 ? 3 : 5);
        addView(quaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        lxb.s(imageView, nwb.m6, iwbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        qua quaVar = this.a;
        iwb iwbVar = this.h;
        lxb.W(quaVar, i2, iwbVar);
        quaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        lxb.s(imageView, i, iwbVar, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = bm.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return bm.M(56.0f);
    }

    public qua getTextView() {
        return this.a;
    }

    public qua getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            int i = this.e;
            iwb iwbVar = this.h;
            if (i != 0) {
                nwb.k0.setColor(nwb.w0(i, iwbVar));
            }
            canvas.drawLine(bm.M(this.f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, this.e != 0 ? nwb.k0 : nwb.V0("paintDivider", iwbVar));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = i3 - i;
        qua quaVar = this.b;
        int textHeight = (i5 - quaVar.getTextHeight()) / 2;
        int M = kh6.a0 ? bm.M(24.0f) : 0;
        quaVar.layout(M, textHeight, quaVar.getMeasuredWidth() + M, quaVar.getMeasuredHeight() + textHeight);
        qua quaVar2 = this.a;
        int textHeight2 = (i5 - quaVar2.getTextHeight()) / 2;
        int M2 = !kh6.a0 ? bm.M(this.f) : bm.M(24.0f);
        quaVar2.layout(M2, textHeight2, quaVar2.getMeasuredWidth() + M2, quaVar2.getMeasuredHeight() + textHeight2);
        int M3 = bm.M(9.0f);
        boolean z2 = kh6.a0;
        ImageView imageView = this.c;
        int M4 = !z2 ? bm.M(21.0f) : (i6 - imageView.getMeasuredWidth()) - bm.M(21.0f);
        imageView.layout(M4, M3, imageView.getMeasuredWidth() + M4, imageView.getMeasuredHeight() + M3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = bm.M(48.0f);
        this.b.measure(js8.f(24.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        this.a.measure(js8.f(this.f + 24, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        this.c.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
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
