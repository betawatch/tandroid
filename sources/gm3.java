// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public abstract class gm3 extends LinearLayout implements kr7 {
    public final int a;
    public final ne0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public gm3(Context context) {
        super(context);
        this.a = dgc.t0;
        final byte b = 1;
        setOrientation(1);
        cub.h(etb.a7, null, this);
        fm3 fm3Var = new fm3(context);
        fm3Var.a = new Path();
        Paint paint = new Paint(1);
        fm3Var.b = paint;
        final byte b2 = 0;
        paint.setColor(etb.w0(null, etb.d6, false));
        paint.setShadowLayer(gl.M(1.33f), 0.0f, gl.M(0.33f), 503316480);
        fm3Var.setWillNotDraw(false);
        fm3Var.setOrientation(1);
        fm3Var.setPadding(gl.M(32.0f), gl.M(16.0f), gl.M(32.0f), gl.M(32.0f));
        ne0 ne0Var = new ne0(context);
        this.b = ne0Var;
        final el3 el3Var = (el3) this;
        ne0Var.setOnClickListener(new View.OnClickListener() { // from class: em3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                el3 el3Var2 = el3Var;
                switch (b3) {
                    case 0:
                        el3Var2.b.getImageReceiver().w0(false);
                        break;
                    default:
                        el3Var2.f.L();
                        break;
                }
            }
        });
        a();
        fm3Var.addView(ne0Var, vxe.r(or7.N1, or7.N1, 49));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        cub.X(textView, etb.G6, null);
        textView.setTypeface(gl.o());
        fm3Var.addView(textView, vxe.t(-1, -2, 49, 0, 6, 0, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        cub.X(textView2, etb.y6, null);
        fm3Var.addView(textView2, vxe.t(-1, -2, 49, 0, 7, 0, 0));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setGravity(17);
        textView3.setBackground(wsb.f(etb.Fi, 8.0f));
        textView3.setTextSize(1, 14.0f);
        cub.X(textView3, etb.Ji, null);
        textView3.setTypeface(gl.o());
        textView3.setPadding(gl.M(14.0f), gl.M(14.0f), gl.M(14.0f), gl.M(14.0f));
        textView3.setOnClickListener(new View.OnClickListener() { // from class: em3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                el3 el3Var2 = el3Var;
                switch (b3) {
                    case 0:
                        el3Var2.b.getImageReceiver().w0(false);
                        break;
                    default:
                        el3Var2.f.L();
                        break;
                }
            }
        });
        fm3Var.addView(textView3, vxe.t(-1, -2, 49, 0, 18, 0, 0));
        addView(fm3Var, vxe.o(-1, -2));
        set(null);
    }

    public final void a() {
        int i = this.a;
        TLRPC.TL_messages_stickerSet q0 = nv6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = nv6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        TLRPC.Document document = (tL_messages_stickerSet == null || 1 >= tL_messages_stickerSet.documents.size()) ? null : tL_messages_stickerSet.documents.get(1);
        ne0 ne0Var = this.b;
        if (document == null) {
            nv6.d0(i).e1("tg_placeholders_android", false, tL_messages_stickerSet == null);
            ne0Var.getImageReceiver().f();
            return;
        }
        jlb d = rq3.d(document.thumbs, etb.a7, 0.2f, false);
        if (d != null) {
            d.e = 512;
            d.f = 512;
        }
        this.b.o(iq5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
        ne0Var.getImageReceiver().M(2);
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.y0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        or7.f(this.a).b(this, or7.y0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        or7.f(this.a).n(this, or7.y0);
    }

    public void set(TLRPC.RequestPeerType requestPeerType) {
        boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
        TextView textView = this.c;
        TextView textView2 = this.d;
        TextView textView3 = this.e;
        if (z) {
            textView.setText(ue6.M0(2131747862, null));
            textView2.setText(ue6.M0(2131747861, null));
            textView3.setVisibility(0);
            textView3.setText(ue6.M0(2131751709, null));
            return;
        }
        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) {
            textView.setText(ue6.M0(2131747858, null));
            textView2.setText(ue6.M0(2131747857, null));
            textView3.setVisibility(8);
        } else {
            textView.setText(ue6.M0(2131747860, null));
            textView2.setText(ue6.M0(2131747859, null));
            textView3.setVisibility(0);
            textView3.setText(ue6.M0(2131751703, null));
        }
    }
}
