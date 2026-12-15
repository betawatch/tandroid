// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ujc extends oa4 {
    public final /* synthetic */ byte X;
    public final Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ujc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new hwa();
    }

    @Override // oa4
    public final hwa B1(int i) {
        switch (this.X) {
            case 2:
                hwa hwaVar = (hwa) this.Y;
                hwaVar.b = 100.0f;
                hwaVar.a = 100.0f;
                return hwaVar;
            default:
                return super.B1(i);
        }
    }

    @Override // ac5, pg9
    public final void S(yj2 yj2Var, bh9 bh9Var, View view, v4 v4Var) {
        switch (this.X) {
            case 2:
                super.S(yj2Var, bh9Var, view, v4Var);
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
                super.S(yj2Var, bh9Var, view, v4Var);
                break;
        }
    }

    @Override // nb6
    public final int V0(bh9 bh9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (!((wjc) obj).j3) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!((wjc) obj).j3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(bh9Var);
    }

    @Override // nb6
    public final void y0(bh9 bh9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(bh9Var, iArr);
                iArr[1] = Math.max(iArr[1], usa.a(1) << 1);
                break;
            default:
                super.y0(bh9Var, iArr);
                break;
        }
    }

    @Override // pg9
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ujc(wjc wjcVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = wjcVar;
    }
}
