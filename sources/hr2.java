// default package

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class hr2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ hr2(ku1 ku1Var, TLRPC.FileLocation[] fileLocationArr, String str, TLRPC.FileLocation[] fileLocationArr2, long j) {
        this.a = (byte) 2;
        this.c = ku1Var;
        this.d = fileLocationArr;
        this.e = str;
        this.f = fileLocationArr2;
        this.b = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((ConferenceCall) obj4).lambda$poll$8((fke) obj3, this.b, (AtomicBoolean) obj2, (AtomicInteger) obj, tLObject, bvbVar);
                break;
            case 1:
                rd7 rd7Var = (rd7) obj4;
                mfe mfeVar = (mfe) obj3;
                g82 g82Var = (g82) obj2;
                h82 h82Var = (h82) obj;
                rd7Var.getClass();
                if (tLObject == null) {
                    pm.h3(new tz6(h82Var, bvbVar, (byte) 27));
                    break;
                } else {
                    rd7Var.d4((k8d) tLObject, false);
                    long j = this.b;
                    nlb P0 = rd7Var.P0(j);
                    if (P0 != null) {
                        if (P0 instanceof rmb) {
                            P0.flags |= 262144;
                        }
                        if (P0 instanceof olb) {
                            P0.flags |= TLObject.FLAG_30;
                        }
                        P0.available_reactions = mfeVar.available_reactions;
                        rd7Var.getMessagesStorage().U1(P0, false);
                    }
                    pm.h3(new vd6((Object) rd7Var, (Object) g82Var, j, (byte) 7));
                    break;
                }
            case 2:
                pm.h3(new br6(bvbVar, (ku1) obj4, tLObject, (TLRPC.FileLocation[]) obj3, (String) obj2, (TLRPC.FileLocation[]) obj, this.b));
                break;
            default:
                pm.h3(new qn1(obj4, (Object) tLObject, this.b, obj3, obj2, obj, (byte) 6));
                break;
        }
    }

    public /* synthetic */ hr2(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ hr2(ConferenceCall conferenceCall, fke fkeVar, long j, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger) {
        this.a = (byte) 0;
        this.c = conferenceCall;
        this.d = fkeVar;
        this.b = j;
        this.e = atomicBoolean;
        this.f = atomicInteger;
    }
}
