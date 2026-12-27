// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nce extends ve4 {
    public final /* synthetic */ byte X;
    public final Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nce() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new w4b();
    }

    @Override // ve4
    public final w4b B1(int i) {
        switch (this.X) {
            case 2:
                w4b w4bVar = (w4b) this.Y;
                w4bVar.b = 100.0f;
                w4bVar.a = 100.0f;
                return w4bVar;
            default:
                return super.B1(i);
        }
    }

    @Override // ph5, bo9
    public final void S(ul2 ul2Var, no9 no9Var, View view, v4 v4Var) {
        switch (this.X) {
            case 2:
                super.S(ul2Var, no9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                jb5 jb5Var = collectionItemInfo != null ? new jb5(collectionItemInfo) : null;
                if (jb5Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) jb5Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        break;
                    }
                }
                break;
            default:
                super.S(ul2Var, no9Var, view, v4Var);
                break;
        }
    }

    @Override // vh6
    public final int V0(no9 no9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (!((qce) obj).l3) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!((qce) obj).l3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(no9Var);
    }

    @Override // vh6
    public final void y0(no9 no9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(no9Var, iArr);
                iArr[1] = Math.max(iArr[1], x0b.a(1) << 1);
                break;
            default:
                super.y0(no9Var, iArr);
                break;
        }
    }

    @Override // bo9
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nce(qce qceVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = qceVar;
    }
}
