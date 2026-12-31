// default package

import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class sh implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yjf b;
    public final /* synthetic */ HashMap c;

    public /* synthetic */ sh(yjf yjfVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = yjfVar;
        this.c = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        yjf yjfVar = this.b;
        switch (b) {
            case 0:
                yjfVar.a(hashMap);
                break;
            default:
                yjfVar.a(hashMap);
                break;
        }
    }
}
