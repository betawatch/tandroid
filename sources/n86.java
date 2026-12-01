// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class n86 extends FrameLayout {
    public final sua a;
    public final FrameLayout b;
    public String c;
    public String d;
    public final ImageView e;

    public n86(Context context, atb atbVar) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        sua suaVar = new sua(context);
        this.a = suaVar;
        suaVar.setPadding(gl.M(18.0f), gl.M(13.0f), gl.M(50.0f), gl.M(13.0f));
        final byte b = 1;
        suaVar.setTextSize(1, 16.0f);
        suaVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        suaVar.setSingleLine(true);
        cub.X(suaVar, etb.G6, atbVar);
        final byte b2 = 0;
        suaVar.r = false;
        frameLayout.addView(suaVar, vxe.e(-2, -2, 17));
        int M = gl.M(8.0f);
        int i = etb.e7;
        int v0 = etb.v0(i, atbVar);
        int i2 = etb.i6;
        int o = yn2.o(etb.v0(i2, atbVar), 76);
        rf0 i0 = etb.i0(M, M, M, M, v0, o, o);
        ytb M2 = cub.M(i);
        ytb g = cub.g(i2, 76);
        frameLayout.setBackground(i0);
        cub.j(frameLayout, i0, M2, g, atbVar);
        addView(frameLayout, vxe.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: m86
            public final /* synthetic */ n86 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                n86 n86Var = this.b;
                switch (b3) {
                    case 0:
                        gl.g(n86Var.d);
                        break;
                    default:
                        gl.g(n86Var.d);
                        break;
                }
            }
        });
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setImageResource(R.drawable.menu_copy_s);
        cub.s(imageView, etb.j5, atbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        int M3 = gl.M(20.0f);
        int o2 = yn2.o(etb.v0(i2, atbVar), 76);
        imageView.setBackground(etb.i0(M3, M3, M3, M3, 0, o2, o2));
        addView(imageView, vxe.d(40, 40.0f, 21, 15.0f, 0.0f, 17.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: m86
            public final /* synthetic */ n86 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                n86 n86Var = this.b;
                switch (b3) {
                    case 0:
                        gl.g(n86Var.d);
                        break;
                    default:
                        gl.g(n86Var.d);
                        break;
                }
            }
        });
    }

    public final void a(Runnable runnable) {
        this.e.setVisibility(4);
        int M = gl.M(18.0f);
        int M2 = gl.M(14.0f);
        int M3 = gl.M(14.0f);
        int M4 = gl.M(18.0f);
        sua suaVar = this.a;
        suaVar.setPadding(M, M2, M3, M4);
        wrb wrbVar = new wrb();
        wrbVar.a |= 256;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("t.me/giftcode/" + this.c);
        if (this.c == null) {
            spannableStringBuilder.append((CharSequence) "1234567891011123654897566536223");
        }
        spannableStringBuilder.setSpan(new xrb(wrbVar, 0), 0, spannableStringBuilder.length(), 33);
        suaVar.setText(spannableStringBuilder);
        this.b.setOnClickListener(new im3(runnable, (byte) 4));
    }

    public void setSlug(String str) {
        this.c = str;
        this.d = m00.i("https://t.me/giftcode/", str);
        this.a.setText("t.me/giftcode/" + str);
    }
}
