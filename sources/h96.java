// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class h96 extends FrameLayout {
    public final kva a;
    public final FrameLayout b;
    public String c;
    public String d;
    public final ImageView e;

    public h96(Context context, rtb rtbVar) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        kva kvaVar = new kva(context);
        this.a = kvaVar;
        kvaVar.setPadding(ol.M(18.0f), ol.M(13.0f), ol.M(50.0f), ol.M(13.0f));
        final byte b = 1;
        kvaVar.setTextSize(1, 16.0f);
        kvaVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        kvaVar.setSingleLine(true);
        uub.X(kvaVar, wtb.G6, rtbVar);
        final byte b2 = 0;
        kvaVar.r = false;
        frameLayout.addView(kvaVar, sye.e(-2, -2, 17));
        int M = ol.M(8.0f);
        int i = wtb.e7;
        int v0 = wtb.v0(i, rtbVar);
        int i2 = wtb.i6;
        int o = lo2.o(wtb.v0(i2, rtbVar), 76);
        eg0 i0 = wtb.i0(M, M, M, M, v0, o, o);
        qub M2 = uub.M(i);
        qub g = uub.g(i2, 76);
        frameLayout.setBackground(i0);
        uub.j(frameLayout, i0, M2, g, rtbVar);
        addView(frameLayout, sye.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: g96
            public final /* synthetic */ h96 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                h96 h96Var = this.b;
                switch (b3) {
                    case 0:
                        ol.g(h96Var.d);
                        break;
                    default:
                        ol.g(h96Var.d);
                        break;
                }
            }
        });
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setImageResource(R.drawable.menu_copy_s);
        uub.s(imageView, wtb.j5, rtbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        int M3 = ol.M(20.0f);
        int o2 = lo2.o(wtb.v0(i2, rtbVar), 76);
        imageView.setBackground(wtb.i0(M3, M3, M3, M3, 0, o2, o2));
        addView(imageView, sye.d(40, 40.0f, 21, 15.0f, 0.0f, 17.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: g96
            public final /* synthetic */ h96 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                h96 h96Var = this.b;
                switch (b3) {
                    case 0:
                        ol.g(h96Var.d);
                        break;
                    default:
                        ol.g(h96Var.d);
                        break;
                }
            }
        });
    }

    public final void a(Runnable runnable) {
        this.e.setVisibility(4);
        int M = ol.M(18.0f);
        int M2 = ol.M(14.0f);
        int M3 = ol.M(14.0f);
        int M4 = ol.M(18.0f);
        kva kvaVar = this.a;
        kvaVar.setPadding(M, M2, M3, M4);
        osb osbVar = new osb();
        osbVar.a |= 256;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("t.me/giftcode/" + this.c);
        if (this.c == null) {
            spannableStringBuilder.append((CharSequence) "1234567891011123654897566536223");
        }
        spannableStringBuilder.setSpan(new psb(osbVar, 0), 0, spannableStringBuilder.length(), 33);
        kvaVar.setText(spannableStringBuilder);
        this.b.setOnClickListener(new bn3(runnable, (byte) 4));
    }

    public void setSlug(String str) {
        this.c = str;
        this.d = z00.i("https://t.me/giftcode/", str);
        this.a.setText("t.me/giftcode/" + str);
    }
}
