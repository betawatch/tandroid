// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class v44 extends pa4 {
    public final kwa X;
    public final /* synthetic */ p54 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v44(p54 p54Var) {
        super(100, true);
        this.Y = p54Var;
        this.X = new kwa();
        this.O = new is1(this, (byte) 5);
    }

    @Override // pa4
    public final kwa B1(int i) {
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.Document document;
        p54 p54Var = this.Y;
        u44 u44Var = p54Var.k0;
        lg9 adapter = p54Var.i0.getAdapter();
        u44 u44Var2 = p54Var.o0;
        TLRPC.Document document2 = null;
        r4 = null;
        ArrayList<TLRPC.DocumentAttribute> arrayList2 = null;
        if (adapter != u44Var2) {
            if (u44Var.y.isEmpty()) {
                arrayList = null;
                return D1(document2, arrayList);
            }
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) u44Var.y.get(i);
            document = botInlineResult.document;
            if (document != null) {
                arrayList2 = document.attributes;
            } else {
                TLRPC.WebDocument webDocument = botInlineResult.content;
                if (webDocument != null) {
                    arrayList2 = webDocument.attributes;
                } else {
                    TLRPC.WebDocument webDocument2 = botInlineResult.thumb;
                    if (webDocument2 != null) {
                        arrayList2 = webDocument2.attributes;
                    }
                }
            }
            arrayList = arrayList2;
            document2 = document;
            return D1(document2, arrayList);
        }
        int i2 = u44Var2.I;
        if (i <= i2) {
            if (i == i2) {
                return null;
            }
            document2 = (TLRPC.Document) p54Var.j1.get(i);
            arrayList = document2.attributes;
            return D1(document2, arrayList);
        }
        TLRPC.BotInlineResult botInlineResult2 = (TLRPC.BotInlineResult) u44Var2.y.get((i - i2) - 1);
        document = botInlineResult2.document;
        if (document != null) {
            arrayList2 = document.attributes;
        } else {
            TLRPC.WebDocument webDocument3 = botInlineResult2.content;
            if (webDocument3 != null) {
                arrayList2 = webDocument3.attributes;
            } else {
                TLRPC.WebDocument webDocument4 = botInlineResult2.thumb;
                if (webDocument4 != null) {
                    arrayList2 = webDocument4.attributes;
                }
            }
        }
        arrayList = arrayList2;
        document2 = document;
        return D1(document2, arrayList);
    }

    public final kwa D1(TLRPC.Document document, List list) {
        TLRPC.PhotoSize x;
        int i;
        int i2;
        kwa kwaVar = this.X;
        kwaVar.b = 100.0f;
        kwaVar.a = 100.0f;
        if (document != null && (x = xf4.x(document.thumbs, 90, false, null, false)) != null && (i = x.w) != 0 && (i2 = x.h) != 0) {
            kwaVar.a = i;
            kwaVar.b = i2;
        }
        if (list != null) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                TLRPC.DocumentAttribute documentAttribute = (TLRPC.DocumentAttribute) list.get(i3);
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
        p54 p54Var = this.Y;
        lg9 adapter = p54Var.i0.getAdapter();
        u44 u44Var = p54Var.k0;
        if (adapter == u44Var && u44Var.y.isEmpty()) {
            return 0;
        }
        return A() - 1;
    }
}
