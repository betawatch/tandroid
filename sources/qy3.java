// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qy3 extends v94 {
    public final fua X;
    public final /* synthetic */ ry3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy3(ry3 ry3Var) {
        super(100, true);
        this.Y = ry3Var;
        this.X = new fua();
        this.O = new gs1(this, (byte) 3);
    }

    @Override // v94
    public final fua B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize x;
        int i2;
        int i3;
        fua fuaVar = this.X;
        fuaVar.c = false;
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
                fuaVar.c = true;
                return fuaVar;
            }
            document = (TLRPC.Document) E;
            arrayList = document.attributes;
        }
        fuaVar.b = 100.0f;
        fuaVar.a = 100.0f;
        fuaVar.c = false;
        if (document != null && (x = df4.x(document.thumbs, 90, false, null, false)) != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
            fuaVar.a = i2;
            fuaVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    fuaVar.a = documentAttribute.w;
                    fuaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return fuaVar;
    }

    @Override // pe9
    public final int z() {
        return A();
    }
}
