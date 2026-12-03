// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class j96 extends FrameLayout {
    public final lva a;
    public final FrameLayout b;
    public String c;
    public String d;
    public final ImageView e;

    public j96(Context context, stb stbVar) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        lva lvaVar = new lva(context);
        this.a = lvaVar;
        lvaVar.setPadding(pl.M(18.0f), pl.M(13.0f), pl.M(50.0f), pl.M(13.0f));
        final byte b = 1;
        lvaVar.setTextSize(1, 16.0f);
        lvaVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        lvaVar.setSingleLine(true);
        uub.X(lvaVar, wtb.G6, stbVar);
        final byte b2 = 0;
        lvaVar.r = false;
        frameLayout.addView(lvaVar, sye.e(-2, -2, 17));
        int M = pl.M(8.0f);
        int i = wtb.e7;
        int v0 = wtb.v0(i, stbVar);
        int i2 = wtb.i6;
        int o = mo2.o(wtb.v0(i2, stbVar), 76);
        fg0 i0 = wtb.i0(M, M, M, M, v0, o, o);
        qub M2 = uub.M(i);
        qub g = uub.g(i2, 76);
        frameLayout.setBackground(i0);
        uub.j(frameLayout, i0, M2, g, stbVar);
        addView(frameLayout, sye.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: i96
            public final /* synthetic */ j96 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                j96 j96Var = this.b;
                switch (b3) {
                    case 0:
                        pl.g(j96Var.d);
                        break;
                    default:
                        pl.g(j96Var.d);
                        break;
                }
            }
        });
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setImageResource(R.drawable.menu_copy_s);
        uub.s(imageView, wtb.j5, stbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        int M3 = pl.M(20.0f);
        int o2 = mo2.o(wtb.v0(i2, stbVar), 76);
        imageView.setBackground(wtb.i0(M3, M3, M3, M3, 0, o2, o2));
        addView(imageView, sye.d(40, 40.0f, 21, 15.0f, 0.0f, 17.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: i96
            public final /* synthetic */ j96 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                j96 j96Var = this.b;
                switch (b3) {
                    case 0:
                        pl.g(j96Var.d);
                        break;
                    default:
                        pl.g(j96Var.d);
                        break;
                }
            }
        });
    }

    public final void a(Runnable runnable) {
        this.e.setVisibility(4);
        int M = pl.M(18.0f);
        int M2 = pl.M(14.0f);
        int M3 = pl.M(14.0f);
        int M4 = pl.M(18.0f);
        lva lvaVar = this.a;
        lvaVar.setPadding(M, M2, M3, M4);
        psb psbVar = new psb();
        psbVar.a |= 256;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("t.me/giftcode/" + this.c);
        if (this.c == null) {
            spannableStringBuilder.append((CharSequence) "1234567891011123654897566536223");
        }
        spannableStringBuilder.setSpan(new qsb(psbVar, 0), 0, spannableStringBuilder.length(), 33);
        lvaVar.setText(spannableStringBuilder);
        this.b.setOnClickListener(new cn3(runnable, (byte) 4));
    }

    public void setSlug(String str) {
        this.c = str;
        this.d = a10.i("https://t.me/giftcode/", str);
        this.a.setText("t.me/giftcode/" + str);
    }
}
