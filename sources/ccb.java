// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class ccb extends my0 implements kp7 {
    public final int l1;
    public ArrayList m1;
    public final TLRPC.InputPeer n1;
    public final u99 o1;
    public final bcb p1;
    public final TextView q1;

    public ccb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final rfc rfcVar, final wqb wqbVar) {
        super(1, wqbVar, context, false);
        J();
        ye7.t1(i).P1().T();
        this.l1 = i;
        this.m1 = ye7.t1(i).P1().T;
        this.n1 = inputPeer;
        this.b = new zbb(this, context, wqbVar);
        u99 u99Var = new u99(context, wqbVar);
        this.o1 = u99Var;
        int i2 = this.u0;
        u99Var.setPadding(i2, 0, i2, 0);
        bcb bcbVar = new bcb(this);
        this.p1 = bcbVar;
        u99Var.setAdapter(bcbVar);
        u99Var.setLayoutManager(new v66());
        this.b.addView(u99Var, dve.e(-1, -1, op7.D1));
        u99Var.setOnItemClickListener(new i99() { // from class: ybb
            @Override // i99
            public final void d(int i3, View view) {
                if (i3 <= 1) {
                    return;
                }
                ccb ccbVar = ccb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) ccbVar.m1.get(i3 - 2);
                long j = inputPeer2.channel_id;
                rfc rfcVar2 = rfcVar;
                if (j == 0 && inputPeer2.chat_id == 0) {
                    rfcVar2.a(inputPeer2);
                    ccbVar.dismiss();
                    return;
                }
                Context context2 = ccbVar.getContext();
                wqb wqbVar2 = wqbVar;
                ie ieVar = new ie(3, wqbVar2, context2);
                ieVar.q(200L);
                ye7.t1(i).P1().j(fh3.m(inputPeer2), new e88((Object) ieVar, (Object) rfcVar2, (Object) inputPeer2, (byte) 11), true, wqbVar2);
                ccbVar.dismiss();
            }
        });
        u99Var.setOnScrollListener(new acb(this));
        TextView textView = new TextView(getContext());
        this.q1 = textView;
        asb.X(textView, brb.G6, wqbVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(hm.L(22.0f) + this.u0, hm.L(2.0f), hm.L(22.0f) + this.u0, hm.L(14.0f));
        asb.h(brb.h5, wqbVar, textView);
        textView.setTypeface(hm.o());
        textView.setText(nd6.M0(z ? 2131744139 : 2131744140, null));
        this.b.addView(textView, dve.c(-2.0f, -1));
    }

    @Override // my0
    public final boolean D() {
        return E0() > ((float) ((int) (((float) hm.q.y) * 0.5f)));
    }

    public final float E0() {
        int S;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            u99 u99Var = this.o1;
            if (i >= u99Var.getChildCount()) {
                return measuredHeight;
            }
            View childAt = u99Var.getChildAt(i);
            if (childAt != null && (S = RecyclerView.S(childAt)) != -1 && S > 0) {
                measuredHeight = Math.min(hm.R1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
            }
            i++;
        }
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.d3) {
            this.m1 = ye7.t1(this.l1).P1().T;
            this.p1.f();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.f(this.l1).b(this, op7.d3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.l1).n(this, op7.d3);
    }
}
