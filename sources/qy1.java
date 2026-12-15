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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qy1 extends bha {
    public final /* synthetic */ ChatActivityEnterView I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy1(ChatActivityEnterView chatActivityEnterView, final Context context, final gw1 gw1Var, mj7 mj7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final cf cfVar, ayb aybVar) {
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
        t86 t86Var = new t86((byte) 22, context, this);
        this.u = t86Var;
        t86Var.setLayoutParams(j3f.c(-2.0f, -2));
        setContentView(t86Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(R.drawable.popup_fixed_alert4).mutate();
        gzb.x(t86Var, mutate, eyb.A8, aybVar, PorterDuff.Mode.MULTIPLY);
        t86Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        t86Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int width = (int) ((gw1Var == null ? bm.q.x : gw1Var.m1.getWidth()) * 0.75f);
        vga vgaVar = new vga(context, width, bm.M(450.0f));
        this.p = vgaVar;
        vgaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.q = textView;
        gzb.X(textView, eyb.g5, aybVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(ii6.M0(2131745234, null));
        textView.setTypeface(bm.o(), 1);
        int M = bm.M(18.0f);
        textView.setPadding(M, bm.M(12.0f), M, bm.M(12.0f));
        vgaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<TLRPC.TL_sendAsPeer> arrayList = tL_channels_sendAsPeers.peers;
        eg9 eg9Var = new eg9(context, null);
        this.w = eg9Var;
        ob6 ob6Var = new ob6();
        this.x = ob6Var;
        eg9Var.setLayoutManager(ob6Var);
        eg9Var.setAdapter(new wga(aybVar, arrayList, mj7Var, width, peer));
        eg9Var.k(new xga(this));
        eg9Var.setOnItemClickListener(new sf9(arrayList, context, gw1Var, z, cfVar) { // from class: uga
            public final /* synthetic */ List b;
            public final /* synthetic */ Context c;
            public final /* synthetic */ gw1 d;
            public final /* synthetic */ cf e;

            {
                this.e = cfVar;
            }

            @Override // sf9
            public final void c(int i, View view) {
                qy1.this.k(this.b, this.c, this.d, this.e, view, i);
            }
        });
        eg9Var.setOverScrollMode(2);
        frameLayout.addView(eg9Var);
        View view = new View(context);
        this.v = view;
        Drawable drawable = context.getDrawable(R.drawable.header_shadow);
        drawable.setAlpha(sv7.i2);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, j3f.c(4.0f, -1));
        vgaVar.addView(frameLayout, j3f.c(-2.0f, -1));
        t86Var.addView(vgaVar);
    }

    @Override // bha, o8, android.widget.PopupWindow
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
            l(new nza[0]);
            chatActivityEnterView.q0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((nza) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
