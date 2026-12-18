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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class iza extends an9 {
    public final Context c;
    public gka e;
    public int n;
    public final byte r;
    public int s;
    public final /* synthetic */ m0b w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public iza(m0b m0bVar, Context context, int i) {
        this.w = m0bVar;
        this.c = context;
        this.r = i;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return this.f.size() + this.d.size() != 0;
    }

    public final ug7 E(int i) {
        return i < this.d.size() ? (ug7) this.d.get(i) : (ug7) this.f.get(i - this.d.size());
    }

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.i1;
        if (gl3.B(j)) {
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
        this.h = eVar.getConnectionsManager().sendRequest(tL_messages_search, new ql7(this, i, i3, str, (byte) 1), 2);
        eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
    }

    public final void G(String str, boolean z) {
        gka gkaVar = this.e;
        if (gkaVar != null) {
            cm.r(gkaVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        m0b m0bVar = this.w;
        if (isEmpty) {
            if (this.d.isEmpty() && this.f.isEmpty() && this.s == 0) {
                return;
            }
            this.d.clear();
            this.f.clear();
            if (this.h != 0) {
                m0bVar.i1.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
                return;
            }
            return;
        }
        while (true) {
            hza[] hzaVarArr = m0bVar.b0;
            if (i >= hzaVarArr.length) {
                gka gkaVar2 = new gka((Object) this, (Object) str, (byte) 15);
                this.e = gkaVar2;
                cm.g3(gkaVar2, 300L);
                return;
            } else {
                hza hzaVar = hzaVarArr[i];
                if (hzaVar.y == this.r) {
                    hzaVar.r.e(true, z);
                }
                i++;
            }
        }
    }

    @Override // gn9
    public final int b() {
        int size = this.d.size();
        int size2 = this.f.size();
        return size2 != 0 ? size + size2 : size;
    }

    @Override // gn9
    public final int d(int i) {
        return 24;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        View view = co9Var.a;
        m0b m0bVar = this.w;
        long j = m0bVar.a1;
        SparseArray[] sparseArrayArr = m0bVar.Q0;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof jwa) {
                jwa jwaVar = (jwa) view;
                ug7 E = E(i);
                jwaVar.c(E, i != b() - 1);
                if (m0bVar.p1) {
                    jwaVar.b(sparseArrayArr[(ug7.B0(E.k) > j ? 1 : (ug7.B0(E.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E.f1()) >= 0, !m0bVar.S0);
                    return;
                } else {
                    jwaVar.b(false, !m0bVar.S0);
                    return;
                }
            }
            return;
        }
        if (b != 3) {
            if (b == 4 && (view instanceof fwa)) {
                fwa fwaVar = (fwa) view;
                ug7 E2 = E(i);
                fwaVar.f(E2, i != b() - 1);
                if (m0bVar.p1) {
                    fwaVar.e(sparseArrayArr[(ug7.B0(E2.k) > j ? 1 : (ug7.B0(E2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E2.f1()) >= 0, !m0bVar.S0);
                    return;
                } else {
                    fwaVar.e(false, !m0bVar.S0);
                    return;
                }
            }
            return;
        }
        if (view instanceof mwa) {
            mwa mwaVar = (mwa) view;
            ug7 E3 = E(i);
            mwaVar.H = i != b() - 1;
            mwaVar.e();
            mwaVar.f0 = E3;
            mwaVar.requestLayout();
            if (m0bVar.p1) {
                mwaVar.f(sparseArrayArr[(ug7.B0(E3.k) > j ? 1 : (ug7.B0(E3.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E3.f1()) >= 0, !m0bVar.S0);
            } else {
                mwaVar.f(false, !m0bVar.S0);
            }
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        FrameLayout jo4Var;
        m0b m0bVar = this.w;
        f6c f6cVar = m0bVar.s1;
        Context context = this.c;
        byte b = this.r;
        byte b2 = 1;
        if (b == 1) {
            jo4Var = new jwa(0, f6cVar, context);
        } else if (b == 4) {
            jo4Var = new jo4(this, context, f6cVar, b2);
        } else {
            mwa mwaVar = new mwa(0, f6cVar, context);
            mwaVar.setDelegate(m0bVar.H1);
            jo4Var = mwaVar;
        }
        jo4Var.setLayoutParams(new on9(-1, -2));
        return new lm9(jo4Var);
    }
}
