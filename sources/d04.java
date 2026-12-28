// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class d04 extends hb4 {
    public final uua X;
    public final /* synthetic */ e04 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d04(e04 e04Var) {
        super(100, true);
        this.Y = e04Var;
        this.X = new uua();
        this.O = new ts0(this, (byte) 4);
    }

    @Override // hb4
    public final uua B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize y;
        int i2;
        int i3;
        uua uuaVar = this.X;
        uuaVar.c = false;
        Object E = this.Y.c.E(i);
        if (E instanceof frb) {
            frb frbVar = (frb) E;
            document = frbVar.document;
            if (document != null) {
                arrayList = document.attributes;
            } else {
                f2d f2dVar = frbVar.content;
                if (f2dVar != null) {
                    arrayList = f2dVar.attributes;
                } else {
                    f2d f2dVar2 = frbVar.thumb;
                    arrayList = f2dVar2 != null ? f2dVar2.attributes : null;
                }
            }
        } else {
            if (!(E instanceof TLRPC.Document)) {
                uuaVar.c = true;
                return uuaVar;
            }
            document = (TLRPC.Document) E;
            arrayList = document.attributes;
        }
        uuaVar.b = 100.0f;
        uuaVar.a = 100.0f;
        uuaVar.c = false;
        if (document != null && (y = og4.y(document.thumbs, 90, false, null, false)) != null && (i2 = y.w) != 0 && (i3 = y.h) != 0) {
            uuaVar.a = i2;
            uuaVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    uuaVar.a = documentAttribute.w;
                    uuaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return uuaVar;
    }

    @Override // vf9
    public final int z() {
        return A();
    }
}
