// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ub5 implements xq5 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public iq5 d;
    public final long e;
    public final /* synthetic */ jc5 f;

    public ub5(jc5 jc5Var, long j) {
        this.f = jc5Var;
        this.e = j;
    }

    @Override // xq5
    public final void I(float f) {
        this.f.h1.O(this.d, f);
        a(f);
    }

    @Override // xq5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        gl.d3(new mi1((xq5) this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 3));
    }

    public final void a(float f) {
        this.a = f;
        rb5 rb5Var = this.f.F1;
        if (rb5Var != null) {
            for (int i = 0; i < rb5Var.getChildCount(); i++) {
                View childAt = rb5Var.getChildAt(i);
                if (childAt instanceof ze5) {
                    ze5 ze5Var = (ze5) childAt;
                    if (ze5Var.c()) {
                        ve5 ve5Var = ze5Var.y;
                        ve5Var.setProgress(f);
                        if (f < 1.0f) {
                            gl.U3(ve5Var, true, 1.0f, true, true);
                        } else {
                            gl.U3(ve5Var, false, 1.0f, true, true);
                        }
                    }
                }
            }
        }
    }

    @Override // xq5
    public final boolean d() {
        return true;
    }

    @Override // xq5
    public final sh8 getCloseIntoObject() {
        return null;
    }

    @Override // xq5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // xq5
    public final boolean x() {
        return false;
    }

    @Override // xq5
    public final void U() {
    }

    @Override // xq5
    public final void P(boolean z, boolean z2) {
    }
}
