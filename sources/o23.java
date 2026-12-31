// default package

import android.os.CancellationSignal;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class o23 implements hu4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o23(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // hu4
    public final Object invoke(Object obj) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((CancellationSignal) obj2).cancel();
                break;
            default:
                ((xb1) obj2).resumeWith(fgfVar);
                break;
        }
        return fgfVar;
    }
}
