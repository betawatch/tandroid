// default package

import android.app.Activity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ig implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ ig(int i, long j, wie wieVar, d8f d8fVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 0;
        this.c = i;
        this.b = j;
        this.d = activity;
        this.e = arrayList;
        this.f = wieVar;
        this.h = d8fVar;
        this.n = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = null;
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
                wie wieVar = (wie) obj2;
                d8f d8fVar = (d8f) obj;
                HashMap hashMap = (HashMap) obj4;
                long j2 = o5b.v(i, false).m().amount;
                long j3 = this.b;
                if (j2 < j3) {
                    if (activity != null) {
                        long longValue = ((Long) arrayList.get(0)).longValue();
                        new h7b(activity, wieVar, j3, 13, fj3.r(i, longValue), new qh(d8fVar, hashMap, (byte) 0), longValue).show();
                        break;
                    }
                } else {
                    d8fVar.a(hashMap);
                    break;
                }
                break;
            case 1:
                final sc5 sc5Var = (sc5) obj5;
                final pc5 pc5Var = (pc5) obj3;
                final jg2 jg2Var = (jg2) obj2;
                String str = (String) obj;
                oa5 oa5Var = (oa5) obj4;
                sc5Var.h = false;
                if (pc5Var == null) {
                    jg2Var.a(null, str);
                    break;
                } else {
                    String str2 = pc5Var.e;
                    if (!sc5Var.A(pc5Var) || sc5Var.i(pc5Var)) {
                        jg2Var.a(null, "Request expired or wallet changed");
                        break;
                    } else {
                        sc5Var.g = pc5Var;
                        if (!"sendTransaction".equals(str2) || pc5Var.f == null || !gj7.w1(sc5Var.a).d4.contains(sc5.k(j, i).concat(".transfer"))) {
                            if (pc5Var.l >= 0 || "disconnect".equals(str2)) {
                                oa5Var.close();
                                sc5Var.e(pc5Var, false, new d8f() { // from class: ob5
                                    @Override // d8f
                                    public final void a(Object obj6) {
                                        byte b4 = b2;
                                        jg2 jg2Var2 = jg2Var;
                                        pc5 pc5Var2 = pc5Var;
                                        sc5 sc5Var2 = sc5Var;
                                        String str3 = (String) obj6;
                                        switch (b4) {
                                            case 0:
                                                sc5Var2.getClass();
                                                pc5Var2.m = false;
                                                sc5Var2.u(pc5Var2);
                                                jg2Var2.a(null, str3);
                                                break;
                                            default:
                                                sc5Var2.u(pc5Var2);
                                                jg2Var2.a(null, str3);
                                                break;
                                        }
                                    }
                                });
                                break;
                            } else {
                                jg2Var.a(pc5Var, null);
                                break;
                            }
                        } else {
                            pc5Var.m = true;
                            sc5Var.B(pc5Var, oa5Var, new d8f() { // from class: ob5
                                @Override // d8f
                                public final void a(Object obj6) {
                                    byte b4 = b3;
                                    jg2 jg2Var2 = jg2Var;
                                    pc5 pc5Var2 = pc5Var;
                                    sc5 sc5Var2 = sc5Var;
                                    String str3 = (String) obj6;
                                    switch (b4) {
                                        case 0:
                                            sc5Var2.getClass();
                                            pc5Var2.m = false;
                                            sc5Var2.u(pc5Var2);
                                            jg2Var2.a(null, str3);
                                            break;
                                        default:
                                            sc5Var2.u(pc5Var2);
                                            jg2Var2.a(null, str3);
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
                yv7.f(i).k(yv7.W1, (String) obj5, (p3c) obj3, (k3c) obj2, (byte[]) obj, (byte[]) obj4, Long.valueOf(j));
                break;
            case 3:
                gj7 gj7Var = (gj7) obj5;
                tub tubVar = (tub) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                wi7 wi7Var = (wi7) obj4;
                if (!((boolean[]) obj3)[0]) {
                    if (tubVar != null) {
                        gj7Var.getMessagesController().h4(tubVar, true);
                        runnableArr[0] = gj7Var.s0(j, i, wi7Var);
                        break;
                    } else if (wi7Var != null) {
                        wi7Var.a();
                        break;
                    }
                }
                break;
            default:
                gj7 gj7Var2 = (gj7) obj5;
                TLObject tLObject = (TLObject) obj2;
                xo6 xo6Var = (xo6) obj;
                ArrayList arrayList2 = (ArrayList) ((HashMap) obj4).remove((String) obj3);
                if (arrayList2 != null) {
                    rcd rcdVar = new rcd();
                    if (tLObject instanceof led) {
                        led ledVar = (led) tLObject;
                        gj7Var2.q4(ledVar.users, false);
                        gj7Var2.j4(ledVar.chats, false);
                        TLRPC.MessageMedia messageMedia = ledVar.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        }
                    }
                    if (tL_messageMediaWebPage == null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((xa7) arrayList2.get(i2)).k.media.webpage = new l2d();
                            rcdVar.messages.add(((xa7) arrayList2.get(i2)).k);
                        }
                    } else {
                        j2d j2dVar = tL_messageMediaWebPage.webpage;
                        if ((j2dVar instanceof k2d) || (j2dVar instanceof l2d)) {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ((xa7) arrayList2.get(i3)).k.media.webpage = tL_messageMediaWebPage.webpage;
                                if (i3 == 0) {
                                    xt5.S(((xa7) arrayList2.get(i3)).k);
                                }
                                rcdVar.messages.add(((xa7) arrayList2.get(i3)).k);
                            }
                        } else {
                            xo6Var.k(j2dVar.id, arrayList2);
                        }
                    }
                    if (!rcdVar.messages.isEmpty()) {
                        xl7 messagesStorage = gj7Var2.getMessagesStorage();
                        int i4 = this.c;
                        long j4 = this.b;
                        messagesStorage.m1(-2, 0, i4, j4, 0L, rcdVar, false);
                        gj7Var2.getNotificationCenter().k(52, Long.valueOf(j4), arrayList2);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ig(int i, String str, p3c p3cVar, k3c k3cVar, byte[] bArr, byte[] bArr2, long j) {
        this.a = (byte) 2;
        this.c = i;
        this.d = str;
        this.e = p3cVar;
        this.f = k3cVar;
        this.h = bArr;
        this.n = bArr2;
        this.b = j;
    }

    public /* synthetic */ ig(gj7 gj7Var, HashMap hashMap, String str, TLObject tLObject, xo6 xo6Var, long j, int i) {
        this.a = (byte) 4;
        this.d = gj7Var;
        this.n = hashMap;
        this.e = str;
        this.f = tLObject;
        this.h = xo6Var;
        this.b = j;
        this.c = i;
    }

    public /* synthetic */ ig(Object obj, Object obj2, Object obj3, Serializable serializable, long j, int i, Object obj4, byte b) {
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
