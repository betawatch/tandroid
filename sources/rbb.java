// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
