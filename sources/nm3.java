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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ nm3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, j82 j82Var) {
        this.a = (byte) 8;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = j82Var;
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
                tm3 tm3Var = (tm3) obj3;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList2 = tm3Var.W;
                int i3 = tm3Var.Q;
                if (i2 == tm3Var.g0 && TextUtils.equals(tL_messages_searchGlobal.q, tm3Var.h0)) {
                    tm3Var.c0 = false;
                    if (!z) {
                        arrayList2.clear();
                    }
                    if (tLObject instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                        ml7.a0(i3).o1(messages_messages.users, messages_messages.chats, true, true);
                        xi7.s1(i3).k4(messages_messages.users, false);
                        xi7.s1(i3).d4(messages_messages.chats, false);
                        ArrayList<TLRPC.Message> arrayList3 = messages_messages.messages;
                        int size = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size) {
                            TLRPC.Message message = arrayList3.get(i4);
                            i4++;
                            pa7 pa7Var = new pa7(i3, message, false, true);
                            pa7Var.L5(tm3Var.h0, true);
                            arrayList2.add(pa7Var);
                        }
                        tm3Var.e0 = messages_messages instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList2.size();
                        tm3Var.f0 = messages_messages.next_rate;
                    }
                    tm3Var.O(true);
                    break;
                }
                break;
            case 1:
                vm3 vm3Var = (vm3) obj3;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = (TLRPC.TL_messages_searchGlobal) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList4 = vm3Var.S;
                int i5 = vm3Var.Q;
                if (i2 == vm3Var.d0 && TextUtils.equals(tL_messages_searchGlobal2.q, vm3Var.e0)) {
                    vm3Var.Z = false;
                    if (!z) {
                        arrayList4.clear();
                    }
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        ml7.a0(i5).o1(messages_messages2.users, messages_messages2.chats, true, true);
                        xi7.s1(i5).k4(messages_messages2.users, false);
                        xi7.s1(i5).d4(messages_messages2.chats, false);
                        ArrayList<TLRPC.Message> arrayList5 = messages_messages2.messages;
                        int size2 = arrayList5.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            TLRPC.Message message2 = arrayList5.get(i6);
                            i6++;
                            pa7 pa7Var2 = new pa7(i5, message2, false, true);
                            pa7Var2.L5(vm3Var.e0, true);
                            arrayList4.add(pa7Var2);
                        }
                        vm3Var.b0 = messages_messages2 instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList4.size();
                        vm3Var.c0 = messages_messages2.next_rate;
                    }
                    vm3Var.O(true);
                    break;
                }
                break;
            case 2:
                final i47 i47Var = (i47) obj3;
                final h47 h47Var = (h47) obj;
                i47Var.j0((j47) obj2, new h47() { // from class: a47
                    @Override // h47
                    public final void a(p27 p27Var) {
                        h47 h47Var2 = h47Var;
                        i47 i47Var2 = i47.this;
                        q37 q37Var = i47Var2.j;
                        j37 j37Var = i47Var2.g;
                        int i7 = i2;
                        if (!j37Var.d0(p27Var, i7)) {
                            if (i7 == 1) {
                                q37Var.t();
                                if (q37Var.t.s()) {
                                    return;
                                }
                                ood.f("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                                return;
                            }
                            return;
                        }
                        xsf xsfVar = q37Var.e;
                        q37Var.q(p27Var);
                        xsfVar.getClass();
                        try {
                            h47Var2.a(p27Var);
                        } catch (RemoteException e) {
                            ood.g("MediaSessionLegacyStub", "Exception in " + p27Var, e);
                        }
                        if (z) {
                            zn8 zn8Var = new zn8();
                            zn8Var.a.b(i7);
                            zn8Var.b();
                            q37Var.n(p27Var);
                        }
                    }
                });
                break;
            case 3:
                xi7 xi7Var = (xi7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                final eo1 eo1Var = (eo1) obj;
                LongSparseIntArray longSparseIntArray = xi7Var.u0;
                wn6 wn6Var = xi7Var.t0;
                ArrayList arrayList6 = (ArrayList) wn6Var.f(chat.id);
                wn6 wn6Var2 = xi7Var.v0;
                ArrayList arrayList7 = (ArrayList) wn6Var2.f(chat.id);
                if (z) {
                    if (arrayList6 != null) {
                        arrayList6.remove(Integer.valueOf(i2));
                        break;
                    }
                    wn6Var.e(chat.id);
                    if (chat.megagroup) {
                        if (arrayList7 != null) {
                            arrayList7.remove(Integer.valueOf(i2));
                            if (!arrayList7.isEmpty()) {
                            }
                        }
                        wn6Var2.e(chat.id);
                        break;
                    }
                } else {
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList();
                        wn6Var.k(chat.id, arrayList6);
                    }
                    if (!arrayList6.contains(Integer.valueOf(i2))) {
                        arrayList6.add(Integer.valueOf(i2));
                    }
                    if (xi7Var.s0.indexOfKey(chat.id) < 0) {
                        if (eo1Var != null) {
                            bm.f3(new Runnable() { // from class: rh7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    eo1 eo1Var2 = eo1Var;
                                    switch (b3) {
                                        case 0:
                                            eo1Var2.accept(Boolean.TRUE);
                                            break;
                                        default:
                                            eo1Var2.accept(Boolean.FALSE);
                                            break;
                                    }
                                }
                            });
                        }
                        xi7Var.J0(chat.id, 3, 0L, null);
                    } else if (eo1Var != null) {
                        final char c2 = c == true ? 1 : 0;
                        bm.f3(new Runnable() { // from class: rh7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = c2;
                                eo1 eo1Var2 = eo1Var;
                                switch (b3) {
                                    case 0:
                                        eo1Var2.accept(Boolean.TRUE);
                                        break;
                                    default:
                                        eo1Var2.accept(Boolean.FALSE);
                                        break;
                                }
                            }
                        });
                    }
                    if (chat.megagroup && !chat.monoforum) {
                        if (arrayList7 == null) {
                            arrayList7 = new ArrayList();
                            wn6Var2.k(chat.id, arrayList7);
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
                i58 i58Var = (i58) obj3;
                lv5 lv5Var = (lv5) obj;
                i58Var.d((e98) obj2, i2, z ? i58Var.h : null);
                if (z) {
                    i58Var.h = null;
                }
                if (lv5Var != null) {
                    lv5Var.run();
                    break;
                }
                break;
            case 5:
                qfa qfaVar = (qfa) obj3;
                TLObject tLObject3 = (TLObject) obj;
                cfa cfaVar = (cfa) obj2;
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject3;
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.live_photo = true;
                    tL_inputMediaUploadedPhoto.file = cfaVar.j;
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
                    TLObject tLObject4 = cfaVar.c;
                    if (tLObject4 instanceof TLRPC.TL_messages_sendMedia) {
                        ((TLRPC.TL_messages_sendMedia) tLObject4).media = tL_inputMediaUploadedPhoto;
                    } else if (tLObject4 instanceof TL_ephemeral.TL_sendMessage) {
                        ((TL_ephemeral.TL_sendMessage) tLObject4).media = tL_inputMediaUploadedPhoto;
                    } else if (tLObject4 instanceof TLRPC.TL_messages_addPollAnswer) {
                        ((TLRPC.TL_messages_addPollAnswer) tLObject4).answer.input_media = tL_inputMediaUploadedPhoto;
                    } else {
                        ((TLRPC.TL_messages_editMessage) tLObject4).media = tL_inputMediaUploadedPhoto;
                    }
                    qfaVar.M(tLObject4, cfaVar.m, cfaVar.f, cfaVar, cfaVar.K, null, cfaVar.H);
                    break;
                } else {
                    cfaVar.c();
                    break;
                }
            case 6:
                j5b j5bVar = (j5b) obj3;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList8 = j5bVar.l;
                int i7 = j5bVar.a;
                if (((int[]) obj2)[0] == j5bVar.m) {
                    j5bVar.i = false;
                    j5bVar.m = -1;
                    if (tLObject5 instanceof TL_stars.TL_payments_savedStarGifts) {
                        TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject5;
                        xi7 s1 = xi7.s1(i7);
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
                        xi7.s1(i7).d4(tL_payments_savedStarGifts.chats, false);
                        if (z) {
                            arrayList8.clear();
                        }
                        arrayList8.addAll(tL_payments_savedStarGifts.gifts);
                        j5bVar.k = tL_payments_savedStarGifts.next_offset;
                        j5bVar.n = tL_payments_savedStarGifts.count;
                        j5bVar.h = (tL_payments_savedStarGifts.flags & i) != 0 ? Boolean.valueOf(tL_payments_savedStarGifts.chat_notifications_enabled) : null;
                        j5bVar.j = arrayList8.size() > j5bVar.n || j5bVar.k == null;
                    } else {
                        i = 2;
                        j5bVar.j = true;
                    }
                    dv7 f = dv7.f(i7);
                    Object[] objArr = new Object[i];
                    objArr[0] = Long.valueOf(j5bVar.b);
                    objArr[1] = j5bVar;
                    f.k(dv7.J3, objArr);
                    break;
                }
                break;
            case 7:
                String str2 = (String) obj3;
                ImageReceiver imageReceiver = (ImageReceiver) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (z) {
                    str = njc.h(i2).d0;
                    if (str == null) {
                        dy6.d0(i2).E();
                        break;
                    }
                } else {
                    str = njc.h(i2).c0;
                    if (str == null) {
                        dy6.d0(i2).B();
                        break;
                    }
                }
                TLRPC.TL_messages_stickerSet q0 = dy6.d0(i2).q0(str);
                if (q0 == null) {
                    q0 = dy6.d0(i2).o0(str);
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
                    imageReceiver.h1 = new wl8((Object) zArr, (byte) 21);
                    tob f2 = vr3.f(document, nwb.a7, 0.3f, null);
                    TLRPC.PhotoSize x = hf4.x(document.thumbs, dv7.p2, true, null, true);
                    imageReceiver.M(0);
                    imageReceiver.Z(ws5.b(document), "160_160_nr", ws5.c(x, document), "160_160", f2, document.size, "tgs", q0, 1);
                    break;
                } else {
                    dy6.d0(i2).e1(str, false, q0 == null);
                    break;
                }
                break;
            default:
                String str3 = (String) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                j82 j82Var = (j82) obj;
                q4d[] q4dVarArr = q4d.f;
                q4d q4dVar = q4dVarArr[i2];
                if (q4dVar == null) {
                    q4dVar = new q4d(i2);
                    q4dVarArr[i2] = q4dVar;
                }
                q4dVar.d(str3, this.d, wallPaper.document, wallPaper, j82Var);
                break;
        }
    }

    public /* synthetic */ nm3(i47 i47Var, j47 j47Var, int i, h47 h47Var, boolean z) {
        this.a = (byte) 2;
        this.f = i47Var;
        this.c = j47Var;
        this.b = i;
        this.e = h47Var;
        this.d = z;
    }

    public /* synthetic */ nm3(xi7 xi7Var, TLRPC.Chat chat, boolean z, int i, eo1 eo1Var) {
        this.a = (byte) 3;
        this.f = xi7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = eo1Var;
    }

    public /* synthetic */ nm3(i58 i58Var, e98 e98Var, int i, boolean z, lv5 lv5Var) {
        this.a = (byte) 4;
        this.f = i58Var;
        this.c = e98Var;
        this.b = i;
        this.d = z;
        this.e = lv5Var;
    }

    public /* synthetic */ nm3(qfa qfaVar, TLObject tLObject, cfa cfaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = qfaVar;
        this.e = tLObject;
        this.c = cfaVar;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ nm3(j5b j5bVar, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 6;
        this.f = j5bVar;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public /* synthetic */ nm3(bic bicVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = bicVar;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public /* synthetic */ nm3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 7;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
