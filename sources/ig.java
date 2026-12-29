// default package

import android.app.Activity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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

    public /* synthetic */ ig(int i, long j, ule uleVar, ubf ubfVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 0;
        this.c = i;
        this.b = j;
        this.d = activity;
        this.e = arrayList;
        this.f = uleVar;
        this.h = ubfVar;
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
                ule uleVar = (ule) obj2;
                ubf ubfVar = (ubf) obj;
                HashMap hashMap = (HashMap) obj4;
                long j2 = h7b.v(i, false).m().amount;
                long j3 = this.b;
                if (j2 < j3) {
                    if (activity != null) {
                        long longValue = ((Long) arrayList.get(0)).longValue();
                        new a9b(activity, uleVar, j3, 13, gj3.r(i, longValue), new qh(ubfVar, hashMap, (byte) 0), longValue).show();
                        break;
                    }
                } else {
                    ubfVar.a(hashMap);
                    break;
                }
                break;
            case 1:
                final uc5 uc5Var = (uc5) obj5;
                final rc5 rc5Var = (rc5) obj3;
                final kg2 kg2Var = (kg2) obj2;
                String str = (String) obj;
                pa5 pa5Var = (pa5) obj4;
                uc5Var.h = false;
                if (rc5Var == null) {
                    kg2Var.a(null, str);
                    break;
                } else {
                    String str2 = rc5Var.e;
                    if (!uc5Var.A(rc5Var) || uc5Var.i(rc5Var)) {
                        kg2Var.a(null, "Request expired or wallet changed");
                        break;
                    } else {
                        uc5Var.g = rc5Var;
                        if (!"sendTransaction".equals(str2) || rc5Var.f == null || !mk7.w1(uc5Var.a).d4.contains(uc5.k(j, i).concat(".transfer"))) {
                            if (rc5Var.l >= 0 || "disconnect".equals(str2)) {
                                pa5Var.close();
                                uc5Var.e(rc5Var, false, new ubf() { // from class: qb5
                                    @Override // ubf
                                    public final void a(Object obj6) {
                                        byte b4 = b2;
                                        kg2 kg2Var2 = kg2Var;
                                        rc5 rc5Var2 = rc5Var;
                                        uc5 uc5Var2 = uc5Var;
                                        String str3 = (String) obj6;
                                        switch (b4) {
                                            case 0:
                                                uc5Var2.getClass();
                                                rc5Var2.m = false;
                                                uc5Var2.u(rc5Var2);
                                                kg2Var2.a(null, str3);
                                                break;
                                            default:
                                                uc5Var2.u(rc5Var2);
                                                kg2Var2.a(null, str3);
                                                break;
                                        }
                                    }
                                });
                                break;
                            } else {
                                kg2Var.a(rc5Var, null);
                                break;
                            }
                        } else {
                            rc5Var.m = true;
                            uc5Var.B(rc5Var, pa5Var, new ubf() { // from class: qb5
                                @Override // ubf
                                public final void a(Object obj6) {
                                    byte b4 = b3;
                                    kg2 kg2Var2 = kg2Var;
                                    rc5 rc5Var2 = rc5Var;
                                    uc5 uc5Var2 = uc5Var;
                                    String str3 = (String) obj6;
                                    switch (b4) {
                                        case 0:
                                            uc5Var2.getClass();
                                            rc5Var2.m = false;
                                            uc5Var2.u(rc5Var2);
                                            kg2Var2.a(null, str3);
                                            break;
                                        default:
                                            uc5Var2.u(rc5Var2);
                                            kg2Var2.a(null, str3);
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
                ex7.f(i).k(ex7.W1, (String) obj5, (g6c) obj3, (b6c) obj2, (byte[]) obj, (byte[]) obj4, Long.valueOf(j));
                break;
            case 3:
                mk7 mk7Var = (mk7) obj5;
                bxb bxbVar = (bxb) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                bk7 bk7Var = (bk7) obj4;
                if (!((boolean[]) obj3)[0]) {
                    if (bxbVar != null) {
                        mk7Var.getMessagesController().f4(bxbVar, true);
                        runnableArr[0] = mk7Var.s0(j, i, bk7Var);
                        break;
                    } else if (bk7Var != null) {
                        bk7Var.a();
                        break;
                    }
                }
                break;
            default:
                mk7 mk7Var2 = (mk7) obj5;
                TLObject tLObject = (TLObject) obj2;
                sp6 sp6Var = (sp6) obj;
                ArrayList arrayList2 = (ArrayList) ((HashMap) obj4).remove((String) obj3);
                if (arrayList2 != null) {
                    kfd kfdVar = new kfd();
                    if (tLObject instanceof fhd) {
                        fhd fhdVar = (fhd) tLObject;
                        mk7Var2.o4(fhdVar.users, false);
                        mk7Var2.h4(fhdVar.chats, false);
                        TLRPC.MessageMedia messageMedia = fhdVar.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        }
                    }
                    if (tL_messageMediaWebPage == null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((dc7) arrayList2.get(i2)).k.media.webpage = new f5d();
                            kfdVar.messages.add(((dc7) arrayList2.get(i2)).k);
                        }
                    } else {
                        d5d d5dVar = tL_messageMediaWebPage.webpage;
                        if ((d5dVar instanceof e5d) || (d5dVar instanceof f5d)) {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ((dc7) arrayList2.get(i3)).k.media.webpage = tL_messageMediaWebPage.webpage;
                                if (i3 == 0) {
                                    zt5.S(((dc7) arrayList2.get(i3)).k);
                                }
                                kfdVar.messages.add(((dc7) arrayList2.get(i3)).k);
                            }
                        } else {
                            sp6Var.k(d5dVar.id, arrayList2);
                        }
                    }
                    if (!kfdVar.messages.isEmpty()) {
                        cn7 messagesStorage = mk7Var2.getMessagesStorage();
                        int i4 = this.c;
                        long j4 = this.b;
                        messagesStorage.n1(-2, 0, i4, j4, 0L, kfdVar, false);
                        mk7Var2.getNotificationCenter().k(52, Long.valueOf(j4), arrayList2);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ig(int i, String str, g6c g6cVar, b6c b6cVar, byte[] bArr, byte[] bArr2, long j) {
        this.a = (byte) 2;
        this.c = i;
        this.d = str;
        this.e = g6cVar;
        this.f = b6cVar;
        this.h = bArr;
        this.n = bArr2;
        this.b = j;
    }

    public /* synthetic */ ig(mk7 mk7Var, HashMap hashMap, String str, TLObject tLObject, sp6 sp6Var, long j, int i) {
        this.a = (byte) 4;
        this.d = mk7Var;
        this.n = hashMap;
        this.e = str;
        this.f = tLObject;
        this.h = sp6Var;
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
