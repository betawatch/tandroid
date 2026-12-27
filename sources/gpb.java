// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gpb {
    public int a;
    public String b;
    public TLRPC.Photo c;
    public TLRPC.Document d;

    public static gpb a(TL_stories.TL_storyAlbum tL_storyAlbum) {
        gpb gpbVar = new gpb();
        gpbVar.a = tL_storyAlbum.album_id;
        gpbVar.b = tL_storyAlbum.title;
        gpbVar.c = tL_storyAlbum.icon_photo;
        gpbVar.d = tL_storyAlbum.icon_video;
        return gpbVar;
    }
}
