// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class eic extends z94 {
    public final /* synthetic */ byte X;
    public final Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eic() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new cva();
    }

    @Override // z94
    public final cva B1(int i) {
        switch (this.X) {
            case 2:
                cva cvaVar = (cva) this.Y;
                cvaVar.b = 100.0f;
                cvaVar.a = 100.0f;
                return cvaVar;
            default:
                return super.B1(i);
        }
    }

    @Override // gb5, tf9
    public final void S(mj2 mj2Var, fg9 fg9Var, View view, v4 v4Var) {
        switch (this.X) {
            case 2:
                super.S(mj2Var, fg9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                a55 a55Var = collectionItemInfo != null ? new a55(collectionItemInfo, (byte) 2) : null;
                if (a55Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) a55Var.b;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        break;
                    }
                }
                break;
            default:
                super.S(mj2Var, fg9Var, view, v4Var);
                break;
        }
    }

    @Override // ra6
    public final int V0(fg9 fg9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (!((gic) obj).j3) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!((gic) obj).j3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(fg9Var);
    }

    @Override // ra6
    public final void y0(fg9 fg9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(fg9Var, iArr);
                iArr[1] = Math.max(iArr[1], pra.a(1) << 1);
                break;
            default:
                super.y0(fg9Var, iArr);
                break;
        }
    }

    @Override // tf9
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eic(gic gicVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = gicVar;
    }
}
