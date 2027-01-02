// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class qvd {
    public static void a(kec kecVar) {
        kecVar.live_photo = (kecVar.flags & 2048) != 0;
    }

    public static dsb b(fec fecVar) {
        if (!fecVar.alt_documents.isEmpty()) {
            rd7 w1 = rd7.w1(yhf.w0);
            if (!w1.getUserConfig().p() || !w1.W3) {
                return fecVar.alt_documents.get(0);
            }
        }
        return fecVar.document;
    }

    public static void c(kec kecVar, TLRPC.Video video, String str) {
        dsb rsbVar;
        if (video == null) {
            return;
        }
        if (video instanceof TLRPC.TL_videoEncrypted) {
            rsbVar = new TLRPC.TL_documentEncrypted();
            rsbVar.key = video.key;
            rsbVar.iv = video.iv;
        } else {
            rsbVar = new rsb();
        }
        rsbVar.file_reference = new byte[0];
        rsbVar.id = video.id;
        rsbVar.access_hash = video.access_hash;
        rsbVar.date = video.date;
        String str2 = video.mime_type;
        if (str2 == null) {
            str2 = "video/mp4";
        }
        rsbVar.mime_type = str2;
        rsbVar.size = video.size;
        rsbVar.thumbs.add(video.thumb);
        rsbVar.dc_id = video.dc_id;
        psb psbVar = new psb();
        psbVar.w = video.w;
        psbVar.h = video.h;
        psbVar.duration = video.duration;
        rsbVar.attributes.add(psbVar);
        kecVar.flags = 3;
        kecVar.document = rsbVar;
        kecVar.captionLegacy = str;
    }
}
