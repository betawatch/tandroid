// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class pw3 extends z74 {
    public final cpa X;
    public final /* synthetic */ qw3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pw3(qw3 qw3Var) {
        super(100, true);
        this.Y = qw3Var;
        this.X = new cpa();
        this.O = new cr1(this, (byte) 3);
    }

    @Override // z74
    public final cpa B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize x;
        int i2;
        int i3;
        cpa cpaVar = this.X;
        cpaVar.c = false;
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
                cpaVar.c = true;
                return cpaVar;
            }
            document = (TLRPC.Document) E;
            arrayList = document.attributes;
        }
        cpaVar.b = 100.0f;
        cpaVar.a = 100.0f;
        cpaVar.c = false;
        if (document != null && (x = tc4.x(document.thumbs, 90, false, null, false)) != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
            cpaVar.a = i2;
            cpaVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    cpaVar.a = documentAttribute.w;
                    cpaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return cpaVar;
    }

    @Override // y99
    public final int z() {
        return A();
    }
}
