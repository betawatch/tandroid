// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class s37 extends t84 {
    public final kpa X;
    public final /* synthetic */ z37 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s37(z37 z37Var) {
        super(100, false);
        this.Y = z37Var;
        this.X = new kpa();
    }

    @Override // t84
    public final kpa B1(int i) {
        TLRPC.PhotoSize w;
        p37 p37Var = this.Y.f;
        kpa kpaVar = this.X;
        int i2 = 0;
        kpaVar.c = false;
        if (i == 0) {
            kpaVar.a = this.m;
            kpaVar.b = r0.e.h;
            kpaVar.c = true;
            return kpaVar;
        }
        int i3 = i - 1;
        if (p37Var.I() == null && p37Var.V == null) {
            i = i3;
        }
        kpaVar.a = 0.0f;
        kpaVar.b = 0.0f;
        Object J = p37Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize w2 = ad4.w(document.thumbs, 90, false, null, false);
                kpaVar.a = w2 != null ? w2.w : 100.0f;
                kpaVar.b = w2 != null ? w2.h : 100.0f;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        kpaVar.a = documentAttribute.w;
                        kpaVar.b = documentAttribute.h;
                        return kpaVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        kpaVar.a = documentAttribute2.w;
                        kpaVar.b = documentAttribute2.h;
                        return kpaVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if ((documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        kpaVar.a = documentAttribute3.w;
                        kpaVar.b = documentAttribute3.h;
                        return kpaVar;
                    }
                    i2++;
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (w = ad4.w(photo.sizes, hm.Y0(false), false, null, false)) != null) {
                    kpaVar.a = w.w;
                    kpaVar.b = w.h;
                }
            }
        }
        return kpaVar;
    }

    @Override // ia9
    public final int z() {
        p37 p37Var = this.Y.f;
        return (p37Var.I() == null && p37Var.V == null) ? A() : A() - 1;
    }
}
