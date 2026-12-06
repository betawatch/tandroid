// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class fn3 extends LinearLayout implements ut7 {
    public final int a;
    public final gf0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public fn3(Context context) {
        super(context);
        this.a = uic.t0;
        final byte b = 1;
        setOrientation(1);
        qwb.h(svb.a7, null, this);
        en3 en3Var = new en3(context);
        en3Var.a = new Path();
        Paint paint = new Paint(1);
        en3Var.b = paint;
        final byte b2 = 0;
        paint.setColor(svb.x0(null, svb.d6, false));
        paint.setShadowLayer(ul.M(1.33f), 0.0f, ul.M(0.33f), 503316480);
        en3Var.setWillNotDraw(false);
        en3Var.setOrientation(1);
        en3Var.setPadding(ul.M(32.0f), ul.M(16.0f), ul.M(32.0f), ul.M(32.0f));
        gf0 gf0Var = new gf0(context);
        this.b = gf0Var;
        final dm3 dm3Var = (dm3) this;
        gf0Var.setOnClickListener(new View.OnClickListener() { // from class: dn3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                dm3 dm3Var2 = dm3Var;
                switch (b3) {
                    case 0:
                        dm3Var2.b.getImageReceiver().w0(false);
                        break;
                    default:
                        dm3Var2.f.L();
                        break;
                }
            }
        });
        a();
        en3Var.addView(gf0Var, n0f.r(yt7.N1, yt7.N1, 49));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        qwb.X(textView, svb.G6, null);
        textView.setTypeface(ul.o());
        en3Var.addView(textView, n0f.t(-1, -2, 49, 0, 6, 0, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        qwb.X(textView2, svb.y6, null);
        en3Var.addView(textView2, n0f.t(-1, -2, 49, 0, 7, 0, 0));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setGravity(17);
        textView3.setBackground(jvb.f(svb.Di, 8.0f));
        textView3.setTextSize(1, 14.0f);
        qwb.X(textView3, svb.Hi, null);
        textView3.setTypeface(ul.o());
        textView3.setPadding(ul.M(14.0f), ul.M(14.0f), ul.M(14.0f), ul.M(14.0f));
        textView3.setOnClickListener(new View.OnClickListener() { // from class: dn3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                dm3 dm3Var2 = dm3Var;
                switch (b3) {
                    case 0:
                        dm3Var2.b.getImageReceiver().w0(false);
                        break;
                    default:
                        dm3Var2.f.L();
                        break;
                }
            }
        });
        en3Var.addView(textView3, n0f.t(-1, -2, 49, 0, 18, 0, 0));
        addView(en3Var, n0f.o(-1, -2));
        set(null);
    }

    public final void a() {
        int i = this.a;
        TLRPC.TL_messages_stickerSet q0 = yw6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = yw6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        TLRPC.Document document = (tL_messages_stickerSet == null || 1 >= tL_messages_stickerSet.documents.size()) ? null : tL_messages_stickerSet.documents.get(1);
        gf0 gf0Var = this.b;
        if (document == null) {
            yw6.d0(i).e1("tg_placeholders_android", false, tL_messages_stickerSet == null);
            gf0Var.getImageReceiver().f();
            return;
        }
        xnb d = sr3.d(document.thumbs, svb.a7, 0.2f, false);
        if (d != null) {
            d.e = 512;
            d.f = 512;
        }
        this.b.o(sr5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
        gf0Var.getImageReceiver().M(2);
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.f(this.a).b(this, yt7.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.a).n(this, yt7.A0);
    }

    public void set(TLRPC.RequestPeerType requestPeerType) {
        boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
        TextView textView = this.c;
        TextView textView2 = this.d;
        TextView textView3 = this.e;
        if (z) {
            textView.setText(fg6.M0(2131747823, null));
            textView2.setText(fg6.M0(2131747822, null));
            textView3.setVisibility(0);
            textView3.setText(fg6.M0(2131751710, null));
            return;
        }
        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) {
            textView.setText(fg6.M0(2131747819, null));
            textView2.setText(fg6.M0(2131747818, null));
            textView3.setVisibility(8);
        } else {
            textView.setText(fg6.M0(2131747821, null));
            textView2.setText(fg6.M0(2131747820, null));
            textView3.setVisibility(0);
            textView3.setText(fg6.M0(2131751704, null));
        }
    }
}
