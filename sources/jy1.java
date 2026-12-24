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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class jy1 extends zia {
    public final /* synthetic */ ChatActivityEnterView I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jy1(ChatActivityEnterView chatActivityEnterView, final Context context, final zv1 zv1Var, pk7 pk7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final cf cfVar, k0c k0cVar) {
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
        bm6 bm6Var = new bm6((byte) 21, context, this);
        this.u = bm6Var;
        bm6Var.setLayoutParams(o6f.c(-2.0f, -2));
        setContentView(bm6Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(R.drawable.popup_fixed_alert4).mutate();
        r1c.x(bm6Var, mutate, p0c.A8, k0cVar, PorterDuff.Mode.MULTIPLY);
        bm6Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        bm6Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int width = (int) ((zv1Var == null ? bm.q.x : zv1Var.n1.getWidth()) * 0.75f);
        tia tiaVar = new tia(context, width, bm.M(450.0f));
        this.p = tiaVar;
        tiaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.q = textView;
        r1c.X(textView, p0c.g5, k0cVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(wi6.M0(2131745184, null));
        textView.setTypeface(bm.o(), 1);
        int M = bm.M(18.0f);
        textView.setPadding(M, bm.M(12.0f), M, bm.M(12.0f));
        tiaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<TLRPC.TL_sendAsPeer> arrayList = tL_channels_sendAsPeers.peers;
        bi9 bi9Var = new bi9(context, null);
        this.w = bi9Var;
        cc6 cc6Var = new cc6();
        this.x = cc6Var;
        bi9Var.setLayoutManager(cc6Var);
        bi9Var.setAdapter(new uia(k0cVar, arrayList, pk7Var, width, peer));
        bi9Var.l(new via(this));
        bi9Var.setOnItemClickListener(new ph9(arrayList, context, zv1Var, z, cfVar) { // from class: sia
            public final /* synthetic */ List b;
            public final /* synthetic */ Context c;
            public final /* synthetic */ zv1 d;
            public final /* synthetic */ cf e;

            {
                this.e = cfVar;
            }

            @Override // ph9
            public final void e(int i, View view) {
                jy1.this.k(this.b, this.c, this.d, this.e, view, i);
            }
        });
        bi9Var.setOverScrollMode(2);
        frameLayout.addView(bi9Var);
        View view = new View(context);
        this.v = view;
        Drawable drawable = context.getDrawable(R.drawable.header_shadow);
        drawable.setAlpha(xw7.i2);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, o6f.c(4.0f, -1));
        tiaVar.addView(frameLayout, o6f.c(-2.0f, -1));
        bm6Var.addView(tiaVar);
    }

    @Override // zia, o8, android.widget.PopupWindow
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
            l(new l1b[0]);
            chatActivityEnterView.q0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((l1b) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
