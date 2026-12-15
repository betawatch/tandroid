// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class njc extends ma4 {
    public final /* synthetic */ byte X;
    public final Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public njc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new ewa();
    }

    @Override // ma4
    public final ewa B1(int i) {
        switch (this.X) {
            case 2:
                ewa ewaVar = (ewa) this.Y;
                ewaVar.b = 100.0f;
                ewaVar.a = 100.0f;
                return ewaVar;
            default:
                return super.B1(i);
        }
    }

    @Override // yb5, mg9
    public final void S(yj2 yj2Var, yg9 yg9Var, View view, v4 v4Var) {
        switch (this.X) {
            case 2:
                super.S(yj2Var, yg9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                pv2 pv2Var = collectionItemInfo != null ? new pv2(collectionItemInfo) : null;
                if (pv2Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) pv2Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        break;
                    }
                }
                break;
            default:
                super.S(yj2Var, yg9Var, view, v4Var);
                break;
        }
    }

    @Override // lb6
    public final int V0(yg9 yg9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (!((pjc) obj).j3) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!((pjc) obj).j3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(yg9Var);
    }

    @Override // lb6
    public final void y0(yg9 yg9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(yg9Var, iArr);
                iArr[1] = Math.max(iArr[1], rsa.a(1) << 1);
                break;
            default:
                super.y0(yg9Var, iArr);
                break;
        }
    }

    @Override // mg9
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ njc(pjc pjcVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = pjcVar;
    }
}
