// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class g63 extends to9 {
    public final /* synthetic */ h63 c;

    public g63(h63 h63Var) {
        this.c = h63Var;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return vp9Var.f == 3;
    }

    @Override // zo9
    public final int b() {
        h63 h63Var = this.c;
        return h63Var.T1 ? h63Var.S1.size() + 3 : h63Var.U1 ? 2 : 1;
    }

    @Override // zo9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        TLObject N0;
        String str;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 != 3) {
            if (i2 != 2) {
                if (i2 == 1) {
                    ((s5c) view).setText(cn.I2(cn.R2(xo6.M0(2131742872, null), l8c.F6, 0, new mg2(this, (byte) 22), null), true, cn.M(1.0f), cn.M(1.0f)));
                    return;
                }
                return;
            } else {
                xr5 xr5Var = (xr5) view;
                xr5Var.setTextSize(15.0f);
                xr5Var.setPadding(0, 0, 0, cn.M(2.0f));
                xr5Var.setText(xo6.M0(2131742885, null).replace(":", ""));
                return;
            }
        }
        h63 h63Var = this.c;
        TLRPC.Peer peer = (TLRPC.Peer) h63Var.S1.get(i - 3);
        long F1 = fi7.F1(peer);
        int i3 = h63Var.a;
        if (F1 > 0) {
            N0 = pq7.v1(i3).a2(Long.valueOf(F1));
            str = xo6.M0(2131742791, null);
        } else {
            N0 = pq7.v1(i3).N0(Long.valueOf(-F1));
            str = null;
        }
        mp5 mp5Var = (mp5) view;
        mp5Var.e(N0, null, str, i != b() - 1);
        mp5Var.c(peer == h63Var.X1, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v5, types: [android.view.ViewGroup, android.widget.LinearLayout, t1] */
    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = viewGroup.getContext();
        h63 h63Var = this.c;
        if (i == 1) {
            s5c s5cVar = new s5c(context);
            n9c.h(l8c.U6, h63Var.K0, s5cVar);
            s5cVar.setTopPadding(17);
            s5cVar.setBottomPadding(17);
            frameLayout = s5cVar;
        } else if (i == 2) {
            frameLayout = new xr5(context, 22);
        } else if (i != 3) {
            boolean z = h63Var.V1;
            ?? t1Var = new t1((byte) 5, context, false);
            t1Var.setOrientation(1);
            yj9 yj9Var = new yj9(context);
            yj9Var.setAutoRepeat(true);
            yj9Var.f(R.raw.utyan_schedule, j38.w1, j38.w1, null);
            yj9Var.d();
            t1Var.addView(yj9Var, mgf.t(j38.w1, j38.w1, 49, 0, 24, 0, 0));
            TextView textView = new TextView(context);
            textView.setTypeface(cn.o());
            textView.setText(z ? xo6.a0(null, null, 2131744353, new Object[0]) : xo6.a0(null, null, 2131744350, new Object[0]));
            textView.setTextSize(1, 20.0f);
            n9c.X(textView, l8c.A6, null);
            t1Var.addView(textView, mgf.t(-2, -2, 1, 0, 14, 0, 7));
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(1);
            n9c.X(textView2, l8c.d5, null);
            textView2.setText(z ? xo6.a0(null, null, 2131742900, new Object[0]) : xo6.a0(null, null, 2131742775, new Object[0]));
            textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
            t1Var.addView(textView2, mgf.t(-2, -2, 1, 28, 0, 28, 17));
            frameLayout = t1Var;
        } else {
            frameLayout = new mp5(context, 1, 0, false);
        }
        frameLayout.setLayoutParams(new hp9(-1, -2));
        return new eo9(frameLayout);
    }
}
