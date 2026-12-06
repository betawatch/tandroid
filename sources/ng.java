// default package

import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mkc b;
    public final /* synthetic */ HashMap c;

    public /* synthetic */ ng(mkc mkcVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = mkcVar;
        this.c = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        mkc mkcVar = this.b;
        switch (b) {
            case 0:
                mkcVar.a(hashMap);
                break;
            default:
                mkcVar.a(hashMap);
                break;
        }
    }
}
