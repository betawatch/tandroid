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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class jc6 extends LinearLayout {
    public boolean H;
    public gc6 I;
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
    public ic6 r;
    public m8 s;
    public final v91 w;
    public int x;
    public boolean y;

    public jc6(Context context, final e eVar, dz0 dz0Var, boolean z, boolean z2) {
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
        textView.setPadding(nm.M(18.0f), nm.M(13.0f), nm.M(52.0f), nm.M(13.0f));
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setSingleLine(true);
        frameLayout.addView(textView);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
        imageView.setContentDescription(fj6.M0(2131754834, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        final byte b = 0;
        imageView.setPadding(nm.M(16.0f), 0, 0, 0);
        frameLayout.addView(imageView, euh.e(56, -1, 21));
        addView(frameLayout, euh.t(-1, -2, 0, 4, 0, 4, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        u0i.b(textView2, 0.025f, 1.2f);
        textView2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "..").setSpan(new to2(0, context.getDrawable(R.drawable.msg_copy_filled)), 0, 1, 0);
        spannableStringBuilder.setSpan(new wi3(nm.M(6.0f)), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) fj6.M0(2131748562, null));
        textView2.setText(spannableStringBuilder);
        textView2.setContentDescription(fj6.M0(2131748562, null));
        textView2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(nm.o());
        textView2.setSingleLine(true);
        TextView l = y69.l(linearLayout, textView2, euh.q(0, 42, 1.0f, 0, 4, 0, 4, 0), context);
        this.f = l;
        u0i.b(l, 0.025f, 1.2f);
        l.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "..").setSpan(new to2(0, context.getDrawable(R.drawable.msg_share_filled)), 0, 1, 0);
        spannableStringBuilder2.setSpan(new wi3(nm.M(6.0f)), 1, 2, 0);
        spannableStringBuilder2.append((CharSequence) fj6.M0(2131748561, null));
        l.setText(spannableStringBuilder2);
        l.setContentDescription(fj6.M0(2131748561, null));
        l.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        l.setTextSize(1, 14.0f);
        l.setTypeface(nm.o());
        l.setSingleLine(true);
        TextView l2 = y69.l(linearLayout, l, euh.m(1.0f, 0, 42, 4, 4, 0), context);
        this.h = l2;
        u0i.b(l2, 0.025f, 1.2f);
        l2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "..").setSpan(new to2(0, context.getDrawable(R.drawable.msg_delete_filled)), 0, 1, 0);
        spannableStringBuilder3.setSpan(new wi3(nm.M(8.0f)), 1, 2, 0);
        spannableStringBuilder3.append((CharSequence) fj6.M0(2131751457, null));
        spannableStringBuilder3.append((CharSequence) ".").setSpan(new wi3(nm.M(5.0f)), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 0);
        l2.setText(spannableStringBuilder3);
        l2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        l2.setTextSize(1, 14.0f);
        l2.setTypeface(nm.o());
        l2.setSingleLine(true);
        linearLayout.addView(l2, euh.m(1.0f, 0, 42, 4, 4, 0));
        linearLayout.setClickable(true);
        l2.setVisibility(8);
        addView(linearLayout, euh.k(0.0f, 12.0f, 0.0f, 0.0f, -1, -2));
        v91 v91Var = new v91(this, context);
        this.w = v91Var;
        ((hc6) v91Var.c).setAvatarsTextSize(nm.M(18.0f));
        addView(v91Var, euh.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 44));
        textView2.setOnClickListener(new l35(this, dz0Var, eVar, (byte) 6));
        if (z) {
            v91Var.setOnClickListener(new bc6(this, (byte) 3));
        }
        l.setOnClickListener(new View.OnClickListener(this) { // from class: dc6
            public final /* synthetic */ jc6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                e eVar2 = eVar;
                switch (b2) {
                    case 0:
                        jc6 jc6Var = this.b;
                        try {
                            if (jc6Var.b != null) {
                                Context context2 = jc6Var.getContext();
                                String str = jc6Var.b;
                                eVar2.showDialog(new fc6(jc6Var, context2, str, str, eVar2.getResourceProvider()));
                                break;
                            }
                        } catch (Exception e) {
                            ug4.g(e, true);
                            return;
                        }
                        break;
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = fj6.M0(2131751457, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        zeVar.X = fj6.M0(2131751456, null);
                        alertDialog$Builder.j(fj6.M0(2131751521, null), new cc6(this.b, (byte) 2));
                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                        eVar2.showDialog(zeVar);
                        break;
                }
            }
        });
        final byte b2 = 1;
        l2.setOnClickListener(new View.OnClickListener(this) { // from class: dc6
            public final /* synthetic */ jc6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        jc6 jc6Var = this.b;
                        try {
                            if (jc6Var.b != null) {
                                Context context2 = jc6Var.getContext();
                                String str = jc6Var.b;
                                eVar2.showDialog(new fc6(jc6Var, context2, str, str, eVar2.getResourceProvider()));
                                break;
                            }
                        } catch (Exception e) {
                            ug4.g(e, true);
                            return;
                        }
                        break;
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = fj6.M0(2131751457, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        zeVar.X = fj6.M0(2131751456, null);
                        alertDialog$Builder.j(fj6.M0(2131751521, null), new cc6(this.b, (byte) 2));
                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                        eVar2.showDialog(zeVar);
                        break;
                }
            }
        });
        imageView.setOnClickListener(new th((Object) this, (Object) dz0Var, (Object) eVar, (Object) context, (byte) 11));
        frameLayout.setOnClickListener(new g6(this, (byte) 9));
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

    public final void c(o2c o2cVar, long j) {
        if (o2cVar == null) {
            e(0, null, false);
            return;
        }
        if (TextUtils.equals(this.P, o2cVar.link)) {
            return;
        }
        e(o2cVar.usage, o2cVar.importers, false);
        if (o2cVar.usage <= 0 || o2cVar.importers != null || this.H) {
            return;
        }
        n0e n0eVar = new n0e();
        String str = o2cVar.link;
        if (str != null) {
            n0eVar.link = str;
        }
        n0eVar.peer = mk7.w1(t9f.w0).n1(-j);
        n0eVar.offset_user = new ubc();
        n0eVar.limit = Math.min(o2cVar.usage, 3);
        this.H = true;
        ConnectionsManager.getInstance(t9f.w0).sendRequest(n0eVar, new j04(this, o2cVar, (byte) 16));
    }

    public final void d() {
        e eVar = this.c;
        if (eVar.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        String M0 = fj6.M0(2131745551, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131745554, null);
        alertDialog$Builder.j(fj6.M0(2131745552, null), new cc6(this, (byte) 1));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            ane.X(textView, yle.k7, null);
        }
        alertDialog$Builder.o();
    }

    public final void e(int i, ArrayList arrayList, boolean z) {
        this.x = i;
        v91 v91Var = this.w;
        if (i == 0) {
            v91Var.setVisibility(8);
            setPadding(nm.M(19.0f), nm.M(18.0f), nm.M(19.0f), nm.M(18.0f));
        } else {
            v91Var.setVisibility(0);
            setPadding(nm.M(19.0f), nm.M(18.0f), nm.M(19.0f), nm.M(10.0f));
            ((TextView) v91Var.b).setText(fj6.G(i, "PeopleJoined", new Object[0]));
            v91Var.requestLayout();
        }
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                mk7.w1(t9f.w0).n4((k2d) arrayList.get(i2), false, false);
            }
            int min = Math.min(3, Math.min(i, arrayList.size()));
            ((hc6) v91Var.c).setCount(min);
            for (int i3 = 0; i3 < min; i3++) {
                ((hc6) v91Var.c).b(i3, t9f.w0, (TLObject) arrayList.get(i3));
            }
        } else {
            ((hc6) v91Var.c).setCount(0);
        }
        ((hc6) v91Var.c).a(z);
    }

    public void f(SpannableStringBuilder spannableStringBuilder) {
        o41 Q = v41.b0(this.c).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }

    public final void g() {
        String str = this.b;
        boolean z = str != null && str.endsWith("?direct");
        Context context = getContext();
        String M0 = fj6.M0(2131748812, null);
        String str2 = this.b;
        String str3 = this.N;
        if (str3 == null) {
            str3 = fj6.M0(this.L ? z ? 2131746038 : 2131746039 : 2131746036, null);
        }
        gc6 gc6Var = new gc6(this, context, M0, str2, str3);
        this.I = gc6Var;
        gc6Var.z0();
        this.I.show();
        m8 m8Var = this.s;
        if (m8Var != null) {
            m8Var.d(true);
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
        v91 v91Var = this.w;
        if (z) {
            ane.a0(textView4);
            ane.a0(textView3);
            ane.a0(textView2);
            ane.a0(frameLayout);
            ane.a0(textView);
            ane.a0(imageView);
            ane.a0((TextView) v91Var.b);
            ane.a0(v91Var);
            gc6 gc6Var = this.I;
            if (gc6Var != null) {
                gc6Var.updateColors();
                return;
            }
            return;
        }
        this.O = true;
        int i = yle.Bi;
        ane.X(textView4, i, null);
        ane.X(textView3, i, null);
        ane.X(textView2, i, null);
        int M = nm.M(21.0f);
        int i2 = yle.xi;
        int v0 = yle.v0(null, i2, false);
        int i3 = yle.zi;
        int v02 = yle.v0(null, i3, false);
        ane.R(textView4, yle.h0(M, M, M, M, v0, v02, v02), ane.M(i2), ane.M(i3), null);
        int M2 = nm.M(21.0f);
        int v03 = yle.v0(null, i2, false);
        int v04 = yle.v0(null, i3, false);
        ane.R(textView3, yle.h0(M2, M2, M2, M2, v03, v04, v04), ane.M(i2), ane.M(i3), null);
        int M3 = nm.M(21.0f);
        int i4 = yle.ea;
        int v05 = yle.v0(null, i4, false);
        int i5 = yle.X5;
        int p = so2.p(yle.v0(null, i5, false), ex7.E1);
        ane.R(textView2, yle.h0(M3, M3, M3, M3, v05, p, p), ane.M(i4), ane.g(i5, ex7.E1), null);
        int M4 = nm.M(21.0f);
        int i6 = yle.Y6;
        int v06 = yle.v0(null, i6, false);
        int i7 = yle.c6;
        int p2 = so2.p(yle.v0(null, i7, false), 76);
        ane.R(frameLayout, yle.h0(M4, M4, M4, M4, v06, p2, p2), ane.M(i6), ane.g(i7, 76), null);
        ane.X(textView, yle.A6, null);
        ane.s(imageView, yle.l5, null, PorterDuff.Mode.SRC_ATOP);
        TextView textView5 = (TextView) v91Var.b;
        int i8 = yle.h6;
        ane.X(textView5, i8, null);
        int M5 = nm.M(6.0f);
        int p3 = so2.p(yle.v0(null, i8, false), 76);
        qw9 h0 = yle.h0(M5, M5, M5, M5, 0, p3, p3);
        wme g = ane.g(i8, 76);
        v91Var.setBackground(h0);
        ane.j(v91Var, h0, null, g, null);
        gc6 gc6Var2 = this.I;
        if (gc6Var2 != null) {
            gc6Var2.updateColors();
        }
    }

    public void setCanEdit(boolean z) {
        this.K = z;
    }

    public void setDelegate(ic6 ic6Var) {
        this.r = ic6Var;
    }

    public void setLink(String str) {
        this.b = str;
        TextView textView = this.a;
        if (str == null) {
            textView.setText(fj6.M0(2131748415, null));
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
