// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class tec extends w84 {
    public final /* synthetic */ byte X;
    public final Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tec() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new qra();
    }

    @Override // w84
    public final qra B1(int i) {
        switch (this.X) {
            case 2:
                qra qraVar = (qra) this.Y;
                qraVar.b = 100.0f;
                qraVar.a = 100.0f;
                return qraVar;
            default:
                return super.B1(i);
        }
    }

    @Override // r85, kc9
    public final void S(qi2 qi2Var, wc9 wc9Var, View view, v4 v4Var) {
        switch (this.X) {
            case 2:
                super.S(qi2Var, wc9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                l25 l25Var = collectionItemInfo != null ? new l25(collectionItemInfo) : null;
                if (l25Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) l25Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        break;
                    }
                }
                break;
            default:
                super.S(qi2Var, wc9Var, view, v4Var);
                break;
        }
    }

    @Override // a86
    public final int V0(wc9 wc9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (!((vec) obj).i3) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!((vec) obj).i3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(wc9Var);
    }

    @Override // a86
    public final void y0(wc9 wc9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(wc9Var, iArr);
                iArr[1] = Math.max(iArr[1], koa.a(1) << 1);
                break;
            default:
                super.y0(wc9Var, iArr);
                break;
        }
    }

    @Override // kc9
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tec(vec vecVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = vecVar;
    }
}
