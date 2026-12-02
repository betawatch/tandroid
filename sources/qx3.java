// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class qx3 extends w84 {
    public final qra X;
    public final /* synthetic */ rx3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx3(rx3 rx3Var) {
        super(100, true);
        this.Y = rx3Var;
        this.X = new qra();
        this.O = new nr1(this, (byte) 3);
    }

    @Override // w84
    public final qra B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize x;
        int i2;
        int i3;
        qra qraVar = this.X;
        qraVar.c = false;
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
                qraVar.c = true;
                return qraVar;
            }
            document = (TLRPC.Document) E;
            arrayList = document.attributes;
        }
        qraVar.b = 100.0f;
        qraVar.a = 100.0f;
        qraVar.c = false;
        if (document != null && (x = ud4.x(document.thumbs, 90, false, null, false)) != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
            qraVar.a = i2;
            qraVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    qraVar.a = documentAttribute.w;
                    qraVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return qraVar;
    }

    @Override // kc9
    public final int z() {
        return A();
    }
}
