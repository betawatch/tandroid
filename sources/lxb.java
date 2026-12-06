// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lxb extends FrameLayout {
    public final /* synthetic */ int a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ jyb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lxb(jyb jybVar, Context context, int i, Rect rect) {
        super(context);
        this.c = jybVar;
        this.a = i;
        this.b = rect;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        jyb jybVar = this.c;
        Drawable drawable = jybVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(jybVar.X.getLeft() - rect.left, 0, jybVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        jybVar.r.draw(canvas);
    }
}
