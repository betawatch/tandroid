// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class sfb {
    public int a;
    public String b;
    public TLRPC.Photo c;
    public TLRPC.Document d;

    public static sfb a(TL_stories.TL_storyAlbum tL_storyAlbum) {
        sfb sfbVar = new sfb();
        sfbVar.a = tL_storyAlbum.album_id;
        sfbVar.b = tL_storyAlbum.title;
        sfbVar.c = tL_storyAlbum.icon_photo;
        sfbVar.d = tL_storyAlbum.icon_video;
        return sfbVar;
    }
}
