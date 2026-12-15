// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class cc6 extends FrameLayout {
    public final lza a;
    public final FrameLayout b;
    public String c;
    public String d;
    public final ImageView e;

    public cc6(Context context, ayb aybVar) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        lza lzaVar = new lza(context);
        this.a = lzaVar;
        lzaVar.setPadding(bm.M(18.0f), bm.M(13.0f), bm.M(50.0f), bm.M(13.0f));
        final byte b = 1;
        lzaVar.setTextSize(1, 16.0f);
        lzaVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        lzaVar.setSingleLine(true);
        gzb.X(lzaVar, eyb.A6, aybVar);
        final byte b2 = 0;
        lzaVar.r = false;
        frameLayout.addView(lzaVar, j3f.e(-2, -2, 17));
        int M = bm.M(8.0f);
        int i = eyb.Y6;
        int u0 = eyb.u0(i, aybVar);
        int i2 = eyb.c6;
        int o = hp2.o(eyb.u0(i2, aybVar), 76);
        xv9 g0 = eyb.g0(M, M, M, M, u0, o, o);
        czb M2 = gzb.M(i);
        czb g = gzb.g(i2, 76);
        frameLayout.setBackground(g0);
        gzb.j(frameLayout, g0, M2, g, aybVar);
        addView(frameLayout, j3f.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: bc6
            public final /* synthetic */ cc6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                cc6 cc6Var = this.b;
                switch (b3) {
                    case 0:
                        bm.g(cc6Var.d);
                        break;
                    default:
                        bm.g(cc6Var.d);
                        break;
                }
            }
        });
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setImageResource(R.drawable.menu_copy_s);
        gzb.s(imageView, eyb.d5, aybVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        int M3 = bm.M(20.0f);
        int o2 = hp2.o(eyb.u0(i2, aybVar), 76);
        imageView.setBackground(eyb.g0(M3, M3, M3, M3, 0, o2, o2));
        addView(imageView, j3f.d(40, 40.0f, 21, 15.0f, 0.0f, 17.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: bc6
            public final /* synthetic */ cc6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                cc6 cc6Var = this.b;
                switch (b3) {
                    case 0:
                        bm.g(cc6Var.d);
                        break;
                    default:
                        bm.g(cc6Var.d);
                        break;
                }
            }
        });
    }

    public final void a(Runnable runnable) {
        this.e.setVisibility(4);
        int M = bm.M(18.0f);
        int M2 = bm.M(14.0f);
        int M3 = bm.M(14.0f);
        int M4 = bm.M(18.0f);
        lza lzaVar = this.a;
        lzaVar.setPadding(M, M2, M3, M4);
        xwb xwbVar = new xwb();
        xwbVar.a |= 256;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("t.me/giftcode/" + this.c);
        if (this.c == null) {
            spannableStringBuilder.append((CharSequence) "1234567891011123654897566536223");
        }
        spannableStringBuilder.setSpan(new ywb(xwbVar, 0), 0, spannableStringBuilder.length(), 33);
        lzaVar.setText(spannableStringBuilder);
        this.b.setOnClickListener(new xn3(runnable, (byte) 5));
    }

    public void setSlug(String str) {
        this.c = str;
        this.d = o40.j("https://t.me/giftcode/", str);
        this.a.setText("t.me/giftcode/" + str);
    }
}
