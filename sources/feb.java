// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class feb extends yx0 implements kr7 {
    public final int h1;
    public ArrayList i1;
    public final TLRPC.InputPeer j1;
    public final ub9 k1;
    public final eeb l1;
    public final TextView m1;

    public feb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final vhc vhcVar, final atb atbVar) {
        super(1, atbVar, context, false);
        G();
        fg7.s1(i).O1().T();
        this.h1 = i;
        this.i1 = fg7.s1(i).O1().T;
        this.j1 = inputPeer;
        this.b = new ceb(this, context, atbVar);
        ub9 ub9Var = new ub9(context, atbVar);
        this.k1 = ub9Var;
        int i2 = this.s0;
        ub9Var.setPadding(i2, 0, i2, 0);
        eeb eebVar = new eeb(this);
        this.l1 = eebVar;
        ub9Var.setAdapter(eebVar);
        ub9Var.setLayoutManager(new a86());
        this.b.addView(ub9Var, vxe.e(-1, -1, or7.D1));
        ub9Var.setOnItemClickListener(new ib9() { // from class: beb
            @Override // ib9
            public final void c(int i3, View view) {
                if (i3 <= 1) {
                    return;
                }
                feb febVar = feb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) febVar.i1.get(i3 - 2);
                long j = inputPeer2.channel_id;
                vhc vhcVar2 = vhcVar;
                if (j == 0 && inputPeer2.chat_id == 0) {
                    vhcVar2.a(inputPeer2);
                    febVar.dismiss();
                    return;
                }
                Context context2 = febVar.getContext();
                atb atbVar2 = atbVar;
                hd hdVar = new hd(3, atbVar2, context2);
                hdVar.q(200L);
                fg7.s1(i).O1().j(bh3.m(inputPeer2), new mq7((Object) hdVar, (Object) vhcVar2, (Object) inputPeer2, (byte) 13), true, atbVar2);
                febVar.dismiss();
            }
        });
        ub9Var.setOnScrollListener(new deb(this));
        TextView textView = new TextView(getContext());
        this.m1 = textView;
        cub.X(textView, etb.G6, atbVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(gl.M(22.0f) + this.s0, gl.M(2.0f), gl.M(22.0f) + this.s0, gl.M(14.0f));
        cub.h(etb.h5, atbVar, textView);
        textView.setTypeface(gl.o());
        textView.setText(ue6.M0(z ? 2131744161 : 2131744162, null));
        this.b.addView(textView, vxe.c(-2.0f, -1));
    }

    @Override // yx0
    public final boolean A() {
        return y0() > ((float) ((int) (((float) gl.q.y) * 0.5f)));
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.d3) {
            this.i1 = fg7.s1(this.h1).O1().T;
            this.l1.f();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        or7.f(this.h1).b(this, or7.d3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        or7.f(this.h1).n(this, or7.d3);
    }

    public final float y0() {
        int S;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            ub9 ub9Var = this.k1;
            if (i >= ub9Var.getChildCount()) {
                return measuredHeight;
            }
            View childAt = ub9Var.getChildAt(i);
            if (childAt != null && (S = RecyclerView.S(childAt)) != -1 && S > 0) {
                measuredHeight = Math.min(gl.S1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
            }
            i++;
        }
    }
}
