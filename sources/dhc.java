// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class dhc extends r94 {
    public final /* synthetic */ byte X;
    public final Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dhc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new sta();
    }

    @Override // r94
    public final sta B1(int i) {
        switch (this.X) {
            case 2:
                sta staVar = (sta) this.Y;
                staVar.b = 100.0f;
                staVar.a = 100.0f;
                return staVar;
            default:
                return super.B1(i);
        }
    }

    @Override // v95, fe9
    public final void S(dj2 dj2Var, re9 re9Var, View view, v4 v4Var) {
        switch (this.X) {
            case 2:
                super.S(dj2Var, re9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                p35 p35Var = collectionItemInfo != null ? new p35(collectionItemInfo) : null;
                if (p35Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) p35Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        break;
                    }
                }
                break;
            default:
                super.S(dj2Var, re9Var, view, v4Var);
                break;
        }
    }

    @Override // g96
    public final int V0(re9 re9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (!((fhc) obj).i3) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!((fhc) obj).i3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(re9Var);
    }

    @Override // g96
    public final void y0(re9 re9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(re9Var, iArr);
                iArr[1] = Math.max(iArr[1], gqa.a(1) << 1);
                break;
            default:
                super.y0(re9Var, iArr);
                break;
        }
    }

    @Override // fe9
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dhc(fhc fhcVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = fhcVar;
    }
}
