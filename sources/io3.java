// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class io3 extends LinearLayout implements ax7 {
    public final int a;
    public final cg0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public io3(Context context) {
        super(context);
        this.a = t9f.w0;
        final byte b = 1;
        setOrientation(1);
        ane.h(yle.U6, null, this);
        ho3 ho3Var = new ho3(context);
        ho3Var.a = new Path();
        Paint paint = new Paint(1);
        ho3Var.b = paint;
        final byte b2 = 0;
        paint.setColor(yle.v0(null, yle.X5, false));
        paint.setShadowLayer(nm.M(1.33f), 0.0f, nm.M(0.33f), 503316480);
        ho3Var.setWillNotDraw(false);
        ho3Var.setOrientation(1);
        ho3Var.setPadding(nm.M(32.0f), nm.M(16.0f), nm.M(32.0f), nm.M(32.0f));
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        final gn3 gn3Var = (gn3) this;
        cg0Var.setOnClickListener(new View.OnClickListener() { // from class: go3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                gn3 gn3Var2 = gn3Var;
                switch (b3) {
                    case 0:
                        gn3Var2.b.getImageReceiver().u0(false);
                        break;
                    default:
                        gn3Var2.f.L();
                        break;
                }
            }
        });
        a();
        ho3Var.addView(cg0Var, euh.r(ex7.N1, ex7.N1, 49));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        ane.X(textView, yle.A6, null);
        textView.setTypeface(nm.o());
        ho3Var.addView(textView, euh.t(-1, -2, 49, 0, 6, 0, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        ane.X(textView2, yle.s6, null);
        ho3Var.addView(textView2, euh.t(-1, -2, 49, 0, 7, 0, 0));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setGravity(17);
        textView3.setBackground(qle.f(yle.xi, 8.0f));
        textView3.setTextSize(1, 14.0f);
        ane.X(textView3, yle.Bi, null);
        textView3.setTypeface(nm.o());
        textView3.setPadding(nm.M(14.0f), nm.M(14.0f), nm.M(14.0f), nm.M(14.0f));
        textView3.setOnClickListener(new View.OnClickListener() { // from class: go3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                gn3 gn3Var2 = gn3Var;
                switch (b3) {
                    case 0:
                        gn3Var2.b.getImageReceiver().u0(false);
                        break;
                    default:
                        gn3Var2.f.L();
                        break;
                }
            }
        });
        ho3Var.addView(textView3, euh.t(-1, -2, 49, 0, 18, 0, 0));
        addView(ho3Var, euh.o(-1, -2));
        set(null);
    }

    public final void a() {
        int i = this.a;
        TLRPC.TL_messages_stickerSet r0 = zz6.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            r0 = zz6.e0(i).p0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        TLRPC.Document document = (tL_messages_stickerSet == null || 1 >= tL_messages_stickerSet.documents.size()) ? null : tL_messages_stickerSet.documents.get(1);
        cg0 cg0Var = this.b;
        if (document == null) {
            zz6.e0(i).f1("tg_placeholders_android", false, tL_messages_stickerSet == null);
            cg0Var.getImageReceiver().f();
            return;
        }
        tqb d = bt3.d(document.thumbs, yle.U6, 0.2f, false);
        if (d != null) {
            d.d = 512;
            d.e = 512;
        }
        this.b.o(au5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
        cg0Var.getImageReceiver().L(2);
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.f(this.a).b(this, ex7.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.a).n(this, ex7.A0);
    }

    public void set(TLRPC.RequestPeerType requestPeerType) {
        boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
        TextView textView = this.c;
        TextView textView2 = this.d;
        TextView textView3 = this.e;
        if (z) {
            textView.setText(fj6.M0(2131747680, null));
            textView2.setText(fj6.M0(2131747679, null));
            textView3.setVisibility(0);
            textView3.setText(fj6.M0(2131751675, null));
            return;
        }
        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) {
            textView.setText(fj6.M0(2131747676, null));
            textView2.setText(fj6.M0(2131747675, null));
            textView3.setVisibility(8);
        } else {
            textView.setText(fj6.M0(2131747678, null));
            textView2.setText(fj6.M0(2131747677, null));
            textView3.setVisibility(0);
            textView3.setText(fj6.M0(2131751669, null));
        }
    }
}
