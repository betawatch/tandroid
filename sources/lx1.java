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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class lx1 extends oaa {
    public final /* synthetic */ ChatActivityEnterView H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lx1(ChatActivityEnterView chatActivityEnterView, final Context context, final cv1 cv1Var, ce7 ce7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final he heVar, kqb kqbVar) {
        super(context);
        this.H = chatActivityEnterView;
        this.b = true;
        this.c = (short) 150;
        this.f = -1L;
        this.j = new on(null);
        e();
        this.z = new ArrayList();
        this.G = new ArrayList();
        this.r = peer;
        this.s = tL_channels_sendAsPeers;
        f36 f36Var = new f36((byte) 22, context, this);
        this.t = f36Var;
        f36Var.setLayoutParams(que.c(-2.0f, -2));
        setContentView(f36Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(R.drawable.popup_fixed_alert4).mutate();
        nrb.x(f36Var, mutate, pqb.G8, kqbVar, PorterDuff.Mode.MULTIPLY);
        f36Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        f36Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int width = (int) ((cv1Var == null ? gl.q.x : cv1Var.m1.getWidth()) * 0.75f);
        iaa iaaVar = new iaa(context, width, gl.M(450.0f));
        this.o = iaaVar;
        iaaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.p = textView;
        nrb.X(textView, pqb.m5, kqbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(sc6.M0(2131745320, null));
        textView.setTypeface(gl.o(), 1);
        int M = gl.M(18.0f);
        textView.setPadding(M, gl.M(12.0f), M, gl.M(12.0f));
        iaaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<TLRPC.TL_sendAsPeer> arrayList = tL_channels_sendAsPeers.peers;
        l99 l99Var = new l99(context, null);
        this.v = l99Var;
        a66 a66Var = new a66();
        this.w = a66Var;
        l99Var.setLayoutManager(a66Var);
        l99Var.setAdapter(new jaa(kqbVar, arrayList, ce7Var, width, peer));
        l99Var.j(new kaa(this));
        l99Var.setOnItemClickListener(new z89(arrayList, context, cv1Var, z, heVar) { // from class: haa
            public final /* synthetic */ List b;
            public final /* synthetic */ Context c;
            public final /* synthetic */ cv1 d;
            public final /* synthetic */ he e;

            {
                this.e = heVar;
            }

            @Override // z89
            public final void e(int i, View view) {
                lx1.this.k(this.b, this.c, this.d, this.e, view, i);
            }
        });
        l99Var.setOverScrollMode(2);
        frameLayout.addView(l99Var);
        View view = new View(context);
        this.u = view;
        Drawable drawable = context.getDrawable(R.drawable.header_shadow);
        drawable.setAlpha(ep7.i2);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, que.c(4.0f, -1));
        iaaVar.addView(frameLayout, que.c(-2.0f, -1));
        f36Var.addView(iaaVar);
    }

    @Override // oaa, m8, android.widget.PopupWindow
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
            l(new hsa[0]);
            chatActivityEnterView.q0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((hsa) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
