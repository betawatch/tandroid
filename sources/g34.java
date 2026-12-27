// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class g34 extends we4 {
    public final v5b X;
    public final /* synthetic */ h34 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g34(h34 h34Var) {
        super(100, true);
        this.Y = h34Var;
        this.X = new v5b();
        this.O = new rt0(this, (byte) 4);
    }

    @Override // we4
    public final v5b B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize y;
        int i2;
        int i3;
        v5b v5bVar = this.X;
        v5bVar.c = false;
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
                v5bVar.c = true;
                return v5bVar;
            }
            document = (TLRPC.Document) E;
            arrayList = document.attributes;
        }
        v5bVar.b = 100.0f;
        v5bVar.a = 100.0f;
        v5bVar.c = false;
        if (document != null && (y = hk4.y(document.thumbs, 90, false, null, false)) != null && (i2 = y.w) != 0 && (i3 = y.h) != 0) {
            v5bVar.a = i2;
            v5bVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    v5bVar.a = documentAttribute.w;
                    v5bVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return v5bVar;
    }

    @Override // ap9
    public final int z() {
        return A();
    }
}
