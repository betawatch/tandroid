// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class hlb extends ry0 implements tw7 {
    public final int h1;
    public ArrayList i1;
    public final TLRPC.InputPeer j1;
    public final bi9 k1;
    public final glb l1;
    public final TextView m1;

    public hlb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final cqc cqcVar, final k0c k0cVar) {
        super(1, k0cVar, context, false);
        F();
        pk7.u1(i).Q1().T();
        this.h1 = i;
        this.i1 = pk7.u1(i).Q1().T;
        this.j1 = inputPeer;
        this.b = new elb(this, context, k0cVar);
        bi9 bi9Var = new bi9(context, k0cVar);
        this.k1 = bi9Var;
        int i2 = this.s0;
        bi9Var.setPadding(i2, 0, i2, 0);
        glb glbVar = new glb(this);
        this.l1 = glbVar;
        bi9Var.setAdapter(glbVar);
        bi9Var.setLayoutManager(new cc6());
        this.b.addView(bi9Var, n6f.e(-1, -1, xw7.D1));
        bi9Var.setOnItemClickListener(new ph9() { // from class: dlb
            @Override // ph9
            public final void e(int i3, View view) {
                if (i3 <= 1) {
                    return;
                }
                hlb hlbVar = hlb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) hlbVar.i1.get(i3 - 2);
                long j = inputPeer2.channel_id;
                cqc cqcVar2 = cqcVar;
                if (j == 0 && inputPeer2.chat_id == 0) {
                    cqcVar2.a(inputPeer2);
                    hlbVar.dismiss();
                    return;
                }
                Context context2 = hlbVar.getContext();
                k0c k0cVar2 = k0cVar;
                de deVar = new de(3, k0cVar2, context2);
                deVar.r(200L);
                pk7.u1(i).Q1().j(qi3.m(inputPeer2), new dv7((Object) deVar, (Object) cqcVar2, (Object) inputPeer2, (byte) 16), true, k0cVar2);
                hlbVar.dismiss();
            }
        });
        bi9Var.setOnScrollListener(new flb(this));
        TextView textView = new TextView(getContext());
        this.m1 = textView;
        r1c.X(textView, p0c.A6, k0cVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(bm.M(22.0f) + this.s0, bm.M(2.0f), bm.M(22.0f) + this.s0, bm.M(14.0f));
        r1c.h(p0c.b5, k0cVar, textView);
        textView.setTypeface(bm.o());
        textView.setText(wi6.M0(z ? 2131743995 : 2131743996, null));
        this.b.addView(textView, n6f.c(-2.0f, -1));
    }

    @Override // ry0
    public final boolean A() {
        return z0() > ((float) ((int) (((float) bm.q.y) * 0.5f)));
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.f3) {
            this.i1 = pk7.u1(this.h1).Q1().T;
            this.l1.f();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.f(this.h1).b(this, xw7.f3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.h1).n(this, xw7.f3);
    }

    public final float z0() {
        int U;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            bi9 bi9Var = this.k1;
            if (i >= bi9Var.getChildCount()) {
                return measuredHeight;
            }
            View childAt = bi9Var.getChildAt(i);
            if (childAt != null && (U = RecyclerView.U(childAt)) != -1 && U > 0) {
                measuredHeight = Math.min(bm.V1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
            }
            i++;
        }
    }
}
