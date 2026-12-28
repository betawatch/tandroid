// default package

import android.app.Activity;
import android.text.style.CharacterStyle;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class nt1 extends UndoView {
    public final /* synthetic */ byte n0;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nt1(yv1 yv1Var, Activity activity, yv1 yv1Var2, wie wieVar) {
        super(activity, yv1Var2, true, wieVar);
        this.n0 = (byte) 0;
        this.o0 = yv1Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final boolean a() {
        switch (this.n0) {
            case 1:
                int i = 0;
                while (true) {
                    ym3[] ym3VarArr = ((zm3) this.o0).i0;
                    if (i >= ym3VarArr.length) {
                        return true;
                    }
                    if (ym3VarArr[i].y.k()) {
                        return false;
                    }
                    i++;
                }
            default:
                return super.a();
        }
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void b(CharacterStyle characterStyle) {
        switch (this.n0) {
            case 0:
                ((yv1) this.o0).t6(characterStyle, false, null, null);
                break;
        }
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void g(long j, int i) {
        switch (this.n0) {
            case 1:
                zm3 zm3Var = (zm3) this.o0;
                if (i == 1 || i == 27) {
                    zm3Var.c5(true, true);
                    if (zm3Var.W1 != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= zm3Var.W1.size()) {
                                i2 = -1;
                            } else if (((yxb) zm3Var.W1.get(i2)).id != j) {
                                i2++;
                            }
                        }
                        if (i2 >= 0) {
                            yxb yxbVar = (yxb) zm3Var.W1.remove(i2);
                            zm3Var.i0[0].d.f();
                            nm.h3(new ll7((Object) this, i2, (Object) yxbVar, (byte) 18));
                        } else {
                            zm3Var.c5(false, true);
                        }
                    }
                    zm3Var.P2();
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.ui.Components.UndoView, android.view.View
    public final void invalidate() {
        switch (this.n0) {
            case 3:
                super.invalidate();
                ((we5) this.o0).invalidate();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        int i2;
        byte b = this.n0;
        Object obj3 = this.o0;
        switch (b) {
            case 0:
                ls1 ls1Var = ((yv1) obj3).q2;
                setAdditionalTranslationY((ls1Var == null || !(((i2 = ls1Var.a0) == 1 || i2 == 3) && ls1Var.W)) ? 0.0f : nm.M(ls1Var.getStyleHeight()));
                super.k(j, i, obj, obj2, runnable, runnable2);
                break;
            case 1:
            default:
                super.k(j, i, obj, obj2, runnable, runnable2);
                break;
            case 2:
                if (((mg5) obj3).s2 == null) {
                    super.k(j, i, obj, obj2, runnable, runnable2);
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.n0) {
            case 1:
                super.setTranslationY(f);
                zm3 zm3Var = (zm3) this.o0;
                UndoView[] undoViewArr = zm3Var.C0;
                if (this == undoViewArr[0]) {
                    UndoView undoView = undoViewArr[1];
                    if (undoView == null || undoView.getVisibility() != 0) {
                        zm3Var.z1 = Math.max(0.0f, (nm.M(8.0f) + getMeasuredHeight()) - f);
                        zm3Var.C5();
                        break;
                    }
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nt1(Object obj, Activity activity, byte b) {
        super(activity);
        this.n0 = b;
        this.o0 = obj;
    }
}
