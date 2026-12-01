// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ft6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ft6(ov6 ov6Var, String str, byte b) {
        this.a = b;
        this.b = ov6Var;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final String str = this.c;
        final ov6 ov6Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                gl.d3(new Runnable() { // from class: fu6
                    @Override // java.lang.Runnable
                    public final void run() {
                        char c;
                        ArrayList arrayList;
                        switch (b2) {
                            case 0:
                                ov6 ov6Var2 = ov6Var;
                                String str2 = str;
                                TLObject tLObject2 = tLObject;
                                ArrayList arrayList2 = (ArrayList) ov6Var2.b0.get(str2);
                                if (tLObject2 != null) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                                    if (stickerSet != null) {
                                        ov6Var2.J.k(stickerSet.id, tL_messages_stickerSet);
                                        String str3 = tL_messages_stickerSet.set.short_name;
                                        if (str3 != null) {
                                            ov6Var2.O.put(str3.toLowerCase(), tL_messages_stickerSet);
                                        }
                                    }
                                    int size = arrayList2.size();
                                    int i = 0;
                                    while (i < size) {
                                        TLRPC.Message message = (TLRPC.Message) arrayList2.get(i);
                                        TLRPC.Document G0 = a87.G0(message);
                                        int size2 = tL_messages_stickerSet.documents.size();
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 < size2) {
                                                TLRPC.Document document = tL_messages_stickerSet.documents.get(i2);
                                                arrayList = arrayList2;
                                                if (document.id == G0.id && document.dc_id == G0.dc_id) {
                                                    message.stickerVerified = 1;
                                                } else {
                                                    i2++;
                                                    arrayList2 = arrayList;
                                                }
                                            } else {
                                                arrayList = arrayList2;
                                            }
                                        }
                                        if (message.stickerVerified == 0) {
                                            message.stickerVerified = 2;
                                        }
                                        i++;
                                        arrayList2 = arrayList;
                                    }
                                    c = 0;
                                } else {
                                    c = 0;
                                    int size3 = arrayList2.size();
                                    int i3 = 0;
                                    while (true) {
                                        arrayList2 = arrayList2;
                                        if (i3 < size3) {
                                            ((TLRPC.Message) arrayList2.get(i3)).stickerVerified = 2;
                                            i3++;
                                        }
                                    }
                                }
                                nr7 notificationCenter = ov6Var2.getNotificationCenter();
                                Object[] objArr = new Object[1];
                                objArr[c] = arrayList2;
                                notificationCenter.k(nr7.q1, objArr);
                                vi7 messagesStorage = ov6Var2.getMessagesStorage();
                                messagesStorage.getClass();
                                Utilities.d.c(new c51(messagesStorage, arrayList2, (byte) 16));
                                break;
                            default:
                                ov6 ov6Var3 = ov6Var;
                                String str4 = str;
                                TLObject tLObject3 = tLObject;
                                HashMap hashMap = ov6Var3.L0;
                                ArrayList arrayList3 = (ArrayList) hashMap.get(str4);
                                if (arrayList3 != null) {
                                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                                        if (tLObject3 != null) {
                                            ((lhc) arrayList3.get(i4)).a(Boolean.TRUE, (TLRPC.TL_messages_stickerSet) tLObject3);
                                        } else {
                                            ((lhc) arrayList3.get(i4)).a(Boolean.FALSE, null);
                                        }
                                    }
                                }
                                hashMap.remove(str4);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                gl.d3(new Runnable() { // from class: fu6
                    @Override // java.lang.Runnable
                    public final void run() {
                        char c;
                        ArrayList arrayList;
                        switch (b3) {
                            case 0:
                                ov6 ov6Var2 = ov6Var;
                                String str2 = str;
                                TLObject tLObject2 = tLObject;
                                ArrayList arrayList2 = (ArrayList) ov6Var2.b0.get(str2);
                                if (tLObject2 != null) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                                    if (stickerSet != null) {
                                        ov6Var2.J.k(stickerSet.id, tL_messages_stickerSet);
                                        String str3 = tL_messages_stickerSet.set.short_name;
                                        if (str3 != null) {
                                            ov6Var2.O.put(str3.toLowerCase(), tL_messages_stickerSet);
                                        }
                                    }
                                    int size = arrayList2.size();
                                    int i = 0;
                                    while (i < size) {
                                        TLRPC.Message message = (TLRPC.Message) arrayList2.get(i);
                                        TLRPC.Document G0 = a87.G0(message);
                                        int size2 = tL_messages_stickerSet.documents.size();
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 < size2) {
                                                TLRPC.Document document = tL_messages_stickerSet.documents.get(i2);
                                                arrayList = arrayList2;
                                                if (document.id == G0.id && document.dc_id == G0.dc_id) {
                                                    message.stickerVerified = 1;
                                                } else {
                                                    i2++;
                                                    arrayList2 = arrayList;
                                                }
                                            } else {
                                                arrayList = arrayList2;
                                            }
                                        }
                                        if (message.stickerVerified == 0) {
                                            message.stickerVerified = 2;
                                        }
                                        i++;
                                        arrayList2 = arrayList;
                                    }
                                    c = 0;
                                } else {
                                    c = 0;
                                    int size3 = arrayList2.size();
                                    int i3 = 0;
                                    while (true) {
                                        arrayList2 = arrayList2;
                                        if (i3 < size3) {
                                            ((TLRPC.Message) arrayList2.get(i3)).stickerVerified = 2;
                                            i3++;
                                        }
                                    }
                                }
                                nr7 notificationCenter = ov6Var2.getNotificationCenter();
                                Object[] objArr = new Object[1];
                                objArr[c] = arrayList2;
                                notificationCenter.k(nr7.q1, objArr);
                                vi7 messagesStorage = ov6Var2.getMessagesStorage();
                                messagesStorage.getClass();
                                Utilities.d.c(new c51(messagesStorage, arrayList2, (byte) 16));
                                break;
                            default:
                                ov6 ov6Var3 = ov6Var;
                                String str4 = str;
                                TLObject tLObject3 = tLObject;
                                HashMap hashMap = ov6Var3.L0;
                                ArrayList arrayList3 = (ArrayList) hashMap.get(str4);
                                if (arrayList3 != null) {
                                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                                        if (tLObject3 != null) {
                                            ((lhc) arrayList3.get(i4)).a(Boolean.TRUE, (TLRPC.TL_messages_stickerSet) tLObject3);
                                        } else {
                                            ((lhc) arrayList3.get(i4)).a(Boolean.FALSE, null);
                                        }
                                    }
                                }
                                hashMap.remove(str4);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
