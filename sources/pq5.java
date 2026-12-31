// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pq5 extends TLRPC.PhotoSize {
    public final TLRPC.Photo a;
    public final x4c b;

    public pq5(TLRPC.Photo photo) {
        this.a = photo;
        x4c x4cVar = new x4c((byte) 0);
        x4cVar.id = photo.id;
        x4cVar.file_reference = photo.file_reference;
        x4cVar.access_hash = photo.access_hash;
        this.b = x4cVar;
    }
}
