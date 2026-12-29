// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class e92 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e92(Object obj, byte b) {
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
                ((i92) obj).x0();
                break;
            case 1:
                be7 be7Var = (be7) obj;
                if (!be7Var.w0 && (view2 instanceof EditText)) {
                    nm.x1(be7Var.V);
                    nm.i3(new md7(be7Var, (EditText) view2, z ? (byte) 1 : (byte) 0), 200L);
                    break;
                }
                break;
            case 2:
                ((qq9) obj).J0();
                break;
            case 3:
                fs9 fs9Var = (fs9) obj;
                if (view2 != null && fs9Var.I(view2) != null) {
                    z = true;
                }
                fs9Var.l3 = z;
                if (view2 instanceof wp9) {
                    fs9Var.W3 = (wp9) view2;
                    break;
                }
                break;
            default:
                ov9 ov9Var = (ov9) obj;
                ov9Var.z();
                qv9 qv9Var = ov9Var.w;
                if (qv9Var != null) {
                    qv9Var.invalidate();
                    break;
                }
                break;
        }
    }
}
