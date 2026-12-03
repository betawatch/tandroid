// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class nc5 implements rr5 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public cr5 d;
    public final long e;
    public final /* synthetic */ dd5 f;

    public nc5(dd5 dd5Var, long j) {
        this.f = dd5Var;
        this.e = j;
    }

    @Override // rr5
    public final void J(float f) {
        this.f.h1.O(this.d, f);
        a(f);
    }

    @Override // rr5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        ol.d3(new zi1((rr5) this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 3));
    }

    public final void a(float f) {
        this.a = f;
        lc5 lc5Var = this.f.F1;
        if (lc5Var != null) {
            for (int i = 0; i < lc5Var.getChildCount(); i++) {
                View childAt = lc5Var.getChildAt(i);
                if (childAt instanceof tf5) {
                    tf5 tf5Var = (tf5) childAt;
                    if (tf5Var.c()) {
                        pf5 pf5Var = tf5Var.y;
                        pf5Var.setProgress(f);
                        if (f < 1.0f) {
                            ol.U3(pf5Var, true, 1.0f, true, true);
                        } else {
                            ol.U3(pf5Var, false, 1.0f, true, true);
                        }
                    }
                }
            }
        }
    }

    @Override // rr5
    public final boolean d() {
        return true;
    }

    @Override // rr5
    public final hi8 getCloseIntoObject() {
        return null;
    }

    @Override // rr5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // rr5
    public final boolean x() {
        return false;
    }

    @Override // rr5
    public final void U() {
    }

    @Override // rr5
    public final void P(boolean z, boolean z2) {
    }
}
