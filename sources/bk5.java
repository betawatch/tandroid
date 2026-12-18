// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bk5 implements ez5 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public qy5 d;
    public final long e;
    public final /* synthetic */ rk5 f;

    public bk5(rk5 rk5Var, long j) {
        this.f = rk5Var;
        this.e = j;
    }

    @Override // ez5
    public final boolean A() {
        return false;
    }

    @Override // ez5
    public final void M(float f) {
        this.f.k1.O(this.d, f);
        a(f);
    }

    public final void a(float f) {
        this.a = f;
        zj5 zj5Var = this.f.I1;
        if (zj5Var != null) {
            for (int i = 0; i < zj5Var.getChildCount(); i++) {
                View childAt = zj5Var.getChildAt(i);
                if (childAt instanceof fn5) {
                    fn5 fn5Var = (fn5) childAt;
                    if (fn5Var.c()) {
                        bn5 bn5Var = fn5Var.y;
                        bn5Var.setProgress(f);
                        if (f < 1.0f) {
                            cm.W3(bn5Var, true, 1.0f, true, true);
                        } else {
                            cm.W3(bn5Var, false, 1.0f, true, true);
                        }
                    }
                }
            }
        }
    }

    @Override // ez5
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cm.f3(new hk1(this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize));
    }

    @Override // ez5
    public final boolean f() {
        return true;
    }

    @Override // ez5
    public final qs8 getCloseIntoObject() {
        return null;
    }

    @Override // ez5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // ez5
    public final void a0() {
    }

    @Override // ez5
    public final void U(boolean z, boolean z2) {
    }
}
