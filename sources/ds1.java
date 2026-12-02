// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ds1 extends a4c {
    public final /* synthetic */ bw1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ds1(bw1 bw1Var, Context context, int i, stb stbVar) {
        super(i, stbVar, context);
        this.e = bw1Var;
    }

    @Override // a4c, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        bw1 bw1Var = this.e;
        aVar = ((e) bw1Var).actionBar;
        if (aVar.B() || bw1Var.b8()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            invalidate();
        }
        super.setTranslationY(f);
    }
}
