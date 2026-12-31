// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class f34 extends h94 {
    public final xpa X;
    public final /* synthetic */ w34 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f34(w34 w34Var) {
        super(100, true);
        this.Y = w34Var;
        this.X = new xpa();
        this.O = new rv(this, (byte) 9);
    }

    @Override // h94
    public final xpa B1(int i) {
        ArrayList<jvb> arrayList;
        TLRPC.Document document;
        w34 w34Var = this.Y;
        e34 e34Var = w34Var.n0;
        vb9 adapter = w34Var.l0.getAdapter();
        e34 e34Var2 = w34Var.r0;
        TLRPC.Document document2 = null;
        r4 = null;
        ArrayList<jvb> arrayList2 = null;
        if (adapter != e34Var2) {
            if (e34Var.y.isEmpty()) {
                arrayList = null;
                return D1(document2, arrayList);
            }
            pmb pmbVar = (pmb) e34Var.y.get(i);
            document = pmbVar.document;
            if (document != null) {
                arrayList2 = document.attributes;
            } else {
                ocd ocdVar = pmbVar.content;
                if (ocdVar != null) {
                    arrayList2 = ocdVar.attributes;
                } else {
                    ocd ocdVar2 = pmbVar.thumb;
                    if (ocdVar2 != null) {
                        arrayList2 = ocdVar2.attributes;
                    }
                }
            }
            arrayList = arrayList2;
            document2 = document;
            return D1(document2, arrayList);
        }
        int i2 = e34Var2.L;
        if (i <= i2) {
            if (i == i2) {
                return null;
            }
            document2 = (TLRPC.Document) w34Var.m1.get(i);
            arrayList = document2.attributes;
            return D1(document2, arrayList);
        }
        pmb pmbVar2 = (pmb) e34Var2.y.get((i - i2) - 1);
        document = pmbVar2.document;
        if (document != null) {
            arrayList2 = document.attributes;
        } else {
            ocd ocdVar3 = pmbVar2.content;
            if (ocdVar3 != null) {
                arrayList2 = ocdVar3.attributes;
            } else {
                ocd ocdVar4 = pmbVar2.thumb;
                if (ocdVar4 != null) {
                    arrayList2 = ocdVar4.attributes;
                }
            }
        }
        arrayList = arrayList2;
        document2 = document;
        return D1(document2, arrayList);
    }

    public final xpa D1(TLRPC.Document document, List list) {
        TLRPC.PhotoSize y;
        int i;
        int i2;
        xpa xpaVar = this.X;
        xpaVar.b = 100.0f;
        xpaVar.a = 100.0f;
        if (document != null && (y = le4.y(document.thumbs, 90, false, null, false)) != null && (i = y.w) != 0 && (i2 = y.h) != 0) {
            xpaVar.a = i;
            xpaVar.b = i2;
        }
        if (list != null) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                jvb jvbVar = (jvb) list.get(i3);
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
        w34 w34Var = this.Y;
        vb9 adapter = w34Var.l0.getAdapter();
        e34 e34Var = w34Var.n0;
        if (adapter == e34Var && e34Var.y.isEmpty()) {
            return 0;
        }
        return A() - 1;
    }
}
