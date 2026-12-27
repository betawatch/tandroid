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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class p0b extends no9 {
    public final Context c;
    public tja e;
    public int n;
    public final byte r;
    public int s;
    public final /* synthetic */ s1b w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public p0b(s1b s1bVar, Context context, int i) {
        this.w = s1bVar;
        this.c = context;
        this.r = i;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return this.f.size() + this.d.size() != 0;
    }

    public final vh7 E(int i) {
        return i < this.d.size() ? (vh7) this.d.get(i) : (vh7) this.f.get(i - this.d.size());
    }

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.k1;
        if (dm3.B(j)) {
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
        pad padVar = new pad();
        padVar.limit = 50;
        padVar.offset_id = i;
        byte b = this.r;
        if (b == 1) {
            padVar.filter = new TLRPC.TL_inputMessagesFilterDocument();
        } else if (b == 3) {
            padVar.filter = new TLRPC.TL_inputMessagesFilterUrl();
        } else if (b == 4) {
            padVar.filter = new TLRPC.TL_inputMessagesFilterMusic();
        }
        padVar.q = str;
        padVar.peer = eVar.getMessagesController().n1(j);
        if (j2 != 0) {
            long e = eVar.getUserConfig().e();
            int i2 = padVar.flags;
            if (j == e) {
                padVar.flags = i2 | 4;
                padVar.saved_peer_id = eVar.getMessagesController().n1(j2);
            } else {
                padVar.flags = i2 | 2;
                padVar.top_msg_id = (int) j2;
            }
        }
        if (padVar.peer == null) {
            return;
        }
        int i3 = this.n + 1;
        this.n = i3;
        this.s++;
        this.h = eVar.getConnectionsManager().sendRequest(padVar, new wm7(this, i, i3, str, (byte) 1), 2);
        eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
    }

    public final void G(String str, boolean z) {
        tja tjaVar = this.e;
        if (tjaVar != null) {
            an.r(tjaVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        s1b s1bVar = this.w;
        if (isEmpty) {
            if (this.d.isEmpty() && this.f.isEmpty() && this.s == 0) {
                return;
            }
            this.d.clear();
            this.f.clear();
            if (this.h != 0) {
                s1bVar.k1.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
                return;
            }
            return;
        }
        while (true) {
            o0b[] o0bVarArr = s1bVar.b0;
            if (i >= o0bVarArr.length) {
                tja tjaVar2 = new tja((Object) this, (Object) str, (byte) 17);
                this.e = tjaVar2;
                an.i3(tjaVar2, 300L);
                return;
            } else {
                o0b o0bVar = o0bVarArr[i];
                if (o0bVar.y == this.r) {
                    o0bVar.r.e(true, z);
                }
                i++;
            }
        }
    }

    @Override // to9
    public final int b() {
        int size = this.d.size();
        int size2 = this.f.size();
        return size2 != 0 ? size + size2 : size;
    }

    @Override // to9
    public final int d(int i) {
        return 24;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        View view = pp9Var.a;
        s1b s1bVar = this.w;
        long j = s1bVar.c1;
        SparseArray[] sparseArrayArr = s1bVar.S0;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof rxa) {
                rxa rxaVar = (rxa) view;
                vh7 E = E(i);
                rxaVar.c(E, i != b() - 1);
                if (s1bVar.r1) {
                    rxaVar.b(sparseArrayArr[(vh7.E0(E.k) > j ? 1 : (vh7.E0(E.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E.i1()) >= 0, !s1bVar.U0);
                    return;
                } else {
                    rxaVar.b(false, !s1bVar.U0);
                    return;
                }
            }
            return;
        }
        if (b != 3) {
            if (b == 4 && (view instanceof nxa)) {
                nxa nxaVar = (nxa) view;
                vh7 E2 = E(i);
                nxaVar.f(E2, i != b() - 1);
                if (s1bVar.r1) {
                    nxaVar.e(sparseArrayArr[(vh7.E0(E2.k) > j ? 1 : (vh7.E0(E2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E2.i1()) >= 0, !s1bVar.U0);
                    return;
                } else {
                    nxaVar.e(false, !s1bVar.U0);
                    return;
                }
            }
            return;
        }
        if (view instanceof uxa) {
            uxa uxaVar = (uxa) view;
            vh7 E3 = E(i);
            uxaVar.H = i != b() - 1;
            uxaVar.e();
            uxaVar.f0 = E3;
            uxaVar.requestLayout();
            if (s1bVar.r1) {
                uxaVar.f(sparseArrayArr[(vh7.E0(E3.k) > j ? 1 : (vh7.E0(E3.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E3.i1()) >= 0, !s1bVar.U0);
            } else {
                uxaVar.f(false, !s1bVar.U0);
            }
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        FrameLayout ip4Var;
        s1b s1bVar = this.w;
        krd krdVar = s1bVar.u1;
        Context context = this.c;
        byte b = this.r;
        byte b2 = 1;
        if (b == 1) {
            ip4Var = new rxa(0, krdVar, context);
        } else if (b == 4) {
            ip4Var = new ip4(this, context, krdVar, b2);
        } else {
            uxa uxaVar = new uxa(0, krdVar, context);
            uxaVar.setDelegate(s1bVar.J1);
            ip4Var = uxaVar;
        }
        ip4Var.setLayoutParams(new bp9(-1, -2));
        return new yn9(ip4Var);
    }
}
