// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class hjb extends vy0 implements ov7 {
    public final int h1;
    public ArrayList i1;
    public final TLRPC.InputPeer j1;
    public final eg9 k1;
    public final gjb l1;
    public final TextView m1;

    public hjb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final zmc zmcVar, final ayb aybVar) {
        super(1, aybVar, context, false);
        G();
        mj7.s1(i).O1().T();
        this.h1 = i;
        this.i1 = mj7.s1(i).O1().T;
        this.j1 = inputPeer;
        this.b = new ejb(this, context, aybVar);
        eg9 eg9Var = new eg9(context, aybVar);
        this.k1 = eg9Var;
        int i2 = this.s0;
        eg9Var.setPadding(i2, 0, i2, 0);
        gjb gjbVar = new gjb(this);
        this.l1 = gjbVar;
        eg9Var.setAdapter(gjbVar);
        eg9Var.setLayoutManager(new ob6());
        this.b.addView(eg9Var, j3f.e(-1, -1, sv7.D1));
        eg9Var.setOnItemClickListener(new sf9() { // from class: djb
            @Override // sf9
            public final void c(int i3, View view) {
                if (i3 <= 1) {
                    return;
                }
                hjb hjbVar = hjb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) hjbVar.i1.get(i3 - 2);
                long j = inputPeer2.channel_id;
                zmc zmcVar2 = zmcVar;
                if (j == 0 && inputPeer2.chat_id == 0) {
                    zmcVar2.a(inputPeer2);
                    hjbVar.dismiss();
                    return;
                }
                Context context2 = hjbVar.getContext();
                ayb aybVar2 = aybVar;
                de deVar = new de(3, aybVar2, context2);
                deVar.r(200L);
                mj7.s1(i).O1().j(si3.m(inputPeer2), new yt7((Object) deVar, (Object) zmcVar2, (Object) inputPeer2, (byte) 13), true, aybVar2);
                hjbVar.dismiss();
            }
        });
        eg9Var.setOnScrollListener(new fjb(this));
        TextView textView = new TextView(getContext());
        this.m1 = textView;
        gzb.X(textView, eyb.A6, aybVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(bm.M(22.0f) + this.s0, bm.M(2.0f), bm.M(22.0f) + this.s0, bm.M(14.0f));
        gzb.h(eyb.b5, aybVar, textView);
        textView.setTypeface(bm.o());
        textView.setText(ii6.M0(z ? 2131744074 : 2131744075, null));
        this.b.addView(textView, j3f.c(-2.0f, -1));
    }

    @Override // vy0
    public final boolean A() {
        return y0() > ((float) ((int) (((float) bm.q.y) * 0.5f)));
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.f3) {
            this.i1 = mj7.s1(this.h1).O1().T;
            this.l1.f();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        sv7.f(this.h1).b(this, sv7.f3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sv7.f(this.h1).n(this, sv7.f3);
    }

    public final float y0() {
        int T;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            eg9 eg9Var = this.k1;
            if (i >= eg9Var.getChildCount()) {
                return measuredHeight;
            }
            View childAt = eg9Var.getChildAt(i);
            if (childAt != null && (T = RecyclerView.T(childAt)) != -1 && T > 0) {
                measuredHeight = Math.min(bm.U1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
            }
            i++;
        }
    }
}
