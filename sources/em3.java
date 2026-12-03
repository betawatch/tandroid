// default package

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class em3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ em3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, b82 b82Var) {
        this.a = (byte) 7;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = b82Var;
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
                km3 km3Var = (km3) obj3;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList3 = km3Var.W;
                int i2 = km3Var.Q;
                if (i == km3Var.g0 && TextUtils.equals(tL_messages_searchGlobal.q, km3Var.h0)) {
                    km3Var.c0 = false;
                    if (!z) {
                        arrayList3.clear();
                    }
                    if (tLObject instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                        pj7.a0(i2).o1(messages_messages.users, messages_messages.chats, true, true);
                        ah7.s1(i2).k4(messages_messages.users, false);
                        ah7.s1(i2).d4(messages_messages.chats, false);
                        ArrayList<TLRPC.Message> arrayList4 = messages_messages.messages;
                        int size = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size) {
                            TLRPC.Message message = arrayList4.get(i3);
                            i3++;
                            u87 u87Var = new u87(i2, message, false, true);
                            u87Var.L5(km3Var.h0, true);
                            arrayList3.add(u87Var);
                        }
                        km3Var.e0 = messages_messages instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList3.size();
                        km3Var.f0 = messages_messages.next_rate;
                    }
                    km3Var.O(true);
                    break;
                }
                break;
            case 1:
                mm3 mm3Var = (mm3) obj3;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = (TLRPC.TL_messages_searchGlobal) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList5 = mm3Var.S;
                int i4 = mm3Var.Q;
                if (i == mm3Var.d0 && TextUtils.equals(tL_messages_searchGlobal2.q, mm3Var.e0)) {
                    mm3Var.Z = false;
                    if (!z) {
                        arrayList5.clear();
                    }
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        pj7.a0(i4).o1(messages_messages2.users, messages_messages2.chats, true, true);
                        ah7.s1(i4).k4(messages_messages2.users, false);
                        ah7.s1(i4).d4(messages_messages2.chats, false);
                        ArrayList<TLRPC.Message> arrayList6 = messages_messages2.messages;
                        int size2 = arrayList6.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            TLRPC.Message message2 = arrayList6.get(i5);
                            i5++;
                            u87 u87Var2 = new u87(i4, message2, false, true);
                            u87Var2.L5(mm3Var.e0, true);
                            arrayList5.add(u87Var2);
                        }
                        mm3Var.b0 = messages_messages2 instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList5.size();
                        mm3Var.c0 = messages_messages2.next_rate;
                    }
                    mm3Var.O(true);
                    break;
                }
                break;
            case 2:
                final o27 o27Var = (o27) obj3;
                final n27 n27Var = (n27) obj;
                o27Var.j0((p27) obj2, new n27() { // from class: g27
                    @Override // n27
                    public final void a(u07 u07Var) {
                        n27 n27Var2 = n27Var;
                        o27 o27Var2 = o27.this;
                        w17 w17Var = o27Var2.j;
                        p17 p17Var = o27Var2.g;
                        int i6 = i;
                        if (!p17Var.a0(u07Var, i6)) {
                            if (i6 == 1) {
                                w17Var.t();
                                if (w17Var.t.s()) {
                                    return;
                                }
                                amd.f("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                                return;
                            }
                            return;
                        }
                        jqf jqfVar = w17Var.e;
                        w17Var.q(u07Var);
                        jqfVar.getClass();
                        try {
                            n27Var2.a(u07Var);
                        } catch (RemoteException e) {
                            amd.g("MediaSessionLegacyStub", "Exception in " + u07Var, e);
                        }
                        if (z) {
                            el8 el8Var = new el8();
                            el8Var.a.b(i6);
                            el8Var.b();
                            w17Var.n(u07Var);
                        }
                    }
                });
                break;
            case 3:
                ah7 ah7Var = (ah7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                final vn1 vn1Var = (vn1) obj;
                LongSparseIntArray longSparseIntArray = ah7Var.u0;
                bm6 bm6Var = ah7Var.t0;
                ArrayList arrayList7 = (ArrayList) bm6Var.f(chat.id);
                bm6 bm6Var2 = ah7Var.v0;
                ArrayList arrayList8 = (ArrayList) bm6Var2.f(chat.id);
                if (z) {
                    if (arrayList7 != null) {
                        arrayList7.remove(Integer.valueOf(i));
                        break;
                    }
                    bm6Var.e(chat.id);
                    if (chat.megagroup) {
                        if (arrayList8 != null) {
                            arrayList8.remove(Integer.valueOf(i));
                            if (!arrayList8.isEmpty()) {
                            }
                        }
                        bm6Var2.e(chat.id);
                        break;
                    }
                } else {
                    if (arrayList7 == null) {
                        arrayList7 = new ArrayList();
                        bm6Var.k(chat.id, arrayList7);
                    }
                    if (!arrayList7.contains(Integer.valueOf(i))) {
                        arrayList7.add(Integer.valueOf(i));
                    }
                    if (ah7Var.s0.indexOfKey(chat.id) < 0) {
                        if (vn1Var != null) {
                            pl.e3(new Runnable() { // from class: ec7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    vn1 vn1Var2 = vn1Var;
                                    switch (b3) {
                                        case 0:
                                            vn1Var2.accept(Boolean.TRUE);
                                            break;
                                        default:
                                            vn1Var2.accept(Boolean.FALSE);
                                            break;
                                    }
                                }
                            });
                        }
                        arrayList = arrayList8;
                        ah7Var.J0(chat.id, 3, 0L, null);
                    } else {
                        arrayList = arrayList8;
                        if (vn1Var != null) {
                            final char c2 = c == true ? 1 : 0;
                            pl.e3(new Runnable() { // from class: ec7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = c2;
                                    vn1 vn1Var2 = vn1Var;
                                    switch (b3) {
                                        case 0:
                                            vn1Var2.accept(Boolean.TRUE);
                                            break;
                                        default:
                                            vn1Var2.accept(Boolean.FALSE);
                                            break;
                                    }
                                }
                            });
                        }
                    }
                    if (chat.megagroup && !chat.monoforum) {
                        if (arrayList == null) {
                            arrayList2 = new ArrayList();
                            bm6Var2.k(chat.id, arrayList2);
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
                m28 m28Var = (m28) obj3;
                tt5 tt5Var = (tt5) obj;
                m28Var.d((j68) obj2, i, z ? m28Var.h : null);
                if (z) {
                    m28Var.h = null;
                }
                if (tt5Var != null) {
                    tt5Var.run();
                    break;
                }
                break;
            case 5:
                dda ddaVar = (dda) obj3;
                TLObject tLObject3 = (TLObject) obj;
                pca pcaVar = (pca) obj2;
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject3;
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.live_photo = true;
                    tL_inputMediaUploadedPhoto.file = pcaVar.j;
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
                    TLObject tLObject4 = pcaVar.c;
                    if (tLObject4 instanceof TLRPC.TL_messages_sendMedia) {
                        ((TLRPC.TL_messages_sendMedia) tLObject4).media = tL_inputMediaUploadedPhoto;
                    } else if (tLObject4 instanceof TL_ephemeral.TL_sendMessage) {
                        ((TL_ephemeral.TL_sendMessage) tLObject4).media = tL_inputMediaUploadedPhoto;
                    } else if (tLObject4 instanceof TLRPC.TL_messages_addPollAnswer) {
                        ((TLRPC.TL_messages_addPollAnswer) tLObject4).answer.input_media = tL_inputMediaUploadedPhoto;
                    } else {
                        ((TLRPC.TL_messages_editMessage) tLObject4).media = tL_inputMediaUploadedPhoto;
                    }
                    ddaVar.M(tLObject4, pcaVar.m, pcaVar.f, pcaVar, pcaVar.K, null, pcaVar.H);
                    break;
                } else {
                    pcaVar.c();
                    break;
                }
            case 6:
                String str2 = (String) obj3;
                ImageReceiver imageReceiver = (ImageReceiver) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (z) {
                    str = ygc.h(i).d0;
                    if (str == null) {
                        iw6.d0(i).E();
                        break;
                    }
                } else {
                    str = ygc.h(i).c0;
                    if (str == null) {
                        iw6.d0(i).B();
                        break;
                    }
                }
                TLRPC.TL_messages_stickerSet q0 = iw6.d0(i).q0(str);
                if (q0 == null) {
                    q0 = iw6.d0(i).o0(str);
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
                    imageReceiver.h1 = new gw8((Object) zArr, (byte) 16);
                    cmb f = nr3.f(document, wtb.a7, 0.3f, null);
                    TLRPC.PhotoSize x = qe4.x(document.thumbs, es7.p2, true, null, true);
                    imageReceiver.M(0);
                    imageReceiver.Z(er5.b(document), "160_160_nr", er5.c(x, document), "160_160", f, document.size, "tgs", q0, 1);
                    break;
                } else {
                    iw6.d0(i).e1(str, false, q0 == null);
                    break;
                }
                break;
            default:
                String str3 = (String) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                b82 b82Var = (b82) obj;
                y1d[] y1dVarArr = y1d.f;
                y1d y1dVar = y1dVarArr[i];
                if (y1dVar == null) {
                    y1dVar = new y1d(i);
                    y1dVarArr[i] = y1dVar;
                }
                y1dVar.d(str3, this.d, wallPaper.document, wallPaper, b82Var);
                break;
        }
    }

    public /* synthetic */ em3(o27 o27Var, p27 p27Var, int i, n27 n27Var, boolean z) {
        this.a = (byte) 2;
        this.f = o27Var;
        this.c = p27Var;
        this.b = i;
        this.e = n27Var;
        this.d = z;
    }

    public /* synthetic */ em3(ah7 ah7Var, TLRPC.Chat chat, boolean z, int i, vn1 vn1Var) {
        this.a = (byte) 3;
        this.f = ah7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = vn1Var;
    }

    public /* synthetic */ em3(m28 m28Var, j68 j68Var, int i, boolean z, tt5 tt5Var) {
        this.a = (byte) 4;
        this.f = m28Var;
        this.c = j68Var;
        this.b = i;
        this.d = z;
        this.e = tt5Var;
    }

    public /* synthetic */ em3(dda ddaVar, TLObject tLObject, pca pcaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = ddaVar;
        this.e = tLObject;
        this.c = pcaVar;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ em3(lfc lfcVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = lfcVar;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public /* synthetic */ em3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 6;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
