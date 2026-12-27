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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ lq3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, y92 y92Var) {
        this.a = (byte) 8;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = y92Var;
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
                qq3 qq3Var = (qq3) obj3;
                i9d i9dVar = (i9d) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList2 = qq3Var.Z;
                int i3 = qq3Var.T;
                if (i2 == qq3Var.j0 && TextUtils.equals(i9dVar.q, qq3Var.k0)) {
                    qq3Var.f0 = false;
                    if (!z) {
                        arrayList2.clear();
                    }
                    if (tLObject instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                        ms7.b0(i3).r1(messages_messages.users, messages_messages.chats, true, true);
                        wp7.w1(i3).q4(messages_messages.users, false);
                        wp7.w1(i3).j4(messages_messages.chats, false);
                        ArrayList<TLRPC.Message> arrayList3 = messages_messages.messages;
                        int size = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size) {
                            TLRPC.Message message = arrayList3.get(i4);
                            i4++;
                            hh7 hh7Var = new hh7(i3, message, false, true);
                            hh7Var.Y5(qq3Var.k0, true);
                            arrayList2.add(hh7Var);
                        }
                        qq3Var.h0 = messages_messages instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList2.size();
                        qq3Var.i0 = messages_messages.next_rate;
                    }
                    qq3Var.O(true);
                    break;
                }
                break;
            case 1:
                sq3 sq3Var = (sq3) obj3;
                i9d i9dVar2 = (i9d) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList4 = sq3Var.V;
                int i5 = sq3Var.T;
                if (i2 == sq3Var.g0 && TextUtils.equals(i9dVar2.q, sq3Var.h0)) {
                    sq3Var.c0 = false;
                    if (!z) {
                        arrayList4.clear();
                    }
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        ms7.b0(i5).r1(messages_messages2.users, messages_messages2.chats, true, true);
                        wp7.w1(i5).q4(messages_messages2.users, false);
                        wp7.w1(i5).j4(messages_messages2.chats, false);
                        ArrayList<TLRPC.Message> arrayList5 = messages_messages2.messages;
                        int size2 = arrayList5.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            TLRPC.Message message2 = arrayList5.get(i6);
                            i6++;
                            hh7 hh7Var2 = new hh7(i5, message2, false, true);
                            hh7Var2.Y5(sq3Var.h0, true);
                            arrayList4.add(hh7Var2);
                        }
                        sq3Var.e0 = messages_messages2 instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList4.size();
                        sq3Var.f0 = messages_messages2.next_rate;
                    }
                    sq3Var.O(true);
                    break;
                }
                break;
            case 2:
                final eb7 eb7Var = (eb7) obj3;
                final db7 db7Var = (db7) obj;
                eb7Var.j0((fb7) obj2, new db7() { // from class: wa7
                    @Override // db7
                    public final void a(l97 l97Var) {
                        db7 db7Var2 = db7Var;
                        eb7 eb7Var2 = eb7.this;
                        ma7 ma7Var = eb7Var2.j;
                        fa7 fa7Var = eb7Var2.g;
                        int i7 = i2;
                        if (!fa7Var.c0(l97Var, i7)) {
                            if (i7 == 1) {
                                ma7Var.t();
                                if (ma7Var.t.s()) {
                                    return;
                                }
                                flf.g("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                                return;
                            }
                            return;
                        }
                        hoh hohVar = ma7Var.e;
                        ma7Var.q(l97Var);
                        hohVar.getClass();
                        try {
                            db7Var2.a(l97Var);
                        } catch (RemoteException e) {
                            flf.h("MediaSessionLegacyStub", "Exception in " + l97Var, e);
                        }
                        if (z) {
                            uv8 uv8Var = new uv8();
                            uv8Var.a.b(i7);
                            uv8Var.b();
                            ma7Var.n(l97Var);
                        }
                    }
                });
                break;
            case 3:
                wp7 wp7Var = (wp7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                final mp1 mp1Var = (mp1) obj;
                LongSparseIntArray longSparseIntArray = wp7Var.x0;
                dv6 dv6Var = wp7Var.w0;
                ArrayList arrayList6 = (ArrayList) dv6Var.f(chat.id);
                dv6 dv6Var2 = wp7Var.y0;
                ArrayList arrayList7 = (ArrayList) dv6Var2.f(chat.id);
                if (z) {
                    if (arrayList6 != null) {
                        arrayList6.remove(Integer.valueOf(i2));
                        break;
                    }
                    dv6Var.e(chat.id);
                    if (chat.megagroup) {
                        if (arrayList7 != null) {
                            arrayList7.remove(Integer.valueOf(i2));
                            if (!arrayList7.isEmpty()) {
                            }
                        }
                        dv6Var2.e(chat.id);
                        break;
                    }
                } else {
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList();
                        dv6Var.k(chat.id, arrayList6);
                    }
                    if (!arrayList6.contains(Integer.valueOf(i2))) {
                        arrayList6.add(Integer.valueOf(i2));
                    }
                    if (wp7Var.v0.indexOfKey(chat.id) < 0) {
                        if (mp1Var != null) {
                            an.h3(new Runnable() { // from class: wk7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    mp1 mp1Var2 = mp1Var;
                                    switch (b3) {
                                        case 0:
                                            mp1Var2.accept(Boolean.TRUE);
                                            break;
                                        default:
                                            mp1Var2.accept(Boolean.FALSE);
                                            break;
                                    }
                                }
                            });
                        }
                        wp7Var.L0(chat.id, 3, 0L, null);
                    } else if (mp1Var != null) {
                        final char c2 = c == true ? 1 : 0;
                        an.h3(new Runnable() { // from class: wk7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = c2;
                                mp1 mp1Var2 = mp1Var;
                                switch (b3) {
                                    case 0:
                                        mp1Var2.accept(Boolean.TRUE);
                                        break;
                                    default:
                                        mp1Var2.accept(Boolean.FALSE);
                                        break;
                                }
                            }
                        });
                    }
                    if (chat.megagroup && !chat.monoforum) {
                        if (arrayList7 == null) {
                            arrayList7 = new ArrayList();
                            dv6Var2.k(chat.id, arrayList7);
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
                cd8 cd8Var = (cd8) obj3;
                c26 c26Var = (c26) obj;
                cd8Var.d((ah8) obj2, i2, z ? cd8Var.h : null);
                if (z) {
                    cd8Var.h = null;
                }
                if (c26Var != null) {
                    c26Var.run();
                    break;
                }
                break;
            case 5:
                xoa xoaVar = (xoa) obj3;
                TLObject tLObject3 = (TLObject) obj;
                joa joaVar = (joa) obj2;
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject3;
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.live_photo = true;
                    tL_inputMediaUploadedPhoto.file = joaVar.j;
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
                    TLMethod tLMethod = joaVar.c;
                    if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                        ((TLRPC.TL_messages_sendMedia) tLMethod).media = tL_inputMediaUploadedPhoto;
                    } else if (tLMethod instanceof q0d) {
                        ((q0d) tLMethod).media = tL_inputMediaUploadedPhoto;
                    } else if (tLMethod instanceof e2d) {
                        ((e2d) tLMethod).answer.input_media = tL_inputMediaUploadedPhoto;
                    } else {
                        ((s3d) tLMethod).media = tL_inputMediaUploadedPhoto;
                    }
                    xoaVar.M(tLMethod, joaVar.m, joaVar.f, joaVar, joaVar.K, null, joaVar.H);
                    break;
                } else {
                    joaVar.c();
                    break;
                }
            case 6:
                kfb kfbVar = (kfb) obj3;
                TLObject tLObject4 = (TLObject) obj;
                ArrayList arrayList8 = kfbVar.l;
                int i7 = kfbVar.a;
                if (((int[]) obj2)[0] == kfbVar.m) {
                    kfbVar.i = false;
                    kfbVar.m = -1;
                    if (tLObject4 instanceof TL_stars.TL_payments_savedStarGifts) {
                        TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject4;
                        wp7 w1 = wp7.w1(i7);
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
                        wp7.w1(i7).j4(tL_payments_savedStarGifts.chats, false);
                        if (z) {
                            arrayList8.clear();
                        }
                        arrayList8.addAll(tL_payments_savedStarGifts.gifts);
                        kfbVar.k = tL_payments_savedStarGifts.next_offset;
                        kfbVar.n = tL_payments_savedStarGifts.count;
                        kfbVar.h = (tL_payments_savedStarGifts.flags & i) != 0 ? Boolean.valueOf(tL_payments_savedStarGifts.chat_notifications_enabled) : null;
                        kfbVar.j = arrayList8.size() > kfbVar.n || kfbVar.k == null;
                    } else {
                        i = 2;
                        kfbVar.j = true;
                    }
                    q28 f = q28.f(i7);
                    Object[] objArr = new Object[i];
                    objArr[0] = Long.valueOf(kfbVar.b);
                    objArr[1] = kfbVar;
                    f.k(q28.M3, objArr);
                    break;
                }
                break;
            case 7:
                String str2 = (String) obj3;
                ImageReceiver imageReceiver = (ImageReceiver) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (z) {
                    str = aee.h(i2).g0;
                    if (str == null) {
                        c57.e0(i2).F();
                        break;
                    }
                } else {
                    str = aee.h(i2).f0;
                    if (str == null) {
                        c57.e0(i2).C();
                        break;
                    }
                }
                TLRPC.TL_messages_stickerSet r0 = c57.e0(i2).r0(str);
                if (r0 == null) {
                    r0 = c57.e0(i2).p0(str);
                }
                if (r0 != null) {
                    int i9 = 0;
                    while (true) {
                        if (i9 < r0.packs.size()) {
                            g8c g8cVar = r0.packs.get(i9);
                            if (!TextUtils.equals(g8cVar.emoticon, str2) || g8cVar.documents.isEmpty()) {
                                i9++;
                            } else {
                                long longValue = g8cVar.documents.get(0).longValue();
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
                    imageReceiver.k1 = new zk8(zArr, (byte) 24);
                    czb f2 = aw3.f(document, fqd.U6, 0.3f, null);
                    TLRPC.PhotoSize y = gk4.y(document.thumbs, q28.p2, true, null, true);
                    imageReceiver.L(0);
                    imageReceiver.Y(mz5.b(document), "160_160_nr", mz5.c(y, document), "160_160", f2, document.size, "tgs", r0, 1);
                    break;
                } else {
                    c57.e0(i2).f1(str, false, r0 == null);
                    break;
                }
                break;
            default:
                String str3 = (String) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                y92 y92Var = (y92) obj;
                c1f[] c1fVarArr = c1f.f;
                c1f c1fVar = c1fVarArr[i2];
                if (c1fVar == null) {
                    c1fVar = new c1f(i2);
                    c1fVarArr[i2] = c1fVar;
                }
                c1fVar.d(str3, this.d, wallPaper.document, wallPaper, y92Var);
                break;
        }
    }

    public /* synthetic */ lq3(eb7 eb7Var, fb7 fb7Var, int i, db7 db7Var, boolean z) {
        this.a = (byte) 2;
        this.f = eb7Var;
        this.c = fb7Var;
        this.b = i;
        this.e = db7Var;
        this.d = z;
    }

    public /* synthetic */ lq3(wp7 wp7Var, TLRPC.Chat chat, boolean z, int i, mp1 mp1Var) {
        this.a = (byte) 3;
        this.f = wp7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = mp1Var;
    }

    public /* synthetic */ lq3(cd8 cd8Var, ah8 ah8Var, int i, boolean z, c26 c26Var) {
        this.a = (byte) 4;
        this.f = cd8Var;
        this.c = ah8Var;
        this.b = i;
        this.d = z;
        this.e = c26Var;
    }

    public /* synthetic */ lq3(xoa xoaVar, TLObject tLObject, joa joaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = xoaVar;
        this.e = tLObject;
        this.c = joaVar;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ lq3(kfb kfbVar, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 6;
        this.f = kfbVar;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public /* synthetic */ lq3(kce kceVar, int i, i9d i9dVar, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = kceVar;
        this.b = i;
        this.c = i9dVar;
        this.d = z;
        this.e = tLObject;
    }

    public /* synthetic */ lq3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 7;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
