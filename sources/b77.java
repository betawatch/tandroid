// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class b77 extends y94 {
    public final wua X;
    public final /* synthetic */ i77 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b77(i77 i77Var) {
        super(100, false);
        this.Y = i77Var;
        this.X = new wua();
    }

    @Override // y94
    public final wua B1(int i) {
        TLRPC.PhotoSize x;
        y67 y67Var = this.Y.f;
        wua wuaVar = this.X;
        int i2 = 0;
        wuaVar.c = false;
        if (i == 0) {
            wuaVar.a = this.m;
            wuaVar.b = r0.e.h;
            wuaVar.c = true;
            return wuaVar;
        }
        int i3 = i - 1;
        if (y67Var.I() == null && y67Var.V == null) {
            i = i3;
        }
        wuaVar.a = 0.0f;
        wuaVar.b = 0.0f;
        Object J = y67Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize x2 = gf4.x(document.thumbs, 90, false, null, false);
                wuaVar.a = x2 != null ? x2.w : 100.0f;
                wuaVar.b = x2 != null ? x2.h : 100.0f;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        wuaVar.a = documentAttribute.w;
                        wuaVar.b = documentAttribute.h;
                        return wuaVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        wuaVar.a = documentAttribute2.w;
                        wuaVar.b = documentAttribute2.h;
                        return wuaVar;
                    }
                    i2++;
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if ((documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        wuaVar.a = documentAttribute3.w;
                        wuaVar.b = documentAttribute3.h;
                        return wuaVar;
                    }
                    i2++;
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (x = gf4.x(photo.sizes, am.a1(false), false, null, false)) != null) {
                    wuaVar.a = x.w;
                    wuaVar.b = x.h;
                }
            }
        }
        return wuaVar;
    }

    @Override // kf9
    public final int z() {
        y67 y67Var = this.Y.f;
        return (y67Var.I() == null && y67Var.V == null) ? A() : A() - 1;
    }
}
