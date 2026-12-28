// default package

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ mn3(int i, String str, boolean z, s1d s1dVar, z72 z72Var) {
        this.a = (byte) 8;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = s1dVar;
        this.e = z72Var;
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
        ArrayList<qzc> arrayList;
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
                rn3 rn3Var = (rn3) obj3;
                q2e q2eVar = (q2e) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList2 = rn3Var.Z;
                int i3 = rn3Var.T;
                if (i2 == rn3Var.j0 && TextUtils.equals(q2eVar.q, rn3Var.k0)) {
                    rn3Var.f0 = false;
                    if (!z) {
                        arrayList2.clear();
                    }
                    if (tLObject instanceof pcd) {
                        pcd pcdVar = (pcd) tLObject;
                        xl7.b0(i3).r1(pcdVar.users, pcdVar.chats, true, true);
                        gj7.w1(i3).q4(pcdVar.users, false);
                        gj7.w1(i3).j4(pcdVar.chats, false);
                        ArrayList<TLRPC.Message> arrayList3 = pcdVar.messages;
                        int size = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size) {
                            TLRPC.Message message = arrayList3.get(i4);
                            i4++;
                            xa7 xa7Var = new xa7(i3, message, false, true);
                            xa7Var.Z5(rn3Var.k0, true);
                            arrayList2.add(xa7Var);
                        }
                        rn3Var.h0 = pcdVar instanceof tcd;
                        arrayList2.size();
                        rn3Var.i0 = pcdVar.next_rate;
                    }
                    rn3Var.O(true);
                    break;
                }
                break;
            case 1:
                tn3 tn3Var = (tn3) obj3;
                q2e q2eVar2 = (q2e) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList4 = tn3Var.V;
                int i5 = tn3Var.T;
                if (i2 == tn3Var.g0 && TextUtils.equals(q2eVar2.q, tn3Var.h0)) {
                    tn3Var.c0 = false;
                    if (!z) {
                        arrayList4.clear();
                    }
                    if (tLObject2 instanceof pcd) {
                        pcd pcdVar2 = (pcd) tLObject2;
                        xl7.b0(i5).r1(pcdVar2.users, pcdVar2.chats, true, true);
                        gj7.w1(i5).q4(pcdVar2.users, false);
                        gj7.w1(i5).j4(pcdVar2.chats, false);
                        ArrayList<TLRPC.Message> arrayList5 = pcdVar2.messages;
                        int size2 = arrayList5.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            TLRPC.Message message2 = arrayList5.get(i6);
                            i6++;
                            xa7 xa7Var2 = new xa7(i5, message2, false, true);
                            xa7Var2.Z5(tn3Var.h0, true);
                            arrayList4.add(xa7Var2);
                        }
                        tn3Var.e0 = pcdVar2 instanceof tcd;
                        arrayList4.size();
                        tn3Var.f0 = pcdVar2.next_rate;
                    }
                    tn3Var.O(true);
                    break;
                }
                break;
            case 2:
                final v47 v47Var = (v47) obj3;
                final u47 u47Var = (u47) obj;
                v47Var.j0((w47) obj2, new u47() { // from class: n47
                    @Override // u47
                    public final void a(c37 c37Var) {
                        u47 u47Var2 = u47Var;
                        v47 v47Var2 = v47.this;
                        d47 d47Var = v47Var2.j;
                        bl2 bl2Var = v47Var2.g;
                        int i7 = i2;
                        if (!bl2Var.C(c37Var, i7)) {
                            if (i7 == 1) {
                                d47Var.t();
                                if (d47Var.t.s()) {
                                    return;
                                }
                                cdg.g("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                                return;
                            }
                            return;
                        }
                        dm5 dm5Var = d47Var.e;
                        d47Var.q(c37Var);
                        dm5Var.getClass();
                        try {
                            u47Var2.a(c37Var);
                        } catch (RemoteException e) {
                            cdg.h("MediaSessionLegacyStub", "Exception in " + c37Var, e);
                        }
                        if (z) {
                            ko8 ko8Var = new ko8();
                            ko8Var.a.c(i7);
                            ko8Var.b();
                            d47Var.n(c37Var);
                        }
                    }
                });
                break;
            case 3:
                gj7 gj7Var = (gj7) obj3;
                tub tubVar = (tub) obj2;
                final co1 co1Var = (co1) obj;
                LongSparseIntArray longSparseIntArray = gj7Var.x0;
                xo6 xo6Var = gj7Var.w0;
                ArrayList arrayList6 = (ArrayList) xo6Var.f(tubVar.id);
                xo6 xo6Var2 = gj7Var.y0;
                ArrayList arrayList7 = (ArrayList) xo6Var2.f(tubVar.id);
                if (z) {
                    if (arrayList6 != null) {
                        arrayList6.remove(Integer.valueOf(i2));
                        break;
                    }
                    xo6Var.e(tubVar.id);
                    if (tubVar.megagroup) {
                        if (arrayList7 != null) {
                            arrayList7.remove(Integer.valueOf(i2));
                            if (!arrayList7.isEmpty()) {
                            }
                        }
                        xo6Var2.e(tubVar.id);
                        break;
                    }
                } else {
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList();
                        xo6Var.k(tubVar.id, arrayList6);
                    }
                    if (!arrayList6.contains(Integer.valueOf(i2))) {
                        arrayList6.add(Integer.valueOf(i2));
                    }
                    if (gj7Var.v0.indexOfKey(tubVar.id) < 0) {
                        if (co1Var != null) {
                            nm.h3(new Runnable() { // from class: je7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    co1 co1Var2 = co1Var;
                                    switch (b3) {
                                        case 0:
                                            co1Var2.accept(Boolean.TRUE);
                                            break;
                                        default:
                                            co1Var2.accept(Boolean.FALSE);
                                            break;
                                    }
                                }
                            });
                        }
                        gj7Var.L0(tubVar.id, 3, 0L, null);
                    } else if (co1Var != null) {
                        final char c2 = c == true ? 1 : 0;
                        nm.h3(new Runnable() { // from class: je7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = c2;
                                co1 co1Var2 = co1Var;
                                switch (b3) {
                                    case 0:
                                        co1Var2.accept(Boolean.TRUE);
                                        break;
                                    default:
                                        co1Var2.accept(Boolean.FALSE);
                                        break;
                                }
                            }
                        });
                    }
                    if (tubVar.megagroup && !tubVar.monoforum) {
                        if (arrayList7 == null) {
                            arrayList7 = new ArrayList();
                            xo6Var2.k(tubVar.id, arrayList7);
                        }
                        if (!arrayList7.contains(Integer.valueOf(i2))) {
                            arrayList7.add(Integer.valueOf(i2));
                        }
                        if (longSparseIntArray.indexOfKey(tubVar.id) < 0) {
                            longSparseIntArray.put(tubVar.id, 0);
                            break;
                        }
                    }
                }
                break;
            case 4:
                i68 i68Var = (i68) obj3;
                ow5 ow5Var = (ow5) obj;
                i68Var.d((ca8) obj2, i2, z ? i68Var.h : null);
                if (z) {
                    i68Var.h = null;
                }
                if (ow5Var != null) {
                    ow5Var.run();
                    break;
                }
                break;
            case 5:
                vfa vfaVar = (vfa) obj3;
                TLObject tLObject3 = (TLObject) obj;
                hfa hfaVar = (hfa) obj2;
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject3;
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.live_photo = true;
                    tL_inputMediaUploadedPhoto.file = hfaVar.j;
                    tL_inputMediaUploadedPhoto.spoiler = z;
                    if (i2 != 0) {
                        tL_inputMediaUploadedPhoto.ttl_seconds = i2;
                        tL_inputMediaUploadedPhoto.flags |= 2;
                    }
                    i3c i3cVar = new i3c((byte) 0);
                    tL_inputMediaUploadedPhoto.video = i3cVar;
                    TLRPC.Document document2 = tL_messageMediaDocument.document;
                    i3cVar.id = document2.id;
                    i3cVar.access_hash = document2.access_hash;
                    i3cVar.file_reference = document2.file_reference;
                    TLMethod tLMethod = hfaVar.c;
                    if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                        ((TLRPC.TL_messages_sendMedia) tLMethod).media = tL_inputMediaUploadedPhoto;
                    } else if (tLMethod instanceof bud) {
                        ((bud) tLMethod).media = tL_inputMediaUploadedPhoto;
                    } else if (tLMethod instanceof ovd) {
                        ((ovd) tLMethod).answer.input_media = tL_inputMediaUploadedPhoto;
                    } else {
                        ((cxd) tLMethod).media = tL_inputMediaUploadedPhoto;
                    }
                    vfaVar.M(tLMethod, hfaVar.m, hfaVar.f, hfaVar, hfaVar.K, null, hfaVar.H);
                    break;
                } else {
                    hfaVar.c();
                    break;
                }
            case 6:
                f5b f5bVar = (f5b) obj3;
                TLObject tLObject4 = (TLObject) obj;
                ArrayList arrayList8 = f5bVar.l;
                int i7 = f5bVar.a;
                if (((int[]) obj2)[0] == f5bVar.m) {
                    f5bVar.i = false;
                    f5bVar.m = -1;
                    if (tLObject4 instanceof ifd) {
                        ifd ifdVar = (ifd) tLObject4;
                        gj7 w1 = gj7.w1(i7);
                        ArrayList<qzc> arrayList9 = ifdVar.users;
                        if (arrayList9 == null || (i2 != -1 && i2 == w1.E4)) {
                            i = 2;
                        } else {
                            long e = w1.getUserConfig().e();
                            int i8 = 0;
                            while (true) {
                                if (i8 < arrayList9.size()) {
                                    qzc qzcVar = arrayList9.get(i8);
                                    if (qzcVar != null) {
                                        i = 2;
                                        if (qzcVar.id == e) {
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
                        gj7.w1(i7).j4(ifdVar.chats, false);
                        if (z) {
                            arrayList8.clear();
                        }
                        arrayList8.addAll(ifdVar.gifts);
                        f5bVar.k = ifdVar.next_offset;
                        f5bVar.n = ifdVar.count;
                        f5bVar.h = (ifdVar.flags & i) != 0 ? Boolean.valueOf(ifdVar.chat_notifications_enabled) : null;
                        f5bVar.j = arrayList8.size() > f5bVar.n || f5bVar.k == null;
                    } else {
                        i = 2;
                        f5bVar.j = true;
                    }
                    yv7 f = yv7.f(i7);
                    Object[] objArr = new Object[i];
                    objArr[0] = Long.valueOf(f5bVar.b);
                    objArr[1] = f5bVar;
                    f.k(yv7.M3, objArr);
                    break;
                }
                break;
            case 7:
                String str2 = (String) obj3;
                ImageReceiver imageReceiver = (ImageReceiver) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (z) {
                    str = b6f.h(i2).g0;
                    if (str == null) {
                        sy6.e0(i2).F();
                        break;
                    }
                } else {
                    str = b6f.h(i2).f0;
                    if (str == null) {
                        sy6.e0(i2).C();
                        break;
                    }
                }
                TLRPC.TL_messages_stickerSet r0 = sy6.e0(i2).r0(str);
                if (r0 == null) {
                    r0 = sy6.e0(i2).p0(str);
                }
                if (r0 != null) {
                    int i9 = 0;
                    while (true) {
                        if (i9 < r0.packs.size()) {
                            qrc qrcVar = r0.packs.get(i9);
                            if (!TextUtils.equals(qrcVar.emoticon, str2) || qrcVar.documents.isEmpty()) {
                                i9++;
                            } else {
                                long longValue = qrcVar.documents.get(0).longValue();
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
                    imageReceiver.k1 = new f98((Object) zArr, (byte) 28);
                    lob f2 = at3.f(document, aje.U6, 0.3f, null);
                    TLRPC.PhotoSize y = og4.y(document.thumbs, yv7.p2, true, null, true);
                    imageReceiver.L(0);
                    imageReceiver.X(yt5.b(document), "160_160_nr", yt5.c(y, document), "160_160", f2, document.size, "tgs", r0, 1);
                    break;
                } else {
                    sy6.e0(i2).f1(str, false, r0 == null);
                    break;
                }
                break;
            default:
                String str3 = (String) obj3;
                s1d s1dVar = (s1d) obj2;
                z72 z72Var = (z72) obj;
                ctf[] ctfVarArr = ctf.f;
                ctf ctfVar = ctfVarArr[i2];
                if (ctfVar == null) {
                    ctfVar = new ctf(i2);
                    ctfVarArr[i2] = ctfVar;
                }
                ctfVar.d(str3, this.d, s1dVar.document, s1dVar, z72Var);
                break;
        }
    }

    public /* synthetic */ mn3(v47 v47Var, w47 w47Var, int i, u47 u47Var, boolean z) {
        this.a = (byte) 2;
        this.f = v47Var;
        this.c = w47Var;
        this.b = i;
        this.e = u47Var;
        this.d = z;
    }

    public /* synthetic */ mn3(gj7 gj7Var, tub tubVar, boolean z, int i, co1 co1Var) {
        this.a = (byte) 3;
        this.f = gj7Var;
        this.c = tubVar;
        this.d = z;
        this.b = i;
        this.e = co1Var;
    }

    public /* synthetic */ mn3(i68 i68Var, ca8 ca8Var, int i, boolean z, ow5 ow5Var) {
        this.a = (byte) 4;
        this.f = i68Var;
        this.c = ca8Var;
        this.b = i;
        this.d = z;
        this.e = ow5Var;
    }

    public /* synthetic */ mn3(vfa vfaVar, TLObject tLObject, hfa hfaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = vfaVar;
        this.e = tLObject;
        this.c = hfaVar;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ mn3(f5b f5bVar, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 6;
        this.f = f5bVar;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public /* synthetic */ mn3(o4f o4fVar, int i, q2e q2eVar, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = o4fVar;
        this.b = i;
        this.c = q2eVar;
        this.d = z;
        this.e = tLObject;
    }

    public /* synthetic */ mn3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 7;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
