// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class m31 extends md9 {
    public final /* synthetic */ byte n1 = 1;
    public final /* synthetic */ Object o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m31(iz2 iz2Var, Context context, int i, cyb cybVar) {
        super(4, i, cybVar, context, null);
        this.o1 = iz2Var;
    }

    @Override // md9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        e41 e41Var;
        switch (this.n1) {
            case 0:
                p31 p31Var = (p31) this.o1;
                if (motionEvent.getAction() == 0) {
                    e41 e41Var2 = p31Var.n;
                    if (e41Var2 != null) {
                        e41Var2.i(false);
                    }
                } else if (motionEvent.getAction() == 1 && (e41Var = p31Var.n) != null) {
                    e41Var.i(true);
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // md9
    public final void g() {
        switch (this.n1) {
            case 1:
                super.g();
                iz2 iz2Var = (iz2) this.o1;
                boolean z = getReactionsWindow() != null;
                WindowManager.LayoutParams layoutParams = iz2Var.x;
                if (z) {
                    layoutParams.flags &= -131073;
                    layoutParams.softInputMode = 16;
                } else {
                    layoutParams.flags |= 131072;
                }
                try {
                    ((WindowManager) iz2Var.w.getSystemService("window")).updateViewLayout(iz2Var.y, iz2Var.x);
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            default:
                super.g();
                break;
        }
    }

    @Override // md9
    public final void j() {
        switch (this.n1) {
            case 0:
                e41 e41Var = e41.x;
                if (e41Var != null) {
                    e41Var.i(false);
                }
                ((p31) this.o1).d.getReactionsWindow().c.setOnClickListener(new k1(this, (byte) 24));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m31(p31 p31Var, e eVar, Context context, int i, cyb cybVar) {
        super(3, i, cybVar, context, eVar);
        this.o1 = p31Var;
    }
}
