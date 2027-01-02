// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class q6b extends ny0 implements fq7 {
    public final int k1;
    public ArrayList l1;
    public final r2c m1;
    public final a89 n1;
    public final xc o1;
    public final TextView p1;

    public q6b(Context context, final int i, boolean z, r2c r2cVar, final xjf xjfVar, final ave aveVar) {
        super(1, aveVar, context, false);
        D();
        rd7.w1(i).S1().T();
        this.k1 = i;
        this.l1 = rd7.w1(i).S1().T;
        this.m1 = r2cVar;
        this.b = new up0(this, context, aveVar);
        a89 a89Var = new a89(context, aveVar);
        this.n1 = a89Var;
        int i2 = this.v0;
        a89Var.setPadding(i2, 0, i2, 0);
        xc xcVar = new xc(this, (byte) 25);
        this.o1 = xcVar;
        a89Var.setAdapter(xcVar);
        a89Var.setLayoutManager(new h66());
        this.b.addView(a89Var, f2i.e(-1, -1, jq7.D1));
        a89Var.setOnItemClickListener(new o79() { // from class: p6b
            @Override // o79
            public final void f(int i3, View view) {
                if (i3 <= 1) {
                    return;
                }
                q6b q6bVar = q6b.this;
                r2c r2cVar2 = (r2c) q6bVar.l1.get(i3 - 2);
                long j = r2cVar2.channel_id;
                xjf xjfVar2 = xjfVar;
                if (j == 0 && r2cVar2.chat_id == 0) {
                    xjfVar2.a(r2cVar2);
                    q6bVar.dismiss();
                    return;
                }
                Context context2 = q6bVar.getContext();
                ave aveVar2 = aveVar;
                bf bfVar = new bf(3, aveVar2, context2);
                bfVar.r(200L);
                rd7.w1(i).S1().j(pth.m(r2cVar2), new rq6(bfVar, xjfVar2, r2cVar2, (byte) 19), true, aveVar2);
                q6bVar.dismiss();
            }
        });
        a89Var.setOnScrollListener(new uha(this, (byte) 9));
        TextView textView = new TextView(getContext());
        this.p1 = textView;
        fwe.X(textView, eve.A6, aveVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(pm.M(22.0f) + this.v0, pm.M(2.0f), pm.M(22.0f) + this.v0, pm.M(14.0f));
        fwe.h(eve.b5, aveVar, textView);
        textView.setTypeface(pm.o());
        textView.setText(md6.M0(z ? 2131743878 : 2131743879, null));
        this.b.addView(textView, f2i.c(-2.0f, -1));
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.f3) {
            this.l1 = rd7.w1(this.k1).S1().T;
            this.o1.f();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.f(this.k1).b(this, jq7.f3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.f(this.k1).n(this, jq7.f3);
    }

    @Override // ny0
    public final boolean z() {
        return z0() > ((float) ((int) (((float) pm.q.y) * 0.5f)));
    }

    public final float z0() {
        int U;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            a89 a89Var = this.n1;
            if (i >= a89Var.getChildCount()) {
                return measuredHeight;
            }
            View childAt = a89Var.getChildAt(i);
            if (childAt != null && (U = RecyclerView.U(childAt)) != -1 && U > 0) {
                measuredHeight = Math.min(pm.V1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
            }
            i++;
        }
    }
}
