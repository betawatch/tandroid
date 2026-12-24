// default package

import android.app.Activity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ lf(int i, long j, k0c k0cVar, cqc cqcVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 0;
        this.c = i;
        this.b = j;
        this.d = activity;
        this.e = arrayList;
        this.f = k0cVar;
        this.h = cqcVar;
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
                k0c k0cVar = (k0c) obj2;
                cqc cqcVar = (cqc) obj;
                HashMap hashMap = (HashMap) obj4;
                long j2 = a9b.v(i, false).m().amount;
                long j3 = this.b;
                if (j2 < j3) {
                    if (activity != null) {
                        long longValue = ((Long) arrayList.get(0)).longValue();
                        new uab(activity, k0cVar, j3, 13, qi3.r(i, longValue), new tg(cqcVar, hashMap, (byte) 0), longValue).show();
                        break;
                    }
                } else {
                    cqcVar.a(hashMap);
                    break;
                }
                break;
            case 1:
                final pb5 pb5Var = (pb5) obj5;
                final lb5 lb5Var = (lb5) obj3;
                final xg2 xg2Var = (xg2) obj2;
                String str = (String) obj;
                j95 j95Var = (j95) obj4;
                pb5Var.h = false;
                if (lb5Var == null) {
                    xg2Var.a(null, str);
                    break;
                } else {
                    String str2 = lb5Var.e;
                    if (!pb5Var.A(lb5Var) || pb5Var.i(lb5Var)) {
                        xg2Var.a(null, "Request expired or wallet changed");
                        break;
                    } else {
                        pb5Var.g = lb5Var;
                        if (!"sendTransaction".equals(str2) || lb5Var.f == null || !pk7.u1(pb5Var.a).a4.contains(pb5.k(j, i).concat(".transfer"))) {
                            if (lb5Var.l >= 0 || "disconnect".equals(str2)) {
                                j95Var.close();
                                pb5Var.e(lb5Var, false, new cqc() { // from class: ja5
                                    @Override // cqc
                                    public final void a(Object obj6) {
                                        byte b4 = b2;
                                        xg2 xg2Var2 = xg2Var;
                                        lb5 lb5Var2 = lb5Var;
                                        pb5 pb5Var2 = pb5Var;
                                        String str3 = (String) obj6;
                                        switch (b4) {
                                            case 0:
                                                pb5Var2.getClass();
                                                lb5Var2.m = false;
                                                pb5Var2.u(lb5Var2);
                                                xg2Var2.a(null, str3);
                                                break;
                                            default:
                                                pb5Var2.u(lb5Var2);
                                                xg2Var2.a(null, str3);
                                                break;
                                        }
                                    }
                                });
                                break;
                            } else {
                                xg2Var.a(lb5Var, null);
                                break;
                            }
                        } else {
                            lb5Var.m = true;
                            pb5Var.B(lb5Var, j95Var, new cqc() { // from class: ja5
                                @Override // cqc
                                public final void a(Object obj6) {
                                    byte b4 = b3;
                                    xg2 xg2Var2 = xg2Var;
                                    lb5 lb5Var2 = lb5Var;
                                    pb5 pb5Var2 = pb5Var;
                                    String str3 = (String) obj6;
                                    switch (b4) {
                                        case 0:
                                            pb5Var2.getClass();
                                            lb5Var2.m = false;
                                            pb5Var2.u(lb5Var2);
                                            xg2Var2.a(null, str3);
                                            break;
                                        default:
                                            pb5Var2.u(lb5Var2);
                                            xg2Var2.a(null, str3);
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
                xw7.f(i).k(xw7.W1, (String) obj5, (TLRPC.InputFile) obj3, (TLRPC.InputEncryptedFile) obj2, (byte[]) obj, (byte[]) obj4, Long.valueOf(j));
                break;
            case 3:
                pk7 pk7Var = (pk7) obj5;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                ek7 ek7Var = (ek7) obj4;
                if (!((boolean[]) obj3)[0]) {
                    if (chat != null) {
                        pk7Var.getMessagesController().d4(chat, true);
                        runnableArr[0] = pk7Var.r0(j, i, ek7Var);
                        break;
                    } else if (ek7Var != null) {
                        ek7Var.a();
                        break;
                    }
                }
                break;
            default:
                pk7 pk7Var2 = (pk7) obj5;
                TLObject tLObject = (TLObject) obj2;
                kp6 kp6Var = (kp6) obj;
                ArrayList arrayList2 = (ArrayList) ((HashMap) obj4).remove((String) obj3);
                if (arrayList2 != null) {
                    TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                    if (tLObject instanceof TL_account.webPagePreview) {
                        TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                        pk7Var2.m4(webpagepreview.users, false);
                        pk7Var2.f4(webpagepreview.chats, false);
                        TLRPC.MessageMedia messageMedia = webpagepreview.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        }
                    }
                    if (tL_messageMediaWebPage == null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((fc7) arrayList2.get(i2)).k.media.webpage = new TLRPC.TL_webPageEmpty();
                            tL_messages_messages.messages.add(((fc7) arrayList2.get(i2)).k);
                        }
                    } else {
                        TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                        if ((webPage instanceof TLRPC.TL_webPage) || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ((fc7) arrayList2.get(i3)).k.media.webpage = tL_messageMediaWebPage.webpage;
                                if (i3 == 0) {
                                    fu5.S(((fc7) arrayList2.get(i3)).k);
                                }
                                tL_messages_messages.messages.add(((fc7) arrayList2.get(i3)).k);
                            }
                        } else {
                            kp6Var.k(webPage.id, arrayList2);
                        }
                    }
                    if (!tL_messages_messages.messages.isEmpty()) {
                        en7 messagesStorage = pk7Var2.getMessagesStorage();
                        int i4 = this.c;
                        long j4 = this.b;
                        messagesStorage.l1(-2, 0, i4, j4, 0L, tL_messages_messages, false);
                        pk7Var2.getNotificationCenter().k(52, Long.valueOf(j4), arrayList2);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ lf(int i, String str, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, long j) {
        this.a = (byte) 2;
        this.c = i;
        this.d = str;
        this.e = inputFile;
        this.f = inputEncryptedFile;
        this.h = bArr;
        this.n = bArr2;
        this.b = j;
    }

    public /* synthetic */ lf(pk7 pk7Var, HashMap hashMap, String str, TLObject tLObject, kp6 kp6Var, long j, int i) {
        this.a = (byte) 4;
        this.d = pk7Var;
        this.n = hashMap;
        this.e = str;
        this.f = tLObject;
        this.h = kp6Var;
        this.b = j;
        this.c = i;
    }

    public /* synthetic */ lf(Object obj, Object obj2, Object obj3, Serializable serializable, long j, int i, Object obj4, byte b) {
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
