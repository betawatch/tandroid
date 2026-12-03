// default package

import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
