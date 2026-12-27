// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class li6 extends FrameLayout {
    public final x8b a;
    public final FrameLayout b;
    public String c;
    public String d;
    public final ImageView e;

    public li6(Context context, krd krdVar) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        x8b x8bVar = new x8b(context);
        this.a = x8bVar;
        x8bVar.setPadding(an.M(18.0f), an.M(13.0f), an.M(50.0f), an.M(13.0f));
        final byte b = 1;
        x8bVar.setTextSize(1, 16.0f);
        x8bVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        x8bVar.setSingleLine(true);
        qsd.X(x8bVar, ord.A6, krdVar);
        final byte b2 = 0;
        x8bVar.r = false;
        frameLayout.addView(x8bVar, tzg.e(-2, -2, 17));
        int M = an.M(8.0f);
        int i = ord.Y6;
        int u0 = ord.u0(i, krdVar);
        int i2 = ord.c6;
        int p = gr2.p(ord.u0(i2, krdVar), 76);
        e4a h0 = ord.h0(M, M, M, M, u0, p, p);
        msd M2 = qsd.M(i);
        msd g = qsd.g(i2, 76);
        frameLayout.setBackground(h0);
        qsd.j(frameLayout, h0, M2, g, krdVar);
        addView(frameLayout, tzg.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: ki6
            public final /* synthetic */ li6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                li6 li6Var = this.b;
                switch (b3) {
                    case 0:
                        an.g(li6Var.d);
                        break;
                    default:
                        an.g(li6Var.d);
                        break;
                }
            }
        });
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setImageResource(R.drawable.menu_copy_s);
        qsd.s(imageView, ord.d5, krdVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        int M3 = an.M(20.0f);
        int p2 = gr2.p(ord.u0(i2, krdVar), 76);
        imageView.setBackground(ord.h0(M3, M3, M3, M3, 0, p2, p2));
        addView(imageView, tzg.d(40, 40.0f, 21, 15.0f, 0.0f, 17.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: ki6
            public final /* synthetic */ li6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                li6 li6Var = this.b;
                switch (b3) {
                    case 0:
                        an.g(li6Var.d);
                        break;
                    default:
                        an.g(li6Var.d);
                        break;
                }
            }
        });
    }

    public final void a(Runnable runnable) {
        this.e.setVisibility(4);
        int M = an.M(18.0f);
        int M2 = an.M(14.0f);
        int M3 = an.M(14.0f);
        int M4 = an.M(18.0f);
        x8b x8bVar = this.a;
        x8bVar.setPadding(M, M2, M3, M4);
        gqd gqdVar = new gqd();
        gqdVar.a |= 256;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("t.me/giftcode/" + this.c);
        if (this.c == null) {
            spannableStringBuilder.append((CharSequence) "1234567891011123654897566536223");
        }
        spannableStringBuilder.setSpan(new hqd(gqdVar, 0), 0, spannableStringBuilder.length(), 33);
        x8bVar.setText(spannableStringBuilder);
        this.b.setOnClickListener(new jr3(runnable, (byte) 6));
    }

    public void setSlug(String str) {
        this.c = str;
        this.d = w50.i("https://t.me/giftcode/", str);
        this.a.setText("t.me/giftcode/" + str);
    }
}
