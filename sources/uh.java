// default package

import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class uh implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xjf b;
    public final /* synthetic */ HashMap c;

    public /* synthetic */ uh(xjf xjfVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = xjfVar;
        this.c = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        xjf xjfVar = this.b;
        switch (b) {
            case 0:
                xjfVar.a(hashMap);
                break;
            default:
                xjfVar.a(hashMap);
                break;
        }
    }
}
