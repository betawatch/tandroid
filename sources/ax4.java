// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class ax4 extends sw4 {
    public final /* synthetic */ byte n0 = 0;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ax4(int i, Context context, w73 w73Var, float f, String str) {
        super(i, context, w73Var, null, true, f, false, false);
        this.o0 = str;
    }

    @Override // sw4
    public final void a() {
        switch (this.n0) {
            case 1:
                ohb ohbVar = (ohb) this.o0;
                ohbVar.N0.setTranslationY(ohbVar.n.getMeasuredHeight() - ohbVar.N0.h());
                agb agbVar = ohbVar.r2;
                if (agbVar != null) {
                    agbVar.run();
                    ohbVar.r2 = null;
                    break;
                }
                break;
        }
    }

    @Override // sw4
    public final void c(boolean z) {
        switch (this.n0) {
            case 1:
                if (((ohb) this.o0).g0 == 0 && z) {
                    ol.d3(new ocb(this, (byte) 8));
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
                ohb ohbVar = (ohb) this.o0;
                ohbVar.M0 = true;
                ohbVar.d(false);
                return true;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // sw4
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
                ohb ohbVar = (ohb) this.o0;
                if (ohbVar.l2) {
                    float i = Utilities.i(1.0f - (f / (ohbVar.n.getMeasuredHeight() - ohbVar.N0.h())), 1.0f, 0.0f);
                    ohbVar.r.b(ol.M(-32.0f) * i);
                    ohbVar.r.setAlpha(1.0f - (0.6f * i));
                    ohbVar.j0.setAlpha(1.0f - i);
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ax4(ohb ohbVar, int i, Context context, w73 w73Var, bs6 bs6Var, boolean z, boolean z2, boolean z3) {
        super(i, context, w73Var, bs6Var, z, 1.39f, z2, z3);
        this.o0 = ohbVar;
    }
}
