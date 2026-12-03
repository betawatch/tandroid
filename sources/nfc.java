// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class nfc extends r94 {
    public final /* synthetic */ byte X;
    public final Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nfc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new fsa();
    }

    @Override // r94
    public final fsa B1(int i) {
        switch (this.X) {
            case 2:
                fsa fsaVar = (fsa) this.Y;
                fsaVar.b = 100.0f;
                fsaVar.a = 100.0f;
                return fsaVar;
            default:
                return super.B1(i);
        }
    }

    @Override // l95, zc9
    public final void S(dj2 dj2Var, ld9 ld9Var, View view, v4 v4Var) {
        switch (this.X) {
            case 2:
                super.S(dj2Var, ld9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                uu2 uu2Var = collectionItemInfo != null ? new uu2(collectionItemInfo) : null;
                if (uu2Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) uu2Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        break;
                    }
                }
                break;
            default:
                super.S(dj2Var, ld9Var, view, v4Var);
                break;
        }
    }

    @Override // u86
    public final int V0(ld9 ld9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (!((pfc) obj).i3) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!((pfc) obj).i3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(ld9Var);
    }

    @Override // u86
    public final void y0(ld9 ld9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(ld9Var, iArr);
                iArr[1] = Math.max(iArr[1], yoa.a(1) << 1);
                break;
            default:
                super.y0(ld9Var, iArr);
                break;
        }
    }

    @Override // zc9
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nfc(pfc pfcVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = pfcVar;
    }
}
