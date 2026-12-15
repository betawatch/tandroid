// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class rpa extends oa4 {
    public final hwa X;
    public final /* synthetic */ qpa Y;
    public final /* synthetic */ qsa Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rpa(qsa qsaVar, qpa qpaVar) {
        super(100, false);
        this.Z = qsaVar;
        this.Y = qpaVar;
        this.X = new hwa();
    }

    @Override // oa4
    public final hwa B1(int i) {
        int i2;
        int i3;
        ig9 adapter = this.Y.h.getAdapter();
        qsa qsaVar = this.Z;
        fsa[] fsaVarArr = qsaVar.w1;
        TLRPC.Document F0 = (adapter != qsaVar.R || fsaVarArr[5].a.isEmpty()) ? null : ((ab7) fsaVarArr[5].a.get(i)).F0();
        hwa hwaVar = this.X;
        hwaVar.b = 100.0f;
        hwaVar.a = 100.0f;
        if (F0 != null) {
            TLRPC.PhotoSize x = wf4.x(F0.thumbs, 90, false, null, false);
            if (x != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
                hwaVar.a = i2;
                hwaVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    hwaVar.a = documentAttribute.w;
                    hwaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return hwaVar;
    }

    @Override // ac5, pg9
    public final void S(yj2 yj2Var, bh9 bh9Var, View view, v4 v4Var) {
        super.S(yj2Var, bh9Var, view, v4Var);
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

    @Override // nb6
    public final void y0(bh9 bh9Var, int[] iArr) {
        super.y0(bh9Var, iArr);
        qpa qpaVar = this.Y;
        int i = qpaVar.F;
        if (i == 0 || qsa.m0(i)) {
            iArr[1] = Math.max(iArr[1], usa.a(1) << 1);
        } else if (qpaVar.F == 1) {
            iArr[1] = Math.max(iArr[1], bm.M(56.0f) << 1);
        }
    }

    @Override // pg9
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.R) {
            return 0;
        }
        return A();
    }
}
