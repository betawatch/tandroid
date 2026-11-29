// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class oa5 implements tp5 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public ep5 d;
    public final long e;
    public final /* synthetic */ db5 f;

    public oa5(db5 db5Var, long j) {
        this.f = db5Var;
        this.e = j;
    }

    @Override // tp5
    public final void H(float f) {
        this.f.l1.O(this.d, f);
        a(f);
    }

    @Override // tp5
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        hm.c3(new yi1((tp5) this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 3));
    }

    public final void a(float f) {
        this.a = f;
        la5 la5Var = this.f.J1;
        if (la5Var != null) {
            for (int i = 0; i < la5Var.getChildCount(); i++) {
                View childAt = la5Var.getChildAt(i);
                if (childAt instanceof td5) {
                    td5 td5Var = (td5) childAt;
                    if (td5Var.c()) {
                        pd5 pd5Var = td5Var.y;
                        pd5Var.setProgress(f);
                        if (f < 1.0f) {
                            hm.T3(pd5Var, true, 1.0f, true, true);
                        } else {
                            hm.T3(pd5Var, false, 1.0f, true, true);
                        }
                    }
                }
            }
        }
    }

    @Override // tp5
    public final boolean f() {
        return true;
    }

    @Override // tp5
    public final pf8 getCloseIntoObject() {
        return null;
    }

    @Override // tp5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // tp5
    public final boolean w() {
        return false;
    }

    @Override // tp5
    public final void T() {
    }

    @Override // tp5
    public final void O(boolean z, boolean z2) {
    }
}
