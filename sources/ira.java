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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ira extends zf9 {
    public final Context c;
    public hra e;
    public int n;
    public final byte r;
    public int s;
    public final /* synthetic */ nsa w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public ira(nsa nsaVar, Context context, int i) {
        this.w = nsaVar;
        this.c = context;
        this.r = i;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return this.f.size() + this.d.size() != 0;
    }

    public final xa7 E(int i) {
        return i < this.d.size() ? (xa7) this.d.get(i) : (xa7) this.f.get(i - this.d.size());
    }

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.y1;
        if (ri3.B(j)) {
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
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        tL_messages_search.limit = 50;
        tL_messages_search.offset_id = i;
        byte b = this.r;
        if (b == 1) {
            tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterDocument();
        } else if (b == 3) {
            tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterUrl();
        } else if (b == 4) {
            tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterMusic();
        }
        tL_messages_search.q = str;
        tL_messages_search.peer = eVar.getMessagesController().j1(j);
        if (j2 != 0) {
            long e = eVar.getUserConfig().e();
            int i2 = tL_messages_search.flags;
            if (j == e) {
                tL_messages_search.flags = i2 | 4;
                tL_messages_search.saved_peer_id = eVar.getMessagesController().j1(j2);
            } else {
                tL_messages_search.flags = i2 | 2;
                tL_messages_search.top_msg_id = (int) j2;
            }
        }
        if (tL_messages_search.peer == null) {
            return;
        }
        int i3 = this.n + 1;
        this.n = i3;
        this.s++;
        this.h = eVar.getConnectionsManager().sendRequest(tL_messages_search, new vf7(this, i, i3, str, (byte) 1), 2);
        eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
    }

    public final void G(String str, boolean z) {
        hra hraVar = this.e;
        if (hraVar != null) {
            bm.r(hraVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        nsa nsaVar = this.w;
        if (isEmpty) {
            if (this.d.isEmpty() && this.f.isEmpty() && this.s == 0) {
                return;
            }
            this.d.clear();
            this.f.clear();
            if (this.h != 0) {
                nsaVar.y1.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
                return;
            }
            return;
        }
        int i = 0;
        while (true) {
            gra[] graVarArr = nsaVar.n0;
            if (i >= graVarArr.length) {
                hra hraVar2 = new hra(this, str, (byte) 0);
                this.e = hraVar2;
                bm.g3(hraVar2, 300L);
                return;
            } else {
                gra graVar = graVarArr[i];
                if (graVar.F == this.r) {
                    graVar.w.e(true, z);
                }
                i++;
            }
        }
    }

    @Override // fg9
    public final int b() {
        int size = this.d.size();
        int size2 = this.f.size();
        return size2 != 0 ? size + size2 : size;
    }

    @Override // fg9
    public final int d(int i) {
        return 24;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        View view = bh9Var.a;
        nsa nsaVar = this.w;
        long j = nsaVar.m1;
        SparseArray[] sparseArrayArr = nsaVar.c1;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof foa) {
                foa foaVar = (foa) view;
                xa7 E = E(i);
                foaVar.c(E, i != b() - 1);
                if (nsaVar.F1) {
                    foaVar.b(sparseArrayArr[(xa7.B0(E.k) > j ? 1 : (xa7.B0(E.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E.f1()) >= 0, !nsaVar.e1);
                    return;
                } else {
                    foaVar.b(false, !nsaVar.e1);
                    return;
                }
            }
            return;
        }
        if (b != 3) {
            if (b == 4 && (view instanceof boa)) {
                boa boaVar = (boa) view;
                xa7 E2 = E(i);
                boaVar.f(E2, i != b() - 1);
                if (nsaVar.F1) {
                    boaVar.e(sparseArrayArr[(xa7.B0(E2.k) > j ? 1 : (xa7.B0(E2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E2.f1()) >= 0, !nsaVar.e1);
                    return;
                } else {
                    boaVar.e(false, !nsaVar.e1);
                    return;
                }
            }
            return;
        }
        if (view instanceof ioa) {
            ioa ioaVar = (ioa) view;
            xa7 E3 = E(i);
            ioaVar.E = i != b() - 1;
            ioaVar.e();
            ioaVar.c0 = E3;
            ioaVar.requestLayout();
            if (nsaVar.F1) {
                ioaVar.f(sparseArrayArr[(xa7.B0(E3.k) > j ? 1 : (xa7.B0(E3.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E3.f1()) >= 0, !nsaVar.e1);
            } else {
                ioaVar.f(false, !nsaVar.e1);
            }
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        FrameLayout qk4Var;
        nsa nsaVar = this.w;
        rxb rxbVar = nsaVar.I1;
        Context context = this.c;
        byte b = this.r;
        byte b2 = 1;
        if (b == 1) {
            qk4Var = new foa(0, rxbVar, context);
        } else if (b == 4) {
            qk4Var = new qk4(this, context, rxbVar, b2);
        } else {
            ioa ioaVar = new ioa(0, rxbVar, context);
            ioaVar.setDelegate(nsaVar.Y1);
            qk4Var = ioaVar;
        }
        qk4Var.setLayoutParams(new ng9(-1, -2));
        return new kf9(qk4Var);
    }
}
