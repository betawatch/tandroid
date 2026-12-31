// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class f10 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f10(Context context, float f, byte b) {
        super(context);
        this.a = b;
        this.b = f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        float f = this.b;
        switch (b) {
            case 0:
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, getWidth() * f, getHeight());
                super.dispatchDraw(canvas);
                canvas.restore();
                break;
            default:
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, getWidth() * f, getHeight());
                super.dispatchDraw(canvas);
                canvas.restore();
                break;
        }
    }
}
