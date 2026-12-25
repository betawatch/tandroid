// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class aw0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ aw0(ef efVar, long j, k5 k5Var, hs7 hs7Var) {
        this.a = (byte) 2;
        this.d = efVar;
        this.b = j;
        this.c = k5Var;
        this.e = hs7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                cn.g3(new dn7((fw0) obj3, (ef) obj2, tLObject, this.b, (cxc) obj));
                break;
            case 1:
                cn.g3(new mp1(obj3, (Object) tLObject, obj2, (TLObject) tL_error, obj, this.b, (byte) 2));
                break;
            case 2:
                cn.g3(new dn7(obj2, (Object) tLObject, this.b, obj3, obj, (byte) 8));
                break;
            case 3:
                cn.g3(new dn7(obj3, (Object) tLObject, this.b, obj2, obj, (byte) 10));
                break;
            case 4:
                cq7 cq7Var = (cq7) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i = tL_messages_affectedHistory.offset;
                    long j = this.b;
                    if (i > 0) {
                        cq7Var.h0(j, iArr[0], inputPeer);
                    }
                    cq7Var.c4(tL_messages_affectedHistory.pts, -1, tL_messages_affectedHistory.pts_count);
                    qs7 messagesStorage = cq7Var.getMessagesStorage();
                    messagesStorage.a.b(new tr7(messagesStorage, j, (byte) 4));
                    break;
                }
                break;
            case 5:
                cn.g3(new mp1(obj3, (Object) tLObject, obj2, (TLObject) obj, (Object) tL_error, this.b, (byte) 4));
                break;
            case 6:
                cn.g3(new dn7(obj3, (Object) tLObject, obj2, this.b, obj, (byte) 17));
                break;
            default:
                gic gicVar = (gic) obj3;
                e eVar = (e) obj2;
                ArrayList arrayList = (ArrayList) obj;
                gicVar.getClass();
                if (tL_error != null) {
                    boolean equals = "PINNED_TOO_MUCH".equals(tL_error.text);
                    long j2 = this.b;
                    if (!equals) {
                        if ("PINNED_TOPIC_NOT_MODIFIED".equals(tL_error.text)) {
                            cn.g3(new ut2((Object) gicVar, j2, false, (byte) 6));
                            break;
                        }
                    } else if (eVar != null) {
                        gicVar.a(j2, arrayList, true);
                        cn.g3(new hj2(gicVar, eVar, (byte) 14));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ aw0(cq7 cq7Var, long j, Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.c = cq7Var;
        this.b = j;
        this.d = obj;
        this.e = tLObject;
    }

    public /* synthetic */ aw0(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ aw0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
