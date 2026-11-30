// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class m8b {
    public int a;
    public String b;
    public TLRPC.Photo c;
    public TLRPC.Document d;

    public static m8b a(TL_stories.TL_storyAlbum tL_storyAlbum) {
        m8b m8bVar = new m8b();
        m8bVar.a = tL_storyAlbum.album_id;
        m8bVar.b = tL_storyAlbum.title;
        m8bVar.c = tL_storyAlbum.icon_photo;
        m8bVar.d = tL_storyAlbum.icon_video;
        return m8bVar;
    }
}
