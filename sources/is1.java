// default package

import android.app.Activity;
import android.content.Context;
import android.text.style.CharacterStyle;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class is1 extends UndoView {
    public final /* synthetic */ byte n0;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public is1(ku1 ku1Var, Activity activity, ku1 ku1Var2, ave aveVar) {
        super(activity, ku1Var2, true, aveVar);
        this.n0 = (byte) 0;
        this.o0 = ku1Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final boolean a() {
        switch (this.n0) {
            case 1:
                int i = 0;
                while (true) {
                    ck3[] ck3VarArr = ((dk3) this.o0).i0;
                    if (i >= ck3VarArr.length) {
                        return true;
                    }
                    if (ck3VarArr[i].y.k()) {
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
                ((ku1) this.o0).t6(characterStyle, false, null, null);
                break;
        }
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void d(boolean z, int i) {
        int i2;
        switch (this.n0) {
            case 4:
                if (!z && getCurrentInfoObject() != null) {
                    qfb qfbVar = (qfb) getCurrentInfoObject();
                    wxd wxdVar = new wxd();
                    wxdVar.hash = qfbVar.hash;
                    i2 = ((e) ((SessionsActivity) this.o0)).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(wxdVar, new c87(this, qfbVar, (byte) 24));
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
                dk3 dk3Var = (dk3) this.o0;
                if (i == 1 || i == 27) {
                    dk3Var.c5(true, true);
                    if (dk3Var.W1 != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= dk3Var.W1.size()) {
                                i2 = -1;
                            } else if (((krb) dk3Var.W1.get(i2)).id != j) {
                                i2++;
                            }
                        }
                        if (i2 >= 0) {
                            krb krbVar = (krb) dk3Var.W1.remove(i2);
                            dk3Var.i0[0].d.f();
                            pm.h3(new ce7((Object) this, i2, (Object) krbVar, (byte) 18));
                        } else {
                            dk3Var.c5(false, true);
                        }
                    }
                    dk3Var.P2();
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
                ((ha5) this.o0).invalidate();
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
                kr1 kr1Var = ((ku1) obj3).q2;
                setAdditionalTranslationY((kr1Var == null || !(((i2 = kr1Var.a0) == 1 || i2 == 3) && kr1Var.W)) ? 0.0f : pm.M(kr1Var.getStyleHeight()));
                super.k(j, i, obj, obj2, runnable, runnable2);
                break;
            case 1:
            default:
                super.k(j, i, obj, obj2, runnable, runnable2);
                break;
            case 2:
                if (((vb5) obj3).s2 == null) {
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
                dk3 dk3Var = (dk3) this.o0;
                UndoView[] undoViewArr = dk3Var.C0;
                if (this == undoViewArr[0]) {
                    UndoView undoView = undoViewArr[1];
                    if (undoView == null || undoView.getVisibility() != 0) {
                        dk3Var.z1 = Math.max(0.0f, (pm.M(8.0f) + getMeasuredHeight()) - f);
                        dk3Var.E5();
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
    public /* synthetic */ is1(byte b, Context context, Object obj) {
        super(context);
        this.n0 = b;
        this.o0 = obj;
    }
}
