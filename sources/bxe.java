// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bxe extends FrameLayout {
    public final /* synthetic */ int a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ oxe c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bxe(oxe oxeVar, Context context, int i, Rect rect) {
        super(context);
        this.c = oxeVar;
        this.a = i;
        this.b = rect;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        oxe oxeVar = this.c;
        Drawable drawable = oxeVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(oxeVar.a0.getLeft() - rect.left, 0, oxeVar.a0.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        oxeVar.r.draw(canvas);
    }
}
