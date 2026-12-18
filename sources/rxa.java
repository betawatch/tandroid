// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rxa extends zd4 {
    public final g4b X;
    public final /* synthetic */ qxa Y;
    public final /* synthetic */ m0b Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rxa(m0b m0bVar, qxa qxaVar) {
        super(100, false);
        this.Z = m0bVar;
        this.Y = qxaVar;
        this.X = new g4b();
    }

    @Override // zd4
    public final g4b B1(int i) {
        int i2;
        int i3;
        gn9 adapter = this.Y.h.getAdapter();
        m0b m0bVar = this.Z;
        b0b[] b0bVarArr = m0bVar.g1;
        TLRPC.Document F0 = (adapter != m0bVar.H || b0bVarArr[5].a.isEmpty()) ? null : ((ug7) b0bVarArr[5].a.get(i)).F0();
        g4b g4bVar = this.X;
        g4bVar.b = 100.0f;
        g4bVar.a = 100.0f;
        if (F0 != null) {
            TLRPC.PhotoSize x = kj4.x(F0.thumbs, 90, false, null, false);
            if (x != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
                g4bVar.a = i2;
                g4bVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    g4bVar.a = documentAttribute.w;
                    g4bVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return g4bVar;
    }

    @Override // tg5, nn9
    public final void S(bl2 bl2Var, zn9 zn9Var, View view, v4 v4Var) {
        super.S(bl2Var, zn9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        ha5 ha5Var = collectionItemInfo != null ? new ha5(collectionItemInfo) : null;
        if (ha5Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) ha5Var.a;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override // ug6
    public final void y0(zn9 zn9Var, int[] iArr) {
        super.y0(zn9Var, iArr);
        qxa qxaVar = this.Y;
        int i = qxaVar.y;
        if (i == 0 || m0b.l0(i)) {
            iArr[1] = Math.max(iArr[1], q0b.a(1) << 1);
        } else if (qxaVar.y == 1) {
            iArr[1] = Math.max(iArr[1], cm.M(56.0f) << 1);
        }
    }

    @Override // nn9
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.H) {
            return 0;
        }
        return A();
    }
}
