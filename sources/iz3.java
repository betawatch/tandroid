// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class iz3 extends ma4 {
    public final jya X;
    public final /* synthetic */ jz3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iz3(jz3 jz3Var) {
        super(100, true);
        this.Y = jz3Var;
        this.X = new jya();
        this.O = new es0(this, (byte) 4);
    }

    @Override // ma4
    public final jya B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize y;
        int i2;
        int i3;
        jya jyaVar = this.X;
        jyaVar.c = false;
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
                jyaVar.c = true;
                return jyaVar;
            }
            document = (TLRPC.Document) E;
            arrayList = document.attributes;
        }
        jyaVar.b = 100.0f;
        jyaVar.a = 100.0f;
        jyaVar.c = false;
        if (document != null && (y = uf4.y(document.thumbs, 90, false, null, false)) != null && (i2 = y.w) != 0 && (i3 = y.h) != 0) {
            jyaVar.a = i2;
            jyaVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    jyaVar.a = documentAttribute.w;
                    jyaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return jyaVar;
    }

    @Override // ni9
    public final int z() {
        return A();
    }
}
