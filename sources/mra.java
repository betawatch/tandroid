// default package

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class mra extends bh9 {
    public final Context c;
    public t8a e;
    public int n;
    public final byte r;
    public int s;
    public final /* synthetic */ nsa w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public mra(nsa nsaVar, Context context, int i) {
        this.w = nsaVar;
        this.c = context;
        this.r = i;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return this.f.size() + this.d.size() != 0;
    }

    public final dc7 E(int i) {
        return i < this.d.size() ? (dc7) this.d.get(i) : (dc7) this.f.get(i - this.d.size());
    }

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.k1;
        if (gj3.B(j)) {
            return;
        }
        if (this.h != 0) {
            eVar.getConnectionsManager().cancelRequest(this.h, true);
            this.h = 0;
            this.s--;
        }
        if (str == null || str.length() == 0) {
            this.f.clear();
            this.n = 0;
            f();
            return;
        }
        k5e k5eVar = new k5e();
        k5eVar.limit = 50;
        k5eVar.offset_id = i;
        byte b = this.r;
        if (b == 1) {
            k5eVar.filter = new uic();
        } else if (b == 3) {
            k5eVar.filter = new cjc();
        } else if (b == 4) {
            k5eVar.filter = new wic();
        }
        k5eVar.q = str;
        k5eVar.peer = eVar.getMessagesController().n1(j);
        if (j2 != 0) {
            long e = eVar.getUserConfig().e();
            int i2 = k5eVar.flags;
            if (j == e) {
                k5eVar.flags = i2 | 4;
                k5eVar.saved_peer_id = eVar.getMessagesController().n1(j2);
            } else {
                k5eVar.flags = i2 | 2;
                k5eVar.top_msg_id = (int) j2;
            }
        }
        if (k5eVar.peer == null) {
            return;
        }
        int i3 = this.n + 1;
        this.n = i3;
        this.s++;
        this.h = eVar.getConnectionsManager().sendRequest(k5eVar, new yg7(this, i, i3, str, (byte) 1), 2);
        eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
    }

    public final void G(String str, boolean z) {
        t8a t8aVar = this.e;
        if (t8aVar != null) {
            nm.r(t8aVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        nsa nsaVar = this.w;
        if (isEmpty) {
            if (this.d.isEmpty() && this.f.isEmpty() && this.s == 0) {
                return;
            }
            this.d.clear();
            this.f.clear();
            if (this.h != 0) {
                nsaVar.k1.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
                return;
            }
            return;
        }
        while (true) {
            lra[] lraVarArr = nsaVar.b0;
            if (i >= lraVarArr.length) {
                t8a t8aVar2 = new t8a((Object) this, (Object) str, (byte) 19);
                this.e = t8aVar2;
                nm.i3(t8aVar2, 300L);
                return;
            } else {
                lra lraVar = lraVarArr[i];
                if (lraVar.y == this.r) {
                    lraVar.r.e(true, z);
                }
                i++;
            }
        }
    }

    @Override // gh9
    public final int b() {
        int size = this.d.size();
        int size2 = this.f.size();
        return size2 != 0 ? size + size2 : size;
    }

    @Override // gh9
    public final int d(int i) {
        return 24;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        View view = ci9Var.a;
        nsa nsaVar = this.w;
        long j = nsaVar.c1;
        SparseArray[] sparseArrayArr = nsaVar.S0;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof cpa) {
                cpa cpaVar = (cpa) view;
                dc7 E = E(i);
                cpaVar.c(E, i != b() - 1);
                if (nsaVar.r1) {
                    cpaVar.b(sparseArrayArr[(dc7.E0(E.k) > j ? 1 : (dc7.E0(E.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E.j1()) >= 0, !nsaVar.U0);
                    return;
                } else {
                    cpaVar.b(false, !nsaVar.U0);
                    return;
                }
            }
            return;
        }
        if (b != 3) {
            if (b == 4 && (view instanceof yoa)) {
                yoa yoaVar = (yoa) view;
                dc7 E2 = E(i);
                yoaVar.f(E2, i != b() - 1);
                if (nsaVar.r1) {
                    yoaVar.e(sparseArrayArr[(dc7.E0(E2.k) > j ? 1 : (dc7.E0(E2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E2.j1()) >= 0, !nsaVar.U0);
                    return;
                } else {
                    yoaVar.e(false, !nsaVar.U0);
                    return;
                }
            }
            return;
        }
        if (view instanceof fpa) {
            fpa fpaVar = (fpa) view;
            dc7 E3 = E(i);
            fpaVar.H = i != b() - 1;
            fpaVar.e();
            fpaVar.f0 = E3;
            fpaVar.requestLayout();
            if (nsaVar.r1) {
                fpaVar.f(sparseArrayArr[(dc7.E0(E3.k) > j ? 1 : (dc7.E0(E3.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E3.j1()) >= 0, !nsaVar.U0);
            } else {
                fpaVar.f(false, !nsaVar.U0);
            }
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        FrameLayout ql4Var;
        nsa nsaVar = this.w;
        ule uleVar = nsaVar.u1;
        Context context = this.c;
        byte b = this.r;
        if (b == 1) {
            ql4Var = new cpa(0, uleVar, context);
        } else if (b == 4) {
            ql4Var = new ql4(this, context, uleVar, (byte) 2);
        } else {
            fpa fpaVar = new fpa(0, uleVar, context);
            fpaVar.setDelegate(nsaVar.J1);
            ql4Var = fpaVar;
        }
        ql4Var.setLayoutParams(new oh9(-1, -2));
        return new mg9(ql4Var);
    }
}
