// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class gdb {
    public int a;
    public String b;
    public TLRPC.Photo c;
    public TLRPC.Document d;

    public static gdb a(TL_stories.TL_storyAlbum tL_storyAlbum) {
        gdb gdbVar = new gdb();
        gdbVar.a = tL_storyAlbum.album_id;
        gdbVar.b = tL_storyAlbum.title;
        gdbVar.c = tL_storyAlbum.icon_photo;
        gdbVar.d = tL_storyAlbum.icon_video;
        return gdbVar;
    }
}
