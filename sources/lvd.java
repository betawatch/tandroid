// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class lvd {
    public static void a(rfc rfcVar) {
        int i = rfcVar.flags;
        rfcVar.live_photo = (i & 2048) != 0;
        if (rfcVar.document != null) {
            rfcVar.flags = i | 1;
        }
    }

    public static TLRPC.Document b(mfc mfcVar) {
        if (!mfcVar.alt_documents.isEmpty()) {
            gg7 w1 = gg7.w1(zhf.w0);
            if (!w1.getUserConfig().p() || !w1.W3) {
                return mfcVar.alt_documents.get(0);
            }
        }
        return mfcVar.document;
    }

    public static void c(rfc rfcVar, TLRPC.Video video, String str) {
        TLRPC.Document tL_document;
        if (video == null) {
            return;
        }
        if (video instanceof TLRPC.TL_videoEncrypted) {
            tL_document = new TLRPC.TL_documentEncrypted();
            tL_document.key = video.key;
            tL_document.iv = video.iv;
        } else {
            tL_document = new TLRPC.TL_document();
        }
        tL_document.file_reference = new byte[0];
        tL_document.id = video.id;
        tL_document.access_hash = video.access_hash;
        tL_document.date = video.date;
        String str2 = video.mime_type;
        if (str2 == null) {
            str2 = "video/mp4";
        }
        tL_document.mime_type = str2;
        tL_document.size = video.size;
        tL_document.thumbs.add(video.thumb);
        tL_document.dc_id = video.dc_id;
        qvb qvbVar = new qvb();
        qvbVar.w = video.w;
        qvbVar.h = video.h;
        qvbVar.duration = video.duration;
        tL_document.attributes.add(qvbVar);
        rfcVar.flags = 3;
        rfcVar.document = tL_document;
        rfcVar.captionLegacy = str;
    }
}
