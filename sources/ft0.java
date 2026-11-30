// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ft0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ft0(hd hdVar, long j, k5 k5Var, jg7 jg7Var) {
        this.a = (byte) 2;
        this.d = hdVar;
        this.b = j;
        this.c = k5Var;
        this.e = jg7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                gl.d3(new lb7((kt0) obj3, (hd) obj2, tLObject, this.b, (gfc) obj));
                break;
            case 1:
                gl.d3(new pm1(obj3, (Object) tLObject, obj2, (TLObject) tL_error, obj, this.b, (byte) 2));
                break;
            case 2:
                gl.d3(new lb7(obj2, (Object) tLObject, this.b, obj3, obj, (byte) 8));
                break;
            case 3:
                gl.d3(new lb7(obj3, (Object) tLObject, this.b, obj2, obj, (byte) 11));
                break;
            case 4:
                ce7 ce7Var = (ce7) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i = tL_messages_affectedHistory.offset;
                    long j = this.b;
                    if (i > 0) {
                        ce7Var.g0(j, iArr[0], inputPeer);
                    }
                    ce7Var.W3(tL_messages_affectedHistory.pts, -1, tL_messages_affectedHistory.pts_count);
                    rg7 messagesStorage = ce7Var.getMessagesStorage();
                    messagesStorage.a.c(new tf7(messagesStorage, j, (byte) 4));
                    break;
                }
                break;
            case 5:
                gl.d3(new pm1(obj3, (Object) tLObject, obj2, (TLObject) obj, (Object) tL_error, this.b, (byte) 4));
                break;
            case 6:
                gl.d3(new lb7(obj3, (Object) tLObject, obj2, this.b, obj, (byte) 17));
                break;
            default:
                h1c h1cVar = (h1c) obj3;
                e eVar = (e) obj2;
                ArrayList arrayList = (ArrayList) obj;
                h1cVar.getClass();
                if (tL_error != null) {
                    boolean equals = "PINNED_TOO_MUCH".equals(tL_error.text);
                    long j2 = this.b;
                    if (!equals) {
                        if ("PINNED_TOPIC_NOT_MODIFIED".equals(tL_error.text)) {
                            gl.d3(new mp2((Object) h1cVar, j2, false, (byte) 4));
                            break;
                        }
                    } else if (eVar != null) {
                        h1cVar.a(j2, arrayList, true);
                        gl.d3(new ef2(h1cVar, eVar, (byte) 14));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ft0(ce7 ce7Var, long j, Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.c = ce7Var;
        this.b = j;
        this.d = obj;
        this.e = tLObject;
    }

    public /* synthetic */ ft0(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ ft0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
