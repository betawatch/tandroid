// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class d34 extends x84 {
    public final pra X;
    public final /* synthetic */ x34 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d34(x34 x34Var) {
        super(100, true);
        this.Y = x34Var;
        this.X = new pra();
        this.O = new nr1(this, (byte) 5);
    }

    @Override // x84
    public final pra B1(int i) {
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.Document document;
        x34 x34Var = this.Y;
        c34 c34Var = x34Var.k0;
        bc9 adapter = x34Var.i0.getAdapter();
        c34 c34Var2 = x34Var.o0;
        TLRPC.Document document2 = null;
        r4 = null;
        ArrayList<TLRPC.DocumentAttribute> arrayList2 = null;
        if (adapter != c34Var2) {
            if (c34Var.y.isEmpty()) {
                arrayList = null;
                return D1(document2, arrayList);
            }
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) c34Var.y.get(i);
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
        int i2 = c34Var2.I;
        if (i <= i2) {
            if (i == i2) {
                return null;
            }
            document2 = (TLRPC.Document) x34Var.j1.get(i);
            arrayList = document2.attributes;
            return D1(document2, arrayList);
        }
        TLRPC.BotInlineResult botInlineResult2 = (TLRPC.BotInlineResult) c34Var2.y.get((i - i2) - 1);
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

    public final pra D1(TLRPC.Document document, List list) {
        TLRPC.PhotoSize x;
        int i;
        int i2;
        pra praVar = this.X;
        praVar.b = 100.0f;
        praVar.a = 100.0f;
        if (document != null && (x = vd4.x(document.thumbs, 90, false, null, false)) != null && (i = x.w) != 0 && (i2 = x.h) != 0) {
            praVar.a = i;
            praVar.b = i2;
        }
        if (list != null) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                TLRPC.DocumentAttribute documentAttribute = (TLRPC.DocumentAttribute) list.get(i3);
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
        x34 x34Var = this.Y;
        bc9 adapter = x34Var.i0.getAdapter();
        c34 c34Var = x34Var.k0;
        if (adapter == c34Var && c34Var.y.isEmpty()) {
            return 0;
        }
        return A() - 1;
    }
}
