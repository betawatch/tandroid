// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class et3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mkc b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ et3(mkc mkcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = mkcVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        mkc mkcVar = this.b;
        switch (b) {
            case 0:
                mkcVar.a(arrayList);
                break;
            default:
                if (mkcVar != null) {
                    mkcVar.a(arrayList);
                    break;
                }
                break;
        }
    }
}
