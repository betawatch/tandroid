// default package

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nl3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ nl3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, p72 p72Var) {
        this.a = (byte) 7;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = p72Var;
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
                tl3 tl3Var = (tl3) obj3;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList3 = tl3Var.W;
                int i2 = tl3Var.Q;
                if (i == tl3Var.g0 && TextUtils.equals(tL_messages_searchGlobal.q, tl3Var.h0)) {
                    tl3Var.c0 = false;
                    if (!z) {
                        arrayList3.clear();
                    }
                    if (tLObject instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                        nh7.a0(i2).n1(messages_messages.users, messages_messages.chats, true, true);
                        ye7.t1(i2).k4(messages_messages.users, false);
                        ye7.t1(i2).d4(messages_messages.chats, false);
                        ArrayList<TLRPC.Message> arrayList4 = messages_messages.messages;
                        int size = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size) {
                            TLRPC.Message message = arrayList4.get(i3);
                            i3++;
                            s67 s67Var = new s67(i2, message, false, true);
                            s67Var.J5(tl3Var.h0, true);
                            arrayList3.add(s67Var);
                        }
                        tl3Var.e0 = messages_messages instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList3.size();
                        tl3Var.f0 = messages_messages.next_rate;
                    }
                    tl3Var.O(true);
                    break;
                }
                break;
            case 1:
                vl3 vl3Var = (vl3) obj3;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = (TLRPC.TL_messages_searchGlobal) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList5 = vl3Var.S;
                int i4 = vl3Var.Q;
                if (i == vl3Var.d0 && TextUtils.equals(tL_messages_searchGlobal2.q, vl3Var.e0)) {
                    vl3Var.Z = false;
                    if (!z) {
                        arrayList5.clear();
                    }
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        nh7.a0(i4).n1(messages_messages2.users, messages_messages2.chats, true, true);
                        ye7.t1(i4).k4(messages_messages2.users, false);
                        ye7.t1(i4).d4(messages_messages2.chats, false);
                        ArrayList<TLRPC.Message> arrayList6 = messages_messages2.messages;
                        int size2 = arrayList6.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            TLRPC.Message message2 = arrayList6.get(i5);
                            i5++;
                            s67 s67Var2 = new s67(i4, message2, false, true);
                            s67Var2.J5(vl3Var.e0, true);
                            arrayList5.add(s67Var2);
                        }
                        vl3Var.b0 = messages_messages2 instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList5.size();
                        vl3Var.c0 = messages_messages2.next_rate;
                    }
                    vl3Var.O(true);
                    break;
                }
                break;
            case 2:
                final n07 n07Var = (n07) obj3;
                final m07 m07Var = (m07) obj;
                n07Var.j0((o07) obj2, new m07() { // from class: f07
                    @Override // m07
                    public final void a(uy6 uy6Var) {
                        m07 m07Var2 = m07Var;
                        n07 n07Var2 = n07.this;
                        vz6 vz6Var = n07Var2.j;
                        oz6 oz6Var = n07Var2.g;
                        int i6 = i;
                        if (!oz6Var.Y(uy6Var, i6)) {
                            if (i6 == 1) {
                                vz6Var.t();
                                if (vz6Var.t.s()) {
                                    return;
                                }
                                rid.f("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                                return;
                            }
                            return;
                        }
                        bnf bnfVar = vz6Var.e;
                        vz6Var.q(uy6Var);
                        bnfVar.getClass();
                        try {
                            m07Var2.a(uy6Var);
                        } catch (RemoteException e) {
                            rid.g("MediaSessionLegacyStub", "Exception in " + uy6Var, e);
                        }
                        if (z) {
                            ji8 ji8Var = new ji8();
                            ji8Var.a.b(i6);
                            ji8Var.b();
                            vz6Var.n(uy6Var);
                        }
                    }
                });
                break;
            case 3:
                ye7 ye7Var = (ye7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                final tn1 tn1Var = (tn1) obj;
                LongSparseIntArray longSparseIntArray = ye7Var.s0;
                zj6 zj6Var = ye7Var.r0;
                ArrayList arrayList7 = (ArrayList) zj6Var.f(chat.id);
                zj6 zj6Var2 = ye7Var.t0;
                ArrayList arrayList8 = (ArrayList) zj6Var2.f(chat.id);
                if (z) {
                    if (arrayList7 != null) {
                        arrayList7.remove(Integer.valueOf(i));
                        break;
                    }
                    zj6Var.e(chat.id);
                    if (chat.megagroup) {
                        if (arrayList8 != null) {
                            arrayList8.remove(Integer.valueOf(i));
                            if (!arrayList8.isEmpty()) {
                            }
                        }
                        zj6Var2.e(chat.id);
                        break;
                    }
                } else {
                    if (arrayList7 == null) {
                        arrayList7 = new ArrayList();
                        zj6Var.k(chat.id, arrayList7);
                    }
                    if (!arrayList7.contains(Integer.valueOf(i))) {
                        arrayList7.add(Integer.valueOf(i));
                    }
                    if (ye7Var.q0.indexOfKey(chat.id) < 0) {
                        if (tn1Var != null) {
                            hm.c3(new Runnable() { // from class: td7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    tn1 tn1Var2 = tn1Var;
                                    switch (b3) {
                                        case 0:
                                            tn1Var2.accept(Boolean.TRUE);
                                            break;
                                        default:
                                            tn1Var2.accept(Boolean.FALSE);
                                            break;
                                    }
                                }
                            });
                        }
                        arrayList = arrayList8;
                        ye7Var.K0(chat.id, 3, 0L, null);
                    } else {
                        arrayList = arrayList8;
                        if (tn1Var != null) {
                            final char c2 = c == true ? 1 : 0;
                            hm.c3(new Runnable() { // from class: td7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = c2;
                                    tn1 tn1Var2 = tn1Var;
                                    switch (b3) {
                                        case 0:
                                            tn1Var2.accept(Boolean.TRUE);
                                            break;
                                        default:
                                            tn1Var2.accept(Boolean.FALSE);
                                            break;
                                    }
                                }
                            });
                        }
                    }
                    if (chat.megagroup && !chat.monoforum) {
                        if (arrayList == null) {
                            arrayList2 = new ArrayList();
                            zj6Var2.k(chat.id, arrayList2);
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
                wz7 wz7Var = (wz7) obj3;
                tr5 tr5Var = (tr5) obj;
                wz7Var.d((r38) obj2, i, z ? wz7Var.h : null);
                if (z) {
                    wz7Var.h = null;
                }
                if (tr5Var != null) {
                    tr5Var.run();
                    break;
                }
                break;
            case 5:
                jaa jaaVar = (jaa) obj3;
                TLObject tLObject3 = (TLObject) obj;
                v9a v9aVar = (v9a) obj2;
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject3;
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.live_photo = true;
                    tL_inputMediaUploadedPhoto.file = v9aVar.j;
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
                    TLObject tLObject4 = v9aVar.c;
                    if (tLObject4 instanceof TLRPC.TL_messages_sendMedia) {
                        ((TLRPC.TL_messages_sendMedia) tLObject4).media = tL_inputMediaUploadedPhoto;
                    } else if (tLObject4 instanceof TL_ephemeral.TL_sendMessage) {
                        ((TL_ephemeral.TL_sendMessage) tLObject4).media = tL_inputMediaUploadedPhoto;
                    } else if (tLObject4 instanceof TLRPC.TL_messages_addPollAnswer) {
                        ((TLRPC.TL_messages_addPollAnswer) tLObject4).answer.input_media = tL_inputMediaUploadedPhoto;
                    } else {
                        ((TLRPC.TL_messages_editMessage) tLObject4).media = tL_inputMediaUploadedPhoto;
                    }
                    jaaVar.M(tLObject4, v9aVar.m, v9aVar.f, v9aVar, v9aVar.K, null, v9aVar.H);
                    break;
                } else {
                    v9aVar.c();
                    break;
                }
            case 6:
                String str2 = (String) obj3;
                ImageReceiver imageReceiver = (ImageReceiver) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (z) {
                    str = aec.h(i).d0;
                    if (str == null) {
                        iu6.d0(i).E();
                        break;
                    }
                } else {
                    str = aec.h(i).c0;
                    if (str == null) {
                        iu6.d0(i).B();
                        break;
                    }
                }
                TLRPC.TL_messages_stickerSet q0 = iu6.d0(i).q0(str);
                if (q0 == null) {
                    q0 = iu6.d0(i).o0(str);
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
                    imageReceiver.h1 = new ha9((Object) zArr, (byte) 14);
                    gjb f = sq3.f(document, brb.a7, 0.3f, null);
                    TLRPC.PhotoSize w = ad4.w(document.thumbs, op7.p2, true, null, true);
                    imageReceiver.M(0);
                    imageReceiver.Z(ep5.b(document), "160_160_nr", ep5.c(w, document), "160_160", f, document.size, "tgs", q0, 1);
                    break;
                } else {
                    iu6.d0(i).e1(str, false, q0 == null);
                    break;
                }
                break;
            default:
                String str3 = (String) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                p72 p72Var = (p72) obj;
                qyc[] qycVarArr = qyc.f;
                qyc qycVar = qycVarArr[i];
                if (qycVar == null) {
                    qycVar = new qyc(i);
                    qycVarArr[i] = qycVar;
                }
                qycVar.d(str3, this.d, wallPaper.document, wallPaper, p72Var);
                break;
        }
    }

    public /* synthetic */ nl3(n07 n07Var, o07 o07Var, int i, m07 m07Var, boolean z) {
        this.a = (byte) 2;
        this.f = n07Var;
        this.c = o07Var;
        this.b = i;
        this.e = m07Var;
        this.d = z;
    }

    public /* synthetic */ nl3(ye7 ye7Var, TLRPC.Chat chat, boolean z, int i, tn1 tn1Var) {
        this.a = (byte) 3;
        this.f = ye7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = tn1Var;
    }

    public /* synthetic */ nl3(wz7 wz7Var, r38 r38Var, int i, boolean z, tr5 tr5Var) {
        this.a = (byte) 4;
        this.f = wz7Var;
        this.c = r38Var;
        this.b = i;
        this.d = z;
        this.e = tr5Var;
    }

    public /* synthetic */ nl3(jaa jaaVar, TLObject tLObject, v9a v9aVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = jaaVar;
        this.e = tLObject;
        this.c = v9aVar;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ nl3(ncc nccVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = nccVar;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public /* synthetic */ nl3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 6;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
