// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class pk7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ pk7(wp7 wp7Var, long j, byte b) {
        this.a = b;
        this.b = wp7Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.c;
        wp7 wp7Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    wp7Var.f4((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    wp7Var.getMessagesStorage().v1(j);
                    break;
                }
                break;
            case 1:
                if (tL_error == null) {
                    wp7Var.f4((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    wp7Var.getMessagesStorage().v1(j);
                    break;
                }
                break;
            case 2:
                if (tL_error == null) {
                    mjc mjcVar = (mjc) tLObject;
                    wp7Var.d4(mjcVar.pts, -1, mjcVar.pts_count);
                }
                if (j != 0) {
                    wp7Var.getMessagesStorage().v1(j);
                    break;
                }
                break;
            case 3:
                if (j != 0) {
                    wp7Var.getMessagesStorage().v1(j);
                    break;
                }
                break;
            case 4:
                if (tL_error == null) {
                    mjc mjcVar2 = (mjc) tLObject;
                    wp7Var.d4(mjcVar2.pts, -1, mjcVar2.pts_count);
                }
                if (j != 0) {
                    wp7Var.getMessagesStorage().v1(j);
                    break;
                }
                break;
            case 5:
                if (tL_error == null) {
                    an.h3(new ml7(wp7Var, tLObject, j));
                    break;
                }
                break;
            case 6:
                if (j == 0) {
                    wp7Var.getClass();
                    break;
                } else {
                    wp7Var.getMessagesStorage().v1(j);
                    break;
                }
            case 7:
                if (j == 0) {
                    wp7Var.getClass();
                    break;
                } else {
                    wp7Var.getMessagesStorage().v1(j);
                    break;
                }
            case 8:
                if (j != 0) {
                    wp7Var.getMessagesStorage().v1(j);
                    break;
                }
                break;
            case 9:
                wp7Var.getMessagesStorage().v1(j);
                break;
            case 10:
                if (tL_error == null) {
                    wp7Var.f4((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    wp7Var.getMessagesStorage().v1(j);
                    break;
                }
                break;
            case 11:
                if (tLObject != null) {
                    w0c w0cVar = (w0c) tLObject;
                    wp7 wp7Var2 = this.b;
                    ms7 messagesStorage = wp7Var2.getMessagesStorage();
                    int i = w0cVar.onlines;
                    iv3 iv3Var = messagesStorage.a;
                    long j2 = this.c;
                    iv3Var.b(new nq7(messagesStorage, i, j2, (byte) 7));
                    an.h3(new xo6((Object) wp7Var2, j2, (Object) w0cVar, (byte) 9));
                    break;
                }
                break;
            case 12:
                if (tL_error == null) {
                    wp7Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    an.i3(new mk7(wp7Var, j, (byte) 21), 1000L);
                    break;
                }
                break;
            case 13:
                if (tL_error != null) {
                    wp7Var.getClass();
                    break;
                } else {
                    wp7Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    an.i3(new mk7(wp7Var, j, (byte) 19), 1000L);
                    break;
                }
            case 14:
                if (j != 0) {
                    wp7Var.getMessagesStorage().v1(j);
                }
                if (tLObject != null) {
                    wp7Var.f4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 15:
                if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error != null && tL_error.code == 400) {
                        wp7Var.j3(0, -j, true);
                        break;
                    }
                } else {
                    long j3 = -j;
                    if (wp7Var.P0(j3) == null) {
                        wp7Var.j3(0, j3, true);
                        break;
                    }
                }
                break;
            case 16:
                an.h3(new ml7(wp7Var, j, tLObject));
                break;
            default:
                if (tLObject instanceof hhc) {
                    wp7Var.Z3(j, (hhc) tLObject);
                    break;
                }
                break;
        }
    }
}
