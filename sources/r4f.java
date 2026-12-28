// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class r4f extends hb4 {
    public final /* synthetic */ byte X;
    public final Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4f() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new uua();
    }

    @Override // hb4
    public final uua B1(int i) {
        switch (this.X) {
            case 2:
                uua uuaVar = (uua) this.Y;
                uuaVar.b = 100.0f;
                uuaVar.a = 100.0f;
                return uuaVar;
            default:
                return super.B1(i);
        }
    }

    @Override // nd5, vf9
    public final void S(ij2 ij2Var, hg9 hg9Var, View view, v4 v4Var) {
        switch (this.X) {
            case 2:
                super.S(ij2Var, hg9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                i75 i75Var = collectionItemInfo != null ? new i75(collectionItemInfo, (byte) 3) : null;
                if (i75Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) i75Var.b;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        break;
                    }
                }
                break;
            default:
                super.S(ij2Var, hg9Var, view, v4Var);
                break;
        }
    }

    @Override // tb6
    public final int V0(hg9 hg9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (!((t4f) obj).l3) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!((t4f) obj).l3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(hg9Var);
    }

    @Override // tb6
    public final void y0(hg9 hg9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(hg9Var, iArr);
                iArr[1] = Math.max(iArr[1], yqa.a(1) << 1);
                break;
            default:
                super.y0(hg9Var, iArr);
                break;
        }
    }

    @Override // vf9
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r4f(t4f t4fVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = t4fVar;
    }
}
