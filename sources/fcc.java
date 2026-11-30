// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fcc extends z74 {
    public final /* synthetic */ byte X;
    public final Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fcc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new cpa();
    }

    @Override // z74
    public final cpa B1(int i) {
        switch (this.X) {
            case 2:
                cpa cpaVar = (cpa) this.Y;
                cpaVar.b = 100.0f;
                cpaVar.a = 100.0f;
                return cpaVar;
            default:
                return super.B1(i);
        }
    }

    @Override // r65, y99
    public final void S(wh2 wh2Var, ka9 ka9Var, View view, v4 v4Var) {
        switch (this.X) {
            case 2:
                super.S(wh2Var, ka9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                t05 t05Var = collectionItemInfo != null ? new t05(collectionItemInfo) : null;
                if (t05Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) t05Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        break;
                    }
                }
                break;
            default:
                super.S(wh2Var, ka9Var, view, v4Var);
                break;
        }
    }

    @Override // a66
    public final int V0(ka9 ka9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (!((hcc) obj).i3) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!((hcc) obj).i3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(ka9Var);
    }

    @Override // a66
    public final void y0(ka9 ka9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(ka9Var, iArr);
                iArr[1] = Math.max(iArr[1], wla.a(1) << 1);
                break;
            default:
                super.y0(ka9Var, iArr);
                break;
        }
    }

    @Override // y99
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fcc(hcc hccVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = hccVar;
    }
}
