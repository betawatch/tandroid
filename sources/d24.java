// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class d24 extends zd4 {
    public final g4b X;
    public final /* synthetic */ e24 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d24(e24 e24Var) {
        super(100, true);
        this.Y = e24Var;
        this.X = new g4b();
        this.O = new ws0(this, (byte) 4);
    }

    @Override // zd4
    public final g4b B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize x;
        int i2;
        int i3;
        g4b g4bVar = this.X;
        g4bVar.c = false;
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
                g4bVar.c = true;
                return g4bVar;
            }
            document = (TLRPC.Document) E;
            arrayList = document.attributes;
        }
        g4bVar.b = 100.0f;
        g4bVar.a = 100.0f;
        g4bVar.c = false;
        if (document != null && (x = kj4.x(document.thumbs, 90, false, null, false)) != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
            g4bVar.a = i2;
            g4bVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    g4bVar.a = documentAttribute.w;
                    g4bVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return g4bVar;
    }

    @Override // nn9
    public final int z() {
        return A();
    }
}
