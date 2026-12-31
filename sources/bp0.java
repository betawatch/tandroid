// default package

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bp0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ bp0(zt8 zt8Var, zj0 zj0Var, rjf rjfVar, Activity activity, h7c h7cVar, List list, byte b) {
        this.a = b;
        this.e = zt8Var;
        this.c = zj0Var;
        this.f = rjfVar;
        this.d = activity;
        this.g = h7cVar;
        this.b = list;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.d;
        Object obj3 = this.f;
        Object obj4 = this.c;
        Object obj5 = this.b;
        Object obj6 = this.e;
        switch (b) {
            case 0:
                pm.h3(new ep0(jxbVar, (yjf) obj6, tLObject, (List) obj5, (zj0) obj4, (yjf) obj3, (e) obj2, (h7c) obj, (byte) 1));
                break;
            case 1:
                pm.h3(new ep0(jxbVar, (yjf) obj6, tLObject, (List) obj5, (zj0) obj4, (yjf) obj3, (e) obj2, (h7c) obj, (byte) 0));
                break;
            case 2:
                pm.h3(new ep0(obj6, jxbVar, tLObject, obj5, obj4, obj3, obj2, obj, (byte) 7));
                break;
            case 3:
                gg7 gg7Var = (gg7) obj6;
                Activity activity = (Activity) obj5;
                bf bfVar = (bf) obj4;
                ni7 ni7Var = (ni7) obj3;
                e eVar = (e) obj2;
                z1e z1eVar = (z1e) obj;
                gg7Var.getClass();
                if (jxbVar != null) {
                    pm.h3(new yd7((Object) gg7Var, (Object) ni7Var, (Object) activity, (Object) bfVar, (Object) jxbVar, (Object) eVar, (Object) z1eVar, (byte) 1));
                    break;
                } else {
                    if (activity != null) {
                        pm.h3(new te7(activity, bfVar, (byte) 0));
                    }
                    gg7Var.d4((g8d) tLObject, false);
                    pm.h3(new sg(ni7Var, (byte) 2));
                    break;
                }
            case 4:
                sca scaVar = (sca) obj6;
                scaVar.getClass();
                pm.h3(new ep0((Object) scaVar, jxbVar, (TLObject) obj5, (Object) tLObject, obj4, obj3, obj2, obj, (byte) 9));
                break;
            case 5:
                pm.h3(new ep0(tLObject, (zt8) obj6, (zj0) obj4, (rjf) obj3, (Activity) obj2, (h7c) obj, (List) obj5, jxbVar, (byte) 11));
                break;
            case 6:
                pm.h3(new ep0(tLObject, (zt8) obj6, (zj0) obj4, (rjf) obj3, (Activity) obj2, (h7c) obj, (List) obj5, jxbVar, (byte) 10));
                break;
            case 7:
                final ecf ecfVar = (ecf) obj6;
                final e0d e0dVar = (e0d) obj5;
                final String str = (String) obj4;
                final qci qciVar = (qci) obj3;
                final uu uuVar = (uu) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                ecfVar.getClass();
                if (!(tLObject instanceof qpd)) {
                    final byte b2 = 1;
                    pm.h3(new Runnable() { // from class: hbf
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            uu uuVar2 = uuVar;
                            qci qciVar2 = qciVar;
                            String str2 = str;
                            e0d e0dVar2 = e0dVar;
                            ecf ecfVar2 = ecfVar;
                            ecfVar2.getClass();
                            switch (b3) {
                                case 0:
                                    e0dVar2.translatedLng = str2;
                                    e0dVar2.translatedText = null;
                                    ecfVar2.getMessagesController().S1().k.h(e0dVar2.dialogId, e0dVar2);
                                    ecfVar2.T.remove(qciVar2);
                                    uuVar2.run();
                                    break;
                                default:
                                    e0dVar2.translatedLng = str2;
                                    e0dVar2.translatedText = null;
                                    ecfVar2.getMessagesController().S1().k.h(e0dVar2.dialogId, e0dVar2);
                                    ecfVar2.T.remove(qciVar2);
                                    uuVar2.run();
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((qpd) tLObject).result;
                    if (arrayList.size() > 0) {
                        pm.h3(new yd7((Object) ecfVar, (Object) e0dVar, (Object) str, (Object) tL_textWithEntities, (Object) arrayList.get(0), (Object) qciVar, (Object) uuVar, (byte) 21));
                        break;
                    } else {
                        final byte b3 = 0;
                        pm.h3(new Runnable() { // from class: hbf
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                uu uuVar2 = uuVar;
                                qci qciVar2 = qciVar;
                                String str2 = str;
                                e0d e0dVar2 = e0dVar;
                                ecf ecfVar2 = ecfVar;
                                ecfVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        e0dVar2.translatedLng = str2;
                                        e0dVar2.translatedText = null;
                                        ecfVar2.getMessagesController().S1().k.h(e0dVar2.dialogId, e0dVar2);
                                        ecfVar2.T.remove(qciVar2);
                                        uuVar2.run();
                                        break;
                                    default:
                                        e0dVar2.translatedLng = str2;
                                        e0dVar2.translatedText = null;
                                        ecfVar2.getMessagesController().S1().k.h(e0dVar2.dialogId, e0dVar2);
                                        ecfVar2.T.remove(qciVar2);
                                        uuVar2.run();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
            default:
                pm.h3(new ep0((UserInfoActivity) obj6, jxbVar, (TLMethod) obj5, (elb) obj4, (t8d) obj3, tLObject, (int[]) obj2, (ArrayList) obj));
                break;
        }
    }

    public /* synthetic */ bp0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
