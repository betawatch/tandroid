// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class sw6 extends FrameLayout {
    public final q4b a;
    public final q4b b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final z6c h;

    public sw6(Context context, z6c z6cVar) {
        super(context);
        this.e = 0;
        this.f = 71;
        this.h = z6cVar;
        q4b q4bVar = new q4b(context);
        this.a = q4bVar;
        f8c.W(q4bVar, d7c.A6, z6cVar);
        q4bVar.setTextSize(16);
        q4bVar.setGravity(uo6.a0 ? 5 : 3);
        addView(q4bVar);
        q4b q4bVar2 = new q4b(context);
        this.b = q4bVar2;
        f8c.W(q4bVar2, d7c.C6, z6cVar);
        q4bVar2.setTextSize(16);
        q4bVar2.setGravity(uo6.a0 ? 3 : 5);
        addView(q4bVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        f8c.s(imageView, d7c.g6, z6cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        q4b q4bVar = this.a;
        z6c z6cVar = this.h;
        f8c.W(q4bVar, i2, z6cVar);
        q4bVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        f8c.s(imageView, i, z6cVar, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = cn.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return cn.M(56.0f);
    }

    public q4b getTextView() {
        return this.a;
    }

    public q4b getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            int i = this.e;
            z6c z6cVar = this.h;
            if (i != 0) {
                d7c.i0.setColor(d7c.u0(i, z6cVar));
            }
            canvas.drawLine(cn.M(this.f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, this.e != 0 ? d7c.i0 : d7c.V0(z6cVar));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = i3 - i;
        q4b q4bVar = this.b;
        int textHeight = (i5 - q4bVar.getTextHeight()) / 2;
        int M = uo6.a0 ? cn.M(24.0f) : 0;
        q4bVar.layout(M, textHeight, q4bVar.getMeasuredWidth() + M, q4bVar.getMeasuredHeight() + textHeight);
        q4b q4bVar2 = this.a;
        int textHeight2 = (i5 - q4bVar2.getTextHeight()) / 2;
        int M2 = !uo6.a0 ? cn.M(this.f) : cn.M(24.0f);
        q4bVar2.layout(M2, textHeight2, q4bVar2.getMeasuredWidth() + M2, q4bVar2.getMeasuredHeight() + textHeight2);
        int M3 = cn.M(9.0f);
        boolean z2 = uo6.a0;
        ImageView imageView = this.c;
        int M4 = !z2 ? cn.M(21.0f) : (i6 - imageView.getMeasuredWidth()) - cn.M(21.0f);
        imageView.layout(M4, M3, imageView.getMeasuredWidth() + M4, imageView.getMeasuredHeight() + M3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = cn.M(48.0f);
        this.b.measure(k09.g(24.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_30));
        this.a.measure(k09.g(this.f + 24, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_30));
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
