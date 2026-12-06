// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class itb extends uw3 {
    public final /* synthetic */ ktb i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public itb(ktb ktbVar, Context context) {
        super(context);
        this.i2 = ktbVar;
    }

    @Override // jw3, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        m64 m64Var = this.i2.J;
        if (m64Var == null || m64Var.getVisibility() != 0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // jw3, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.i2.m();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.i2.m();
    }
}
