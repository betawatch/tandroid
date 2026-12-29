// default package

import android.os.CancellationSignal;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class c43 implements xw4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xw4
    public final Object invoke(Object obj) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((CancellationSignal) obj2).cancel();
                break;
            default:
                ((mc1) obj2).resumeWith(a8fVar);
                break;
        }
        return a8fVar;
    }
}
