// default package

import android.app.Activity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ rf(int i, long j, wqb wqbVar, rfc rfcVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 0;
        this.c = i;
        this.b = j;
        this.d = activity;
        this.e = arrayList;
        this.f = wqbVar;
        this.h = rfcVar;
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
                wqb wqbVar = (wqb) obj2;
                rfc rfcVar = (rfc) obj;
                HashMap hashMap = (HashMap) obj4;
                long j2 = e0b.v(i, false).m().amount;
                long j3 = this.b;
                if (j2 < j3) {
                    if (activity != null) {
                        long longValue = ((Long) arrayList.get(0)).longValue();
                        new x1b(activity, wqbVar, j3, 13, fh3.r(i, longValue), new zg(rfcVar, hashMap, (byte) 0), longValue).show();
                        break;
                    }
                } else {
                    rfcVar.a(hashMap);
                    break;
                }
                break;
            case 1:
                final s65 s65Var = (s65) obj5;
                final o65 o65Var = (o65) obj3;
                final wf2 wf2Var = (wf2) obj2;
                String str = (String) obj;
                v45 v45Var = (v45) obj4;
                s65Var.h = false;
                if (o65Var == null) {
                    wf2Var.a(null, str);
                    break;
                } else {
                    String str2 = o65Var.e;
                    if (!s65Var.A(o65Var) || s65Var.i(o65Var)) {
                        wf2Var.a(null, "Request expired or wallet changed");
                        break;
                    } else {
                        s65Var.g = o65Var;
                        if (!"sendTransaction".equals(str2) || o65Var.f == null || !ye7.t1(s65Var.a).Y3.contains(s65.k(j, i).concat(".transfer"))) {
                            if (o65Var.l >= 0 || "disconnect".equals(str2)) {
                                v45Var.close();
                                s65Var.e(o65Var, false, new rfc() { // from class: n55
                                    @Override // rfc
                                    public final void a(Object obj6) {
                                        byte b4 = b2;
                                        wf2 wf2Var2 = wf2Var;
                                        o65 o65Var2 = o65Var;
                                        s65 s65Var2 = s65Var;
                                        String str3 = (String) obj6;
                                        switch (b4) {
                                            case 0:
                                                s65Var2.getClass();
                                                o65Var2.m = false;
                                                s65Var2.u(o65Var2);
                                                wf2Var2.a(null, str3);
                                                break;
                                            default:
                                                s65Var2.u(o65Var2);
                                                wf2Var2.a(null, str3);
                                                break;
                                        }
                                    }
                                });
                                break;
                            } else {
                                wf2Var.a(o65Var, null);
                                break;
                            }
                        } else {
                            o65Var.m = true;
                            s65Var.B(o65Var, v45Var, new rfc() { // from class: n55
                                @Override // rfc
                                public final void a(Object obj6) {
                                    byte b4 = b3;
                                    wf2 wf2Var2 = wf2Var;
                                    o65 o65Var2 = o65Var;
                                    s65 s65Var2 = s65Var;
                                    String str3 = (String) obj6;
                                    switch (b4) {
                                        case 0:
                                            s65Var2.getClass();
                                            o65Var2.m = false;
                                            s65Var2.u(o65Var2);
                                            wf2Var2.a(null, str3);
                                            break;
                                        default:
                                            s65Var2.u(o65Var2);
                                            wf2Var2.a(null, str3);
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
                op7.f(i).k(op7.U1, (String) obj5, (TLRPC.InputFile) obj3, (TLRPC.InputEncryptedFile) obj2, (byte[]) obj, (byte[]) obj4, Long.valueOf(j));
                break;
            case 3:
                ye7 ye7Var = (ye7) obj5;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                ne7 ne7Var = (ne7) obj4;
                if (!((boolean[]) obj3)[0]) {
                    if (chat != null) {
                        ye7Var.getMessagesController().b4(chat, true);
                        runnableArr[0] = ye7Var.r0(j, i, ne7Var);
                        break;
                    } else if (ne7Var != null) {
                        ne7Var.a();
                        break;
                    }
                }
                break;
            default:
                ye7 ye7Var2 = (ye7) obj5;
                TLObject tLObject = (TLObject) obj2;
                zj6 zj6Var = (zj6) obj;
                ArrayList arrayList2 = (ArrayList) ((HashMap) obj4).remove((String) obj3);
                if (arrayList2 != null) {
                    TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                    if (tLObject instanceof TL_account.webPagePreview) {
                        TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                        ye7Var2.k4(webpagepreview.users, false);
                        ye7Var2.d4(webpagepreview.chats, false);
                        TLRPC.MessageMedia messageMedia = webpagepreview.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        }
                    }
                    if (tL_messageMediaWebPage == null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((s67) arrayList2.get(i2)).k.media.webpage = new TLRPC.TL_webPageEmpty();
                            tL_messages_messages.messages.add(((s67) arrayList2.get(i2)).k);
                        }
                    } else {
                        TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                        if ((webPage instanceof TLRPC.TL_webPage) || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ((s67) arrayList2.get(i3)).k.media.webpage = tL_messageMediaWebPage.webpage;
                                if (i3 == 0) {
                                    dp5.R(((s67) arrayList2.get(i3)).k);
                                }
                                tL_messages_messages.messages.add(((s67) arrayList2.get(i3)).k);
                            }
                        } else {
                            zj6Var.k(webPage.id, arrayList2);
                        }
                    }
                    if (!tL_messages_messages.messages.isEmpty()) {
                        nh7 messagesStorage = ye7Var2.getMessagesStorage();
                        int i4 = this.c;
                        long j4 = this.b;
                        messagesStorage.i1(-2, 0, i4, j4, 0L, tL_messages_messages, false);
                        ye7Var2.getNotificationCenter().k(50, Long.valueOf(j4), arrayList2);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ rf(int i, String str, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, long j) {
        this.a = (byte) 2;
        this.c = i;
        this.d = str;
        this.e = inputFile;
        this.f = inputEncryptedFile;
        this.h = bArr;
        this.n = bArr2;
        this.b = j;
    }

    public /* synthetic */ rf(ye7 ye7Var, HashMap hashMap, String str, TLObject tLObject, zj6 zj6Var, long j, int i) {
        this.a = (byte) 4;
        this.d = ye7Var;
        this.n = hashMap;
        this.e = str;
        this.f = tLObject;
        this.h = zj6Var;
        this.b = j;
        this.c = i;
    }

    public /* synthetic */ rf(Object obj, Object obj2, Object obj3, Serializable serializable, long j, int i, Object obj4, byte b) {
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
