// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class iu0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ iu0(bf bfVar, long j, l5 l5Var, yf7 yf7Var) {
        this.a = (byte) 2;
        this.d = bfVar;
        this.b = j;
        this.c = l5Var;
        this.e = yf7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        switch (this.a) {
            case 0:
                pm.h3(new sa7((nu0) this.c, (bf) this.d, tLObject, this.b, (xjf) this.e));
                return;
            case 1:
                pm.h3(new qn1(this.c, (Object) tLObject, this.d, (TLObject) bvbVar, this.e, this.b, (byte) 2));
                return;
            case 2:
                pm.h3(new sa7(this.d, (Object) tLObject, this.b, this.c, this.e, (byte) 8));
                return;
            case 3:
                fm6 fm6Var = (fm6) this.c;
                long j = this.b;
                dm6 dm6Var = (dm6) this.d;
                byte[] bArr = (byte[]) this.e;
                synchronized (fm6Var) {
                    if (tLObject instanceof Vector) {
                        fm6Var.a(((Vector) tLObject).objects);
                    }
                    if (fm6Var.p.containsKey(Long.valueOf(j))) {
                        fm6.q.postRunnable(new cm6(fm6Var, dm6Var, bArr, (byte) 0));
                    } else {
                        fm6Var.k = false;
                        fm6Var.d(dm6Var, "RETRY_NO_CDN_HASH");
                    }
                }
                return;
            case 4:
                pm.h3(new sa7(this.c, (Object) tLObject, this.b, this.d, this.e, (byte) 10));
                return;
            case 5:
                rd7 rd7Var = (rd7) this.c;
                long j2 = this.b;
                int[] iArr = (int[]) this.d;
                r2c r2cVar = (r2c) this.e;
                if (bvbVar == null) {
                    ald aldVar = (ald) tLObject;
                    if (aldVar.offset > 0) {
                        rd7Var.h0(j2, iArr[0], r2cVar);
                    }
                    rd7Var.b4(aldVar.pts, -1, aldVar.pts_count);
                    hg7 messagesStorage = rd7Var.getMessagesStorage();
                    messagesStorage.a.b(new jf7(messagesStorage, j2, (byte) 4));
                    return;
                }
                return;
            case 6:
                pm.h3(new qn1(this.c, (Object) tLObject, this.d, (TLObject) this.e, (Object) bvbVar, this.b, (byte) 4));
                return;
            case 7:
                pm.h3(new sa7(this.c, (Object) tLObject, this.d, this.b, this.e, (byte) 17));
                return;
            default:
                t5f t5fVar = (t5f) this.c;
                e eVar = (e) this.d;
                long j3 = this.b;
                ArrayList arrayList = (ArrayList) this.e;
                t5fVar.getClass();
                if (bvbVar != null) {
                    if ("PINNED_TOO_MUCH".equals(bvbVar.text)) {
                        if (eVar != null) {
                            t5fVar.a(j3, arrayList, true);
                            pm.h3(new he2(t5fVar, eVar, (byte) 14));
                            return;
                        }
                        return;
                    }
                    if ("PINNED_TOPIC_NOT_MODIFIED".equals(bvbVar.text)) {
                        pm.h3(new po2((Object) t5fVar, j3, false, (byte) 6));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ iu0(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ iu0(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ iu0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
