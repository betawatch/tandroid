// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class pvb extends FrameLayout {
    public final /* synthetic */ int a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ nwb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pvb(nwb nwbVar, Context context, int i, Rect rect) {
        super(context);
        this.c = nwbVar;
        this.a = i;
        this.b = rect;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        nwb nwbVar = this.c;
        Drawable drawable = nwbVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(nwbVar.X.getLeft() - rect.left, 0, nwbVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        nwbVar.r.draw(canvas);
    }
}
