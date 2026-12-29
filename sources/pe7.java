// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class pe7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ pe7(mk7 mk7Var, long j, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.c;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof g9d) {
                    mk7Var.X3(j, (g9d) tLObject);
                    break;
                }
                break;
            case 1:
                if (tL_error == null) {
                    mk7Var.d4((y1d) tLObject, false);
                }
                if (j != 0) {
                    mk7Var.getMessagesStorage().w1(j);
                    break;
                }
                break;
            case 2:
                if (tL_error == null) {
                    mk7Var.d4((y1d) tLObject, false);
                }
                if (j != 0) {
                    mk7Var.getMessagesStorage().w1(j);
                    break;
                }
                break;
            case 3:
                if (tL_error == null) {
                    rcd rcdVar = (rcd) tLObject;
                    mk7Var.b4(rcdVar.pts, -1, rcdVar.pts_count);
                }
                if (j != 0) {
                    mk7Var.getMessagesStorage().w1(j);
                    break;
                }
                break;
            case 4:
                if (tL_error == null) {
                    nm.h3(new hg7(mk7Var, tLObject, j));
                    break;
                }
                break;
            case 5:
                if (j != 0) {
                    mk7Var.getMessagesStorage().w1(j);
                    break;
                }
                break;
            case 6:
                if (tL_error == null) {
                    rcd rcdVar2 = (rcd) tLObject;
                    mk7Var.b4(rcdVar2.pts, -1, rcdVar2.pts_count);
                }
                if (j != 0) {
                    mk7Var.getMessagesStorage().w1(j);
                    break;
                }
                break;
            case 7:
                if (j == 0) {
                    mk7Var.getClass();
                    break;
                } else {
                    mk7Var.getMessagesStorage().w1(j);
                    break;
                }
            case 8:
                if (j == 0) {
                    mk7Var.getClass();
                    break;
                } else {
                    mk7Var.getMessagesStorage().w1(j);
                    break;
                }
            case 9:
                mk7Var.getMessagesStorage().w1(j);
                break;
            case 10:
                if (j != 0) {
                    mk7Var.getMessagesStorage().w1(j);
                    break;
                }
                break;
            case 11:
                if (tL_error == null) {
                    mk7Var.d4((y1d) tLObject, false);
                }
                if (j != 0) {
                    mk7Var.getMessagesStorage().w1(j);
                    break;
                }
                break;
            case 12:
                if (tLObject != null) {
                    syb sybVar = (syb) tLObject;
                    mk7 mk7Var2 = this.b;
                    cn7 messagesStorage = mk7Var2.getMessagesStorage();
                    int i = sybVar.onlines;
                    js3 js3Var = messagesStorage.a;
                    long j2 = this.c;
                    js3Var.b(new cl7(messagesStorage, i, j2, (byte) 7));
                    nm.h3(new oj6((Object) mk7Var2, j2, (Object) sybVar, (byte) 9));
                    break;
                }
                break;
            case 13:
                if (j != 0) {
                    mk7Var.getMessagesStorage().w1(j);
                }
                if (tLObject != null) {
                    mk7Var.d4((y1d) tLObject, false);
                    break;
                }
                break;
            case 14:
                if (tL_error == null) {
                    mk7Var.getMessagesController().d4((y1d) tLObject, false);
                    nm.i3(new ki7(mk7Var, j, (byte) 21), 1000L);
                    break;
                }
                break;
            case 15:
                if (tL_error != null) {
                    mk7Var.getClass();
                    break;
                } else {
                    mk7Var.getMessagesController().d4((y1d) tLObject, false);
                    nm.i3(new ki7(mk7Var, j, (byte) 19), 1000L);
                    break;
                }
            case 16:
                if (!mob.d(psb.b, tLObject)) {
                    if (tL_error != null && tL_error.code == 400) {
                        mk7Var.h3(0, -j, true);
                        break;
                    }
                } else {
                    long j3 = -j;
                    if (mk7Var.P0(j3) == null) {
                        mk7Var.h3(0, j3, true);
                        break;
                    }
                }
                break;
            default:
                nm.h3(new hg7(mk7Var, j, tLObject));
                break;
        }
    }
}
