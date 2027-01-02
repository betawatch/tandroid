// default package

import android.animation.ValueAnimator;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kt1 implements nf8 {
    public final prc a;
    public final ArrayList b;
    public final n57 c;

    public kt1(prc prcVar, ArrayList arrayList, n57 n57Var) {
        this.a = prcVar;
        this.b = arrayList;
        this.c = n57Var;
    }

    @Override // nf8
    public final boolean a(int i) {
        if (i < 0) {
            return false;
        }
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            return false;
        }
        oic oicVar = (oic) arrayList.get(i);
        if (!(oicVar instanceof okc)) {
            return false;
        }
        dsb a = gy.a(this.a, ((okc) oicVar).video_id);
        if (a != null) {
            return n57.Y4(a);
        }
        return false;
    }

    @Override // nf8
    public final File b(int i) {
        dsb a;
        qnc y;
        if (i >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                oic oicVar = (oic) arrayList.get(i);
                boolean z = oicVar instanceof bkc;
                prc prcVar = this.a;
                if (z) {
                    TLRPC.Photo e = gy.e(prcVar, ((bkc) oicVar).photo_id);
                    if (e != null && (y = sc4.y(e.sizes, pm.b1(false), false, null, false)) != null) {
                        return gy.c(y);
                    }
                } else if ((oicVar instanceof okc) && (a = gy.a(prcVar, ((okc) oicVar).video_id)) != null) {
                    return gy.c(a);
                }
            }
        }
        return null;
    }

    @Override // nf8
    public final String c(int i) {
        TLObject d = d(i);
        if (d instanceof TLRPC.Photo) {
            d = sc4.y(((TLRPC.Photo) d).sizes, pm.b1(false), false, null, false);
        }
        return sc4.t(null, d);
    }

    @Override // nf8
    public final TLObject d(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            return null;
        }
        oic oicVar = (oic) arrayList.get(i);
        boolean z = oicVar instanceof bkc;
        prc prcVar = this.a;
        if (z) {
            return gy.e(prcVar, ((bkc) oicVar).photo_id);
        }
        if (oicVar instanceof okc) {
            return gy.a(prcVar, ((okc) oicVar).video_id);
        }
        return null;
    }

    @Override // nf8
    public final boolean e(int i) {
        return false;
    }

    @Override // nf8
    public final qnc f(TLObject tLObject, int[] iArr) {
        if (tLObject instanceof TLRPC.Photo) {
            qnc y = sc4.y(((TLRPC.Photo) tLObject).sizes, pm.b1(false), false, null, false);
            if (y == null) {
                iArr[0] = -1;
                return null;
            }
            int i = y.size;
            iArr[0] = i;
            if (i == 0) {
                iArr[0] = -1;
            }
            return y;
        }
        if (tLObject instanceof dsb) {
            dsb dsbVar = (dsb) tLObject;
            qnc y2 = sc4.y(dsbVar.thumbs, jq7.q5, false, null, true);
            if (y2 == null) {
                y2 = sc4.y(dsbVar.thumbs, 90, false, null, false);
            }
            if (y2 != null) {
                int i2 = y2.size;
                iArr[0] = i2;
                if (i2 == 0) {
                    iArr[0] = -1;
                }
                return y2;
            }
            iArr[0] = -1;
        }
        return null;
    }

    @Override // nf8
    public final Object g() {
        return this.c;
    }

    @Override // nf8
    public final oic get(int i) {
        return (oic) this.b.get(i);
    }

    @Override // nf8
    public final List getAll() {
        return this.b;
    }

    @Override // nf8
    public final void h(oic oicVar) {
        al9 al9Var = this.c.z2;
        if (al9Var != null) {
            ArrayList arrayList = al9Var.g;
            if (oicVar != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    wj9 wj9Var = (wj9) arrayList.get(i);
                    if (wj9Var instanceof nk9) {
                        nk9 nk9Var = (nk9) wj9Var;
                        ArrayList arrayList2 = nk9Var.d0;
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            if (((qj9) arrayList2.get(i2)).b == oicVar) {
                                int max = Math.max(0, Math.min(i2, arrayList2.size() - 1));
                                ValueAnimator valueAnimator = nk9Var.q0;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    nk9Var.q0 = null;
                                }
                                if (nk9Var.g0 == max && nk9Var.h0 == 0.0f) {
                                    return;
                                }
                                nk9Var.g0 = max;
                                nk9Var.h0 = 0.0f;
                                nk9Var.i0 = false;
                                nk9Var.j0 = false;
                                View view = nk9Var.b0;
                                if (view != null) {
                                    view.invalidate();
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // nf8
    public final CharSequence i(int i) {
        return null;
    }

    @Override // nf8
    public final int j() {
        return this.b.size();
    }
}
