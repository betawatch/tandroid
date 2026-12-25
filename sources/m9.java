// default package

import android.content.Context;
import android.util.LongSparseArray;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class m9 extends j11 implements i55 {
    public final yrc R1;
    public final LongSparseArray S1;
    public ArrayList T1;
    public boolean U1;
    public jtc V1;
    public int W1;

    public m9(Context context) {
        super(context, null, false, false, 2, null);
        this.S1 = new LongSparseArray();
        this.T1 = new ArrayList();
        int i = 0;
        int v0 = d7c.v0(null, d7c.U6, false);
        this.W1 = v0;
        o0(v0);
        k55.c(this.a).f.add(this);
        this.E1 = false;
        this.D1 = cn.M(12.0f);
        E();
        LinearLayout linearLayout = new LinearLayout(context);
        byte b = 1;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.R1 = yrc.j(-1, linearLayout);
        this.m1.setPadding(this.v0, cn.M(9.0f), this.v0, cn.M(9.0f));
        this.m1.setOverScrollMode(2);
        this.V1.O(false);
        ArrayList arrayList = k55.c(this.a).c;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            g55 g55Var = (g55) obj;
            l9 l9Var = new l9(context, g55Var);
            l9Var.a.setOnClickListener(new b0(this, context, g55Var, b));
            linearLayout.addView(l9Var, eff.o(-1, -2));
            this.S1.put(g55Var.b, l9Var);
        }
        c(arrayList);
    }

    @Override // j11
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(this.m1, getContext(), this.a, 0, true, new c(this, (byte) 4), this.K0);
        this.V1 = jtcVar;
        jtcVar.r = false;
        return jtcVar;
    }

    @Override // j11
    public final CharSequence F0() {
        ArrayList arrayList = this.T1;
        if (arrayList == null) {
            return null;
        }
        return uo6.a0(null, null, 2131750298, Integer.valueOf(arrayList.size()));
    }

    @Override // i55
    public final void c(ArrayList arrayList) {
        this.T1 = new ArrayList(arrayList);
        this.n1.setTitle(F0());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            g55 g55Var = (g55) obj;
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = g55Var.f;
            int i2 = tL_starGiftAuctionState != null ? tL_starGiftAuctionState.next_round_at : 0;
            l9 l9Var = (l9) this.S1.get(g55Var.b);
            if (l9Var != null) {
                l9Var.b(this.U1);
                long max = Math.max(0, i2 - ConnectionsManager.getInstance(this.a).getCurrentTime());
                l9Var.a(max, this.U1);
                l9Var.f.a(max);
            }
        }
    }

    @Override // h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        k55.c(this.a).f.remove(this);
        super.dismiss();
    }

    @Override // h01
    public final void i0() {
        this.U1 = true;
    }

    @Override // h01
    public final void l0() {
        try {
            super.l0();
            int v0 = d7c.v0(null, d7c.U6, false);
            if (v0 != this.W1) {
                this.W1 = v0;
                o0(v0);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
