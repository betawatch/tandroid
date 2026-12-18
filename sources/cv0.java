// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class cv0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cv0(ee eeVar, long j, k5 k5Var, jr7 jr7Var) {
        this.a = (byte) 2;
        this.d = eeVar;
        this.b = j;
        this.c = k5Var;
        this.e = jr7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                cm.f3(new lm7((hv0) this.c, (ee) this.d, tLObject, this.b, (yvc) this.e));
                return;
            case 1:
                cm.f3(new qo1(this.c, (Object) tLObject, this.d, (TLObject) tL_error, this.e, this.b, (byte) 2));
                return;
            case 2:
                cm.f3(new lm7(this.d, (Object) tLObject, this.b, this.c, this.e, (byte) 8));
                return;
            case 3:
                qw6 qw6Var = (qw6) this.c;
                long j = this.b;
                ow6 ow6Var = (ow6) this.d;
                byte[] bArr = (byte[]) this.e;
                synchronized (qw6Var) {
                    if (tLObject instanceof Vector) {
                        qw6Var.a(((Vector) tLObject).objects);
                    }
                    if (qw6Var.p.containsKey(Long.valueOf(j))) {
                        qw6.q.postRunnable(new nw6(qw6Var, ow6Var, bArr, (byte) 0));
                    } else {
                        qw6Var.k = false;
                        qw6Var.d(ow6Var, "RETRY_NO_CDN_HASH");
                    }
                }
                return;
            case 4:
                cm.f3(new lm7(this.c, (Object) tLObject, this.b, this.d, this.e, (byte) 10));
                return;
            case 5:
                ep7 ep7Var = (ep7) this.c;
                long j2 = this.b;
                int[] iArr = (int[]) this.d;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.e;
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    if (tL_messages_affectedHistory.offset > 0) {
                        ep7Var.g0(j2, iArr[0], inputPeer);
                    }
                    ep7Var.X3(tL_messages_affectedHistory.pts, -1, tL_messages_affectedHistory.pts_count);
                    sr7 messagesStorage = ep7Var.getMessagesStorage();
                    messagesStorage.a.b(new vq7(messagesStorage, j2, (byte) 4));
                    return;
                }
                return;
            case 6:
                cm.f3(new qo1(this.c, (Object) tLObject, this.d, (TLObject) this.e, (Object) tL_error, this.b, (byte) 4));
                return;
            case 7:
                cm.f3(new lm7(this.c, (Object) tLObject, this.d, this.b, this.e, (byte) 17));
                return;
            default:
                khc khcVar = (khc) this.c;
                e eVar = (e) this.d;
                long j3 = this.b;
                ArrayList arrayList = (ArrayList) this.e;
                khcVar.getClass();
                if (tL_error != null) {
                    if ("PINNED_TOO_MUCH".equals(tL_error.text)) {
                        if (eVar != null) {
                            khcVar.a(j3, arrayList, true);
                            cm.f3(new fi2(khcVar, eVar, (byte) 14));
                            return;
                        }
                        return;
                    }
                    if ("PINNED_TOPIC_NOT_MODIFIED".equals(tL_error.text)) {
                        cm.f3(new ts2((Object) khcVar, j3, false, (byte) 6));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ cv0(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ cv0(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ cv0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
