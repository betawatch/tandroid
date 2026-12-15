// default package

import android.app.Activity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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

    public /* synthetic */ lf(int i, long j, cyb cybVar, cnc cncVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 0;
        this.c = i;
        this.b = j;
        this.d = activity;
        this.e = arrayList;
        this.f = cybVar;
        this.h = cncVar;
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
                cyb cybVar = (cyb) obj2;
                cnc cncVar = (cnc) obj;
                HashMap hashMap = (HashMap) obj4;
                long j2 = g7b.v(i, false).m().amount;
                long j3 = this.b;
                if (j2 < j3) {
                    if (activity != null) {
                        long longValue = ((Long) arrayList.get(0)).longValue();
                        new b9b(activity, cybVar, j3, 13, si3.r(i, longValue), new tg(cncVar, hashMap, (byte) 0), longValue).show();
                        break;
                    }
                } else {
                    cncVar.a(hashMap);
                    break;
                }
                break;
            case 1:
                final ib5 ib5Var = (ib5) obj5;
                final eb5 eb5Var = (eb5) obj3;
                final xg2 xg2Var = (xg2) obj2;
                String str = (String) obj;
                b95 b95Var = (b95) obj4;
                ib5Var.h = false;
                if (eb5Var == null) {
                    xg2Var.a(null, str);
                    break;
                } else {
                    String str2 = eb5Var.e;
                    if (!ib5Var.A(eb5Var) || ib5Var.i(eb5Var)) {
                        xg2Var.a(null, "Request expired or wallet changed");
                        break;
                    } else {
                        ib5Var.g = eb5Var;
                        if (!"sendTransaction".equals(str2) || eb5Var.f == null || !oj7.s1(ib5Var.a).a4.contains(ib5.k(j, i).concat(".transfer"))) {
                            if (eb5Var.l >= 0 || "disconnect".equals(str2)) {
                                b95Var.close();
                                ib5Var.e(eb5Var, false, new cnc() { // from class: ca5
                                    @Override // cnc
                                    public final void a(Object obj6) {
                                        byte b4 = b2;
                                        xg2 xg2Var2 = xg2Var;
                                        eb5 eb5Var2 = eb5Var;
                                        ib5 ib5Var2 = ib5Var;
                                        String str3 = (String) obj6;
                                        switch (b4) {
                                            case 0:
                                                ib5Var2.getClass();
                                                eb5Var2.m = false;
                                                ib5Var2.u(eb5Var2);
                                                xg2Var2.a(null, str3);
                                                break;
                                            default:
                                                ib5Var2.u(eb5Var2);
                                                xg2Var2.a(null, str3);
                                                break;
                                        }
                                    }
                                });
                                break;
                            } else {
                                xg2Var.a(eb5Var, null);
                                break;
                            }
                        } else {
                            eb5Var.m = true;
                            ib5Var.B(eb5Var, b95Var, new cnc() { // from class: ca5
                                @Override // cnc
                                public final void a(Object obj6) {
                                    byte b4 = b3;
                                    xg2 xg2Var2 = xg2Var;
                                    eb5 eb5Var2 = eb5Var;
                                    ib5 ib5Var2 = ib5Var;
                                    String str3 = (String) obj6;
                                    switch (b4) {
                                        case 0:
                                            ib5Var2.getClass();
                                            eb5Var2.m = false;
                                            ib5Var2.u(eb5Var2);
                                            xg2Var2.a(null, str3);
                                            break;
                                        default:
                                            ib5Var2.u(eb5Var2);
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
                uv7.f(i).k(uv7.W1, (String) obj5, (TLRPC.InputFile) obj3, (TLRPC.InputEncryptedFile) obj2, (byte[]) obj, (byte[]) obj4, Long.valueOf(j));
                break;
            case 3:
                oj7 oj7Var = (oj7) obj5;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                cj7 cj7Var = (cj7) obj4;
                if (!((boolean[]) obj3)[0]) {
                    if (chat != null) {
                        oj7Var.getMessagesController().b4(chat, true);
                        runnableArr[0] = oj7Var.r0(j, i, cj7Var);
                        break;
                    } else if (cj7Var != null) {
                        cj7Var.a();
                        break;
                    }
                }
                break;
            default:
                oj7 oj7Var2 = (oj7) obj5;
                TLObject tLObject = (TLObject) obj2;
                wo6 wo6Var = (wo6) obj;
                ArrayList arrayList2 = (ArrayList) ((HashMap) obj4).remove((String) obj3);
                if (arrayList2 != null) {
                    TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                    if (tLObject instanceof TL_account.webPagePreview) {
                        TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                        oj7Var2.k4(webpagepreview.users, false);
                        oj7Var2.d4(webpagepreview.chats, false);
                        TLRPC.MessageMedia messageMedia = webpagepreview.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        }
                    }
                    if (tL_messageMediaWebPage == null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((db7) arrayList2.get(i2)).k.media.webpage = new TLRPC.TL_webPageEmpty();
                            tL_messages_messages.messages.add(((db7) arrayList2.get(i2)).k);
                        }
                    } else {
                        TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                        if ((webPage instanceof TLRPC.TL_webPage) || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ((db7) arrayList2.get(i3)).k.media.webpage = tL_messageMediaWebPage.webpage;
                                if (i3 == 0) {
                                    ut5.S(((db7) arrayList2.get(i3)).k);
                                }
                                tL_messages_messages.messages.add(((db7) arrayList2.get(i3)).k);
                            }
                        } else {
                            wo6Var.k(webPage.id, arrayList2);
                        }
                    }
                    if (!tL_messages_messages.messages.isEmpty()) {
                        cm7 messagesStorage = oj7Var2.getMessagesStorage();
                        int i4 = this.c;
                        long j4 = this.b;
                        messagesStorage.l1(-2, 0, i4, j4, 0L, tL_messages_messages, false);
                        oj7Var2.getNotificationCenter().k(52, Long.valueOf(j4), arrayList2);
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

    public /* synthetic */ lf(oj7 oj7Var, HashMap hashMap, String str, TLObject tLObject, wo6 wo6Var, long j, int i) {
        this.a = (byte) 4;
        this.d = oj7Var;
        this.n = hashMap;
        this.e = str;
        this.f = tLObject;
        this.h = wo6Var;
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
