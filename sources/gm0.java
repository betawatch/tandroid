// default package

import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class gm0 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final Object b;

    public gm0(hm0 hm0Var) {
        this.b = new WeakReference(hm0Var);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference.get() != null) {
                    ((hm0) weakReference.get()).e(true);
                    break;
                }
                break;
            default:
                ((wq4) obj).G0.e(true);
                break;
        }
    }

    public gm0(wq4 wq4Var) {
        this.b = wq4Var;
    }
}
