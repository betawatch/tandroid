// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ofc extends s94 {
    public final /* synthetic */ byte X;
    public final Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ofc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new gsa();
    }

    @Override // s94
    public final gsa B1(int i) {
        switch (this.X) {
            case 2:
                gsa gsaVar = (gsa) this.Y;
                gsaVar.b = 100.0f;
                gsaVar.a = 100.0f;
                return gsaVar;
            default:
                return super.B1(i);
        }
    }

    @Override // n95, ad9
    public final void S(ej2 ej2Var, md9 md9Var, View view, v4 v4Var) {
        switch (this.X) {
            case 2:
                super.S(ej2Var, md9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                vu2 vu2Var = collectionItemInfo != null ? new vu2(collectionItemInfo) : null;
                if (vu2Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) vu2Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        break;
                    }
                }
                break;
            default:
                super.S(ej2Var, md9Var, view, v4Var);
                break;
        }
    }

    @Override // w86
    public final int V0(md9 md9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (!((qfc) obj).i3) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!((qfc) obj).i3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(md9Var);
    }

    @Override // w86
    public final void y0(md9 md9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(md9Var, iArr);
                iArr[1] = Math.max(iArr[1], zoa.a(1) << 1);
                break;
            default:
                super.y0(md9Var, iArr);
                break;
        }
    }

    @Override // ad9
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ofc(qfc qfcVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = qfcVar;
    }
}
