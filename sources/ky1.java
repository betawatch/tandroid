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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ky1 extends nda {
    public final /* synthetic */ ChatActivityEnterView H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky1(ChatActivityEnterView chatActivityEnterView, final Context context, final bw1 bw1Var, zg7 zg7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final pe peVar, stb stbVar) {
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
        a66 a66Var = new a66((byte) 22, context, this);
        this.t = a66Var;
        a66Var.setLayoutParams(tye.c(-2.0f, -2));
        setContentView(a66Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(R.drawable.popup_fixed_alert4).mutate();
        vub.x(a66Var, mutate, xtb.G8, stbVar, PorterDuff.Mode.MULTIPLY);
        a66Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        a66Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int width = (int) ((bw1Var == null ? ol.q.x : bw1Var.m1.getWidth()) * 0.75f);
        hda hdaVar = new hda(context, width, ol.M(450.0f));
        this.o = hdaVar;
        hdaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.p = textView;
        vub.X(textView, xtb.m5, stbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(pf6.M0(2131745315, null));
        textView.setTypeface(ol.o(), 1);
        int M = ol.M(18.0f);
        textView.setPadding(M, ol.M(12.0f), M, ol.M(12.0f));
        hdaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<TLRPC.TL_sendAsPeer> arrayList = tL_channels_sendAsPeers.peers;
        mc9 mc9Var = new mc9(context, null);
        this.v = mc9Var;
        v86 v86Var = new v86();
        this.w = v86Var;
        mc9Var.setLayoutManager(v86Var);
        mc9Var.setAdapter(new ida(stbVar, arrayList, zg7Var, width, peer));
        mc9Var.j(new jda(this));
        mc9Var.setOnItemClickListener(new ac9(arrayList, context, bw1Var, z, peVar) { // from class: gda
            public final /* synthetic */ List b;
            public final /* synthetic */ Context c;
            public final /* synthetic */ bw1 d;
            public final /* synthetic */ pe e;

            {
                this.e = peVar;
            }

            @Override // ac9
            public final void c(int i, View view) {
                ky1.this.k(this.b, this.c, this.d, this.e, view, i);
            }
        });
        mc9Var.setOverScrollMode(2);
        frameLayout.addView(mc9Var);
        View view = new View(context);
        this.u = view;
        Drawable drawable = context.getDrawable(R.drawable.header_shadow);
        drawable.setAlpha(es7.i2);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, tye.c(4.0f, -1));
        hdaVar.addView(frameLayout, tye.c(-2.0f, -1));
        a66Var.addView(hdaVar);
    }

    @Override // nda, m8, android.widget.PopupWindow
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
            l(new nva[0]);
            chatActivityEnterView.q0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((nva) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
