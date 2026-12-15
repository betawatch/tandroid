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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qy1 extends dha {
    public final /* synthetic */ ChatActivityEnterView I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy1(ChatActivityEnterView chatActivityEnterView, final Context context, final gw1 gw1Var, oj7 oj7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final cf cfVar, cyb cybVar) {
        super(context);
        this.I = chatActivityEnterView;
        this.b = true;
        this.c = (short) 150;
        this.f = -1L;
        this.j = new qo((int[]) null);
        e();
        this.A = new ArrayList();
        this.H = new ArrayList();
        this.s = peer;
        this.t = tL_channels_sendAsPeers;
        v86 v86Var = new v86((byte) 22, context, this);
        this.u = v86Var;
        v86Var.setLayoutParams(l3f.c(-2.0f, -2));
        setContentView(v86Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(R.drawable.popup_fixed_alert4).mutate();
        izb.x(v86Var, mutate, gyb.A8, cybVar, PorterDuff.Mode.MULTIPLY);
        v86Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        v86Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int width = (int) ((gw1Var == null ? bm.q.x : gw1Var.m1.getWidth()) * 0.75f);
        xga xgaVar = new xga(context, width, bm.M(450.0f));
        this.p = xgaVar;
        xgaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.q = textView;
        izb.X(textView, gyb.g5, cybVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(ki6.M0(2131745234, null));
        textView.setTypeface(bm.o(), 1);
        int M = bm.M(18.0f);
        textView.setPadding(M, bm.M(12.0f), M, bm.M(12.0f));
        xgaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<TLRPC.TL_sendAsPeer> arrayList = tL_channels_sendAsPeers.peers;
        gg9 gg9Var = new gg9(context, null);
        this.w = gg9Var;
        qb6 qb6Var = new qb6();
        this.x = qb6Var;
        gg9Var.setLayoutManager(qb6Var);
        gg9Var.setAdapter(new yga(cybVar, arrayList, oj7Var, width, peer));
        gg9Var.k(new zga(this));
        gg9Var.setOnItemClickListener(new uf9(arrayList, context, gw1Var, z, cfVar) { // from class: wga
            public final /* synthetic */ List b;
            public final /* synthetic */ Context c;
            public final /* synthetic */ gw1 d;
            public final /* synthetic */ cf e;

            {
                this.e = cfVar;
            }

            @Override // uf9
            public final void c(int i, View view) {
                qy1.this.k(this.b, this.c, this.d, this.e, view, i);
            }
        });
        gg9Var.setOverScrollMode(2);
        frameLayout.addView(gg9Var);
        View view = new View(context);
        this.v = view;
        Drawable drawable = context.getDrawable(R.drawable.header_shadow);
        drawable.setAlpha(uv7.i2);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, l3f.c(4.0f, -1));
        xgaVar.addView(frameLayout, l3f.c(-2.0f, -1));
        v86Var.addView(xgaVar);
    }

    @Override // dha, o8, android.widget.PopupWindow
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
            l(new pza[0]);
            chatActivityEnterView.q0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((pza) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
