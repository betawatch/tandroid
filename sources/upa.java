// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class upa extends pa4 {
    public final kwa X;
    public final /* synthetic */ tpa Y;
    public final /* synthetic */ tsa Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public upa(tsa tsaVar, tpa tpaVar) {
        super(100, false);
        this.Z = tsaVar;
        this.Y = tpaVar;
        this.X = new kwa();
    }

    @Override // pa4
    public final kwa B1(int i) {
        int i2;
        int i3;
        lg9 adapter = this.Y.h.getAdapter();
        tsa tsaVar = this.Z;
        isa[] isaVarArr = tsaVar.w1;
        TLRPC.Document F0 = (adapter != tsaVar.R || isaVarArr[5].a.isEmpty()) ? null : ((db7) isaVarArr[5].a.get(i)).F0();
        kwa kwaVar = this.X;
        kwaVar.b = 100.0f;
        kwaVar.a = 100.0f;
        if (F0 != null) {
            TLRPC.PhotoSize x = xf4.x(F0.thumbs, 90, false, null, false);
            if (x != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
                kwaVar.a = i2;
                kwaVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    kwaVar.a = documentAttribute.w;
                    kwaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return kwaVar;
    }

    @Override // dc5, sg9
    public final void S(yj2 yj2Var, eh9 eh9Var, View view, v4 v4Var) {
        super.S(yj2Var, eh9Var, view, v4Var);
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

    @Override // qb6
    public final void y0(eh9 eh9Var, int[] iArr) {
        super.y0(eh9Var, iArr);
        tpa tpaVar = this.Y;
        int i = tpaVar.F;
        if (i == 0 || tsa.m0(i)) {
            iArr[1] = Math.max(iArr[1], xsa.a(1) << 1);
        } else if (tpaVar.F == 1) {
            iArr[1] = Math.max(iArr[1], bm.M(56.0f) << 1);
        }
    }

    @Override // sg9
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.R) {
            return 0;
        }
        return A();
    }
}
