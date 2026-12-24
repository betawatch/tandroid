// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class mmc extends ma4 {
    public final /* synthetic */ byte X;
    public final Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mmc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new jya();
    }

    @Override // ma4
    public final jya B1(int i) {
        switch (this.X) {
            case 2:
                jya jyaVar = (jya) this.Y;
                jyaVar.b = 100.0f;
                jyaVar.a = 100.0f;
                return jyaVar;
            default:
                return super.B1(i);
        }
    }

    @Override // jc5, ni9
    public final void S(yj2 yj2Var, zi9 zi9Var, View view, v4 v4Var) {
        switch (this.X) {
            case 2:
                super.S(yj2Var, zi9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                d65 d65Var = collectionItemInfo != null ? new d65(collectionItemInfo) : null;
                if (d65Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) d65Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        break;
                    }
                }
                break;
            default:
                super.S(yj2Var, zi9Var, view, v4Var);
                break;
        }
    }

    @Override // cc6
    public final int V0(zi9 zi9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (!((pmc) obj).i3) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!((pmc) obj).i3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(zi9Var);
    }

    @Override // cc6
    public final void y0(zi9 zi9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(zi9Var, iArr);
                iArr[1] = Math.max(iArr[1], oua.a(1) << 1);
                break;
            default:
                super.y0(zi9Var, iArr);
                break;
        }
    }

    @Override // ni9
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mmc(pmc pmcVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = pmcVar;
    }
}
