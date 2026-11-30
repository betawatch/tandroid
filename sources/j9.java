// default package

import android.content.Context;
import android.util.LongSparseArray;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class j9 extends oy0 implements jw4 {
    public final tac S1;
    public final LongSparseArray T1;
    public ArrayList U1;
    public boolean V1;
    public ccc W1;
    public int X1;

    public j9(Context context) {
        super(context, null, false, false, 2, null);
        this.T1 = new LongSparseArray();
        this.U1 = new ArrayList();
        int i = 0;
        int w0 = pqb.w0(null, pqb.a7, false);
        this.X1 = w0;
        s0(w0);
        lw4.c(this.a).f.add(this);
        this.F1 = false;
        this.E1 = gl.M(12.0f);
        J();
        LinearLayout linearLayout = new LinearLayout(context);
        byte b = 1;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.S1 = tac.j(-1, linearLayout);
        this.n1.setPadding(this.u0, gl.M(9.0f), this.u0, gl.M(9.0f));
        this.n1.setOverScrollMode(2);
        this.W1.O(false);
        ArrayList arrayList = lw4.c(this.a).c;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hw4 hw4Var = (hw4) obj;
            i9 i9Var = new i9(context, hw4Var);
            i9Var.a.setOnClickListener(new c0(this, context, hw4Var, b));
            linearLayout.addView(i9Var, que.o(-1, -2));
            this.T1.put(hw4Var.b, i9Var);
        }
        c(arrayList);
    }

    @Override // oy0
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(this.n1, getContext(), this.a, 0, true, new c(this, (byte) 4), this.J0);
        this.W1 = cccVar;
        cccVar.r = false;
        return cccVar;
    }

    @Override // oy0
    public final CharSequence K0() {
        ArrayList arrayList = this.U1;
        if (arrayList == null) {
            return null;
        }
        return sc6.a0(null, null, 2131750371, Integer.valueOf(arrayList.size()));
    }

    @Override // jw4
    public final void c(ArrayList arrayList) {
        this.U1 = new ArrayList(arrayList);
        this.o1.setTitle(K0());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hw4 hw4Var = (hw4) obj;
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = hw4Var.f;
            int i2 = tL_starGiftAuctionState != null ? tL_starGiftAuctionState.next_round_at : 0;
            i9 i9Var = (i9) this.T1.get(hw4Var.b);
            if (i9Var != null) {
                i9Var.b(this.V1);
                long max = Math.max(0, i2 - ConnectionsManager.getInstance(this.a).getCurrentTime());
                i9Var.a(max, this.V1);
                i9Var.f.a(max);
            }
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        lw4.c(this.a).f.remove(this);
        super.dismiss();
    }

    @Override // nx0
    public final void p0() {
        try {
            super.p0();
            int w0 = pqb.w0(null, pqb.a7, false);
            if (w0 != this.X1) {
                this.X1 = w0;
                s0(w0);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // nx0
    public final void x() {
        this.V1 = true;
    }
}
