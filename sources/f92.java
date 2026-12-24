// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f92 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f92(Object obj, byte b) {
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
                ((l92) obj).x0();
                break;
            case 1:
                fe7 fe7Var = (fe7) obj;
                if (!fe7Var.t0 && (view2 instanceof EditText)) {
                    bm.x1(fe7Var.S);
                    bm.h3(new rd7(fe7Var, (EditText) view2, z ? (byte) 1 : (byte) 0), 200L);
                    break;
                }
                break;
            case 2:
                ((sr9) obj).C0();
                break;
            case 3:
                ht9 ht9Var = (ht9) obj;
                if (view2 != null && ht9Var.I(view2) != null) {
                    z = true;
                }
                ht9Var.i3 = z;
                if (view2 instanceof wq9) {
                    ht9Var.T3 = (wq9) view2;
                    break;
                }
                break;
            default:
                qw9 qw9Var = (qw9) obj;
                qw9Var.z();
                sw9 sw9Var = qw9Var.w;
                if (sw9Var != null) {
                    sw9Var.invalidate();
                    break;
                }
                break;
        }
    }
}
