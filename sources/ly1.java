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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ly1 extends nda {
    public final /* synthetic */ ChatActivityEnterView H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ly1(ChatActivityEnterView chatActivityEnterView, final Context context, final cw1 cw1Var, ah7 ah7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final qe qeVar, stb stbVar) {
        super(context);
        this.H = chatActivityEnterView;
        this.b = true;
        this.c = (short) 150;
        this.f = -1L;
        this.j = new co((int[]) null);
        e();
        this.z = new ArrayList();
        this.G = new ArrayList();
        this.r = peer;
        this.s = tL_channels_sendAsPeers;
        b66 b66Var = new b66((byte) 22, context, this);
        this.t = b66Var;
        b66Var.setLayoutParams(sye.c(-2.0f, -2));
        setContentView(b66Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(R.drawable.popup_fixed_alert4).mutate();
        uub.x(b66Var, mutate, wtb.G8, stbVar, PorterDuff.Mode.MULTIPLY);
        b66Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        b66Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int width = (int) ((cw1Var == null ? pl.q.x : cw1Var.m1.getWidth()) * 0.75f);
        hda hdaVar = new hda(context, width, pl.M(450.0f));
        this.o = hdaVar;
        hdaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.p = textView;
        uub.X(textView, wtb.m5, stbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(qf6.M0(2131745313, null));
        textView.setTypeface(pl.o(), 1);
        int M = pl.M(18.0f);
        textView.setPadding(M, pl.M(12.0f), M, pl.M(12.0f));
        hdaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<TLRPC.TL_sendAsPeer> arrayList = tL_channels_sendAsPeers.peers;
        mc9 mc9Var = new mc9(context, null);
        this.v = mc9Var;
        w86 w86Var = new w86();
        this.w = w86Var;
        mc9Var.setLayoutManager(w86Var);
        mc9Var.setAdapter(new ida(stbVar, arrayList, ah7Var, width, peer));
        mc9Var.j(new jda(this));
        mc9Var.setOnItemClickListener(new ac9(arrayList, context, cw1Var, z, qeVar) { // from class: gda
            public final /* synthetic */ List b;
            public final /* synthetic */ Context c;
            public final /* synthetic */ cw1 d;
            public final /* synthetic */ qe e;

            {
                this.e = qeVar;
            }

            @Override // ac9
            public final void c(int i, View view) {
                ly1.this.k(this.b, this.c, this.d, this.e, view, i);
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
        frameLayout.addView(view, sye.c(4.0f, -1));
        hdaVar.addView(frameLayout, sye.c(-2.0f, -1));
        b66Var.addView(hdaVar);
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
