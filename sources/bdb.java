// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class bdb extends nx0 implements hq7 {
    public final int l1;
    public ArrayList m1;
    public final TLRPC.InputPeer n1;
    public final ra9 o1;
    public final adb p1;
    public final TextView q1;

    public bdb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final ngc ngcVar, final trb trbVar) {
        super(1, trbVar, context, false);
        J();
        ef7.s1(i).O1().T();
        this.l1 = i;
        this.m1 = ef7.s1(i).O1().T;
        this.n1 = inputPeer;
        this.b = new ycb(this, context, trbVar);
        ra9 ra9Var = new ra9(context, trbVar);
        this.o1 = ra9Var;
        int i2 = this.u0;
        ra9Var.setPadding(i2, 0, i2, 0);
        adb adbVar = new adb(this);
        this.p1 = adbVar;
        ra9Var.setAdapter(adbVar);
        ra9Var.setLayoutManager(new e76());
        this.b.addView(ra9Var, rwe.e(-1, -1, lq7.D1));
        ra9Var.setOnItemClickListener(new fa9() { // from class: xcb
            @Override // fa9
            public final void d(int i3, View view) {
                if (i3 <= 1) {
                    return;
                }
                bdb bdbVar = bdb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) bdbVar.m1.get(i3 - 2);
                long j = inputPeer2.channel_id;
                ngc ngcVar2 = ngcVar;
                if (j == 0 && inputPeer2.chat_id == 0) {
                    ngcVar2.a(inputPeer2);
                    bdbVar.dismiss();
                    return;
                }
                Context context2 = bdbVar.getContext();
                trb trbVar2 = trbVar;
                id idVar = new id(3, trbVar2, context2);
                idVar.q(200L);
                ef7.s1(i).O1().j(ig3.m(inputPeer2), new jp7((Object) idVar, (Object) ngcVar2, (Object) inputPeer2, (byte) 13), true, trbVar2);
                bdbVar.dismiss();
            }
        });
        ra9Var.setOnScrollListener(new zcb(this));
        TextView textView = new TextView(getContext());
        this.q1 = textView;
        vsb.X(textView, xrb.G6, trbVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(hl.M(22.0f) + this.u0, hl.M(2.0f), hl.M(22.0f) + this.u0, hl.M(14.0f));
        vsb.h(xrb.h5, trbVar, textView);
        textView.setTypeface(hl.o());
        textView.setText(xd6.M0(z ? 2131744163 : 2131744164, null));
        this.b.addView(textView, rwe.c(-2.0f, -1));
    }

    @Override // nx0
    public final boolean D() {
        return E0() > ((float) ((int) (((float) hl.q.y) * 0.5f)));
    }

    public final float E0() {
        int S;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            ra9 ra9Var = this.o1;
            if (i >= ra9Var.getChildCount()) {
                return measuredHeight;
            }
            View childAt = ra9Var.getChildAt(i);
            if (childAt != null && (S = RecyclerView.S(childAt)) != -1 && S > 0) {
                measuredHeight = Math.min(hl.S1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
            }
            i++;
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.d3) {
            this.m1 = ef7.s1(this.l1).O1().T;
            this.p1.f();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.f(this.l1).b(this, lq7.d3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.l1).n(this, lq7.d3);
    }
}
