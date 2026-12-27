// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class hr3 extends LinearLayout implements a38 {
    public final int a;
    public final vg0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public hr3(Context context) {
        super(context);
        this.a = mfe.w0;
        final byte b = 1;
        setOrientation(1);
        qsd.h(ord.U6, null, this);
        gr3 gr3Var = new gr3(context);
        gr3Var.a = new Path();
        Paint paint = new Paint(1);
        gr3Var.b = paint;
        final byte b2 = 0;
        paint.setColor(ord.v0(null, ord.X5, false));
        paint.setShadowLayer(an.M(1.33f), 0.0f, an.M(0.33f), 503316480);
        gr3Var.setWillNotDraw(false);
        gr3Var.setOrientation(1);
        gr3Var.setPadding(an.M(32.0f), an.M(16.0f), an.M(32.0f), an.M(32.0f));
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        final fq3 fq3Var = (fq3) this;
        vg0Var.setOnClickListener(new View.OnClickListener() { // from class: fr3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                fq3 fq3Var2 = fq3Var;
                switch (b3) {
                    case 0:
                        fq3Var2.b.getImageReceiver().v0(false);
                        break;
                    default:
                        fq3Var2.f.L();
                        break;
                }
            }
        });
        a();
        gr3Var.addView(vg0Var, tzg.r(e38.N1, e38.N1, 49));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        qsd.X(textView, ord.A6, null);
        textView.setTypeface(an.o());
        gr3Var.addView(textView, tzg.t(-1, -2, 49, 0, 6, 0, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        qsd.X(textView2, ord.s6, null);
        gr3Var.addView(textView2, tzg.t(-1, -2, 49, 0, 7, 0, 0));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setGravity(17);
        textView3.setBackground(grd.f(ord.xi, 8.0f));
        textView3.setTextSize(1, 14.0f);
        qsd.X(textView3, ord.Bi, null);
        textView3.setTypeface(an.o());
        textView3.setPadding(an.M(14.0f), an.M(14.0f), an.M(14.0f), an.M(14.0f));
        textView3.setOnClickListener(new View.OnClickListener() { // from class: fr3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                fq3 fq3Var2 = fq3Var;
                switch (b3) {
                    case 0:
                        fq3Var2.b.getImageReceiver().v0(false);
                        break;
                    default:
                        fq3Var2.f.L();
                        break;
                }
            }
        });
        gr3Var.addView(textView3, tzg.t(-1, -2, 49, 0, 18, 0, 0));
        addView(gr3Var, tzg.o(-1, -2));
        set(null);
    }

    public final void a() {
        int i = this.a;
        TLRPC.TL_messages_stickerSet r0 = q57.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            r0 = q57.e0(i).p0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        TLRPC.Document document = (tL_messages_stickerSet == null || 1 >= tL_messages_stickerSet.documents.size()) ? null : tL_messages_stickerSet.documents.get(1);
        vg0 vg0Var = this.b;
        if (document == null) {
            q57.e0(i).f1("tg_placeholders_android", false, tL_messages_stickerSet == null);
            vg0Var.getImageReceiver().f();
            return;
        }
        j0c d = bw3.d(document.thumbs, ord.U6, 0.2f, false);
        if (d != null) {
            d.d = 512;
            d.e = 512;
        }
        this.b.o(oz5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
        vg0Var.getImageReceiver().L(2);
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.f(this.a).b(this, e38.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.a).n(this, e38.A0);
    }

    public void set(TLRPC.RequestPeerType requestPeerType) {
        boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
        TextView textView = this.c;
        TextView textView2 = this.d;
        TextView textView3 = this.e;
        if (z) {
            textView.setText(qo6.M0(2131747713, null));
            textView2.setText(qo6.M0(2131747712, null));
            textView3.setVisibility(0);
            textView3.setText(qo6.M0(2131751675, null));
            return;
        }
        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) {
            textView.setText(qo6.M0(2131747709, null));
            textView2.setText(qo6.M0(2131747708, null));
            textView3.setVisibility(8);
        } else {
            textView.setText(qo6.M0(2131747711, null));
            textView2.setText(qo6.M0(2131747710, null));
            textView3.setVisibility(0);
            textView3.setText(qo6.M0(2131751669, null));
        }
    }
}
