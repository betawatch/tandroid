// default package

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fga extends z79 {
    public final Context c;
    public iy9 e;
    public int n;
    public final byte r;
    public int s;
    public final /* synthetic */ yga w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public fga(yga ygaVar, Context context, int i) {
        this.w = ygaVar;
        this.c = context;
        this.r = i;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return this.f.size() + this.d.size() != 0;
    }

    public final n57 E(int i) {
        return i < this.d.size() ? (n57) this.d.get(i) : (n57) this.f.get(i - this.d.size());
    }

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.k1;
        if (pth.B(j)) {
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
        ree reeVar = new ree();
        reeVar.limit = 50;
        reeVar.offset_id = i;
        byte b = this.r;
        if (b == 1) {
            reeVar.filter = new khc();
        } else if (b == 3) {
            reeVar.filter = new shc();
        } else if (b == 4) {
            reeVar.filter = new mhc();
        }
        reeVar.q = str;
        reeVar.peer = eVar.getMessagesController().n1(j);
        if (j2 != 0) {
            if (j == eVar.getUserConfig().e()) {
                reeVar.saved_peer_id = eVar.getMessagesController().n1(j2);
            } else {
                reeVar.flags |= 2;
                reeVar.top_msg_id = (int) j2;
            }
        }
        if (reeVar.peer == null) {
            return;
        }
        int i2 = this.n + 1;
        this.n = i2;
        this.s++;
        this.h = eVar.getConnectionsManager().sendRequest(reeVar, new ha7(this, i, i2, str, (byte) 1), 2);
        eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
    }

    public final void G(String str, boolean z) {
        iy9 iy9Var = this.e;
        if (iy9Var != null) {
            pm.r(iy9Var);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        yga ygaVar = this.w;
        if (isEmpty) {
            if (this.d.isEmpty() && this.f.isEmpty() && this.s == 0) {
                return;
            }
            this.d.clear();
            this.f.clear();
            if (this.h != 0) {
                ygaVar.k1.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
                return;
            }
            return;
        }
        while (true) {
            ega[] egaVarArr = ygaVar.b0;
            if (i >= egaVarArr.length) {
                iy9 iy9Var2 = new iy9((Object) this, (Object) str, (byte) 19);
                this.e = iy9Var2;
                pm.i3(iy9Var2, 300L);
                return;
            } else {
                ega egaVar = egaVarArr[i];
                if (egaVar.y == this.r) {
                    egaVar.r.e(true, z);
                }
                i++;
            }
        }
    }

    @Override // d89
    public final int b() {
        int size = this.d.size();
        int size2 = this.f.size();
        return size2 != 0 ? size + size2 : size;
    }

    @Override // d89
    public final int d(int i) {
        return 24;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        View view = z89Var.a;
        yga ygaVar = this.w;
        long j = ygaVar.c1;
        SparseArray[] sparseArrayArr = ygaVar.S0;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof aea) {
                aea aeaVar = (aea) view;
                n57 E = E(i);
                aeaVar.c(E, i != b() - 1);
                if (ygaVar.r1) {
                    aeaVar.b(sparseArrayArr[(n57.E0(E.k) > j ? 1 : (n57.E0(E.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E.j1()) >= 0, !ygaVar.U0);
                    return;
                } else {
                    aeaVar.b(false, !ygaVar.U0);
                    return;
                }
            }
            return;
        }
        if (b != 3) {
            if (b == 4 && (view instanceof wda)) {
                wda wdaVar = (wda) view;
                n57 E2 = E(i);
                wdaVar.g(E2, i != b() - 1);
                if (ygaVar.r1) {
                    wdaVar.e(sparseArrayArr[(n57.E0(E2.k) > j ? 1 : (n57.E0(E2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E2.j1()) >= 0, !ygaVar.U0);
                    return;
                } else {
                    wdaVar.e(false, !ygaVar.U0);
                    return;
                }
            }
            return;
        }
        if (view instanceof dea) {
            dea deaVar = (dea) view;
            n57 E3 = E(i);
            deaVar.H = i != b() - 1;
            deaVar.e();
            deaVar.f0 = E3;
            deaVar.requestLayout();
            if (ygaVar.r1) {
                deaVar.f(sparseArrayArr[(n57.E0(E3.k) > j ? 1 : (n57.E0(E3.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E3.j1()) >= 0, !ygaVar.U0);
            } else {
                deaVar.f(false, !ygaVar.U0);
            }
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        FrameLayout kh4Var;
        yga ygaVar = this.w;
        ave aveVar = ygaVar.u1;
        Context context = this.c;
        byte b = this.r;
        if (b == 1) {
            kh4Var = new aea(0, aveVar, context);
        } else if (b == 4) {
            kh4Var = new kh4(this, context, aveVar, (byte) 2);
        } else {
            dea deaVar = new dea(0, aveVar, context);
            deaVar.setDelegate(ygaVar.J1);
            kh4Var = deaVar;
        }
        kh4Var.setLayoutParams(new l89(-1, -2));
        return new k79(kh4Var);
    }
}
