// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class rbb {
    public int a;
    public String b;
    public TLRPC.Photo c;
    public TLRPC.Document d;

    public static rbb a(TL_stories.TL_storyAlbum tL_storyAlbum) {
        rbb rbbVar = new rbb();
        rbbVar.a = tL_storyAlbum.album_id;
        rbbVar.b = tL_storyAlbum.title;
        rbbVar.c = tL_storyAlbum.icon_photo;
        rbbVar.d = tL_storyAlbum.icon_video;
        return rbbVar;
    }
}
