// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mgf extends p74 {
    public final /* synthetic */ byte X;
    public final Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mgf() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new ala();
    }

    @Override // p74
    public final ala B1(int i) {
        switch (this.X) {
            case 2:
                ala alaVar = (ala) this.Y;
                alaVar.b = 100.0f;
                alaVar.a = 100.0f;
                return alaVar;
            default:
                return super.B1(i);
        }
    }

    @Override // z85, k89
    public final void S(bh2 bh2Var, w89 w89Var, View view, x4 x4Var) {
        switch (this.X) {
            case 2:
                super.S(bh2Var, w89Var, view, x4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = x4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                t25 t25Var = collectionItemInfo != null ? new t25(collectionItemInfo) : null;
                if (t25Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) t25Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        break;
                    }
                }
                break;
            default:
                super.S(bh2Var, w89Var, view, x4Var);
                break;
        }
    }

    @Override // h66
    public final int V0(w89 w89Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (!((ogf) obj).l3) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!((ogf) obj).l3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(w89Var);
    }

    @Override // h66
    public final void y0(w89 w89Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(w89Var, iArr);
                iArr[1] = Math.max(iArr[1], cha.a(1) << 1);
                break;
            default:
                super.y0(w89Var, iArr);
                break;
        }
    }

    @Override // k89
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mgf(ogf ogfVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = ogfVar;
    }
}
