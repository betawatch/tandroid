// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class or3 extends LinearLayout implements f38 {
    public final int a;
    public final yg0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public or3(Context context) {
        super(context);
        this.a = hwc.w0;
        final byte b = 1;
        setOrientation(1);
        n9c.h(l8c.U6, null, this);
        nr3 nr3Var = new nr3(context);
        nr3Var.a = new Path();
        Paint paint = new Paint(1);
        nr3Var.b = paint;
        final byte b2 = 0;
        paint.setColor(l8c.v0(null, l8c.X5, false));
        paint.setShadowLayer(cn.M(1.33f), 0.0f, cn.M(0.33f), 503316480);
        nr3Var.setWillNotDraw(false);
        nr3Var.setOrientation(1);
        nr3Var.setPadding(cn.M(32.0f), cn.M(16.0f), cn.M(32.0f), cn.M(32.0f));
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        final mq3 mq3Var = (mq3) this;
        yg0Var.setOnClickListener(new View.OnClickListener() { // from class: mr3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                mq3 mq3Var2 = mq3Var;
                switch (b3) {
                    case 0:
                        mq3Var2.b.getImageReceiver().v0(false);
                        break;
                    default:
                        mq3Var2.f.L();
                        break;
                }
            }
        });
        a();
        nr3Var.addView(yg0Var, mgf.r(j38.N1, j38.N1, 49));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        n9c.X(textView, l8c.A6, null);
        textView.setTypeface(cn.o());
        nr3Var.addView(textView, mgf.t(-1, -2, 49, 0, 6, 0, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        n9c.X(textView2, l8c.s6, null);
        nr3Var.addView(textView2, mgf.t(-1, -2, 49, 0, 7, 0, 0));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setGravity(17);
        textView3.setBackground(d8c.f(l8c.xi, 8.0f));
        textView3.setTextSize(1, 14.0f);
        n9c.X(textView3, l8c.Bi, null);
        textView3.setTypeface(cn.o());
        textView3.setPadding(cn.M(14.0f), cn.M(14.0f), cn.M(14.0f), cn.M(14.0f));
        textView3.setOnClickListener(new View.OnClickListener() { // from class: mr3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                mq3 mq3Var2 = mq3Var;
                switch (b3) {
                    case 0:
                        mq3Var2.b.getImageReceiver().v0(false);
                        break;
                    default:
                        mq3Var2.f.L();
                        break;
                }
            }
        });
        nr3Var.addView(textView3, mgf.t(-1, -2, 49, 0, 18, 0, 0));
        addView(nr3Var, mgf.o(-1, -2));
        set(null);
    }

    public final void a() {
        int i = this.a;
        TLRPC.TL_messages_stickerSet r0 = x57.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            r0 = x57.e0(i).p0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        TLRPC.Document document = (tL_messages_stickerSet == null || 1 >= tL_messages_stickerSet.documents.size()) ? null : tL_messages_stickerSet.documents.get(1);
        yg0 yg0Var = this.b;
        if (document == null) {
            x57.e0(i).f1("tg_placeholders_android", false, tL_messages_stickerSet == null);
            yg0Var.getImageReceiver().f();
            return;
        }
        q0c d = hw3.d(document.thumbs, l8c.U6, 0.2f, false);
        if (d != null) {
            d.d = 512;
            d.e = 512;
        }
        this.b.o(xz5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
        yg0Var.getImageReceiver().L(2);
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.f(this.a).b(this, j38.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.a).n(this, j38.A0);
    }

    public void set(TLRPC.RequestPeerType requestPeerType) {
        boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
        TextView textView = this.c;
        TextView textView2 = this.d;
        TextView textView3 = this.e;
        if (z) {
            textView.setText(xo6.M0(2131747710, null));
            textView2.setText(xo6.M0(2131747709, null));
            textView3.setVisibility(0);
            textView3.setText(xo6.M0(2131751675, null));
            return;
        }
        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) {
            textView.setText(xo6.M0(2131747706, null));
            textView2.setText(xo6.M0(2131747705, null));
            textView3.setVisibility(8);
        } else {
            textView.setText(xo6.M0(2131747708, null));
            textView2.setText(xo6.M0(2131747707, null));
            textView3.setVisibility(0);
            textView3.setText(xo6.M0(2131751669, null));
        }
    }
}
