// default package

import android.app.Activity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ lg(int i, long j, krd krdVar, qhe qheVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 0;
        this.c = i;
        this.b = j;
        this.d = activity;
        this.e = arrayList;
        this.f = krdVar;
        this.h = qheVar;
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
                krd krdVar = (krd) obj2;
                qhe qheVar = (qhe) obj;
                HashMap hashMap = (HashMap) obj4;
                long j2 = sgb.v(i, false).m().amount;
                long j3 = this.b;
                if (j2 < j3) {
                    if (activity != null) {
                        long longValue = ((Long) arrayList.get(0)).longValue();
                        new lib(activity, krdVar, j3, 13, dm3.r(i, longValue), new th(qheVar, hashMap, (byte) 0), longValue).show();
                        break;
                    }
                } else {
                    qheVar.a(hashMap);
                    break;
                }
                break;
            case 1:
                final wg5 wg5Var = (wg5) obj5;
                final tg5 tg5Var = (tg5) obj3;
                final vi2 vi2Var = (vi2) obj2;
                String str = (String) obj;
                re5 re5Var = (re5) obj4;
                wg5Var.h = false;
                if (tg5Var == null) {
                    vi2Var.a(null, str);
                    break;
                } else {
                    String str2 = tg5Var.e;
                    if (!wg5Var.A(tg5Var) || wg5Var.i(tg5Var)) {
                        vi2Var.a(null, "Request expired or wallet changed");
                        break;
                    } else {
                        wg5Var.g = tg5Var;
                        if (!"sendTransaction".equals(str2) || tg5Var.f == null || !kq7.w1(wg5Var.a).d4.contains(wg5.k(j, i).concat(".transfer"))) {
                            if (tg5Var.l >= 0 || "disconnect".equals(str2)) {
                                re5Var.close();
                                wg5Var.e(tg5Var, false, new qhe() { // from class: sf5
                                    @Override // qhe
                                    public final void a(Object obj6) {
                                        byte b4 = b3;
                                        vi2 vi2Var2 = vi2Var;
                                        tg5 tg5Var2 = tg5Var;
                                        wg5 wg5Var2 = wg5Var;
                                        String str3 = (String) obj6;
                                        switch (b4) {
                                            case 0:
                                                wg5Var2.u(tg5Var2);
                                                vi2Var2.a(null, str3);
                                                break;
                                            default:
                                                wg5Var2.getClass();
                                                tg5Var2.m = false;
                                                wg5Var2.u(tg5Var2);
                                                vi2Var2.a(null, str3);
                                                break;
                                        }
                                    }
                                });
                                break;
                            } else {
                                vi2Var.a(tg5Var, null);
                                break;
                            }
                        } else {
                            tg5Var.m = true;
                            wg5Var.B(tg5Var, re5Var, new qhe() { // from class: sf5
                                @Override // qhe
                                public final void a(Object obj6) {
                                    byte b4 = b2;
                                    vi2 vi2Var2 = vi2Var;
                                    tg5 tg5Var2 = tg5Var;
                                    wg5 wg5Var2 = wg5Var;
                                    String str3 = (String) obj6;
                                    switch (b4) {
                                        case 0:
                                            wg5Var2.u(tg5Var2);
                                            vi2Var2.a(null, str3);
                                            break;
                                        default:
                                            wg5Var2.getClass();
                                            tg5Var2.m = false;
                                            wg5Var2.u(tg5Var2);
                                            vi2Var2.a(null, str3);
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
                e38.f(i).k(e38.W1, (String) obj5, (TLRPC.InputFile) obj3, (TLRPC.InputEncryptedFile) obj2, (byte[]) obj, (byte[]) obj4, Long.valueOf(j));
                break;
            case 3:
                kq7 kq7Var = (kq7) obj5;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                zp7 zp7Var = (zp7) obj4;
                if (!((boolean[]) obj3)[0]) {
                    if (chat != null) {
                        kq7Var.getMessagesController().h4(chat, true);
                        runnableArr[0] = kq7Var.s0(j, i, zp7Var);
                        break;
                    } else if (zp7Var != null) {
                        zp7Var.a();
                        break;
                    }
                }
                break;
            default:
                kq7 kq7Var2 = (kq7) obj5;
                TLObject tLObject = (TLObject) obj2;
                fv6 fv6Var = (fv6) obj;
                ArrayList arrayList2 = (ArrayList) ((HashMap) obj4).remove((String) obj3);
                if (arrayList2 != null) {
                    TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                    if (tLObject instanceof TL_account.webPagePreview) {
                        TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                        kq7Var2.q4(webpagepreview.users, false);
                        kq7Var2.j4(webpagepreview.chats, false);
                        TLRPC.MessageMedia messageMedia = webpagepreview.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        }
                    }
                    if (tL_messageMediaWebPage == null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((vh7) arrayList2.get(i2)).k.media.webpage = new TLRPC.TL_webPageEmpty();
                            tL_messages_messages.messages.add(((vh7) arrayList2.get(i2)).k);
                        }
                    } else {
                        TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                        if ((webPage instanceof TLRPC.TL_webPage) || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ((vh7) arrayList2.get(i3)).k.media.webpage = tL_messageMediaWebPage.webpage;
                                if (i3 == 0) {
                                    nz5.S(((vh7) arrayList2.get(i3)).k);
                                }
                                tL_messages_messages.messages.add(((vh7) arrayList2.get(i3)).k);
                            }
                        } else {
                            fv6Var.k(webPage.id, arrayList2);
                        }
                    }
                    if (!tL_messages_messages.messages.isEmpty()) {
                        at7 messagesStorage = kq7Var2.getMessagesStorage();
                        int i4 = this.c;
                        long j4 = this.b;
                        messagesStorage.m1(-2, 0, i4, j4, 0L, tL_messages_messages, false);
                        kq7Var2.getNotificationCenter().k(52, Long.valueOf(j4), arrayList2);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ lg(int i, String str, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, long j) {
        this.a = (byte) 2;
        this.c = i;
        this.d = str;
        this.e = inputFile;
        this.f = inputEncryptedFile;
        this.h = bArr;
        this.n = bArr2;
        this.b = j;
    }

    public /* synthetic */ lg(kq7 kq7Var, HashMap hashMap, String str, TLObject tLObject, fv6 fv6Var, long j, int i) {
        this.a = (byte) 4;
        this.d = kq7Var;
        this.n = hashMap;
        this.e = str;
        this.f = tLObject;
        this.h = fv6Var;
        this.b = j;
        this.c = i;
    }

    public /* synthetic */ lg(Object obj, Object obj2, Object obj3, Serializable serializable, long j, int i, Object obj4, byte b) {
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
