// default package

import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class sea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nga b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List d;

    public /* synthetic */ sea(nga ngaVar, String str, List list, byte b) {
        this.a = b;
        this.b = ngaVar;
        this.c = str;
        this.d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        nga ngaVar = this.b;
        switch (b) {
            case 0:
                ngaVar.r.remove(str);
                list.remove(str);
                break;
            default:
                ngaVar.r.remove(str);
                list.remove(str);
                break;
        }
    }
}
