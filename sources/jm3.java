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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class jm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ jm3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, f82 f82Var) {
        this.a = (byte) 8;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = f82Var;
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
                pm3 pm3Var = (pm3) obj3;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList2 = pm3Var.W;
                int i3 = pm3Var.Q;
                if (i2 == pm3Var.g0 && TextUtils.equals(tL_messages_searchGlobal.q, pm3Var.h0)) {
                    pm3Var.c0 = false;
                    if (!z) {
                        arrayList2.clear();
                    }
                    if (tLObject instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                        gk7.a0(i3).o1(messages_messages.users, messages_messages.chats, true, true);
                        qh7.s1(i3).k4(messages_messages.users, false);
                        qh7.s1(i3).d4(messages_messages.chats, false);
                        ArrayList<TLRPC.Message> arrayList3 = messages_messages.messages;
                        int size = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size) {
                            TLRPC.Message message = arrayList3.get(i4);
                            i4++;
                            k97 k97Var = new k97(i3, message, false, true);
                            k97Var.L5(pm3Var.h0, true);
                            arrayList2.add(k97Var);
                        }
                        pm3Var.e0 = messages_messages instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList2.size();
                        pm3Var.f0 = messages_messages.next_rate;
                    }
                    pm3Var.O(true);
                    break;
                }
                break;
            case 1:
                rm3 rm3Var = (rm3) obj3;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = (TLRPC.TL_messages_searchGlobal) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList4 = rm3Var.S;
                int i5 = rm3Var.Q;
                if (i2 == rm3Var.d0 && TextUtils.equals(tL_messages_searchGlobal2.q, rm3Var.e0)) {
                    rm3Var.Z = false;
                    if (!z) {
                        arrayList4.clear();
                    }
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        gk7.a0(i5).o1(messages_messages2.users, messages_messages2.chats, true, true);
                        qh7.s1(i5).k4(messages_messages2.users, false);
                        qh7.s1(i5).d4(messages_messages2.chats, false);
                        ArrayList<TLRPC.Message> arrayList5 = messages_messages2.messages;
                        int size2 = arrayList5.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            TLRPC.Message message2 = arrayList5.get(i6);
                            i6++;
                            k97 k97Var2 = new k97(i5, message2, false, true);
                            k97Var2.L5(rm3Var.e0, true);
                            arrayList4.add(k97Var2);
                        }
                        rm3Var.b0 = messages_messages2 instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList4.size();
                        rm3Var.c0 = messages_messages2.next_rate;
                    }
                    rm3Var.O(true);
                    break;
                }
                break;
            case 2:
                final e37 e37Var = (e37) obj3;
                final d37 d37Var = (d37) obj;
                e37Var.j0((f37) obj2, new d37() { // from class: w27
                    @Override // d37
                    public final void a(l17 l17Var) {
                        d37 d37Var2 = d37Var;
                        e37 e37Var2 = e37.this;
                        m27 m27Var = e37Var2.j;
                        f27 f27Var = e37Var2.g;
                        int i7 = i2;
                        if (!f27Var.a0(l17Var, i7)) {
                            if (i7 == 1) {
                                m27Var.t();
                                if (m27Var.t.s()) {
                                    return;
                                }
                                vnd.f("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                                return;
                            }
                            return;
                        }
                        esf esfVar = m27Var.e;
                        m27Var.q(l17Var);
                        esfVar.getClass();
                        try {
                            d37Var2.a(l17Var);
                        } catch (RemoteException e) {
                            vnd.g("MediaSessionLegacyStub", "Exception in " + l17Var, e);
                        }
                        if (z) {
                            sm8 sm8Var = new sm8();
                            sm8Var.a.b(i7);
                            sm8Var.b();
                            m27Var.n(l17Var);
                        }
                    }
                });
                break;
            case 3:
                qh7 qh7Var = (qh7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                final zn1 zn1Var = (zn1) obj;
                LongSparseIntArray longSparseIntArray = qh7Var.u0;
                qm6 qm6Var = qh7Var.t0;
                ArrayList arrayList6 = (ArrayList) qm6Var.f(chat.id);
                qm6 qm6Var2 = qh7Var.v0;
                ArrayList arrayList7 = (ArrayList) qm6Var2.f(chat.id);
                if (z) {
                    if (arrayList6 != null) {
                        arrayList6.remove(Integer.valueOf(i2));
                        break;
                    }
                    qm6Var.e(chat.id);
                    if (chat.megagroup) {
                        if (arrayList7 != null) {
                            arrayList7.remove(Integer.valueOf(i2));
                            if (!arrayList7.isEmpty()) {
                            }
                        }
                        qm6Var2.e(chat.id);
                        break;
                    }
                } else {
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList();
                        qm6Var.k(chat.id, arrayList6);
                    }
                    if (!arrayList6.contains(Integer.valueOf(i2))) {
                        arrayList6.add(Integer.valueOf(i2));
                    }
                    if (qh7Var.s0.indexOfKey(chat.id) < 0) {
                        if (zn1Var != null) {
                            ul.e3(new Runnable() { // from class: lg7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    zn1 zn1Var2 = zn1Var;
                                    switch (b3) {
                                        case 0:
                                            zn1Var2.accept(Boolean.TRUE);
                                            break;
                                        default:
                                            zn1Var2.accept(Boolean.FALSE);
                                            break;
                                    }
                                }
                            });
                        }
                        qh7Var.J0(chat.id, 3, 0L, null);
                    } else if (zn1Var != null) {
                        final char c2 = c == true ? 1 : 0;
                        ul.e3(new Runnable() { // from class: lg7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = c2;
                                zn1 zn1Var2 = zn1Var;
                                switch (b3) {
                                    case 0:
                                        zn1Var2.accept(Boolean.TRUE);
                                        break;
                                    default:
                                        zn1Var2.accept(Boolean.FALSE);
                                        break;
                                }
                            }
                        });
                    }
                    if (chat.megagroup && !chat.monoforum) {
                        if (arrayList7 == null) {
                            arrayList7 = new ArrayList();
                            qm6Var2.k(chat.id, arrayList7);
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
                a48 a48Var = (a48) obj3;
                hu5 hu5Var = (hu5) obj;
                a48Var.d((z78) obj2, i2, z ? a48Var.h : null);
                if (z) {
                    a48Var.h = null;
                }
                if (hu5Var != null) {
                    hu5Var.run();
                    break;
                }
                break;
            case 5:
                vea veaVar = (vea) obj3;
                TLObject tLObject3 = (TLObject) obj;
                hea heaVar = (hea) obj2;
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject3;
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.live_photo = true;
                    tL_inputMediaUploadedPhoto.file = heaVar.j;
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
                    TLObject tLObject4 = heaVar.c;
                    if (tLObject4 instanceof TLRPC.TL_messages_sendMedia) {
                        ((TLRPC.TL_messages_sendMedia) tLObject4).media = tL_inputMediaUploadedPhoto;
                    } else if (tLObject4 instanceof TL_ephemeral.TL_sendMessage) {
                        ((TL_ephemeral.TL_sendMessage) tLObject4).media = tL_inputMediaUploadedPhoto;
                    } else if (tLObject4 instanceof TLRPC.TL_messages_addPollAnswer) {
                        ((TLRPC.TL_messages_addPollAnswer) tLObject4).answer.input_media = tL_inputMediaUploadedPhoto;
                    } else {
                        ((TLRPC.TL_messages_editMessage) tLObject4).media = tL_inputMediaUploadedPhoto;
                    }
                    veaVar.M(tLObject4, heaVar.m, heaVar.f, heaVar, heaVar.K, null, heaVar.H);
                    break;
                } else {
                    heaVar.c();
                    break;
                }
            case 6:
                o4b o4bVar = (o4b) obj3;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList8 = o4bVar.l;
                int i7 = o4bVar.a;
                if (((int[]) obj2)[0] == o4bVar.m) {
                    o4bVar.i = false;
                    o4bVar.m = -1;
                    if (tLObject5 instanceof TL_stars.TL_payments_savedStarGifts) {
                        TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject5;
                        qh7 s1 = qh7.s1(i7);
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
                        qh7.s1(i7).d4(tL_payments_savedStarGifts.chats, false);
                        if (z) {
                            arrayList8.clear();
                        }
                        arrayList8.addAll(tL_payments_savedStarGifts.gifts);
                        o4bVar.k = tL_payments_savedStarGifts.next_offset;
                        o4bVar.n = tL_payments_savedStarGifts.count;
                        o4bVar.h = (tL_payments_savedStarGifts.flags & i) != 0 ? Boolean.valueOf(tL_payments_savedStarGifts.chat_notifications_enabled) : null;
                        o4bVar.j = arrayList8.size() > o4bVar.n || o4bVar.k == null;
                    } else {
                        i = 2;
                        o4bVar.j = true;
                    }
                    yt7 f = yt7.f(i7);
                    Object[] objArr = new Object[i];
                    objArr[0] = Long.valueOf(o4bVar.b);
                    objArr[1] = o4bVar;
                    f.k(yt7.J3, objArr);
                    break;
                }
                break;
            case 7:
                String str2 = (String) obj3;
                ImageReceiver imageReceiver = (ImageReceiver) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (z) {
                    str = uic.h(i2).d0;
                    if (str == null) {
                        yw6.d0(i2).E();
                        break;
                    }
                } else {
                    str = uic.h(i2).c0;
                    if (str == null) {
                        yw6.d0(i2).B();
                        break;
                    }
                }
                TLRPC.TL_messages_stickerSet q0 = yw6.d0(i2).q0(str);
                if (q0 == null) {
                    q0 = yw6.d0(i2).o0(str);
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
                    imageReceiver.h1 = new n59((Object) zArr, (byte) 16);
                    xnb f2 = sr3.f(document, svb.a7, 0.3f, null);
                    TLRPC.PhotoSize x = df4.x(document.thumbs, yt7.p2, true, null, true);
                    imageReceiver.M(0);
                    imageReceiver.Z(sr5.b(document), "160_160_nr", sr5.c(x, document), "160_160", f2, document.size, "tgs", q0, 1);
                    break;
                } else {
                    yw6.d0(i2).e1(str, false, q0 == null);
                    break;
                }
                break;
            default:
                String str3 = (String) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                f82 f82Var = (f82) obj;
                v3d[] v3dVarArr = v3d.f;
                v3d v3dVar = v3dVarArr[i2];
                if (v3dVar == null) {
                    v3dVar = new v3d(i2);
                    v3dVarArr[i2] = v3dVar;
                }
                v3dVar.d(str3, this.d, wallPaper.document, wallPaper, f82Var);
                break;
        }
    }

    public /* synthetic */ jm3(e37 e37Var, f37 f37Var, int i, d37 d37Var, boolean z) {
        this.a = (byte) 2;
        this.f = e37Var;
        this.c = f37Var;
        this.b = i;
        this.e = d37Var;
        this.d = z;
    }

    public /* synthetic */ jm3(qh7 qh7Var, TLRPC.Chat chat, boolean z, int i, zn1 zn1Var) {
        this.a = (byte) 3;
        this.f = qh7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = zn1Var;
    }

    public /* synthetic */ jm3(a48 a48Var, z78 z78Var, int i, boolean z, hu5 hu5Var) {
        this.a = (byte) 4;
        this.f = a48Var;
        this.c = z78Var;
        this.b = i;
        this.d = z;
        this.e = hu5Var;
    }

    public /* synthetic */ jm3(vea veaVar, TLObject tLObject, hea heaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = veaVar;
        this.e = tLObject;
        this.c = heaVar;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ jm3(o4b o4bVar, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 6;
        this.f = o4bVar;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public /* synthetic */ jm3(hhc hhcVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = hhcVar;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public /* synthetic */ jm3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 7;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
