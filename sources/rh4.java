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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class rh4 extends ph0 {
    public static volatile rh4[] s = new rh4[4];
    public final HashMap a;
    public final HashMap b;
    public final HashMap c;
    public final HashMap d;
    public long e;
    public final ArrayList f;
    public final ArrayList h;
    public final ArrayList n;
    public final ArrayList r;

    public rh4(int i) {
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

    public static byte[] f(d5d d5dVar, h6c h6cVar, boolean[] zArr, h6c[] h6cVarArr) {
        byte[] g = g(d5dVar.document, null, h6cVar, zArr, h6cVarArr);
        if (g != null) {
            return g;
        }
        byte[] i = i(d5dVar.photo, h6cVar, zArr, h6cVarArr);
        if (i != null) {
            return i;
        }
        if (!d5dVar.attributes.isEmpty()) {
            int size = d5dVar.attributes.size();
            for (int i2 = 0; i2 < size; i2++) {
                TLRPC.WebPageAttribute webPageAttribute = d5dVar.attributes.get(i2);
                if (webPageAttribute instanceof TLRPC.TL_webPageAttributeTheme) {
                    TLRPC.TL_webPageAttributeTheme tL_webPageAttributeTheme = (TLRPC.TL_webPageAttributeTheme) webPageAttribute;
                    int size2 = tL_webPageAttributeTheme.documents.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        byte[] g2 = g(tL_webPageAttributeTheme.documents.get(i3), null, h6cVar, zArr, h6cVarArr);
                        if (g2 != null) {
                            return g2;
                        }
                    }
                }
            }
        }
        xjc xjcVar = d5dVar.cached_page;
        if (xjcVar != null) {
            int size3 = xjcVar.documents.size();
            int i4 = 0;
            while (true) {
                xjc xjcVar2 = d5dVar.cached_page;
                if (i4 < size3) {
                    byte[] g3 = g(xjcVar2.documents.get(i4), null, h6cVar, zArr, h6cVarArr);
                    if (g3 != null) {
                        return g3;
                    }
                    i4++;
                } else {
                    int size4 = xjcVar2.photos.size();
                    for (int i5 = 0; i5 < size4; i5++) {
                        byte[] i6 = i(d5dVar.cached_page.photos.get(i5), h6cVar, zArr, h6cVarArr);
                        if (i6 != null) {
                            return i6;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static byte[] g(TLRPC.Document document, ArrayList arrayList, h6c h6cVar, boolean[] zArr, h6c[] h6cVarArr) {
        if (document != null && h6cVar != null) {
            if (!(h6cVar instanceof i6c)) {
                int size = document.thumbs.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.PhotoSize photoSize = document.thumbs.get(i);
                    byte[] h = (photoSize == null || !(h6cVar instanceof k6c)) ? null : h(photoSize.location, h6cVar, zArr);
                    if (zArr != null && zArr[0]) {
                        i6c i6cVar = new i6c();
                        h6cVarArr[0] = i6cVar;
                        i6cVar.id = document.id;
                        i6cVar.volume_id = h6cVar.volume_id;
                        i6cVar.local_id = h6cVar.local_id;
                        i6cVar.access_hash = document.access_hash;
                        byte[] bArr = document.file_reference;
                        i6cVar.file_reference = bArr;
                        i6cVar.thumb_size = photoSize.type;
                        return bArr;
                    }
                    if (h != null) {
                        return h;
                    }
                }
            } else if (document.id == h6cVar.id) {
                if (zArr != null && h6cVarArr != null && document.access_hash != h6cVar.access_hash) {
                    i6c i6cVar2 = new i6c();
                    i6cVar2.id = document.id;
                    i6cVar2.access_hash = document.access_hash;
                    i6cVar2.file_reference = document.file_reference;
                    i6cVar2.thumb_size = h6cVar.thumb_size;
                    h6cVarArr[0] = i6cVar2;
                    zArr[0] = true;
                }
                return document.file_reference;
            }
            if (arrayList != null) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    byte[] g = g((TLRPC.Document) arrayList.get(i2), null, h6cVar, zArr, h6cVarArr);
                    if (g != null) {
                        return g;
                    }
                }
            }
        }
        return null;
    }

    public static byte[] h(TLRPC.FileLocation fileLocation, h6c h6cVar, boolean[] zArr) {
        if (fileLocation == null || !(h6cVar instanceof k6c) || fileLocation.local_id != h6cVar.local_id || fileLocation.volume_id != h6cVar.volume_id) {
            return null;
        }
        byte[] bArr = fileLocation.file_reference;
        if (bArr == null && zArr != null) {
            zArr[0] = true;
        }
        return bArr;
    }

    public static byte[] i(TLRPC.Photo photo, h6c h6cVar, boolean[] zArr, h6c[] h6cVarArr) {
        if (photo != null) {
            if (h6cVar instanceof n6c) {
                if (photo.id == h6cVar.id) {
                    return photo.file_reference;
                }
            } else if (h6cVar instanceof k6c) {
                int size = photo.sizes.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.PhotoSize photoSize = photo.sizes.get(i);
                    byte[] h = photoSize != null ? h(photoSize.location, h6cVar, zArr) : null;
                    if (zArr != null && zArr[0]) {
                        n6c n6cVar = new n6c();
                        h6cVarArr[0] = n6cVar;
                        n6cVar.id = photo.id;
                        n6cVar.volume_id = h6cVar.volume_id;
                        n6cVar.local_id = h6cVar.local_id;
                        n6cVar.access_hash = photo.access_hash;
                        byte[] bArr = photo.file_reference;
                        n6cVar.file_reference = bArr;
                        n6cVar.thumb_size = photoSize.type;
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

    public static byte[] j(TLRPC.MessageMedia messageMedia, h6c h6cVar, boolean[] zArr, h6c[] h6cVarArr) {
        TLRPC.Photo photo;
        byte[] bArr = null;
        if (messageMedia == null) {
            return null;
        }
        TLRPC.Document document = messageMedia.document;
        if (document != null) {
            bArr = g(document, messageMedia.alt_documents, h6cVar, zArr, h6cVarArr);
        } else {
            j3c j3cVar = messageMedia.game;
            if (j3cVar != null) {
                bArr = g(j3cVar.document, null, h6cVar, zArr, h6cVarArr);
                if (bArr == null) {
                    bArr = i(messageMedia.game.photo, h6cVar, zArr, h6cVarArr);
                }
            } else {
                TLRPC.Photo photo2 = messageMedia.photo;
                if (photo2 != null) {
                    bArr = i(photo2, h6cVar, zArr, h6cVarArr);
                } else {
                    d5d d5dVar = messageMedia.webpage;
                    if (d5dVar != null) {
                        bArr = f(d5dVar, h6cVar, zArr, h6cVarArr);
                    }
                }
            }
        }
        return (bArr != null || (photo = messageMedia.video_cover) == null) ? bArr : i(photo, h6cVar, zArr, h6cVarArr);
    }

    public static byte[] k(TLRPC.TL_messageMediaPoll tL_messageMediaPoll, h6c h6cVar, boolean[] zArr, h6c[] h6cVarArr) {
        ArrayList<TLRPC.PollAnswer> arrayList;
        jmc jmcVar;
        TLRPC.MessageMedia messageMedia;
        if (tL_messageMediaPoll == null) {
            return null;
        }
        byte[] j = j(tL_messageMediaPoll.attached_media, h6cVar, zArr, h6cVarArr);
        if (j == null && (jmcVar = tL_messageMediaPoll.results) != null && (messageMedia = jmcVar.solution_media) != null) {
            j = j(messageMedia, h6cVar, zArr, h6cVarArr);
        }
        if (j == null && (arrayList = tL_messageMediaPoll.poll.answers) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.PollAnswer pollAnswer = arrayList.get(i);
                i++;
                j = j(pollAnswer.media, h6cVar, zArr, h6cVarArr);
                if (j != null) {
                    break;
                }
            }
        }
        return j;
    }

    public static byte[] l(qoc qocVar, h6c h6cVar, boolean[] zArr, h6c[] h6cVarArr) {
        if (qocVar == null) {
            return null;
        }
        ArrayList<TLRPC.Photo> arrayList = qocVar.photos;
        int size = arrayList.size();
        int i = 0;
        byte[] bArr = null;
        int i2 = 0;
        while (i2 < size) {
            TLRPC.Photo photo = arrayList.get(i2);
            i2++;
            bArr = i(photo, h6cVar, zArr, h6cVarArr);
            if (bArr != null) {
                return bArr;
            }
        }
        ArrayList<TLRPC.Document> arrayList2 = qocVar.documents;
        int size2 = arrayList2.size();
        while (i < size2) {
            TLRPC.Document document = arrayList2.get(i);
            i++;
            bArr = g(document, null, h6cVar, zArr, h6cVarArr);
            if (bArr != null) {
                break;
            }
        }
        return bArr;
    }

    public static rh4 n(int i) {
        rh4 rh4Var;
        rh4 rh4Var2 = s[i];
        if (rh4Var2 != null) {
            return rh4Var2;
        }
        synchronized (rh4.class) {
            rh4Var = s[i];
            if (rh4Var == null) {
                rh4[] rh4VarArr = s;
                rh4 rh4Var3 = new rh4(i);
                rh4VarArr[i] = rh4Var3;
                rh4Var = rh4Var3;
            }
        }
        return rh4Var;
    }

    public static String o(Object obj) {
        TLRPC.Message message;
        zhc zhcVar;
        ukc ukcVar;
        if (obj instanceof ifb) {
            ifb ifbVar = (ifb) obj;
            if (ifbVar.a == null) {
                ug4.b("failed request reference can't find list in botpreview");
                return null;
            }
            TLRPC.MessageMedia messageMedia = ifbVar.media;
            if (messageMedia.document != null) {
                return "botstory_doc_" + ifbVar.media.document.id;
            }
            if (messageMedia.photo != null) {
                return "botstory_photo_" + ifbVar.media.photo.id;
            }
            return "botstory_" + ifbVar.id;
        }
        if (obj instanceof TL_stories.StoryItem) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
            if (storyItem.dialogId == 0) {
                ug4.b("failed request reference can't find dialogId");
                return null;
            }
            return "story_" + storyItem.dialogId + "_" + storyItem.id;
        }
        if (obj instanceof TLRPC.TL_help_premiumPromo) {
            return "premium_promo";
        }
        if (obj instanceof lsb) {
            return "available_reaction_" + ((lsb) obj).reaction;
        }
        if (obj instanceof wsb) {
            return "bot_info_" + ((wsb) obj).user_id;
        }
        if (obj instanceof asb) {
            return zt6.n(((wrb) obj).bot_id, "attach_menu_bot_");
        }
        if (obj instanceof dc7) {
            dc7 dc7Var = (dc7) obj;
            long w0 = dc7.w0(dc7Var.k);
            if (dc7Var.D == 29 && (message = dc7Var.k) != null && (zhcVar = message.fwd_from) != null && (ukcVar = zhcVar.from_id) != null) {
                w0 = gj3.n(ukcVar);
            }
            return "message" + dc7Var.Q1() + "_" + w0 + "_" + dc7Var.r1 + "_" + dc7.N1(dc7Var.k);
        }
        if (obj instanceof TLRPC.Message) {
            TLRPC.Message message2 = (TLRPC.Message) obj;
            ukc ukcVar2 = message2.peer_id;
            return "message" + message2.id + "_" + (ukcVar2 != null ? ukcVar2.channel_id : 0L) + "_" + message2.from_scheduled;
        }
        if (obj instanceof d5d) {
            return "webpage" + ((d5d) obj).id;
        }
        if (obj instanceof k2d) {
            return "user" + ((k2d) obj).id;
        }
        if (obj instanceof bxb) {
            return "chat" + ((bxb) obj).id;
        }
        if (obj instanceof String) {
            return "str".concat((String) obj);
        }
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            return "set" + ((TLRPC.TL_messages_stickerSet) obj).set.id;
        }
        if (obj instanceof juc) {
            return "set" + ((juc) obj).set.id;
        }
        if (obj instanceof oac) {
            return "set" + ((oac) obj).id;
        }
        if (obj instanceof q4d) {
            return "wallpaper" + ((q4d) obj).id;
        }
        if (obj instanceof TLRPC.TL_theme) {
            return "theme" + ((TLRPC.TL_theme) obj).id;
        }
        if (obj != null) {
            return String.valueOf(obj);
        }
        return null;
    }

    public static Pair p(Object[] objArr, Object obj) {
        boolean z;
        Object obj2 = objArr[0];
        if ((obj2 instanceof v5e) || (((z = obj2 instanceof TLRPC.TL_messages_sendMedia)) && (((TLRPC.TL_messages_sendMedia) obj2).media instanceof TLRPC.TL_inputMediaPaidMedia) && (obj instanceof ArrayList))) {
            return null;
        }
        if (z && (((TLRPC.TL_messages_sendMedia) obj2).media instanceof TLRPC.TL_inputMediaPoll) && (obj instanceof ArrayList)) {
            return null;
        }
        boolean z2 = obj2 instanceof wwd;
        if (z2 && (((wwd) obj2).media instanceof TLRPC.TL_inputMediaPaidMedia) && (obj instanceof ArrayList)) {
            return null;
        }
        if (z2 && (((wwd) obj2).media instanceof TLRPC.TL_inputMediaPoll) && (obj instanceof ArrayList)) {
            return null;
        }
        if (obj2 instanceof ifb) {
            ifb ifbVar = (ifb) obj2;
            TLRPC.MessageMedia messageMedia = ifbVar.media;
            if (messageMedia.document != null) {
                i6c i6cVar = new i6c();
                i6cVar.id = ifbVar.media.document.id;
                return new Pair(i6cVar, "botstory_doc_" + ifbVar.media.document.id);
            }
            if (messageMedia.photo == null) {
                return new Pair(new i6c(), "botstory_" + ifbVar.id);
            }
            n6c n6cVar = new n6c();
            n6cVar.id = ifbVar.media.photo.id;
            return new Pair(n6cVar, "botstory_photo_" + ifbVar.media.photo.id);
        }
        if (obj2 instanceof TL_stories.TL_storyItem) {
            TL_stories.TL_storyItem tL_storyItem = (TL_stories.TL_storyItem) obj2;
            i6c i6cVar2 = new i6c();
            i6cVar2.id = tL_storyItem.media.document.id;
            return new Pair(i6cVar2, "story_" + tL_storyItem.id);
        }
        if (obj2 instanceof kac) {
            TLRPC.InputMedia inputMedia = ((kac) obj2).media;
            if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                TLRPC.TL_inputMediaDocument tL_inputMediaDocument = (TLRPC.TL_inputMediaDocument) inputMedia;
                i6c i6cVar3 = new i6c();
                i6cVar3.id = tL_inputMediaDocument.id.id;
                return new Pair(i6cVar3, "file_" + tL_inputMediaDocument.id.id);
            }
            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = (TLRPC.TL_inputMediaPhoto) inputMedia;
                n6c n6cVar2 = new n6c();
                n6cVar2.id = tL_inputMediaPhoto.id.id;
                return new Pair(n6cVar2, "photo_" + tL_inputMediaPhoto.id.id);
            }
        } else {
            if (obj2 instanceof TLRPC.TL_inputMediaDocument) {
                TLRPC.TL_inputMediaDocument tL_inputMediaDocument2 = (TLRPC.TL_inputMediaDocument) obj2;
                i6c i6cVar4 = new i6c();
                i6cVar4.id = tL_inputMediaDocument2.id.id;
                return new Pair(i6cVar4, "file_" + tL_inputMediaDocument2.id.id);
            }
            if (obj2 instanceof TLRPC.TL_inputMediaPhoto) {
                TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto2 = (TLRPC.TL_inputMediaPhoto) obj2;
                n6c n6cVar3 = new n6c();
                n6cVar3.id = tL_inputMediaPhoto2.id.id;
                return new Pair(n6cVar3, "photo_" + tL_inputMediaPhoto2.id.id);
            }
            if (z) {
                TLRPC.InputMedia inputMedia2 = ((TLRPC.TL_messages_sendMedia) obj2).media;
                if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument3 = (TLRPC.TL_inputMediaDocument) inputMedia2;
                    i6c i6cVar5 = new i6c();
                    i6cVar5.id = tL_inputMediaDocument3.id.id;
                    return new Pair(i6cVar5, "file_" + tL_inputMediaDocument3.id.id);
                }
                if (inputMedia2 instanceof TLRPC.TL_inputMediaPhoto) {
                    TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto3 = (TLRPC.TL_inputMediaPhoto) inputMedia2;
                    n6c n6cVar4 = new n6c();
                    n6cVar4.id = tL_inputMediaPhoto3.id.id;
                    return new Pair(n6cVar4, "photo_" + tL_inputMediaPhoto3.id.id);
                }
                if (inputMedia2 instanceof TLRPC.TL_inputMediaPaidMedia) {
                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) inputMedia2;
                    if (!(obj instanceof ArrayList) && tL_inputMediaPaidMedia.extended_media.size() == 1) {
                        TLRPC.InputMedia inputMedia3 = tL_inputMediaPaidMedia.extended_media.get(0);
                        if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                            TLRPC.TL_inputMediaDocument tL_inputMediaDocument4 = (TLRPC.TL_inputMediaDocument) inputMedia3;
                            i6c i6cVar6 = new i6c();
                            i6cVar6.id = tL_inputMediaDocument4.id.id;
                            return new Pair(i6cVar6, "file_" + tL_inputMediaDocument4.id.id);
                        }
                        if (inputMedia3 instanceof TLRPC.TL_inputMediaPhoto) {
                            TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto4 = (TLRPC.TL_inputMediaPhoto) inputMedia3;
                            n6c n6cVar5 = new n6c();
                            n6cVar5.id = tL_inputMediaPhoto4.id.id;
                            return new Pair(n6cVar5, "photo_" + tL_inputMediaPhoto4.id.id);
                        }
                    }
                }
            } else if (z2) {
                TLRPC.InputMedia inputMedia4 = ((wwd) obj2).media;
                if (inputMedia4 instanceof TLRPC.TL_inputMediaDocument) {
                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument5 = (TLRPC.TL_inputMediaDocument) inputMedia4;
                    i6c i6cVar7 = new i6c();
                    i6cVar7.id = tL_inputMediaDocument5.id.id;
                    return new Pair(i6cVar7, "file_" + tL_inputMediaDocument5.id.id);
                }
                if (inputMedia4 instanceof TLRPC.TL_inputMediaPhoto) {
                    TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto5 = (TLRPC.TL_inputMediaPhoto) inputMedia4;
                    n6c n6cVar6 = new n6c();
                    n6cVar6.id = tL_inputMediaPhoto5.id.id;
                    return new Pair(n6cVar6, "photo_" + tL_inputMediaPhoto5.id.id);
                }
                if (inputMedia4 instanceof TLRPC.TL_inputMediaPaidMedia) {
                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia2 = (TLRPC.TL_inputMediaPaidMedia) inputMedia4;
                    if (!(obj instanceof ArrayList) && tL_inputMediaPaidMedia2.extended_media.size() == 1) {
                        TLRPC.InputMedia inputMedia5 = tL_inputMediaPaidMedia2.extended_media.get(0);
                        if (inputMedia5 instanceof TLRPC.TL_inputMediaDocument) {
                            TLRPC.TL_inputMediaDocument tL_inputMediaDocument6 = (TLRPC.TL_inputMediaDocument) inputMedia5;
                            i6c i6cVar8 = new i6c();
                            i6cVar8.id = tL_inputMediaDocument6.id.id;
                            return new Pair(i6cVar8, "file_" + tL_inputMediaDocument6.id.id);
                        }
                        if (inputMedia5 instanceof TLRPC.TL_inputMediaPhoto) {
                            TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto6 = (TLRPC.TL_inputMediaPhoto) inputMedia5;
                            n6c n6cVar7 = new n6c();
                            n6cVar7.id = tL_inputMediaPhoto6.id.id;
                            return new Pair(n6cVar7, "photo_" + tL_inputMediaPhoto6.id.id);
                        }
                    }
                }
            } else if (obj2 instanceof xzd) {
                TLRPC.InputMedia inputMedia6 = ((xzd) obj2).media;
                if (inputMedia6 instanceof TLRPC.TL_inputMediaDocument) {
                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument7 = (TLRPC.TL_inputMediaDocument) inputMedia6;
                    i6c i6cVar9 = new i6c();
                    i6cVar9.id = tL_inputMediaDocument7.id.id;
                    return new Pair(i6cVar9, "file_" + tL_inputMediaDocument7.id.id);
                }
                if (inputMedia6 instanceof TLRPC.TL_inputMediaPhoto) {
                    TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto7 = (TLRPC.TL_inputMediaPhoto) inputMedia6;
                    n6c n6cVar8 = new n6c();
                    n6cVar8.id = tL_inputMediaPhoto7.id.id;
                    return new Pair(n6cVar8, "photo_" + tL_inputMediaPhoto7.id.id);
                }
            } else {
                if (obj2 instanceof v8c) {
                    v8c v8cVar = (v8c) obj2;
                    n6c n6cVar9 = new n6c();
                    n6cVar9.id = v8cVar.id;
                    return new Pair(n6cVar9, "photo_" + v8cVar.id);
                }
                if (obj2 instanceof y5c) {
                    y5c y5cVar = (y5c) obj2;
                    i6c i6cVar10 = new i6c();
                    i6cVar10.id = y5cVar.id;
                    return new Pair(i6cVar10, "file_" + y5cVar.id);
                }
                if (obj2 instanceof jyd) {
                    TLRPC.InputMedia inputMedia7 = ((jyd) obj2).answer.input_media;
                    if (inputMedia7 instanceof TLRPC.TL_inputMediaDocument) {
                        TLRPC.TL_inputMediaDocument tL_inputMediaDocument8 = (TLRPC.TL_inputMediaDocument) inputMedia7;
                        i6c i6cVar11 = new i6c();
                        i6cVar11.id = tL_inputMediaDocument8.id.id;
                        return new Pair(i6cVar11, "file_" + tL_inputMediaDocument8.id.id);
                    }
                    if (inputMedia7 instanceof TLRPC.TL_inputMediaPhoto) {
                        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto8 = (TLRPC.TL_inputMediaPhoto) inputMedia7;
                        n6c n6cVar10 = new n6c();
                        n6cVar10.id = tL_inputMediaPhoto8.id.id;
                        return new Pair(n6cVar10, "photo_" + tL_inputMediaPhoto8.id.id);
                    }
                } else {
                    if (obj2 instanceof i5e) {
                        i5e i5eVar = (i5e) obj2;
                        i6c i6cVar12 = new i6c();
                        i6cVar12.id = i5eVar.id.id;
                        return new Pair(i6cVar12, "file_" + i5eVar.id.id);
                    }
                    if (obj2 instanceof j5e) {
                        j5e j5eVar = (j5e) obj2;
                        i6c i6cVar13 = new i6c();
                        i6cVar13.id = j5eVar.id.id;
                        return new Pair(i6cVar13, "file_" + j5eVar.id.id);
                    }
                    if (obj2 instanceof nce) {
                        nce nceVar = (nce) obj2;
                        i6c i6cVar14 = new i6c();
                        i6cVar14.id = nceVar.sticker.document.id;
                        return new Pair(i6cVar14, "file_" + nceVar.sticker.document.id);
                    }
                    if (obj2 instanceof a0e) {
                        a0e a0eVar = (a0e) obj2;
                        i6c i6cVar15 = new i6c();
                        i6cVar15.id = a0eVar.id.id;
                        return new Pair(i6cVar15, "file_" + a0eVar.id.id);
                    }
                    if (obj2 instanceof h0e) {
                        abc abcVar = ((h0e) obj2).media;
                        if (abcVar instanceof bbc) {
                            bbc bbcVar = (bbc) abcVar;
                            i6c i6cVar16 = new i6c();
                            i6cVar16.id = bbcVar.id.id;
                            return new Pair(i6cVar16, "file_" + bbcVar.id.id);
                        }
                        if (abcVar instanceof cbc) {
                            cbc cbcVar = (cbc) abcVar;
                            n6c n6cVar11 = new n6c();
                            n6cVar11.id = cbcVar.id.id;
                            return new Pair(n6cVar11, "photo_" + cbcVar.id.id);
                        }
                    } else {
                        if (obj2 instanceof k6c) {
                            k6c k6cVar = (k6c) obj2;
                            return new Pair(k6cVar, "loc_" + k6cVar.local_id + "_" + k6cVar.volume_id);
                        }
                        if (obj2 instanceof i6c) {
                            i6c i6cVar17 = (i6c) obj2;
                            return new Pair(i6cVar17, "file_" + i6cVar17.id);
                        }
                        if (obj2 instanceof n6c) {
                            n6c n6cVar12 = (n6c) obj2;
                            return new Pair(n6cVar12, "photo_" + n6cVar12.id);
                        }
                        if (obj2 instanceof m6c) {
                            m6c m6cVar = (m6c) obj2;
                            return new Pair(m6cVar, "avatar_" + m6cVar.id);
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
    
        if ((r1 instanceof org.telegram.tgnet.TLRPC.TL_inputMediaDocument) != false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0046, code lost:
    
        if ((r1 instanceof org.telegram.tgnet.TLRPC.TL_inputMediaDocument) != false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x005f, code lost:
    
        if ((r1 instanceof org.telegram.tgnet.TLRPC.TL_inputMediaDocument) != false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0078, code lost:
    
        if ((r1 instanceof org.telegram.tgnet.TLRPC.TL_inputMediaDocument) != false) goto L157;
     */
    /* JADX WARN: Removed duplicated region for block: B:157:0x022a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean w(byte[] bArr, h6c h6cVar, h6c h6cVar2, Object... objArr) {
        String str;
        Object obj = objArr[0];
        if (obj instanceof TL_stories.TL_storyItem) {
            ((TL_stories.TL_storyItem) obj).media.document.file_reference = bArr;
            return true;
        }
        if (!(obj instanceof kac)) {
            if (objArr.length >= 2) {
                Object obj2 = objArr[1];
                if (obj2 instanceof TLRPC.TL_messages_sendMedia) {
                    if (((TLRPC.TL_messages_sendMedia) obj2).media instanceof TLRPC.TL_inputMediaPaidMedia) {
                        if (!(obj instanceof TLRPC.TL_inputMediaPhoto)) {
                        }
                    }
                }
            }
            if (objArr.length >= 2) {
                Object obj3 = objArr[1];
                if (obj3 instanceof TLRPC.TL_messages_sendMedia) {
                    if (((TLRPC.TL_messages_sendMedia) obj3).media instanceof TLRPC.TL_inputMediaPoll) {
                        if (!(obj instanceof TLRPC.TL_inputMediaPhoto)) {
                        }
                    }
                }
            }
            if (objArr.length >= 2) {
                Object obj4 = objArr[1];
                if (obj4 instanceof wwd) {
                    if (((wwd) obj4).media instanceof TLRPC.TL_inputMediaPaidMedia) {
                        if (!(obj instanceof TLRPC.TL_inputMediaPhoto)) {
                        }
                    }
                }
            }
            if (objArr.length >= 2) {
                Object obj5 = objArr[1];
                if (obj5 instanceof wwd) {
                    if (((wwd) obj5).media instanceof TLRPC.TL_inputMediaPoll) {
                        if (!(obj instanceof TLRPC.TL_inputMediaPhoto)) {
                        }
                    }
                }
            }
            if (obj instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.InputMedia inputMedia = ((TLRPC.TL_messages_sendMedia) obj).media;
                if (!(inputMedia instanceof TLRPC.TL_inputMediaDocument)) {
                    if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = (TLRPC.TL_inputMediaPhoto) inputMedia;
                        if (!Arrays.equals(tL_inputMediaPhoto.id.file_reference, bArr)) {
                            tL_inputMediaPhoto.id.file_reference = bArr;
                            return true;
                        }
                    }
                    return true;
                }
                TLRPC.TL_inputMediaDocument tL_inputMediaDocument = (TLRPC.TL_inputMediaDocument) inputMedia;
                if (!Arrays.equals(tL_inputMediaDocument.id.file_reference, bArr)) {
                    tL_inputMediaDocument.id.file_reference = bArr;
                    return true;
                }
            } else if (obj instanceof wwd) {
                TLRPC.InputMedia inputMedia2 = ((wwd) obj).media;
                if (!(inputMedia2 instanceof TLRPC.TL_inputMediaDocument)) {
                    if (inputMedia2 instanceof TLRPC.TL_inputMediaPhoto) {
                        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto2 = (TLRPC.TL_inputMediaPhoto) inputMedia2;
                        if (!Arrays.equals(tL_inputMediaPhoto2.id.file_reference, bArr)) {
                            tL_inputMediaPhoto2.id.file_reference = bArr;
                            return true;
                        }
                    }
                    return true;
                }
                TLRPC.TL_inputMediaDocument tL_inputMediaDocument2 = (TLRPC.TL_inputMediaDocument) inputMedia2;
                if (!Arrays.equals(tL_inputMediaDocument2.id.file_reference, bArr)) {
                    tL_inputMediaDocument2.id.file_reference = bArr;
                    return true;
                }
            } else if (obj instanceof xzd) {
                TLRPC.InputMedia inputMedia3 = ((xzd) obj).media;
                if (!(inputMedia3 instanceof TLRPC.TL_inputMediaDocument)) {
                    if (inputMedia3 instanceof TLRPC.TL_inputMediaPhoto) {
                        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto3 = (TLRPC.TL_inputMediaPhoto) inputMedia3;
                        if (!Arrays.equals(tL_inputMediaPhoto3.id.file_reference, bArr)) {
                            tL_inputMediaPhoto3.id.file_reference = bArr;
                            return true;
                        }
                    }
                    return true;
                }
                TLRPC.TL_inputMediaDocument tL_inputMediaDocument3 = (TLRPC.TL_inputMediaDocument) inputMedia3;
                if (!Arrays.equals(tL_inputMediaDocument3.id.file_reference, bArr)) {
                    tL_inputMediaDocument3.id.file_reference = bArr;
                    return true;
                }
            } else if (obj instanceof jyd) {
                TLRPC.InputMedia inputMedia4 = ((jyd) obj).answer.input_media;
                if (!(inputMedia4 instanceof TLRPC.TL_inputMediaDocument)) {
                    if (inputMedia4 instanceof TLRPC.TL_inputMediaPhoto) {
                        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto4 = (TLRPC.TL_inputMediaPhoto) inputMedia4;
                        if (!Arrays.equals(tL_inputMediaPhoto4.id.file_reference, bArr)) {
                            tL_inputMediaPhoto4.id.file_reference = bArr;
                            return true;
                        }
                    }
                    return true;
                }
                TLRPC.TL_inputMediaDocument tL_inputMediaDocument4 = (TLRPC.TL_inputMediaDocument) inputMedia4;
                if (!Arrays.equals(tL_inputMediaDocument4.id.file_reference, bArr)) {
                    tL_inputMediaDocument4.id.file_reference = bArr;
                    return true;
                }
            } else if (obj instanceof i5e) {
                i5e i5eVar = (i5e) obj;
                if (!Arrays.equals(i5eVar.id.file_reference, bArr)) {
                    i5eVar.id.file_reference = bArr;
                    return true;
                }
            } else if (obj instanceof j5e) {
                j5e j5eVar = (j5e) obj;
                if (!Arrays.equals(j5eVar.id.file_reference, bArr)) {
                    j5eVar.id.file_reference = bArr;
                    return true;
                }
            } else if (obj instanceof nce) {
                nce nceVar = (nce) obj;
                if (!Arrays.equals(nceVar.sticker.document.file_reference, bArr)) {
                    nceVar.sticker.document.file_reference = bArr;
                    return true;
                }
            } else if (obj instanceof a0e) {
                a0e a0eVar = (a0e) obj;
                if (!Arrays.equals(a0eVar.id.file_reference, bArr)) {
                    a0eVar.id.file_reference = bArr;
                    return true;
                }
            } else {
                if (!(obj instanceof h0e)) {
                    Object obj6 = objArr[1];
                    if (obj6 instanceof ag4) {
                        ag4 ag4Var = (ag4) obj6;
                        if (h6cVar != null) {
                            if (!Arrays.equals(ag4Var.U.file_reference, h6cVar.file_reference)) {
                                str = z21.a ? Utilities.f(ag4Var.U.file_reference) : null;
                                ag4Var.U = h6cVar;
                                if (z21.a) {
                                    r1 = Utilities.f(h6cVar.file_reference);
                                }
                                if (z21.a) {
                                    ug4.b("debug_loading: from fileref cache updated fileref from " + str + " to " + r1);
                                }
                            }
                        } else if (!Arrays.equals(h6cVar2.file_reference, bArr)) {
                            String f = z21.a ? Utilities.f(ag4Var.U.file_reference) : null;
                            h6c h6cVar3 = ag4Var.U;
                            h6cVar2.file_reference = bArr;
                            h6cVar3.file_reference = bArr;
                            r1 = z21.a ? Utilities.f(bArr) : null;
                            str = f;
                            if (z21.a) {
                            }
                        }
                    }
                    return true;
                }
                abc abcVar = ((h0e) obj).media;
                if (!(abcVar instanceof bbc)) {
                    if (abcVar instanceof cbc) {
                        cbc cbcVar = (cbc) abcVar;
                        if (!Arrays.equals(cbcVar.id.file_reference, bArr)) {
                            cbcVar.id.file_reference = bArr;
                            return true;
                        }
                    }
                    return true;
                }
                bbc bbcVar = (bbc) abcVar;
                if (!Arrays.equals(bbcVar.id.file_reference, bArr)) {
                    bbcVar.id.file_reference = bArr;
                    return true;
                }
            }
        }
        return false;
    }

    public final void a(ArrayList arrayList, TLObject tLObject, TLRPC.TL_error tL_error) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            qh4 qh4Var = (qh4) arrayList.get(i);
            s(qh4Var.a, qh4Var.b, tLObject, tL_error, i == size + (-1), false);
            i++;
        }
        arrayList.clear();
    }

    public final oh4 b(String str) {
        HashMap hashMap = this.c;
        oh4 oh4Var = (oh4) hashMap.get(str);
        if (oh4Var == null || Math.abs(System.currentTimeMillis() - oh4Var.b) < 60000) {
            return oh4Var;
        }
        hashMap.remove(str);
        return null;
    }

    public final byte[] d(bxb bxbVar, h6c h6cVar, boolean[] zArr, h6c[] h6cVarArr) {
        TLRPC.ChatPhoto chatPhoto;
        if (bxbVar == null || (chatPhoto = bxbVar.photo) == null) {
            return null;
        }
        if (!(h6cVar instanceof k6c) && !(h6cVar instanceof m6c)) {
            return null;
        }
        if (h6cVar instanceof m6c) {
            zArr[0] = true;
            if (q(null, bxbVar, false, h6cVar, h6cVarArr, zArr)) {
                return new byte[0];
            }
            return null;
        }
        byte[] h = h(chatPhoto.photo_small, h6cVar, zArr);
        if (q(null, bxbVar, false, h6cVar, h6cVarArr, zArr)) {
            return new byte[0];
        }
        if (h == null) {
            return q(null, bxbVar, true, h6cVar, h6cVarArr, zArr) ? new byte[0] : h(bxbVar.photo.photo_big, h6cVar, zArr);
        }
        return h;
    }

    public final byte[] e(k2d k2dVar, h6c h6cVar, boolean[] zArr, h6c[] h6cVarArr) {
        TLRPC.UserProfilePhoto userProfilePhoto = k2dVar.photo;
        if (userProfilePhoto == null || !(h6cVar instanceof k6c)) {
            return null;
        }
        byte[] h = h(userProfilePhoto.photo_small, h6cVar, zArr);
        if (q(k2dVar, null, false, h6cVar, h6cVarArr, zArr)) {
            return new byte[0];
        }
        if (h == null) {
            return q(k2dVar, null, true, h6cVar, h6cVarArr, zArr) ? new byte[0] : h(k2dVar.photo.photo_big, h6cVar, zArr);
        }
        return h;
    }

    /* JADX WARN: Removed duplicated region for block: B:187:0x02e2 A[LOOP:6: B:181:0x02b4->B:187:0x02e2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x048c A[EDGE_INSN: B:188:0x048c->B:21:0x048c BREAK  A[LOOP:6: B:181:0x02b4->B:187:0x02e2], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair m(h6c h6cVar, String str, TLObject tLObject, Object... objArr) {
        h6c[] h6cVarArr;
        boolean[] zArr;
        byte[] bArr;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.MessageMedia messageMedia2;
        TLRPC.Document document;
        TLRPC.Photo photo;
        TLRPC.Photo photo2;
        byte[] d;
        int i;
        h6c h6cVar2;
        Pair m;
        h6c h6cVar3 = null;
        if ((h6cVar instanceof k6c) || (h6cVar instanceof m6c) || (h6cVar instanceof i6c)) {
            h6cVarArr = new h6c[1];
            zArr = new boolean[1];
        } else {
            h6cVarArr = null;
            zArr = null;
        }
        if (str == null || (m = m(h6cVar, null, tLObject, objArr)) == null) {
            bArr = null;
        } else {
            bArr = (byte[]) m.first;
            Object obj = m.second;
            if (obj != null && h6cVarArr != null) {
                h6cVarArr[0] = (h6c) obj;
            }
        }
        if (tLObject instanceof ifb) {
            TLRPC.MessageMedia messageMedia3 = ((ifb) tLObject).media;
            TLRPC.Document document2 = messageMedia3.document;
            if (document2 != null) {
                bArr = g(document2, messageMedia3.alt_documents, h6cVar, zArr, h6cVarArr);
            } else {
                TLRPC.Photo photo3 = messageMedia3.photo;
                if (photo3 != null) {
                    bArr = i(photo3, h6cVar, zArr, h6cVarArr);
                }
            }
        } else if (tLObject instanceof ifd) {
            ifd ifdVar = (ifd) tLObject;
            if (ifdVar.messages.isEmpty()) {
                boolean z = z21.a;
                ug4.b("empty messages, file ref not found");
            } else {
                int size = ifdVar.messages.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.Message message = ifdVar.messages.get(i2);
                    TLRPC.MessageMedia messageMedia4 = message.media;
                    if (messageMedia4 instanceof TLRPC.TL_messageMediaPaidMedia) {
                        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) messageMedia4;
                        for (0; i < tL_messageMediaPaidMedia.extended_media.size(); i + 1) {
                            whc whcVar = tL_messageMediaPaidMedia.extended_media.get(i);
                            if (whcVar instanceof xhc) {
                                bArr = j(((xhc) whcVar).media, h6cVar, zArr, h6cVarArr);
                            }
                            i = bArr == null ? i + 1 : 0;
                        }
                    } else {
                        qoc qocVar = message.rich_message;
                        if (qocVar != null) {
                            bArr = l(qocVar, h6cVar, zArr, h6cVarArr);
                        } else if (messageMedia4 instanceof TLRPC.TL_messageMediaPoll) {
                            bArr = k((TLRPC.TL_messageMediaPoll) messageMedia4, h6cVar, zArr, h6cVarArr);
                        } else if (messageMedia4 != null) {
                            bArr = j(messageMedia4, h6cVar, zArr, h6cVarArr);
                        } else {
                            aec aecVar = message.action;
                            if ((aecVar instanceof qec) || (aecVar instanceof khc)) {
                                bArr = i(aecVar.photo, h6cVar, zArr, h6cVarArr);
                            }
                        }
                    }
                }
                if (bArr == null) {
                    getMessagesStorage().x1(ifdVar.messages.get(0), ifdVar.users, ifdVar.chats, true);
                    boolean z2 = z21.a;
                    ug4.b("file ref not found in messages, replacing message");
                }
            }
        } else if (tLObject instanceof TLRPC.TL_help_premiumPromo) {
            ArrayList<TLRPC.Document> arrayList = ((TLRPC.TL_help_premiumPromo) tLObject).videos;
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                TLRPC.Document document3 = arrayList.get(i3);
                i3++;
                bArr = g(document3, null, h6cVar, zArr, h6cVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof add) {
            add addVar = (add) tLObject;
            getMediaDataController().A1(addVar.hash, (int) (System.currentTimeMillis() / 1000), addVar.reactions, false);
            ArrayList<lsb> arrayList2 = addVar.reactions;
            int size3 = arrayList2.size();
            int i4 = 0;
            while (i4 < size3) {
                lsb lsbVar = arrayList2.get(i4);
                i4++;
                lsb lsbVar2 = lsbVar;
                byte[] g = g(lsbVar2.static_icon, null, h6cVar, zArr, h6cVarArr);
                if (g != null || (g = g(lsbVar2.appear_animation, null, h6cVar, zArr, h6cVarArr)) != null || (g = g(lsbVar2.select_animation, null, h6cVar, zArr, h6cVarArr)) != null || (g = g(lsbVar2.activate_animation, null, h6cVar, zArr, h6cVarArr)) != null || (g = g(lsbVar2.effect_animation, null, h6cVar, zArr, h6cVarArr)) != null || (g = g(lsbVar2.around_animation, null, h6cVar, zArr, h6cVarArr)) != null) {
                    bArr = g;
                    break;
                }
                bArr = g(lsbVar2.center_icon, null, h6cVar, zArr, h6cVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof pld) {
            pld pldVar = (pld) tLObject;
            getMessagesController().o4(pldVar.users, false);
            getMessagesController().h4(pldVar.chats, false);
            l2d l2dVar = pldVar.full_user;
            wsb wsbVar = l2dVar.bot_info;
            if (wsbVar != null) {
                getMessagesStorage().r2(l2dVar, true);
                if (bArr == null) {
                    bArr = g(wsbVar.description_document, null, h6cVar, zArr, h6cVarArr);
                }
                if (bArr == null) {
                    bArr = i(wsbVar.description_photo, h6cVar, zArr, h6cVarArr);
                }
            }
        } else if (tLObject instanceof dsb) {
            ArrayList<yrb> arrayList3 = ((dsb) tLObject).bot.icons;
            int size4 = arrayList3.size();
            int i5 = 0;
            while (i5 < size4) {
                yrb yrbVar = arrayList3.get(i5);
                i5++;
                bArr = g(yrbVar.icon, null, h6cVar, zArr, h6cVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof ibd) {
            ibd ibdVar = (ibd) tLObject;
            try {
                apa.f1 = ibdVar;
                apa.z();
            } catch (Exception e) {
                ug4.g(e, true);
            }
            try {
                ex7.e().k(ex7.Z4, new Object[0]);
            } catch (Exception e2) {
                ug4.g(e2, true);
            }
            try {
                TLRPC.Document document4 = ibdVar.document;
                if (document4 != null) {
                    bArr = document4.file_reference;
                    i6c i6cVar = new i6c();
                    TLRPC.Document document5 = ibdVar.document;
                    i6cVar.id = document5.id;
                    i6cVar.access_hash = document5.access_hash;
                    i6cVar.file_reference = document5.file_reference;
                    i6cVar.thumb_size = "";
                    h6cVarArr = new h6c[]{i6cVar};
                }
            } catch (Exception e3) {
                ug4.g(e3, true);
                bArr = null;
            }
            if (bArr == null) {
                bArr = g(ibdVar.document, null, h6cVar, zArr, h6cVarArr);
            }
            if (bArr == null) {
                bArr = g(ibdVar.sticker, null, h6cVar, zArr, h6cVarArr);
            }
        } else if (tLObject instanceof ehd) {
            ehd ehdVar = (ehd) tLObject;
            getMessagesController().h4(ehdVar.chats, false);
            getMessagesController().o4(ehdVar.users, false);
            bArr = f(ehdVar.webpage, h6cVar, zArr, h6cVarArr);
        } else if (tLObject instanceof d5d) {
            bArr = f((d5d) tLObject, h6cVar, zArr, h6cVarArr);
        } else if (tLObject instanceof l7d) {
            l7d l7dVar = (l7d) tLObject;
            int size5 = l7dVar.wallpapers.size();
            for (int i6 = 0; i6 < size5; i6++) {
                bArr = g(l7dVar.wallpapers.get(i6).document, null, h6cVar, zArr, h6cVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof q4d) {
            bArr = g(((q4d) tLObject).document, null, h6cVar, zArr, h6cVarArr);
        } else if (tLObject instanceof TLRPC.TL_theme) {
            bArr = g(((TLRPC.TL_theme) tLObject).document, null, h6cVar, zArr, h6cVarArr);
        } else if (tLObject instanceof Vector) {
            Vector vector = (Vector) tLObject;
            if (!vector.objects.isEmpty()) {
                int size6 = vector.objects.size();
                for (int i7 = 0; i7 < size6; i7++) {
                    Object obj2 = vector.objects.get(i7);
                    if (obj2 instanceof pvc) {
                        d = g(((pvc) obj2).document, null, h6cVar, zArr, h6cVarArr);
                    } else if (!(obj2 instanceof k2d)) {
                        if (obj2 instanceof bxb) {
                            d = d((bxb) obj2, h6cVar, zArr, h6cVarArr);
                        }
                        if (bArr == null) {
                            break;
                        }
                    } else {
                        d = e((k2d) obj2, h6cVar, zArr, h6cVarArr);
                    }
                    bArr = d;
                    if (bArr == null) {
                    }
                }
            }
        } else if (tLObject instanceof pdd) {
            pdd pddVar = (pdd) tLObject;
            if (!pddVar.chats.isEmpty()) {
                int size7 = pddVar.chats.size();
                for (int i8 = 0; i8 < size7; i8++) {
                    bArr = d(pddVar.chats.get(i8), h6cVar, zArr, h6cVarArr);
                    if (bArr != null) {
                        break;
                    }
                }
            }
        } else if (tLObject instanceof ggd) {
            ggd ggdVar = (ggd) tLObject;
            int size8 = ggdVar.gifs.size();
            for (int i9 = 0; i9 < size8; i9++) {
                bArr = g(ggdVar.gifs.get(i9), null, h6cVar, zArr, h6cVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof TLRPC.TL_messages_stickerSet) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
            if (bArr == null) {
                int size9 = tL_messages_stickerSet.documents.size();
                for (int i10 = 0; i10 < size9; i10++) {
                    bArr = g(tL_messages_stickerSet.documents.get(i10), null, h6cVar, zArr, h6cVarArr);
                    if (bArr != null) {
                        break;
                    }
                }
            }
        } else if (tLObject instanceof yfd) {
            yfd yfdVar = (yfd) tLObject;
            int size10 = yfdVar.stickers.size();
            for (int i11 = 0; i11 < size10; i11++) {
                bArr = g(yfdVar.stickers.get(i11), null, h6cVar, zArr, h6cVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof ped) {
            ped pedVar = (ped) tLObject;
            int size11 = pedVar.stickers.size();
            for (int i12 = 0; i12 < size11; i12++) {
                bArr = g(pedVar.stickers.get(i12), null, h6cVar, zArr, h6cVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof qjd) {
            qjd qjdVar = (qjd) tLObject;
            int size12 = qjdVar.photos.size();
            for (int i13 = 0; i13 < size12; i13++) {
                bArr = i(qjdVar.photos.get(i13), h6cVar, zArr, h6cVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof okd) {
            okd okdVar = (okd) tLObject;
            if (okdVar.stories.isEmpty() || (messageMedia = (storyItem = okdVar.stories.get(0)).media) == null) {
                storyItem = null;
            } else {
                if (bArr == null && (photo2 = messageMedia.photo) != null) {
                    bArr = i(photo2, h6cVar, zArr, h6cVarArr);
                }
                if (bArr == null && (photo = storyItem.media.video_cover) != null) {
                    bArr = i(photo, h6cVar, zArr, h6cVarArr);
                }
                if (bArr == null && (document = (messageMedia2 = storyItem.media).document) != null) {
                    bArr = g(document, messageMedia2.alt_documents, h6cVar, zArr, h6cVarArr);
                }
            }
            Object obj3 = objArr[1];
            if (obj3 instanceof ag4) {
                Object obj4 = ((ag4) obj3).o0;
                if (obj4 instanceof TL_stories.StoryItem) {
                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) obj4;
                    if (storyItem == null) {
                        e1d e1dVar = new e1d();
                        e1dVar.peer = getMessagesController().C1(storyItem2.dialogId);
                        TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                        e1dVar.story = tL_storyItemDeleted;
                        tL_storyItemDeleted.id = storyItem2.id;
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(e1dVar);
                        getMessagesController().c4(arrayList4, null, null, false, 0);
                    } else {
                        k2d b2 = getMessagesController().b2(Long.valueOf(storyItem2.dialogId));
                        if (b2 != null && b2.contact) {
                            mk7.w1(this.currentAccount).S1().k.k(storyItem2.dialogId, storyItem);
                        }
                    }
                    if (storyItem != null && bArr == null) {
                        e1d e1dVar2 = new e1d();
                        e1dVar2.peer = mk7.w1(this.currentAccount).C1(storyItem2.dialogId);
                        e1dVar2.story = storyItem;
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(e1dVar2);
                        mk7.w1(this.currentAccount).c4(arrayList5, null, null, false, 0);
                    }
                }
            }
        }
        if (bArr == null) {
            return null;
        }
        if (h6cVarArr != null && (h6cVar2 = h6cVarArr[0]) != null) {
            h6cVar3 = h6cVar2;
        }
        return new Pair(bArr, h6cVar3);
    }

    public final boolean q(k2d k2dVar, bxb bxbVar, boolean z, h6c h6cVar, h6c[] h6cVarArr, boolean[] zArr) {
        g8c m8cVar;
        g8c g8cVar;
        if (zArr == null || !zArr[0]) {
            return false;
        }
        m6c m6cVar = new m6c();
        long j = h6cVar.volume_id;
        m6cVar.id = j;
        m6cVar.volume_id = j;
        m6cVar.local_id = h6cVar.local_id;
        m6cVar.big = z;
        if (k2dVar == null) {
            if (!qe2.T(bxbVar)) {
                m8cVar = new m8c();
                m8cVar.chat_id = bxbVar.id;
            } else if (bxbVar.access_hash != 0 || bxbVar.fromMessageDialogId == 0 || bxbVar.fromMessageId == 0) {
                m8cVar = new i8c();
                m8cVar.channel_id = bxbVar.id;
                m8cVar.access_hash = bxbVar.access_hash;
            } else {
                j8c j8cVar = new j8c();
                j8cVar.channel_id = bxbVar.id;
                j8cVar.peer = getMessagesController().n1(bxbVar.fromMessageDialogId);
                j8cVar.msg_id = bxbVar.fromMessageId;
                m8cVar = j8cVar;
            }
            m6cVar.photo_id = bxbVar.photo.photo_id;
            g8cVar = m8cVar;
        } else if (k2dVar.access_hash != 0 || k2dVar.fromMessageId == 0 || k2dVar.fromMessageDialogId == 0) {
            g8cVar = new q8c();
            g8cVar.user_id = k2dVar.id;
            g8cVar.access_hash = k2dVar.access_hash;
            m6cVar.photo_id = k2dVar.photo.photo_id;
        } else {
            g8cVar = new r8c();
            g8cVar.user_id = k2dVar.id;
            g8cVar.peer = getMessagesController().n1(k2dVar.fromMessageDialogId);
            g8cVar.msg_id = k2dVar.fromMessageId;
            m6cVar.photo_id = k2dVar.photo.photo_id;
        }
        m6cVar.peer = g8cVar;
        h6cVarArr[0] = m6cVar;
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
    public final boolean s(String str, String str2, TLObject tLObject, TLRPC.TL_error tL_error, boolean z, boolean z2) {
        String str3;
        String str4;
        TLRPC.TL_error tL_error2;
        boolean z3;
        ArrayList arrayList;
        boolean[] zArr;
        boolean z4;
        boolean[] zArr2;
        ArrayList arrayList2;
        int i;
        boolean z5;
        int i2;
        TL_stories.StoryItem storyItem;
        TL_stories.StoryItem storyItem2;
        boolean z6;
        Object obj;
        ph4 ph4Var;
        HashMap hashMap;
        TLRPC.MessageMedia messageMedia;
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
        boolean z7 = tLObject instanceof TLRPC.TL_help_premiumPromo;
        if (z7) {
            str4 = "premium_promo";
        } else if (tLObject instanceof l7d) {
            str4 = "wallpaper";
        } else if (tLObject instanceof ggd) {
            str4 = "gif";
        } else if (tLObject instanceof yfd) {
            str4 = "recent";
        } else if (tLObject instanceof ped) {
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
                        ph4 ph4Var2 = (ph4) arrayList4.get(i10);
                        if (ph4Var2.d) {
                            i8 = size;
                            i9 = i10;
                        } else {
                            i8 = size;
                            i9 = i10;
                            if (s(ph4Var2.c, null, tLObject, tL_error, z && !z3, z2)) {
                                z3 = true;
                            }
                        }
                        i10 = i9 + 1;
                        size = i8;
                    }
                    tL_error2 = tL_error;
                    if (z3 && ((oh4) hashMap2.get(str3)) == null) {
                        oh4 oh4Var = new oh4();
                        oh4Var.a = tLObject;
                        oh4Var.b = System.currentTimeMillis();
                        hashMap2.put(str3, oh4Var);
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
                    h6c[] h6cVarArr = null;
                    byte[] bArr = null;
                    while (i11 < size2) {
                        ph4 ph4Var3 = (ph4) arrayList.get(i11);
                        if (ph4Var3.d) {
                            arrayList2 = arrayList;
                            i = size2;
                            z5 = z7;
                            hashMap = hashMap2;
                            z6 = r12;
                            i2 = i11;
                        } else {
                            if (tL_error2 == null || !z21.a) {
                                zArr = zArr3;
                            } else {
                                Object[] objArr = ph4Var3.b;
                                zArr = zArr3;
                                if (objArr.length > r12) {
                                    Object obj2 = objArr[r12];
                                    if (obj2 instanceof ag4) {
                                        ug4.d("debug_loading: " + ((ag4) obj2).I0.getName() + " can't update file reference: " + tL_error2.code + " " + tL_error2.text);
                                    }
                                }
                            }
                            h6c h6cVar = ph4Var3.a;
                            if ((h6cVar instanceof k6c) || (h6cVar instanceof m6c) || (h6cVar instanceof i6c)) {
                                z4 = true;
                                h6cVarArr = new h6c[1];
                                zArr2 = new boolean[1];
                            } else {
                                zArr2 = zArr;
                                z4 = true;
                            }
                            ph4Var3.d = z4;
                            if (tLObject instanceof ifb) {
                                TLRPC.MessageMedia messageMedia2 = ((ifb) tLObject).media;
                                arrayList2 = arrayList;
                                TLRPC.Document document3 = messageMedia2.document;
                                if (document3 != null) {
                                    bArr = g(document3, messageMedia2.alt_documents, h6cVar, zArr2, h6cVarArr);
                                } else {
                                    TLRPC.Photo photo3 = messageMedia2.photo;
                                    if (photo3 != null) {
                                        bArr = i(photo3, h6cVar, zArr2, h6cVarArr);
                                    }
                                }
                                i = size2;
                                ph4Var = ph4Var3;
                                z5 = z7;
                            } else {
                                arrayList2 = arrayList;
                                if (tLObject instanceof ifd) {
                                    ifd ifdVar = (ifd) tLObject;
                                    if (ifdVar.messages.isEmpty()) {
                                        i = size2;
                                        z5 = z7;
                                        boolean z8 = z21.a;
                                        ug4.b("empty messages, file ref not found");
                                    } else {
                                        int size3 = ifdVar.messages.size();
                                        int i12 = 0;
                                        while (true) {
                                            if (i12 >= size3) {
                                                i = size2;
                                                z5 = z7;
                                                i5 = 0;
                                                break;
                                            }
                                            int i13 = size3;
                                            TLRPC.Message message = ifdVar.messages.get(i12);
                                            TLRPC.MessageMedia messageMedia3 = message.media;
                                            i = size2;
                                            if (messageMedia3 instanceof TLRPC.TL_messageMediaPaidMedia) {
                                                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) messageMedia3;
                                                z5 = z7;
                                                int i14 = 0;
                                                while (i14 < tL_messageMediaPaidMedia.extended_media.size()) {
                                                    whc whcVar = tL_messageMediaPaidMedia.extended_media.get(i14);
                                                    TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = tL_messageMediaPaidMedia;
                                                    if (whcVar instanceof xhc) {
                                                        bArr = j(((xhc) whcVar).media, ph4Var3.a, zArr2, h6cVarArr);
                                                    }
                                                    if (bArr != null) {
                                                        break;
                                                    }
                                                    i14++;
                                                    tL_messageMediaPaidMedia = tL_messageMediaPaidMedia2;
                                                }
                                            } else {
                                                z5 = z7;
                                                qoc qocVar = message.rich_message;
                                                if (qocVar != null) {
                                                    i6 = l(qocVar, ph4Var3.a, zArr2, h6cVarArr);
                                                } else if (messageMedia3 instanceof TLRPC.TL_messageMediaPoll) {
                                                    i6 = k((TLRPC.TL_messageMediaPoll) messageMedia3, ph4Var3.a, zArr2, h6cVarArr);
                                                } else if (messageMedia3 != null) {
                                                    i6 = j(messageMedia3, ph4Var3.a, zArr2, h6cVarArr);
                                                } else {
                                                    aec aecVar = message.action;
                                                    if ((aecVar instanceof qec) || (aecVar instanceof khc)) {
                                                        i6 = i(aecVar.photo, ph4Var3.a, zArr2, h6cVarArr);
                                                    }
                                                }
                                                bArr = i6;
                                            }
                                            if (bArr != null) {
                                                if (z) {
                                                    i7 = 0;
                                                    getMessagesStorage().x1(message, ifdVar.users, ifdVar.chats, false);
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
                                            getMessagesStorage().x1(ifdVar.messages.get(i5), ifdVar.users, ifdVar.chats, true);
                                            boolean z9 = z21.a;
                                            ug4.b("file ref not found in messages, replacing message");
                                        }
                                    }
                                } else {
                                    i = size2;
                                    z5 = z7;
                                    if (z5) {
                                        ArrayList<TLRPC.Document> arrayList5 = ((TLRPC.TL_help_premiumPromo) tLObject).videos;
                                        int size4 = arrayList5.size();
                                        int i15 = 0;
                                        while (i15 < size4) {
                                            TLRPC.Document document4 = arrayList5.get(i15);
                                            i15++;
                                            bArr = g(document4, null, ph4Var3.a, zArr2, h6cVarArr);
                                            if (bArr != null) {
                                                break;
                                            }
                                        }
                                    } else {
                                        long j2 = 1000;
                                        if (tLObject instanceof add) {
                                            add addVar = (add) tLObject;
                                            getMediaDataController().A1(addVar.hash, (int) (System.currentTimeMillis() / 1000), addVar.reactions, false);
                                            ArrayList<lsb> arrayList6 = addVar.reactions;
                                            int size5 = arrayList6.size();
                                            int i16 = 0;
                                            while (i16 < size5) {
                                                lsb lsbVar = arrayList6.get(i16);
                                                i16++;
                                                lsb lsbVar2 = lsbVar;
                                                byte[] g2 = g(lsbVar2.static_icon, null, ph4Var3.a, zArr2, h6cVarArr);
                                                if (g2 != null || (g2 = g(lsbVar2.appear_animation, null, ph4Var3.a, zArr2, h6cVarArr)) != null || (g2 = g(lsbVar2.select_animation, null, ph4Var3.a, zArr2, h6cVarArr)) != null || (g2 = g(lsbVar2.activate_animation, null, ph4Var3.a, zArr2, h6cVarArr)) != null || (g2 = g(lsbVar2.effect_animation, null, ph4Var3.a, zArr2, h6cVarArr)) != null || (g2 = g(lsbVar2.around_animation, null, ph4Var3.a, zArr2, h6cVarArr)) != null) {
                                                    bArr = g2;
                                                    break;
                                                }
                                                byte[] g3 = g(lsbVar2.center_icon, null, ph4Var3.a, zArr2, h6cVarArr);
                                                bArr = g3;
                                                if (g3 != null) {
                                                    break;
                                                }
                                            }
                                        } else if (tLObject instanceof pld) {
                                            pld pldVar = (pld) tLObject;
                                            getMessagesController().o4(pldVar.users, false);
                                            getMessagesController().h4(pldVar.chats, false);
                                            l2d l2dVar = pldVar.full_user;
                                            wsb wsbVar = l2dVar.bot_info;
                                            if (wsbVar != null) {
                                                getMessagesStorage().r2(l2dVar, true);
                                                bArr = g(wsbVar.description_document, null, ph4Var3.a, zArr2, h6cVarArr);
                                                if (bArr != null) {
                                                    i2 = i11;
                                                    hashMap = hashMap2;
                                                    zArr3 = zArr2;
                                                    z6 = true;
                                                } else {
                                                    bArr = i(wsbVar.description_photo, ph4Var3.a, zArr2, h6cVarArr);
                                                }
                                            }
                                        } else {
                                            if (tLObject instanceof dsb) {
                                                wrb wrbVar = ((dsb) tLObject).bot;
                                                ArrayList<yrb> arrayList7 = wrbVar.icons;
                                                int size6 = arrayList7.size();
                                                int i17 = 0;
                                                while (true) {
                                                    if (i17 >= size6) {
                                                        j = j2;
                                                        break;
                                                    }
                                                    yrb yrbVar = arrayList7.get(i17);
                                                    i17++;
                                                    j = j2;
                                                    bArr = g(yrbVar.icon, null, ph4Var3.a, zArr2, h6cVarArr);
                                                    if (bArr != null) {
                                                        break;
                                                    }
                                                    j2 = j;
                                                }
                                                if (z) {
                                                    esb esbVar = getMediaDataController().b;
                                                    ArrayList<wrb> arrayList8 = new ArrayList<>(esbVar.bots);
                                                    int i18 = 0;
                                                    while (true) {
                                                        if (i18 >= arrayList8.size()) {
                                                            i2 = i11;
                                                            break;
                                                        }
                                                        i2 = i11;
                                                        if (arrayList8.get(i18).bot_id == wrbVar.bot_id) {
                                                            arrayList8.set(i18, wrbVar);
                                                            break;
                                                        }
                                                        i18++;
                                                        i11 = i2;
                                                    }
                                                    esbVar.bots = arrayList8;
                                                    getMediaDataController().y1(esbVar, esbVar.hash, (int) (System.currentTimeMillis() / j), false);
                                                } else {
                                                    i2 = i11;
                                                }
                                            } else {
                                                i2 = i11;
                                                if (tLObject instanceof ibd) {
                                                    ibd ibdVar = (ibd) tLObject;
                                                    try {
                                                        apa.f1 = ibdVar;
                                                        apa.z();
                                                    } catch (Exception e) {
                                                        ug4.g(e, true);
                                                    }
                                                    try {
                                                        ex7.e().k(ex7.Z4, new Object[0]);
                                                    } catch (Exception e2) {
                                                        ug4.g(e2, true);
                                                    }
                                                    try {
                                                        TLRPC.Document document5 = ibdVar.document;
                                                        if (document5 != null) {
                                                            bArr = document5.file_reference;
                                                            i6c i6cVar = new i6c();
                                                            TLRPC.Document document6 = ibdVar.document;
                                                            i6cVar.id = document6.id;
                                                            i6cVar.access_hash = document6.access_hash;
                                                            i6cVar.file_reference = document6.file_reference;
                                                            i6cVar.thumb_size = "";
                                                            h6cVarArr = new h6c[]{i6cVar};
                                                        }
                                                    } catch (Exception e3) {
                                                        ug4.g(e3, true);
                                                        bArr = null;
                                                    }
                                                    if (bArr == null) {
                                                        arrayList3 = null;
                                                        bArr = g(ibdVar.document, null, ph4Var3.a, zArr2, h6cVarArr);
                                                    } else {
                                                        arrayList3 = null;
                                                    }
                                                    if (bArr == null) {
                                                        g = g(ibdVar.sticker, arrayList3, ph4Var3.a, zArr2, h6cVarArr);
                                                        bArr = g;
                                                    }
                                                } else if (tLObject instanceof ehd) {
                                                    ehd ehdVar = (ehd) tLObject;
                                                    getMessagesController().h4(ehdVar.chats, false);
                                                    getMessagesController().o4(ehdVar.users, false);
                                                    bArr = f(ehdVar.webpage, ph4Var3.a, zArr2, h6cVarArr);
                                                } else if (tLObject instanceof d5d) {
                                                    bArr = f((d5d) tLObject, h6cVar, zArr2, h6cVarArr);
                                                } else if (tLObject instanceof l7d) {
                                                    l7d l7dVar = (l7d) tLObject;
                                                    int size7 = l7dVar.wallpapers.size();
                                                    int i19 = 0;
                                                    while (true) {
                                                        if (i19 >= size7) {
                                                            break;
                                                        }
                                                        byte[] g4 = g(l7dVar.wallpapers.get(i19).document, null, ph4Var3.a, zArr2, h6cVarArr);
                                                        if (g4 != null) {
                                                            bArr = g4;
                                                            break;
                                                        }
                                                        i19++;
                                                        bArr = g4;
                                                    }
                                                    if (bArr != null && z) {
                                                        getMessagesStorage().v1(1, l7dVar.wallpapers);
                                                    }
                                                } else {
                                                    if (tLObject instanceof q4d) {
                                                        q4d q4dVar = (q4d) tLObject;
                                                        g = g(q4dVar.document, null, h6cVar, zArr2, h6cVarArr);
                                                        if (g != null && z) {
                                                            ArrayList arrayList9 = new ArrayList();
                                                            arrayList9.add(q4dVar);
                                                            getMessagesStorage().v1(0, arrayList9);
                                                        }
                                                    } else if (tLObject instanceof TLRPC.TL_theme) {
                                                        TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) tLObject;
                                                        g = g(tL_theme.document, null, h6cVar, zArr2, h6cVarArr);
                                                        if (g != null && z) {
                                                            nm.h3(new xy3((Object) tL_theme, (byte) 26));
                                                        }
                                                    } else if (tLObject instanceof Vector) {
                                                        Vector vector = (Vector) tLObject;
                                                        if (!vector.objects.isEmpty()) {
                                                            int size8 = vector.objects.size();
                                                            int i20 = 0;
                                                            while (i20 < size8) {
                                                                Object obj3 = vector.objects.get(i20);
                                                                if (obj3 instanceof pvc) {
                                                                    i3 = size8;
                                                                    i4 = i20;
                                                                    bArr = g(((pvc) obj3).document, null, ph4Var3.a, zArr2, h6cVarArr);
                                                                } else if (obj3 instanceof k2d) {
                                                                    k2d k2dVar = (k2d) obj3;
                                                                    byte[] e4 = e(k2dVar, ph4Var3.a, zArr2, h6cVarArr);
                                                                    if (!z || e4 == null) {
                                                                        i3 = size8;
                                                                        i4 = i20;
                                                                    } else {
                                                                        ArrayList arrayList10 = new ArrayList();
                                                                        arrayList10.add(k2dVar);
                                                                        i3 = size8;
                                                                        i4 = i20;
                                                                        getMessagesStorage().s1(arrayList10, null, true, true);
                                                                        nm.h3(new c04(this, k2dVar, (byte) 27));
                                                                    }
                                                                    bArr = e4;
                                                                } else {
                                                                    i3 = size8;
                                                                    i4 = i20;
                                                                    if (obj3 instanceof bxb) {
                                                                        final bxb bxbVar = (bxb) obj3;
                                                                        byte[] d = d(bxbVar, ph4Var3.a, zArr2, h6cVarArr);
                                                                        if (z && d != null) {
                                                                            ArrayList arrayList11 = new ArrayList();
                                                                            arrayList11.add(bxbVar);
                                                                            getMessagesStorage().s1(null, arrayList11, true, true);
                                                                            final byte b = 0;
                                                                            nm.h3(new Runnable(this) { // from class: ih4
                                                                                public final /* synthetic */ rh4 b;

                                                                                {
                                                                                    this.b = this;
                                                                                }

                                                                                @Override // java.lang.Runnable
                                                                                public final void run() {
                                                                                    byte b2 = b;
                                                                                    bxb bxbVar2 = bxbVar;
                                                                                    rh4 rh4Var = this.b;
                                                                                    switch (b2) {
                                                                                        case 0:
                                                                                            rh4Var.getMessagesController().f4(bxbVar2, false);
                                                                                            break;
                                                                                        default:
                                                                                            rh4Var.getMessagesController().f4(bxbVar2, false);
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
                                                    } else if (tLObject instanceof pdd) {
                                                        pdd pddVar = (pdd) tLObject;
                                                        if (!pddVar.chats.isEmpty()) {
                                                            int size9 = pddVar.chats.size();
                                                            int i21 = 0;
                                                            while (true) {
                                                                if (i21 >= size9) {
                                                                    break;
                                                                }
                                                                final bxb bxbVar2 = pddVar.chats.get(i21);
                                                                bArr = d(bxbVar2, ph4Var3.a, zArr2, h6cVarArr);
                                                                if (bArr == null) {
                                                                    i21++;
                                                                } else if (z) {
                                                                    ArrayList arrayList12 = new ArrayList();
                                                                    arrayList12.add(bxbVar2);
                                                                    final byte b2 = 1;
                                                                    getMessagesStorage().s1(null, arrayList12, true, true);
                                                                    nm.h3(new Runnable(this) { // from class: ih4
                                                                        public final /* synthetic */ rh4 b;

                                                                        {
                                                                            this.b = this;
                                                                        }

                                                                        @Override // java.lang.Runnable
                                                                        public final void run() {
                                                                            byte b22 = b2;
                                                                            bxb bxbVar22 = bxbVar2;
                                                                            rh4 rh4Var = this.b;
                                                                            switch (b22) {
                                                                                case 0:
                                                                                    rh4Var.getMessagesController().f4(bxbVar22, false);
                                                                                    break;
                                                                                default:
                                                                                    rh4Var.getMessagesController().f4(bxbVar22, false);
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                }
                                                            }
                                                        }
                                                    } else if (tLObject instanceof ggd) {
                                                        ggd ggdVar = (ggd) tLObject;
                                                        int size10 = ggdVar.gifs.size();
                                                        int i22 = 0;
                                                        while (true) {
                                                            if (i22 >= size10) {
                                                                break;
                                                            }
                                                            byte[] g5 = g(ggdVar.gifs.get(i22), null, ph4Var3.a, zArr2, h6cVarArr);
                                                            if (g5 != null) {
                                                                bArr = g5;
                                                                break;
                                                            }
                                                            i22++;
                                                            bArr = g5;
                                                        }
                                                        if (z) {
                                                            getMediaDataController().B1(0, ggdVar.gifs, true, 0, true);
                                                        }
                                                    } else if (tLObject instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
                                                        if (bArr == null) {
                                                            int size11 = tL_messages_stickerSet.documents.size();
                                                            int i23 = 0;
                                                            while (true) {
                                                                if (i23 >= size11) {
                                                                    break;
                                                                }
                                                                byte[] g6 = g(tL_messages_stickerSet.documents.get(i23), null, ph4Var3.a, zArr2, h6cVarArr);
                                                                if (g6 != null) {
                                                                    bArr = g6;
                                                                    break;
                                                                }
                                                                i23++;
                                                                bArr = g6;
                                                            }
                                                        }
                                                        if (z) {
                                                            nm.h3(new c04(this, tL_messages_stickerSet, (byte) 28));
                                                        }
                                                    } else if (tLObject instanceof yfd) {
                                                        yfd yfdVar = (yfd) tLObject;
                                                        int size12 = yfdVar.stickers.size();
                                                        int i24 = 0;
                                                        while (true) {
                                                            if (i24 >= size12) {
                                                                break;
                                                            }
                                                            byte[] g7 = g(yfdVar.stickers.get(i24), null, ph4Var3.a, zArr2, h6cVarArr);
                                                            if (g7 != null) {
                                                                bArr = g7;
                                                                break;
                                                            }
                                                            i24++;
                                                            bArr = g7;
                                                        }
                                                        if (z) {
                                                            getMediaDataController().B1(0, yfdVar.stickers, false, 0, true);
                                                        }
                                                    } else if (tLObject instanceof ped) {
                                                        ped pedVar = (ped) tLObject;
                                                        int size13 = pedVar.stickers.size();
                                                        int i25 = 0;
                                                        while (true) {
                                                            if (i25 >= size13) {
                                                                break;
                                                            }
                                                            byte[] g8 = g(pedVar.stickers.get(i25), null, ph4Var3.a, zArr2, h6cVarArr);
                                                            if (g8 != null) {
                                                                bArr = g8;
                                                                break;
                                                            }
                                                            i25++;
                                                            bArr = g8;
                                                        }
                                                        if (z) {
                                                            getMediaDataController().B1(2, pedVar.stickers, false, 0, true);
                                                        }
                                                    } else if (tLObject instanceof qjd) {
                                                        qjd qjdVar = (qjd) tLObject;
                                                        int size14 = qjdVar.photos.size();
                                                        for (int i26 = 0; i26 < size14; i26++) {
                                                            bArr = i(qjdVar.photos.get(i26), ph4Var3.a, zArr2, h6cVarArr);
                                                            if (bArr != null) {
                                                                break;
                                                            }
                                                        }
                                                    } else if (tLObject instanceof okd) {
                                                        okd okdVar = (okd) tLObject;
                                                        if (okdVar.stories.isEmpty()) {
                                                            storyItem = null;
                                                        } else {
                                                            storyItem2 = okdVar.stories.get(0);
                                                            if (bArr != null || (document2 = storyItem2.music) == null) {
                                                                storyItem = null;
                                                            } else {
                                                                storyItem = null;
                                                                bArr = g(document2, null, ph4Var3.a, zArr2, h6cVarArr);
                                                            }
                                                            TLRPC.MessageMedia messageMedia4 = storyItem2.media;
                                                            if (messageMedia4 != null) {
                                                                if (bArr == null && (photo2 = messageMedia4.photo) != null) {
                                                                    bArr = i(photo2, ph4Var3.a, zArr2, h6cVarArr);
                                                                }
                                                                if (bArr == null && (photo = storyItem2.media.video_cover) != null) {
                                                                    bArr = i(photo, ph4Var3.a, zArr2, h6cVarArr);
                                                                }
                                                                if (bArr == null && (document = (messageMedia = storyItem2.media).document) != null) {
                                                                    bArr = g(document, messageMedia.alt_documents, ph4Var3.a, zArr2, h6cVarArr);
                                                                }
                                                                z6 = true;
                                                                obj = ph4Var3.b[1];
                                                                if (obj instanceof ag4) {
                                                                    Object obj4 = ((ag4) obj).o0;
                                                                    if (obj4 instanceof TL_stories.StoryItem) {
                                                                        TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) obj4;
                                                                        if (storyItem2 == null) {
                                                                            e1d e1dVar = new e1d();
                                                                            ph4Var = ph4Var3;
                                                                            e1dVar.peer = getMessagesController().C1(storyItem3.dialogId);
                                                                            TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                                                            e1dVar.story = tL_storyItemDeleted;
                                                                            tL_storyItemDeleted.id = storyItem3.id;
                                                                            ArrayList arrayList13 = new ArrayList();
                                                                            arrayList13.add(e1dVar);
                                                                            getMessagesController().c4(arrayList13, null, null, false, 0);
                                                                        } else {
                                                                            ph4Var = ph4Var3;
                                                                            k2d b22 = getMessagesController().b2(Long.valueOf(storyItem3.dialogId));
                                                                            if (b22 != null && b22.contact) {
                                                                                mk7.w1(this.currentAccount).S1().k.k(storyItem3.dialogId, storyItem2);
                                                                            }
                                                                        }
                                                                        if (storyItem2 != null && bArr == null) {
                                                                            e1d e1dVar2 = new e1d();
                                                                            hashMap = hashMap2;
                                                                            e1dVar2.peer = mk7.w1(this.currentAccount).C1(storyItem3.dialogId);
                                                                            e1dVar2.story = storyItem2;
                                                                            ArrayList arrayList14 = new ArrayList();
                                                                            arrayList14.add(e1dVar2);
                                                                            mk7.w1(this.currentAccount).c4(arrayList14, null, null, false, 0);
                                                                            if (bArr != null) {
                                                                                v(ph4Var.b);
                                                                            } else if (t(ph4Var, bArr, h6cVarArr != null ? h6cVarArr[0] : null, z2)) {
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
                                                                ph4Var = ph4Var3;
                                                                hashMap = hashMap2;
                                                                if (bArr != null) {
                                                                }
                                                                zArr3 = zArr2;
                                                            }
                                                        }
                                                        storyItem2 = storyItem;
                                                        z6 = true;
                                                        obj = ph4Var3.b[1];
                                                        if (obj instanceof ag4) {
                                                        }
                                                        ph4Var = ph4Var3;
                                                        hashMap = hashMap2;
                                                        if (bArr != null) {
                                                        }
                                                        zArr3 = zArr2;
                                                    }
                                                    bArr = g;
                                                }
                                            }
                                            ph4Var = ph4Var3;
                                            hashMap = hashMap2;
                                            z6 = true;
                                            if (bArr != null) {
                                            }
                                            zArr3 = zArr2;
                                        }
                                    }
                                }
                                ph4Var = ph4Var3;
                            }
                            i2 = i11;
                            hashMap = hashMap2;
                            z6 = true;
                            if (bArr != null) {
                            }
                            zArr3 = zArr2;
                        }
                        i11 = i2 + 1;
                        tL_error2 = tL_error;
                        hashMap2 = hashMap;
                        arrayList = arrayList2;
                        r12 = z6;
                        size2 = i;
                        z7 = z5;
                    }
                    HashMap hashMap5 = hashMap2;
                    hashMap4.remove(str);
                    if (z3 && ((oh4) hashMap5.get(str)) == null) {
                        oh4 oh4Var2 = new oh4();
                        oh4Var2.a = tLObject;
                        oh4Var2.b = System.currentTimeMillis();
                        hashMap5.put(str, oh4Var2);
                    }
                    return z3;
                }
            }
            tL_error2 = tL_error;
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
        tL_error2 = tL_error;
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
    public final boolean t(final ph4 ph4Var, byte[] bArr, h6c h6cVar, boolean z) {
        Object[] objArr;
        String str;
        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto;
        int indexOf;
        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto2;
        int indexOf2;
        int indexOf3;
        boolean z2 = z21.a;
        StringBuilder sb = new StringBuilder("fileref updated for ");
        final byte b = 0;
        sb.append(ph4Var.b[0]);
        sb.append(" ");
        y69.r(ph4Var.c, sb);
        Object[] objArr2 = ph4Var.b;
        Object obj = objArr2[0];
        final byte b2 = 1;
        if (obj instanceof TL_stories.TL_storyItem) {
            ((TL_stories.TL_storyItem) obj).media.document.file_reference = bArr;
            return true;
        }
        boolean z3 = obj instanceof kac;
        final byte b3 = 3;
        HashMap hashMap = this.d;
        if (z3) {
            v5e v5eVar = (v5e) objArr2[1];
            Object[] objArr3 = (Object[]) hashMap.get(v5eVar);
            if (objArr3 != null) {
                kac kacVar = (kac) ph4Var.b[0];
                TLRPC.InputMedia inputMedia = kacVar.media;
                if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument = (TLRPC.TL_inputMediaDocument) inputMedia;
                    if (!z || !Arrays.equals(tL_inputMediaDocument.id.file_reference, bArr)) {
                        tL_inputMediaDocument.id.file_reference = bArr;
                        indexOf3 = v5eVar.multi_media.indexOf(kacVar);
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
                                hashMap.remove(v5eVar);
                                nm.h3(new jh4(this, v5eVar, objArr3, b));
                                return true;
                            }
                        }
                    }
                    return false;
                }
                if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                    TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto3 = (TLRPC.TL_inputMediaPhoto) inputMedia;
                    if (!z || !Arrays.equals(tL_inputMediaPhoto3.id.file_reference, bArr)) {
                        tL_inputMediaPhoto3.id.file_reference = bArr;
                    }
                    return false;
                }
                indexOf3 = v5eVar.multi_media.indexOf(kacVar);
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
                if ((tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaPaidMedia) && ((obj instanceof TLRPC.TL_inputMediaPhoto) || (obj instanceof TLRPC.TL_inputMediaDocument))) {
                    Object[] objArr4 = (Object[]) hashMap.get(tL_messages_sendMedia);
                    if (objArr4 != null) {
                        Object obj3 = ph4Var.b[0];
                        if (obj3 instanceof TLRPC.TL_inputMediaDocument) {
                            TLRPC.TL_inputMediaDocument tL_inputMediaDocument2 = (TLRPC.TL_inputMediaDocument) obj3;
                            if (!z || !Arrays.equals(tL_inputMediaDocument2.id.file_reference, bArr)) {
                                tL_inputMediaDocument2.id.file_reference = bArr;
                                tL_inputMediaPhoto2 = tL_inputMediaDocument2;
                                indexOf2 = ((TLRPC.TL_inputMediaPaidMedia) tL_messages_sendMedia.media).extended_media.indexOf(tL_inputMediaPhoto2);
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
                                        nm.h3(new kh4(this, tL_messages_sendMedia, objArr4, b));
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                        if (obj3 instanceof TLRPC.TL_inputMediaPhoto) {
                            TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto4 = (TLRPC.TL_inputMediaPhoto) obj3;
                            if (!z || !Arrays.equals(tL_inputMediaPhoto4.id.file_reference, bArr)) {
                                tL_inputMediaPhoto4.id.file_reference = bArr;
                                tL_inputMediaPhoto2 = tL_inputMediaPhoto4;
                            }
                            return false;
                        }
                        tL_inputMediaPhoto2 = null;
                        indexOf2 = ((TLRPC.TL_inputMediaPaidMedia) tL_messages_sendMedia.media).extended_media.indexOf(tL_inputMediaPhoto2);
                        if (indexOf2 >= 0) {
                        }
                    }
                    return true;
                }
            }
        }
        if (objArr2.length >= 2) {
            Object obj4 = objArr2[1];
            if (obj4 instanceof wwd) {
                wwd wwdVar = (wwd) obj4;
                if ((wwdVar.media instanceof TLRPC.TL_inputMediaPaidMedia) && ((obj instanceof TLRPC.TL_inputMediaPhoto) || (obj instanceof TLRPC.TL_inputMediaDocument))) {
                    Object[] objArr5 = (Object[]) hashMap.get(wwdVar);
                    if (objArr5 != null) {
                        Object obj5 = ph4Var.b[0];
                        if (obj5 instanceof TLRPC.TL_inputMediaDocument) {
                            TLRPC.TL_inputMediaDocument tL_inputMediaDocument3 = (TLRPC.TL_inputMediaDocument) obj5;
                            if (!z || !Arrays.equals(tL_inputMediaDocument3.id.file_reference, bArr)) {
                                tL_inputMediaDocument3.id.file_reference = bArr;
                                tL_inputMediaPhoto = tL_inputMediaDocument3;
                                indexOf = ((TLRPC.TL_inputMediaPaidMedia) wwdVar.media).extended_media.indexOf(tL_inputMediaPhoto);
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
                                        hashMap.remove(wwdVar);
                                        nm.h3(new lh4(this, wwdVar, objArr5, b));
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                        if (obj5 instanceof TLRPC.TL_inputMediaPhoto) {
                            TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto5 = (TLRPC.TL_inputMediaPhoto) obj5;
                            if (!z || !Arrays.equals(tL_inputMediaPhoto5.id.file_reference, bArr)) {
                                tL_inputMediaPhoto5.id.file_reference = bArr;
                                tL_inputMediaPhoto = tL_inputMediaPhoto5;
                            }
                            return false;
                        }
                        tL_inputMediaPhoto = null;
                        indexOf = ((TLRPC.TL_inputMediaPaidMedia) wwdVar.media).extended_media.indexOf(tL_inputMediaPhoto);
                        if (indexOf >= 0) {
                        }
                    }
                    return true;
                }
            }
        }
        if (obj instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.InputMedia inputMedia2 = ((TLRPC.TL_messages_sendMedia) obj).media;
            if (!(inputMedia2 instanceof TLRPC.TL_inputMediaDocument)) {
                if (inputMedia2 instanceof TLRPC.TL_inputMediaPhoto) {
                    TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto6 = (TLRPC.TL_inputMediaPhoto) inputMedia2;
                    if (!z || !Arrays.equals(tL_inputMediaPhoto6.id.file_reference, bArr)) {
                        tL_inputMediaPhoto6.id.file_reference = bArr;
                    }
                }
                nm.h3(new Runnable(this) { // from class: mh4
                    public final /* synthetic */ rh4 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b;
                        ph4 ph4Var2 = ph4Var;
                        rh4 rh4Var = this.b;
                        switch (b5) {
                            case 0:
                                oha sendMessagesHelper = rh4Var.getSendMessagesHelper();
                                Object[] objArr6 = ph4Var2.b;
                                TLMethod tLMethod = (TLMethod) objArr6[0];
                                dc7 dc7Var = (dc7) objArr6[1];
                                String str2 = (String) objArr6[2];
                                aha ahaVar = (aha) objArr6[3];
                                boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                Object[] objArr7 = ph4Var2.b;
                                sendMessagesHelper.N(tLMethod, dc7Var, str2, ahaVar, booleanValue, (aha) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                break;
                            case 1:
                                oha sendMessagesHelper2 = rh4Var.getSendMessagesHelper();
                                Object[] objArr8 = ph4Var2.b;
                                TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                dc7 dc7Var2 = (dc7) objArr8[1];
                                String str3 = (String) objArr8[2];
                                aha ahaVar2 = (aha) objArr8[3];
                                boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                Object[] objArr9 = ph4Var2.b;
                                sendMessagesHelper2.N(tLMethod2, dc7Var2, str3, ahaVar2, booleanValue2, (aha) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                break;
                            case 2:
                                oha sendMessagesHelper3 = rh4Var.getSendMessagesHelper();
                                Object[] objArr10 = ph4Var2.b;
                                TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                dc7 dc7Var3 = (dc7) objArr10[1];
                                String str4 = (String) objArr10[2];
                                aha ahaVar3 = (aha) objArr10[3];
                                boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                Object[] objArr11 = ph4Var2.b;
                                sendMessagesHelper3.N(tLMethod3, dc7Var3, str4, ahaVar3, booleanValue3, (aha) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                break;
                            default:
                                oha sendMessagesHelper4 = rh4Var.getSendMessagesHelper();
                                Object[] objArr12 = ph4Var2.b;
                                TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                dc7 dc7Var4 = (dc7) objArr12[1];
                                String str5 = (String) objArr12[2];
                                aha ahaVar4 = (aha) objArr12[3];
                                boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                Object[] objArr13 = ph4Var2.b;
                                sendMessagesHelper4.N(tLMethod4, dc7Var4, str5, ahaVar4, booleanValue4, (aha) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                break;
                        }
                    }
                });
                return true;
            }
            TLRPC.TL_inputMediaDocument tL_inputMediaDocument4 = (TLRPC.TL_inputMediaDocument) inputMedia2;
            if (!z || !Arrays.equals(tL_inputMediaDocument4.id.file_reference, bArr)) {
                tL_inputMediaDocument4.id.file_reference = bArr;
                nm.h3(new Runnable(this) { // from class: mh4
                    public final /* synthetic */ rh4 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b;
                        ph4 ph4Var2 = ph4Var;
                        rh4 rh4Var = this.b;
                        switch (b5) {
                            case 0:
                                oha sendMessagesHelper = rh4Var.getSendMessagesHelper();
                                Object[] objArr6 = ph4Var2.b;
                                TLMethod tLMethod = (TLMethod) objArr6[0];
                                dc7 dc7Var = (dc7) objArr6[1];
                                String str2 = (String) objArr6[2];
                                aha ahaVar = (aha) objArr6[3];
                                boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                Object[] objArr7 = ph4Var2.b;
                                sendMessagesHelper.N(tLMethod, dc7Var, str2, ahaVar, booleanValue, (aha) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                break;
                            case 1:
                                oha sendMessagesHelper2 = rh4Var.getSendMessagesHelper();
                                Object[] objArr8 = ph4Var2.b;
                                TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                dc7 dc7Var2 = (dc7) objArr8[1];
                                String str3 = (String) objArr8[2];
                                aha ahaVar2 = (aha) objArr8[3];
                                boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                Object[] objArr9 = ph4Var2.b;
                                sendMessagesHelper2.N(tLMethod2, dc7Var2, str3, ahaVar2, booleanValue2, (aha) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                break;
                            case 2:
                                oha sendMessagesHelper3 = rh4Var.getSendMessagesHelper();
                                Object[] objArr10 = ph4Var2.b;
                                TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                dc7 dc7Var3 = (dc7) objArr10[1];
                                String str4 = (String) objArr10[2];
                                aha ahaVar3 = (aha) objArr10[3];
                                boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                Object[] objArr11 = ph4Var2.b;
                                sendMessagesHelper3.N(tLMethod3, dc7Var3, str4, ahaVar3, booleanValue3, (aha) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                break;
                            default:
                                oha sendMessagesHelper4 = rh4Var.getSendMessagesHelper();
                                Object[] objArr12 = ph4Var2.b;
                                TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                dc7 dc7Var4 = (dc7) objArr12[1];
                                String str5 = (String) objArr12[2];
                                aha ahaVar4 = (aha) objArr12[3];
                                boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                Object[] objArr13 = ph4Var2.b;
                                sendMessagesHelper4.N(tLMethod4, dc7Var4, str5, ahaVar4, booleanValue4, (aha) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                break;
                        }
                    }
                });
                return true;
            }
        } else if (obj instanceof wwd) {
            TLRPC.InputMedia inputMedia3 = ((wwd) obj).media;
            if (!(inputMedia3 instanceof TLRPC.TL_inputMediaDocument)) {
                if (inputMedia3 instanceof TLRPC.TL_inputMediaPhoto) {
                    TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto7 = (TLRPC.TL_inputMediaPhoto) inputMedia3;
                    if (!z || !Arrays.equals(tL_inputMediaPhoto7.id.file_reference, bArr)) {
                        tL_inputMediaPhoto7.id.file_reference = bArr;
                    }
                }
                nm.h3(new Runnable(this) { // from class: mh4
                    public final /* synthetic */ rh4 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b2;
                        ph4 ph4Var2 = ph4Var;
                        rh4 rh4Var = this.b;
                        switch (b5) {
                            case 0:
                                oha sendMessagesHelper = rh4Var.getSendMessagesHelper();
                                Object[] objArr6 = ph4Var2.b;
                                TLMethod tLMethod = (TLMethod) objArr6[0];
                                dc7 dc7Var = (dc7) objArr6[1];
                                String str2 = (String) objArr6[2];
                                aha ahaVar = (aha) objArr6[3];
                                boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                Object[] objArr7 = ph4Var2.b;
                                sendMessagesHelper.N(tLMethod, dc7Var, str2, ahaVar, booleanValue, (aha) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                break;
                            case 1:
                                oha sendMessagesHelper2 = rh4Var.getSendMessagesHelper();
                                Object[] objArr8 = ph4Var2.b;
                                TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                dc7 dc7Var2 = (dc7) objArr8[1];
                                String str3 = (String) objArr8[2];
                                aha ahaVar2 = (aha) objArr8[3];
                                boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                Object[] objArr9 = ph4Var2.b;
                                sendMessagesHelper2.N(tLMethod2, dc7Var2, str3, ahaVar2, booleanValue2, (aha) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                break;
                            case 2:
                                oha sendMessagesHelper3 = rh4Var.getSendMessagesHelper();
                                Object[] objArr10 = ph4Var2.b;
                                TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                dc7 dc7Var3 = (dc7) objArr10[1];
                                String str4 = (String) objArr10[2];
                                aha ahaVar3 = (aha) objArr10[3];
                                boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                Object[] objArr11 = ph4Var2.b;
                                sendMessagesHelper3.N(tLMethod3, dc7Var3, str4, ahaVar3, booleanValue3, (aha) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                break;
                            default:
                                oha sendMessagesHelper4 = rh4Var.getSendMessagesHelper();
                                Object[] objArr12 = ph4Var2.b;
                                TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                dc7 dc7Var4 = (dc7) objArr12[1];
                                String str5 = (String) objArr12[2];
                                aha ahaVar4 = (aha) objArr12[3];
                                boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                Object[] objArr13 = ph4Var2.b;
                                sendMessagesHelper4.N(tLMethod4, dc7Var4, str5, ahaVar4, booleanValue4, (aha) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                break;
                        }
                    }
                });
                return true;
            }
            TLRPC.TL_inputMediaDocument tL_inputMediaDocument5 = (TLRPC.TL_inputMediaDocument) inputMedia3;
            if (!z || !Arrays.equals(tL_inputMediaDocument5.id.file_reference, bArr)) {
                tL_inputMediaDocument5.id.file_reference = bArr;
                nm.h3(new Runnable(this) { // from class: mh4
                    public final /* synthetic */ rh4 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b2;
                        ph4 ph4Var2 = ph4Var;
                        rh4 rh4Var = this.b;
                        switch (b5) {
                            case 0:
                                oha sendMessagesHelper = rh4Var.getSendMessagesHelper();
                                Object[] objArr6 = ph4Var2.b;
                                TLMethod tLMethod = (TLMethod) objArr6[0];
                                dc7 dc7Var = (dc7) objArr6[1];
                                String str2 = (String) objArr6[2];
                                aha ahaVar = (aha) objArr6[3];
                                boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                Object[] objArr7 = ph4Var2.b;
                                sendMessagesHelper.N(tLMethod, dc7Var, str2, ahaVar, booleanValue, (aha) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                break;
                            case 1:
                                oha sendMessagesHelper2 = rh4Var.getSendMessagesHelper();
                                Object[] objArr8 = ph4Var2.b;
                                TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                dc7 dc7Var2 = (dc7) objArr8[1];
                                String str3 = (String) objArr8[2];
                                aha ahaVar2 = (aha) objArr8[3];
                                boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                Object[] objArr9 = ph4Var2.b;
                                sendMessagesHelper2.N(tLMethod2, dc7Var2, str3, ahaVar2, booleanValue2, (aha) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                break;
                            case 2:
                                oha sendMessagesHelper3 = rh4Var.getSendMessagesHelper();
                                Object[] objArr10 = ph4Var2.b;
                                TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                dc7 dc7Var3 = (dc7) objArr10[1];
                                String str4 = (String) objArr10[2];
                                aha ahaVar3 = (aha) objArr10[3];
                                boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                Object[] objArr11 = ph4Var2.b;
                                sendMessagesHelper3.N(tLMethod3, dc7Var3, str4, ahaVar3, booleanValue3, (aha) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                break;
                            default:
                                oha sendMessagesHelper4 = rh4Var.getSendMessagesHelper();
                                Object[] objArr12 = ph4Var2.b;
                                TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                dc7 dc7Var4 = (dc7) objArr12[1];
                                String str5 = (String) objArr12[2];
                                aha ahaVar4 = (aha) objArr12[3];
                                boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                Object[] objArr13 = ph4Var2.b;
                                sendMessagesHelper4.N(tLMethod4, dc7Var4, str5, ahaVar4, booleanValue4, (aha) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                break;
                        }
                    }
                });
                return true;
            }
        } else {
            if (!(obj instanceof xzd)) {
                if (obj instanceof v8c) {
                    v8c v8cVar = (v8c) obj;
                    if (!z || !Arrays.equals(v8cVar.file_reference, bArr)) {
                        v8cVar.file_reference = bArr;
                        objArr = ph4Var.b;
                        if (objArr.length > 1) {
                        }
                    }
                } else if (obj instanceof y5c) {
                    y5c y5cVar = (y5c) obj;
                    if (!z || !Arrays.equals(y5cVar.file_reference, bArr)) {
                        y5cVar.file_reference = bArr;
                        objArr = ph4Var.b;
                        if (objArr.length > 1) {
                            Object obj6 = objArr[1];
                            if (obj6 instanceof Runnable) {
                                nm.h3((Runnable) obj6);
                            }
                        }
                    }
                } else if (obj instanceof jyd) {
                    TLRPC.InputMedia inputMedia4 = ((jyd) obj).answer.input_media;
                    if (!(inputMedia4 instanceof TLRPC.TL_inputMediaDocument)) {
                        if (inputMedia4 instanceof TLRPC.TL_inputMediaPhoto) {
                            TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto8 = (TLRPC.TL_inputMediaPhoto) inputMedia4;
                            if (!z || !Arrays.equals(tL_inputMediaPhoto8.id.file_reference, bArr)) {
                                tL_inputMediaPhoto8.id.file_reference = bArr;
                            }
                        }
                        nm.h3(new Runnable(this) { // from class: mh4
                            public final /* synthetic */ rh4 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b3;
                                ph4 ph4Var2 = ph4Var;
                                rh4 rh4Var = this.b;
                                switch (b5) {
                                    case 0:
                                        oha sendMessagesHelper = rh4Var.getSendMessagesHelper();
                                        Object[] objArr6 = ph4Var2.b;
                                        TLMethod tLMethod = (TLMethod) objArr6[0];
                                        dc7 dc7Var = (dc7) objArr6[1];
                                        String str2 = (String) objArr6[2];
                                        aha ahaVar = (aha) objArr6[3];
                                        boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                        Object[] objArr7 = ph4Var2.b;
                                        sendMessagesHelper.N(tLMethod, dc7Var, str2, ahaVar, booleanValue, (aha) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                        break;
                                    case 1:
                                        oha sendMessagesHelper2 = rh4Var.getSendMessagesHelper();
                                        Object[] objArr8 = ph4Var2.b;
                                        TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                        dc7 dc7Var2 = (dc7) objArr8[1];
                                        String str3 = (String) objArr8[2];
                                        aha ahaVar2 = (aha) objArr8[3];
                                        boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                        Object[] objArr9 = ph4Var2.b;
                                        sendMessagesHelper2.N(tLMethod2, dc7Var2, str3, ahaVar2, booleanValue2, (aha) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                        break;
                                    case 2:
                                        oha sendMessagesHelper3 = rh4Var.getSendMessagesHelper();
                                        Object[] objArr10 = ph4Var2.b;
                                        TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                        dc7 dc7Var3 = (dc7) objArr10[1];
                                        String str4 = (String) objArr10[2];
                                        aha ahaVar3 = (aha) objArr10[3];
                                        boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                        Object[] objArr11 = ph4Var2.b;
                                        sendMessagesHelper3.N(tLMethod3, dc7Var3, str4, ahaVar3, booleanValue3, (aha) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                        break;
                                    default:
                                        oha sendMessagesHelper4 = rh4Var.getSendMessagesHelper();
                                        Object[] objArr12 = ph4Var2.b;
                                        TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                        dc7 dc7Var4 = (dc7) objArr12[1];
                                        String str5 = (String) objArr12[2];
                                        aha ahaVar4 = (aha) objArr12[3];
                                        boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                        Object[] objArr13 = ph4Var2.b;
                                        sendMessagesHelper4.N(tLMethod4, dc7Var4, str5, ahaVar4, booleanValue4, (aha) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                        break;
                                }
                            }
                        });
                        return true;
                    }
                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument6 = (TLRPC.TL_inputMediaDocument) inputMedia4;
                    if (!z || !Arrays.equals(tL_inputMediaDocument6.id.file_reference, bArr)) {
                        tL_inputMediaDocument6.id.file_reference = bArr;
                        nm.h3(new Runnable(this) { // from class: mh4
                            public final /* synthetic */ rh4 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b3;
                                ph4 ph4Var2 = ph4Var;
                                rh4 rh4Var = this.b;
                                switch (b5) {
                                    case 0:
                                        oha sendMessagesHelper = rh4Var.getSendMessagesHelper();
                                        Object[] objArr6 = ph4Var2.b;
                                        TLMethod tLMethod = (TLMethod) objArr6[0];
                                        dc7 dc7Var = (dc7) objArr6[1];
                                        String str2 = (String) objArr6[2];
                                        aha ahaVar = (aha) objArr6[3];
                                        boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                        Object[] objArr7 = ph4Var2.b;
                                        sendMessagesHelper.N(tLMethod, dc7Var, str2, ahaVar, booleanValue, (aha) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                        break;
                                    case 1:
                                        oha sendMessagesHelper2 = rh4Var.getSendMessagesHelper();
                                        Object[] objArr8 = ph4Var2.b;
                                        TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                        dc7 dc7Var2 = (dc7) objArr8[1];
                                        String str3 = (String) objArr8[2];
                                        aha ahaVar2 = (aha) objArr8[3];
                                        boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                        Object[] objArr9 = ph4Var2.b;
                                        sendMessagesHelper2.N(tLMethod2, dc7Var2, str3, ahaVar2, booleanValue2, (aha) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                        break;
                                    case 2:
                                        oha sendMessagesHelper3 = rh4Var.getSendMessagesHelper();
                                        Object[] objArr10 = ph4Var2.b;
                                        TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                        dc7 dc7Var3 = (dc7) objArr10[1];
                                        String str4 = (String) objArr10[2];
                                        aha ahaVar3 = (aha) objArr10[3];
                                        boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                        Object[] objArr11 = ph4Var2.b;
                                        sendMessagesHelper3.N(tLMethod3, dc7Var3, str4, ahaVar3, booleanValue3, (aha) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                        break;
                                    default:
                                        oha sendMessagesHelper4 = rh4Var.getSendMessagesHelper();
                                        Object[] objArr12 = ph4Var2.b;
                                        TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                        dc7 dc7Var4 = (dc7) objArr12[1];
                                        String str5 = (String) objArr12[2];
                                        aha ahaVar4 = (aha) objArr12[3];
                                        boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                        Object[] objArr13 = ph4Var2.b;
                                        sendMessagesHelper4.N(tLMethod4, dc7Var4, str5, ahaVar4, booleanValue4, (aha) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                        break;
                                }
                            }
                        });
                        return true;
                    }
                } else if (obj instanceof i5e) {
                    i5e i5eVar = (i5e) obj;
                    if (!z || !Arrays.equals(i5eVar.id.file_reference, bArr)) {
                        i5eVar.id.file_reference = bArr;
                        getConnectionsManager().sendRequest(i5eVar, new bg1(b4));
                        return true;
                    }
                } else if (obj instanceof j5e) {
                    j5e j5eVar = (j5e) obj;
                    if (!z || !Arrays.equals(j5eVar.id.file_reference, bArr)) {
                        j5eVar.id.file_reference = bArr;
                        getConnectionsManager().sendRequest(j5eVar, new bg1(b4));
                        return true;
                    }
                } else if (obj instanceof nce) {
                    nce nceVar = (nce) obj;
                    if (!z || !Arrays.equals(nceVar.sticker.document.file_reference, bArr)) {
                        nceVar.sticker.document.file_reference = bArr;
                        getConnectionsManager().sendRequest(nceVar, new bg1(b4));
                        return true;
                    }
                } else if (obj instanceof a0e) {
                    a0e a0eVar = (a0e) obj;
                    if (!z || !Arrays.equals(a0eVar.id.file_reference, bArr)) {
                        a0eVar.id.file_reference = bArr;
                        getConnectionsManager().sendRequest(a0eVar, new bg1(b4));
                        return true;
                    }
                } else if (obj instanceof h0e) {
                    h0e h0eVar = (h0e) obj;
                    abc abcVar = h0eVar.media;
                    if (!(abcVar instanceof bbc)) {
                        if (abcVar instanceof cbc) {
                            cbc cbcVar = (cbc) abcVar;
                            if (!z || !Arrays.equals(cbcVar.id.file_reference, bArr)) {
                                cbcVar.id.file_reference = bArr;
                            }
                        }
                        getConnectionsManager().sendRequest(h0eVar, (RequestDelegate) ph4Var.b[1]);
                        return true;
                    }
                    bbc bbcVar = (bbc) abcVar;
                    if (!z || !Arrays.equals(bbcVar.id.file_reference, bArr)) {
                        bbcVar.id.file_reference = bArr;
                        getConnectionsManager().sendRequest(h0eVar, (RequestDelegate) ph4Var.b[1]);
                        return true;
                    }
                } else {
                    Object obj7 = objArr2[1];
                    if (obj7 instanceof ag4) {
                        ag4 ag4Var = (ag4) obj7;
                        if (h6cVar != null) {
                            if (!z || !Arrays.equals(ag4Var.U.file_reference, h6cVar.file_reference)) {
                                str = z21.a ? Utilities.f(ag4Var.U.file_reference) : null;
                                ag4Var.U = h6cVar;
                                if (z21.a) {
                                    r8 = Utilities.f(h6cVar.file_reference);
                                }
                                ag4Var.z0 = false;
                                if (z21.a) {
                                    ug4.b("debug_loading: " + ag4Var.I0.getName() + " " + str + " " + r8 + " reference updated resume download");
                                }
                                ag4Var.s(-1);
                                return true;
                            }
                        } else if (!z || !Arrays.equals(ph4Var.a.file_reference, bArr)) {
                            String f = z21.a ? Utilities.f(ag4Var.U.file_reference) : null;
                            h6c h6cVar2 = ag4Var.U;
                            ph4Var.a.file_reference = bArr;
                            h6cVar2.file_reference = bArr;
                            r8 = z21.a ? Utilities.f(bArr) : null;
                            str = f;
                            ag4Var.z0 = false;
                            if (z21.a) {
                            }
                            ag4Var.s(-1);
                            return true;
                        }
                    }
                }
                return true;
            }
            TLRPC.InputMedia inputMedia5 = ((xzd) obj).media;
            if (!(inputMedia5 instanceof TLRPC.TL_inputMediaDocument)) {
                if (inputMedia5 instanceof TLRPC.TL_inputMediaPhoto) {
                    TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto9 = (TLRPC.TL_inputMediaPhoto) inputMedia5;
                    if (!z || !Arrays.equals(tL_inputMediaPhoto9.id.file_reference, bArr)) {
                        tL_inputMediaPhoto9.id.file_reference = bArr;
                    }
                }
                nm.h3(new Runnable(this) { // from class: mh4
                    public final /* synthetic */ rh4 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        ph4 ph4Var2 = ph4Var;
                        rh4 rh4Var = this.b;
                        switch (b5) {
                            case 0:
                                oha sendMessagesHelper = rh4Var.getSendMessagesHelper();
                                Object[] objArr6 = ph4Var2.b;
                                TLMethod tLMethod = (TLMethod) objArr6[0];
                                dc7 dc7Var = (dc7) objArr6[1];
                                String str2 = (String) objArr6[2];
                                aha ahaVar = (aha) objArr6[3];
                                boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                Object[] objArr7 = ph4Var2.b;
                                sendMessagesHelper.N(tLMethod, dc7Var, str2, ahaVar, booleanValue, (aha) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                break;
                            case 1:
                                oha sendMessagesHelper2 = rh4Var.getSendMessagesHelper();
                                Object[] objArr8 = ph4Var2.b;
                                TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                dc7 dc7Var2 = (dc7) objArr8[1];
                                String str3 = (String) objArr8[2];
                                aha ahaVar2 = (aha) objArr8[3];
                                boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                Object[] objArr9 = ph4Var2.b;
                                sendMessagesHelper2.N(tLMethod2, dc7Var2, str3, ahaVar2, booleanValue2, (aha) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                break;
                            case 2:
                                oha sendMessagesHelper3 = rh4Var.getSendMessagesHelper();
                                Object[] objArr10 = ph4Var2.b;
                                TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                dc7 dc7Var3 = (dc7) objArr10[1];
                                String str4 = (String) objArr10[2];
                                aha ahaVar3 = (aha) objArr10[3];
                                boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                Object[] objArr11 = ph4Var2.b;
                                sendMessagesHelper3.N(tLMethod3, dc7Var3, str4, ahaVar3, booleanValue3, (aha) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                break;
                            default:
                                oha sendMessagesHelper4 = rh4Var.getSendMessagesHelper();
                                Object[] objArr12 = ph4Var2.b;
                                TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                dc7 dc7Var4 = (dc7) objArr12[1];
                                String str5 = (String) objArr12[2];
                                aha ahaVar4 = (aha) objArr12[3];
                                boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                Object[] objArr13 = ph4Var2.b;
                                sendMessagesHelper4.N(tLMethod4, dc7Var4, str5, ahaVar4, booleanValue4, (aha) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                break;
                        }
                    }
                });
                return true;
            }
            TLRPC.TL_inputMediaDocument tL_inputMediaDocument7 = (TLRPC.TL_inputMediaDocument) inputMedia5;
            if (!z || !Arrays.equals(tL_inputMediaDocument7.id.file_reference, bArr)) {
                tL_inputMediaDocument7.id.file_reference = bArr;
                nm.h3(new Runnable(this) { // from class: mh4
                    public final /* synthetic */ rh4 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        ph4 ph4Var2 = ph4Var;
                        rh4 rh4Var = this.b;
                        switch (b5) {
                            case 0:
                                oha sendMessagesHelper = rh4Var.getSendMessagesHelper();
                                Object[] objArr6 = ph4Var2.b;
                                TLMethod tLMethod = (TLMethod) objArr6[0];
                                dc7 dc7Var = (dc7) objArr6[1];
                                String str2 = (String) objArr6[2];
                                aha ahaVar = (aha) objArr6[3];
                                boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                Object[] objArr7 = ph4Var2.b;
                                sendMessagesHelper.N(tLMethod, dc7Var, str2, ahaVar, booleanValue, (aha) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                break;
                            case 1:
                                oha sendMessagesHelper2 = rh4Var.getSendMessagesHelper();
                                Object[] objArr8 = ph4Var2.b;
                                TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                dc7 dc7Var2 = (dc7) objArr8[1];
                                String str3 = (String) objArr8[2];
                                aha ahaVar2 = (aha) objArr8[3];
                                boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                Object[] objArr9 = ph4Var2.b;
                                sendMessagesHelper2.N(tLMethod2, dc7Var2, str3, ahaVar2, booleanValue2, (aha) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                break;
                            case 2:
                                oha sendMessagesHelper3 = rh4Var.getSendMessagesHelper();
                                Object[] objArr10 = ph4Var2.b;
                                TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                dc7 dc7Var3 = (dc7) objArr10[1];
                                String str4 = (String) objArr10[2];
                                aha ahaVar3 = (aha) objArr10[3];
                                boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                Object[] objArr11 = ph4Var2.b;
                                sendMessagesHelper3.N(tLMethod3, dc7Var3, str4, ahaVar3, booleanValue3, (aha) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                break;
                            default:
                                oha sendMessagesHelper4 = rh4Var.getSendMessagesHelper();
                                Object[] objArr12 = ph4Var2.b;
                                TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                dc7 dc7Var4 = (dc7) objArr12[1];
                                String str5 = (String) objArr12[2];
                                aha ahaVar4 = (aha) objArr12[3];
                                boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                Object[] objArr13 = ph4Var2.b;
                                sendMessagesHelper4.N(tLMethod4, dc7Var4, str5, ahaVar4, booleanValue4, (aha) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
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
        oh4 b;
        final String str4;
        String str5;
        String str6;
        String str7;
        final String str8;
        boolean z;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        d5d d5dVar;
        String simpleName;
        if (z21.a) {
            StringBuilder sb = new StringBuilder("start loading request reference parent ");
            if (obj instanceof String) {
                simpleName = (String) obj;
            } else if (obj instanceof TL_stories.StoryItem) {
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                StringBuilder sb2 = new StringBuilder("story(dialogId=");
                sb2.append(storyItem.dialogId);
                sb2.append(" id=");
                simpleName = mob.k(sb2, storyItem.id, ")");
            } else if (obj instanceof dc7) {
                dc7 dc7Var = (dc7) obj;
                simpleName = "message(dialogId=" + dc7.E0(dc7Var.k) + "messageId" + dc7Var.j1() + ")";
            } else {
                simpleName = obj == null ? null : obj.getClass().getSimpleName();
            }
            sb.append(simpleName);
            sb.append(" args = ");
            sb.append(objArr[0]);
            ug4.b(sb.toString());
        }
        Object obj3 = objArr[0];
        if (obj3 instanceof v5e) {
            v5e v5eVar = (v5e) obj3;
            ArrayList arrayList = (ArrayList) obj;
            this.d.put(v5eVar, objArr);
            int size = v5eVar.multi_media.size();
            for (int i2 = 0; i2 < size; i2++) {
                Object obj4 = (kac) v5eVar.multi_media.get(i2);
                Object obj5 = arrayList.get(i2);
                if (obj5 != null) {
                    u(new Object[]{obj4, v5eVar}, obj5);
                }
            }
            return;
        }
        if (obj3 instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) obj3;
            TLRPC.InputMedia inputMedia = tL_messages_sendMedia.media;
            if ((inputMedia instanceof TLRPC.TL_inputMediaPaidMedia) && (obj instanceof ArrayList)) {
                TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) inputMedia;
                ArrayList arrayList2 = (ArrayList) obj;
                this.d.put(tL_messages_sendMedia, objArr);
                int size2 = tL_inputMediaPaidMedia.extended_media.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    Object obj6 = (TLRPC.InputMedia) tL_inputMediaPaidMedia.extended_media.get(i3);
                    Object obj7 = arrayList2.get(i3);
                    if (obj7 != null) {
                        u(new Object[]{obj6, tL_messages_sendMedia}, obj7);
                    }
                }
                return;
            }
        }
        if (obj3 instanceof wwd) {
            wwd wwdVar = (wwd) obj3;
            TLRPC.InputMedia inputMedia2 = wwdVar.media;
            if ((inputMedia2 instanceof TLRPC.TL_inputMediaPaidMedia) && (obj instanceof ArrayList)) {
                TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia2 = (TLRPC.TL_inputMediaPaidMedia) inputMedia2;
                ArrayList arrayList3 = (ArrayList) obj;
                this.d.put(wwdVar, objArr);
                int size3 = tL_inputMediaPaidMedia2.extended_media.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    Object obj8 = (TLRPC.InputMedia) tL_inputMediaPaidMedia2.extended_media.get(i4);
                    Object obj9 = arrayList3.get(i4);
                    if (obj9 != null) {
                        u(new Object[]{obj8, wwdVar}, obj9);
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
        h6c h6cVar = (h6c) p.first;
        String str9 = (String) p.second;
        if (obj instanceof dc7) {
            dc7 dc7Var2 = (dc7) obj;
            if (dc7Var2.Q1() < 0 && (message = dc7Var2.k) != null && (messageMedia = message.media) != null && (d5dVar = messageMedia.webpage) != null) {
                obj2 = d5dVar;
                o = o(obj2);
                if (o != null) {
                    v(objArr);
                    return;
                }
                ph4 ph4Var = new ph4();
                ph4Var.b = objArr;
                ph4Var.a = h6cVar;
                ph4Var.c = str9;
                ArrayList arrayList4 = (ArrayList) this.a.get(str9);
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                    this.a.put(str9, arrayList4);
                    i = 1;
                } else {
                    i = 0;
                }
                arrayList4.add(ph4Var);
                ArrayList arrayList5 = (ArrayList) this.b.get(o);
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                    this.b.put(o, arrayList5);
                    i++;
                }
                arrayList5.add(ph4Var);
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
                            if (Math.abs(System.currentTimeMillis() - ((oh4) entry.getValue()).b) >= 60000) {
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
                        oh4 b2 = b(str4);
                        if (b2 != null) {
                            if (s(str8, str4, b2.a, null, false, true)) {
                                return;
                            } else {
                                this.c.remove(str4);
                            }
                        }
                    }
                    final byte b3 = 20;
                    if (!(obj2 instanceof ifb)) {
                        ifb ifbVar = (ifb) obj2;
                        jfb jfbVar = ifbVar.a;
                        if (jfbVar == null) {
                            v(objArr);
                            return;
                        }
                        bfb bfbVar = new bfb((Object) jfbVar, (Object) ifbVar, (Object) new xi7(this, str8, str4, b3), (byte) 2);
                        if (jfbVar.F != 0) {
                            ConnectionsManager.getInstance(jfbVar.c).cancelRequest(jfbVar.F, true);
                            z = false;
                            jfbVar.F = 0;
                        } else {
                            z = false;
                        }
                        jfbVar.C = z;
                        jfbVar.D = z;
                        jfbVar.H(bfbVar);
                        return;
                    }
                    if (obj2 instanceof TL_stories.StoryItem) {
                        TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) obj2;
                        kde kdeVar = new kde();
                        kdeVar.peer = getMessagesController().n1(storyItem2.dialogId);
                        kdeVar.id.add(Integer.valueOf(storyItem2.id));
                        final byte b4 = 7;
                        getConnectionsManager().sendRequest(kdeVar, new RequestDelegate(this) { // from class: gh4
                            public final /* synthetic */ rh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b4) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        rh4 rh4Var = this.b;
                                        if (z3) {
                                            rh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        rh4Var.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj2 instanceof TLRPC.TL_help_premiumPromo) {
                        final byte b5 = 17;
                        getConnectionsManager().sendRequest(new wxd(), new RequestDelegate(this) { // from class: gh4
                            public final /* synthetic */ rh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b5) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        rh4 rh4Var = this.b;
                                        if (z3) {
                                            rh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        rh4Var.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj2 instanceof lsb) {
                        j0e j0eVar = new j0e();
                        j0eVar.hash = 0;
                        final byte b6 = 18;
                        getConnectionsManager().sendRequest(j0eVar, new RequestDelegate(this) { // from class: gh4
                            public final /* synthetic */ rh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b6) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        rh4 rh4Var = this.b;
                                        if (z3) {
                                            rh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        rh4Var.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj2 instanceof wsb) {
                        kee keeVar = new kee();
                        keeVar.id = getMessagesController().s1(((wsb) obj2).user_id);
                        final byte b7 = 19;
                        getConnectionsManager().sendRequest(keeVar, new RequestDelegate(this) { // from class: gh4
                            public final /* synthetic */ rh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b7) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        rh4 rh4Var = this.b;
                                        if (z3) {
                                            rh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        rh4Var.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj2 instanceof asb) {
                        f0e f0eVar = new f0e();
                        f0eVar.bot = getMessagesController().s1(((wrb) obj2).bot_id);
                        getConnectionsManager().sendRequest(f0eVar, new RequestDelegate(this) { // from class: gh4
                            public final /* synthetic */ rh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b3) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        rh4 rh4Var = this.b;
                                        if (z3) {
                                            rh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        rh4Var.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj2 instanceof dc7) {
                        dc7 dc7Var3 = (dc7) obj2;
                        long w0 = dc7.w0(dc7Var3.k);
                        g8c n1 = getMessagesController().n1(dc7.E0(dc7Var3.k));
                        if (dc7Var3.r1) {
                            y2e y2eVar = new y2e();
                            y2eVar.peer = getMessagesController().n1(dc7.E0(dc7Var3.k));
                            y2eVar.id.add(Integer.valueOf(dc7Var3.Q1()));
                            final byte b8 = 21;
                            getConnectionsManager().sendRequest(y2eVar, new RequestDelegate(this) { // from class: gh4
                                public final /* synthetic */ rh4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                    switch (b8) {
                                        case 0:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z3 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                            rh4 rh4Var = this.b;
                                            if (z3) {
                                                rh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                            }
                                            rh4Var.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        default:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        if (dc7.o4(dc7Var3.k)) {
                            m2e m2eVar = new m2e();
                            m2eVar.shortcut_id = dc7.N1(dc7Var3.k);
                            m2eVar.flags |= 1;
                            m2eVar.id.add(Integer.valueOf(dc7Var3.Q1()));
                            final byte b9 = 22;
                            getConnectionsManager().sendRequest(m2eVar, new RequestDelegate(this) { // from class: gh4
                                public final /* synthetic */ rh4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                    switch (b9) {
                                        case 0:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z3 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                            rh4 rh4Var = this.b;
                                            if (z3) {
                                                rh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                            }
                                            rh4Var.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        default:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        TLRPC.Message message2 = dc7Var3.k;
                        if (message2 != null && message2.rich_message != null) {
                            r2e r2eVar = new r2e();
                            r2eVar.peer = n1;
                            r2eVar.id = dc7Var3.Q1();
                            final byte b10 = 23;
                            getConnectionsManager().sendRequest(r2eVar, new RequestDelegate(this) { // from class: gh4
                                public final /* synthetic */ rh4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                    switch (b10) {
                                        case 0:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z3 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                            rh4 rh4Var = this.b;
                                            if (z3) {
                                                rh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                            }
                                            rh4Var.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        default:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        if (w0 == 0) {
                            y1e y1eVar = new y1e();
                            y1eVar.id.add(mk7.l1(dc7Var3.Q1()));
                            final byte b11 = 0;
                            getConnectionsManager().sendRequest(y1eVar, new RequestDelegate(this) { // from class: gh4
                                public final /* synthetic */ rh4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                    switch (b11) {
                                        case 0:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z3 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                            rh4 rh4Var = this.b;
                                            if (z3) {
                                                rh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                            }
                                            rh4Var.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        default:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        std stdVar = new std();
                        stdVar.channel = getMessagesController().j1(w0);
                        stdVar.id.add(mk7.l1(dc7Var3.Q1()));
                        final byte b12 = 24;
                        getConnectionsManager().sendRequest(stdVar, new RequestDelegate(this) { // from class: gh4
                            public final /* synthetic */ rh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b12) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        rh4 rh4Var = this.b;
                                        if (z3) {
                                            rh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        rh4Var.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj2 instanceof q4d) {
                        q4d q4dVar = (q4d) obj2;
                        bod bodVar = new bod();
                        acc accVar = new acc();
                        accVar.id = q4dVar.id;
                        accVar.access_hash = q4dVar.access_hash;
                        bodVar.wallpaper = accVar;
                        final byte b13 = 1;
                        getConnectionsManager().sendRequest(bodVar, new RequestDelegate(this) { // from class: gh4
                            public final /* synthetic */ rh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b13) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        rh4 rh4Var = this.b;
                                        if (z3) {
                                            rh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        rh4Var.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj2 instanceof TLRPC.TL_theme) {
                        TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) obj2;
                        xnd xndVar = new xnd();
                        pbc pbcVar = new pbc();
                        pbcVar.id = tL_theme.id;
                        pbcVar.access_hash = tL_theme.access_hash;
                        xndVar.theme = pbcVar;
                        xndVar.format = "android";
                        final byte b14 = 2;
                        getConnectionsManager().sendRequest(xndVar, new RequestDelegate(this) { // from class: gh4
                            public final /* synthetic */ rh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b14) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        rh4 rh4Var = this.b;
                                        if (z3) {
                                            rh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        rh4Var.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    final byte b15 = 3;
                    if (obj2 instanceof d5d) {
                        n3e n3eVar = new n3e();
                        n3eVar.url = ((d5d) obj2).url;
                        n3eVar.hash = 0;
                        getConnectionsManager().sendRequest(n3eVar, new RequestDelegate(this) { // from class: gh4
                            public final /* synthetic */ rh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b15) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        rh4 rh4Var = this.b;
                                        if (z3) {
                                            rh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        rh4Var.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj2 instanceof k2d) {
                        nee neeVar = new nee();
                        neeVar.id.add(getMessagesController().u1((k2d) obj2));
                        final byte b16 = 4;
                        getConnectionsManager().sendRequest(neeVar, new RequestDelegate(this) { // from class: gh4
                            public final /* synthetic */ rh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b16) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        rh4 rh4Var = this.b;
                                        if (z3) {
                                            rh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        rh4Var.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj2 instanceof bxb) {
                        bxb bxbVar = (bxb) obj2;
                        if (bxbVar instanceof mzb) {
                            o0e o0eVar = new o0e();
                            o0eVar.id.add(Long.valueOf(bxbVar.id));
                            final byte b17 = 5;
                            getConnectionsManager().sendRequest(o0eVar, new RequestDelegate(this) { // from class: gh4
                                public final /* synthetic */ rh4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                    switch (b17) {
                                        case 0:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z3 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                            rh4 rh4Var = this.b;
                                            if (z3) {
                                                rh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                            }
                                            rh4Var.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        default:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        if ((bxbVar instanceof fzb) || (bxbVar instanceof rzb)) {
                            ptd ptdVar = new ptd();
                            ptdVar.id.add(mk7.k1(bxbVar));
                            final byte b18 = 6;
                            getConnectionsManager().sendRequest(ptdVar, new RequestDelegate(this) { // from class: gh4
                                public final /* synthetic */ rh4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                    switch (b18) {
                                        case 0:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z3 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                            rh4 rh4Var = this.b;
                                            if (z3) {
                                                rh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                            }
                                            rh4Var.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        default:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    }
                    if (!z2) {
                        if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                            e3e e3eVar = new e3e();
                            wac wacVar = new wac();
                            e3eVar.stickerset = wacVar;
                            TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) obj2).set;
                            wacVar.id = stickerSet.id;
                            wacVar.access_hash = stickerSet.access_hash;
                            final byte b19 = 14;
                            getConnectionsManager().sendRequest(e3eVar, new RequestDelegate(this) { // from class: gh4
                                public final /* synthetic */ rh4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                    switch (b19) {
                                        case 0:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z3 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                            rh4 rh4Var = this.b;
                                            if (z3) {
                                                rh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                            }
                                            rh4Var.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        default:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        if (!(obj2 instanceof juc)) {
                            if (!(obj2 instanceof oac)) {
                                v(objArr);
                                return;
                            }
                            e3e e3eVar2 = new e3e();
                            e3eVar2.stickerset = (oac) obj2;
                            final byte b20 = 16;
                            getConnectionsManager().sendRequest(e3eVar2, new RequestDelegate(this) { // from class: gh4
                                public final /* synthetic */ rh4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                    switch (b20) {
                                        case 0:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z3 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                            rh4 rh4Var = this.b;
                                            if (z3) {
                                                rh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                            }
                                            rh4Var.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        default:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        e3e e3eVar3 = new e3e();
                        wac wacVar2 = new wac();
                        e3eVar3.stickerset = wacVar2;
                        TLRPC.StickerSet stickerSet2 = ((juc) obj2).set;
                        wacVar2.id = stickerSet2.id;
                        wacVar2.access_hash = stickerSet2.access_hash;
                        final byte b21 = 15;
                        getConnectionsManager().sendRequest(e3eVar3, new RequestDelegate(this) { // from class: gh4
                            public final /* synthetic */ rh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b21) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        rh4 rh4Var = this.b;
                                        if (z3) {
                                            rh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        rh4Var.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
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
                            getConnectionsManager().sendRequest(new cod(), new RequestDelegate(this) { // from class: hh4
                                public final /* synthetic */ rh4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                    byte b23 = b22;
                                    rh4 rh4Var = this.b;
                                    switch (b23) {
                                        case 0:
                                            rh4Var.a(rh4Var.f, tLObject2, tL_error);
                                            break;
                                        case 1:
                                            rh4Var.a(rh4Var.h, tLObject2, tL_error);
                                            break;
                                        case 2:
                                            rh4Var.a(rh4Var.n, tLObject2, tL_error);
                                            break;
                                        default:
                                            rh4Var.a(rh4Var.r, tLObject2, tL_error);
                                            break;
                                    }
                                }
                            });
                        }
                        this.f.add(new qh4(str8, str4));
                        return;
                    }
                    if (str13.startsWith(str6)) {
                        if (this.h.isEmpty()) {
                            final byte b23 = 1;
                            getConnectionsManager().sendRequest(new u2e(), new RequestDelegate(this) { // from class: hh4
                                public final /* synthetic */ rh4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                    byte b232 = b23;
                                    rh4 rh4Var = this.b;
                                    switch (b232) {
                                        case 0:
                                            rh4Var.a(rh4Var.f, tLObject2, tL_error);
                                            break;
                                        case 1:
                                            rh4Var.a(rh4Var.h, tLObject2, tL_error);
                                            break;
                                        case 2:
                                            rh4Var.a(rh4Var.n, tLObject2, tL_error);
                                            break;
                                        default:
                                            rh4Var.a(rh4Var.r, tLObject2, tL_error);
                                            break;
                                    }
                                }
                            });
                        }
                        this.h.add(new qh4(str8, str4));
                        return;
                    }
                    if (str5.equals(str13)) {
                        if (this.n.isEmpty()) {
                            final byte b24 = 2;
                            getConnectionsManager().sendRequest(new p2e(), new RequestDelegate(this) { // from class: hh4
                                public final /* synthetic */ rh4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                    byte b232 = b24;
                                    rh4 rh4Var = this.b;
                                    switch (b232) {
                                        case 0:
                                            rh4Var.a(rh4Var.f, tLObject2, tL_error);
                                            break;
                                        case 1:
                                            rh4Var.a(rh4Var.h, tLObject2, tL_error);
                                            break;
                                        case 2:
                                            rh4Var.a(rh4Var.n, tLObject2, tL_error);
                                            break;
                                        default:
                                            rh4Var.a(rh4Var.r, tLObject2, tL_error);
                                            break;
                                    }
                                }
                            });
                        }
                        this.n.add(new qh4(str8, str4));
                        return;
                    }
                    if ("fav".equals(str13)) {
                        if (this.r.isEmpty()) {
                            getConnectionsManager().sendRequest(new j1e(), new RequestDelegate(this) { // from class: hh4
                                public final /* synthetic */ rh4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                    byte b232 = b15;
                                    rh4 rh4Var = this.b;
                                    switch (b232) {
                                        case 0:
                                            rh4Var.a(rh4Var.f, tLObject2, tL_error);
                                            break;
                                        case 1:
                                            rh4Var.a(rh4Var.h, tLObject2, tL_error);
                                            break;
                                        case 2:
                                            rh4Var.a(rh4Var.n, tLObject2, tL_error);
                                            break;
                                        default:
                                            rh4Var.a(rh4Var.r, tLObject2, tL_error);
                                            break;
                                    }
                                }
                            });
                        }
                        this.r.add(new qh4(str8, str4));
                        return;
                    }
                    if ("update".equals(str13)) {
                        qxd qxdVar = new qxd();
                        try {
                            qxdVar.source = a.b.getPackageManager().getInstallerPackageName(a.b.getPackageName());
                        } catch (Exception unused) {
                        }
                        if (qxdVar.source == null) {
                            qxdVar.source = "";
                        }
                        final byte b25 = 8;
                        getConnectionsManager().sendRequest(qxdVar, new RequestDelegate(this) { // from class: gh4
                            public final /* synthetic */ rh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b25) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        rh4 rh4Var = this.b;
                                        if (z3) {
                                            rh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        rh4Var.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if ("speech_model".equals(str13)) {
                        i3e i3eVar = new i3e();
                        i3eVar.version = DictationAsr.N0();
                        final byte b26 = 9;
                        getConnectionsManager().sendRequest(i3eVar, new RequestDelegate(this) { // from class: gh4
                            public final /* synthetic */ rh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b26) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        rh4 rh4Var = this.b;
                                        if (z3) {
                                            rh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        rh4Var.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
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
                            y1e y1eVar2 = new y1e();
                            y1eVar2.id.add(mk7.l1(Utilities.A(split[2]).intValue()));
                            final byte b27 = 13;
                            getConnectionsManager().sendRequest(y1eVar2, new RequestDelegate(this) { // from class: gh4
                                public final /* synthetic */ rh4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                    switch (b27) {
                                        case 0:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z3 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                            rh4 rh4Var = this.b;
                                            if (z3) {
                                                rh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                            }
                                            rh4Var.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                        default:
                                            this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        std stdVar2 = new std();
                        stdVar2.channel = mk7.k1(getMessagesController().O0(B));
                        stdVar2.id.add(mk7.l1(Utilities.A(split[2]).intValue()));
                        final byte b28 = 12;
                        getConnectionsManager().sendRequest(stdVar2, new RequestDelegate(this) { // from class: gh4
                            public final /* synthetic */ rh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b28) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        rh4 rh4Var = this.b;
                                        if (z3) {
                                            rh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        rh4Var.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    Long B2 = Utilities.B(str13);
                    long longValue = B2.longValue();
                    if (longValue > 0) {
                        ybe ybeVar = new ybe();
                        ybeVar.limit = 80;
                        ybeVar.offset = 0;
                        ybeVar.max_id = 0L;
                        mk7 messagesController = getMessagesController();
                        ybeVar.user_id = messagesController.u1(messagesController.b2(B2));
                        final byte b29 = 10;
                        getConnectionsManager().sendRequest(ybeVar, new RequestDelegate(this) { // from class: gh4
                            public final /* synthetic */ rh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b29) {
                                    case 0:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z3 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        rh4 rh4Var = this.b;
                                        if (z3) {
                                            rh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        rh4Var.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    k5e k5eVar = new k5e();
                    k5eVar.filter = new tic((byte) 0);
                    k5eVar.limit = 80;
                    k5eVar.offset_id = 0;
                    k5eVar.q = "";
                    k5eVar.peer = getMessagesController().n1(longValue);
                    final byte b30 = 11;
                    getConnectionsManager().sendRequest(k5eVar, new RequestDelegate(this) { // from class: gh4
                        public final /* synthetic */ rh4 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                            switch (b30) {
                                case 0:
                                    this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                    break;
                                case 1:
                                    this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                    break;
                                case 2:
                                    this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                    break;
                                case 3:
                                    this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                    break;
                                case 4:
                                    this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                    break;
                                case 5:
                                    this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                    break;
                                case 6:
                                    this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                    break;
                                case 7:
                                    this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                    break;
                                case 8:
                                    this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                    break;
                                case 9:
                                    this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                    break;
                                case 10:
                                    this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                    break;
                                case 11:
                                    this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                    break;
                                case 12:
                                    this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                    break;
                                case 13:
                                    this.b.s(str8, str4, tLObject2, tL_error, false, false);
                                    break;
                                case 14:
                                    this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                    break;
                                case 15:
                                    this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                    break;
                                case 16:
                                    this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                    break;
                                case 17:
                                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                    boolean z3 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                    rh4 rh4Var = this.b;
                                    if (z3) {
                                        rh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                    }
                                    rh4Var.s(str8, str4, tLObject2, tL_error, true, false);
                                    break;
                                case 18:
                                    this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                    break;
                                case 19:
                                    this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                    break;
                                case 20:
                                    this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                    break;
                                case 21:
                                    this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                    break;
                                case 22:
                                    this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                    break;
                                case 23:
                                    this.b.s(str8, str4, tLObject2, tL_error, true, false);
                                    break;
                                default:
                                    this.b.s(str8, str4, tLObject2, tL_error, true, false);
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
                if (!(obj2 instanceof ifb)) {
                }
            }
        }
        obj2 = obj;
        o = o(obj2);
        if (o != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0077, code lost:
    
        if ((r2 instanceof org.telegram.tgnet.TLRPC.TL_inputMediaPoll) == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0090, code lost:
    
        if ((r5 instanceof org.telegram.tgnet.TLRPC.TL_inputMediaPoll) == false) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(final Object[] objArr) {
        boolean z;
        final byte b = 0;
        Object obj = objArr[0];
        boolean z2 = obj instanceof kac;
        final byte b2 = 1;
        HashMap hashMap = this.d;
        if (z2) {
            v5e v5eVar = (v5e) objArr[1];
            Object[] objArr2 = (Object[]) hashMap.get(v5eVar);
            if (objArr2 != null) {
                hashMap.remove(v5eVar);
                nm.h3(new jh4(this, v5eVar, objArr2, b2));
                return;
            }
            return;
        }
        boolean z3 = obj instanceof TLRPC.TL_inputMediaDocument;
        if (z3 || (obj instanceof TLRPC.TL_inputMediaPhoto)) {
            Object obj2 = objArr[1];
            if (obj2 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) obj2;
                Object[] objArr3 = (Object[]) hashMap.get(tL_messages_sendMedia);
                if (objArr3 != null) {
                    hashMap.remove(tL_messages_sendMedia);
                    nm.h3(new kh4(this, tL_messages_sendMedia, objArr3, b2));
                    return;
                }
                return;
            }
        }
        if (z3 || (obj instanceof TLRPC.TL_inputMediaPhoto)) {
            Object obj3 = objArr[1];
            if (obj3 instanceof wwd) {
                wwd wwdVar = (wwd) obj3;
                Object[] objArr4 = (Object[]) hashMap.get(wwdVar);
                if (objArr4 != null) {
                    hashMap.remove(wwdVar);
                    nm.h3(new lh4(this, wwdVar, objArr4, b2));
                    return;
                }
                return;
            }
        }
        if (obj instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.InputMedia inputMedia = ((TLRPC.TL_messages_sendMedia) obj).media;
            if (!(inputMedia instanceof TLRPC.TL_inputMediaPaidMedia)) {
            }
        }
        boolean z4 = obj instanceof xzd;
        if (!z4 && !((z = obj instanceof jyd))) {
            if (obj instanceof wwd) {
                TLRPC.InputMedia inputMedia2 = ((wwd) obj).media;
                if (!(inputMedia2 instanceof TLRPC.TL_inputMediaPaidMedia)) {
                }
            }
            if (!z4 && !z) {
                if ((obj instanceof i5e) || (obj instanceof j5e) || (obj instanceof nce) || (obj instanceof a0e)) {
                    return;
                }
                if (obj instanceof h0e) {
                    getConnectionsManager().sendRequest((h0e) obj, (RequestDelegate) objArr[1]);
                    return;
                }
                Object obj4 = objArr[1];
                if (obj4 instanceof ag4) {
                    ag4 ag4Var = (ag4) obj4;
                    ag4Var.z0 = false;
                    ug4.d("debug_loading: " + ag4Var.I0.getName() + " reference can't update: fail operation ");
                    ag4Var.j(0, false);
                    return;
                }
                return;
            }
            nm.h3(new Runnable(this) { // from class: nh4
                public final /* synthetic */ rh4 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    Object[] objArr5 = objArr;
                    rh4 rh4Var = this.b;
                    switch (b3) {
                        case 0:
                            rh4Var.getSendMessagesHelper().N((TLMethod) objArr5[0], (dc7) objArr5[1], (String) objArr5[2], (aha) objArr5[3], ((Boolean) objArr5[4]).booleanValue(), (aha) objArr5[5], null, null, ((Boolean) objArr5[6]).booleanValue());
                            break;
                        default:
                            rh4Var.getSendMessagesHelper().N((TLMethod) objArr5[0], (dc7) objArr5[1], (String) objArr5[2], (aha) objArr5[3], ((Boolean) objArr5[4]).booleanValue(), (aha) objArr5[5], null, null, ((Boolean) objArr5[6]).booleanValue());
                            break;
                    }
                }
            });
            return;
        }
        nm.h3(new Runnable(this) { // from class: nh4
            public final /* synthetic */ rh4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                Object[] objArr5 = objArr;
                rh4 rh4Var = this.b;
                switch (b3) {
                    case 0:
                        rh4Var.getSendMessagesHelper().N((TLMethod) objArr5[0], (dc7) objArr5[1], (String) objArr5[2], (aha) objArr5[3], ((Boolean) objArr5[4]).booleanValue(), (aha) objArr5[5], null, null, ((Boolean) objArr5[6]).booleanValue());
                        break;
                    default:
                        rh4Var.getSendMessagesHelper().N((TLMethod) objArr5[0], (dc7) objArr5[1], (String) objArr5[2], (aha) objArr5[3], ((Boolean) objArr5[4]).booleanValue(), (aha) objArr5[5], null, null, ((Boolean) objArr5[6]).booleanValue());
                        break;
                }
            }
        });
    }
}
