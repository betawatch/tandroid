// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class d82 extends k12 {
    public final n34 n;
    public final ra9 r;
    public final byte s;
    public final jr w;
    public int x;

    /* JADX WARN: Multi-variable type inference failed */
    public d82(int i, s12 s12Var, trb trbVar, Context context) {
        super(s12Var, trbVar, context);
        this.s = i;
        n34 n34Var = new n34(context, trbVar);
        this.n = n34Var;
        n34Var.setText(xd6.M0(2131747903, null));
        n34Var.setOnTouchListener(null);
        n34Var.setTextSize(16);
        addView(n34Var, rwe.c(-2.0f, -1));
        n34Var.a(R.raw.media_forbidden, lq7.f2, lq7.f2);
        TLRPC.Chat T0 = this.b.T0();
        byte b = 4;
        if (i == 1) {
            n34Var.setText(gd2.L(7, T0));
        } else if (i == 3) {
            n34Var.setText(gd2.L(18, T0));
        } else if (i == 4) {
            n34Var.setText(gd2.L(19, T0));
        } else {
            n34Var.setText(gd2.L(22, T0));
        }
        n34Var.c();
        ra9 ra9Var = new ra9(context, trbVar);
        this.r = ra9Var;
        ra9Var.setSectionsType(2);
        ra9Var.setVerticalScrollBarEnabled(false);
        ra9Var.setLayoutManager(new e76());
        ra9Var.setClipToPadding(false);
        jr jrVar = new jr(this, b);
        this.w = jrVar;
        ra9Var.setAdapter(jrVar);
        ra9Var.setPadding(0, 0, 0, hl.M(48.0f));
        ra9Var.setOnScrollListener(new y(this, (byte) 23));
        addView(ra9Var, rwe.c(-1.0f, -1));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // k12
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(int i, int i2) {
        int i3;
        int i4;
        ra9 ra9Var;
        int max = Math.max(0, i2 - a.getCurrentActionBarHeight());
        if (this.x != max) {
            this.x = max;
            this.w.f();
        }
        if (!hl.P1()) {
            Point point = hl.q;
            if (point.x > point.y) {
                i3 = (int) (i2 / 3.5f);
                int M = i3 - hl.M(52.0f);
                i4 = M >= 0 ? M : 0;
                ra9Var = this.r;
                if (ra9Var.getPaddingTop() == i4) {
                    ra9Var.setPadding(hl.M(6.0f), i4, hl.M(6.0f), hl.M(48.0f));
                    return;
                }
                return;
            }
        }
        i3 = (i2 / 5) << 1;
        int M2 = i3 - hl.M(52.0f);
        if (M2 >= 0) {
        }
        ra9Var = this.r;
        if (ra9Var.getPaddingTop() == i4) {
        }
    }

    @Override // k12
    public int getCurrentItemTop() {
        ra9 ra9Var = this.r;
        if (ra9Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = ra9Var.getChildAt(0);
        ba9 ba9Var = (ba9) ra9Var.H(childAt);
        int top = childAt.getTop() - hl.M(8.0f);
        if (top > 0 && ba9Var != null && ba9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || ba9Var == null || ba9Var.b() != 0) {
            top = i;
        }
        int measuredHeight = (getMeasuredHeight() - top) - hl.M(50.0f);
        this.n.setTranslationY(((measuredHeight - r4.getMeasuredHeight()) / 2) + top);
        return hl.M(12.0f) + top;
    }

    @Override // k12
    public int getFirstOffset() {
        return hl.M(4.0f) + getListTopPadding();
    }

    @Override // k12
    public int getListTopPadding() {
        return this.r.getPaddingTop();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
    }
}
