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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qy1 extends xga {
    public final /* synthetic */ ChatActivityEnterView I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy1(ChatActivityEnterView chatActivityEnterView, final Context context, final gw1 gw1Var, ij7 ij7Var, final boolean z, TLRPC.Peer peer, TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers, final cf cfVar, rxb rxbVar) {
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
        q86 q86Var = new q86((byte) 22, context, this);
        this.u = q86Var;
        q86Var.setLayoutParams(x2f.c(-2.0f, -2));
        setContentView(q86Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(R.drawable.popup_fixed_alert4).mutate();
        xyb.x(q86Var, mutate, vxb.A8, rxbVar, PorterDuff.Mode.MULTIPLY);
        q86Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        q86Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int width = (int) ((gw1Var == null ? bm.q.x : gw1Var.m1.getWidth()) * 0.75f);
        rga rgaVar = new rga(context, width, bm.M(450.0f));
        this.p = rgaVar;
        rgaVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.q = textView;
        xyb.X(textView, vxb.g5, rxbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(fi6.M0(2131745234, null));
        textView.setTypeface(bm.o(), 1);
        int M = bm.M(18.0f);
        textView.setPadding(M, bm.M(12.0f), M, bm.M(12.0f));
        rgaVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<TLRPC.TL_sendAsPeer> arrayList = tL_channels_sendAsPeers.peers;
        ag9 ag9Var = new ag9(context, null);
        this.w = ag9Var;
        lb6 lb6Var = new lb6();
        this.x = lb6Var;
        ag9Var.setLayoutManager(lb6Var);
        ag9Var.setAdapter(new sga(rxbVar, arrayList, ij7Var, width, peer));
        ag9Var.k(new tga(this));
        ag9Var.setOnItemClickListener(new of9(arrayList, context, gw1Var, z, cfVar) { // from class: qga
            public final /* synthetic */ List b;
            public final /* synthetic */ Context c;
            public final /* synthetic */ gw1 d;
            public final /* synthetic */ cf e;

            {
                this.e = cfVar;
            }

            @Override // of9
            public final void c(int i, View view) {
                qy1.this.k(this.b, this.c, this.d, this.e, view, i);
            }
        });
        ag9Var.setOverScrollMode(2);
        frameLayout.addView(ag9Var);
        View view = new View(context);
        this.v = view;
        Drawable drawable = context.getDrawable(R.drawable.header_shadow);
        drawable.setAlpha(ov7.i2);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, x2f.c(4.0f, -1));
        rgaVar.addView(frameLayout, x2f.c(-2.0f, -1));
        q86Var.addView(rgaVar);
    }

    @Override // xga, o8, android.widget.PopupWindow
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
            l(new jza[0]);
            chatActivityEnterView.q0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((jza) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
