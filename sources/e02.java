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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class e02 extends hpa {
    public final /* synthetic */ ChatActivityEnterView I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e02(ChatActivityEnterView chatActivityEnterView, final Context context, final qx1 qx1Var, wp7 wp7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final dg dgVar, bqd bqdVar) {
        super(context);
        this.I = chatActivityEnterView;
        this.b = true;
        this.c = (short) 150;
        this.f = -1L;
        this.j = new pp((int[]) null);
        e();
        this.A = new ArrayList();
        this.H = new ArrayList();
        this.s = peer;
        this.t = tL_channels_sendAsPeers;
        ye6 ye6Var = new ye6((byte) 22, context, this);
        this.u = ye6Var;
        ye6Var.setLayoutParams(hyg.c(-2.0f, -2));
        setContentView(ye6Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(R.drawable.popup_fixed_alert4).mutate();
        hrd.x(ye6Var, mutate, fqd.A8, bqdVar, PorterDuff.Mode.MULTIPLY);
        ye6Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        ye6Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int width = (int) ((qx1Var == null ? an.q.x : qx1Var.q1.getWidth()) * 0.75f);
        bpa bpaVar = new bpa(context, width, an.M(450.0f));
        this.p = bpaVar;
        bpaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.q = textView;
        hrd.X(textView, fqd.g5, bqdVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(oo6.M0(2131745156, null));
        textView.setTypeface(an.o(), 1);
        int M = an.M(18.0f);
        textView.setPadding(M, an.M(12.0f), M, an.M(12.0f));
        bpaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<k7c> arrayList = tL_channels_sendAsPeers.peers;
        pn9 pn9Var = new pn9(context, null);
        this.w = pn9Var;
        vh6 vh6Var = new vh6();
        this.x = vh6Var;
        pn9Var.setLayoutManager(vh6Var);
        pn9Var.setAdapter(new cpa(bqdVar, arrayList, wp7Var, width, peer));
        pn9Var.l(new dpa(this));
        pn9Var.setOnItemClickListener(new dn9(arrayList, context, qx1Var, z, dgVar) { // from class: apa
            public final /* synthetic */ List b;
            public final /* synthetic */ Context c;
            public final /* synthetic */ qx1 d;
            public final /* synthetic */ dg e;

            {
                this.e = dgVar;
            }

            @Override // dn9
            public final void e(int i, View view) {
                e02.this.k(this.b, this.c, this.d, this.e, view, i);
            }
        });
        pn9Var.setOverScrollMode(2);
        frameLayout.addView(pn9Var);
        View view = new View(context);
        this.v = view;
        Drawable drawable = context.getDrawable(R.drawable.header_shadow);
        drawable.setAlpha(q28.i2);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, hyg.c(4.0f, -1));
        bpaVar.addView(frameLayout, hyg.c(-2.0f, -1));
        ye6Var.addView(bpaVar);
    }

    @Override // hpa, o8, android.widget.PopupWindow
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
            l(new a8b[0]);
            chatActivityEnterView.t0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((a8b) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
