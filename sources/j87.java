// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class j87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;
    public final /* synthetic */ c44 c;
    public final /* synthetic */ ConcurrentHashMap d;
    public final /* synthetic */ ConcurrentHashMap e;

    public /* synthetic */ j87(rd7 rd7Var, c44 c44Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = rd7Var;
        this.c = c44Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        c44 c44Var = this.c;
        rd7 rd7Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                c44Var.Q(rd7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                pm.h3(new o97(rd7Var, c44Var, b2));
                break;
            case 1:
                c44Var.Q(rd7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                pm.h3(new o97(rd7Var, c44Var, (byte) 2));
                break;
            default:
                rd7 rd7Var2 = this.b;
                hg7 messagesStorage = rd7Var2.getMessagesStorage();
                c44 c44Var2 = this.c;
                ArrayList arrayList = (ArrayList) c44Var2.b;
                j87 j87Var = new j87(rd7Var2, c44Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.L(new ar6(messagesStorage, arrayList, j87Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
