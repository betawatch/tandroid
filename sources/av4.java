// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class av4 extends tu4 {
    public final /* synthetic */ byte q0 = 0;
    public final /* synthetic */ Object r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av4(int i, Context context, e53 e53Var, float f, String str) {
        super(i, context, e53Var, null, true, f, false, false);
        this.r0 = str;
    }

    @Override // tu4
    public final void a() {
        switch (this.q0) {
            case 1:
                e9b e9bVar = (e9b) this.r0;
                e9bVar.Q0.setTranslationY(e9bVar.n.getMeasuredHeight() - e9bVar.Q0.h());
                p7b p7bVar = e9bVar.u2;
                if (p7bVar != null) {
                    p7bVar.run();
                    e9bVar.u2 = null;
                    break;
                }
                break;
        }
    }

    @Override // tu4
    public final void c(boolean z) {
        switch (this.q0) {
            case 1:
                if (((e9b) this.r0).j0 == 0 && z) {
                    pm.h3(new x7b(this, (byte) 1));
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
                e9b e9bVar = (e9b) this.r0;
                e9bVar.P0 = true;
                e9bVar.d(false);
                return true;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // tu4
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
                e9b e9bVar = (e9b) this.r0;
                if (e9bVar.o2) {
                    float i = Utilities.i(1.0f - (f / (e9bVar.n.getMeasuredHeight() - e9bVar.Q0.h())), 1.0f, 0.0f);
                    e9bVar.r.b(pm.M(-32.0f) * i);
                    e9bVar.r.setAlpha(1.0f - (0.6f * i));
                    e9bVar.m0.setAlpha(1.0f - i);
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av4(e9b e9bVar, int i, Context context, e53 e53Var, mp6 mp6Var, boolean z, boolean z2, boolean z3) {
        super(i, context, e53Var, mp6Var, z, 1.39f, z2, z3);
        this.r0 = e9bVar;
    }
}
