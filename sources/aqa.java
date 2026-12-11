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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class aqa extends xe9 {
    public final Context c;
    public zpa e;
    public int n;
    public final byte r;
    public int s;
    public final /* synthetic */ era w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public aqa(era eraVar, Context context, int i) {
        this.w = eraVar;
        this.c = context;
        this.r = i;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return this.f.size() + this.d.size() != 0;
    }

    public final ca7 E(int i) {
        return i < this.d.size() ? (ca7) this.d.get(i) : (ca7) this.f.get(i - this.d.size());
    }

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.y1;
        if (fi3.B(j)) {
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
        this.h = eVar.getConnectionsManager().sendRequest(tL_messages_search, new ye7(this, i, i3, str, (byte) 1), 2);
        eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
    }

    public final void G(String str, boolean z) {
        zpa zpaVar = this.e;
        if (zpaVar != null) {
            am.r(zpaVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        byte b = 0;
        era eraVar = this.w;
        if (isEmpty) {
            if (this.d.isEmpty() && this.f.isEmpty() && this.s == 0) {
                return;
            }
            this.d.clear();
            this.f.clear();
            if (this.h != 0) {
                eraVar.y1.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
                return;
            }
            return;
        }
        int i = 0;
        while (true) {
            ypa[] ypaVarArr = eraVar.n0;
            if (i >= ypaVarArr.length) {
                zpa zpaVar2 = new zpa(this, str, b);
                this.e = zpaVar2;
                am.g3(zpaVar2, 300L);
                return;
            } else {
                ypa ypaVar = ypaVarArr[i];
                if (ypaVar.F == this.r) {
                    ypaVar.w.e(true, z);
                }
                i++;
            }
        }
    }

    @Override // df9
    public final int b() {
        int size = this.d.size();
        int size2 = this.f.size();
        return size2 != 0 ? size + size2 : size;
    }

    @Override // df9
    public final int d(int i) {
        return 24;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        View view = zf9Var.a;
        era eraVar = this.w;
        long j = eraVar.m1;
        SparseArray[] sparseArrayArr = eraVar.c1;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof wma) {
                wma wmaVar = (wma) view;
                ca7 E = E(i);
                wmaVar.c(E, i != b() - 1);
                if (eraVar.F1) {
                    wmaVar.b(sparseArrayArr[(ca7.B0(E.k) > j ? 1 : (ca7.B0(E.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E.f1()) >= 0, !eraVar.e1);
                    return;
                } else {
                    wmaVar.b(false, !eraVar.e1);
                    return;
                }
            }
            return;
        }
        if (b != 3) {
            if (b == 4 && (view instanceof rma)) {
                rma rmaVar = (rma) view;
                ca7 E2 = E(i);
                rmaVar.f(E2, i != b() - 1);
                if (eraVar.F1) {
                    rmaVar.e(sparseArrayArr[(ca7.B0(E2.k) > j ? 1 : (ca7.B0(E2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E2.f1()) >= 0, !eraVar.e1);
                    return;
                } else {
                    rmaVar.e(false, !eraVar.e1);
                    return;
                }
            }
            return;
        }
        if (view instanceof zma) {
            zma zmaVar = (zma) view;
            ca7 E3 = E(i);
            zmaVar.E = i != b() - 1;
            zmaVar.e();
            zmaVar.c0 = E3;
            zmaVar.requestLayout();
            if (eraVar.F1) {
                zmaVar.f(sparseArrayArr[(ca7.B0(E3.k) > j ? 1 : (ca7.B0(E3.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E3.f1()) >= 0, !eraVar.e1);
            } else {
                zmaVar.f(false, !eraVar.e1);
            }
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        FrameLayout ek4Var;
        era eraVar = this.w;
        ewb ewbVar = eraVar.I1;
        Context context = this.c;
        byte b = this.r;
        byte b2 = 1;
        if (b == 1) {
            ek4Var = new wma(0, ewbVar, context);
        } else if (b == 4) {
            ek4Var = new ek4(this, context, ewbVar, b2);
        } else {
            zma zmaVar = new zma(0, ewbVar, context);
            zmaVar.setDelegate(eraVar.Y1);
            ek4Var = zmaVar;
        }
        ek4Var.setLayoutParams(new lf9(-1, -2));
        return new ie9(ek4Var);
    }
}
