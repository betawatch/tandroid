// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class r92 extends p22 {
    public final c64 J;
    public final eg9 K;
    public final byte L;
    public final js M;
    public int N;

    /* JADX WARN: Multi-variable type inference failed */
    public r92(int i, b32 b32Var, ayb aybVar, Context context) {
        super(b32Var, aybVar, context);
        this.L = i;
        c64 c64Var = new c64(context, aybVar);
        this.J = c64Var;
        c64Var.setText(ii6.M0(2131747826, null));
        c64Var.setOnTouchListener(null);
        c64Var.setTextSize(16);
        addView(c64Var, j3f.c(-2.0f, -1));
        c64Var.a(R.raw.media_forbidden, sv7.f2, sv7.f2);
        TLRPC.Chat h0 = this.d.h0();
        byte b = 4;
        if (i == 1) {
            c64Var.setText(bf2.L(7, h0));
        } else if (i == 3) {
            c64Var.setText(bf2.L(18, h0));
        } else if (i == 4) {
            c64Var.setText(bf2.L(19, h0));
        } else {
            c64Var.setText(bf2.L(22, h0));
        }
        c64Var.c();
        eg9 eg9Var = new eg9(context, aybVar);
        this.K = eg9Var;
        eg9Var.setSectionsType(2);
        eg9Var.setVerticalScrollBarEnabled(false);
        eg9Var.setLayoutManager(new ob6());
        eg9Var.setClipToPadding(false);
        js jsVar = new js(this, b);
        this.M = jsVar;
        eg9Var.setAdapter(jsVar);
        eg9Var.setPadding(0, 0, 0, bm.M(48.0f));
        eg9Var.setOnScrollListener(new y(this, (byte) 24));
        addView(eg9Var, j3f.c(-1.0f, -1));
        a(eg9Var);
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
        eg9 eg9Var = this.K;
        if (eg9Var.getPaddingTop() != i3) {
            eg9Var.setPadding(bm.M(6.0f), i3, bm.M(6.0f), bm.M(48.0f));
        }
    }

    @Override // p22
    public int getCurrentItemTop() {
        eg9 eg9Var = this.K;
        if (eg9Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = eg9Var.getChildAt(0);
        of9 of9Var = (of9) eg9Var.I(childAt);
        int top = childAt.getTop() - bm.M(8.0f);
        if (top > 0 && of9Var != null && of9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || of9Var == null || of9Var.b() != 0) {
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
