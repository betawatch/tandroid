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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kpa extends be9 {
    public final Context c;
    public b4a e;
    public int n;
    public final byte r;
    public int s;
    public final /* synthetic */ oqa w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public kpa(oqa oqaVar, Context context, int i) {
        this.w = oqaVar;
        this.c = context;
        this.r = i;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return this.f.size() + this.d.size() != 0;
    }

    public final k97 E(int i) {
        return i < this.d.size() ? (k97) this.d.get(i) : (k97) this.f.get(i - this.d.size());
    }

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.y1;
        if (ai3.B(j)) {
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
        this.h = eVar.getConnectionsManager().sendRequest(tL_messages_search, new fe7(this, i, i3, str, (byte) 1), 2);
        eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
    }

    public final void G(String str, boolean z) {
        b4a b4aVar = this.e;
        if (b4aVar != null) {
            ul.r(b4aVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        oqa oqaVar = this.w;
        if (isEmpty) {
            if (this.d.isEmpty() && this.f.isEmpty() && this.s == 0) {
                return;
            }
            this.d.clear();
            this.f.clear();
            if (this.h != 0) {
                oqaVar.y1.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
                return;
            }
            return;
        }
        while (true) {
            jpa[] jpaVarArr = oqaVar.n0;
            if (i >= jpaVarArr.length) {
                b4a b4aVar2 = new b4a((Object) this, (Object) str, (byte) 22);
                this.e = b4aVar2;
                ul.f3(b4aVar2, 300L);
                return;
            } else {
                jpa jpaVar = jpaVarArr[i];
                if (jpaVar.F == this.r) {
                    jpaVar.w.e(true, z);
                }
                i++;
            }
        }
    }

    @Override // ie9
    public final int b() {
        int size = this.d.size();
        int size2 = this.f.size();
        return size2 != 0 ? size + size2 : size;
    }

    @Override // ie9
    public final int d(int i) {
        return 24;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        View view = ef9Var.a;
        oqa oqaVar = this.w;
        long j = oqaVar.m1;
        SparseArray[] sparseArrayArr = oqaVar.c1;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof hma) {
                hma hmaVar = (hma) view;
                k97 E = E(i);
                hmaVar.c(E, i != b() - 1);
                if (oqaVar.F1) {
                    hmaVar.b(sparseArrayArr[(k97.B0(E.k) > j ? 1 : (k97.B0(E.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E.f1()) >= 0, !oqaVar.e1);
                    return;
                } else {
                    hmaVar.b(false, !oqaVar.e1);
                    return;
                }
            }
            return;
        }
        if (b != 3) {
            if (b == 4 && (view instanceof cma)) {
                cma cmaVar = (cma) view;
                k97 E2 = E(i);
                cmaVar.f(E2, i != b() - 1);
                if (oqaVar.F1) {
                    cmaVar.e(sparseArrayArr[(k97.B0(E2.k) > j ? 1 : (k97.B0(E2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E2.f1()) >= 0, !oqaVar.e1);
                    return;
                } else {
                    cmaVar.e(false, !oqaVar.e1);
                    return;
                }
            }
            return;
        }
        if (view instanceof kma) {
            kma kmaVar = (kma) view;
            k97 E3 = E(i);
            kmaVar.E = i != b() - 1;
            kmaVar.e();
            kmaVar.c0 = E3;
            kmaVar.requestLayout();
            if (oqaVar.F1) {
                kmaVar.f(sparseArrayArr[(k97.B0(E3.k) > j ? 1 : (k97.B0(E3.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E3.f1()) >= 0, !oqaVar.e1);
            } else {
                kmaVar.f(false, !oqaVar.e1);
            }
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        FrameLayout ak4Var;
        oqa oqaVar = this.w;
        nvb nvbVar = oqaVar.I1;
        Context context = this.c;
        byte b = this.r;
        byte b2 = 1;
        if (b == 1) {
            ak4Var = new hma(0, nvbVar, context);
        } else if (b == 4) {
            ak4Var = new ak4(this, context, nvbVar, b2);
        } else {
            kma kmaVar = new kma(0, nvbVar, context);
            kmaVar.setDelegate(oqaVar.Y1);
            ak4Var = kmaVar;
        }
        ak4Var.setLayoutParams(new qe9(-1, -2));
        return new md9(ak4Var);
    }
}
