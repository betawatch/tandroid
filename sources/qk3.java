// default package

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qk3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, s62 s62Var) {
        this.a = (byte) 7;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = s62Var;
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
                wk3 wk3Var = (wk3) obj3;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList3 = wk3Var.W;
                int i2 = wk3Var.Q;
                if (i == wk3Var.g0 && TextUtils.equals(tL_messages_searchGlobal.q, wk3Var.h0)) {
                    wk3Var.c0 = false;
                    if (!z) {
                        arrayList3.clear();
                    }
                    if (tLObject instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                        rg7.a0(i2).n1(messages_messages.users, messages_messages.chats, true, true);
                        ce7.s1(i2).j4(messages_messages.users, false);
                        ce7.s1(i2).c4(messages_messages.chats, false);
                        ArrayList<TLRPC.Message> arrayList4 = messages_messages.messages;
                        int size = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size) {
                            TLRPC.Message message = arrayList4.get(i3);
                            i3++;
                            y57 y57Var = new y57(i2, message, false, true);
                            y57Var.J5(wk3Var.h0, true);
                            arrayList3.add(y57Var);
                        }
                        wk3Var.e0 = messages_messages instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList3.size();
                        wk3Var.f0 = messages_messages.next_rate;
                    }
                    wk3Var.O(true);
                    break;
                }
                break;
            case 1:
                yk3 yk3Var = (yk3) obj3;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = (TLRPC.TL_messages_searchGlobal) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList5 = yk3Var.S;
                int i4 = yk3Var.Q;
                if (i == yk3Var.d0 && TextUtils.equals(tL_messages_searchGlobal2.q, yk3Var.e0)) {
                    yk3Var.Z = false;
                    if (!z) {
                        arrayList5.clear();
                    }
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        rg7.a0(i4).n1(messages_messages2.users, messages_messages2.chats, true, true);
                        ce7.s1(i4).j4(messages_messages2.users, false);
                        ce7.s1(i4).c4(messages_messages2.chats, false);
                        ArrayList<TLRPC.Message> arrayList6 = messages_messages2.messages;
                        int size2 = arrayList6.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            TLRPC.Message message2 = arrayList6.get(i5);
                            i5++;
                            y57 y57Var2 = new y57(i4, message2, false, true);
                            y57Var2.J5(yk3Var.e0, true);
                            arrayList5.add(y57Var2);
                        }
                        yk3Var.b0 = messages_messages2 instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList5.size();
                        yk3Var.c0 = messages_messages2.next_rate;
                    }
                    yk3Var.O(true);
                    break;
                }
                break;
            case 2:
                final uz6 uz6Var = (uz6) obj3;
                final tz6 tz6Var = (tz6) obj;
                uz6Var.j0((vz6) obj2, new tz6() { // from class: mz6
                    @Override // tz6
                    public final void a(by6 by6Var) {
                        tz6 tz6Var2 = tz6Var;
                        uz6 uz6Var2 = uz6.this;
                        cz6 cz6Var = uz6Var2.j;
                        vy6 vy6Var = uz6Var2.g;
                        int i6 = i;
                        if (!vy6Var.a0(by6Var, i6)) {
                            if (i6 == 1) {
                                cz6Var.t();
                                if (cz6Var.t.s()) {
                                    return;
                                }
                                bid.f("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                                return;
                            }
                            return;
                        }
                        pmf pmfVar = cz6Var.e;
                        cz6Var.q(by6Var);
                        pmfVar.getClass();
                        try {
                            tz6Var2.a(by6Var);
                        } catch (RemoteException e) {
                            bid.g("MediaSessionLegacyStub", "Exception in " + by6Var, e);
                        }
                        if (z) {
                            ai8 ai8Var = new ai8();
                            ai8Var.a.b(i6);
                            ai8Var.b();
                            cz6Var.n(by6Var);
                        }
                    }
                });
                break;
            case 3:
                ce7 ce7Var = (ce7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                final vm1 vm1Var = (vm1) obj;
                LongSparseIntArray longSparseIntArray = ce7Var.s0;
                ej6 ej6Var = ce7Var.r0;
                ArrayList arrayList7 = (ArrayList) ej6Var.f(chat.id);
                ej6 ej6Var2 = ce7Var.t0;
                ArrayList arrayList8 = (ArrayList) ej6Var2.f(chat.id);
                if (z) {
                    if (arrayList7 != null) {
                        arrayList7.remove(Integer.valueOf(i));
                        break;
                    }
                    ej6Var.e(chat.id);
                    if (chat.megagroup) {
                        if (arrayList8 != null) {
                            arrayList8.remove(Integer.valueOf(i));
                            if (!arrayList8.isEmpty()) {
                            }
                        }
                        ej6Var2.e(chat.id);
                        break;
                    }
                } else {
                    if (arrayList7 == null) {
                        arrayList7 = new ArrayList();
                        ej6Var.k(chat.id, arrayList7);
                    }
                    if (!arrayList7.contains(Integer.valueOf(i))) {
                        arrayList7.add(Integer.valueOf(i));
                    }
                    if (ce7Var.q0.indexOfKey(chat.id) < 0) {
                        if (vm1Var != null) {
                            gl.d3(new Runnable() { // from class: xc7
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
                        ce7Var.J0(chat.id, 3, 0L, null);
                    } else {
                        arrayList = arrayList8;
                        if (vm1Var != null) {
                            final char c2 = c == true ? 1 : 0;
                            gl.d3(new Runnable() { // from class: xc7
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
                            ej6Var2.k(chat.id, arrayList2);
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
                kz7 kz7Var = (kz7) obj3;
                xq5 xq5Var = (xq5) obj;
                kz7Var.d((h38) obj2, i, z ? kz7Var.h : null);
                if (z) {
                    kz7Var.h = null;
                }
                if (xq5Var != null) {
                    xq5Var.run();
                    break;
                }
                break;
            case 5:
                eaa eaaVar = (eaa) obj3;
                TLObject tLObject3 = (TLObject) obj;
                p9a p9aVar = (p9a) obj2;
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject3;
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.live_photo = true;
                    tL_inputMediaUploadedPhoto.file = p9aVar.j;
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
                    TLObject tLObject4 = p9aVar.c;
                    if (tLObject4 instanceof TLRPC.TL_messages_sendMedia) {
                        ((TLRPC.TL_messages_sendMedia) tLObject4).media = tL_inputMediaUploadedPhoto;
                    } else if (tLObject4 instanceof TL_ephemeral.TL_sendMessage) {
                        ((TL_ephemeral.TL_sendMessage) tLObject4).media = tL_inputMediaUploadedPhoto;
                    } else if (tLObject4 instanceof TLRPC.TL_messages_addPollAnswer) {
                        ((TLRPC.TL_messages_addPollAnswer) tLObject4).answer.input_media = tL_inputMediaUploadedPhoto;
                    } else {
                        ((TLRPC.TL_messages_editMessage) tLObject4).media = tL_inputMediaUploadedPhoto;
                    }
                    eaaVar.M(tLObject4, p9aVar.m, p9aVar.f, p9aVar, p9aVar.K, null, p9aVar.H);
                    break;
                } else {
                    p9aVar.c();
                    break;
                }
            case 6:
                String str2 = (String) obj3;
                ImageReceiver imageReceiver = (ImageReceiver) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (z) {
                    str = pdc.h(i).d0;
                    if (str == null) {
                        ot6.d0(i).E();
                        break;
                    }
                } else {
                    str = pdc.h(i).c0;
                    if (str == null) {
                        ot6.d0(i).B();
                        break;
                    }
                }
                TLRPC.TL_messages_stickerSet q0 = ot6.d0(i).q0(str);
                if (q0 == null) {
                    q0 = ot6.d0(i).o0(str);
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
                    imageReceiver.h1 = new r29((Object) zArr, (byte) 16);
                    wib f = vp3.f(document, pqb.a7, 0.3f, null);
                    TLRPC.PhotoSize x = tc4.x(document.thumbs, ep7.p2, true, null, true);
                    imageReceiver.M(0);
                    imageReceiver.Z(io5.b(document), "160_160_nr", io5.c(x, document), "160_160", f, document.size, "tgs", q0, 1);
                    break;
                } else {
                    ot6.d0(i).e1(str, false, q0 == null);
                    break;
                }
                break;
            default:
                String str3 = (String) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                s62 s62Var = (s62) obj;
                gyc[] gycVarArr = gyc.f;
                gyc gycVar = gycVarArr[i];
                if (gycVar == null) {
                    gycVar = new gyc(i);
                    gycVarArr[i] = gycVar;
                }
                gycVar.d(str3, this.d, wallPaper.document, wallPaper, s62Var);
                break;
        }
    }

    public /* synthetic */ qk3(uz6 uz6Var, vz6 vz6Var, int i, tz6 tz6Var, boolean z) {
        this.a = (byte) 2;
        this.f = uz6Var;
        this.c = vz6Var;
        this.b = i;
        this.e = tz6Var;
        this.d = z;
    }

    public /* synthetic */ qk3(ce7 ce7Var, TLRPC.Chat chat, boolean z, int i, vm1 vm1Var) {
        this.a = (byte) 3;
        this.f = ce7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = vm1Var;
    }

    public /* synthetic */ qk3(kz7 kz7Var, h38 h38Var, int i, boolean z, xq5 xq5Var) {
        this.a = (byte) 4;
        this.f = kz7Var;
        this.c = h38Var;
        this.b = i;
        this.d = z;
        this.e = xq5Var;
    }

    public /* synthetic */ qk3(eaa eaaVar, TLObject tLObject, p9a p9aVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = eaaVar;
        this.e = tLObject;
        this.c = p9aVar;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ qk3(ccc cccVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = cccVar;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public /* synthetic */ qk3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 6;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
