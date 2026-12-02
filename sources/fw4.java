// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class fw4 extends yv4 {
    public final /* synthetic */ byte n0 = 0;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw4(int i, Context context, d73 d73Var, float f, String str) {
        super(i, context, d73Var, null, true, f, false, false);
        this.o0 = str;
    }

    @Override // yv4
    public final void a() {
        switch (this.n0) {
            case 1:
                vgb vgbVar = (vgb) this.o0;
                vgbVar.N0.setTranslationY(vgbVar.n.getMeasuredHeight() - vgbVar.N0.h());
                hfb hfbVar = vgbVar.r2;
                if (hfbVar != null) {
                    hfbVar.run();
                    vgbVar.r2 = null;
                    break;
                }
                break;
        }
    }

    @Override // yv4
    public final void c(boolean z) {
        switch (this.n0) {
            case 1:
                if (((vgb) this.o0).g0 == 0 && z) {
                    gl.d3(new pbb(this, (byte) 10));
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
                vgb vgbVar = (vgb) this.o0;
                vgbVar.M0 = true;
                vgbVar.d(false);
                return true;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // yv4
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
                vgb vgbVar = (vgb) this.o0;
                if (vgbVar.l2) {
                    float i = Utilities.i(1.0f - (f / (vgbVar.n.getMeasuredHeight() - vgbVar.N0.h())), 1.0f, 0.0f);
                    vgbVar.r.b(gl.M(-32.0f) * i);
                    vgbVar.r.setAlpha(1.0f - (0.6f * i));
                    vgbVar.j0.setAlpha(1.0f - i);
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw4(vgb vgbVar, int i, Context context, d73 d73Var, hr6 hr6Var, boolean z, boolean z2, boolean z3) {
        super(i, context, d73Var, hr6Var, z, 1.39f, z2, z3);
        this.o0 = vgbVar;
    }
}
