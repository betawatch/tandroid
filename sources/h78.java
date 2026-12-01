// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class h78 extends FrameLayout {
    public final Paint a;
    public float b;
    public uua c;
    public final /* synthetic */ p d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h78(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        uua uuaVar = this.c;
        if (uuaVar != null) {
            uuaVar.d();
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
        uua uuaVar2 = new uua(new vm4(f2 * 100.0f));
        vua vuaVar = new vua(f * 100.0f);
        vuaVar.b(z ? 500.0f : 650.0f);
        vuaVar.a(1.0f);
        uuaVar2.m = vuaVar;
        this.c = uuaVar2;
        uuaVar2.b(new s10(this, (byte) 10));
        this.c.a(new tw0(this, (byte) 7));
        this.c.h();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = etb.O6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(etb.Vi);
        Paint paint = this.a;
        paint.setColor(themedColor);
        canvas.drawCircle(ue6.a0 ? getWidth() - gl.M(28.0f) : gl.M(28.0f), -gl.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
