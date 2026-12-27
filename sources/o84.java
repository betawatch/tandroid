// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class o84 extends ve4 {
    public final w4b X;
    public final /* synthetic */ i94 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o84(i94 i94Var) {
        super(100, true);
        this.Y = i94Var;
        this.X = new w4b();
        this.O = new rt0(this, (byte) 6);
    }

    @Override // ve4
    public final w4b B1(int i) {
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.Document document;
        i94 i94Var = this.Y;
        n84 n84Var = i94Var.n0;
        un9 adapter = i94Var.l0.getAdapter();
        n84 n84Var2 = i94Var.r0;
        TLRPC.Document document2 = null;
        r4 = null;
        ArrayList<TLRPC.DocumentAttribute> arrayList2 = null;
        if (adapter != n84Var2) {
            if (n84Var.y.isEmpty()) {
                arrayList = null;
                return D1(document2, arrayList);
            }
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) n84Var.y.get(i);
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
        int i2 = n84Var2.L;
        if (i <= i2) {
            if (i == i2) {
                return null;
            }
            document2 = (TLRPC.Document) i94Var.m1.get(i);
            arrayList = document2.attributes;
            return D1(document2, arrayList);
        }
        TLRPC.BotInlineResult botInlineResult2 = (TLRPC.BotInlineResult) n84Var2.y.get((i - i2) - 1);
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

    public final w4b D1(TLRPC.Document document, List list) {
        TLRPC.PhotoSize y;
        int i;
        int i2;
        w4b w4bVar = this.X;
        w4bVar.b = 100.0f;
        w4bVar.a = 100.0f;
        if (document != null && (y = gk4.y(document.thumbs, 90, false, null, false)) != null && (i = y.w) != 0 && (i2 = y.h) != 0) {
            w4bVar.a = i;
            w4bVar.b = i2;
        }
        if (list != null) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                TLRPC.DocumentAttribute documentAttribute = (TLRPC.DocumentAttribute) list.get(i3);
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
        i94 i94Var = this.Y;
        un9 adapter = i94Var.l0.getAdapter();
        n84 n84Var = i94Var.n0;
        if (adapter == n84Var && n84Var.y.isEmpty()) {
            return 0;
        }
        return A() - 1;
    }
}
