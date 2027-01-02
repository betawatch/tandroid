// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ota implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pta b;

    public /* synthetic */ ota(pta ptaVar, byte b) {
        this.a = b;
        this.b = ptaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        pta ptaVar = this.b;
        switch (b) {
            case 0:
                ptaVar.r = false;
                ptaVar.invalidate();
                ptaVar.a();
                ptaVar.c();
                break;
            case 1:
                ptaVar.invalidate();
                break;
            default:
                ptaVar.setMessageCell(null);
                ArrayList arrayList = ptaVar.N;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((n39) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
