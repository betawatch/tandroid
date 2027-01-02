// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class h72 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h72(Object obj, byte b) {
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
                ((k72) obj).x0();
                break;
            case 1:
                h77 h77Var = (h77) obj;
                if (!h77Var.w0 && (view2 instanceof EditText)) {
                    pm.x1(h77Var.V);
                    pm.i3(new u67(h77Var, (EditText) view2, z ? (byte) 1 : (byte) 0), 200L);
                    break;
                }
                break;
            case 2:
                ((ch9) obj).J0();
                break;
            case 3:
                ni9 ni9Var = (ni9) obj;
                if (view2 != null && ni9Var.I(view2) != null) {
                    z = true;
                }
                ni9Var.l3 = z;
                if (view2 instanceof kg9) {
                    ni9Var.W3 = (kg9) view2;
                    break;
                }
                break;
            default:
                nl9 nl9Var = (nl9) obj;
                nl9Var.z();
                pl9 pl9Var = nl9Var.w;
                if (pl9Var != null) {
                    pl9Var.invalidate();
                    break;
                }
                break;
        }
    }
}
