// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class jv4 extends cv4 {
    public final /* synthetic */ byte n0 = 0;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jv4(int i, Context context, j63 j63Var, float f, String str) {
        super(i, context, j63Var, null, true, f, false, false);
        this.o0 = str;
    }

    @Override // cv4
    public final void a() {
        switch (this.n0) {
            case 1:
                qfb qfbVar = (qfb) this.o0;
                qfbVar.N0.setTranslationY(qfbVar.n.getMeasuredHeight() - qfbVar.N0.h());
                beb bebVar = qfbVar.r2;
                if (bebVar != null) {
                    bebVar.run();
                    qfbVar.r2 = null;
                    break;
                }
                break;
        }
    }

    @Override // cv4
    public final void c(boolean z) {
        switch (this.n0) {
            case 1:
                if (((qfb) this.o0).g0 == 0 && z) {
                    hl.d3(new qbb(this, (byte) 6));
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
                qfb qfbVar = (qfb) this.o0;
                qfbVar.M0 = true;
                qfbVar.d(false);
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
                qfb qfbVar = (qfb) this.o0;
                if (qfbVar.l2) {
                    float i = Utilities.i(1.0f - (f / (qfbVar.n.getMeasuredHeight() - qfbVar.N0.h())), 1.0f, 0.0f);
                    qfbVar.r.b(hl.M(-32.0f) * i);
                    qfbVar.r.setAlpha(1.0f - (0.6f * i));
                    qfbVar.j0.setAlpha(1.0f - i);
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jv4(qfb qfbVar, int i, Context context, j63 j63Var, kq6 kq6Var, boolean z, boolean z2, boolean z3) {
        super(i, context, j63Var, kq6Var, z, 1.39f, z2, z3);
        this.o0 = qfbVar;
    }
}
