// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class opa extends ma4 {
    public final ewa X;
    public final /* synthetic */ npa Y;
    public final /* synthetic */ nsa Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public opa(nsa nsaVar, npa npaVar) {
        super(100, false);
        this.Z = nsaVar;
        this.Y = npaVar;
        this.X = new ewa();
    }

    @Override // ma4
    public final ewa B1(int i) {
        int i2;
        int i3;
        fg9 adapter = this.Y.h.getAdapter();
        nsa nsaVar = this.Z;
        csa[] csaVarArr = nsaVar.w1;
        TLRPC.Document F0 = (adapter != nsaVar.R || csaVarArr[5].a.isEmpty()) ? null : ((xa7) csaVarArr[5].a.get(i)).F0();
        ewa ewaVar = this.X;
        ewaVar.b = 100.0f;
        ewaVar.a = 100.0f;
        if (F0 != null) {
            TLRPC.PhotoSize x = uf4.x(F0.thumbs, 90, false, null, false);
            if (x != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
                ewaVar.a = i2;
                ewaVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    ewaVar.a = documentAttribute.w;
                    ewaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return ewaVar;
    }

    @Override // yb5, mg9
    public final void S(yj2 yj2Var, yg9 yg9Var, View view, v4 v4Var) {
        super.S(yj2Var, yg9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        pv2 pv2Var = collectionItemInfo != null ? new pv2(collectionItemInfo) : null;
        if (pv2Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) pv2Var.a;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override // lb6
    public final void y0(yg9 yg9Var, int[] iArr) {
        super.y0(yg9Var, iArr);
        npa npaVar = this.Y;
        int i = npaVar.F;
        if (i == 0 || nsa.m0(i)) {
            iArr[1] = Math.max(iArr[1], rsa.a(1) << 1);
        } else if (npaVar.F == 1) {
            iArr[1] = Math.max(iArr[1], bm.M(56.0f) << 1);
        }
    }

    @Override // mg9
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.R) {
            return 0;
        }
        return A();
    }
}
