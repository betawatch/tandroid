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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gqa extends gf9 {
    public final Context c;
    public fqa e;
    public int n;
    public final byte r;
    public int s;
    public final /* synthetic */ kra w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public gqa(kra kraVar, Context context, int i) {
        this.w = kraVar;
        this.c = context;
        this.r = i;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return this.f.size() + this.d.size() != 0;
    }

    public final pa7 E(int i) {
        return i < this.d.size() ? (pa7) this.d.get(i) : (pa7) this.f.get(i - this.d.size());
    }

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.y1;
        if (gi3.B(j)) {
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
        this.h = eVar.getConnectionsManager().sendRequest(tL_messages_search, new kf7(this, i, i3, str, (byte) 1), 2);
        eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
    }

    public final void G(String str, boolean z) {
        fqa fqaVar = this.e;
        if (fqaVar != null) {
            bm.r(fqaVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        byte b = 0;
        kra kraVar = this.w;
        if (isEmpty) {
            if (this.d.isEmpty() && this.f.isEmpty() && this.s == 0) {
                return;
            }
            this.d.clear();
            this.f.clear();
            if (this.h != 0) {
                kraVar.y1.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
                return;
            }
            return;
        }
        int i = 0;
        while (true) {
            eqa[] eqaVarArr = kraVar.n0;
            if (i >= eqaVarArr.length) {
                fqa fqaVar2 = new fqa(this, str, b);
                this.e = fqaVar2;
                bm.g3(fqaVar2, 300L);
                return;
            } else {
                eqa eqaVar = eqaVarArr[i];
                if (eqaVar.F == this.r) {
                    eqaVar.w.e(true, z);
                }
                i++;
            }
        }
    }

    @Override // mf9
    public final int b() {
        int size = this.d.size();
        int size2 = this.f.size();
        return size2 != 0 ? size + size2 : size;
    }

    @Override // mf9
    public final int d(int i) {
        return 24;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        View view = ig9Var.a;
        kra kraVar = this.w;
        long j = kraVar.m1;
        SparseArray[] sparseArrayArr = kraVar.c1;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof dna) {
                dna dnaVar = (dna) view;
                pa7 E = E(i);
                dnaVar.c(E, i != b() - 1);
                if (kraVar.F1) {
                    dnaVar.b(sparseArrayArr[(pa7.B0(E.k) > j ? 1 : (pa7.B0(E.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E.f1()) >= 0, !kraVar.e1);
                    return;
                } else {
                    dnaVar.b(false, !kraVar.e1);
                    return;
                }
            }
            return;
        }
        if (b != 3) {
            if (b == 4 && (view instanceof yma)) {
                yma ymaVar = (yma) view;
                pa7 E2 = E(i);
                ymaVar.f(E2, i != b() - 1);
                if (kraVar.F1) {
                    ymaVar.e(sparseArrayArr[(pa7.B0(E2.k) > j ? 1 : (pa7.B0(E2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E2.f1()) >= 0, !kraVar.e1);
                    return;
                } else {
                    ymaVar.e(false, !kraVar.e1);
                    return;
                }
            }
            return;
        }
        if (view instanceof gna) {
            gna gnaVar = (gna) view;
            pa7 E3 = E(i);
            gnaVar.E = i != b() - 1;
            gnaVar.e();
            gnaVar.c0 = E3;
            gnaVar.requestLayout();
            if (kraVar.F1) {
                gnaVar.f(sparseArrayArr[(pa7.B0(E3.k) > j ? 1 : (pa7.B0(E3.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E3.f1()) >= 0, !kraVar.e1);
            } else {
                gnaVar.f(false, !kraVar.e1);
            }
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        FrameLayout ek4Var;
        kra kraVar = this.w;
        iwb iwbVar = kraVar.I1;
        Context context = this.c;
        byte b = this.r;
        byte b2 = 1;
        if (b == 1) {
            ek4Var = new dna(0, iwbVar, context);
        } else if (b == 4) {
            ek4Var = new ek4(this, context, iwbVar, b2);
        } else {
            gna gnaVar = new gna(0, iwbVar, context);
            gnaVar.setDelegate(kraVar.Y1);
            ek4Var = gnaVar;
        }
        ek4Var.setLayoutParams(new uf9(-1, -2));
        return new re9(ek4Var);
    }
}
