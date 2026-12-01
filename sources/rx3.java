// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class rx3 extends x84 {
    public final pra X;
    public final /* synthetic */ sx3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rx3(sx3 sx3Var) {
        super(100, true);
        this.Y = sx3Var;
        this.X = new pra();
        this.O = new nr1(this, (byte) 3);
    }

    @Override // x84
    public final pra B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize x;
        int i2;
        int i3;
        pra praVar = this.X;
        praVar.c = false;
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
                praVar.c = true;
                return praVar;
            }
            document = (TLRPC.Document) E;
            arrayList = document.attributes;
        }
        praVar.b = 100.0f;
        praVar.a = 100.0f;
        praVar.c = false;
        if (document != null && (x = vd4.x(document.thumbs, 90, false, null, false)) != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
            praVar.a = i2;
            praVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    praVar.a = documentAttribute.w;
                    praVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return praVar;
    }

    @Override // jc9
    public final int z() {
        return A();
    }
}
