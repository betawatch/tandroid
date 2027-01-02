// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class h3b {
    public int a;
    public String b;
    public TLRPC.Photo c;
    public dsb d;

    public static h3b a(g0d g0dVar) {
        h3b h3bVar = new h3b();
        h3bVar.a = g0dVar.album_id;
        h3bVar.b = g0dVar.title;
        h3bVar.c = g0dVar.icon_photo;
        h3bVar.d = g0dVar.icon_video;
        return h3bVar;
    }
}
