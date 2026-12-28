// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class a87 extends hb4 {
    public final uua X;
    public final /* synthetic */ f87 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a87(f87 f87Var) {
        super(100, false);
        this.Y = f87Var;
        this.X = new uua();
    }

    @Override // hb4
    public final uua B1(int i) {
        TLRPC.PhotoSize y;
        x77 x77Var = this.Y.f;
        uua uuaVar = this.X;
        int i2 = 0;
        uuaVar.c = false;
        if (i == 0) {
            uuaVar.a = this.m;
            uuaVar.b = r0.e.h;
            uuaVar.c = true;
            return uuaVar;
        }
        int i3 = i - 1;
        if (x77Var.I() == null && x77Var.Y == null) {
            i = i3;
        }
        uuaVar.a = 0.0f;
        uuaVar.b = 0.0f;
        Object J = x77Var.J(i);
        if (J instanceof frb) {
            frb frbVar = (frb) J;
            TLRPC.Document document = frbVar.document;
            if (document != null) {
                TLRPC.PhotoSize y2 = og4.y(document.thumbs, 90, false, null, false);
                uuaVar.a = y2 != null ? y2.w : 100.0f;
                uuaVar.b = y2 != null ? y2.h : 100.0f;
                while (i2 < frbVar.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = frbVar.document.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        uuaVar.a = documentAttribute.w;
                        uuaVar.b = documentAttribute.h;
                        return uuaVar;
                    }
                    i2++;
                }
            } else if (frbVar.content != null) {
                while (i2 < frbVar.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = frbVar.content.attributes.get(i2);
                    if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        uuaVar.a = documentAttribute2.w;
                        uuaVar.b = documentAttribute2.h;
                        return uuaVar;
                    }
                    i2++;
                }
            } else if (frbVar.thumb != null) {
                while (i2 < frbVar.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = frbVar.thumb.attributes.get(i2);
                    if ((documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        uuaVar.a = documentAttribute3.w;
                        uuaVar.b = documentAttribute3.h;
                        return uuaVar;
                    }
                    i2++;
                }
            } else {
                TLRPC.Photo photo = frbVar.photo;
                if (photo != null && (y = og4.y(photo.sizes, nm.b1(false), false, null, false)) != null) {
                    uuaVar.a = y.w;
                    uuaVar.b = y.h;
                }
            }
        }
        return uuaVar;
    }

    @Override // vf9
    public final int z() {
        x77 x77Var = this.Y.f;
        return (x77Var.I() == null && x77Var.Y == null) ? A() : A() - 1;
    }
}
