// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class ml3 extends LinearLayout implements ap7 {
    public final int a;
    public final de0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public ml3(Context context) {
        super(context);
        this.a = pdc.t0;
        final byte b = 1;
        setOrientation(1);
        nrb.h(pqb.a7, null, this);
        ll3 ll3Var = new ll3(context);
        ll3Var.a = new Path();
        Paint paint = new Paint(1);
        ll3Var.b = paint;
        final byte b2 = 0;
        paint.setColor(pqb.w0(null, pqb.d6, false));
        paint.setShadowLayer(gl.M(1.33f), 0.0f, gl.M(0.33f), 503316480);
        ll3Var.setWillNotDraw(false);
        ll3Var.setOrientation(1);
        ll3Var.setPadding(gl.M(32.0f), gl.M(16.0f), gl.M(32.0f), gl.M(32.0f));
        de0 de0Var = new de0(context);
        this.b = de0Var;
        final kk3 kk3Var = (kk3) this;
        de0Var.setOnClickListener(new View.OnClickListener() { // from class: kl3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                kk3 kk3Var2 = kk3Var;
                switch (b3) {
                    case 0:
                        kk3Var2.b.getImageReceiver().w0(false);
                        break;
                    default:
                        kk3Var2.f.L();
                        break;
                }
            }
        });
        a();
        ll3Var.addView(de0Var, que.r(ep7.N1, ep7.N1, 49));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        nrb.X(textView, pqb.G6, null);
        textView.setTypeface(gl.o());
        ll3Var.addView(textView, que.t(-1, -2, 49, 0, 6, 0, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        nrb.X(textView2, pqb.y6, null);
        ll3Var.addView(textView2, que.t(-1, -2, 49, 0, 7, 0, 0));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setGravity(17);
        textView3.setBackground(gqb.f(pqb.Fi, 8.0f));
        textView3.setTextSize(1, 14.0f);
        nrb.X(textView3, pqb.Ji, null);
        textView3.setTypeface(gl.o());
        textView3.setPadding(gl.M(14.0f), gl.M(14.0f), gl.M(14.0f), gl.M(14.0f));
        textView3.setOnClickListener(new View.OnClickListener() { // from class: kl3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                kk3 kk3Var2 = kk3Var;
                switch (b3) {
                    case 0:
                        kk3Var2.b.getImageReceiver().w0(false);
                        break;
                    default:
                        kk3Var2.f.L();
                        break;
                }
            }
        });
        ll3Var.addView(textView3, que.t(-1, -2, 49, 0, 18, 0, 0));
        addView(ll3Var, que.o(-1, -2));
        set(null);
    }

    public final void a() {
        int i = this.a;
        TLRPC.TL_messages_stickerSet q0 = ot6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = ot6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        TLRPC.Document document = (tL_messages_stickerSet == null || 1 >= tL_messages_stickerSet.documents.size()) ? null : tL_messages_stickerSet.documents.get(1);
        de0 de0Var = this.b;
        if (document == null) {
            ot6.d0(i).e1("tg_placeholders_android", false, tL_messages_stickerSet == null);
            de0Var.getImageReceiver().f();
            return;
        }
        wib d = vp3.d(document.thumbs, pqb.a7, 0.2f, false);
        if (d != null) {
            d.e = 512;
            d.f = 512;
        }
        this.b.o(io5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
        de0Var.getImageReceiver().M(2);
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.y0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ep7.f(this.a).b(this, ep7.y0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.f(this.a).n(this, ep7.y0);
    }

    public void set(TLRPC.RequestPeerType requestPeerType) {
        boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
        TextView textView = this.c;
        TextView textView2 = this.d;
        TextView textView3 = this.e;
        if (z) {
            textView.setText(sc6.M0(2131747867, null));
            textView2.setText(sc6.M0(2131747866, null));
            textView3.setVisibility(0);
            textView3.setText(sc6.M0(2131751709, null));
            return;
        }
        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) {
            textView.setText(sc6.M0(2131747863, null));
            textView2.setText(sc6.M0(2131747862, null));
            textView3.setVisibility(8);
        } else {
            textView.setText(sc6.M0(2131747865, null));
            textView2.setText(sc6.M0(2131747864, null));
            textView3.setVisibility(0);
            textView3.setText(sc6.M0(2131751703, null));
        }
    }
}
