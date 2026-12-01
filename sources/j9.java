// default package

import android.content.Context;
import android.util.LongSparseArray;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class j9 extends zy0 implements by4 {
    public final fdc O1;
    public final LongSparseArray P1;
    public ArrayList Q1;
    public boolean R1;
    public oec S1;
    public int T1;

    public j9(Context context) {
        super(context, null, false, false, 2, null);
        this.P1 = new LongSparseArray();
        this.Q1 = new ArrayList();
        int i = 0;
        int w0 = ctb.w0(null, ctb.a7, false);
        this.T1 = w0;
        o0(w0);
        dy4.c(this.a).f.add(this);
        this.B1 = false;
        this.A1 = gl.M(12.0f);
        G();
        LinearLayout linearLayout = new LinearLayout(context);
        byte b = 1;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.O1 = fdc.j(-1, linearLayout);
        this.j1.setPadding(this.s0, gl.M(9.0f), this.s0, gl.M(9.0f));
        this.j1.setOverScrollMode(2);
        this.S1.O(false);
        ArrayList arrayList = dy4.c(this.a).c;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            zx4 zx4Var = (zx4) obj;
            i9 i9Var = new i9(context, zx4Var);
            i9Var.a.setOnClickListener(new c0(this, context, zx4Var, b));
            linearLayout.addView(i9Var, uxe.o(-1, -2));
            this.P1.put(zx4Var.b, i9Var);
        }
        c(arrayList);
    }

    @Override // zy0
    public final sb9 B0(tb9 tb9Var) {
        oec oecVar = new oec(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 4), this.H0);
        this.S1 = oecVar;
        oecVar.r = false;
        return oecVar;
    }

    @Override // zy0
    public final CharSequence E0() {
        ArrayList arrayList = this.Q1;
        if (arrayList == null) {
            return null;
        }
        return ve6.a0(null, null, 2131750371, Integer.valueOf(arrayList.size()));
    }

    @Override // by4
    public final void c(ArrayList arrayList) {
        this.Q1 = new ArrayList(arrayList);
        this.k1.setTitle(E0());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            zx4 zx4Var = (zx4) obj;
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = zx4Var.f;
            int i2 = tL_starGiftAuctionState != null ? tL_starGiftAuctionState.next_round_at : 0;
            i9 i9Var = (i9) this.P1.get(zx4Var.b);
            if (i9Var != null) {
                i9Var.b(this.R1);
                long max = Math.max(0, i2 - ConnectionsManager.getInstance(this.a).getCurrentTime());
                i9Var.a(max, this.R1);
                i9Var.f.a(max);
            }
        }
    }

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        dy4.c(this.a).f.remove(this);
        super.dismiss();
    }

    @Override // yx0
    public final void i0() {
        this.R1 = true;
    }

    @Override // yx0
    public final void l0() {
        try {
            super.l0();
            int w0 = ctb.w0(null, ctb.a7, false);
            if (w0 != this.T1) {
                this.T1 = w0;
                o0(w0);
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
