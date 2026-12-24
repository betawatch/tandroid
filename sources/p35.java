// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class p35 extends i35 {
    public final /* synthetic */ byte q0 = 0;
    public final /* synthetic */ Object r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p35(int i, Context context, cb3 cb3Var, float f, String str) {
        super(i, context, cb3Var, null, true, f, false, false);
        this.r0 = str;
    }

    @Override // i35
    public final void a() {
        switch (this.q0) {
            case 1:
                svb svbVar = (svb) this.r0;
                svbVar.Q0.setTranslationY(svbVar.n.getMeasuredHeight() - svbVar.Q0.h());
                eub eubVar = svbVar.u2;
                if (eubVar != null) {
                    eubVar.run();
                    svbVar.u2 = null;
                    break;
                }
                break;
        }
    }

    @Override // i35
    public final void c(boolean z) {
        switch (this.q0) {
            case 1:
                if (((svb) this.r0).j0 == 0 && z) {
                    cn.g3(new vub(this, (byte) 0));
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
                svb svbVar = (svb) this.r0;
                svbVar.P0 = true;
                svbVar.d(false);
                return true;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // i35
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
                svb svbVar = (svb) this.r0;
                if (svbVar.o2) {
                    float i = Utilities.i(1.0f - (f / (svbVar.n.getMeasuredHeight() - svbVar.Q0.h())), 1.0f, 0.0f);
                    svbVar.r.b(cn.M(-32.0f) * i);
                    svbVar.r.setAlpha(1.0f - (0.6f * i));
                    svbVar.m0.setAlpha(1.0f - i);
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p35(svb svbVar, int i, Context context, cb3 cb3Var, q17 q17Var, boolean z, boolean z2, boolean z3) {
        super(i, context, cb3Var, q17Var, z, 1.39f, z2, z3);
        this.r0 = svbVar;
    }
}
