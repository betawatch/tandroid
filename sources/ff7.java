// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ff7 extends df4 {
    public final c6b X;
    public final /* synthetic */ mf7 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff7(mf7 mf7Var) {
        super(100, false);
        this.Y = mf7Var;
        this.X = new c6b();
    }

    @Override // df4
    public final c6b B1(int i) {
        TLRPC.PhotoSize y;
        cf7 cf7Var = this.Y.f;
        c6b c6bVar = this.X;
        int i2 = 0;
        c6bVar.c = false;
        if (i == 0) {
            c6bVar.a = this.m;
            c6bVar.b = r0.e.h;
            c6bVar.c = true;
            return c6bVar;
        }
        int i3 = i - 1;
        if (cf7Var.I() == null && cf7Var.Y == null) {
            i = i3;
        }
        c6bVar.a = 0.0f;
        c6bVar.b = 0.0f;
        Object J = cf7Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize y2 = ok4.y(document.thumbs, 90, false, null, false);
                c6bVar.a = y2 != null ? y2.w : 100.0f;
                c6bVar.b = y2 != null ? y2.h : 100.0f;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        c6bVar.a = documentAttribute.w;
                        c6bVar.b = documentAttribute.h;
                        return c6bVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        c6bVar.a = documentAttribute2.w;
                        c6bVar.b = documentAttribute2.h;
                        return c6bVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if ((documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        c6bVar.a = documentAttribute3.w;
                        c6bVar.b = documentAttribute3.h;
                        return c6bVar;
                    }
                    i2++;
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (y = ok4.y(photo.sizes, cn.b1(false), false, null, false)) != null) {
                    c6bVar.a = y.w;
                    c6bVar.b = y.h;
                }
            }
        }
        return c6bVar;
    }

    @Override // gp9
    public final int z() {
        cf7 cf7Var = this.Y.f;
        return (cf7Var.I() == null && cf7Var.Y == null) ? A() : A() - 1;
    }
}
