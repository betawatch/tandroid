// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rt0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ rt0(hd hdVar, long j, k5 k5Var, mi7 mi7Var) {
        this.a = (byte) 2;
        this.d = hdVar;
        this.b = j;
        this.c = k5Var;
        this.e = mi7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                gl.d3(new od7((wt0) obj3, (hd) obj2, tLObject, this.b, (vhc) obj));
                break;
            case 1:
                gl.d3(new bn1(obj3, (Object) tLObject, obj2, (TLObject) tL_error, obj, this.b, (byte) 2));
                break;
            case 2:
                gl.d3(new od7(obj2, (Object) tLObject, this.b, obj3, obj, (byte) 8));
                break;
            case 3:
                gl.d3(new od7(obj3, (Object) tLObject, this.b, obj2, obj, (byte) 11));
                break;
            case 4:
                fg7 fg7Var = (fg7) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i = tL_messages_affectedHistory.offset;
                    long j = this.b;
                    if (i > 0) {
                        fg7Var.g0(j, iArr[0], inputPeer);
                    }
                    fg7Var.W3(tL_messages_affectedHistory.pts, -1, tL_messages_affectedHistory.pts_count);
                    vi7 messagesStorage = fg7Var.getMessagesStorage();
                    messagesStorage.a.c(new wh7(messagesStorage, j, (byte) 4));
                    break;
                }
                break;
            case 5:
                gl.d3(new bn1(obj3, (Object) tLObject, obj2, (TLObject) obj, (Object) tL_error, this.b, (byte) 4));
                break;
            case 6:
                gl.d3(new od7(obj3, (Object) tLObject, obj2, this.b, obj, (byte) 17));
                break;
            default:
                x3c x3cVar = (x3c) obj3;
                e eVar = (e) obj2;
                ArrayList arrayList = (ArrayList) obj;
                x3cVar.getClass();
                if (tL_error != null) {
                    boolean equals = "PINNED_TOO_MUCH".equals(tL_error.text);
                    long j2 = this.b;
                    if (!equals) {
                        if ("PINNED_TOPIC_NOT_MODIFIED".equals(tL_error.text)) {
                            gl.d3(new gq2((Object) x3cVar, j2, false, (byte) 4));
                            break;
                        }
                    } else if (eVar != null) {
                        x3cVar.a(j2, arrayList, true);
                        gl.d3(new yf2(x3cVar, eVar, (byte) 14));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ rt0(fg7 fg7Var, long j, Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.c = fg7Var;
        this.b = j;
        this.d = obj;
        this.e = tLObject;
    }

    public /* synthetic */ rt0(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ rt0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
