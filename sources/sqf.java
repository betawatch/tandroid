// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class sqf extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wrf b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sqf(wrf wrfVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = wrfVar;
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
                wrf wrfVar = this.b;
                if (wrfVar.y0) {
                    xa xaVar = wrfVar.a;
                    i = -(xaVar != null ? xaVar.getPaddingTop() : 0);
                } else {
                    i = 0;
                }
                canvas.save();
                int width = getWidth();
                int height = getHeight();
                xa xaVar2 = wrfVar.a;
                canvas.clipRect(0, i, width, (xaVar2 != null ? xaVar2.getPaddingBottom() : 0) + height);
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
                wrf wrfVar = this.b;
                os1 os1Var = wrfVar.A0;
                xa xaVar = wrfVar.a;
                int i5 = -(xaVar != null ? xaVar.getPaddingTop() : 0);
                int i6 = i3 - i;
                int i7 = i4 - i2;
                xa xaVar2 = wrfVar.a;
                os1Var.layout(0, i5, i6, (xaVar2 != null ? xaVar2.getPaddingBottom() : 0) + i7);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        wrf wrfVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                wrfVar.s1(0);
                wrfVar.s1(1);
                os1 os1Var = wrfVar.A0;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                xa xaVar = wrfVar.a;
                int paddingTop = (xaVar != null ? xaVar.getPaddingTop() : 0) + size2;
                xa xaVar2 = wrfVar.a;
                os1Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec((xaVar2 != null ? xaVar2.getPaddingBottom() : 0) + paddingTop, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                setMeasuredDimension(getMeasuredWidth(), (int) Math.ceil(wrfVar.W.c(nm.M(4.0f))));
                break;
        }
    }

    private final void a(boolean z) {
    }
}
