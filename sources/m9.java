// default package

import android.content.Context;
import android.util.LongSparseArray;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m9 extends nz0 implements vw4 {
    public final zef R1;
    public final LongSparseArray S1;
    public ArrayList T1;
    public boolean U1;
    public jgf V1;
    public int W1;

    public m9(Context context) {
        super(context, null, false, false, 2, null);
        this.S1 = new LongSparseArray();
        this.T1 = new ArrayList();
        int i = 0;
        int v0 = eve.v0(null, eve.U6, false);
        this.W1 = v0;
        p0(v0);
        xw4.c(this.a).f.add(this);
        this.E1 = false;
        this.D1 = pm.M(12.0f);
        D();
        LinearLayout linearLayout = new LinearLayout(context);
        byte b = 1;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.R1 = zef.j(-1, linearLayout);
        this.m1.setPadding(this.v0, pm.M(9.0f), this.v0, pm.M(9.0f));
        this.m1.setOverScrollMode(2);
        this.V1.O(false);
        ArrayList arrayList = xw4.c(this.a).c;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            tw4 tw4Var = (tw4) obj;
            l9 l9Var = new l9(context, tw4Var);
            l9Var.a.setOnClickListener(new b0(this, context, tw4Var, b));
            linearLayout.addView(l9Var, f2i.o(-1, -2));
            this.S1.put(tw4Var.b, l9Var);
        }
        c(arrayList);
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(this.m1, getContext(), this.a, 0, true, new d(this, (byte) 4), this.K0);
        this.V1 = jgfVar;
        jgfVar.r = false;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        ArrayList arrayList = this.T1;
        if (arrayList == null) {
            return null;
        }
        return md6.a0(null, null, 2131750298, Integer.valueOf(arrayList.size()));
    }

    @Override // vw4
    public final void c(ArrayList arrayList) {
        this.T1 = new ArrayList(arrayList);
        this.n1.setTitle(F0());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            tw4 tw4Var = (tw4) obj;
            cxc cxcVar = tw4Var.f;
            int i2 = cxcVar != null ? cxcVar.next_round_at : 0;
            l9 l9Var = (l9) this.S1.get(tw4Var.b);
            if (l9Var != null) {
                l9Var.b(this.U1);
                long max = Math.max(0, i2 - ConnectionsManager.getInstance(this.a).getCurrentTime());
                l9Var.a(max, this.U1);
                l9Var.f.a(max);
            }
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        xw4.c(this.a).f.remove(this);
        super.dismiss();
    }

    @Override // ny0
    public final void j0() {
        this.U1 = true;
    }

    @Override // ny0
    public final void m0() {
        try {
            super.m0();
            int v0 = eve.v0(null, eve.U6, false);
            if (v0 != this.W1) {
                this.W1 = v0;
                p0(v0);
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
