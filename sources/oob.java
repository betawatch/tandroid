// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class oob {
    public int a;
    public String b;
    public TLRPC.Photo c;
    public TLRPC.Document d;

    public static oob a(TL_stories.TL_storyAlbum tL_storyAlbum) {
        oob oobVar = new oob();
        oobVar.a = tL_storyAlbum.album_id;
        oobVar.b = tL_storyAlbum.title;
        oobVar.c = tL_storyAlbum.icon_photo;
        oobVar.d = tL_storyAlbum.icon_video;
        return oobVar;
    }
}
