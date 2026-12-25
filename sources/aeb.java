// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class aeb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ beb b;

    public /* synthetic */ aeb(beb bebVar, byte b) {
        this.a = b;
        this.b = bebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        beb bebVar = this.b;
        switch (b) {
            case 0:
                bebVar.r = false;
                bebVar.invalidate();
                bebVar.a();
                bebVar.c();
                break;
            case 1:
                bebVar.invalidate();
                break;
            default:
                bebVar.setMessageCell(null);
                ArrayList arrayList = bebVar.N;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((vi9) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
