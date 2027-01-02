// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gfa extends p74 {
    public final ala X;
    public final /* synthetic */ ffa Y;
    public final /* synthetic */ yga Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gfa(yga ygaVar, ffa ffaVar) {
        super(100, false);
        this.Z = ygaVar;
        this.Y = ffaVar;
        this.X = new ala();
    }

    @Override // p74
    public final ala B1(int i) {
        int i2;
        int i3;
        d89 adapter = this.Y.h.getAdapter();
        yga ygaVar = this.Z;
        pga[] pgaVarArr = ygaVar.i1;
        dsb I0 = (adapter != ygaVar.H || pgaVarArr[5].a.isEmpty()) ? null : ((n57) pgaVarArr[5].a.get(i)).I0();
        ala alaVar = this.X;
        alaVar.b = 100.0f;
        alaVar.a = 100.0f;
        if (I0 != null) {
            qnc y = sc4.y(I0.thumbs, 90, false, null, false);
            if (y != null && (i2 = y.w) != 0 && (i3 = y.h) != 0) {
                alaVar.a = i2;
                alaVar.b = i3;
            }
            ArrayList<esb> arrayList = I0.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                esb esbVar = arrayList.get(i4);
                if ((esbVar instanceof lsb) || (esbVar instanceof psb)) {
                    alaVar.a = esbVar.w;
                    alaVar.b = esbVar.h;
                    break;
                }
            }
        }
        return alaVar;
    }

    @Override // z85, k89
    public final void S(bh2 bh2Var, w89 w89Var, View view, x4 x4Var) {
        super.S(bh2Var, w89Var, view, x4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = x4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        t25 t25Var = collectionItemInfo != null ? new t25(collectionItemInfo) : null;
        if (t25Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) t25Var.a;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override // h66
    public final void y0(w89 w89Var, int[] iArr) {
        super.y0(w89Var, iArr);
        ffa ffaVar = this.Y;
        int i = ffaVar.y;
        if (i == 0 || yga.n0(i)) {
            iArr[1] = Math.max(iArr[1], cha.a(1) << 1);
        } else if (ffaVar.y == 1) {
            iArr[1] = Math.max(iArr[1], pm.M(56.0f) << 1);
        }
    }

    @Override // k89
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.H) {
            return 0;
        }
        return A();
    }
}
