// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pnb {
    public int a;
    public String b;
    public TLRPC.Photo c;
    public TLRPC.Document d;

    public static pnb a(TL_stories.TL_storyAlbum tL_storyAlbum) {
        pnb pnbVar = new pnb();
        pnbVar.a = tL_storyAlbum.album_id;
        pnbVar.b = tL_storyAlbum.title;
        pnbVar.c = tL_storyAlbum.icon_photo;
        pnbVar.d = tL_storyAlbum.icon_video;
        return pnbVar;
    }
}
