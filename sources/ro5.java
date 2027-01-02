// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ro5 extends qnc {
    public final TLRPC.Photo a;
    public final h3c b;

    public ro5(TLRPC.Photo photo) {
        this.a = photo;
        h3c h3cVar = new h3c((byte) 0);
        h3cVar.id = photo.id;
        h3cVar.file_reference = photo.file_reference;
        h3cVar.access_hash = photo.access_hash;
        this.b = h3cVar;
    }
}
