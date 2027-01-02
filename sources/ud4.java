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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ud4 extends ih0 {
    public static volatile ud4[] s = new ud4[4];
    public final HashMap a;
    public final HashMap b;
    public final HashMap c;
    public final HashMap d;
    public long e;
    public final ArrayList f;
    public final ArrayList h;
    public final ArrayList n;
    public final ArrayList r;

    public ud4(int i) {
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

    public static byte[] e(dsb dsbVar, ArrayList arrayList, rzb rzbVar, boolean[] zArr, rzb[] rzbVarArr) {
        if (dsbVar != null && rzbVar != null) {
            if (!(rzbVar instanceof szb)) {
                int size = dsbVar.thumbs.size();
                for (int i = 0; i < size; i++) {
                    qnc qncVar = dsbVar.thumbs.get(i);
                    byte[] h = (qncVar == null || !(rzbVar instanceof uzb)) ? null : h(qncVar.location, rzbVar, zArr);
                    if (zArr != null && zArr[0]) {
                        szb szbVar = new szb();
                        rzbVarArr[0] = szbVar;
                        szbVar.id = dsbVar.id;
                        szbVar.volume_id = rzbVar.volume_id;
                        szbVar.local_id = rzbVar.local_id;
                        szbVar.access_hash = dsbVar.access_hash;
                        byte[] bArr = dsbVar.file_reference;
                        szbVar.file_reference = bArr;
                        szbVar.thumb_size = qncVar.type;
                        return bArr;
                    }
                    if (h != null) {
                        return h;
                    }
                }
            } else if (dsbVar.id == rzbVar.id) {
                if (zArr != null && rzbVarArr != null && dsbVar.access_hash != rzbVar.access_hash) {
                    szb szbVar2 = new szb();
                    szbVar2.id = dsbVar.id;
                    szbVar2.access_hash = dsbVar.access_hash;
                    szbVar2.file_reference = dsbVar.file_reference;
                    szbVar2.thumb_size = rzbVar.thumb_size;
                    rzbVarArr[0] = szbVar2;
                    zArr[0] = true;
                }
                return dsbVar.file_reference;
            }
            if (arrayList != null) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    byte[] e = e((dsb) arrayList.get(i2), null, rzbVar, zArr, rzbVarArr);
                    if (e != null) {
                        return e;
                    }
                }
            }
        }
        return null;
    }

    public static byte[] g(xcd xcdVar, rzb rzbVar, boolean[] zArr, rzb[] rzbVarArr) {
        byte[] e = e(xcdVar.document, null, rzbVar, zArr, rzbVarArr);
        if (e != null) {
            return e;
        }
        byte[] i = i(xcdVar.photo, rzbVar, zArr, rzbVarArr);
        if (i != null) {
            return i;
        }
        if (!xcdVar.attributes.isEmpty()) {
            int size = xcdVar.attributes.size();
            for (int i2 = 0; i2 < size; i2++) {
                ycd ycdVar = xcdVar.attributes.get(i2);
                if (ycdVar instanceof fdd) {
                    fdd fddVar = (fdd) ycdVar;
                    int size2 = fddVar.documents.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        byte[] e2 = e(fddVar.documents.get(i3), null, rzbVar, zArr, rzbVarArr);
                        if (e2 != null) {
                            return e2;
                        }
                    }
                }
            }
        }
        nic nicVar = xcdVar.cached_page;
        if (nicVar != null) {
            int size3 = nicVar.documents.size();
            int i4 = 0;
            while (true) {
                nic nicVar2 = xcdVar.cached_page;
                if (i4 < size3) {
                    byte[] e3 = e(nicVar2.documents.get(i4), null, rzbVar, zArr, rzbVarArr);
                    if (e3 != null) {
                        return e3;
                    }
                    i4++;
                } else {
                    int size4 = nicVar2.photos.size();
                    for (int i5 = 0; i5 < size4; i5++) {
                        byte[] i6 = i(xcdVar.cached_page.photos.get(i5), rzbVar, zArr, rzbVarArr);
                        if (i6 != null) {
                            return i6;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static byte[] h(TLRPC.FileLocation fileLocation, rzb rzbVar, boolean[] zArr) {
        if (fileLocation == null || !(rzbVar instanceof uzb) || fileLocation.local_id != rzbVar.local_id || fileLocation.volume_id != rzbVar.volume_id) {
            return null;
        }
        byte[] bArr = fileLocation.file_reference;
        if (bArr == null && zArr != null) {
            zArr[0] = true;
        }
        return bArr;
    }

    public static byte[] i(TLRPC.Photo photo, rzb rzbVar, boolean[] zArr, rzb[] rzbVarArr) {
        if (photo != null) {
            if (rzbVar instanceof xzb) {
                if (photo.id == rzbVar.id) {
                    return photo.file_reference;
                }
            } else if (rzbVar instanceof uzb) {
                int size = photo.sizes.size();
                for (int i = 0; i < size; i++) {
                    qnc qncVar = photo.sizes.get(i);
                    byte[] h = qncVar != null ? h(qncVar.location, rzbVar, zArr) : null;
                    if (zArr != null && zArr[0]) {
                        xzb xzbVar = new xzb();
                        rzbVarArr[0] = xzbVar;
                        xzbVar.id = photo.id;
                        xzbVar.volume_id = rzbVar.volume_id;
                        xzbVar.local_id = rzbVar.local_id;
                        xzbVar.access_hash = photo.access_hash;
                        byte[] bArr = photo.file_reference;
                        xzbVar.file_reference = bArr;
                        xzbVar.thumb_size = qncVar.type;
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

    public static byte[] j(fec fecVar, rzb rzbVar, boolean[] zArr, rzb[] rzbVarArr) {
        TLRPC.Photo photo;
        byte[] bArr = null;
        if (fecVar == null) {
            return null;
        }
        dsb dsbVar = fecVar.document;
        if (dsbVar != null) {
            bArr = e(dsbVar, fecVar.alt_documents, rzbVar, zArr, rzbVarArr);
        } else {
            cwb cwbVar = fecVar.game;
            if (cwbVar != null) {
                bArr = e(cwbVar.document, null, rzbVar, zArr, rzbVarArr);
                if (bArr == null) {
                    bArr = i(fecVar.game.photo, rzbVar, zArr, rzbVarArr);
                }
            } else {
                TLRPC.Photo photo2 = fecVar.photo;
                if (photo2 != null) {
                    bArr = i(photo2, rzbVar, zArr, rzbVarArr);
                } else {
                    xcd xcdVar = fecVar.webpage;
                    if (xcdVar != null) {
                        bArr = g(xcdVar, rzbVar, zArr, rzbVarArr);
                    }
                }
            }
        }
        return (bArr != null || (photo = fecVar.video_cover) == null) ? bArr : i(photo, rzbVar, zArr, rzbVarArr);
    }

    public static byte[] k(bfc bfcVar, rzb rzbVar, boolean[] zArr, rzb[] rzbVarArr) {
        ArrayList<boc> arrayList;
        ioc iocVar;
        fec fecVar;
        if (bfcVar == null) {
            return null;
        }
        byte[] j = j(bfcVar.attached_media, rzbVar, zArr, rzbVarArr);
        if (j == null && (iocVar = bfcVar.results) != null && (fecVar = iocVar.solution_media) != null) {
            j = j(fecVar, rzbVar, zArr, rzbVarArr);
        }
        if (j == null && (arrayList = bfcVar.poll.answers) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                boc bocVar = arrayList.get(i);
                i++;
                j = j(bocVar.media, rzbVar, zArr, rzbVarArr);
                if (j != null) {
                    break;
                }
            }
        }
        return j;
    }

    public static byte[] l(prc prcVar, rzb rzbVar, boolean[] zArr, rzb[] rzbVarArr) {
        if (prcVar == null) {
            return null;
        }
        ArrayList<TLRPC.Photo> arrayList = prcVar.photos;
        int size = arrayList.size();
        int i = 0;
        byte[] bArr = null;
        int i2 = 0;
        while (i2 < size) {
            TLRPC.Photo photo = arrayList.get(i2);
            i2++;
            bArr = i(photo, rzbVar, zArr, rzbVarArr);
            if (bArr != null) {
                return bArr;
            }
        }
        ArrayList<dsb> arrayList2 = prcVar.documents;
        int size2 = arrayList2.size();
        while (i < size2) {
            dsb dsbVar = arrayList2.get(i);
            i++;
            bArr = e(dsbVar, null, rzbVar, zArr, rzbVarArr);
            if (bArr != null) {
                break;
            }
        }
        return bArr;
    }

    public static ud4 n(int i) {
        ud4 ud4Var;
        ud4 ud4Var2 = s[i];
        if (ud4Var2 != null) {
            return ud4Var2;
        }
        synchronized (ud4.class) {
            ud4Var = s[i];
            if (ud4Var == null) {
                ud4[] ud4VarArr = s;
                ud4 ud4Var3 = new ud4(i);
                ud4VarArr[i] = ud4Var3;
                ud4Var = ud4Var3;
            }
        }
        return ud4Var;
    }

    public static String o(Object obj) {
        a9c a9cVar;
        cec cecVar;
        ylc ylcVar;
        if (obj instanceof z2b) {
            z2b z2bVar = (z2b) obj;
            if (z2bVar.a == null) {
                xc4.b("failed request reference can't find list in botpreview");
                return null;
            }
            if (kdi.a(z2bVar).document != null) {
                return "botstory_doc_" + kdi.a(z2bVar).document.id;
            }
            if (kdi.a(z2bVar).photo != null) {
                return "botstory_photo_" + kdi.a(z2bVar).photo.id;
            }
            return "botstory_" + z2bVar.id;
        }
        if (obj instanceof i0d) {
            i0d i0dVar = (i0d) obj;
            if (i0dVar.dialogId == 0) {
                xc4.b("failed request reference can't find dialogId");
                return null;
            }
            return "story_" + i0dVar.dialogId + "_" + i0dVar.id;
        }
        if (obj instanceof kkd) {
            return "premium_promo";
        }
        if (obj instanceof tfb) {
            return "available_reaction_" + ((tfb) obj).reaction;
        }
        if (obj instanceof igb) {
            return "bot_info_" + ((igb) obj).user_id;
        }
        if (obj instanceof ifb) {
            return tm6.o(((efb) obj).bot_id, "attach_menu_bot_");
        }
        if (obj instanceof n57) {
            n57 n57Var = (n57) obj;
            long w0 = n57.w0(n57Var.k);
            if (n57Var.D == 29 && (a9cVar = n57Var.k) != null && (cecVar = a9cVar.fwd_from) != null && (ylcVar = cecVar.from_id) != null) {
                w0 = pth.n(ylcVar);
            }
            return "message" + n57Var.Q1() + "_" + w0 + "_" + n57Var.r1 + "_" + n57.N1(n57Var.k);
        }
        if (obj instanceof a9c) {
            a9c a9cVar2 = (a9c) obj;
            ylc ylcVar2 = a9cVar2.peer_id;
            return "message" + a9cVar2.id + "_" + (ylcVar2 != null ? ylcVar2.channel_id : 0L) + "_" + a9cVar2.from_scheduled;
        }
        if (obj instanceof xcd) {
            return "webpage" + ((xcd) obj).id;
        }
        if (obj instanceof w8d) {
            return "user" + ((w8d) obj).id;
        }
        if (obj instanceof jlb) {
            return "chat" + ((jlb) obj).id;
        }
        if (obj instanceof String) {
            return "str".concat((String) obj);
        }
        if (obj instanceof jpd) {
            return "set" + ((jpd) obj).set.id;
        }
        if (obj instanceof vzc) {
            return "set" + ((vzc) obj).set.id;
        }
        if (obj instanceof a5c) {
            return "set" + ((a5c) obj).id;
        }
        if (obj instanceof qbd) {
            return "wallpaper" + ((qbd) obj).id;
        }
        if (obj instanceof i1d) {
            return "theme" + ((i1d) obj).id;
        }
        if (obj != null) {
            return String.valueOf(obj);
        }
        return null;
    }

    public static Pair p(Object[] objArr, Object obj) {
        boolean z;
        Object obj2 = objArr[0];
        if ((obj2 instanceof efe) || (((z = obj2 instanceof cfe)) && (((cfe) obj2).media instanceof m1c) && (obj instanceof ArrayList))) {
            return null;
        }
        if (z && (((cfe) obj2).media instanceof r1c) && (obj instanceof ArrayList)) {
            return null;
        }
        boolean z2 = obj2 instanceof d6e;
        if (z2 && (((d6e) obj2).media instanceof m1c) && (obj instanceof ArrayList)) {
            return null;
        }
        if (z2 && (((d6e) obj2).media instanceof r1c) && (obj instanceof ArrayList)) {
            return null;
        }
        if (obj2 instanceof z2b) {
            z2b z2bVar = (z2b) obj2;
            if (kdi.a(z2bVar).document != null) {
                szb szbVar = new szb();
                szbVar.id = kdi.a(z2bVar).document.id;
                return new Pair(szbVar, "botstory_doc_" + kdi.a(z2bVar).document.id);
            }
            if (kdi.a(z2bVar).photo == null) {
                return new Pair(new szb(), "botstory_" + z2bVar.id);
            }
            xzb xzbVar = new xzb();
            xzbVar.id = kdi.a(z2bVar).photo.id;
            return new Pair(xzbVar, "botstory_photo_" + kdi.a(z2bVar).photo.id);
        }
        if (obj2 instanceof k0d) {
            k0d k0dVar = (k0d) obj2;
            szb szbVar2 = new szb();
            szbVar2.id = kdi.a(k0dVar).document.id;
            return new Pair(szbVar2, "story_" + k0dVar.id);
        }
        if (obj2 instanceof w4c) {
            c1c c1cVar = ((w4c) obj2).media;
            if (c1cVar instanceof f1c) {
                f1c f1cVar = (f1c) c1cVar;
                szb szbVar3 = new szb();
                szbVar3.id = f1cVar.id.id;
                return new Pair(szbVar3, "file_" + f1cVar.id.id);
            }
            if (c1cVar instanceof o1c) {
                o1c o1cVar = (o1c) c1cVar;
                xzb xzbVar2 = new xzb();
                xzbVar2.id = o1cVar.id.id;
                return new Pair(xzbVar2, "photo_" + o1cVar.id.id);
            }
        } else {
            if (obj2 instanceof f1c) {
                f1c f1cVar2 = (f1c) obj2;
                szb szbVar4 = new szb();
                szbVar4.id = f1cVar2.id.id;
                return new Pair(szbVar4, "file_" + f1cVar2.id.id);
            }
            if (obj2 instanceof o1c) {
                o1c o1cVar2 = (o1c) obj2;
                xzb xzbVar3 = new xzb();
                xzbVar3.id = o1cVar2.id.id;
                return new Pair(xzbVar3, "photo_" + o1cVar2.id.id);
            }
            if (z) {
                c1c c1cVar2 = ((cfe) obj2).media;
                if (c1cVar2 instanceof f1c) {
                    f1c f1cVar3 = (f1c) c1cVar2;
                    szb szbVar5 = new szb();
                    szbVar5.id = f1cVar3.id.id;
                    return new Pair(szbVar5, "file_" + f1cVar3.id.id);
                }
                if (c1cVar2 instanceof o1c) {
                    o1c o1cVar3 = (o1c) c1cVar2;
                    xzb xzbVar4 = new xzb();
                    xzbVar4.id = o1cVar3.id.id;
                    return new Pair(xzbVar4, "photo_" + o1cVar3.id.id);
                }
                if (c1cVar2 instanceof m1c) {
                    m1c m1cVar = (m1c) c1cVar2;
                    if (!(obj instanceof ArrayList) && m1cVar.extended_media.size() == 1) {
                        c1c c1cVar3 = m1cVar.extended_media.get(0);
                        if (c1cVar3 instanceof f1c) {
                            f1c f1cVar4 = (f1c) c1cVar3;
                            szb szbVar6 = new szb();
                            szbVar6.id = f1cVar4.id.id;
                            return new Pair(szbVar6, "file_" + f1cVar4.id.id);
                        }
                        if (c1cVar3 instanceof o1c) {
                            o1c o1cVar4 = (o1c) c1cVar3;
                            xzb xzbVar5 = new xzb();
                            xzbVar5.id = o1cVar4.id.id;
                            return new Pair(xzbVar5, "photo_" + o1cVar4.id.id);
                        }
                    }
                }
            } else if (z2) {
                c1c c1cVar4 = ((d6e) obj2).media;
                if (c1cVar4 instanceof f1c) {
                    f1c f1cVar5 = (f1c) c1cVar4;
                    szb szbVar7 = new szb();
                    szbVar7.id = f1cVar5.id.id;
                    return new Pair(szbVar7, "file_" + f1cVar5.id.id);
                }
                if (c1cVar4 instanceof o1c) {
                    o1c o1cVar5 = (o1c) c1cVar4;
                    xzb xzbVar6 = new xzb();
                    xzbVar6.id = o1cVar5.id.id;
                    return new Pair(xzbVar6, "photo_" + o1cVar5.id.id);
                }
                if (c1cVar4 instanceof m1c) {
                    m1c m1cVar2 = (m1c) c1cVar4;
                    if (!(obj instanceof ArrayList) && m1cVar2.extended_media.size() == 1) {
                        c1c c1cVar5 = m1cVar2.extended_media.get(0);
                        if (c1cVar5 instanceof f1c) {
                            f1c f1cVar6 = (f1c) c1cVar5;
                            szb szbVar8 = new szb();
                            szbVar8.id = f1cVar6.id.id;
                            return new Pair(szbVar8, "file_" + f1cVar6.id.id);
                        }
                        if (c1cVar5 instanceof o1c) {
                            o1c o1cVar6 = (o1c) c1cVar5;
                            xzb xzbVar7 = new xzb();
                            xzbVar7.id = o1cVar6.id.id;
                            return new Pair(xzbVar7, "photo_" + o1cVar6.id.id);
                        }
                    }
                }
            } else if (obj2 instanceof d9e) {
                c1c c1cVar6 = ((d9e) obj2).media;
                if (c1cVar6 instanceof f1c) {
                    f1c f1cVar7 = (f1c) c1cVar6;
                    szb szbVar9 = new szb();
                    szbVar9.id = f1cVar7.id.id;
                    return new Pair(szbVar9, "file_" + f1cVar7.id.id);
                }
                if (c1cVar6 instanceof o1c) {
                    o1c o1cVar7 = (o1c) c1cVar6;
                    xzb xzbVar8 = new xzb();
                    xzbVar8.id = o1cVar7.id.id;
                    return new Pair(xzbVar8, "photo_" + o1cVar7.id.id);
                }
            } else {
                if (obj2 instanceof g3c) {
                    g3c g3cVar = (g3c) obj2;
                    xzb xzbVar9 = new xzb();
                    xzbVar9.id = g3cVar.id;
                    return new Pair(xzbVar9, "photo_" + g3cVar.id);
                }
                if (obj2 instanceof hzb) {
                    hzb hzbVar = (hzb) obj2;
                    szb szbVar10 = new szb();
                    szbVar10.id = hzbVar.id;
                    return new Pair(szbVar10, "file_" + hzbVar.id);
                }
                if (obj2 instanceof p7e) {
                    c1c c1cVar7 = ((p7e) obj2).answer.input_media;
                    if (c1cVar7 instanceof f1c) {
                        f1c f1cVar8 = (f1c) c1cVar7;
                        szb szbVar11 = new szb();
                        szbVar11.id = f1cVar8.id.id;
                        return new Pair(szbVar11, "file_" + f1cVar8.id.id);
                    }
                    if (c1cVar7 instanceof o1c) {
                        o1c o1cVar8 = (o1c) c1cVar7;
                        xzb xzbVar10 = new xzb();
                        xzbVar10.id = o1cVar8.id.id;
                        return new Pair(xzbVar10, "photo_" + o1cVar8.id.id);
                    }
                } else {
                    if (obj2 instanceof pee) {
                        pee peeVar = (pee) obj2;
                        szb szbVar12 = new szb();
                        szbVar12.id = peeVar.id.id;
                        return new Pair(szbVar12, "file_" + peeVar.id.id);
                    }
                    if (obj2 instanceof qee) {
                        qee qeeVar = (qee) obj2;
                        szb szbVar13 = new szb();
                        szbVar13.id = qeeVar.id.id;
                        return new Pair(szbVar13, "file_" + qeeVar.id.id);
                    }
                    if (obj2 instanceof wle) {
                        wle wleVar = (wle) obj2;
                        szb szbVar14 = new szb();
                        szbVar14.id = wleVar.sticker.document.id;
                        return new Pair(szbVar14, "file_" + wleVar.sticker.document.id);
                    }
                    if (obj2 instanceof g9e) {
                        g9e g9eVar = (g9e) obj2;
                        szb szbVar15 = new szb();
                        szbVar15.id = g9eVar.id.id;
                        return new Pair(szbVar15, "file_" + g9eVar.id.id);
                    }
                    if (obj2 instanceof o9e) {
                        o5c o5cVar = ((o9e) obj2).media;
                        if (o5cVar instanceof p5c) {
                            p5c p5cVar = (p5c) o5cVar;
                            szb szbVar16 = new szb();
                            szbVar16.id = p5cVar.id.id;
                            return new Pair(szbVar16, "file_" + p5cVar.id.id);
                        }
                        if (o5cVar instanceof q5c) {
                            q5c q5cVar = (q5c) o5cVar;
                            xzb xzbVar11 = new xzb();
                            xzbVar11.id = q5cVar.id.id;
                            return new Pair(xzbVar11, "photo_" + q5cVar.id.id);
                        }
                    } else {
                        if (obj2 instanceof uzb) {
                            uzb uzbVar = (uzb) obj2;
                            return new Pair(uzbVar, "loc_" + uzbVar.local_id + "_" + uzbVar.volume_id);
                        }
                        if (obj2 instanceof szb) {
                            szb szbVar17 = (szb) obj2;
                            return new Pair(szbVar17, "file_" + szbVar17.id);
                        }
                        if (obj2 instanceof xzb) {
                            xzb xzbVar12 = (xzb) obj2;
                            return new Pair(xzbVar12, "photo_" + xzbVar12.id);
                        }
                        if (obj2 instanceof wzb) {
                            wzb wzbVar = (wzb) obj2;
                            return new Pair(wzbVar, "avatar_" + wzbVar.id);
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

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
    
        if ((r1 instanceof f1c) != false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0048, code lost:
    
        if ((r1 instanceof f1c) != false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0061, code lost:
    
        if ((r1 instanceof f1c) != false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x007a, code lost:
    
        if ((r1 instanceof f1c) != false) goto L157;
     */
    /* JADX WARN: Removed duplicated region for block: B:157:0x022c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean w(byte[] bArr, rzb rzbVar, rzb rzbVar2, Object... objArr) {
        String str;
        Object obj = objArr[0];
        if (obj instanceof k0d) {
            kdi.a((k0d) obj).document.file_reference = bArr;
            return true;
        }
        if (!(obj instanceof w4c)) {
            if (objArr.length >= 2) {
                Object obj2 = objArr[1];
                if (obj2 instanceof cfe) {
                    if (((cfe) obj2).media instanceof m1c) {
                        if (!(obj instanceof o1c)) {
                        }
                    }
                }
            }
            if (objArr.length >= 2) {
                Object obj3 = objArr[1];
                if (obj3 instanceof cfe) {
                    if (((cfe) obj3).media instanceof r1c) {
                        if (!(obj instanceof o1c)) {
                        }
                    }
                }
            }
            if (objArr.length >= 2) {
                Object obj4 = objArr[1];
                if (obj4 instanceof d6e) {
                    if (((d6e) obj4).media instanceof m1c) {
                        if (!(obj instanceof o1c)) {
                        }
                    }
                }
            }
            if (objArr.length >= 2) {
                Object obj5 = objArr[1];
                if (obj5 instanceof d6e) {
                    if (((d6e) obj5).media instanceof r1c) {
                        if (!(obj instanceof o1c)) {
                        }
                    }
                }
            }
            if (obj instanceof cfe) {
                c1c c1cVar = ((cfe) obj).media;
                if (!(c1cVar instanceof f1c)) {
                    if (c1cVar instanceof o1c) {
                        o1c o1cVar = (o1c) c1cVar;
                        if (!Arrays.equals(o1cVar.id.file_reference, bArr)) {
                            o1cVar.id.file_reference = bArr;
                            return true;
                        }
                    }
                    return true;
                }
                f1c f1cVar = (f1c) c1cVar;
                if (!Arrays.equals(f1cVar.id.file_reference, bArr)) {
                    f1cVar.id.file_reference = bArr;
                    return true;
                }
            } else if (obj instanceof d6e) {
                c1c c1cVar2 = ((d6e) obj).media;
                if (!(c1cVar2 instanceof f1c)) {
                    if (c1cVar2 instanceof o1c) {
                        o1c o1cVar2 = (o1c) c1cVar2;
                        if (!Arrays.equals(o1cVar2.id.file_reference, bArr)) {
                            o1cVar2.id.file_reference = bArr;
                            return true;
                        }
                    }
                    return true;
                }
                f1c f1cVar2 = (f1c) c1cVar2;
                if (!Arrays.equals(f1cVar2.id.file_reference, bArr)) {
                    f1cVar2.id.file_reference = bArr;
                    return true;
                }
            } else if (obj instanceof d9e) {
                c1c c1cVar3 = ((d9e) obj).media;
                if (!(c1cVar3 instanceof f1c)) {
                    if (c1cVar3 instanceof o1c) {
                        o1c o1cVar3 = (o1c) c1cVar3;
                        if (!Arrays.equals(o1cVar3.id.file_reference, bArr)) {
                            o1cVar3.id.file_reference = bArr;
                            return true;
                        }
                    }
                    return true;
                }
                f1c f1cVar3 = (f1c) c1cVar3;
                if (!Arrays.equals(f1cVar3.id.file_reference, bArr)) {
                    f1cVar3.id.file_reference = bArr;
                    return true;
                }
            } else if (obj instanceof p7e) {
                c1c c1cVar4 = ((p7e) obj).answer.input_media;
                if (!(c1cVar4 instanceof f1c)) {
                    if (c1cVar4 instanceof o1c) {
                        o1c o1cVar4 = (o1c) c1cVar4;
                        if (!Arrays.equals(o1cVar4.id.file_reference, bArr)) {
                            o1cVar4.id.file_reference = bArr;
                            return true;
                        }
                    }
                    return true;
                }
                f1c f1cVar4 = (f1c) c1cVar4;
                if (!Arrays.equals(f1cVar4.id.file_reference, bArr)) {
                    f1cVar4.id.file_reference = bArr;
                    return true;
                }
            } else if (obj instanceof pee) {
                pee peeVar = (pee) obj;
                if (!Arrays.equals(peeVar.id.file_reference, bArr)) {
                    peeVar.id.file_reference = bArr;
                    return true;
                }
            } else if (obj instanceof qee) {
                qee qeeVar = (qee) obj;
                if (!Arrays.equals(qeeVar.id.file_reference, bArr)) {
                    qeeVar.id.file_reference = bArr;
                    return true;
                }
            } else if (obj instanceof wle) {
                wle wleVar = (wle) obj;
                if (!Arrays.equals(wleVar.sticker.document.file_reference, bArr)) {
                    wleVar.sticker.document.file_reference = bArr;
                    return true;
                }
            } else if (obj instanceof g9e) {
                g9e g9eVar = (g9e) obj;
                if (!Arrays.equals(g9eVar.id.file_reference, bArr)) {
                    g9eVar.id.file_reference = bArr;
                    return true;
                }
            } else {
                if (!(obj instanceof o9e)) {
                    Object obj6 = objArr[1];
                    if (obj6 instanceof dc4) {
                        dc4 dc4Var = (dc4) obj6;
                        if (rzbVar != null) {
                            if (!Arrays.equals(dc4Var.U.file_reference, rzbVar.file_reference)) {
                                str = i21.a ? Utilities.f(dc4Var.U.file_reference) : null;
                                dc4Var.U = rzbVar;
                                if (i21.a) {
                                    r1 = Utilities.f(rzbVar.file_reference);
                                }
                                if (i21.a) {
                                    xc4.b("debug_loading: from fileref cache updated fileref from " + str + " to " + r1);
                                }
                            }
                        } else if (!Arrays.equals(rzbVar2.file_reference, bArr)) {
                            String f = i21.a ? Utilities.f(dc4Var.U.file_reference) : null;
                            rzb rzbVar3 = dc4Var.U;
                            rzbVar2.file_reference = bArr;
                            rzbVar3.file_reference = bArr;
                            r1 = i21.a ? Utilities.f(bArr) : null;
                            str = f;
                            if (i21.a) {
                            }
                        }
                    }
                    return true;
                }
                o5c o5cVar = ((o9e) obj).media;
                if (!(o5cVar instanceof p5c)) {
                    if (o5cVar instanceof q5c) {
                        q5c q5cVar = (q5c) o5cVar;
                        if (!Arrays.equals(q5cVar.id.file_reference, bArr)) {
                            q5cVar.id.file_reference = bArr;
                            return true;
                        }
                    }
                    return true;
                }
                p5c p5cVar = (p5c) o5cVar;
                if (!Arrays.equals(p5cVar.id.file_reference, bArr)) {
                    p5cVar.id.file_reference = bArr;
                    return true;
                }
            }
        }
        return false;
    }

    public final void a(ArrayList arrayList, TLObject tLObject, bvb bvbVar) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            td4 td4Var = (td4) arrayList.get(i);
            s(td4Var.a, td4Var.b, tLObject, bvbVar, i == size + (-1), false);
            i++;
        }
        arrayList.clear();
    }

    public final rd4 b(String str) {
        HashMap hashMap = this.c;
        rd4 rd4Var = (rd4) hashMap.get(str);
        if (rd4Var == null || Math.abs(System.currentTimeMillis() - rd4Var.b) < 60000) {
            return rd4Var;
        }
        hashMap.remove(str);
        return null;
    }

    public final byte[] d(jlb jlbVar, rzb rzbVar, boolean[] zArr, rzb[] rzbVarArr) {
        cob cobVar;
        if (jlbVar == null || (cobVar = jlbVar.photo) == null) {
            return null;
        }
        if (!(rzbVar instanceof uzb) && !(rzbVar instanceof wzb)) {
            return null;
        }
        if (rzbVar instanceof wzb) {
            zArr[0] = true;
            if (q(null, jlbVar, false, rzbVar, rzbVarArr, zArr)) {
                return new byte[0];
            }
            return null;
        }
        byte[] h = h(cobVar.photo_small, rzbVar, zArr);
        if (q(null, jlbVar, false, rzbVar, rzbVarArr, zArr)) {
            return new byte[0];
        }
        if (h == null) {
            return q(null, jlbVar, true, rzbVar, rzbVarArr, zArr) ? new byte[0] : h(jlbVar.photo.photo_big, rzbVar, zArr);
        }
        return h;
    }

    public final byte[] f(w8d w8dVar, rzb rzbVar, boolean[] zArr, rzb[] rzbVarArr) {
        u9d u9dVar = w8dVar.photo;
        if (u9dVar == null || !(rzbVar instanceof uzb)) {
            return null;
        }
        byte[] h = h(u9dVar.photo_small, rzbVar, zArr);
        if (q(w8dVar, null, false, rzbVar, rzbVarArr, zArr)) {
            return new byte[0];
        }
        if (h == null) {
            return q(w8dVar, null, true, rzbVar, rzbVarArr, zArr) ? new byte[0] : h(w8dVar.photo.photo_big, rzbVar, zArr);
        }
        return h;
    }

    /* JADX WARN: Removed duplicated region for block: B:187:0x02f8 A[LOOP:6: B:181:0x02ca->B:187:0x02f8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04c2 A[EDGE_INSN: B:188:0x04c2->B:21:0x04c2 BREAK  A[LOOP:6: B:181:0x02ca->B:187:0x02f8], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0431  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair m(rzb rzbVar, String str, TLObject tLObject, Object... objArr) {
        rzb[] rzbVarArr;
        boolean[] zArr;
        byte[] bArr;
        i0d i0dVar;
        Object obj;
        byte[] d;
        int i;
        rzb rzbVar2;
        Pair m;
        rzb rzbVar3 = null;
        if ((rzbVar instanceof uzb) || (rzbVar instanceof wzb) || (rzbVar instanceof szb)) {
            rzbVarArr = new rzb[1];
            zArr = new boolean[1];
        } else {
            rzbVarArr = null;
            zArr = null;
        }
        if (str == null || (m = m(rzbVar, null, tLObject, objArr)) == null) {
            bArr = null;
        } else {
            bArr = (byte[]) m.first;
            Object obj2 = m.second;
            if (obj2 != null && rzbVarArr != null) {
                rzbVarArr[0] = (rzb) obj2;
            }
        }
        if (tLObject instanceof z2b) {
            z2b z2bVar = (z2b) tLObject;
            if (kdi.a(z2bVar).document != null) {
                bArr = e(kdi.a(z2bVar).document, kdi.a(z2bVar).alt_documents, rzbVar, zArr, rzbVarArr);
            } else if (kdi.a(z2bVar).photo != null) {
                bArr = i(kdi.a(z2bVar).photo, rzbVar, zArr, rzbVarArr);
            }
        } else if (tLObject instanceof und) {
            und undVar = (und) tLObject;
            if (undVar.messages.isEmpty()) {
                boolean z = i21.a;
                xc4.b("empty messages, file ref not found");
            } else {
                int size = undVar.messages.size();
                for (int i2 = 0; i2 < size; i2++) {
                    a9c a9cVar = undVar.messages.get(i2);
                    fec fecVar = a9cVar.media;
                    if (fecVar instanceof yec) {
                        yec yecVar = (yec) fecVar;
                        for (0; i < yecVar.extended_media.size(); i + 1) {
                            zdc zdcVar = yecVar.extended_media.get(i);
                            if (zdcVar instanceof aec) {
                                bArr = j(((aec) zdcVar).media, rzbVar, zArr, rzbVarArr);
                            }
                            i = bArr == null ? i + 1 : 0;
                        }
                    } else {
                        prc prcVar = a9cVar.rich_message;
                        if (prcVar != null) {
                            bArr = l(prcVar, rzbVar, zArr, rzbVarArr);
                        } else if (fecVar instanceof bfc) {
                            bArr = k((bfc) fecVar, rzbVar, zArr, rzbVarArr);
                        } else if (fecVar != null) {
                            bArr = j(fecVar, rzbVar, zArr, rzbVarArr);
                        } else {
                            b9c b9cVar = a9cVar.action;
                            if ((b9cVar instanceof t9c) || (b9cVar instanceof kcc)) {
                                bArr = i(b9cVar.photo, rzbVar, zArr, rzbVarArr);
                            }
                        }
                    }
                }
                if (bArr == null) {
                    getMessagesStorage().x1(undVar.messages.get(0), undVar.users, undVar.chats, true);
                    boolean z2 = i21.a;
                    xc4.b("file ref not found in messages, replacing message");
                }
            }
        } else if (tLObject instanceof kkd) {
            ArrayList<dsb> arrayList = ((kkd) tLObject).videos;
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                dsb dsbVar = arrayList.get(i3);
                i3++;
                bArr = e(dsbVar, null, rzbVar, zArr, rzbVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof kld) {
            kld kldVar = (kld) tLObject;
            getMediaDataController().A1(kldVar.hash, (int) (System.currentTimeMillis() / 1000), kldVar.reactions, false);
            ArrayList<tfb> arrayList2 = kldVar.reactions;
            int size3 = arrayList2.size();
            int i4 = 0;
            while (i4 < size3) {
                tfb tfbVar = arrayList2.get(i4);
                i4++;
                tfb tfbVar2 = tfbVar;
                byte[] e = e(tfbVar2.static_icon, null, rzbVar, zArr, rzbVarArr);
                if (e != null || (e = e(tfbVar2.appear_animation, null, rzbVar, zArr, rzbVarArr)) != null || (e = e(tfbVar2.select_animation, null, rzbVar, zArr, rzbVarArr)) != null || (e = e(tfbVar2.activate_animation, null, rzbVar, zArr, rzbVarArr)) != null || (e = e(tfbVar2.effect_animation, null, rzbVar, zArr, rzbVarArr)) != null || (e = e(tfbVar2.around_animation, null, rzbVar, zArr, rzbVarArr)) != null) {
                    bArr = e;
                    break;
                }
                bArr = e(tfbVar2.center_icon, null, rzbVar, zArr, rzbVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof pud) {
            pud pudVar = (pud) tLObject;
            getMessagesController().o4(pudVar.users, false);
            getMessagesController().h4(pudVar.chats, false);
            x8d x8dVar = pudVar.full_user;
            igb igbVar = x8dVar.bot_info;
            if (igbVar != null) {
                getMessagesStorage().r2(x8dVar, true);
                if (bArr == null) {
                    bArr = e(igbVar.description_document, null, rzbVar, zArr, rzbVarArr);
                }
                if (bArr == null) {
                    bArr = i(igbVar.description_photo, rzbVar, zArr, rzbVarArr);
                }
            }
        } else if (tLObject instanceof lfb) {
            ArrayList<gfb> arrayList3 = ((lfb) tLObject).bot.icons;
            int size4 = arrayList3.size();
            int i5 = 0;
            while (i5 < size4) {
                gfb gfbVar = arrayList3.get(i5);
                i5++;
                bArr = e(gfbVar.icon, null, rzbVar, zArr, rzbVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof pjd) {
            pjd pjdVar = (pjd) tLObject;
            try {
                yda.f1 = pjdVar;
                yda.z();
            } catch (Exception e2) {
                xc4.g(e2, true);
            }
            try {
                jq7.e().k(jq7.Z4, new Object[0]);
            } catch (Exception e3) {
                xc4.g(e3, true);
            }
            try {
                dsb dsbVar2 = pjdVar.document;
                if (dsbVar2 != null) {
                    bArr = dsbVar2.file_reference;
                    szb szbVar = new szb();
                    dsb dsbVar3 = pjdVar.document;
                    szbVar.id = dsbVar3.id;
                    szbVar.access_hash = dsbVar3.access_hash;
                    szbVar.file_reference = dsbVar3.file_reference;
                    szbVar.thumb_size = "";
                    rzbVarArr = new rzb[]{szbVar};
                }
            } catch (Exception e4) {
                xc4.g(e4, true);
                bArr = null;
            }
            if (bArr == null) {
                bArr = e(pjdVar.document, null, rzbVar, zArr, rzbVarArr);
            }
            if (bArr == null) {
                bArr = e(pjdVar.sticker, null, rzbVar, zArr, rzbVarArr);
            }
        } else if (tLObject instanceof xpd) {
            xpd xpdVar = (xpd) tLObject;
            getMessagesController().h4(xpdVar.chats, false);
            getMessagesController().o4(xpdVar.users, false);
            bArr = g(xpdVar.webpage, rzbVar, zArr, rzbVarArr);
        } else if (tLObject instanceof xcd) {
            bArr = g((xcd) tLObject, rzbVar, zArr, rzbVarArr);
        } else if (tLObject instanceof qfd) {
            qfd qfdVar = (qfd) tLObject;
            int size5 = qfdVar.wallpapers.size();
            for (int i6 = 0; i6 < size5; i6++) {
                bArr = e(qfdVar.wallpapers.get(i6).document, null, rzbVar, zArr, rzbVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof qbd) {
            bArr = e(((qbd) tLObject).document, null, rzbVar, zArr, rzbVarArr);
        } else if (tLObject instanceof i1d) {
            bArr = e(((i1d) tLObject).document, null, rzbVar, zArr, rzbVarArr);
        } else if (tLObject instanceof Vector) {
            Vector vector = (Vector) tLObject;
            if (!vector.objects.isEmpty()) {
                int size6 = vector.objects.size();
                for (int i7 = 0; i7 < size6; i7++) {
                    Object obj3 = vector.objects.get(i7);
                    if (obj3 instanceof c2d) {
                        d = e(((c2d) obj3).document, null, rzbVar, zArr, rzbVarArr);
                    } else if (!(obj3 instanceof w8d)) {
                        if (obj3 instanceof jlb) {
                            d = d((jlb) obj3, rzbVar, zArr, rzbVarArr);
                        }
                        if (bArr == null) {
                            break;
                        }
                    } else {
                        d = f((w8d) obj3, rzbVar, zArr, rzbVarArr);
                    }
                    bArr = d;
                    if (bArr == null) {
                    }
                }
            }
        } else if (tLObject instanceof amd) {
            amd amdVar = (amd) tLObject;
            if (!amdVar.chats.isEmpty()) {
                int size7 = amdVar.chats.size();
                for (int i8 = 0; i8 < size7; i8++) {
                    bArr = d(amdVar.chats.get(i8), rzbVar, zArr, rzbVarArr);
                    if (bArr != null) {
                        break;
                    }
                }
            }
        } else if (tLObject instanceof uod) {
            uod uodVar = (uod) tLObject;
            int size8 = uodVar.gifs.size();
            for (int i9 = 0; i9 < size8; i9++) {
                bArr = e(uodVar.gifs.get(i9), null, rzbVar, zArr, rzbVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof jpd) {
            jpd jpdVar = (jpd) tLObject;
            if (bArr == null) {
                int size9 = jpdVar.documents.size();
                for (int i10 = 0; i10 < size9; i10++) {
                    bArr = e(jpdVar.documents.get(i10), null, rzbVar, zArr, rzbVarArr);
                    if (bArr != null) {
                        break;
                    }
                }
            }
        } else if (tLObject instanceof nod) {
            nod nodVar = (nod) tLObject;
            int size10 = nodVar.stickers.size();
            for (int i11 = 0; i11 < size10; i11++) {
                bArr = e(nodVar.stickers.get(i11), null, rzbVar, zArr, rzbVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof bnd) {
            bnd bndVar = (bnd) tLObject;
            int size11 = bndVar.stickers.size();
            for (int i12 = 0; i12 < size11; i12++) {
                bArr = e(bndVar.stickers.get(i12), null, rzbVar, zArr, rzbVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof qsd) {
            qsd qsdVar = (qsd) tLObject;
            int size12 = qsdVar.photos.size();
            for (int i13 = 0; i13 < size12; i13++) {
                bArr = i(qsdVar.photos.get(i13), rzbVar, zArr, rzbVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof ntd) {
            ntd ntdVar = (ntd) tLObject;
            if (!ntdVar.stories.isEmpty()) {
                i0dVar = ntdVar.stories.get(0);
                if (kdi.a(i0dVar) != null) {
                    if (bArr == null && kdi.a(i0dVar).photo != null) {
                        bArr = i(kdi.a(i0dVar).photo, rzbVar, zArr, rzbVarArr);
                    }
                    if (bArr == null && kdi.a(i0dVar).video_cover != null) {
                        bArr = i(kdi.a(i0dVar).video_cover, rzbVar, zArr, rzbVarArr);
                    }
                    if (bArr == null && kdi.a(i0dVar).document != null) {
                        bArr = e(kdi.a(i0dVar).document, kdi.a(i0dVar).alt_documents, rzbVar, zArr, rzbVarArr);
                    }
                    obj = objArr[1];
                    if (obj instanceof dc4) {
                        Object obj4 = ((dc4) obj).o0;
                        if (obj4 instanceof i0d) {
                            i0d i0dVar2 = (i0d) obj4;
                            if (i0dVar == null) {
                                q7d q7dVar = new q7d();
                                q7dVar.peer = getMessagesController().C1(i0dVar2.dialogId);
                                l0d l0dVar = new l0d();
                                q7dVar.story = l0dVar;
                                l0dVar.id = i0dVar2.id;
                                ArrayList arrayList4 = new ArrayList();
                                arrayList4.add(q7dVar);
                                getMessagesController().c4(arrayList4, null, null, false, 0);
                            } else {
                                w8d b2 = getMessagesController().b2(Long.valueOf(i0dVar2.dialogId));
                                if (b2 != null && b2.contact) {
                                    rd7.w1(this.currentAccount).S1().k.k(i0dVar2.dialogId, i0dVar);
                                }
                            }
                            if (i0dVar != null && bArr == null) {
                                q7d q7dVar2 = new q7d();
                                q7dVar2.peer = rd7.w1(this.currentAccount).C1(i0dVar2.dialogId);
                                q7dVar2.story = i0dVar;
                                ArrayList arrayList5 = new ArrayList();
                                arrayList5.add(q7dVar2);
                                rd7.w1(this.currentAccount).c4(arrayList5, null, null, false, 0);
                            }
                        }
                    }
                }
            }
            i0dVar = null;
            obj = objArr[1];
            if (obj instanceof dc4) {
            }
        }
        if (bArr == null) {
            return null;
        }
        if (rzbVarArr != null && (rzbVar2 = rzbVarArr[0]) != null) {
            rzbVar3 = rzbVar2;
        }
        return new Pair(bArr, rzbVar3);
    }

    public final boolean q(w8d w8dVar, jlb jlbVar, boolean z, rzb rzbVar, rzb[] rzbVarArr, boolean[] zArr) {
        r2c x2cVar;
        r2c r2cVar;
        if (zArr == null || !zArr[0]) {
            return false;
        }
        wzb wzbVar = new wzb();
        long j = rzbVar.volume_id;
        wzbVar.id = j;
        wzbVar.volume_id = j;
        wzbVar.local_id = rzbVar.local_id;
        wzbVar.big = z;
        if (w8dVar == null) {
            if (!lc2.T(jlbVar)) {
                x2cVar = new x2c();
                x2cVar.chat_id = jlbVar.id;
            } else if (jlbVar.access_hash != 0 || jlbVar.fromMessageDialogId == 0 || jlbVar.fromMessageId == 0) {
                x2cVar = new t2c();
                x2cVar.channel_id = jlbVar.id;
                x2cVar.access_hash = jlbVar.access_hash;
            } else {
                u2c u2cVar = new u2c();
                u2cVar.channel_id = jlbVar.id;
                u2cVar.peer = getMessagesController().n1(jlbVar.fromMessageDialogId);
                u2cVar.msg_id = jlbVar.fromMessageId;
                x2cVar = u2cVar;
            }
            wzbVar.photo_id = jlbVar.photo.photo_id;
            r2cVar = x2cVar;
        } else if (w8dVar.access_hash != 0 || w8dVar.fromMessageId == 0 || w8dVar.fromMessageDialogId == 0) {
            r2cVar = new b3c();
            r2cVar.user_id = w8dVar.id;
            r2cVar.access_hash = w8dVar.access_hash;
            wzbVar.photo_id = w8dVar.photo.photo_id;
        } else {
            r2cVar = new c3c();
            r2cVar.user_id = w8dVar.id;
            r2cVar.peer = getMessagesController().n1(w8dVar.fromMessageDialogId);
            r2cVar.msg_id = w8dVar.fromMessageId;
            wzbVar.photo_id = w8dVar.photo.photo_id;
        }
        wzbVar.peer = r2cVar;
        rzbVarArr[0] = wzbVar;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0742  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x07ea  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0801  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0032  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v51 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(String str, String str2, TLObject tLObject, bvb bvbVar, boolean z, boolean z2) {
        String str3;
        String str4;
        bvb bvbVar2;
        boolean z3;
        ArrayList arrayList;
        boolean[] zArr;
        boolean z4;
        boolean[] zArr2;
        ArrayList arrayList2;
        int i;
        boolean z5;
        int i2;
        i0d i0dVar;
        i0d i0dVar2;
        boolean z6;
        Object obj;
        sd4 sd4Var;
        HashMap hashMap;
        dsb dsbVar;
        int i3;
        int i4;
        byte[] e;
        ArrayList arrayList3;
        long j;
        int i5;
        byte[] i6;
        int i7;
        int i8;
        int i9;
        boolean z7 = tLObject instanceof kkd;
        if (z7) {
            str4 = "premium_promo";
        } else if (tLObject instanceof qfd) {
            str4 = "wallpaper";
        } else if (tLObject instanceof uod) {
            str4 = "gif";
        } else if (tLObject instanceof nod) {
            str4 = "recent";
        } else if (tLObject instanceof bnd) {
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
                        sd4 sd4Var2 = (sd4) arrayList4.get(i10);
                        if (sd4Var2.d) {
                            i8 = size;
                            i9 = i10;
                        } else {
                            i8 = size;
                            i9 = i10;
                            if (s(sd4Var2.c, null, tLObject, bvbVar, z && !z3, z2)) {
                                z3 = true;
                            }
                        }
                        i10 = i9 + 1;
                        size = i8;
                    }
                    bvbVar2 = bvbVar;
                    if (z3 && ((rd4) hashMap2.get(str3)) == null) {
                        rd4 rd4Var = new rd4();
                        rd4Var.a = tLObject;
                        rd4Var.b = System.currentTimeMillis();
                        hashMap2.put(str3, rd4Var);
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
                    rzb[] rzbVarArr = null;
                    byte[] bArr = null;
                    while (i11 < size2) {
                        sd4 sd4Var3 = (sd4) arrayList.get(i11);
                        if (sd4Var3.d) {
                            arrayList2 = arrayList;
                            i = size2;
                            z5 = z7;
                            hashMap = hashMap2;
                            z6 = r12;
                            i2 = i11;
                        } else {
                            if (bvbVar2 == null || !i21.a) {
                                zArr = zArr3;
                            } else {
                                Object[] objArr = sd4Var3.b;
                                zArr = zArr3;
                                if (objArr.length > r12) {
                                    Object obj2 = objArr[r12];
                                    if (obj2 instanceof dc4) {
                                        xc4.d("debug_loading: " + ((dc4) obj2).I0.getName() + " can't update file reference: " + bvbVar2.code + " " + bvbVar2.text);
                                    }
                                }
                            }
                            rzb rzbVar = sd4Var3.a;
                            if ((rzbVar instanceof uzb) || (rzbVar instanceof wzb) || (rzbVar instanceof szb)) {
                                z4 = true;
                                rzbVarArr = new rzb[1];
                                zArr2 = new boolean[1];
                            } else {
                                zArr2 = zArr;
                                z4 = true;
                            }
                            sd4Var3.d = z4;
                            if (tLObject instanceof z2b) {
                                z2b z2bVar = (z2b) tLObject;
                                if (kdi.a(z2bVar).document != null) {
                                    bArr = e(kdi.a(z2bVar).document, kdi.a(z2bVar).alt_documents, sd4Var3.a, zArr2, rzbVarArr);
                                } else if (kdi.a(z2bVar).photo != null) {
                                    bArr = i(kdi.a(z2bVar).photo, sd4Var3.a, zArr2, rzbVarArr);
                                }
                                arrayList2 = arrayList;
                                i = size2;
                                sd4Var = sd4Var3;
                                z5 = z7;
                            } else {
                                if (tLObject instanceof und) {
                                    und undVar = (und) tLObject;
                                    if (undVar.messages.isEmpty()) {
                                        arrayList2 = arrayList;
                                        i = size2;
                                        z5 = z7;
                                        boolean z8 = i21.a;
                                        xc4.b("empty messages, file ref not found");
                                    } else {
                                        int size3 = undVar.messages.size();
                                        arrayList2 = arrayList;
                                        int i12 = 0;
                                        while (true) {
                                            if (i12 >= size3) {
                                                i = size2;
                                                z5 = z7;
                                                i5 = 0;
                                                break;
                                            }
                                            a9c a9cVar = undVar.messages.get(i12);
                                            int i13 = i12;
                                            fec fecVar = a9cVar.media;
                                            i = size2;
                                            if (fecVar instanceof yec) {
                                                yec yecVar = (yec) fecVar;
                                                z5 = z7;
                                                int i14 = 0;
                                                while (i14 < yecVar.extended_media.size()) {
                                                    zdc zdcVar = yecVar.extended_media.get(i14);
                                                    yec yecVar2 = yecVar;
                                                    if (zdcVar instanceof aec) {
                                                        bArr = j(((aec) zdcVar).media, sd4Var3.a, zArr2, rzbVarArr);
                                                    }
                                                    if (bArr != null) {
                                                        break;
                                                    }
                                                    i14++;
                                                    yecVar = yecVar2;
                                                }
                                            } else {
                                                z5 = z7;
                                                prc prcVar = a9cVar.rich_message;
                                                if (prcVar != null) {
                                                    i6 = l(prcVar, sd4Var3.a, zArr2, rzbVarArr);
                                                } else if (fecVar instanceof bfc) {
                                                    i6 = k((bfc) fecVar, sd4Var3.a, zArr2, rzbVarArr);
                                                } else if (fecVar != null) {
                                                    i6 = j(fecVar, sd4Var3.a, zArr2, rzbVarArr);
                                                } else {
                                                    b9c b9cVar = a9cVar.action;
                                                    if ((b9cVar instanceof t9c) || (b9cVar instanceof kcc)) {
                                                        i6 = i(b9cVar.photo, sd4Var3.a, zArr2, rzbVarArr);
                                                    }
                                                }
                                                bArr = i6;
                                            }
                                            if (bArr != null) {
                                                if (z) {
                                                    i7 = 0;
                                                    getMessagesStorage().x1(a9cVar, undVar.users, undVar.chats, false);
                                                } else {
                                                    i7 = 0;
                                                }
                                                i5 = i7;
                                            } else {
                                                i12 = i13 + 1;
                                                size2 = i;
                                                z7 = z5;
                                            }
                                        }
                                        if (bArr == null) {
                                            getMessagesStorage().x1(undVar.messages.get(i5), undVar.users, undVar.chats, true);
                                            boolean z9 = i21.a;
                                            xc4.b("file ref not found in messages, replacing message");
                                        }
                                    }
                                } else {
                                    arrayList2 = arrayList;
                                    i = size2;
                                    z5 = z7;
                                    if (z5) {
                                        ArrayList<dsb> arrayList5 = ((kkd) tLObject).videos;
                                        int size4 = arrayList5.size();
                                        int i15 = 0;
                                        while (i15 < size4) {
                                            dsb dsbVar2 = arrayList5.get(i15);
                                            i15++;
                                            bArr = e(dsbVar2, null, sd4Var3.a, zArr2, rzbVarArr);
                                            if (bArr != null) {
                                                break;
                                            }
                                        }
                                    } else {
                                        long j2 = 1000;
                                        if (tLObject instanceof kld) {
                                            kld kldVar = (kld) tLObject;
                                            getMediaDataController().A1(kldVar.hash, (int) (System.currentTimeMillis() / 1000), kldVar.reactions, false);
                                            ArrayList<tfb> arrayList6 = kldVar.reactions;
                                            int size5 = arrayList6.size();
                                            int i16 = 0;
                                            while (i16 < size5) {
                                                tfb tfbVar = arrayList6.get(i16);
                                                i16++;
                                                tfb tfbVar2 = tfbVar;
                                                byte[] e2 = e(tfbVar2.static_icon, null, sd4Var3.a, zArr2, rzbVarArr);
                                                if (e2 != null || (e2 = e(tfbVar2.appear_animation, null, sd4Var3.a, zArr2, rzbVarArr)) != null || (e2 = e(tfbVar2.select_animation, null, sd4Var3.a, zArr2, rzbVarArr)) != null || (e2 = e(tfbVar2.activate_animation, null, sd4Var3.a, zArr2, rzbVarArr)) != null || (e2 = e(tfbVar2.effect_animation, null, sd4Var3.a, zArr2, rzbVarArr)) != null || (e2 = e(tfbVar2.around_animation, null, sd4Var3.a, zArr2, rzbVarArr)) != null) {
                                                    bArr = e2;
                                                    break;
                                                }
                                                byte[] e3 = e(tfbVar2.center_icon, null, sd4Var3.a, zArr2, rzbVarArr);
                                                bArr = e3;
                                                if (e3 != null) {
                                                    break;
                                                }
                                            }
                                        } else if (tLObject instanceof pud) {
                                            pud pudVar = (pud) tLObject;
                                            getMessagesController().o4(pudVar.users, false);
                                            getMessagesController().h4(pudVar.chats, false);
                                            x8d x8dVar = pudVar.full_user;
                                            igb igbVar = x8dVar.bot_info;
                                            if (igbVar != null) {
                                                getMessagesStorage().r2(x8dVar, true);
                                                bArr = e(igbVar.description_document, null, sd4Var3.a, zArr2, rzbVarArr);
                                                if (bArr != null) {
                                                    i2 = i11;
                                                    hashMap = hashMap2;
                                                    zArr3 = zArr2;
                                                    z6 = true;
                                                } else {
                                                    bArr = i(igbVar.description_photo, sd4Var3.a, zArr2, rzbVarArr);
                                                }
                                            }
                                        } else {
                                            if (tLObject instanceof lfb) {
                                                efb efbVar = ((lfb) tLObject).bot;
                                                ArrayList<gfb> arrayList7 = efbVar.icons;
                                                int size6 = arrayList7.size();
                                                int i17 = 0;
                                                while (true) {
                                                    if (i17 >= size6) {
                                                        j = j2;
                                                        break;
                                                    }
                                                    gfb gfbVar = arrayList7.get(i17);
                                                    i17++;
                                                    j = j2;
                                                    bArr = e(gfbVar.icon, null, sd4Var3.a, zArr2, rzbVarArr);
                                                    if (bArr != null) {
                                                        break;
                                                    }
                                                    j2 = j;
                                                }
                                                if (z) {
                                                    mfb mfbVar = getMediaDataController().b;
                                                    ArrayList<efb> arrayList8 = new ArrayList<>(mfbVar.bots);
                                                    int i18 = 0;
                                                    while (true) {
                                                        if (i18 >= arrayList8.size()) {
                                                            i2 = i11;
                                                            break;
                                                        }
                                                        i2 = i11;
                                                        if (arrayList8.get(i18).bot_id == efbVar.bot_id) {
                                                            arrayList8.set(i18, efbVar);
                                                            break;
                                                        }
                                                        i18++;
                                                        i11 = i2;
                                                    }
                                                    mfbVar.bots = arrayList8;
                                                    getMediaDataController().y1(mfbVar, mfbVar.hash, (int) (System.currentTimeMillis() / j), false);
                                                } else {
                                                    i2 = i11;
                                                }
                                            } else {
                                                i2 = i11;
                                                if (tLObject instanceof pjd) {
                                                    pjd pjdVar = (pjd) tLObject;
                                                    try {
                                                        yda.f1 = pjdVar;
                                                        yda.z();
                                                    } catch (Exception e4) {
                                                        xc4.g(e4, true);
                                                    }
                                                    try {
                                                        jq7.e().k(jq7.Z4, new Object[0]);
                                                    } catch (Exception e5) {
                                                        xc4.g(e5, true);
                                                    }
                                                    try {
                                                        dsb dsbVar3 = pjdVar.document;
                                                        if (dsbVar3 != null) {
                                                            bArr = dsbVar3.file_reference;
                                                            szb szbVar = new szb();
                                                            dsb dsbVar4 = pjdVar.document;
                                                            szbVar.id = dsbVar4.id;
                                                            szbVar.access_hash = dsbVar4.access_hash;
                                                            szbVar.file_reference = dsbVar4.file_reference;
                                                            szbVar.thumb_size = "";
                                                            rzbVarArr = new rzb[]{szbVar};
                                                        }
                                                    } catch (Exception e6) {
                                                        xc4.g(e6, true);
                                                        bArr = null;
                                                    }
                                                    if (bArr == null) {
                                                        arrayList3 = null;
                                                        bArr = e(pjdVar.document, null, sd4Var3.a, zArr2, rzbVarArr);
                                                    } else {
                                                        arrayList3 = null;
                                                    }
                                                    if (bArr == null) {
                                                        e = e(pjdVar.sticker, arrayList3, sd4Var3.a, zArr2, rzbVarArr);
                                                        bArr = e;
                                                    }
                                                } else if (tLObject instanceof xpd) {
                                                    xpd xpdVar = (xpd) tLObject;
                                                    getMessagesController().h4(xpdVar.chats, false);
                                                    getMessagesController().o4(xpdVar.users, false);
                                                    bArr = g(xpdVar.webpage, sd4Var3.a, zArr2, rzbVarArr);
                                                } else if (tLObject instanceof xcd) {
                                                    bArr = g((xcd) tLObject, rzbVar, zArr2, rzbVarArr);
                                                } else if (tLObject instanceof qfd) {
                                                    qfd qfdVar = (qfd) tLObject;
                                                    int size7 = qfdVar.wallpapers.size();
                                                    int i19 = 0;
                                                    while (true) {
                                                        if (i19 >= size7) {
                                                            break;
                                                        }
                                                        byte[] e7 = e(qfdVar.wallpapers.get(i19).document, null, sd4Var3.a, zArr2, rzbVarArr);
                                                        if (e7 != null) {
                                                            bArr = e7;
                                                            break;
                                                        }
                                                        i19++;
                                                        bArr = e7;
                                                    }
                                                    if (bArr != null && z) {
                                                        getMessagesStorage().v1(1, qfdVar.wallpapers);
                                                    }
                                                } else {
                                                    if (tLObject instanceof qbd) {
                                                        qbd qbdVar = (qbd) tLObject;
                                                        e = e(qbdVar.document, null, rzbVar, zArr2, rzbVarArr);
                                                        if (e != null && z) {
                                                            ArrayList arrayList9 = new ArrayList();
                                                            arrayList9.add(qbdVar);
                                                            getMessagesStorage().v1(0, arrayList9);
                                                        }
                                                    } else if (tLObject instanceof i1d) {
                                                        i1d i1dVar = (i1d) tLObject;
                                                        e = e(i1dVar.document, null, rzbVar, zArr2, rzbVarArr);
                                                        if (e != null && z) {
                                                            pm.h3(new mw3((Object) i1dVar, (byte) 23));
                                                        }
                                                    } else if (tLObject instanceof Vector) {
                                                        Vector vector = (Vector) tLObject;
                                                        if (!vector.objects.isEmpty()) {
                                                            int size8 = vector.objects.size();
                                                            int i20 = 0;
                                                            while (i20 < size8) {
                                                                Object obj3 = vector.objects.get(i20);
                                                                if (obj3 instanceof c2d) {
                                                                    i3 = size8;
                                                                    i4 = i20;
                                                                    bArr = e(((c2d) obj3).document, null, sd4Var3.a, zArr2, rzbVarArr);
                                                                } else if (obj3 instanceof w8d) {
                                                                    w8d w8dVar = (w8d) obj3;
                                                                    byte[] f = f(w8dVar, sd4Var3.a, zArr2, rzbVarArr);
                                                                    if (!z || f == null) {
                                                                        i3 = size8;
                                                                        i4 = i20;
                                                                    } else {
                                                                        ArrayList arrayList10 = new ArrayList();
                                                                        arrayList10.add(w8dVar);
                                                                        i3 = size8;
                                                                        i4 = i20;
                                                                        getMessagesStorage().s1(arrayList10, null, true, true);
                                                                        pm.h3(new yw3(this, w8dVar, (byte) 27));
                                                                    }
                                                                    bArr = f;
                                                                } else {
                                                                    i3 = size8;
                                                                    i4 = i20;
                                                                    if (obj3 instanceof jlb) {
                                                                        final jlb jlbVar = (jlb) obj3;
                                                                        byte[] d = d(jlbVar, sd4Var3.a, zArr2, rzbVarArr);
                                                                        if (z && d != null) {
                                                                            ArrayList arrayList11 = new ArrayList();
                                                                            arrayList11.add(jlbVar);
                                                                            getMessagesStorage().s1(null, arrayList11, true, true);
                                                                            final byte b = 0;
                                                                            pm.h3(new Runnable(this) { // from class: qd4
                                                                                public final /* synthetic */ ud4 b;

                                                                                {
                                                                                    this.b = this;
                                                                                }

                                                                                @Override // java.lang.Runnable
                                                                                public final void run() {
                                                                                    byte b2 = b;
                                                                                    jlb jlbVar2 = jlbVar;
                                                                                    ud4 ud4Var = this.b;
                                                                                    switch (b2) {
                                                                                        case 0:
                                                                                            ud4Var.getMessagesController().f4(false, jlbVar2);
                                                                                            break;
                                                                                        default:
                                                                                            ud4Var.getMessagesController().f4(false, jlbVar2);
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
                                                    } else if (tLObject instanceof amd) {
                                                        amd amdVar = (amd) tLObject;
                                                        if (!amdVar.chats.isEmpty()) {
                                                            int size9 = amdVar.chats.size();
                                                            int i21 = 0;
                                                            while (true) {
                                                                if (i21 >= size9) {
                                                                    break;
                                                                }
                                                                final jlb jlbVar2 = amdVar.chats.get(i21);
                                                                bArr = d(jlbVar2, sd4Var3.a, zArr2, rzbVarArr);
                                                                if (bArr == null) {
                                                                    i21++;
                                                                } else if (z) {
                                                                    ArrayList arrayList12 = new ArrayList();
                                                                    arrayList12.add(jlbVar2);
                                                                    final byte b2 = 1;
                                                                    getMessagesStorage().s1(null, arrayList12, true, true);
                                                                    pm.h3(new Runnable(this) { // from class: qd4
                                                                        public final /* synthetic */ ud4 b;

                                                                        {
                                                                            this.b = this;
                                                                        }

                                                                        @Override // java.lang.Runnable
                                                                        public final void run() {
                                                                            byte b22 = b2;
                                                                            jlb jlbVar22 = jlbVar2;
                                                                            ud4 ud4Var = this.b;
                                                                            switch (b22) {
                                                                                case 0:
                                                                                    ud4Var.getMessagesController().f4(false, jlbVar22);
                                                                                    break;
                                                                                default:
                                                                                    ud4Var.getMessagesController().f4(false, jlbVar22);
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                }
                                                            }
                                                        }
                                                    } else if (tLObject instanceof uod) {
                                                        uod uodVar = (uod) tLObject;
                                                        int size10 = uodVar.gifs.size();
                                                        int i22 = 0;
                                                        while (true) {
                                                            if (i22 >= size10) {
                                                                break;
                                                            }
                                                            byte[] e8 = e(uodVar.gifs.get(i22), null, sd4Var3.a, zArr2, rzbVarArr);
                                                            if (e8 != null) {
                                                                bArr = e8;
                                                                break;
                                                            }
                                                            i22++;
                                                            bArr = e8;
                                                        }
                                                        if (z) {
                                                            getMediaDataController().B1(0, uodVar.gifs, true, 0, true);
                                                        }
                                                    } else if (tLObject instanceof jpd) {
                                                        jpd jpdVar = (jpd) tLObject;
                                                        if (bArr == null) {
                                                            int size11 = jpdVar.documents.size();
                                                            int i23 = 0;
                                                            while (true) {
                                                                if (i23 >= size11) {
                                                                    break;
                                                                }
                                                                byte[] e9 = e(jpdVar.documents.get(i23), null, sd4Var3.a, zArr2, rzbVarArr);
                                                                if (e9 != null) {
                                                                    bArr = e9;
                                                                    break;
                                                                }
                                                                i23++;
                                                                bArr = e9;
                                                            }
                                                        }
                                                        if (z) {
                                                            pm.h3(new yw3(this, jpdVar, (byte) 28));
                                                        }
                                                    } else if (tLObject instanceof nod) {
                                                        nod nodVar = (nod) tLObject;
                                                        int size12 = nodVar.stickers.size();
                                                        int i24 = 0;
                                                        while (true) {
                                                            if (i24 >= size12) {
                                                                break;
                                                            }
                                                            byte[] e10 = e(nodVar.stickers.get(i24), null, sd4Var3.a, zArr2, rzbVarArr);
                                                            if (e10 != null) {
                                                                bArr = e10;
                                                                break;
                                                            }
                                                            i24++;
                                                            bArr = e10;
                                                        }
                                                        if (z) {
                                                            getMediaDataController().B1(0, nodVar.stickers, false, 0, true);
                                                        }
                                                    } else if (tLObject instanceof bnd) {
                                                        bnd bndVar = (bnd) tLObject;
                                                        int size13 = bndVar.stickers.size();
                                                        int i25 = 0;
                                                        while (true) {
                                                            if (i25 >= size13) {
                                                                break;
                                                            }
                                                            byte[] e11 = e(bndVar.stickers.get(i25), null, sd4Var3.a, zArr2, rzbVarArr);
                                                            if (e11 != null) {
                                                                bArr = e11;
                                                                break;
                                                            }
                                                            i25++;
                                                            bArr = e11;
                                                        }
                                                        if (z) {
                                                            getMediaDataController().B1(2, bndVar.stickers, false, 0, true);
                                                        }
                                                    } else if (tLObject instanceof qsd) {
                                                        qsd qsdVar = (qsd) tLObject;
                                                        int size14 = qsdVar.photos.size();
                                                        for (int i26 = 0; i26 < size14; i26++) {
                                                            bArr = i(qsdVar.photos.get(i26), sd4Var3.a, zArr2, rzbVarArr);
                                                            if (bArr != null) {
                                                                break;
                                                            }
                                                        }
                                                    } else if (tLObject instanceof ntd) {
                                                        ntd ntdVar = (ntd) tLObject;
                                                        if (ntdVar.stories.isEmpty()) {
                                                            i0dVar = null;
                                                        } else {
                                                            i0dVar2 = ntdVar.stories.get(0);
                                                            if (bArr != null || (dsbVar = i0dVar2.music) == null) {
                                                                i0dVar = null;
                                                            } else {
                                                                i0dVar = null;
                                                                bArr = e(dsbVar, null, sd4Var3.a, zArr2, rzbVarArr);
                                                            }
                                                            if (kdi.a(i0dVar2) != null) {
                                                                if (bArr == null && kdi.a(i0dVar2).photo != null) {
                                                                    bArr = i(kdi.a(i0dVar2).photo, sd4Var3.a, zArr2, rzbVarArr);
                                                                }
                                                                if (bArr == null && kdi.a(i0dVar2).video_cover != null) {
                                                                    bArr = i(kdi.a(i0dVar2).video_cover, sd4Var3.a, zArr2, rzbVarArr);
                                                                }
                                                                if (bArr == null && kdi.a(i0dVar2).document != null) {
                                                                    bArr = e(kdi.a(i0dVar2).document, kdi.a(i0dVar2).alt_documents, sd4Var3.a, zArr2, rzbVarArr);
                                                                }
                                                                z6 = true;
                                                                obj = sd4Var3.b[1];
                                                                if (obj instanceof dc4) {
                                                                    Object obj4 = ((dc4) obj).o0;
                                                                    if (obj4 instanceof i0d) {
                                                                        i0d i0dVar3 = (i0d) obj4;
                                                                        if (i0dVar2 == null) {
                                                                            q7d q7dVar = new q7d();
                                                                            sd4Var = sd4Var3;
                                                                            q7dVar.peer = getMessagesController().C1(i0dVar3.dialogId);
                                                                            l0d l0dVar = new l0d();
                                                                            q7dVar.story = l0dVar;
                                                                            l0dVar.id = i0dVar3.id;
                                                                            ArrayList arrayList13 = new ArrayList();
                                                                            arrayList13.add(q7dVar);
                                                                            getMessagesController().c4(arrayList13, null, null, false, 0);
                                                                        } else {
                                                                            sd4Var = sd4Var3;
                                                                            w8d b22 = getMessagesController().b2(Long.valueOf(i0dVar3.dialogId));
                                                                            if (b22 != null && b22.contact) {
                                                                                rd7.w1(this.currentAccount).S1().k.k(i0dVar3.dialogId, i0dVar2);
                                                                            }
                                                                        }
                                                                        if (i0dVar2 != null && bArr == null) {
                                                                            q7d q7dVar2 = new q7d();
                                                                            hashMap = hashMap2;
                                                                            q7dVar2.peer = rd7.w1(this.currentAccount).C1(i0dVar3.dialogId);
                                                                            q7dVar2.story = i0dVar2;
                                                                            ArrayList arrayList14 = new ArrayList();
                                                                            arrayList14.add(q7dVar2);
                                                                            rd7.w1(this.currentAccount).c4(arrayList14, null, null, false, 0);
                                                                            if (bArr != null) {
                                                                                v(sd4Var.b);
                                                                            } else if (t(sd4Var, bArr, rzbVarArr != null ? rzbVarArr[0] : null, z2)) {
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
                                                                sd4Var = sd4Var3;
                                                                hashMap = hashMap2;
                                                                if (bArr != null) {
                                                                }
                                                                zArr3 = zArr2;
                                                            }
                                                        }
                                                        i0dVar2 = i0dVar;
                                                        z6 = true;
                                                        obj = sd4Var3.b[1];
                                                        if (obj instanceof dc4) {
                                                        }
                                                        sd4Var = sd4Var3;
                                                        hashMap = hashMap2;
                                                        if (bArr != null) {
                                                        }
                                                        zArr3 = zArr2;
                                                    }
                                                    bArr = e;
                                                }
                                            }
                                            sd4Var = sd4Var3;
                                            hashMap = hashMap2;
                                            z6 = true;
                                            if (bArr != null) {
                                            }
                                            zArr3 = zArr2;
                                        }
                                    }
                                }
                                sd4Var = sd4Var3;
                            }
                            i2 = i11;
                            hashMap = hashMap2;
                            z6 = true;
                            if (bArr != null) {
                            }
                            zArr3 = zArr2;
                        }
                        i11 = i2 + 1;
                        bvbVar2 = bvbVar;
                        hashMap2 = hashMap;
                        arrayList = arrayList2;
                        r12 = z6;
                        size2 = i;
                        z7 = z5;
                    }
                    HashMap hashMap5 = hashMap2;
                    hashMap4.remove(str);
                    if (z3 && ((rd4) hashMap5.get(str)) == null) {
                        rd4 rd4Var2 = new rd4();
                        rd4Var2.a = tLObject;
                        rd4Var2.b = System.currentTimeMillis();
                        hashMap5.put(str, rd4Var2);
                    }
                    return z3;
                }
            }
            bvbVar2 = bvbVar;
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
        bvbVar2 = bvbVar;
        z3 = false;
        HashMap hashMap422 = this.a;
        arrayList = (ArrayList) hashMap422.get(str);
        if (arrayList == null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t(final sd4 sd4Var, byte[] bArr, rzb rzbVar, boolean z) {
        Object[] objArr;
        String str;
        o1c o1cVar;
        int indexOf;
        o1c o1cVar2;
        int indexOf2;
        int indexOf3;
        boolean z2 = i21.a;
        StringBuilder sb = new StringBuilder("fileref updated for ");
        final byte b = 0;
        sb.append(sd4Var.b[0]);
        sb.append(" ");
        s98.q(sd4Var.c, sb);
        Object[] objArr2 = sd4Var.b;
        Object obj = objArr2[0];
        final byte b2 = 1;
        if (obj instanceof k0d) {
            kdi.a((k0d) obj).document.file_reference = bArr;
            return true;
        }
        boolean z3 = obj instanceof w4c;
        final byte b3 = 3;
        HashMap hashMap = this.d;
        if (z3) {
            efe efeVar = (efe) objArr2[1];
            Object[] objArr3 = (Object[]) hashMap.get(efeVar);
            if (objArr3 != null) {
                w4c w4cVar = (w4c) sd4Var.b[0];
                c1c c1cVar = w4cVar.media;
                if (c1cVar instanceof f1c) {
                    f1c f1cVar = (f1c) c1cVar;
                    if (!z || !Arrays.equals(f1cVar.id.file_reference, bArr)) {
                        f1cVar.id.file_reference = bArr;
                        indexOf3 = efeVar.multi_media.indexOf(w4cVar);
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
                                hashMap.remove(efeVar);
                                pm.h3(new jd4(this, efeVar, objArr3, b2));
                                return true;
                            }
                        }
                    }
                    return false;
                }
                if (c1cVar instanceof o1c) {
                    o1c o1cVar3 = (o1c) c1cVar;
                    if (!z || !Arrays.equals(o1cVar3.id.file_reference, bArr)) {
                        o1cVar3.id.file_reference = bArr;
                    }
                    return false;
                }
                indexOf3 = efeVar.multi_media.indexOf(w4cVar);
                if (indexOf3 >= 0) {
                }
            }
            return true;
        }
        final byte b4 = 2;
        if (objArr2.length >= 2) {
            Object obj2 = objArr2[1];
            if (obj2 instanceof cfe) {
                cfe cfeVar = (cfe) obj2;
                if ((cfeVar.media instanceof m1c) && ((obj instanceof o1c) || (obj instanceof f1c))) {
                    Object[] objArr4 = (Object[]) hashMap.get(cfeVar);
                    if (objArr4 != null) {
                        Object obj3 = sd4Var.b[0];
                        if (obj3 instanceof f1c) {
                            f1c f1cVar2 = (f1c) obj3;
                            if (!z || !Arrays.equals(f1cVar2.id.file_reference, bArr)) {
                                f1cVar2.id.file_reference = bArr;
                                o1cVar2 = f1cVar2;
                                indexOf2 = ((m1c) cfeVar.media).extended_media.indexOf(o1cVar2);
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
                                        hashMap.remove(cfeVar);
                                        pm.h3(new md4(this, cfeVar, objArr4, b2));
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                        if (obj3 instanceof o1c) {
                            o1c o1cVar4 = (o1c) obj3;
                            if (!z || !Arrays.equals(o1cVar4.id.file_reference, bArr)) {
                                o1cVar4.id.file_reference = bArr;
                                o1cVar2 = o1cVar4;
                            }
                            return false;
                        }
                        o1cVar2 = null;
                        indexOf2 = ((m1c) cfeVar.media).extended_media.indexOf(o1cVar2);
                        if (indexOf2 >= 0) {
                        }
                    }
                    return true;
                }
            }
        }
        if (objArr2.length >= 2) {
            Object obj4 = objArr2[1];
            if (obj4 instanceof d6e) {
                d6e d6eVar = (d6e) obj4;
                if ((d6eVar.media instanceof m1c) && ((obj instanceof o1c) || (obj instanceof f1c))) {
                    Object[] objArr5 = (Object[]) hashMap.get(d6eVar);
                    if (objArr5 != null) {
                        Object obj5 = sd4Var.b[0];
                        if (obj5 instanceof f1c) {
                            f1c f1cVar3 = (f1c) obj5;
                            if (!z || !Arrays.equals(f1cVar3.id.file_reference, bArr)) {
                                f1cVar3.id.file_reference = bArr;
                                o1cVar = f1cVar3;
                                indexOf = ((m1c) d6eVar.media).extended_media.indexOf(o1cVar);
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
                                        hashMap.remove(d6eVar);
                                        pm.h3(new nd4(this, d6eVar, objArr5, b2));
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                        if (obj5 instanceof o1c) {
                            o1c o1cVar5 = (o1c) obj5;
                            if (!z || !Arrays.equals(o1cVar5.id.file_reference, bArr)) {
                                o1cVar5.id.file_reference = bArr;
                                o1cVar = o1cVar5;
                            }
                            return false;
                        }
                        o1cVar = null;
                        indexOf = ((m1c) d6eVar.media).extended_media.indexOf(o1cVar);
                        if (indexOf >= 0) {
                        }
                    }
                    return true;
                }
            }
        }
        if (obj instanceof cfe) {
            c1c c1cVar2 = ((cfe) obj).media;
            if (!(c1cVar2 instanceof f1c)) {
                if (c1cVar2 instanceof o1c) {
                    o1c o1cVar6 = (o1c) c1cVar2;
                    if (!z || !Arrays.equals(o1cVar6.id.file_reference, bArr)) {
                        o1cVar6.id.file_reference = bArr;
                    }
                }
                pm.h3(new Runnable(this) { // from class: pd4
                    public final /* synthetic */ ud4 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b;
                        sd4 sd4Var2 = sd4Var;
                        ud4 ud4Var = this.b;
                        switch (b5) {
                            case 0:
                                u6a sendMessagesHelper = ud4Var.getSendMessagesHelper();
                                Object[] objArr6 = sd4Var2.b;
                                TLMethod tLMethod = (TLMethod) objArr6[0];
                                n57 n57Var = (n57) objArr6[1];
                                String str2 = (String) objArr6[2];
                                k6a k6aVar = (k6a) objArr6[3];
                                boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                Object[] objArr7 = sd4Var2.b;
                                sendMessagesHelper.N(tLMethod, n57Var, str2, k6aVar, booleanValue, (k6a) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                break;
                            case 1:
                                u6a sendMessagesHelper2 = ud4Var.getSendMessagesHelper();
                                Object[] objArr8 = sd4Var2.b;
                                TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                n57 n57Var2 = (n57) objArr8[1];
                                String str3 = (String) objArr8[2];
                                k6a k6aVar2 = (k6a) objArr8[3];
                                boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                Object[] objArr9 = sd4Var2.b;
                                sendMessagesHelper2.N(tLMethod2, n57Var2, str3, k6aVar2, booleanValue2, (k6a) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                break;
                            case 2:
                                u6a sendMessagesHelper3 = ud4Var.getSendMessagesHelper();
                                Object[] objArr10 = sd4Var2.b;
                                TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                n57 n57Var3 = (n57) objArr10[1];
                                String str4 = (String) objArr10[2];
                                k6a k6aVar3 = (k6a) objArr10[3];
                                boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                Object[] objArr11 = sd4Var2.b;
                                sendMessagesHelper3.N(tLMethod3, n57Var3, str4, k6aVar3, booleanValue3, (k6a) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                break;
                            default:
                                u6a sendMessagesHelper4 = ud4Var.getSendMessagesHelper();
                                Object[] objArr12 = sd4Var2.b;
                                TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                n57 n57Var4 = (n57) objArr12[1];
                                String str5 = (String) objArr12[2];
                                k6a k6aVar4 = (k6a) objArr12[3];
                                boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                Object[] objArr13 = sd4Var2.b;
                                sendMessagesHelper4.N(tLMethod4, n57Var4, str5, k6aVar4, booleanValue4, (k6a) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                break;
                        }
                    }
                });
                return true;
            }
            f1c f1cVar4 = (f1c) c1cVar2;
            if (!z || !Arrays.equals(f1cVar4.id.file_reference, bArr)) {
                f1cVar4.id.file_reference = bArr;
                pm.h3(new Runnable(this) { // from class: pd4
                    public final /* synthetic */ ud4 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b;
                        sd4 sd4Var2 = sd4Var;
                        ud4 ud4Var = this.b;
                        switch (b5) {
                            case 0:
                                u6a sendMessagesHelper = ud4Var.getSendMessagesHelper();
                                Object[] objArr6 = sd4Var2.b;
                                TLMethod tLMethod = (TLMethod) objArr6[0];
                                n57 n57Var = (n57) objArr6[1];
                                String str2 = (String) objArr6[2];
                                k6a k6aVar = (k6a) objArr6[3];
                                boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                Object[] objArr7 = sd4Var2.b;
                                sendMessagesHelper.N(tLMethod, n57Var, str2, k6aVar, booleanValue, (k6a) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                break;
                            case 1:
                                u6a sendMessagesHelper2 = ud4Var.getSendMessagesHelper();
                                Object[] objArr8 = sd4Var2.b;
                                TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                n57 n57Var2 = (n57) objArr8[1];
                                String str3 = (String) objArr8[2];
                                k6a k6aVar2 = (k6a) objArr8[3];
                                boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                Object[] objArr9 = sd4Var2.b;
                                sendMessagesHelper2.N(tLMethod2, n57Var2, str3, k6aVar2, booleanValue2, (k6a) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                break;
                            case 2:
                                u6a sendMessagesHelper3 = ud4Var.getSendMessagesHelper();
                                Object[] objArr10 = sd4Var2.b;
                                TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                n57 n57Var3 = (n57) objArr10[1];
                                String str4 = (String) objArr10[2];
                                k6a k6aVar3 = (k6a) objArr10[3];
                                boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                Object[] objArr11 = sd4Var2.b;
                                sendMessagesHelper3.N(tLMethod3, n57Var3, str4, k6aVar3, booleanValue3, (k6a) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                break;
                            default:
                                u6a sendMessagesHelper4 = ud4Var.getSendMessagesHelper();
                                Object[] objArr12 = sd4Var2.b;
                                TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                n57 n57Var4 = (n57) objArr12[1];
                                String str5 = (String) objArr12[2];
                                k6a k6aVar4 = (k6a) objArr12[3];
                                boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                Object[] objArr13 = sd4Var2.b;
                                sendMessagesHelper4.N(tLMethod4, n57Var4, str5, k6aVar4, booleanValue4, (k6a) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                break;
                        }
                    }
                });
                return true;
            }
        } else if (obj instanceof d6e) {
            c1c c1cVar3 = ((d6e) obj).media;
            if (!(c1cVar3 instanceof f1c)) {
                if (c1cVar3 instanceof o1c) {
                    o1c o1cVar7 = (o1c) c1cVar3;
                    if (!z || !Arrays.equals(o1cVar7.id.file_reference, bArr)) {
                        o1cVar7.id.file_reference = bArr;
                    }
                }
                pm.h3(new Runnable(this) { // from class: pd4
                    public final /* synthetic */ ud4 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b2;
                        sd4 sd4Var2 = sd4Var;
                        ud4 ud4Var = this.b;
                        switch (b5) {
                            case 0:
                                u6a sendMessagesHelper = ud4Var.getSendMessagesHelper();
                                Object[] objArr6 = sd4Var2.b;
                                TLMethod tLMethod = (TLMethod) objArr6[0];
                                n57 n57Var = (n57) objArr6[1];
                                String str2 = (String) objArr6[2];
                                k6a k6aVar = (k6a) objArr6[3];
                                boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                Object[] objArr7 = sd4Var2.b;
                                sendMessagesHelper.N(tLMethod, n57Var, str2, k6aVar, booleanValue, (k6a) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                break;
                            case 1:
                                u6a sendMessagesHelper2 = ud4Var.getSendMessagesHelper();
                                Object[] objArr8 = sd4Var2.b;
                                TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                n57 n57Var2 = (n57) objArr8[1];
                                String str3 = (String) objArr8[2];
                                k6a k6aVar2 = (k6a) objArr8[3];
                                boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                Object[] objArr9 = sd4Var2.b;
                                sendMessagesHelper2.N(tLMethod2, n57Var2, str3, k6aVar2, booleanValue2, (k6a) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                break;
                            case 2:
                                u6a sendMessagesHelper3 = ud4Var.getSendMessagesHelper();
                                Object[] objArr10 = sd4Var2.b;
                                TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                n57 n57Var3 = (n57) objArr10[1];
                                String str4 = (String) objArr10[2];
                                k6a k6aVar3 = (k6a) objArr10[3];
                                boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                Object[] objArr11 = sd4Var2.b;
                                sendMessagesHelper3.N(tLMethod3, n57Var3, str4, k6aVar3, booleanValue3, (k6a) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                break;
                            default:
                                u6a sendMessagesHelper4 = ud4Var.getSendMessagesHelper();
                                Object[] objArr12 = sd4Var2.b;
                                TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                n57 n57Var4 = (n57) objArr12[1];
                                String str5 = (String) objArr12[2];
                                k6a k6aVar4 = (k6a) objArr12[3];
                                boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                Object[] objArr13 = sd4Var2.b;
                                sendMessagesHelper4.N(tLMethod4, n57Var4, str5, k6aVar4, booleanValue4, (k6a) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                break;
                        }
                    }
                });
                return true;
            }
            f1c f1cVar5 = (f1c) c1cVar3;
            if (!z || !Arrays.equals(f1cVar5.id.file_reference, bArr)) {
                f1cVar5.id.file_reference = bArr;
                pm.h3(new Runnable(this) { // from class: pd4
                    public final /* synthetic */ ud4 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b2;
                        sd4 sd4Var2 = sd4Var;
                        ud4 ud4Var = this.b;
                        switch (b5) {
                            case 0:
                                u6a sendMessagesHelper = ud4Var.getSendMessagesHelper();
                                Object[] objArr6 = sd4Var2.b;
                                TLMethod tLMethod = (TLMethod) objArr6[0];
                                n57 n57Var = (n57) objArr6[1];
                                String str2 = (String) objArr6[2];
                                k6a k6aVar = (k6a) objArr6[3];
                                boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                Object[] objArr7 = sd4Var2.b;
                                sendMessagesHelper.N(tLMethod, n57Var, str2, k6aVar, booleanValue, (k6a) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                break;
                            case 1:
                                u6a sendMessagesHelper2 = ud4Var.getSendMessagesHelper();
                                Object[] objArr8 = sd4Var2.b;
                                TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                n57 n57Var2 = (n57) objArr8[1];
                                String str3 = (String) objArr8[2];
                                k6a k6aVar2 = (k6a) objArr8[3];
                                boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                Object[] objArr9 = sd4Var2.b;
                                sendMessagesHelper2.N(tLMethod2, n57Var2, str3, k6aVar2, booleanValue2, (k6a) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                break;
                            case 2:
                                u6a sendMessagesHelper3 = ud4Var.getSendMessagesHelper();
                                Object[] objArr10 = sd4Var2.b;
                                TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                n57 n57Var3 = (n57) objArr10[1];
                                String str4 = (String) objArr10[2];
                                k6a k6aVar3 = (k6a) objArr10[3];
                                boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                Object[] objArr11 = sd4Var2.b;
                                sendMessagesHelper3.N(tLMethod3, n57Var3, str4, k6aVar3, booleanValue3, (k6a) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                break;
                            default:
                                u6a sendMessagesHelper4 = ud4Var.getSendMessagesHelper();
                                Object[] objArr12 = sd4Var2.b;
                                TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                n57 n57Var4 = (n57) objArr12[1];
                                String str5 = (String) objArr12[2];
                                k6a k6aVar4 = (k6a) objArr12[3];
                                boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                Object[] objArr13 = sd4Var2.b;
                                sendMessagesHelper4.N(tLMethod4, n57Var4, str5, k6aVar4, booleanValue4, (k6a) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                break;
                        }
                    }
                });
                return true;
            }
        } else {
            if (!(obj instanceof d9e)) {
                if (obj instanceof g3c) {
                    g3c g3cVar = (g3c) obj;
                    if (!z || !Arrays.equals(g3cVar.file_reference, bArr)) {
                        g3cVar.file_reference = bArr;
                        objArr = sd4Var.b;
                        if (objArr.length > 1) {
                        }
                    }
                } else if (obj instanceof hzb) {
                    hzb hzbVar = (hzb) obj;
                    if (!z || !Arrays.equals(hzbVar.file_reference, bArr)) {
                        hzbVar.file_reference = bArr;
                        objArr = sd4Var.b;
                        if (objArr.length > 1) {
                            Object obj6 = objArr[1];
                            if (obj6 instanceof Runnable) {
                                pm.h3((Runnable) obj6);
                            }
                        }
                    }
                } else if (obj instanceof p7e) {
                    c1c c1cVar4 = ((p7e) obj).answer.input_media;
                    if (!(c1cVar4 instanceof f1c)) {
                        if (c1cVar4 instanceof o1c) {
                            o1c o1cVar8 = (o1c) c1cVar4;
                            if (!z || !Arrays.equals(o1cVar8.id.file_reference, bArr)) {
                                o1cVar8.id.file_reference = bArr;
                            }
                        }
                        pm.h3(new Runnable(this) { // from class: pd4
                            public final /* synthetic */ ud4 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b3;
                                sd4 sd4Var2 = sd4Var;
                                ud4 ud4Var = this.b;
                                switch (b5) {
                                    case 0:
                                        u6a sendMessagesHelper = ud4Var.getSendMessagesHelper();
                                        Object[] objArr6 = sd4Var2.b;
                                        TLMethod tLMethod = (TLMethod) objArr6[0];
                                        n57 n57Var = (n57) objArr6[1];
                                        String str2 = (String) objArr6[2];
                                        k6a k6aVar = (k6a) objArr6[3];
                                        boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                        Object[] objArr7 = sd4Var2.b;
                                        sendMessagesHelper.N(tLMethod, n57Var, str2, k6aVar, booleanValue, (k6a) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                        break;
                                    case 1:
                                        u6a sendMessagesHelper2 = ud4Var.getSendMessagesHelper();
                                        Object[] objArr8 = sd4Var2.b;
                                        TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                        n57 n57Var2 = (n57) objArr8[1];
                                        String str3 = (String) objArr8[2];
                                        k6a k6aVar2 = (k6a) objArr8[3];
                                        boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                        Object[] objArr9 = sd4Var2.b;
                                        sendMessagesHelper2.N(tLMethod2, n57Var2, str3, k6aVar2, booleanValue2, (k6a) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                        break;
                                    case 2:
                                        u6a sendMessagesHelper3 = ud4Var.getSendMessagesHelper();
                                        Object[] objArr10 = sd4Var2.b;
                                        TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                        n57 n57Var3 = (n57) objArr10[1];
                                        String str4 = (String) objArr10[2];
                                        k6a k6aVar3 = (k6a) objArr10[3];
                                        boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                        Object[] objArr11 = sd4Var2.b;
                                        sendMessagesHelper3.N(tLMethod3, n57Var3, str4, k6aVar3, booleanValue3, (k6a) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                        break;
                                    default:
                                        u6a sendMessagesHelper4 = ud4Var.getSendMessagesHelper();
                                        Object[] objArr12 = sd4Var2.b;
                                        TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                        n57 n57Var4 = (n57) objArr12[1];
                                        String str5 = (String) objArr12[2];
                                        k6a k6aVar4 = (k6a) objArr12[3];
                                        boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                        Object[] objArr13 = sd4Var2.b;
                                        sendMessagesHelper4.N(tLMethod4, n57Var4, str5, k6aVar4, booleanValue4, (k6a) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                        break;
                                }
                            }
                        });
                        return true;
                    }
                    f1c f1cVar6 = (f1c) c1cVar4;
                    if (!z || !Arrays.equals(f1cVar6.id.file_reference, bArr)) {
                        f1cVar6.id.file_reference = bArr;
                        pm.h3(new Runnable(this) { // from class: pd4
                            public final /* synthetic */ ud4 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b3;
                                sd4 sd4Var2 = sd4Var;
                                ud4 ud4Var = this.b;
                                switch (b5) {
                                    case 0:
                                        u6a sendMessagesHelper = ud4Var.getSendMessagesHelper();
                                        Object[] objArr6 = sd4Var2.b;
                                        TLMethod tLMethod = (TLMethod) objArr6[0];
                                        n57 n57Var = (n57) objArr6[1];
                                        String str2 = (String) objArr6[2];
                                        k6a k6aVar = (k6a) objArr6[3];
                                        boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                        Object[] objArr7 = sd4Var2.b;
                                        sendMessagesHelper.N(tLMethod, n57Var, str2, k6aVar, booleanValue, (k6a) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                        break;
                                    case 1:
                                        u6a sendMessagesHelper2 = ud4Var.getSendMessagesHelper();
                                        Object[] objArr8 = sd4Var2.b;
                                        TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                        n57 n57Var2 = (n57) objArr8[1];
                                        String str3 = (String) objArr8[2];
                                        k6a k6aVar2 = (k6a) objArr8[3];
                                        boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                        Object[] objArr9 = sd4Var2.b;
                                        sendMessagesHelper2.N(tLMethod2, n57Var2, str3, k6aVar2, booleanValue2, (k6a) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                        break;
                                    case 2:
                                        u6a sendMessagesHelper3 = ud4Var.getSendMessagesHelper();
                                        Object[] objArr10 = sd4Var2.b;
                                        TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                        n57 n57Var3 = (n57) objArr10[1];
                                        String str4 = (String) objArr10[2];
                                        k6a k6aVar3 = (k6a) objArr10[3];
                                        boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                        Object[] objArr11 = sd4Var2.b;
                                        sendMessagesHelper3.N(tLMethod3, n57Var3, str4, k6aVar3, booleanValue3, (k6a) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                        break;
                                    default:
                                        u6a sendMessagesHelper4 = ud4Var.getSendMessagesHelper();
                                        Object[] objArr12 = sd4Var2.b;
                                        TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                        n57 n57Var4 = (n57) objArr12[1];
                                        String str5 = (String) objArr12[2];
                                        k6a k6aVar4 = (k6a) objArr12[3];
                                        boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                        Object[] objArr13 = sd4Var2.b;
                                        sendMessagesHelper4.N(tLMethod4, n57Var4, str5, k6aVar4, booleanValue4, (k6a) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                        break;
                                }
                            }
                        });
                        return true;
                    }
                } else if (obj instanceof pee) {
                    pee peeVar = (pee) obj;
                    if (!z || !Arrays.equals(peeVar.id.file_reference, bArr)) {
                        peeVar.id.file_reference = bArr;
                        getConnectionsManager().sendRequest(peeVar, new gf1(b4));
                        return true;
                    }
                } else if (obj instanceof qee) {
                    qee qeeVar = (qee) obj;
                    if (!z || !Arrays.equals(qeeVar.id.file_reference, bArr)) {
                        qeeVar.id.file_reference = bArr;
                        getConnectionsManager().sendRequest(qeeVar, new gf1(b4));
                        return true;
                    }
                } else if (obj instanceof wle) {
                    wle wleVar = (wle) obj;
                    if (!z || !Arrays.equals(wleVar.sticker.document.file_reference, bArr)) {
                        wleVar.sticker.document.file_reference = bArr;
                        getConnectionsManager().sendRequest(wleVar, new gf1(b4));
                        return true;
                    }
                } else if (obj instanceof g9e) {
                    g9e g9eVar = (g9e) obj;
                    if (!z || !Arrays.equals(g9eVar.id.file_reference, bArr)) {
                        g9eVar.id.file_reference = bArr;
                        getConnectionsManager().sendRequest(g9eVar, new gf1(b4));
                        return true;
                    }
                } else if (obj instanceof o9e) {
                    o9e o9eVar = (o9e) obj;
                    o5c o5cVar = o9eVar.media;
                    if (!(o5cVar instanceof p5c)) {
                        if (o5cVar instanceof q5c) {
                            q5c q5cVar = (q5c) o5cVar;
                            if (!z || !Arrays.equals(q5cVar.id.file_reference, bArr)) {
                                q5cVar.id.file_reference = bArr;
                            }
                        }
                        getConnectionsManager().sendRequest(o9eVar, (RequestDelegate) sd4Var.b[1]);
                        return true;
                    }
                    p5c p5cVar = (p5c) o5cVar;
                    if (!z || !Arrays.equals(p5cVar.id.file_reference, bArr)) {
                        p5cVar.id.file_reference = bArr;
                        getConnectionsManager().sendRequest(o9eVar, (RequestDelegate) sd4Var.b[1]);
                        return true;
                    }
                } else {
                    Object obj7 = objArr2[1];
                    if (obj7 instanceof dc4) {
                        dc4 dc4Var = (dc4) obj7;
                        if (rzbVar != null) {
                            if (!z || !Arrays.equals(dc4Var.U.file_reference, rzbVar.file_reference)) {
                                str = i21.a ? Utilities.f(dc4Var.U.file_reference) : null;
                                dc4Var.U = rzbVar;
                                if (i21.a) {
                                    r8 = Utilities.f(rzbVar.file_reference);
                                }
                                dc4Var.z0 = false;
                                if (i21.a) {
                                    xc4.b("debug_loading: " + dc4Var.I0.getName() + " " + str + " " + r8 + " reference updated resume download");
                                }
                                dc4Var.s(-1);
                                return true;
                            }
                        } else if (!z || !Arrays.equals(sd4Var.a.file_reference, bArr)) {
                            String f = i21.a ? Utilities.f(dc4Var.U.file_reference) : null;
                            rzb rzbVar2 = dc4Var.U;
                            sd4Var.a.file_reference = bArr;
                            rzbVar2.file_reference = bArr;
                            r8 = i21.a ? Utilities.f(bArr) : null;
                            str = f;
                            dc4Var.z0 = false;
                            if (i21.a) {
                            }
                            dc4Var.s(-1);
                            return true;
                        }
                    }
                }
                return true;
            }
            c1c c1cVar5 = ((d9e) obj).media;
            if (!(c1cVar5 instanceof f1c)) {
                if (c1cVar5 instanceof o1c) {
                    o1c o1cVar9 = (o1c) c1cVar5;
                    if (!z || !Arrays.equals(o1cVar9.id.file_reference, bArr)) {
                        o1cVar9.id.file_reference = bArr;
                    }
                }
                pm.h3(new Runnable(this) { // from class: pd4
                    public final /* synthetic */ ud4 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        sd4 sd4Var2 = sd4Var;
                        ud4 ud4Var = this.b;
                        switch (b5) {
                            case 0:
                                u6a sendMessagesHelper = ud4Var.getSendMessagesHelper();
                                Object[] objArr6 = sd4Var2.b;
                                TLMethod tLMethod = (TLMethod) objArr6[0];
                                n57 n57Var = (n57) objArr6[1];
                                String str2 = (String) objArr6[2];
                                k6a k6aVar = (k6a) objArr6[3];
                                boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                Object[] objArr7 = sd4Var2.b;
                                sendMessagesHelper.N(tLMethod, n57Var, str2, k6aVar, booleanValue, (k6a) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                break;
                            case 1:
                                u6a sendMessagesHelper2 = ud4Var.getSendMessagesHelper();
                                Object[] objArr8 = sd4Var2.b;
                                TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                n57 n57Var2 = (n57) objArr8[1];
                                String str3 = (String) objArr8[2];
                                k6a k6aVar2 = (k6a) objArr8[3];
                                boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                Object[] objArr9 = sd4Var2.b;
                                sendMessagesHelper2.N(tLMethod2, n57Var2, str3, k6aVar2, booleanValue2, (k6a) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                break;
                            case 2:
                                u6a sendMessagesHelper3 = ud4Var.getSendMessagesHelper();
                                Object[] objArr10 = sd4Var2.b;
                                TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                n57 n57Var3 = (n57) objArr10[1];
                                String str4 = (String) objArr10[2];
                                k6a k6aVar3 = (k6a) objArr10[3];
                                boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                Object[] objArr11 = sd4Var2.b;
                                sendMessagesHelper3.N(tLMethod3, n57Var3, str4, k6aVar3, booleanValue3, (k6a) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                break;
                            default:
                                u6a sendMessagesHelper4 = ud4Var.getSendMessagesHelper();
                                Object[] objArr12 = sd4Var2.b;
                                TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                n57 n57Var4 = (n57) objArr12[1];
                                String str5 = (String) objArr12[2];
                                k6a k6aVar4 = (k6a) objArr12[3];
                                boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                Object[] objArr13 = sd4Var2.b;
                                sendMessagesHelper4.N(tLMethod4, n57Var4, str5, k6aVar4, booleanValue4, (k6a) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                break;
                        }
                    }
                });
                return true;
            }
            f1c f1cVar7 = (f1c) c1cVar5;
            if (!z || !Arrays.equals(f1cVar7.id.file_reference, bArr)) {
                f1cVar7.id.file_reference = bArr;
                pm.h3(new Runnable(this) { // from class: pd4
                    public final /* synthetic */ ud4 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        sd4 sd4Var2 = sd4Var;
                        ud4 ud4Var = this.b;
                        switch (b5) {
                            case 0:
                                u6a sendMessagesHelper = ud4Var.getSendMessagesHelper();
                                Object[] objArr6 = sd4Var2.b;
                                TLMethod tLMethod = (TLMethod) objArr6[0];
                                n57 n57Var = (n57) objArr6[1];
                                String str2 = (String) objArr6[2];
                                k6a k6aVar = (k6a) objArr6[3];
                                boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                Object[] objArr7 = sd4Var2.b;
                                sendMessagesHelper.N(tLMethod, n57Var, str2, k6aVar, booleanValue, (k6a) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                break;
                            case 1:
                                u6a sendMessagesHelper2 = ud4Var.getSendMessagesHelper();
                                Object[] objArr8 = sd4Var2.b;
                                TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                n57 n57Var2 = (n57) objArr8[1];
                                String str3 = (String) objArr8[2];
                                k6a k6aVar2 = (k6a) objArr8[3];
                                boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                Object[] objArr9 = sd4Var2.b;
                                sendMessagesHelper2.N(tLMethod2, n57Var2, str3, k6aVar2, booleanValue2, (k6a) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                break;
                            case 2:
                                u6a sendMessagesHelper3 = ud4Var.getSendMessagesHelper();
                                Object[] objArr10 = sd4Var2.b;
                                TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                n57 n57Var3 = (n57) objArr10[1];
                                String str4 = (String) objArr10[2];
                                k6a k6aVar3 = (k6a) objArr10[3];
                                boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                Object[] objArr11 = sd4Var2.b;
                                sendMessagesHelper3.N(tLMethod3, n57Var3, str4, k6aVar3, booleanValue3, (k6a) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                break;
                            default:
                                u6a sendMessagesHelper4 = ud4Var.getSendMessagesHelper();
                                Object[] objArr12 = sd4Var2.b;
                                TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                n57 n57Var4 = (n57) objArr12[1];
                                String str5 = (String) objArr12[2];
                                k6a k6aVar4 = (k6a) objArr12[3];
                                boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                Object[] objArr13 = sd4Var2.b;
                                sendMessagesHelper4.N(tLMethod4, n57Var4, str5, k6aVar4, booleanValue4, (k6a) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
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
        rd4 b;
        final String str4;
        String str5;
        String str6;
        String str7;
        final String str8;
        boolean z;
        a9c a9cVar;
        fec fecVar;
        xcd xcdVar;
        String simpleName;
        if (i21.a) {
            StringBuilder sb = new StringBuilder("start loading request reference parent ");
            if (obj instanceof String) {
                simpleName = (String) obj;
            } else if (obj instanceof i0d) {
                i0d i0dVar = (i0d) obj;
                StringBuilder sb2 = new StringBuilder("story(dialogId=");
                sb2.append(i0dVar.dialogId);
                sb2.append(" id=");
                simpleName = dja.k(sb2, i0dVar.id, ")");
            } else if (obj instanceof n57) {
                n57 n57Var = (n57) obj;
                simpleName = "message(dialogId=" + n57.E0(n57Var.k) + "messageId" + n57Var.j1() + ")";
            } else {
                simpleName = obj == null ? null : obj.getClass().getSimpleName();
            }
            sb.append(simpleName);
            sb.append(" args = ");
            sb.append(objArr[0]);
            xc4.b(sb.toString());
        }
        Object obj3 = objArr[0];
        if (obj3 instanceof efe) {
            efe efeVar = (efe) obj3;
            ArrayList arrayList = (ArrayList) obj;
            this.d.put(efeVar, objArr);
            int size = efeVar.multi_media.size();
            for (int i2 = 0; i2 < size; i2++) {
                Object obj4 = (w4c) efeVar.multi_media.get(i2);
                Object obj5 = arrayList.get(i2);
                if (obj5 != null) {
                    u(new Object[]{obj4, efeVar}, obj5);
                }
            }
            return;
        }
        if (obj3 instanceof cfe) {
            cfe cfeVar = (cfe) obj3;
            c1c c1cVar = cfeVar.media;
            if ((c1cVar instanceof m1c) && (obj instanceof ArrayList)) {
                m1c m1cVar = (m1c) c1cVar;
                ArrayList arrayList2 = (ArrayList) obj;
                this.d.put(cfeVar, objArr);
                int size2 = m1cVar.extended_media.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    Object obj6 = (c1c) m1cVar.extended_media.get(i3);
                    Object obj7 = arrayList2.get(i3);
                    if (obj7 != null) {
                        u(new Object[]{obj6, cfeVar}, obj7);
                    }
                }
                return;
            }
        }
        if (obj3 instanceof d6e) {
            d6e d6eVar = (d6e) obj3;
            c1c c1cVar2 = d6eVar.media;
            if ((c1cVar2 instanceof m1c) && (obj instanceof ArrayList)) {
                m1c m1cVar2 = (m1c) c1cVar2;
                ArrayList arrayList3 = (ArrayList) obj;
                this.d.put(d6eVar, objArr);
                int size3 = m1cVar2.extended_media.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    Object obj8 = (c1c) m1cVar2.extended_media.get(i4);
                    Object obj9 = arrayList3.get(i4);
                    if (obj9 != null) {
                        u(new Object[]{obj8, d6eVar}, obj9);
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
        rzb rzbVar = (rzb) p.first;
        String str9 = (String) p.second;
        if (obj instanceof n57) {
            n57 n57Var2 = (n57) obj;
            if (n57Var2.Q1() < 0 && (a9cVar = n57Var2.k) != null && (fecVar = a9cVar.media) != null && (xcdVar = fecVar.webpage) != null) {
                obj2 = xcdVar;
                o = o(obj2);
                if (o != null) {
                    v(objArr);
                    return;
                }
                sd4 sd4Var = new sd4();
                sd4Var.b = objArr;
                sd4Var.a = rzbVar;
                sd4Var.c = str9;
                ArrayList arrayList4 = (ArrayList) this.a.get(str9);
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                    this.a.put(str9, arrayList4);
                    i = 1;
                } else {
                    i = 0;
                }
                arrayList4.add(sd4Var);
                ArrayList arrayList5 = (ArrayList) this.b.get(o);
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                    this.b.put(o, arrayList5);
                    i++;
                }
                arrayList5.add(sd4Var);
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
                            if (Math.abs(System.currentTimeMillis() - ((rd4) entry.getValue()).b) >= 60000) {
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
                        rd4 b2 = b(str4);
                        if (b2 != null) {
                            if (s(str8, str4, b2.a, null, false, true)) {
                                return;
                            } else {
                                this.c.remove(str4);
                            }
                        }
                    }
                    final byte b3 = 20;
                    if (!(obj2 instanceof z2b)) {
                        z2b z2bVar = (z2b) obj2;
                        a3b a3bVar = z2bVar.a;
                        if (a3bVar == null) {
                            v(objArr);
                            return;
                        }
                        r2b r2bVar = new r2b((Object) a3bVar, (Object) z2bVar, (Object) new ec7(this, str8, str4, b3), (byte) 2);
                        if (a3bVar.F != 0) {
                            ConnectionsManager.getInstance(a3bVar.c).cancelRequest(a3bVar.F, true);
                            z = false;
                            a3bVar.F = 0;
                        } else {
                            z = false;
                        }
                        a3bVar.C = z;
                        a3bVar.D = z;
                        a3bVar.H(r2bVar);
                        return;
                    }
                    if (obj2 instanceof i0d) {
                        i0d i0dVar2 = (i0d) obj2;
                        tme tmeVar = new tme();
                        tmeVar.peer = getMessagesController().n1(i0dVar2.dialogId);
                        tmeVar.id.add(Integer.valueOf(i0dVar2.id));
                        final byte b4 = 7;
                        getConnectionsManager().sendRequest(tmeVar, new RequestDelegate(this) { // from class: kd4
                            public final /* synthetic */ ud4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, bvb bvbVar) {
                                switch (b4) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof kkd;
                                        ud4 ud4Var = this.b;
                                        if (z3) {
                                            ud4Var.getMediaDataController().z1((kkd) tLObject2, currentTimeMillis, false);
                                        }
                                        ud4Var.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj2 instanceof kkd) {
                        final byte b5 = 17;
                        getConnectionsManager().sendRequest(new jwd((byte) 26), new RequestDelegate(this) { // from class: kd4
                            public final /* synthetic */ ud4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, bvb bvbVar) {
                                switch (b5) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof kkd;
                                        ud4 ud4Var = this.b;
                                        if (z3) {
                                            ud4Var.getMediaDataController().z1((kkd) tLObject2, currentTimeMillis, false);
                                        }
                                        ud4Var.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj2 instanceof tfb) {
                        q9e q9eVar = new q9e();
                        q9eVar.hash = 0;
                        final byte b6 = 18;
                        getConnectionsManager().sendRequest(q9eVar, new RequestDelegate(this) { // from class: kd4
                            public final /* synthetic */ ud4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, bvb bvbVar) {
                                switch (b6) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof kkd;
                                        ud4 ud4Var = this.b;
                                        if (z3) {
                                            ud4Var.getMediaDataController().z1((kkd) tLObject2, currentTimeMillis, false);
                                        }
                                        ud4Var.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj2 instanceof igb) {
                        tne tneVar = new tne();
                        tneVar.id = getMessagesController().s1(((igb) obj2).user_id);
                        final byte b7 = 19;
                        getConnectionsManager().sendRequest(tneVar, new RequestDelegate(this) { // from class: kd4
                            public final /* synthetic */ ud4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, bvb bvbVar) {
                                switch (b7) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof kkd;
                                        ud4 ud4Var = this.b;
                                        if (z3) {
                                            ud4Var.getMediaDataController().z1((kkd) tLObject2, currentTimeMillis, false);
                                        }
                                        ud4Var.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj2 instanceof ifb) {
                        m9e m9eVar = new m9e();
                        m9eVar.bot = getMessagesController().s1(((efb) obj2).bot_id);
                        getConnectionsManager().sendRequest(m9eVar, new RequestDelegate(this) { // from class: kd4
                            public final /* synthetic */ ud4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, bvb bvbVar) {
                                switch (b3) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof kkd;
                                        ud4 ud4Var = this.b;
                                        if (z3) {
                                            ud4Var.getMediaDataController().z1((kkd) tLObject2, currentTimeMillis, false);
                                        }
                                        ud4Var.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj2 instanceof n57) {
                        n57 n57Var3 = (n57) obj2;
                        long w0 = n57.w0(n57Var3.k);
                        r2c n1 = getMessagesController().n1(n57.E0(n57Var3.k));
                        if (n57Var3.r1) {
                            ece eceVar = new ece();
                            eceVar.peer = getMessagesController().n1(n57.E0(n57Var3.k));
                            eceVar.id.add(Integer.valueOf(n57Var3.Q1()));
                            final byte b8 = 21;
                            getConnectionsManager().sendRequest(eceVar, new RequestDelegate(this) { // from class: kd4
                                public final /* synthetic */ ud4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, bvb bvbVar) {
                                    switch (b8) {
                                        case 0:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z3 = tLObject2 instanceof kkd;
                                            ud4 ud4Var = this.b;
                                            if (z3) {
                                                ud4Var.getMediaDataController().z1((kkd) tLObject2, currentTimeMillis, false);
                                            }
                                            ud4Var.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        default:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        if (n57.o4(n57Var3.k)) {
                            sbe sbeVar = new sbe();
                            sbeVar.shortcut_id = n57.N1(n57Var3.k);
                            sbeVar.flags |= 1;
                            sbeVar.id.add(Integer.valueOf(n57Var3.Q1()));
                            final byte b9 = 22;
                            getConnectionsManager().sendRequest(sbeVar, new RequestDelegate(this) { // from class: kd4
                                public final /* synthetic */ ud4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, bvb bvbVar) {
                                    switch (b9) {
                                        case 0:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z3 = tLObject2 instanceof kkd;
                                            ud4 ud4Var = this.b;
                                            if (z3) {
                                                ud4Var.getMediaDataController().z1((kkd) tLObject2, currentTimeMillis, false);
                                            }
                                            ud4Var.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        default:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        a9c a9cVar2 = n57Var3.k;
                        if (a9cVar2 != null && a9cVar2.rich_message != null) {
                            xbe xbeVar = new xbe();
                            xbeVar.peer = n1;
                            xbeVar.id = n57Var3.Q1();
                            final byte b10 = 23;
                            getConnectionsManager().sendRequest(xbeVar, new RequestDelegate(this) { // from class: kd4
                                public final /* synthetic */ ud4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, bvb bvbVar) {
                                    switch (b10) {
                                        case 0:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z3 = tLObject2 instanceof kkd;
                                            ud4 ud4Var = this.b;
                                            if (z3) {
                                                ud4Var.getMediaDataController().z1((kkd) tLObject2, currentTimeMillis, false);
                                            }
                                            ud4Var.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        default:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        if (w0 == 0) {
                            ebe ebeVar = new ebe();
                            ebeVar.id.add(rd7.l1(n57Var3.Q1()));
                            final byte b11 = 0;
                            getConnectionsManager().sendRequest(ebeVar, new RequestDelegate(this) { // from class: kd4
                                public final /* synthetic */ ud4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, bvb bvbVar) {
                                    switch (b11) {
                                        case 0:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z3 = tLObject2 instanceof kkd;
                                            ud4 ud4Var = this.b;
                                            if (z3) {
                                                ud4Var.getMediaDataController().z1((kkd) tLObject2, currentTimeMillis, false);
                                            }
                                            ud4Var.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        default:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        z2e z2eVar = new z2e();
                        z2eVar.channel = getMessagesController().j1(w0);
                        z2eVar.id.add(rd7.l1(n57Var3.Q1()));
                        final byte b12 = 24;
                        getConnectionsManager().sendRequest(z2eVar, new RequestDelegate(this) { // from class: kd4
                            public final /* synthetic */ ud4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, bvb bvbVar) {
                                switch (b12) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof kkd;
                                        ud4 ud4Var = this.b;
                                        if (z3) {
                                            ud4Var.getMediaDataController().z1((kkd) tLObject2, currentTimeMillis, false);
                                        }
                                        ud4Var.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj2 instanceof qbd) {
                        qbd qbdVar = (qbd) obj2;
                        ixd ixdVar = new ixd();
                        o6c o6cVar = new o6c();
                        o6cVar.id = qbdVar.id;
                        o6cVar.access_hash = qbdVar.access_hash;
                        ixdVar.wallpaper = o6cVar;
                        final byte b13 = 1;
                        getConnectionsManager().sendRequest(ixdVar, new RequestDelegate(this) { // from class: kd4
                            public final /* synthetic */ ud4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, bvb bvbVar) {
                                switch (b13) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof kkd;
                                        ud4 ud4Var = this.b;
                                        if (z3) {
                                            ud4Var.getMediaDataController().z1((kkd) tLObject2, currentTimeMillis, false);
                                        }
                                        ud4Var.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj2 instanceof i1d) {
                        i1d i1dVar = (i1d) obj2;
                        exd exdVar = new exd();
                        d6c d6cVar = new d6c();
                        d6cVar.id = i1dVar.id;
                        d6cVar.access_hash = i1dVar.access_hash;
                        exdVar.theme = d6cVar;
                        exdVar.format = "android";
                        final byte b14 = 2;
                        getConnectionsManager().sendRequest(exdVar, new RequestDelegate(this) { // from class: kd4
                            public final /* synthetic */ ud4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, bvb bvbVar) {
                                switch (b14) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof kkd;
                                        ud4 ud4Var = this.b;
                                        if (z3) {
                                            ud4Var.getMediaDataController().z1((kkd) tLObject2, currentTimeMillis, false);
                                        }
                                        ud4Var.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    final byte b15 = 3;
                    if (obj2 instanceof xcd) {
                        uce uceVar = new uce();
                        uceVar.url = ((xcd) obj2).url;
                        uceVar.hash = 0;
                        getConnectionsManager().sendRequest(uceVar, new RequestDelegate(this) { // from class: kd4
                            public final /* synthetic */ ud4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, bvb bvbVar) {
                                switch (b15) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof kkd;
                                        ud4 ud4Var = this.b;
                                        if (z3) {
                                            ud4Var.getMediaDataController().z1((kkd) tLObject2, currentTimeMillis, false);
                                        }
                                        ud4Var.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj2 instanceof w8d) {
                        wne wneVar = new wne();
                        wneVar.id.add(getMessagesController().u1((w8d) obj2));
                        final byte b16 = 4;
                        getConnectionsManager().sendRequest(wneVar, new RequestDelegate(this) { // from class: kd4
                            public final /* synthetic */ ud4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, bvb bvbVar) {
                                switch (b16) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof kkd;
                                        ud4 ud4Var = this.b;
                                        if (z3) {
                                            ud4Var.getMediaDataController().z1((kkd) tLObject2, currentTimeMillis, false);
                                        }
                                        ud4Var.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj2 instanceof jlb) {
                        jlb jlbVar = (jlb) obj2;
                        if (jlbVar instanceof cpb) {
                            v9e v9eVar = new v9e();
                            v9eVar.id.add(Long.valueOf(jlbVar.id));
                            final byte b17 = 5;
                            getConnectionsManager().sendRequest(v9eVar, new RequestDelegate(this) { // from class: kd4
                                public final /* synthetic */ ud4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, bvb bvbVar) {
                                    switch (b17) {
                                        case 0:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z3 = tLObject2 instanceof kkd;
                                            ud4 ud4Var = this.b;
                                            if (z3) {
                                                ud4Var.getMediaDataController().z1((kkd) tLObject2, currentTimeMillis, false);
                                            }
                                            ud4Var.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        default:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        if ((jlbVar instanceof mob) || (jlbVar instanceof hpb)) {
                            w2e w2eVar = new w2e();
                            w2eVar.id.add(rd7.k1(jlbVar));
                            final byte b18 = 6;
                            getConnectionsManager().sendRequest(w2eVar, new RequestDelegate(this) { // from class: kd4
                                public final /* synthetic */ ud4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, bvb bvbVar) {
                                    switch (b18) {
                                        case 0:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z3 = tLObject2 instanceof kkd;
                                            ud4 ud4Var = this.b;
                                            if (z3) {
                                                ud4Var.getMediaDataController().z1((kkd) tLObject2, currentTimeMillis, false);
                                            }
                                            ud4Var.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        default:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    }
                    if (!z2) {
                        if (obj2 instanceof jpd) {
                            lce lceVar = new lce();
                            k5c k5cVar = new k5c();
                            lceVar.stickerset = k5cVar;
                            uzc uzcVar = ((jpd) obj2).set;
                            k5cVar.id = uzcVar.id;
                            k5cVar.access_hash = uzcVar.access_hash;
                            final byte b19 = 14;
                            getConnectionsManager().sendRequest(lceVar, new RequestDelegate(this) { // from class: kd4
                                public final /* synthetic */ ud4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, bvb bvbVar) {
                                    switch (b19) {
                                        case 0:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z3 = tLObject2 instanceof kkd;
                                            ud4 ud4Var = this.b;
                                            if (z3) {
                                                ud4Var.getMediaDataController().z1((kkd) tLObject2, currentTimeMillis, false);
                                            }
                                            ud4Var.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        default:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        if (!(obj2 instanceof vzc)) {
                            if (!(obj2 instanceof a5c)) {
                                v(objArr);
                                return;
                            }
                            lce lceVar2 = new lce();
                            lceVar2.stickerset = (a5c) obj2;
                            final byte b20 = 16;
                            getConnectionsManager().sendRequest(lceVar2, new RequestDelegate(this) { // from class: kd4
                                public final /* synthetic */ ud4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, bvb bvbVar) {
                                    switch (b20) {
                                        case 0:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z3 = tLObject2 instanceof kkd;
                                            ud4 ud4Var = this.b;
                                            if (z3) {
                                                ud4Var.getMediaDataController().z1((kkd) tLObject2, currentTimeMillis, false);
                                            }
                                            ud4Var.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        default:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        lce lceVar3 = new lce();
                        k5c k5cVar2 = new k5c();
                        lceVar3.stickerset = k5cVar2;
                        uzc uzcVar2 = ((vzc) obj2).set;
                        k5cVar2.id = uzcVar2.id;
                        k5cVar2.access_hash = uzcVar2.access_hash;
                        final byte b21 = 15;
                        getConnectionsManager().sendRequest(lceVar3, new RequestDelegate(this) { // from class: kd4
                            public final /* synthetic */ ud4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, bvb bvbVar) {
                                switch (b21) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof kkd;
                                        ud4 ud4Var = this.b;
                                        if (z3) {
                                            ud4Var.getMediaDataController().z1((kkd) tLObject2, currentTimeMillis, false);
                                        }
                                        ud4Var.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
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
                            getConnectionsManager().sendRequest(new jxd(), new RequestDelegate(this) { // from class: ld4
                                public final /* synthetic */ ud4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, bvb bvbVar) {
                                    byte b23 = b22;
                                    ud4 ud4Var = this.b;
                                    switch (b23) {
                                        case 0:
                                            ud4Var.a(ud4Var.f, tLObject2, bvbVar);
                                            break;
                                        case 1:
                                            ud4Var.a(ud4Var.h, tLObject2, bvbVar);
                                            break;
                                        case 2:
                                            ud4Var.a(ud4Var.n, tLObject2, bvbVar);
                                            break;
                                        default:
                                            ud4Var.a(ud4Var.r, tLObject2, bvbVar);
                                            break;
                                    }
                                }
                            });
                        }
                        this.f.add(new td4(str8, str4));
                        return;
                    }
                    if (str13.startsWith(str6)) {
                        if (this.h.isEmpty()) {
                            final byte b23 = 1;
                            getConnectionsManager().sendRequest(new ace(), new RequestDelegate(this) { // from class: ld4
                                public final /* synthetic */ ud4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, bvb bvbVar) {
                                    byte b232 = b23;
                                    ud4 ud4Var = this.b;
                                    switch (b232) {
                                        case 0:
                                            ud4Var.a(ud4Var.f, tLObject2, bvbVar);
                                            break;
                                        case 1:
                                            ud4Var.a(ud4Var.h, tLObject2, bvbVar);
                                            break;
                                        case 2:
                                            ud4Var.a(ud4Var.n, tLObject2, bvbVar);
                                            break;
                                        default:
                                            ud4Var.a(ud4Var.r, tLObject2, bvbVar);
                                            break;
                                    }
                                }
                            });
                        }
                        this.h.add(new td4(str8, str4));
                        return;
                    }
                    if (str5.equals(str13)) {
                        if (this.n.isEmpty()) {
                            final byte b24 = 2;
                            getConnectionsManager().sendRequest(new vbe(), new RequestDelegate(this) { // from class: ld4
                                public final /* synthetic */ ud4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, bvb bvbVar) {
                                    byte b232 = b24;
                                    ud4 ud4Var = this.b;
                                    switch (b232) {
                                        case 0:
                                            ud4Var.a(ud4Var.f, tLObject2, bvbVar);
                                            break;
                                        case 1:
                                            ud4Var.a(ud4Var.h, tLObject2, bvbVar);
                                            break;
                                        case 2:
                                            ud4Var.a(ud4Var.n, tLObject2, bvbVar);
                                            break;
                                        default:
                                            ud4Var.a(ud4Var.r, tLObject2, bvbVar);
                                            break;
                                    }
                                }
                            });
                        }
                        this.n.add(new td4(str8, str4));
                        return;
                    }
                    if ("fav".equals(str13)) {
                        if (this.r.isEmpty()) {
                            getConnectionsManager().sendRequest(new pae(), new RequestDelegate(this) { // from class: ld4
                                public final /* synthetic */ ud4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, bvb bvbVar) {
                                    byte b232 = b15;
                                    ud4 ud4Var = this.b;
                                    switch (b232) {
                                        case 0:
                                            ud4Var.a(ud4Var.f, tLObject2, bvbVar);
                                            break;
                                        case 1:
                                            ud4Var.a(ud4Var.h, tLObject2, bvbVar);
                                            break;
                                        case 2:
                                            ud4Var.a(ud4Var.n, tLObject2, bvbVar);
                                            break;
                                        default:
                                            ud4Var.a(ud4Var.r, tLObject2, bvbVar);
                                            break;
                                    }
                                }
                            });
                        }
                        this.r.add(new td4(str8, str4));
                        return;
                    }
                    if ("update".equals(str13)) {
                        x6e x6eVar = new x6e();
                        try {
                            x6eVar.source = a.b.getPackageManager().getInstallerPackageName(a.b.getPackageName());
                        } catch (Exception unused) {
                        }
                        if (x6eVar.source == null) {
                            x6eVar.source = "";
                        }
                        final byte b25 = 8;
                        getConnectionsManager().sendRequest(x6eVar, new RequestDelegate(this) { // from class: kd4
                            public final /* synthetic */ ud4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, bvb bvbVar) {
                                switch (b25) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof kkd;
                                        ud4 ud4Var = this.b;
                                        if (z3) {
                                            ud4Var.getMediaDataController().z1((kkd) tLObject2, currentTimeMillis, false);
                                        }
                                        ud4Var.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if ("speech_model".equals(str13)) {
                        pce pceVar = new pce();
                        pceVar.version = DictationAsr.L0();
                        final byte b26 = 9;
                        getConnectionsManager().sendRequest(pceVar, new RequestDelegate(this) { // from class: kd4
                            public final /* synthetic */ ud4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, bvb bvbVar) {
                                switch (b26) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof kkd;
                                        ud4 ud4Var = this.b;
                                        if (z3) {
                                            ud4Var.getMediaDataController().z1((kkd) tLObject2, currentTimeMillis, false);
                                        }
                                        ud4Var.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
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
                            ebe ebeVar2 = new ebe();
                            ebeVar2.id.add(rd7.l1(Utilities.A(split[2]).intValue()));
                            final byte b27 = 13;
                            getConnectionsManager().sendRequest(ebeVar2, new RequestDelegate(this) { // from class: kd4
                                public final /* synthetic */ ud4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, bvb bvbVar) {
                                    switch (b27) {
                                        case 0:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z3 = tLObject2 instanceof kkd;
                                            ud4 ud4Var = this.b;
                                            if (z3) {
                                                ud4Var.getMediaDataController().z1((kkd) tLObject2, currentTimeMillis, false);
                                            }
                                            ud4Var.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                        default:
                                            this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        z2e z2eVar2 = new z2e();
                        z2eVar2.channel = rd7.k1(getMessagesController().O0(B));
                        z2eVar2.id.add(rd7.l1(Utilities.A(split[2]).intValue()));
                        final byte b28 = 12;
                        getConnectionsManager().sendRequest(z2eVar2, new RequestDelegate(this) { // from class: kd4
                            public final /* synthetic */ ud4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, bvb bvbVar) {
                                switch (b28) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof kkd;
                                        ud4 ud4Var = this.b;
                                        if (z3) {
                                            ud4Var.getMediaDataController().z1((kkd) tLObject2, currentTimeMillis, false);
                                        }
                                        ud4Var.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    Long B2 = Utilities.B(str13);
                    long longValue = B2.longValue();
                    if (longValue > 0) {
                        hle hleVar = new hle();
                        hleVar.limit = 80;
                        hleVar.offset = 0;
                        hleVar.max_id = 0L;
                        rd7 messagesController = getMessagesController();
                        hleVar.user_id = messagesController.u1(messagesController.b2(B2));
                        final byte b29 = 10;
                        getConnectionsManager().sendRequest(hleVar, new RequestDelegate(this) { // from class: kd4
                            public final /* synthetic */ ud4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, bvb bvbVar) {
                                switch (b29) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof kkd;
                                        ud4 ud4Var = this.b;
                                        if (z3) {
                                            ud4Var.getMediaDataController().z1((kkd) tLObject2, currentTimeMillis, false);
                                        }
                                        ud4Var.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    ree reeVar = new ree();
                    reeVar.filter = new jhc((byte) 0);
                    reeVar.limit = 80;
                    reeVar.offset_id = 0;
                    reeVar.q = "";
                    reeVar.peer = getMessagesController().n1(longValue);
                    final byte b30 = 11;
                    getConnectionsManager().sendRequest(reeVar, new RequestDelegate(this) { // from class: kd4
                        public final /* synthetic */ ud4 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject2, bvb bvbVar) {
                            switch (b30) {
                                case 0:
                                    this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                    break;
                                case 1:
                                    this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                    break;
                                case 2:
                                    this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                    break;
                                case 3:
                                    this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                    break;
                                case 4:
                                    this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                    break;
                                case 5:
                                    this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                    break;
                                case 6:
                                    this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                    break;
                                case 7:
                                    this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                    break;
                                case 8:
                                    this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                    break;
                                case 9:
                                    this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                    break;
                                case 10:
                                    this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                    break;
                                case 11:
                                    this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                    break;
                                case 12:
                                    this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                    break;
                                case 13:
                                    this.b.s(str8, str4, tLObject2, bvbVar, false, false);
                                    break;
                                case 14:
                                    this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                    break;
                                case 15:
                                    this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                    break;
                                case 16:
                                    this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                    break;
                                case 17:
                                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                    boolean z3 = tLObject2 instanceof kkd;
                                    ud4 ud4Var = this.b;
                                    if (z3) {
                                        ud4Var.getMediaDataController().z1((kkd) tLObject2, currentTimeMillis, false);
                                    }
                                    ud4Var.s(str8, str4, tLObject2, bvbVar, true, false);
                                    break;
                                case 18:
                                    this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                    break;
                                case 19:
                                    this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                    break;
                                case 20:
                                    this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                    break;
                                case 21:
                                    this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                    break;
                                case 22:
                                    this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                    break;
                                case 23:
                                    this.b.s(str8, str4, tLObject2, bvbVar, true, false);
                                    break;
                                default:
                                    this.b.s(str8, str4, tLObject2, bvbVar, true, false);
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
                if (!(obj2 instanceof z2b)) {
                }
            }
        }
        obj2 = obj;
        o = o(obj2);
        if (o != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0077, code lost:
    
        if ((r2 instanceof r1c) == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0090, code lost:
    
        if ((r5 instanceof r1c) == false) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(final Object[] objArr) {
        boolean z;
        final byte b = 0;
        Object obj = objArr[0];
        boolean z2 = obj instanceof w4c;
        final byte b2 = 1;
        HashMap hashMap = this.d;
        if (z2) {
            efe efeVar = (efe) objArr[1];
            Object[] objArr2 = (Object[]) hashMap.get(efeVar);
            if (objArr2 != null) {
                hashMap.remove(efeVar);
                pm.h3(new jd4(this, efeVar, objArr2, b));
                return;
            }
            return;
        }
        boolean z3 = obj instanceof f1c;
        if (z3 || (obj instanceof o1c)) {
            Object obj2 = objArr[1];
            if (obj2 instanceof cfe) {
                cfe cfeVar = (cfe) obj2;
                Object[] objArr3 = (Object[]) hashMap.get(cfeVar);
                if (objArr3 != null) {
                    hashMap.remove(cfeVar);
                    pm.h3(new md4(this, cfeVar, objArr3, b));
                    return;
                }
                return;
            }
        }
        if (z3 || (obj instanceof o1c)) {
            Object obj3 = objArr[1];
            if (obj3 instanceof d6e) {
                d6e d6eVar = (d6e) obj3;
                Object[] objArr4 = (Object[]) hashMap.get(d6eVar);
                if (objArr4 != null) {
                    hashMap.remove(d6eVar);
                    pm.h3(new nd4(this, d6eVar, objArr4, b));
                    return;
                }
                return;
            }
        }
        if (obj instanceof cfe) {
            c1c c1cVar = ((cfe) obj).media;
            if (!(c1cVar instanceof m1c)) {
            }
        }
        boolean z4 = obj instanceof d9e;
        if (!z4 && !((z = obj instanceof p7e))) {
            if (obj instanceof d6e) {
                c1c c1cVar2 = ((d6e) obj).media;
                if (!(c1cVar2 instanceof m1c)) {
                }
            }
            if (!z4 && !z) {
                if ((obj instanceof pee) || (obj instanceof qee) || (obj instanceof wle) || (obj instanceof g9e)) {
                    return;
                }
                if (obj instanceof o9e) {
                    getConnectionsManager().sendRequest((o9e) obj, (RequestDelegate) objArr[1]);
                    return;
                }
                Object obj4 = objArr[1];
                if (obj4 instanceof dc4) {
                    dc4 dc4Var = (dc4) obj4;
                    dc4Var.z0 = false;
                    xc4.d("debug_loading: " + dc4Var.I0.getName() + " reference can't update: fail operation ");
                    dc4Var.j(0, false);
                    return;
                }
                return;
            }
            pm.h3(new Runnable(this) { // from class: od4
                public final /* synthetic */ ud4 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    Object[] objArr5 = objArr;
                    ud4 ud4Var = this.b;
                    switch (b3) {
                        case 0:
                            ud4Var.getSendMessagesHelper().N((TLMethod) objArr5[0], (n57) objArr5[1], (String) objArr5[2], (k6a) objArr5[3], ((Boolean) objArr5[4]).booleanValue(), (k6a) objArr5[5], null, null, ((Boolean) objArr5[6]).booleanValue());
                            break;
                        default:
                            ud4Var.getSendMessagesHelper().N((TLMethod) objArr5[0], (n57) objArr5[1], (String) objArr5[2], (k6a) objArr5[3], ((Boolean) objArr5[4]).booleanValue(), (k6a) objArr5[5], null, null, ((Boolean) objArr5[6]).booleanValue());
                            break;
                    }
                }
            });
            return;
        }
        pm.h3(new Runnable(this) { // from class: od4
            public final /* synthetic */ ud4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                Object[] objArr5 = objArr;
                ud4 ud4Var = this.b;
                switch (b3) {
                    case 0:
                        ud4Var.getSendMessagesHelper().N((TLMethod) objArr5[0], (n57) objArr5[1], (String) objArr5[2], (k6a) objArr5[3], ((Boolean) objArr5[4]).booleanValue(), (k6a) objArr5[5], null, null, ((Boolean) objArr5[6]).booleanValue());
                        break;
                    default:
                        ud4Var.getSendMessagesHelper().N((TLMethod) objArr5[0], (n57) objArr5[1], (String) objArr5[2], (k6a) objArr5[3], ((Boolean) objArr5[4]).booleanValue(), (k6a) objArr5[5], null, null, ((Boolean) objArr5[6]).booleanValue());
                        break;
                }
            }
        });
    }
}
