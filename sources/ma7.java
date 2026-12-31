// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ma7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ ma7(gg7 gg7Var, long j, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        long j = this.c;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof ihd) {
                    gg7Var.X3(j, (ihd) tLObject);
                    break;
                }
                break;
            case 1:
                if (jxbVar == null) {
                    gg7Var.d4((g8d) tLObject, false);
                }
                if (j != 0) {
                    gg7Var.getMessagesStorage().w1(j);
                    break;
                }
                break;
            case 2:
                if (jxbVar == null) {
                    gg7Var.d4((g8d) tLObject, false);
                }
                if (j != 0) {
                    gg7Var.getMessagesStorage().w1(j);
                    break;
                }
                break;
            case 3:
                if (jxbVar == null) {
                    xkd xkdVar = (xkd) tLObject;
                    gg7Var.b4(xkdVar.pts, -1, xkdVar.pts_count);
                }
                if (j != 0) {
                    gg7Var.getMessagesStorage().w1(j);
                    break;
                }
                break;
            case 4:
                if (jxbVar == null) {
                    pm.h3(new gc7(gg7Var, tLObject, j));
                    break;
                }
                break;
            case 5:
                if (j != 0) {
                    gg7Var.getMessagesStorage().w1(j);
                    break;
                }
                break;
            case 6:
                if (jxbVar == null) {
                    xkd xkdVar2 = (xkd) tLObject;
                    gg7Var.b4(xkdVar2.pts, -1, xkdVar2.pts_count);
                }
                if (j != 0) {
                    gg7Var.getMessagesStorage().w1(j);
                    break;
                }
                break;
            case 7:
                if (j == 0) {
                    gg7Var.getClass();
                    break;
                } else {
                    gg7Var.getMessagesStorage().w1(j);
                    break;
                }
            case 8:
                if (j == 0) {
                    gg7Var.getClass();
                    break;
                } else {
                    gg7Var.getMessagesStorage().w1(j);
                    break;
                }
            case 9:
                gg7Var.getMessagesStorage().w1(j);
                break;
            case 10:
                if (j != 0) {
                    gg7Var.getMessagesStorage().w1(j);
                    break;
                }
                break;
            case 11:
                if (tLObject != null) {
                    jsb jsbVar = (jsb) tLObject;
                    gg7 gg7Var2 = this.b;
                    wi7 messagesStorage = gg7Var2.getMessagesStorage();
                    int i = jsbVar.onlines;
                    tq3 tq3Var = messagesStorage.a;
                    long j2 = this.c;
                    tq3Var.b(new xg7(messagesStorage, i, j2, (byte) 7));
                    pm.h3(new ag6((Object) gg7Var2, j2, (Object) jsbVar, (byte) 9));
                    break;
                }
                break;
            case 12:
                if (jxbVar == null) {
                    gg7Var.d4((g8d) tLObject, false);
                }
                if (j != 0) {
                    gg7Var.getMessagesStorage().w1(j);
                    break;
                }
                break;
            case 13:
                if (j != 0) {
                    gg7Var.getMessagesStorage().w1(j);
                }
                if (tLObject != null) {
                    gg7Var.d4((g8d) tLObject, false);
                    break;
                }
                break;
            case 14:
                if (jxbVar == null) {
                    gg7Var.getMessagesController().d4((g8d) tLObject, false);
                    pm.i3(new ce7(gg7Var, j, (byte) 20), 1000L);
                    break;
                }
                break;
            case 15:
                if (jxbVar != null) {
                    gg7Var.getClass();
                    break;
                } else {
                    gg7Var.getMessagesController().d4((g8d) tLObject, false);
                    pm.i3(new ce7(gg7Var, j, (byte) 19), 1000L);
                    break;
                }
            case 16:
                if (!loa.d(flb.b, tLObject)) {
                    if (jxbVar != null && jxbVar.code == 400) {
                        gg7Var.h3(0, -j, true);
                        break;
                    }
                } else {
                    long j3 = -j;
                    if (gg7Var.P0(j3) == null) {
                        gg7Var.h3(0, j3, true);
                        break;
                    }
                }
                break;
            default:
                pm.h3(new gc7(gg7Var, j, tLObject));
                break;
        }
    }
}
