// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class d67 extends r94 {
    public final sta X;
    public final /* synthetic */ k67 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d67(k67 k67Var) {
        super(100, false);
        this.Y = k67Var;
        this.X = new sta();
    }

    @Override // r94
    public final sta B1(int i) {
        TLRPC.PhotoSize x;
        a67 a67Var = this.Y.f;
        sta staVar = this.X;
        int i2 = 0;
        staVar.c = false;
        if (i == 0) {
            staVar.a = this.m;
            staVar.b = r0.e.h;
            staVar.c = true;
            return staVar;
        }
        int i3 = i - 1;
        if (a67Var.I() == null && a67Var.V == null) {
            i = i3;
        }
        staVar.a = 0.0f;
        staVar.b = 0.0f;
        Object J = a67Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize x2 = ze4.x(document.thumbs, 90, false, null, false);
                staVar.a = x2 != null ? x2.w : 100.0f;
                staVar.b = x2 != null ? x2.h : 100.0f;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        staVar.a = documentAttribute.w;
                        staVar.b = documentAttribute.h;
                        return staVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        staVar.a = documentAttribute2.w;
                        staVar.b = documentAttribute2.h;
                        return staVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if ((documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        staVar.a = documentAttribute3.w;
                        staVar.b = documentAttribute3.h;
                        return staVar;
                    }
                    i2++;
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (x = ze4.x(photo.sizes, pl.Z0(false), false, null, false)) != null) {
                    staVar.a = x.w;
                    staVar.b = x.h;
                }
            }
        }
        return staVar;
    }

    @Override // fe9
    public final int z() {
        a67 a67Var = this.Y.f;
        return (a67Var.I() == null && a67Var.V == null) ? A() : A() - 1;
    }
}
