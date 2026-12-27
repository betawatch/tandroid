// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class je7 extends ve4 {
    public final w4b X;
    public final /* synthetic */ pe7 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je7(pe7 pe7Var) {
        super(100, false);
        this.Y = pe7Var;
        this.X = new w4b();
    }

    @Override // ve4
    public final w4b B1(int i) {
        TLRPC.PhotoSize y;
        ge7 ge7Var = this.Y.f;
        w4b w4bVar = this.X;
        int i2 = 0;
        w4bVar.c = false;
        if (i == 0) {
            w4bVar.a = this.m;
            w4bVar.b = r0.e.h;
            w4bVar.c = true;
            return w4bVar;
        }
        int i3 = i - 1;
        if (ge7Var.I() == null && ge7Var.Y == null) {
            i = i3;
        }
        w4bVar.a = 0.0f;
        w4bVar.b = 0.0f;
        Object J = ge7Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize y2 = gk4.y(document.thumbs, 90, false, null, false);
                w4bVar.a = y2 != null ? y2.w : 100.0f;
                w4bVar.b = y2 != null ? y2.h : 100.0f;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        w4bVar.a = documentAttribute.w;
                        w4bVar.b = documentAttribute.h;
                        return w4bVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        w4bVar.a = documentAttribute2.w;
                        w4bVar.b = documentAttribute2.h;
                        return w4bVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if ((documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        w4bVar.a = documentAttribute3.w;
                        w4bVar.b = documentAttribute3.h;
                        return w4bVar;
                    }
                    i2++;
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (y = gk4.y(photo.sizes, an.b1(false), false, null, false)) != null) {
                    w4bVar.a = y.w;
                    w4bVar.b = y.h;
                }
            }
        }
        return w4bVar;
    }

    @Override // bo9
    public final int z() {
        ge7 ge7Var = this.Y.f;
        return (ge7Var.I() == null && ge7Var.Y == null) ? A() : A() - 1;
    }
}
