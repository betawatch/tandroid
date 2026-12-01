// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class rec extends x84 {
    public final /* synthetic */ byte X;
    public final Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rec() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new pra();
    }

    @Override // x84
    public final pra B1(int i) {
        switch (this.X) {
            case 2:
                pra praVar = (pra) this.Y;
                praVar.b = 100.0f;
                praVar.a = 100.0f;
                return praVar;
            default:
                return super.B1(i);
        }
    }

    @Override // s85, jc9
    public final void S(qi2 qi2Var, vc9 vc9Var, View view, v4 v4Var) {
        switch (this.X) {
            case 2:
                super.S(qi2Var, vc9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                m25 m25Var = collectionItemInfo != null ? new m25(collectionItemInfo) : null;
                if (m25Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) m25Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        break;
                    }
                }
                break;
            default:
                super.S(qi2Var, vc9Var, view, v4Var);
                break;
        }
    }

    @Override // b86
    public final int V0(vc9 vc9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (!((tec) obj).i3) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!((tec) obj).i3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(vc9Var);
    }

    @Override // b86
    public final void y0(vc9 vc9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(vc9Var, iArr);
                iArr[1] = Math.max(iArr[1], joa.a(1) << 1);
                break;
            default:
                super.y0(vc9Var, iArr);
                break;
        }
    }

    @Override // jc9
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rec(tec tecVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = tecVar;
    }
}
