// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class r92 extends p22 {
    public final b64 J;
    public final dg9 K;
    public final byte L;
    public final js M;
    public int N;

    /* JADX WARN: Multi-variable type inference failed */
    public r92(int i, b32 b32Var, yxb yxbVar, Context context) {
        super(b32Var, yxbVar, context);
        this.L = i;
        b64 b64Var = new b64(context, yxbVar);
        this.J = b64Var;
        b64Var.setText(hi6.M0(2131747826, null));
        b64Var.setOnTouchListener(null);
        b64Var.setTextSize(16);
        addView(b64Var, h3f.c(-2.0f, -1));
        b64Var.a(R.raw.media_forbidden, rv7.f2, rv7.f2);
        TLRPC.Chat h0 = this.d.h0();
        byte b = 4;
        if (i == 1) {
            b64Var.setText(bf2.L(7, h0));
        } else if (i == 3) {
            b64Var.setText(bf2.L(18, h0));
        } else if (i == 4) {
            b64Var.setText(bf2.L(19, h0));
        } else {
            b64Var.setText(bf2.L(22, h0));
        }
        b64Var.c();
        dg9 dg9Var = new dg9(context, yxbVar);
        this.K = dg9Var;
        dg9Var.setSectionsType(2);
        dg9Var.setVerticalScrollBarEnabled(false);
        dg9Var.setLayoutManager(new nb6());
        dg9Var.setClipToPadding(false);
        js jsVar = new js(this, b);
        this.M = jsVar;
        dg9Var.setAdapter(jsVar);
        dg9Var.setPadding(0, 0, 0, bm.M(48.0f));
        dg9Var.setOnScrollListener(new y(this, (byte) 24));
        addView(dg9Var, h3f.c(-1.0f, -1));
        a(dg9Var);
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
        dg9 dg9Var = this.K;
        if (dg9Var.getPaddingTop() != i3) {
            dg9Var.setPadding(bm.M(6.0f), i3, bm.M(6.0f), bm.M(48.0f));
        }
    }

    @Override // p22
    public int getCurrentItemTop() {
        dg9 dg9Var = this.K;
        if (dg9Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = dg9Var.getChildAt(0);
        nf9 nf9Var = (nf9) dg9Var.I(childAt);
        int top = childAt.getTop() - bm.M(8.0f);
        if (top > 0 && nf9Var != null && nf9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || nf9Var == null || nf9Var.b() != 0) {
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
