// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jl5 implements l06 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public xz5 d;
    public final long e;
    public final /* synthetic */ yl5 f;

    public jl5(yl5 yl5Var, long j) {
        this.f = yl5Var;
        this.e = j;
    }

    @Override // l06
    public final boolean C() {
        return false;
    }

    @Override // l06
    public final void M(float f) {
        this.f.k1.O(this.d, f);
        a(f);
    }

    public final void a(float f) {
        this.a = f;
        hl5 hl5Var = this.f.I1;
        if (hl5Var != null) {
            for (int i = 0; i < hl5Var.getChildCount(); i++) {
                View childAt = hl5Var.getChildAt(i);
                if (childAt instanceof mo5) {
                    mo5 mo5Var = (mo5) childAt;
                    if (mo5Var.c()) {
                        io5 io5Var = mo5Var.y;
                        io5Var.setProgress(f);
                        if (f < 1.0f) {
                            cn.X3(io5Var, true, 1.0f, true, true);
                        } else {
                            cn.X3(io5Var, false, 1.0f, true, true);
                        }
                    }
                }
            }
        }
    }

    @Override // l06
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cn.g3(new gl1(this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize));
    }

    @Override // l06
    public final boolean f() {
        return true;
    }

    @Override // l06
    public final du8 getCloseIntoObject() {
        return null;
    }

    @Override // l06
    public final String getInitialSearchString() {
        return null;
    }

    @Override // l06
    public final void a0() {
    }

    @Override // l06
    public final void U(boolean z, boolean z2) {
    }
}
