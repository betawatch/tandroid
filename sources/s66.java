// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class s66 extends LinearLayout {
    public boolean H;
    public p66 I;
    public boolean J;
    public boolean K;
    public final boolean L;
    public final float[] M;
    public String N;
    public boolean O;
    public String P;
    public final TextView a;
    public String b;
    public final e c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final FrameLayout n;
    public r66 r;
    public o8 s;
    public final a10 w;
    public int x;
    public boolean y;

    public s66(Context context, final e eVar, ny0 ny0Var, boolean z, boolean z2) {
        super(context);
        this.K = true;
        this.M = new float[2];
        this.c = eVar;
        this.y = z;
        this.L = z2;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(pm.M(18.0f), pm.M(13.0f), pm.M(52.0f), pm.M(13.0f));
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setSingleLine(true);
        frameLayout.addView(textView);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
        imageView.setContentDescription(md6.M0(2131754834, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        final byte b = 0;
        imageView.setPadding(pm.M(16.0f), 0, 0, 0);
        frameLayout.addView(imageView, f2i.e(56, -1, 21));
        addView(frameLayout, f2i.t(-1, -2, 0, 4, 0, 4, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        bai.b(textView2, 0.025f, 1.2f);
        textView2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "..").setSpan(new jm2(0, context.getDrawable(R.drawable.msg_copy_filled)), 0, 1, 0);
        spannableStringBuilder.setSpan(new dg3(pm.M(6.0f)), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) md6.M0(2131748562, null));
        textView2.setText(spannableStringBuilder);
        textView2.setContentDescription(md6.M0(2131748562, null));
        textView2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.o());
        textView2.setSingleLine(true);
        TextView i = dja.i(linearLayout, textView2, f2i.q(0, 42, 1.0f, 0, 4, 0, 4, 0), context);
        this.f = i;
        bai.b(i, 0.025f, 1.2f);
        i.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "..").setSpan(new jm2(0, context.getDrawable(R.drawable.msg_share_filled)), 0, 1, 0);
        spannableStringBuilder2.setSpan(new dg3(pm.M(6.0f)), 1, 2, 0);
        spannableStringBuilder2.append((CharSequence) md6.M0(2131748561, null));
        i.setText(spannableStringBuilder2);
        i.setContentDescription(md6.M0(2131748561, null));
        i.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        i.setTextSize(1, 14.0f);
        i.setTypeface(pm.o());
        i.setSingleLine(true);
        TextView i2 = dja.i(linearLayout, i, f2i.m(1.0f, 0, 42, 4, 4, 0), context);
        this.h = i2;
        bai.b(i2, 0.025f, 1.2f);
        i2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "..").setSpan(new jm2(0, context.getDrawable(R.drawable.msg_delete_filled)), 0, 1, 0);
        spannableStringBuilder3.setSpan(new dg3(pm.M(8.0f)), 1, 2, 0);
        spannableStringBuilder3.append((CharSequence) md6.M0(2131751457, null));
        spannableStringBuilder3.append((CharSequence) ".").setSpan(new dg3(pm.M(5.0f)), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 0);
        i2.setText(spannableStringBuilder3);
        i2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        i2.setTextSize(1, 14.0f);
        i2.setTypeface(pm.o());
        i2.setSingleLine(true);
        linearLayout.addView(i2, f2i.m(1.0f, 0, 42, 4, 4, 0));
        linearLayout.setClickable(true);
        i2.setVisibility(8);
        addView(linearLayout, f2i.k(0.0f, 12.0f, 0.0f, 0.0f, -1, -2));
        a10 a10Var = new a10(this, context);
        this.w = a10Var;
        ((q66) a10Var.c).setAvatarsTextSize(pm.M(18.0f));
        addView(a10Var, f2i.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 44));
        textView2.setOnClickListener(new zy4(this, ny0Var, eVar, (byte) 6));
        if (z) {
            a10Var.setOnClickListener(new l66(this, (byte) 3));
        }
        i.setOnClickListener(new View.OnClickListener(this) { // from class: n66
            public final /* synthetic */ s66 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                e eVar2 = eVar;
                switch (b2) {
                    case 0:
                        s66 s66Var = this.b;
                        try {
                            if (s66Var.b != null) {
                                Context context2 = s66Var.getContext();
                                String str = s66Var.b;
                                eVar2.showDialog(new v(s66Var, context2, str, str, eVar2.getResourceProvider(), (byte) 5));
                                break;
                            }
                        } catch (Exception e) {
                            xc4.g(e, true);
                            return;
                        }
                        break;
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = md6.M0(2131751457, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        bfVar.X = md6.M0(2131751456, null);
                        alertDialog$Builder.j(md6.M0(2131751521, null), new m66(this.b, (byte) 2));
                        alertDialog$Builder.g(md6.M0(2131752532, null), null);
                        eVar2.showDialog(bfVar);
                        break;
                }
            }
        });
        final byte b2 = 1;
        i2.setOnClickListener(new View.OnClickListener(this) { // from class: n66
            public final /* synthetic */ s66 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        s66 s66Var = this.b;
                        try {
                            if (s66Var.b != null) {
                                Context context2 = s66Var.getContext();
                                String str = s66Var.b;
                                eVar2.showDialog(new v(s66Var, context2, str, str, eVar2.getResourceProvider(), (byte) 5));
                                break;
                            }
                        } catch (Exception e) {
                            xc4.g(e, true);
                            return;
                        }
                        break;
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = md6.M0(2131751457, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        bfVar.X = md6.M0(2131751456, null);
                        alertDialog$Builder.j(md6.M0(2131751521, null), new m66(this.b, (byte) 2));
                        alertDialog$Builder.g(md6.M0(2131752532, null), null);
                        eVar2.showDialog(bfVar);
                        break;
                }
            }
        });
        imageView.setOnClickListener(new xh((Object) this, (Object) ny0Var, (Object) eVar, (Object) context, (byte) 11));
        frameLayout.setOnClickListener(new i6(this, (byte) 9));
        h();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v9, types: [android.view.View] */
    public static void a(FrameLayout frameLayout, FrameLayout frameLayout2, float[] fArr) {
        float f = 0.0f;
        float f2 = 0.0f;
        while (frameLayout != frameLayout2) {
            float y = frameLayout.getY() + f;
            f2 += frameLayout.getX();
            if (frameLayout instanceof ScrollView) {
                y -= frameLayout.getScrollY();
            }
            f = y;
            if (!(frameLayout.getParent() instanceof View)) {
                break;
            }
            frameLayout = (View) frameLayout.getParent();
            if (!(frameLayout instanceof ViewGroup)) {
                return;
            }
        }
        fArr[0] = f2 - frameLayout2.getPaddingLeft();
        fArr[1] = f - frameLayout2.getPaddingTop();
    }

    public final void b(boolean z) {
        if (this.J != z) {
            this.J = z;
            ImageView imageView = this.d;
            imageView.setVisibility(0);
            imageView.setImageDrawable(imageView.getContext().getDrawable(R.drawable.ic_ab_other));
        }
    }

    public final void c(cvb cvbVar, long j) {
        if (cvbVar == null) {
            e(0, null, false);
            return;
        }
        if (TextUtils.equals(this.P, cvbVar.link)) {
            return;
        }
        e(cvbVar.usage, cvbVar.importers, false);
        if (cvbVar.usage <= 0 || cvbVar.importers != null || this.H) {
            return;
        }
        u9e u9eVar = new u9e();
        String str = cvbVar.link;
        if (str != null) {
            u9eVar.link = str;
        }
        u9eVar.peer = rd7.w1(yhf.w0).n1(-j);
        u9eVar.offset_user = new i6c();
        u9eVar.limit = Math.min(cvbVar.usage, 3);
        this.H = true;
        ConnectionsManager.getInstance(yhf.w0).sendRequest(u9eVar, new fx3(this, cvbVar, (byte) 16));
    }

    public final void d() {
        e eVar = this.c;
        if (eVar.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        String M0 = md6.M0(2131745551, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(2131745554, null);
        alertDialog$Builder.j(md6.M0(2131745552, null), new m66(this, (byte) 1));
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            fwe.X(textView, eve.k7, null);
        }
        alertDialog$Builder.o();
    }

    public final void e(int i, ArrayList arrayList, boolean z) {
        this.x = i;
        a10 a10Var = this.w;
        if (i == 0) {
            a10Var.setVisibility(8);
            setPadding(pm.M(19.0f), pm.M(18.0f), pm.M(19.0f), pm.M(18.0f));
        } else {
            a10Var.setVisibility(0);
            setPadding(pm.M(19.0f), pm.M(18.0f), pm.M(19.0f), pm.M(10.0f));
            ((TextView) a10Var.b).setText(md6.G(i, "PeopleJoined", new Object[0]));
            a10Var.requestLayout();
        }
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                rd7.w1(yhf.w0).n4((w8d) arrayList.get(i2), false, false);
            }
            int min = Math.min(3, Math.min(i, arrayList.size()));
            ((q66) a10Var.c).setCount(min);
            for (int i3 = 0; i3 < min; i3++) {
                ((q66) a10Var.c).b(i3, yhf.w0, (TLObject) arrayList.get(i3));
            }
        } else {
            ((q66) a10Var.c).setCount(0);
        }
        ((q66) a10Var.c).a(z);
    }

    public void f(SpannableStringBuilder spannableStringBuilder) {
        w31 Q = d41.b0(this.c).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }

    public final void g() {
        String str = this.b;
        boolean z = str != null && str.endsWith("?direct");
        Context context = getContext();
        String M0 = md6.M0(2131748812, null);
        String str2 = this.b;
        String str3 = this.N;
        if (str3 == null) {
            str3 = md6.M0(this.L ? z ? 2131746038 : 2131746039 : 2131746036, null);
        }
        p66 p66Var = new p66(this, context, M0, str2, str3);
        this.I = p66Var;
        p66Var.z0();
        this.I.show();
        o8 o8Var = this.s;
        if (o8Var != null) {
            o8Var.d(true);
        }
    }

    public final void h() {
        boolean z = this.O;
        ImageView imageView = this.d;
        TextView textView = this.a;
        FrameLayout frameLayout = this.n;
        TextView textView2 = this.h;
        TextView textView3 = this.f;
        TextView textView4 = this.e;
        a10 a10Var = this.w;
        if (z) {
            fwe.a0(textView4);
            fwe.a0(textView3);
            fwe.a0(textView2);
            fwe.a0(frameLayout);
            fwe.a0(textView);
            fwe.a0(imageView);
            fwe.a0((TextView) a10Var.b);
            fwe.a0(a10Var);
            p66 p66Var = this.I;
            if (p66Var != null) {
                p66Var.updateColors();
                return;
            }
            return;
        }
        this.O = true;
        int i = eve.Bi;
        fwe.X(textView4, i, null);
        fwe.X(textView3, i, null);
        fwe.X(textView2, i, null);
        int M = pm.M(21.0f);
        int i2 = eve.xi;
        int v0 = eve.v0(null, i2, false);
        int i3 = eve.zi;
        int v02 = eve.v0(null, i3, false);
        fwe.R(textView4, eve.h0(M, M, M, M, v0, v02, v02), fwe.M(i2), fwe.M(i3), null);
        int M2 = pm.M(21.0f);
        int v03 = eve.v0(null, i2, false);
        int v04 = eve.v0(null, i3, false);
        fwe.R(textView3, eve.h0(M2, M2, M2, M2, v03, v04, v04), fwe.M(i2), fwe.M(i3), null);
        int M3 = pm.M(21.0f);
        int i4 = eve.ea;
        int v05 = eve.v0(null, i4, false);
        int i5 = eve.X5;
        int p = im2.p(eve.v0(null, i5, false), jq7.E1);
        fwe.R(textView2, eve.h0(M3, M3, M3, M3, v05, p, p), fwe.M(i4), fwe.g(i5, jq7.E1), null);
        int M4 = pm.M(21.0f);
        int i6 = eve.Y6;
        int v06 = eve.v0(null, i6, false);
        int i7 = eve.c6;
        int p2 = im2.p(eve.v0(null, i7, false), 76);
        fwe.R(frameLayout, eve.h0(M4, M4, M4, M4, v06, p2, p2), fwe.M(i6), fwe.g(i7, 76), null);
        fwe.X(textView, eve.A6, null);
        fwe.s(imageView, eve.l5, null, PorterDuff.Mode.SRC_ATOP);
        TextView textView5 = (TextView) a10Var.b;
        int i8 = eve.h6;
        fwe.X(textView5, i8, null);
        int M5 = pm.M(6.0f);
        int p3 = im2.p(eve.v0(null, i8, false), 76);
        km9 h0 = eve.h0(M5, M5, M5, M5, 0, p3, p3);
        bwe g = fwe.g(i8, 76);
        a10Var.setBackground(h0);
        fwe.j(a10Var, h0, null, g, null);
        p66 p66Var2 = this.I;
        if (p66Var2 != null) {
            p66Var2.updateColors();
        }
    }

    public void setCanEdit(boolean z) {
        this.K = z;
    }

    public void setDelegate(r66 r66Var) {
        this.r = r66Var;
    }

    public void setLink(String str) {
        this.b = str;
        TextView textView = this.a;
        if (str == null) {
            textView.setText(md6.M0(2131748415, null));
        } else if (str.startsWith("https://")) {
            textView.setText(str.substring(8));
        } else {
            textView.setText(str);
        }
    }

    public void setPermanent(boolean z) {
        this.y = z;
    }

    public void setQrText(String str) {
        this.N = str;
    }

    public void setRevoke(boolean z) {
        TextView textView = this.h;
        TextView textView2 = this.e;
        TextView textView3 = this.f;
        ImageView imageView = this.d;
        if (z) {
            imageView.setVisibility(8);
            textView3.setVisibility(8);
            textView2.setVisibility(8);
            textView.setVisibility(0);
            return;
        }
        imageView.setVisibility(0);
        textView3.setVisibility(0);
        textView2.setVisibility(0);
        textView.setVisibility(8);
    }
}
