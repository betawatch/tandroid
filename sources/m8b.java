// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class m8b {
    public int a;
    public String b;
    public TLRPC.Photo c;
    public TLRPC.Document d;

    public static m8b a(c0d c0dVar) {
        m8b m8bVar = new m8b();
        m8bVar.a = c0dVar.album_id;
        m8bVar.b = c0dVar.title;
        m8bVar.c = c0dVar.icon_photo;
        m8bVar.d = c0dVar.icon_video;
        return m8bVar;
    }
}
