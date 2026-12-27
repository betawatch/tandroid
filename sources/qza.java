// default package

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qza extends on9 {
    public final Context c;
    public oma e;
    public int n;
    public final byte r;
    public int s;
    public final /* synthetic */ t0b w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public qza(t0b t0bVar, Context context, int i) {
        this.w = t0bVar;
        this.c = context;
        this.r = i;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return this.f.size() + this.d.size() != 0;
    }

    public final hh7 E(int i) {
        return i < this.d.size() ? (hh7) this.d.get(i) : (hh7) this.f.get(i - this.d.size());
    }

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.k1;
        if (cm3.B(j)) {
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
        f9d f9dVar = new f9d();
        f9dVar.limit = 50;
        f9dVar.offset_id = i;
        byte b = this.r;
        if (b == 1) {
            f9dVar.filter = new TLRPC.TL_inputMessagesFilterDocument();
        } else if (b == 3) {
            f9dVar.filter = new TLRPC.TL_inputMessagesFilterUrl();
        } else if (b == 4) {
            f9dVar.filter = new TLRPC.TL_inputMessagesFilterMusic();
        }
        f9dVar.q = str;
        f9dVar.peer = eVar.getMessagesController().n1(j);
        if (j2 != 0) {
            long e = eVar.getUserConfig().e();
            int i2 = f9dVar.flags;
            if (j == e) {
                f9dVar.flags = i2 | 4;
                f9dVar.saved_peer_id = eVar.getMessagesController().n1(j2);
            } else {
                f9dVar.flags = i2 | 2;
                f9dVar.top_msg_id = (int) j2;
            }
        }
        if (f9dVar.peer == null) {
            return;
        }
        int i3 = this.n + 1;
        this.n = i3;
        this.s++;
        this.h = eVar.getConnectionsManager().sendRequest(f9dVar, new hm7(this, i, i3, str, (byte) 1), 2);
        eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
    }

    public final void G(String str, boolean z) {
        oma omaVar = this.e;
        if (omaVar != null) {
            an.r(omaVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        t0b t0bVar = this.w;
        if (isEmpty) {
            if (this.d.isEmpty() && this.f.isEmpty() && this.s == 0) {
                return;
            }
            this.d.clear();
            this.f.clear();
            if (this.h != 0) {
                t0bVar.k1.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
                return;
            }
            return;
        }
        while (true) {
            pza[] pzaVarArr = t0bVar.b0;
            if (i >= pzaVarArr.length) {
                oma omaVar2 = new oma((Object) this, (Object) str, (byte) 14);
                this.e = omaVar2;
                an.i3(omaVar2, 300L);
                return;
            } else {
                pza pzaVar = pzaVarArr[i];
                if (pzaVar.y == this.r) {
                    pzaVar.r.e(true, z);
                }
                i++;
            }
        }
    }

    @Override // un9
    public final int b() {
        int size = this.d.size();
        int size2 = this.f.size();
        return size2 != 0 ? size + size2 : size;
    }

    @Override // un9
    public final int d(int i) {
        return 24;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        View view = qo9Var.a;
        t0b t0bVar = this.w;
        long j = t0bVar.c1;
        SparseArray[] sparseArrayArr = t0bVar.S0;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof rwa) {
                rwa rwaVar = (rwa) view;
                hh7 E = E(i);
                rwaVar.c(E, i != b() - 1);
                if (t0bVar.r1) {
                    rwaVar.b(sparseArrayArr[(hh7.E0(E.k) > j ? 1 : (hh7.E0(E.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E.i1()) >= 0, !t0bVar.U0);
                    return;
                } else {
                    rwaVar.b(false, !t0bVar.U0);
                    return;
                }
            }
            return;
        }
        if (b != 3) {
            if (b == 4 && (view instanceof nwa)) {
                nwa nwaVar = (nwa) view;
                hh7 E2 = E(i);
                nwaVar.f(E2, i != b() - 1);
                if (t0bVar.r1) {
                    nwaVar.e(sparseArrayArr[(hh7.E0(E2.k) > j ? 1 : (hh7.E0(E2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E2.i1()) >= 0, !t0bVar.U0);
                    return;
                } else {
                    nwaVar.e(false, !t0bVar.U0);
                    return;
                }
            }
            return;
        }
        if (view instanceof uwa) {
            uwa uwaVar = (uwa) view;
            hh7 E3 = E(i);
            uwaVar.H = i != b() - 1;
            uwaVar.e();
            uwaVar.f0 = E3;
            uwaVar.requestLayout();
            if (t0bVar.r1) {
                uwaVar.f(sparseArrayArr[(hh7.E0(E3.k) > j ? 1 : (hh7.E0(E3.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E3.i1()) >= 0, !t0bVar.U0);
            } else {
                uwaVar.f(false, !t0bVar.U0);
            }
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        FrameLayout hp4Var;
        t0b t0bVar = this.w;
        bqd bqdVar = t0bVar.u1;
        Context context = this.c;
        byte b = this.r;
        byte b2 = 1;
        if (b == 1) {
            hp4Var = new rwa(0, bqdVar, context);
        } else if (b == 4) {
            hp4Var = new hp4(this, context, bqdVar, b2);
        } else {
            uwa uwaVar = new uwa(0, bqdVar, context);
            uwaVar.setDelegate(t0bVar.J1);
            hp4Var = uwaVar;
        }
        hp4Var.setLayoutParams(new co9(-1, -2));
        return new zm9(hp4Var);
    }
}
