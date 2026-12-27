// default package

import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class dm0 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final Object b;

    public dm0(em0 em0Var) {
        this.b = new WeakReference(em0Var);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference.get() != null) {
                    ((em0) weakReference.get()).e(true);
                    break;
                }
                break;
            default:
                ((pq4) obj).G0.e(true);
                break;
        }
    }

    public dm0(pq4 pq4Var) {
        this.b = pq4Var;
    }
}
