// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class nsc extends zd4 {
    public final /* synthetic */ byte X;
    public final Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nsc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new g4b();
    }

    @Override // zd4
    public final g4b B1(int i) {
        switch (this.X) {
            case 2:
                g4b g4bVar = (g4b) this.Y;
                g4bVar.b = 100.0f;
                g4bVar.a = 100.0f;
                return g4bVar;
            default:
                return super.B1(i);
        }
    }

    @Override // tg5, nn9
    public final void S(bl2 bl2Var, zn9 zn9Var, View view, v4 v4Var) {
        switch (this.X) {
            case 2:
                super.S(bl2Var, zn9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                ha5 ha5Var = collectionItemInfo != null ? new ha5(collectionItemInfo) : null;
                if (ha5Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) ha5Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        break;
                    }
                }
                break;
            default:
                super.S(bl2Var, zn9Var, view, v4Var);
                break;
        }
    }

    @Override // ug6
    public final int V0(zn9 zn9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (!((qsc) obj).m3) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!((qsc) obj).m3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(zn9Var);
    }

    @Override // ug6
    public final void y0(zn9 zn9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(zn9Var, iArr);
                iArr[1] = Math.max(iArr[1], q0b.a(1) << 1);
                break;
            default:
                super.y0(zn9Var, iArr);
                break;
        }
    }

    @Override // nn9
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nsc(qsc qscVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = qscVar;
    }
}
