// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class u3b extends ne0 {
    public lua H;
    private Path I;
    public final RectF J;
    public final Drawable K;

    public u3b(Context context, Context context2) {
        super(context);
        this.I = new Path();
        this.J = new RectF();
        this.K = m00.e(context2, R.drawable.large_locked_post);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        u3b u3bVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        lua luaVar = this.H;
        if (luaVar == null) {
            luaVar = lua.e(this);
            this.H = luaVar;
        }
        if (luaVar != null) {
            float width = getWidth();
            float height = getHeight();
            RectF rectF = this.J;
            rectF.set(0.0f, 0.0f, width, height);
            this.I.rewind();
            this.I.addRoundRect(rectF, gl.M(24.0f), gl.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.I);
            u3bVar = this;
            canvas2 = canvas;
            this.H.c(canvas2, u3bVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            u3bVar = this;
            canvas2 = canvas;
        }
        int width2 = u3bVar.getWidth();
        Drawable drawable = u3bVar.K;
        drawable.setBounds((width2 - drawable.getIntrinsicWidth()) / 2, (u3bVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + u3bVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + u3bVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override // ne0, android.view.View
    public final void onAttachedToWindow() {
        lua luaVar = this.H;
        if (luaVar != null) {
            luaVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override // ne0, android.view.View
    public final void onDetachedFromWindow() {
        lua luaVar = this.H;
        if (luaVar != null) {
            luaVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
