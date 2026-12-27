// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class f34 extends ve4 {
    public final w4b X;
    public final /* synthetic */ g34 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f34(g34 g34Var) {
        super(100, true);
        this.Y = g34Var;
        this.X = new w4b();
        this.O = new rt0(this, (byte) 4);
    }

    @Override // ve4
    public final w4b B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize y;
        int i2;
        int i3;
        w4b w4bVar = this.X;
        w4bVar.c = false;
        Object E = this.Y.c.E(i);
        if (E instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) E;
            document = botInlineResult.document;
            if (document != null) {
                arrayList = document.attributes;
            } else {
                TLRPC.WebDocument webDocument = botInlineResult.content;
                if (webDocument != null) {
                    arrayList = webDocument.attributes;
                } else {
                    TLRPC.WebDocument webDocument2 = botInlineResult.thumb;
                    arrayList = webDocument2 != null ? webDocument2.attributes : null;
                }
            }
        } else {
            if (!(E instanceof TLRPC.Document)) {
                w4bVar.c = true;
                return w4bVar;
            }
            document = (TLRPC.Document) E;
            arrayList = document.attributes;
        }
        w4bVar.b = 100.0f;
        w4bVar.a = 100.0f;
        w4bVar.c = false;
        if (document != null && (y = gk4.y(document.thumbs, 90, false, null, false)) != null && (i2 = y.w) != 0 && (i3 = y.h) != 0) {
            w4bVar.a = i2;
            w4bVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    w4bVar.a = documentAttribute.w;
                    w4bVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return w4bVar;
    }

    @Override // bo9
    public final int z() {
        return A();
    }
}
