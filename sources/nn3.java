// default package

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ nn3(int i, String str, boolean z, m4d m4dVar, a82 a82Var) {
        this.a = (byte) 8;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = m4dVar;
        this.e = a82Var;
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
        ArrayList<k2d> arrayList;
        String str;
        TLRPC.Document document;
        byte b = this.a;
        char c = 1;
        final byte b2 = 0;
        final boolean z = this.d;
        Object obj = this.e;
        Object obj2 = this.c;
        Object obj3 = this.f;
        final int i2 = this.b;
        switch (b) {
            case 0:
                sn3 sn3Var = (sn3) obj3;
                n5e n5eVar = (n5e) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList2 = sn3Var.Z;
                int i3 = sn3Var.T;
                if (i2 == sn3Var.j0 && TextUtils.equals(n5eVar.q, sn3Var.k0)) {
                    sn3Var.f0 = false;
                    if (!z) {
                        arrayList2.clear();
                    }
                    if (tLObject instanceof ifd) {
                        ifd ifdVar = (ifd) tLObject;
                        cn7.c0(i3).s1(ifdVar.users, ifdVar.chats, true, true);
                        mk7.w1(i3).o4(ifdVar.users, false);
                        mk7.w1(i3).h4(ifdVar.chats, false);
                        ArrayList<TLRPC.Message> arrayList3 = ifdVar.messages;
                        int size = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size) {
                            TLRPC.Message message = arrayList3.get(i4);
                            i4++;
                            dc7 dc7Var = new dc7(i3, message, false, true);
                            dc7Var.a6(sn3Var.k0, true);
                            arrayList2.add(dc7Var);
                        }
                        sn3Var.h0 = ifdVar instanceof mfd;
                        arrayList2.size();
                        sn3Var.i0 = ifdVar.next_rate;
                    }
                    sn3Var.O(true);
                    break;
                }
                break;
            case 1:
                un3 un3Var = (un3) obj3;
                n5e n5eVar2 = (n5e) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList4 = un3Var.V;
                int i5 = un3Var.T;
                if (i2 == un3Var.g0 && TextUtils.equals(n5eVar2.q, un3Var.h0)) {
                    un3Var.c0 = false;
                    if (!z) {
                        arrayList4.clear();
                    }
                    if (tLObject2 instanceof ifd) {
                        ifd ifdVar2 = (ifd) tLObject2;
                        cn7.c0(i5).s1(ifdVar2.users, ifdVar2.chats, true, true);
                        mk7.w1(i5).o4(ifdVar2.users, false);
                        mk7.w1(i5).h4(ifdVar2.chats, false);
                        ArrayList<TLRPC.Message> arrayList5 = ifdVar2.messages;
                        int size2 = arrayList5.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            TLRPC.Message message2 = arrayList5.get(i6);
                            i6++;
                            dc7 dc7Var2 = new dc7(i5, message2, false, true);
                            dc7Var2.a6(un3Var.h0, true);
                            arrayList4.add(dc7Var2);
                        }
                        un3Var.e0 = ifdVar2 instanceof mfd;
                        arrayList4.size();
                        un3Var.f0 = ifdVar2.next_rate;
                    }
                    un3Var.O(true);
                    break;
                }
                break;
            case 2:
                final d67 d67Var = (d67) obj3;
                final c67 c67Var = (c67) obj;
                d67Var.j0((e67) obj2, new c67() { // from class: v57
                    @Override // c67
                    public final void a(j47 j47Var) {
                        c67 c67Var2 = c67Var;
                        d67 d67Var2 = d67.this;
                        l57 l57Var = d67Var2.j;
                        cl2 cl2Var = d67Var2.g;
                        int i7 = i2;
                        if (!cl2Var.C(j47Var, i7)) {
                            if (i7 == 1) {
                                l57Var.t();
                                if (l57Var.t.s()) {
                                    return;
                                }
                                tgg.g("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                                return;
                            }
                            return;
                        }
                        fm5 fm5Var = l57Var.e;
                        l57Var.q(j47Var);
                        fm5Var.getClass();
                        try {
                            c67Var2.a(j47Var);
                        } catch (RemoteException e) {
                            tgg.h("MediaSessionLegacyStub", "Exception in " + j47Var, e);
                        }
                        if (z) {
                            cq8 cq8Var = new cq8();
                            cq8Var.a.c(i7);
                            cq8Var.b();
                            l57Var.n(j47Var);
                        }
                    }
                });
                break;
            case 3:
                mk7 mk7Var = (mk7) obj3;
                bxb bxbVar = (bxb) obj2;
                final do1 do1Var = (do1) obj;
                LongSparseIntArray longSparseIntArray = mk7Var.x0;
                sp6 sp6Var = mk7Var.w0;
                ArrayList arrayList6 = (ArrayList) sp6Var.f(bxbVar.id);
                sp6 sp6Var2 = mk7Var.y0;
                ArrayList arrayList7 = (ArrayList) sp6Var2.f(bxbVar.id);
                if (z) {
                    if (arrayList6 != null) {
                        arrayList6.remove(Integer.valueOf(i2));
                        break;
                    }
                    sp6Var.e(bxbVar.id);
                    if (bxbVar.megagroup) {
                        if (arrayList7 != null) {
                            arrayList7.remove(Integer.valueOf(i2));
                            if (!arrayList7.isEmpty()) {
                            }
                        }
                        sp6Var2.e(bxbVar.id);
                        break;
                    }
                } else {
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList();
                        sp6Var.k(bxbVar.id, arrayList6);
                    }
                    if (!arrayList6.contains(Integer.valueOf(i2))) {
                        arrayList6.add(Integer.valueOf(i2));
                    }
                    if (mk7Var.v0.indexOfKey(bxbVar.id) < 0) {
                        if (do1Var != null) {
                            nm.h3(new Runnable() { // from class: qf7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    do1 do1Var2 = do1Var;
                                    switch (b3) {
                                        case 0:
                                            do1Var2.accept(Boolean.TRUE);
                                            break;
                                        default:
                                            do1Var2.accept(Boolean.FALSE);
                                            break;
                                    }
                                }
                            });
                        }
                        mk7Var.L0(bxbVar.id, 3, 0L, null);
                    } else if (do1Var != null) {
                        final char c2 = c == true ? 1 : 0;
                        nm.h3(new Runnable() { // from class: qf7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = c2;
                                do1 do1Var2 = do1Var;
                                switch (b3) {
                                    case 0:
                                        do1Var2.accept(Boolean.TRUE);
                                        break;
                                    default:
                                        do1Var2.accept(Boolean.FALSE);
                                        break;
                                }
                            }
                        });
                    }
                    if (bxbVar.megagroup && !bxbVar.monoforum) {
                        if (arrayList7 == null) {
                            arrayList7 = new ArrayList();
                            sp6Var2.k(bxbVar.id, arrayList7);
                        }
                        if (!arrayList7.contains(Integer.valueOf(i2))) {
                            arrayList7.add(Integer.valueOf(i2));
                        }
                        if (longSparseIntArray.indexOfKey(bxbVar.id) < 0) {
                            longSparseIntArray.put(bxbVar.id, 0);
                            break;
                        }
                    }
                }
                break;
            case 4:
                a88 a88Var = (a88) obj3;
                qw5 qw5Var = (qw5) obj;
                a88Var.d((ub8) obj2, i2, z ? a88Var.h : null);
                if (z) {
                    a88Var.h = null;
                }
                if (qw5Var != null) {
                    qw5Var.run();
                    break;
                }
                break;
            case 5:
                oha ohaVar = (oha) obj3;
                TLObject tLObject3 = (TLObject) obj;
                aha ahaVar = (aha) obj2;
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject3;
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.live_photo = true;
                    tL_inputMediaUploadedPhoto.file = ahaVar.j;
                    tL_inputMediaUploadedPhoto.spoiler = z;
                    if (i2 != 0) {
                        tL_inputMediaUploadedPhoto.ttl_seconds = i2;
                        tL_inputMediaUploadedPhoto.flags |= 2;
                    }
                    z5c z5cVar = new z5c((byte) 0);
                    tL_inputMediaUploadedPhoto.video = z5cVar;
                    TLRPC.Document document2 = tL_messageMediaDocument.document;
                    z5cVar.id = document2.id;
                    z5cVar.access_hash = document2.access_hash;
                    z5cVar.file_reference = document2.file_reference;
                    TLMethod tLMethod = ahaVar.c;
                    if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                        ((TLRPC.TL_messages_sendMedia) tLMethod).media = tL_inputMediaUploadedPhoto;
                    } else if (tLMethod instanceof wwd) {
                        ((wwd) tLMethod).media = tL_inputMediaUploadedPhoto;
                    } else if (tLMethod instanceof jyd) {
                        ((jyd) tLMethod).answer.input_media = tL_inputMediaUploadedPhoto;
                    } else {
                        ((xzd) tLMethod).media = tL_inputMediaUploadedPhoto;
                    }
                    ohaVar.M(tLMethod, ahaVar.m, ahaVar.f, ahaVar, ahaVar.K, null, ahaVar.H);
                    break;
                } else {
                    ahaVar.c();
                    break;
                }
            case 6:
                y6b y6bVar = (y6b) obj3;
                TLObject tLObject4 = (TLObject) obj;
                ArrayList arrayList8 = y6bVar.l;
                int i7 = y6bVar.a;
                if (((int[]) obj2)[0] == y6bVar.m) {
                    y6bVar.i = false;
                    y6bVar.m = -1;
                    if (tLObject4 instanceof cid) {
                        cid cidVar = (cid) tLObject4;
                        mk7 w1 = mk7.w1(i7);
                        ArrayList<k2d> arrayList9 = cidVar.users;
                        if (arrayList9 == null || (i2 != -1 && i2 == w1.E4)) {
                            i = 2;
                        } else {
                            long e = w1.getUserConfig().e();
                            int i8 = 0;
                            while (true) {
                                if (i8 < arrayList9.size()) {
                                    k2d k2dVar = arrayList9.get(i8);
                                    if (k2dVar != null) {
                                        i = 2;
                                        if (k2dVar.id == e) {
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
                        w1.o4(arrayList9, false);
                        mk7.w1(i7).h4(cidVar.chats, false);
                        if (z) {
                            arrayList8.clear();
                        }
                        arrayList8.addAll(cidVar.gifts);
                        y6bVar.k = cidVar.next_offset;
                        y6bVar.n = cidVar.count;
                        y6bVar.h = (cidVar.flags & i) != 0 ? Boolean.valueOf(cidVar.chat_notifications_enabled) : null;
                        y6bVar.j = arrayList8.size() > y6bVar.n || y6bVar.k == null;
                    } else {
                        i = 2;
                        y6bVar.j = true;
                    }
                    ex7 f = ex7.f(i7);
                    Object[] objArr = new Object[i];
                    objArr[0] = Long.valueOf(y6bVar.b);
                    objArr[1] = y6bVar;
                    f.k(ex7.M3, objArr);
                    break;
                }
                break;
            case 7:
                String str2 = (String) obj3;
                ImageReceiver imageReceiver = (ImageReceiver) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (z) {
                    str = t9f.h(i2).g0;
                    if (str == null) {
                        zz6.e0(i2).F();
                        break;
                    }
                } else {
                    str = t9f.h(i2).f0;
                    if (str == null) {
                        zz6.e0(i2).C();
                        break;
                    }
                }
                TLRPC.TL_messages_stickerSet r0 = zz6.e0(i2).r0(str);
                if (r0 == null) {
                    r0 = zz6.e0(i2).p0(str);
                }
                if (r0 != null) {
                    int i9 = 0;
                    while (true) {
                        if (i9 < r0.packs.size()) {
                            iuc iucVar = r0.packs.get(i9);
                            if (!TextUtils.equals(iucVar.emoticon, str2) || iucVar.documents.isEmpty()) {
                                i9++;
                            } else {
                                long longValue = iucVar.documents.get(0).longValue();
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
                    imageReceiver.k1 = new xa8((Object) zArr, (byte) 28);
                    tqb f2 = bt3.f(document, yle.U6, 0.3f, null);
                    TLRPC.PhotoSize y = pg4.y(document.thumbs, ex7.p2, true, null, true);
                    imageReceiver.L(0);
                    imageReceiver.X(au5.b(document), "160_160_nr", au5.c(y, document), "160_160", f2, document.size, "tgs", r0, 1);
                    break;
                } else {
                    zz6.e0(i2).f1(str, false, r0 == null);
                    break;
                }
                break;
            default:
                String str3 = (String) obj3;
                m4d m4dVar = (m4d) obj2;
                a82 a82Var = (a82) obj;
                wwf[] wwfVarArr = wwf.f;
                wwf wwfVar = wwfVarArr[i2];
                if (wwfVar == null) {
                    wwfVar = new wwf(i2);
                    wwfVarArr[i2] = wwfVar;
                }
                wwfVar.d(str3, this.d, m4dVar.document, m4dVar, a82Var);
                break;
        }
    }

    public /* synthetic */ nn3(d67 d67Var, e67 e67Var, int i, c67 c67Var, boolean z) {
        this.a = (byte) 2;
        this.f = d67Var;
        this.c = e67Var;
        this.b = i;
        this.e = c67Var;
        this.d = z;
    }

    public /* synthetic */ nn3(mk7 mk7Var, bxb bxbVar, boolean z, int i, do1 do1Var) {
        this.a = (byte) 3;
        this.f = mk7Var;
        this.c = bxbVar;
        this.d = z;
        this.b = i;
        this.e = do1Var;
    }

    public /* synthetic */ nn3(a88 a88Var, ub8 ub8Var, int i, boolean z, qw5 qw5Var) {
        this.a = (byte) 4;
        this.f = a88Var;
        this.c = ub8Var;
        this.b = i;
        this.d = z;
        this.e = qw5Var;
    }

    public /* synthetic */ nn3(oha ohaVar, TLObject tLObject, aha ahaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = ohaVar;
        this.e = tLObject;
        this.c = ahaVar;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ nn3(y6b y6bVar, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 6;
        this.f = y6bVar;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public /* synthetic */ nn3(f8f f8fVar, int i, n5e n5eVar, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = f8fVar;
        this.b = i;
        this.c = n5eVar;
        this.d = z;
        this.e = tLObject;
    }

    public /* synthetic */ nn3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 7;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
