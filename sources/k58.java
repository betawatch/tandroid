// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class k58 extends TextView {
    public final /* synthetic */ l58 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k58(l58 l58Var, Context context, int i) {
        super(context);
        this.a = l58Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        l58 l58Var = this.a;
        if (l58Var.e.getAdapter() instanceof p44) {
            ((p44) l58Var.e.getAdapter()).getClass();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setSelected(boolean z) {
        super.setSelected(z);
        Drawable background = getBackground();
        l58 l58Var = this.a;
        if (background != null) {
            yle.G1(background, l58Var.b(z ? 0.1f : 0.05f), true);
        }
        setTextColor(l58Var.b(z ? 0.8f : 0.6f));
    }
}
