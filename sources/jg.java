// default package

import android.app.Activity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class jg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ jg(int i, long j, wue wueVar, yjf yjfVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 0;
        this.c = i;
        this.b = j;
        this.d = activity;
        this.e = arrayList;
        this.f = wueVar;
        this.h = yjfVar;
        this.n = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ogc ogcVar = null;
        long j = this.b;
        int i = this.c;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.n;
        Object obj5 = this.d;
        final byte b2 = 1;
        final byte b3 = 0;
        switch (b) {
            case 0:
                Activity activity = (Activity) obj5;
                ArrayList arrayList = (ArrayList) obj3;
                wue wueVar = (wue) obj2;
                yjf yjfVar = (yjf) obj;
                HashMap hashMap = (HashMap) obj4;
                long j2 = l0b.v(i, false).m().amount;
                long j3 = this.b;
                if (j2 < j3) {
                    if (activity != null) {
                        long longValue = ((Long) arrayList.get(0)).longValue();
                        new c2b(activity, wueVar, j3, 13, nth.r(i, longValue), new sh(yjfVar, hashMap, (byte) 0), longValue).show();
                        break;
                    }
                } else {
                    yjfVar.a(hashMap);
                    break;
                }
                break;
            case 1:
                final aa5 aa5Var = (aa5) obj5;
                final x95 x95Var = (x95) obj3;
                final ye2 ye2Var = (ye2) obj2;
                String str = (String) obj;
                v75 v75Var = (v75) obj4;
                aa5Var.h = false;
                if (x95Var == null) {
                    ye2Var.a(null, str);
                    break;
                } else {
                    String str2 = x95Var.e;
                    if (!aa5Var.A(x95Var) || aa5Var.i(x95Var)) {
                        ye2Var.a(null, "Request expired or wallet changed");
                        break;
                    } else {
                        aa5Var.g = x95Var;
                        if (!"sendTransaction".equals(str2) || x95Var.f == null || !gg7.w1(aa5Var.a).d4.contains(aa5.k(j, i).concat(".transfer"))) {
                            if (x95Var.l >= 0 || "disconnect".equals(str2)) {
                                v75Var.close();
                                aa5Var.e(x95Var, false, new yjf() { // from class: w85
                                    @Override // yjf
                                    public final void a(Object obj6) {
                                        byte b4 = b2;
                                        ye2 ye2Var2 = ye2Var;
                                        x95 x95Var2 = x95Var;
                                        aa5 aa5Var2 = aa5Var;
                                        String str3 = (String) obj6;
                                        switch (b4) {
                                            case 0:
                                                aa5Var2.getClass();
                                                x95Var2.m = false;
                                                aa5Var2.u(x95Var2);
                                                ye2Var2.a(null, str3);
                                                break;
                                            default:
                                                aa5Var2.u(x95Var2);
                                                ye2Var2.a(null, str3);
                                                break;
                                        }
                                    }
                                });
                                break;
                            } else {
                                ye2Var.a(x95Var, null);
                                break;
                            }
                        } else {
                            x95Var.m = true;
                            aa5Var.B(x95Var, v75Var, new yjf() { // from class: w85
                                @Override // yjf
                                public final void a(Object obj6) {
                                    byte b4 = b3;
                                    ye2 ye2Var2 = ye2Var;
                                    x95 x95Var2 = x95Var;
                                    aa5 aa5Var2 = aa5Var;
                                    String str3 = (String) obj6;
                                    switch (b4) {
                                        case 0:
                                            aa5Var2.getClass();
                                            x95Var2.m = false;
                                            aa5Var2.u(x95Var2);
                                            ye2Var2.a(null, str3);
                                            break;
                                        default:
                                            aa5Var2.u(x95Var2);
                                            ye2Var2.a(null, str3);
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                    }
                }
                break;
            case 2:
                ws7.f(i).k(ws7.W1, (String) obj5, (k1c) obj3, (f1c) obj2, (byte[]) obj, (byte[]) obj4, Long.valueOf(j));
                break;
            case 3:
                gg7 gg7Var = (gg7) obj5;
                iqb iqbVar = (iqb) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                vf7 vf7Var = (vf7) obj4;
                if (!((boolean[]) obj3)[0]) {
                    if (iqbVar != null) {
                        gg7Var.getMessagesController().f4(true, iqbVar);
                        runnableArr[0] = gg7Var.s0(j, i, vf7Var);
                        break;
                    } else if (vf7Var != null) {
                        vf7Var.a();
                        break;
                    }
                }
                break;
            default:
                gg7 gg7Var2 = (gg7) obj5;
                TLObject tLObject = (TLObject) obj2;
                bm6 bm6Var = (bm6) obj;
                ArrayList arrayList2 = (ArrayList) ((HashMap) obj4).remove((String) obj3);
                if (arrayList2 != null) {
                    rnd rndVar = new rnd();
                    if (tLObject instanceof tpd) {
                        tpd tpdVar = (tpd) tLObject;
                        gg7Var2.o4(tpdVar.users, false);
                        gg7Var2.h4(tpdVar.chats, false);
                        mfc mfcVar = tpdVar.media;
                        if (mfcVar instanceof ogc) {
                            ogcVar = (ogc) mfcVar;
                        }
                    }
                    if (ogcVar == null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((z77) arrayList2.get(i2)).k.media.webpage = new fdd();
                            rndVar.messages.add(((z77) arrayList2.get(i2)).k);
                        }
                    } else {
                        tcd tcdVar = ogcVar.webpage;
                        if ((tcdVar instanceof edd) || (tcdVar instanceof fdd)) {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ((z77) arrayList2.get(i3)).k.media.webpage = ogcVar.webpage;
                                if (i3 == 0) {
                                    sq5.S(((z77) arrayList2.get(i3)).k);
                                }
                                rndVar.messages.add(((z77) arrayList2.get(i3)).k);
                            }
                        } else {
                            bm6Var.k(tcdVar.id, arrayList2);
                        }
                    }
                    if (!rndVar.messages.isEmpty()) {
                        wi7 messagesStorage = gg7Var2.getMessagesStorage();
                        int i4 = this.c;
                        long j4 = this.b;
                        messagesStorage.n1(-2, 0, i4, j4, 0L, rndVar, false);
                        gg7Var2.getNotificationCenter().k(52, Long.valueOf(j4), arrayList2);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ jg(int i, String str, k1c k1cVar, f1c f1cVar, byte[] bArr, byte[] bArr2, long j) {
        this.a = (byte) 2;
        this.c = i;
        this.d = str;
        this.e = k1cVar;
        this.f = f1cVar;
        this.h = bArr;
        this.n = bArr2;
        this.b = j;
    }

    public /* synthetic */ jg(gg7 gg7Var, HashMap hashMap, String str, TLObject tLObject, bm6 bm6Var, long j, int i) {
        this.a = (byte) 4;
        this.d = gg7Var;
        this.n = hashMap;
        this.e = str;
        this.f = tLObject;
        this.h = bm6Var;
        this.b = j;
        this.c = i;
    }

    public /* synthetic */ jg(Object obj, Object obj2, Object obj3, Serializable serializable, long j, int i, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.h = serializable;
        this.b = j;
        this.c = i;
        this.n = obj4;
    }
}
