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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class np3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ np3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, j92 j92Var) {
        this.a = (byte) 8;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = j92Var;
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
                tp3 tp3Var = (tp3) obj3;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList2 = tp3Var.Z;
                int i3 = tp3Var.T;
                if (i2 == tp3Var.j0 && TextUtils.equals(tL_messages_searchGlobal.q, tp3Var.k0)) {
                    tp3Var.f0 = false;
                    if (!z) {
                        arrayList2.clear();
                    }
                    if (tLObject instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                        sr7.a0(i3).q1(messages_messages.users, messages_messages.chats, true, true);
                        ep7.s1(i3).k4(messages_messages.users, false);
                        ep7.s1(i3).d4(messages_messages.chats, false);
                        ArrayList<TLRPC.Message> arrayList3 = messages_messages.messages;
                        int size = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size) {
                            TLRPC.Message message = arrayList3.get(i4);
                            i4++;
                            ug7 ug7Var = new ug7(i3, message, false, true);
                            ug7Var.R5(tp3Var.k0, true);
                            arrayList2.add(ug7Var);
                        }
                        tp3Var.h0 = messages_messages instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList2.size();
                        tp3Var.i0 = messages_messages.next_rate;
                    }
                    tp3Var.O(true);
                    break;
                }
                break;
            case 1:
                vp3 vp3Var = (vp3) obj3;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = (TLRPC.TL_messages_searchGlobal) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList4 = vp3Var.V;
                int i5 = vp3Var.T;
                if (i2 == vp3Var.g0 && TextUtils.equals(tL_messages_searchGlobal2.q, vp3Var.h0)) {
                    vp3Var.c0 = false;
                    if (!z) {
                        arrayList4.clear();
                    }
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        sr7.a0(i5).q1(messages_messages2.users, messages_messages2.chats, true, true);
                        ep7.s1(i5).k4(messages_messages2.users, false);
                        ep7.s1(i5).d4(messages_messages2.chats, false);
                        ArrayList<TLRPC.Message> arrayList5 = messages_messages2.messages;
                        int size2 = arrayList5.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            TLRPC.Message message2 = arrayList5.get(i6);
                            i6++;
                            ug7 ug7Var2 = new ug7(i5, message2, false, true);
                            ug7Var2.R5(vp3Var.h0, true);
                            arrayList4.add(ug7Var2);
                        }
                        vp3Var.e0 = messages_messages2 instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList4.size();
                        vp3Var.f0 = messages_messages2.next_rate;
                    }
                    vp3Var.O(true);
                    break;
                }
                break;
            case 2:
                final na7 na7Var = (na7) obj3;
                final ma7 ma7Var = (ma7) obj;
                na7Var.j0((oa7) obj2, new ma7() { // from class: ga7
                    @Override // ma7
                    public final void a(v87 v87Var) {
                        ma7 ma7Var2 = ma7Var;
                        na7 na7Var2 = na7.this;
                        w97 w97Var = na7Var2.j;
                        p97 p97Var = na7Var2.g;
                        int i7 = i2;
                        if (!p97Var.d0(v87Var, i7)) {
                            if (i7 == 1) {
                                w97Var.t();
                                if (w97Var.t.s()) {
                                    return;
                                }
                                v0e.g("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                                return;
                            }
                            return;
                        }
                        e4g e4gVar = w97Var.e;
                        w97Var.q(v87Var);
                        e4gVar.getClass();
                        try {
                            ma7Var2.a(v87Var);
                        } catch (RemoteException e) {
                            v0e.h("MediaSessionLegacyStub", "Exception in " + v87Var, e);
                        }
                        if (z) {
                            mv8 mv8Var = new mv8();
                            mv8Var.a.b(i7);
                            mv8Var.b();
                            w97Var.n(v87Var);
                        }
                    }
                });
                break;
            case 3:
                ep7 ep7Var = (ep7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                final vo1 vo1Var = (vo1) obj;
                LongSparseIntArray longSparseIntArray = ep7Var.x0;
                cu6 cu6Var = ep7Var.w0;
                ArrayList arrayList6 = (ArrayList) cu6Var.f(chat.id);
                cu6 cu6Var2 = ep7Var.y0;
                ArrayList arrayList7 = (ArrayList) cu6Var2.f(chat.id);
                if (z) {
                    if (arrayList6 != null) {
                        arrayList6.remove(Integer.valueOf(i2));
                        break;
                    }
                    cu6Var.e(chat.id);
                    if (chat.megagroup) {
                        if (arrayList7 != null) {
                            arrayList7.remove(Integer.valueOf(i2));
                            if (!arrayList7.isEmpty()) {
                            }
                        }
                        cu6Var2.e(chat.id);
                        break;
                    }
                } else {
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList();
                        cu6Var.k(chat.id, arrayList6);
                    }
                    if (!arrayList6.contains(Integer.valueOf(i2))) {
                        arrayList6.add(Integer.valueOf(i2));
                    }
                    if (ep7Var.v0.indexOfKey(chat.id) < 0) {
                        if (vo1Var != null) {
                            cm.f3(new Runnable() { // from class: xn7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    vo1 vo1Var2 = vo1Var;
                                    switch (b3) {
                                        case 0:
                                            vo1Var2.accept(Boolean.TRUE);
                                            break;
                                        default:
                                            vo1Var2.accept(Boolean.FALSE);
                                            break;
                                    }
                                }
                            });
                        }
                        ep7Var.J0(chat.id, 3, 0L, null);
                    } else if (vo1Var != null) {
                        final char c2 = c == true ? 1 : 0;
                        cm.f3(new Runnable() { // from class: xn7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = c2;
                                vo1 vo1Var2 = vo1Var;
                                switch (b3) {
                                    case 0:
                                        vo1Var2.accept(Boolean.TRUE);
                                        break;
                                    default:
                                        vo1Var2.accept(Boolean.FALSE);
                                        break;
                                }
                            }
                        });
                    }
                    if (chat.megagroup && !chat.monoforum) {
                        if (arrayList7 == null) {
                            arrayList7 = new ArrayList();
                            cu6Var2.k(chat.id, arrayList7);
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
                sc8 sc8Var = (sc8) obj3;
                f16 f16Var = (f16) obj;
                sc8Var.d((tg8) obj2, i2, z ? sc8Var.h : null);
                if (z) {
                    sc8Var.h = null;
                }
                if (f16Var != null) {
                    f16Var.run();
                    break;
                }
                break;
            case 5:
                noa noaVar = (noa) obj3;
                TLObject tLObject3 = (TLObject) obj;
                zna znaVar = (zna) obj2;
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject3;
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.live_photo = true;
                    tL_inputMediaUploadedPhoto.file = znaVar.j;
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
                    TLObject tLObject4 = znaVar.c;
                    if (tLObject4 instanceof TLRPC.TL_messages_sendMedia) {
                        ((TLRPC.TL_messages_sendMedia) tLObject4).media = tL_inputMediaUploadedPhoto;
                    } else if (tLObject4 instanceof TL_ephemeral.TL_sendMessage) {
                        ((TL_ephemeral.TL_sendMessage) tLObject4).media = tL_inputMediaUploadedPhoto;
                    } else if (tLObject4 instanceof TLRPC.TL_messages_addPollAnswer) {
                        ((TLRPC.TL_messages_addPollAnswer) tLObject4).answer.input_media = tL_inputMediaUploadedPhoto;
                    } else {
                        ((TLRPC.TL_messages_editMessage) tLObject4).media = tL_inputMediaUploadedPhoto;
                    }
                    noaVar.M(tLObject4, znaVar.m, znaVar.f, znaVar, znaVar.K, null, znaVar.H);
                    break;
                } else {
                    znaVar.c();
                    break;
                }
            case 6:
                reb rebVar = (reb) obj3;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList8 = rebVar.l;
                int i7 = rebVar.a;
                if (((int[]) obj2)[0] == rebVar.m) {
                    rebVar.i = false;
                    rebVar.m = -1;
                    if (tLObject5 instanceof TL_stars.TL_payments_savedStarGifts) {
                        TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject5;
                        ep7 s1 = ep7.s1(i7);
                        ArrayList<TLRPC.User> arrayList9 = tL_payments_savedStarGifts.users;
                        if (arrayList9 == null || (i2 != -1 && i2 == s1.D4)) {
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
                        ep7.s1(i7).d4(tL_payments_savedStarGifts.chats, false);
                        if (z) {
                            arrayList8.clear();
                        }
                        arrayList8.addAll(tL_payments_savedStarGifts.gifts);
                        rebVar.k = tL_payments_savedStarGifts.next_offset;
                        rebVar.n = tL_payments_savedStarGifts.count;
                        rebVar.h = (tL_payments_savedStarGifts.flags & i) != 0 ? Boolean.valueOf(tL_payments_savedStarGifts.chat_notifications_enabled) : null;
                        rebVar.j = arrayList8.size() > rebVar.n || rebVar.k == null;
                    } else {
                        i = 2;
                        rebVar.j = true;
                    }
                    v18 f = v18.f(i7);
                    Object[] objArr = new Object[i];
                    objArr[0] = Long.valueOf(rebVar.b);
                    objArr[1] = rebVar;
                    f.k(v18.J3, objArr);
                    break;
                }
                break;
            case 7:
                String str2 = (String) obj3;
                ImageReceiver imageReceiver = (ImageReceiver) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (z) {
                    str = ztc.h(i2).g0;
                    if (str == null) {
                        l47.d0(i2).E();
                        break;
                    }
                } else {
                    str = ztc.h(i2).f0;
                    if (str == null) {
                        l47.d0(i2).B();
                        break;
                    }
                }
                TLRPC.TL_messages_stickerSet q0 = l47.d0(i2).q0(str);
                if (q0 == null) {
                    q0 = l47.d0(i2).o0(str);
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
                    imageReceiver.y0 = true;
                    imageReceiver.k1 = new d99((Object) zArr, (byte) 14);
                    oyb f2 = av3.f(document, j6c.U6, 0.3f, null);
                    TLRPC.PhotoSize x = kj4.x(document.thumbs, v18.p2, true, null, true);
                    imageReceiver.L(0);
                    imageReceiver.Y(qy5.b(document), "160_160_nr", qy5.c(x, document), "160_160", f2, document.size, "tgs", q0, 1);
                    break;
                } else {
                    l47.d0(i2).e1(str, false, q0 == null);
                    break;
                }
                break;
            default:
                String str3 = (String) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                j92 j92Var = (j92) obj;
                vgd[] vgdVarArr = vgd.f;
                vgd vgdVar = vgdVarArr[i2];
                if (vgdVar == null) {
                    vgdVar = new vgd(i2);
                    vgdVarArr[i2] = vgdVar;
                }
                vgdVar.d(str3, this.d, wallPaper.document, wallPaper, j92Var);
                break;
        }
    }

    public /* synthetic */ np3(na7 na7Var, oa7 oa7Var, int i, ma7 ma7Var, boolean z) {
        this.a = (byte) 2;
        this.f = na7Var;
        this.c = oa7Var;
        this.b = i;
        this.e = ma7Var;
        this.d = z;
    }

    public /* synthetic */ np3(ep7 ep7Var, TLRPC.Chat chat, boolean z, int i, vo1 vo1Var) {
        this.a = (byte) 3;
        this.f = ep7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = vo1Var;
    }

    public /* synthetic */ np3(sc8 sc8Var, tg8 tg8Var, int i, boolean z, f16 f16Var) {
        this.a = (byte) 4;
        this.f = sc8Var;
        this.c = tg8Var;
        this.b = i;
        this.d = z;
        this.e = f16Var;
    }

    public /* synthetic */ np3(noa noaVar, TLObject tLObject, zna znaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = noaVar;
        this.e = tLObject;
        this.c = znaVar;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ np3(reb rebVar, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 6;
        this.f = rebVar;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public /* synthetic */ np3(ksc kscVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = kscVar;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public /* synthetic */ np3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 7;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
