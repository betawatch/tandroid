// default package

import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class kk0 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final Object b;

    public kk0(lk0 lk0Var) {
        this.b = new WeakReference(lk0Var);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference.get() != null) {
                    ((lk0) weakReference.get()).e(true);
                    break;
                }
                break;
            default:
                ((uk4) obj).D0.e(true);
                break;
        }
    }

    public kk0(uk4 uk4Var) {
        this.b = uk4Var;
    }
}
