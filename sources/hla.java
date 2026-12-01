// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class hla extends x84 {
    public final pra X;
    public final /* synthetic */ gla Y;
    public final /* synthetic */ eoa Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hla(eoa eoaVar, gla glaVar) {
        super(100, false);
        this.Z = eoaVar;
        this.Y = glaVar;
        this.X = new pra();
    }

    @Override // x84
    public final pra B1(int i) {
        int i2;
        int i3;
        bc9 adapter = this.Y.h.getAdapter();
        eoa eoaVar = this.Z;
        tna[] tnaVarArr = eoaVar.w1;
        TLRPC.Document F0 = (adapter != eoaVar.R || tnaVarArr[5].a.isEmpty()) ? null : ((a87) tnaVarArr[5].a.get(i)).F0();
        pra praVar = this.X;
        praVar.b = 100.0f;
        praVar.a = 100.0f;
        if (F0 != null) {
            TLRPC.PhotoSize x = vd4.x(F0.thumbs, 90, false, null, false);
            if (x != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
                praVar.a = i2;
                praVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    praVar.a = documentAttribute.w;
                    praVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return praVar;
    }

    @Override // s85, jc9
    public final void S(qi2 qi2Var, vc9 vc9Var, View view, v4 v4Var) {
        super.S(qi2Var, vc9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        m25 m25Var = collectionItemInfo != null ? new m25(collectionItemInfo) : null;
        if (m25Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) m25Var.a;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override // b86
    public final void y0(vc9 vc9Var, int[] iArr) {
        super.y0(vc9Var, iArr);
        gla glaVar = this.Y;
        int i = glaVar.F;
        if (i == 0 || eoa.j0(i)) {
            iArr[1] = Math.max(iArr[1], joa.a(1) << 1);
        } else if (glaVar.F == 1) {
            iArr[1] = Math.max(iArr[1], gl.M(56.0f) << 1);
        }
    }

    @Override // jc9
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.R) {
            return 0;
        }
        return A();
    }
}
