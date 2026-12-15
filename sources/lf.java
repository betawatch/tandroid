// default package

import android.app.Activity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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

    public /* synthetic */ lf(int i, long j, ayb aybVar, zmc zmcVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 0;
        this.c = i;
        this.b = j;
        this.d = activity;
        this.e = arrayList;
        this.f = aybVar;
        this.h = zmcVar;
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
                ayb aybVar = (ayb) obj2;
                zmc zmcVar = (zmc) obj;
                HashMap hashMap = (HashMap) obj4;
                long j2 = e7b.v(i, false).m().amount;
                long j3 = this.b;
                if (j2 < j3) {
                    if (activity != null) {
                        long longValue = ((Long) arrayList.get(0)).longValue();
                        new z8b(activity, aybVar, j3, 13, si3.r(i, longValue), new tg(zmcVar, hashMap, (byte) 0), longValue).show();
                        break;
                    }
                } else {
                    zmcVar.a(hashMap);
                    break;
                }
                break;
            case 1:
                final fb5 fb5Var = (fb5) obj5;
                final bb5 bb5Var = (bb5) obj3;
                final xg2 xg2Var = (xg2) obj2;
                String str = (String) obj;
                z85 z85Var = (z85) obj4;
                fb5Var.h = false;
                if (bb5Var == null) {
                    xg2Var.a(null, str);
                    break;
                } else {
                    String str2 = bb5Var.e;
                    if (!fb5Var.A(bb5Var) || fb5Var.i(bb5Var)) {
                        xg2Var.a(null, "Request expired or wallet changed");
                        break;
                    } else {
                        fb5Var.g = bb5Var;
                        if (!"sendTransaction".equals(str2) || bb5Var.f == null || !mj7.s1(fb5Var.a).a4.contains(fb5.k(j, i).concat(".transfer"))) {
                            if (bb5Var.l >= 0 || "disconnect".equals(str2)) {
                                z85Var.close();
                                fb5Var.e(bb5Var, false, new zmc() { // from class: aa5
                                    @Override // zmc
                                    public final void a(Object obj6) {
                                        byte b4 = b2;
                                        xg2 xg2Var2 = xg2Var;
                                        bb5 bb5Var2 = bb5Var;
                                        fb5 fb5Var2 = fb5Var;
                                        String str3 = (String) obj6;
                                        switch (b4) {
                                            case 0:
                                                fb5Var2.getClass();
                                                bb5Var2.m = false;
                                                fb5Var2.u(bb5Var2);
                                                xg2Var2.a(null, str3);
                                                break;
                                            default:
                                                fb5Var2.u(bb5Var2);
                                                xg2Var2.a(null, str3);
                                                break;
                                        }
                                    }
                                });
                                break;
                            } else {
                                xg2Var.a(bb5Var, null);
                                break;
                            }
                        } else {
                            bb5Var.m = true;
                            fb5Var.B(bb5Var, z85Var, new zmc() { // from class: aa5
                                @Override // zmc
                                public final void a(Object obj6) {
                                    byte b4 = b3;
                                    xg2 xg2Var2 = xg2Var;
                                    bb5 bb5Var2 = bb5Var;
                                    fb5 fb5Var2 = fb5Var;
                                    String str3 = (String) obj6;
                                    switch (b4) {
                                        case 0:
                                            fb5Var2.getClass();
                                            bb5Var2.m = false;
                                            fb5Var2.u(bb5Var2);
                                            xg2Var2.a(null, str3);
                                            break;
                                        default:
                                            fb5Var2.u(bb5Var2);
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
                sv7.f(i).k(sv7.W1, (String) obj5, (TLRPC.InputFile) obj3, (TLRPC.InputEncryptedFile) obj2, (byte[]) obj, (byte[]) obj4, Long.valueOf(j));
                break;
            case 3:
                mj7 mj7Var = (mj7) obj5;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                aj7 aj7Var = (aj7) obj4;
                if (!((boolean[]) obj3)[0]) {
                    if (chat != null) {
                        mj7Var.getMessagesController().b4(chat, true);
                        runnableArr[0] = mj7Var.r0(j, i, aj7Var);
                        break;
                    } else if (aj7Var != null) {
                        aj7Var.a();
                        break;
                    }
                }
                break;
            default:
                mj7 mj7Var2 = (mj7) obj5;
                TLObject tLObject = (TLObject) obj2;
                uo6 uo6Var = (uo6) obj;
                ArrayList arrayList2 = (ArrayList) ((HashMap) obj4).remove((String) obj3);
                if (arrayList2 != null) {
                    TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                    if (tLObject instanceof TL_account.webPagePreview) {
                        TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                        mj7Var2.k4(webpagepreview.users, false);
                        mj7Var2.d4(webpagepreview.chats, false);
                        TLRPC.MessageMedia messageMedia = webpagepreview.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        }
                    }
                    if (tL_messageMediaWebPage == null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((bb7) arrayList2.get(i2)).k.media.webpage = new TLRPC.TL_webPageEmpty();
                            tL_messages_messages.messages.add(((bb7) arrayList2.get(i2)).k);
                        }
                    } else {
                        TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                        if ((webPage instanceof TLRPC.TL_webPage) || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                ((bb7) arrayList2.get(i3)).k.media.webpage = tL_messageMediaWebPage.webpage;
                                if (i3 == 0) {
                                    st5.S(((bb7) arrayList2.get(i3)).k);
                                }
                                tL_messages_messages.messages.add(((bb7) arrayList2.get(i3)).k);
                            }
                        } else {
                            uo6Var.k(webPage.id, arrayList2);
                        }
                    }
                    if (!tL_messages_messages.messages.isEmpty()) {
                        am7 messagesStorage = mj7Var2.getMessagesStorage();
                        int i4 = this.c;
                        long j4 = this.b;
                        messagesStorage.l1(-2, 0, i4, j4, 0L, tL_messages_messages, false);
                        mj7Var2.getNotificationCenter().k(52, Long.valueOf(j4), arrayList2);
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

    public /* synthetic */ lf(mj7 mj7Var, HashMap hashMap, String str, TLObject tLObject, uo6 uo6Var, long j, int i) {
        this.a = (byte) 4;
        this.d = mj7Var;
        this.n = hashMap;
        this.e = str;
        this.f = tLObject;
        this.h = uo6Var;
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
