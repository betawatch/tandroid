// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nx3 extends t84 {
    public final kpa X;
    public final /* synthetic */ ox3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nx3(ox3 ox3Var) {
        super(100, true);
        this.Y = ox3Var;
        this.X = new kpa();
        this.O = new as1(this, (byte) 3);
    }

    @Override // t84
    public final kpa B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize w;
        int i2;
        int i3;
        kpa kpaVar = this.X;
        kpaVar.c = false;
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
                kpaVar.c = true;
                return kpaVar;
            }
            document = (TLRPC.Document) E;
            arrayList = document.attributes;
        }
        kpaVar.b = 100.0f;
        kpaVar.a = 100.0f;
        kpaVar.c = false;
        if (document != null && (w = ad4.w(document.thumbs, 90, false, null, false)) != null && (i2 = w.w) != 0 && (i3 = w.h) != 0) {
            kpaVar.a = i2;
            kpaVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    kpaVar.a = documentAttribute.w;
                    kpaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return kpaVar;
    }

    @Override // ia9
    public final int z() {
        return A();
    }
}
