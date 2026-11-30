// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class ol3 extends LinearLayout implements hq7 {
    public final int a;
    public final de0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public ol3(Context context) {
        super(context);
        this.a = wec.t0;
        final byte b = 1;
        setOrientation(1);
        vsb.h(xrb.a7, null, this);
        nl3 nl3Var = new nl3(context);
        nl3Var.a = new Path();
        Paint paint = new Paint(1);
        nl3Var.b = paint;
        final byte b2 = 0;
        paint.setColor(xrb.w0(null, xrb.d6, false));
        paint.setShadowLayer(hl.M(1.33f), 0.0f, hl.M(0.33f), 503316480);
        nl3Var.setWillNotDraw(false);
        nl3Var.setOrientation(1);
        nl3Var.setPadding(hl.M(32.0f), hl.M(16.0f), hl.M(32.0f), hl.M(32.0f));
        de0 de0Var = new de0(context);
        this.b = de0Var;
        final mk3 mk3Var = (mk3) this;
        de0Var.setOnClickListener(new View.OnClickListener() { // from class: ml3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                mk3 mk3Var2 = mk3Var;
                switch (b3) {
                    case 0:
                        mk3Var2.b.getImageReceiver().w0(false);
                        break;
                    default:
                        mk3Var2.f.L();
                        break;
                }
            }
        });
        a();
        nl3Var.addView(de0Var, rwe.r(lq7.N1, lq7.N1, 49));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        vsb.X(textView, xrb.G6, null);
        textView.setTypeface(hl.o());
        nl3Var.addView(textView, rwe.t(-1, -2, 49, 0, 6, 0, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        vsb.X(textView2, xrb.y6, null);
        nl3Var.addView(textView2, rwe.t(-1, -2, 49, 0, 7, 0, 0));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setGravity(17);
        textView3.setBackground(prb.f(xrb.Fi, 8.0f));
        textView3.setTextSize(1, 14.0f);
        vsb.X(textView3, xrb.Ji, null);
        textView3.setTypeface(hl.o());
        textView3.setPadding(hl.M(14.0f), hl.M(14.0f), hl.M(14.0f), hl.M(14.0f));
        textView3.setOnClickListener(new View.OnClickListener() { // from class: ml3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                mk3 mk3Var2 = mk3Var;
                switch (b3) {
                    case 0:
                        mk3Var2.b.getImageReceiver().w0(false);
                        break;
                    default:
                        mk3Var2.f.L();
                        break;
                }
            }
        });
        nl3Var.addView(textView3, rwe.t(-1, -2, 49, 0, 18, 0, 0));
        addView(nl3Var, rwe.o(-1, -2));
        set(null);
    }

    public final void a() {
        int i = this.a;
        TLRPC.TL_messages_stickerSet q0 = qu6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = qu6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        TLRPC.Document document = (tL_messages_stickerSet == null || 1 >= tL_messages_stickerSet.documents.size()) ? null : tL_messages_stickerSet.documents.get(1);
        de0 de0Var = this.b;
        if (document == null) {
            qu6.d0(i).e1("tg_placeholders_android", false, tL_messages_stickerSet == null);
            de0Var.getImageReceiver().f();
            return;
        }
        dkb d = yp3.d(document.thumbs, xrb.a7, 0.2f, false);
        if (d != null) {
            d.e = 512;
            d.f = 512;
        }
        this.b.o(mp5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
        de0Var.getImageReceiver().M(2);
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.y0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.f(this.a).b(this, lq7.y0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.a).n(this, lq7.y0);
    }

    public void set(TLRPC.RequestPeerType requestPeerType) {
        boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
        TextView textView = this.c;
        TextView textView2 = this.d;
        TextView textView3 = this.e;
        if (z) {
            textView.setText(xd6.M0(2131747867, null));
            textView2.setText(xd6.M0(2131747866, null));
            textView3.setVisibility(0);
            textView3.setText(xd6.M0(2131751709, null));
            return;
        }
        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) {
            textView.setText(xd6.M0(2131747863, null));
            textView2.setText(xd6.M0(2131747862, null));
            textView3.setVisibility(8);
        } else {
            textView.setText(xd6.M0(2131747865, null));
            textView2.setText(xd6.M0(2131747864, null));
            textView3.setVisibility(0);
            textView3.setText(xd6.M0(2131751703, null));
        }
    }
}
