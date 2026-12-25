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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class k02 extends opa {
    public final /* synthetic */ ChatActivityEnterView I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k02(ChatActivityEnterView chatActivityEnterView, final Context context, final wx1 wx1Var, cq7 cq7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final eg egVar, z6c z6cVar) {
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
        ff6 ff6Var = new ff6((byte) 22, context, this);
        this.u = ff6Var;
        ff6Var.setLayoutParams(eff.c(-2.0f, -2));
        setContentView(ff6Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(R.drawable.popup_fixed_alert4).mutate();
        f8c.x(ff6Var, mutate, d7c.A8, z6cVar, PorterDuff.Mode.MULTIPLY);
        ff6Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        ff6Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int width = (int) ((wx1Var == null ? cn.q.x : wx1Var.q1.getWidth()) * 0.75f);
        ipa ipaVar = new ipa(context, width, cn.M(450.0f));
        this.p = ipaVar;
        ipaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.q = textView;
        f8c.X(textView, d7c.g5, z6cVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(uo6.M0(2131745156, null));
        textView.setTypeface(cn.o(), 1);
        int M = cn.M(18.0f);
        textView.setPadding(M, cn.M(12.0f), M, cn.M(12.0f));
        ipaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<TLRPC.TL_sendAsPeer> arrayList = tL_channels_sendAsPeers.peers;
        un9 un9Var = new un9(context, null);
        this.w = un9Var;
        bi6 bi6Var = new bi6();
        this.x = bi6Var;
        un9Var.setLayoutManager(bi6Var);
        un9Var.setAdapter(new jpa(z6cVar, arrayList, cq7Var, width, peer));
        un9Var.l(new kpa(this));
        un9Var.setOnItemClickListener(new in9(arrayList, context, wx1Var, z, egVar) { // from class: hpa
            public final /* synthetic */ List b;
            public final /* synthetic */ Context c;
            public final /* synthetic */ wx1 d;
            public final /* synthetic */ eg e;

            {
                this.e = egVar;
            }

            @Override // in9
            public final void d(int i, View view) {
                k02.this.k(this.b, this.c, this.d, this.e, view, i);
            }
        });
        un9Var.setOverScrollMode(2);
        frameLayout.addView(un9Var);
        View view = new View(context);
        this.v = view;
        Drawable drawable = context.getDrawable(R.drawable.header_shadow);
        drawable.setAlpha(v28.i2);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, eff.c(4.0f, -1));
        ipaVar.addView(frameLayout, eff.c(-2.0f, -1));
        ff6Var.addView(ipaVar);
    }

    @Override // opa, o8, android.widget.PopupWindow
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
            l(new h8b[0]);
            chatActivityEnterView.t0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((h8b) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
