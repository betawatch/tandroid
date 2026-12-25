// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class iya extends bf4 {
    public final d5b X;
    public final /* synthetic */ hya Y;
    public final /* synthetic */ a1b Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iya(a1b a1bVar, hya hyaVar) {
        super(100, false);
        this.Z = a1bVar;
        this.Y = hyaVar;
        this.X = new d5b();
    }

    @Override // bf4
    public final d5b B1(int i) {
        int i2;
        int i3;
        zn9 adapter = this.Y.h.getAdapter();
        a1b a1bVar = this.Z;
        p0b[] p0bVarArr = a1bVar.i1;
        TLRPC.Document I0 = (adapter != a1bVar.H || p0bVarArr[5].a.isEmpty()) ? null : ((qh7) p0bVarArr[5].a.get(i)).I0();
        d5b d5bVar = this.X;
        d5bVar.b = 100.0f;
        d5bVar.a = 100.0f;
        if (I0 != null) {
            TLRPC.PhotoSize y = mk4.y(I0.thumbs, 90, false, null, false);
            if (y != null && (i2 = y.w) != 0 && (i3 = y.h) != 0) {
                d5bVar.a = i2;
                d5bVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = I0.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    d5bVar.a = documentAttribute.w;
                    d5bVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return d5bVar;
    }

    @Override // wh5, go9
    public final void S(cm2 cm2Var, so9 so9Var, View view, v4 v4Var) {
        super.S(cm2Var, so9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        ob5 ob5Var = collectionItemInfo != null ? new ob5(collectionItemInfo) : null;
        if (ob5Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) ob5Var.a;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override // bi6
    public final void y0(so9 so9Var, int[] iArr) {
        super.y0(so9Var, iArr);
        hya hyaVar = this.Y;
        int i = hyaVar.y;
        if (i == 0 || a1b.m0(i)) {
            iArr[1] = Math.max(iArr[1], e1b.a(1) << 1);
        } else if (hyaVar.y == 1) {
            iArr[1] = Math.max(iArr[1], cn.M(56.0f) << 1);
        }
    }

    @Override // go9
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.H) {
            return 0;
        }
        return A();
    }
}
