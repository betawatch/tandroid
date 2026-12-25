// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mtc extends bf4 {
    public final /* synthetic */ byte X;
    public final Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mtc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new d5b();
    }

    @Override // bf4
    public final d5b B1(int i) {
        switch (this.X) {
            case 2:
                d5b d5bVar = (d5b) this.Y;
                d5bVar.b = 100.0f;
                d5bVar.a = 100.0f;
                return d5bVar;
            default:
                return super.B1(i);
        }
    }

    @Override // wh5, go9
    public final void S(cm2 cm2Var, so9 so9Var, View view, v4 v4Var) {
        switch (this.X) {
            case 2:
                super.S(cm2Var, so9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                ob5 ob5Var = collectionItemInfo != null ? new ob5(collectionItemInfo) : null;
                if (ob5Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) ob5Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        break;
                    }
                }
                break;
            default:
                super.S(cm2Var, so9Var, view, v4Var);
                break;
        }
    }

    @Override // bi6
    public final int V0(so9 so9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (!((ptc) obj).l3) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!((ptc) obj).l3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(so9Var);
    }

    @Override // bi6
    public final void y0(so9 so9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(so9Var, iArr);
                iArr[1] = Math.max(iArr[1], e1b.a(1) << 1);
                break;
            default:
                super.y0(so9Var, iArr);
                break;
        }
    }

    @Override // go9
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mtc(ptc ptcVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = ptcVar;
    }
}
