// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ai implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ai(int i, k61 k61Var, sy0 sy0Var, long j) {
        this.a = (byte) 0;
        this.b = i;
        this.d = k61Var;
        this.e = sy0Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                pm.h3(new yi(tLObject, this.b, (k61) obj2, (sy0) obj, this.c, jxbVar));
                break;
            case 1:
                pm.h3(new t00(obj2, obj, this.b, (Object) tLObject, this.c, (byte) 2));
                break;
            case 2:
                sq sqVar = (sq) obj2;
                z77 z77Var = (z77) obj;
                if (tLObject != null) {
                    itd itdVar = (itd) tLObject;
                    e0d e0dVar = itdVar.stories.size() > 0 ? itdVar.stories.get(0) : null;
                    if (e0dVar == null) {
                        e0dVar = new g0d();
                    }
                    e0d e0dVar2 = e0dVar;
                    e0dVar2.lastUpdateTime = System.currentTimeMillis();
                    e0dVar2.id = i;
                    pm.h3(new dd7((Object) sqVar, (Object) z77Var, this.c, (Object) e0dVar2, (byte) 6));
                    break;
                }
                break;
            case 3:
                pm.h3(new t00(obj2, (Object) tLObject, this.b, obj, this.c, (byte) 5));
                break;
            case 4:
                pm.h3(new yi((g97) obj2, jxbVar, tLObject, this.c, this.b, (iqb) obj));
                break;
            case 5:
                gg7 gg7Var = (gg7) obj2;
                jkd jkdVar = (jkd) obj;
                if (i == gg7Var.u2) {
                    gg7Var.t2 = 0;
                    ynd yndVar = (ynd) tLObject;
                    if (yndVar == null || yndVar.dialogs.isEmpty()) {
                        pm.h3(new xa7(gg7Var, (byte) 27));
                    } else {
                        gg7Var.getMessagesStorage().s1(jkdVar.users, jkdVar.chats, true, true);
                        gmd gmdVar = new gmd();
                        gmdVar.chats = yndVar.chats;
                        gmdVar.users = yndVar.users;
                        gmdVar.dialogs = yndVar.dialogs;
                        gmdVar.messages = yndVar.messages;
                        gg7Var.getMessagesStorage().j1(gmdVar, 2);
                        pm.h3(new dd7((Object) gg7Var, (Object) jkdVar, (Object) yndVar, this.c, (byte) 1));
                    }
                    gg7Var.s2 = false;
                    break;
                }
                break;
            case 6:
                pm.h3(new t00((kh9) obj2, this.b, tLObject, (String) obj, this.c));
                break;
            case 7:
                pm.h3(new bb7(obj2, obj, this.b, this.c, (byte) 18));
                break;
            default:
                pm.h3(new t00(obj2, (Object) tLObject, this.b, obj, this.c, (byte) 13));
                break;
        }
    }

    public /* synthetic */ ai(g97 g97Var, long j, int i, iqb iqbVar) {
        this.a = (byte) 4;
        this.d = g97Var;
        this.c = j;
        this.b = i;
        this.e = iqbVar;
    }

    public /* synthetic */ ai(Object obj, int i, Object obj2, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = j;
    }

    public /* synthetic */ ai(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = j;
    }
}
