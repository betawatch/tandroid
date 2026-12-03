// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class oc5 implements sr5 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public dr5 d;
    public final long e;
    public final /* synthetic */ ed5 f;

    public oc5(ed5 ed5Var, long j) {
        this.f = ed5Var;
        this.e = j;
    }

    @Override // sr5
    public final void J(float f) {
        this.f.h1.O(this.d, f);
        a(f);
    }

    @Override // sr5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        ol.d3(new zi1((sr5) this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 3));
    }

    public final void a(float f) {
        this.a = f;
        mc5 mc5Var = this.f.F1;
        if (mc5Var != null) {
            for (int i = 0; i < mc5Var.getChildCount(); i++) {
                View childAt = mc5Var.getChildAt(i);
                if (childAt instanceof uf5) {
                    uf5 uf5Var = (uf5) childAt;
                    if (uf5Var.c()) {
                        qf5 qf5Var = uf5Var.y;
                        qf5Var.setProgress(f);
                        if (f < 1.0f) {
                            ol.U3(qf5Var, true, 1.0f, true, true);
                        } else {
                            ol.U3(qf5Var, false, 1.0f, true, true);
                        }
                    }
                }
            }
        }
    }

    @Override // sr5
    public final boolean d() {
        return true;
    }

    @Override // sr5
    public final ii8 getCloseIntoObject() {
        return null;
    }

    @Override // sr5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // sr5
    public final boolean x() {
        return false;
    }

    @Override // sr5
    public final void U() {
    }

    @Override // sr5
    public final void P(boolean z, boolean z2) {
    }
}
