// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
