// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ejb extends dz0 implements ax7 {
    public final int k1;
    public ArrayList l1;
    public final g8c m1;
    public final ch9 n1;
    public final vc o1;
    public final TextView p1;

    public ejb(Context context, final int i, boolean z, g8c g8cVar, final ubf ubfVar, final ule uleVar) {
        super(1, uleVar, context, false);
        D();
        mk7.w1(i).S1().T();
        this.k1 = i;
        this.l1 = mk7.w1(i).S1().T;
        this.m1 = g8cVar;
        this.b = new fq0(this, context, uleVar);
        ch9 ch9Var = new ch9(context, uleVar);
        this.n1 = ch9Var;
        int i2 = this.v0;
        ch9Var.setPadding(i2, 0, i2, 0);
        vc vcVar = new vc(this, (byte) 19);
        this.o1 = vcVar;
        ch9Var.setAdapter(vcVar);
        ch9Var.setLayoutManager(new xb6());
        this.b.addView(ch9Var, euh.e(-1, -1, ex7.D1));
        ch9Var.setOnItemClickListener(new qg9() { // from class: djb
            @Override // qg9
            public final void f(int i3, View view) {
                if (i3 <= 1) {
                    return;
                }
                ejb ejbVar = ejb.this;
                g8c g8cVar2 = (g8c) ejbVar.l1.get(i3 - 2);
                long j = g8cVar2.channel_id;
                ubf ubfVar2 = ubfVar;
                if (j == 0 && g8cVar2.chat_id == 0) {
                    ubfVar2.a(g8cVar2);
                    ejbVar.dismiss();
                    return;
                }
                Context context2 = ejbVar.getContext();
                ule uleVar2 = uleVar;
                ze zeVar = new ze(3, uleVar2, context2);
                zeVar.r(200L);
                mk7.w1(i).S1().j(gj3.m(g8cVar2), new wy6(zeVar, ubfVar2, g8cVar2, (byte) 19), true, uleVar2);
                ejbVar.dismiss();
            }
        });
        ch9Var.setOnScrollListener(new aua(this, (byte) 8));
        TextView textView = new TextView(getContext());
        this.p1 = textView;
        ane.X(textView, yle.A6, uleVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(nm.M(22.0f) + this.v0, nm.M(2.0f), nm.M(22.0f) + this.v0, nm.M(14.0f));
        ane.h(yle.b5, uleVar, textView);
        textView.setTypeface(nm.o());
        textView.setText(fj6.M0(z ? 2131743933 : 2131743934, null));
        this.b.addView(textView, euh.c(-2.0f, -1));
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.f3) {
            this.l1 = mk7.w1(this.k1).S1().T;
            this.o1.f();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.f(this.k1).b(this, ex7.f3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.k1).n(this, ex7.f3);
    }

    @Override // dz0
    public final boolean z() {
        return z0() > ((float) ((int) (((float) nm.q.y) * 0.5f)));
    }

    public final float z0() {
        int U;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            ch9 ch9Var = this.n1;
            if (i >= ch9Var.getChildCount()) {
                return measuredHeight;
            }
            View childAt = ch9Var.getChildAt(i);
            if (childAt != null && (U = RecyclerView.U(childAt)) != -1 && U > 0) {
                measuredHeight = Math.min(nm.V1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
            }
            i++;
        }
    }
}
