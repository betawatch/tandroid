// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fu0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fu0(ie ieVar, long j, k5 k5Var, fh7 fh7Var) {
        this.a = (byte) 2;
        this.d = ieVar;
        this.b = j;
        this.c = k5Var;
        this.e = fh7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                hm.c3(new ic7((ku0) obj3, (ie) obj2, tLObject, this.b, (rfc) obj));
                break;
            case 1:
                hm.c3(new nn1(obj3, (Object) tLObject, obj2, (TLObject) tL_error, obj, this.b, (byte) 2));
                break;
            case 2:
                hm.c3(new ic7(obj2, (Object) tLObject, this.b, obj3, obj, (byte) 8));
                break;
            case 3:
                hm.c3(new ic7(obj3, (Object) tLObject, this.b, obj2, obj, (byte) 11));
                break;
            case 4:
                ye7 ye7Var = (ye7) obj3;
                int[] iArr = (int[]) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i = tL_messages_affectedHistory.offset;
                    long j = this.b;
                    if (i > 0) {
                        ye7Var.g0(j, iArr[0], inputPeer);
                    }
                    ye7Var.X3(tL_messages_affectedHistory.pts, -1, tL_messages_affectedHistory.pts_count);
                    nh7 messagesStorage = ye7Var.getMessagesStorage();
                    messagesStorage.a.c(new pg7(messagesStorage, j, (byte) 4));
                    break;
                }
                break;
            case 5:
                hm.c3(new nn1(obj3, (Object) tLObject, obj2, (TLObject) obj, (Object) tL_error, this.b, (byte) 3));
                break;
            case 6:
                hm.c3(new ic7(obj3, (Object) tLObject, obj2, this.b, obj, (byte) 17));
                break;
            default:
                s1c s1cVar = (s1c) obj3;
                e eVar = (e) obj2;
                ArrayList arrayList = (ArrayList) obj;
                s1cVar.getClass();
                if (tL_error != null) {
                    boolean equals = "PINNED_TOO_MUCH".equals(tL_error.text);
                    long j2 = this.b;
                    if (!equals) {
                        if ("PINNED_TOPIC_NOT_MODIFIED".equals(tL_error.text)) {
                            hm.c3(new jq2((Object) s1cVar, j2, false, (byte) 4));
                            break;
                        }
                    } else if (eVar != null) {
                        s1cVar.a(j2, arrayList, true);
                        hm.c3(new bg2(s1cVar, eVar, (byte) 14));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ fu0(ye7 ye7Var, long j, Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.c = ye7Var;
        this.b = j;
        this.d = obj;
        this.e = tLObject;
    }

    public /* synthetic */ fu0(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ fu0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
