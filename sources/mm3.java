// default package

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ mm3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, g82 g82Var) {
        this.a = (byte) 8;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = g82Var;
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
                sm3 sm3Var = (sm3) obj3;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList2 = sm3Var.W;
                int i3 = sm3Var.Q;
                if (i2 == sm3Var.g0 && TextUtils.equals(tL_messages_searchGlobal.q, sm3Var.h0)) {
                    sm3Var.c0 = false;
                    if (!z) {
                        arrayList2.clear();
                    }
                    if (tLObject instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                        zk7.a0(i3).o1(messages_messages.users, messages_messages.chats, true, true);
                        li7.s1(i3).k4(messages_messages.users, false);
                        li7.s1(i3).d4(messages_messages.chats, false);
                        ArrayList<TLRPC.Message> arrayList3 = messages_messages.messages;
                        int size = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size) {
                            TLRPC.Message message = arrayList3.get(i4);
                            i4++;
                            ca7 ca7Var = new ca7(i3, message, false, true);
                            ca7Var.M5(sm3Var.h0, true);
                            arrayList2.add(ca7Var);
                        }
                        sm3Var.e0 = messages_messages instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList2.size();
                        sm3Var.f0 = messages_messages.next_rate;
                    }
                    sm3Var.O(true);
                    break;
                }
                break;
            case 1:
                um3 um3Var = (um3) obj3;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = (TLRPC.TL_messages_searchGlobal) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList4 = um3Var.S;
                int i5 = um3Var.Q;
                if (i2 == um3Var.d0 && TextUtils.equals(tL_messages_searchGlobal2.q, um3Var.e0)) {
                    um3Var.Z = false;
                    if (!z) {
                        arrayList4.clear();
                    }
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        zk7.a0(i5).o1(messages_messages2.users, messages_messages2.chats, true, true);
                        li7.s1(i5).k4(messages_messages2.users, false);
                        li7.s1(i5).d4(messages_messages2.chats, false);
                        ArrayList<TLRPC.Message> arrayList5 = messages_messages2.messages;
                        int size2 = arrayList5.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            TLRPC.Message message2 = arrayList5.get(i6);
                            i6++;
                            ca7 ca7Var2 = new ca7(i5, message2, false, true);
                            ca7Var2.M5(um3Var.e0, true);
                            arrayList4.add(ca7Var2);
                        }
                        um3Var.b0 = messages_messages2 instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList4.size();
                        um3Var.c0 = messages_messages2.next_rate;
                    }
                    um3Var.O(true);
                    break;
                }
                break;
            case 2:
                final w37 w37Var = (w37) obj3;
                final v37 v37Var = (v37) obj;
                w37Var.j0((x37) obj2, new v37() { // from class: o37
                    @Override // v37
                    public final void a(d27 d27Var) {
                        v37 v37Var2 = v37Var;
                        w37 w37Var2 = w37.this;
                        e37 e37Var = w37Var2.j;
                        x27 x27Var = w37Var2.g;
                        int i7 = i2;
                        if (!x27Var.Z(d27Var, i7)) {
                            if (i7 == 1) {
                                e37Var.t();
                                if (e37Var.t.s()) {
                                    return;
                                }
                                hod.f("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                                return;
                            }
                            return;
                        }
                        psf psfVar = e37Var.e;
                        e37Var.q(d27Var);
                        psfVar.getClass();
                        try {
                            v37Var2.a(d27Var);
                        } catch (RemoteException e) {
                            hod.g("MediaSessionLegacyStub", "Exception in " + d27Var, e);
                        }
                        if (z) {
                            pn8 pn8Var = new pn8();
                            pn8Var.a.b(i7);
                            pn8Var.b();
                            e37Var.n(d27Var);
                        }
                    }
                });
                break;
            case 3:
                li7 li7Var = (li7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                final bo1 bo1Var = (bo1) obj;
                LongSparseIntArray longSparseIntArray = li7Var.u0;
                vn6 vn6Var = li7Var.t0;
                ArrayList arrayList6 = (ArrayList) vn6Var.f(chat.id);
                vn6 vn6Var2 = li7Var.v0;
                ArrayList arrayList7 = (ArrayList) vn6Var2.f(chat.id);
                if (z) {
                    if (arrayList6 != null) {
                        arrayList6.remove(Integer.valueOf(i2));
                        break;
                    }
                    vn6Var.e(chat.id);
                    if (chat.megagroup) {
                        if (arrayList7 != null) {
                            arrayList7.remove(Integer.valueOf(i2));
                            if (!arrayList7.isEmpty()) {
                            }
                        }
                        vn6Var2.e(chat.id);
                        break;
                    }
                } else {
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList();
                        vn6Var.k(chat.id, arrayList6);
                    }
                    if (!arrayList6.contains(Integer.valueOf(i2))) {
                        arrayList6.add(Integer.valueOf(i2));
                    }
                    if (li7Var.s0.indexOfKey(chat.id) < 0) {
                        if (bo1Var != null) {
                            am.f3(new Runnable() { // from class: dh7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    bo1 bo1Var2 = bo1Var;
                                    switch (b3) {
                                        case 0:
                                            bo1Var2.accept(Boolean.TRUE);
                                            break;
                                        default:
                                            bo1Var2.accept(Boolean.FALSE);
                                            break;
                                    }
                                }
                            });
                        }
                        li7Var.J0(chat.id, 3, 0L, null);
                    } else if (bo1Var != null) {
                        final char c2 = c == true ? 1 : 0;
                        am.f3(new Runnable() { // from class: dh7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = c2;
                                bo1 bo1Var2 = bo1Var;
                                switch (b3) {
                                    case 0:
                                        bo1Var2.accept(Boolean.TRUE);
                                        break;
                                    default:
                                        bo1Var2.accept(Boolean.FALSE);
                                        break;
                                }
                            }
                        });
                    }
                    if (chat.megagroup && !chat.monoforum) {
                        if (arrayList7 == null) {
                            arrayList7 = new ArrayList();
                            vn6Var2.k(chat.id, arrayList7);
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
                x48 x48Var = (x48) obj3;
                kv5 kv5Var = (kv5) obj;
                x48Var.d((u88) obj2, i2, z ? x48Var.h : null);
                if (z) {
                    x48Var.h = null;
                }
                if (kv5Var != null) {
                    kv5Var.run();
                    break;
                }
                break;
            case 5:
                ifa ifaVar = (ifa) obj3;
                TLObject tLObject3 = (TLObject) obj;
                uea ueaVar = (uea) obj2;
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject3;
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.live_photo = true;
                    tL_inputMediaUploadedPhoto.file = ueaVar.j;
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
                    TLObject tLObject4 = ueaVar.c;
                    if (tLObject4 instanceof TLRPC.TL_messages_sendMedia) {
                        ((TLRPC.TL_messages_sendMedia) tLObject4).media = tL_inputMediaUploadedPhoto;
                    } else if (tLObject4 instanceof TL_ephemeral.TL_sendMessage) {
                        ((TL_ephemeral.TL_sendMessage) tLObject4).media = tL_inputMediaUploadedPhoto;
                    } else if (tLObject4 instanceof TLRPC.TL_messages_addPollAnswer) {
                        ((TLRPC.TL_messages_addPollAnswer) tLObject4).answer.input_media = tL_inputMediaUploadedPhoto;
                    } else {
                        ((TLRPC.TL_messages_editMessage) tLObject4).media = tL_inputMediaUploadedPhoto;
                    }
                    ifaVar.M(tLObject4, ueaVar.m, ueaVar.f, ueaVar, ueaVar.K, null, ueaVar.H);
                    break;
                } else {
                    ueaVar.c();
                    break;
                }
            case 6:
                f5b f5bVar = (f5b) obj3;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList8 = f5bVar.l;
                int i7 = f5bVar.a;
                if (((int[]) obj2)[0] == f5bVar.m) {
                    f5bVar.i = false;
                    f5bVar.m = -1;
                    if (tLObject5 instanceof TL_stars.TL_payments_savedStarGifts) {
                        TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject5;
                        li7 s1 = li7.s1(i7);
                        ArrayList<TLRPC.User> arrayList9 = tL_payments_savedStarGifts.users;
                        if (arrayList9 == null || (i2 != -1 && i2 == s1.A4)) {
                            i = 2;
                        } else {
                            long e = s1.getUserConfig().e();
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
                        s1.k4(arrayList9, false);
                        li7.s1(i7).d4(tL_payments_savedStarGifts.chats, false);
                        if (z) {
                            arrayList8.clear();
                        }
                        arrayList8.addAll(tL_payments_savedStarGifts.gifts);
                        f5bVar.k = tL_payments_savedStarGifts.next_offset;
                        f5bVar.n = tL_payments_savedStarGifts.count;
                        f5bVar.h = (tL_payments_savedStarGifts.flags & i) != 0 ? Boolean.valueOf(tL_payments_savedStarGifts.chat_notifications_enabled) : null;
                        f5bVar.j = arrayList8.size() > f5bVar.n || f5bVar.k == null;
                    } else {
                        i = 2;
                        f5bVar.j = true;
                    }
                    ru7 f = ru7.f(i7);
                    Object[] objArr = new Object[i];
                    objArr[0] = Long.valueOf(f5bVar.b);
                    objArr[1] = f5bVar;
                    f.k(ru7.J3, objArr);
                    break;
                }
                break;
            case 7:
                String str2 = (String) obj3;
                ImageReceiver imageReceiver = (ImageReceiver) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (z) {
                    str = djc.h(i2).d0;
                    if (str == null) {
                        rx6.d0(i2).E();
                        break;
                    }
                } else {
                    str = djc.h(i2).c0;
                    if (str == null) {
                        rx6.d0(i2).B();
                        break;
                    }
                }
                TLRPC.TL_messages_stickerSet q0 = rx6.d0(i2).q0(str);
                if (q0 == null) {
                    q0 = rx6.d0(i2).o0(str);
                }
                if (q0 != null) {
                    int i9 = 0;
                    while (true) {
                        if (i9 < q0.packs.size()) {
                            TLRPC.TL_stickerPack tL_stickerPack = q0.packs.get(i9);
                            if (!TextUtils.equals(tL_stickerPack.emoticon, str2) || tL_stickerPack.documents.isEmpty()) {
                                i9++;
                            } else {
                                long longValue = tL_stickerPack.documents.get(0).longValue();
                                for (int i10 = 0; i10 < q0.documents.size(); i10++) {
                                    document = q0.documents.get(i10);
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
                    imageReceiver.h1 = new tf8(zArr, (byte) 24);
                    pob f2 = ur3.f(document, jwb.a7, 0.3f, null);
                    TLRPC.PhotoSize x = gf4.x(document.thumbs, ru7.p2, true, null, true);
                    imageReceiver.M(0);
                    imageReceiver.Z(vs5.b(document), "160_160_nr", vs5.c(x, document), "160_160", f2, document.size, "tgs", q0, 1);
                    break;
                } else {
                    rx6.d0(i2).e1(str, false, q0 == null);
                    break;
                }
                break;
            default:
                String str3 = (String) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                g82 g82Var = (g82) obj;
                g4d[] g4dVarArr = g4d.f;
                g4d g4dVar = g4dVarArr[i2];
                if (g4dVar == null) {
                    g4dVar = new g4d(i2);
                    g4dVarArr[i2] = g4dVar;
                }
                g4dVar.d(str3, this.d, wallPaper.document, wallPaper, g82Var);
                break;
        }
    }

    public /* synthetic */ mm3(w37 w37Var, x37 x37Var, int i, v37 v37Var, boolean z) {
        this.a = (byte) 2;
        this.f = w37Var;
        this.c = x37Var;
        this.b = i;
        this.e = v37Var;
        this.d = z;
    }

    public /* synthetic */ mm3(li7 li7Var, TLRPC.Chat chat, boolean z, int i, bo1 bo1Var) {
        this.a = (byte) 3;
        this.f = li7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = bo1Var;
    }

    public /* synthetic */ mm3(x48 x48Var, u88 u88Var, int i, boolean z, kv5 kv5Var) {
        this.a = (byte) 4;
        this.f = x48Var;
        this.c = u88Var;
        this.b = i;
        this.d = z;
        this.e = kv5Var;
    }

    public /* synthetic */ mm3(ifa ifaVar, TLObject tLObject, uea ueaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = ifaVar;
        this.e = tLObject;
        this.c = ueaVar;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ mm3(f5b f5bVar, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 6;
        this.f = f5bVar;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public /* synthetic */ mm3(rhc rhcVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = rhcVar;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public /* synthetic */ mm3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 7;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
