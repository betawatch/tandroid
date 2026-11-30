// default package

import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class p9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kba b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List d;

    public /* synthetic */ p9a(kba kbaVar, String str, List list, byte b) {
        this.a = b;
        this.b = kbaVar;
        this.c = str;
        this.d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        kba kbaVar = this.b;
        switch (b) {
            case 0:
                kbaVar.r.remove(str);
                list.remove(str);
                break;
            default:
                kbaVar.r.remove(str);
                list.remove(str);
                break;
        }
    }
}
