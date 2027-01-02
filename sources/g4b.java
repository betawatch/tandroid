// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class g4b extends FrameLayout {
    public f98 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final /* synthetic */ m9b e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4b(m9b m9bVar, Context context) {
        super(context);
        this.e = m9bVar;
    }

    public final void a(boolean z) {
        if (this.d != z) {
            this.d = z;
            invalidate();
            this.a.setIsVisible(z);
            this.e.A();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d) {
            super.dispatchDraw(canvas);
        }
    }
}
