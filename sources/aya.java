// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class aya extends ve4 {
    public final w4b X;
    public final /* synthetic */ zxa Y;
    public final /* synthetic */ t0b Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aya(t0b t0bVar, zxa zxaVar) {
        super(100, false);
        this.Z = t0bVar;
        this.Y = zxaVar;
        this.X = new w4b();
    }

    @Override // ve4
    public final w4b B1(int i) {
        int i2;
        int i3;
        un9 adapter = this.Y.h.getAdapter();
        t0b t0bVar = this.Z;
        i0b[] i0bVarArr = t0bVar.i1;
        TLRPC.Document I0 = (adapter != t0bVar.H || i0bVarArr[5].a.isEmpty()) ? null : ((hh7) i0bVarArr[5].a.get(i)).I0();
        w4b w4bVar = this.X;
        w4bVar.b = 100.0f;
        w4bVar.a = 100.0f;
        if (I0 != null) {
            TLRPC.PhotoSize y = gk4.y(I0.thumbs, 90, false, null, false);
            if (y != null && (i2 = y.w) != 0 && (i3 = y.h) != 0) {
                w4bVar.a = i2;
                w4bVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = I0.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    w4bVar.a = documentAttribute.w;
                    w4bVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return w4bVar;
    }

    @Override // ph5, bo9
    public final void S(ul2 ul2Var, no9 no9Var, View view, v4 v4Var) {
        super.S(ul2Var, no9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        jb5 jb5Var = collectionItemInfo != null ? new jb5(collectionItemInfo) : null;
        if (jb5Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) jb5Var.a;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override // vh6
    public final void y0(no9 no9Var, int[] iArr) {
        super.y0(no9Var, iArr);
        zxa zxaVar = this.Y;
        int i = zxaVar.y;
        if (i == 0 || t0b.m0(i)) {
            iArr[1] = Math.max(iArr[1], x0b.a(1) << 1);
        } else if (zxaVar.y == 1) {
            iArr[1] = Math.max(iArr[1], an.M(56.0f) << 1);
        }
    }

    @Override // bo9
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.H) {
            return 0;
        }
        return A();
    }
}
