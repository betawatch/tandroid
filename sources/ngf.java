// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ngf extends h94 {
    public final /* synthetic */ byte X;
    public final Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ngf() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new xpa();
    }

    @Override // h94
    public final xpa B1(int i) {
        switch (this.X) {
            case 2:
                xpa xpaVar = (xpa) this.Y;
                xpaVar.b = 100.0f;
                xpaVar.a = 100.0f;
                return xpaVar;
            default:
                return super.B1(i);
        }
    }

    @Override // va5, cc9
    public final void S(xh2 xh2Var, oc9 oc9Var, View view, x4 x4Var) {
        switch (this.X) {
            case 2:
                super.S(xh2Var, oc9Var, view, x4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = x4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                jt2 jt2Var = collectionItemInfo != null ? new jt2((Object) collectionItemInfo, (byte) 2) : null;
                if (jt2Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) jt2Var.b;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        break;
                    }
                }
                break;
            default:
                super.S(xh2Var, oc9Var, view, x4Var);
                break;
        }
    }

    @Override // l86
    public final int V0(oc9 oc9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (!((pgf) obj).l3) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!((pgf) obj).l3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(oc9Var);
    }

    @Override // l86
    public final void y0(oc9 oc9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(oc9Var, iArr);
                iArr[1] = Math.max(iArr[1], xla.a(1) << 1);
                break;
            default:
                super.y0(oc9Var, iArr);
                break;
        }
    }

    @Override // cc9
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ngf(pgf pgfVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = pgfVar;
    }
}
