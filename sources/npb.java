// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class npb {
    public int a;
    public String b;
    public TLRPC.Photo c;
    public TLRPC.Document d;

    public static npb a(TL_stories.TL_storyAlbum tL_storyAlbum) {
        npb npbVar = new npb();
        npbVar.a = tL_storyAlbum.album_id;
        npbVar.b = tL_storyAlbum.title;
        npbVar.c = tL_storyAlbum.icon_photo;
        npbVar.d = tL_storyAlbum.icon_video;
        return npbVar;
    }
}
