// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class pdb {
    public int a;
    public String b;
    public TLRPC.Photo c;
    public TLRPC.Document d;

    public static pdb a(TL_stories.TL_storyAlbum tL_storyAlbum) {
        pdb pdbVar = new pdb();
        pdbVar.a = tL_storyAlbum.album_id;
        pdbVar.b = tL_storyAlbum.title;
        pdbVar.c = tL_storyAlbum.icon_photo;
        pdbVar.d = tL_storyAlbum.icon_video;
        return pdbVar;
    }
}
