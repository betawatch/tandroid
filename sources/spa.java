// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class spa extends pa4 {
    public final iwa X;
    public final /* synthetic */ rpa Y;
    public final /* synthetic */ rsa Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public spa(rsa rsaVar, rpa rpaVar) {
        super(100, false);
        this.Z = rsaVar;
        this.Y = rpaVar;
        this.X = new iwa();
    }

    @Override // pa4
    public final iwa B1(int i) {
        int i2;
        int i3;
        jg9 adapter = this.Y.h.getAdapter();
        rsa rsaVar = this.Z;
        gsa[] gsaVarArr = rsaVar.w1;
        TLRPC.Document F0 = (adapter != rsaVar.R || gsaVarArr[5].a.isEmpty()) ? null : ((bb7) gsaVarArr[5].a.get(i)).F0();
        iwa iwaVar = this.X;
        iwaVar.b = 100.0f;
        iwaVar.a = 100.0f;
        if (F0 != null) {
            TLRPC.PhotoSize x = xf4.x(F0.thumbs, 90, false, null, false);
            if (x != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
                iwaVar.a = i2;
                iwaVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    iwaVar.a = documentAttribute.w;
                    iwaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return iwaVar;
    }

    @Override // bc5, qg9
    public final void S(yj2 yj2Var, ch9 ch9Var, View view, v4 v4Var) {
        super.S(yj2Var, ch9Var, view, v4Var);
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

    @Override // ob6
    public final void y0(ch9 ch9Var, int[] iArr) {
        super.y0(ch9Var, iArr);
        rpa rpaVar = this.Y;
        int i = rpaVar.F;
        if (i == 0 || rsa.m0(i)) {
            iArr[1] = Math.max(iArr[1], vsa.a(1) << 1);
        } else if (rpaVar.F == 1) {
            iArr[1] = Math.max(iArr[1], bm.M(56.0f) << 1);
        }
    }

    @Override // qg9
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.R) {
            return 0;
        }
        return A();
    }
}
