// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class c87 extends pa4 {
    public final kwa X;
    public final /* synthetic */ j87 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c87(j87 j87Var) {
        super(100, false);
        this.Y = j87Var;
        this.X = new kwa();
    }

    @Override // pa4
    public final kwa B1(int i) {
        TLRPC.PhotoSize x;
        z77 z77Var = this.Y.f;
        kwa kwaVar = this.X;
        int i2 = 0;
        kwaVar.c = false;
        if (i == 0) {
            kwaVar.a = this.m;
            kwaVar.b = r0.e.h;
            kwaVar.c = true;
            return kwaVar;
        }
        int i3 = i - 1;
        if (z77Var.I() == null && z77Var.V == null) {
            i = i3;
        }
        kwaVar.a = 0.0f;
        kwaVar.b = 0.0f;
        Object J = z77Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize x2 = xf4.x(document.thumbs, 90, false, null, false);
                kwaVar.a = x2 != null ? x2.w : 100.0f;
                kwaVar.b = x2 != null ? x2.h : 100.0f;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        kwaVar.a = documentAttribute.w;
                        kwaVar.b = documentAttribute.h;
                        return kwaVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        kwaVar.a = documentAttribute2.w;
                        kwaVar.b = documentAttribute2.h;
                        return kwaVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if ((documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        kwaVar.a = documentAttribute3.w;
                        kwaVar.b = documentAttribute3.h;
                        return kwaVar;
                    }
                    i2++;
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (x = xf4.x(photo.sizes, bm.a1(false), false, null, false)) != null) {
                    kwaVar.a = x.w;
                    kwaVar.b = x.h;
                }
            }
        }
        return kwaVar;
    }

    @Override // sg9
    public final int z() {
        z77 z77Var = this.Y.f;
        return (z77Var.I() == null && z77Var.V == null) ? A() : A() - 1;
    }
}
