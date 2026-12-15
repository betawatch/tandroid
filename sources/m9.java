// default package

import android.content.Context;
import android.util.LongSparseArray;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class m9 extends wz0 implements a05 {
    public final zhc O1;
    public final LongSparseArray P1;
    public ArrayList Q1;
    public boolean R1;
    public kjc S1;
    public int T1;

    public m9(Context context) {
        super(context, null, false, false, 2, null);
        this.P1 = new LongSparseArray();
        this.Q1 = new ArrayList();
        int i = 0;
        int v0 = vxb.v0(null, vxb.U6, false);
        this.T1 = v0;
        o0(v0);
        c05.c(this.a).f.add(this);
        this.B1 = false;
        this.A1 = bm.M(12.0f);
        G();
        LinearLayout linearLayout = new LinearLayout(context);
        byte b = 1;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.O1 = zhc.j(-1, linearLayout);
        this.j1.setPadding(this.s0, bm.M(9.0f), this.s0, bm.M(9.0f));
        this.j1.setOverScrollMode(2);
        this.S1.O(false);
        ArrayList arrayList = c05.c(this.a).c;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            yz4 yz4Var = (yz4) obj;
            l9 l9Var = new l9(context, yz4Var);
            l9Var.a.setOnClickListener(new c0(this, context, yz4Var, b));
            linearLayout.addView(l9Var, x2f.o(-1, -2));
            this.P1.put(yz4Var.b, l9Var);
        }
        c(arrayList);
    }

    @Override // wz0
    public final zf9 B0(ag9 ag9Var) {
        kjc kjcVar = new kjc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 4), this.H0);
        this.S1 = kjcVar;
        kjcVar.r = false;
        return kjcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        ArrayList arrayList = this.Q1;
        if (arrayList == null) {
            return null;
        }
        return fi6.a0(null, null, 2131750369, Integer.valueOf(arrayList.size()));
    }

    @Override // a05
    public final void c(ArrayList arrayList) {
        this.Q1 = new ArrayList(arrayList);
        this.k1.setTitle(E0());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            yz4 yz4Var = (yz4) obj;
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = yz4Var.f;
            int i2 = tL_starGiftAuctionState != null ? tL_starGiftAuctionState.next_round_at : 0;
            l9 l9Var = (l9) this.P1.get(yz4Var.b);
            if (l9Var != null) {
                l9Var.b(this.R1);
                long max = Math.max(0, i2 - ConnectionsManager.getInstance(this.a).getCurrentTime());
                l9Var.a(max, this.R1);
                l9Var.f.a(max);
            }
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        c05.c(this.a).f.remove(this);
        super.dismiss();
    }

    @Override // vy0
    public final void i0() {
        this.R1 = true;
    }

    @Override // vy0
    public final void l0() {
        try {
            super.l0();
            int v0 = vxb.v0(null, vxb.U6, false);
            if (v0 != this.T1) {
                this.T1 = v0;
                o0(v0);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
