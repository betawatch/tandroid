// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class m02 extends oqa {
    public final /* synthetic */ ChatActivityEnterView I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m02(ChatActivityEnterView chatActivityEnterView, final Context context, final yx1 yx1Var, pq7 pq7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final eg egVar, h8c h8cVar) {
        super(context);
        this.I = chatActivityEnterView;
        this.b = true;
        this.c = (short) 150;
        this.f = -1L;
        this.j = new rp((int[]) null);
        e();
        this.A = new ArrayList();
        this.H = new ArrayList();
        this.s = peer;
        this.t = tL_channels_sendAsPeers;
        if6 if6Var = new if6((byte) 22, context, this);
        this.u = if6Var;
        if6Var.setLayoutParams(mgf.c(-2.0f, -2));
        setContentView(if6Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(R.drawable.popup_fixed_alert4).mutate();
        n9c.x(if6Var, mutate, l8c.A8, h8cVar, PorterDuff.Mode.MULTIPLY);
        if6Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        if6Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int width = (int) ((yx1Var == null ? cn.q.x : yx1Var.q1.getWidth()) * 0.75f);
        iqa iqaVar = new iqa(context, width, cn.M(450.0f));
        this.p = iqaVar;
        iqaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.q = textView;
        n9c.X(textView, l8c.g5, h8cVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(xo6.M0(2131745153, null));
        textView.setTypeface(cn.o(), 1);
        int M = cn.M(18.0f);
        textView.setPadding(M, cn.M(12.0f), M, cn.M(12.0f));
        iqaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<TLRPC.TL_sendAsPeer> arrayList = tL_channels_sendAsPeers.peers;
        uo9 uo9Var = new uo9(context, null);
        this.w = uo9Var;
        di6 di6Var = new di6();
        this.x = di6Var;
        uo9Var.setLayoutManager(di6Var);
        uo9Var.setAdapter(new jqa(h8cVar, arrayList, pq7Var, width, peer));
        uo9Var.l(new kqa(this));
        uo9Var.setOnItemClickListener(new io9(arrayList, context, yx1Var, z, egVar) { // from class: hqa
            public final /* synthetic */ List b;
            public final /* synthetic */ Context c;
            public final /* synthetic */ yx1 d;
            public final /* synthetic */ eg e;

            {
                this.e = egVar;
            }

            @Override // io9
            public final void d(int i, View view) {
                m02.this.k(this.b, this.c, this.d, this.e, view, i);
            }
        });
        uo9Var.setOverScrollMode(2);
        frameLayout.addView(uo9Var);
        View view = new View(context);
        this.v = view;
        Drawable drawable = context.getDrawable(R.drawable.header_shadow);
        drawable.setAlpha(j38.i2);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, mgf.c(4.0f, -1));
        iqaVar.addView(frameLayout, mgf.c(-2.0f, -1));
        if6Var.addView(iqaVar);
    }

    @Override // oqa, o8, android.widget.PopupWindow
    public final void dismiss() {
        ArrayList arrayList = this.A;
        ChatActivityEnterView chatActivityEnterView = this.I;
        if (chatActivityEnterView.u0 != this) {
            super.dismiss();
            return;
        }
        chatActivityEnterView.u0 = null;
        int i = 0;
        if (!this.r) {
            l(new g9b[0]);
            chatActivityEnterView.t0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((g9b) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
