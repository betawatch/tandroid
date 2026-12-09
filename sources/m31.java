// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class m31 extends nc9 {
    public final /* synthetic */ byte n1 = 0;
    public final /* synthetic */ Object o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m31(yy2 yy2Var, Context context, int i, iwb iwbVar) {
        super(4, i, iwbVar, context, null);
        this.o1 = yy2Var;
    }

    @Override // nc9, android.view.ViewGroup, android.view.View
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

    @Override // nc9
    public final void g() {
        switch (this.n1) {
            case 1:
                super.g();
                yy2 yy2Var = (yy2) this.o1;
                boolean z = getReactionsWindow() != null;
                WindowManager.LayoutParams layoutParams = yy2Var.x;
                if (z) {
                    layoutParams.flags &= -131073;
                    layoutParams.softInputMode = 16;
                } else {
                    layoutParams.flags |= 131072;
                }
                try {
                    ((WindowManager) yy2Var.w.getSystemService("window")).updateViewLayout(yy2Var.y, yy2Var.x);
                    break;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            default:
                super.g();
                break;
        }
    }

    @Override // nc9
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
    public m31(p31 p31Var, e eVar, Context context, int i, iwb iwbVar) {
        super(3, i, iwbVar, context, eVar);
        this.o1 = p31Var;
    }
}
