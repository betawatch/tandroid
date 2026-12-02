// default package

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kl3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ kl3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, n72 n72Var) {
        this.a = (byte) 7;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = n72Var;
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
                ql3 ql3Var = (ql3) obj3;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList3 = ql3Var.W;
                int i2 = ql3Var.Q;
                if (i == ql3Var.g0 && TextUtils.equals(tL_messages_searchGlobal.q, ql3Var.h0)) {
                    ql3Var.c0 = false;
                    if (!z) {
                        arrayList3.clear();
                    }
                    if (tLObject instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                        vi7.a0(i2).n1(messages_messages.users, messages_messages.chats, true, true);
                        fg7.s1(i2).j4(messages_messages.users, false);
                        fg7.s1(i2).c4(messages_messages.chats, false);
                        ArrayList<TLRPC.Message> arrayList4 = messages_messages.messages;
                        int size = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size) {
                            TLRPC.Message message = arrayList4.get(i3);
                            i3++;
                            z77 z77Var = new z77(i2, message, false, true);
                            z77Var.J5(ql3Var.h0, true);
                            arrayList3.add(z77Var);
                        }
                        ql3Var.e0 = messages_messages instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList3.size();
                        ql3Var.f0 = messages_messages.next_rate;
                    }
                    ql3Var.O(true);
                    break;
                }
                break;
            case 1:
                sl3 sl3Var = (sl3) obj3;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = (TLRPC.TL_messages_searchGlobal) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList5 = sl3Var.S;
                int i4 = sl3Var.Q;
                if (i == sl3Var.d0 && TextUtils.equals(tL_messages_searchGlobal2.q, sl3Var.e0)) {
                    sl3Var.Z = false;
                    if (!z) {
                        arrayList5.clear();
                    }
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        vi7.a0(i4).n1(messages_messages2.users, messages_messages2.chats, true, true);
                        fg7.s1(i4).j4(messages_messages2.users, false);
                        fg7.s1(i4).c4(messages_messages2.chats, false);
                        ArrayList<TLRPC.Message> arrayList6 = messages_messages2.messages;
                        int size2 = arrayList6.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            TLRPC.Message message2 = arrayList6.get(i5);
                            i5++;
                            z77 z77Var2 = new z77(i4, message2, false, true);
                            z77Var2.J5(sl3Var.e0, true);
                            arrayList5.add(z77Var2);
                        }
                        sl3Var.b0 = messages_messages2 instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList5.size();
                        sl3Var.c0 = messages_messages2.next_rate;
                    }
                    sl3Var.O(true);
                    break;
                }
                break;
            case 2:
                final t17 t17Var = (t17) obj3;
                final s17 s17Var = (s17) obj;
                t17Var.j0((u17) obj2, new s17() { // from class: l17
                    @Override // s17
                    public final void a(a07 a07Var) {
                        s17 s17Var2 = s17Var;
                        t17 t17Var2 = t17.this;
                        b17 b17Var = t17Var2.j;
                        u07 u07Var = t17Var2.g;
                        int i6 = i;
                        if (!u07Var.a0(a07Var, i6)) {
                            if (i6 == 1) {
                                b17Var.t();
                                if (b17Var.t.s()) {
                                    return;
                                }
                                bld.f("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                                return;
                            }
                            return;
                        }
                        kpf kpfVar = b17Var.e;
                        b17Var.q(a07Var);
                        kpfVar.getClass();
                        try {
                            s17Var2.a(a07Var);
                        } catch (RemoteException e) {
                            bld.g("MediaSessionLegacyStub", "Exception in " + a07Var, e);
                        }
                        if (z) {
                            ok8 ok8Var = new ok8();
                            ok8Var.a.b(i6);
                            ok8Var.b();
                            b17Var.n(a07Var);
                        }
                    }
                });
                break;
            case 3:
                fg7 fg7Var = (fg7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                final hn1 hn1Var = (hn1) obj;
                LongSparseIntArray longSparseIntArray = fg7Var.s0;
                fl6 fl6Var = fg7Var.r0;
                ArrayList arrayList7 = (ArrayList) fl6Var.f(chat.id);
                fl6 fl6Var2 = fg7Var.t0;
                ArrayList arrayList8 = (ArrayList) fl6Var2.f(chat.id);
                if (z) {
                    if (arrayList7 != null) {
                        arrayList7.remove(Integer.valueOf(i));
                        break;
                    }
                    fl6Var.e(chat.id);
                    if (chat.megagroup) {
                        if (arrayList8 != null) {
                            arrayList8.remove(Integer.valueOf(i));
                            if (!arrayList8.isEmpty()) {
                            }
                        }
                        fl6Var2.e(chat.id);
                        break;
                    }
                } else {
                    if (arrayList7 == null) {
                        arrayList7 = new ArrayList();
                        fl6Var.k(chat.id, arrayList7);
                    }
                    if (!arrayList7.contains(Integer.valueOf(i))) {
                        arrayList7.add(Integer.valueOf(i));
                    }
                    if (fg7Var.q0.indexOfKey(chat.id) < 0) {
                        if (hn1Var != null) {
                            gl.d3(new Runnable() { // from class: af7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    hn1 hn1Var2 = hn1Var;
                                    switch (b3) {
                                        case 0:
                                            hn1Var2.accept(Boolean.TRUE);
                                            break;
                                        default:
                                            hn1Var2.accept(Boolean.FALSE);
                                            break;
                                    }
                                }
                            });
                        }
                        arrayList = arrayList8;
                        fg7Var.J0(chat.id, 3, 0L, null);
                    } else {
                        arrayList = arrayList8;
                        if (hn1Var != null) {
                            final char c2 = c == true ? 1 : 0;
                            gl.d3(new Runnable() { // from class: af7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = c2;
                                    hn1 hn1Var2 = hn1Var;
                                    switch (b3) {
                                        case 0:
                                            hn1Var2.accept(Boolean.TRUE);
                                            break;
                                        default:
                                            hn1Var2.accept(Boolean.FALSE);
                                            break;
                                    }
                                }
                            });
                        }
                    }
                    if (chat.megagroup && !chat.monoforum) {
                        if (arrayList == null) {
                            arrayList2 = new ArrayList();
                            fl6Var2.k(chat.id, arrayList2);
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
                w18 w18Var = (w18) obj3;
                xs5 xs5Var = (xs5) obj;
                w18Var.d((t58) obj2, i, z ? w18Var.h : null);
                if (z) {
                    w18Var.h = null;
                }
                if (xs5Var != null) {
                    xs5Var.run();
                    break;
                }
                break;
            case 5:
                oca ocaVar = (oca) obj3;
                TLObject tLObject3 = (TLObject) obj;
                aca acaVar = (aca) obj2;
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject3;
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.live_photo = true;
                    tL_inputMediaUploadedPhoto.file = acaVar.j;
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
                    TLObject tLObject4 = acaVar.c;
                    if (tLObject4 instanceof TLRPC.TL_messages_sendMedia) {
                        ((TLRPC.TL_messages_sendMedia) tLObject4).media = tL_inputMediaUploadedPhoto;
                    } else if (tLObject4 instanceof TL_ephemeral.TL_sendMessage) {
                        ((TL_ephemeral.TL_sendMessage) tLObject4).media = tL_inputMediaUploadedPhoto;
                    } else if (tLObject4 instanceof TLRPC.TL_messages_addPollAnswer) {
                        ((TLRPC.TL_messages_addPollAnswer) tLObject4).answer.input_media = tL_inputMediaUploadedPhoto;
                    } else {
                        ((TLRPC.TL_messages_editMessage) tLObject4).media = tL_inputMediaUploadedPhoto;
                    }
                    ocaVar.M(tLObject4, acaVar.m, acaVar.f, acaVar, acaVar.K, null, acaVar.H);
                    break;
                } else {
                    acaVar.c();
                    break;
                }
            case 6:
                String str2 = (String) obj3;
                ImageReceiver imageReceiver = (ImageReceiver) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (z) {
                    str = dgc.h(i).d0;
                    if (str == null) {
                        nv6.d0(i).E();
                        break;
                    }
                } else {
                    str = dgc.h(i).c0;
                    if (str == null) {
                        nv6.d0(i).B();
                        break;
                    }
                }
                TLRPC.TL_messages_stickerSet q0 = nv6.d0(i).q0(str);
                if (q0 == null) {
                    q0 = nv6.d0(i).o0(str);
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
                    imageReceiver.h1 = new bc9((Object) zArr, (byte) 15);
                    jlb f = rq3.f(document, etb.a7, 0.3f, null);
                    TLRPC.PhotoSize x = ud4.x(document.thumbs, or7.p2, true, null, true);
                    imageReceiver.M(0);
                    imageReceiver.Z(iq5.b(document), "160_160_nr", iq5.c(x, document), "160_160", f, document.size, "tgs", q0, 1);
                    break;
                } else {
                    nv6.d0(i).e1(str, false, q0 == null);
                    break;
                }
                break;
            default:
                String str3 = (String) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                n72 n72Var = (n72) obj;
                c1d[] c1dVarArr = c1d.f;
                c1d c1dVar = c1dVarArr[i];
                if (c1dVar == null) {
                    c1dVar = new c1d(i);
                    c1dVarArr[i] = c1dVar;
                }
                c1dVar.d(str3, this.d, wallPaper.document, wallPaper, n72Var);
                break;
        }
    }

    public /* synthetic */ kl3(t17 t17Var, u17 u17Var, int i, s17 s17Var, boolean z) {
        this.a = (byte) 2;
        this.f = t17Var;
        this.c = u17Var;
        this.b = i;
        this.e = s17Var;
        this.d = z;
    }

    public /* synthetic */ kl3(fg7 fg7Var, TLRPC.Chat chat, boolean z, int i, hn1 hn1Var) {
        this.a = (byte) 3;
        this.f = fg7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = hn1Var;
    }

    public /* synthetic */ kl3(w18 w18Var, t58 t58Var, int i, boolean z, xs5 xs5Var) {
        this.a = (byte) 4;
        this.f = w18Var;
        this.c = t58Var;
        this.b = i;
        this.d = z;
        this.e = xs5Var;
    }

    public /* synthetic */ kl3(oca ocaVar, TLObject tLObject, aca acaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = ocaVar;
        this.e = tLObject;
        this.c = acaVar;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ kl3(qec qecVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = qecVar;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public /* synthetic */ kl3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 6;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
