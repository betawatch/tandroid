// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class khc extends v94 {
    public final /* synthetic */ byte X;
    public final Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public khc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new fua();
    }

    @Override // v94
    public final fua B1(int i) {
        switch (this.X) {
            case 2:
                fua fuaVar = (fua) this.Y;
                fuaVar.b = 100.0f;
                fuaVar.a = 100.0f;
                return fuaVar;
            default:
                return super.B1(i);
        }
    }

    @Override // ba5, pe9
    public final void S(ij2 ij2Var, bf9 bf9Var, View view, v4 v4Var) {
        switch (this.X) {
            case 2:
                super.S(ij2Var, bf9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                v35 v35Var = collectionItemInfo != null ? new v35(collectionItemInfo, (byte) 2) : null;
                if (v35Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) v35Var.b;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        break;
                    }
                }
                break;
            default:
                super.S(ij2Var, bf9Var, view, v4Var);
                break;
        }
    }

    @Override // l96
    public final int V0(bf9 bf9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (!((mhc) obj).j3) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!((mhc) obj).j3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(bf9Var);
    }

    @Override // l96
    public final void y0(bf9 bf9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(bf9Var, iArr);
                iArr[1] = Math.max(iArr[1], tqa.a(1) << 1);
                break;
            default:
                super.y0(bf9Var, iArr);
                break;
        }
    }

    @Override // pe9
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ khc(mhc mhcVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = mhcVar;
    }
}
