// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class uhc extends y94 {
    public final /* synthetic */ byte X;
    public final Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uhc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new wua();
    }

    @Override // y94
    public final wua B1(int i) {
        switch (this.X) {
            case 2:
                wua wuaVar = (wua) this.Y;
                wuaVar.b = 100.0f;
                wuaVar.a = 100.0f;
                return wuaVar;
            default:
                return super.B1(i);
        }
    }

    @Override // gb5, kf9
    public final void S(mj2 mj2Var, wf9 wf9Var, View view, v4 v4Var) {
        switch (this.X) {
            case 2:
                super.S(mj2Var, wf9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                a55 a55Var = collectionItemInfo != null ? new a55(collectionItemInfo) : null;
                if (a55Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) a55Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        break;
                    }
                }
                break;
            default:
                super.S(mj2Var, wf9Var, view, v4Var);
                break;
        }
    }

    @Override // pa6
    public final int V0(wf9 wf9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (!((whc) obj).j3) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!((whc) obj).j3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(wf9Var);
    }

    @Override // pa6
    public final void y0(wf9 wf9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(wf9Var, iArr);
                iArr[1] = Math.max(iArr[1], ira.a(1) << 1);
                break;
            default:
                super.y0(wf9Var, iArr);
                break;
        }
    }

    @Override // kf9
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uhc(whc whcVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = whcVar;
    }
}
