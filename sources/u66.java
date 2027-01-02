// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class u66 extends FrameLayout {
    public final coa a;
    public final FrameLayout b;
    public String c;
    public String d;
    public final ImageView e;

    public u66(Context context, ave aveVar) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        coa coaVar = new coa(context);
        this.a = coaVar;
        coaVar.setPadding(pm.M(18.0f), pm.M(13.0f), pm.M(50.0f), pm.M(13.0f));
        final byte b = 1;
        coaVar.setTextSize(1, 16.0f);
        coaVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        coaVar.setSingleLine(true);
        fwe.X(coaVar, eve.A6, aveVar);
        final byte b2 = 0;
        coaVar.r = false;
        frameLayout.addView(coaVar, f2i.e(-2, -2, 17));
        int M = pm.M(8.0f);
        int i = eve.Y6;
        int u0 = eve.u0(i, aveVar);
        int i2 = eve.c6;
        int p = im2.p(eve.u0(i2, aveVar), 76);
        km9 h0 = eve.h0(M, M, M, M, u0, p, p);
        bwe M2 = fwe.M(i);
        bwe g = fwe.g(i2, 76);
        frameLayout.setBackground(h0);
        fwe.j(frameLayout, h0, M2, g, aveVar);
        addView(frameLayout, f2i.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: t66
            public final /* synthetic */ u66 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                u66 u66Var = this.b;
                switch (b3) {
                    case 0:
                        pm.g(u66Var.d);
                        break;
                    default:
                        pm.g(u66Var.d);
                        break;
                }
            }
        });
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setImageResource(R.drawable.menu_copy_s);
        fwe.s(imageView, eve.d5, aveVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        int M3 = pm.M(20.0f);
        int p2 = im2.p(eve.u0(i2, aveVar), 76);
        imageView.setBackground(eve.h0(M3, M3, M3, M3, 0, p2, p2));
        addView(imageView, f2i.d(40, 40.0f, 21, 15.0f, 0.0f, 17.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: t66
            public final /* synthetic */ u66 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                u66 u66Var = this.b;
                switch (b3) {
                    case 0:
                        pm.g(u66Var.d);
                        break;
                    default:
                        pm.g(u66Var.d);
                        break;
                }
            }
        });
    }

    public final void a(Runnable runnable) {
        this.e.setVisibility(4);
        int M = pm.M(18.0f);
        int M2 = pm.M(14.0f);
        int M3 = pm.M(14.0f);
        int M4 = pm.M(18.0f);
        coa coaVar = this.a;
        coaVar.setPadding(M, M2, M3, M4);
        ute uteVar = new ute();
        uteVar.a |= 256;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("t.me/giftcode/" + this.c);
        if (this.c == null) {
            spannableStringBuilder.append((CharSequence) "1234567891011123654897566536223");
        }
        spannableStringBuilder.setSpan(new vte(uteVar, 0), 0, spannableStringBuilder.length(), 33);
        coaVar.setText(spannableStringBuilder);
        this.b.setOnClickListener(new ll3(runnable, (byte) 6));
    }

    public void setSlug(String str) {
        this.c = str;
        this.d = b50.i("https://t.me/giftcode/", str);
        this.a.setText("t.me/giftcode/" + str);
    }
}
