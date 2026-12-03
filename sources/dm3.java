// default package

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ dm3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, a82 a82Var) {
        this.a = (byte) 7;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = a82Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x01d6, code lost:
    
        if (r2.isEmpty() != false) goto L83;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        String str;
        TLRPC.Document document;
        byte b = this.a;
        final byte b2 = 0;
        char c = 1;
        final boolean z = this.d;
        Object obj = this.e;
        Object obj2 = this.c;
        Object obj3 = this.f;
        final int i = this.b;
        switch (b) {
            case 0:
                jm3 jm3Var = (jm3) obj3;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList3 = jm3Var.W;
                int i2 = jm3Var.Q;
                if (i == jm3Var.g0 && TextUtils.equals(tL_messages_searchGlobal.q, jm3Var.h0)) {
                    jm3Var.c0 = false;
                    if (!z) {
                        arrayList3.clear();
                    }
                    if (tLObject instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                        oj7.a0(i2).n1(messages_messages.users, messages_messages.chats, true, true);
                        yg7.s1(i2).i4(messages_messages.users, false);
                        yg7.s1(i2).b4(messages_messages.chats, false);
                        ArrayList<TLRPC.Message> arrayList4 = messages_messages.messages;
                        int size = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size) {
                            TLRPC.Message message = arrayList4.get(i3);
                            i3++;
                            s87 s87Var = new s87(i2, message, false, true);
                            s87Var.K5(jm3Var.h0, true);
                            arrayList3.add(s87Var);
                        }
                        jm3Var.e0 = messages_messages instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList3.size();
                        jm3Var.f0 = messages_messages.next_rate;
                    }
                    jm3Var.O(true);
                    break;
                }
                break;
            case 1:
                lm3 lm3Var = (lm3) obj3;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = (TLRPC.TL_messages_searchGlobal) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList5 = lm3Var.S;
                int i4 = lm3Var.Q;
                if (i == lm3Var.d0 && TextUtils.equals(tL_messages_searchGlobal2.q, lm3Var.e0)) {
                    lm3Var.Z = false;
                    if (!z) {
                        arrayList5.clear();
                    }
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        oj7.a0(i4).n1(messages_messages2.users, messages_messages2.chats, true, true);
                        yg7.s1(i4).i4(messages_messages2.users, false);
                        yg7.s1(i4).b4(messages_messages2.chats, false);
                        ArrayList<TLRPC.Message> arrayList6 = messages_messages2.messages;
                        int size2 = arrayList6.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            TLRPC.Message message2 = arrayList6.get(i5);
                            i5++;
                            s87 s87Var2 = new s87(i4, message2, false, true);
                            s87Var2.K5(lm3Var.e0, true);
                            arrayList5.add(s87Var2);
                        }
                        lm3Var.b0 = messages_messages2 instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList5.size();
                        lm3Var.c0 = messages_messages2.next_rate;
                    }
                    lm3Var.O(true);
                    break;
                }
                break;
            case 2:
                final m27 m27Var = (m27) obj3;
                final l27 l27Var = (l27) obj;
                m27Var.j0((n27) obj2, new l27() { // from class: e27
                    @Override // l27
                    public final void a(t07 t07Var) {
                        l27 l27Var2 = l27Var;
                        m27 m27Var2 = m27.this;
                        u17 u17Var = m27Var2.j;
                        n17 n17Var = m27Var2.g;
                        int i6 = i;
                        if (!n17Var.a0(t07Var, i6)) {
                            if (i6 == 1) {
                                u17Var.t();
                                if (u17Var.t.s()) {
                                    return;
                                }
                                amd.f("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                                return;
                            }
                            return;
                        }
                        jqf jqfVar = u17Var.e;
                        u17Var.q(t07Var);
                        jqfVar.getClass();
                        try {
                            l27Var2.a(t07Var);
                        } catch (RemoteException e) {
                            amd.g("MediaSessionLegacyStub", "Exception in " + t07Var, e);
                        }
                        if (z) {
                            dl8 dl8Var = new dl8();
                            dl8Var.a.b(i6);
                            dl8Var.b();
                            u17Var.n(t07Var);
                        }
                    }
                });
                break;
            case 3:
                yg7 yg7Var = (yg7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                final un1 un1Var = (un1) obj;
                LongSparseIntArray longSparseIntArray = yg7Var.s0;
                zl6 zl6Var = yg7Var.r0;
                ArrayList arrayList7 = (ArrayList) zl6Var.f(chat.id);
                zl6 zl6Var2 = yg7Var.t0;
                ArrayList arrayList8 = (ArrayList) zl6Var2.f(chat.id);
                if (z) {
                    if (arrayList7 != null) {
                        arrayList7.remove(Integer.valueOf(i));
                        break;
                    }
                    zl6Var.e(chat.id);
                    if (chat.megagroup) {
                        if (arrayList8 != null) {
                            arrayList8.remove(Integer.valueOf(i));
                            if (!arrayList8.isEmpty()) {
                            }
                        }
                        zl6Var2.e(chat.id);
                        break;
                    }
                } else {
                    if (arrayList7 == null) {
                        arrayList7 = new ArrayList();
                        zl6Var.k(chat.id, arrayList7);
                    }
                    if (!arrayList7.contains(Integer.valueOf(i))) {
                        arrayList7.add(Integer.valueOf(i));
                    }
                    if (yg7Var.q0.indexOfKey(chat.id) < 0) {
                        if (un1Var != null) {
                            ol.d3(new Runnable() { // from class: tf7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    un1 un1Var2 = un1Var;
                                    switch (b3) {
                                        case 0:
                                            un1Var2.accept(Boolean.TRUE);
                                            break;
                                        default:
                                            un1Var2.accept(Boolean.FALSE);
                                            break;
                                    }
                                }
                            });
                        }
                        arrayList = arrayList8;
                        yg7Var.J0(chat.id, 3, 0L, null);
                    } else {
                        arrayList = arrayList8;
                        if (un1Var != null) {
                            final char c2 = c == true ? 1 : 0;
                            ol.d3(new Runnable() { // from class: tf7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = c2;
                                    un1 un1Var2 = un1Var;
                                    switch (b3) {
                                        case 0:
                                            un1Var2.accept(Boolean.TRUE);
                                            break;
                                        default:
                                            un1Var2.accept(Boolean.FALSE);
                                            break;
                                    }
                                }
                            });
                        }
                    }
                    if (chat.megagroup && !chat.monoforum) {
                        if (arrayList == null) {
                            arrayList2 = new ArrayList();
                            zl6Var2.k(chat.id, arrayList2);
                        } else {
                            arrayList2 = arrayList;
                        }
                        if (!arrayList2.contains(Integer.valueOf(i))) {
                            arrayList2.add(Integer.valueOf(i));
                        }
                        if (longSparseIntArray.indexOfKey(chat.id) < 0) {
                            longSparseIntArray.put(chat.id, 0);
                            break;
                        }
                    }
                }
                break;
            case 4:
                l28 l28Var = (l28) obj3;
                rt5 rt5Var = (rt5) obj;
                l28Var.d((i68) obj2, i, z ? l28Var.h : null);
                if (z) {
                    l28Var.h = null;
                }
                if (rt5Var != null) {
                    rt5Var.run();
                    break;
                }
                break;
            case 5:
                cda cdaVar = (cda) obj3;
                TLObject tLObject3 = (TLObject) obj;
                oca ocaVar = (oca) obj2;
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject3;
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.live_photo = true;
                    tL_inputMediaUploadedPhoto.file = ocaVar.j;
                    tL_inputMediaUploadedPhoto.spoiler = z;
                    if (i != 0) {
                        tL_inputMediaUploadedPhoto.ttl_seconds = i;
                        tL_inputMediaUploadedPhoto.flags |= 2;
                    }
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tL_inputMediaUploadedPhoto.video = tL_inputDocument;
                    TLRPC.Document document2 = tL_messageMediaDocument.document;
                    tL_inputDocument.id = document2.id;
                    tL_inputDocument.access_hash = document2.access_hash;
                    tL_inputDocument.file_reference = document2.file_reference;
                    TLObject tLObject4 = ocaVar.c;
                    if (tLObject4 instanceof TLRPC.TL_messages_sendMedia) {
                        ((TLRPC.TL_messages_sendMedia) tLObject4).media = tL_inputMediaUploadedPhoto;
                    } else if (tLObject4 instanceof TL_ephemeral.TL_sendMessage) {
                        ((TL_ephemeral.TL_sendMessage) tLObject4).media = tL_inputMediaUploadedPhoto;
                    } else if (tLObject4 instanceof TLRPC.TL_messages_addPollAnswer) {
                        ((TLRPC.TL_messages_addPollAnswer) tLObject4).answer.input_media = tL_inputMediaUploadedPhoto;
                    } else {
                        ((TLRPC.TL_messages_editMessage) tLObject4).media = tL_inputMediaUploadedPhoto;
                    }
                    cdaVar.M(tLObject4, ocaVar.m, ocaVar.f, ocaVar, ocaVar.K, null, ocaVar.H);
                    break;
                } else {
                    ocaVar.c();
                    break;
                }
            case 6:
                String str2 = (String) obj3;
                ImageReceiver imageReceiver = (ImageReceiver) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (z) {
                    str = xgc.h(i).d0;
                    if (str == null) {
                        gw6.d0(i).E();
                        break;
                    }
                } else {
                    str = xgc.h(i).c0;
                    if (str == null) {
                        gw6.d0(i).B();
                        break;
                    }
                }
                TLRPC.TL_messages_stickerSet q0 = gw6.d0(i).q0(str);
                if (q0 == null) {
                    q0 = gw6.d0(i).o0(str);
                }
                if (q0 != null) {
                    int i6 = 0;
                    while (true) {
                        if (i6 < q0.packs.size()) {
                            TLRPC.TL_stickerPack tL_stickerPack = q0.packs.get(i6);
                            if (!TextUtils.equals(tL_stickerPack.emoticon, str2) || tL_stickerPack.documents.isEmpty()) {
                                i6++;
                            } else {
                                long longValue = tL_stickerPack.documents.get(0).longValue();
                                for (int i7 = 0; i7 < q0.documents.size(); i7++) {
                                    document = q0.documents.get(i7);
                                    if (document == null || document.id != longValue) {
                                    }
                                }
                            }
                        }
                    }
                    document = null;
                    if (document == null && !q0.documents.isEmpty()) {
                        document = q0.documents.get(0);
                    }
                } else {
                    document = null;
                }
                if (document != null) {
                    imageReceiver.v0 = true;
                    imageReceiver.h1 = new fw8((Object) zArr, (byte) 16);
                    bmb f = mr3.f(document, wtb.a7, 0.3f, null);
                    TLRPC.PhotoSize x = pe4.x(document.thumbs, ds7.p2, true, null, true);
                    imageReceiver.M(0);
                    imageReceiver.Z(cr5.b(document), "160_160_nr", cr5.c(x, document), "160_160", f, document.size, "tgs", q0, 1);
                    break;
                } else {
                    gw6.d0(i).e1(str, false, q0 == null);
                    break;
                }
                break;
            default:
                String str3 = (String) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                a82 a82Var = (a82) obj;
                x1d[] x1dVarArr = x1d.f;
                x1d x1dVar = x1dVarArr[i];
                if (x1dVar == null) {
                    x1dVar = new x1d(i);
                    x1dVarArr[i] = x1dVar;
                }
                x1dVar.d(str3, this.d, wallPaper.document, wallPaper, a82Var);
                break;
        }
    }

    public /* synthetic */ dm3(m27 m27Var, n27 n27Var, int i, l27 l27Var, boolean z) {
        this.a = (byte) 2;
        this.f = m27Var;
        this.c = n27Var;
        this.b = i;
        this.e = l27Var;
        this.d = z;
    }

    public /* synthetic */ dm3(yg7 yg7Var, TLRPC.Chat chat, boolean z, int i, un1 un1Var) {
        this.a = (byte) 3;
        this.f = yg7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = un1Var;
    }

    public /* synthetic */ dm3(l28 l28Var, i68 i68Var, int i, boolean z, rt5 rt5Var) {
        this.a = (byte) 4;
        this.f = l28Var;
        this.c = i68Var;
        this.b = i;
        this.d = z;
        this.e = rt5Var;
    }

    public /* synthetic */ dm3(cda cdaVar, TLObject tLObject, oca ocaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = cdaVar;
        this.e = tLObject;
        this.c = ocaVar;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ dm3(kfc kfcVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = kfcVar;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public /* synthetic */ dm3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 6;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
