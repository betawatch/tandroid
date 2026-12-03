// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qbb {
    public int a;
    public String b;
    public TLRPC.Photo c;
    public TLRPC.Document d;

    public static qbb a(TL_stories.TL_storyAlbum tL_storyAlbum) {
        qbb qbbVar = new qbb();
        qbbVar.a = tL_storyAlbum.album_id;
        qbbVar.b = tL_storyAlbum.title;
        qbbVar.c = tL_storyAlbum.icon_photo;
        qbbVar.d = tL_storyAlbum.icon_video;
        return qbbVar;
    }
}
