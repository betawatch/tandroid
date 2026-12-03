// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ly3 extends s94 {
    public final gsa X;
    public final /* synthetic */ my3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ly3(my3 my3Var) {
        super(100, true);
        this.Y = my3Var;
        this.X = new gsa();
        this.O = new bs1(this, (byte) 3);
    }

    @Override // s94
    public final gsa B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize x;
        int i2;
        int i3;
        gsa gsaVar = this.X;
        gsaVar.c = false;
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
                gsaVar.c = true;
                return gsaVar;
            }
            document = (TLRPC.Document) E;
            arrayList = document.attributes;
        }
        gsaVar.b = 100.0f;
        gsaVar.a = 100.0f;
        gsaVar.c = false;
        if (document != null && (x = qe4.x(document.thumbs, 90, false, null, false)) != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
            gsaVar.a = i2;
            gsaVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    gsaVar.a = documentAttribute.w;
                    gsaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return gsaVar;
    }

    @Override // ad9
    public final int z() {
        return A();
    }
}
