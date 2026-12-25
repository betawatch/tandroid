// default package

import android.app.Activity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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

    public /* synthetic */ mg(int i, long j, z6c z6cVar, cxc cxcVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 0;
        this.c = i;
        this.b = j;
        this.d = activity;
        this.e = arrayList;
        this.f = z6cVar;
        this.h = cxcVar;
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
                z6c z6cVar = (z6c) obj2;
                cxc cxcVar = (cxc) obj;
                HashMap hashMap = (HashMap) obj4;
                long j2 = zfb.v(i, false).m().amount;
                long j3 = this.b;
                if (j2 < j3) {
                    if (activity != null) {
                        long longValue = ((Long) arrayList.get(0)).longValue();
                        new thb(activity, z6cVar, j3, 13, im3.r(i, longValue), new uh(cxcVar, hashMap, (byte) 0), longValue).show();
                        break;
                    }
                } else {
                    cxcVar.a(hashMap);
                    break;
                }
                break;
            case 1:
                final bh5 bh5Var = (bh5) obj5;
                final xg5 xg5Var = (xg5) obj3;
                final cj2 cj2Var = (cj2) obj2;
                String str = (String) obj;
                ue5 ue5Var = (ue5) obj4;
                bh5Var.h = false;
                if (xg5Var == null) {
                    cj2Var.a(null, str);
                    break;
                } else {
                    String str2 = xg5Var.e;
                    if (!bh5Var.A(xg5Var) || bh5Var.i(xg5Var)) {
                        cj2Var.a(null, "Request expired or wallet changed");
                        break;
                    } else {
                        bh5Var.g = xg5Var;
                        if (!"sendTransaction".equals(str2) || xg5Var.f == null || !cq7.w1(bh5Var.a).d4.contains(bh5.k(j, i).concat(".transfer"))) {
                            if (xg5Var.l >= 0 || "disconnect".equals(str2)) {
                                ue5Var.close();
                                bh5Var.e(xg5Var, false, new cxc() { // from class: wf5
                                    @Override // cxc
                                    public final void a(Object obj6) {
                                        byte b4 = b2;
                                        cj2 cj2Var2 = cj2Var;
                                        xg5 xg5Var2 = xg5Var;
                                        bh5 bh5Var2 = bh5Var;
                                        String str3 = (String) obj6;
                                        switch (b4) {
                                            case 0:
                                                bh5Var2.getClass();
                                                xg5Var2.m = false;
                                                bh5Var2.u(xg5Var2);
                                                cj2Var2.a(null, str3);
                                                break;
                                            default:
                                                bh5Var2.u(xg5Var2);
                                                cj2Var2.a(null, str3);
                                                break;
                                        }
                                    }
                                });
                                break;
                            } else {
                                cj2Var.a(xg5Var, null);
                                break;
                            }
                        } else {
                            xg5Var.m = true;
                            bh5Var.B(xg5Var, ue5Var, new cxc() { // from class: wf5
                                @Override // cxc
                                public final void a(Object obj6) {
                                    byte b4 = b3;
                                    cj2 cj2Var2 = cj2Var;
                                    xg5 xg5Var2 = xg5Var;
                                    bh5 bh5Var2 = bh5Var;
                                    String str3 = (String) obj6;
                                    switch (b4) {
                                        case 0:
                                            bh5Var2.getClass();
                                            xg5Var2.m = false;
                                            bh5Var2.u(xg5Var2);
                                            cj2Var2.a(null, str3);
                                            break;
                                        default:
                                            bh5Var2.u(xg5Var2);
                                            cj2Var2.a(null, str3);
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
                v28.f(i).k(v28.W1, (String) obj5, (TLRPC.InputFile) obj3, (TLRPC.InputEncryptedFile) obj2, (byte[]) obj, (byte[]) obj4, Long.valueOf(j));
                break;
            case 3:
                cq7 cq7Var = (cq7) obj5;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                rp7 rp7Var = (rp7) obj4;
                if (!((boolean[]) obj3)[0]) {
                    if (chat != null) {
                        cq7Var.getMessagesController().g4(chat, true);
                        runnableArr[0] = cq7Var.s0(j, i, rp7Var);
                        break;
                    } else if (rp7Var != null) {
                        rp7Var.a();
                        break;
                    }
                }
                break;
            default:
                cq7 cq7Var2 = (cq7) obj5;
                TLObject tLObject = (TLObject) obj2;
                jv6 jv6Var = (jv6) obj;
                ArrayList arrayList2 = (ArrayList) ((HashMap) obj4).remove((String) obj3);
                if (arrayList2 != null) {
                    TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                    if (tLObject instanceof TL_account.webPagePreview) {
                        TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                        cq7Var2.p4(webpagepreview.users, false);
                        cq7Var2.i4(webpagepreview.chats, false);
                        TLRPC.MessageMedia messageMedia = webpagepreview.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        }
                    }
                    if (tL_messageMediaWebPage == null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((qh7) arrayList2.get(i2)).k.media.webpage = new TLRPC.TL_webPageEmpty();
                            tL_messages_messages.messages.add(((qh7) arrayList2.get(i2)).k);
                        }
                    } else {
                        TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                        if ((webPage instanceof TLRPC.TL_webPage) || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ((qh7) arrayList2.get(i3)).k.media.webpage = tL_messageMediaWebPage.webpage;
                                if (i3 == 0) {
                                    sz5.S(((qh7) arrayList2.get(i3)).k);
                                }
                                tL_messages_messages.messages.add(((qh7) arrayList2.get(i3)).k);
                            }
                        } else {
                            jv6Var.k(webPage.id, arrayList2);
                        }
                    }
                    if (!tL_messages_messages.messages.isEmpty()) {
                        qs7 messagesStorage = cq7Var2.getMessagesStorage();
                        int i4 = this.c;
                        long j4 = this.b;
                        messagesStorage.l1(-2, 0, i4, j4, 0L, tL_messages_messages, false);
                        cq7Var2.getNotificationCenter().k(52, Long.valueOf(j4), arrayList2);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ mg(int i, String str, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, long j) {
        this.a = (byte) 2;
        this.c = i;
        this.d = str;
        this.e = inputFile;
        this.f = inputEncryptedFile;
        this.h = bArr;
        this.n = bArr2;
        this.b = j;
    }

    public /* synthetic */ mg(cq7 cq7Var, HashMap hashMap, String str, TLObject tLObject, jv6 jv6Var, long j, int i) {
        this.a = (byte) 4;
        this.d = cq7Var;
        this.n = hashMap;
        this.e = str;
        this.f = tLObject;
        this.h = jv6Var;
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
