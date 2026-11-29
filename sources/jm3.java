// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class jm3 extends LinearLayout implements kp7 {
    public final int a;
    public final df0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public jm3(Context context) {
        super(context);
        this.a = aec.t0;
        final byte b = 1;
        setOrientation(1);
        asb.h(brb.a7, null, this);
        im3 im3Var = new im3(context);
        im3Var.a = new Path();
        Paint paint = new Paint(1);
        im3Var.b = paint;
        final byte b2 = 0;
        paint.setColor(brb.w0(null, brb.d6, false));
        paint.setShadowLayer(hm.L(1.33f), 0.0f, hm.L(0.33f), 503316480);
        im3Var.setWillNotDraw(false);
        im3Var.setOrientation(1);
        im3Var.setPadding(hm.L(32.0f), hm.L(16.0f), hm.L(32.0f), hm.L(32.0f));
        df0 df0Var = new df0(context);
        this.b = df0Var;
        final hl3 hl3Var = (hl3) this;
        df0Var.setOnClickListener(new View.OnClickListener() { // from class: hm3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                hl3 hl3Var2 = hl3Var;
                switch (b3) {
                    case 0:
                        hl3Var2.b.getImageReceiver().w0(false);
                        break;
                    default:
                        hl3Var2.f.L();
                        break;
                }
            }
        });
        a();
        im3Var.addView(df0Var, dve.r(op7.N1, op7.N1, 49));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        asb.X(textView, brb.G6, null);
        textView.setTypeface(hm.o());
        im3Var.addView(textView, dve.t(-1, -2, 49, 0, 6, 0, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        asb.X(textView2, brb.y6, null);
        im3Var.addView(textView2, dve.t(-1, -2, 49, 0, 7, 0, 0));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setGravity(17);
        textView3.setBackground(sqb.f(brb.Fi, 8.0f));
        textView3.setTextSize(1, 14.0f);
        asb.X(textView3, brb.Ji, null);
        textView3.setTypeface(hm.o());
        textView3.setPadding(hm.L(14.0f), hm.L(14.0f), hm.L(14.0f), hm.L(14.0f));
        textView3.setOnClickListener(new View.OnClickListener() { // from class: hm3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                hl3 hl3Var2 = hl3Var;
                switch (b3) {
                    case 0:
                        hl3Var2.b.getImageReceiver().w0(false);
                        break;
                    default:
                        hl3Var2.f.L();
                        break;
                }
            }
        });
        im3Var.addView(textView3, dve.t(-1, -2, 49, 0, 18, 0, 0));
        addView(im3Var, dve.o(-1, -2));
        set(null);
    }

    public final void a() {
        int i = this.a;
        TLRPC.TL_messages_stickerSet q0 = iu6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = iu6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        TLRPC.Document document = (tL_messages_stickerSet == null || 1 >= tL_messages_stickerSet.documents.size()) ? null : tL_messages_stickerSet.documents.get(1);
        df0 df0Var = this.b;
        if (document == null) {
            iu6.d0(i).e1("tg_placeholders_android", false, tL_messages_stickerSet == null);
            df0Var.getImageReceiver().f();
            return;
        }
        gjb d = sq3.d(document.thumbs, brb.a7, 0.2f, false);
        if (d != null) {
            d.e = 512;
            d.f = 512;
        }
        this.b.o(ep5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
        df0Var.getImageReceiver().M(2);
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.y0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.f(this.a).b(this, op7.y0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.a).n(this, op7.y0);
    }

    public void set(TLRPC.RequestPeerType requestPeerType) {
        boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
        TextView textView = this.c;
        TextView textView2 = this.d;
        TextView textView3 = this.e;
        if (z) {
            textView.setText(nd6.M0(2131747843, null));
            textView2.setText(nd6.M0(2131747842, null));
            textView3.setVisibility(0);
            textView3.setText(nd6.M0(2131751685, null));
            return;
        }
        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) {
            textView.setText(nd6.M0(2131747839, null));
            textView2.setText(nd6.M0(2131747838, null));
            textView3.setVisibility(8);
        } else {
            textView.setText(nd6.M0(2131747841, null));
            textView2.setText(nd6.M0(2131747840, null));
            textView3.setVisibility(0);
            textView3.setText(nd6.M0(2131751679, null));
        }
    }
}
