// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hob {
    public int a;
    public String b;
    public TLRPC.Photo c;
    public TLRPC.Document d;

    public static hob a(TL_stories.TL_storyAlbum tL_storyAlbum) {
        hob hobVar = new hob();
        hobVar.a = tL_storyAlbum.album_id;
        hobVar.b = tL_storyAlbum.title;
        hobVar.c = tL_storyAlbum.icon_photo;
        hobVar.d = tL_storyAlbum.icon_video;
        return hobVar;
    }
}
