// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kb2 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kb2(Object obj, byte b) {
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
                ((qb2) obj).x0();
                break;
            case 1:
                fk7 fk7Var = (fk7) obj;
                if (!fk7Var.w0 && (view2 instanceof EditText)) {
                    cn.x1(fk7Var.V);
                    cn.h3(new qj7(fk7Var, (EditText) view2, z ? (byte) 1 : (byte) 0), 200L);
                    break;
                }
                break;
            case 2:
                ((ly9) obj).J0();
                break;
            case 3:
                b0a b0aVar = (b0a) obj;
                if (view2 != null && b0aVar.I(view2) != null) {
                    z = true;
                }
                b0aVar.l3 = z;
                if (view2 instanceof px9) {
                    b0aVar.W3 = (px9) view2;
                    break;
                }
                break;
            default:
                j3a j3aVar = (j3a) obj;
                j3aVar.z();
                l3a l3aVar = j3aVar.w;
                if (l3aVar != null) {
                    l3aVar.invalidate();
                    break;
                }
                break;
        }
    }
}
