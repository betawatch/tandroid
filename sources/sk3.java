// default package

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ sk3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, t62 t62Var) {
        this.a = (byte) 7;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = t62Var;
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
                yk3 yk3Var = (yk3) obj3;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList3 = yk3Var.W;
                int i2 = yk3Var.Q;
                if (i == yk3Var.g0 && TextUtils.equals(tL_messages_searchGlobal.q, yk3Var.h0)) {
                    yk3Var.c0 = false;
                    if (!z) {
                        arrayList3.clear();
                    }
                    if (tLObject instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                        uh7.a0(i2).n1(messages_messages.users, messages_messages.chats, true, true);
                        ef7.s1(i2).j4(messages_messages.users, false);
                        ef7.s1(i2).c4(messages_messages.chats, false);
                        ArrayList<TLRPC.Message> arrayList4 = messages_messages.messages;
                        int size = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size) {
                            TLRPC.Message message = arrayList4.get(i3);
                            i3++;
                            a77 a77Var = new a77(i2, message, false, true);
                            a77Var.J5(yk3Var.h0, true);
                            arrayList3.add(a77Var);
                        }
                        yk3Var.e0 = messages_messages instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList3.size();
                        yk3Var.f0 = messages_messages.next_rate;
                    }
                    yk3Var.O(true);
                    break;
                }
                break;
            case 1:
                al3 al3Var = (al3) obj3;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = (TLRPC.TL_messages_searchGlobal) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList5 = al3Var.S;
                int i4 = al3Var.Q;
                if (i == al3Var.d0 && TextUtils.equals(tL_messages_searchGlobal2.q, al3Var.e0)) {
                    al3Var.Z = false;
                    if (!z) {
                        arrayList5.clear();
                    }
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        uh7.a0(i4).n1(messages_messages2.users, messages_messages2.chats, true, true);
                        ef7.s1(i4).j4(messages_messages2.users, false);
                        ef7.s1(i4).c4(messages_messages2.chats, false);
                        ArrayList<TLRPC.Message> arrayList6 = messages_messages2.messages;
                        int size2 = arrayList6.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            TLRPC.Message message2 = arrayList6.get(i5);
                            i5++;
                            a77 a77Var2 = new a77(i4, message2, false, true);
                            a77Var2.J5(al3Var.e0, true);
                            arrayList5.add(a77Var2);
                        }
                        al3Var.b0 = messages_messages2 instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList5.size();
                        al3Var.c0 = messages_messages2.next_rate;
                    }
                    al3Var.O(true);
                    break;
                }
                break;
            case 2:
                final v07 v07Var = (v07) obj3;
                final u07 u07Var = (u07) obj;
                v07Var.j0((w07) obj2, new u07() { // from class: n07
                    @Override // u07
                    public final void a(cz6 cz6Var) {
                        u07 u07Var2 = u07Var;
                        v07 v07Var2 = v07.this;
                        d07 d07Var = v07Var2.j;
                        wz6 wz6Var = v07Var2.g;
                        int i6 = i;
                        if (!wz6Var.Y(cz6Var, i6)) {
                            if (i6 == 1) {
                                d07Var.t();
                                if (d07Var.t.s()) {
                                    return;
                                }
                                xjd.f("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                                return;
                            }
                            return;
                        }
                        hof hofVar = d07Var.e;
                        d07Var.q(cz6Var);
                        hofVar.getClass();
                        try {
                            u07Var2.a(cz6Var);
                        } catch (RemoteException e) {
                            xjd.g("MediaSessionLegacyStub", "Exception in " + cz6Var, e);
                        }
                        if (z) {
                            ij8 ij8Var = new ij8();
                            ij8Var.a.b(i6);
                            ij8Var.b();
                            d07Var.n(cz6Var);
                        }
                    }
                });
                break;
            case 3:
                ef7 ef7Var = (ef7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                final vm1 vm1Var = (vm1) obj;
                LongSparseIntArray longSparseIntArray = ef7Var.s0;
                ik6 ik6Var = ef7Var.r0;
                ArrayList arrayList7 = (ArrayList) ik6Var.f(chat.id);
                ik6 ik6Var2 = ef7Var.t0;
                ArrayList arrayList8 = (ArrayList) ik6Var2.f(chat.id);
                if (z) {
                    if (arrayList7 != null) {
                        arrayList7.remove(Integer.valueOf(i));
                        break;
                    }
                    ik6Var.e(chat.id);
                    if (chat.megagroup) {
                        if (arrayList8 != null) {
                            arrayList8.remove(Integer.valueOf(i));
                            if (!arrayList8.isEmpty()) {
                            }
                        }
                        ik6Var2.e(chat.id);
                        break;
                    }
                } else {
                    if (arrayList7 == null) {
                        arrayList7 = new ArrayList();
                        ik6Var.k(chat.id, arrayList7);
                    }
                    if (!arrayList7.contains(Integer.valueOf(i))) {
                        arrayList7.add(Integer.valueOf(i));
                    }
                    if (ef7Var.q0.indexOfKey(chat.id) < 0) {
                        if (vm1Var != null) {
                            hl.d3(new Runnable() { // from class: zd7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    vm1 vm1Var2 = vm1Var;
                                    switch (b3) {
                                        case 0:
                                            vm1Var2.accept(Boolean.TRUE);
                                            break;
                                        default:
                                            vm1Var2.accept(Boolean.FALSE);
                                            break;
                                    }
                                }
                            });
                        }
                        arrayList = arrayList8;
                        ef7Var.J0(chat.id, 3, 0L, null);
                    } else {
                        arrayList = arrayList8;
                        if (vm1Var != null) {
                            final char c2 = c == true ? 1 : 0;
                            hl.d3(new Runnable() { // from class: zd7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = c2;
                                    vm1 vm1Var2 = vm1Var;
                                    switch (b3) {
                                        case 0:
                                            vm1Var2.accept(Boolean.TRUE);
                                            break;
                                        default:
                                            vm1Var2.accept(Boolean.FALSE);
                                            break;
                                    }
                                }
                            });
                        }
                    }
                    if (chat.megagroup && !chat.monoforum) {
                        if (arrayList == null) {
                            arrayList2 = new ArrayList();
                            ik6Var2.k(chat.id, arrayList2);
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
                r08 r08Var = (r08) obj3;
                bs5 bs5Var = (bs5) obj;
                r08Var.d((o48) obj2, i, z ? r08Var.h : null);
                if (z) {
                    r08Var.h = null;
                }
                if (bs5Var != null) {
                    bs5Var.run();
                    break;
                }
                break;
            case 5:
                kba kbaVar = (kba) obj3;
                TLObject tLObject3 = (TLObject) obj;
                vaa vaaVar = (vaa) obj2;
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject3;
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.live_photo = true;
                    tL_inputMediaUploadedPhoto.file = vaaVar.j;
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
                    TLObject tLObject4 = vaaVar.c;
                    if (tLObject4 instanceof TLRPC.TL_messages_sendMedia) {
                        ((TLRPC.TL_messages_sendMedia) tLObject4).media = tL_inputMediaUploadedPhoto;
                    } else if (tLObject4 instanceof TL_ephemeral.TL_sendMessage) {
                        ((TL_ephemeral.TL_sendMessage) tLObject4).media = tL_inputMediaUploadedPhoto;
                    } else if (tLObject4 instanceof TLRPC.TL_messages_addPollAnswer) {
                        ((TLRPC.TL_messages_addPollAnswer) tLObject4).answer.input_media = tL_inputMediaUploadedPhoto;
                    } else {
                        ((TLRPC.TL_messages_editMessage) tLObject4).media = tL_inputMediaUploadedPhoto;
                    }
                    kbaVar.M(tLObject4, vaaVar.m, vaaVar.f, vaaVar, vaaVar.K, null, vaaVar.H);
                    break;
                } else {
                    vaaVar.c();
                    break;
                }
            case 6:
                String str2 = (String) obj3;
                ImageReceiver imageReceiver = (ImageReceiver) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (z) {
                    str = wec.h(i).d0;
                    if (str == null) {
                        qu6.d0(i).E();
                        break;
                    }
                } else {
                    str = wec.h(i).c0;
                    if (str == null) {
                        qu6.d0(i).B();
                        break;
                    }
                }
                TLRPC.TL_messages_stickerSet q0 = qu6.d0(i).q0(str);
                if (q0 == null) {
                    q0 = qu6.d0(i).o0(str);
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
                    imageReceiver.h1 = new eb9((Object) zArr, (byte) 14);
                    dkb f = yp3.f(document, xrb.a7, 0.3f, null);
                    TLRPC.PhotoSize x = zc4.x(document.thumbs, lq7.p2, true, null, true);
                    imageReceiver.M(0);
                    imageReceiver.Z(mp5.b(document), "160_160_nr", mp5.c(x, document), "160_160", f, document.size, "tgs", q0, 1);
                    break;
                } else {
                    qu6.d0(i).e1(str, false, q0 == null);
                    break;
                }
                break;
            default:
                String str3 = (String) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                t62 t62Var = (t62) obj;
                yzc[] yzcVarArr = yzc.f;
                yzc yzcVar = yzcVarArr[i];
                if (yzcVar == null) {
                    yzcVar = new yzc(i);
                    yzcVarArr[i] = yzcVar;
                }
                yzcVar.d(str3, this.d, wallPaper.document, wallPaper, t62Var);
                break;
        }
    }

    public /* synthetic */ sk3(v07 v07Var, w07 w07Var, int i, u07 u07Var, boolean z) {
        this.a = (byte) 2;
        this.f = v07Var;
        this.c = w07Var;
        this.b = i;
        this.e = u07Var;
        this.d = z;
    }

    public /* synthetic */ sk3(ef7 ef7Var, TLRPC.Chat chat, boolean z, int i, vm1 vm1Var) {
        this.a = (byte) 3;
        this.f = ef7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = vm1Var;
    }

    public /* synthetic */ sk3(r08 r08Var, o48 o48Var, int i, boolean z, bs5 bs5Var) {
        this.a = (byte) 4;
        this.f = r08Var;
        this.c = o48Var;
        this.b = i;
        this.d = z;
        this.e = bs5Var;
    }

    public /* synthetic */ sk3(kba kbaVar, TLObject tLObject, vaa vaaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = kbaVar;
        this.e = tLObject;
        this.c = vaaVar;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ sk3(jdc jdcVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = jdcVar;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public /* synthetic */ sk3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 6;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
