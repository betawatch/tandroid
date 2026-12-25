// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class j34 extends bf4 {
    public final d5b X;
    public final /* synthetic */ k34 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j34(k34 k34Var) {
        super(100, true);
        this.Y = k34Var;
        this.X = new d5b();
        this.O = new vt0(this, (byte) 4);
    }

    @Override // bf4
    public final d5b B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize y;
        int i2;
        int i3;
        d5b d5bVar = this.X;
        d5bVar.c = false;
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
                d5bVar.c = true;
                return d5bVar;
            }
            document = (TLRPC.Document) E;
            arrayList = document.attributes;
        }
        d5bVar.b = 100.0f;
        d5bVar.a = 100.0f;
        d5bVar.c = false;
        if (document != null && (y = mk4.y(document.thumbs, 90, false, null, false)) != null && (i2 = y.w) != 0 && (i3 = y.h) != 0) {
            d5bVar.a = i2;
            d5bVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    d5bVar.a = documentAttribute.w;
                    d5bVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return d5bVar;
    }

    @Override // go9
    public final int z() {
        return A();
    }
}
