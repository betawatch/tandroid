// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class foa extends y94 {
    public final wua X;
    public final /* synthetic */ eoa Y;
    public final /* synthetic */ era Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public foa(era eraVar, eoa eoaVar) {
        super(100, false);
        this.Z = eraVar;
        this.Y = eoaVar;
        this.X = new wua();
    }

    @Override // y94
    public final wua B1(int i) {
        int i2;
        int i3;
        df9 adapter = this.Y.h.getAdapter();
        era eraVar = this.Z;
        tqa[] tqaVarArr = eraVar.w1;
        TLRPC.Document F0 = (adapter != eraVar.R || tqaVarArr[5].a.isEmpty()) ? null : ((ca7) tqaVarArr[5].a.get(i)).F0();
        wua wuaVar = this.X;
        wuaVar.b = 100.0f;
        wuaVar.a = 100.0f;
        if (F0 != null) {
            TLRPC.PhotoSize x = gf4.x(F0.thumbs, 90, false, null, false);
            if (x != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
                wuaVar.a = i2;
                wuaVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    wuaVar.a = documentAttribute.w;
                    wuaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return wuaVar;
    }

    @Override // gb5, kf9
    public final void S(mj2 mj2Var, wf9 wf9Var, View view, v4 v4Var) {
        super.S(mj2Var, wf9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        a55 a55Var = collectionItemInfo != null ? new a55(collectionItemInfo) : null;
        if (a55Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) a55Var.a;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override // pa6
    public final void y0(wf9 wf9Var, int[] iArr) {
        super.y0(wf9Var, iArr);
        eoa eoaVar = this.Y;
        int i = eoaVar.F;
        if (i == 0 || era.m0(i)) {
            iArr[1] = Math.max(iArr[1], ira.a(1) << 1);
        } else if (eoaVar.F == 1) {
            iArr[1] = Math.max(iArr[1], am.M(56.0f) << 1);
        }
    }

    @Override // kf9
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.R) {
            return 0;
        }
        return A();
    }
}
