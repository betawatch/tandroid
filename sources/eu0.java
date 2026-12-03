// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eu0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ eu0(qd qdVar, long j, k5 k5Var, gj7 gj7Var) {
        this.a = (byte) 2;
        this.d = qdVar;
        this.b = j;
        this.c = k5Var;
        this.e = gj7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                pl.e3(new ce7((ju0) obj3, (qd) obj2, tLObject, this.b, (qic) obj));
                break;
            case 1:
                pl.e3(new pn1(obj3, (Object) tLObject, obj2, (TLObject) tL_error, obj, this.b, (byte) 2));
                break;
            case 2:
                pl.e3(new ce7(obj2, (Object) tLObject, this.b, obj3, obj, (byte) 8));
                break;
            case 3:
                pl.e3(new ce7(obj3, (Object) tLObject, this.b, obj2, obj, (byte) 11));
                break;
            case 4:
                ah7 ah7Var = (ah7) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i = tL_messages_affectedHistory.offset;
                    long j = this.b;
                    if (i > 0) {
                        ah7Var.g0(j, iArr[0], inputPeer);
                    }
                    ah7Var.X3(tL_messages_affectedHistory.pts, -1, tL_messages_affectedHistory.pts_count);
                    pj7 messagesStorage = ah7Var.getMessagesStorage();
                    messagesStorage.a.b(new ri7(messagesStorage, j, (byte) 4));
                    break;
                }
                break;
            case 5:
                pl.e3(new pn1(obj3, (Object) tLObject, obj2, (TLObject) obj, (Object) tL_error, this.b, (byte) 4));
                break;
            case 6:
                pl.e3(new ce7(obj3, (Object) tLObject, obj2, this.b, obj, (byte) 17));
                break;
            default:
                q4c q4cVar = (q4c) obj3;
                e eVar = (e) obj2;
                ArrayList arrayList = (ArrayList) obj;
                q4cVar.getClass();
                if (tL_error != null) {
                    boolean equals = "PINNED_TOO_MUCH".equals(tL_error.text);
                    long j2 = this.b;
                    if (!equals) {
                        if ("PINNED_TOPIC_NOT_MODIFIED".equals(tL_error.text)) {
                            pl.e3(new uq2((Object) q4cVar, j2, false, (byte) 4));
                            break;
                        }
                    } else if (eVar != null) {
                        q4cVar.a(j2, arrayList, true);
                        pl.e3(new mg2(q4cVar, eVar, (byte) 14));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ eu0(ah7 ah7Var, long j, Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.c = ah7Var;
        this.b = j;
        this.d = obj;
        this.e = tLObject;
    }

    public /* synthetic */ eu0(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ eu0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
