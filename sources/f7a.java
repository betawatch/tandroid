// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class f7a extends jpa {
    public int g0;
    public final /* synthetic */ l7a h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7a(l7a l7aVar, Context context) {
        super(context, null);
        this.h0 = l7aVar;
        this.g0 = -1;
    }

    @Override // jpa
    public final boolean O() {
        return false;
    }

    @Override // jpa
    public final boolean P() {
        return false;
    }

    @Override // jpa
    public final void S() {
        this.h0.n1.invalidate();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.M) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // jpa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        l7a l7aVar = this.h0;
        LinearLayout linearLayout = l7aVar.d2;
        linearLayout.setTranslationY(((i4 - i2) - linearLayout.getMeasuredHeight()) / 2.0f);
        fl1 fl1Var = l7aVar.f2;
        fl1Var.j0(fl1Var.getY() + linearLayout.getY(), getBackgroundSizeY());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.g0 != -1) {
            super.onMeasure(i, i2);
            int measuredHeight = getMeasuredHeight();
            int i3 = this.g0;
            if (measuredHeight < i3) {
                i2 = View.MeasureSpec.makeMeasureSpec(Math.max(i3, getMeasuredHeight()), TLObject.FLAG_31);
            }
        }
        super.onMeasure(i, i2);
        int i4 = this.g0;
        if (i4 == -1) {
            this.g0 = Math.max(i4, getMeasuredHeight());
        }
    }
}
