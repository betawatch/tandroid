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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ky1 extends mda {
    public final /* synthetic */ ChatActivityEnterView H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky1(ChatActivityEnterView chatActivityEnterView, final Context context, final bw1 bw1Var, yg7 yg7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final pe peVar, rtb rtbVar) {
        super(context);
        this.H = chatActivityEnterView;
        this.b = true;
        this.c = (short) 150;
        this.f = -1L;
        this.j = new bo((int[]) null);
        e();
        this.z = new ArrayList();
        this.G = new ArrayList();
        this.r = peer;
        this.s = tL_channels_sendAsPeers;
        z56 z56Var = new z56((byte) 22, context, this);
        this.t = z56Var;
        z56Var.setLayoutParams(sye.c(-2.0f, -2));
        setContentView(z56Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(R.drawable.popup_fixed_alert4).mutate();
        uub.x(z56Var, mutate, wtb.G8, rtbVar, PorterDuff.Mode.MULTIPLY);
        z56Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        z56Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int width = (int) ((bw1Var == null ? ol.q.x : bw1Var.m1.getWidth()) * 0.75f);
        gda gdaVar = new gda(context, width, ol.M(450.0f));
        this.o = gdaVar;
        gdaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.p = textView;
        uub.X(textView, wtb.m5, rtbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(of6.M0(2131745315, null));
        textView.setTypeface(ol.o(), 1);
        int M = ol.M(18.0f);
        textView.setPadding(M, ol.M(12.0f), M, ol.M(12.0f));
        gdaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<TLRPC.TL_sendAsPeer> arrayList = tL_channels_sendAsPeers.peers;
        lc9 lc9Var = new lc9(context, null);
        this.v = lc9Var;
        u86 u86Var = new u86();
        this.w = u86Var;
        lc9Var.setLayoutManager(u86Var);
        lc9Var.setAdapter(new hda(rtbVar, arrayList, yg7Var, width, peer));
        lc9Var.j(new ida(this));
        lc9Var.setOnItemClickListener(new zb9(arrayList, context, bw1Var, z, peVar) { // from class: fda
            public final /* synthetic */ List b;
            public final /* synthetic */ Context c;
            public final /* synthetic */ bw1 d;
            public final /* synthetic */ pe e;

            {
                this.e = peVar;
            }

            @Override // zb9
            public final void c(int i, View view) {
                ky1.this.k(this.b, this.c, this.d, this.e, view, i);
            }
        });
        lc9Var.setOverScrollMode(2);
        frameLayout.addView(lc9Var);
        View view = new View(context);
        this.u = view;
        Drawable drawable = context.getDrawable(R.drawable.header_shadow);
        drawable.setAlpha(ds7.i2);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, sye.c(4.0f, -1));
        gdaVar.addView(frameLayout, sye.c(-2.0f, -1));
        z56Var.addView(gdaVar);
    }

    @Override // mda, m8, android.widget.PopupWindow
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
            l(new mva[0]);
            chatActivityEnterView.q0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mva) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
