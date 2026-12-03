// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class an3 extends LinearLayout implements as7 {
    public final int a;
    public final bf0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public an3(Context context) {
        super(context);
        this.a = ygc.t0;
        final byte b = 1;
        setOrientation(1);
        uub.h(wtb.a7, null, this);
        zm3 zm3Var = new zm3(context);
        zm3Var.a = new Path();
        Paint paint = new Paint(1);
        zm3Var.b = paint;
        final byte b2 = 0;
        paint.setColor(wtb.w0(null, wtb.d6, false));
        paint.setShadowLayer(pl.M(1.33f), 0.0f, pl.M(0.33f), 503316480);
        zm3Var.setWillNotDraw(false);
        zm3Var.setOrientation(1);
        zm3Var.setPadding(pl.M(32.0f), pl.M(16.0f), pl.M(32.0f), pl.M(32.0f));
        bf0 bf0Var = new bf0(context);
        this.b = bf0Var;
        final yl3 yl3Var = (yl3) this;
        bf0Var.setOnClickListener(new View.OnClickListener() { // from class: ym3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                yl3 yl3Var2 = yl3Var;
                switch (b3) {
                    case 0:
                        yl3Var2.b.getImageReceiver().w0(false);
                        break;
                    default:
                        yl3Var2.f.L();
                        break;
                }
            }
        });
        a();
        zm3Var.addView(bf0Var, sye.r(es7.N1, es7.N1, 49));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        uub.X(textView, wtb.G6, null);
        textView.setTypeface(pl.o());
        zm3Var.addView(textView, sye.t(-1, -2, 49, 0, 6, 0, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        uub.X(textView2, wtb.y6, null);
        zm3Var.addView(textView2, sye.t(-1, -2, 49, 0, 7, 0, 0));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setGravity(17);
        textView3.setBackground(otb.f(wtb.Fi, 8.0f));
        textView3.setTextSize(1, 14.0f);
        uub.X(textView3, wtb.Ji, null);
        textView3.setTypeface(pl.o());
        textView3.setPadding(pl.M(14.0f), pl.M(14.0f), pl.M(14.0f), pl.M(14.0f));
        textView3.setOnClickListener(new View.OnClickListener() { // from class: ym3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                yl3 yl3Var2 = yl3Var;
                switch (b3) {
                    case 0:
                        yl3Var2.b.getImageReceiver().w0(false);
                        break;
                    default:
                        yl3Var2.f.L();
                        break;
                }
            }
        });
        zm3Var.addView(textView3, sye.t(-1, -2, 49, 0, 18, 0, 0));
        addView(zm3Var, sye.o(-1, -2));
        set(null);
    }

    public final void a() {
        int i = this.a;
        TLRPC.TL_messages_stickerSet q0 = iw6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = iw6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        TLRPC.Document document = (tL_messages_stickerSet == null || 1 >= tL_messages_stickerSet.documents.size()) ? null : tL_messages_stickerSet.documents.get(1);
        bf0 bf0Var = this.b;
        if (document == null) {
            iw6.d0(i).e1("tg_placeholders_android", false, tL_messages_stickerSet == null);
            bf0Var.getImageReceiver().f();
            return;
        }
        cmb d = nr3.d(document.thumbs, wtb.a7, 0.2f, false);
        if (d != null) {
            d.e = 512;
            d.f = 512;
        }
        this.b.o(er5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
        bf0Var.getImageReceiver().M(2);
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.y0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.f(this.a).b(this, es7.y0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.a).n(this, es7.y0);
    }

    public void set(TLRPC.RequestPeerType requestPeerType) {
        boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
        TextView textView = this.c;
        TextView textView2 = this.d;
        TextView textView3 = this.e;
        if (z) {
            textView.setText(qf6.M0(2131747862, null));
            textView2.setText(qf6.M0(2131747861, null));
            textView3.setVisibility(0);
            textView3.setText(qf6.M0(2131751709, null));
            return;
        }
        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) {
            textView.setText(qf6.M0(2131747858, null));
            textView2.setText(qf6.M0(2131747857, null));
            textView3.setVisibility(8);
        } else {
            textView.setText(qf6.M0(2131747860, null));
            textView2.setText(qf6.M0(2131747859, null));
            textView3.setVisibility(0);
            textView3.setText(qf6.M0(2131751703, null));
        }
    }
}
