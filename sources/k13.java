// default package

import android.os.CancellationSignal;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class k13 implements ns4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k13(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ns4
    public final Object invoke(Object obj) {
        byte b = this.a;
        egf egfVar = egf.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((CancellationSignal) obj2).cancel();
                break;
            default:
                ((rb1) obj2).resumeWith(egfVar);
                break;
        }
        return egfVar;
    }
}
