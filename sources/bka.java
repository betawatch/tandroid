// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bka extends b84 {
    public final jqa X;
    public final /* synthetic */ aka Y;
    public final /* synthetic */ yma Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bka(yma ymaVar, aka akaVar) {
        super(100, false);
        this.Z = ymaVar;
        this.Y = akaVar;
        this.X = new jqa();
    }

    @Override // b84
    public final jqa B1(int i) {
        int i2;
        int i3;
        xa9 adapter = this.Y.h.getAdapter();
        yma ymaVar = this.Z;
        nma[] nmaVarArr = ymaVar.w1;
        TLRPC.Document F0 = (adapter != ymaVar.R || nmaVarArr[5].a.isEmpty()) ? null : ((a77) nmaVarArr[5].a.get(i)).F0();
        jqa jqaVar = this.X;
        jqaVar.b = 100.0f;
        jqaVar.a = 100.0f;
        if (F0 != null) {
            TLRPC.PhotoSize x = zc4.x(F0.thumbs, 90, false, null, false);
            if (x != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
                jqaVar.a = i2;
                jqaVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    jqaVar.a = documentAttribute.w;
                    jqaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return jqaVar;
    }

    @Override // u75, fb9
    public final void S(xh2 xh2Var, rb9 rb9Var, View view, v4 v4Var) {
        super.S(xh2Var, rb9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        o15 o15Var = collectionItemInfo != null ? new o15(collectionItemInfo) : null;
        if (o15Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) o15Var.a;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override // e76
    public final void y0(rb9 rb9Var, int[] iArr) {
        super.y0(rb9Var, iArr);
        aka akaVar = this.Y;
        int i = akaVar.F;
        if (i == 0 || yma.j0(i)) {
            iArr[1] = Math.max(iArr[1], dna.a(1) << 1);
        } else if (akaVar.F == 1) {
            iArr[1] = Math.max(iArr[1], hl.M(56.0f) << 1);
        }
    }

    @Override // fb9
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.R) {
            return 0;
        }
        return A();
    }
}
