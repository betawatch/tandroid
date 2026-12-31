// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class uw4 extends nw4 {
    public final /* synthetic */ byte q0 = 0;
    public final /* synthetic */ Object r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw4(int i, Context context, j63 j63Var, float f, String str) {
        super(i, context, j63Var, null, true, f, false, false);
        this.r0 = str;
    }

    @Override // nw4
    public final void a() {
        switch (this.q0) {
            case 1:
                neb nebVar = (neb) this.r0;
                nebVar.Q0.setTranslationY(nebVar.n.getMeasuredHeight() - nebVar.Q0.h());
                zcb zcbVar = nebVar.u2;
                if (zcbVar != null) {
                    zcbVar.run();
                    nebVar.u2 = null;
                    break;
                }
                break;
        }
    }

    @Override // nw4
    public final void c(boolean z) {
        switch (this.q0) {
            case 1:
                if (((neb) this.r0).j0 == 0 && z) {
                    pm.h3(new ocb(this, (byte) 2));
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
                neb nebVar = (neb) this.r0;
                nebVar.P0 = true;
                nebVar.d(false);
                return true;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // nw4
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
                neb nebVar = (neb) this.r0;
                if (nebVar.o2) {
                    float i = Utilities.i(1.0f - (f / (nebVar.n.getMeasuredHeight() - nebVar.Q0.h())), 1.0f, 0.0f);
                    nebVar.r.b(pm.M(-32.0f) * i);
                    nebVar.r.setAlpha(1.0f - (0.6f * i));
                    nebVar.m0.setAlpha(1.0f - i);
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw4(neb nebVar, int i, Context context, j63 j63Var, ur6 ur6Var, boolean z, boolean z2, boolean z3) {
        super(i, context, j63Var, ur6Var, z, 1.39f, z2, z3);
        this.r0 = nebVar;
    }
}
