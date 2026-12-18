// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class jq3 extends LinearLayout implements r18 {
    public final int a;
    public final xf0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public jq3(Context context) {
        super(context);
        this.a = ztc.w0;
        final byte b = 1;
        setOrientation(1);
        m7c.h(j6c.U6, null, this);
        iq3 iq3Var = new iq3(context);
        iq3Var.a = new Path();
        Paint paint = new Paint(1);
        iq3Var.b = paint;
        final byte b2 = 0;
        paint.setColor(j6c.v0(null, j6c.X5, false));
        paint.setShadowLayer(cm.M(1.33f), 0.0f, cm.M(0.33f), 503316480);
        iq3Var.setWillNotDraw(false);
        iq3Var.setOrientation(1);
        iq3Var.setPadding(cm.M(32.0f), cm.M(16.0f), cm.M(32.0f), cm.M(32.0f));
        xf0 xf0Var = new xf0(context);
        this.b = xf0Var;
        final hp3 hp3Var = (hp3) this;
        xf0Var.setOnClickListener(new View.OnClickListener() { // from class: hq3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                hp3 hp3Var2 = hp3Var;
                switch (b3) {
                    case 0:
                        hp3Var2.b.getImageReceiver().v0(false);
                        break;
                    default:
                        hp3Var2.f.L();
                        break;
                }
            }
        });
        a();
        iq3Var.addView(xf0Var, zdf.r(v18.N1, v18.N1, 49));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        m7c.X(textView, j6c.A6, null);
        textView.setTypeface(cm.o());
        iq3Var.addView(textView, zdf.t(-1, -2, 49, 0, 6, 0, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        m7c.X(textView2, j6c.s6, null);
        iq3Var.addView(textView2, zdf.t(-1, -2, 49, 0, 7, 0, 0));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setGravity(17);
        textView3.setBackground(b6c.f(j6c.xi, 8.0f));
        textView3.setTextSize(1, 14.0f);
        m7c.X(textView3, j6c.Bi, null);
        textView3.setTypeface(cm.o());
        textView3.setPadding(cm.M(14.0f), cm.M(14.0f), cm.M(14.0f), cm.M(14.0f));
        textView3.setOnClickListener(new View.OnClickListener() { // from class: hq3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                hp3 hp3Var2 = hp3Var;
                switch (b3) {
                    case 0:
                        hp3Var2.b.getImageReceiver().v0(false);
                        break;
                    default:
                        hp3Var2.f.L();
                        break;
                }
            }
        });
        iq3Var.addView(textView3, zdf.t(-1, -2, 49, 0, 18, 0, 0));
        addView(iq3Var, zdf.o(-1, -2));
        set(null);
    }

    public final void a() {
        int i = this.a;
        TLRPC.TL_messages_stickerSet q0 = l47.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = l47.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        TLRPC.Document document = (tL_messages_stickerSet == null || 1 >= tL_messages_stickerSet.documents.size()) ? null : tL_messages_stickerSet.documents.get(1);
        xf0 xf0Var = this.b;
        if (document == null) {
            l47.d0(i).e1("tg_placeholders_android", false, tL_messages_stickerSet == null);
            xf0Var.getImageReceiver().f();
            return;
        }
        oyb d = av3.d(document.thumbs, j6c.U6, 0.2f, false);
        if (d != null) {
            d.d = 512;
            d.e = 512;
        }
        this.b.o(qy5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
        xf0Var.getImageReceiver().L(2);
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(this.a).b(this, v18.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.a).n(this, v18.A0);
    }

    public void set(TLRPC.RequestPeerType requestPeerType) {
        boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
        TextView textView = this.c;
        TextView textView2 = this.d;
        TextView textView3 = this.e;
        if (z) {
            textView.setText(on6.M0(2131747754, null));
            textView2.setText(on6.M0(2131747753, null));
            textView3.setVisibility(0);
            textView3.setText(on6.M0(2131751711, null));
            return;
        }
        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) {
            textView.setText(on6.M0(2131747750, null));
            textView2.setText(on6.M0(2131747749, null));
            textView3.setVisibility(8);
        } else {
            textView.setText(on6.M0(2131747752, null));
            textView2.setText(on6.M0(2131747751, null));
            textView3.setVisibility(0);
            textView3.setText(on6.M0(2131751705, null));
        }
    }
}
