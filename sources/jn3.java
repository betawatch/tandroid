// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class jn3 extends LinearLayout implements zu7 {
    public final int a;
    public final lf0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public jn3(Context context) {
        super(context);
        this.a = njc.t0;
        final byte b = 1;
        setOrientation(1);
        lxb.h(nwb.a7, null, this);
        in3 in3Var = new in3(context);
        in3Var.a = new Path();
        Paint paint = new Paint(1);
        in3Var.b = paint;
        final byte b2 = 0;
        paint.setColor(nwb.x0(null, nwb.d6, false));
        paint.setShadowLayer(bm.M(1.33f), 0.0f, bm.M(0.33f), 503316480);
        in3Var.setWillNotDraw(false);
        in3Var.setOrientation(1);
        in3Var.setPadding(bm.M(32.0f), bm.M(16.0f), bm.M(32.0f), bm.M(32.0f));
        lf0 lf0Var = new lf0(context);
        this.b = lf0Var;
        final hm3 hm3Var = (hm3) this;
        lf0Var.setOnClickListener(new View.OnClickListener() { // from class: hn3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                hm3 hm3Var2 = hm3Var;
                switch (b3) {
                    case 0:
                        hm3Var2.b.getImageReceiver().w0(false);
                        break;
                    default:
                        hm3Var2.f.L();
                        break;
                }
            }
        });
        a();
        in3Var.addView(lf0Var, k1f.r(dv7.N1, dv7.N1, 49));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        lxb.X(textView, nwb.G6, null);
        textView.setTypeface(bm.o());
        in3Var.addView(textView, k1f.t(-1, -2, 49, 0, 6, 0, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        lxb.X(textView2, nwb.y6, null);
        in3Var.addView(textView2, k1f.t(-1, -2, 49, 0, 7, 0, 0));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setGravity(17);
        textView3.setBackground(ewb.f(nwb.Di, 8.0f));
        textView3.setTextSize(1, 14.0f);
        lxb.X(textView3, nwb.Hi, null);
        textView3.setTypeface(bm.o());
        textView3.setPadding(bm.M(14.0f), bm.M(14.0f), bm.M(14.0f), bm.M(14.0f));
        textView3.setOnClickListener(new View.OnClickListener() { // from class: hn3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                hm3 hm3Var2 = hm3Var;
                switch (b3) {
                    case 0:
                        hm3Var2.b.getImageReceiver().w0(false);
                        break;
                    default:
                        hm3Var2.f.L();
                        break;
                }
            }
        });
        in3Var.addView(textView3, k1f.t(-1, -2, 49, 0, 18, 0, 0));
        addView(in3Var, k1f.o(-1, -2));
        set(null);
    }

    public final void a() {
        int i = this.a;
        TLRPC.TL_messages_stickerSet q0 = dy6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = dy6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        TLRPC.Document document = (tL_messages_stickerSet == null || 1 >= tL_messages_stickerSet.documents.size()) ? null : tL_messages_stickerSet.documents.get(1);
        lf0 lf0Var = this.b;
        if (document == null) {
            dy6.d0(i).e1("tg_placeholders_android", false, tL_messages_stickerSet == null);
            lf0Var.getImageReceiver().f();
            return;
        }
        tob d = vr3.d(document.thumbs, nwb.a7, 0.2f, false);
        if (d != null) {
            d.e = 512;
            d.f = 512;
        }
        this.b.o(ws5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
        lf0Var.getImageReceiver().M(2);
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.f(this.a).b(this, dv7.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(this.a).n(this, dv7.A0);
    }

    public void set(TLRPC.RequestPeerType requestPeerType) {
        boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
        TextView textView = this.c;
        TextView textView2 = this.d;
        TextView textView3 = this.e;
        if (z) {
            textView.setText(kh6.M0(2131747814, null));
            textView2.setText(kh6.M0(2131747813, null));
            textView3.setVisibility(0);
            textView3.setText(kh6.M0(2131751710, null));
            return;
        }
        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) {
            textView.setText(kh6.M0(2131747810, null));
            textView2.setText(kh6.M0(2131747809, null));
            textView3.setVisibility(8);
        } else {
            textView.setText(kh6.M0(2131747812, null));
            textView2.setText(kh6.M0(2131747811, null));
            textView3.setVisibility(0);
            textView3.setText(kh6.M0(2131751704, null));
        }
    }
}
