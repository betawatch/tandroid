// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class cd5 implements gr5 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public tq5 d;
    public final long e;
    public final /* synthetic */ rd5 f;

    public cd5(rd5 rd5Var, long j) {
        this.f = rd5Var;
        this.e = j;
    }

    @Override // gr5
    public final boolean A() {
        return false;
    }

    @Override // gr5
    public final void D(k1c k1cVar, k1c k1cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, dbd dbdVar) {
        pm.h3(new ui1(this, k1cVar, k1cVar2, dbdVar, d, str, photoSize2, photoSize));
    }

    @Override // gr5
    public final void M(float f) {
        this.f.k1.O(this.d, f);
        a(f);
    }

    public final void a(float f) {
        this.a = f;
        mx mxVar = this.f.I1;
        if (mxVar != null) {
            for (int i = 0; i < mxVar.getChildCount(); i++) {
                View childAt = mxVar.getChildAt(i);
                if (childAt instanceof vf5) {
                    vf5 vf5Var = (vf5) childAt;
                    if (vf5Var.c()) {
                        rf5 rf5Var = vf5Var.y;
                        rf5Var.setProgress(f);
                        if (f < 1.0f) {
                            pm.Y3(rf5Var, true, 1.0f, true, true);
                        } else {
                            pm.Y3(rf5Var, false, 1.0f, true, true);
                        }
                    }
                }
            }
        }
    }

    @Override // gr5
    public final boolean e() {
        return true;
    }

    @Override // gr5
    public final li8 getCloseIntoObject() {
        return null;
    }

    @Override // gr5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // gr5
    public final void b0() {
    }

    @Override // gr5
    public final void V(boolean z, boolean z2) {
    }
}
