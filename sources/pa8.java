// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pa8 extends TextView {
    public final /* synthetic */ qa8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pa8(qa8 qa8Var, Context context, int i) {
        super(context);
        this.a = qa8Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        qa8 qa8Var = this.a;
        if (qa8Var.e.getAdapter() instanceof h84) {
            ((h84) qa8Var.e.getAdapter()).getClass();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setSelected(boolean z) {
        super.setSelected(z);
        Drawable background = getBackground();
        qa8 qa8Var = this.a;
        if (background != null) {
            d7c.G1(background, qa8Var.b(z ? 0.1f : 0.05f), true);
        }
        setTextColor(qa8Var.b(z ? 0.8f : 0.6f));
    }
}
