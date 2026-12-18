// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class sd7 extends zd4 {
    public final g4b X;
    public final /* synthetic */ zd7 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd7(zd7 zd7Var) {
        super(100, false);
        this.Y = zd7Var;
        this.X = new g4b();
    }

    @Override // zd4
    public final g4b B1(int i) {
        TLRPC.PhotoSize x;
        pd7 pd7Var = this.Y.f;
        g4b g4bVar = this.X;
        int i2 = 0;
        g4bVar.c = false;
        if (i == 0) {
            g4bVar.a = this.m;
            g4bVar.b = r0.e.h;
            g4bVar.c = true;
            return g4bVar;
        }
        int i3 = i - 1;
        if (pd7Var.I() == null && pd7Var.Y == null) {
            i = i3;
        }
        g4bVar.a = 0.0f;
        g4bVar.b = 0.0f;
        Object J = pd7Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize x2 = kj4.x(document.thumbs, 90, false, null, false);
                g4bVar.a = x2 != null ? x2.w : 100.0f;
                g4bVar.b = x2 != null ? x2.h : 100.0f;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        g4bVar.a = documentAttribute.w;
                        g4bVar.b = documentAttribute.h;
                        return g4bVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        g4bVar.a = documentAttribute2.w;
                        g4bVar.b = documentAttribute2.h;
                        return g4bVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if ((documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        g4bVar.a = documentAttribute3.w;
                        g4bVar.b = documentAttribute3.h;
                        return g4bVar;
                    }
                    i2++;
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (x = kj4.x(photo.sizes, cm.a1(false), false, null, false)) != null) {
                    g4bVar.a = x.w;
                    g4bVar.b = x.h;
                }
            }
        }
        return g4bVar;
    }

    @Override // nn9
    public final int z() {
        pd7 pd7Var = this.Y.f;
        return (pd7Var.I() == null && pd7Var.Y == null) ? A() : A() - 1;
    }
}
