// default package

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ds2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ds2(wu1 wu1Var, TLRPC.FileLocation[] fileLocationArr, String str, TLRPC.FileLocation[] fileLocationArr2, long j) {
        this.a = (byte) 2;
        this.c = wu1Var;
        this.d = fileLocationArr;
        this.e = str;
        this.f = fileLocationArr2;
        this.b = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((ConferenceCall) obj4).lambda$poll$8((xje) obj3, this.b, (AtomicBoolean) obj2, (AtomicInteger) obj, tLObject, jxbVar);
                break;
            case 1:
                gg7 gg7Var = (gg7) obj4;
                efe efeVar = (efe) obj3;
                x82 x82Var = (x82) obj2;
                y82 y82Var = (y82) obj;
                gg7Var.getClass();
                if (tLObject == null) {
                    pm.h3(new a27(y82Var, jxbVar, (byte) 27));
                    break;
                } else {
                    gg7Var.d4((g8d) tLObject, false);
                    long j = this.b;
                    lqb P0 = gg7Var.P0(j);
                    if (P0 != null) {
                        if (P0 instanceof lrb) {
                            P0.flags |= 262144;
                        }
                        if (P0 instanceof mqb) {
                            P0.flags |= TLObject.FLAG_30;
                        }
                        P0.available_reactions = efeVar.available_reactions;
                        gg7Var.getMessagesStorage().U1(P0, false);
                    }
                    pm.h3(new ag6((Object) gg7Var, (Object) x82Var, j, (byte) 7));
                    break;
                }
            case 2:
                pm.h3(new gt6(jxbVar, (wu1) obj4, tLObject, (TLRPC.FileLocation[]) obj3, (String) obj2, (TLRPC.FileLocation[]) obj, this.b));
                break;
            default:
                pm.h3(new xn1(obj4, (Object) tLObject, this.b, obj3, obj2, obj, (byte) 6));
                break;
        }
    }

    public /* synthetic */ ds2(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ ds2(ConferenceCall conferenceCall, xje xjeVar, long j, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger) {
        this.a = (byte) 0;
        this.c = conferenceCall;
        this.d = xjeVar;
        this.b = j;
        this.e = atomicBoolean;
        this.f = atomicInteger;
    }
}
