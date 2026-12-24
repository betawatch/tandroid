// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class rra extends ma4 {
    public final jya X;
    public final /* synthetic */ qra Y;
    public final /* synthetic */ kua Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rra(kua kuaVar, qra qraVar) {
        super(100, false);
        this.Z = kuaVar;
        this.Y = qraVar;
        this.X = new jya();
    }

    @Override // ma4
    public final jya B1(int i) {
        int i2;
        int i3;
        gi9 adapter = this.Y.h.getAdapter();
        kua kuaVar = this.Z;
        zta[] ztaVarArr = kuaVar.f1;
        TLRPC.Document I0 = (adapter != kuaVar.E || ztaVarArr[5].a.isEmpty()) ? null : ((fc7) ztaVarArr[5].a.get(i)).I0();
        jya jyaVar = this.X;
        jyaVar.b = 100.0f;
        jyaVar.a = 100.0f;
        if (I0 != null) {
            TLRPC.PhotoSize y = uf4.y(I0.thumbs, 90, false, null, false);
            if (y != null && (i2 = y.w) != 0 && (i3 = y.h) != 0) {
                jyaVar.a = i2;
                jyaVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = I0.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    jyaVar.a = documentAttribute.w;
                    jyaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return jyaVar;
    }

    @Override // jc5, ni9
    public final void S(yj2 yj2Var, zi9 zi9Var, View view, v4 v4Var) {
        super.S(yj2Var, zi9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        d65 d65Var = collectionItemInfo != null ? new d65(collectionItemInfo) : null;
        if (d65Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) d65Var.a;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override // cc6
    public final void y0(zi9 zi9Var, int[] iArr) {
        super.y0(zi9Var, iArr);
        qra qraVar = this.Y;
        int i = qraVar.y;
        if (i == 0 || kua.m0(i)) {
            iArr[1] = Math.max(iArr[1], oua.a(1) << 1);
        } else if (qraVar.y == 1) {
            iArr[1] = Math.max(iArr[1], bm.M(56.0f) << 1);
        }
    }

    @Override // ni9
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.E) {
            return 0;
        }
        return A();
    }
}
