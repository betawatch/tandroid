// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class qfb {
    public int a;
    public String b;
    public TLRPC.Photo c;
    public TLRPC.Document d;

    public static qfb a(puc pucVar) {
        qfb qfbVar = new qfb();
        qfbVar.a = pucVar.album_id;
        qfbVar.b = pucVar.title;
        qfbVar.c = pucVar.icon_photo;
        qfbVar.d = pucVar.icon_video;
        return qfbVar;
    }
}
