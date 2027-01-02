// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class b8b extends ok7 {
    private final Path R;
    public final /* synthetic */ e9b S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b8b(e9b e9bVar, Activity activity, e53 e53Var, kn0 kn0Var) {
        super(activity, e53Var, kn0Var);
        this.S = e9bVar;
        this.R = new Path();
    }

    @Override // ok7
    public final void a(on0 on0Var, Canvas canvas, RectF rectF, float f) {
        if (canvas.isHardwareAccelerated()) {
            canvas.save();
            this.R.rewind();
            this.R.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.clipPath(this.R);
            canvas.translate(0.0f, 0.0f);
            on0Var.b(canvas, true);
            canvas.restore();
        }
    }
}
