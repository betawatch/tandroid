// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ji6 extends FrameLayout {
    public final y7b a;
    public final FrameLayout b;
    public String c;
    public String d;
    public final ImageView e;

    public ji6(Context context, bqd bqdVar) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        y7b y7bVar = new y7b(context);
        this.a = y7bVar;
        y7bVar.setPadding(an.M(18.0f), an.M(13.0f), an.M(50.0f), an.M(13.0f));
        final byte b = 1;
        y7bVar.setTextSize(1, 16.0f);
        y7bVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        y7bVar.setSingleLine(true);
        hrd.X(y7bVar, fqd.A6, bqdVar);
        final byte b2 = 0;
        y7bVar.r = false;
        frameLayout.addView(y7bVar, hyg.e(-2, -2, 17));
        int M = an.M(8.0f);
        int i = fqd.Y6;
        int u0 = fqd.u0(i, bqdVar);
        int i2 = fqd.c6;
        int p = fr2.p(fqd.u0(i2, bqdVar), 76);
        f3a h0 = fqd.h0(M, M, M, M, u0, p, p);
        drd M2 = hrd.M(i);
        drd g = hrd.g(i2, 76);
        frameLayout.setBackground(h0);
        hrd.j(frameLayout, h0, M2, g, bqdVar);
        addView(frameLayout, hyg.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: ii6
            public final /* synthetic */ ji6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                ji6 ji6Var = this.b;
                switch (b3) {
                    case 0:
                        an.g(ji6Var.d);
                        break;
                    default:
                        an.g(ji6Var.d);
                        break;
                }
            }
        });
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setImageResource(R.drawable.menu_copy_s);
        hrd.s(imageView, fqd.d5, bqdVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        int M3 = an.M(20.0f);
        int p2 = fr2.p(fqd.u0(i2, bqdVar), 76);
        imageView.setBackground(fqd.h0(M3, M3, M3, M3, 0, p2, p2));
        addView(imageView, hyg.d(40, 40.0f, 21, 15.0f, 0.0f, 17.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: ii6
            public final /* synthetic */ ji6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                ji6 ji6Var = this.b;
                switch (b3) {
                    case 0:
                        an.g(ji6Var.d);
                        break;
                    default:
                        an.g(ji6Var.d);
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
        y7b y7bVar = this.a;
        y7bVar.setPadding(M, M2, M3, M4);
        xod xodVar = new xod();
        xodVar.a |= 256;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("t.me/giftcode/" + this.c);
        if (this.c == null) {
            spannableStringBuilder.append((CharSequence) "1234567891011123654897566536223");
        }
        spannableStringBuilder.setSpan(new yod(xodVar, 0), 0, spannableStringBuilder.length(), 33);
        y7bVar.setText(spannableStringBuilder);
        this.b.setOnClickListener(new ir3(runnable, (byte) 6));
    }

    public void setSlug(String str) {
        this.c = str;
        this.d = w50.i("https://t.me/giftcode/", str);
        this.a.setText("t.me/giftcode/" + str);
    }
}
