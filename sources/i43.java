// default package

import android.os.CancellationSignal;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class i43 implements av4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // av4
    public final Object invoke(Object obj) {
        byte b = this.a;
        chc chcVar = chc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((CancellationSignal) obj2).cancel();
                break;
            default:
                ((bc1) obj2).resumeWith(chcVar);
                break;
        }
        return chcVar;
    }
}
