// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class qhb extends vy0 implements zu7 {
    public final int h1;
    public ArrayList i1;
    public final TLRPC.InputPeer j1;
    public final hf9 k1;
    public final phb l1;
    public final TextView m1;

    public qhb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final glc glcVar, final iwb iwbVar) {
        super(1, iwbVar, context, false);
        G();
        xi7.s1(i).O1().T();
        this.h1 = i;
        this.i1 = xi7.s1(i).O1().T;
        this.j1 = inputPeer;
        this.b = new nhb(this, context, iwbVar);
        hf9 hf9Var = new hf9(context, iwbVar);
        this.k1 = hf9Var;
        int i2 = this.s0;
        hf9Var.setPadding(i2, 0, i2, 0);
        phb phbVar = new phb(this);
        this.l1 = phbVar;
        hf9Var.setAdapter(phbVar);
        hf9Var.setLayoutManager(new ra6());
        this.b.addView(hf9Var, k1f.e(-1, -1, dv7.D1));
        hf9Var.setOnItemClickListener(new ve9() { // from class: mhb
            @Override // ve9
            public final void d(int i3, View view) {
                if (i3 <= 1) {
                    return;
                }
                qhb qhbVar = qhb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) qhbVar.i1.get(i3 - 2);
                long j = inputPeer2.channel_id;
                glc glcVar2 = glcVar;
                if (j == 0 && inputPeer2.chat_id == 0) {
                    glcVar2.a(inputPeer2);
                    qhbVar.dismiss();
                    return;
                }
                Context context2 = qhbVar.getContext();
                iwb iwbVar2 = iwbVar;
                de deVar = new de(3, iwbVar2, context2);
                deVar.r(200L);
                xi7.s1(i).O1().j(gi3.m(inputPeer2), new cg7((Object) deVar, (Object) glcVar2, (Object) inputPeer2, (byte) 14), true, iwbVar2);
                qhbVar.dismiss();
            }
        });
        hf9Var.setOnScrollListener(new ohb(this));
        TextView textView = new TextView(getContext());
        this.m1 = textView;
        lxb.X(textView, nwb.G6, iwbVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(bm.M(22.0f) + this.s0, bm.M(2.0f), bm.M(22.0f) + this.s0, bm.M(14.0f));
        lxb.h(nwb.h5, iwbVar, textView);
        textView.setTypeface(bm.o());
        textView.setText(kh6.M0(z ? 2131744104 : 2131744105, null));
        this.b.addView(textView, k1f.c(-2.0f, -1));
    }

    @Override // vy0
    public final boolean A() {
        return y0() > ((float) ((int) (((float) bm.q.y) * 0.5f)));
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.f3) {
            this.i1 = xi7.s1(this.h1).O1().T;
            this.l1.f();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.f(this.h1).b(this, dv7.f3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(this.h1).n(this, dv7.f3);
    }

    public final float y0() {
        int S;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            hf9 hf9Var = this.k1;
            if (i >= hf9Var.getChildCount()) {
                return measuredHeight;
            }
            View childAt = hf9Var.getChildAt(i);
            if (childAt != null && (S = RecyclerView.S(childAt)) != -1 && S > 0) {
                measuredHeight = Math.min(bm.U1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
            }
            i++;
        }
    }
}
