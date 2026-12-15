// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class a87 extends pa4 {
    public final iwa X;
    public final /* synthetic */ h87 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a87(h87 h87Var) {
        super(100, false);
        this.Y = h87Var;
        this.X = new iwa();
    }

    @Override // pa4
    public final iwa B1(int i) {
        TLRPC.PhotoSize x;
        x77 x77Var = this.Y.f;
        iwa iwaVar = this.X;
        int i2 = 0;
        iwaVar.c = false;
        if (i == 0) {
            iwaVar.a = this.m;
            iwaVar.b = r0.e.h;
            iwaVar.c = true;
            return iwaVar;
        }
        int i3 = i - 1;
        if (x77Var.I() == null && x77Var.V == null) {
            i = i3;
        }
        iwaVar.a = 0.0f;
        iwaVar.b = 0.0f;
        Object J = x77Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize x2 = xf4.x(document.thumbs, 90, false, null, false);
                iwaVar.a = x2 != null ? x2.w : 100.0f;
                iwaVar.b = x2 != null ? x2.h : 100.0f;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        iwaVar.a = documentAttribute.w;
                        iwaVar.b = documentAttribute.h;
                        return iwaVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        iwaVar.a = documentAttribute2.w;
                        iwaVar.b = documentAttribute2.h;
                        return iwaVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if ((documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        iwaVar.a = documentAttribute3.w;
                        iwaVar.b = documentAttribute3.h;
                        return iwaVar;
                    }
                    i2++;
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (x = xf4.x(photo.sizes, bm.a1(false), false, null, false)) != null) {
                    iwaVar.a = x.w;
                    iwaVar.b = x.h;
                }
            }
        }
        return iwaVar;
    }

    @Override // qg9
    public final int z() {
        x77 x77Var = this.Y.f;
        return (x77Var.I() == null && x77Var.V == null) ? A() : A() - 1;
    }
}
