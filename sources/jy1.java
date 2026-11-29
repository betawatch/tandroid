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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class jy1 extends uaa {
    public final /* synthetic */ ChatActivityEnterView H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jy1(ChatActivityEnterView chatActivityEnterView, final Context context, final zv1 zv1Var, ye7 ye7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final jf jfVar, wqb wqbVar) {
        super(context);
        this.H = chatActivityEnterView;
        this.b = true;
        this.c = (short) 150;
        this.f = -1L;
        this.j = new qo((int[]) null);
        e();
        this.z = new ArrayList();
        this.G = new ArrayList();
        this.r = peer;
        this.s = tL_channels_sendAsPeers;
        a46 a46Var = new a46((byte) 22, context, this);
        this.t = a46Var;
        a46Var.setLayoutParams(dve.c(-2.0f, -2));
        setContentView(a46Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(R.drawable.popup_fixed_alert4).mutate();
        asb.x(a46Var, mutate, brb.G8, wqbVar, PorterDuff.Mode.MULTIPLY);
        a46Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        a46Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int width = (int) ((zv1Var == null ? hm.q.x : zv1Var.m1.getWidth()) * 0.75f);
        oaa oaaVar = new oaa(context, width, hm.L(450.0f));
        this.o = oaaVar;
        oaaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.p = textView;
        asb.X(textView, brb.m5, wqbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(nd6.M0(2131745296, null));
        textView.setTypeface(hm.o(), 1);
        int L = hm.L(18.0f);
        textView.setPadding(L, hm.L(12.0f), L, hm.L(12.0f));
        oaaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<TLRPC.TL_sendAsPeer> arrayList = tL_channels_sendAsPeers.peers;
        u99 u99Var = new u99(context, null);
        this.v = u99Var;
        v66 v66Var = new v66();
        this.w = v66Var;
        u99Var.setLayoutManager(v66Var);
        u99Var.setAdapter(new paa(wqbVar, arrayList, ye7Var, width, peer));
        u99Var.j(new qaa(this));
        u99Var.setOnItemClickListener(new i99(arrayList, context, zv1Var, z, jfVar) { // from class: maa
            public final /* synthetic */ List b;
            public final /* synthetic */ Context c;
            public final /* synthetic */ zv1 d;
            public final /* synthetic */ jf e;

            {
                this.e = jfVar;
            }

            @Override // i99
            public final void d(int i, View view) {
                jy1.this.k(this.b, this.c, this.d, this.e, view, i);
            }
        });
        u99Var.setOverScrollMode(2);
        frameLayout.addView(u99Var);
        View view = new View(context);
        this.u = view;
        Drawable drawable = context.getDrawable(R.drawable.header_shadow);
        drawable.setAlpha(op7.i2);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, dve.c(4.0f, -1));
        oaaVar.addView(frameLayout, dve.c(-2.0f, -1));
        a46Var.addView(oaaVar);
    }

    @Override // uaa, m8, android.widget.PopupWindow
    public final void dismiss() {
        ArrayList arrayList = this.z;
        ChatActivityEnterView chatActivityEnterView = this.H;
        if (chatActivityEnterView.r0 != this) {
            super.dismiss();
            return;
        }
        chatActivityEnterView.r0 = null;
        int i = 0;
        if (!this.q) {
            l(new qsa[0]);
            chatActivityEnterView.q0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((qsa) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
