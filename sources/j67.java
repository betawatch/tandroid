// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class j67 extends v94 {
    public final fua X;
    public final /* synthetic */ q67 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j67(q67 q67Var) {
        super(100, false);
        this.Y = q67Var;
        this.X = new fua();
    }

    @Override // v94
    public final fua B1(int i) {
        TLRPC.PhotoSize x;
        g67 g67Var = this.Y.f;
        fua fuaVar = this.X;
        int i2 = 0;
        fuaVar.c = false;
        if (i == 0) {
            fuaVar.a = this.m;
            fuaVar.b = r0.e.h;
            fuaVar.c = true;
            return fuaVar;
        }
        int i3 = i - 1;
        if (g67Var.I() == null && g67Var.V == null) {
            i = i3;
        }
        fuaVar.a = 0.0f;
        fuaVar.b = 0.0f;
        Object J = g67Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize x2 = df4.x(document.thumbs, 90, false, null, false);
                fuaVar.a = x2 != null ? x2.w : 100.0f;
                fuaVar.b = x2 != null ? x2.h : 100.0f;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        fuaVar.a = documentAttribute.w;
                        fuaVar.b = documentAttribute.h;
                        return fuaVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        fuaVar.a = documentAttribute2.w;
                        fuaVar.b = documentAttribute2.h;
                        return fuaVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if ((documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        fuaVar.a = documentAttribute3.w;
                        fuaVar.b = documentAttribute3.h;
                        return fuaVar;
                    }
                    i2++;
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (x = df4.x(photo.sizes, ul.Z0(false), false, null, false)) != null) {
                    fuaVar.a = x.w;
                    fuaVar.b = x.h;
                }
            }
        }
        return fuaVar;
    }

    @Override // pe9
    public final int z() {
        g67 g67Var = this.Y.f;
        return (g67Var.I() == null && g67Var.V == null) ? A() : A() - 1;
    }
}
