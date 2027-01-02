// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gb5 implements ip5 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public vo5 d;
    public final long e;
    public final /* synthetic */ vb5 f;

    public gb5(vb5 vb5Var, long j) {
        this.f = vb5Var;
        this.e = j;
    }

    @Override // ip5
    public final boolean A() {
        return false;
    }

    @Override // ip5
    public final void M(float f) {
        this.f.k1.O(this.d, f);
        a(f);
    }

    @Override // ip5
    public final void N(qzb qzbVar, qzb qzbVar2, double d, String str, qnc qncVar, qnc qncVar2, boolean z, hbd hbdVar) {
        pm.h3(new ni1(this, qzbVar, qzbVar2, hbdVar, d, str, qncVar2, qncVar));
    }

    public final void a(float f) {
        this.a = f;
        mx mxVar = this.f.I1;
        if (mxVar != null) {
            for (int i = 0; i < mxVar.getChildCount(); i++) {
                View childAt = mxVar.getChildAt(i);
                if (childAt instanceof zd5) {
                    zd5 zd5Var = (zd5) childAt;
                    if (zd5Var.c()) {
                        vd5 vd5Var = zd5Var.y;
                        vd5Var.setProgress(f);
                        if (f < 1.0f) {
                            pm.Y3(vd5Var, true, 1.0f, true, true);
                        } else {
                            pm.Y3(vd5Var, false, 1.0f, true, true);
                        }
                    }
                }
            }
        }
    }

    @Override // ip5
    public final boolean g() {
        return true;
    }

    @Override // ip5
    public final rf8 getCloseIntoObject() {
        return null;
    }

    @Override // ip5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // ip5
    public final void b0() {
    }

    @Override // ip5
    public final void V(boolean z, boolean z2) {
    }
}
