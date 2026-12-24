// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class l34 extends df4 {
    public final c6b X;
    public final /* synthetic */ m34 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l34(m34 m34Var) {
        super(100, true);
        this.Y = m34Var;
        this.X = new c6b();
        this.O = new wt0(this, (byte) 4);
    }

    @Override // df4
    public final c6b B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize y;
        int i2;
        int i3;
        c6b c6bVar = this.X;
        c6bVar.c = false;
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
                c6bVar.c = true;
                return c6bVar;
            }
            document = (TLRPC.Document) E;
            arrayList = document.attributes;
        }
        c6bVar.b = 100.0f;
        c6bVar.a = 100.0f;
        c6bVar.c = false;
        if (document != null && (y = ok4.y(document.thumbs, 90, false, null, false)) != null && (i2 = y.w) != 0 && (i3 = y.h) != 0) {
            c6bVar.a = i2;
            c6bVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    c6bVar.a = documentAttribute.w;
                    c6bVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return c6bVar;
    }

    @Override // gp9
    public final int z() {
        return A();
    }
}
