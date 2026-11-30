// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class a47 extends b84 {
    public final jqa X;
    public final /* synthetic */ h47 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a47(h47 h47Var) {
        super(100, false);
        this.Y = h47Var;
        this.X = new jqa();
    }

    @Override // b84
    public final jqa B1(int i) {
        TLRPC.PhotoSize x;
        x37 x37Var = this.Y.f;
        jqa jqaVar = this.X;
        int i2 = 0;
        jqaVar.c = false;
        if (i == 0) {
            jqaVar.a = this.m;
            jqaVar.b = r0.e.h;
            jqaVar.c = true;
            return jqaVar;
        }
        int i3 = i - 1;
        if (x37Var.I() == null && x37Var.V == null) {
            i = i3;
        }
        jqaVar.a = 0.0f;
        jqaVar.b = 0.0f;
        Object J = x37Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize x2 = zc4.x(document.thumbs, 90, false, null, false);
                jqaVar.a = x2 != null ? x2.w : 100.0f;
                jqaVar.b = x2 != null ? x2.h : 100.0f;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        jqaVar.a = documentAttribute.w;
                        jqaVar.b = documentAttribute.h;
                        return jqaVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        jqaVar.a = documentAttribute2.w;
                        jqaVar.b = documentAttribute2.h;
                        return jqaVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if ((documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        jqaVar.a = documentAttribute3.w;
                        jqaVar.b = documentAttribute3.h;
                        return jqaVar;
                    }
                    i2++;
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (x = zc4.x(photo.sizes, hl.Z0(false), false, null, false)) != null) {
                    jqaVar.a = x.w;
                    jqaVar.b = x.h;
                }
            }
        }
        return jqaVar;
    }

    @Override // fb9
    public final int z() {
        x37 x37Var = this.Y.f;
        return (x37Var.I() == null && x37Var.V == null) ? A() : A() - 1;
    }
}
