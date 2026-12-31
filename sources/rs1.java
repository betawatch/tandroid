// default package

import android.app.Activity;
import android.content.Context;
import android.text.style.CharacterStyle;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rs1 extends UndoView {
    public final /* synthetic */ byte n0;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs1(wu1 wu1Var, Activity activity, wu1 wu1Var2, wue wueVar) {
        super(activity, wu1Var2, true, wueVar);
        this.n0 = (byte) 0;
        this.o0 = wu1Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final boolean a() {
        switch (this.n0) {
            case 1:
                int i = 0;
                while (true) {
                    il3[] il3VarArr = ((jl3) this.o0).i0;
                    if (i >= il3VarArr.length) {
                        return true;
                    }
                    if (il3VarArr[i].y.k()) {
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
                ((wu1) this.o0).t6(characterStyle, false, null, null);
                break;
        }
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void d(boolean z, int i) {
        int i2;
        switch (this.n0) {
            case 4:
                if (!z && getCurrentInfoObject() != null) {
                    ykb ykbVar = (ykb) getCurrentInfoObject();
                    rxd rxdVar = new rxd();
                    rxdVar.hash = ykbVar.hash;
                    i2 = ((e) ((SessionsActivity) this.o0)).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(rxdVar, new pa7(this, ykbVar, (byte) 24));
                }
                super.d(z, i);
                break;
            default:
                super.d(z, i);
                break;
        }
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void g(long j, int i) {
        switch (this.n0) {
            case 1:
                jl3 jl3Var = (jl3) this.o0;
                if (i == 1 || i == 27) {
                    jl3Var.c5(true, true);
                    if (jl3Var.W1 != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= jl3Var.W1.size()) {
                                i2 = -1;
                            } else if (((qub) jl3Var.W1.get(i2)).id != j) {
                                i2++;
                            }
                        }
                        if (i2 >= 0) {
                            qub qubVar = (qub) jl3Var.W1.remove(i2);
                            jl3Var.i0[0].d.f();
                            pm.h3(new rg7((Object) this, i2, (Object) qubVar, (byte) 18));
                        } else {
                            jl3Var.c5(false, true);
                        }
                    }
                    jl3Var.P2();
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
                ((dc5) this.o0).invalidate();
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
                sr1 sr1Var = ((wu1) obj3).q2;
                setAdditionalTranslationY((sr1Var == null || !(((i2 = sr1Var.a0) == 1 || i2 == 3) && sr1Var.W)) ? 0.0f : pm.M(sr1Var.getStyleHeight()));
                super.k(j, i, obj, obj2, runnable, runnable2);
                break;
            case 1:
            default:
                super.k(j, i, obj, obj2, runnable, runnable2);
                break;
            case 2:
                if (((rd5) obj3).s2 == null) {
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
                jl3 jl3Var = (jl3) this.o0;
                UndoView[] undoViewArr = jl3Var.C0;
                if (this == undoViewArr[0]) {
                    UndoView undoView = undoViewArr[1];
                    if (undoView == null || undoView.getVisibility() != 0) {
                        jl3Var.z1 = Math.max(0.0f, (pm.M(8.0f) + getMeasuredHeight()) - f);
                        jl3Var.E5();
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
    public /* synthetic */ rs1(byte b, Context context, Object obj) {
        super(context);
        this.n0 = b;
        this.o0 = obj;
    }
}
