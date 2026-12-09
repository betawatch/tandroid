// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class uy3 extends z94 {
    public final cva X;
    public final /* synthetic */ vy3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uy3(vy3 vy3Var) {
        super(100, true);
        this.Y = vy3Var;
        this.X = new cva();
        this.O = new ls1(this, (byte) 3);
    }

    @Override // z94
    public final cva B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize x;
        int i2;
        int i3;
        cva cvaVar = this.X;
        cvaVar.c = false;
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
                cvaVar.c = true;
                return cvaVar;
            }
            document = (TLRPC.Document) E;
            arrayList = document.attributes;
        }
        cvaVar.b = 100.0f;
        cvaVar.a = 100.0f;
        cvaVar.c = false;
        if (document != null && (x = hf4.x(document.thumbs, 90, false, null, false)) != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
            cvaVar.a = i2;
            cvaVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    cvaVar.a = documentAttribute.w;
                    cvaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return cvaVar;
    }

    @Override // tf9
    public final int z() {
        return A();
    }
}
