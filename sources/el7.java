// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class el7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ el7(kq7 kq7Var, long j, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.c;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    kq7Var.getMessagesStorage().v1(j);
                    break;
                }
                break;
            case 1:
                if (tL_error == null) {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    kq7Var.getMessagesStorage().v1(j);
                    break;
                }
                break;
            case 2:
                if (tL_error == null) {
                    ukc ukcVar = (ukc) tLObject;
                    kq7Var.d4(ukcVar.pts, -1, ukcVar.pts_count);
                }
                if (j != 0) {
                    kq7Var.getMessagesStorage().v1(j);
                    break;
                }
                break;
            case 3:
                if (j != 0) {
                    kq7Var.getMessagesStorage().v1(j);
                    break;
                }
                break;
            case 4:
                if (tL_error == null) {
                    ukc ukcVar2 = (ukc) tLObject;
                    kq7Var.d4(ukcVar2.pts, -1, ukcVar2.pts_count);
                }
                if (j != 0) {
                    kq7Var.getMessagesStorage().v1(j);
                    break;
                }
                break;
            case 5:
                if (tL_error == null) {
                    an.h3(new bm7(kq7Var, tLObject, j));
                    break;
                }
                break;
            case 6:
                if (j == 0) {
                    kq7Var.getClass();
                    break;
                } else {
                    kq7Var.getMessagesStorage().v1(j);
                    break;
                }
            case 7:
                if (j == 0) {
                    kq7Var.getClass();
                    break;
                } else {
                    kq7Var.getMessagesStorage().v1(j);
                    break;
                }
            case 8:
                if (j != 0) {
                    kq7Var.getMessagesStorage().v1(j);
                    break;
                }
                break;
            case 9:
                kq7Var.getMessagesStorage().v1(j);
                break;
            case 10:
                if (tL_error == null) {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    kq7Var.getMessagesStorage().v1(j);
                    break;
                }
                break;
            case 11:
                if (tLObject != null) {
                    d2c d2cVar = (d2c) tLObject;
                    kq7 kq7Var2 = this.b;
                    at7 messagesStorage = kq7Var2.getMessagesStorage();
                    int i = d2cVar.onlines;
                    jv3 jv3Var = messagesStorage.a;
                    long j2 = this.c;
                    jv3Var.b(new cr7(messagesStorage, i, j2, (byte) 7));
                    an.h3(new zo6((Object) kq7Var2, j2, (Object) d2cVar, (byte) 9));
                    break;
                }
                break;
            case 12:
                if (tL_error == null) {
                    kq7Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    an.i3(new bl7(kq7Var, j, (byte) 21), 1000L);
                    break;
                }
                break;
            case 13:
                if (tL_error != null) {
                    kq7Var.getClass();
                    break;
                } else {
                    kq7Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    an.i3(new bl7(kq7Var, j, (byte) 19), 1000L);
                    break;
                }
            case 14:
                if (j != 0) {
                    kq7Var.getMessagesStorage().v1(j);
                }
                if (tLObject != null) {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 15:
                if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error != null && tL_error.code == 400) {
                        kq7Var.j3(0, -j, true);
                        break;
                    }
                } else {
                    long j3 = -j;
                    if (kq7Var.P0(j3) == null) {
                        kq7Var.j3(0, j3, true);
                        break;
                    }
                }
                break;
            case 16:
                an.h3(new bm7(kq7Var, j, tLObject));
                break;
            default:
                if (tLObject instanceof pic) {
                    kq7Var.Z3(j, (pic) tLObject);
                    break;
                }
                break;
        }
    }
}
