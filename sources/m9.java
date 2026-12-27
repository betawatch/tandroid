// default package

import android.content.Context;
import android.util.LongSparseArray;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class m9 extends e11 implements e55 {
    public final zae R1;
    public final LongSparseArray S1;
    public ArrayList T1;
    public boolean U1;
    public kce V1;
    public int W1;

    public m9(Context context) {
        super(context, null, false, false, 2, null);
        this.S1 = new LongSparseArray();
        this.T1 = new ArrayList();
        int i = 0;
        int v0 = fqd.v0(null, fqd.U6, false);
        this.W1 = v0;
        p0(v0);
        g55.c(this.a).f.add(this);
        this.E1 = false;
        this.D1 = an.M(12.0f);
        D();
        LinearLayout linearLayout = new LinearLayout(context);
        byte b = 1;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.R1 = zae.j(-1, linearLayout);
        this.m1.setPadding(this.v0, an.M(9.0f), this.v0, an.M(9.0f));
        this.m1.setOverScrollMode(2);
        this.V1.O(false);
        ArrayList arrayList = g55.c(this.a).c;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            c55 c55Var = (c55) obj;
            l9 l9Var = new l9(context, c55Var);
            l9Var.a.setOnClickListener(new b0(this, context, c55Var, b));
            linearLayout.addView(l9Var, hyg.o(-1, -2));
            this.S1.put(c55Var.b, l9Var);
        }
        c(arrayList);
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(this.m1, getContext(), this.a, 0, true, new d(this, (byte) 4), this.K0);
        this.V1 = kceVar;
        kceVar.r = false;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        ArrayList arrayList = this.T1;
        if (arrayList == null) {
            return null;
        }
        return oo6.a0(null, null, 2131750298, Integer.valueOf(arrayList.size()));
    }

    @Override // e55
    public final void c(ArrayList arrayList) {
        this.T1 = new ArrayList(arrayList);
        this.n1.setTitle(F0());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            c55 c55Var = (c55) obj;
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = c55Var.f;
            int i2 = tL_starGiftAuctionState != null ? tL_starGiftAuctionState.next_round_at : 0;
            l9 l9Var = (l9) this.S1.get(c55Var.b);
            if (l9Var != null) {
                l9Var.b(this.U1);
                long max = Math.max(0, i2 - ConnectionsManager.getInstance(this.a).getCurrentTime());
                l9Var.a(max, this.U1);
                l9Var.f.a(max);
            }
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        g55.c(this.a).f.remove(this);
        super.dismiss();
    }

    @Override // d01
    public final void j0() {
        this.U1 = true;
    }

    @Override // d01
    public final void m0() {
        try {
            super.m0();
            int v0 = fqd.v0(null, fqd.U6, false);
            if (v0 != this.W1) {
                this.W1 = v0;
                p0(v0);
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
