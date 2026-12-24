// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class shb {
    public int a;
    public String b;
    public TLRPC.Photo c;
    public TLRPC.Document d;

    public static shb a(TL_stories.TL_storyAlbum tL_storyAlbum) {
        shb shbVar = new shb();
        shbVar.a = tL_storyAlbum.album_id;
        shbVar.b = tL_storyAlbum.title;
        shbVar.c = tL_storyAlbum.icon_photo;
        shbVar.d = tL_storyAlbum.icon_video;
        return shbVar;
    }
}
