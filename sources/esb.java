// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class esb extends h01 implements r28 {
    public final int k1;
    public ArrayList l1;
    public final TLRPC.InputPeer m1;
    public final un9 n1;
    public final dsb o1;
    public final TextView p1;

    public esb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final cxc cxcVar, final z6c z6cVar) {
        super(1, z6cVar, context, false);
        E();
        cq7.w1(i).S1().T();
        this.k1 = i;
        this.l1 = cq7.w1(i).S1().T;
        this.m1 = inputPeer;
        this.b = new bsb(this, context, z6cVar);
        un9 un9Var = new un9(context, z6cVar);
        this.n1 = un9Var;
        int i2 = this.v0;
        un9Var.setPadding(i2, 0, i2, 0);
        dsb dsbVar = new dsb(this);
        this.o1 = dsbVar;
        un9Var.setAdapter(dsbVar);
        un9Var.setLayoutManager(new bi6());
        this.b.addView(un9Var, eff.e(-1, -1, v28.D1));
        un9Var.setOnItemClickListener(new in9() { // from class: asb
            @Override // in9
            public final void d(int i3, View view) {
                if (i3 <= 1) {
                    return;
                }
                esb esbVar = esb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) esbVar.l1.get(i3 - 2);
                long j = inputPeer2.channel_id;
                cxc cxcVar2 = cxcVar;
                if (j == 0 && inputPeer2.chat_id == 0) {
                    cxcVar2.a(inputPeer2);
                    esbVar.dismiss();
                    return;
                }
                Context context2 = esbVar.getContext();
                z6c z6cVar2 = z6cVar;
                ef efVar = new ef(3, z6cVar2, context2);
                efVar.r(200L);
                cq7.w1(i).S1().j(im3.m(inputPeer2), new z08((Object) efVar, (Object) cxcVar2, (Object) inputPeer2, (byte) 16), true, z6cVar2);
                esbVar.dismiss();
            }
        });
        un9Var.setOnScrollListener(new csb(this));
        TextView textView = new TextView(getContext());
        this.p1 = textView;
        f8c.X(textView, d7c.A6, z6cVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(cn.M(22.0f) + this.v0, cn.M(2.0f), cn.M(22.0f) + this.v0, cn.M(14.0f));
        f8c.h(d7c.b5, z6cVar, textView);
        textView.setTypeface(cn.o());
        textView.setText(uo6.M0(z ? 2131743967 : 2131743968, null));
        this.b.addView(textView, eff.c(-2.0f, -1));
    }

    @Override // h01
    public final boolean A() {
        return z0() > ((float) ((int) (((float) cn.q.y) * 0.5f)));
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.f3) {
            this.l1 = cq7.w1(this.k1).S1().T;
            this.o1.f();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.f(this.k1).b(this, v28.f3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(this.k1).n(this, v28.f3);
    }

    public final float z0() {
        int U;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            un9 un9Var = this.n1;
            if (i >= un9Var.getChildCount()) {
                return measuredHeight;
            }
            View childAt = un9Var.getChildAt(i);
            if (childAt != null && (U = RecyclerView.U(childAt)) != -1 && U > 0) {
                measuredHeight = Math.min(cn.V1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
            }
            i++;
        }
    }
}
