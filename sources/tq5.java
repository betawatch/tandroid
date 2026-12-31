// default package

import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class tq5 {
    public int a;
    public byte[] b;
    public byte[] c;
    public byte[] d;
    public long e;
    public TLRPC.TL_fileLocationToBeDeprecated f;
    public String g;
    public m2a h;
    public TLRPC.Document i;
    public long j;
    public TLRPC.PhotoSize k;
    public TLRPC.Photo l;
    public byte m;
    public h4c n;
    public q6c o;
    public byte p;
    public int q;
    public long r;
    public long s;
    public long t;
    public String u;
    public o6g v;

    public static tq5 a(int i, iqb iqbVar) {
        wsb wsbVar;
        h4c n4cVar;
        if (iqbVar == null || (wsbVar = iqbVar.photo) == null) {
            return null;
        }
        if (i == 2) {
            if (wsbVar.stripped_thumb == null) {
                return null;
            }
            tq5 tq5Var = new tq5();
            TLRPC.TL_photoStrippedSize tL_photoStrippedSize = new TLRPC.TL_photoStrippedSize();
            tq5Var.k = tL_photoStrippedSize;
            tL_photoStrippedSize.type = "s";
            tL_photoStrippedSize.bytes = iqbVar.photo.stripped_thumb;
            return tq5Var;
        }
        TLRPC.FileLocation fileLocation = i == 0 ? wsbVar.photo_big : wsbVar.photo_small;
        if (fileLocation == null) {
            return null;
        }
        if (!gd2.T(iqbVar)) {
            n4cVar = new n4c();
            n4cVar.chat_id = iqbVar.id;
        } else {
            if (iqbVar.access_hash == 0) {
                return null;
            }
            n4cVar = new j4c();
            n4cVar.channel_id = iqbVar.id;
            n4cVar.access_hash = iqbVar.access_hash;
        }
        h4c h4cVar = n4cVar;
        int i2 = iqbVar.photo.dc_id;
        if (i2 == 0) {
            i2 = fileLocation.dc_id;
        }
        tq5 i3 = i(fileLocation, 0, null, null, h4cVar, i, i2, null, null);
        i3.s = iqbVar.photo.photo_id;
        return i3;
    }

    public static tq5 b(dbd dbdVar, TLRPC.Document document) {
        if (dbdVar == null || document == null) {
            return null;
        }
        tq5 i = i(dbdVar.location, dbdVar.size, null, document, null, 1, document.dc_id, null, dbdVar.type);
        if ("f".equals(dbdVar.type)) {
            i.p = (byte) 1;
            return i;
        }
        i.p = (byte) 2;
        return i;
    }

    public static tq5 c(TLRPC.Document document) {
        if (document == null) {
            return null;
        }
        tq5 tq5Var = new tq5();
        tq5Var.i = document;
        tq5Var.c = document.key;
        tq5Var.d = document.iv;
        tq5Var.r = document.size;
        return tq5Var;
    }

    public static tq5 d(TLRPC.PhotoSize photoSize, TLRPC.Document document) {
        if ((photoSize instanceof TLRPC.TL_photoStrippedSize) || (photoSize instanceof TLRPC.TL_photoPathSize)) {
            tq5 tq5Var = new tq5();
            tq5Var.k = photoSize;
            return tq5Var;
        }
        if (photoSize == null || document == null) {
            return null;
        }
        return i(photoSize.location, photoSize.size, null, document, null, 1, document.dc_id, null, photoSize.type);
    }

    public static tq5 e(TLRPC.FileLocation fileLocation) {
        if (fileLocation == null) {
            return null;
        }
        tq5 tq5Var = new tq5();
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
        tq5Var.f = tL_fileLocationToBeDeprecated;
        tL_fileLocationToBeDeprecated.local_id = fileLocation.local_id;
        tL_fileLocationToBeDeprecated.volume_id = fileLocation.volume_id;
        tL_fileLocationToBeDeprecated.secret = fileLocation.secret;
        tL_fileLocationToBeDeprecated.dc_id = fileLocation.dc_id;
        return tq5Var;
    }

    public static tq5 f(TLRPC.PhotoSize photoSize, TLObject tLObject) {
        if (tLObject instanceof TLRPC.Photo) {
            return j(photoSize, (TLRPC.Photo) tLObject);
        }
        if (tLObject instanceof TLRPC.Document) {
            return d(photoSize, (TLRPC.Document) tLObject);
        }
        if (!(tLObject instanceof fac)) {
            return null;
        }
        if (!(photoSize instanceof TLRPC.TL_photoStrippedSize) && !(photoSize instanceof TLRPC.TL_photoPathSize)) {
            return null;
        }
        tq5 tq5Var = new tq5();
        tq5Var.k = photoSize;
        return tq5Var;
    }

    public static tq5 g(String str) {
        if (str == null) {
            return null;
        }
        tq5 tq5Var = new tq5();
        tq5Var.g = str;
        return tq5Var;
    }

    public static tq5 h(dbd dbdVar, TLRPC.Photo photo) {
        if (dbdVar == null || photo == null) {
            return null;
        }
        tq5 i = i(dbdVar.location, dbdVar.size, photo, null, null, 1, photo.dc_id, null, dbdVar.type);
        i.p = (byte) 2;
        if ((dbdVar.flags & 1) != 0) {
            i.j = (int) (dbdVar.video_start_ts * 1000.0d);
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static tq5 i(TLRPC.FileLocation fileLocation, int i, TLRPC.Photo photo, TLRPC.Document document, h4c h4cVar, int i2, int i3, q6c q6cVar, String str) {
        if (fileLocation == null) {
            return null;
        }
        if (photo == null && h4cVar == null && q6cVar == null && document == null) {
            return null;
        }
        tq5 tq5Var = new tq5();
        tq5Var.a = i3;
        tq5Var.l = photo;
        tq5Var.r = i;
        tq5Var.n = h4cVar;
        tq5Var.m = i2;
        tq5Var.o = q6cVar;
        if (!(fileLocation instanceof TLRPC.TL_fileLocationToBeDeprecated)) {
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
            tq5Var.f = tL_fileLocationToBeDeprecated;
            tL_fileLocationToBeDeprecated.local_id = fileLocation.local_id;
            tL_fileLocationToBeDeprecated.volume_id = fileLocation.volume_id;
            tL_fileLocationToBeDeprecated.secret = fileLocation.secret;
            tq5Var.a = fileLocation.dc_id;
            tq5Var.b = fileLocation.file_reference;
            tq5Var.c = fileLocation.key;
            tq5Var.d = fileLocation.iv;
            tq5Var.e = fileLocation.secret;
            return tq5Var;
        }
        tq5Var.f = (TLRPC.TL_fileLocationToBeDeprecated) fileLocation;
        if (photo != null) {
            tq5Var.b = photo.file_reference;
            tq5Var.e = photo.access_hash;
            tq5Var.s = photo.id;
            tq5Var.u = str;
            return tq5Var;
        }
        if (document != null) {
            tq5Var.b = document.file_reference;
            tq5Var.e = document.access_hash;
            tq5Var.t = document.id;
            tq5Var.u = str;
        }
        return tq5Var;
    }

    public static tq5 j(TLRPC.PhotoSize photoSize, TLRPC.Photo photo) {
        if ((photoSize instanceof TLRPC.TL_photoStrippedSize) || (photoSize instanceof TLRPC.TL_photoPathSize)) {
            tq5 tq5Var = new tq5();
            tq5Var.k = photoSize;
            return tq5Var;
        }
        if (photoSize == null || photo == null) {
            return null;
        }
        int i = photo.dc_id;
        if (i == 0) {
            i = photoSize.location.dc_id;
        }
        return i(photoSize.location, photoSize.size, photo, null, null, 1, i, null, photoSize.type);
    }

    public static tq5 k(TLRPC.PhotoSize photoSize, TLRPC.Document document, int i) {
        q6c q6cVar;
        if ((photoSize instanceof TLRPC.TL_photoStrippedSize) || (photoSize instanceof TLRPC.TL_photoPathSize)) {
            tq5 tq5Var = new tq5();
            tq5Var.k = photoSize;
            return tq5Var;
        }
        if (photoSize != null && document != null) {
            Pattern pattern = cw6.X1;
            int i2 = 0;
            while (true) {
                if (i2 >= document.attributes.size()) {
                    break;
                }
                jvb jvbVar = document.attributes.get(i2);
                if (jvbVar instanceof pvb) {
                    q6c q6cVar2 = jvbVar.stickerset;
                    if (!(q6cVar2 instanceof z6c)) {
                        q6cVar = q6cVar2;
                    }
                } else {
                    i2++;
                }
            }
            q6cVar = null;
            if (q6cVar != null) {
                tq5 i3 = i(photoSize.location, photoSize.size, null, null, null, 1, document.dc_id, q6cVar, photoSize.type);
                if (photoSize.type.equalsIgnoreCase("a")) {
                    i3.p = (byte) 1;
                } else if (photoSize.type.equalsIgnoreCase("v")) {
                    i3.p = (byte) 2;
                }
                i3.q = i;
                return i3;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static tq5 l(int i, int i2, s8d s8dVar) {
        q9d q9dVar;
        TLRPC.Photo photo;
        ArrayList<dbd> arrayList;
        ArrayList<dbd> arrayList2;
        ArrayList<dbd> arrayList3;
        TLRPC.Photo photo2;
        ArrayList<dbd> arrayList4;
        h4c r4cVar;
        if (s8dVar != null && (q9dVar = s8dVar.photo) != null) {
            if (i2 == 4 || i2 == 3) {
                gg7.w1(i);
                if (gg7.J2(s8dVar) && s8dVar.photo.has_video) {
                    t8d c2 = gg7.w1(i).c2(s8dVar.id);
                    if (c2 != null) {
                        if (!s8dVar.photo.personal || (photo2 = c2.personal_photo) == null || (arrayList4 = photo2.video_sizes) == null || arrayList4.isEmpty()) {
                            TLRPC.Photo photo3 = c2.profile_photo;
                            if (photo3 == null || photo3.id != s8dVar.photo.photo_id || (arrayList3 = photo3.video_sizes) == null || arrayList3.isEmpty()) {
                                TLRPC.Photo photo4 = c2.fallback_photo;
                                if (photo4 == null || photo4.id != s8dVar.photo.photo_id || (arrayList2 = photo4.video_sizes) == null || arrayList2.isEmpty()) {
                                    TLRPC.Photo photo5 = c2.profile_photo;
                                    if (photo5 != null && (arrayList = photo5.video_sizes) != null && !arrayList.isEmpty()) {
                                        photo = c2.profile_photo;
                                    }
                                } else {
                                    photo = c2.fallback_photo;
                                }
                            } else {
                                photo = c2.profile_photo;
                            }
                        } else {
                            photo = c2.personal_photo;
                        }
                        if (photo != null) {
                            ArrayList<dbd> arrayList5 = photo.video_sizes;
                            if (i2 == 4) {
                                return h(le4.z(1000, arrayList5), photo);
                            }
                            dbd z = le4.z(100, arrayList5);
                            int i3 = 0;
                            while (true) {
                                if (i3 >= photo.video_sizes.size()) {
                                    break;
                                }
                                if ("p".equals(photo.video_sizes.get(i3).type)) {
                                    z = photo.video_sizes.get(i3);
                                    break;
                                }
                                i3++;
                            }
                            return h(z, photo);
                        }
                    }
                    photo = null;
                    if (photo != null) {
                    }
                }
            } else if (i2 != 2) {
                TLRPC.FileLocation fileLocation = i2 == 0 ? q9dVar.photo_big : q9dVar.photo_small;
                if (fileLocation != null) {
                    if (s8dVar.access_hash != 0) {
                        r4cVar = new r4c();
                        r4cVar.user_id = s8dVar.id;
                        r4cVar.access_hash = s8dVar.access_hash;
                    } else if (s8dVar.fromMessageDialogId != 0 && s8dVar.fromMessageId != 0) {
                        r4cVar = new s4c();
                        r4cVar.user_id = s8dVar.id;
                        r4cVar.peer = gg7.w1(i).n1(s8dVar.fromMessageDialogId);
                        r4cVar.msg_id = s8dVar.fromMessageId;
                    }
                    h4c h4cVar = r4cVar;
                    int i4 = s8dVar.photo.dc_id;
                    if (i4 == 0) {
                        i4 = fileLocation.dc_id;
                    }
                    tq5 i5 = i(fileLocation, 0, null, null, h4cVar, i2, i4, null, null);
                    i5.s = s8dVar.photo.photo_id;
                    return i5;
                }
            } else if (q9dVar.stripped_thumb != null) {
                tq5 tq5Var = new tq5();
                TLRPC.TL_photoStrippedSize tL_photoStrippedSize = new TLRPC.TL_photoStrippedSize();
                tq5Var.k = tL_photoStrippedSize;
                tL_photoStrippedSize.type = "s";
                tL_photoStrippedSize.bytes = s8dVar.photo.stripped_thumb;
                return tq5Var;
            }
        }
        return null;
    }

    public static tq5 m(int i, int i2, TLObject tLObject) {
        if (tLObject instanceof s8d) {
            return l(i, i2, (s8d) tLObject);
        }
        if (tLObject instanceof iqb) {
            return a(i2, (iqb) tLObject);
        }
        return null;
    }

    public static tq5 n(s8d s8dVar) {
        return m(zhf.w0, 2, s8dVar);
    }

    public static tq5 o(String str) {
        if (str == null) {
            return null;
        }
        tq5 tq5Var = new tq5();
        tq5Var.g = str;
        tq5Var.p = (byte) 2;
        return tq5Var;
    }

    public static tq5 p(o6g o6gVar) {
        if (o6gVar == null) {
            return null;
        }
        tq5 tq5Var = new tq5();
        if (o6gVar.f) {
            tq5Var.g = o6gVar.a;
            return tq5Var;
        }
        tq5Var.v = o6gVar;
        tq5Var.r = o6gVar.d;
        return tq5Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0019, code lost:
    
        if (r0.rich_message == null) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String s(Object obj, Object obj2, Object obj3) {
        Object obj4;
        String str;
        tq5 tq5Var;
        fac facVar;
        if (!(obj instanceof tcd)) {
            if (obj instanceof z77) {
                z77 z77Var = (z77) obj;
                if (z77Var.D != 29) {
                    fac facVar2 = z77Var.k;
                    if (facVar2 != null) {
                    }
                }
            }
            str = "stripped" + nf4.o(obj);
            if (n21.a && (obj instanceof z77) && (facVar = ((z77) obj).k) != null && facVar.rich_message != null) {
                StringBuilder p = qp8.p("[richmedia] strippedKey=", str, " fullObject=");
                p.append(obj2 != null ? "null" : obj2.getClass().getSimpleName());
                p.append(" stripped=");
                dd8.q(obj3 != null ? obj3.getClass().getSimpleName() : "null", p);
            }
            return str;
        }
        if (!(obj2 instanceof tq5) || ((obj4 = (tq5Var = (tq5) obj2).i) == null && (obj4 = tq5Var.k) == null && (obj4 = tq5Var.l) == null)) {
            obj4 = obj2;
        }
        if (obj4 == null) {
            str = "stripped" + nf4.o(obj) + "_" + obj3;
        } else if (obj4 instanceof TLRPC.Document) {
            str = "stripped" + nf4.o(obj) + "_" + ((TLRPC.Document) obj4).id;
        } else if (obj4 instanceof TLRPC.Photo) {
            str = "stripped" + nf4.o(obj) + "_" + ((TLRPC.Photo) obj4).id;
        } else if (obj4 instanceof TLRPC.PhotoSize) {
            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) obj4;
            if (photoSize.location != null) {
                str = "stripped" + nf4.o(obj) + "_" + photoSize.location.local_id + "_" + photoSize.location.volume_id;
            } else {
                str = "stripped" + nf4.o(obj);
            }
        } else {
            if (obj4 instanceof TLRPC.FileLocation) {
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj4;
                str = "stripped" + nf4.o(obj) + "_" + fileLocation.local_id + "_" + fileLocation.volume_id;
            }
            str = "stripped" + nf4.o(obj);
        }
        if (n21.a) {
            StringBuilder p2 = qp8.p("[richmedia] strippedKey=", str, " fullObject=");
            p2.append(obj2 != null ? "null" : obj2.getClass().getSimpleName());
            p2.append(" stripped=");
            dd8.q(obj3 != null ? obj3.getClass().getSimpleName() : "null", p2);
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String q(Object obj, Object obj2, boolean z) {
        if (this.h != null) {
            return this.h.b.dc_id + "_" + this.h.b.id;
        }
        TLRPC.PhotoSize photoSize = this.k;
        if ((photoSize instanceof TLRPC.TL_photoStrippedSize) || (photoSize instanceof TLRPC.TL_photoPathSize)) {
            if (photoSize.bytes.length <= 0) {
                return null;
            }
            if (obj2 != 0) {
                this = obj2;
            }
            return s(obj, this, photoSize);
        }
        if (this.f != null) {
            return this.f.volume_id + "_" + this.f.local_id;
        }
        o6g o6gVar = this.v;
        if (o6gVar != null) {
            return Utilities.a(o6gVar.a);
        }
        TLRPC.Document document = this.i;
        if (document == null) {
            String str = this.g;
            if (str != null) {
                return Utilities.a(str);
            }
            return null;
        }
        if (z || !(document instanceof kr3)) {
            if (document.id == 0 || document.dc_id == 0) {
                return null;
            }
            return this.i.dc_id + "_" + this.i.id;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.i.dc_id);
        sb.append("_");
        sb.append(this.i.id);
        sb.append("_");
        d1d d1dVar = ((kr3) document).a;
        sb.append(ave.p0(d1dVar));
        sb.append("_");
        sb.append(d1dVar.accent_color);
        sb.append("_");
        sb.append(d1dVar.message_colors.size() > 1 ? d1dVar.message_colors.get(1).intValue() : 0);
        sb.append("_");
        sb.append(d1dVar.message_colors.size() > 0 ? d1dVar.message_colors.get(0).intValue() : 0);
        return sb.toString();
    }

    public final long r() {
        int i;
        TLRPC.PhotoSize photoSize = this.k;
        if (photoSize == null) {
            m2a m2aVar = this.h;
            if (m2aVar != null) {
                stc stcVar = m2aVar.b;
                if (stcVar != null) {
                    return stcVar.size;
                }
            } else {
                TLRPC.Document document = this.i;
                if (document != null) {
                    return document.size;
                }
                o6g o6gVar = this.v;
                if (o6gVar != null) {
                    i = o6gVar.d;
                }
            }
            return this.r;
        }
        i = photoSize.size;
        return i;
    }
}
