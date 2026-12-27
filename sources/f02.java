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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class f02 extends gqa {
    public final /* synthetic */ ChatActivityEnterView I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f02(ChatActivityEnterView chatActivityEnterView, final Context context, final rx1 rx1Var, kq7 kq7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final dg dgVar, krd krdVar) {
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
        af6 af6Var = new af6((byte) 22, context, this);
        this.u = af6Var;
        af6Var.setLayoutParams(tzg.c(-2.0f, -2));
        setContentView(af6Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(R.drawable.popup_fixed_alert4).mutate();
        qsd.x(af6Var, mutate, ord.A8, krdVar, PorterDuff.Mode.MULTIPLY);
        af6Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        af6Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int width = (int) ((rx1Var == null ? an.q.x : rx1Var.q1.getWidth()) * 0.75f);
        aqa aqaVar = new aqa(context, width, an.M(450.0f));
        this.p = aqaVar;
        aqaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.q = textView;
        qsd.X(textView, ord.g5, krdVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(qo6.M0(2131745156, null));
        textView.setTypeface(an.o(), 1);
        int M = an.M(18.0f);
        textView.setPadding(M, an.M(12.0f), M, an.M(12.0f));
        aqaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<s8c> arrayList = tL_channels_sendAsPeers.peers;
        oo9 oo9Var = new oo9(context, null);
        this.w = oo9Var;
        xh6 xh6Var = new xh6();
        this.x = xh6Var;
        oo9Var.setLayoutManager(xh6Var);
        oo9Var.setAdapter(new bqa(krdVar, arrayList, kq7Var, width, peer));
        oo9Var.l(new cqa(this));
        oo9Var.setOnItemClickListener(new co9(arrayList, context, rx1Var, z, dgVar) { // from class: zpa
            public final /* synthetic */ List b;
            public final /* synthetic */ Context c;
            public final /* synthetic */ rx1 d;
            public final /* synthetic */ dg e;

            {
                this.e = dgVar;
            }

            @Override // co9
            public final void e(int i, View view) {
                f02.this.k(this.b, this.c, this.d, this.e, view, i);
            }
        });
        oo9Var.setOverScrollMode(2);
        frameLayout.addView(oo9Var);
        View view = new View(context);
        this.v = view;
        Drawable drawable = context.getDrawable(R.drawable.header_shadow);
        drawable.setAlpha(e38.i2);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, tzg.c(4.0f, -1));
        aqaVar.addView(frameLayout, tzg.c(-2.0f, -1));
        af6Var.addView(aqaVar);
    }

    @Override // gqa, o8, android.widget.PopupWindow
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
            l(new z8b[0]);
            chatActivityEnterView.t0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((z8b) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
