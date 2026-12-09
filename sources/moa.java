// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class moa extends z94 {
    public final cva X;
    public final /* synthetic */ loa Y;
    public final /* synthetic */ kra Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public moa(kra kraVar, loa loaVar) {
        super(100, false);
        this.Z = kraVar;
        this.Y = loaVar;
        this.X = new cva();
    }

    @Override // z94
    public final cva B1(int i) {
        int i2;
        int i3;
        mf9 adapter = this.Y.h.getAdapter();
        kra kraVar = this.Z;
        zqa[] zqaVarArr = kraVar.w1;
        TLRPC.Document F0 = (adapter != kraVar.R || zqaVarArr[5].a.isEmpty()) ? null : ((pa7) zqaVarArr[5].a.get(i)).F0();
        cva cvaVar = this.X;
        cvaVar.b = 100.0f;
        cvaVar.a = 100.0f;
        if (F0 != null) {
            TLRPC.PhotoSize x = hf4.x(F0.thumbs, 90, false, null, false);
            if (x != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
                cvaVar.a = i2;
                cvaVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    cvaVar.a = documentAttribute.w;
                    cvaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return cvaVar;
    }

    @Override // gb5, tf9
    public final void S(mj2 mj2Var, fg9 fg9Var, View view, v4 v4Var) {
        super.S(mj2Var, fg9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        a55 a55Var = collectionItemInfo != null ? new a55(collectionItemInfo, (byte) 2) : null;
        if (a55Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) a55Var.b;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override // ra6
    public final void y0(fg9 fg9Var, int[] iArr) {
        super.y0(fg9Var, iArr);
        loa loaVar = this.Y;
        int i = loaVar.F;
        if (i == 0 || kra.m0(i)) {
            iArr[1] = Math.max(iArr[1], pra.a(1) << 1);
        } else if (loaVar.F == 1) {
            iArr[1] = Math.max(iArr[1], bm.M(56.0f) << 1);
        }
    }

    @Override // tf9
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.R) {
            return 0;
        }
        return A();
    }
}
