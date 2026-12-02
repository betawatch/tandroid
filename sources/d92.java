// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d92 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d92(Object obj, byte b) {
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
                ((j92) obj).w0();
                break;
            case 1:
                ta7 ta7Var = (ta7) obj;
                if (!ta7Var.t0 && (view2 instanceof EditText)) {
                    ol.u1(ta7Var.S);
                    ol.e3(new fa7(ta7Var, (EditText) view2, z ? (byte) 1 : (byte) 0), 200L);
                    break;
                }
                break;
            case 2:
                ((hm9) obj).B0();
                break;
            case 3:
                yn9 yn9Var = (yn9) obj;
                if (view2 != null && yn9Var.G(view2) != null) {
                    z = true;
                }
                yn9Var.i3 = z;
                if (view2 instanceof nl9) {
                    yn9Var.T3 = (nl9) view2;
                    break;
                }
                break;
            default:
                hr9 hr9Var = (hr9) obj;
                hr9Var.z();
                jr9 jr9Var = hr9Var.w;
                if (jr9Var != null) {
                    jr9Var.invalidate();
                    break;
                }
                break;
        }
    }
}
