// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q82 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q82(Object obj, byte b) {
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
                ((w82) obj).w0();
                break;
            case 1:
                aa7 aa7Var = (aa7) obj;
                if (!aa7Var.t0 && (view2 instanceof EditText)) {
                    gl.u1(aa7Var.S);
                    gl.e3(new m97(aa7Var, (EditText) view2, z ? (byte) 1 : (byte) 0), 200L);
                    break;
                }
                break;
            case 2:
                ((ql9) obj).A0();
                break;
            case 3:
                hn9 hn9Var = (hn9) obj;
                if (view2 != null && hn9Var.G(view2) != null) {
                    z = true;
                }
                hn9Var.i3 = z;
                if (view2 instanceof wk9) {
                    hn9Var.T3 = (wk9) view2;
                    break;
                }
                break;
            default:
                qq9 qq9Var = (qq9) obj;
                qq9Var.z();
                sq9 sq9Var = qq9Var.w;
                if (sq9Var != null) {
                    sq9Var.invalidate();
                    break;
                }
                break;
        }
    }
}
