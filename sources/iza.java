// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class iza extends df4 {
    public final c6b X;
    public final /* synthetic */ hza Y;
    public final /* synthetic */ a2b Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iza(a2b a2bVar, hza hzaVar) {
        super(100, false);
        this.Z = a2bVar;
        this.Y = hzaVar;
        this.X = new c6b();
    }

    @Override // df4
    public final c6b B1(int i) {
        int i2;
        int i3;
        zo9 adapter = this.Y.h.getAdapter();
        a2b a2bVar = this.Z;
        p1b[] p1bVarArr = a2bVar.i1;
        TLRPC.Document I0 = (adapter != a2bVar.H || p1bVarArr[5].a.isEmpty()) ? null : ((fi7) p1bVarArr[5].a.get(i)).I0();
        c6b c6bVar = this.X;
        c6bVar.b = 100.0f;
        c6bVar.a = 100.0f;
        if (I0 != null) {
            TLRPC.PhotoSize y = ok4.y(I0.thumbs, 90, false, null, false);
            if (y != null && (i2 = y.w) != 0 && (i3 = y.h) != 0) {
                c6bVar.a = i2;
                c6bVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = I0.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    c6bVar.a = documentAttribute.w;
                    c6bVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return c6bVar;
    }

    @Override // ai5, gp9
    public final void S(em2 em2Var, sp9 sp9Var, View view, v4 v4Var) {
        super.S(em2Var, sp9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        qb5 qb5Var = collectionItemInfo != null ? new qb5(collectionItemInfo) : null;
        if (qb5Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) qb5Var.a;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override // di6
    public final void y0(sp9 sp9Var, int[] iArr) {
        super.y0(sp9Var, iArr);
        hza hzaVar = this.Y;
        int i = hzaVar.y;
        if (i == 0 || a2b.m0(i)) {
            iArr[1] = Math.max(iArr[1], e2b.a(1) << 1);
        } else if (hzaVar.y == 1) {
            iArr[1] = Math.max(iArr[1], cn.M(56.0f) << 1);
        }
    }

    @Override // gp9
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.H) {
            return 0;
        }
        return A();
    }
}
