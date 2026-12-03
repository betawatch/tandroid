// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class r57 extends r94 {
    public final fsa X;
    public final /* synthetic */ y57 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r57(y57 y57Var) {
        super(100, false);
        this.Y = y57Var;
        this.X = new fsa();
    }

    @Override // r94
    public final fsa B1(int i) {
        TLRPC.PhotoSize x;
        o57 o57Var = this.Y.f;
        fsa fsaVar = this.X;
        int i2 = 0;
        fsaVar.c = false;
        if (i == 0) {
            fsaVar.a = this.m;
            fsaVar.b = r0.e.h;
            fsaVar.c = true;
            return fsaVar;
        }
        int i3 = i - 1;
        if (o57Var.I() == null && o57Var.V == null) {
            i = i3;
        }
        fsaVar.a = 0.0f;
        fsaVar.b = 0.0f;
        Object J = o57Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize x2 = pe4.x(document.thumbs, 90, false, null, false);
                fsaVar.a = x2 != null ? x2.w : 100.0f;
                fsaVar.b = x2 != null ? x2.h : 100.0f;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        fsaVar.a = documentAttribute.w;
                        fsaVar.b = documentAttribute.h;
                        return fsaVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        fsaVar.a = documentAttribute2.w;
                        fsaVar.b = documentAttribute2.h;
                        return fsaVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if ((documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        fsaVar.a = documentAttribute3.w;
                        fsaVar.b = documentAttribute3.h;
                        return fsaVar;
                    }
                    i2++;
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (x = pe4.x(photo.sizes, ol.Z0(false), false, null, false)) != null) {
                    fsaVar.a = x.w;
                    fsaVar.b = x.h;
                }
            }
        }
        return fsaVar;
    }

    @Override // zc9
    public final int z() {
        o57 o57Var = this.Y.f;
        return (o57Var.I() == null && o57Var.V == null) ? A() : A() - 1;
    }
}
