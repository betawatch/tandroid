// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ky3 extends r94 {
    public final fsa X;
    public final /* synthetic */ ly3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky3(ly3 ly3Var) {
        super(100, true);
        this.Y = ly3Var;
        this.X = new fsa();
        this.O = new as1(this, (byte) 3);
    }

    @Override // r94
    public final fsa B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize x;
        int i2;
        int i3;
        fsa fsaVar = this.X;
        fsaVar.c = false;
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
                fsaVar.c = true;
                return fsaVar;
            }
            document = (TLRPC.Document) E;
            arrayList = document.attributes;
        }
        fsaVar.b = 100.0f;
        fsaVar.a = 100.0f;
        fsaVar.c = false;
        if (document != null && (x = pe4.x(document.thumbs, 90, false, null, false)) != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
            fsaVar.a = i2;
            fsaVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    fsaVar.a = documentAttribute.w;
                    fsaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return fsaVar;
    }

    @Override // zc9
    public final int z() {
        return A();
    }
}
