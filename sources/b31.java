// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class b31 extends r99 {
    public final /* synthetic */ byte n1 = 0;
    public final /* synthetic */ Object o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b31(oy2 oy2Var, Context context, int i, stb stbVar) {
        super(4, i, stbVar, context, null);
        this.o1 = oy2Var;
    }

    @Override // r99, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        t31 t31Var;
        switch (this.n1) {
            case 0:
                e31 e31Var = (e31) this.o1;
                if (motionEvent.getAction() == 0) {
                    t31 t31Var2 = e31Var.n;
                    if (t31Var2 != null) {
                        t31Var2.i(false);
                    }
                } else if (motionEvent.getAction() == 1 && (t31Var = e31Var.n) != null) {
                    t31Var.i(true);
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // r99
    public final void g() {
        switch (this.n1) {
            case 1:
                super.g();
                oy2 oy2Var = (oy2) this.o1;
                boolean z = getReactionsWindow() != null;
                WindowManager.LayoutParams layoutParams = oy2Var.x;
                if (z) {
                    layoutParams.flags &= -131073;
                    layoutParams.softInputMode = 16;
                } else {
                    layoutParams.flags |= 131072;
                }
                try {
                    ((WindowManager) oy2Var.w.getSystemService("window")).updateViewLayout(oy2Var.y, oy2Var.x);
                    break;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            default:
                super.g();
                break;
        }
    }

    @Override // r99
    public final void j() {
        switch (this.n1) {
            case 0:
                t31 t31Var = t31.x;
                if (t31Var != null) {
                    t31Var.i(false);
                }
                ((e31) this.o1).d.getReactionsWindow().c.setOnClickListener(new k1(this, (byte) 23));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b31(e31 e31Var, e eVar, Context context, int i, stb stbVar) {
        super(3, i, stbVar, context, eVar);
        this.o1 = e31Var;
    }
}
