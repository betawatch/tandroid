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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class py1 extends ffa {
    public final /* synthetic */ ChatActivityEnterView I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py1(ChatActivityEnterView chatActivityEnterView, final Context context, final gw1 gw1Var, qh7 qh7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final we weVar, nvb nvbVar) {
        super(context);
        this.I = chatActivityEnterView;
        this.b = true;
        this.c = (short) 150;
        this.f = -1L;
        this.j = new io((int[]) null);
        e();
        this.A = new ArrayList();
        this.H = new ArrayList();
        this.s = peer;
        this.t = tL_channels_sendAsPeers;
        p66 p66Var = new p66((byte) 22, context, this);
        this.u = p66Var;
        p66Var.setLayoutParams(n0f.c(-2.0f, -2));
        setContentView(p66Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(R.drawable.popup_fixed_alert4).mutate();
        qwb.x(p66Var, mutate, svb.G8, nvbVar, PorterDuff.Mode.MULTIPLY);
        p66Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        p66Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int width = (int) ((gw1Var == null ? ul.q.x : gw1Var.m1.getWidth()) * 0.75f);
        zea zeaVar = new zea(context, width, ul.M(450.0f));
        this.p = zeaVar;
        zeaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.q = textView;
        qwb.X(textView, svb.m5, nvbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(fg6.M0(2131745273, null));
        textView.setTypeface(ul.o(), 1);
        int M = ul.M(18.0f);
        textView.setPadding(M, ul.M(12.0f), M, ul.M(12.0f));
        zeaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<TLRPC.TL_sendAsPeer> arrayList = tL_channels_sendAsPeers.peers;
        ce9 ce9Var = new ce9(context, null);
        this.w = ce9Var;
        l96 l96Var = new l96();
        this.x = l96Var;
        ce9Var.setLayoutManager(l96Var);
        ce9Var.setAdapter(new afa(nvbVar, arrayList, qh7Var, width, peer));
        ce9Var.j(new bfa(this));
        ce9Var.setOnItemClickListener(new qd9(arrayList, context, gw1Var, z, weVar) { // from class: yea
            public final /* synthetic */ List b;
            public final /* synthetic */ Context c;
            public final /* synthetic */ gw1 d;
            public final /* synthetic */ we e;

            {
                this.e = weVar;
            }

            @Override // qd9
            public final void d(int i, View view) {
                py1.this.k(this.b, this.c, this.d, this.e, view, i);
            }
        });
        ce9Var.setOverScrollMode(2);
        frameLayout.addView(ce9Var);
        View view = new View(context);
        this.v = view;
        Drawable drawable = context.getDrawable(R.drawable.header_shadow);
        drawable.setAlpha(yt7.i2);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, n0f.c(4.0f, -1));
        zeaVar.addView(frameLayout, n0f.c(-2.0f, -1));
        p66Var.addView(zeaVar);
    }

    @Override // ffa, o8, android.widget.PopupWindow
    public final void dismiss() {
        ArrayList arrayList = this.A;
        ChatActivityEnterView chatActivityEnterView = this.I;
        if (chatActivityEnterView.r0 != this) {
            super.dismiss();
            return;
        }
        chatActivityEnterView.r0 = null;
        int i = 0;
        if (!this.r) {
            l(new jxa[0]);
            chatActivityEnterView.q0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((jxa) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
