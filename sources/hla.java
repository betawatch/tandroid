// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class hla extends w84 {
    public final qra X;
    public final /* synthetic */ gla Y;
    public final /* synthetic */ foa Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hla(foa foaVar, gla glaVar) {
        super(100, false);
        this.Z = foaVar;
        this.Y = glaVar;
        this.X = new qra();
    }

    @Override // w84
    public final qra B1(int i) {
        int i2;
        int i3;
        cc9 adapter = this.Y.h.getAdapter();
        foa foaVar = this.Z;
        una[] unaVarArr = foaVar.w1;
        TLRPC.Document F0 = (adapter != foaVar.R || unaVarArr[5].a.isEmpty()) ? null : ((z77) unaVarArr[5].a.get(i)).F0();
        qra qraVar = this.X;
        qraVar.b = 100.0f;
        qraVar.a = 100.0f;
        if (F0 != null) {
            TLRPC.PhotoSize x = ud4.x(F0.thumbs, 90, false, null, false);
            if (x != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
                qraVar.a = i2;
                qraVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    qraVar.a = documentAttribute.w;
                    qraVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return qraVar;
    }

    @Override // r85, kc9
    public final void S(qi2 qi2Var, wc9 wc9Var, View view, v4 v4Var) {
        super.S(qi2Var, wc9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        l25 l25Var = collectionItemInfo != null ? new l25(collectionItemInfo) : null;
        if (l25Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) l25Var.a;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override // a86
    public final void y0(wc9 wc9Var, int[] iArr) {
        super.y0(wc9Var, iArr);
        gla glaVar = this.Y;
        int i = glaVar.F;
        if (i == 0 || foa.j0(i)) {
            iArr[1] = Math.max(iArr[1], koa.a(1) << 1);
        } else if (glaVar.F == 1) {
            iArr[1] = Math.max(iArr[1], gl.M(56.0f) << 1);
        }
    }

    @Override // kc9
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.R) {
            return 0;
        }
        return A();
    }
}
