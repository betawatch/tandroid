// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class i92 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i92(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        byte b = this.a;
        boolean z = false;
        z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((o92) obj).w0();
                break;
            case 1:
                kb7 kb7Var = (kb7) obj;
                if (!kb7Var.t0 && (view2 instanceof EditText)) {
                    ul.v1(kb7Var.S);
                    ul.f3(new wa7(kb7Var, (EditText) view2, z ? (byte) 1 : (byte) 0), 200L);
                    break;
                }
                break;
            case 2:
                ((yn9) obj).B0();
                break;
            case 3:
                op9 op9Var = (op9) obj;
                if (view2 != null && op9Var.G(view2) != null) {
                    z = true;
                }
                op9Var.j3 = z;
                if (view2 instanceof en9) {
                    op9Var.U3 = (en9) view2;
                    break;
                }
                break;
            default:
                ws9 ws9Var = (ws9) obj;
                ws9Var.z();
                ys9 ys9Var = ws9Var.w;
                if (ys9Var != null) {
                    ys9Var.invalidate();
                    break;
                }
                break;
        }
    }
}
