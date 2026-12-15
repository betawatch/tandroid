// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gz3 extends ma4 {
    public final ewa X;
    public final /* synthetic */ hz3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz3(hz3 hz3Var) {
        super(100, true);
        this.Y = hz3Var;
        this.X = new ewa();
        this.O = new is1(this, (byte) 3);
    }

    @Override // ma4
    public final ewa B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize x;
        int i2;
        int i3;
        ewa ewaVar = this.X;
        ewaVar.c = false;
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
                ewaVar.c = true;
                return ewaVar;
            }
            document = (TLRPC.Document) E;
            arrayList = document.attributes;
        }
        ewaVar.b = 100.0f;
        ewaVar.a = 100.0f;
        ewaVar.c = false;
        if (document != null && (x = uf4.x(document.thumbs, 90, false, null, false)) != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
            ewaVar.a = i2;
            ewaVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    ewaVar.a = documentAttribute.w;
                    ewaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return ewaVar;
    }

    @Override // mg9
    public final int z() {
        return A();
    }
}
