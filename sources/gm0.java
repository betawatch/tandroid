// default package

import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
                ((yq4) obj).G0.e(true);
                break;
        }
    }

    public gm0(yq4 yq4Var) {
        this.b = yq4Var;
    }
}
