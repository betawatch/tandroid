// default package

import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class pk0 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final Object b;

    public pk0(qk0 qk0Var) {
        this.b = new WeakReference(qk0Var);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference.get() != null) {
                    ((qk0) weakReference.get()).e(true);
                    break;
                }
                break;
            default:
                ((gl4) obj).D0.e(true);
                break;
        }
    }

    public pk0(gl4 gl4Var) {
        this.b = gl4Var;
    }
}
