// default package

import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class gl0 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final Object b;

    public gl0(hl0 hl0Var) {
        this.b = new WeakReference(hl0Var);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference.get() != null) {
                    ((hl0) weakReference.get()).e(true);
                    break;
                }
                break;
            default:
                ((sp4) obj).G0.e(true);
                break;
        }
    }

    public gl0(sp4 sp4Var) {
        this.b = sp4Var;
    }
}
