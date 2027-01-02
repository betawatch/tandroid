// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class or3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xjf b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ or3(xjf xjfVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = xjfVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        xjf xjfVar = this.b;
        switch (b) {
            case 0:
                xjfVar.a(arrayList);
                break;
            default:
                if (xjfVar != null) {
                    xjfVar.a(arrayList);
                    break;
                }
                break;
        }
    }
}
