// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class e10 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e10(Context context, float f, byte b) {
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
