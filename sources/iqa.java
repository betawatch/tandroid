// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class iqa extends ib4 {
    public final owa X;
    public final /* synthetic */ hqa Y;
    public final /* synthetic */ nsa Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iqa(nsa nsaVar, hqa hqaVar) {
        super(100, false);
        this.Z = nsaVar;
        this.Y = hqaVar;
        this.X = new owa();
    }

    @Override // ib4
    public final owa B1(int i) {
        int i2;
        int i3;
        gh9 adapter = this.Y.h.getAdapter();
        nsa nsaVar = this.Z;
        dsa[] dsaVarArr = nsaVar.i1;
        TLRPC.Document I0 = (adapter != nsaVar.H || dsaVarArr[5].a.isEmpty()) ? null : ((dc7) dsaVarArr[5].a.get(i)).I0();
        owa owaVar = this.X;
        owaVar.b = 100.0f;
        owaVar.a = 100.0f;
        if (I0 != null) {
            TLRPC.PhotoSize y = pg4.y(I0.thumbs, 90, false, null, false);
            if (y != null && (i2 = y.w) != 0 && (i3 = y.h) != 0) {
                owaVar.a = i2;
                owaVar.b = i3;
            }
            ArrayList<u0c> arrayList = I0.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                u0c u0cVar = arrayList.get(i4);
                if ((u0cVar instanceof z0c) || (u0cVar instanceof b1c)) {
                    owaVar.a = u0cVar.w;
                    owaVar.b = u0cVar.h;
                    break;
                }
            }
        }
        return owaVar;
    }

    @Override // pd5, nh9
    public final void S(jj2 jj2Var, zh9 zh9Var, View view, v4 v4Var) {
        super.S(jj2Var, zh9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        j75 j75Var = collectionItemInfo != null ? new j75((Object) collectionItemInfo, (byte) 3) : null;
        if (j75Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) j75Var.b;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override // xb6
    public final void y0(zh9 zh9Var, int[] iArr) {
        super.y0(zh9Var, iArr);
        hqa hqaVar = this.Y;
        int i = hqaVar.y;
        if (i == 0 || nsa.n0(i)) {
            iArr[1] = Math.max(iArr[1], rsa.a(1) << 1);
        } else if (hqaVar.y == 1) {
            iArr[1] = Math.max(iArr[1], nm.M(56.0f) << 1);
        }
    }

    @Override // nh9
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.H) {
            return 0;
        }
        return A();
    }
}
