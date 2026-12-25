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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class rq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ rq3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, ea2 ea2Var) {
        this.a = (byte) 8;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = ea2Var;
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
                wq3 wq3Var = (wq3) obj3;
                TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal = (TLMethod_messages_searchGlobal) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList2 = wq3Var.Z;
                int i3 = wq3Var.T;
                if (i2 == wq3Var.j0 && TextUtils.equals(tLMethod_messages_searchGlobal.q, wq3Var.k0)) {
                    wq3Var.f0 = false;
                    if (!z) {
                        arrayList2.clear();
                    }
                    if (tLObject instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                        qs7.a0(i3).q1(messages_messages.users, messages_messages.chats, true, true);
                        cq7.w1(i3).p4(messages_messages.users, false);
                        cq7.w1(i3).i4(messages_messages.chats, false);
                        ArrayList<TLRPC.Message> arrayList3 = messages_messages.messages;
                        int size = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size) {
                            TLRPC.Message message = arrayList3.get(i4);
                            i4++;
                            qh7 qh7Var = new qh7(i3, message, false, true);
                            qh7Var.Y5(wq3Var.k0, true);
                            arrayList2.add(qh7Var);
                        }
                        wq3Var.h0 = messages_messages instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList2.size();
                        wq3Var.i0 = messages_messages.next_rate;
                    }
                    wq3Var.O(true);
                    break;
                }
                break;
            case 1:
                yq3 yq3Var = (yq3) obj3;
                TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal2 = (TLMethod_messages_searchGlobal) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList4 = yq3Var.V;
                int i5 = yq3Var.T;
                if (i2 == yq3Var.g0 && TextUtils.equals(tLMethod_messages_searchGlobal2.q, yq3Var.h0)) {
                    yq3Var.c0 = false;
                    if (!z) {
                        arrayList4.clear();
                    }
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        qs7.a0(i5).q1(messages_messages2.users, messages_messages2.chats, true, true);
                        cq7.w1(i5).p4(messages_messages2.users, false);
                        cq7.w1(i5).i4(messages_messages2.chats, false);
                        ArrayList<TLRPC.Message> arrayList5 = messages_messages2.messages;
                        int size2 = arrayList5.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            TLRPC.Message message2 = arrayList5.get(i6);
                            i6++;
                            qh7 qh7Var2 = new qh7(i5, message2, false, true);
                            qh7Var2.Y5(yq3Var.h0, true);
                            arrayList4.add(qh7Var2);
                        }
                        yq3Var.e0 = messages_messages2 instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList4.size();
                        yq3Var.f0 = messages_messages2.next_rate;
                    }
                    yq3Var.O(true);
                    break;
                }
                break;
            case 2:
                final lb7 lb7Var = (lb7) obj3;
                final kb7 kb7Var = (kb7) obj;
                lb7Var.j0((mb7) obj2, new kb7() { // from class: db7
                    @Override // kb7
                    public final void a(s97 s97Var) {
                        kb7 kb7Var2 = kb7Var;
                        lb7 lb7Var2 = lb7.this;
                        ta7 ta7Var = lb7Var2.j;
                        ma7 ma7Var = lb7Var2.g;
                        int i7 = i2;
                        if (!ma7Var.e0(s97Var, i7)) {
                            if (i7 == 1) {
                                ta7Var.t();
                                if (ta7Var.t.s()) {
                                    return;
                                }
                                b2e.g("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                                return;
                            }
                            return;
                        }
                        h5g h5gVar = ta7Var.e;
                        ta7Var.q(s97Var);
                        h5gVar.getClass();
                        try {
                            kb7Var2.a(s97Var);
                        } catch (RemoteException e) {
                            b2e.h("MediaSessionLegacyStub", "Exception in " + s97Var, e);
                        }
                        if (z) {
                            zv8 zv8Var = new zv8();
                            zv8Var.a.b(i7);
                            zv8Var.b();
                            ta7Var.n(s97Var);
                        }
                    }
                });
                break;
            case 3:
                cq7 cq7Var = (cq7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                final rp1 rp1Var = (rp1) obj;
                LongSparseIntArray longSparseIntArray = cq7Var.x0;
                jv6 jv6Var = cq7Var.w0;
                ArrayList arrayList6 = (ArrayList) jv6Var.f(chat.id);
                jv6 jv6Var2 = cq7Var.y0;
                ArrayList arrayList7 = (ArrayList) jv6Var2.f(chat.id);
                if (z) {
                    if (arrayList6 != null) {
                        arrayList6.remove(Integer.valueOf(i2));
                        break;
                    }
                    jv6Var.e(chat.id);
                    if (chat.megagroup) {
                        if (arrayList7 != null) {
                            arrayList7.remove(Integer.valueOf(i2));
                            if (!arrayList7.isEmpty()) {
                            }
                        }
                        jv6Var2.e(chat.id);
                        break;
                    }
                } else {
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList();
                        jv6Var.k(chat.id, arrayList6);
                    }
                    if (!arrayList6.contains(Integer.valueOf(i2))) {
                        arrayList6.add(Integer.valueOf(i2));
                    }
                    if (cq7Var.v0.indexOfKey(chat.id) < 0) {
                        if (rp1Var != null) {
                            cn.g3(new Runnable() { // from class: vo7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    rp1 rp1Var2 = rp1Var;
                                    switch (b3) {
                                        case 0:
                                            rp1Var2.accept(Boolean.TRUE);
                                            break;
                                        default:
                                            rp1Var2.accept(Boolean.FALSE);
                                            break;
                                    }
                                }
                            });
                        }
                        cq7Var.L0(chat.id, 3, 0L, null);
                    } else if (rp1Var != null) {
                        final char c2 = c == true ? 1 : 0;
                        cn.g3(new Runnable() { // from class: vo7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = c2;
                                rp1 rp1Var2 = rp1Var;
                                switch (b3) {
                                    case 0:
                                        rp1Var2.accept(Boolean.TRUE);
                                        break;
                                    default:
                                        rp1Var2.accept(Boolean.FALSE);
                                        break;
                                }
                            }
                        });
                    }
                    if (chat.megagroup && !chat.monoforum) {
                        if (arrayList7 == null) {
                            arrayList7 = new ArrayList();
                            jv6Var2.k(chat.id, arrayList7);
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
                hd8 hd8Var = (hd8) obj3;
                i26 i26Var = (i26) obj;
                hd8Var.d((fh8) obj2, i2, z ? hd8Var.h : null);
                if (z) {
                    hd8Var.h = null;
                }
                if (i26Var != null) {
                    i26Var.run();
                    break;
                }
                break;
            case 5:
                epa epaVar = (epa) obj3;
                TLObject tLObject3 = (TLObject) obj;
                qoa qoaVar = (qoa) obj2;
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject3;
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.live_photo = true;
                    tL_inputMediaUploadedPhoto.file = qoaVar.j;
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
                    TLMethod tLMethod = qoaVar.c;
                    if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                        ((TLRPC.TL_messages_sendMedia) tLMethod).media = tL_inputMediaUploadedPhoto;
                    } else if (tLMethod instanceof TLMethod_ephemeral_sendMessage) {
                        ((TLMethod_ephemeral_sendMessage) tLMethod).media = tL_inputMediaUploadedPhoto;
                    } else if (tLMethod instanceof TLMethod_messages_addPollAnswer) {
                        ((TLMethod_messages_addPollAnswer) tLMethod).answer.input_media = tL_inputMediaUploadedPhoto;
                    } else {
                        ((TLMethod_messages_editMessage) tLMethod).media = tL_inputMediaUploadedPhoto;
                    }
                    epaVar.M(tLMethod, qoaVar.m, qoaVar.f, qoaVar, qoaVar.K, null, qoaVar.H);
                    break;
                } else {
                    qoaVar.c();
                    break;
                }
            case 6:
                qfb qfbVar = (qfb) obj3;
                TLObject tLObject4 = (TLObject) obj;
                ArrayList arrayList8 = qfbVar.l;
                int i7 = qfbVar.a;
                if (((int[]) obj2)[0] == qfbVar.m) {
                    qfbVar.i = false;
                    qfbVar.m = -1;
                    if (tLObject4 instanceof TL_stars.TL_payments_savedStarGifts) {
                        TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject4;
                        cq7 w1 = cq7.w1(i7);
                        ArrayList<TLRPC.User> arrayList9 = tL_payments_savedStarGifts.users;
                        if (arrayList9 == null || (i2 != -1 && i2 == w1.E4)) {
                            i = 2;
                        } else {
                            long e = w1.getUserConfig().e();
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
                        w1.p4(arrayList9, false);
                        cq7.w1(i7).i4(tL_payments_savedStarGifts.chats, false);
                        if (z) {
                            arrayList8.clear();
                        }
                        arrayList8.addAll(tL_payments_savedStarGifts.gifts);
                        qfbVar.k = tL_payments_savedStarGifts.next_offset;
                        qfbVar.n = tL_payments_savedStarGifts.count;
                        qfbVar.h = (tL_payments_savedStarGifts.flags & i) != 0 ? Boolean.valueOf(tL_payments_savedStarGifts.chat_notifications_enabled) : null;
                        qfbVar.j = arrayList8.size() > qfbVar.n || qfbVar.k == null;
                    } else {
                        i = 2;
                        qfbVar.j = true;
                    }
                    v28 f = v28.f(i7);
                    Object[] objArr = new Object[i];
                    objArr[0] = Long.valueOf(qfbVar.b);
                    objArr[1] = qfbVar;
                    f.k(v28.M3, objArr);
                    break;
                }
                break;
            case 7:
                String str2 = (String) obj3;
                ImageReceiver imageReceiver = (ImageReceiver) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (z) {
                    str = yuc.h(i2).g0;
                    if (str == null) {
                        i57.e0(i2).F();
                        break;
                    }
                } else {
                    str = yuc.h(i2).f0;
                    if (str == null) {
                        i57.e0(i2).C();
                        break;
                    }
                }
                TLRPC.TL_messages_stickerSet r0 = i57.e0(i2).r0(str);
                if (r0 == null) {
                    r0 = i57.e0(i2).p0(str);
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
                    imageReceiver.y0 = true;
                    imageReceiver.k1 = new r29((Object) zArr, (byte) 17);
                    jzb f2 = fw3.f(document, d7c.U6, 0.3f, null);
                    TLRPC.PhotoSize y = mk4.y(document.thumbs, v28.p2, true, null, true);
                    imageReceiver.L(0);
                    imageReceiver.Y(tz5.b(document), "160_160_nr", tz5.c(y, document), "160_160", f2, document.size, "tgs", r0, 1);
                    break;
                } else {
                    i57.e0(i2).f1(str, false, r0 == null);
                    break;
                }
                break;
            default:
                String str3 = (String) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                ea2 ea2Var = (ea2) obj;
                aid[] aidVarArr = aid.f;
                aid aidVar = aidVarArr[i2];
                if (aidVar == null) {
                    aidVar = new aid(i2);
                    aidVarArr[i2] = aidVar;
                }
                aidVar.d(str3, this.d, wallPaper.document, wallPaper, ea2Var);
                break;
        }
    }

    public /* synthetic */ rq3(lb7 lb7Var, mb7 mb7Var, int i, kb7 kb7Var, boolean z) {
        this.a = (byte) 2;
        this.f = lb7Var;
        this.c = mb7Var;
        this.b = i;
        this.e = kb7Var;
        this.d = z;
    }

    public /* synthetic */ rq3(cq7 cq7Var, TLRPC.Chat chat, boolean z, int i, rp1 rp1Var) {
        this.a = (byte) 3;
        this.f = cq7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = rp1Var;
    }

    public /* synthetic */ rq3(hd8 hd8Var, fh8 fh8Var, int i, boolean z, i26 i26Var) {
        this.a = (byte) 4;
        this.f = hd8Var;
        this.c = fh8Var;
        this.b = i;
        this.d = z;
        this.e = i26Var;
    }

    public /* synthetic */ rq3(epa epaVar, TLObject tLObject, qoa qoaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = epaVar;
        this.e = tLObject;
        this.c = qoaVar;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ rq3(qfb qfbVar, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 6;
        this.f = qfbVar;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public /* synthetic */ rq3(jtc jtcVar, int i, TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = jtcVar;
        this.b = i;
        this.c = tLMethod_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public /* synthetic */ rq3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 7;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
