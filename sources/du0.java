// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class du0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ du0(pd pdVar, long j, k5 k5Var, gj7 gj7Var) {
        this.a = (byte) 2;
        this.d = pdVar;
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
                ol.d3(new he7((iu0) obj3, (pd) obj2, tLObject, this.b, (qic) obj));
                break;
            case 1:
                ol.d3(new on1(obj3, (Object) tLObject, obj2, (TLObject) tL_error, obj, this.b, (byte) 2));
                break;
            case 2:
                ol.d3(new he7(obj2, (Object) tLObject, this.b, obj3, obj, (byte) 8));
                break;
            case 3:
                ol.d3(new he7(obj3, (Object) tLObject, this.b, obj2, obj, (byte) 11));
                break;
            case 4:
                zg7 zg7Var = (zg7) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i = tL_messages_affectedHistory.offset;
                    long j = this.b;
                    if (i > 0) {
                        zg7Var.g0(j, iArr[0], inputPeer);
                    }
                    zg7Var.V3(tL_messages_affectedHistory.pts, -1, tL_messages_affectedHistory.pts_count);
                    pj7 messagesStorage = zg7Var.getMessagesStorage();
                    messagesStorage.a.c(new ri7(messagesStorage, j, (byte) 4));
                    break;
                }
                break;
            case 5:
                ol.d3(new on1(obj3, (Object) tLObject, obj2, (TLObject) obj, (Object) tL_error, this.b, (byte) 4));
                break;
            case 6:
                ol.d3(new he7(obj3, (Object) tLObject, obj2, this.b, obj, (byte) 17));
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
                            ol.d3(new tq2((Object) q4cVar, j2, false, (byte) 4));
                            break;
                        }
                    } else if (eVar != null) {
                        q4cVar.a(j2, arrayList, true);
                        ol.d3(new lg2(q4cVar, eVar, (byte) 14));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ du0(zg7 zg7Var, long j, Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.c = zg7Var;
        this.b = j;
        this.d = obj;
        this.e = tLObject;
    }

    public /* synthetic */ du0(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ du0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
