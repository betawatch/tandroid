// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class r92 extends p22 {
    public final z54 J;
    public final ag9 K;
    public final byte L;
    public final js M;
    public int N;

    /* JADX WARN: Multi-variable type inference failed */
    public r92(int i, b32 b32Var, rxb rxbVar, Context context) {
        super(b32Var, rxbVar, context);
        this.L = i;
        z54 z54Var = new z54(context, rxbVar);
        this.J = z54Var;
        z54Var.setText(fi6.M0(2131747826, null));
        z54Var.setOnTouchListener(null);
        z54Var.setTextSize(16);
        addView(z54Var, x2f.c(-2.0f, -1));
        z54Var.a(R.raw.media_forbidden, ov7.f2, ov7.f2);
        TLRPC.Chat h0 = this.d.h0();
        byte b = 4;
        if (i == 1) {
            z54Var.setText(bf2.L(7, h0));
        } else if (i == 3) {
            z54Var.setText(bf2.L(18, h0));
        } else if (i == 4) {
            z54Var.setText(bf2.L(19, h0));
        } else {
            z54Var.setText(bf2.L(22, h0));
        }
        z54Var.c();
        ag9 ag9Var = new ag9(context, rxbVar);
        this.K = ag9Var;
        ag9Var.setSectionsType(2);
        ag9Var.setVerticalScrollBarEnabled(false);
        ag9Var.setLayoutManager(new lb6());
        ag9Var.setClipToPadding(false);
        js jsVar = new js(this, b);
        this.M = jsVar;
        ag9Var.setAdapter(jsVar);
        ag9Var.setPadding(0, 0, 0, bm.M(48.0f));
        ag9Var.setOnScrollListener(new y(this, (byte) 24));
        addView(ag9Var, x2f.c(-1.0f, -1));
        a(ag9Var);
    }

    @Override // p22
    public final void O(int i, int i2) {
        b32 b32Var = this.d;
        int max = Math.max(0, i2 - b32Var.N0());
        if (this.N != max) {
            this.N = max;
            this.M.f();
        }
        int M = (b32Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - bm.M(52.0f);
        int i3 = M >= 0 ? M : 0;
        ag9 ag9Var = this.K;
        if (ag9Var.getPaddingTop() != i3) {
            ag9Var.setPadding(bm.M(6.0f), i3, bm.M(6.0f), bm.M(48.0f));
        }
    }

    @Override // p22
    public int getCurrentItemTop() {
        ag9 ag9Var = this.K;
        if (ag9Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = ag9Var.getChildAt(0);
        kf9 kf9Var = (kf9) ag9Var.I(childAt);
        int top = childAt.getTop() - bm.M(8.0f);
        if (top > 0 && kf9Var != null && kf9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || kf9Var == null || kf9Var.b() != 0) {
            top = i;
        }
        int measuredHeight = (getMeasuredHeight() - top) - bm.M(50.0f);
        this.J.setTranslationY(((measuredHeight - r4.getMeasuredHeight()) / 2) + top);
        return bm.M(12.0f) + top;
    }

    @Override // p22
    public int getFirstOffset() {
        return bm.M(4.0f) + getListTopPadding();
    }

    @Override // p22
    public int getListTopPadding() {
        return this.K.getPaddingTop();
    }

    @Override // p22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.J);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }
}
