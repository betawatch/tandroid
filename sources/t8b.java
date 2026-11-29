// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class t8b {
    public int a;
    public String b;
    public TLRPC.Photo c;
    public TLRPC.Document d;

    public static t8b a(TL_stories.TL_storyAlbum tL_storyAlbum) {
        t8b t8bVar = new t8b();
        t8bVar.a = tL_storyAlbum.album_id;
        t8bVar.b = tL_storyAlbum.title;
        t8bVar.c = tL_storyAlbum.icon_photo;
        t8bVar.d = tL_storyAlbum.icon_video;
        return t8bVar;
    }
}
