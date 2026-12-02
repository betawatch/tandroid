// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class s57 extends r94 {
    public final gsa X;
    public final /* synthetic */ z57 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s57(z57 z57Var) {
        super(100, false);
        this.Y = z57Var;
        this.X = new gsa();
    }

    @Override // r94
    public final gsa B1(int i) {
        TLRPC.PhotoSize x;
        p57 p57Var = this.Y.f;
        gsa gsaVar = this.X;
        int i2 = 0;
        gsaVar.c = false;
        if (i == 0) {
            gsaVar.a = this.m;
            gsaVar.b = r0.e.h;
            gsaVar.c = true;
            return gsaVar;
        }
        int i3 = i - 1;
        if (p57Var.I() == null && p57Var.V == null) {
            i = i3;
        }
        gsaVar.a = 0.0f;
        gsaVar.b = 0.0f;
        Object J = p57Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize x2 = qe4.x(document.thumbs, 90, false, null, false);
                gsaVar.a = x2 != null ? x2.w : 100.0f;
                gsaVar.b = x2 != null ? x2.h : 100.0f;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        gsaVar.a = documentAttribute.w;
                        gsaVar.b = documentAttribute.h;
                        return gsaVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        gsaVar.a = documentAttribute2.w;
                        gsaVar.b = documentAttribute2.h;
                        return gsaVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if ((documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        gsaVar.a = documentAttribute3.w;
                        gsaVar.b = documentAttribute3.h;
                        return gsaVar;
                    }
                    i2++;
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (x = qe4.x(photo.sizes, ol.Z0(false), false, null, false)) != null) {
                    gsaVar.a = x.w;
                    gsaVar.b = x.h;
                }
            }
        }
        return gsaVar;
    }

    @Override // ad9
    public final int z() {
        p57 p57Var = this.Y.f;
        return (p57Var.I() == null && p57Var.V == null) ? A() : A() - 1;
    }
}
