// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class cja extends t84 {
    public final kpa X;
    public final /* synthetic */ bja Y;
    public final /* synthetic */ zla Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cja(zla zlaVar, bja bjaVar) {
        super(100, false);
        this.Z = zlaVar;
        this.Y = bjaVar;
        this.X = new kpa();
    }

    @Override // t84
    public final kpa B1(int i) {
        int i2;
        int i3;
        aa9 adapter = this.Y.h.getAdapter();
        zla zlaVar = this.Z;
        ola[] olaVarArr = zlaVar.w1;
        TLRPC.Document F0 = (adapter != zlaVar.R || olaVarArr[5].a.isEmpty()) ? null : ((s67) olaVarArr[5].a.get(i)).F0();
        kpa kpaVar = this.X;
        kpaVar.b = 100.0f;
        kpaVar.a = 100.0f;
        if (F0 != null) {
            TLRPC.PhotoSize w = ad4.w(F0.thumbs, 90, false, null, false);
            if (w != null && (i2 = w.w) != 0 && (i3 = w.h) != 0) {
                kpaVar.a = i2;
                kpaVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    kpaVar.a = documentAttribute.w;
                    kpaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return kpaVar;
    }

    @Override // m75, ia9
    public final void S(vi2 vi2Var, ua9 ua9Var, View view, v4 v4Var) {
        super.S(vi2Var, ua9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        p15 p15Var = collectionItemInfo != null ? new p15(collectionItemInfo) : null;
        if (p15Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) p15Var.a;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override // v66
    public final void y0(ua9 ua9Var, int[] iArr) {
        super.y0(ua9Var, iArr);
        bja bjaVar = this.Y;
        int i = bjaVar.F;
        if (i == 0 || zla.j0(i)) {
            iArr[1] = Math.max(iArr[1], ema.a(1) << 1);
        } else if (bjaVar.F == 1) {
            iArr[1] = Math.max(iArr[1], hm.L(56.0f) << 1);
        }
    }

    @Override // ia9
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.R) {
            return 0;
        }
        return A();
    }
}
