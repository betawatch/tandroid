// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class gr3 extends LinearLayout implements m28 {
    public final int a;
    public final vg0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public gr3(Context context) {
        super(context);
        this.a = aee.w0;
        final byte b = 1;
        setOrientation(1);
        hrd.h(fqd.U6, null, this);
        fr3 fr3Var = new fr3(context);
        fr3Var.a = new Path();
        Paint paint = new Paint(1);
        fr3Var.b = paint;
        final byte b2 = 0;
        paint.setColor(fqd.v0(null, fqd.X5, false));
        paint.setShadowLayer(an.M(1.33f), 0.0f, an.M(0.33f), 503316480);
        fr3Var.setWillNotDraw(false);
        fr3Var.setOrientation(1);
        fr3Var.setPadding(an.M(32.0f), an.M(16.0f), an.M(32.0f), an.M(32.0f));
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        final eq3 eq3Var = (eq3) this;
        vg0Var.setOnClickListener(new View.OnClickListener() { // from class: er3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                eq3 eq3Var2 = eq3Var;
                switch (b3) {
                    case 0:
                        eq3Var2.b.getImageReceiver().v0(false);
                        break;
                    default:
                        eq3Var2.f.L();
                        break;
                }
            }
        });
        a();
        fr3Var.addView(vg0Var, hyg.r(q28.N1, q28.N1, 49));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        hrd.X(textView, fqd.A6, null);
        textView.setTypeface(an.o());
        fr3Var.addView(textView, hyg.t(-1, -2, 49, 0, 6, 0, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        hrd.X(textView2, fqd.s6, null);
        fr3Var.addView(textView2, hyg.t(-1, -2, 49, 0, 7, 0, 0));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setGravity(17);
        textView3.setBackground(xpd.f(fqd.xi, 8.0f));
        textView3.setTextSize(1, 14.0f);
        hrd.X(textView3, fqd.Bi, null);
        textView3.setTypeface(an.o());
        textView3.setPadding(an.M(14.0f), an.M(14.0f), an.M(14.0f), an.M(14.0f));
        textView3.setOnClickListener(new View.OnClickListener() { // from class: er3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                eq3 eq3Var2 = eq3Var;
                switch (b3) {
                    case 0:
                        eq3Var2.b.getImageReceiver().v0(false);
                        break;
                    default:
                        eq3Var2.f.L();
                        break;
                }
            }
        });
        fr3Var.addView(textView3, hyg.t(-1, -2, 49, 0, 18, 0, 0));
        addView(fr3Var, hyg.o(-1, -2));
        set(null);
    }

    public final void a() {
        int i = this.a;
        TLRPC.TL_messages_stickerSet r0 = c57.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            r0 = c57.e0(i).p0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        TLRPC.Document document = (tL_messages_stickerSet == null || 1 >= tL_messages_stickerSet.documents.size()) ? null : tL_messages_stickerSet.documents.get(1);
        vg0 vg0Var = this.b;
        if (document == null) {
            c57.e0(i).f1("tg_placeholders_android", false, tL_messages_stickerSet == null);
            vg0Var.getImageReceiver().f();
            return;
        }
        czb d = aw3.d(document.thumbs, fqd.U6, 0.2f, false);
        if (d != null) {
            d.d = 512;
            d.e = 512;
        }
        this.b.o(mz5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
        vg0Var.getImageReceiver().L(2);
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q28.f(this.a).b(this, q28.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.f(this.a).n(this, q28.A0);
    }

    public void set(TLRPC.RequestPeerType requestPeerType) {
        boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
        TextView textView = this.c;
        TextView textView2 = this.d;
        TextView textView3 = this.e;
        if (z) {
            textView.setText(oo6.M0(2131747713, null));
            textView2.setText(oo6.M0(2131747712, null));
            textView3.setVisibility(0);
            textView3.setText(oo6.M0(2131751675, null));
            return;
        }
        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) {
            textView.setText(oo6.M0(2131747709, null));
            textView2.setText(oo6.M0(2131747708, null));
            textView3.setVisibility(8);
        } else {
            textView.setText(oo6.M0(2131747711, null));
            textView2.setText(oo6.M0(2131747710, null));
            textView3.setVisibility(0);
            textView3.setText(oo6.M0(2131751669, null));
        }
    }
}
