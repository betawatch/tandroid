// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class geb {
    public int a;
    public String b;
    public TLRPC.Photo c;
    public TLRPC.Document d;

    public static geb a(TL_stories.TL_storyAlbum tL_storyAlbum) {
        geb gebVar = new geb();
        gebVar.a = tL_storyAlbum.album_id;
        gebVar.b = tL_storyAlbum.title;
        gebVar.c = tL_storyAlbum.icon_photo;
        gebVar.d = tL_storyAlbum.icon_video;
        return gebVar;
    }
}
