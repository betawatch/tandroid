// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class udb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vdb b;

    public /* synthetic */ udb(vdb vdbVar, byte b) {
        this.a = b;
        this.b = vdbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        vdb vdbVar = this.b;
        switch (b) {
            case 0:
                vdbVar.r = false;
                vdbVar.invalidate();
                vdbVar.a();
                vdbVar.c();
                break;
            case 1:
                vdbVar.invalidate();
                break;
            default:
                vdbVar.setMessageCell(null);
                ArrayList arrayList = vdbVar.N;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((qi9) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
