// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bi(int i, e61 e61Var, ny0 ny0Var, long j) {
        this.a = (byte) 0;
        this.b = i;
        this.d = e61Var;
        this.e = ny0Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                pm.h3(new xi(tLObject, this.b, (e61) obj2, (ny0) obj, this.c, bvbVar));
                break;
            case 1:
                pm.h3(new s00(obj2, obj, this.b, (Object) tLObject, this.c, (byte) 2));
                break;
            case 2:
                sq sqVar = (sq) obj2;
                n57 n57Var = (n57) obj;
                if (tLObject != null) {
                    ntd ntdVar = (ntd) tLObject;
                    i0d i0dVar = ntdVar.stories.size() > 0 ? ntdVar.stories.get(0) : null;
                    if (i0dVar == null) {
                        i0dVar = new l0d();
                    }
                    i0d i0dVar2 = i0dVar;
                    i0dVar2.lastUpdateTime = System.currentTimeMillis();
                    i0dVar2.id = i;
                    pm.h3(new qa7((Object) sqVar, (Object) n57Var, this.c, (Object) i0dVar2, (byte) 6));
                    break;
                }
                break;
            case 3:
                pm.h3(new s00(obj2, (Object) tLObject, this.b, obj, this.c, (byte) 5));
                break;
            case 4:
                pm.h3(new xi((s67) obj2, bvbVar, tLObject, this.c, this.b, (jlb) obj));
                break;
            case 5:
                rd7 rd7Var = (rd7) obj2;
                nkd nkdVar = (nkd) obj;
                if (i == rd7Var.u2) {
                    rd7Var.t2 = 0;
                    dod dodVar = (dod) tLObject;
                    if (dodVar == null || dodVar.dialogs.isEmpty()) {
                        pm.h3(new i87(rd7Var, (byte) 27));
                    } else {
                        rd7Var.getMessagesStorage().s1(nkdVar.users, nkdVar.chats, true, true);
                        lmd lmdVar = new lmd();
                        lmdVar.chats = dodVar.chats;
                        lmdVar.users = dodVar.users;
                        lmdVar.dialogs = dodVar.dialogs;
                        lmdVar.messages = dodVar.messages;
                        rd7Var.getMessagesStorage().j1(lmdVar, 2);
                        pm.h3(new qa7((Object) rd7Var, (Object) nkdVar, (Object) dodVar, this.c, (byte) 1));
                    }
                    rd7Var.s2 = false;
                    break;
                }
                break;
            case 6:
                pm.h3(new s00((pd9) obj2, this.b, tLObject, (String) obj, this.c));
                break;
            case 7:
                pm.h3(new o87(obj2, obj, this.b, this.c, (byte) 18));
                break;
            default:
                pm.h3(new s00(obj2, (Object) tLObject, this.b, obj, this.c, (byte) 13));
                break;
        }
    }

    public /* synthetic */ bi(s67 s67Var, long j, int i, jlb jlbVar) {
        this.a = (byte) 4;
        this.d = s67Var;
        this.c = j;
        this.b = i;
        this.e = jlbVar;
    }

    public /* synthetic */ bi(Object obj, int i, Object obj2, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = j;
    }

    public /* synthetic */ bi(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = j;
    }
}
