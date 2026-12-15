// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class gf5 implements iu5 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public tt5 d;
    public final long e;
    public final /* synthetic */ vf5 f;

    public gf5(vf5 vf5Var, long j) {
        this.f = vf5Var;
        this.e = j;
    }

    @Override // iu5
    public final void J(float f) {
        this.f.h1.O(this.d, f);
        a(f);
    }

    @Override // iu5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.f3(new nj1(this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize));
    }

    public final void a(float f) {
        this.a = f;
        ef5 ef5Var = this.f.F1;
        if (ef5Var != null) {
            for (int i = 0; i < ef5Var.getChildCount(); i++) {
                View childAt = ef5Var.getChildAt(i);
                if (childAt instanceof ki5) {
                    ki5 ki5Var = (ki5) childAt;
                    if (ki5Var.c()) {
                        gi5 gi5Var = ki5Var.y;
                        gi5Var.setProgress(f);
                        if (f < 1.0f) {
                            bm.W3(gi5Var, true, 1.0f, true, true);
                        } else {
                            bm.W3(gi5Var, false, 1.0f, true, true);
                        }
                    }
                }
            }
        }
    }

    @Override // iu5
    public final boolean e() {
        return true;
    }

    @Override // iu5
    public final zl8 getCloseIntoObject() {
        return null;
    }

    @Override // iu5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // iu5
    public final boolean y() {
        return false;
    }

    @Override // iu5
    public final void U() {
    }

    @Override // iu5
    public final void P(boolean z, boolean z2) {
    }
}
