// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fna extends r94 {
    public final sta X;
    public final /* synthetic */ ena Y;
    public final /* synthetic */ bqa Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fna(bqa bqaVar, ena enaVar) {
        super(100, false);
        this.Z = bqaVar;
        this.Y = enaVar;
        this.X = new sta();
    }

    @Override // r94
    public final sta B1(int i) {
        int i2;
        int i3;
        yd9 adapter = this.Y.h.getAdapter();
        bqa bqaVar = this.Z;
        qpa[] qpaVarArr = bqaVar.w1;
        TLRPC.Document F0 = (adapter != bqaVar.R || qpaVarArr[5].a.isEmpty()) ? null : ((e97) qpaVarArr[5].a.get(i)).F0();
        sta staVar = this.X;
        staVar.b = 100.0f;
        staVar.a = 100.0f;
        if (F0 != null) {
            TLRPC.PhotoSize x = ze4.x(F0.thumbs, 90, false, null, false);
            if (x != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
                staVar.a = i2;
                staVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    staVar.a = documentAttribute.w;
                    staVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return staVar;
    }

    @Override // v95, fe9
    public final void S(dj2 dj2Var, re9 re9Var, View view, v4 v4Var) {
        super.S(dj2Var, re9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        p35 p35Var = collectionItemInfo != null ? new p35(collectionItemInfo) : null;
        if (p35Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) p35Var.a;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override // g96
    public final void y0(re9 re9Var, int[] iArr) {
        super.y0(re9Var, iArr);
        ena enaVar = this.Y;
        int i = enaVar.F;
        if (i == 0 || bqa.m0(i)) {
            iArr[1] = Math.max(iArr[1], gqa.a(1) << 1);
        } else if (enaVar.F == 1) {
            iArr[1] = Math.max(iArr[1], pl.M(56.0f) << 1);
        }
    }

    @Override // fe9
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.R) {
            return 0;
        }
        return A();
    }
}
