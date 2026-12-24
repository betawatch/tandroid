// default package

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_ephemeral_sendMessage;
import org.telegram.tlgen.TLMethod_messages_addPollAnswer;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_messages_searchGlobal;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class an3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ an3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, b82 b82Var) {
        this.a = (byte) 8;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = b82Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x0289, code lost:
    
        if (r2.isEmpty() != false) goto L122;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ArrayList<TLRPC.User> arrayList;
        String str;
        TLRPC.Document document;
        byte b = this.a;
        final byte b2 = 0;
        char c = 1;
        final boolean z = this.d;
        Object obj = this.e;
        Object obj2 = this.c;
        Object obj3 = this.f;
        final int i2 = this.b;
        switch (b) {
            case 0:
                fn3 fn3Var = (fn3) obj3;
                TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal = (TLMethod_messages_searchGlobal) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList2 = fn3Var.W;
                int i3 = fn3Var.Q;
                if (i2 == fn3Var.g0 && TextUtils.equals(tLMethod_messages_searchGlobal.q, fn3Var.h0)) {
                    fn3Var.c0 = false;
                    if (!z) {
                        arrayList2.clear();
                    }
                    if (tLObject instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                        en7.a0(i3).q1(messages_messages.users, messages_messages.chats, true, true);
                        pk7.u1(i3).m4(messages_messages.users, false);
                        pk7.u1(i3).f4(messages_messages.chats, false);
                        ArrayList<TLRPC.Message> arrayList3 = messages_messages.messages;
                        int size = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size) {
                            TLRPC.Message message = arrayList3.get(i4);
                            i4++;
                            fc7 fc7Var = new fc7(i3, message, false, true);
                            fc7Var.W5(fn3Var.h0, true);
                            arrayList2.add(fc7Var);
                        }
                        fn3Var.e0 = messages_messages instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList2.size();
                        fn3Var.f0 = messages_messages.next_rate;
                    }
                    fn3Var.O(true);
                    break;
                }
                break;
            case 1:
                hn3 hn3Var = (hn3) obj3;
                TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal2 = (TLMethod_messages_searchGlobal) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList4 = hn3Var.S;
                int i5 = hn3Var.Q;
                if (i2 == hn3Var.d0 && TextUtils.equals(tLMethod_messages_searchGlobal2.q, hn3Var.e0)) {
                    hn3Var.Z = false;
                    if (!z) {
                        arrayList4.clear();
                    }
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        en7.a0(i5).q1(messages_messages2.users, messages_messages2.chats, true, true);
                        pk7.u1(i5).m4(messages_messages2.users, false);
                        pk7.u1(i5).f4(messages_messages2.chats, false);
                        ArrayList<TLRPC.Message> arrayList5 = messages_messages2.messages;
                        int size2 = arrayList5.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            TLRPC.Message message2 = arrayList5.get(i6);
                            i6++;
                            fc7 fc7Var2 = new fc7(i5, message2, false, true);
                            fc7Var2.W5(hn3Var.e0, true);
                            arrayList4.add(fc7Var2);
                        }
                        hn3Var.b0 = messages_messages2 instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList4.size();
                        hn3Var.c0 = messages_messages2.next_rate;
                    }
                    hn3Var.O(true);
                    break;
                }
                break;
            case 2:
                final z57 z57Var = (z57) obj3;
                final y57 y57Var = (y57) obj;
                z57Var.j0((a67) obj2, new y57() { // from class: s57
                    @Override // y57
                    public final void a(g47 g47Var) {
                        y57 y57Var2 = y57Var;
                        z57 z57Var2 = z57.this;
                        i57 i57Var = z57Var2.j;
                        b57 b57Var = z57Var2.g;
                        int i7 = i2;
                        if (!b57Var.b0(g47Var, i7)) {
                            if (i7 == 1) {
                                i57Var.t();
                                if (i57Var.t.s()) {
                                    return;
                                }
                                rtd.f("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                                return;
                            }
                            return;
                        }
                        eyf eyfVar = i57Var.e;
                        i57Var.q(g47Var);
                        eyfVar.getClass();
                        try {
                            y57Var2.a(g47Var);
                        } catch (RemoteException e) {
                            rtd.g("MediaSessionLegacyStub", "Exception in " + g47Var, e);
                        }
                        if (z) {
                            lq8 lq8Var = new lq8();
                            lq8Var.a.b(i7);
                            lq8Var.b();
                            i57Var.n(g47Var);
                        }
                    }
                });
                break;
            case 3:
                pk7 pk7Var = (pk7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                final wn1 wn1Var = (wn1) obj;
                LongSparseIntArray longSparseIntArray = pk7Var.u0;
                kp6 kp6Var = pk7Var.t0;
                ArrayList arrayList6 = (ArrayList) kp6Var.f(chat.id);
                kp6 kp6Var2 = pk7Var.v0;
                ArrayList arrayList7 = (ArrayList) kp6Var2.f(chat.id);
                if (z) {
                    if (arrayList6 != null) {
                        arrayList6.remove(Integer.valueOf(i2));
                        break;
                    }
                    kp6Var.e(chat.id);
                    if (chat.megagroup) {
                        if (arrayList7 != null) {
                            arrayList7.remove(Integer.valueOf(i2));
                            if (!arrayList7.isEmpty()) {
                            }
                        }
                        kp6Var2.e(chat.id);
                        break;
                    }
                } else {
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList();
                        kp6Var.k(chat.id, arrayList6);
                    }
                    if (!arrayList6.contains(Integer.valueOf(i2))) {
                        arrayList6.add(Integer.valueOf(i2));
                    }
                    if (pk7Var.s0.indexOfKey(chat.id) < 0) {
                        if (wn1Var != null) {
                            bm.g3(new Runnable() { // from class: ij7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    wn1 wn1Var2 = wn1Var;
                                    switch (b3) {
                                        case 0:
                                            wn1Var2.accept(Boolean.TRUE);
                                            break;
                                        default:
                                            wn1Var2.accept(Boolean.FALSE);
                                            break;
                                    }
                                }
                            });
                        }
                        pk7Var.J0(chat.id, 3, 0L, null);
                    } else if (wn1Var != null) {
                        final char c2 = c == true ? 1 : 0;
                        bm.g3(new Runnable() { // from class: ij7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = c2;
                                wn1 wn1Var2 = wn1Var;
                                switch (b3) {
                                    case 0:
                                        wn1Var2.accept(Boolean.TRUE);
                                        break;
                                    default:
                                        wn1Var2.accept(Boolean.FALSE);
                                        break;
                                }
                            }
                        });
                    }
                    if (chat.megagroup && !chat.monoforum) {
                        if (arrayList7 == null) {
                            arrayList7 = new ArrayList();
                            kp6Var2.k(chat.id, arrayList7);
                        }
                        if (!arrayList7.contains(Integer.valueOf(i2))) {
                            arrayList7.add(Integer.valueOf(i2));
                        }
                        if (longSparseIntArray.indexOfKey(chat.id) < 0) {
                            longSparseIntArray.put(chat.id, 0);
                            break;
                        }
                    }
                }
                break;
            case 4:
                v78 v78Var = (v78) obj3;
                uw5 uw5Var = (uw5) obj;
                v78Var.d((rb8) obj2, i2, z ? v78Var.h : null);
                if (z) {
                    v78Var.h = null;
                }
                if (uw5Var != null) {
                    uw5Var.run();
                    break;
                }
                break;
            case 5:
                pia piaVar = (pia) obj3;
                TLObject tLObject3 = (TLObject) obj;
                bia biaVar = (bia) obj2;
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject3;
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.live_photo = true;
                    tL_inputMediaUploadedPhoto.file = biaVar.j;
                    tL_inputMediaUploadedPhoto.spoiler = z;
                    if (i2 != 0) {
                        tL_inputMediaUploadedPhoto.ttl_seconds = i2;
                        tL_inputMediaUploadedPhoto.flags |= 2;
                    }
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tL_inputMediaUploadedPhoto.video = tL_inputDocument;
                    TLRPC.Document document2 = tL_messageMediaDocument.document;
                    tL_inputDocument.id = document2.id;
                    tL_inputDocument.access_hash = document2.access_hash;
                    tL_inputDocument.file_reference = document2.file_reference;
                    TLMethod tLMethod = biaVar.c;
                    if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                        ((TLRPC.TL_messages_sendMedia) tLMethod).media = tL_inputMediaUploadedPhoto;
                    } else if (tLMethod instanceof TLMethod_ephemeral_sendMessage) {
                        ((TLMethod_ephemeral_sendMessage) tLMethod).media = tL_inputMediaUploadedPhoto;
                    } else if (tLMethod instanceof TLMethod_messages_addPollAnswer) {
                        ((TLMethod_messages_addPollAnswer) tLMethod).answer.input_media = tL_inputMediaUploadedPhoto;
                    } else {
                        ((TLMethod_messages_editMessage) tLMethod).media = tL_inputMediaUploadedPhoto;
                    }
                    piaVar.M(tLMethod, biaVar.m, biaVar.f, biaVar, biaVar.K, null, biaVar.H);
                    break;
                } else {
                    biaVar.c();
                    break;
                }
            case 6:
                r8b r8bVar = (r8b) obj3;
                TLObject tLObject4 = (TLObject) obj;
                ArrayList arrayList8 = r8bVar.l;
                int i7 = r8bVar.a;
                if (((int[]) obj2)[0] == r8bVar.m) {
                    r8bVar.i = false;
                    r8bVar.m = -1;
                    if (tLObject4 instanceof TL_stars.TL_payments_savedStarGifts) {
                        TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject4;
                        pk7 u1 = pk7.u1(i7);
                        ArrayList<TLRPC.User> arrayList9 = tL_payments_savedStarGifts.users;
                        if (arrayList9 == null || (i2 != -1 && i2 == u1.A4)) {
                            i = 2;
                        } else {
                            long e = u1.getUserConfig().e();
                            int i8 = 0;
                            while (true) {
                                if (i8 < arrayList9.size()) {
                                    TLRPC.User user = arrayList9.get(i8);
                                    if (user != null) {
                                        i = 2;
                                        if (user.id == e) {
                                            arrayList = new ArrayList<>(arrayList9);
                                            arrayList.remove(i8);
                                        }
                                    }
                                    i8++;
                                } else {
                                    i = 2;
                                    arrayList = null;
                                }
                            }
                            if (arrayList != null) {
                                arrayList9 = arrayList;
                            }
                        }
                        u1.m4(arrayList9, false);
                        pk7.u1(i7).f4(tL_payments_savedStarGifts.chats, false);
                        if (z) {
                            arrayList8.clear();
                        }
                        arrayList8.addAll(tL_payments_savedStarGifts.gifts);
                        r8bVar.k = tL_payments_savedStarGifts.next_offset;
                        r8bVar.n = tL_payments_savedStarGifts.count;
                        r8bVar.h = (tL_payments_savedStarGifts.flags & i) != 0 ? Boolean.valueOf(tL_payments_savedStarGifts.chat_notifications_enabled) : null;
                        r8bVar.j = arrayList8.size() > r8bVar.n || r8bVar.k == null;
                    } else {
                        i = 2;
                        r8bVar.j = true;
                    }
                    xw7 f = xw7.f(i7);
                    Object[] objArr = new Object[i];
                    objArr[0] = Long.valueOf(r8bVar.b);
                    objArr[1] = r8bVar;
                    f.k(xw7.M3, objArr);
                    break;
                }
                break;
            case 7:
                String str2 = (String) obj3;
                ImageReceiver imageReceiver = (ImageReceiver) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (z) {
                    str = znc.h(i2).d0;
                    if (str == null) {
                        uz6.e0(i2).F();
                        break;
                    }
                } else {
                    str = znc.h(i2).c0;
                    if (str == null) {
                        uz6.e0(i2).C();
                        break;
                    }
                }
                TLRPC.TL_messages_stickerSet r0 = uz6.e0(i2).r0(str);
                if (r0 == null) {
                    r0 = uz6.e0(i2).p0(str);
                }
                if (r0 != null) {
                    int i9 = 0;
                    while (true) {
                        if (i9 < r0.packs.size()) {
                            TLRPC.TL_stickerPack tL_stickerPack = r0.packs.get(i9);
                            if (!TextUtils.equals(tL_stickerPack.emoticon, str2) || tL_stickerPack.documents.isEmpty()) {
                                i9++;
                            } else {
                                long longValue = tL_stickerPack.documents.get(0).longValue();
                                for (int i10 = 0; i10 < r0.documents.size(); i10++) {
                                    document = r0.documents.get(i10);
                                    if (document == null || document.id != longValue) {
                                    }
                                }
                            }
                        }
                    }
                    document = null;
                    if (document == null && !r0.documents.isEmpty()) {
                        document = r0.documents.get(0);
                    }
                } else {
                    document = null;
                }
                if (document != null) {
                    imageReceiver.v0 = true;
                    imageReceiver.h1 = new oq9((Object) zArr, (byte) 9);
                    tsb f2 = os3.f(document, p0c.U6, 0.3f, null);
                    TLRPC.PhotoSize y = uf4.y(document.thumbs, xw7.p2, true, null, true);
                    imageReceiver.L(0);
                    imageReceiver.X(gu5.b(document), "160_160_nr", gu5.c(y, document), "160_160", f2, document.size, "tgs", r0, 1);
                    break;
                } else {
                    uz6.e0(i2).f1(str, false, r0 == null);
                    break;
                }
                break;
            default:
                String str3 = (String) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                b82 b82Var = (b82) obj;
                u9d[] u9dVarArr = u9d.f;
                u9d u9dVar = u9dVarArr[i2];
                if (u9dVar == null) {
                    u9dVar = new u9d(i2);
                    u9dVarArr[i2] = u9dVar;
                }
                u9dVar.d(str3, this.d, wallPaper.document, wallPaper, b82Var);
                break;
        }
    }

    public /* synthetic */ an3(z57 z57Var, a67 a67Var, int i, y57 y57Var, boolean z) {
        this.a = (byte) 2;
        this.f = z57Var;
        this.c = a67Var;
        this.b = i;
        this.e = y57Var;
        this.d = z;
    }

    public /* synthetic */ an3(pk7 pk7Var, TLRPC.Chat chat, boolean z, int i, wn1 wn1Var) {
        this.a = (byte) 3;
        this.f = pk7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = wn1Var;
    }

    public /* synthetic */ an3(v78 v78Var, rb8 rb8Var, int i, boolean z, uw5 uw5Var) {
        this.a = (byte) 4;
        this.f = v78Var;
        this.c = rb8Var;
        this.b = i;
        this.d = z;
        this.e = uw5Var;
    }

    public /* synthetic */ an3(pia piaVar, TLObject tLObject, bia biaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = piaVar;
        this.e = tLObject;
        this.c = biaVar;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ an3(r8b r8bVar, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 6;
        this.f = r8bVar;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public /* synthetic */ an3(jmc jmcVar, int i, TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = jmcVar;
        this.b = i;
        this.c = tLMethod_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public /* synthetic */ an3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 7;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
