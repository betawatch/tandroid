// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class dyc extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hzc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dyc(hzc hzcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = hzcVar;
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
                hzc hzcVar = this.b;
                if (hzcVar.v0) {
                    ya yaVar = hzcVar.a;
                    i = -(yaVar != null ? yaVar.getPaddingTop() : 0);
                } else {
                    i = 0;
                }
                canvas.save();
                int width = getWidth();
                int height = getHeight();
                ya yaVar2 = hzcVar.a;
                canvas.clipRect(0, i, width, (yaVar2 != null ? yaVar2.getPaddingBottom() : 0) + height);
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
                hzc hzcVar = this.b;
                rs1 rs1Var = hzcVar.x0;
                ya yaVar = hzcVar.a;
                int i5 = -(yaVar != null ? yaVar.getPaddingTop() : 0);
                int i6 = i3 - i;
                int i7 = i4 - i2;
                ya yaVar2 = hzcVar.a;
                rs1Var.layout(0, i5, i6, (yaVar2 != null ? yaVar2.getPaddingBottom() : 0) + i7);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        hzc hzcVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                hzcVar.i1(0);
                hzcVar.i1(1);
                rs1 rs1Var = hzcVar.x0;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                ya yaVar = hzcVar.a;
                int paddingTop = (yaVar != null ? yaVar.getPaddingTop() : 0) + size2;
                ya yaVar2 = hzcVar.a;
                rs1Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec((yaVar2 != null ? yaVar2.getPaddingBottom() : 0) + paddingTop, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                setMeasuredDimension(getMeasuredWidth(), (int) Math.ceil(hzcVar.T.c(am.M(4.0f))));
                break;
        }
    }

    private final void a(boolean z) {
    }
}
