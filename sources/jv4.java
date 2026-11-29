// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class jv4 extends cv4 {
    public final /* synthetic */ byte n0 = 0;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jv4(int i, Context context, f73 f73Var, float f, String str) {
        super(i, context, f73Var, null, true, f, false, false);
        this.o0 = str;
    }

    @Override // cv4
    public final void a() {
        switch (this.n0) {
            case 1:
                seb sebVar = (seb) this.o0;
                sebVar.N0.setTranslationY(sebVar.n.getMeasuredHeight() - sebVar.N0.h());
                edb edbVar = sebVar.r2;
                if (edbVar != null) {
                    edbVar.run();
                    sebVar.r2 = null;
                    break;
                }
                break;
        }
    }

    @Override // cv4
    public final void c(boolean z) {
        switch (this.n0) {
            case 1:
                if (((seb) this.o0).g0 == 0 && z) {
                    hm.c3(new bab(this, (byte) 7));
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
                seb sebVar = (seb) this.o0;
                sebVar.M0 = true;
                sebVar.d(false);
                return true;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // cv4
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
                seb sebVar = (seb) this.o0;
                if (sebVar.l2) {
                    float i = Utilities.i(1.0f - (f / (sebVar.n.getMeasuredHeight() - sebVar.N0.h())), 1.0f, 0.0f);
                    sebVar.r.b(hm.L(-32.0f) * i);
                    sebVar.r.setAlpha(1.0f - (0.6f * i));
                    sebVar.j0.setAlpha(1.0f - i);
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jv4(seb sebVar, int i, Context context, f73 f73Var, bq6 bq6Var, boolean z, boolean z2, boolean z3) {
        super(i, context, f73Var, bq6Var, z, 1.39f, z2, z3);
        this.o0 = sebVar;
    }
}
