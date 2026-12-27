// default package

import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class cna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xoa b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List d;

    public /* synthetic */ cna(xoa xoaVar, String str, List list, byte b) {
        this.a = b;
        this.b = xoaVar;
        this.c = str;
        this.d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        xoa xoaVar = this.b;
        switch (b) {
            case 0:
                xoaVar.r.remove(str);
                list.remove(str);
                break;
            default:
                xoaVar.r.remove(str);
                list.remove(str);
                break;
        }
    }
}
