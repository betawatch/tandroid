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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tq3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, ga2 ga2Var) {
        this.a = (byte) 8;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = ga2Var;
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
                yq3 yq3Var = (yq3) obj3;
                TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal = (TLMethod_messages_searchGlobal) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList2 = yq3Var.Z;
                int i3 = yq3Var.T;
                if (i2 == yq3Var.j0 && TextUtils.equals(tLMethod_messages_searchGlobal.q, yq3Var.k0)) {
                    yq3Var.f0 = false;
                    if (!z) {
                        arrayList2.clear();
                    }
                    if (tLObject instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                        et7.a0(i3).q1(messages_messages.users, messages_messages.chats, true, true);
                        pq7.v1(i3).o4(messages_messages.users, false);
                        pq7.v1(i3).h4(messages_messages.chats, false);
                        ArrayList<TLRPC.Message> arrayList3 = messages_messages.messages;
                        int size = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size) {
                            TLRPC.Message message = arrayList3.get(i4);
                            i4++;
                            fi7 fi7Var = new fi7(i3, message, false, true);
                            fi7Var.Y5(yq3Var.k0, true);
                            arrayList2.add(fi7Var);
                        }
                        yq3Var.h0 = messages_messages instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList2.size();
                        yq3Var.i0 = messages_messages.next_rate;
                    }
                    yq3Var.O(true);
                    break;
                }
                break;
            case 1:
                ar3 ar3Var = (ar3) obj3;
                TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal2 = (TLMethod_messages_searchGlobal) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList4 = ar3Var.V;
                int i5 = ar3Var.T;
                if (i2 == ar3Var.g0 && TextUtils.equals(tLMethod_messages_searchGlobal2.q, ar3Var.h0)) {
                    ar3Var.c0 = false;
                    if (!z) {
                        arrayList4.clear();
                    }
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        et7.a0(i5).q1(messages_messages2.users, messages_messages2.chats, true, true);
                        pq7.v1(i5).o4(messages_messages2.users, false);
                        pq7.v1(i5).h4(messages_messages2.chats, false);
                        ArrayList<TLRPC.Message> arrayList5 = messages_messages2.messages;
                        int size2 = arrayList5.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            TLRPC.Message message2 = arrayList5.get(i6);
                            i6++;
                            fi7 fi7Var2 = new fi7(i5, message2, false, true);
                            fi7Var2.Y5(ar3Var.h0, true);
                            arrayList4.add(fi7Var2);
                        }
                        ar3Var.e0 = messages_messages2 instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList4.size();
                        ar3Var.f0 = messages_messages2.next_rate;
                    }
                    ar3Var.O(true);
                    break;
                }
                break;
            case 2:
                final ac7 ac7Var = (ac7) obj3;
                final zb7 zb7Var = (zb7) obj;
                ac7Var.j0((bc7) obj2, new zb7() { // from class: sb7
                    @Override // zb7
                    public final void a(ha7 ha7Var) {
                        zb7 zb7Var2 = zb7Var;
                        ac7 ac7Var2 = ac7.this;
                        ib7 ib7Var = ac7Var2.j;
                        bb7 bb7Var = ac7Var2.g;
                        int i7 = i2;
                        if (!bb7Var.e0(ha7Var, i7)) {
                            if (i7 == 1) {
                                ib7Var.t();
                                if (ib7Var.t.s()) {
                                    return;
                                }
                                j3e.g("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                                return;
                            }
                            return;
                        }
                        q6g q6gVar = ib7Var.e;
                        ib7Var.q(ha7Var);
                        q6gVar.getClass();
                        try {
                            zb7Var2.a(ha7Var);
                        } catch (RemoteException e) {
                            j3e.h("MediaSessionLegacyStub", "Exception in " + ha7Var, e);
                        }
                        if (z) {
                            zw8 zw8Var = new zw8();
                            zw8Var.a.b(i7);
                            zw8Var.b();
                            ib7Var.n(ha7Var);
                        }
                    }
                });
                break;
            case 3:
                pq7 pq7Var = (pq7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                final tp1 tp1Var = (tp1) obj;
                LongSparseIntArray longSparseIntArray = pq7Var.x0;
                mv6 mv6Var = pq7Var.w0;
                ArrayList arrayList6 = (ArrayList) mv6Var.f(chat.id);
                mv6 mv6Var2 = pq7Var.y0;
                ArrayList arrayList7 = (ArrayList) mv6Var2.f(chat.id);
                if (z) {
                    if (arrayList6 != null) {
                        arrayList6.remove(Integer.valueOf(i2));
                        break;
                    }
                    mv6Var.e(chat.id);
                    if (chat.megagroup) {
                        if (arrayList7 != null) {
                            arrayList7.remove(Integer.valueOf(i2));
                            if (!arrayList7.isEmpty()) {
                            }
                        }
                        mv6Var2.e(chat.id);
                        break;
                    }
                } else {
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList();
                        mv6Var.k(chat.id, arrayList6);
                    }
                    if (!arrayList6.contains(Integer.valueOf(i2))) {
                        arrayList6.add(Integer.valueOf(i2));
                    }
                    if (pq7Var.v0.indexOfKey(chat.id) < 0) {
                        if (tp1Var != null) {
                            cn.g3(new Runnable() { // from class: ip7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    tp1 tp1Var2 = tp1Var;
                                    switch (b3) {
                                        case 0:
                                            tp1Var2.accept(Boolean.TRUE);
                                            break;
                                        default:
                                            tp1Var2.accept(Boolean.FALSE);
                                            break;
                                    }
                                }
                            });
                        }
                        pq7Var.K0(chat.id, 3, 0L, null);
                    } else if (tp1Var != null) {
                        final char c2 = c == true ? 1 : 0;
                        cn.g3(new Runnable() { // from class: ip7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = c2;
                                tp1 tp1Var2 = tp1Var;
                                switch (b3) {
                                    case 0:
                                        tp1Var2.accept(Boolean.TRUE);
                                        break;
                                    default:
                                        tp1Var2.accept(Boolean.FALSE);
                                        break;
                                }
                            }
                        });
                    }
                    if (chat.megagroup && !chat.monoforum) {
                        if (arrayList7 == null) {
                            arrayList7 = new ArrayList();
                            mv6Var2.k(chat.id, arrayList7);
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
                he8 he8Var = (he8) obj3;
                m26 m26Var = (m26) obj;
                he8Var.d((fi8) obj2, i2, z ? he8Var.h : null);
                if (z) {
                    he8Var.h = null;
                }
                if (m26Var != null) {
                    m26Var.run();
                    break;
                }
                break;
            case 5:
                eqa eqaVar = (eqa) obj3;
                TLObject tLObject3 = (TLObject) obj;
                qpa qpaVar = (qpa) obj2;
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject3;
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.live_photo = true;
                    tL_inputMediaUploadedPhoto.file = qpaVar.j;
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
                    TLMethod tLMethod = qpaVar.c;
                    if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                        ((TLRPC.TL_messages_sendMedia) tLMethod).media = tL_inputMediaUploadedPhoto;
                    } else if (tLMethod instanceof TLMethod_ephemeral_sendMessage) {
                        ((TLMethod_ephemeral_sendMessage) tLMethod).media = tL_inputMediaUploadedPhoto;
                    } else if (tLMethod instanceof TLMethod_messages_addPollAnswer) {
                        ((TLMethod_messages_addPollAnswer) tLMethod).answer.input_media = tL_inputMediaUploadedPhoto;
                    } else {
                        ((TLMethod_messages_editMessage) tLMethod).media = tL_inputMediaUploadedPhoto;
                    }
                    eqaVar.M(tLMethod, qpaVar.m, qpaVar.f, qpaVar, qpaVar.K, null, qpaVar.H);
                    break;
                } else {
                    qpaVar.c();
                    break;
                }
            case 6:
                pgb pgbVar = (pgb) obj3;
                TLObject tLObject4 = (TLObject) obj;
                ArrayList arrayList8 = pgbVar.l;
                int i7 = pgbVar.a;
                if (((int[]) obj2)[0] == pgbVar.m) {
                    pgbVar.i = false;
                    pgbVar.m = -1;
                    if (tLObject4 instanceof TL_stars.TL_payments_savedStarGifts) {
                        TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject4;
                        pq7 v1 = pq7.v1(i7);
                        ArrayList<TLRPC.User> arrayList9 = tL_payments_savedStarGifts.users;
                        if (arrayList9 == null || (i2 != -1 && i2 == v1.E4)) {
                            i = 2;
                        } else {
                            long e = v1.getUserConfig().e();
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
                        v1.o4(arrayList9, false);
                        pq7.v1(i7).h4(tL_payments_savedStarGifts.chats, false);
                        if (z) {
                            arrayList8.clear();
                        }
                        arrayList8.addAll(tL_payments_savedStarGifts.gifts);
                        pgbVar.k = tL_payments_savedStarGifts.next_offset;
                        pgbVar.n = tL_payments_savedStarGifts.count;
                        pgbVar.h = (tL_payments_savedStarGifts.flags & i) != 0 ? Boolean.valueOf(tL_payments_savedStarGifts.chat_notifications_enabled) : null;
                        pgbVar.j = arrayList8.size() > pgbVar.n || pgbVar.k == null;
                    } else {
                        i = 2;
                        pgbVar.j = true;
                    }
                    j38 f = j38.f(i7);
                    Object[] objArr = new Object[i];
                    objArr[0] = Long.valueOf(pgbVar.b);
                    objArr[1] = pgbVar;
                    f.k(j38.M3, objArr);
                    break;
                }
                break;
            case 7:
                String str2 = (String) obj3;
                ImageReceiver imageReceiver = (ImageReceiver) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (z) {
                    str = hwc.h(i2).g0;
                    if (str == null) {
                        x57.e0(i2).F();
                        break;
                    }
                } else {
                    str = hwc.h(i2).f0;
                    if (str == null) {
                        x57.e0(i2).C();
                        break;
                    }
                }
                TLRPC.TL_messages_stickerSet r0 = x57.e0(i2).r0(str);
                if (r0 == null) {
                    r0 = x57.e0(i2).p0(str);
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
                    imageReceiver.k1 = new r39((Object) zArr, (byte) 17);
                    q0c f2 = hw3.f(document, l8c.U6, 0.3f, null);
                    TLRPC.PhotoSize y = ok4.y(document.thumbs, j38.p2, true, null, true);
                    imageReceiver.L(0);
                    imageReceiver.Y(xz5.b(document), "160_160_nr", xz5.c(y, document), "160_160", f2, document.size, "tgs", r0, 1);
                    break;
                } else {
                    x57.e0(i2).f1(str, false, r0 == null);
                    break;
                }
                break;
            default:
                String str3 = (String) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                ga2 ga2Var = (ga2) obj;
                kjd[] kjdVarArr = kjd.f;
                kjd kjdVar = kjdVarArr[i2];
                if (kjdVar == null) {
                    kjdVar = new kjd(i2);
                    kjdVarArr[i2] = kjdVar;
                }
                kjdVar.d(str3, this.d, wallPaper.document, wallPaper, ga2Var);
                break;
        }
    }

    public /* synthetic */ tq3(ac7 ac7Var, bc7 bc7Var, int i, zb7 zb7Var, boolean z) {
        this.a = (byte) 2;
        this.f = ac7Var;
        this.c = bc7Var;
        this.b = i;
        this.e = zb7Var;
        this.d = z;
    }

    public /* synthetic */ tq3(pq7 pq7Var, TLRPC.Chat chat, boolean z, int i, tp1 tp1Var) {
        this.a = (byte) 3;
        this.f = pq7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = tp1Var;
    }

    public /* synthetic */ tq3(he8 he8Var, fi8 fi8Var, int i, boolean z, m26 m26Var) {
        this.a = (byte) 4;
        this.f = he8Var;
        this.c = fi8Var;
        this.b = i;
        this.d = z;
        this.e = m26Var;
    }

    public /* synthetic */ tq3(eqa eqaVar, TLObject tLObject, qpa qpaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = eqaVar;
        this.e = tLObject;
        this.c = qpaVar;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ tq3(pgb pgbVar, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 6;
        this.f = pgbVar;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public /* synthetic */ tq3(suc sucVar, int i, TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = sucVar;
        this.b = i;
        this.c = tLMethod_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public /* synthetic */ tq3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 7;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
