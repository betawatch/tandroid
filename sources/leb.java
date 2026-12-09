// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class leb {
    public int a;
    public String b;
    public TLRPC.Photo c;
    public TLRPC.Document d;

    public static leb a(TL_stories.TL_storyAlbum tL_storyAlbum) {
        leb lebVar = new leb();
        lebVar.a = tL_storyAlbum.album_id;
        lebVar.b = tL_storyAlbum.title;
        lebVar.c = tL_storyAlbum.icon_photo;
        lebVar.d = tL_storyAlbum.icon_video;
        return lebVar;
    }
}
