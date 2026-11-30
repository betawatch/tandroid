// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class s95 implements xo5 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public io5 d;
    public final long e;
    public final /* synthetic */ ha5 f;

    public s95(ha5 ha5Var, long j) {
        this.f = ha5Var;
        this.e = j;
    }

    @Override // xo5
    public final void G(float f) {
        this.f.l1.O(this.d, f);
        a(f);
    }

    @Override // xo5
    public final void T(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        gl.d3(new ai1((xo5) this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 3));
    }

    public final void a(float f) {
        this.a = f;
        q95 q95Var = this.f.J1;
        if (q95Var != null) {
            for (int i = 0; i < q95Var.getChildCount(); i++) {
                View childAt = q95Var.getChildAt(i);
                if (childAt instanceof xc5) {
                    xc5 xc5Var = (xc5) childAt;
                    if (xc5Var.c()) {
                        tc5 tc5Var = xc5Var.y;
                        tc5Var.setProgress(f);
                        if (f < 1.0f) {
                            gl.U3(tc5Var, true, 1.0f, true, true);
                        } else {
                            gl.U3(tc5Var, false, 1.0f, true, true);
                        }
                    }
                }
            }
        }
    }

    @Override // xo5
    public final boolean f() {
        return true;
    }

    @Override // xo5
    public final ff8 getCloseIntoObject() {
        return null;
    }

    @Override // xo5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // xo5
    public final boolean x() {
        return false;
    }

    @Override // xo5
    public final void S() {
    }

    @Override // xo5
    public final void N(boolean z, boolean z2) {
    }
}
