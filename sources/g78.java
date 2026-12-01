// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class g78 extends FrameLayout {
    public final Paint a;
    public float b;
    public tua c;
    public final /* synthetic */ p d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g78(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        tua tuaVar = this.c;
        if (tuaVar != null) {
            tuaVar.d();
        }
        float f = z ? 1.0f : 0.0f;
        if (!z2) {
            this.b = f;
            TextView textView = this.d.V;
            if (textView != null) {
                textView.setAlpha((f * 0.2f) + 0.8f);
            }
            invalidate();
            return;
        }
        float f2 = this.b;
        if (f2 == f) {
            return;
        }
        tua tuaVar2 = new tua(new wm4(f2 * 100.0f));
        uua uuaVar = new uua(f * 100.0f);
        uuaVar.b(z ? 500.0f : 650.0f);
        uuaVar.a(1.0f);
        tuaVar2.m = uuaVar;
        this.c = tuaVar2;
        tuaVar2.b(new s10(this, (byte) 10));
        this.c.a(new tw0(this, (byte) 7));
        this.c.h();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = ctb.O6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(ctb.Vi);
        Paint paint = this.a;
        paint.setColor(themedColor);
        canvas.drawCircle(ve6.a0 ? getWidth() - gl.M(28.0f) : gl.M(28.0f), -gl.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
