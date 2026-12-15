// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class jz3 extends pa4 {
    public final kwa X;
    public final /* synthetic */ kz3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz3(kz3 kz3Var) {
        super(100, true);
        this.Y = kz3Var;
        this.X = new kwa();
        this.O = new is1(this, (byte) 3);
    }

    @Override // pa4
    public final kwa B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize x;
        int i2;
        int i3;
        kwa kwaVar = this.X;
        kwaVar.c = false;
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
                kwaVar.c = true;
                return kwaVar;
            }
            document = (TLRPC.Document) E;
            arrayList = document.attributes;
        }
        kwaVar.b = 100.0f;
        kwaVar.a = 100.0f;
        kwaVar.c = false;
        if (document != null && (x = xf4.x(document.thumbs, 90, false, null, false)) != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
            kwaVar.a = i2;
            kwaVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    kwaVar.a = documentAttribute.w;
                    kwaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return kwaVar;
    }

    @Override // sg9
    public final int z() {
        return A();
    }
}
