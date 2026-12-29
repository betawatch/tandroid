// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class j8f extends ib4 {
    public final /* synthetic */ byte X;
    public final Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j8f() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new owa();
    }

    @Override // ib4
    public final owa B1(int i) {
        switch (this.X) {
            case 2:
                owa owaVar = (owa) this.Y;
                owaVar.b = 100.0f;
                owaVar.a = 100.0f;
                return owaVar;
            default:
                return super.B1(i);
        }
    }

    @Override // pd5, nh9
    public final void S(jj2 jj2Var, zh9 zh9Var, View view, v4 v4Var) {
        switch (this.X) {
            case 2:
                super.S(jj2Var, zh9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                j75 j75Var = collectionItemInfo != null ? new j75(collectionItemInfo, (byte) 3) : null;
                if (j75Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) j75Var.b;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        break;
                    }
                }
                break;
            default:
                super.S(jj2Var, zh9Var, view, v4Var);
                break;
        }
    }

    @Override // xb6
    public final int V0(zh9 zh9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (!((l8f) obj).l3) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!((l8f) obj).l3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(zh9Var);
    }

    @Override // xb6
    public final void y0(zh9 zh9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(zh9Var, iArr);
                iArr[1] = Math.max(iArr[1], rsa.a(1) << 1);
                break;
            default:
                super.y0(zh9Var, iArr);
                break;
        }
    }

    @Override // nh9
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j8f(l8f l8fVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = l8fVar;
    }
}
