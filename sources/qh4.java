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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qh4 extends ph0 {
    public static volatile qh4[] s = new qh4[4];
    public final HashMap a;
    public final HashMap b;
    public final HashMap c;
    public final HashMap d;
    public long e;
    public final ArrayList f;
    public final ArrayList h;
    public final ArrayList n;
    public final ArrayList r;

    public qh4(int i) {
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

    public static byte[] f(j2d j2dVar, q3c q3cVar, boolean[] zArr, q3c[] q3cVarArr) {
        byte[] g = g(j2dVar.document, null, q3cVar, zArr, q3cVarArr);
        if (g != null) {
            return g;
        }
        byte[] i = i(j2dVar.photo, q3cVar, zArr, q3cVarArr);
        if (i != null) {
            return i;
        }
        if (!j2dVar.attributes.isEmpty()) {
            int size = j2dVar.attributes.size();
            for (int i2 = 0; i2 < size; i2++) {
                TLRPC.WebPageAttribute webPageAttribute = j2dVar.attributes.get(i2);
                if (webPageAttribute instanceof TLRPC.TL_webPageAttributeTheme) {
                    TLRPC.TL_webPageAttributeTheme tL_webPageAttributeTheme = (TLRPC.TL_webPageAttributeTheme) webPageAttribute;
                    int size2 = tL_webPageAttributeTheme.documents.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        byte[] g2 = g(tL_webPageAttributeTheme.documents.get(i3), null, q3cVar, zArr, q3cVarArr);
                        if (g2 != null) {
                            return g2;
                        }
                    }
                }
            }
        }
        fhc fhcVar = j2dVar.cached_page;
        if (fhcVar != null) {
            int size3 = fhcVar.documents.size();
            int i4 = 0;
            while (true) {
                fhc fhcVar2 = j2dVar.cached_page;
                if (i4 < size3) {
                    byte[] g3 = g(fhcVar2.documents.get(i4), null, q3cVar, zArr, q3cVarArr);
                    if (g3 != null) {
                        return g3;
                    }
                    i4++;
                } else {
                    int size4 = fhcVar2.photos.size();
                    for (int i5 = 0; i5 < size4; i5++) {
                        byte[] i6 = i(j2dVar.cached_page.photos.get(i5), q3cVar, zArr, q3cVarArr);
                        if (i6 != null) {
                            return i6;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static byte[] g(TLRPC.Document document, ArrayList arrayList, q3c q3cVar, boolean[] zArr, q3c[] q3cVarArr) {
        if (document != null && q3cVar != null) {
            if (!(q3cVar instanceof r3c)) {
                int size = document.thumbs.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.PhotoSize photoSize = document.thumbs.get(i);
                    byte[] h = (photoSize == null || !(q3cVar instanceof t3c)) ? null : h(photoSize.location, q3cVar, zArr);
                    if (zArr != null && zArr[0]) {
                        r3c r3cVar = new r3c();
                        q3cVarArr[0] = r3cVar;
                        r3cVar.id = document.id;
                        r3cVar.volume_id = q3cVar.volume_id;
                        r3cVar.local_id = q3cVar.local_id;
                        r3cVar.access_hash = document.access_hash;
                        byte[] bArr = document.file_reference;
                        r3cVar.file_reference = bArr;
                        r3cVar.thumb_size = photoSize.type;
                        return bArr;
                    }
                    if (h != null) {
                        return h;
                    }
                }
            } else if (document.id == q3cVar.id) {
                if (zArr != null && q3cVarArr != null && document.access_hash != q3cVar.access_hash) {
                    r3c r3cVar2 = new r3c();
                    r3cVar2.id = document.id;
                    r3cVar2.access_hash = document.access_hash;
                    r3cVar2.file_reference = document.file_reference;
                    r3cVar2.thumb_size = q3cVar.thumb_size;
                    q3cVarArr[0] = r3cVar2;
                    zArr[0] = true;
                }
                return document.file_reference;
            }
            if (arrayList != null) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    byte[] g = g((TLRPC.Document) arrayList.get(i2), null, q3cVar, zArr, q3cVarArr);
                    if (g != null) {
                        return g;
                    }
                }
            }
        }
        return null;
    }

    public static byte[] h(TLRPC.FileLocation fileLocation, q3c q3cVar, boolean[] zArr) {
        if (fileLocation == null || !(q3cVar instanceof t3c) || fileLocation.local_id != q3cVar.local_id || fileLocation.volume_id != q3cVar.volume_id) {
            return null;
        }
        byte[] bArr = fileLocation.file_reference;
        if (bArr == null && zArr != null) {
            zArr[0] = true;
        }
        return bArr;
    }

    public static byte[] i(TLRPC.Photo photo, q3c q3cVar, boolean[] zArr, q3c[] q3cVarArr) {
        if (photo != null) {
            if (q3cVar instanceof w3c) {
                if (photo.id == q3cVar.id) {
                    return photo.file_reference;
                }
            } else if (q3cVar instanceof t3c) {
                int size = photo.sizes.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.PhotoSize photoSize = photo.sizes.get(i);
                    byte[] h = photoSize != null ? h(photoSize.location, q3cVar, zArr) : null;
                    if (zArr != null && zArr[0]) {
                        w3c w3cVar = new w3c();
                        q3cVarArr[0] = w3cVar;
                        w3cVar.id = photo.id;
                        w3cVar.volume_id = q3cVar.volume_id;
                        w3cVar.local_id = q3cVar.local_id;
                        w3cVar.access_hash = photo.access_hash;
                        byte[] bArr = photo.file_reference;
                        w3cVar.file_reference = bArr;
                        w3cVar.thumb_size = photoSize.type;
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

    public static byte[] j(TLRPC.MessageMedia messageMedia, q3c q3cVar, boolean[] zArr, q3c[] q3cVarArr) {
        TLRPC.Photo photo;
        byte[] bArr = null;
        if (messageMedia == null) {
            return null;
        }
        TLRPC.Document document = messageMedia.document;
        if (document != null) {
            bArr = g(document, messageMedia.alt_documents, q3cVar, zArr, q3cVarArr);
        } else {
            s0c s0cVar = messageMedia.game;
            if (s0cVar != null) {
                bArr = g(s0cVar.document, null, q3cVar, zArr, q3cVarArr);
                if (bArr == null) {
                    bArr = i(messageMedia.game.photo, q3cVar, zArr, q3cVarArr);
                }
            } else {
                TLRPC.Photo photo2 = messageMedia.photo;
                if (photo2 != null) {
                    bArr = i(photo2, q3cVar, zArr, q3cVarArr);
                } else {
                    j2d j2dVar = messageMedia.webpage;
                    if (j2dVar != null) {
                        bArr = f(j2dVar, q3cVar, zArr, q3cVarArr);
                    }
                }
            }
        }
        return (bArr != null || (photo = messageMedia.video_cover) == null) ? bArr : i(photo, q3cVar, zArr, q3cVarArr);
    }

    public static byte[] k(TLRPC.TL_messageMediaPoll tL_messageMediaPoll, q3c q3cVar, boolean[] zArr, q3c[] q3cVarArr) {
        ArrayList<TLRPC.PollAnswer> arrayList;
        rjc rjcVar;
        TLRPC.MessageMedia messageMedia;
        if (tL_messageMediaPoll == null) {
            return null;
        }
        byte[] j = j(tL_messageMediaPoll.attached_media, q3cVar, zArr, q3cVarArr);
        if (j == null && (rjcVar = tL_messageMediaPoll.results) != null && (messageMedia = rjcVar.solution_media) != null) {
            j = j(messageMedia, q3cVar, zArr, q3cVarArr);
        }
        if (j == null && (arrayList = tL_messageMediaPoll.poll.answers) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.PollAnswer pollAnswer = arrayList.get(i);
                i++;
                j = j(pollAnswer.media, q3cVar, zArr, q3cVarArr);
                if (j != null) {
                    break;
                }
            }
        }
        return j;
    }

    public static byte[] l(ylc ylcVar, q3c q3cVar, boolean[] zArr, q3c[] q3cVarArr) {
        if (ylcVar == null) {
            return null;
        }
        ArrayList<TLRPC.Photo> arrayList = ylcVar.photos;
        int size = arrayList.size();
        int i = 0;
        byte[] bArr = null;
        int i2 = 0;
        while (i2 < size) {
            TLRPC.Photo photo = arrayList.get(i2);
            i2++;
            bArr = i(photo, q3cVar, zArr, q3cVarArr);
            if (bArr != null) {
                return bArr;
            }
        }
        ArrayList<TLRPC.Document> arrayList2 = ylcVar.documents;
        int size2 = arrayList2.size();
        while (i < size2) {
            TLRPC.Document document = arrayList2.get(i);
            i++;
            bArr = g(document, null, q3cVar, zArr, q3cVarArr);
            if (bArr != null) {
                break;
            }
        }
        return bArr;
    }

    public static qh4 n(int i) {
        qh4 qh4Var;
        qh4 qh4Var2 = s[i];
        if (qh4Var2 != null) {
            return qh4Var2;
        }
        synchronized (qh4.class) {
            qh4Var = s[i];
            if (qh4Var == null) {
                qh4[] qh4VarArr = s;
                qh4 qh4Var3 = new qh4(i);
                qh4VarArr[i] = qh4Var3;
                qh4Var = qh4Var3;
            }
        }
        return qh4Var;
    }

    public static String o(Object obj) {
        TLRPC.Message message;
        hfc hfcVar;
        cic cicVar;
        if (obj instanceof odb) {
            odb odbVar = (odb) obj;
            if (odbVar.a == null) {
                tg4.b("failed request reference can't find list in botpreview");
                return null;
            }
            TLRPC.MessageMedia messageMedia = odbVar.media;
            if (messageMedia.document != null) {
                return "botstory_doc_" + odbVar.media.document.id;
            }
            if (messageMedia.photo != null) {
                return "botstory_photo_" + odbVar.media.photo.id;
            }
            return "botstory_" + odbVar.id;
        }
        if (obj instanceof TL_stories.StoryItem) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
            if (storyItem.dialogId == 0) {
                tg4.b("failed request reference can't find dialogId");
                return null;
            }
            return "story_" + storyItem.dialogId + "_" + storyItem.id;
        }
        if (obj instanceof TLRPC.TL_help_premiumPromo) {
            return "premium_promo";
        }
        if (obj instanceof dqb) {
            return "available_reaction_" + ((dqb) obj).reaction;
        }
        if (obj instanceof oqb) {
            return "bot_info_" + ((oqb) obj).user_id;
        }
        if (obj instanceof spb) {
            return ss6.n(((ppb) obj).bot_id, "attach_menu_bot_");
        }
        if (obj instanceof xa7) {
            xa7 xa7Var = (xa7) obj;
            long w0 = xa7.w0(xa7Var.k);
            if (xa7Var.D == 29 && (message = xa7Var.k) != null && (hfcVar = message.fwd_from) != null && (cicVar = hfcVar.from_id) != null) {
                w0 = fj3.n(cicVar);
            }
            return "message" + xa7Var.Q1() + "_" + w0 + "_" + xa7Var.r1 + "_" + xa7.N1(xa7Var.k);
        }
        if (obj instanceof TLRPC.Message) {
            TLRPC.Message message2 = (TLRPC.Message) obj;
            cic cicVar2 = message2.peer_id;
            return "message" + message2.id + "_" + (cicVar2 != null ? cicVar2.channel_id : 0L) + "_" + message2.from_scheduled;
        }
        if (obj instanceof j2d) {
            return "webpage" + ((j2d) obj).id;
        }
        if (obj instanceof qzc) {
            return "user" + ((qzc) obj).id;
        }
        if (obj instanceof tub) {
            return "chat" + ((tub) obj).id;
        }
        if (obj instanceof String) {
            return "str".concat((String) obj);
        }
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            return "set" + ((TLRPC.TL_messages_stickerSet) obj).set.id;
        }
        if (obj instanceof rrc) {
            return "set" + ((rrc) obj).set.id;
        }
        if (obj instanceof x7c) {
            return "set" + ((x7c) obj).id;
        }
        if (obj instanceof w1d) {
            return "wallpaper" + ((w1d) obj).id;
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
        if ((obj2 instanceof y2e) || (((z = obj2 instanceof TLRPC.TL_messages_sendMedia)) && (((TLRPC.TL_messages_sendMedia) obj2).media instanceof TLRPC.TL_inputMediaPaidMedia) && (obj instanceof ArrayList))) {
            return null;
        }
        if (z && (((TLRPC.TL_messages_sendMedia) obj2).media instanceof TLRPC.TL_inputMediaPoll) && (obj instanceof ArrayList)) {
            return null;
        }
        boolean z2 = obj2 instanceof bud;
        if (z2 && (((bud) obj2).media instanceof TLRPC.TL_inputMediaPaidMedia) && (obj instanceof ArrayList)) {
            return null;
        }
        if (z2 && (((bud) obj2).media instanceof TLRPC.TL_inputMediaPoll) && (obj instanceof ArrayList)) {
            return null;
        }
        if (obj2 instanceof odb) {
            odb odbVar = (odb) obj2;
            TLRPC.MessageMedia messageMedia = odbVar.media;
            if (messageMedia.document != null) {
                r3c r3cVar = new r3c();
                r3cVar.id = odbVar.media.document.id;
                return new Pair(r3cVar, "botstory_doc_" + odbVar.media.document.id);
            }
            if (messageMedia.photo == null) {
                return new Pair(new r3c(), "botstory_" + odbVar.id);
            }
            w3c w3cVar = new w3c();
            w3cVar.id = odbVar.media.photo.id;
            return new Pair(w3cVar, "botstory_photo_" + odbVar.media.photo.id);
        }
        if (obj2 instanceof TL_stories.TL_storyItem) {
            TL_stories.TL_storyItem tL_storyItem = (TL_stories.TL_storyItem) obj2;
            r3c r3cVar2 = new r3c();
            r3cVar2.id = tL_storyItem.media.document.id;
            return new Pair(r3cVar2, "story_" + tL_storyItem.id);
        }
        if (obj2 instanceof t7c) {
            TLRPC.InputMedia inputMedia = ((t7c) obj2).media;
            if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                TLRPC.TL_inputMediaDocument tL_inputMediaDocument = (TLRPC.TL_inputMediaDocument) inputMedia;
                r3c r3cVar3 = new r3c();
                r3cVar3.id = tL_inputMediaDocument.id.id;
                return new Pair(r3cVar3, "file_" + tL_inputMediaDocument.id.id);
            }
            if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = (TLRPC.TL_inputMediaPhoto) inputMedia;
                w3c w3cVar2 = new w3c();
                w3cVar2.id = tL_inputMediaPhoto.id.id;
                return new Pair(w3cVar2, "photo_" + tL_inputMediaPhoto.id.id);
            }
        } else {
            if (obj2 instanceof TLRPC.TL_inputMediaDocument) {
                TLRPC.TL_inputMediaDocument tL_inputMediaDocument2 = (TLRPC.TL_inputMediaDocument) obj2;
                r3c r3cVar4 = new r3c();
                r3cVar4.id = tL_inputMediaDocument2.id.id;
                return new Pair(r3cVar4, "file_" + tL_inputMediaDocument2.id.id);
            }
            if (obj2 instanceof TLRPC.TL_inputMediaPhoto) {
                TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto2 = (TLRPC.TL_inputMediaPhoto) obj2;
                w3c w3cVar3 = new w3c();
                w3cVar3.id = tL_inputMediaPhoto2.id.id;
                return new Pair(w3cVar3, "photo_" + tL_inputMediaPhoto2.id.id);
            }
            if (z) {
                TLRPC.InputMedia inputMedia2 = ((TLRPC.TL_messages_sendMedia) obj2).media;
                if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument3 = (TLRPC.TL_inputMediaDocument) inputMedia2;
                    r3c r3cVar5 = new r3c();
                    r3cVar5.id = tL_inputMediaDocument3.id.id;
                    return new Pair(r3cVar5, "file_" + tL_inputMediaDocument3.id.id);
                }
                if (inputMedia2 instanceof TLRPC.TL_inputMediaPhoto) {
                    TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto3 = (TLRPC.TL_inputMediaPhoto) inputMedia2;
                    w3c w3cVar4 = new w3c();
                    w3cVar4.id = tL_inputMediaPhoto3.id.id;
                    return new Pair(w3cVar4, "photo_" + tL_inputMediaPhoto3.id.id);
                }
                if (inputMedia2 instanceof TLRPC.TL_inputMediaPaidMedia) {
                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) inputMedia2;
                    if (!(obj instanceof ArrayList) && tL_inputMediaPaidMedia.extended_media.size() == 1) {
                        TLRPC.InputMedia inputMedia3 = tL_inputMediaPaidMedia.extended_media.get(0);
                        if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                            TLRPC.TL_inputMediaDocument tL_inputMediaDocument4 = (TLRPC.TL_inputMediaDocument) inputMedia3;
                            r3c r3cVar6 = new r3c();
                            r3cVar6.id = tL_inputMediaDocument4.id.id;
                            return new Pair(r3cVar6, "file_" + tL_inputMediaDocument4.id.id);
                        }
                        if (inputMedia3 instanceof TLRPC.TL_inputMediaPhoto) {
                            TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto4 = (TLRPC.TL_inputMediaPhoto) inputMedia3;
                            w3c w3cVar5 = new w3c();
                            w3cVar5.id = tL_inputMediaPhoto4.id.id;
                            return new Pair(w3cVar5, "photo_" + tL_inputMediaPhoto4.id.id);
                        }
                    }
                }
            } else if (z2) {
                TLRPC.InputMedia inputMedia4 = ((bud) obj2).media;
                if (inputMedia4 instanceof TLRPC.TL_inputMediaDocument) {
                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument5 = (TLRPC.TL_inputMediaDocument) inputMedia4;
                    r3c r3cVar7 = new r3c();
                    r3cVar7.id = tL_inputMediaDocument5.id.id;
                    return new Pair(r3cVar7, "file_" + tL_inputMediaDocument5.id.id);
                }
                if (inputMedia4 instanceof TLRPC.TL_inputMediaPhoto) {
                    TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto5 = (TLRPC.TL_inputMediaPhoto) inputMedia4;
                    w3c w3cVar6 = new w3c();
                    w3cVar6.id = tL_inputMediaPhoto5.id.id;
                    return new Pair(w3cVar6, "photo_" + tL_inputMediaPhoto5.id.id);
                }
                if (inputMedia4 instanceof TLRPC.TL_inputMediaPaidMedia) {
                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia2 = (TLRPC.TL_inputMediaPaidMedia) inputMedia4;
                    if (!(obj instanceof ArrayList) && tL_inputMediaPaidMedia2.extended_media.size() == 1) {
                        TLRPC.InputMedia inputMedia5 = tL_inputMediaPaidMedia2.extended_media.get(0);
                        if (inputMedia5 instanceof TLRPC.TL_inputMediaDocument) {
                            TLRPC.TL_inputMediaDocument tL_inputMediaDocument6 = (TLRPC.TL_inputMediaDocument) inputMedia5;
                            r3c r3cVar8 = new r3c();
                            r3cVar8.id = tL_inputMediaDocument6.id.id;
                            return new Pair(r3cVar8, "file_" + tL_inputMediaDocument6.id.id);
                        }
                        if (inputMedia5 instanceof TLRPC.TL_inputMediaPhoto) {
                            TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto6 = (TLRPC.TL_inputMediaPhoto) inputMedia5;
                            w3c w3cVar7 = new w3c();
                            w3cVar7.id = tL_inputMediaPhoto6.id.id;
                            return new Pair(w3cVar7, "photo_" + tL_inputMediaPhoto6.id.id);
                        }
                    }
                }
            } else if (obj2 instanceof cxd) {
                TLRPC.InputMedia inputMedia6 = ((cxd) obj2).media;
                if (inputMedia6 instanceof TLRPC.TL_inputMediaDocument) {
                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument7 = (TLRPC.TL_inputMediaDocument) inputMedia6;
                    r3c r3cVar9 = new r3c();
                    r3cVar9.id = tL_inputMediaDocument7.id.id;
                    return new Pair(r3cVar9, "file_" + tL_inputMediaDocument7.id.id);
                }
                if (inputMedia6 instanceof TLRPC.TL_inputMediaPhoto) {
                    TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto7 = (TLRPC.TL_inputMediaPhoto) inputMedia6;
                    w3c w3cVar8 = new w3c();
                    w3cVar8.id = tL_inputMediaPhoto7.id.id;
                    return new Pair(w3cVar8, "photo_" + tL_inputMediaPhoto7.id.id);
                }
            } else {
                if (obj2 instanceof e6c) {
                    e6c e6cVar = (e6c) obj2;
                    w3c w3cVar9 = new w3c();
                    w3cVar9.id = e6cVar.id;
                    return new Pair(w3cVar9, "photo_" + e6cVar.id);
                }
                if (obj2 instanceof h3c) {
                    h3c h3cVar = (h3c) obj2;
                    r3c r3cVar10 = new r3c();
                    r3cVar10.id = h3cVar.id;
                    return new Pair(r3cVar10, "file_" + h3cVar.id);
                }
                if (obj2 instanceof ovd) {
                    TLRPC.InputMedia inputMedia7 = ((ovd) obj2).answer.input_media;
                    if (inputMedia7 instanceof TLRPC.TL_inputMediaDocument) {
                        TLRPC.TL_inputMediaDocument tL_inputMediaDocument8 = (TLRPC.TL_inputMediaDocument) inputMedia7;
                        r3c r3cVar11 = new r3c();
                        r3cVar11.id = tL_inputMediaDocument8.id.id;
                        return new Pair(r3cVar11, "file_" + tL_inputMediaDocument8.id.id);
                    }
                    if (inputMedia7 instanceof TLRPC.TL_inputMediaPhoto) {
                        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto8 = (TLRPC.TL_inputMediaPhoto) inputMedia7;
                        w3c w3cVar10 = new w3c();
                        w3cVar10.id = tL_inputMediaPhoto8.id.id;
                        return new Pair(w3cVar10, "photo_" + tL_inputMediaPhoto8.id.id);
                    }
                } else {
                    if (obj2 instanceof l2e) {
                        l2e l2eVar = (l2e) obj2;
                        r3c r3cVar12 = new r3c();
                        r3cVar12.id = l2eVar.id.id;
                        return new Pair(r3cVar12, "file_" + l2eVar.id.id);
                    }
                    if (obj2 instanceof m2e) {
                        m2e m2eVar = (m2e) obj2;
                        r3c r3cVar13 = new r3c();
                        r3cVar13.id = m2eVar.id.id;
                        return new Pair(r3cVar13, "file_" + m2eVar.id.id);
                    }
                    if (obj2 instanceof q9e) {
                        q9e q9eVar = (q9e) obj2;
                        r3c r3cVar14 = new r3c();
                        r3cVar14.id = q9eVar.sticker.document.id;
                        return new Pair(r3cVar14, "file_" + q9eVar.sticker.document.id);
                    }
                    if (obj2 instanceof fxd) {
                        fxd fxdVar = (fxd) obj2;
                        r3c r3cVar15 = new r3c();
                        r3cVar15.id = fxdVar.id.id;
                        return new Pair(r3cVar15, "file_" + fxdVar.id.id);
                    }
                    if (obj2 instanceof mxd) {
                        j8c j8cVar = ((mxd) obj2).media;
                        if (j8cVar instanceof k8c) {
                            k8c k8cVar = (k8c) j8cVar;
                            r3c r3cVar16 = new r3c();
                            r3cVar16.id = k8cVar.id.id;
                            return new Pair(r3cVar16, "file_" + k8cVar.id.id);
                        }
                        if (j8cVar instanceof l8c) {
                            l8c l8cVar = (l8c) j8cVar;
                            w3c w3cVar11 = new w3c();
                            w3cVar11.id = l8cVar.id.id;
                            return new Pair(w3cVar11, "photo_" + l8cVar.id.id);
                        }
                    } else {
                        if (obj2 instanceof t3c) {
                            t3c t3cVar = (t3c) obj2;
                            return new Pair(t3cVar, "loc_" + t3cVar.local_id + "_" + t3cVar.volume_id);
                        }
                        if (obj2 instanceof r3c) {
                            r3c r3cVar17 = (r3c) obj2;
                            return new Pair(r3cVar17, "file_" + r3cVar17.id);
                        }
                        if (obj2 instanceof w3c) {
                            w3c w3cVar12 = (w3c) obj2;
                            return new Pair(w3cVar12, "photo_" + w3cVar12.id);
                        }
                        if (obj2 instanceof v3c) {
                            v3c v3cVar = (v3c) obj2;
                            return new Pair(v3cVar, "avatar_" + v3cVar.id);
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
    public static boolean w(byte[] bArr, q3c q3cVar, q3c q3cVar2, Object... objArr) {
        String str;
        Object obj = objArr[0];
        if (obj instanceof TL_stories.TL_storyItem) {
            ((TL_stories.TL_storyItem) obj).media.document.file_reference = bArr;
            return true;
        }
        if (!(obj instanceof t7c)) {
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
                if (obj4 instanceof bud) {
                    if (((bud) obj4).media instanceof TLRPC.TL_inputMediaPaidMedia) {
                        if (!(obj instanceof TLRPC.TL_inputMediaPhoto)) {
                        }
                    }
                }
            }
            if (objArr.length >= 2) {
                Object obj5 = objArr[1];
                if (obj5 instanceof bud) {
                    if (((bud) obj5).media instanceof TLRPC.TL_inputMediaPoll) {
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
            } else if (obj instanceof bud) {
                TLRPC.InputMedia inputMedia2 = ((bud) obj).media;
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
            } else if (obj instanceof cxd) {
                TLRPC.InputMedia inputMedia3 = ((cxd) obj).media;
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
            } else if (obj instanceof ovd) {
                TLRPC.InputMedia inputMedia4 = ((ovd) obj).answer.input_media;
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
            } else if (obj instanceof l2e) {
                l2e l2eVar = (l2e) obj;
                if (!Arrays.equals(l2eVar.id.file_reference, bArr)) {
                    l2eVar.id.file_reference = bArr;
                    return true;
                }
            } else if (obj instanceof m2e) {
                m2e m2eVar = (m2e) obj;
                if (!Arrays.equals(m2eVar.id.file_reference, bArr)) {
                    m2eVar.id.file_reference = bArr;
                    return true;
                }
            } else if (obj instanceof q9e) {
                q9e q9eVar = (q9e) obj;
                if (!Arrays.equals(q9eVar.sticker.document.file_reference, bArr)) {
                    q9eVar.sticker.document.file_reference = bArr;
                    return true;
                }
            } else if (obj instanceof fxd) {
                fxd fxdVar = (fxd) obj;
                if (!Arrays.equals(fxdVar.id.file_reference, bArr)) {
                    fxdVar.id.file_reference = bArr;
                    return true;
                }
            } else {
                if (!(obj instanceof mxd)) {
                    Object obj6 = objArr[1];
                    if (obj6 instanceof zf4) {
                        zf4 zf4Var = (zf4) obj6;
                        if (q3cVar != null) {
                            if (!Arrays.equals(zf4Var.U.file_reference, q3cVar.file_reference)) {
                                str = y21.a ? Utilities.f(zf4Var.U.file_reference) : null;
                                zf4Var.U = q3cVar;
                                if (y21.a) {
                                    r1 = Utilities.f(q3cVar.file_reference);
                                }
                                if (y21.a) {
                                    tg4.b("debug_loading: from fileref cache updated fileref from " + str + " to " + r1);
                                }
                            }
                        } else if (!Arrays.equals(q3cVar2.file_reference, bArr)) {
                            String f = y21.a ? Utilities.f(zf4Var.U.file_reference) : null;
                            q3c q3cVar3 = zf4Var.U;
                            q3cVar2.file_reference = bArr;
                            q3cVar3.file_reference = bArr;
                            r1 = y21.a ? Utilities.f(bArr) : null;
                            str = f;
                            if (y21.a) {
                            }
                        }
                    }
                    return true;
                }
                j8c j8cVar = ((mxd) obj).media;
                if (!(j8cVar instanceof k8c)) {
                    if (j8cVar instanceof l8c) {
                        l8c l8cVar = (l8c) j8cVar;
                        if (!Arrays.equals(l8cVar.id.file_reference, bArr)) {
                            l8cVar.id.file_reference = bArr;
                            return true;
                        }
                    }
                    return true;
                }
                k8c k8cVar = (k8c) j8cVar;
                if (!Arrays.equals(k8cVar.id.file_reference, bArr)) {
                    k8cVar.id.file_reference = bArr;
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
            ph4 ph4Var = (ph4) arrayList.get(i);
            s(ph4Var.a, ph4Var.b, tLObject, tL_error, i == size + (-1), false);
            i++;
        }
        arrayList.clear();
    }

    public final nh4 b(String str) {
        HashMap hashMap = this.c;
        nh4 nh4Var = (nh4) hashMap.get(str);
        if (nh4Var == null || Math.abs(System.currentTimeMillis() - nh4Var.b) < 60000) {
            return nh4Var;
        }
        hashMap.remove(str);
        return null;
    }

    public final byte[] d(tub tubVar, q3c q3cVar, boolean[] zArr, q3c[] q3cVarArr) {
        TLRPC.ChatPhoto chatPhoto;
        if (tubVar == null || (chatPhoto = tubVar.photo) == null) {
            return null;
        }
        if (!(q3cVar instanceof t3c) && !(q3cVar instanceof v3c)) {
            return null;
        }
        if (q3cVar instanceof v3c) {
            zArr[0] = true;
            if (q(null, tubVar, false, q3cVar, q3cVarArr, zArr)) {
                return new byte[0];
            }
            return null;
        }
        byte[] h = h(chatPhoto.photo_small, q3cVar, zArr);
        if (q(null, tubVar, false, q3cVar, q3cVarArr, zArr)) {
            return new byte[0];
        }
        if (h == null) {
            return q(null, tubVar, true, q3cVar, q3cVarArr, zArr) ? new byte[0] : h(tubVar.photo.photo_big, q3cVar, zArr);
        }
        return h;
    }

    public final byte[] e(qzc qzcVar, q3c q3cVar, boolean[] zArr, q3c[] q3cVarArr) {
        TLRPC.UserProfilePhoto userProfilePhoto = qzcVar.photo;
        if (userProfilePhoto == null || !(q3cVar instanceof t3c)) {
            return null;
        }
        byte[] h = h(userProfilePhoto.photo_small, q3cVar, zArr);
        if (q(qzcVar, null, false, q3cVar, q3cVarArr, zArr)) {
            return new byte[0];
        }
        if (h == null) {
            return q(qzcVar, null, true, q3cVar, q3cVarArr, zArr) ? new byte[0] : h(qzcVar.photo.photo_big, q3cVar, zArr);
        }
        return h;
    }

    /* JADX WARN: Removed duplicated region for block: B:187:0x02e2 A[LOOP:6: B:181:0x02b4->B:187:0x02e2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x048c A[EDGE_INSN: B:188:0x048c->B:21:0x048c BREAK  A[LOOP:6: B:181:0x02b4->B:187:0x02e2], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair m(q3c q3cVar, String str, TLObject tLObject, Object... objArr) {
        q3c[] q3cVarArr;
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
        q3c q3cVar2;
        Pair m;
        q3c q3cVar3 = null;
        if ((q3cVar instanceof t3c) || (q3cVar instanceof v3c) || (q3cVar instanceof r3c)) {
            q3cVarArr = new q3c[1];
            zArr = new boolean[1];
        } else {
            q3cVarArr = null;
            zArr = null;
        }
        if (str == null || (m = m(q3cVar, null, tLObject, objArr)) == null) {
            bArr = null;
        } else {
            bArr = (byte[]) m.first;
            Object obj = m.second;
            if (obj != null && q3cVarArr != null) {
                q3cVarArr[0] = (q3c) obj;
            }
        }
        if (tLObject instanceof odb) {
            TLRPC.MessageMedia messageMedia3 = ((odb) tLObject).media;
            TLRPC.Document document2 = messageMedia3.document;
            if (document2 != null) {
                bArr = g(document2, messageMedia3.alt_documents, q3cVar, zArr, q3cVarArr);
            } else {
                TLRPC.Photo photo3 = messageMedia3.photo;
                if (photo3 != null) {
                    bArr = i(photo3, q3cVar, zArr, q3cVarArr);
                }
            }
        } else if (tLObject instanceof pcd) {
            pcd pcdVar = (pcd) tLObject;
            if (pcdVar.messages.isEmpty()) {
                boolean z = y21.a;
                tg4.b("empty messages, file ref not found");
            } else {
                int size = pcdVar.messages.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.Message message = pcdVar.messages.get(i2);
                    TLRPC.MessageMedia messageMedia4 = message.media;
                    if (messageMedia4 instanceof TLRPC.TL_messageMediaPaidMedia) {
                        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) messageMedia4;
                        for (0; i < tL_messageMediaPaidMedia.extended_media.size(); i + 1) {
                            efc efcVar = tL_messageMediaPaidMedia.extended_media.get(i);
                            if (efcVar instanceof ffc) {
                                bArr = j(((ffc) efcVar).media, q3cVar, zArr, q3cVarArr);
                            }
                            i = bArr == null ? i + 1 : 0;
                        }
                    } else {
                        ylc ylcVar = message.rich_message;
                        if (ylcVar != null) {
                            bArr = l(ylcVar, q3cVar, zArr, q3cVarArr);
                        } else if (messageMedia4 instanceof TLRPC.TL_messageMediaPoll) {
                            bArr = k((TLRPC.TL_messageMediaPoll) messageMedia4, q3cVar, zArr, q3cVarArr);
                        } else if (messageMedia4 != null) {
                            bArr = j(messageMedia4, q3cVar, zArr, q3cVarArr);
                        } else {
                            ibc ibcVar = message.action;
                            if ((ibcVar instanceof ybc) || (ibcVar instanceof sec)) {
                                bArr = i(ibcVar.photo, q3cVar, zArr, q3cVarArr);
                            }
                        }
                    }
                }
                if (bArr == null) {
                    getMessagesStorage().w1(pcdVar.messages.get(0), pcdVar.users, pcdVar.chats, true);
                    boolean z2 = y21.a;
                    tg4.b("file ref not found in messages, replacing message");
                }
            }
        } else if (tLObject instanceof TLRPC.TL_help_premiumPromo) {
            ArrayList<TLRPC.Document> arrayList = ((TLRPC.TL_help_premiumPromo) tLObject).videos;
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                TLRPC.Document document3 = arrayList.get(i3);
                i3++;
                bArr = g(document3, null, q3cVar, zArr, q3cVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof gad) {
            gad gadVar = (gad) tLObject;
            getMediaDataController().A1(gadVar.hash, (int) (System.currentTimeMillis() / 1000), gadVar.reactions, false);
            ArrayList<dqb> arrayList2 = gadVar.reactions;
            int size3 = arrayList2.size();
            int i4 = 0;
            while (i4 < size3) {
                dqb dqbVar = arrayList2.get(i4);
                i4++;
                dqb dqbVar2 = dqbVar;
                byte[] g = g(dqbVar2.static_icon, null, q3cVar, zArr, q3cVarArr);
                if (g != null || (g = g(dqbVar2.appear_animation, null, q3cVar, zArr, q3cVarArr)) != null || (g = g(dqbVar2.select_animation, null, q3cVar, zArr, q3cVarArr)) != null || (g = g(dqbVar2.activate_animation, null, q3cVar, zArr, q3cVarArr)) != null || (g = g(dqbVar2.effect_animation, null, q3cVar, zArr, q3cVarArr)) != null || (g = g(dqbVar2.around_animation, null, q3cVar, zArr, q3cVarArr)) != null) {
                    bArr = g;
                    break;
                }
                bArr = g(dqbVar2.center_icon, null, q3cVar, zArr, q3cVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof vid) {
            vid vidVar = (vid) tLObject;
            getMessagesController().q4(vidVar.users, false);
            getMessagesController().j4(vidVar.chats, false);
            rzc rzcVar = vidVar.full_user;
            oqb oqbVar = rzcVar.bot_info;
            if (oqbVar != null) {
                getMessagesStorage().q2(rzcVar, true);
                if (bArr == null) {
                    bArr = g(oqbVar.description_document, null, q3cVar, zArr, q3cVarArr);
                }
                if (bArr == null) {
                    bArr = i(oqbVar.description_photo, q3cVar, zArr, q3cVarArr);
                }
            }
        } else if (tLObject instanceof vpb) {
            ArrayList<qpb> arrayList3 = ((vpb) tLObject).bot.icons;
            int size4 = arrayList3.size();
            int i5 = 0;
            while (i5 < size4) {
                qpb qpbVar = arrayList3.get(i5);
                i5++;
                bArr = g(qpbVar.icon, null, q3cVar, zArr, q3cVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof o8d) {
            o8d o8dVar = (o8d) tLObject;
            try {
                fna.f1 = o8dVar;
                fna.z();
            } catch (Exception e) {
                tg4.g(e, true);
            }
            try {
                yv7.e().k(yv7.Z4, new Object[0]);
            } catch (Exception e2) {
                tg4.g(e2, true);
            }
            try {
                TLRPC.Document document4 = o8dVar.document;
                if (document4 != null) {
                    bArr = document4.file_reference;
                    r3c r3cVar = new r3c();
                    TLRPC.Document document5 = o8dVar.document;
                    r3cVar.id = document5.id;
                    r3cVar.access_hash = document5.access_hash;
                    r3cVar.file_reference = document5.file_reference;
                    r3cVar.thumb_size = "";
                    q3cVarArr = new q3c[]{r3cVar};
                }
            } catch (Exception e3) {
                tg4.g(e3, true);
                bArr = null;
            }
            if (bArr == null) {
                bArr = g(o8dVar.document, null, q3cVar, zArr, q3cVarArr);
            }
            if (bArr == null) {
                bArr = g(o8dVar.sticker, null, q3cVar, zArr, q3cVarArr);
            }
        } else if (tLObject instanceof ked) {
            ked kedVar = (ked) tLObject;
            getMessagesController().j4(kedVar.chats, false);
            getMessagesController().q4(kedVar.users, false);
            bArr = f(kedVar.webpage, q3cVar, zArr, q3cVarArr);
        } else if (tLObject instanceof j2d) {
            bArr = f((j2d) tLObject, q3cVar, zArr, q3cVarArr);
        } else if (tLObject instanceof r4d) {
            r4d r4dVar = (r4d) tLObject;
            int size5 = r4dVar.wallpapers.size();
            for (int i6 = 0; i6 < size5; i6++) {
                bArr = g(r4dVar.wallpapers.get(i6).document, null, q3cVar, zArr, q3cVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof w1d) {
            bArr = g(((w1d) tLObject).document, null, q3cVar, zArr, q3cVarArr);
        } else if (tLObject instanceof TLRPC.TL_theme) {
            bArr = g(((TLRPC.TL_theme) tLObject).document, null, q3cVar, zArr, q3cVarArr);
        } else if (tLObject instanceof Vector) {
            Vector vector = (Vector) tLObject;
            if (!vector.objects.isEmpty()) {
                int size6 = vector.objects.size();
                for (int i7 = 0; i7 < size6; i7++) {
                    Object obj2 = vector.objects.get(i7);
                    if (obj2 instanceof xsc) {
                        d = g(((xsc) obj2).document, null, q3cVar, zArr, q3cVarArr);
                    } else if (!(obj2 instanceof qzc)) {
                        if (obj2 instanceof tub) {
                            d = d((tub) obj2, q3cVar, zArr, q3cVarArr);
                        }
                        if (bArr == null) {
                            break;
                        }
                    } else {
                        d = e((qzc) obj2, q3cVar, zArr, q3cVarArr);
                    }
                    bArr = d;
                    if (bArr == null) {
                    }
                }
            }
        } else if (tLObject instanceof vad) {
            vad vadVar = (vad) tLObject;
            if (!vadVar.chats.isEmpty()) {
                int size7 = vadVar.chats.size();
                for (int i8 = 0; i8 < size7; i8++) {
                    bArr = d(vadVar.chats.get(i8), q3cVar, zArr, q3cVarArr);
                    if (bArr != null) {
                        break;
                    }
                }
            }
        } else if (tLObject instanceof mdd) {
            mdd mddVar = (mdd) tLObject;
            int size8 = mddVar.gifs.size();
            for (int i9 = 0; i9 < size8; i9++) {
                bArr = g(mddVar.gifs.get(i9), null, q3cVar, zArr, q3cVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof TLRPC.TL_messages_stickerSet) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
            if (bArr == null) {
                int size9 = tL_messages_stickerSet.documents.size();
                for (int i10 = 0; i10 < size9; i10++) {
                    bArr = g(tL_messages_stickerSet.documents.get(i10), null, q3cVar, zArr, q3cVarArr);
                    if (bArr != null) {
                        break;
                    }
                }
            }
        } else if (tLObject instanceof fdd) {
            fdd fddVar = (fdd) tLObject;
            int size10 = fddVar.stickers.size();
            for (int i11 = 0; i11 < size10; i11++) {
                bArr = g(fddVar.stickers.get(i11), null, q3cVar, zArr, q3cVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof vbd) {
            vbd vbdVar = (vbd) tLObject;
            int size11 = vbdVar.stickers.size();
            for (int i12 = 0; i12 < size11; i12++) {
                bArr = g(vbdVar.stickers.get(i12), null, q3cVar, zArr, q3cVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof wgd) {
            wgd wgdVar = (wgd) tLObject;
            int size12 = wgdVar.photos.size();
            for (int i13 = 0; i13 < size12; i13++) {
                bArr = i(wgdVar.photos.get(i13), q3cVar, zArr, q3cVarArr);
                if (bArr != null) {
                    break;
                }
            }
        } else if (tLObject instanceof uhd) {
            uhd uhdVar = (uhd) tLObject;
            if (uhdVar.stories.isEmpty() || (messageMedia = (storyItem = uhdVar.stories.get(0)).media) == null) {
                storyItem = null;
            } else {
                if (bArr == null && (photo2 = messageMedia.photo) != null) {
                    bArr = i(photo2, q3cVar, zArr, q3cVarArr);
                }
                if (bArr == null && (photo = storyItem.media.video_cover) != null) {
                    bArr = i(photo, q3cVar, zArr, q3cVarArr);
                }
                if (bArr == null && (document = (messageMedia2 = storyItem.media).document) != null) {
                    bArr = g(document, messageMedia2.alt_documents, q3cVar, zArr, q3cVarArr);
                }
            }
            Object obj3 = objArr[1];
            if (obj3 instanceof zf4) {
                Object obj4 = ((zf4) obj3).o0;
                if (obj4 instanceof TL_stories.StoryItem) {
                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) obj4;
                    if (storyItem == null) {
                        lyc lycVar = new lyc();
                        lycVar.peer = getMessagesController().C1(storyItem2.dialogId);
                        TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                        lycVar.story = tL_storyItemDeleted;
                        tL_storyItemDeleted.id = storyItem2.id;
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(lycVar);
                        getMessagesController().e4(arrayList4, null, null, false, 0);
                    } else {
                        qzc b2 = getMessagesController().b2(Long.valueOf(storyItem2.dialogId));
                        if (b2 != null && b2.contact) {
                            gj7.w1(this.currentAccount).S1().k.k(storyItem2.dialogId, storyItem);
                        }
                    }
                    if (storyItem != null && bArr == null) {
                        lyc lycVar2 = new lyc();
                        lycVar2.peer = gj7.w1(this.currentAccount).C1(storyItem2.dialogId);
                        lycVar2.story = storyItem;
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(lycVar2);
                        gj7.w1(this.currentAccount).e4(arrayList5, null, null, false, 0);
                    }
                }
            }
        }
        if (bArr == null) {
            return null;
        }
        if (q3cVarArr != null && (q3cVar2 = q3cVarArr[0]) != null) {
            q3cVar3 = q3cVar2;
        }
        return new Pair(bArr, q3cVar3);
    }

    public final boolean q(qzc qzcVar, tub tubVar, boolean z, q3c q3cVar, q3c[] q3cVarArr, boolean[] zArr) {
        p5c v5cVar;
        p5c p5cVar;
        if (zArr == null || !zArr[0]) {
            return false;
        }
        v3c v3cVar = new v3c();
        long j = q3cVar.volume_id;
        v3cVar.id = j;
        v3cVar.volume_id = j;
        v3cVar.local_id = q3cVar.local_id;
        v3cVar.big = z;
        if (qzcVar == null) {
            if (!pe2.T(tubVar)) {
                v5cVar = new v5c();
                v5cVar.chat_id = tubVar.id;
            } else if (tubVar.access_hash != 0 || tubVar.fromMessageDialogId == 0 || tubVar.fromMessageId == 0) {
                v5cVar = new r5c();
                v5cVar.channel_id = tubVar.id;
                v5cVar.access_hash = tubVar.access_hash;
            } else {
                s5c s5cVar = new s5c();
                s5cVar.channel_id = tubVar.id;
                s5cVar.peer = getMessagesController().n1(tubVar.fromMessageDialogId);
                s5cVar.msg_id = tubVar.fromMessageId;
                v5cVar = s5cVar;
            }
            v3cVar.photo_id = tubVar.photo.photo_id;
            p5cVar = v5cVar;
        } else if (qzcVar.access_hash != 0 || qzcVar.fromMessageId == 0 || qzcVar.fromMessageDialogId == 0) {
            p5cVar = new z5c();
            p5cVar.user_id = qzcVar.id;
            p5cVar.access_hash = qzcVar.access_hash;
            v3cVar.photo_id = qzcVar.photo.photo_id;
        } else {
            p5cVar = new a6c();
            p5cVar.user_id = qzcVar.id;
            p5cVar.peer = getMessagesController().n1(qzcVar.fromMessageDialogId);
            p5cVar.msg_id = qzcVar.fromMessageId;
            v3cVar.photo_id = qzcVar.photo.photo_id;
        }
        v3cVar.peer = p5cVar;
        q3cVarArr[0] = v3cVar;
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
        oh4 oh4Var;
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
        } else if (tLObject instanceof r4d) {
            str4 = "wallpaper";
        } else if (tLObject instanceof mdd) {
            str4 = "gif";
        } else if (tLObject instanceof fdd) {
            str4 = "recent";
        } else if (tLObject instanceof vbd) {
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
                        oh4 oh4Var2 = (oh4) arrayList4.get(i10);
                        if (oh4Var2.d) {
                            i8 = size;
                            i9 = i10;
                        } else {
                            i8 = size;
                            i9 = i10;
                            if (s(oh4Var2.c, null, tLObject, tL_error, z && !z3, z2)) {
                                z3 = true;
                            }
                        }
                        i10 = i9 + 1;
                        size = i8;
                    }
                    tL_error2 = tL_error;
                    if (z3 && ((nh4) hashMap2.get(str3)) == null) {
                        nh4 nh4Var = new nh4();
                        nh4Var.a = tLObject;
                        nh4Var.b = System.currentTimeMillis();
                        hashMap2.put(str3, nh4Var);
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
                    q3c[] q3cVarArr = null;
                    byte[] bArr = null;
                    while (i11 < size2) {
                        oh4 oh4Var3 = (oh4) arrayList.get(i11);
                        if (oh4Var3.d) {
                            arrayList2 = arrayList;
                            i = size2;
                            z5 = z7;
                            hashMap = hashMap2;
                            z6 = r12;
                            i2 = i11;
                        } else {
                            if (tL_error2 == null || !y21.a) {
                                zArr = zArr3;
                            } else {
                                Object[] objArr = oh4Var3.b;
                                zArr = zArr3;
                                if (objArr.length > r12) {
                                    Object obj2 = objArr[r12];
                                    if (obj2 instanceof zf4) {
                                        tg4.d("debug_loading: " + ((zf4) obj2).I0.getName() + " can't update file reference: " + tL_error2.code + " " + tL_error2.text);
                                    }
                                }
                            }
                            q3c q3cVar = oh4Var3.a;
                            if ((q3cVar instanceof t3c) || (q3cVar instanceof v3c) || (q3cVar instanceof r3c)) {
                                z4 = true;
                                q3cVarArr = new q3c[1];
                                zArr2 = new boolean[1];
                            } else {
                                zArr2 = zArr;
                                z4 = true;
                            }
                            oh4Var3.d = z4;
                            if (tLObject instanceof odb) {
                                TLRPC.MessageMedia messageMedia2 = ((odb) tLObject).media;
                                arrayList2 = arrayList;
                                TLRPC.Document document3 = messageMedia2.document;
                                if (document3 != null) {
                                    bArr = g(document3, messageMedia2.alt_documents, q3cVar, zArr2, q3cVarArr);
                                } else {
                                    TLRPC.Photo photo3 = messageMedia2.photo;
                                    if (photo3 != null) {
                                        bArr = i(photo3, q3cVar, zArr2, q3cVarArr);
                                    }
                                }
                                i = size2;
                                oh4Var = oh4Var3;
                                z5 = z7;
                            } else {
                                arrayList2 = arrayList;
                                if (tLObject instanceof pcd) {
                                    pcd pcdVar = (pcd) tLObject;
                                    if (pcdVar.messages.isEmpty()) {
                                        i = size2;
                                        z5 = z7;
                                        boolean z8 = y21.a;
                                        tg4.b("empty messages, file ref not found");
                                    } else {
                                        int size3 = pcdVar.messages.size();
                                        int i12 = 0;
                                        while (true) {
                                            if (i12 >= size3) {
                                                i = size2;
                                                z5 = z7;
                                                i5 = 0;
                                                break;
                                            }
                                            int i13 = size3;
                                            TLRPC.Message message = pcdVar.messages.get(i12);
                                            TLRPC.MessageMedia messageMedia3 = message.media;
                                            i = size2;
                                            if (messageMedia3 instanceof TLRPC.TL_messageMediaPaidMedia) {
                                                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) messageMedia3;
                                                z5 = z7;
                                                int i14 = 0;
                                                while (i14 < tL_messageMediaPaidMedia.extended_media.size()) {
                                                    efc efcVar = tL_messageMediaPaidMedia.extended_media.get(i14);
                                                    TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = tL_messageMediaPaidMedia;
                                                    if (efcVar instanceof ffc) {
                                                        bArr = j(((ffc) efcVar).media, oh4Var3.a, zArr2, q3cVarArr);
                                                    }
                                                    if (bArr != null) {
                                                        break;
                                                    }
                                                    i14++;
                                                    tL_messageMediaPaidMedia = tL_messageMediaPaidMedia2;
                                                }
                                            } else {
                                                z5 = z7;
                                                ylc ylcVar = message.rich_message;
                                                if (ylcVar != null) {
                                                    i6 = l(ylcVar, oh4Var3.a, zArr2, q3cVarArr);
                                                } else if (messageMedia3 instanceof TLRPC.TL_messageMediaPoll) {
                                                    i6 = k((TLRPC.TL_messageMediaPoll) messageMedia3, oh4Var3.a, zArr2, q3cVarArr);
                                                } else if (messageMedia3 != null) {
                                                    i6 = j(messageMedia3, oh4Var3.a, zArr2, q3cVarArr);
                                                } else {
                                                    ibc ibcVar = message.action;
                                                    if ((ibcVar instanceof ybc) || (ibcVar instanceof sec)) {
                                                        i6 = i(ibcVar.photo, oh4Var3.a, zArr2, q3cVarArr);
                                                    }
                                                }
                                                bArr = i6;
                                            }
                                            if (bArr != null) {
                                                if (z) {
                                                    i7 = 0;
                                                    getMessagesStorage().w1(message, pcdVar.users, pcdVar.chats, false);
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
                                            getMessagesStorage().w1(pcdVar.messages.get(i5), pcdVar.users, pcdVar.chats, true);
                                            boolean z9 = y21.a;
                                            tg4.b("file ref not found in messages, replacing message");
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
                                            bArr = g(document4, null, oh4Var3.a, zArr2, q3cVarArr);
                                            if (bArr != null) {
                                                break;
                                            }
                                        }
                                    } else {
                                        long j2 = 1000;
                                        if (tLObject instanceof gad) {
                                            gad gadVar = (gad) tLObject;
                                            getMediaDataController().A1(gadVar.hash, (int) (System.currentTimeMillis() / 1000), gadVar.reactions, false);
                                            ArrayList<dqb> arrayList6 = gadVar.reactions;
                                            int size5 = arrayList6.size();
                                            int i16 = 0;
                                            while (i16 < size5) {
                                                dqb dqbVar = arrayList6.get(i16);
                                                i16++;
                                                dqb dqbVar2 = dqbVar;
                                                byte[] g2 = g(dqbVar2.static_icon, null, oh4Var3.a, zArr2, q3cVarArr);
                                                if (g2 != null || (g2 = g(dqbVar2.appear_animation, null, oh4Var3.a, zArr2, q3cVarArr)) != null || (g2 = g(dqbVar2.select_animation, null, oh4Var3.a, zArr2, q3cVarArr)) != null || (g2 = g(dqbVar2.activate_animation, null, oh4Var3.a, zArr2, q3cVarArr)) != null || (g2 = g(dqbVar2.effect_animation, null, oh4Var3.a, zArr2, q3cVarArr)) != null || (g2 = g(dqbVar2.around_animation, null, oh4Var3.a, zArr2, q3cVarArr)) != null) {
                                                    bArr = g2;
                                                    break;
                                                }
                                                byte[] g3 = g(dqbVar2.center_icon, null, oh4Var3.a, zArr2, q3cVarArr);
                                                bArr = g3;
                                                if (g3 != null) {
                                                    break;
                                                }
                                            }
                                        } else if (tLObject instanceof vid) {
                                            vid vidVar = (vid) tLObject;
                                            getMessagesController().q4(vidVar.users, false);
                                            getMessagesController().j4(vidVar.chats, false);
                                            rzc rzcVar = vidVar.full_user;
                                            oqb oqbVar = rzcVar.bot_info;
                                            if (oqbVar != null) {
                                                getMessagesStorage().q2(rzcVar, true);
                                                bArr = g(oqbVar.description_document, null, oh4Var3.a, zArr2, q3cVarArr);
                                                if (bArr != null) {
                                                    i2 = i11;
                                                    hashMap = hashMap2;
                                                    zArr3 = zArr2;
                                                    z6 = true;
                                                } else {
                                                    bArr = i(oqbVar.description_photo, oh4Var3.a, zArr2, q3cVarArr);
                                                }
                                            }
                                        } else {
                                            if (tLObject instanceof vpb) {
                                                ppb ppbVar = ((vpb) tLObject).bot;
                                                ArrayList<qpb> arrayList7 = ppbVar.icons;
                                                int size6 = arrayList7.size();
                                                int i17 = 0;
                                                while (true) {
                                                    if (i17 >= size6) {
                                                        j = j2;
                                                        break;
                                                    }
                                                    qpb qpbVar = arrayList7.get(i17);
                                                    i17++;
                                                    j = j2;
                                                    bArr = g(qpbVar.icon, null, oh4Var3.a, zArr2, q3cVarArr);
                                                    if (bArr != null) {
                                                        break;
                                                    }
                                                    j2 = j;
                                                }
                                                if (z) {
                                                    wpb wpbVar = getMediaDataController().b;
                                                    ArrayList<ppb> arrayList8 = new ArrayList<>(wpbVar.bots);
                                                    int i18 = 0;
                                                    while (true) {
                                                        if (i18 >= arrayList8.size()) {
                                                            i2 = i11;
                                                            break;
                                                        }
                                                        i2 = i11;
                                                        if (arrayList8.get(i18).bot_id == ppbVar.bot_id) {
                                                            arrayList8.set(i18, ppbVar);
                                                            break;
                                                        }
                                                        i18++;
                                                        i11 = i2;
                                                    }
                                                    wpbVar.bots = arrayList8;
                                                    getMediaDataController().y1(wpbVar, wpbVar.hash, (int) (System.currentTimeMillis() / j), false);
                                                } else {
                                                    i2 = i11;
                                                }
                                            } else {
                                                i2 = i11;
                                                if (tLObject instanceof o8d) {
                                                    o8d o8dVar = (o8d) tLObject;
                                                    try {
                                                        fna.f1 = o8dVar;
                                                        fna.z();
                                                    } catch (Exception e) {
                                                        tg4.g(e, true);
                                                    }
                                                    try {
                                                        yv7.e().k(yv7.Z4, new Object[0]);
                                                    } catch (Exception e2) {
                                                        tg4.g(e2, true);
                                                    }
                                                    try {
                                                        TLRPC.Document document5 = o8dVar.document;
                                                        if (document5 != null) {
                                                            bArr = document5.file_reference;
                                                            r3c r3cVar = new r3c();
                                                            TLRPC.Document document6 = o8dVar.document;
                                                            r3cVar.id = document6.id;
                                                            r3cVar.access_hash = document6.access_hash;
                                                            r3cVar.file_reference = document6.file_reference;
                                                            r3cVar.thumb_size = "";
                                                            q3cVarArr = new q3c[]{r3cVar};
                                                        }
                                                    } catch (Exception e3) {
                                                        tg4.g(e3, true);
                                                        bArr = null;
                                                    }
                                                    if (bArr == null) {
                                                        arrayList3 = null;
                                                        bArr = g(o8dVar.document, null, oh4Var3.a, zArr2, q3cVarArr);
                                                    } else {
                                                        arrayList3 = null;
                                                    }
                                                    if (bArr == null) {
                                                        g = g(o8dVar.sticker, arrayList3, oh4Var3.a, zArr2, q3cVarArr);
                                                        bArr = g;
                                                    }
                                                } else if (tLObject instanceof ked) {
                                                    ked kedVar = (ked) tLObject;
                                                    getMessagesController().j4(kedVar.chats, false);
                                                    getMessagesController().q4(kedVar.users, false);
                                                    bArr = f(kedVar.webpage, oh4Var3.a, zArr2, q3cVarArr);
                                                } else if (tLObject instanceof j2d) {
                                                    bArr = f((j2d) tLObject, q3cVar, zArr2, q3cVarArr);
                                                } else if (tLObject instanceof r4d) {
                                                    r4d r4dVar = (r4d) tLObject;
                                                    int size7 = r4dVar.wallpapers.size();
                                                    int i19 = 0;
                                                    while (true) {
                                                        if (i19 >= size7) {
                                                            break;
                                                        }
                                                        byte[] g4 = g(r4dVar.wallpapers.get(i19).document, null, oh4Var3.a, zArr2, q3cVarArr);
                                                        if (g4 != null) {
                                                            bArr = g4;
                                                            break;
                                                        }
                                                        i19++;
                                                        bArr = g4;
                                                    }
                                                    if (bArr != null && z) {
                                                        getMessagesStorage().u1(1, r4dVar.wallpapers);
                                                    }
                                                } else {
                                                    if (tLObject instanceof w1d) {
                                                        w1d w1dVar = (w1d) tLObject;
                                                        g = g(w1dVar.document, null, q3cVar, zArr2, q3cVarArr);
                                                        if (g != null && z) {
                                                            ArrayList arrayList9 = new ArrayList();
                                                            arrayList9.add(w1dVar);
                                                            getMessagesStorage().u1(0, arrayList9);
                                                        }
                                                    } else if (tLObject instanceof TLRPC.TL_theme) {
                                                        TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) tLObject;
                                                        g = g(tL_theme.document, null, q3cVar, zArr2, q3cVarArr);
                                                        if (g != null && z) {
                                                            nm.h3(new wy3((Object) tL_theme, (byte) 26));
                                                        }
                                                    } else if (tLObject instanceof Vector) {
                                                        Vector vector = (Vector) tLObject;
                                                        if (!vector.objects.isEmpty()) {
                                                            int size8 = vector.objects.size();
                                                            int i20 = 0;
                                                            while (i20 < size8) {
                                                                Object obj3 = vector.objects.get(i20);
                                                                if (obj3 instanceof xsc) {
                                                                    i3 = size8;
                                                                    i4 = i20;
                                                                    bArr = g(((xsc) obj3).document, null, oh4Var3.a, zArr2, q3cVarArr);
                                                                } else if (obj3 instanceof qzc) {
                                                                    qzc qzcVar = (qzc) obj3;
                                                                    byte[] e4 = e(qzcVar, oh4Var3.a, zArr2, q3cVarArr);
                                                                    if (!z || e4 == null) {
                                                                        i3 = size8;
                                                                        i4 = i20;
                                                                    } else {
                                                                        ArrayList arrayList10 = new ArrayList();
                                                                        arrayList10.add(qzcVar);
                                                                        i3 = size8;
                                                                        i4 = i20;
                                                                        getMessagesStorage().r1(arrayList10, null, true, true);
                                                                        nm.h3(new b04(this, qzcVar, (byte) 27));
                                                                    }
                                                                    bArr = e4;
                                                                } else {
                                                                    i3 = size8;
                                                                    i4 = i20;
                                                                    if (obj3 instanceof tub) {
                                                                        final tub tubVar = (tub) obj3;
                                                                        byte[] d = d(tubVar, oh4Var3.a, zArr2, q3cVarArr);
                                                                        if (z && d != null) {
                                                                            ArrayList arrayList11 = new ArrayList();
                                                                            arrayList11.add(tubVar);
                                                                            getMessagesStorage().r1(null, arrayList11, true, true);
                                                                            final byte b = 0;
                                                                            nm.h3(new Runnable(this) { // from class: hh4
                                                                                public final /* synthetic */ qh4 b;

                                                                                {
                                                                                    this.b = this;
                                                                                }

                                                                                @Override // java.lang.Runnable
                                                                                public final void run() {
                                                                                    byte b2 = b;
                                                                                    tub tubVar2 = tubVar;
                                                                                    qh4 qh4Var = this.b;
                                                                                    switch (b2) {
                                                                                        case 0:
                                                                                            qh4Var.getMessagesController().h4(tubVar2, false);
                                                                                            break;
                                                                                        default:
                                                                                            qh4Var.getMessagesController().h4(tubVar2, false);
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
                                                    } else if (tLObject instanceof vad) {
                                                        vad vadVar = (vad) tLObject;
                                                        if (!vadVar.chats.isEmpty()) {
                                                            int size9 = vadVar.chats.size();
                                                            int i21 = 0;
                                                            while (true) {
                                                                if (i21 >= size9) {
                                                                    break;
                                                                }
                                                                final tub tubVar2 = vadVar.chats.get(i21);
                                                                bArr = d(tubVar2, oh4Var3.a, zArr2, q3cVarArr);
                                                                if (bArr == null) {
                                                                    i21++;
                                                                } else if (z) {
                                                                    ArrayList arrayList12 = new ArrayList();
                                                                    arrayList12.add(tubVar2);
                                                                    final byte b2 = 1;
                                                                    getMessagesStorage().r1(null, arrayList12, true, true);
                                                                    nm.h3(new Runnable(this) { // from class: hh4
                                                                        public final /* synthetic */ qh4 b;

                                                                        {
                                                                            this.b = this;
                                                                        }

                                                                        @Override // java.lang.Runnable
                                                                        public final void run() {
                                                                            byte b22 = b2;
                                                                            tub tubVar22 = tubVar2;
                                                                            qh4 qh4Var = this.b;
                                                                            switch (b22) {
                                                                                case 0:
                                                                                    qh4Var.getMessagesController().h4(tubVar22, false);
                                                                                    break;
                                                                                default:
                                                                                    qh4Var.getMessagesController().h4(tubVar22, false);
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                }
                                                            }
                                                        }
                                                    } else if (tLObject instanceof mdd) {
                                                        mdd mddVar = (mdd) tLObject;
                                                        int size10 = mddVar.gifs.size();
                                                        int i22 = 0;
                                                        while (true) {
                                                            if (i22 >= size10) {
                                                                break;
                                                            }
                                                            byte[] g5 = g(mddVar.gifs.get(i22), null, oh4Var3.a, zArr2, q3cVarArr);
                                                            if (g5 != null) {
                                                                bArr = g5;
                                                                break;
                                                            }
                                                            i22++;
                                                            bArr = g5;
                                                        }
                                                        if (z) {
                                                            getMediaDataController().B1(0, mddVar.gifs, true, 0, true);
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
                                                                byte[] g6 = g(tL_messages_stickerSet.documents.get(i23), null, oh4Var3.a, zArr2, q3cVarArr);
                                                                if (g6 != null) {
                                                                    bArr = g6;
                                                                    break;
                                                                }
                                                                i23++;
                                                                bArr = g6;
                                                            }
                                                        }
                                                        if (z) {
                                                            nm.h3(new b04(this, tL_messages_stickerSet, (byte) 28));
                                                        }
                                                    } else if (tLObject instanceof fdd) {
                                                        fdd fddVar = (fdd) tLObject;
                                                        int size12 = fddVar.stickers.size();
                                                        int i24 = 0;
                                                        while (true) {
                                                            if (i24 >= size12) {
                                                                break;
                                                            }
                                                            byte[] g7 = g(fddVar.stickers.get(i24), null, oh4Var3.a, zArr2, q3cVarArr);
                                                            if (g7 != null) {
                                                                bArr = g7;
                                                                break;
                                                            }
                                                            i24++;
                                                            bArr = g7;
                                                        }
                                                        if (z) {
                                                            getMediaDataController().B1(0, fddVar.stickers, false, 0, true);
                                                        }
                                                    } else if (tLObject instanceof vbd) {
                                                        vbd vbdVar = (vbd) tLObject;
                                                        int size13 = vbdVar.stickers.size();
                                                        int i25 = 0;
                                                        while (true) {
                                                            if (i25 >= size13) {
                                                                break;
                                                            }
                                                            byte[] g8 = g(vbdVar.stickers.get(i25), null, oh4Var3.a, zArr2, q3cVarArr);
                                                            if (g8 != null) {
                                                                bArr = g8;
                                                                break;
                                                            }
                                                            i25++;
                                                            bArr = g8;
                                                        }
                                                        if (z) {
                                                            getMediaDataController().B1(2, vbdVar.stickers, false, 0, true);
                                                        }
                                                    } else if (tLObject instanceof wgd) {
                                                        wgd wgdVar = (wgd) tLObject;
                                                        int size14 = wgdVar.photos.size();
                                                        for (int i26 = 0; i26 < size14; i26++) {
                                                            bArr = i(wgdVar.photos.get(i26), oh4Var3.a, zArr2, q3cVarArr);
                                                            if (bArr != null) {
                                                                break;
                                                            }
                                                        }
                                                    } else if (tLObject instanceof uhd) {
                                                        uhd uhdVar = (uhd) tLObject;
                                                        if (uhdVar.stories.isEmpty()) {
                                                            storyItem = null;
                                                        } else {
                                                            storyItem2 = uhdVar.stories.get(0);
                                                            if (bArr != null || (document2 = storyItem2.music) == null) {
                                                                storyItem = null;
                                                            } else {
                                                                storyItem = null;
                                                                bArr = g(document2, null, oh4Var3.a, zArr2, q3cVarArr);
                                                            }
                                                            TLRPC.MessageMedia messageMedia4 = storyItem2.media;
                                                            if (messageMedia4 != null) {
                                                                if (bArr == null && (photo2 = messageMedia4.photo) != null) {
                                                                    bArr = i(photo2, oh4Var3.a, zArr2, q3cVarArr);
                                                                }
                                                                if (bArr == null && (photo = storyItem2.media.video_cover) != null) {
                                                                    bArr = i(photo, oh4Var3.a, zArr2, q3cVarArr);
                                                                }
                                                                if (bArr == null && (document = (messageMedia = storyItem2.media).document) != null) {
                                                                    bArr = g(document, messageMedia.alt_documents, oh4Var3.a, zArr2, q3cVarArr);
                                                                }
                                                                z6 = true;
                                                                obj = oh4Var3.b[1];
                                                                if (obj instanceof zf4) {
                                                                    Object obj4 = ((zf4) obj).o0;
                                                                    if (obj4 instanceof TL_stories.StoryItem) {
                                                                        TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) obj4;
                                                                        if (storyItem2 == null) {
                                                                            lyc lycVar = new lyc();
                                                                            oh4Var = oh4Var3;
                                                                            lycVar.peer = getMessagesController().C1(storyItem3.dialogId);
                                                                            TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                                                            lycVar.story = tL_storyItemDeleted;
                                                                            tL_storyItemDeleted.id = storyItem3.id;
                                                                            ArrayList arrayList13 = new ArrayList();
                                                                            arrayList13.add(lycVar);
                                                                            getMessagesController().e4(arrayList13, null, null, false, 0);
                                                                        } else {
                                                                            oh4Var = oh4Var3;
                                                                            qzc b22 = getMessagesController().b2(Long.valueOf(storyItem3.dialogId));
                                                                            if (b22 != null && b22.contact) {
                                                                                gj7.w1(this.currentAccount).S1().k.k(storyItem3.dialogId, storyItem2);
                                                                            }
                                                                        }
                                                                        if (storyItem2 != null && bArr == null) {
                                                                            lyc lycVar2 = new lyc();
                                                                            hashMap = hashMap2;
                                                                            lycVar2.peer = gj7.w1(this.currentAccount).C1(storyItem3.dialogId);
                                                                            lycVar2.story = storyItem2;
                                                                            ArrayList arrayList14 = new ArrayList();
                                                                            arrayList14.add(lycVar2);
                                                                            gj7.w1(this.currentAccount).e4(arrayList14, null, null, false, 0);
                                                                            if (bArr != null) {
                                                                                v(oh4Var.b);
                                                                            } else if (t(oh4Var, bArr, q3cVarArr != null ? q3cVarArr[0] : null, z2)) {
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
                                                                oh4Var = oh4Var3;
                                                                hashMap = hashMap2;
                                                                if (bArr != null) {
                                                                }
                                                                zArr3 = zArr2;
                                                            }
                                                        }
                                                        storyItem2 = storyItem;
                                                        z6 = true;
                                                        obj = oh4Var3.b[1];
                                                        if (obj instanceof zf4) {
                                                        }
                                                        oh4Var = oh4Var3;
                                                        hashMap = hashMap2;
                                                        if (bArr != null) {
                                                        }
                                                        zArr3 = zArr2;
                                                    }
                                                    bArr = g;
                                                }
                                            }
                                            oh4Var = oh4Var3;
                                            hashMap = hashMap2;
                                            z6 = true;
                                            if (bArr != null) {
                                            }
                                            zArr3 = zArr2;
                                        }
                                    }
                                }
                                oh4Var = oh4Var3;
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
                    if (z3 && ((nh4) hashMap5.get(str)) == null) {
                        nh4 nh4Var2 = new nh4();
                        nh4Var2.a = tLObject;
                        nh4Var2.b = System.currentTimeMillis();
                        hashMap5.put(str, nh4Var2);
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
    public final boolean t(final oh4 oh4Var, byte[] bArr, q3c q3cVar, boolean z) {
        Object[] objArr;
        String str;
        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto;
        int indexOf;
        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto2;
        int indexOf2;
        int indexOf3;
        boolean z2 = y21.a;
        StringBuilder sb = new StringBuilder("fileref updated for ");
        final byte b = 0;
        sb.append(oh4Var.b[0]);
        sb.append(" ");
        g59.r(oh4Var.c, sb);
        Object[] objArr2 = oh4Var.b;
        Object obj = objArr2[0];
        final byte b2 = 1;
        if (obj instanceof TL_stories.TL_storyItem) {
            ((TL_stories.TL_storyItem) obj).media.document.file_reference = bArr;
            return true;
        }
        boolean z3 = obj instanceof t7c;
        final byte b3 = 3;
        HashMap hashMap = this.d;
        if (z3) {
            y2e y2eVar = (y2e) objArr2[1];
            Object[] objArr3 = (Object[]) hashMap.get(y2eVar);
            if (objArr3 != null) {
                t7c t7cVar = (t7c) oh4Var.b[0];
                TLRPC.InputMedia inputMedia = t7cVar.media;
                if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument = (TLRPC.TL_inputMediaDocument) inputMedia;
                    if (!z || !Arrays.equals(tL_inputMediaDocument.id.file_reference, bArr)) {
                        tL_inputMediaDocument.id.file_reference = bArr;
                        indexOf3 = y2eVar.multi_media.indexOf(t7cVar);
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
                                hashMap.remove(y2eVar);
                                nm.h3(new ih4(this, y2eVar, objArr3, b));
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
                indexOf3 = y2eVar.multi_media.indexOf(t7cVar);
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
                        Object obj3 = oh4Var.b[0];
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
                                        nm.h3(new jh4(this, tL_messages_sendMedia, objArr4, b));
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
            if (obj4 instanceof bud) {
                bud budVar = (bud) obj4;
                if ((budVar.media instanceof TLRPC.TL_inputMediaPaidMedia) && ((obj instanceof TLRPC.TL_inputMediaPhoto) || (obj instanceof TLRPC.TL_inputMediaDocument))) {
                    Object[] objArr5 = (Object[]) hashMap.get(budVar);
                    if (objArr5 != null) {
                        Object obj5 = oh4Var.b[0];
                        if (obj5 instanceof TLRPC.TL_inputMediaDocument) {
                            TLRPC.TL_inputMediaDocument tL_inputMediaDocument3 = (TLRPC.TL_inputMediaDocument) obj5;
                            if (!z || !Arrays.equals(tL_inputMediaDocument3.id.file_reference, bArr)) {
                                tL_inputMediaDocument3.id.file_reference = bArr;
                                tL_inputMediaPhoto = tL_inputMediaDocument3;
                                indexOf = ((TLRPC.TL_inputMediaPaidMedia) budVar.media).extended_media.indexOf(tL_inputMediaPhoto);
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
                                        hashMap.remove(budVar);
                                        nm.h3(new kh4(this, budVar, objArr5, b));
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
                        indexOf = ((TLRPC.TL_inputMediaPaidMedia) budVar.media).extended_media.indexOf(tL_inputMediaPhoto);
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
                nm.h3(new Runnable(this) { // from class: lh4
                    public final /* synthetic */ qh4 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b;
                        oh4 oh4Var2 = oh4Var;
                        qh4 qh4Var = this.b;
                        switch (b5) {
                            case 0:
                                vfa sendMessagesHelper = qh4Var.getSendMessagesHelper();
                                Object[] objArr6 = oh4Var2.b;
                                TLMethod tLMethod = (TLMethod) objArr6[0];
                                xa7 xa7Var = (xa7) objArr6[1];
                                String str2 = (String) objArr6[2];
                                hfa hfaVar = (hfa) objArr6[3];
                                boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                Object[] objArr7 = oh4Var2.b;
                                sendMessagesHelper.N(tLMethod, xa7Var, str2, hfaVar, booleanValue, (hfa) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                break;
                            case 1:
                                vfa sendMessagesHelper2 = qh4Var.getSendMessagesHelper();
                                Object[] objArr8 = oh4Var2.b;
                                TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                xa7 xa7Var2 = (xa7) objArr8[1];
                                String str3 = (String) objArr8[2];
                                hfa hfaVar2 = (hfa) objArr8[3];
                                boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                Object[] objArr9 = oh4Var2.b;
                                sendMessagesHelper2.N(tLMethod2, xa7Var2, str3, hfaVar2, booleanValue2, (hfa) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                break;
                            case 2:
                                vfa sendMessagesHelper3 = qh4Var.getSendMessagesHelper();
                                Object[] objArr10 = oh4Var2.b;
                                TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                xa7 xa7Var3 = (xa7) objArr10[1];
                                String str4 = (String) objArr10[2];
                                hfa hfaVar3 = (hfa) objArr10[3];
                                boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                Object[] objArr11 = oh4Var2.b;
                                sendMessagesHelper3.N(tLMethod3, xa7Var3, str4, hfaVar3, booleanValue3, (hfa) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                break;
                            default:
                                vfa sendMessagesHelper4 = qh4Var.getSendMessagesHelper();
                                Object[] objArr12 = oh4Var2.b;
                                TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                xa7 xa7Var4 = (xa7) objArr12[1];
                                String str5 = (String) objArr12[2];
                                hfa hfaVar4 = (hfa) objArr12[3];
                                boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                Object[] objArr13 = oh4Var2.b;
                                sendMessagesHelper4.N(tLMethod4, xa7Var4, str5, hfaVar4, booleanValue4, (hfa) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                break;
                        }
                    }
                });
                return true;
            }
            TLRPC.TL_inputMediaDocument tL_inputMediaDocument4 = (TLRPC.TL_inputMediaDocument) inputMedia2;
            if (!z || !Arrays.equals(tL_inputMediaDocument4.id.file_reference, bArr)) {
                tL_inputMediaDocument4.id.file_reference = bArr;
                nm.h3(new Runnable(this) { // from class: lh4
                    public final /* synthetic */ qh4 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b;
                        oh4 oh4Var2 = oh4Var;
                        qh4 qh4Var = this.b;
                        switch (b5) {
                            case 0:
                                vfa sendMessagesHelper = qh4Var.getSendMessagesHelper();
                                Object[] objArr6 = oh4Var2.b;
                                TLMethod tLMethod = (TLMethod) objArr6[0];
                                xa7 xa7Var = (xa7) objArr6[1];
                                String str2 = (String) objArr6[2];
                                hfa hfaVar = (hfa) objArr6[3];
                                boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                Object[] objArr7 = oh4Var2.b;
                                sendMessagesHelper.N(tLMethod, xa7Var, str2, hfaVar, booleanValue, (hfa) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                break;
                            case 1:
                                vfa sendMessagesHelper2 = qh4Var.getSendMessagesHelper();
                                Object[] objArr8 = oh4Var2.b;
                                TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                xa7 xa7Var2 = (xa7) objArr8[1];
                                String str3 = (String) objArr8[2];
                                hfa hfaVar2 = (hfa) objArr8[3];
                                boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                Object[] objArr9 = oh4Var2.b;
                                sendMessagesHelper2.N(tLMethod2, xa7Var2, str3, hfaVar2, booleanValue2, (hfa) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                break;
                            case 2:
                                vfa sendMessagesHelper3 = qh4Var.getSendMessagesHelper();
                                Object[] objArr10 = oh4Var2.b;
                                TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                xa7 xa7Var3 = (xa7) objArr10[1];
                                String str4 = (String) objArr10[2];
                                hfa hfaVar3 = (hfa) objArr10[3];
                                boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                Object[] objArr11 = oh4Var2.b;
                                sendMessagesHelper3.N(tLMethod3, xa7Var3, str4, hfaVar3, booleanValue3, (hfa) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                break;
                            default:
                                vfa sendMessagesHelper4 = qh4Var.getSendMessagesHelper();
                                Object[] objArr12 = oh4Var2.b;
                                TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                xa7 xa7Var4 = (xa7) objArr12[1];
                                String str5 = (String) objArr12[2];
                                hfa hfaVar4 = (hfa) objArr12[3];
                                boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                Object[] objArr13 = oh4Var2.b;
                                sendMessagesHelper4.N(tLMethod4, xa7Var4, str5, hfaVar4, booleanValue4, (hfa) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                break;
                        }
                    }
                });
                return true;
            }
        } else if (obj instanceof bud) {
            TLRPC.InputMedia inputMedia3 = ((bud) obj).media;
            if (!(inputMedia3 instanceof TLRPC.TL_inputMediaDocument)) {
                if (inputMedia3 instanceof TLRPC.TL_inputMediaPhoto) {
                    TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto7 = (TLRPC.TL_inputMediaPhoto) inputMedia3;
                    if (!z || !Arrays.equals(tL_inputMediaPhoto7.id.file_reference, bArr)) {
                        tL_inputMediaPhoto7.id.file_reference = bArr;
                    }
                }
                nm.h3(new Runnable(this) { // from class: lh4
                    public final /* synthetic */ qh4 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b2;
                        oh4 oh4Var2 = oh4Var;
                        qh4 qh4Var = this.b;
                        switch (b5) {
                            case 0:
                                vfa sendMessagesHelper = qh4Var.getSendMessagesHelper();
                                Object[] objArr6 = oh4Var2.b;
                                TLMethod tLMethod = (TLMethod) objArr6[0];
                                xa7 xa7Var = (xa7) objArr6[1];
                                String str2 = (String) objArr6[2];
                                hfa hfaVar = (hfa) objArr6[3];
                                boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                Object[] objArr7 = oh4Var2.b;
                                sendMessagesHelper.N(tLMethod, xa7Var, str2, hfaVar, booleanValue, (hfa) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                break;
                            case 1:
                                vfa sendMessagesHelper2 = qh4Var.getSendMessagesHelper();
                                Object[] objArr8 = oh4Var2.b;
                                TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                xa7 xa7Var2 = (xa7) objArr8[1];
                                String str3 = (String) objArr8[2];
                                hfa hfaVar2 = (hfa) objArr8[3];
                                boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                Object[] objArr9 = oh4Var2.b;
                                sendMessagesHelper2.N(tLMethod2, xa7Var2, str3, hfaVar2, booleanValue2, (hfa) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                break;
                            case 2:
                                vfa sendMessagesHelper3 = qh4Var.getSendMessagesHelper();
                                Object[] objArr10 = oh4Var2.b;
                                TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                xa7 xa7Var3 = (xa7) objArr10[1];
                                String str4 = (String) objArr10[2];
                                hfa hfaVar3 = (hfa) objArr10[3];
                                boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                Object[] objArr11 = oh4Var2.b;
                                sendMessagesHelper3.N(tLMethod3, xa7Var3, str4, hfaVar3, booleanValue3, (hfa) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                break;
                            default:
                                vfa sendMessagesHelper4 = qh4Var.getSendMessagesHelper();
                                Object[] objArr12 = oh4Var2.b;
                                TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                xa7 xa7Var4 = (xa7) objArr12[1];
                                String str5 = (String) objArr12[2];
                                hfa hfaVar4 = (hfa) objArr12[3];
                                boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                Object[] objArr13 = oh4Var2.b;
                                sendMessagesHelper4.N(tLMethod4, xa7Var4, str5, hfaVar4, booleanValue4, (hfa) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                break;
                        }
                    }
                });
                return true;
            }
            TLRPC.TL_inputMediaDocument tL_inputMediaDocument5 = (TLRPC.TL_inputMediaDocument) inputMedia3;
            if (!z || !Arrays.equals(tL_inputMediaDocument5.id.file_reference, bArr)) {
                tL_inputMediaDocument5.id.file_reference = bArr;
                nm.h3(new Runnable(this) { // from class: lh4
                    public final /* synthetic */ qh4 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b2;
                        oh4 oh4Var2 = oh4Var;
                        qh4 qh4Var = this.b;
                        switch (b5) {
                            case 0:
                                vfa sendMessagesHelper = qh4Var.getSendMessagesHelper();
                                Object[] objArr6 = oh4Var2.b;
                                TLMethod tLMethod = (TLMethod) objArr6[0];
                                xa7 xa7Var = (xa7) objArr6[1];
                                String str2 = (String) objArr6[2];
                                hfa hfaVar = (hfa) objArr6[3];
                                boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                Object[] objArr7 = oh4Var2.b;
                                sendMessagesHelper.N(tLMethod, xa7Var, str2, hfaVar, booleanValue, (hfa) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                break;
                            case 1:
                                vfa sendMessagesHelper2 = qh4Var.getSendMessagesHelper();
                                Object[] objArr8 = oh4Var2.b;
                                TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                xa7 xa7Var2 = (xa7) objArr8[1];
                                String str3 = (String) objArr8[2];
                                hfa hfaVar2 = (hfa) objArr8[3];
                                boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                Object[] objArr9 = oh4Var2.b;
                                sendMessagesHelper2.N(tLMethod2, xa7Var2, str3, hfaVar2, booleanValue2, (hfa) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                break;
                            case 2:
                                vfa sendMessagesHelper3 = qh4Var.getSendMessagesHelper();
                                Object[] objArr10 = oh4Var2.b;
                                TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                xa7 xa7Var3 = (xa7) objArr10[1];
                                String str4 = (String) objArr10[2];
                                hfa hfaVar3 = (hfa) objArr10[3];
                                boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                Object[] objArr11 = oh4Var2.b;
                                sendMessagesHelper3.N(tLMethod3, xa7Var3, str4, hfaVar3, booleanValue3, (hfa) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                break;
                            default:
                                vfa sendMessagesHelper4 = qh4Var.getSendMessagesHelper();
                                Object[] objArr12 = oh4Var2.b;
                                TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                xa7 xa7Var4 = (xa7) objArr12[1];
                                String str5 = (String) objArr12[2];
                                hfa hfaVar4 = (hfa) objArr12[3];
                                boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                Object[] objArr13 = oh4Var2.b;
                                sendMessagesHelper4.N(tLMethod4, xa7Var4, str5, hfaVar4, booleanValue4, (hfa) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                break;
                        }
                    }
                });
                return true;
            }
        } else {
            if (!(obj instanceof cxd)) {
                if (obj instanceof e6c) {
                    e6c e6cVar = (e6c) obj;
                    if (!z || !Arrays.equals(e6cVar.file_reference, bArr)) {
                        e6cVar.file_reference = bArr;
                        objArr = oh4Var.b;
                        if (objArr.length > 1) {
                        }
                    }
                } else if (obj instanceof h3c) {
                    h3c h3cVar = (h3c) obj;
                    if (!z || !Arrays.equals(h3cVar.file_reference, bArr)) {
                        h3cVar.file_reference = bArr;
                        objArr = oh4Var.b;
                        if (objArr.length > 1) {
                            Object obj6 = objArr[1];
                            if (obj6 instanceof Runnable) {
                                nm.h3((Runnable) obj6);
                            }
                        }
                    }
                } else if (obj instanceof ovd) {
                    TLRPC.InputMedia inputMedia4 = ((ovd) obj).answer.input_media;
                    if (!(inputMedia4 instanceof TLRPC.TL_inputMediaDocument)) {
                        if (inputMedia4 instanceof TLRPC.TL_inputMediaPhoto) {
                            TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto8 = (TLRPC.TL_inputMediaPhoto) inputMedia4;
                            if (!z || !Arrays.equals(tL_inputMediaPhoto8.id.file_reference, bArr)) {
                                tL_inputMediaPhoto8.id.file_reference = bArr;
                            }
                        }
                        nm.h3(new Runnable(this) { // from class: lh4
                            public final /* synthetic */ qh4 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b3;
                                oh4 oh4Var2 = oh4Var;
                                qh4 qh4Var = this.b;
                                switch (b5) {
                                    case 0:
                                        vfa sendMessagesHelper = qh4Var.getSendMessagesHelper();
                                        Object[] objArr6 = oh4Var2.b;
                                        TLMethod tLMethod = (TLMethod) objArr6[0];
                                        xa7 xa7Var = (xa7) objArr6[1];
                                        String str2 = (String) objArr6[2];
                                        hfa hfaVar = (hfa) objArr6[3];
                                        boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                        Object[] objArr7 = oh4Var2.b;
                                        sendMessagesHelper.N(tLMethod, xa7Var, str2, hfaVar, booleanValue, (hfa) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                        break;
                                    case 1:
                                        vfa sendMessagesHelper2 = qh4Var.getSendMessagesHelper();
                                        Object[] objArr8 = oh4Var2.b;
                                        TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                        xa7 xa7Var2 = (xa7) objArr8[1];
                                        String str3 = (String) objArr8[2];
                                        hfa hfaVar2 = (hfa) objArr8[3];
                                        boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                        Object[] objArr9 = oh4Var2.b;
                                        sendMessagesHelper2.N(tLMethod2, xa7Var2, str3, hfaVar2, booleanValue2, (hfa) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                        break;
                                    case 2:
                                        vfa sendMessagesHelper3 = qh4Var.getSendMessagesHelper();
                                        Object[] objArr10 = oh4Var2.b;
                                        TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                        xa7 xa7Var3 = (xa7) objArr10[1];
                                        String str4 = (String) objArr10[2];
                                        hfa hfaVar3 = (hfa) objArr10[3];
                                        boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                        Object[] objArr11 = oh4Var2.b;
                                        sendMessagesHelper3.N(tLMethod3, xa7Var3, str4, hfaVar3, booleanValue3, (hfa) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                        break;
                                    default:
                                        vfa sendMessagesHelper4 = qh4Var.getSendMessagesHelper();
                                        Object[] objArr12 = oh4Var2.b;
                                        TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                        xa7 xa7Var4 = (xa7) objArr12[1];
                                        String str5 = (String) objArr12[2];
                                        hfa hfaVar4 = (hfa) objArr12[3];
                                        boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                        Object[] objArr13 = oh4Var2.b;
                                        sendMessagesHelper4.N(tLMethod4, xa7Var4, str5, hfaVar4, booleanValue4, (hfa) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                        break;
                                }
                            }
                        });
                        return true;
                    }
                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument6 = (TLRPC.TL_inputMediaDocument) inputMedia4;
                    if (!z || !Arrays.equals(tL_inputMediaDocument6.id.file_reference, bArr)) {
                        tL_inputMediaDocument6.id.file_reference = bArr;
                        nm.h3(new Runnable(this) { // from class: lh4
                            public final /* synthetic */ qh4 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b3;
                                oh4 oh4Var2 = oh4Var;
                                qh4 qh4Var = this.b;
                                switch (b5) {
                                    case 0:
                                        vfa sendMessagesHelper = qh4Var.getSendMessagesHelper();
                                        Object[] objArr6 = oh4Var2.b;
                                        TLMethod tLMethod = (TLMethod) objArr6[0];
                                        xa7 xa7Var = (xa7) objArr6[1];
                                        String str2 = (String) objArr6[2];
                                        hfa hfaVar = (hfa) objArr6[3];
                                        boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                        Object[] objArr7 = oh4Var2.b;
                                        sendMessagesHelper.N(tLMethod, xa7Var, str2, hfaVar, booleanValue, (hfa) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                        break;
                                    case 1:
                                        vfa sendMessagesHelper2 = qh4Var.getSendMessagesHelper();
                                        Object[] objArr8 = oh4Var2.b;
                                        TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                        xa7 xa7Var2 = (xa7) objArr8[1];
                                        String str3 = (String) objArr8[2];
                                        hfa hfaVar2 = (hfa) objArr8[3];
                                        boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                        Object[] objArr9 = oh4Var2.b;
                                        sendMessagesHelper2.N(tLMethod2, xa7Var2, str3, hfaVar2, booleanValue2, (hfa) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                        break;
                                    case 2:
                                        vfa sendMessagesHelper3 = qh4Var.getSendMessagesHelper();
                                        Object[] objArr10 = oh4Var2.b;
                                        TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                        xa7 xa7Var3 = (xa7) objArr10[1];
                                        String str4 = (String) objArr10[2];
                                        hfa hfaVar3 = (hfa) objArr10[3];
                                        boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                        Object[] objArr11 = oh4Var2.b;
                                        sendMessagesHelper3.N(tLMethod3, xa7Var3, str4, hfaVar3, booleanValue3, (hfa) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                        break;
                                    default:
                                        vfa sendMessagesHelper4 = qh4Var.getSendMessagesHelper();
                                        Object[] objArr12 = oh4Var2.b;
                                        TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                        xa7 xa7Var4 = (xa7) objArr12[1];
                                        String str5 = (String) objArr12[2];
                                        hfa hfaVar4 = (hfa) objArr12[3];
                                        boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                        Object[] objArr13 = oh4Var2.b;
                                        sendMessagesHelper4.N(tLMethod4, xa7Var4, str5, hfaVar4, booleanValue4, (hfa) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                        break;
                                }
                            }
                        });
                        return true;
                    }
                } else if (obj instanceof l2e) {
                    l2e l2eVar = (l2e) obj;
                    if (!z || !Arrays.equals(l2eVar.id.file_reference, bArr)) {
                        l2eVar.id.file_reference = bArr;
                        getConnectionsManager().sendRequest(l2eVar, new ag1(b4));
                        return true;
                    }
                } else if (obj instanceof m2e) {
                    m2e m2eVar = (m2e) obj;
                    if (!z || !Arrays.equals(m2eVar.id.file_reference, bArr)) {
                        m2eVar.id.file_reference = bArr;
                        getConnectionsManager().sendRequest(m2eVar, new ag1(b4));
                        return true;
                    }
                } else if (obj instanceof q9e) {
                    q9e q9eVar = (q9e) obj;
                    if (!z || !Arrays.equals(q9eVar.sticker.document.file_reference, bArr)) {
                        q9eVar.sticker.document.file_reference = bArr;
                        getConnectionsManager().sendRequest(q9eVar, new ag1(b4));
                        return true;
                    }
                } else if (obj instanceof fxd) {
                    fxd fxdVar = (fxd) obj;
                    if (!z || !Arrays.equals(fxdVar.id.file_reference, bArr)) {
                        fxdVar.id.file_reference = bArr;
                        getConnectionsManager().sendRequest(fxdVar, new ag1(b4));
                        return true;
                    }
                } else if (obj instanceof mxd) {
                    mxd mxdVar = (mxd) obj;
                    j8c j8cVar = mxdVar.media;
                    if (!(j8cVar instanceof k8c)) {
                        if (j8cVar instanceof l8c) {
                            l8c l8cVar = (l8c) j8cVar;
                            if (!z || !Arrays.equals(l8cVar.id.file_reference, bArr)) {
                                l8cVar.id.file_reference = bArr;
                            }
                        }
                        getConnectionsManager().sendRequest(mxdVar, (RequestDelegate) oh4Var.b[1]);
                        return true;
                    }
                    k8c k8cVar = (k8c) j8cVar;
                    if (!z || !Arrays.equals(k8cVar.id.file_reference, bArr)) {
                        k8cVar.id.file_reference = bArr;
                        getConnectionsManager().sendRequest(mxdVar, (RequestDelegate) oh4Var.b[1]);
                        return true;
                    }
                } else {
                    Object obj7 = objArr2[1];
                    if (obj7 instanceof zf4) {
                        zf4 zf4Var = (zf4) obj7;
                        if (q3cVar != null) {
                            if (!z || !Arrays.equals(zf4Var.U.file_reference, q3cVar.file_reference)) {
                                str = y21.a ? Utilities.f(zf4Var.U.file_reference) : null;
                                zf4Var.U = q3cVar;
                                if (y21.a) {
                                    r8 = Utilities.f(q3cVar.file_reference);
                                }
                                zf4Var.z0 = false;
                                if (y21.a) {
                                    tg4.b("debug_loading: " + zf4Var.I0.getName() + " " + str + " " + r8 + " reference updated resume download");
                                }
                                zf4Var.s(-1);
                                return true;
                            }
                        } else if (!z || !Arrays.equals(oh4Var.a.file_reference, bArr)) {
                            String f = y21.a ? Utilities.f(zf4Var.U.file_reference) : null;
                            q3c q3cVar2 = zf4Var.U;
                            oh4Var.a.file_reference = bArr;
                            q3cVar2.file_reference = bArr;
                            r8 = y21.a ? Utilities.f(bArr) : null;
                            str = f;
                            zf4Var.z0 = false;
                            if (y21.a) {
                            }
                            zf4Var.s(-1);
                            return true;
                        }
                    }
                }
                return true;
            }
            TLRPC.InputMedia inputMedia5 = ((cxd) obj).media;
            if (!(inputMedia5 instanceof TLRPC.TL_inputMediaDocument)) {
                if (inputMedia5 instanceof TLRPC.TL_inputMediaPhoto) {
                    TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto9 = (TLRPC.TL_inputMediaPhoto) inputMedia5;
                    if (!z || !Arrays.equals(tL_inputMediaPhoto9.id.file_reference, bArr)) {
                        tL_inputMediaPhoto9.id.file_reference = bArr;
                    }
                }
                nm.h3(new Runnable(this) { // from class: lh4
                    public final /* synthetic */ qh4 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        oh4 oh4Var2 = oh4Var;
                        qh4 qh4Var = this.b;
                        switch (b5) {
                            case 0:
                                vfa sendMessagesHelper = qh4Var.getSendMessagesHelper();
                                Object[] objArr6 = oh4Var2.b;
                                TLMethod tLMethod = (TLMethod) objArr6[0];
                                xa7 xa7Var = (xa7) objArr6[1];
                                String str2 = (String) objArr6[2];
                                hfa hfaVar = (hfa) objArr6[3];
                                boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                Object[] objArr7 = oh4Var2.b;
                                sendMessagesHelper.N(tLMethod, xa7Var, str2, hfaVar, booleanValue, (hfa) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                break;
                            case 1:
                                vfa sendMessagesHelper2 = qh4Var.getSendMessagesHelper();
                                Object[] objArr8 = oh4Var2.b;
                                TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                xa7 xa7Var2 = (xa7) objArr8[1];
                                String str3 = (String) objArr8[2];
                                hfa hfaVar2 = (hfa) objArr8[3];
                                boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                Object[] objArr9 = oh4Var2.b;
                                sendMessagesHelper2.N(tLMethod2, xa7Var2, str3, hfaVar2, booleanValue2, (hfa) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                break;
                            case 2:
                                vfa sendMessagesHelper3 = qh4Var.getSendMessagesHelper();
                                Object[] objArr10 = oh4Var2.b;
                                TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                xa7 xa7Var3 = (xa7) objArr10[1];
                                String str4 = (String) objArr10[2];
                                hfa hfaVar3 = (hfa) objArr10[3];
                                boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                Object[] objArr11 = oh4Var2.b;
                                sendMessagesHelper3.N(tLMethod3, xa7Var3, str4, hfaVar3, booleanValue3, (hfa) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                break;
                            default:
                                vfa sendMessagesHelper4 = qh4Var.getSendMessagesHelper();
                                Object[] objArr12 = oh4Var2.b;
                                TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                xa7 xa7Var4 = (xa7) objArr12[1];
                                String str5 = (String) objArr12[2];
                                hfa hfaVar4 = (hfa) objArr12[3];
                                boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                Object[] objArr13 = oh4Var2.b;
                                sendMessagesHelper4.N(tLMethod4, xa7Var4, str5, hfaVar4, booleanValue4, (hfa) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                break;
                        }
                    }
                });
                return true;
            }
            TLRPC.TL_inputMediaDocument tL_inputMediaDocument7 = (TLRPC.TL_inputMediaDocument) inputMedia5;
            if (!z || !Arrays.equals(tL_inputMediaDocument7.id.file_reference, bArr)) {
                tL_inputMediaDocument7.id.file_reference = bArr;
                nm.h3(new Runnable(this) { // from class: lh4
                    public final /* synthetic */ qh4 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        oh4 oh4Var2 = oh4Var;
                        qh4 qh4Var = this.b;
                        switch (b5) {
                            case 0:
                                vfa sendMessagesHelper = qh4Var.getSendMessagesHelper();
                                Object[] objArr6 = oh4Var2.b;
                                TLMethod tLMethod = (TLMethod) objArr6[0];
                                xa7 xa7Var = (xa7) objArr6[1];
                                String str2 = (String) objArr6[2];
                                hfa hfaVar = (hfa) objArr6[3];
                                boolean booleanValue = ((Boolean) objArr6[4]).booleanValue();
                                Object[] objArr7 = oh4Var2.b;
                                sendMessagesHelper.N(tLMethod, xa7Var, str2, hfaVar, booleanValue, (hfa) objArr7[5], null, null, ((Boolean) objArr7[6]).booleanValue());
                                break;
                            case 1:
                                vfa sendMessagesHelper2 = qh4Var.getSendMessagesHelper();
                                Object[] objArr8 = oh4Var2.b;
                                TLMethod tLMethod2 = (TLMethod) objArr8[0];
                                xa7 xa7Var2 = (xa7) objArr8[1];
                                String str3 = (String) objArr8[2];
                                hfa hfaVar2 = (hfa) objArr8[3];
                                boolean booleanValue2 = ((Boolean) objArr8[4]).booleanValue();
                                Object[] objArr9 = oh4Var2.b;
                                sendMessagesHelper2.N(tLMethod2, xa7Var2, str3, hfaVar2, booleanValue2, (hfa) objArr9[5], null, null, ((Boolean) objArr9[6]).booleanValue());
                                break;
                            case 2:
                                vfa sendMessagesHelper3 = qh4Var.getSendMessagesHelper();
                                Object[] objArr10 = oh4Var2.b;
                                TLMethod tLMethod3 = (TLMethod) objArr10[0];
                                xa7 xa7Var3 = (xa7) objArr10[1];
                                String str4 = (String) objArr10[2];
                                hfa hfaVar3 = (hfa) objArr10[3];
                                boolean booleanValue3 = ((Boolean) objArr10[4]).booleanValue();
                                Object[] objArr11 = oh4Var2.b;
                                sendMessagesHelper3.N(tLMethod3, xa7Var3, str4, hfaVar3, booleanValue3, (hfa) objArr11[5], null, null, ((Boolean) objArr11[6]).booleanValue());
                                break;
                            default:
                                vfa sendMessagesHelper4 = qh4Var.getSendMessagesHelper();
                                Object[] objArr12 = oh4Var2.b;
                                TLMethod tLMethod4 = (TLMethod) objArr12[0];
                                xa7 xa7Var4 = (xa7) objArr12[1];
                                String str5 = (String) objArr12[2];
                                hfa hfaVar4 = (hfa) objArr12[3];
                                boolean booleanValue4 = ((Boolean) objArr12[4]).booleanValue();
                                Object[] objArr13 = oh4Var2.b;
                                sendMessagesHelper4.N(tLMethod4, xa7Var4, str5, hfaVar4, booleanValue4, (hfa) objArr13[5], null, null, ((Boolean) objArr13[6]).booleanValue());
                                break;
                        }
                    }
                });
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0277  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(Object[] objArr, Object obj) {
        Object obj2;
        String o;
        int i;
        String str;
        Object obj3;
        String str2;
        String str3;
        nh4 b;
        String str4;
        String str5;
        String str6;
        final String str7;
        final String str8;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        j2d j2dVar;
        String simpleName;
        if (y21.a) {
            StringBuilder sb = new StringBuilder("start loading request reference parent ");
            if (obj instanceof String) {
                simpleName = (String) obj;
            } else if (obj instanceof TL_stories.StoryItem) {
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                StringBuilder sb2 = new StringBuilder("story(dialogId=");
                sb2.append(storyItem.dialogId);
                sb2.append(" id=");
                simpleName = emb.k(sb2, storyItem.id, ")");
            } else if (obj instanceof xa7) {
                xa7 xa7Var = (xa7) obj;
                simpleName = "message(dialogId=" + xa7.E0(xa7Var.k) + "messageId" + xa7Var.j1() + ")";
            } else {
                simpleName = obj == null ? null : obj.getClass().getSimpleName();
            }
            sb.append(simpleName);
            sb.append(" args = ");
            sb.append(objArr[0]);
            tg4.b(sb.toString());
        }
        Object obj4 = objArr[0];
        if (obj4 instanceof y2e) {
            y2e y2eVar = (y2e) obj4;
            ArrayList arrayList = (ArrayList) obj;
            this.d.put(y2eVar, objArr);
            int size = y2eVar.multi_media.size();
            for (int i2 = 0; i2 < size; i2++) {
                Object obj5 = (t7c) y2eVar.multi_media.get(i2);
                Object obj6 = arrayList.get(i2);
                if (obj6 != null) {
                    u(new Object[]{obj5, y2eVar}, obj6);
                }
            }
            return;
        }
        if (obj4 instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) obj4;
            TLRPC.InputMedia inputMedia = tL_messages_sendMedia.media;
            if ((inputMedia instanceof TLRPC.TL_inputMediaPaidMedia) && (obj instanceof ArrayList)) {
                TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) inputMedia;
                ArrayList arrayList2 = (ArrayList) obj;
                this.d.put(tL_messages_sendMedia, objArr);
                int size2 = tL_inputMediaPaidMedia.extended_media.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    Object obj7 = (TLRPC.InputMedia) tL_inputMediaPaidMedia.extended_media.get(i3);
                    Object obj8 = arrayList2.get(i3);
                    if (obj8 != null) {
                        u(new Object[]{obj7, tL_messages_sendMedia}, obj8);
                    }
                }
                return;
            }
        }
        if (obj4 instanceof bud) {
            bud budVar = (bud) obj4;
            TLRPC.InputMedia inputMedia2 = budVar.media;
            if ((inputMedia2 instanceof TLRPC.TL_inputMediaPaidMedia) && (obj instanceof ArrayList)) {
                TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia2 = (TLRPC.TL_inputMediaPaidMedia) inputMedia2;
                ArrayList arrayList3 = (ArrayList) obj;
                this.d.put(budVar, objArr);
                int size3 = tL_inputMediaPaidMedia2.extended_media.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    Object obj9 = (TLRPC.InputMedia) tL_inputMediaPaidMedia2.extended_media.get(i4);
                    Object obj10 = arrayList3.get(i4);
                    if (obj10 != null) {
                        u(new Object[]{obj9, budVar}, obj10);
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
        q3c q3cVar = (q3c) p.first;
        String str9 = (String) p.second;
        if (obj instanceof xa7) {
            xa7 xa7Var2 = (xa7) obj;
            if (xa7Var2.Q1() < 0 && (message = xa7Var2.k) != null && (messageMedia = message.media) != null && (j2dVar = messageMedia.webpage) != null) {
                obj2 = j2dVar;
                o = o(obj2);
                if (o != null) {
                    v(objArr);
                    return;
                }
                oh4 oh4Var = new oh4();
                oh4Var.b = objArr;
                oh4Var.a = q3cVar;
                oh4Var.c = str9;
                ArrayList arrayList4 = (ArrayList) this.a.get(str9);
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                    this.a.put(str9, arrayList4);
                    i = 1;
                } else {
                    i = 0;
                }
                arrayList4.add(oh4Var);
                ArrayList arrayList5 = (ArrayList) this.b.get(o);
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                    this.b.put(o, arrayList5);
                    i++;
                }
                arrayList5.add(oh4Var);
                if (i != 2) {
                    return;
                }
                boolean z = obj2 instanceof String;
                if (z) {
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
                    obj3 = obj2;
                    if (Math.abs(SystemClock.elapsedRealtime() - this.e) >= 600000) {
                        str2 = o;
                        str3 = str9;
                    } else {
                        this.e = SystemClock.elapsedRealtime();
                        ArrayList arrayList6 = null;
                        for (Map.Entry entry : hashMap.entrySet()) {
                            String str11 = o;
                            String str12 = str9;
                            if (Math.abs(System.currentTimeMillis() - ((nh4) entry.getValue()).b) >= 60000) {
                                if (arrayList6 == null) {
                                    arrayList6 = new ArrayList();
                                }
                                arrayList6.add((String) entry.getKey());
                            }
                            str9 = str12;
                            o = str11;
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
                        str4 = "recent";
                        str5 = "gif";
                        str6 = "wallpaper";
                        str7 = str3;
                        str8 = str2;
                        if (s(str7, str8, tLObject, null, false, true)) {
                            return;
                        } else {
                            this.c.remove(str7);
                        }
                    } else {
                        str4 = "recent";
                        str5 = "gif";
                        str6 = "wallpaper";
                        str7 = str3;
                        str8 = str2;
                        nh4 b2 = b(str8);
                        if (b2 != null) {
                            if (s(str7, str8, b2.a, null, false, true)) {
                                return;
                            } else {
                                this.c.remove(str8);
                            }
                        }
                    }
                    final byte b3 = 19;
                    if (!(obj3 instanceof odb)) {
                        odb odbVar = (odb) obj3;
                        qdb qdbVar = odbVar.a;
                        if (qdbVar == null) {
                            v(objArr);
                            return;
                        }
                        pdb pdbVar = new pdb(qdbVar, odbVar, new sh7(this, str7, str8, b3), (byte) 0);
                        if (qdbVar.F != 0) {
                            ConnectionsManager.getInstance(qdbVar.c).cancelRequest(qdbVar.F, true);
                            qdbVar.F = 0;
                        }
                        qdbVar.C = false;
                        qdbVar.D = false;
                        qdbVar.H(pdbVar);
                        return;
                    }
                    if (obj3 instanceof TL_stories.StoryItem) {
                        TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) obj3;
                        nae naeVar = new nae();
                        naeVar.peer = getMessagesController().n1(storyItem2.dialogId);
                        naeVar.id.add(Integer.valueOf(storyItem2.id));
                        final byte b4 = 7;
                        getConnectionsManager().sendRequest(naeVar, new RequestDelegate(this) { // from class: fh4
                            public final /* synthetic */ qh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b4) {
                                    case 0:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z2 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        qh4 qh4Var = this.b;
                                        if (z2) {
                                            qh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        qh4Var.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj3 instanceof TLRPC.TL_help_premiumPromo) {
                        final byte b5 = 17;
                        getConnectionsManager().sendRequest(new bvd(), new RequestDelegate(this) { // from class: fh4
                            public final /* synthetic */ qh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b5) {
                                    case 0:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z2 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        qh4 qh4Var = this.b;
                                        if (z2) {
                                            qh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        qh4Var.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj3 instanceof dqb) {
                        oxd oxdVar = new oxd();
                        oxdVar.hash = 0;
                        final byte b6 = 18;
                        getConnectionsManager().sendRequest(oxdVar, new RequestDelegate(this) { // from class: fh4
                            public final /* synthetic */ qh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b6) {
                                    case 0:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z2 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        qh4 qh4Var = this.b;
                                        if (z2) {
                                            qh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        qh4Var.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj3 instanceof oqb) {
                        nbe nbeVar = new nbe();
                        nbeVar.id = getMessagesController().s1(((oqb) obj3).user_id);
                        getConnectionsManager().sendRequest(nbeVar, new RequestDelegate(this) { // from class: fh4
                            public final /* synthetic */ qh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b3) {
                                    case 0:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z2 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        qh4 qh4Var = this.b;
                                        if (z2) {
                                            qh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        qh4Var.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj3 instanceof spb) {
                        kxd kxdVar = new kxd();
                        kxdVar.bot = getMessagesController().s1(((ppb) obj3).bot_id);
                        final byte b7 = 20;
                        getConnectionsManager().sendRequest(kxdVar, new RequestDelegate(this) { // from class: fh4
                            public final /* synthetic */ qh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b7) {
                                    case 0:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z2 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        qh4 qh4Var = this.b;
                                        if (z2) {
                                            qh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        qh4Var.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj3 instanceof xa7) {
                        xa7 xa7Var3 = (xa7) obj3;
                        long w0 = xa7.w0(xa7Var3.k);
                        p5c n1 = getMessagesController().n1(xa7.E0(xa7Var3.k));
                        if (xa7Var3.r1) {
                            b0e b0eVar = new b0e();
                            b0eVar.peer = getMessagesController().n1(xa7.E0(xa7Var3.k));
                            b0eVar.id.add(Integer.valueOf(xa7Var3.Q1()));
                            final byte b8 = 21;
                            getConnectionsManager().sendRequest(b0eVar, new RequestDelegate(this) { // from class: fh4
                                public final /* synthetic */ qh4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                    switch (b8) {
                                        case 0:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z2 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                            qh4 qh4Var = this.b;
                                            if (z2) {
                                                qh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                            }
                                            qh4Var.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        default:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        if (xa7.n4(xa7Var3.k)) {
                            pzd pzdVar = new pzd();
                            pzdVar.shortcut_id = xa7.N1(xa7Var3.k);
                            pzdVar.flags |= 1;
                            pzdVar.id.add(Integer.valueOf(xa7Var3.Q1()));
                            final byte b9 = 22;
                            getConnectionsManager().sendRequest(pzdVar, new RequestDelegate(this) { // from class: fh4
                                public final /* synthetic */ qh4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                    switch (b9) {
                                        case 0:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z2 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                            qh4 qh4Var = this.b;
                                            if (z2) {
                                                qh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                            }
                                            qh4Var.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        default:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        TLRPC.Message message2 = xa7Var3.k;
                        if (message2 != null && message2.rich_message != null) {
                            uzd uzdVar = new uzd();
                            uzdVar.peer = n1;
                            uzdVar.id = xa7Var3.Q1();
                            final byte b10 = 23;
                            getConnectionsManager().sendRequest(uzdVar, new RequestDelegate(this) { // from class: fh4
                                public final /* synthetic */ qh4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                    switch (b10) {
                                        case 0:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z2 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                            qh4 qh4Var = this.b;
                                            if (z2) {
                                                qh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                            }
                                            qh4Var.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        default:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        if (w0 == 0) {
                            bzd bzdVar = new bzd();
                            bzdVar.id.add(gj7.l1(xa7Var3.Q1()));
                            final byte b11 = 0;
                            getConnectionsManager().sendRequest(bzdVar, new RequestDelegate(this) { // from class: fh4
                                public final /* synthetic */ qh4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                    switch (b11) {
                                        case 0:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z2 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                            qh4 qh4Var = this.b;
                                            if (z2) {
                                                qh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                            }
                                            qh4Var.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        default:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        xqd xqdVar = new xqd();
                        xqdVar.channel = getMessagesController().j1(w0);
                        xqdVar.id.add(gj7.l1(xa7Var3.Q1()));
                        final byte b12 = 24;
                        getConnectionsManager().sendRequest(xqdVar, new RequestDelegate(this) { // from class: fh4
                            public final /* synthetic */ qh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b12) {
                                    case 0:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z2 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        qh4 qh4Var = this.b;
                                        if (z2) {
                                            qh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        qh4Var.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj3 instanceof w1d) {
                        w1d w1dVar = (w1d) obj3;
                        gld gldVar = new gld();
                        j9c j9cVar = new j9c();
                        j9cVar.id = w1dVar.id;
                        j9cVar.access_hash = w1dVar.access_hash;
                        gldVar.wallpaper = j9cVar;
                        final byte b13 = 1;
                        getConnectionsManager().sendRequest(gldVar, new RequestDelegate(this) { // from class: fh4
                            public final /* synthetic */ qh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b13) {
                                    case 0:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z2 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        qh4 qh4Var = this.b;
                                        if (z2) {
                                            qh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        qh4Var.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj3 instanceof TLRPC.TL_theme) {
                        TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) obj3;
                        cld cldVar = new cld();
                        y8c y8cVar = new y8c();
                        y8cVar.id = tL_theme.id;
                        y8cVar.access_hash = tL_theme.access_hash;
                        cldVar.theme = y8cVar;
                        cldVar.format = "android";
                        final byte b14 = 2;
                        getConnectionsManager().sendRequest(cldVar, new RequestDelegate(this) { // from class: fh4
                            public final /* synthetic */ qh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b14) {
                                    case 0:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z2 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        qh4 qh4Var = this.b;
                                        if (z2) {
                                            qh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        qh4Var.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    final byte b15 = 3;
                    if (obj3 instanceof j2d) {
                        q0e q0eVar = new q0e();
                        q0eVar.url = ((j2d) obj3).url;
                        q0eVar.hash = 0;
                        getConnectionsManager().sendRequest(q0eVar, new RequestDelegate(this) { // from class: fh4
                            public final /* synthetic */ qh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b15) {
                                    case 0:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z2 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        qh4 qh4Var = this.b;
                                        if (z2) {
                                            qh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        qh4Var.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj3 instanceof qzc) {
                        qbe qbeVar = new qbe();
                        qbeVar.id.add(getMessagesController().u1((qzc) obj3));
                        final byte b16 = 4;
                        getConnectionsManager().sendRequest(qbeVar, new RequestDelegate(this) { // from class: fh4
                            public final /* synthetic */ qh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b16) {
                                    case 0:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z2 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        qh4 qh4Var = this.b;
                                        if (z2) {
                                            qh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        qh4Var.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if (obj3 instanceof tub) {
                        tub tubVar = (tub) obj3;
                        if (tubVar instanceof exb) {
                            txd txdVar = new txd();
                            txdVar.id.add(Long.valueOf(tubVar.id));
                            final byte b17 = 5;
                            getConnectionsManager().sendRequest(txdVar, new RequestDelegate(this) { // from class: fh4
                                public final /* synthetic */ qh4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                    switch (b17) {
                                        case 0:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z2 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                            qh4 qh4Var = this.b;
                                            if (z2) {
                                                qh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                            }
                                            qh4Var.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        default:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        if ((tubVar instanceof xwb) || (tubVar instanceof jxb)) {
                            uqd uqdVar = new uqd();
                            uqdVar.id.add(gj7.k1(tubVar));
                            final byte b18 = 6;
                            getConnectionsManager().sendRequest(uqdVar, new RequestDelegate(this) { // from class: fh4
                                public final /* synthetic */ qh4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                    switch (b18) {
                                        case 0:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z2 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                            qh4 qh4Var = this.b;
                                            if (z2) {
                                                qh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                            }
                                            qh4Var.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        default:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    }
                    if (!z) {
                        if (obj3 instanceof TLRPC.TL_messages_stickerSet) {
                            h0e h0eVar = new h0e();
                            f8c f8cVar = new f8c();
                            h0eVar.stickerset = f8cVar;
                            TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) obj3).set;
                            f8cVar.id = stickerSet.id;
                            f8cVar.access_hash = stickerSet.access_hash;
                            final byte b19 = 14;
                            getConnectionsManager().sendRequest(h0eVar, new RequestDelegate(this) { // from class: fh4
                                public final /* synthetic */ qh4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                    switch (b19) {
                                        case 0:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z2 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                            qh4 qh4Var = this.b;
                                            if (z2) {
                                                qh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                            }
                                            qh4Var.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        default:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        if (!(obj3 instanceof rrc)) {
                            if (!(obj3 instanceof x7c)) {
                                v(objArr);
                                return;
                            }
                            h0e h0eVar2 = new h0e();
                            h0eVar2.stickerset = (x7c) obj3;
                            final byte b20 = 16;
                            getConnectionsManager().sendRequest(h0eVar2, new RequestDelegate(this) { // from class: fh4
                                public final /* synthetic */ qh4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                    switch (b20) {
                                        case 0:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z2 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                            qh4 qh4Var = this.b;
                                            if (z2) {
                                                qh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                            }
                                            qh4Var.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        default:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        h0e h0eVar3 = new h0e();
                        f8c f8cVar2 = new f8c();
                        h0eVar3.stickerset = f8cVar2;
                        TLRPC.StickerSet stickerSet2 = ((rrc) obj3).set;
                        f8cVar2.id = stickerSet2.id;
                        f8cVar2.access_hash = stickerSet2.access_hash;
                        final byte b21 = 15;
                        getConnectionsManager().sendRequest(h0eVar3, new RequestDelegate(this) { // from class: fh4
                            public final /* synthetic */ qh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b21) {
                                    case 0:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z2 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        qh4 qh4Var = this.b;
                                        if (z2) {
                                            qh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        qh4Var.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    String str13 = (String) obj3;
                    if (str6.equals(str13)) {
                        if (this.f.isEmpty()) {
                            final byte b22 = 0;
                            getConnectionsManager().sendRequest(new hld(), new RequestDelegate(this) { // from class: gh4
                                public final /* synthetic */ qh4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                    byte b23 = b22;
                                    qh4 qh4Var = this.b;
                                    switch (b23) {
                                        case 0:
                                            qh4Var.a(qh4Var.f, tLObject2, tL_error);
                                            break;
                                        case 1:
                                            qh4Var.a(qh4Var.h, tLObject2, tL_error);
                                            break;
                                        case 2:
                                            qh4Var.a(qh4Var.n, tLObject2, tL_error);
                                            break;
                                        default:
                                            qh4Var.a(qh4Var.r, tLObject2, tL_error);
                                            break;
                                    }
                                }
                            });
                        }
                        this.f.add(new ph4(str7, str8));
                        return;
                    }
                    if (str13.startsWith(str5)) {
                        if (this.h.isEmpty()) {
                            final byte b23 = 1;
                            getConnectionsManager().sendRequest(new xzd(), new RequestDelegate(this) { // from class: gh4
                                public final /* synthetic */ qh4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                    byte b232 = b23;
                                    qh4 qh4Var = this.b;
                                    switch (b232) {
                                        case 0:
                                            qh4Var.a(qh4Var.f, tLObject2, tL_error);
                                            break;
                                        case 1:
                                            qh4Var.a(qh4Var.h, tLObject2, tL_error);
                                            break;
                                        case 2:
                                            qh4Var.a(qh4Var.n, tLObject2, tL_error);
                                            break;
                                        default:
                                            qh4Var.a(qh4Var.r, tLObject2, tL_error);
                                            break;
                                    }
                                }
                            });
                        }
                        this.h.add(new ph4(str7, str8));
                        return;
                    }
                    if (str4.equals(str13)) {
                        if (this.n.isEmpty()) {
                            final byte b24 = 2;
                            getConnectionsManager().sendRequest(new szd(), new RequestDelegate(this) { // from class: gh4
                                public final /* synthetic */ qh4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                    byte b232 = b24;
                                    qh4 qh4Var = this.b;
                                    switch (b232) {
                                        case 0:
                                            qh4Var.a(qh4Var.f, tLObject2, tL_error);
                                            break;
                                        case 1:
                                            qh4Var.a(qh4Var.h, tLObject2, tL_error);
                                            break;
                                        case 2:
                                            qh4Var.a(qh4Var.n, tLObject2, tL_error);
                                            break;
                                        default:
                                            qh4Var.a(qh4Var.r, tLObject2, tL_error);
                                            break;
                                    }
                                }
                            });
                        }
                        this.n.add(new ph4(str7, str8));
                        return;
                    }
                    if ("fav".equals(str13)) {
                        if (this.r.isEmpty()) {
                            getConnectionsManager().sendRequest(new oyd(), new RequestDelegate(this) { // from class: gh4
                                public final /* synthetic */ qh4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                    byte b232 = b15;
                                    qh4 qh4Var = this.b;
                                    switch (b232) {
                                        case 0:
                                            qh4Var.a(qh4Var.f, tLObject2, tL_error);
                                            break;
                                        case 1:
                                            qh4Var.a(qh4Var.h, tLObject2, tL_error);
                                            break;
                                        case 2:
                                            qh4Var.a(qh4Var.n, tLObject2, tL_error);
                                            break;
                                        default:
                                            qh4Var.a(qh4Var.r, tLObject2, tL_error);
                                            break;
                                    }
                                }
                            });
                        }
                        this.r.add(new ph4(str7, str8));
                        return;
                    }
                    if ("update".equals(str13)) {
                        vud vudVar = new vud();
                        try {
                            vudVar.source = a.b.getPackageManager().getInstallerPackageName(a.b.getPackageName());
                        } catch (Exception unused) {
                        }
                        if (vudVar.source == null) {
                            vudVar.source = "";
                        }
                        final byte b25 = 8;
                        getConnectionsManager().sendRequest(vudVar, new RequestDelegate(this) { // from class: fh4
                            public final /* synthetic */ qh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b25) {
                                    case 0:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z2 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        qh4 qh4Var = this.b;
                                        if (z2) {
                                            qh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        qh4Var.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    if ("speech_model".equals(str13)) {
                        l0e l0eVar = new l0e();
                        l0eVar.version = DictationAsr.N0();
                        final byte b26 = 9;
                        getConnectionsManager().sendRequest(l0eVar, new RequestDelegate(this) { // from class: fh4
                            public final /* synthetic */ qh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b26) {
                                    case 0:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z2 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        qh4 qh4Var = this.b;
                                        if (z2) {
                                            qh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        qh4Var.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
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
                            bzd bzdVar2 = new bzd();
                            bzdVar2.id.add(gj7.l1(Utilities.A(split[2]).intValue()));
                            final byte b27 = 13;
                            getConnectionsManager().sendRequest(bzdVar2, new RequestDelegate(this) { // from class: fh4
                                public final /* synthetic */ qh4 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                    switch (b27) {
                                        case 0:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 1:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 2:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 3:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 4:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 5:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 6:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 7:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 8:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 9:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 10:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 11:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 12:
                                            this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                            break;
                                        case 13:
                                            this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                            break;
                                        case 14:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 15:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 16:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 17:
                                            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                            boolean z2 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                            qh4 qh4Var = this.b;
                                            if (z2) {
                                                qh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                            }
                                            qh4Var.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 18:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 19:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 20:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 21:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 22:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        case 23:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                        default:
                                            this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                        xqd xqdVar2 = new xqd();
                        xqdVar2.channel = gj7.k1(getMessagesController().O0(B));
                        xqdVar2.id.add(gj7.l1(Utilities.A(split[2]).intValue()));
                        final byte b28 = 12;
                        getConnectionsManager().sendRequest(xqdVar2, new RequestDelegate(this) { // from class: fh4
                            public final /* synthetic */ qh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b28) {
                                    case 0:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z2 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        qh4 qh4Var = this.b;
                                        if (z2) {
                                            qh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        qh4Var.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    Long B2 = Utilities.B(str13);
                    long longValue = B2.longValue();
                    if (longValue > 0) {
                        b9e b9eVar = new b9e();
                        b9eVar.limit = 80;
                        b9eVar.offset = 0;
                        b9eVar.max_id = 0L;
                        gj7 messagesController = getMessagesController();
                        b9eVar.user_id = messagesController.u1(messagesController.b2(B2));
                        final byte b29 = 10;
                        getConnectionsManager().sendRequest(b9eVar, new RequestDelegate(this) { // from class: fh4
                            public final /* synthetic */ qh4 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                switch (b29) {
                                    case 0:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 1:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 2:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 3:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 4:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 5:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 6:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 7:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 8:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 9:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 10:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 11:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 12:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 13:
                                        this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                        break;
                                    case 14:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 15:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 16:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 17:
                                        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                        boolean z2 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                        qh4 qh4Var = this.b;
                                        if (z2) {
                                            qh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                        }
                                        qh4Var.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 18:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 19:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 20:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 21:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 22:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    case 23:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                    default:
                                        this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    n2e n2eVar = new n2e();
                    n2eVar.filter = new bgc((byte) 0);
                    n2eVar.limit = 80;
                    n2eVar.offset_id = 0;
                    n2eVar.q = "";
                    n2eVar.peer = getMessagesController().n1(longValue);
                    final byte b30 = 11;
                    getConnectionsManager().sendRequest(n2eVar, new RequestDelegate(this) { // from class: fh4
                        public final /* synthetic */ qh4 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                            switch (b30) {
                                case 0:
                                    this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                    break;
                                case 1:
                                    this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                    break;
                                case 2:
                                    this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                    break;
                                case 3:
                                    this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                    break;
                                case 4:
                                    this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                    break;
                                case 5:
                                    this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                    break;
                                case 6:
                                    this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                    break;
                                case 7:
                                    this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                    break;
                                case 8:
                                    this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                    break;
                                case 9:
                                    this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                    break;
                                case 10:
                                    this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                    break;
                                case 11:
                                    this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                    break;
                                case 12:
                                    this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                    break;
                                case 13:
                                    this.b.s(str7, str8, tLObject2, tL_error, false, false);
                                    break;
                                case 14:
                                    this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                    break;
                                case 15:
                                    this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                    break;
                                case 16:
                                    this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                    break;
                                case 17:
                                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                    boolean z2 = tLObject2 instanceof TLRPC.TL_help_premiumPromo;
                                    qh4 qh4Var = this.b;
                                    if (z2) {
                                        qh4Var.getMediaDataController().z1((TLRPC.TL_help_premiumPromo) tLObject2, currentTimeMillis, false);
                                    }
                                    qh4Var.s(str7, str8, tLObject2, tL_error, true, false);
                                    break;
                                case 18:
                                    this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                    break;
                                case 19:
                                    this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                    break;
                                case 20:
                                    this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                    break;
                                case 21:
                                    this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                    break;
                                case 22:
                                    this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                    break;
                                case 23:
                                    this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                    break;
                                default:
                                    this.b.s(str7, str8, tLObject2, tL_error, true, false);
                                    break;
                            }
                        }
                    });
                    return;
                }
                str = str9;
                HashMap hashMap2 = this.c;
                obj3 = obj2;
                if (Math.abs(SystemClock.elapsedRealtime() - this.e) >= 600000) {
                }
                b = b(str);
                if (b == null) {
                }
                final byte b32 = 19;
                if (!(obj3 instanceof odb)) {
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
        boolean z2 = obj instanceof t7c;
        final byte b2 = 1;
        HashMap hashMap = this.d;
        if (z2) {
            y2e y2eVar = (y2e) objArr[1];
            Object[] objArr2 = (Object[]) hashMap.get(y2eVar);
            if (objArr2 != null) {
                hashMap.remove(y2eVar);
                nm.h3(new ih4(this, y2eVar, objArr2, b2));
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
                    nm.h3(new jh4(this, tL_messages_sendMedia, objArr3, b2));
                    return;
                }
                return;
            }
        }
        if (z3 || (obj instanceof TLRPC.TL_inputMediaPhoto)) {
            Object obj3 = objArr[1];
            if (obj3 instanceof bud) {
                bud budVar = (bud) obj3;
                Object[] objArr4 = (Object[]) hashMap.get(budVar);
                if (objArr4 != null) {
                    hashMap.remove(budVar);
                    nm.h3(new kh4(this, budVar, objArr4, b2));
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
        boolean z4 = obj instanceof cxd;
        if (!z4 && !((z = obj instanceof ovd))) {
            if (obj instanceof bud) {
                TLRPC.InputMedia inputMedia2 = ((bud) obj).media;
                if (!(inputMedia2 instanceof TLRPC.TL_inputMediaPaidMedia)) {
                }
            }
            if (!z4 && !z) {
                if ((obj instanceof l2e) || (obj instanceof m2e) || (obj instanceof q9e) || (obj instanceof fxd)) {
                    return;
                }
                if (obj instanceof mxd) {
                    getConnectionsManager().sendRequest((mxd) obj, (RequestDelegate) objArr[1]);
                    return;
                }
                Object obj4 = objArr[1];
                if (obj4 instanceof zf4) {
                    zf4 zf4Var = (zf4) obj4;
                    zf4Var.z0 = false;
                    tg4.d("debug_loading: " + zf4Var.I0.getName() + " reference can't update: fail operation ");
                    zf4Var.j(0, false);
                    return;
                }
                return;
            }
            nm.h3(new Runnable(this) { // from class: mh4
                public final /* synthetic */ qh4 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    Object[] objArr5 = objArr;
                    qh4 qh4Var = this.b;
                    switch (b3) {
                        case 0:
                            qh4Var.getSendMessagesHelper().N((TLMethod) objArr5[0], (xa7) objArr5[1], (String) objArr5[2], (hfa) objArr5[3], ((Boolean) objArr5[4]).booleanValue(), (hfa) objArr5[5], null, null, ((Boolean) objArr5[6]).booleanValue());
                            break;
                        default:
                            qh4Var.getSendMessagesHelper().N((TLMethod) objArr5[0], (xa7) objArr5[1], (String) objArr5[2], (hfa) objArr5[3], ((Boolean) objArr5[4]).booleanValue(), (hfa) objArr5[5], null, null, ((Boolean) objArr5[6]).booleanValue());
                            break;
                    }
                }
            });
            return;
        }
        nm.h3(new Runnable(this) { // from class: mh4
            public final /* synthetic */ qh4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                Object[] objArr5 = objArr;
                qh4 qh4Var = this.b;
                switch (b3) {
                    case 0:
                        qh4Var.getSendMessagesHelper().N((TLMethod) objArr5[0], (xa7) objArr5[1], (String) objArr5[2], (hfa) objArr5[3], ((Boolean) objArr5[4]).booleanValue(), (hfa) objArr5[5], null, null, ((Boolean) objArr5[6]).booleanValue());
                        break;
                    default:
                        qh4Var.getSendMessagesHelper().N((TLMethod) objArr5[0], (xa7) objArr5[1], (String) objArr5[2], (hfa) objArr5[3], ((Boolean) objArr5[4]).booleanValue(), (hfa) objArr5[5], null, null, ((Boolean) objArr5[6]).booleanValue());
                        break;
                }
            }
        });
    }
}
