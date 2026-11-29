// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qcc extends t84 {
    public final /* synthetic */ byte X;
    public final Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qcc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new kpa();
    }

    @Override // t84
    public final kpa B1(int i) {
        switch (this.X) {
            case 2:
                kpa kpaVar = (kpa) this.Y;
                kpaVar.b = 100.0f;
                kpaVar.a = 100.0f;
                return kpaVar;
            default:
                return super.B1(i);
        }
    }

    @Override // m75, ia9
    public final void S(vi2 vi2Var, ua9 ua9Var, View view, v4 v4Var) {
        switch (this.X) {
            case 2:
                super.S(vi2Var, ua9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                p15 p15Var = collectionItemInfo != null ? new p15(collectionItemInfo) : null;
                if (p15Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) p15Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        break;
                    }
                }
                break;
            default:
                super.S(vi2Var, ua9Var, view, v4Var);
                break;
        }
    }

    @Override // v66
    public final int V0(ua9 ua9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (!((scc) obj).i3) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!((scc) obj).i3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(ua9Var);
    }

    @Override // v66
    public final void y0(ua9 ua9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(ua9Var, iArr);
                iArr[1] = Math.max(iArr[1], ema.a(1) << 1);
                break;
            default:
                super.y0(ua9Var, iArr);
                break;
        }
    }

    @Override // ia9
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qcc(scc sccVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = sccVar;
    }
}
