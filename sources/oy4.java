// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class oy4 extends hy4 {
    public final /* synthetic */ byte n0 = 0;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oy4(int i, Context context, n83 n83Var, float f, String str) {
        super(i, context, n83Var, null, true, f, false, false);
        this.o0 = str;
    }

    @Override // hy4
    public final void a() {
        switch (this.n0) {
            case 1:
                xnb xnbVar = (xnb) this.o0;
                xnbVar.N0.setTranslationY(xnbVar.n.getMeasuredHeight() - xnbVar.N0.h());
                imb imbVar = xnbVar.r2;
                if (imbVar != null) {
                    imbVar.run();
                    xnbVar.r2 = null;
                    break;
                }
                break;
        }
    }

    @Override // hy4
    public final void c(boolean z) {
        switch (this.n0) {
            case 1:
                if (((xnb) this.o0).g0 == 0 && z) {
                    bm.g3(new mcb((Object) this, (byte) 19));
                    break;
                }
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.n0) {
            case 1:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= h()) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                xnb xnbVar = (xnb) this.o0;
                xnbVar.M0 = true;
                xnbVar.d(false);
                return true;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // hy4
    public final String getTitle() {
        switch (this.n0) {
            case 0:
                return (String) this.o0;
            default:
                return super.getTitle();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.n0) {
            case 1:
                super.setTranslationY(f);
                xnb xnbVar = (xnb) this.o0;
                if (xnbVar.l2) {
                    float i = Utilities.i(1.0f - (f / (xnbVar.n.getMeasuredHeight() - xnbVar.N0.h())), 1.0f, 0.0f);
                    xnbVar.r.b(bm.M(-32.0f) * i);
                    xnbVar.r.setAlpha(1.0f - (0.6f * i));
                    xnbVar.j0.setAlpha(1.0f - i);
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oy4(xnb xnbVar, int i, Context context, n83 n83Var, mv6 mv6Var, boolean z, boolean z2, boolean z3) {
        super(i, context, n83Var, mv6Var, z, 1.39f, z2, z3);
        this.o0 = xnbVar;
    }
}
