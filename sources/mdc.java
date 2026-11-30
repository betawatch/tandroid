// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mdc extends b84 {
    public final /* synthetic */ byte X;
    public final Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mdc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new jqa();
    }

    @Override // b84
    public final jqa B1(int i) {
        switch (this.X) {
            case 2:
                jqa jqaVar = (jqa) this.Y;
                jqaVar.b = 100.0f;
                jqaVar.a = 100.0f;
                return jqaVar;
            default:
                return super.B1(i);
        }
    }

    @Override // u75, fb9
    public final void S(xh2 xh2Var, rb9 rb9Var, View view, v4 v4Var) {
        switch (this.X) {
            case 2:
                super.S(xh2Var, rb9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                o15 o15Var = collectionItemInfo != null ? new o15(collectionItemInfo) : null;
                if (o15Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) o15Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        break;
                    }
                }
                break;
            default:
                super.S(xh2Var, rb9Var, view, v4Var);
                break;
        }
    }

    @Override // e76
    public final int V0(rb9 rb9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (!((odc) obj).i3) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!((odc) obj).i3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(rb9Var);
    }

    @Override // e76
    public final void y0(rb9 rb9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(rb9Var, iArr);
                iArr[1] = Math.max(iArr[1], dna.a(1) << 1);
                break;
            default:
                super.y0(rb9Var, iArr);
                break;
        }
    }

    @Override // fb9
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mdc(odc odcVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = odcVar;
    }
}
