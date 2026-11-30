// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class c82 extends k12 {
    public final k34 n;
    public final l99 r;
    public final byte s;
    public final jr w;
    public int x;

    /* JADX WARN: Multi-variable type inference failed */
    public c82(int i, s12 s12Var, kqb kqbVar, Context context) {
        super(s12Var, kqbVar, context);
        this.s = i;
        k34 k34Var = new k34(context, kqbVar);
        this.n = k34Var;
        k34Var.setText(sc6.M0(2131747903, null));
        k34Var.setOnTouchListener(null);
        k34Var.setTextSize(16);
        addView(k34Var, que.c(-2.0f, -1));
        k34Var.a(R.raw.media_forbidden, ep7.f2, ep7.f2);
        TLRPC.Chat T0 = this.b.T0();
        byte b = 4;
        if (i == 1) {
            k34Var.setText(fd2.L(7, T0));
        } else if (i == 3) {
            k34Var.setText(fd2.L(18, T0));
        } else if (i == 4) {
            k34Var.setText(fd2.L(19, T0));
        } else {
            k34Var.setText(fd2.L(22, T0));
        }
        k34Var.c();
        l99 l99Var = new l99(context, kqbVar);
        this.r = l99Var;
        l99Var.setSectionsType(2);
        l99Var.setVerticalScrollBarEnabled(false);
        l99Var.setLayoutManager(new a66());
        l99Var.setClipToPadding(false);
        jr jrVar = new jr(this, b);
        this.w = jrVar;
        l99Var.setAdapter(jrVar);
        l99Var.setPadding(0, 0, 0, gl.M(48.0f));
        l99Var.setOnScrollListener(new y(this, (byte) 23));
        addView(l99Var, que.c(-1.0f, -1));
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
        l99 l99Var;
        int max = Math.max(0, i2 - a.getCurrentActionBarHeight());
        if (this.x != max) {
            this.x = max;
            this.w.f();
        }
        if (!gl.P1()) {
            Point point = gl.q;
            if (point.x > point.y) {
                i3 = (int) (i2 / 3.5f);
                int M = i3 - gl.M(52.0f);
                i4 = M >= 0 ? M : 0;
                l99Var = this.r;
                if (l99Var.getPaddingTop() == i4) {
                    l99Var.setPadding(gl.M(6.0f), i4, gl.M(6.0f), gl.M(48.0f));
                    return;
                }
                return;
            }
        }
        i3 = (i2 / 5) << 1;
        int M2 = i3 - gl.M(52.0f);
        if (M2 >= 0) {
        }
        l99Var = this.r;
        if (l99Var.getPaddingTop() == i4) {
        }
    }

    @Override // k12
    public int getCurrentItemTop() {
        l99 l99Var = this.r;
        if (l99Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = l99Var.getChildAt(0);
        v89 v89Var = (v89) l99Var.H(childAt);
        int top = childAt.getTop() - gl.M(8.0f);
        if (top > 0 && v89Var != null && v89Var.b() == 0) {
            i = top;
        }
        if (top < 0 || v89Var == null || v89Var.b() != 0) {
            top = i;
        }
        int measuredHeight = (getMeasuredHeight() - top) - gl.M(50.0f);
        this.n.setTranslationY(((measuredHeight - r4.getMeasuredHeight()) / 2) + top);
        return gl.M(12.0f) + top;
    }

    @Override // k12
    public int getFirstOffset() {
        return gl.M(4.0f) + getListTopPadding();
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
