// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class lwe extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pxe b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lwe(pxe pxeVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = pxeVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSetPressed(boolean z) {
        switch (this.a) {
            case 0:
                break;
            default:
                super.dispatchSetPressed(z);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        switch (this.a) {
            case 0:
                pxe pxeVar = this.b;
                if (pxeVar.y0) {
                    za zaVar = pxeVar.a;
                    i = -(zaVar != null ? zaVar.getPaddingTop() : 0);
                } else {
                    i = 0;
                }
                canvas.save();
                int width = getWidth();
                int height = getHeight();
                za zaVar2 = pxeVar.a;
                canvas.clipRect(0, i, width, (zaVar2 != null ? zaVar2.getPaddingBottom() : 0) + height);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 0:
                super.onAttachedToWindow();
                if (getParent() instanceof ViewGroup) {
                    ((ViewGroup) getParent()).setClipChildren(false);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                pxe pxeVar = this.b;
                zt1 zt1Var = pxeVar.A0;
                za zaVar = pxeVar.a;
                int i5 = -(zaVar != null ? zaVar.getPaddingTop() : 0);
                int i6 = i3 - i;
                int i7 = i4 - i2;
                za zaVar2 = pxeVar.a;
                zt1Var.layout(0, i5, i6, (zaVar2 != null ? zaVar2.getPaddingBottom() : 0) + i7);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        pxe pxeVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                pxeVar.s1(0);
                pxeVar.s1(1);
                zt1 zt1Var = pxeVar.A0;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                za zaVar = pxeVar.a;
                int paddingTop = (zaVar != null ? zaVar.getPaddingTop() : 0) + size2;
                za zaVar2 = pxeVar.a;
                zt1Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec((zaVar2 != null ? zaVar2.getPaddingBottom() : 0) + paddingTop, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                setMeasuredDimension(getMeasuredWidth(), (int) Math.ceil(pxeVar.W.c(an.M(4.0f))));
                break;
        }
    }

    private final void a(boolean z) {
    }
}
