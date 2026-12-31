// default package

import android.os.SystemClock;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class nf4 extends jh0 {
    public static volatile nf4[] s = new nf4[4];
    public final HashMap a;
    public final HashMap b;
    public final HashMap c;
    public final HashMap d;
    public long e;
    public final ArrayList f;
    public final ArrayList h;
    public final ArrayList n;
    public final ArrayList r;

    public nf4(int i) {
        super(i);
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = SystemClock.elapsedRealtime();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.r = new ArrayList();
    }

    public static int c(String str) {
        if (str != null && str.startsWith("FILE_REFERENCE_") && str.endsWith("_EXPIRED")) {
            try {
                return Integer.parseInt(str.substring(15, str.length() - 8));
            } catch (Exception unused) {
            }
        }
        return -1;
    }

    public static byte[] f(tcd tcdVar, l1c l1cVar, boolean[] zArr, l1c[] l1cVarArr) {
        byte[] g = g(tcdVar.document, null, l1cVar, zArr, l1cVarArr);
        if (g != null) {
            return g;
        }
        byte[] i = i(tcdVar.photo, l1cVar, zArr, l1cVarArr);
        if (i != null) {
            return i;
        }
        if (!tcdVar.attributes.isEmpty()) {
            int size = tcdVar.attributes.size();
            for (int i2 = 0; i2 < size; i2++) {
                ucd ucdVar = tcdVar.attributes.get(i2);
                if (ucdVar instanceof bdd) {
                    bdd bddVar = (bdd) ucdVar;
                    int size2 = bddVar.documents.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        byte[] g2 = g(bddVar.documents.get(i3), null, l1cVar, zArr, l1cVarArr);
                        if (g2 != null) {
                            return g2;
                        }
                    }
                }
            }
        }
        vjc vjcVar = tcdVar.cached_page;
        if (vjcVar != null) {
            int size3 = vjcVar.documents.size();
            int i4 = 0;
            while (true) {
                vjc vjcVar2 = tcdVar.cached_page;
                if (i4 < size3) {
                    byte[] g3 = g(vjcVar2.documents.get(i4), null, l1cVar, zArr, l1cVarArr);
                    if (g3 != null) {
                        return g3;
                    }
                    i4++;
                } else {
                    int size4 = vjcVar2.photos.size();
                    for (int i5 = 0; i5 < size4; i5++) {
                        byte[] i6 = i(tcdVar.cached_page.photos.get(i5), l1cVar, zArr, l1cVarArr);
                        if (i6 != null) {
                            return i6;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static byte[] g(TLRPC.Document document, ArrayList arrayList, l1c l1cVar, boolean[] zArr, l1c[] l1cVarArr) {
        if (document != null && l1cVar != null) {
            if (!(l1cVar instanceof m1c)) {
                int size = document.thumbs.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.PhotoSize photoSize = document.thumbs.get(i);
                    byte[] h = (photoSize == null || !(l1cVar instanceof o1c)) ? null : h(photoSize.location, l1cVar, zArr);
                    if (zArr != null && zArr[0]) {
                        m1c m1cVar = new m1c();
                        l1cVarArr[0] = m1cVar;
                        m1cVar.id = document.id;
                        m1cVar.volume_id = l1cVar.volume_id;
                        m1cVar.local_id = l1cVar.local_id;
                        m1cVar.access_hash = document.access_hash;
                        byte[] bArr = document.file_reference;
                        m1cVar.file_reference = bArr;
                        m1cVar.thumb_size = photoSize.type;
                        return bArr;
                    }
                    if (h != null) {
                        return h;
                    }
                }
            } else if (document.id == l1cVar.id) {
                if (zArr != null && l1cVarArr != null && document.access_hash != l1cVar.access_hash) {
                    m1c m1cVar2 = new m1c();
                    m1cVar2.id = document.id;
                    m1cVar2.access_hash = document.access_hash;
                    m1cVar2.file_reference = document.file_reference;
                    m1cVar2.thumb_size = l1cVar.thumb_size;
                    l1cVarArr[0] = m1cVar2;
                    zArr[0] = true;
                }
                return document.file_reference;
            }
            if (arrayList != null) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    byte[] g = g((TLRPC.Document) arrayList.get(i2), null, l1cVar, zArr, l1cVarArr);
                    if (g != null) {
                        return g;
                    }
                }
            }
        }
        return null;
    }

    public static byte[] h(TLRPC.FileLocation fileLocation, l1c l1cVar, boolean[] zArr) {
        if (fileLocation == null || !(l1cVar instanceof o1c) || fileLocation.local_id != l1cVar.local_id || fileLocation.volume_id != l1cVar.volume_id) {
            return null;
        }
        byte[] bArr = fileLocation.file_reference;
        if (bArr == null && zArr != null) {
            zArr[0] = true;
        }
        return bArr;
    }

    public static byte[] i(TLRPC.Photo photo, l1c l1cVar, boolean[] zArr, l1c[] l1cVarArr) {
        if (photo != null) {
            if (l1cVar instanceof r1c) {
                if (photo.id == l1cVar.id) {
                    return photo.file_reference;
                }
            } else if (l1cVar instanceof o1c) {
                int size = photo.sizes.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.PhotoSize photoSize = photo.sizes.get(i);
                    byte[] h = photoSize != null ? h(photoSize.location, l1cVar, zArr) : null;
                    if (zArr != null && zArr[0]) {
                        r1c r1cVar = new r1c();
                        l1cVarArr[0] = r1cVar;
                        r1cVar.id = photo.id;
                        r1cVar.volume_id = l1cVar.volume_id;
                        r1cVar.local_id = l1cVar.local_id;
                        r1cVar.access_hash = photo.access_hash;
                        byte[] bArr = photo.file_reference;
                        r1cVar.file_reference = bArr;
                        r1cVar.thumb_size = photoSize.type;
                        return bArr;
                    }
                    if (h != null) {
                        return h;
                    }
                }
            }
        }
        return null;
    }

    public static byte[] j(mfc mfcVar, l1c l1cVar, boolean[] zArr, l1c[] l1cVarArr) {
        TLRPC.Photo photo;
        byte[] bArr = null;
        if (mfcVar == null) {
            return null;
        }
        TLRPC.Document document = mfcVar.document;
        if (document != null) {
            bArr = g(document, mfcVar.alt_documents, l1cVar, zArr, l1cVarArr);
        } else {
            kyb kybVar = mfcVar.game;
            if (kybVar != null) {
                bArr = g(kybVar.document, null, l1cVar, zArr, l1cVarArr);
                if (bArr == null) {
                    bArr = i(mfcVar.game.photo, l1cVar, zArr, l1cVarArr);
                }
            } else {
                TLRPC.Photo photo2 = mfcVar.photo;
                if (photo2 != null) {
                    bArr = i(photo2, l1cVar, zArr, l1cVarArr);
                } else {
                    tcd tcdVar = mfcVar.webpage;
                    if (tcdVar != null) {
                        bArr = f(tcdVar, l1cVar, zArr, l1cVarArr);
                    }
                }
            }
        }
        return (bArr != null || (photo = mfcVar.video_cover) == null) ? bArr : i(photo, l1cVar, zArr, l1cVarArr);
    }

    public static byte[] k(hgc hgcVar, l1c l1cVar, boolean[] zArr, l1c[] l1cVarArr) {
        ArrayList<toc> arrayList;
        apc apcVar;
        mfc mfcVar;
        if (hgcVar == null) {
            return null;
        }
        byte[] j = j(hgcVar.attached_media, l1cVar, zArr, l1cVarArr);
        if (j == null && (apcVar = hgcVar.results) != null && (mfcVar = apcVar.solution_media) != null) {
            j = j(mfcVar, l1cVar, zArr, l1cVarArr);
        }
        if (j == null && (arrayList = hgcVar.poll.answers) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                toc tocVar = arrayList.get(i);
                i++;
                j = j(tocVar.media, l1cVar, zArr, l1cVarArr);
                if (j != null) {
                    break;
                }
            }
        }
        return j;
    }

    public static byte[] l(trc trcVar, l1c l1cVar, boolean[] zArr, l1c[] l1cVarArr) {
        if (trcVar == null) {
            return null;
        }
        ArrayList<TLRPC.Photo> arrayList = trcVar.photos;
        int size = arrayList.size();
        int i = 0;
        byte[] bArr = null;
        int i2 = 0;
        while (i2 < size) {
            TLRPC.Photo photo = arrayList.get(i2);
            i2++;
            bArr = i(photo, l1cVar, zArr, l1cVarArr);
            if (bArr != null) {
                return bArr;
            }
        }
        ArrayList<TLRPC.Document> arrayList2 = trcVar.documents;
        int size2 = arrayList2.size();
        while (i < size2) {
            TLRPC.Document document = arrayList2.get(i);
            i++;
            bArr = g(document, null, l1cVar, zArr, l1cVarArr);
            if (bArr != null) {
                break;
            }
        }
        return bArr;
    }

    public static nf4 n(int i) {
        nf4 nf4Var;
        nf4 nf4Var2 = s[i];
        if (nf4Var2 != null) {
            return nf4Var2;
        }
        synchronized (nf4.class) {
            nf4Var = s[i];
            if (nf4Var == null) {
                nf4[] nf4VarArr = s;
                nf4 nf4Var3 = new nf4(i);
                nf4VarArr[i] = nf4Var3;
                nf4Var = nf4Var3;
            }
        }
        return nf4Var;
    }

    public static String o(Object obj) {
        fac facVar;
        jfc jfcVar;
        bnc bncVar;
        if (obj instanceof e8b) {
            e8b e8bVar = (e8b) obj;
            if (e8bVar.a == null) {
                qe4.b("failed request reference can't find list in botpreview");
                return null;
            }
            mfc mfcVar = e8bVar.media;
            if (mfcVar.document != null) {
                return "botstory_doc_" + e8bVar.media.document.id;
            }
            if (mfcVar.photo != null) {
                return "botstory_photo_" + e8bVar.media.photo.id;
            }
            return "botstory_" + e8bVar.id;
        }
        if (obj instanceof e0d) {
            e0d e0dVar = (e0d) obj;
            if (e0dVar.dialogId == 0) {
                qe4.b("failed request reference can't find dialogId");
                return null;
            }
            return "story_" + e0dVar.dialogId + "_" + e0dVar.id;
        }
        if (obj instanceof gkd) {
            return "premium_promo";
        }
        if (obj instanceof blb) {
            return "available_reaction_" + ((blb) obj).reaction;
        }
        if (obj instanceof qlb) {
            return "bot_info_" + ((qlb) obj).user_id;
        }
        if (obj instanceof qkb) {
            return zo6.n(((mkb) obj).bot_id, "attach_menu_bot_");
        }
        if (obj instanceof z77) {
            z77 z77Var = (z77) obj;
            long w0 = z77.w0(z77Var.k);
            if (z77Var.D == 29 && (facVar = z77Var.k) != null && (jfcVar = facVar.fwd_from) != null && (bncVar = jfcVar.from_id) != null) {
                w0 = nth.n(bncVar);
            }
            return "message" + z77Var.Q1() + "_" + w0 + "_" + z77Var.r1 + "_" + z77.N1(z77Var.k);
        }
        if (obj instanceof fac) {
            fac facVar2 = (fac) obj;
            bnc bncVar2 = facVar2.peer_id;
            return "message" + facVar2.id + "_" + (bncVar2 != null ? bncVar2.channel_id : 0L) + "_" + facVar2.from_scheduled;
        }
        if (obj instanceof tcd) {
            return "webpage" + ((tcd) obj).id;
        }
        if (obj instanceof s8d) {
            return "user" + ((s8d) obj).id;
        }
        if (obj instanceof iqb) {
            return "chat" + ((iqb) obj).id;
        }
        if (obj instanceof String) {
            return "str".concat((String) obj);
        }
        if (obj instanceof dpd) {
            return "set" + ((dpd) obj).set.id;
        }
        if (obj instanceof szc) {
            return "set" + ((szc) obj).set.id;
        }
        if (obj instanceof q6c) {
            return "set" + ((q6c) obj).id;
        }
        if (obj instanceof mbd) {
            return "wallpaper" + ((mbd) obj).id;
        }
        if (obj instanceof c1d) {
            return "theme" + ((c1d) obj).id;
        }
        if (obj != null) {
            return String.valueOf(obj);
        }
        return null;
    }

    public static Pair p(Object[] objArr, Object obj) {
        boolean z;
        Object obj2 = objArr[0];
        if ((obj2 instanceof wee) || (((z = obj2 instanceof TLRPC.TL_messages_sendMedia)) && (((TLRPC.TL_messages_sendMedia) obj2).media instanceof d3c) && (obj instanceof ArrayList))) {
            return null;
        }
        if (z && (((TLRPC.TL_messages_sendMedia) obj2).media instanceof i3c) && (obj instanceof ArrayList)) {
            return null;
        }
        boolean z2 = obj2 instanceof y5e;
        if (z2 && (((y5e) obj2).media instanceof d3c) && (obj instanceof ArrayList)) {
            return null;
        }
        if (z2 && (((y5e) obj2).media instanceof i3c) && (obj instanceof ArrayList)) {
            return null;
        }
        if (obj2 instanceof e8b) {
            e8b e8bVar = (e8b) obj2;
            mfc mfcVar = e8bVar.media;
            if (mfcVar.document != null) {
                m1c m1cVar = new m1c();
                m1cVar.id = e8bVar.media.document.id;
                return new Pair(m1cVar, "botstory_doc_" + e8bVar.media.document.id);
            }
            if (mfcVar.photo == null) {
                return new Pair(new m1c(), "botstory_" + e8bVar.id);
            }
            r1c r1cVar = new r1c();
            r1cVar.id = e8bVar.media.photo.id;
            return new Pair(r1cVar, "botstory_photo_" + e8bVar.media.photo.id);
        }
        if (obj2 instanceof f0d) {
            f0d f0dVar = (f0d) obj2;
            m1c m1cVar2 = new m1c();
            m1cVar2.id = f0dVar.media.document.id;
            return new Pair(m1cVar2, "story_" + f0dVar.id);
        }
        if (obj2 instanceof m6c) {
            v2c v2cVar = ((m6c) obj2).media;
            if (v2cVar instanceof y2c) {
                y2c y2cVar = (y2c) v2cVar;
                m1c m1cVar3 = new m1c();
                m1cVar3.id = y2cVar.id.id;
                return new Pair(m1cVar3, "file_" + y2cVar.id.id);
            }
            if (v2cVar instanceof f3c) {
                f3c f3cVar = (f3c) v2cVar;
                r1c r1cVar2 = new r1c();
                r1cVar2.id = f3cVar.id.id;
                return new Pair(r1cVar2, "photo_" + f3cVar.id.id);
            }
        } else {
            if (obj2 instanceof y2c) {
                y2c y2cVar2 = (y2c) obj2;
                m1c m1cVar4 = new m1c();
                m1cVar4.id = y2cVar2.id.id;
                return new Pair(m1cVar4, "file_" + y2cVar2.id.id);
            }
            if (obj2 instanceof f3c) {
                f3c f3cVar2 = (f3c) obj2;
                r1c r1cVar3 = new r1c();
                r1cVar3.id = f3cVar2.id.id;
                return new Pair(r1cVar3, "photo_" + f3cVar2.id.id);
            }
            if (z) {
                v2c v2cVar2 = ((TLRPC.TL_messages_sendMedia) obj2).media;
                if (v2cVar2 instanceof y2c) {
                    y2c y2cVar3 = (y2c) v2cVar2;
                    m1c m1cVar5 = new m1c();
                    m1cVar5.id = y2cVar3.id.id;
                    return new Pair(m1cVar5, "file_" + y2cVar3.id.id);
                }
                if (v2cVar2 instanceof f3c) {
                    f3c f3cVar3 = (f3c) v2cVar2;
                    r1c r1cVar4 = new r1c();
                    r1cVar4.id = f3cVar3.id.id;
                    return new Pair(r1cVar4, "photo_" + f3cVar3.id.id);
                }
                if (v2cVar2 instanceof d3c) {
                    d3c d3cVar = (d3c) v2cVar2;
                    if (!(obj instanceof ArrayList) && d3cVar.extended_media.size() == 1) {
                        v2c v2cVar3 = d3cVar.extended_media.get(0);
                        if (v2cVar3 instanceof y2c) {
                            y2c y2cVar4 = (y2c) v2cVar3;
                            m1c m1cVar6 = new m1c();
                            m1cVar6.id = y2cVar4.id.id;
                            return new Pair(m1cVar6, "file_" + y2cVar4.id.id);
                        }
                        if (v2cVar3 instanceof f3c) {
                            f3c f3cVar4 = (f3c) v2cVar3;
                            r1c r1cVar5 = new r1c();
                            r1cVar5.id = f3cVar4.id.id;
                            return new Pair(r1cVar5, "photo_" + f3cVar4.id.id);
                        }
                    }
                }
            } else if (z2) {
                v2c v2cVar4 = ((y5e) obj2).media;
                if (v2cVar4 instanceof y2c) {
                    y2c y2cVar5 = (y2c) v2cVar4;
                    m1c m1cVar7 = new m1c();
                    m1cVar7.id = y2cVar5.id.id;
                    return new Pair(m1cVar7, "file_" + y2cVar5.id.id);
                }
                if (v2cVar4 instanceof f3c) {
                    f3c f3cVar5 = (f3c) v2cVar4;
                    r1c r1cVar6 = new r1c();
                    r1cVar6.id = f3cVar5.id.id;
                    return new Pair(r1cVar6, "photo_" + f3cVar5.id.id);
                }
                if (v2cVar4 instanceof d3c) {
                    d3c d3cVar2 = (d3c) v2cVar4;
                    if (!(obj instanceof ArrayList) && d3cVar2.extended_media.size() == 1) {
                        v2c v2cVar5 = d3cVar2.extended_media.get(0);
                        if (v2cVar5 instanceof y2c) {
                            y2c y2cVar6 = (y2c) v2cVar5;
                            m1c m1cVar8 = new m1c();
                            m1cVar8.id = y2cVar6.id.id;
                            return new Pair(m1cVar8, "file_" + y2cVar6.id.id);
                        }
                        if (v2cVar5 instanceof f3c) {
                            f3c f3cVar6 = (f3c) v2cVar5;
                            r1c r1cVar7 = new r1c();
                            r1cVar7.id = f3cVar6.id.id;
                            return new Pair(r1cVar7, "photo_" + f3cVar6.id.id);
                        }
                    }
                }
            } else if (obj2 instanceof y8e) {
                v2c v2cVar6 = ((y8e) obj2).media;
                if (v2cVar6 instanceof y2c) {
                    y2c y2cVar7 = (y2c) v2cVar6;
                    m1c m1cVar9 = new m1c();
                    m1cVar9.id = y2cVar7.id.id;
                    return new Pair(m1cVar9, "file_" + y2cVar7.id.id);
                }
                if (v2cVar6 instanceof f3c) {
                    f3c f3cVar7 = (f3c) v2cVar6;
                    r1c r1cVar8 = new r1c();
                    r1cVar8.id = f3cVar7.id.id;
                    return new Pair(r1cVar8, "photo_" + f3cVar7.id.id);
                }
            } else {
                if (obj2 instanceof w4c) {
                    w4c w4cVar = (w4c) obj2;
                    r1c r1cVar9 = new r1c();
                    r1cVar9.id = w4cVar.id;
                    return new Pair(r1cVar9, "photo_" + w4cVar.id);
                }
                if (obj2 instanceof c1c) {
                    c1c c1cVar = (c1c) obj2;
                    m1c m1cVar10 = new m1c();
                    m1cVar10.id = c1cVar.id;
                    return new Pair(m1cVar10, "file_" + c1cVar.id);
                }
                if (obj2 instanceof k7e) {
                    v2c v2cVar7 = ((k7e) obj2).answer.input_media;
                    if (v2cVar7 instanceof y2c) {
                        y2c y2cVar8 = (y2c) v2cVar7;
                        m1c m1cVar11 = new m1c();
                        m1cVar11.id = y2cVar8.id.id;
                        return new Pair(m1cVar11, "file_" + y2cVar8.id.id);
                    }
                    if (v2cVar7 instanceof f3c) {
                        f3c f3cVar8 = (f3c) v2cVar7;
                        r1c r1cVar10 = new r1c();
                        r1cVar10.id = f3cVar8.id.id;
                        return new Pair(r1cVar10, "photo_" + f3cVar8.id.id);
                    }
                } else {
                    if (obj2 instanceof jee) {
                        jee jeeVar = (jee) obj2;
                        m1c m1cVar12 = new m1c();
                        m1cVar12.id = jeeVar.id.id;
                        return new Pair(m1cVar12, "file_" + jeeVar.id.id);
                    }
                    if (obj2 instanceof kee) {
                        kee keeVar = (kee) obj2;
                        m1c m1cVar13 = new m1c();
                        m1cVar13.id = keeVar.id.id;
                        return new Pair(m1cVar13, "file_" + keeVar.id.id);
                    }
                    if (obj2 instanceof ole) {
                        ole oleVar = (ole) obj2;
                        m1c m1cVar14 = new m1c();
                        m1cVar14.id = oleVar.sticker.document.id;
                        return new Pair(m1cVar14, "file_" + oleVar.sticker.document.id);
                    }
                    if (obj2 instanceof b9e) {
                        b9e b9eVar = (b9e) obj2;
                        m1c m1cVar15 = new m1c();
                        m1cVar15.id = b9eVar.id.id;
                        return new Pair(m1cVar15, "file_" + b9eVar.id.id);
                    }
                    if (obj2 instanceof j9e) {
                        e7c e7cVar = ((j9e) obj2).media;
                        if (e7cVar instanceof f7c) {
                            f7c f7cVar = (f7c) e7cVar;
                            m1c m1cVar16 = new m1c();
                            m1cVar16.id = f7cVar.id.id;
                            return new Pair(m1cVar16, "file_" + f7cVar.id.id);
                        }
                        if (e7cVar instanceof g7c) {
                            g7c g7cVar = (g7c) e7cVar;
                            r1c r1cVar11 = new r1c();
                            r1cVar11.id = g7cVar.id.id;
                            return new Pair(r1cVar11, "photo_" + g7cVar.id.id);
                        }
                    } else {
                        if (obj2 instanceof o1c) {
                            o1c o1cVar = (o1c) obj2;
                            return new Pair(o1cVar, "loc_" + o1cVar.local_id + "_" + o1cVar.volume_id);
                        }
                        if (obj2 instanceof m1c) {
                            m1c m1cVar17 = (m1c) obj2;
                            return new Pair(m1cVar17, "file_" + m1cVar17.id);
                        }
                        if (obj2 instanceof r1c) {
                            r1c r1cVar12 = (r1c) obj2;
                            return new Pair(r1cVar12, "photo_" + r1cVar12.id);
                        }
                        if (obj2 instanceof q1c) {
                            q1c q1cVar = (q1c) obj2;
                            return new Pair(q1cVar, "avatar_" + q1cVar.id);
                        }
                    }
                }
            }
        }
        return null;
    }

    public static boolean r(String str) {
        if ("FILEREF_EXPIRED".equals(str) || "FILE_REFERENCE_EXPIRED".equals(str) || "FILE_REFERENCE_EMPTY".equals(str)) {
            return true;
        }
        return str != null && str.startsWith("FILE_REFERENCE_");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002d, code lost:
    
        if ((r1 instanceof y2c) != false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0046, code lost:
    
        if ((r1 instanceof y2c) != false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x005f, code lost:
    
        if ((r1 instanceof y2c) != false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0078, code lost:
    
        if ((r1 instanceof y2c) != false) goto L157;
     */
    /* JADX WARN: Removed duplicated region for block: B:157:0x022a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean w(byte[] bArr, l1c l1cVar, l1c l1cVar2, Object... objArr) {
        String str;
        Object obj = objArr[0];
        if (obj instanceof f0d) {
            ((f0d) obj).media.document.file_reference = bArr;
            return true;
        }
        if (!(obj instanceof m6c)) {
            if (objArr.length >= 2) {
                Object obj2 = objArr[1];
                if (obj2 instanceof TLRPC.TL_messages_sendMedia) {
                    if (((TLRPC.TL_messages_sendMedia) obj2).media instanceof d3c) {
                        if (!(obj instanceof f3c)) {
                        }
                    }
                }
            }
            if (objArr.length >= 2) {
                Object obj3 = objArr[1];
                if (obj3 instanceof TLRPC.TL_messages_sendMedia) {
                    if (((TLRPC.TL_messages_sendMedia) obj3).media instanceof i3c) {
                        if (!(obj instanceof f3c)) {
                        }
                    }
                }
            }
            if (objArr.length >= 2) {
                Object obj4 = objArr[1];
                if (obj4 instanceof y5e) {
                    if (((y5e) obj4).media instanceof d3c) {
                        if (!(obj instanceof f3c)) {
                        }
                    }
                }
            }
            if (objArr.length >= 2) {
                Object obj5 = objArr[1];
                if (obj5 instanceof y5e) {
                    if (((y5e) obj5).media instanceof i3c) {
                        if (!(obj instanceof f3c)) {
                        }
                    }
                }
            }
            if (obj instanceof TLRPC.TL_messages_sendMedia) {
                v2c v2cVar = ((TLRPC.TL_messages_sendMedia) obj).media;
                if (!(v2cVar instanceof y2c)) {
                    if (v2cVar instanceof f3c) {
                        f3c f3cVar = (f3c) v2cVar;
                        if (!Arrays.equals(f3cVar.id.file_reference, bArr)) {
                            f3cVar.id.file_reference = bArr;
                            return true;
                        }
                    }
                    return true;
                }
                y2c y2cVar = (y2c) v2cVar;
                if (!Arrays.equals(y2cVar.id.file_reference, bArr)) {
                    y2cVar.id.file_reference = bArr;
                    return true;
                }
            } else if (obj instanceof y5e) {
                v2c v2cVar2 = ((y5e) obj).media;
                if (!(v2cVar2 instanceof y2c)) {
                    if (v2cVar2 instanceof f3c) {
                        f3c f3cVar2 = (f3c) v2cVar2;
                        if (!Arrays.equals(f3cVar2.id.file_reference, bArr)) {
                            f3cVar2.id.file_reference = bArr;
                            return true;
                        }
                    }
                    return true;
                }
                y2c y2cVar2 = (y2c) v2cVar2;
                if (!Arrays.equals(y2cVar2.id.file_reference, bArr)) {
                    y2cVar2.id.file_reference = bArr;
                    return true;
                }
            } else if (obj instanceof y8e) {
                v2c v2cVar3 = ((y8e) obj).media;
                if (!(v2cVar3 instanceof y2c)) {
                    if (v2cVar3 instanceof f3c) {
                        f3c f3cVar3 = (f3c) v2cVar3;
                        if (!Arrays.equals(f3cVar3.id.file_reference, bArr)) {
                            f3cVar3.id.file_reference = bArr;
                            return true;
                        }
                    }
                    return true;
                }
                y2c y2cVar3 = (y2c) v2cVar3;
                if (!Arrays.equals(y2cVar3.id.file_reference, bArr)) {
                    y2cVar3.id.file_reference = bArr;
                    return true;
                }
            } else if (obj instanceof k7e) {
                v2c v2cVar4 = ((k7e) obj).answer.input_media;
                if (!(v2cVar4 instanceof y2c)) {
                    if (v2cVar4 instanceof f3c) {
                        f3c f3cVar4 = (f3c) v2cVar4;
                        if (!Arrays.equals(f3cVar4.id.file_reference, bArr)) {
                            f3cVar4.id.file_reference = bArr;
                            return true;
                        }
                    }
                    return true;
                }
                y2c y2cVar4 = (y2c) v2cVar4;
                if (!Arrays.equals(y2cVar4.id.file_reference, bArr)) {
                    y2cVar4.id.file_reference = bArr;
                    return true;
                }
            } else if (obj instanceof jee) {
                jee jeeVar = (jee) obj;
                if (!Arrays.equals(jeeVar.id.file_reference, bArr)) {
                    jeeVar.id.file_reference = bArr;
                    return true;
                }
            } else if (obj instanceof kee) {
                kee keeVar = (kee) obj;
                if (!Arrays.equals(keeVar.id.file_reference, bArr)) {
                    keeVar.id.file_reference = bArr;
                    return true;
                }
            } else if (obj instanceof ole) {
                ole oleVar = (ole) obj;
                if (!Arrays.equals(oleVar.sticker.document.file_reference, bArr)) {
                    oleVar.sticker.document.file_reference = bArr;
                    return true;
                }
            } else if (obj instanceof b9e) {
                b9e b9eVar = (b9e) obj;
                if (!Arrays.equals(b9eVar.id.file_reference, bArr)) {
                    b9eVar.id.file_reference = bArr;
                    return true;
                }
            } else {
                if (!(obj instanceof j9e)) {
                    Object obj6 = objArr[1];
                    if (obj6 instanceof wd4) {
                        wd4 wd4Var = (wd4) obj6;
                        if (l1cVar != null) {
                            if (!Arrays.equals(wd4Var.U.file_reference, l1cVar.file_reference)) {
                                str = n21.a ? Utilities.f(wd4Var.U.file_reference) : null;
                                wd4Var.U = l1cVar;
                                if (n21.a) {
                                    r1 = Utilities.f(l1cVar.file_reference);
                                }
                                if (n21.a) {
                                    qe4.b("debug_loading: from fileref cache updated fileref from " + str + " to " + r1);
                                }
                            }
                        } else if (!Arrays.equals(l1cVar2.file_reference, bArr)) {
                            String f = n21.a ? Utilities.f(wd4Var.U.file_reference) : null;
                            l1c l1cVar3 = wd4Var.U;
                            l1cVar2.file_reference = bArr;
                            l1cVar3.file_reference = bArr;
                            r1 = n21.a ? Utilities.f(bArr) : null;
                            str = f;
                            if (n21.a) {
                            }
                        }
                    }
                    return true;
                }
                e7c e7cVar = ((j9e) obj).media;
                if (!(e7cVar instanceof f7c)) {
                    if (e7cVar instanceof g7c) {
                        g7c g7cVar = (g7c) e7cVar;
                        if (!Arrays.equals(g7cVar.id.file_reference, bArr)) {
                            g7cVar.id.file_reference = bArr;
                            return true;
                        }
                    }
                    return true;
                }
                f7c f7cVar = (f7c) e7cVar;
                if (!Arrays.equals(f7cVar.id.file_reference, bArr)) {
                    f7cVar.id.file_reference = bArr;
                    return true;
                }
            }
        }
        return false;
    }

    public final void a(ArrayList arrayList, TLObject tLObject, jxb jxbVar) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            mf4 mf4Var = (mf4) arrayList.get(i);
            s(mf4Var.a, mf4Var.b, tLObject, jxbVar, i == size + (-1), false);
            i++;
        }
        arrayList.clear();
    }

    public final kf4 b(String str) {
        HashMap hashMap = this.c;
        kf4 kf4Var = (kf4) hashMap.get(str);
        if (kf4Var == null || Math.abs(System.currentTimeMillis() - kf4Var.b) < 60000) {
            return kf4Var;
        }
        hashMap.remove(str);
        return null;
    }

    public final byte[] d(iqb iqbVar, l1c l1cVar, boolean[] zArr, l1c[] l1cVarArr) {
        wsb wsbVar;
        if (iqbVar == null || (wsbVar = iqbVar.photo) == null) {
            return null;
        }
        if (!(l1cVar instanceof o1c) && !(l1cVar instanceof q1c)) {
            return null;
        }
        if (l1cVar instanceof q1c) {
            zArr[0] = true;
            if (q(null, iqbVar, false, l1cVar, l1cVarArr, zArr)) {
                return new byte[0];
            }
            return null;
        }
        byte[] h = h(wsbVar.photo_small, l1cVar, zArr);
        if (q(null, iqbVar, false, l1cVar, l1cVarArr, zArr)) {
            return new byte[0];
        }
        if (h == null) {
            return q(null, iqbVar, true, l1cVar, l1cVarArr, zArr) ? new byte[0] : h(iqbVar.photo.photo_big, l1cVar, zArr);
        }
        return h;
    }

    public final byte[] e(s8d s8dVar, l1c l1cVar, boolean[] zArr, l1c[] l1cVarArr) {
        q9d q9dVar = s8dVar.photo;
        if (q9dVar == null || !(l1cVar instanceof o1c)) {
            return null;
        }
        byte[] h = h(q9dVar.photo_small, l1cVar, zArr);
        if (q(s8dVar, null, false, l1cVar, l1cVarArr, zArr)) {
            return new byte[0];
        }
        if (h == null) {
            return q(s8dVar, null, true, l1cVar, l1cVarArr, zArr) ? new byte[0] : h(s8dVar.photo.photo_big, l1cVar, zArr);
        }
        return h;
    }

    /* JADX WARN: Removed duplicated region for block: B:187:0x02e2 A[LOOP:6: B:181:0x02b4->B:187:0x02e2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x048c A[EDGE_INSN: B:188:0x048c->B:21:0x048c BREAK  A[LOOP:6: B:181:0x02b4->B:187:0x02e2], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair m(l1c l1cVar, String str, TLObject tLObject, Object... objArr) {
        l1c[] l1cVarArr;
        boolean[] zArr;
        byte[] bArr;
        e0d e0dVar;
        mfc mfcVar;
        mfc mfcVar2;
        TLRPC.Document document;
        TLRPC.Photo photo;
        TLRPC.Photo photo2;
        byte[] d;
        int i;
        l1c l1cVar2;
        Pair m;
        l1c l1cVar3 = null;
        if ((l1cVar instanceof o1c) || (l1cVar instanceof q1c) || (l1cVar instanceof m1c)) {
            l1cVarArr = new l1c[1];
            zArr = new boolean[1];
        } else {
            l1cVarArr = null;
            zArr = null;
        }
        if (str == null || (m = m(l1cVar, null, tLObject, objArr)) == null) {
            bArr = null;
        } else {
            bArr = (byte[]) m.first;
            Object obj = m.second;
            if (obj != null && l1cVarArr != null) {
                l1cVarArr[0] = (l1c) obj;
            }
        }
        if (tLObject instanceof e8b) {
            mfc mfcVar3 = ((e8b) tLObject).media;
            TLRPC.Document document2 = mfcVar3.document;
            if (document2 != null) {
                bArr = g(document2, mfcVar3.alt_documents, l1cVar, zArr, l1cVarArr);
            } else {
                TLRPC.Photo photo3 = mfcVar3.photo;
                if (photo3 != null) {
                    bArr = i(photo3, l1cVar, zArr, l1cVarArr);
                }
            }
        } else if (tLObject instanceof pnd) {
            pnd pndVar = (pnd) tLObject;
            if (pndVar.messages.isEmpty()) {
                boolean z = n21.a;
                qe4.b("empty messages, file ref not found");
            } else {
                int size = pndVar.messages.size();
                for (int i2 = 0; i2 < size; i2++) {
                    fac facVar = pndVar.messages.get(i2);
                    mfc mfcVar4 = facVar.media;
                    if (mfcVar4 instanceof egc) {
                        egc egcVar = (egc) mfcVar4;
                        for (0; i < egcVar.extended_media.size(); i + 1) {
                            gfc gfcVar = egcVar.extended_media.get(i);
                            if (gfcVar instanceof hfc) {
                                bArr = j(((hfc) gfcVar).media, l1cVar, zArr, l1cVarArr);
                            }
                            i = bArr == null ? i + 1 : 0;
                        }
                    } else {
                        trc trcVar = facVar.rich_message;
                        if (trcVar != null) {
                            bArr = l(trcVar, l1cVar, zArr, l1cVarArr);
                        } else if (mfcVar4 instanceof hgc) {
                            bArr = k((hgc) mfcVar4, l1cVar, zArr, l1cVarArr);
                        } else if (mfcVar4 != null) {
                            bArr = j(mfcVar4, l1cVar, zArr, l1cVarArr);
                        } else {
                            gac gacVar = facVar.action;
                            if ((gacVar instanceof yac) || (gacVar instanceof tdc)) {
                                bArr = i(gacVar.photo, l1cVar, zArr, l1cVarArr);
                            }
                        }
                    }
                }
                if (bArr == null) {
                    getMessagesStorage().x1(pndVar.messages.get(0), pndVar.users, pndVar.chats, true);
                    boolean z2 = n21.a;
                    qe4.b("file ref not found in messages, replacing message");
                }
            }
        } else if (tLObject instanceof gkd) {
            ArrayList<TLRPC.Document> arrayList = ((gkd) tLObject).videos;
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                TLRPC.Document document3 = arrayList.get(i3);
                i3++;
                bArr = g(document3, null, l1cVar, zArr, l1cVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof gld) {
            gld gldVar = (gld) tLObject;
            getMediaDataController().A1(gldVar.hash, (int) (System.currentTimeMillis() / 1000), gldVar.reactions, false);
            ArrayList<blb> arrayList2 = gldVar.reactions;
            int size3 = arrayList2.size();
            int i4 = 0;
            while (i4 < size3) {
                blb blbVar = arrayList2.get(i4);
                i4++;
                blb blbVar2 = blbVar;
                byte[] g = g(blbVar2.static_icon, null, l1cVar, zArr, l1cVarArr);
                if (g != null || (g = g(blbVar2.appear_animation, null, l1cVar, zArr, l1cVarArr)) != null || (g = g(blbVar2.select_animation, null, l1cVar, zArr, l1cVarArr)) != null || (g = g(blbVar2.activate_animation, null, l1cVar, zArr, l1cVarArr)) != null || (g = g(blbVar2.effect_animation, null, l1cVar, zArr, l1cVarArr)) != null || (g = g(blbVar2.around_animation, null, l1cVar, zArr, l1cVarArr)) != null) {
                    bArr = g;
                    break;
                }
                bArr = g(blbVar2.center_icon, null, l1cVar, zArr, l1cVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof kud) {
            kud kudVar = (kud) tLObject;
            getMessagesController().o4(kudVar.users, false);
            getMessagesController().h4(kudVar.chats, false);
            t8d t8dVar = kudVar.full_user;
            qlb qlbVar = t8dVar.bot_info;
            if (qlbVar != null) {
                getMessagesStorage().r2(t8dVar, true);
                if (bArr == null) {
                    bArr = g(qlbVar.description_document, null, l1cVar, zArr, l1cVarArr);
                }
                if (bArr == null) {
                    bArr = i(qlbVar.description_photo, l1cVar, zArr, l1cVarArr);
                }
            }
        } else if (tLObject instanceof tkb) {
            ArrayList<okb> arrayList3 = ((tkb) tLObject).bot.icons;
            int size4 = arrayList3.size();
            int i5 = 0;
            while (i5 < size4) {
                okb okbVar = arrayList3.get(i5);
                i5++;
                bArr = g(okbVar.icon, null, l1cVar, zArr, l1cVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof ljd) {
            ljd ljdVar = (ljd) tLObject;
            try {
                oia.f1 = ljdVar;
                oia.z();
            } catch (Exception e) {
                qe4.g(e, true);
            }
            try {
                ws7.e().k(ws7.Z4, new Object[0]);
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
            try {
                TLRPC.Document document4 = ljdVar.document;
                if (document4 != null) {
                    bArr = document4.file_reference;
                    m1c m1cVar = new m1c();
                    TLRPC.Document document5 = ljdVar.document;
                    m1cVar.id = document5.id;
                    m1cVar.access_hash = document5.access_hash;
                    m1cVar.file_reference = document5.file_reference;
                    m1cVar.thumb_size = "";
                    l1cVarArr = new l1c[]{m1cVar};
                }
            } catch (Exception e3) {
                qe4.g(e3, true);
                bArr = null;
            }
            if (bArr == null) {
                bArr = g(ljdVar.document, null, l1cVar, zArr, l1cVarArr);
            }
            if (bArr == null) {
                bArr = g(ljdVar.sticker, null, l1cVar, zArr, l1cVarArr);
            }
        } else if (tLObject instanceof spd) {
            spd spdVar = (spd) tLObject;
            getMessagesController().h4(spdVar.chats, false);
            getMessagesController().o4(spdVar.users, false);
            bArr = f(spdVar.webpage, l1cVar, zArr, l1cVarArr);
        } else if (tLObject instanceof tcd) {
            bArr = f((tcd) tLObject, l1cVar, zArr, l1cVarArr);
        } else if (tLObject instanceof nfd) {
            nfd nfdVar = (nfd) tLObject;
            int size5 = nfdVar.wallpapers.size();
            for (int i6 = 0; i6 < size5; i6++) {
                bArr = g(nfdVar.wallpapers.get(i6).document, null, l1cVar, zArr, l1cVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof mbd) {
            bArr = g(((mbd) tLObject).document, null, l1cVar, zArr, l1cVarArr);
        } else if (tLObject instanceof c1d) {
            bArr = g(((c1d) tLObject).document, null, l1cVar, zArr, l1cVarArr);
        } else if (tLObject instanceof Vector) {
            Vector vector = (Vector) tLObject;
            if (!vector.objects.isEmpty()) {
                int size6 = vector.objects.size();
                for (int i7 = 0; i7 < size6; i7++) {
                    Object obj2 = vector.objects.get(i7);
                    if (obj2 instanceof y1d) {
                        d = g(((y1d) obj2).document, null, l1cVar, zArr, l1cVarArr);
                    } else if (!(obj2 instanceof s8d)) {
                        if (obj2 instanceof iqb) {
                            d = d((iqb) obj2, l1cVar, zArr, l1cVarArr);
                        }
                        if (bArr == null) {
                            break;
                        }
                    } else {
                        d = e((s8d) obj2, l1cVar, zArr, l1cVarArr);
                    }
                    bArr = d;
                    if (bArr == null) {
                    }
                }
            }
        } else if (tLObject instanceof wld) {
            wld wldVar = (wld) tLObject;
            if (!wldVar.chats.isEmpty()) {
                int size7 = wldVar.chats.size();
                for (int i8 = 0; i8 < size7; i8++) {
                    bArr = d(wldVar.chats.get(i8), l1cVar, zArr, l1cVarArr);
                    if (bArr != null) {
                        break;
                    }
                }
            }
        } else if (tLObject instanceof pod) {
            pod podVar = (pod) tLObject;
            int size8 = podVar.gifs.size();
            for (int i9 = 0; i9 < size8; i9++) {
                bArr = g(podVar.gifs.get(i9), null, l1cVar, zArr, l1cVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof dpd) {
            dpd dpdVar = (dpd) tLObject;
            if (bArr == null) {
                int size9 = dpdVar.documents.size();
                for (int i10 = 0; i10 < size9; i10++) {
                    bArr = g(dpdVar.documents.get(i10), null, l1cVar, zArr, l1cVarArr);
                    if (bArr != null) {
                        break;
                    }
                }
            }
        } else if (tLObject instanceof iod) {
            iod iodVar = (iod) tLObject;
            int size10 = iodVar.stickers.size();
            for (int i11 = 0; i11 < size10; i11++) {
                bArr = g(iodVar.stickers.get(i11), null, l1cVar, zArr, l1cVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof wmd) {
            wmd wmdVar = (wmd) tLObject;
            int size11 = wmdVar.stickers.size();
            for (int i12 = 0; i12 < size11; i12++) {
                bArr = g(wmdVar.stickers.get(i12), null, l1cVar, zArr, l1cVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof ksd) {
            ksd ksdVar = (ksd) tLObject;
            int size12 = ksdVar.photos.size();
            for (int i13 = 0; i13 < size12; i13++) {
                bArr = i(ksdVar.photos.get(i13), l1cVar, zArr, l1cVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof itd) {
            itd itdVar = (itd) tLObject;
            if (itdVar.stories.isEmpty() || (mfcVar = (e0dVar = itdVar.stories.get(0)).media) == null) {
                e0dVar = null;
            } else {
                if (bArr == null && (photo2 = mfcVar.photo) != null) {
                    bArr = i(photo2, l1cVar, zArr, l1cVarArr);
                }
                if (bArr == null && (photo = e0dVar.media.video_cover) != null) {
                    bArr = i(photo, l1cVar, zArr, l1cVarArr);
                }
                if (bArr == null && (document = (mfcVar2 = e0dVar.media).document) != null) {
                    bArr = g(document, mfcVar2.alt_documents, l1cVar, zArr, l1cVarArr);
                }
            }
            Object obj3 = objArr[1];
            if (obj3 instanceof wd4) {
                Object obj4 = ((wd4) obj3).o0;
                if (obj4 instanceof e0d) {
                    e0d e0dVar2 = (e0d) obj4;
                    if (e0dVar == null) {
                        m7d m7dVar = new m7d();
                        m7dVar.peer = getMessagesController().C1(e0dVar2.dialogId);
                        g0d g0dVar = new g0d();
                        m7dVar.story = g0dVar;
                        g0dVar.id = e0dVar2.id;
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(m7dVar);
                        getMessagesController().c4(arrayList4, null, null, false, 0);
                    } else {
                        s8d b2 = getMessagesController().b2(Long.valueOf(e0dVar2.dialogId));
                        if (b2 != null && b2.contact) {
                            gg7.w1(this.currentAccount).S1().k.k(e0dVar2.dialogId, e0dVar);
                        }
                    }
                    if (e0dVar != null && bArr == null) {
                        m7d m7dVar2 = new m7d();
                        m7dVar2.peer = gg7.w1(this.currentAccount).C1(e0dVar2.dialogId);
                        m7dVar2.story = e0dVar;
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(m7dVar2);
                        gg7.w1(this.currentAccount).c4(arrayList5, null, null, false, 0);
                    }
                }
            }
        }
        if (bArr == null) {
            return null;
        }
        if (l1cVarArr != null && (l1cVar2 = l1cVarArr[0]) != null) {
            l1cVar3 = l1cVar2;
        }
        return new Pair(bArr, l1cVar3);
    }

    public final boolean q(s8d s8dVar, iqb iqbVar, boolean z, l1c l1cVar, l1c[] l1cVarArr, boolean[] zArr) {
        h4c n4cVar;
        h4c h4cVar;
        if (zArr == null || !zArr[0]) {
            return false;
        }
        q1c q1cVar = new q1c();
        long j = l1cVar.volume_id;
        q1cVar.id = j;
        q1cVar.volume_id = j;
        q1cVar.local_id = l1cVar.local_id;
        q1cVar.big = z;
        if (s8dVar == null) {
            if (!gd2.T(iqbVar)) {
                n4cVar = new n4c();
                n4cVar.chat_id = iqbVar.id;
            } else if (iqbVar.access_hash != 0 || iqbVar.fromMessageDialogId == 0 || iqbVar.fromMessageId == 0) {
                n4cVar = new j4c();
                n4cVar.channel_id = iqbVar.id;
                n4cVar.access_hash = iqbVar.access_hash;
            } else {
                k4c k4cVar = new k4c();
                k4cVar.channel_id = iqbVar.id;
                k4cVar.peer = getMessagesController().n1(iqbVar.fromMessageDialogId);
                k4cVar.msg_id = iqbVar.fromMessageId;
                n4cVar = k4cVar;
            }
            q1cVar.photo_id = iqbVar.photo.photo_id;
            h4cVar = n4cVar;
        } else if (s8dVar.access_hash != 0 || s8dVar.fromMessageId == 0 || s8dVar.fromMessageDialogId == 0) {
            h4cVar = new r4c();
            h4cVar.user_id = s8dVar.id;
            h4cVar.access_hash = s8dVar.access_hash;
            q1cVar.photo_id = s8dVar.photo.photo_id;
        } else {
            h4cVar = new s4c();
            h4cVar.user_id = s8dVar.id;
            h4cVar.peer = getMessagesController().n1(s8dVar.fromMessageDialogId);
            h4cVar.msg_id = s8dVar.fromMessageId;
            q1cVar.photo_id = s8dVar.photo.photo_id;
        }
        q1cVar.peer = h4cVar;
        l1cVarArr[0] = q1cVar;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0705  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x07ad  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x07c4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0032  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v46 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(String str, String str2, TLObject tLObject, jxb jxbVar, boolean z, boolean z2) {
        String str3;
        String str4;
        jxb jxbVar2;
        boolean z3;
        ArrayList arrayList;
        boolean[] zArr;
        boolean z4;
        boolean[] zArr2;
        ArrayList arrayList2;
        int i;
        boolean z5;
        int i2;
        e0d e0dVar;
        e0d e0dVar2;
        boolean z6;
        Object obj;
        lf4 lf4Var;
        HashMap hashMap;
        mfc mfcVar;
        TLRPC.Document document;
        TLRPC.Photo photo;
        TLRPC.Photo photo2;
        TLRPC.Document document2;
        int i3;
        int i4;
        byte[] g;
        ArrayList arrayList3;
        long j;
        int i5;
        byte[] i6;
        int i7;
        int i8;
        int i9;
        boolean z7 = tLObject instanceof gkd;
        if (z7) {
            str4 = "premium_promo";
        } else if (tLObject instanceof nfd) {
            str4 = "wallpaper";
        } else if (tLObject instanceof pod) {
            str4 = "gif";
        } else if (tLObject instanceof iod) {
            str4 = "recent";
        } else if (tLObject instanceof wmd) {
            str4 = "fav";
        } else {
            str3 = str2;
            HashMap hashMap2 = this.c;
            ?? r12 = 1;
            if (str2 != null) {
                HashMap hashMap3 = this.b;
                ArrayList arrayList4 = (ArrayList) hashMap3.get(str2);
                if (arrayList4 != null) {
                    int size = arrayList4.size();
                    int i10 = 0;
                    z3 = false;
                    while (i10 < size) {
                        lf4 lf4Var2 = (lf4) arrayList4.get(i10);
                        if (lf4Var2.d) {
                            i8 = size;
                            i9 = i10;
                        } else {
                            i8 = size;
                            i9 = i10;
                            if (s(lf4Var2.c, null, tLObject, jxbVar, z && !z3, z2)) {
                                z3 = true;
                            }
                        }
                        i10 = i9 + 1;
                        size = i8;
                    }
                    jxbVar2 = jxbVar;
                    if (z3 && ((kf4) hashMap2.get(str3)) == null) {
                        kf4 kf4Var = new kf4();
                        kf4Var.a = tLObject;
                        kf4Var.b = System.currentTimeMillis();
                        hashMap2.put(str3, kf4Var);
                    }
                    hashMap3.remove(str2);
                    HashMap hashMap4 = this.a;
                    arrayList = (ArrayList) hashMap4.get(str);
                    if (arrayList == null) {
                        return z3;
                    }
                    int size2 = arrayList.size();
                    boolean[] zArr3 = null;
                    int i11 = 0;
                    l1c[] l1cVarArr = null;
                    byte[] bArr = null;
                    while (i11 < size2) {
                        lf4 lf4Var3 = (lf4) arrayList.get(i11);
                        if (lf4Var3.d) {
                            arrayList2 = arrayList;
                            i = size2;
                            z5 = z7;
                            hashMap = hashMap2;
                            z6 = r12;
                            i2 = i11;
                        } else {
                            if (jxbVar2 == null || !n21.a) {
                                zArr = zArr3;
                            } else {
                                Object[] objArr = lf4Var3.b;
                                zArr = zArr3;
                                if (objArr.length > r12) {
                                    Object obj2 = objArr[r12];
                                    if (obj2 instanceof wd4) {
                                        qe4.d("debug_loading: " + ((wd4) obj2).I0.getName() + " can't update file reference: " + jxbVar2.code + " " + jxbVar2.text);
                                    }
                                }
                            }
                            l1c l1cVar = lf4Var3.a;
                            if ((l1cVar instanceof o1c) || (l1cVar instanceof q1c) || (l1cVar instanceof m1c)) {
                                z4 = true;
                                l1cVarArr = new l1c[1];
                                zArr2 = new boolean[1];
                            } else {
                                zArr2 = zArr;
                                z4 = true;
                            }
                            lf4Var3.d = z4;
                            if (tLObject instanceof e8b) {
                                mfc mfcVar2 = ((e8b) tLObject).media;
                                arrayList2 = arrayList;
                                TLRPC.Document document3 = mfcVar2.document;
                                if (document3 != null) {
                                    bArr = g(document3, mfcVar2.alt_documents, l1cVar, zArr2, l1cVarArr);
                                } else {
                                    TLRPC.Photo photo3 = mfcVar2.photo;
                                    if (photo3 != null) {
                                        bArr = i(photo3, l1cVar, zArr2, l1cVarArr);
                                    }
                                }
                                i = size2;
                                lf4Var = lf4Var3;
                                z5 = z7;
                            } else {
                                arrayList2 = arrayList;
                                if (tLObject instanceof pnd) {
                                    pnd pndVar = (pnd) tLObject;
                                    if (pndVar.messages.isEmpty()) {
                                        i = size2;
                                        z5 = z7;
                                        boolean z8 = n21.a;
                                        qe4.b("empty messages, file ref not found");
                                    } else {
                                        int size3 = pndVar.messages.size();
                                        int i12 = 0;
                                        while (true) {
                                            if (i12 >= size3) {
                                                i = size2;
                                                z5 = z7;
                                                i5 = 0;
                                                break;
                                            }
                                            int i13 = size3;
                                            fac facVar = pndVar.messages.get(i12);
                                            mfc mfcVar3 = facVar.media;
                                            i = size2;
                                            if (mfcVar3 instanceof egc) {
                                                egc egcVar = (egc) mfcVar3;
                                                z5 = z7;
                                                int i14 = 0;
                                                while (i14 < egcVar.extended_media.size()) {
                                                    gfc gfcVar = egcVar.extended_media.get(i14);
                                                    egc egcVar2 = egcVar;
                                                    if (gfcVar instanceof hfc) {
                                                        bArr = j(((hfc) gfcVar).media, lf4Var3.a, zArr2, l1cVarArr);
                                                    }
                                                    if (bArr != null) {
                                                        break;
                                                    }
                                                    i14++;
                                                    egcVar = egcVar2;
                                                }
                                            } else {
                                                z5 = z7;
                                                trc trcVar = facVar.rich_message;
                                                if (trcVar != null) {
                                                    i6 = l(trcVar, lf4Var3.a, zArr2, l1cVarArr);
                                                } else if (mfcVar3 instanceof hgc) {
                                                    i6 = k((hgc) mfcVar3, lf4Var3.a, zArr2, l1cVarArr);
                                                } else if (mfcVar3 != null) {
                                                    i6 = j(mfcVar3, lf4Var3.a, zArr2, l1cVarArr);
                                                } else {
                                                    gac gacVar = facVar.action;
                                                    if ((gacVar instanceof yac) || (gacVar instanceof tdc)) {
                                                        i6 = i(gacVar.photo, lf4Var3.a, zArr2, l1cVarArr);
                                                    }
                                                }
                                                bArr = i6;
                                            }
                                            if (bArr != null) {
                                                if (z) {
                                                    i7 = 0;
                                                    getMessagesStorage().x1(facVar, pndVar.users, pndVar.chats, false);
                                                } else {
                                                    i7 = 0;
                                                }
                                                i5 = i7;
                                            } else {
                                                i12++;
                                                size3 = i13;
                                                size2 = i;
                                                z7 = z5;
                                            }
                                        }
                                        if (bArr == null) {
                                            getMessagesStorage().x1(pndVar.messages.get(i5), pndVar.users, pndVar.chats, true);
                                            boolean z9 = n21.a;
                                            qe4.b("file ref not found in messages, replacing message");
                                        }
                                    }
                                } else {
                                    i = size2;
                                    z5 = z7;
                                    if (z5) {
                                        ArrayList<TLRPC.Document> arrayList5 = ((gkd) tLObject).videos;
                                        int size4 = arrayList5.size();
                                        int i15 = 0;
                                        while (i15 < size4) {
                                            TLRPC.Document document4 = arrayList5.get(i15);
                                            i15++;
                                            bArr = g(document4, null, lf4Var3.a, zArr2, l1cVarArr);
                                            if (bArr != null) {
                                                break;
                                            }
                                        }
                                    } else {
                                        long j2 = 1000;
                                        if (tLObject instanceof gld) {
                                            gld gldVar = (gld) tLObject;
                                            getMediaDataController().A1(gldVar.hash, (int) (System.currentTimeMillis() / 1000), gldVar.reactions, false);
                                            ArrayList<blb> arrayList6 = gldVar.reactions;
                                            int size5 = arrayList6.size();
                                            int i16 = 0;
                                            while (i16 < size5) {
                                                blb blbVar = arrayList6.get(i16);
                                                i16++;
                                                blb blbVar2 = blbVar;
                                                byte[] g2 = g(blbVar2.static_icon, null, lf4Var3.a, zArr2, l1cVarArr);
                                                if (g2 != null || (g2 = g(blbVar2.appear_animation, null, lf4Var3.a, zArr2, l1cVarArr)) != null || (g2 = g(blbVar2.select_animation, null, lf4Var3.a, zArr2, l1cVarArr)) != null || (g2 = g(blbVar2.activate_animation, null, lf4Var3.a, zArr2, l1cVarArr)) != null || (g2 = g(blbVar2.effect_animation, null, lf4Var3.a, zArr2, l1cVarArr)) != null || (g2 = g(blbVar2.around_animation, null, lf4Var3.a, zArr2, l1cVarArr)) != null) {
                                                    bArr = g2;
                                                    break;
                                                }
                                                byte[] g3 = g(blbVar2.center_icon, null, lf4Var3.a, zArr2, l1cVarArr);
                                                bArr = g3;
                                                if (g3 != null) {
                                                    break;
                                                }
                                            }
                                        } else if (tLObject instanceof kud) {
                                            kud kudVar = (kud) tLObject;
                                            getMessagesController().o4(kudVar.users, false);
                                            getMessagesController().h4(kudVar.chats, false);
                                            t8d t8dVar = kudVar.full_user;
                                            qlb qlbVar = t8dVar.bot_info;
                                            if (qlbVar != null) {
                                                getMessagesStorage().r2(t8dVar, true);
                                                bArr = g(qlbVar.description_document, null, lf4Var3.a, zArr2, l1cVarArr);
                                                if (bArr != null) {
                                                    i2 = i11;
                                                    hashMap = hashMap2;
                                                    zArr3 = zArr2;
                                                    z6 = true;
                                                } else {
                                                    bArr = i(qlbVar.description_photo, lf4Var3.a, zArr2, l1cVarArr);
                                                }
                                            }
                                        } else {
                                            if (tLObject instanceof tkb) {
                                                mkb mkbVar = ((tkb) tLObject).bot;
                                                ArrayList<okb> arrayList7 = mkbVar.icons;
                                                int size6 = arrayList7.size();
                                                int i17 = 0;
                                                while (true) {
                                                    if (i17 >= size6) {
                                                        j = j2;
                                                        break;
                                                    }
                                                    okb okbVar = arrayList7.get(i17);
                                                    i17++;
                                                    j = j2;
                                                    bArr = g(okbVar.icon, null, lf4Var3.a, zArr2, l1cVarArr);
                                                    if (bArr != null) {
                                                        break;
                                                    }
                                                    j2 = j;
                                                }
                                                if (z) {
                                                    ukb ukbVar = getMediaDataController().b;
                                                    ArrayList<mkb> arrayList8 = new ArrayList<>(ukbVar.bots);
                                                    int i18 = 0;
                                                    while (true) {
                                                        if (i18 >= arrayList8.size()) {
                                                            i2 = i11;
                                                            break;
                                                        }
                                                        i2 = i11;
                                                        if (arrayList8.get(i18).bot_id == mkbVar.bot_id) {
                                                            arrayList8.set(i18, mkbVar);
                                                            break;
                                                        }
                                                        i18++;
                                                        i11 = i2;
                                                    }
                                                    ukbVar.bots = arrayList8;
                                                    getMediaDataController().y1(ukbVar, ukbVar.hash, (int) (System.currentTimeMillis() / j), false);
                                                } else {
                                                    i2 = i11;
                                                }
                                            } else {
                                                i2 = i11;
                                                if (tLObject instanceof ljd) {
                                                    ljd ljdVar = (ljd) tLObject;
                                                    try {
                                                        oia.f1 = ljdVar;
                                                        oia.z();
                                                    } catch (Exception e) {
                                                        qe4.g(e, true);
                                                    }
                                                    try {
                                                        ws7.e().k(ws7.Z4, new Object[0]);
                                                    } catch (Exception e2) {
                                                        qe4.g(e2, true);
                                                    }
                                                    try {
                                                        TLRPC.Document document5 = ljdVar.document;
                                                        if (document5 != null) {
                                                            bArr = document5.file_reference;
                                                            m1c m1cVar = new m1c();
                                                            TLRPC.Document document6 = ljdVar.document;
                                                            m1cVar.id = document6.id;
                                                            m1cVar.access_hash = document6.access_hash;
                                                            m1cVar.file_reference = document6.file_reference;
                                                            m1cVar.thumb_size = "";
                                                            l1cVarArr = new l1c[]{m1cVar};
                                                        }
                                                    } catch (Exception e3) {
                                                        qe4.g(e3, true);
                                                        bArr = null;
                                                    }
                                                    if (bArr == null) {
                                                        arrayList3 = null;
                                                        bArr = g(ljdVar.document, null, lf4Var3.a, zArr2, l1cVarArr);
                                                    } else {
                                                        arrayList3 = null;
                                                    }
                                                    if (bArr == null) {
                                                        g = g(ljdVar.sticker, arrayList3, lf4Var3.a, zArr2, l1cVarArr);
                                                        bArr = g;
                                                    }
                                                } else if (tLObject instanceof spd) {
                                                    spd spdVar = (spd) tLObject;
                                                    getMessagesController().h4(spdVar.chats, false);
                                                    getMessagesController().o4(spdVar.users, false);
                                                    bArr = f(spdVar.webpage, lf4Var3.a, zArr2, l1cVarArr);
                                                } else if (tLObject instanceof tcd) {
                                                    bArr = f((tcd) tLObject, l1cVar, zArr2, l1cVarArr);
                                                } else if (tLObject instanceof nfd) {
                                                    nfd nfdVar = (nfd) tLObject;
                                                    int size7 = nfdVar.wallpapers.size();
                                                    int i19 = 0;
                                                    while (true) {
                                                        if (i19 >= size7) {
                                                            break;
                                                        }
                                                        byte[] g4 = g(nfdVar.wallpapers.get(i19).document, null, lf4Var3.a, zArr2, l1cVarArr);
                                                        if (g4 != null) {
                                                            bArr = g4;
                                                            break;
                                                        }
                                                        i19++;
                                                        bArr = g4;
                                                    }
                                                    if (bArr != null && z) {
                                                        getMessagesStorage().v1(1, nfdVar.wallpapers);
                                                    }
                                                } else {
                                                    if (tLObject instanceof mbd) {
                                                        mbd mbdVar = (mbd) tLObject;
                                                        g = g(mbdVar.document, null, l1cVar, zArr2, l1cVarArr);
                                                        if (g != null && z) {
                                                            ArrayList arrayList9 = new ArrayList();
                                                            arrayList9.add(mbdVar);
                                                            getMessagesStorage().v1(0, arrayList9);
                                                        }
                                                    } else if (tLObject instanceof c1d) {
                                                        c1d c1dVar = (c1d) tLObject;
                                                        g = g(c1dVar.document, null, l1cVar, zArr2, l1cVarArr);
                                                        if (g != null && z) {
                                                            pm.h3(new xx3((Object) c1dVar, (byte) 23));
                                                        }
                                                    } else if (tLObject instanceof Vector) {
                                                        Vector vector = (Vector) tLObject;
                                                        if (!vector.objects.isEmpty()) {
                                                            int size8 = vector.objects.size();
                                                            int i20 = 0;
                                                            while (i20 < size8) {
                                                                Object obj3 = vector.objects.get(i20);
                                                                if (obj3 instanceof y1d) {
                                                                    i3 = size8;
                                                                    i4 = i20;
                                                                    bArr = g(((y1d) obj3).document, null, lf4Var3.a, zArr2, l1cVarArr);
                                                                } else if (obj3 instanceof s8d) {
                                                                    s8d s8dVar = (s8d) obj3;
                                                                    byte[] e4 = e(s8dVar, lf4Var3.a, zArr2, l1cVarArr);
                                                                    if (!z || e4 == null) {
                                                                        i3 = size8;
                                                                        i4 = i20;
                                                                    } else {
                                                                        ArrayList arrayList10 = new ArrayList();
                                                                        arrayList10.add(s8dVar);
                                                                        i3 = size8;
                                                                        i4 = i20;
                                                                        getMessagesStorage().s1(arrayList10, null, true, true);
                                                                        pm.h3(new ly3(this, s8dVar, (byte) 27));
                                                                    }
                                                                    bArr = e4;
                                                                } else {
                                                                    i3 = size8;
                                                                    i4 = i20;
                                                                    if (obj3 instanceof iqb) {
                                                                        final iqb iqbVar = (iqb) obj3;
                                                                        byte[] d = d(iqbVar, lf4Var3.a, zArr2, l1cVarArr);
                                                                        if (z && d != null) {
                                                                            ArrayList arrayList11 = new ArrayList();
                                                                            arrayList11.add(iqbVar);
                                                                            getMessagesStorage().s1(null, arrayList11, true, true);
                                                                            final byte b = 0;
                                                                            pm.h3(new Runnable(this) { // from class: jf4
                                                                                public final /* synthetic */ nf4 b;

                                                                                {
                                                                                    this.b = this;
                                                                                }

                                                                                @Override // java.lang.Runnable
                                                                                public final void run() {
                                                                                    byte b2 = b;
                                                                                    iqb iqbVar2 = iqbVar;
                                                                                    nf4 nf4Var = this.b;
                                                                                    switch (b2) {
                                                                                        case 0:
                                                                                            nf4Var.getMessagesController().f4(false, iqbVar2);
                                                                                            break;
                                                                                        default:
                                                                                            nf4Var.getMessagesController().f4(false, iqbVar2);
                                                                                            break;
                                                                                    }
                                                                                }
                                                                            });
                                                                        }
                                                                        bArr = d;
                                                                    }
                                                                }
                                                                if (bArr != null) {
                                                                    break;
                                                                }
                                                                i20 = i4 + 1;
                                                                size8 = i3;
                                                            }
                                                        }
                                                    } else if (tLObject instanceof wld) {
                                                        wld wldVar = (wld) tLObject;
                                                        if (!wldVar.chats.isEmpty()) {
                                                            int size9 = wldVar.chats.size();
                                                            int i21 = 0;
                                                            while (true) {
                                                                if (i21 >= size9) {
                                                                    break;
                                                                }
                                                                final iqb iqbVar2 = wldVar.chats.get(i21);
                                                                bArr = d(iqbVar2, lf4Var3.a, zArr2, l1cVarArr);
                                                                if (bArr == null) {
                                                                    i21++;
                                                                } else if (z) {
                                                                    ArrayList arrayList12 = new ArrayList();
                                                                    arrayList12.add(iqbVar2);
                                                                    final byte b2 = 1;
                                                                    getMessagesStorage().s1(null, arrayList12, true, true);
                                                                    pm.h3(new Runnable(this) { // from class: jf4
                                                                        public final /* synthetic */ nf4 b;

                                                                        {
                                                                            this.b = this;
                                                                        }

                                                                        @Override // java.lang.Runnable
                                                                        public final void run() {
                                                                            byte b22 = b2;
                                                                            iqb iqbVar22 = iqbVar2;
                                                                            nf4 nf4Var = this.b;
                                                                            switch (b22) {
                                                                                case 0:
                                                                                    nf4Var.getMessagesController().f4(false, iqbVar22);
                                                                                    break;
                                                                                default:
                                                                                    nf4Var.getMessagesController().f4(false, iqbVar22);
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                }
                                                            }
                                                        }
                                                    } else if (tLObject instanceof pod) {
                                                        pod podVar = (pod) tLObject;
                                                        int size10 = podVar.gifs.size();
                                                        int i22 = 0;
                                                        while (true) {
                                                            if (i22 >= size10) {
                                                                break;
                                                            }
                                                            byte[] g5 = g(podVar.gifs.get(i22), null, lf4Var3.a, zArr2, l1cVarArr);
                                                            if (g5 != null) {
                                                                bArr = g5;
                                                                break;
                                                            }
                                                            i22++;
                                                            bArr = g5;
                                                        }
                                                        if (z) {
                                                            getMediaDataController().B1(0, podVar.gifs, true, 0, true);
                                                        }
                                                    } else if (tLObject instanceof dpd) {
                                                        dpd dpdVar = (dpd) tLObject;
                                                        if (bArr == null) {
                                                            int size11 = dpdVar.documents.size();
                                                            int i23 = 0;
                                                            while (true) {
                                                                if (i23 >= size11) {
                                                                    break;
                                                                }
                                                                byte[] g6 = g(dpdVar.documents.get(i23), null, lf4Var3.a, zArr2, l1cVarArr);
                                                                if (g6 != null) {
                                                                    bArr = g6;
                                                                    break;
                                                                }
                                                                i23++;
                                                                bArr = g6;
                                                            }
                                                        }
                                                        if (z) {
                                                            pm.h3(new ly3(this, dpdVar, (byte) 28));
                                                        }
                                                    } else if (tLObject instanceof iod) {
                                                        iod iodVar = (iod) tLObject;
                                                        int size12 = iodVar.stickers.size();
                                                        int i24 = 0;
                                                        while (true) {
                                                            if (i24 >= size12) {
                                                                break;
                                                            }
                                                            byte[] g7 = g(iodVar.stickers.get(i24), null, lf4Var3.a, zArr2, l1cVarArr);
                                                            if (g7 != null) {
                                                                bArr = g7;
                                                                break;
                                                            }
                                                            i24++;
                                                            bArr = g7;
                                                        }
                                                        if (z) {
                                                            getMediaDataController().B1(0, iodVar.stickers, false, 0, true);
                                                        }
                                                    } else if (tLObject instanceof wmd) {
                                                        wmd wmdVar = (wmd) tLObject;
                                                        int size13 = wmdVar.stickers.size();
                                                        int i25 = 0;
                                                        while (true) {
                                                            if (i25 >= size13) {
                                                                break;
                                                            }
                                                            byte[] g8 = g(wmdVar.stickers.get(i25), null, lf4Var3.a, zArr2, l1cVarArr);
                                                            if (g8 != null) {
                                                                bArr = g8;
                                                                break;
                                                            }
                                                            i25++;
                                                            bArr = g8;
                                                        }
                                                        if (z) {
                                                            getMediaDataController().B1(2, wmdVar.stickers, false, 0, true);
                                                        }
                                                    } else if (tLObject instanceof ksd) {
                                                        ksd ksdVar = (ksd) tLObject;
                                                        int size14 = ksdVar.photos.size();
                                                        for (int i26 = 0; i26 < size14; i26++) {
                                                            bArr = i(ksdVar.photos.get(i26), lf4Var3.a, zArr2, l1cVarArr);
                                                            if (bArr != null) {
                                                                break;
                                                            }
                                                        }
                                                    } else if (tLObject instanceof itd) {
                                                        itd itdVar = (itd) tLObject;
                                                        if (itdVar.stories.isEmpty()) {
                                                            e0dVar = null;
                                                        } else {
                                                            e0dVar2 = itdVar.stories.get(0);
                                                            if (bArr != null || (document2 = e0dVar2.music) == null) {
                                                                e0dVar = null;
                                                            } else {
                                                                e0dVar = null;
                                                                bArr = g(document2, null, lf4Var3.a, zArr2, l1cVarArr);
                                                            }
                                                            mfc mfcVar4 = e0dVar2.media;
                                                            if (mfcVar4 != null) {
                                                                if (bArr == null && (photo2 = mfcVar4.photo) != null) {
                                                                    bArr = i(photo2, lf4Var3.a, zArr2, l1cVarArr);
                                                                }
                                                                if (bArr == null && (photo = e0dVar2.media.video_cover) != null) {
                                                                    bArr = i(photo, lf4Var3.a, zArr2, l1cVarArr);
                                                                }
                                                                if (bArr == null && (document = (mfcVar = e0dVar2.media).document) != null) {
                                                                    bArr = g(document, mfcVar.alt_documents, lf4Var3.a, zArr2, l1cVarArr);
                                                                }
                                                                z6 = true;
                                                                obj = lf4Var3.b[1];
                                                                if (obj instanceof wd4) {
                                                                    Object obj4 = ((wd4) obj).o0;
                                                                    if (obj4 instanceof e0d) {
                                                                        e0d e0dVar3 = (e0d) obj4;
                                                                        if (e0dVar2 == null) {
                                                                            m7d m7dVar = new m7d();
                                                                            lf4Var = lf4Var3;
                                                                            m7dVar.peer = getMessagesController().C1(e0dVar3.dialogId);
                                                                            g0d g0dVar = new g0d();
                                                                            m7dVar.story = g0dVar;
                                                                            g0dVar.id = e0dVar3.id;
                                                                            ArrayList arrayList13 = new ArrayList();
                                                                            arrayList13.add(m7dVar);
                                                                            getMessagesController().c4(arrayList13, null, null, false, 0);
                                                                        } else {
                                                                            lf4Var = lf4Var3;
                                                                            s8d b22 = getMessagesController().b2(Long.valueOf(e0dVar3.dialogId));
                                                                            if (b22 != null && b22.contact) {
                                                                                gg7.w1(this.currentAccount).S1().k.k(e0dVar3.dialogId, e0dVar2);
                                                                            }
                                                                        }
                                                                        if (e0dVar2 != null && bArr == null) {
                                                                            m7d m7dVar2 = new m7d();
                                                                            hashMap = hashMap2;
                                                                            m7dVar2.peer = gg7.w1(this.currentAccount).C1(e0dVar3.dialogId);
                                                                            m7dVar2.story = e0dVar2;
                                                                            ArrayList arrayList14 = new ArrayList();
                                                                            arrayList14.add(m7dVar2);
                                                                            gg7.w1(this.currentAccount).c4(arrayList14, null, null, false, 0);
                                                                            if (bArr != null) {
                                                                                v(lf4Var.b);
                                                                            } else if (t(lf4Var, bArr, l1cVarArr != null ? l1cVarArr[0] : null, z2)) {
                                                                                zArr3 = zArr2;
                                                                                z3 = z6;
                                                                            }
                                                                            zArr3 = zArr2;
                                                                        }
                                                                        hashMap = hashMap2;
                                                                        if (bArr != null) {
                                                                        }
                                                                        zArr3 = zArr2;
                                                                    }
                                                                }
                                                                lf4Var = lf4Var3;
                                                                hashMap = hashMap2;
                                                                if (bArr != null) {
                                                                }
                                                                zArr3 = zArr2;
                                                            }
                                                        }
                                                        e0dVar2 = e0dVar;
                                                        z6 = true;
                                                        obj = lf4Var3.b[1];
                                                        if (obj instanceof wd4) {
                                                        }
                                                        lf4Var = lf4Var3;
                                                        hashMap = hashMap2;
                                                        if (bArr != null) {
                                                        }
                                                        zArr3 = zArr2;
                                                    }
                                                    bArr = g;
                                                }
                                            }
                                            lf4Var = lf4Var3;
                                            hashMap = hashMap2;
                                            z6 = true;
                                            if (bArr != null) {
                                            }
                                            zArr3 = zArr2;
                                        }
                                    }
                                }
                                lf4Var = lf4Var3;
                            }
                            i2 = i11;
                            hashMap = hashMap2;
                            z6 = true;
                            if (bArr != null) {
                            }
                            zArr3 = zArr2;
                        }
                        i11 = i2 + 1;
                        jxbVar2 = jxbVar;
                        hashMap2 = hashMap;
                        arrayList = arrayList2;
                        r12 = z6;
                        size2 = i;
                        z7 = z5;
                    }
                    HashMap hashMap5 = hashMap2;
                    hashMap4.remove(str);
                    if (z3 && ((kf4) hashMap5.get(str)) == null) {
                        kf4 kf4Var2 = new kf4();
                        kf4Var2.a = tLObject;
                        kf4Var2.b = System.currentTimeMillis();
                        hashMap5.put(str, kf4Var2);
                    }
                    return z3;
                }
            }
            jxbVar2 = jxbVar;
            z3 = false;
            HashMap hashMap42 = this.a;
            arrayList = (ArrayList) hashMap42.get(str);
            if (arrayList == null) {
            }
        }
        str3 = str4;
        HashMap hashMap22 = this.c;
        ?? r122 = 1;
        if (str2 != null) {
        }
        jxbVar2 = jxbVar;
        z3 = false;
        HashMap hashMap422 = this.a;
        arrayList = (ArrayList) hashMap422.get(str);
        if (arrayList == null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t(final lf4 lf4Var, byte[] bArr, l1c l1cVar, boolean z) {
        Object[] objArr;
        String str;
        f3c f3cVar;
        int indexOf;
        f3c f3cVar2;
        int indexOf2;
        int indexOf3;
        boolean z2 = n21.a;
        StringBuilder sb = new StringBuilder("fileref updated for ");
        final byte b = 0;
        sb.append(lf4Var.b[0]);
        sb.append(" ");
        dd8.q(lf4Var.c, sb);
        Object[] objArr2 = lf4Var.b;
        Object obj = objArr2[0];
        final byte b2 = 1;
        if (obj instanceof f0d) {
            ((f0d) obj).media.document.file_reference = bArr;
            return true;
        }
        boolean z3 = obj instanceof m6c;
        final byte b3 = 3;
        HashMap hashMap = this.d;
        if (z3) {
            wee weeVar = (wee) objArr2[1];
            Object[] objArr3 = (Object[]) hashMap.get(weeVar);
            if (objArr3 != null) {
                m6c m6cVar = (m6c) lf4Var.b[0];
                v2c v2cVar = m6cVar.media;
                if (v2cVar instanceof y2c) {
                    y2c y2cVar = (y2c) v2cVar;
                    if (!z || !Arrays.equals(y2cVar.id.file_reference, bArr)) {
                        y2cVar.id.file_reference = bArr;
                        indexOf3 = weeVar.multi_media.indexOf(m6cVar);
                        if (indexOf3 >= 0) {
                            ArrayList arrayList = (ArrayList) objArr3[3];
                            arrayList.set(indexOf3, null);
                            boolean z4 = true;
                            for (int i = 0; i < arrayList.size(); i++) {
                                if (arrayList.get(i) != null) {
                                    z4 = false;
                                }
                            }
                            if (z4) {
                                hashMap.remove(weeVar);
                                pm.h3(new cf4(this, weeVar, objArr3, b2));
                                return true;
                            }
                        }
                    }
                    return false;
                }
                if (v2cVar instanceof f3c) {
                    f3c f3cVar3 = (f3c) v2cVar;
                    if (!z || !Arrays.equals(f3cVar3.id.file_reference, bArr)) {
                        f3cVar3.id.file_reference = bArr;
                    }
                    return false;
                }
                indexOf3 = weeVar.multi_media.indexOf(m6cVar);
                if (indexOf3 >= 0) {
                }
            }
            return true;
        }
        final byte b4 = 2;
        if (objArr2.length >= 2) {
            Object obj2 = objArr2[1];
            if (obj2 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) obj2;
                if ((tL_messages_sendMedia.media instanceof d3c) && ((obj instanceof f3c) || (obj instanceof y2c))) {
                    Object[] objArr4 = (Object[]) hashMap.get(tL_messages_sendMedia);
                    if (objArr4 != null) {
                        Object obj3 = lf4Var.b[0];
                        if (obj3 instanceof y2c) {
                            y2c y2cVar2 = (y2c) obj3;
                            if (!z || !Arrays.equals(y2cVar2.id.file_reference, bArr)) {
                                y2cVar2.id.file_reference = bArr;
                                f3cVar2 = y2cVar2;
                                indexOf2 = ((d3c) tL_messages_sendMedia.media).extended_media.indexOf(f3cVar2);
                                if (indexOf2 >= 0) {
                                    ArrayList arrayList2 = (ArrayList) objArr4[3];
                                    arrayList2.set(indexOf2, null);
                                    boolean z5 = true;
                                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                        if (arrayList2.get(i2) != null) {
                                            z5 = false;
                                        }
                                    }
                                    if (z5) {
                                        hashMap.remove(tL_messages_sendMedia);
                                        pm.h3(new ff4(this, tL_messages_sendMedia, objArr4, b2));
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                        if (obj3 instanceof f3c) {
                            f3c f3cVar4 = (f3c) obj3;
                            if (!z || !Arrays.equals(f3cVar4.id.file_reference, bArr)) {
                                f3cVar4.id.file_reference = bArr;
                                f3cVar2 = f3cVar4;
                            }
                            return false;
                        }
                        f3cVar2 = null;
                        indexOf2 = ((d3c) tL_messages_sendMedia.media).extended_media.indexOf(f3cVar2);
                        if (indexOf2 >= 0) {
                        }
                    }
                    return true;
                }
            }
        }
        if (objArr2.length >= 2) {
            Object obj4 = objArr2[1];
            if (obj4 instanceof y5e) {
                y5e y5eVar = (y5e) obj4;
                if ((y5eVar.media instanceof d3c) && ((obj instanceof f3c) || (obj instanceof y2c))) {
                    Object[] objArr5 = (Object[]) hashMap.get(y5eVar);
                    if (objArr5 != null) {
                        Object obj5 = lf4Var.b[0];
                        if (obj5 instanceof y2c) {
                            y2c y2cVar3 = (y2c) obj5;
                            if (!z || !Arrays.equals(y2cVar3.id.file_reference, bArr)) {
                                y2cVar3.id.file_reference = bArr;
                                f3cVar = y2cVar3;
                                indexOf = ((d3c) y5eVar.media).extended_media.indexOf(f3cVar);
                                if (indexOf >= 0) {
                                    ArrayList arrayList3 = (ArrayList) objArr5[3];
                                    arrayList3.set(indexOf, null);
                                    boolean z6 = true;
                                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                                        if (arrayList3.get(i3) != null) {
                                            z6 = false;
                                        }
                                    }
                                    if (z6) {
                                        hashMap.remove(y5eVar);
                                        pm.h3(new gf4(this, y5eVar, objArr5, b2));
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                        if (obj5 instanceof f3c) {
                            f3c f3cVar5 = (f3c) obj5;
                            if (!z || !Arrays.equals(f3cVar5.id.file_reference, bArr)) {
                                f3cVar5.id.file_reference = bArr;
                                f3cVar = f3cVar5;
                            }
                            return false;
                        }
                        f3cVar = null;
                        indexOf = ((d3c) y5eVar.media).extended_media.indexOf(f3cVar);
                        if (indexOf >= 0) {
                        }
                    }
                    return true;
                }
            }
        }
        if (obj instanceof TLRPC.TL_messages_sendMedia) {
            v2c v2cVar2 = ((TLRPC.TL_messages_sendMedia) obj).media;
            if (!(v2cVar2 instanceof y2c)) {
                if (v2cVar2 instanceof f3c) {
                    f3c f3cVar6 = (f3c) v2cVar2;
                    if (!z || !Arrays.equals(f3cVar6.id.file_reference, bArr)) {
                        f3cVar6.id.file_reference = bArr;
                    }
                }
                pm.h3(new Runnable(this) { // from class: if4
                    public final /* synthetic */ nf4 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b;
                        lf4 lf4Var2 = lf4Var;
                        nf4 nf4Var = this.b;
                        switch (b5) {
                            case 0:
                                hba sendMessagesHelper = nf4Var.getSendMessagesHelper();
                                Object[] objArr6 = lf4Var2.b;
                                TLMethod tLMethod = (TLMethod) objArr6[0];
                                z77 z77Var = (z77) objArr6[1];
                                String str2 = (String) objArr6[2];
                                waa waaVar = (waa) objArr6[3];
                                boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                Object[] objArr7 = lf4Var2.b;
                                sendMessagesHelper.N(tLMethod, z77Var, str2, waaVar, booleanValue, (waa) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                break;
                            case 1:
                                hba sendMessagesHelper2 = nf4Var.getSendMessagesHelper();
                                Object[] objArr8 = lf4Var2.b;
                                TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                z77 z77Var2 = (z77) objArr8[1];
                                String str3 = (String) objArr8[2];
                                waa waaVar2 = (waa) objArr8[3];
                                boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                Object[] objArr9 = lf4Var2.b;
                                sendMessagesHelper2.N(tLMethod2, z77Var2, str3, waaVar2, booleanValue2, (waa) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                break;
                            case 2:
                                hba sendMessagesHelper3 = nf4Var.getSendMessagesHelper();
                                Object[] objArr10 = lf4Var2.b;
                                TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                z77 z77Var3 = (z77) objArr10[1];
                                String str4 = (String) objArr10[2];
                                waa waaVar3 = (waa) objArr10[3];
                                boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                Object[] objArr11 = lf4Var2.b;
                                sendMessagesHelper3.N(tLMethod3, z77Var3, str4, waaVar3, booleanValue3, (waa) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                break;
                            default:
                                hba sendMessagesHelper4 = nf4Var.getSendMessagesHelper();
                                Object[] objArr12 = lf4Var2.b;
                                TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                z77 z77Var4 = (z77) objArr12[1];
                                String str5 = (String) objArr12[2];
                                waa waaVar4 = (waa) objArr12[3];
                                boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                Object[] objArr13 = lf4Var2.b;
                                sendMessagesHelper4.N(tLMethod4, z77Var4, str5, waaVar4, booleanValue4, (waa) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                break;
                        }
                    }
                });
                return true;
            }
            y2c y2cVar4 = (y2c) v2cVar2;
            if (!z || !Arrays.equals(y2cVar4.id.file_reference, bArr)) {
                y2cVar4.id.file_reference = bArr;
                pm.h3(new Runnable(this) { // from class: if4
                    public final /* synthetic */ nf4 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b;
                        lf4 lf4Var2 = lf4Var;
                        nf4 nf4Var = this.b;
                        switch (b5) {
                            case 0:
                                hba sendMessagesHelper = nf4Var.getSendMessagesHelper();
                                Object[] objArr6 = lf4Var2.b;
                                TLMethod tLMethod = (TLMethod) objArr6[0];
                                z77 z77Var = (z77) objArr6[1];
                                String str2 = (String) objArr6[2];
                                waa waaVar = (waa) objArr6[3];
                                boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                Object[] objArr7 = lf4Var2.b;
                                sendMessagesHelper.N(tLMethod, z77Var, str2, waaVar, booleanValue, (waa) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                break;
                            case 1:
                                hba sendMessagesHelper2 = nf4Var.getSendMessagesHelper();
                                Object[] objArr8 = lf4Var2.b;
                                TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                z77 z77Var2 = (z77) objArr8[1];
                                String str3 = (String) objArr8[2];
                                waa waaVar2 = (waa) objArr8[3];
                                boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                Object[] objArr9 = lf4Var2.b;
                                sendMessagesHelper2.N(tLMethod2, z77Var2, str3, waaVar2, booleanValue2, (waa) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                break;
                            case 2:
                                hba sendMessagesHelper3 = nf4Var.getSendMessagesHelper();
                                Object[] objArr10 = lf4Var2.b;
                                TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                z77 z77Var3 = (z77) objArr10[1];
                                String str4 = (String) objArr10[2];
                                waa waaVar3 = (waa) objArr10[3];
                                boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                Object[] objArr11 = lf4Var2.b;
                                sendMessagesHelper3.N(tLMethod3, z77Var3, str4, waaVar3, booleanValue3, (waa) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                break;
                            default:
                                hba sendMessagesHelper4 = nf4Var.getSendMessagesHelper();
                                Object[] objArr12 = lf4Var2.b;
                                TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                z77 z77Var4 = (z77) objArr12[1];
                                String str5 = (String) objArr12[2];
                                waa waaVar4 = (waa) objArr12[3];
                                boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                Object[] objArr13 = lf4Var2.b;
                                sendMessagesHelper4.N(tLMethod4, z77Var4, str5, waaVar4, booleanValue4, (waa) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                break;
                        }
                    }
                });
                return true;
            }
        } else if (obj instanceof y5e) {
            v2c v2cVar3 = ((y5e) obj).media;
            if (!(v2cVar3 instanceof y2c)) {
                if (v2cVar3 instanceof f3c) {
                    f3c f3cVar7 = (f3c) v2cVar3;
                    if (!z || !Arrays.equals(f3cVar7.id.file_reference, bArr)) {
                        f3cVar7.id.file_reference = bArr;
                    }
                }
                pm.h3(new Runnable(this) { // from class: if4
                    public final /* synthetic */ nf4 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b2;
                        lf4 lf4Var2 = lf4Var;
                        nf4 nf4Var = this.b;
                        switch (b5) {
                            case 0:
                                hba sendMessagesHelper = nf4Var.getSendMessagesHelper();
                                Object[] objArr6 = lf4Var2.b;
                                TLMethod tLMethod = (TLMethod) objArr6[0];
                                z77 z77Var = (z77) objArr6[1];
                                String str2 = (String) objArr6[2];
                                waa waaVar = (waa) objArr6[3];
                                boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                Object[] objArr7 = lf4Var2.b;
                                sendMessagesHelper.N(tLMethod, z77Var, str2, waaVar, booleanValue, (waa) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                break;
                            case 1:
                                hba sendMessagesHelper2 = nf4Var.getSendMessagesHelper();
                                Object[] objArr8 = lf4Var2.b;
                                TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                z77 z77Var2 = (z77) objArr8[1];
                                String str3 = (String) objArr8[2];
                                waa waaVar2 = (waa) objArr8[3];
                                boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                Object[] objArr9 = lf4Var2.b;
                                sendMessagesHelper2.N(tLMethod2, z77Var2, str3, waaVar2, booleanValue2, (waa) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                break;
                            case 2:
                                hba sendMessagesHelper3 = nf4Var.getSendMessagesHelper();
                                Object[] objArr10 = lf4Var2.b;
                                TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                z77 z77Var3 = (z77) objArr10[1];
                                String str4 = (String) objArr10[2];
                                waa waaVar3 = (waa) objArr10[3];
                                boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                Object[] objArr11 = lf4Var2.b;
                                sendMessagesHelper3.N(tLMethod3, z77Var3, str4, waaVar3, booleanValue3, (waa) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                break;
                            default:
                                hba sendMessagesHelper4 = nf4Var.getSendMessagesHelper();
                                Object[] objArr12 = lf4Var2.b;
                                TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                z77 z77Var4 = (z77) objArr12[1];
                                String str5 = (String) objArr12[2];
                                waa waaVar4 = (waa) objArr12[3];
                                boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                Object[] objArr13 = lf4Var2.b;
                                sendMessagesHelper4.N(tLMethod4, z77Var4, str5, waaVar4, booleanValue4, (waa) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                break;
                        }
                    }
                });
                return true;
            }
            y2c y2cVar5 = (y2c) v2cVar3;
            if (!z || !Arrays.equals(y2cVar5.id.file_reference, bArr)) {
                y2cVar5.id.file_reference = bArr;
                pm.h3(new Runnable(this) { // from class: if4
                    public final /* synthetic */ nf4 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b2;
                        lf4 lf4Var2 = lf4Var;
                        nf4 nf4Var = this.b;
                        switch (b5) {
                            case 0:
                                hba sendMessagesHelper = nf4Var.getSendMessagesHelper();
                                Object[] objArr6 = lf4Var2.b;
                                TLMethod tLMethod = (TLMethod) objArr6[0];
                                z77 z77Var = (z77) objArr6[1];
                                String str2 = (String) objArr6[2];
                                waa waaVar = (waa) objArr6[3];
                                boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                Object[] objArr7 = lf4Var2.b;
                                sendMessagesHelper.N(tLMethod, z77Var, str2, waaVar, booleanValue, (waa) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                break;
                            case 1:
                                hba sendMessagesHelper2 = nf4Var.getSendMessagesHelper();
                                Object[] objArr8 = lf4Var2.b;
                                TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                z77 z77Var2 = (z77) objArr8[1];
                                String str3 = (String) objArr8[2];
                                waa waaVar2 = (waa) objArr8[3];
                                boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                Object[] objArr9 = lf4Var2.b;
                                sendMessagesHelper2.N(tLMethod2, z77Var2, str3, waaVar2, booleanValue2, (waa) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                break;
                            case 2:
                                hba sendMessagesHelper3 = nf4Var.getSendMessagesHelper();
                                Object[] objArr10 = lf4Var2.b;
                                TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                z77 z77Var3 = (z77) objArr10[1];
                                String str4 = (String) objArr10[2];
                                waa waaVar3 = (waa) objArr10[3];
                                boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                Object[] objArr11 = lf4Var2.b;
                                sendMessagesHelper3.N(tLMethod3, z77Var3, str4, waaVar3, booleanValue3, (waa) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                break;
                            default:
                                hba sendMessagesHelper4 = nf4Var.getSendMessagesHelper();
                                Object[] objArr12 = lf4Var2.b;
                                TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                z77 z77Var4 = (z77) objArr12[1];
                                String str5 = (String) objArr12[2];
                                waa waaVar4 = (waa) objArr12[3];
                                boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                Object[] objArr13 = lf4Var2.b;
                                sendMessagesHelper4.N(tLMethod4, z77Var4, str5, waaVar4, booleanValue4, (waa) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                break;
                        }
                    }
                });
                return true;
            }
        } else {
            if (!(obj instanceof y8e)) {
                if (obj instanceof w4c) {
                    w4c w4cVar = (w4c) obj;
                    if (!z || !Arrays.equals(w4cVar.file_reference, bArr)) {
                        w4cVar.file_reference = bArr;
                        objArr = lf4Var.b;
                        if (objArr.length > 1) {
                        }
                    }
                } else if (obj instanceof c1c) {
                    c1c c1cVar = (c1c) obj;
                    if (!z || !Arrays.equals(c1cVar.file_reference, bArr)) {
                        c1cVar.file_reference = bArr;
                        objArr = lf4Var.b;
                        if (objArr.length > 1) {
                            Object obj6 = objArr[1];
                            if (obj6 instanceof Runnable) {
                                pm.h3((Runnable) obj6);
                            }
                        }
                    }
                } else if (obj instanceof k7e) {
                    v2c v2cVar4 = ((k7e) obj).answer.input_media;
                    if (!(v2cVar4 instanceof y2c)) {
                        if (v2cVar4 instanceof f3c) {
                            f3c f3cVar8 = (f3c) v2cVar4;
                            if (!z || !Arrays.equals(f3cVar8.id.file_reference, bArr)) {
                                f3cVar8.id.file_reference = bArr;
                            }
                        }
                        pm.h3(new Runnable(this) { // from class: if4
                            public final /* synthetic */ nf4 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b3;
                                lf4 lf4Var2 = lf4Var;
                                nf4 nf4Var = this.b;
                                switch (b5) {
                                    case 0:
                                        hba sendMessagesHelper = nf4Var.getSendMessagesHelper();
                                        Object[] objArr6 = lf4Var2.b;
                                        TLMethod tLMethod = (TLMethod) objArr6[0];
                                        z77 z77Var = (z77) objArr6[1];
                                        String str2 = (String) objArr6[2];
                                        waa waaVar = (waa) objArr6[3];
                                        boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                        Object[] objArr7 = lf4Var2.b;
                                        sendMessagesHelper.N(tLMethod, z77Var, str2, waaVar, booleanValue, (waa) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                        break;
                                    case 1:
                                        hba sendMessagesHelper2 = nf4Var.getSendMessagesHelper();
                                        Object[] objArr8 = lf4Var2.b;
                                        TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                        z77 z77Var2 = (z77) objArr8[1];
                                        String str3 = (String) objArr8[2];
                                        waa waaVar2 = (waa) objArr8[3];
                                        boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                        Object[] objArr9 = lf4Var2.b;
                                        sendMessagesHelper2.N(tLMethod2, z77Var2, str3, waaVar2, booleanValue2, (waa) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                        break;
                                    case 2:
                                        hba sendMessagesHelper3 = nf4Var.getSendMessagesHelper();
                                        Object[] objArr10 = lf4Var2.b;
                                        TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                        z77 z77Var3 = (z77) objArr10[1];
                                        String str4 = (String) objArr10[2];
                                        waa waaVar3 = (waa) objArr10[3];
                                        boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                        Object[] objArr11 = lf4Var2.b;
                                        sendMessagesHelper3.N(tLMethod3, z77Var3, str4, waaVar3, booleanValue3, (waa) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                        break;
                                    default:
                                        hba sendMessagesHelper4 = nf4Var.getSendMessagesHelper();
                                        Object[] objArr12 = lf4Var2.b;
                                        TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                        z77 z77Var4 = (z77) objArr12[1];
                                        String str5 = (String) objArr12[2];
                                        waa waaVar4 = (waa) objArr12[3];
                                        boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                        Object[] objArr13 = lf4Var2.b;
                                        sendMessagesHelper4.N(tLMethod4, z77Var4, str5, waaVar4, booleanValue4, (waa) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                        break;
                                }
                            }
                        });
                        return true;
                    }
                    y2c y2cVar6 = (y2c) v2cVar4;
                    if (!z || !Arrays.equals(y2cVar6.id.file_reference, bArr)) {
                        y2cVar6.id.file_reference = bArr;
                        pm.h3(new Runnable(this) { // from class: if4
                            public final /* synthetic */ nf4 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b3;
                                lf4 lf4Var2 = lf4Var;
                                nf4 nf4Var = this.b;
                                switch (b5) {
                                    case 0:
                                        hba sendMessagesHelper = nf4Var.getSendMessagesHelper();
                                        Object[] objArr6 = lf4Var2.b;
                                        TLMethod tLMethod = (TLMethod) objArr6[0];
                                        z77 z77Var = (z77) objArr6[1];
                                        String str2 = (String) objArr6[2];
                                        waa waaVar = (waa) objArr6[3];
                                        boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                        Object[] objArr7 = lf4Var2.b;
                                        sendMessagesHelper.N(tLMethod, z77Var, str2, waaVar, booleanValue, (waa) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                        break;
                                    case 1:
                                        hba sendMessagesHelper2 = nf4Var.getSendMessagesHelper();
                                        Object[] objArr8 = lf4Var2.b;
                                        TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                        z77 z77Var2 = (z77) objArr8[1];
                                        String str3 = (String) objArr8[2];
                                        waa waaVar2 = (waa) objArr8[3];
                                        boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                        Object[] objArr9 = lf4Var2.b;
                                        sendMessagesHelper2.N(tLMethod2, z77Var2, str3, waaVar2, booleanValue2, (waa) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                        break;
                                    case 2:
                                        hba sendMessagesHelper3 = nf4Var.getSendMessagesHelper();
                                        Object[] objArr10 = lf4Var2.b;
                                        TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                        z77 z77Var3 = (z77) objArr10[1];
                                        String str4 = (String) objArr10[2];
                                        waa waaVar3 = (waa) objArr10[3];
                                        boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                        Object[] objArr11 = lf4Var2.b;
                                        sendMessagesHelper3.N(tLMethod3, z77Var3, str4, waaVar3, booleanValue3, (waa) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                        break;
                                    default:
                                        hba sendMessagesHelper4 = nf4Var.getSendMessagesHelper();
                                        Object[] objArr12 = lf4Var2.b;
                                        TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                        z77 z77Var4 = (z77) objArr12[1];
                                        String str5 = (String) objArr12[2];
                                        waa waaVar4 = (waa) objArr12[3];
                                        boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                        Object[] objArr13 = lf4Var2.b;
                                        sendMessagesHelper4.N(tLMethod4, z77Var4, str5, waaVar4, booleanValue4, (waa) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                        break;
                                }
                            }
                        });
                        return true;
                    }
                } else if (obj instanceof jee) {
                    jee jeeVar = (jee) obj;
                    if (!z || !Arrays.equals(jeeVar.id.file_reference, bArr)) {
                        jeeVar.id.file_reference = bArr;
                        getConnectionsManager().sendRequest(jeeVar, new mf1(b4));
                        return true;
                    }
                } else if (obj instanceof kee) {
                    kee keeVar = (kee) obj;
                    if (!z || !Arrays.equals(keeVar.id.file_reference, bArr)) {
                        keeVar.id.file_reference = bArr;
                        getConnectionsManager().sendRequest(keeVar, new mf1(b4));
                        return true;
                    }
                } else if (obj instanceof ole) {
                    ole oleVar = (ole) obj;
                    if (!z || !Arrays.equals(oleVar.sticker.document.file_reference, bArr)) {
                        oleVar.sticker.document.file_reference = bArr;
                        getConnectionsManager().sendRequest(oleVar, new mf1(b4));
                        return true;
                    }
                } else if (obj instanceof b9e) {
                    b9e b9eVar = (b9e) obj;
                    if (!z || !Arrays.equals(b9eVar.id.file_reference, bArr)) {
                        b9eVar.id.file_reference = bArr;
                        getConnectionsManager().sendRequest(b9eVar, new mf1(b4));
                        return true;
                    }
                } else if (obj instanceof j9e) {
                    j9e j9eVar = (j9e) obj;
                    e7c e7cVar = j9eVar.media;
                    if (!(e7cVar instanceof f7c)) {
                        if (e7cVar instanceof g7c) {
                            g7c g7cVar = (g7c) e7cVar;
                            if (!z || !Arrays.equals(g7cVar.id.file_reference, bArr)) {
                                g7cVar.id.file_reference = bArr;
                            }
                        }
                        getConnectionsManager().sendRequest(j9eVar, (RequestDelegate) lf4Var.b[1]);
                        return true;
                    }
                    f7c f7cVar = (f7c) e7cVar;
                    if (!z || !Arrays.equals(f7cVar.id.file_reference, bArr)) {
                        f7cVar.id.file_reference = bArr;
                        getConnectionsManager().sendRequest(j9eVar, (RequestDelegate) lf4Var.b[1]);
                        return true;
                    }
                } else {
                    Object obj7 = objArr2[1];
                    if (obj7 instanceof wd4) {
                        wd4 wd4Var = (wd4) obj7;
                        if (l1cVar != null) {
                            if (!z || !Arrays.equals(wd4Var.U.file_reference, l1cVar.file_reference)) {
                                str = n21.a ? Utilities.f(wd4Var.U.file_reference) : null;
                                wd4Var.U = l1cVar;
                                if (n21.a) {
                                    r8 = Utilities.f(l1cVar.file_reference);
                                }
                                wd4Var.z0 = false;
                                if (n21.a) {
                                    qe4.b("debug_loading: " + wd4Var.I0.getName() + " " + str + " " + r8 + " reference updated resume download");
                                }
                                wd4Var.s(-1);
                                return true;
                            }
                        } else if (!z || !Arrays.equals(lf4Var.a.file_reference, bArr)) {
                            String f = n21.a ? Utilities.f(wd4Var.U.file_reference) : null;
                            l1c l1cVar2 = wd4Var.U;
                            lf4Var.a.file_reference = bArr;
                            l1cVar2.file_reference = bArr;
                            r8 = n21.a ? Utilities.f(bArr) : null;
                            str = f;
                            wd4Var.z0 = false;
                            if (n21.a) {
                            }
                            wd4Var.s(-1);
                            return true;
                        }
                    }
                }
                return true;
            }
            v2c v2cVar5 = ((y8e) obj).media;
            if (!(v2cVar5 instanceof y2c)) {
                if (v2cVar5 instanceof f3c) {
                    f3c f3cVar9 = (f3c) v2cVar5;
                    if (!z || !Arrays.equals(f3cVar9.id.file_reference, bArr)) {
                        f3cVar9.id.file_reference = bArr;
                    }
                }
                pm.h3(new Runnable(this) { // from class: if4
                    public final /* synthetic */ nf4 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        lf4 lf4Var2 = lf4Var;
                        nf4 nf4Var = this.b;
                        switch (b5) {
                            case 0:
                                hba sendMessagesHelper = nf4Var.getSendMessagesHelper();
                                Object[] objArr6 = lf4Var2.b;
                                TLMethod tLMethod = (TLMethod) objArr6[0];
                                z77 z77Var = (z77) objArr6[1];
                                String str2 = (String) objArr6[2];
                                waa waaVar = (waa) objArr6[3];
                                boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                Object[] objArr7 = lf4Var2.b;
                                sendMessagesHelper.N(tLMethod, z77Var, str2, waaVar, booleanValue, (waa) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                break;
                            case 1:
                                hba sendMessagesHelper2 = nf4Var.getSendMessagesHelper();
                                Object[] objArr8 = lf4Var2.b;
                                TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                z77 z77Var2 = (z77) objArr8[1];
                                String str3 = (String) objArr8[2];
                                waa waaVar2 = (waa) objArr8[3];
                                boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                Object[] objArr9 = lf4Var2.b;
                                sendMessagesHelper2.N(tLMethod2, z77Var2, str3, waaVar2, booleanValue2, (waa) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                break;
                            case 2:
                                hba sendMessagesHelper3 = nf4Var.getSendMessagesHelper();
                                Object[] objArr10 = lf4Var2.b;
                                TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                z77 z77Var3 = (z77) objArr10[1];
                                String str4 = (String) objArr10[2];
                                waa waaVar3 = (waa) objArr10[3];
                                boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                Object[] objArr11 = lf4Var2.b;
                                sendMessagesHelper3.N(tLMethod3, z77Var3, str4, waaVar3, booleanValue3, (waa) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                break;
                            default:
                                hba sendMessagesHelper4 = nf4Var.getSendMessagesHelper();
                                Object[] objArr12 = lf4Var2.b;
                                TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                z77 z77Var4 = (z77) objArr12[1];
                                String str5 = (String) objArr12[2];
                                waa waaVar4 = (waa) objArr12[3];
                                boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                Object[] objArr13 = lf4Var2.b;
                                sendMessagesHelper4.N(tLMethod4, z77Var4, str5, waaVar4, booleanValue4, (waa) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                break;
                        }
                    }
                });
                return true;
            }
            y2c y2cVar7 = (y2c) v2cVar5;
            if (!z || !Arrays.equals(y2cVar7.id.file_reference, bArr)) {
                y2cVar7.id.file_reference = bArr;
                pm.h3(new Runnable(this) { // from class: if4
                    public final /* synthetic */ nf4 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        lf4 lf4Var2 = lf4Var;
                        nf4 nf4Var = this.b;
                        switch (b5) {
                            case 0:
                                hba sendMessagesHelper = nf4Var.getSendMessagesHelper();
                                Object[] objArr6 = lf4Var2.b;
                                TLMethod tLMethod = (TLMethod) objArr6[0];
                                z77 z77Var = (z77) objArr6[1];
                                String str2 = (String) objArr6[2];
                                waa waaVar = (waa) objArr6[3];
                                boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                Object[] objArr7 = lf4Var2.b;
                                sendMessagesHelper.N(tLMethod, z77Var, str2, waaVar, booleanValue, (waa) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                break;
                            case 1:
                                hba sendMessagesHelper2 = nf4Var.getSendMessagesHelper();
                                Object[] objArr8 = lf4Var2.b;
                                TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                z77 z77Var2 = (z77) objArr8[1];
                                String str3 = (String) objArr8[2];
                                waa waaVar2 = (waa) objArr8[3];
                                boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                Object[] objArr9 = lf4Var2.b;
                                sendMessagesHelper2.N(tLMethod2, z77Var2, str3, waaVar2, booleanValue2, (waa) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                break;
                            case 2:
                                hba sendMessagesHelper3 = nf4Var.getSendMessagesHelper();
                                Object[] objArr10 = lf4Var2.b;
                                TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                z77 z77Var3 = (z77) objArr10[1];
                                String str4 = (String) objArr10[2];
                                waa waaVar3 = (waa) objArr10[3];
                                boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                Object[] objArr11 = lf4Var2.b;
                                sendMessagesHelper3.N(tLMethod3, z77Var3, str4, waaVar3, booleanValue3, (waa) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                break;
                            default:
                                hba sendMessagesHelper4 = nf4Var.getSendMessagesHelper();
                                Object[] objArr12 = lf4Var2.b;
                                TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                z77 z77Var4 = (z77) objArr12[1];
                                String str5 = (String) objArr12[2];
                                waa waaVar4 = (waa) objArr12[3];
                                boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                Object[] objArr13 = lf4Var2.b;
                                sendMessagesHelper4.N(tLMethod4, z77Var4, str5, waaVar4, booleanValue4, (waa) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                break;
                        }
                    }
                });
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0275  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(Object[] objArr, Object obj) {
        Object obj2;
        String o;
        int i;
        String str;
        String str2;
        String str3;
        kf4 b;
        final String str4;
        String str5;
        String str6;
        String str7;
        final String str8;
        boolean z;
        fac facVar;
        mfc mfcVar;
        tcd tcdVar;
        String simpleName;
        if (n21.a) {
            StringBuilder sb = new StringBuilder("start loading request reference parent ");
            if (obj instanceof String) {
                simpleName = (String) obj;
            } else if (obj instanceof e0d) {
                e0d e0dVar = (e0d) obj;
                StringBuilder sb2 = new StringBuilder("story(dialogId=");
                sb2.append(e0dVar.dialogId);
                sb2.append(" id=");
                simpleName = loa.l(sb2, e0dVar.id, ")");
            } else if (obj instanceof z77) {
                z77 z77Var = (z77) obj;
                simpleName = "message(dialogId=" + z77.E0(z77Var.k) + "messageId" + z77Var.j1() + ")";
            } else {
                simpleName = obj == null ? null : obj.getClass().getSimpleName();
            }
            sb.append(simpleName);
            sb.append(" args = ");
            sb.append(objArr[0]);
            qe4.b(sb.toString());
        }
        Object obj3 = objArr[0];
        if (obj3 instanceof wee) {
            wee weeVar = (wee) obj3;
            ArrayList arrayList = (ArrayList) obj;
            this.d.put(weeVar, objArr);
            int size = weeVar.multi_media.size();
            for (int i2 = 0; i2 < size; i2++) {
                Object obj4 = (m6c) weeVar.multi_media.get(i2);
                Object obj5 = arrayList.get(i2);
                if (obj5 != null) {
                    u(new Object[]{obj4, weeVar}, obj5);
                }
            }
            return;
        }
        if (obj3 instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) obj3;
            v2c v2cVar = tL_messages_sendMedia.media;
            if ((v2cVar instanceof d3c) && (obj instanceof ArrayList)) {
                d3c d3cVar = (d3c) v2cVar;
                ArrayList arrayList2 = (ArrayList) obj;
                this.d.put(tL_messages_sendMedia, objArr);
                int size2 = d3cVar.extended_media.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    Object obj6 = (v2c) d3cVar.extended_media.get(i3);
                    Object obj7 = arrayList2.get(i3);
                    if (obj7 != null) {
                        u(new Object[]{obj6, tL_messages_sendMedia}, obj7);
                    }
                }
                return;
            }
        }
        if (obj3 instanceof y5e) {
            y5e y5eVar = (y5e) obj3;
            v2c v2cVar2 = y5eVar.media;
            if ((v2cVar2 instanceof d3c) && (obj instanceof ArrayList)) {
                d3c d3cVar2 = (d3c) v2cVar2;
                ArrayList arrayList3 = (ArrayList) obj;
                this.d.put(y5eVar, objArr);
                int size3 = d3cVar2.extended_media.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    Object obj8 = (v2c) d3cVar2.extended_media.get(i4);
                    Object obj9 = arrayList3.get(i4);
                    if (obj9 != null) {
                        u(new Object[]{obj8, y5eVar}, obj9);
                    }
                }
                return;
            }
        }
        Pair p = p(objArr, obj);
        if (p == null) {
            v(objArr);
            return;
        }
        l1c l1cVar = (l1c) p.first;
        String str9 = (String) p.second;
        if (obj instanceof z77) {
            z77 z77Var2 = (z77) obj;
            if (z77Var2.Q1() < 0 && (facVar = z77Var2.k) != null && (mfcVar = facVar.media) != null && (tcdVar = mfcVar.webpage) != null) {
                obj2 = tcdVar;
                o = o(obj2);
                if (o != null) {
                    v(objArr);
                    return;
                }
                lf4 lf4Var = new lf4();
                lf4Var.b = objArr;
                lf4Var.a = l1cVar;
                lf4Var.c = str9;
                ArrayList arrayList4 = (ArrayList) this.a.get(str9);
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                    this.a.put(str9, arrayList4);
                    i = 1;
                } else {
                    i = 0;
                }
                arrayList4.add(lf4Var);
                ArrayList arrayList5 = (ArrayList) this.b.get(o);
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                    this.b.put(o, arrayList5);
                    i++;
                }
                arrayList5.add(lf4Var);
                if (i != 2) {
                    return;
                }
                boolean z2 = obj2 instanceof String;
                if (z2) {
                    String str10 = (String) obj2;
                    if ("wallpaper".equals(str10)) {
                        str = "wallpaper";
                    } else if (str10.startsWith("gif")) {
                        str = "gif";
                    } else if ("recent".equals(str10)) {
                        str = "recent";
                    } else if ("fav".equals(str10)) {
                        str = "fav";
                    } else if ("update".equals(str10)) {
                        str = "update";
                    } else if ("speech_model".equals(str10)) {
                        str = "speech_model";
                    }
                    HashMap hashMap = this.c;
                    if (Math.abs(SystemClock.elapsedRealtime() - this.e) >= 600000) {
                        str2 = o;
                        str3 = str9;
                    } else {
                        this.e = SystemClock.elapsedRealtime();
                        ArrayList arrayList6 = null;
                        for (Map.Entry entry : hashMap.entrySet()) {
                            String str11 = o;
                            String str12 = str9;
                            if (Math.abs(System.currentTimeMillis() - ((kf4) entry.getValue()).b) >= 60000) {
                                if (arrayList6 == null) {
                                    arrayList6 = new ArrayList();
                                }
                                arrayList6.add((String) entry.getKey());
                            }
                            o = str11;
                            str9 = str12;
                        }
                        str2 = o;
                        str3 = str9;
                        if (arrayList6 != null) {
                            int size4 = arrayList6.size();
                            for (int i5 = 0; i5 < size4; i5++) {
                                hashMap.remove(arrayList6.get(i5));
                            }
                        }
                    }
                    b = b(str);
                    if (b == null) {
                        TLObject tLObject = b.a;
                        str5 = "recent";
                        str6 = "gif";
                        str7 = "wallpaper";
                        str8 = str3;
                        str4 = str2;
                        if (s(str8, str4, tLObject, null, false, true)) {
                            return;
                        } else {
                            this.c.remove(str8);
                        }
                    } else {
                        str4 = str2;
                        str5 = "recent";
                        str6 = "gif";
                        str7 = "wallpaper";
                        str8 = str3;
                        kf4 b2 = b(str4);
                        if (b2 != null) {
                            if (s(str8, str4, b2.a, null, false, true)) {
                                return;
                            } else {
                                this.c.remove(str4);
                            }
                        }
                    }
                    final byte b3 = 20;
                    if (!(obj2 instanceof e8b)) {
                        e8b e8bVar = (e8b) obj2;
                        f8b f8bVar = e8bVar.a;
                        if (f8bVar == null) {
                            v(objArr);
                            return;
                        }
                        w7b w7bVar = new w7b((Object) f8bVar, (Object) e8bVar, (Object) new se7(this, str8, str4, b3), (byte) 2);
                        if (f8bVar.F != 0) {
                            ConnectionsManager.getInstance(f8bVar.c).cancelRequest(f8bVar.F, true);
                            z = false;
                            f8bVar.F = 0;
                        } else {
                            z = false;
                        }
                        f8bVar.C = z;
                        f8bVar.D = z;
                        f8bVar.H(w7bVar);
                        return;
                    }
                    if (obj2 instanceof e0d) {
                        e0d e0dVar2 = (e0d) obj2;
                        lme lmeVar = new lme();
                        lmeVar.peer = getMessagesController().n1(e0dVar2.dialogId);
                        lmeVar.id.add(Integer.valueOf(e0dVar2.id));
                        final byte b4 = 7;
                        getConnectionsManager().sendRequest(lmeVar, new RequestDelegate(this) { // from class: df4
                            public final /* synthetic */ nf4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, jxb jxbVar) {
                                switch (b4) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof gkd;
                                        nf4 nf4Var = this.b;
                                        if (z3) {
                                            nf4Var.getMediaDataController().z1((gkd) tLObject2, currentTimeMillis, false);
                                        }
                                        nf4Var.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj2 instanceof gkd) {
                        final byte b5 = 17;
                        getConnectionsManager().sendRequest(new ewd((byte) 26), new RequestDelegate(this) { // from class: df4
                            public final /* synthetic */ nf4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, jxb jxbVar) {
                                switch (b5) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof gkd;
                                        nf4 nf4Var = this.b;
                                        if (z3) {
                                            nf4Var.getMediaDataController().z1((gkd) tLObject2, currentTimeMillis, false);
                                        }
                                        nf4Var.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj2 instanceof blb) {
                        l9e l9eVar = new l9e();
                        l9eVar.hash = 0;
                        final byte b6 = 18;
                        getConnectionsManager().sendRequest(l9eVar, new RequestDelegate(this) { // from class: df4
                            public final /* synthetic */ nf4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, jxb jxbVar) {
                                switch (b6) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof gkd;
                                        nf4 nf4Var = this.b;
                                        if (z3) {
                                            nf4Var.getMediaDataController().z1((gkd) tLObject2, currentTimeMillis, false);
                                        }
                                        nf4Var.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj2 instanceof qlb) {
                        lne lneVar = new lne();
                        lneVar.id = getMessagesController().s1(((qlb) obj2).user_id);
                        final byte b7 = 19;
                        getConnectionsManager().sendRequest(lneVar, new RequestDelegate(this) { // from class: df4
                            public final /* synthetic */ nf4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, jxb jxbVar) {
                                switch (b7) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof gkd;
                                        nf4 nf4Var = this.b;
                                        if (z3) {
                                            nf4Var.getMediaDataController().z1((gkd) tLObject2, currentTimeMillis, false);
                                        }
                                        nf4Var.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj2 instanceof qkb) {
                        h9e h9eVar = new h9e();
                        h9eVar.bot = getMessagesController().s1(((mkb) obj2).bot_id);
                        getConnectionsManager().sendRequest(h9eVar, new RequestDelegate(this) { // from class: df4
                            public final /* synthetic */ nf4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, jxb jxbVar) {
                                switch (b3) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof gkd;
                                        nf4 nf4Var = this.b;
                                        if (z3) {
                                            nf4Var.getMediaDataController().z1((gkd) tLObject2, currentTimeMillis, false);
                                        }
                                        nf4Var.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj2 instanceof z77) {
                        z77 z77Var3 = (z77) obj2;
                        long w0 = z77.w0(z77Var3.k);
                        h4c n1 = getMessagesController().n1(z77.E0(z77Var3.k));
                        if (z77Var3.r1) {
                            zbe zbeVar = new zbe();
                            zbeVar.peer = getMessagesController().n1(z77.E0(z77Var3.k));
                            zbeVar.id.add(Integer.valueOf(z77Var3.Q1()));
                            final byte b8 = 21;
                            getConnectionsManager().sendRequest(zbeVar, new RequestDelegate(this) { // from class: df4
                                public final /* synthetic */ nf4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, jxb jxbVar) {
                                    switch (b8) {
                                        case 0:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z3 = tLObject2 instanceof gkd;
                                            nf4 nf4Var = this.b;
                                            if (z3) {
                                                nf4Var.getMediaDataController().z1((gkd) tLObject2, currentTimeMillis, false);
                                            }
                                            nf4Var.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        default:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        if (z77.o4(z77Var3.k)) {
                            nbe nbeVar = new nbe();
                            nbeVar.shortcut_id = z77.N1(z77Var3.k);
                            nbeVar.flags |= 1;
                            nbeVar.id.add(Integer.valueOf(z77Var3.Q1()));
                            final byte b9 = 22;
                            getConnectionsManager().sendRequest(nbeVar, new RequestDelegate(this) { // from class: df4
                                public final /* synthetic */ nf4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, jxb jxbVar) {
                                    switch (b9) {
                                        case 0:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z3 = tLObject2 instanceof gkd;
                                            nf4 nf4Var = this.b;
                                            if (z3) {
                                                nf4Var.getMediaDataController().z1((gkd) tLObject2, currentTimeMillis, false);
                                            }
                                            nf4Var.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        default:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        fac facVar2 = z77Var3.k;
                        if (facVar2 != null && facVar2.rich_message != null) {
                            sbe sbeVar = new sbe();
                            sbeVar.peer = n1;
                            sbeVar.id = z77Var3.Q1();
                            final byte b10 = 23;
                            getConnectionsManager().sendRequest(sbeVar, new RequestDelegate(this) { // from class: df4
                                public final /* synthetic */ nf4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, jxb jxbVar) {
                                    switch (b10) {
                                        case 0:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z3 = tLObject2 instanceof gkd;
                                            nf4 nf4Var = this.b;
                                            if (z3) {
                                                nf4Var.getMediaDataController().z1((gkd) tLObject2, currentTimeMillis, false);
                                            }
                                            nf4Var.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        default:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        if (w0 == 0) {
                            zae zaeVar = new zae();
                            zaeVar.id.add(gg7.l1(z77Var3.Q1()));
                            final byte b11 = 0;
                            getConnectionsManager().sendRequest(zaeVar, new RequestDelegate(this) { // from class: df4
                                public final /* synthetic */ nf4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, jxb jxbVar) {
                                    switch (b11) {
                                        case 0:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z3 = tLObject2 instanceof gkd;
                                            nf4 nf4Var = this.b;
                                            if (z3) {
                                                nf4Var.getMediaDataController().z1((gkd) tLObject2, currentTimeMillis, false);
                                            }
                                            nf4Var.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        default:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        u2e u2eVar = new u2e();
                        u2eVar.channel = getMessagesController().j1(w0);
                        u2eVar.id.add(gg7.l1(z77Var3.Q1()));
                        final byte b12 = 24;
                        getConnectionsManager().sendRequest(u2eVar, new RequestDelegate(this) { // from class: df4
                            public final /* synthetic */ nf4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, jxb jxbVar) {
                                switch (b12) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof gkd;
                                        nf4 nf4Var = this.b;
                                        if (z3) {
                                            nf4Var.getMediaDataController().z1((gkd) tLObject2, currentTimeMillis, false);
                                        }
                                        nf4Var.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj2 instanceof mbd) {
                        mbd mbdVar = (mbd) obj2;
                        dxd dxdVar = new dxd();
                        e8c e8cVar = new e8c();
                        e8cVar.id = mbdVar.id;
                        e8cVar.access_hash = mbdVar.access_hash;
                        dxdVar.wallpaper = e8cVar;
                        final byte b13 = 1;
                        getConnectionsManager().sendRequest(dxdVar, new RequestDelegate(this) { // from class: df4
                            public final /* synthetic */ nf4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, jxb jxbVar) {
                                switch (b13) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof gkd;
                                        nf4 nf4Var = this.b;
                                        if (z3) {
                                            nf4Var.getMediaDataController().z1((gkd) tLObject2, currentTimeMillis, false);
                                        }
                                        nf4Var.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj2 instanceof c1d) {
                        c1d c1dVar = (c1d) obj2;
                        zwd zwdVar = new zwd();
                        t7c t7cVar = new t7c();
                        t7cVar.id = c1dVar.id;
                        t7cVar.access_hash = c1dVar.access_hash;
                        zwdVar.theme = t7cVar;
                        zwdVar.format = "android";
                        final byte b14 = 2;
                        getConnectionsManager().sendRequest(zwdVar, new RequestDelegate(this) { // from class: df4
                            public final /* synthetic */ nf4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, jxb jxbVar) {
                                switch (b14) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof gkd;
                                        nf4 nf4Var = this.b;
                                        if (z3) {
                                            nf4Var.getMediaDataController().z1((gkd) tLObject2, currentTimeMillis, false);
                                        }
                                        nf4Var.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    final byte b15 = 3;
                    if (obj2 instanceof tcd) {
                        oce oceVar = new oce();
                        oceVar.url = ((tcd) obj2).url;
                        oceVar.hash = 0;
                        getConnectionsManager().sendRequest(oceVar, new RequestDelegate(this) { // from class: df4
                            public final /* synthetic */ nf4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, jxb jxbVar) {
                                switch (b15) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof gkd;
                                        nf4 nf4Var = this.b;
                                        if (z3) {
                                            nf4Var.getMediaDataController().z1((gkd) tLObject2, currentTimeMillis, false);
                                        }
                                        nf4Var.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj2 instanceof s8d) {
                        one oneVar = new one();
                        oneVar.id.add(getMessagesController().u1((s8d) obj2));
                        final byte b16 = 4;
                        getConnectionsManager().sendRequest(oneVar, new RequestDelegate(this) { // from class: df4
                            public final /* synthetic */ nf4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, jxb jxbVar) {
                                switch (b16) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof gkd;
                                        nf4 nf4Var = this.b;
                                        if (z3) {
                                            nf4Var.getMediaDataController().z1((gkd) tLObject2, currentTimeMillis, false);
                                        }
                                        nf4Var.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj2 instanceof iqb) {
                        iqb iqbVar = (iqb) obj2;
                        if (iqbVar instanceof wtb) {
                            q9e q9eVar = new q9e();
                            q9eVar.id.add(Long.valueOf(iqbVar.id));
                            final byte b17 = 5;
                            getConnectionsManager().sendRequest(q9eVar, new RequestDelegate(this) { // from class: df4
                                public final /* synthetic */ nf4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, jxb jxbVar) {
                                    switch (b17) {
                                        case 0:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z3 = tLObject2 instanceof gkd;
                                            nf4 nf4Var = this.b;
                                            if (z3) {
                                                nf4Var.getMediaDataController().z1((gkd) tLObject2, currentTimeMillis, false);
                                            }
                                            nf4Var.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        default:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        if ((iqbVar instanceof gtb) || (iqbVar instanceof bub)) {
                            r2e r2eVar = new r2e();
                            r2eVar.id.add(gg7.k1(iqbVar));
                            final byte b18 = 6;
                            getConnectionsManager().sendRequest(r2eVar, new RequestDelegate(this) { // from class: df4
                                public final /* synthetic */ nf4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, jxb jxbVar) {
                                    switch (b18) {
                                        case 0:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z3 = tLObject2 instanceof gkd;
                                            nf4 nf4Var = this.b;
                                            if (z3) {
                                                nf4Var.getMediaDataController().z1((gkd) tLObject2, currentTimeMillis, false);
                                            }
                                            nf4Var.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        default:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    }
                    if (!z2) {
                        if (obj2 instanceof dpd) {
                            fce fceVar = new fce();
                            a7c a7cVar = new a7c();
                            fceVar.stickerset = a7cVar;
                            rzc rzcVar = ((dpd) obj2).set;
                            a7cVar.id = rzcVar.id;
                            a7cVar.access_hash = rzcVar.access_hash;
                            final byte b19 = 14;
                            getConnectionsManager().sendRequest(fceVar, new RequestDelegate(this) { // from class: df4
                                public final /* synthetic */ nf4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, jxb jxbVar) {
                                    switch (b19) {
                                        case 0:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z3 = tLObject2 instanceof gkd;
                                            nf4 nf4Var = this.b;
                                            if (z3) {
                                                nf4Var.getMediaDataController().z1((gkd) tLObject2, currentTimeMillis, false);
                                            }
                                            nf4Var.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        default:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        if (!(obj2 instanceof szc)) {
                            if (!(obj2 instanceof q6c)) {
                                v(objArr);
                                return;
                            }
                            fce fceVar2 = new fce();
                            fceVar2.stickerset = (q6c) obj2;
                            final byte b20 = 16;
                            getConnectionsManager().sendRequest(fceVar2, new RequestDelegate(this) { // from class: df4
                                public final /* synthetic */ nf4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, jxb jxbVar) {
                                    switch (b20) {
                                        case 0:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z3 = tLObject2 instanceof gkd;
                                            nf4 nf4Var = this.b;
                                            if (z3) {
                                                nf4Var.getMediaDataController().z1((gkd) tLObject2, currentTimeMillis, false);
                                            }
                                            nf4Var.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        default:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        fce fceVar3 = new fce();
                        a7c a7cVar2 = new a7c();
                        fceVar3.stickerset = a7cVar2;
                        rzc rzcVar2 = ((szc) obj2).set;
                        a7cVar2.id = rzcVar2.id;
                        a7cVar2.access_hash = rzcVar2.access_hash;
                        final byte b21 = 15;
                        getConnectionsManager().sendRequest(fceVar3, new RequestDelegate(this) { // from class: df4
                            public final /* synthetic */ nf4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, jxb jxbVar) {
                                switch (b21) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof gkd;
                                        nf4 nf4Var = this.b;
                                        if (z3) {
                                            nf4Var.getMediaDataController().z1((gkd) tLObject2, currentTimeMillis, false);
                                        }
                                        nf4Var.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    String str13 = (String) obj2;
                    if (str7.equals(str13)) {
                        if (this.f.isEmpty()) {
                            final byte b22 = 0;
                            getConnectionsManager().sendRequest(new exd(), new RequestDelegate(this) { // from class: ef4
                                public final /* synthetic */ nf4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, jxb jxbVar) {
                                    byte b23 = b22;
                                    nf4 nf4Var = this.b;
                                    switch (b23) {
                                        case 0:
                                            nf4Var.a(nf4Var.f, tLObject2, jxbVar);
                                            break;
                                        case 1:
                                            nf4Var.a(nf4Var.h, tLObject2, jxbVar);
                                            break;
                                        case 2:
                                            nf4Var.a(nf4Var.n, tLObject2, jxbVar);
                                            break;
                                        default:
                                            nf4Var.a(nf4Var.r, tLObject2, jxbVar);
                                            break;
                                    }
                                }
                            });
                        }
                        this.f.add(new mf4(str8, str4));
                        return;
                    }
                    if (str13.startsWith(str6)) {
                        if (this.h.isEmpty()) {
                            final byte b23 = 1;
                            getConnectionsManager().sendRequest(new vbe(), new RequestDelegate(this) { // from class: ef4
                                public final /* synthetic */ nf4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, jxb jxbVar) {
                                    byte b232 = b23;
                                    nf4 nf4Var = this.b;
                                    switch (b232) {
                                        case 0:
                                            nf4Var.a(nf4Var.f, tLObject2, jxbVar);
                                            break;
                                        case 1:
                                            nf4Var.a(nf4Var.h, tLObject2, jxbVar);
                                            break;
                                        case 2:
                                            nf4Var.a(nf4Var.n, tLObject2, jxbVar);
                                            break;
                                        default:
                                            nf4Var.a(nf4Var.r, tLObject2, jxbVar);
                                            break;
                                    }
                                }
                            });
                        }
                        this.h.add(new mf4(str8, str4));
                        return;
                    }
                    if (str5.equals(str13)) {
                        if (this.n.isEmpty()) {
                            final byte b24 = 2;
                            getConnectionsManager().sendRequest(new qbe(), new RequestDelegate(this) { // from class: ef4
                                public final /* synthetic */ nf4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, jxb jxbVar) {
                                    byte b232 = b24;
                                    nf4 nf4Var = this.b;
                                    switch (b232) {
                                        case 0:
                                            nf4Var.a(nf4Var.f, tLObject2, jxbVar);
                                            break;
                                        case 1:
                                            nf4Var.a(nf4Var.h, tLObject2, jxbVar);
                                            break;
                                        case 2:
                                            nf4Var.a(nf4Var.n, tLObject2, jxbVar);
                                            break;
                                        default:
                                            nf4Var.a(nf4Var.r, tLObject2, jxbVar);
                                            break;
                                    }
                                }
                            });
                        }
                        this.n.add(new mf4(str8, str4));
                        return;
                    }
                    if ("fav".equals(str13)) {
                        if (this.r.isEmpty()) {
                            getConnectionsManager().sendRequest(new kae(), new RequestDelegate(this) { // from class: ef4
                                public final /* synthetic */ nf4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, jxb jxbVar) {
                                    byte b232 = b15;
                                    nf4 nf4Var = this.b;
                                    switch (b232) {
                                        case 0:
                                            nf4Var.a(nf4Var.f, tLObject2, jxbVar);
                                            break;
                                        case 1:
                                            nf4Var.a(nf4Var.h, tLObject2, jxbVar);
                                            break;
                                        case 2:
                                            nf4Var.a(nf4Var.n, tLObject2, jxbVar);
                                            break;
                                        default:
                                            nf4Var.a(nf4Var.r, tLObject2, jxbVar);
                                            break;
                                    }
                                }
                            });
                        }
                        this.r.add(new mf4(str8, str4));
                        return;
                    }
                    if ("update".equals(str13)) {
                        s6e s6eVar = new s6e();
                        try {
                            s6eVar.source = a.b.getPackageManager().getInstallerPackageName(a.b.getPackageName());
                        } catch (Exception unused) {
                        }
                        if (s6eVar.source == null) {
                            s6eVar.source = "";
                        }
                        final byte b25 = 8;
                        getConnectionsManager().sendRequest(s6eVar, new RequestDelegate(this) { // from class: df4
                            public final /* synthetic */ nf4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, jxb jxbVar) {
                                switch (b25) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof gkd;
                                        nf4 nf4Var = this.b;
                                        if (z3) {
                                            nf4Var.getMediaDataController().z1((gkd) tLObject2, currentTimeMillis, false);
                                        }
                                        nf4Var.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if ("speech_model".equals(str13)) {
                        jce jceVar = new jce();
                        jceVar.version = DictationAsr.N0();
                        final byte b26 = 9;
                        getConnectionsManager().sendRequest(jceVar, new RequestDelegate(this) { // from class: df4
                            public final /* synthetic */ nf4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, jxb jxbVar) {
                                switch (b26) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof gkd;
                                        nf4 nf4Var = this.b;
                                        if (z3) {
                                            nf4Var.getMediaDataController().z1((gkd) tLObject2, currentTimeMillis, false);
                                        }
                                        nf4Var.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (!str13.startsWith("avatar_")) {
                        if (!str13.startsWith("sent_")) {
                            v(objArr);
                            return;
                        }
                        String[] split = str13.split("_");
                        if (split.length < 3) {
                            v(objArr);
                            return;
                        }
                        Long B = Utilities.B(split[1]);
                        if (B.longValue() == 0) {
                            zae zaeVar2 = new zae();
                            zaeVar2.id.add(gg7.l1(Utilities.A(split[2]).intValue()));
                            final byte b27 = 13;
                            getConnectionsManager().sendRequest(zaeVar2, new RequestDelegate(this) { // from class: df4
                                public final /* synthetic */ nf4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, jxb jxbVar) {
                                    switch (b27) {
                                        case 0:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z3 = tLObject2 instanceof gkd;
                                            nf4 nf4Var = this.b;
                                            if (z3) {
                                                nf4Var.getMediaDataController().z1((gkd) tLObject2, currentTimeMillis, false);
                                            }
                                            nf4Var.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                        default:
                                            this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        u2e u2eVar2 = new u2e();
                        u2eVar2.channel = gg7.k1(getMessagesController().O0(B));
                        u2eVar2.id.add(gg7.l1(Utilities.A(split[2]).intValue()));
                        final byte b28 = 12;
                        getConnectionsManager().sendRequest(u2eVar2, new RequestDelegate(this) { // from class: df4
                            public final /* synthetic */ nf4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, jxb jxbVar) {
                                switch (b28) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof gkd;
                                        nf4 nf4Var = this.b;
                                        if (z3) {
                                            nf4Var.getMediaDataController().z1((gkd) tLObject2, currentTimeMillis, false);
                                        }
                                        nf4Var.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    Long B2 = Utilities.B(str13);
                    long longValue = B2.longValue();
                    if (longValue > 0) {
                        zke zkeVar = new zke();
                        zkeVar.limit = 80;
                        zkeVar.offset = 0;
                        zkeVar.max_id = 0L;
                        gg7 messagesController = getMessagesController();
                        zkeVar.user_id = messagesController.u1(messagesController.b2(B2));
                        final byte b29 = 10;
                        getConnectionsManager().sendRequest(zkeVar, new RequestDelegate(this) { // from class: df4
                            public final /* synthetic */ nf4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, jxb jxbVar) {
                                switch (b29) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof gkd;
                                        nf4 nf4Var = this.b;
                                        if (z3) {
                                            nf4Var.getMediaDataController().z1((gkd) tLObject2, currentTimeMillis, false);
                                        }
                                        nf4Var.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    lee leeVar = new lee();
                    leeVar.filter = new ric((byte) 0);
                    leeVar.limit = 80;
                    leeVar.offset_id = 0;
                    leeVar.q = "";
                    leeVar.peer = getMessagesController().n1(longValue);
                    final byte b30 = 11;
                    getConnectionsManager().sendRequest(leeVar, new RequestDelegate(this) { // from class: df4
                        public final /* synthetic */ nf4 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject2, jxb jxbVar) {
                            switch (b30) {
                                case 0:
                                    this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                    break;
                                case 1:
                                    this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                    break;
                                case 2:
                                    this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                    break;
                                case 3:
                                    this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                    break;
                                case 4:
                                    this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                    break;
                                case 5:
                                    this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                    break;
                                case 6:
                                    this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                    break;
                                case 7:
                                    this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                    break;
                                case 8:
                                    this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                    break;
                                case 9:
                                    this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                    break;
                                case 10:
                                    this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                    break;
                                case 11:
                                    this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                    break;
                                case 12:
                                    this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                    break;
                                case 13:
                                    this.b.s(str8, str4, tLObject2, jxbVar, false, false);
                                    break;
                                case 14:
                                    this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                    break;
                                case 15:
                                    this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                    break;
                                case 16:
                                    this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                    break;
                                case 17:
                                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                    boolean z3 = tLObject2 instanceof gkd;
                                    nf4 nf4Var = this.b;
                                    if (z3) {
                                        nf4Var.getMediaDataController().z1((gkd) tLObject2, currentTimeMillis, false);
                                    }
                                    nf4Var.s(str8, str4, tLObject2, jxbVar, true, false);
                                    break;
                                case 18:
                                    this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                    break;
                                case 19:
                                    this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                    break;
                                case 20:
                                    this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                    break;
                                case 21:
                                    this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                    break;
                                case 22:
                                    this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                    break;
                                case 23:
                                    this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                    break;
                                default:
                                    this.b.s(str8, str4, tLObject2, jxbVar, true, false);
                                    break;
                            }
                        }
                    });
                    return;
                }
                str = str9;
                HashMap hashMap2 = this.c;
                if (Math.abs(SystemClock.elapsedRealtime() - this.e) >= 600000) {
                }
                b = b(str);
                if (b == null) {
                }
                final byte b32 = 20;
                if (!(obj2 instanceof e8b)) {
                }
            }
        }
        obj2 = obj;
        o = o(obj2);
        if (o != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0077, code lost:
    
        if ((r2 instanceof i3c) == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0090, code lost:
    
        if ((r5 instanceof i3c) == false) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(final Object[] objArr) {
        boolean z;
        final byte b = 0;
        Object obj = objArr[0];
        boolean z2 = obj instanceof m6c;
        final byte b2 = 1;
        HashMap hashMap = this.d;
        if (z2) {
            wee weeVar = (wee) objArr[1];
            Object[] objArr2 = (Object[]) hashMap.get(weeVar);
            if (objArr2 != null) {
                hashMap.remove(weeVar);
                pm.h3(new cf4(this, weeVar, objArr2, b));
                return;
            }
            return;
        }
        boolean z3 = obj instanceof y2c;
        if (z3 || (obj instanceof f3c)) {
            Object obj2 = objArr[1];
            if (obj2 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) obj2;
                Object[] objArr3 = (Object[]) hashMap.get(tL_messages_sendMedia);
                if (objArr3 != null) {
                    hashMap.remove(tL_messages_sendMedia);
                    pm.h3(new ff4(this, tL_messages_sendMedia, objArr3, b));
                    return;
                }
                return;
            }
        }
        if (z3 || (obj instanceof f3c)) {
            Object obj3 = objArr[1];
            if (obj3 instanceof y5e) {
                y5e y5eVar = (y5e) obj3;
                Object[] objArr4 = (Object[]) hashMap.get(y5eVar);
                if (objArr4 != null) {
                    hashMap.remove(y5eVar);
                    pm.h3(new gf4(this, y5eVar, objArr4, b));
                    return;
                }
                return;
            }
        }
        if (obj instanceof TLRPC.TL_messages_sendMedia) {
            v2c v2cVar = ((TLRPC.TL_messages_sendMedia) obj).media;
            if (!(v2cVar instanceof d3c)) {
            }
        }
        boolean z4 = obj instanceof y8e;
        if (!z4 && !((z = obj instanceof k7e))) {
            if (obj instanceof y5e) {
                v2c v2cVar2 = ((y5e) obj).media;
                if (!(v2cVar2 instanceof d3c)) {
                }
            }
            if (!z4 && !z) {
                if ((obj instanceof jee) || (obj instanceof kee) || (obj instanceof ole) || (obj instanceof b9e)) {
                    return;
                }
                if (obj instanceof j9e) {
                    getConnectionsManager().sendRequest((j9e) obj, (RequestDelegate) objArr[1]);
                    return;
                }
                Object obj4 = objArr[1];
                if (obj4 instanceof wd4) {
                    wd4 wd4Var = (wd4) obj4;
                    wd4Var.z0 = false;
                    qe4.d("debug_loading: " + wd4Var.I0.getName() + " reference can't update: fail operation ");
                    wd4Var.j(0, false);
                    return;
                }
                return;
            }
            pm.h3(new Runnable(this) { // from class: hf4
                public final /* synthetic */ nf4 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    Object[] objArr5 = objArr;
                    nf4 nf4Var = this.b;
                    switch (b3) {
                        case 0:
                            nf4Var.getSendMessagesHelper().N((TLMethod) objArr5[0], (z77) objArr5[1], (String) objArr5[2], (waa) objArr5[3], ((Boolean) objArr5[4]).booleanValue(), (waa) objArr5[5], null, null, ((Boolean) objArr5[6]).booleanValue());
                            break;
                        default:
                            nf4Var.getSendMessagesHelper().N((TLMethod) objArr5[0], (z77) objArr5[1], (String) objArr5[2], (waa) objArr5[3], ((Boolean) objArr5[4]).booleanValue(), (waa) objArr5[5], null, null, ((Boolean) objArr5[6]).booleanValue());
                            break;
                    }
                }
            });
            return;
        }
        pm.h3(new Runnable(this) { // from class: hf4
            public final /* synthetic */ nf4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                Object[] objArr5 = objArr;
                nf4 nf4Var = this.b;
                switch (b3) {
                    case 0:
                        nf4Var.getSendMessagesHelper().N((TLMethod) objArr5[0], (z77) objArr5[1], (String) objArr5[2], (waa) objArr5[3], ((Boolean) objArr5[4]).booleanValue(), (waa) objArr5[5], null, null, ((Boolean) objArr5[6]).booleanValue());
                        break;
                    default:
                        nf4Var.getSendMessagesHelper().N((TLMethod) objArr5[0], (z77) objArr5[1], (String) objArr5[2], (waa) objArr5[3], ((Boolean) objArr5[4]).booleanValue(), (waa) objArr5[5], null, null, ((Boolean) objArr5[6]).booleanValue());
                        break;
                }
            }
        });
    }
}
