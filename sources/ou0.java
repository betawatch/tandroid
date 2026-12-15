// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ou0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ou0(de deVar, long j, k5 k5Var, nl7 nl7Var) {
        this.a = (byte) 2;
        this.d = deVar;
        this.b = j;
        this.c = k5Var;
        this.e = nl7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                bm.f3(new qg7((tu0) obj3, (de) obj2, tLObject, this.b, (qmc) obj));
                break;
            case 1:
                bm.f3(new vn1(obj3, (Object) tLObject, obj2, (TLObject) tL_error, obj, this.b, (byte) 2));
                break;
            case 2:
                bm.f3(new qg7(obj2, (Object) tLObject, this.b, obj3, obj, (byte) 8));
                break;
            case 3:
                bm.f3(new qg7(obj3, (Object) tLObject, this.b, obj2, obj, (byte) 10));
                break;
            case 4:
                ij7 ij7Var = (ij7) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i = tL_messages_affectedHistory.offset;
                    long j = this.b;
                    if (i > 0) {
                        ij7Var.g0(j, iArr[0], inputPeer);
                    }
                    ij7Var.X3(tL_messages_affectedHistory.pts, -1, tL_messages_affectedHistory.pts_count);
                    wl7 messagesStorage = ij7Var.getMessagesStorage();
                    messagesStorage.a.b(new xk7(messagesStorage, j, (byte) 4));
                    break;
                }
                break;
            case 5:
                bm.f3(new vn1(obj3, (Object) tLObject, obj2, (TLObject) obj, (Object) tL_error, this.b, (byte) 4));
                break;
            case 6:
                bm.f3(new qg7(obj3, (Object) tLObject, obj2, this.b, obj, (byte) 17));
                break;
            default:
                s8c s8cVar = (s8c) obj3;
                e eVar = (e) obj2;
                ArrayList arrayList = (ArrayList) obj;
                s8cVar.getClass();
                if (tL_error != null) {
                    boolean equals = "PINNED_TOO_MUCH".equals(tL_error.text);
                    long j2 = this.b;
                    if (!equals) {
                        if ("PINNED_TOPIC_NOT_MODIFIED".equals(tL_error.text)) {
                            bm.f3(new or2((Object) s8cVar, j2, false, (byte) 4));
                            break;
                        }
                    } else if (eVar != null) {
                        s8cVar.a(j2, arrayList, true);
                        bm.f3(new ch2(s8cVar, eVar, (byte) 14));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ou0(ij7 ij7Var, long j, Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.c = ij7Var;
        this.b = j;
        this.d = obj;
        this.e = tLObject;
    }

    public /* synthetic */ ou0(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ ou0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
