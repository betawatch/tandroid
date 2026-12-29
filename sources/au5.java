// default package

import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class au5 {
    public int a;
    public byte[] b;
    public byte[] c;
    public byte[] d;
    public long e;
    public TLRPC.TL_fileLocationToBeDeprecated f;
    public String g;
    public n8a h;
    public TLRPC.Document i;
    public long j;
    public TLRPC.PhotoSize k;
    public TLRPC.Photo l;
    public byte m;
    public g8c n;
    public oac o;
    public byte p;
    public int q;
    public long r;
    public long s;
    public long t;
    public String u;
    public wyf v;

    public static au5 a(int i, bxb bxbVar) {
        TLRPC.ChatPhoto chatPhoto;
        g8c m8cVar;
        if (bxbVar == null || (chatPhoto = bxbVar.photo) == null) {
            return null;
        }
        if (i == 2) {
            if (chatPhoto.stripped_thumb == null) {
                return null;
            }
            au5 au5Var = new au5();
            TLRPC.TL_photoStrippedSize tL_photoStrippedSize = new TLRPC.TL_photoStrippedSize();
            au5Var.k = tL_photoStrippedSize;
            tL_photoStrippedSize.type = "s";
            tL_photoStrippedSize.bytes = bxbVar.photo.stripped_thumb;
            return au5Var;
        }
        TLRPC.FileLocation fileLocation = i == 0 ? chatPhoto.photo_big : chatPhoto.photo_small;
        if (fileLocation == null) {
            return null;
        }
        if (!qe2.T(bxbVar)) {
            m8cVar = new m8c();
            m8cVar.chat_id = bxbVar.id;
        } else {
            if (bxbVar.access_hash == 0) {
                return null;
            }
            m8cVar = new i8c();
            m8cVar.channel_id = bxbVar.id;
            m8cVar.access_hash = bxbVar.access_hash;
        }
        g8c g8cVar = m8cVar;
        int i2 = bxbVar.photo.dc_id;
        if (i2 == 0) {
            i2 = fileLocation.dc_id;
        }
        au5 h = h(fileLocation, 0, null, null, g8cVar, i, i2, null, null);
        h.s = bxbVar.photo.photo_id;
        return h;
    }

    public static au5 b(TLRPC.Document document) {
        if (document == null) {
            return null;
        }
        au5 au5Var = new au5();
        au5Var.i = document;
        au5Var.c = document.key;
        au5Var.d = document.iv;
        au5Var.r = document.size;
        return au5Var;
    }

    public static au5 c(TLRPC.PhotoSize photoSize, TLRPC.Document document) {
        if ((photoSize instanceof TLRPC.TL_photoStrippedSize) || (photoSize instanceof TLRPC.TL_photoPathSize)) {
            au5 au5Var = new au5();
            au5Var.k = photoSize;
            return au5Var;
        }
        if (photoSize == null || document == null) {
            return null;
        }
        return h(photoSize.location, photoSize.size, null, document, null, 1, document.dc_id, null, photoSize.type);
    }

    public static au5 d(TLRPC.VideoSize videoSize, TLRPC.Document document) {
        if (videoSize == null || document == null) {
            return null;
        }
        au5 h = h(videoSize.location, videoSize.size, null, document, null, 1, document.dc_id, null, videoSize.type);
        if ("f".equals(videoSize.type)) {
            h.p = (byte) 1;
            return h;
        }
        h.p = (byte) 2;
        return h;
    }

    public static au5 e(TLRPC.FileLocation fileLocation) {
        if (fileLocation == null) {
            return null;
        }
        au5 au5Var = new au5();
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
        au5Var.f = tL_fileLocationToBeDeprecated;
        tL_fileLocationToBeDeprecated.local_id = fileLocation.local_id;
        tL_fileLocationToBeDeprecated.volume_id = fileLocation.volume_id;
        tL_fileLocationToBeDeprecated.secret = fileLocation.secret;
        tL_fileLocationToBeDeprecated.dc_id = fileLocation.dc_id;
        return au5Var;
    }

    public static au5 f(TLRPC.PhotoSize photoSize, TLObject tLObject) {
        if (tLObject instanceof TLRPC.Photo) {
            return i(photoSize, (TLRPC.Photo) tLObject);
        }
        if (tLObject instanceof TLRPC.Document) {
            return c(photoSize, (TLRPC.Document) tLObject);
        }
        if (!(tLObject instanceof TLRPC.Message)) {
            return null;
        }
        if (!(photoSize instanceof TLRPC.TL_photoStrippedSize) && !(photoSize instanceof TLRPC.TL_photoPathSize)) {
            return null;
        }
        au5 au5Var = new au5();
        au5Var.k = photoSize;
        return au5Var;
    }

    public static au5 g(String str) {
        if (str == null) {
            return null;
        }
        au5 au5Var = new au5();
        au5Var.g = str;
        return au5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static au5 h(TLRPC.FileLocation fileLocation, int i, TLRPC.Photo photo, TLRPC.Document document, g8c g8cVar, int i2, int i3, oac oacVar, String str) {
        if (fileLocation == null) {
            return null;
        }
        if (photo == null && g8cVar == null && oacVar == null && document == null) {
            return null;
        }
        au5 au5Var = new au5();
        au5Var.a = i3;
        au5Var.l = photo;
        au5Var.r = i;
        au5Var.n = g8cVar;
        au5Var.m = i2;
        au5Var.o = oacVar;
        if (!(fileLocation instanceof TLRPC.TL_fileLocationToBeDeprecated)) {
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
            au5Var.f = tL_fileLocationToBeDeprecated;
            tL_fileLocationToBeDeprecated.local_id = fileLocation.local_id;
            tL_fileLocationToBeDeprecated.volume_id = fileLocation.volume_id;
            tL_fileLocationToBeDeprecated.secret = fileLocation.secret;
            au5Var.a = fileLocation.dc_id;
            au5Var.b = fileLocation.file_reference;
            au5Var.c = fileLocation.key;
            au5Var.d = fileLocation.iv;
            au5Var.e = fileLocation.secret;
            return au5Var;
        }
        au5Var.f = (TLRPC.TL_fileLocationToBeDeprecated) fileLocation;
        if (photo != null) {
            au5Var.b = photo.file_reference;
            au5Var.e = photo.access_hash;
            au5Var.s = photo.id;
            au5Var.u = str;
            return au5Var;
        }
        if (document != null) {
            au5Var.b = document.file_reference;
            au5Var.e = document.access_hash;
            au5Var.t = document.id;
            au5Var.u = str;
        }
        return au5Var;
    }

    public static au5 i(TLRPC.PhotoSize photoSize, TLRPC.Photo photo) {
        if ((photoSize instanceof TLRPC.TL_photoStrippedSize) || (photoSize instanceof TLRPC.TL_photoPathSize)) {
            au5 au5Var = new au5();
            au5Var.k = photoSize;
            return au5Var;
        }
        if (photoSize == null || photo == null) {
            return null;
        }
        int i = photo.dc_id;
        if (i == 0) {
            i = photoSize.location.dc_id;
        }
        return h(photoSize.location, photoSize.size, photo, null, null, 1, i, null, photoSize.type);
    }

    public static au5 j(TLRPC.VideoSize videoSize, TLRPC.Photo photo) {
        if (videoSize == null || photo == null) {
            return null;
        }
        au5 h = h(videoSize.location, videoSize.size, photo, null, null, 1, photo.dc_id, null, videoSize.type);
        h.p = (byte) 2;
        if ((videoSize.flags & 1) != 0) {
            h.j = (int) (videoSize.video_start_ts * 1000.0d);
        }
        return h;
    }

    public static au5 k(TLRPC.PhotoSize photoSize, TLRPC.Document document, int i) {
        oac oacVar;
        if ((photoSize instanceof TLRPC.TL_photoStrippedSize) || (photoSize instanceof TLRPC.TL_photoPathSize)) {
            au5 au5Var = new au5();
            au5Var.k = photoSize;
            return au5Var;
        }
        if (photoSize != null && document != null) {
            Pattern pattern = zz6.X1;
            int i2 = 0;
            while (true) {
                if (i2 >= document.attributes.size()) {
                    break;
                }
                u0c u0cVar = document.attributes.get(i2);
                if (u0cVar instanceof a1c) {
                    oac oacVar2 = u0cVar.stickerset;
                    if (!(oacVar2 instanceof vac)) {
                        oacVar = oacVar2;
                    }
                } else {
                    i2++;
                }
            }
            oacVar = null;
            if (oacVar != null) {
                au5 h = h(photoSize.location, photoSize.size, null, null, null, 1, document.dc_id, oacVar, photoSize.type);
                if (photoSize.type.equalsIgnoreCase("a")) {
                    h.p = (byte) 1;
                } else if (photoSize.type.equalsIgnoreCase("v")) {
                    h.p = (byte) 2;
                }
                h.q = i;
                return h;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static au5 l(int i, int i2, k2d k2dVar) {
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.Photo photo;
        ArrayList<TLRPC.VideoSize> arrayList;
        ArrayList<TLRPC.VideoSize> arrayList2;
        ArrayList<TLRPC.VideoSize> arrayList3;
        TLRPC.Photo photo2;
        ArrayList<TLRPC.VideoSize> arrayList4;
        g8c q8cVar;
        if (k2dVar != null && (userProfilePhoto = k2dVar.photo) != null) {
            if (i2 == 4 || i2 == 3) {
                mk7.w1(i);
                if (mk7.J2(k2dVar) && k2dVar.photo.has_video) {
                    l2d c2 = mk7.w1(i).c2(k2dVar.id);
                    if (c2 != null) {
                        if (!k2dVar.photo.personal || (photo2 = c2.personal_photo) == null || (arrayList4 = photo2.video_sizes) == null || arrayList4.isEmpty()) {
                            TLRPC.Photo photo3 = c2.profile_photo;
                            if (photo3 == null || photo3.id != k2dVar.photo.photo_id || (arrayList3 = photo3.video_sizes) == null || arrayList3.isEmpty()) {
                                TLRPC.Photo photo4 = c2.fallback_photo;
                                if (photo4 == null || photo4.id != k2dVar.photo.photo_id || (arrayList2 = photo4.video_sizes) == null || arrayList2.isEmpty()) {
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
                            ArrayList<TLRPC.VideoSize> arrayList5 = photo.video_sizes;
                            if (i2 == 4) {
                                return j(pg4.z(1000, arrayList5), photo);
                            }
                            TLRPC.VideoSize z = pg4.z(100, arrayList5);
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
                            return j(z, photo);
                        }
                    }
                    photo = null;
                    if (photo != null) {
                    }
                }
            } else if (i2 != 2) {
                TLRPC.FileLocation fileLocation = i2 == 0 ? userProfilePhoto.photo_big : userProfilePhoto.photo_small;
                if (fileLocation != null) {
                    if (k2dVar.access_hash != 0) {
                        q8cVar = new q8c();
                        q8cVar.user_id = k2dVar.id;
                        q8cVar.access_hash = k2dVar.access_hash;
                    } else if (k2dVar.fromMessageDialogId != 0 && k2dVar.fromMessageId != 0) {
                        q8cVar = new r8c();
                        q8cVar.user_id = k2dVar.id;
                        q8cVar.peer = mk7.w1(i).n1(k2dVar.fromMessageDialogId);
                        q8cVar.msg_id = k2dVar.fromMessageId;
                    }
                    g8c g8cVar = q8cVar;
                    int i4 = k2dVar.photo.dc_id;
                    if (i4 == 0) {
                        i4 = fileLocation.dc_id;
                    }
                    au5 h = h(fileLocation, 0, null, null, g8cVar, i2, i4, null, null);
                    h.s = k2dVar.photo.photo_id;
                    return h;
                }
            } else if (userProfilePhoto.stripped_thumb != null) {
                au5 au5Var = new au5();
                TLRPC.TL_photoStrippedSize tL_photoStrippedSize = new TLRPC.TL_photoStrippedSize();
                au5Var.k = tL_photoStrippedSize;
                tL_photoStrippedSize.type = "s";
                tL_photoStrippedSize.bytes = k2dVar.photo.stripped_thumb;
                return au5Var;
            }
        }
        return null;
    }

    public static au5 m(int i, int i2, TLObject tLObject) {
        if (tLObject instanceof k2d) {
            return l(i, i2, (k2d) tLObject);
        }
        if (tLObject instanceof bxb) {
            return a(i2, (bxb) tLObject);
        }
        return null;
    }

    public static au5 n(k2d k2dVar) {
        return m(t9f.w0, 2, k2dVar);
    }

    public static au5 o(String str) {
        if (str == null) {
            return null;
        }
        au5 au5Var = new au5();
        au5Var.g = str;
        au5Var.p = (byte) 2;
        return au5Var;
    }

    public static au5 p(wyf wyfVar) {
        if (wyfVar == null) {
            return null;
        }
        au5 au5Var = new au5();
        if (wyfVar.f) {
            au5Var.g = wyfVar.a;
            return au5Var;
        }
        au5Var.v = wyfVar;
        au5Var.r = wyfVar.d;
        return au5Var;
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
        au5 au5Var;
        TLRPC.Message message;
        if (!(obj instanceof d5d)) {
            if (obj instanceof dc7) {
                dc7 dc7Var = (dc7) obj;
                if (dc7Var.D != 29) {
                    TLRPC.Message message2 = dc7Var.k;
                    if (message2 != null) {
                    }
                }
            }
            str = "stripped" + rh4.o(obj);
            if (z21.a && (obj instanceof dc7) && (message = ((dc7) obj).k) != null && message.rich_message != null) {
                StringBuilder p = nu8.p("[richmedia] strippedKey=", str, " fullObject=");
                p.append(obj2 != null ? "null" : obj2.getClass().getSimpleName());
                p.append(" stripped=");
                y69.r(obj3 != null ? obj3.getClass().getSimpleName() : "null", p);
            }
            return str;
        }
        if (!(obj2 instanceof au5) || ((obj4 = (au5Var = (au5) obj2).i) == null && (obj4 = au5Var.k) == null && (obj4 = au5Var.l) == null)) {
            obj4 = obj2;
        }
        if (obj4 == null) {
            str = "stripped" + rh4.o(obj) + "_" + obj3;
        } else if (obj4 instanceof TLRPC.Document) {
            str = "stripped" + rh4.o(obj) + "_" + ((TLRPC.Document) obj4).id;
        } else if (obj4 instanceof TLRPC.Photo) {
            str = "stripped" + rh4.o(obj) + "_" + ((TLRPC.Photo) obj4).id;
        } else if (obj4 instanceof TLRPC.PhotoSize) {
            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) obj4;
            if (photoSize.location != null) {
                str = "stripped" + rh4.o(obj) + "_" + photoSize.location.local_id + "_" + photoSize.location.volume_id;
            } else {
                str = "stripped" + rh4.o(obj);
            }
        } else {
            if (obj4 instanceof TLRPC.FileLocation) {
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj4;
                str = "stripped" + rh4.o(obj) + "_" + fileLocation.local_id + "_" + fileLocation.volume_id;
            }
            str = "stripped" + rh4.o(obj);
        }
        if (z21.a) {
            StringBuilder p2 = nu8.p("[richmedia] strippedKey=", str, " fullObject=");
            p2.append(obj2 != null ? "null" : obj2.getClass().getSimpleName());
            p2.append(" stripped=");
            y69.r(obj3 != null ? obj3.getClass().getSimpleName() : "null", p2);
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
        wyf wyfVar = this.v;
        if (wyfVar != null) {
            return Utilities.a(wyfVar.a);
        }
        TLRPC.Document document = this.i;
        if (document == null) {
            String str = this.g;
            if (str != null) {
                return Utilities.a(str);
            }
            return null;
        }
        if (z || !(document instanceof at3)) {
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
        avc avcVar = ((at3) document).a;
        sb.append(yle.p0(avcVar));
        sb.append("_");
        sb.append(avcVar.accent_color);
        sb.append("_");
        sb.append(avcVar.message_colors.size() > 1 ? avcVar.message_colors.get(1).intValue() : 0);
        sb.append("_");
        sb.append(avcVar.message_colors.size() > 0 ? avcVar.message_colors.get(0).intValue() : 0);
        return sb.toString();
    }

    public final long r() {
        int i;
        TLRPC.PhotoSize photoSize = this.k;
        if (photoSize == null) {
            n8a n8aVar = this.h;
            if (n8aVar != null) {
                jpc jpcVar = n8aVar.b;
                if (jpcVar != null) {
                    return jpcVar.size;
                }
            } else {
                TLRPC.Document document = this.i;
                if (document != null) {
                    return document.size;
                }
                wyf wyfVar = this.v;
                if (wyfVar != null) {
                    i = wyfVar.d;
                }
            }
            return this.r;
        }
        i = photoSize.size;
        return i;
    }
}
