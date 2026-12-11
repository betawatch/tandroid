// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class lhb extends vy0 implements nu7 {
    public final int h1;
    public ArrayList i1;
    public final TLRPC.InputPeer j1;
    public final ye9 k1;
    public final khb l1;
    public final TextView m1;

    public lhb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final xkc xkcVar, final ewb ewbVar) {
        super(1, ewbVar, context, false);
        F();
        li7.s1(i).O1().T();
        this.h1 = i;
        this.i1 = li7.s1(i).O1().T;
        this.j1 = inputPeer;
        this.b = new ihb(this, context, ewbVar);
        ye9 ye9Var = new ye9(context, ewbVar);
        this.k1 = ye9Var;
        int i2 = this.s0;
        ye9Var.setPadding(i2, 0, i2, 0);
        khb khbVar = new khb(this);
        this.l1 = khbVar;
        ye9Var.setAdapter(khbVar);
        ye9Var.setLayoutManager(new pa6());
        this.b.addView(ye9Var, b1f.e(-1, -1, ru7.D1));
        ye9Var.setOnItemClickListener(new me9() { // from class: hhb
            @Override // me9
            public final void d(int i3, View view) {
                if (i3 <= 1) {
                    return;
                }
                lhb lhbVar = lhb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) lhbVar.i1.get(i3 - 2);
                long j = inputPeer2.channel_id;
                xkc xkcVar2 = xkcVar;
                if (j == 0 && inputPeer2.chat_id == 0) {
                    xkcVar2.a(inputPeer2);
                    lhbVar.dismiss();
                    return;
                }
                Context context2 = lhbVar.getContext();
                ewb ewbVar2 = ewbVar;
                ce ceVar = new ce(3, ewbVar2, context2);
                ceVar.r(200L);
                li7.s1(i).O1().j(fi3.m(inputPeer2), new xs7((Object) ceVar, (Object) xkcVar2, (Object) inputPeer2, (byte) 13), true, ewbVar2);
                lhbVar.dismiss();
            }
        });
        ye9Var.setOnScrollListener(new jhb(this));
        TextView textView = new TextView(getContext());
        this.m1 = textView;
        hxb.X(textView, jwb.G6, ewbVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(am.M(22.0f) + this.s0, am.M(2.0f), am.M(22.0f) + this.s0, am.M(14.0f));
        hxb.h(jwb.h5, ewbVar, textView);
        textView.setTypeface(am.o());
        textView.setText(jh6.M0(z ? 2131744090 : 2131744091, null));
        this.b.addView(textView, b1f.c(-2.0f, -1));
    }

    @Override // vy0
    public final boolean A() {
        return y0() > ((float) ((int) (((float) am.q.y) * 0.5f)));
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.f3) {
            this.i1 = li7.s1(this.h1).O1().T;
            this.l1.f();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.f(this.h1).b(this, ru7.f3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.f(this.h1).n(this, ru7.f3);
    }

    public final float y0() {
        int S;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            ye9 ye9Var = this.k1;
            if (i >= ye9Var.getChildCount()) {
                return measuredHeight;
            }
            View childAt = ye9Var.getChildAt(i);
            if (childAt != null && (S = RecyclerView.S(childAt)) != -1 && S > 0) {
                measuredHeight = Math.min(am.U1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
            }
            i++;
        }
    }
}
