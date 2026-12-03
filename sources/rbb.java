// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
