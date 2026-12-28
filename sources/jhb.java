// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class jhb extends dz0 implements uv7 {
    public final int k1;
    public ArrayList l1;
    public final p5c m1;
    public final kf9 n1;
    public final vc o1;
    public final TextView p1;

    public jhb(Context context, final int i, boolean z, p5c p5cVar, final d8f d8fVar, final wie wieVar) {
        super(1, wieVar, context, false);
        D();
        gj7.w1(i).S1().T();
        this.k1 = i;
        this.l1 = gj7.w1(i).S1().T;
        this.m1 = p5cVar;
        this.b = new fq0(this, context, wieVar);
        kf9 kf9Var = new kf9(context, wieVar);
        this.n1 = kf9Var;
        int i2 = this.v0;
        kf9Var.setPadding(i2, 0, i2, 0);
        vc vcVar = new vc(this, (byte) 19);
        this.o1 = vcVar;
        kf9Var.setAdapter(vcVar);
        kf9Var.setLayoutManager(new tb6());
        this.b.addView(kf9Var, nqh.e(-1, -1, yv7.D1));
        kf9Var.setOnItemClickListener(new ye9() { // from class: ihb
            @Override // ye9
            public final void f(int i3, View view) {
                if (i3 <= 1) {
                    return;
                }
                jhb jhbVar = jhb.this;
                p5c p5cVar2 = (p5c) jhbVar.l1.get(i3 - 2);
                long j = p5cVar2.channel_id;
                d8f d8fVar2 = d8fVar;
                if (j == 0 && p5cVar2.chat_id == 0) {
                    d8fVar2.a(p5cVar2);
                    jhbVar.dismiss();
                    return;
                }
                Context context2 = jhbVar.getContext();
                wie wieVar2 = wieVar;
                ze zeVar = new ze(3, wieVar2, context2);
                zeVar.r(200L);
                gj7.w1(i).S1().j(fj3.m(p5cVar2), new bg7(zeVar, d8fVar2, p5cVar2, (byte) 17), true, wieVar2);
                jhbVar.dismiss();
            }
        });
        kf9Var.setOnScrollListener(new hsa(this, (byte) 8));
        TextView textView = new TextView(getContext());
        this.p1 = textView;
        cke.X(textView, aje.A6, wieVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(nm.M(22.0f) + this.v0, nm.M(2.0f), nm.M(22.0f) + this.v0, nm.M(14.0f));
        cke.h(aje.b5, wieVar, textView);
        textView.setTypeface(nm.o());
        textView.setText(ki6.M0(z ? 2131743967 : 2131743968, null));
        this.b.addView(textView, nqh.c(-2.0f, -1));
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.f3) {
            this.l1 = gj7.w1(this.k1).S1().T;
            this.o1.f();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.f(this.k1).b(this, yv7.f3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.k1).n(this, yv7.f3);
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
            kf9 kf9Var = this.n1;
            if (i >= kf9Var.getChildCount()) {
                return measuredHeight;
            }
            View childAt = kf9Var.getChildAt(i);
            if (childAt != null && (U = RecyclerView.U(childAt)) != -1 && U > 0) {
                measuredHeight = Math.min(nm.V1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
            }
            i++;
        }
    }
}
