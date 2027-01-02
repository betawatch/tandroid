// default package

import android.app.Activity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class mg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ mg(int i, long j, ave aveVar, xjf xjfVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 0;
        this.c = i;
        this.b = j;
        this.d = activity;
        this.e = arrayList;
        this.f = aveVar;
        this.h = xjfVar;
        this.n = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ifc ifcVar = null;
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
                ave aveVar = (ave) obj2;
                xjf xjfVar = (xjf) obj;
                HashMap hashMap = (HashMap) obj4;
                long j2 = nva.v(i, false).m().amount;
                long j3 = this.b;
                if (j2 < j3) {
                    if (activity != null) {
                        long longValue = ((Long) arrayList.get(0)).longValue();
                        new dxa(activity, aveVar, j3, 13, pth.r(i, longValue), new uh(xjfVar, hashMap, (byte) 0), longValue).show();
                        break;
                    }
                } else {
                    xjfVar.a(hashMap);
                    break;
                }
                break;
            case 1:
                final e85 e85Var = (e85) obj5;
                final b85 b85Var = (b85) obj3;
                final de2 de2Var = (de2) obj2;
                String str = (String) obj;
                z55 z55Var = (z55) obj4;
                e85Var.h = false;
                if (b85Var == null) {
                    de2Var.a(null, str);
                    break;
                } else {
                    String str2 = b85Var.e;
                    if (!e85Var.A(b85Var) || e85Var.i(b85Var)) {
                        de2Var.a(null, "Request expired or wallet changed");
                        break;
                    } else {
                        e85Var.g = b85Var;
                        if (!"sendTransaction".equals(str2) || b85Var.f == null || !rd7.w1(e85Var.a).d4.contains(e85.k(j, i).concat(".transfer"))) {
                            if (b85Var.l >= 0 || "disconnect".equals(str2)) {
                                z55Var.close();
                                e85Var.e(b85Var, false, new xjf() { // from class: a75
                                    @Override // xjf
                                    public final void a(Object obj6) {
                                        byte b4 = b2;
                                        de2 de2Var2 = de2Var;
                                        b85 b85Var2 = b85Var;
                                        e85 e85Var2 = e85Var;
                                        String str3 = (String) obj6;
                                        switch (b4) {
                                            case 0:
                                                e85Var2.getClass();
                                                b85Var2.m = false;
                                                e85Var2.u(b85Var2);
                                                de2Var2.a(null, str3);
                                                break;
                                            default:
                                                e85Var2.u(b85Var2);
                                                de2Var2.a(null, str3);
                                                break;
                                        }
                                    }
                                });
                                break;
                            } else {
                                de2Var.a(b85Var, null);
                                break;
                            }
                        } else {
                            b85Var.m = true;
                            e85Var.B(b85Var, z55Var, new xjf() { // from class: a75
                                @Override // xjf
                                public final void a(Object obj6) {
                                    byte b4 = b3;
                                    de2 de2Var2 = de2Var;
                                    b85 b85Var2 = b85Var;
                                    e85 e85Var2 = e85Var;
                                    String str3 = (String) obj6;
                                    switch (b4) {
                                        case 0:
                                            e85Var2.getClass();
                                            b85Var2.m = false;
                                            e85Var2.u(b85Var2);
                                            de2Var2.a(null, str3);
                                            break;
                                        default:
                                            e85Var2.u(b85Var2);
                                            de2Var2.a(null, str3);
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
                jq7.f(i).k(jq7.W1, (String) obj5, (qzb) obj3, (kzb) obj2, (byte[]) obj, (byte[]) obj4, Long.valueOf(j));
                break;
            case 3:
                rd7 rd7Var = (rd7) obj5;
                jlb jlbVar = (jlb) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                gd7 gd7Var = (gd7) obj4;
                if (!((boolean[]) obj3)[0]) {
                    if (jlbVar != null) {
                        rd7Var.getMessagesController().f4(true, jlbVar);
                        runnableArr[0] = rd7Var.s0(j, i, gd7Var);
                        break;
                    } else if (gd7Var != null) {
                        gd7Var.d();
                        break;
                    }
                }
                break;
            default:
                rd7 rd7Var2 = (rd7) obj5;
                TLObject tLObject = (TLObject) obj2;
                xj6 xj6Var = (xj6) obj;
                ArrayList arrayList2 = (ArrayList) ((HashMap) obj4).remove((String) obj3);
                if (arrayList2 != null) {
                    wnd wndVar = new wnd();
                    if (tLObject instanceof ypd) {
                        ypd ypdVar = (ypd) tLObject;
                        rd7Var2.o4(ypdVar.users, false);
                        rd7Var2.h4(ypdVar.chats, false);
                        fec fecVar = ypdVar.media;
                        if (fecVar instanceof ifc) {
                            ifcVar = (ifc) fecVar;
                        }
                    }
                    if (ifcVar == null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((n57) arrayList2.get(i2)).k.media.webpage = new idd();
                            wndVar.messages.add(((n57) arrayList2.get(i2)).k);
                        }
                    } else {
                        xcd xcdVar = ifcVar.webpage;
                        if ((xcdVar instanceof hdd) || (xcdVar instanceof idd)) {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ((n57) arrayList2.get(i3)).k.media.webpage = ifcVar.webpage;
                                if (i3 == 0) {
                                    uo5.S(((n57) arrayList2.get(i3)).k);
                                }
                                wndVar.messages.add(((n57) arrayList2.get(i3)).k);
                            }
                        } else {
                            xj6Var.k(xcdVar.id, arrayList2);
                        }
                    }
                    if (!wndVar.messages.isEmpty()) {
                        hg7 messagesStorage = rd7Var2.getMessagesStorage();
                        int i4 = this.c;
                        long j4 = this.b;
                        messagesStorage.n1(-2, 0, i4, j4, 0L, wndVar, false);
                        rd7Var2.getNotificationCenter().k(52, Long.valueOf(j4), arrayList2);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ mg(int i, String str, qzb qzbVar, kzb kzbVar, byte[] bArr, byte[] bArr2, long j) {
        this.a = (byte) 2;
        this.c = i;
        this.d = str;
        this.e = qzbVar;
        this.f = kzbVar;
        this.h = bArr;
        this.n = bArr2;
        this.b = j;
    }

    public /* synthetic */ mg(rd7 rd7Var, HashMap hashMap, String str, TLObject tLObject, xj6 xj6Var, long j, int i) {
        this.a = (byte) 4;
        this.d = rd7Var;
        this.n = hashMap;
        this.e = str;
        this.f = tLObject;
        this.h = xj6Var;
        this.b = j;
        this.c = i;
    }

    public /* synthetic */ mg(Object obj, Object obj2, Object obj3, Serializable serializable, long j, int i, Object obj4, byte b) {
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
