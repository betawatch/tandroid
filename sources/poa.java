// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class poa extends hb4 {
    public final uua X;
    public final /* synthetic */ ooa Y;
    public final /* synthetic */ uqa Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public poa(uqa uqaVar, ooa ooaVar) {
        super(100, false);
        this.Z = uqaVar;
        this.Y = ooaVar;
        this.X = new uua();
    }

    @Override // hb4
    public final uua B1(int i) {
        int i2;
        int i3;
        of9 adapter = this.Y.h.getAdapter();
        uqa uqaVar = this.Z;
        kqa[] kqaVarArr = uqaVar.i1;
        TLRPC.Document I0 = (adapter != uqaVar.H || kqaVarArr[5].a.isEmpty()) ? null : ((xa7) kqaVarArr[5].a.get(i)).I0();
        uua uuaVar = this.X;
        uuaVar.b = 100.0f;
        uuaVar.a = 100.0f;
        if (I0 != null) {
            TLRPC.PhotoSize y = og4.y(I0.thumbs, 90, false, null, false);
            if (y != null && (i2 = y.w) != 0 && (i3 = y.h) != 0) {
                uuaVar.a = i2;
                uuaVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = I0.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    uuaVar.a = documentAttribute.w;
                    uuaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return uuaVar;
    }

    @Override // nd5, vf9
    public final void S(ij2 ij2Var, hg9 hg9Var, View view, v4 v4Var) {
        super.S(ij2Var, hg9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        i75 i75Var = collectionItemInfo != null ? new i75((Object) collectionItemInfo, (byte) 3) : null;
        if (i75Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) i75Var.b;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override // tb6
    public final void y0(hg9 hg9Var, int[] iArr) {
        super.y0(hg9Var, iArr);
        ooa ooaVar = this.Y;
        int i = ooaVar.y;
        if (i == 0 || uqa.n0(i)) {
            iArr[1] = Math.max(iArr[1], yqa.a(1) << 1);
        } else if (ooaVar.y == 1) {
            iArr[1] = Math.max(iArr[1], nm.M(56.0f) << 1);
        }
    }

    @Override // vf9
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.H) {
            return 0;
        }
        return A();
    }
}
