// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ia7 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ia7(rd7 rd7Var, w8d w8dVar, long j, xjf xjfVar, int i) {
        this.d = rd7Var;
        this.e = w8dVar;
        this.b = j;
        this.f = xjfVar;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                rd7 rd7Var = (rd7) obj3;
                w8d w8dVar = (w8d) obj2;
                xjf xjfVar = (xjf) obj;
                ConcurrentHashMap concurrentHashMap = rd7Var.o1;
                if (bvbVar != null) {
                    pm.h3(new z87(rd7Var, w8dVar, (byte) 1));
                    break;
                } else {
                    pud pudVar = (pud) tLObject;
                    x8d x8dVar = pudVar.full_user;
                    int size = pudVar.users.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            w8d w8dVar2 = pudVar.users.get(i);
                            if (w8dVar2 != null) {
                                long j = w8dVar2.id;
                                if (j == w8dVar.id && w8dVar2.bot && !w8dVar2.min) {
                                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(j));
                                    if (num == null || w8dVar2.bot_info_version > num.intValue()) {
                                        concurrentHashMap.put(Long.valueOf(w8dVar2.id), Integer.valueOf(w8dVar2.bot_info_version));
                                    }
                                }
                            }
                            i++;
                        }
                    }
                    rd7Var.o4(pudVar.users, false);
                    rd7Var.h4(pudVar.chats, false);
                    x8d x8dVar2 = pudVar.full_user;
                    x8dVar2.user = rd7Var.b2(Long.valueOf(x8dVar2.id));
                    rd7Var.getMessagesStorage().r2(x8dVar, false);
                    rd7Var.S1().p0(this.b, x8dVar.stories);
                    le2 e = le2.e(rd7Var.currentAccount);
                    x8d x8dVar3 = pudVar.full_user;
                    e.p(x8dVar3.id, x8dVar3.wallpaper);
                    if (xjfVar != null) {
                        xjfVar.a(x8dVar);
                    }
                    pm.h3(new er6(rd7Var, x8dVar, w8dVar, this.c, (byte) 1));
                    break;
                }
                break;
            default:
                mu8 mu8Var = (mu8) obj3;
                mu8Var.getClass();
                pm.h3(new xi(mu8Var, tLObject, (hg7) obj2, this.b, this.c, (ArrayList) obj));
                break;
        }
    }

    public /* synthetic */ ia7(mu8 mu8Var, hg7 hg7Var, long j, int i, ArrayList arrayList) {
        this.d = mu8Var;
        this.e = hg7Var;
        this.b = j;
        this.c = i;
        this.f = arrayList;
    }
}
