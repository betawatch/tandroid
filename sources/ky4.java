// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class ky4 extends dy4 {
    public final /* synthetic */ byte n0 = 0;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky4(int i, Context context, s83 s83Var, float f, String str) {
        super(i, context, s83Var, null, true, f, false, false);
        this.o0 = str;
    }

    @Override // dy4
    public final void a() {
        switch (this.n0) {
            case 1:
                zlb zlbVar = (zlb) this.o0;
                zlbVar.N0.setTranslationY(zlbVar.n.getMeasuredHeight() - zlbVar.N0.h());
                kkb kkbVar = zlbVar.r2;
                if (kkbVar != null) {
                    kkbVar.run();
                    zlbVar.r2 = null;
                    break;
                }
                break;
        }
    }

    @Override // dy4
    public final void c(boolean z) {
        switch (this.n0) {
            case 1:
                if (((zlb) this.o0).g0 == 0 && z) {
                    bm.f3(new g8b((Object) this, (byte) 22));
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
                zlb zlbVar = (zlb) this.o0;
                zlbVar.M0 = true;
                zlbVar.d(false);
                return true;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // dy4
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
                zlb zlbVar = (zlb) this.o0;
                if (zlbVar.l2) {
                    float i = Utilities.i(1.0f - (f / (zlbVar.n.getMeasuredHeight() - zlbVar.N0.h())), 1.0f, 0.0f);
                    zlbVar.r.b(bm.M(-32.0f) * i);
                    zlbVar.r.setAlpha(1.0f - (0.6f * i));
                    zlbVar.j0.setAlpha(1.0f - i);
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky4(zlb zlbVar, int i, Context context, s83 s83Var, lu6 lu6Var, boolean z, boolean z2, boolean z3) {
        super(i, context, s83Var, lu6Var, z, 1.39f, z2, z3);
        this.o0 = zlbVar;
    }
}
