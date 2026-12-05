// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class jx4 extends cx4 {
    public final /* synthetic */ byte n0 = 0;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jx4(int i, Context context, w73 w73Var, float f, String str) {
        super(i, context, w73Var, null, true, f, false, false);
        this.o0 = str;
    }

    @Override // cx4
    public final void a() {
        switch (this.n0) {
            case 1:
                bjb bjbVar = (bjb) this.o0;
                bjbVar.N0.setTranslationY(bjbVar.n.getMeasuredHeight() - bjbVar.N0.h());
                mhb mhbVar = bjbVar.r2;
                if (mhbVar != null) {
                    mhbVar.run();
                    bjbVar.r2 = null;
                    break;
                }
                break;
        }
    }

    @Override // cx4
    public final void c(boolean z) {
        switch (this.n0) {
            case 1:
                if (((bjb) this.o0).g0 == 0 && z) {
                    pl.e3(new icb(this, (byte) 14));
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
                bjb bjbVar = (bjb) this.o0;
                bjbVar.M0 = true;
                bjbVar.d(false);
                return true;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // cx4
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
                bjb bjbVar = (bjb) this.o0;
                if (bjbVar.l2) {
                    float i = Utilities.i(1.0f - (f / (bjbVar.n.getMeasuredHeight() - bjbVar.N0.h())), 1.0f, 0.0f);
                    bjbVar.r.b(pl.M(-32.0f) * i);
                    bjbVar.r.setAlpha(1.0f - (0.6f * i));
                    bjbVar.j0.setAlpha(1.0f - i);
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jx4(bjb bjbVar, int i, Context context, w73 w73Var, ms6 ms6Var, boolean z, boolean z2, boolean z3) {
        super(i, context, w73Var, ms6Var, z, 1.39f, z2, z3);
        this.o0 = bjbVar;
    }
}
