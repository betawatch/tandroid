// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class teb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ueb b;

    public /* synthetic */ teb(ueb uebVar, byte b) {
        this.a = b;
        this.b = uebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        ueb uebVar = this.b;
        switch (b) {
            case 0:
                uebVar.r = false;
                uebVar.invalidate();
                uebVar.a();
                uebVar.c();
                break;
            case 1:
                uebVar.invalidate();
                break;
            default:
                uebVar.setMessageCell(null);
                ArrayList arrayList = uebVar.N;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((qj9) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
