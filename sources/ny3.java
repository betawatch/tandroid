// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ny3 extends h94 {
    public final xpa X;
    public final /* synthetic */ oy3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ny3(oy3 oy3Var) {
        super(100, true);
        this.Y = oy3Var;
        this.X = new xpa();
        this.O = new rv(this, (byte) 5);
    }

    @Override // h94
    public final xpa B1(int i) {
        TLRPC.Document document;
        ArrayList<jvb> arrayList;
        TLRPC.PhotoSize y;
        int i2;
        int i3;
        xpa xpaVar = this.X;
        xpaVar.c = false;
        Object E = this.Y.c.E(i);
        if (E instanceof pmb) {
            pmb pmbVar = (pmb) E;
            document = pmbVar.document;
            if (document != null) {
                arrayList = document.attributes;
            } else {
                ocd ocdVar = pmbVar.content;
                if (ocdVar != null) {
                    arrayList = ocdVar.attributes;
                } else {
                    ocd ocdVar2 = pmbVar.thumb;
                    arrayList = ocdVar2 != null ? ocdVar2.attributes : null;
                }
            }
        } else {
            if (!(E instanceof TLRPC.Document)) {
                xpaVar.c = true;
                return xpaVar;
            }
            document = (TLRPC.Document) E;
            arrayList = document.attributes;
        }
        xpaVar.b = 100.0f;
        xpaVar.a = 100.0f;
        xpaVar.c = false;
        if (document != null && (y = le4.y(document.thumbs, 90, false, null, false)) != null && (i2 = y.w) != 0 && (i3 = y.h) != 0) {
            xpaVar.a = i2;
            xpaVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                jvb jvbVar = arrayList.get(i4);
                if ((jvbVar instanceof ovb) || (jvbVar instanceof qvb)) {
                    xpaVar.a = jvbVar.w;
                    xpaVar.b = jvbVar.h;
                    break;
                }
            }
        }
        return xpaVar;
    }

    @Override // cc9
    public final int z() {
        return A();
    }
}
