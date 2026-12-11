// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sy3 extends y94 {
    public final wua X;
    public final /* synthetic */ ty3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sy3(ty3 ty3Var) {
        super(100, true);
        this.Y = ty3Var;
        this.X = new wua();
        this.O = new js1(this, (byte) 3);
    }

    @Override // y94
    public final wua B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize x;
        int i2;
        int i3;
        wua wuaVar = this.X;
        wuaVar.c = false;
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
                wuaVar.c = true;
                return wuaVar;
            }
            document = (TLRPC.Document) E;
            arrayList = document.attributes;
        }
        wuaVar.b = 100.0f;
        wuaVar.a = 100.0f;
        wuaVar.c = false;
        if (document != null && (x = gf4.x(document.thumbs, 90, false, null, false)) != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
            wuaVar.a = i2;
            wuaVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    wuaVar.a = documentAttribute.w;
                    wuaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return wuaVar;
    }

    @Override // kf9
    public final int z() {
        return A();
    }
}
