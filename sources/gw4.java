// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class gw4 extends zv4 {
    public final /* synthetic */ byte n0 = 0;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gw4(int i, Context context, d73 d73Var, float f, String str) {
        super(i, context, d73Var, null, true, f, false, false);
        this.o0 = str;
    }

    @Override // zv4
    public final void a() {
        switch (this.n0) {
            case 1:
                ugb ugbVar = (ugb) this.o0;
                ugbVar.N0.setTranslationY(ugbVar.n.getMeasuredHeight() - ugbVar.N0.h());
                ffb ffbVar = ugbVar.r2;
                if (ffbVar != null) {
                    ffbVar.run();
                    ugbVar.r2 = null;
                    break;
                }
                break;
        }
    }

    @Override // zv4
    public final void c(boolean z) {
        switch (this.n0) {
            case 1:
                if (((ugb) this.o0).g0 == 0 && z) {
                    gl.d3(new ubb(this, (byte) 8));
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
                ugb ugbVar = (ugb) this.o0;
                ugbVar.M0 = true;
                ugbVar.d(false);
                return true;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // zv4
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
                ugb ugbVar = (ugb) this.o0;
                if (ugbVar.l2) {
                    float i = Utilities.i(1.0f - (f / (ugbVar.n.getMeasuredHeight() - ugbVar.N0.h())), 1.0f, 0.0f);
                    ugbVar.r.b(gl.M(-32.0f) * i);
                    ugbVar.r.setAlpha(1.0f - (0.6f * i));
                    ugbVar.j0.setAlpha(1.0f - i);
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gw4(ugb ugbVar, int i, Context context, d73 d73Var, ir6 ir6Var, boolean z, boolean z2, boolean z3) {
        super(i, context, d73Var, ir6Var, z, 1.39f, z2, z3);
        this.o0 = ugbVar;
    }
}
