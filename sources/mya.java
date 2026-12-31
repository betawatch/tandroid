// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class mya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nya b;

    public /* synthetic */ mya(nya nyaVar, byte b) {
        this.a = b;
        this.b = nyaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        nya nyaVar = this.b;
        switch (b) {
            case 0:
                nyaVar.r = false;
                nyaVar.invalidate();
                nyaVar.a();
                nyaVar.c();
                break;
            case 1:
                nyaVar.invalidate();
                break;
            default:
                nyaVar.setMessageCell(null);
                ArrayList arrayList = nyaVar.N;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((a79) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
