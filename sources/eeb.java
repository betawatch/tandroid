// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class eeb extends yx0 implements jr7 {
    public final int h1;
    public ArrayList i1;
    public final TLRPC.InputPeer j1;
    public final tb9 k1;
    public final deb l1;
    public final TextView m1;

    public eeb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final shc shcVar, final ysb ysbVar) {
        super(1, ysbVar, context, false);
        G();
        fg7.s1(i).O1().T();
        this.h1 = i;
        this.i1 = fg7.s1(i).O1().T;
        this.j1 = inputPeer;
        this.b = new beb(this, context, ysbVar);
        tb9 tb9Var = new tb9(context, ysbVar);
        this.k1 = tb9Var;
        int i2 = this.s0;
        tb9Var.setPadding(i2, 0, i2, 0);
        deb debVar = new deb(this);
        this.l1 = debVar;
        tb9Var.setAdapter(debVar);
        tb9Var.setLayoutManager(new b86());
        this.b.addView(tb9Var, uxe.e(-1, -1, nr7.D1));
        tb9Var.setOnItemClickListener(new hb9() { // from class: aeb
            @Override // hb9
            public final void c(int i3, View view) {
                if (i3 <= 1) {
                    return;
                }
                eeb eebVar = eeb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) eebVar.i1.get(i3 - 2);
                long j = inputPeer2.channel_id;
                shc shcVar2 = shcVar;
                if (j == 0 && inputPeer2.chat_id == 0) {
                    shcVar2.a(inputPeer2);
                    eebVar.dismiss();
                    return;
                }
                Context context2 = eebVar.getContext();
                ysb ysbVar2 = ysbVar;
                hd hdVar = new hd(3, ysbVar2, context2);
                hdVar.q(200L);
                fg7.s1(i).O1().j(bh3.m(inputPeer2), new lq7((Object) hdVar, (Object) shcVar2, (Object) inputPeer2, (byte) 13), true, ysbVar2);
                eebVar.dismiss();
            }
        });
        tb9Var.setOnScrollListener(new ceb(this));
        TextView textView = new TextView(getContext());
        this.m1 = textView;
        aub.X(textView, ctb.G6, ysbVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(gl.M(22.0f) + this.s0, gl.M(2.0f), gl.M(22.0f) + this.s0, gl.M(14.0f));
        aub.h(ctb.h5, ysbVar, textView);
        textView.setTypeface(gl.o());
        textView.setText(ve6.M0(z ? 2131744163 : 2131744164, null));
        this.b.addView(textView, uxe.c(-2.0f, -1));
    }

    @Override // yx0
    public final boolean A() {
        return y0() > ((float) ((int) (((float) gl.q.y) * 0.5f)));
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.d3) {
            this.i1 = fg7.s1(this.h1).O1().T;
            this.l1.f();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nr7.f(this.h1).b(this, nr7.d3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.f(this.h1).n(this, nr7.d3);
    }

    public final float y0() {
        int S;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            tb9 tb9Var = this.k1;
            if (i >= tb9Var.getChildCount()) {
                return measuredHeight;
            }
            View childAt = tb9Var.getChildAt(i);
            if (childAt != null && (S = RecyclerView.S(childAt)) != -1 && S > 0) {
                measuredHeight = Math.min(gl.S1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
            }
            i++;
        }
    }
}
