// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class jd7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ jd7(gj7 gj7Var, long j, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.c;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof m6d) {
                    gj7Var.Z3(j, (m6d) tLObject);
                    break;
                }
                break;
            case 1:
                if (tL_error == null) {
                    gj7Var.f4((ezc) tLObject, false);
                }
                if (j != 0) {
                    gj7Var.getMessagesStorage().v1(j);
                    break;
                }
                break;
            case 2:
                if (tL_error == null) {
                    gj7Var.f4((ezc) tLObject, false);
                }
                if (j != 0) {
                    gj7Var.getMessagesStorage().v1(j);
                    break;
                }
                break;
            case 3:
                if (tL_error == null) {
                    x9d x9dVar = (x9d) tLObject;
                    gj7Var.d4(x9dVar.pts, -1, x9dVar.pts_count);
                }
                if (j != 0) {
                    gj7Var.getMessagesStorage().v1(j);
                    break;
                }
                break;
            case 4:
                if (tL_error == null) {
                    nm.h3(new af7(gj7Var, tLObject, j));
                    break;
                }
                break;
            case 5:
                if (j != 0) {
                    gj7Var.getMessagesStorage().v1(j);
                    break;
                }
                break;
            case 6:
                if (tL_error == null) {
                    x9d x9dVar2 = (x9d) tLObject;
                    gj7Var.d4(x9dVar2.pts, -1, x9dVar2.pts_count);
                }
                if (j != 0) {
                    gj7Var.getMessagesStorage().v1(j);
                    break;
                }
                break;
            case 7:
                if (j == 0) {
                    gj7Var.getClass();
                    break;
                } else {
                    gj7Var.getMessagesStorage().v1(j);
                    break;
                }
            case 8:
                if (j == 0) {
                    gj7Var.getClass();
                    break;
                } else {
                    gj7Var.getMessagesStorage().v1(j);
                    break;
                }
            case 9:
                gj7Var.getMessagesStorage().v1(j);
                break;
            case 10:
                if (j != 0) {
                    gj7Var.getMessagesStorage().v1(j);
                    break;
                }
                break;
            case 11:
                if (tL_error == null) {
                    gj7Var.f4((ezc) tLObject, false);
                }
                if (j != 0) {
                    gj7Var.getMessagesStorage().v1(j);
                    break;
                }
                break;
            case 12:
                if (tLObject != null) {
                    kwb kwbVar = (kwb) tLObject;
                    gj7 gj7Var2 = this.b;
                    xl7 messagesStorage = gj7Var2.getMessagesStorage();
                    int i = kwbVar.onlines;
                    is3 is3Var = messagesStorage.a;
                    long j2 = this.c;
                    is3Var.b(new wj7(messagesStorage, i, j2, (byte) 7));
                    nm.h3(new ti6((Object) gj7Var2, j2, (Object) kwbVar, (byte) 9));
                    break;
                }
                break;
            case 13:
                if (j != 0) {
                    gj7Var.getMessagesStorage().v1(j);
                }
                if (tLObject != null) {
                    gj7Var.f4((ezc) tLObject, false);
                    break;
                }
                break;
            case 14:
                if (tL_error == null) {
                    gj7Var.getMessagesController().f4((ezc) tLObject, false);
                    nm.i3(new fh7(gj7Var, j, (byte) 21), 1000L);
                    break;
                }
                break;
            case 15:
                if (tL_error != null) {
                    gj7Var.getClass();
                    break;
                } else {
                    gj7Var.getMessagesController().f4((ezc) tLObject, false);
                    nm.i3(new fh7(gj7Var, j, (byte) 19), 1000L);
                    break;
                }
            case 16:
                if (!emb.d(hqb.b, tLObject)) {
                    if (tL_error != null && tL_error.code == 400) {
                        gj7Var.j3(0, -j, true);
                        break;
                    }
                } else {
                    long j3 = -j;
                    if (gj7Var.P0(j3) == null) {
                        gj7Var.j3(0, j3, true);
                        break;
                    }
                }
                break;
            default:
                nm.h3(new af7(gj7Var, j, tLObject));
                break;
        }
    }
}
