// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class faa extends psa {
    public int q0;
    public final /* synthetic */ laa r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public faa(laa laaVar, Context context) {
        super(context, null);
        this.r0 = laaVar;
        this.q0 = -1;
    }

    @Override // psa
    public final boolean P() {
        return false;
    }

    @Override // psa
    public final boolean Q() {
        return false;
    }

    @Override // psa
    public final void T() {
        this.r0.j1.invalidate();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.M) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // psa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        laa laaVar = this.r0;
        LinearLayout linearLayout = laaVar.Z1;
        linearLayout.setTranslationY(((i4 - i2) - linearLayout.getMeasuredHeight()) / 2.0f);
        em1 em1Var = laaVar.b2;
        em1Var.k0(em1Var.getY() + linearLayout.getY(), getBackgroundSizeY());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.q0 != -1) {
            super.onMeasure(i, i2);
            int measuredHeight = getMeasuredHeight();
            int i3 = this.q0;
            if (measuredHeight < i3) {
                i2 = View.MeasureSpec.makeMeasureSpec(Math.max(i3, getMeasuredHeight()), TLObject.FLAG_31);
            }
        }
        super.onMeasure(i, i2);
        int i4 = this.q0;
        if (i4 == -1) {
            this.q0 = Math.max(i4, getMeasuredHeight());
        }
    }
}
