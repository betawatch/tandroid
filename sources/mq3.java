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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ mq3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, z92 z92Var) {
        this.a = (byte) 8;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = z92Var;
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
                rq3 rq3Var = (rq3) obj3;
                sad sadVar = (sad) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList2 = rq3Var.Z;
                int i3 = rq3Var.T;
                if (i2 == rq3Var.j0 && TextUtils.equals(sadVar.q, rq3Var.k0)) {
                    rq3Var.f0 = false;
                    if (!z) {
                        arrayList2.clear();
                    }
                    if (tLObject instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                        at7.b0(i3).r1(messages_messages.users, messages_messages.chats, true, true);
                        kq7.w1(i3).q4(messages_messages.users, false);
                        kq7.w1(i3).j4(messages_messages.chats, false);
                        ArrayList<TLRPC.Message> arrayList3 = messages_messages.messages;
                        int size = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size) {
                            TLRPC.Message message = arrayList3.get(i4);
                            i4++;
                            vh7 vh7Var = new vh7(i3, message, false, true);
                            vh7Var.Y5(rq3Var.k0, true);
                            arrayList2.add(vh7Var);
                        }
                        rq3Var.h0 = messages_messages instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList2.size();
                        rq3Var.i0 = messages_messages.next_rate;
                    }
                    rq3Var.O(true);
                    break;
                }
                break;
            case 1:
                tq3 tq3Var = (tq3) obj3;
                sad sadVar2 = (sad) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList4 = tq3Var.V;
                int i5 = tq3Var.T;
                if (i2 == tq3Var.g0 && TextUtils.equals(sadVar2.q, tq3Var.h0)) {
                    tq3Var.c0 = false;
                    if (!z) {
                        arrayList4.clear();
                    }
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        at7.b0(i5).r1(messages_messages2.users, messages_messages2.chats, true, true);
                        kq7.w1(i5).q4(messages_messages2.users, false);
                        kq7.w1(i5).j4(messages_messages2.chats, false);
                        ArrayList<TLRPC.Message> arrayList5 = messages_messages2.messages;
                        int size2 = arrayList5.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            TLRPC.Message message2 = arrayList5.get(i6);
                            i6++;
                            vh7 vh7Var2 = new vh7(i5, message2, false, true);
                            vh7Var2.Y5(tq3Var.h0, true);
                            arrayList4.add(vh7Var2);
                        }
                        tq3Var.e0 = messages_messages2 instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList4.size();
                        tq3Var.f0 = messages_messages2.next_rate;
                    }
                    tq3Var.O(true);
                    break;
                }
                break;
            case 2:
                final sb7 sb7Var = (sb7) obj3;
                final rb7 rb7Var = (rb7) obj;
                sb7Var.j0((tb7) obj2, new rb7() { // from class: kb7
                    @Override // rb7
                    public final void a(z97 z97Var) {
                        rb7 rb7Var2 = rb7Var;
                        sb7 sb7Var2 = sb7.this;
                        ab7 ab7Var = sb7Var2.j;
                        ta7 ta7Var = sb7Var2.g;
                        int i7 = i2;
                        if (!ta7Var.c0(z97Var, i7)) {
                            if (i7 == 1) {
                                ab7Var.t();
                                if (ab7Var.t.s()) {
                                    return;
                                }
                                rmf.g("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                                return;
                            }
                            return;
                        }
                        wph wphVar = ab7Var.e;
                        ab7Var.q(z97Var);
                        wphVar.getClass();
                        try {
                            rb7Var2.a(z97Var);
                        } catch (RemoteException e) {
                            rmf.h("MediaSessionLegacyStub", "Exception in " + z97Var, e);
                        }
                        if (z) {
                            uw8 uw8Var = new uw8();
                            uw8Var.a.b(i7);
                            uw8Var.b();
                            ab7Var.n(z97Var);
                        }
                    }
                });
                break;
            case 3:
                kq7 kq7Var = (kq7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                final np1 np1Var = (np1) obj;
                LongSparseIntArray longSparseIntArray = kq7Var.x0;
                fv6 fv6Var = kq7Var.w0;
                ArrayList arrayList6 = (ArrayList) fv6Var.f(chat.id);
                fv6 fv6Var2 = kq7Var.y0;
                ArrayList arrayList7 = (ArrayList) fv6Var2.f(chat.id);
                if (z) {
                    if (arrayList6 != null) {
                        arrayList6.remove(Integer.valueOf(i2));
                        break;
                    }
                    fv6Var.e(chat.id);
                    if (chat.megagroup) {
                        if (arrayList7 != null) {
                            arrayList7.remove(Integer.valueOf(i2));
                            if (!arrayList7.isEmpty()) {
                            }
                        }
                        fv6Var2.e(chat.id);
                        break;
                    }
                } else {
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList();
                        fv6Var.k(chat.id, arrayList6);
                    }
                    if (!arrayList6.contains(Integer.valueOf(i2))) {
                        arrayList6.add(Integer.valueOf(i2));
                    }
                    if (kq7Var.v0.indexOfKey(chat.id) < 0) {
                        if (np1Var != null) {
                            an.h3(new Runnable() { // from class: ll7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    np1 np1Var2 = np1Var;
                                    switch (b3) {
                                        case 0:
                                            np1Var2.accept(Boolean.TRUE);
                                            break;
                                        default:
                                            np1Var2.accept(Boolean.FALSE);
                                            break;
                                    }
                                }
                            });
                        }
                        kq7Var.L0(chat.id, 3, 0L, null);
                    } else if (np1Var != null) {
                        final char c2 = c == true ? 1 : 0;
                        an.h3(new Runnable() { // from class: ll7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = c2;
                                np1 np1Var2 = np1Var;
                                switch (b3) {
                                    case 0:
                                        np1Var2.accept(Boolean.TRUE);
                                        break;
                                    default:
                                        np1Var2.accept(Boolean.FALSE);
                                        break;
                                }
                            }
                        });
                    }
                    if (chat.megagroup && !chat.monoforum) {
                        if (arrayList7 == null) {
                            arrayList7 = new ArrayList();
                            fv6Var2.k(chat.id, arrayList7);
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
                ce8 ce8Var = (ce8) obj3;
                e26 e26Var = (e26) obj;
                ce8Var.d((ai8) obj2, i2, z ? ce8Var.h : null);
                if (z) {
                    ce8Var.h = null;
                }
                if (e26Var != null) {
                    e26Var.run();
                    break;
                }
                break;
            case 5:
                wpa wpaVar = (wpa) obj3;
                TLObject tLObject3 = (TLObject) obj;
                ipa ipaVar = (ipa) obj2;
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject3;
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.live_photo = true;
                    tL_inputMediaUploadedPhoto.file = ipaVar.j;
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
                    TLMethod tLMethod = ipaVar.c;
                    if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                        ((TLRPC.TL_messages_sendMedia) tLMethod).media = tL_inputMediaUploadedPhoto;
                    } else if (tLMethod instanceof y1d) {
                        ((y1d) tLMethod).media = tL_inputMediaUploadedPhoto;
                    } else if (tLMethod instanceof m3d) {
                        ((m3d) tLMethod).answer.input_media = tL_inputMediaUploadedPhoto;
                    } else {
                        ((a5d) tLMethod).media = tL_inputMediaUploadedPhoto;
                    }
                    wpaVar.M(tLMethod, ipaVar.m, ipaVar.f, ipaVar, ipaVar.K, null, ipaVar.H);
                    break;
                } else {
                    ipaVar.c();
                    break;
                }
            case 6:
                jgb jgbVar = (jgb) obj3;
                TLObject tLObject4 = (TLObject) obj;
                ArrayList arrayList8 = jgbVar.l;
                int i7 = jgbVar.a;
                if (((int[]) obj2)[0] == jgbVar.m) {
                    jgbVar.i = false;
                    jgbVar.m = -1;
                    if (tLObject4 instanceof TL_stars.TL_payments_savedStarGifts) {
                        TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject4;
                        kq7 w1 = kq7.w1(i7);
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
                        w1.q4(arrayList9, false);
                        kq7.w1(i7).j4(tL_payments_savedStarGifts.chats, false);
                        if (z) {
                            arrayList8.clear();
                        }
                        arrayList8.addAll(tL_payments_savedStarGifts.gifts);
                        jgbVar.k = tL_payments_savedStarGifts.next_offset;
                        jgbVar.n = tL_payments_savedStarGifts.count;
                        jgbVar.h = (tL_payments_savedStarGifts.flags & i) != 0 ? Boolean.valueOf(tL_payments_savedStarGifts.chat_notifications_enabled) : null;
                        jgbVar.j = arrayList8.size() > jgbVar.n || jgbVar.k == null;
                    } else {
                        i = 2;
                        jgbVar.j = true;
                    }
                    e38 f = e38.f(i7);
                    Object[] objArr = new Object[i];
                    objArr[0] = Long.valueOf(jgbVar.b);
                    objArr[1] = jgbVar;
                    f.k(e38.M3, objArr);
                    break;
                }
                break;
            case 7:
                String str2 = (String) obj3;
                ImageReceiver imageReceiver = (ImageReceiver) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (z) {
                    str = mfe.h(i2).g0;
                    if (str == null) {
                        q57.e0(i2).F();
                        break;
                    }
                } else {
                    str = mfe.h(i2).f0;
                    if (str == null) {
                        q57.e0(i2).C();
                        break;
                    }
                }
                TLRPC.TL_messages_stickerSet r0 = q57.e0(i2).r0(str);
                if (r0 == null) {
                    r0 = q57.e0(i2).p0(str);
                }
                if (r0 != null) {
                    int i9 = 0;
                    while (true) {
                        if (i9 < r0.packs.size()) {
                            o9c o9cVar = r0.packs.get(i9);
                            if (!TextUtils.equals(o9cVar.emoticon, str2) || o9cVar.documents.isEmpty()) {
                                i9++;
                            } else {
                                long longValue = o9cVar.documents.get(0).longValue();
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
                    imageReceiver.k1 = new zl8(zArr, (byte) 24);
                    j0c f2 = bw3.f(document, ord.U6, 0.3f, null);
                    TLRPC.PhotoSize y = hk4.y(document.thumbs, e38.p2, true, null, true);
                    imageReceiver.L(0);
                    imageReceiver.Y(oz5.b(document), "160_160_nr", oz5.c(y, document), "160_160", f2, document.size, "tgs", r0, 1);
                    break;
                } else {
                    q57.e0(i2).f1(str, false, r0 == null);
                    break;
                }
                break;
            default:
                String str3 = (String) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                z92 z92Var = (z92) obj;
                r2f[] r2fVarArr = r2f.f;
                r2f r2fVar = r2fVarArr[i2];
                if (r2fVar == null) {
                    r2fVar = new r2f(i2);
                    r2fVarArr[i2] = r2fVar;
                }
                r2fVar.d(str3, this.d, wallPaper.document, wallPaper, z92Var);
                break;
        }
    }

    public /* synthetic */ mq3(sb7 sb7Var, tb7 tb7Var, int i, rb7 rb7Var, boolean z) {
        this.a = (byte) 2;
        this.f = sb7Var;
        this.c = tb7Var;
        this.b = i;
        this.e = rb7Var;
        this.d = z;
    }

    public /* synthetic */ mq3(kq7 kq7Var, TLRPC.Chat chat, boolean z, int i, np1 np1Var) {
        this.a = (byte) 3;
        this.f = kq7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = np1Var;
    }

    public /* synthetic */ mq3(ce8 ce8Var, ai8 ai8Var, int i, boolean z, e26 e26Var) {
        this.a = (byte) 4;
        this.f = ce8Var;
        this.c = ai8Var;
        this.b = i;
        this.d = z;
        this.e = e26Var;
    }

    public /* synthetic */ mq3(wpa wpaVar, TLObject tLObject, ipa ipaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = wpaVar;
        this.e = tLObject;
        this.c = ipaVar;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ mq3(jgb jgbVar, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 6;
        this.f = jgbVar;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public /* synthetic */ mq3(wde wdeVar, int i, sad sadVar, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = wdeVar;
        this.b = i;
        this.c = sadVar;
        this.d = z;
        this.e = tLObject;
    }

    public /* synthetic */ mq3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 7;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
