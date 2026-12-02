// default package

import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class jk0 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final Object b;

    public jk0(kk0 kk0Var) {
        this.b = new WeakReference(kk0Var);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference.get() != null) {
                    ((kk0) weakReference.get()).e(true);
                    break;
                }
                break;
            default:
                ((uk4) obj).D0.e(true);
                break;
        }
    }

    public jk0(uk4 uk4Var) {
        this.b = uk4Var;
    }
}
