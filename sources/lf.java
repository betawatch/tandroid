// default package

import android.app.Activity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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

    public /* synthetic */ lf(int i, long j, iwb iwbVar, glc glcVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 0;
        this.c = i;
        this.b = j;
        this.d = activity;
        this.e = arrayList;
        this.f = iwbVar;
        this.h = glcVar;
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
                iwb iwbVar = (iwb) obj2;
                glc glcVar = (glc) obj;
                HashMap hashMap = (HashMap) obj4;
                long j2 = s5b.v(i, false).m().amount;
                long j3 = this.b;
                if (j2 < j3) {
                    if (activity != null) {
                        long longValue = ((Long) arrayList.get(0)).longValue();
                        new m7b(activity, iwbVar, j3, 13, gi3.r(i, longValue), new tg(glcVar, hashMap, (byte) 0), longValue).show();
                        break;
                    }
                } else {
                    glcVar.a(hashMap);
                    break;
                }
                break;
            case 1:
                final ma5 ma5Var = (ma5) obj5;
                final ia5 ia5Var = (ia5) obj3;
                final pg2 pg2Var = (pg2) obj2;
                String str = (String) obj;
                h85 h85Var = (h85) obj4;
                ma5Var.h = false;
                if (ia5Var == null) {
                    pg2Var.a(null, str);
                    break;
                } else {
                    String str2 = ia5Var.e;
                    if (!ma5Var.A(ia5Var) || ma5Var.i(ia5Var)) {
                        pg2Var.a(null, "Request expired or wallet changed");
                        break;
                    } else {
                        ma5Var.g = ia5Var;
                        if (!"sendTransaction".equals(str2) || ia5Var.f == null || !xi7.s1(ma5Var.a).a4.contains(ma5.k(j, i).concat(".transfer"))) {
                            if (ia5Var.l >= 0 || "disconnect".equals(str2)) {
                                h85Var.close();
                                ma5Var.e(ia5Var, false, new glc() { // from class: h95
                                    @Override // glc
                                    public final void a(Object obj6) {
                                        byte b4 = b2;
                                        pg2 pg2Var2 = pg2Var;
                                        ia5 ia5Var2 = ia5Var;
                                        ma5 ma5Var2 = ma5Var;
                                        String str3 = (String) obj6;
                                        switch (b4) {
                                            case 0:
                                                ma5Var2.getClass();
                                                ia5Var2.m = false;
                                                ma5Var2.u(ia5Var2);
                                                pg2Var2.a(null, str3);
                                                break;
                                            default:
                                                ma5Var2.u(ia5Var2);
                                                pg2Var2.a(null, str3);
                                                break;
                                        }
                                    }
                                });
                                break;
                            } else {
                                pg2Var.a(ia5Var, null);
                                break;
                            }
                        } else {
                            ia5Var.m = true;
                            ma5Var.B(ia5Var, h85Var, new glc() { // from class: h95
                                @Override // glc
                                public final void a(Object obj6) {
                                    byte b4 = b3;
                                    pg2 pg2Var2 = pg2Var;
                                    ia5 ia5Var2 = ia5Var;
                                    ma5 ma5Var2 = ma5Var;
                                    String str3 = (String) obj6;
                                    switch (b4) {
                                        case 0:
                                            ma5Var2.getClass();
                                            ia5Var2.m = false;
                                            ma5Var2.u(ia5Var2);
                                            pg2Var2.a(null, str3);
                                            break;
                                        default:
                                            ma5Var2.u(ia5Var2);
                                            pg2Var2.a(null, str3);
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
                dv7.f(i).k(dv7.W1, (String) obj5, (TLRPC.InputFile) obj3, (TLRPC.InputEncryptedFile) obj2, (byte[]) obj, (byte[]) obj4, Long.valueOf(j));
                break;
            case 3:
                xi7 xi7Var = (xi7) obj5;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                mi7 mi7Var = (mi7) obj4;
                if (!((boolean[]) obj3)[0]) {
                    if (chat != null) {
                        xi7Var.getMessagesController().b4(chat, true);
                        runnableArr[0] = xi7Var.r0(j, i, mi7Var);
                        break;
                    } else if (mi7Var != null) {
                        mi7Var.a();
                        break;
                    }
                }
                break;
            default:
                xi7 xi7Var2 = (xi7) obj5;
                TLObject tLObject = (TLObject) obj2;
                wn6 wn6Var = (wn6) obj;
                ArrayList arrayList2 = (ArrayList) ((HashMap) obj4).remove((String) obj3);
                if (arrayList2 != null) {
                    TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                    if (tLObject instanceof TL_account.webPagePreview) {
                        TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                        xi7Var2.k4(webpagepreview.users, false);
                        xi7Var2.d4(webpagepreview.chats, false);
                        TLRPC.MessageMedia messageMedia = webpagepreview.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        }
                    }
                    if (tL_messageMediaWebPage == null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((pa7) arrayList2.get(i2)).k.media.webpage = new TLRPC.TL_webPageEmpty();
                            tL_messages_messages.messages.add(((pa7) arrayList2.get(i2)).k);
                        }
                    } else {
                        TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                        if ((webPage instanceof TLRPC.TL_webPage) || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ((pa7) arrayList2.get(i3)).k.media.webpage = tL_messageMediaWebPage.webpage;
                                if (i3 == 0) {
                                    vs5.S(((pa7) arrayList2.get(i3)).k);
                                }
                                tL_messages_messages.messages.add(((pa7) arrayList2.get(i3)).k);
                            }
                        } else {
                            wn6Var.k(webPage.id, arrayList2);
                        }
                    }
                    if (!tL_messages_messages.messages.isEmpty()) {
                        ml7 messagesStorage = xi7Var2.getMessagesStorage();
                        int i4 = this.c;
                        long j4 = this.b;
                        messagesStorage.j1(-2, 0, i4, j4, 0L, tL_messages_messages, false);
                        xi7Var2.getNotificationCenter().k(52, Long.valueOf(j4), arrayList2);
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

    public /* synthetic */ lf(xi7 xi7Var, HashMap hashMap, String str, TLObject tLObject, wn6 wn6Var, long j, int i) {
        this.a = (byte) 4;
        this.d = xi7Var;
        this.n = hashMap;
        this.e = str;
        this.f = tLObject;
        this.h = wn6Var;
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
