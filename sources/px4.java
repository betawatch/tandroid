// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class px4 extends hx4 {
    public final /* synthetic */ byte n0 = 0;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public px4(int i, Context context, b83 b83Var, float f, String str) {
        super(i, context, b83Var, null, true, f, false, false);
        this.o0 = str;
    }

    @Override // hx4
    public final void a() {
        switch (this.n0) {
            case 1:
                kjb kjbVar = (kjb) this.o0;
                kjbVar.N0.setTranslationY(kjbVar.n.getMeasuredHeight() - kjbVar.N0.h());
                whb whbVar = kjbVar.r2;
                if (whbVar != null) {
                    whbVar.run();
                    kjbVar.r2 = null;
                    break;
                }
                break;
        }
    }

    @Override // hx4
    public final void c(boolean z) {
        switch (this.n0) {
            case 1:
                if (((kjb) this.o0).g0 == 0 && z) {
                    ul.e3(new rcb(this, (byte) 14));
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
                kjb kjbVar = (kjb) this.o0;
                kjbVar.M0 = true;
                kjbVar.d(false);
                return true;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // hx4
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
                kjb kjbVar = (kjb) this.o0;
                if (kjbVar.l2) {
                    float i = Utilities.i(1.0f - (f / (kjbVar.n.getMeasuredHeight() - kjbVar.N0.h())), 1.0f, 0.0f);
                    kjbVar.r.b(ul.M(-32.0f) * i);
                    kjbVar.r.setAlpha(1.0f - (0.6f * i));
                    kjbVar.j0.setAlpha(1.0f - i);
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public px4(kjb kjbVar, int i, Context context, b83 b83Var, ss6 ss6Var, boolean z, boolean z2, boolean z3) {
        super(i, context, b83Var, ss6Var, z, 1.39f, z2, z3);
        this.o0 = kjbVar;
    }
}
