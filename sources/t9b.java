// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class t9b {
    public int a;
    public String b;
    public TLRPC.Photo c;
    public TLRPC.Document d;

    public static t9b a(TL_stories.TL_storyAlbum tL_storyAlbum) {
        t9b t9bVar = new t9b();
        t9bVar.a = tL_storyAlbum.album_id;
        t9bVar.b = tL_storyAlbum.title;
        t9bVar.c = tL_storyAlbum.icon_photo;
        t9bVar.d = tL_storyAlbum.icon_video;
        return t9bVar;
    }
}
