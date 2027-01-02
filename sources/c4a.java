// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c4a extends gla {
    public int a0;
    public final /* synthetic */ h4a b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4a(h4a h4aVar, Context context) {
        super(context, null);
        this.b0 = h4aVar;
        this.a0 = -1;
    }

    @Override // gla
    public final boolean H() {
        return false;
    }

    @Override // gla
    public final boolean I() {
        return false;
    }

    @Override // gla
    public final void L() {
        this.b0.m1.invalidate();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.P) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // gla, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        h4a h4aVar = this.b0;
        LinearLayout linearLayout = h4aVar.c2;
        linearLayout.setTranslationY(((i4 - i2) - linearLayout.getMeasuredHeight()) / 2.0f);
        n92 n92Var = h4aVar.e2;
        n92Var.e0(n92Var.getY() + linearLayout.getY(), getBackgroundSizeY());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.a0 != -1) {
            super.onMeasure(i, i2);
            int measuredHeight = getMeasuredHeight();
            int i3 = this.a0;
            if (measuredHeight < i3) {
                i2 = View.MeasureSpec.makeMeasureSpec(Math.max(i3, getMeasuredHeight()), TLObject.FLAG_31);
            }
        }
        super.onMeasure(i, i2);
        int i4 = this.a0;
        if (i4 == -1) {
            this.a0 = Math.max(i4, getMeasuredHeight());
        }
    }
}
