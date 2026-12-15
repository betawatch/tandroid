// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class ou0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ou0(de deVar, long j, k5 k5Var, tl7 tl7Var) {
        this.a = (byte) 2;
        this.d = deVar;
        this.b = j;
        this.c = k5Var;
        this.e = tl7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                bm.f3(new wg7((tu0) obj3, (de) obj2, tLObject, this.b, (cnc) obj));
                break;
            case 1:
                bm.f3(new vn1(obj3, (Object) tLObject, obj2, (TLObject) tL_error, obj, this.b, (byte) 2));
                break;
            case 2:
                bm.f3(new wg7(obj2, (Object) tLObject, this.b, obj3, obj, (byte) 8));
                break;
            case 3:
                bm.f3(new wg7(obj3, (Object) tLObject, this.b, obj2, obj, (byte) 10));
                break;
            case 4:
                oj7 oj7Var = (oj7) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i = tL_messages_affectedHistory.offset;
                    long j = this.b;
                    if (i > 0) {
                        oj7Var.g0(j, iArr[0], inputPeer);
                    }
                    oj7Var.X3(tL_messages_affectedHistory.pts, -1, tL_messages_affectedHistory.pts_count);
                    cm7 messagesStorage = oj7Var.getMessagesStorage();
                    messagesStorage.a.b(new el7(messagesStorage, j, (byte) 4));
                    break;
                }
                break;
            case 5:
                bm.f3(new vn1(obj3, (Object) tLObject, obj2, (TLObject) obj, (Object) tL_error, this.b, (byte) 4));
                break;
            case 6:
                bm.f3(new wg7(obj3, (Object) tLObject, obj2, this.b, obj, (byte) 17));
                break;
            default:
                d9c d9cVar = (d9c) obj3;
                e eVar = (e) obj2;
                ArrayList arrayList = (ArrayList) obj;
                d9cVar.getClass();
                if (tL_error != null) {
                    boolean equals = "PINNED_TOO_MUCH".equals(tL_error.text);
                    long j2 = this.b;
                    if (!equals) {
                        if ("PINNED_TOPIC_NOT_MODIFIED".equals(tL_error.text)) {
                            bm.f3(new or2((Object) d9cVar, j2, false, (byte) 4));
                            break;
                        }
                    } else if (eVar != null) {
                        d9cVar.a(j2, arrayList, true);
                        bm.f3(new ch2(d9cVar, eVar, (byte) 14));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ou0(oj7 oj7Var, long j, Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.c = oj7Var;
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
