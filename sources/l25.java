// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class l25 extends e25 {
    public final /* synthetic */ byte q0 = 0;
    public final /* synthetic */ Object r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l25(int i, Context context, y93 y93Var, float f, String str) {
        super(i, context, y93Var, null, true, f, false, false);
        this.r0 = str;
    }

    @Override // e25
    public final void a() {
        switch (this.q0) {
            case 1:
                qtb qtbVar = (qtb) this.r0;
                qtbVar.Q0.setTranslationY(qtbVar.n.getMeasuredHeight() - qtbVar.Q0.h());
                bsb bsbVar = qtbVar.u2;
                if (bsbVar != null) {
                    bsbVar.run();
                    qtbVar.u2 = null;
                    break;
                }
                break;
        }
    }

    @Override // e25
    public final void c(boolean z) {
        switch (this.q0) {
            case 1:
                if (((qtb) this.r0).j0 == 0 && z) {
                    cm.f3(new ibb((Object) this, (byte) 27));
                    break;
                }
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.q0) {
            case 1:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= h()) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                qtb qtbVar = (qtb) this.r0;
                qtbVar.P0 = true;
                qtbVar.d(false);
                return true;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // e25
    public final String getTitle() {
        switch (this.q0) {
            case 0:
                return (String) this.r0;
            default:
                return super.getTitle();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.q0) {
            case 1:
                super.setTranslationY(f);
                qtb qtbVar = (qtb) this.r0;
                if (qtbVar.o2) {
                    float i = Utilities.i(1.0f - (f / (qtbVar.n.getMeasuredHeight() - qtbVar.Q0.h())), 1.0f, 0.0f);
                    qtbVar.r.b(cm.M(-32.0f) * i);
                    qtbVar.r.setAlpha(1.0f - (0.6f * i));
                    qtbVar.m0.setAlpha(1.0f - i);
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l25(qtb qtbVar, int i, Context context, y93 y93Var, f07 f07Var, boolean z, boolean z2, boolean z3) {
        super(i, context, y93Var, f07Var, z, 1.39f, z2, z3);
        this.r0 = qtbVar;
    }
}
