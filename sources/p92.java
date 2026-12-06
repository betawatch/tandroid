// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class p92 extends p22 {
    public final j54 J;
    public final ce9 K;
    public final byte L;
    public final bs M;
    public int N;

    /* JADX WARN: Multi-variable type inference failed */
    public p92(int i, b32 b32Var, nvb nvbVar, Context context) {
        super(b32Var, nvbVar, context);
        this.L = i;
        j54 j54Var = new j54(context, nvbVar);
        this.J = j54Var;
        j54Var.setText(fg6.M0(2131747859, null));
        j54Var.setOnTouchListener(null);
        j54Var.setTextSize(16);
        addView(j54Var, n0f.c(-2.0f, -1));
        j54Var.a(R.raw.media_forbidden, yt7.f2, yt7.f2);
        TLRPC.Chat h0 = this.d.h0();
        byte b = 4;
        if (i == 1) {
            j54Var.setText(se2.L(7, h0));
        } else if (i == 3) {
            j54Var.setText(se2.L(18, h0));
        } else if (i == 4) {
            j54Var.setText(se2.L(19, h0));
        } else {
            j54Var.setText(se2.L(22, h0));
        }
        j54Var.c();
        ce9 ce9Var = new ce9(context, nvbVar);
        this.K = ce9Var;
        ce9Var.setSectionsType(2);
        ce9Var.setVerticalScrollBarEnabled(false);
        ce9Var.setLayoutManager(new l96());
        ce9Var.setClipToPadding(false);
        bs bsVar = new bs(this, b);
        this.M = bsVar;
        ce9Var.setAdapter(bsVar);
        ce9Var.setPadding(0, 0, 0, ul.M(48.0f));
        ce9Var.setOnScrollListener(new y(this, (byte) 24));
        addView(ce9Var, n0f.c(-1.0f, -1));
        a(ce9Var);
    }

    @Override // p22
    public final void N(int i, int i2) {
        b32 b32Var = this.d;
        int max = Math.max(0, i2 - b32Var.N0());
        if (this.N != max) {
            this.N = max;
            this.M.f();
        }
        int M = (b32Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - ul.M(52.0f);
        int i3 = M >= 0 ? M : 0;
        ce9 ce9Var = this.K;
        if (ce9Var.getPaddingTop() != i3) {
            ce9Var.setPadding(ul.M(6.0f), i3, ul.M(6.0f), ul.M(48.0f));
        }
    }

    @Override // p22
    public int getCurrentItemTop() {
        ce9 ce9Var = this.K;
        if (ce9Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = ce9Var.getChildAt(0);
        md9 md9Var = (md9) ce9Var.H(childAt);
        int top = childAt.getTop() - ul.M(8.0f);
        if (top > 0 && md9Var != null && md9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || md9Var == null || md9Var.b() != 0) {
            top = i;
        }
        int measuredHeight = (getMeasuredHeight() - top) - ul.M(50.0f);
        this.J.setTranslationY(((measuredHeight - r4.getMeasuredHeight()) / 2) + top);
        return ul.M(12.0f) + top;
    }

    @Override // p22
    public int getFirstOffset() {
        return ul.M(4.0f) + getListTopPadding();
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
