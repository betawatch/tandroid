// default package

import android.app.Activity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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

    public /* synthetic */ lg(int i, long j, bqd bqdVar, ege egeVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 0;
        this.c = i;
        this.b = j;
        this.d = activity;
        this.e = arrayList;
        this.f = bqdVar;
        this.h = egeVar;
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
                bqd bqdVar = (bqd) obj2;
                ege egeVar = (ege) obj;
                HashMap hashMap = (HashMap) obj4;
                long j2 = tfb.v(i, false).m().amount;
                long j3 = this.b;
                if (j2 < j3) {
                    if (activity != null) {
                        long longValue = ((Long) arrayList.get(0)).longValue();
                        new mhb(activity, bqdVar, j3, 13, cm3.r(i, longValue), new th(egeVar, hashMap, (byte) 0), longValue).show();
                        break;
                    }
                } else {
                    egeVar.a(hashMap);
                    break;
                }
                break;
            case 1:
                final ug5 ug5Var = (ug5) obj5;
                final rg5 rg5Var = (rg5) obj3;
                final ui2 ui2Var = (ui2) obj2;
                String str = (String) obj;
                qe5 qe5Var = (qe5) obj4;
                ug5Var.h = false;
                if (rg5Var == null) {
                    ui2Var.a(null, str);
                    break;
                } else {
                    String str2 = rg5Var.e;
                    if (!ug5Var.A(rg5Var) || ug5Var.i(rg5Var)) {
                        ui2Var.a(null, "Request expired or wallet changed");
                        break;
                    } else {
                        ug5Var.g = rg5Var;
                        if (!"sendTransaction".equals(str2) || rg5Var.f == null || !wp7.w1(ug5Var.a).d4.contains(ug5.k(j, i).concat(".transfer"))) {
                            if (rg5Var.l >= 0 || "disconnect".equals(str2)) {
                                qe5Var.close();
                                ug5Var.e(rg5Var, false, new ege() { // from class: qf5
                                    @Override // ege
                                    public final void a(Object obj6) {
                                        byte b4 = b3;
                                        ui2 ui2Var2 = ui2Var;
                                        rg5 rg5Var2 = rg5Var;
                                        ug5 ug5Var2 = ug5Var;
                                        String str3 = (String) obj6;
                                        switch (b4) {
                                            case 0:
                                                ug5Var2.u(rg5Var2);
                                                ui2Var2.a(null, str3);
                                                break;
                                            default:
                                                ug5Var2.getClass();
                                                rg5Var2.m = false;
                                                ug5Var2.u(rg5Var2);
                                                ui2Var2.a(null, str3);
                                                break;
                                        }
                                    }
                                });
                                break;
                            } else {
                                ui2Var.a(rg5Var, null);
                                break;
                            }
                        } else {
                            rg5Var.m = true;
                            ug5Var.B(rg5Var, qe5Var, new ege() { // from class: qf5
                                @Override // ege
                                public final void a(Object obj6) {
                                    byte b4 = b2;
                                    ui2 ui2Var2 = ui2Var;
                                    rg5 rg5Var2 = rg5Var;
                                    ug5 ug5Var2 = ug5Var;
                                    String str3 = (String) obj6;
                                    switch (b4) {
                                        case 0:
                                            ug5Var2.u(rg5Var2);
                                            ui2Var2.a(null, str3);
                                            break;
                                        default:
                                            ug5Var2.getClass();
                                            rg5Var2.m = false;
                                            ug5Var2.u(rg5Var2);
                                            ui2Var2.a(null, str3);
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
                q28.f(i).k(q28.W1, (String) obj5, (TLRPC.InputFile) obj3, (TLRPC.InputEncryptedFile) obj2, (byte[]) obj, (byte[]) obj4, Long.valueOf(j));
                break;
            case 3:
                wp7 wp7Var = (wp7) obj5;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                lp7 lp7Var = (lp7) obj4;
                if (!((boolean[]) obj3)[0]) {
                    if (chat != null) {
                        wp7Var.getMessagesController().h4(chat, true);
                        runnableArr[0] = wp7Var.s0(j, i, lp7Var);
                        break;
                    } else if (lp7Var != null) {
                        lp7Var.a();
                        break;
                    }
                }
                break;
            default:
                wp7 wp7Var2 = (wp7) obj5;
                TLObject tLObject = (TLObject) obj2;
                dv6 dv6Var = (dv6) obj;
                ArrayList arrayList2 = (ArrayList) ((HashMap) obj4).remove((String) obj3);
                if (arrayList2 != null) {
                    TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                    if (tLObject instanceof TL_account.webPagePreview) {
                        TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                        wp7Var2.q4(webpagepreview.users, false);
                        wp7Var2.j4(webpagepreview.chats, false);
                        TLRPC.MessageMedia messageMedia = webpagepreview.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        }
                    }
                    if (tL_messageMediaWebPage == null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((hh7) arrayList2.get(i2)).k.media.webpage = new TLRPC.TL_webPageEmpty();
                            tL_messages_messages.messages.add(((hh7) arrayList2.get(i2)).k);
                        }
                    } else {
                        TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                        if ((webPage instanceof TLRPC.TL_webPage) || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ((hh7) arrayList2.get(i3)).k.media.webpage = tL_messageMediaWebPage.webpage;
                                if (i3 == 0) {
                                    lz5.S(((hh7) arrayList2.get(i3)).k);
                                }
                                tL_messages_messages.messages.add(((hh7) arrayList2.get(i3)).k);
                            }
                        } else {
                            dv6Var.k(webPage.id, arrayList2);
                        }
                    }
                    if (!tL_messages_messages.messages.isEmpty()) {
                        ms7 messagesStorage = wp7Var2.getMessagesStorage();
                        int i4 = this.c;
                        long j4 = this.b;
                        messagesStorage.m1(-2, 0, i4, j4, 0L, tL_messages_messages, false);
                        wp7Var2.getNotificationCenter().k(52, Long.valueOf(j4), arrayList2);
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

    public /* synthetic */ lg(wp7 wp7Var, HashMap hashMap, String str, TLObject tLObject, dv6 dv6Var, long j, int i) {
        this.a = (byte) 4;
        this.d = wp7Var;
        this.n = hashMap;
        this.e = str;
        this.f = tLObject;
        this.h = dv6Var;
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
