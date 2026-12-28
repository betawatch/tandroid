// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ut5 extends TLRPC.PhotoSize {
    public final TLRPC.Photo a;
    public final f6c b;

    public ut5(TLRPC.Photo photo) {
        this.a = photo;
        f6c f6cVar = new f6c((byte) 0);
        f6cVar.id = photo.id;
        f6cVar.file_reference = photo.file_reference;
        f6cVar.access_hash = photo.access_hash;
        this.b = f6cVar;
    }
}
