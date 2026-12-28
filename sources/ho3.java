// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class ho3 extends LinearLayout implements uv7 {
    public final int a;
    public final cg0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public ho3(Context context) {
        super(context);
        this.a = b6f.w0;
        final byte b = 1;
        setOrientation(1);
        cke.h(aje.U6, null, this);
        go3 go3Var = new go3(context);
        go3Var.a = new Path();
        Paint paint = new Paint(1);
        go3Var.b = paint;
        final byte b2 = 0;
        paint.setColor(aje.v0(null, aje.X5, false));
        paint.setShadowLayer(nm.M(1.33f), 0.0f, nm.M(0.33f), 503316480);
        go3Var.setWillNotDraw(false);
        go3Var.setOrientation(1);
        go3Var.setPadding(nm.M(32.0f), nm.M(16.0f), nm.M(32.0f), nm.M(32.0f));
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        final fn3 fn3Var = (fn3) this;
        cg0Var.setOnClickListener(new View.OnClickListener() { // from class: fo3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                fn3 fn3Var2 = fn3Var;
                switch (b3) {
                    case 0:
                        fn3Var2.b.getImageReceiver().u0(false);
                        break;
                    default:
                        fn3Var2.f.L();
                        break;
                }
            }
        });
        a();
        go3Var.addView(cg0Var, nqh.r(yv7.N1, yv7.N1, 49));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        cke.X(textView, aje.A6, null);
        textView.setTypeface(nm.o());
        go3Var.addView(textView, nqh.t(-1, -2, 49, 0, 6, 0, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        cke.X(textView2, aje.s6, null);
        go3Var.addView(textView2, nqh.t(-1, -2, 49, 0, 7, 0, 0));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setGravity(17);
        textView3.setBackground(sie.f(aje.xi, 8.0f));
        textView3.setTextSize(1, 14.0f);
        cke.X(textView3, aje.Bi, null);
        textView3.setTypeface(nm.o());
        textView3.setPadding(nm.M(14.0f), nm.M(14.0f), nm.M(14.0f), nm.M(14.0f));
        textView3.setOnClickListener(new View.OnClickListener() { // from class: fo3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                fn3 fn3Var2 = fn3Var;
                switch (b3) {
                    case 0:
                        fn3Var2.b.getImageReceiver().u0(false);
                        break;
                    default:
                        fn3Var2.f.L();
                        break;
                }
            }
        });
        go3Var.addView(textView3, nqh.t(-1, -2, 49, 0, 18, 0, 0));
        addView(go3Var, nqh.o(-1, -2));
        set(null);
    }

    public final void a() {
        int i = this.a;
        TLRPC.TL_messages_stickerSet r0 = sy6.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            r0 = sy6.e0(i).p0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        TLRPC.Document document = (tL_messages_stickerSet == null || 1 >= tL_messages_stickerSet.documents.size()) ? null : tL_messages_stickerSet.documents.get(1);
        cg0 cg0Var = this.b;
        if (document == null) {
            sy6.e0(i).f1("tg_placeholders_android", false, tL_messages_stickerSet == null);
            cg0Var.getImageReceiver().f();
            return;
        }
        lob d = at3.d(document.thumbs, aje.U6, 0.2f, false);
        if (d != null) {
            d.d = 512;
            d.e = 512;
        }
        this.b.o(yt5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
        cg0Var.getImageReceiver().L(2);
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.f(this.a).b(this, yv7.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.a).n(this, yv7.A0);
    }

    public void set(TLRPC.RequestPeerType requestPeerType) {
        boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
        TextView textView = this.c;
        TextView textView2 = this.d;
        TextView textView3 = this.e;
        if (z) {
            textView.setText(ki6.M0(2131747713, null));
            textView2.setText(ki6.M0(2131747712, null));
            textView3.setVisibility(0);
            textView3.setText(ki6.M0(2131751675, null));
            return;
        }
        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) {
            textView.setText(ki6.M0(2131747709, null));
            textView2.setText(ki6.M0(2131747708, null));
            textView3.setVisibility(8);
        } else {
            textView.setText(ki6.M0(2131747711, null));
            textView2.setText(ki6.M0(2131747710, null));
            textView3.setVisibility(0);
            textView3.setText(ki6.M0(2131751669, null));
        }
    }
}
