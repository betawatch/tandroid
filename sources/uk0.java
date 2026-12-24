// default package

import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class uk0 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final Object b;

    public uk0(vk0 vk0Var) {
        this.b = new WeakReference(vk0Var);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference.get() != null) {
                    ((vk0) weakReference.get()).e(true);
                    break;
                }
                break;
            default:
                ((vl4) obj).D0.e(true);
                break;
        }
    }

    public uk0(vl4 vl4Var) {
        this.b = vl4Var;
    }
}
