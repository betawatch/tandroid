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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class hi6 extends LinearLayout {
    public boolean H;
    public ei6 I;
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
    public gi6 r;
    public o8 s;
    public final ya1 w;
    public int x;
    public boolean y;

    public hi6(Context context, final e eVar, d01 d01Var, boolean z, boolean z2) {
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
        textView.setPadding(an.M(18.0f), an.M(13.0f), an.M(52.0f), an.M(13.0f));
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setSingleLine(true);
        frameLayout.addView(textView);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
        imageView.setContentDescription(oo6.M0(2131754834, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        final byte b = 0;
        imageView.setPadding(an.M(16.0f), 0, 0, 0);
        frameLayout.addView(imageView, hyg.e(56, -1, 21));
        addView(frameLayout, hyg.t(-1, -2, 0, 4, 0, 4, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        y4h.b(textView2, 0.025f, 1.2f);
        textView2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "..").setSpan(new gr2(0, context.getDrawable(R.drawable.msg_copy_filled)), 0, 1, 0);
        spannableStringBuilder.setSpan(new sl3(an.M(6.0f)), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) oo6.M0(2131748565, null));
        textView2.setText(spannableStringBuilder);
        textView2.setContentDescription(oo6.M0(2131748565, null));
        textView2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.o());
        textView2.setSingleLine(true);
        TextView l = dd9.l(linearLayout, textView2, hyg.q(0, 42, 1.0f, 0, 4, 0, 4, 0), context);
        this.f = l;
        y4h.b(l, 0.025f, 1.2f);
        l.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "..").setSpan(new gr2(0, context.getDrawable(R.drawable.msg_share_filled)), 0, 1, 0);
        spannableStringBuilder2.setSpan(new sl3(an.M(6.0f)), 1, 2, 0);
        spannableStringBuilder2.append((CharSequence) oo6.M0(2131748564, null));
        l.setText(spannableStringBuilder2);
        l.setContentDescription(oo6.M0(2131748564, null));
        l.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        l.setTextSize(1, 14.0f);
        l.setTypeface(an.o());
        l.setSingleLine(true);
        TextView l2 = dd9.l(linearLayout, l, hyg.m(1.0f, 0, 42, 4, 4, 0), context);
        this.h = l2;
        y4h.b(l2, 0.025f, 1.2f);
        l2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "..").setSpan(new gr2(0, context.getDrawable(R.drawable.msg_delete_filled)), 0, 1, 0);
        spannableStringBuilder3.setSpan(new sl3(an.M(8.0f)), 1, 2, 0);
        spannableStringBuilder3.append((CharSequence) oo6.M0(2131751457, null));
        spannableStringBuilder3.append((CharSequence) ".").setSpan(new sl3(an.M(5.0f)), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 0);
        l2.setText(spannableStringBuilder3);
        l2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        l2.setTextSize(1, 14.0f);
        l2.setTypeface(an.o());
        l2.setSingleLine(true);
        linearLayout.addView(l2, hyg.m(1.0f, 0, 42, 4, 4, 0));
        linearLayout.setClickable(true);
        byte b2 = 8;
        l2.setVisibility(8);
        addView(linearLayout, hyg.k(0.0f, 12.0f, 0.0f, 0.0f, -1, -2));
        ya1 ya1Var = new ya1(this, context);
        this.w = ya1Var;
        ((fi6) ya1Var.c).setAvatarsTextSize(an.M(18.0f));
        addView(ya1Var, hyg.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 44));
        textView2.setOnClickListener(new k75(this, d01Var, eVar, (byte) 6));
        if (z) {
            ya1Var.setOnClickListener(new zh6(this, (byte) 3));
        }
        l.setOnClickListener(new View.OnClickListener(this) { // from class: bi6
            public final /* synthetic */ hi6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                e eVar2 = eVar;
                switch (b3) {
                    case 0:
                        hi6 hi6Var = this.b;
                        try {
                            if (hi6Var.b != null) {
                                Context context2 = hi6Var.getContext();
                                String str = hi6Var.b;
                                eVar2.showDialog(new di6(hi6Var, context2, str, str, eVar2.getResourceProvider()));
                                break;
                            }
                        } catch (Exception e) {
                            lk4.g(e, true);
                            return;
                        }
                        break;
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = oo6.M0(2131751457, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M0;
                        dfVar.X = oo6.M0(2131751456, null);
                        alertDialog$Builder.j(oo6.M0(2131751521, null), new ai6(this.b, (byte) 2));
                        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                        eVar2.showDialog(dfVar);
                        break;
                }
            }
        });
        final byte b3 = 1;
        l2.setOnClickListener(new View.OnClickListener(this) { // from class: bi6
            public final /* synthetic */ hi6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        hi6 hi6Var = this.b;
                        try {
                            if (hi6Var.b != null) {
                                Context context2 = hi6Var.getContext();
                                String str = hi6Var.b;
                                eVar2.showDialog(new di6(hi6Var, context2, str, str, eVar2.getResourceProvider()));
                                break;
                            }
                        } catch (Exception e) {
                            lk4.g(e, true);
                            return;
                        }
                        break;
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = oo6.M0(2131751457, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M0;
                        dfVar.X = oo6.M0(2131751456, null);
                        alertDialog$Builder.j(oo6.M0(2131751521, null), new ai6(this.b, (byte) 2));
                        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                        eVar2.showDialog(dfVar);
                        break;
                }
            }
        });
        imageView.setOnClickListener(new wh((Object) this, (Object) d01Var, (Object) eVar, (Object) context, (byte) 11));
        frameLayout.setOnClickListener(new h6(this, b2));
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

    public final void c(TLRPC.TL_chatInviteExported tL_chatInviteExported, long j) {
        if (tL_chatInviteExported == null) {
            e(0, null, false);
            return;
        }
        if (TextUtils.equals(this.P, tL_chatInviteExported.link)) {
            return;
        }
        e(tL_chatInviteExported.usage, tL_chatInviteExported.importers, false);
        if (tL_chatInviteExported.usage <= 0 || tL_chatInviteExported.importers != null || this.H) {
            return;
        }
        j4d j4dVar = new j4d();
        String str = tL_chatInviteExported.link;
        if (str != null) {
            j4dVar.link = str;
        }
        j4dVar.peer = wp7.w1(aee.w0).n1(-j);
        j4dVar.offset_user = new TLRPC.TL_inputUserEmpty();
        j4dVar.limit = Math.min(tL_chatInviteExported.usage, 3);
        this.H = true;
        ConnectionsManager.getInstance(aee.w0).sendRequest(j4dVar, new k34(this, tL_chatInviteExported, (byte) 16));
    }

    public final void d() {
        e eVar = this.c;
        if (eVar.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        String M0 = oo6.M0(2131745584, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.M0(2131745587, null);
        alertDialog$Builder.j(oo6.M0(2131745585, null), new ai6(this, (byte) 1));
        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            hrd.X(textView, fqd.k7, null);
        }
        alertDialog$Builder.o();
    }

    public final void e(int i, ArrayList arrayList, boolean z) {
        this.x = i;
        ya1 ya1Var = this.w;
        if (i == 0) {
            ya1Var.setVisibility(8);
            setPadding(an.M(19.0f), an.M(18.0f), an.M(19.0f), an.M(18.0f));
        } else {
            ya1Var.setVisibility(0);
            setPadding(an.M(19.0f), an.M(18.0f), an.M(19.0f), an.M(10.0f));
            ((TextView) ya1Var.b).setText(oo6.G(i, "PeopleJoined", new Object[0]));
            ya1Var.requestLayout();
        }
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                wp7.w1(aee.w0).p4((TLRPC.User) arrayList.get(i2), false, false);
            }
            int min = Math.min(3, Math.min(i, arrayList.size()));
            ((fi6) ya1Var.c).setCount(min);
            for (int i3 = 0; i3 < min; i3++) {
                ((fi6) ya1Var.c).b(i3, aee.w0, (TLObject) arrayList.get(i3));
            }
        } else {
            ((fi6) ya1Var.c).setCount(0);
        }
        ((fi6) ya1Var.c).a(z);
    }

    public void f(SpannableStringBuilder spannableStringBuilder) {
        p51 Q = w51.b0(this.c).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }

    public final void g() {
        String str = this.b;
        boolean z = str != null && str.endsWith("?direct");
        Context context = getContext();
        String M0 = oo6.M0(2131748812, null);
        String str2 = this.b;
        String str3 = this.N;
        if (str3 == null) {
            str3 = oo6.M0(this.L ? z ? 2131746071 : 2131746072 : 2131746069, null);
        }
        ei6 ei6Var = new ei6(this, context, M0, str2, str3);
        this.I = ei6Var;
        ei6Var.z0();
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
        ya1 ya1Var = this.w;
        if (z) {
            hrd.a0(textView4);
            hrd.a0(textView3);
            hrd.a0(textView2);
            hrd.a0(frameLayout);
            hrd.a0(textView);
            hrd.a0(imageView);
            hrd.a0((TextView) ya1Var.b);
            hrd.a0(ya1Var);
            ei6 ei6Var = this.I;
            if (ei6Var != null) {
                ei6Var.updateColors();
                return;
            }
            return;
        }
        this.O = true;
        int i = fqd.Bi;
        hrd.X(textView4, i, null);
        hrd.X(textView3, i, null);
        hrd.X(textView2, i, null);
        int M = an.M(21.0f);
        int i2 = fqd.xi;
        int v0 = fqd.v0(null, i2, false);
        int i3 = fqd.zi;
        int v02 = fqd.v0(null, i3, false);
        hrd.R(textView4, fqd.h0(M, M, M, M, v0, v02, v02), hrd.M(i2), hrd.M(i3), null);
        int M2 = an.M(21.0f);
        int v03 = fqd.v0(null, i2, false);
        int v04 = fqd.v0(null, i3, false);
        hrd.R(textView3, fqd.h0(M2, M2, M2, M2, v03, v04, v04), hrd.M(i2), hrd.M(i3), null);
        int M3 = an.M(21.0f);
        int i4 = fqd.ea;
        int v05 = fqd.v0(null, i4, false);
        int i5 = fqd.X5;
        int p = fr2.p(fqd.v0(null, i5, false), q28.E1);
        hrd.R(textView2, fqd.h0(M3, M3, M3, M3, v05, p, p), hrd.M(i4), hrd.g(i5, q28.E1), null);
        int M4 = an.M(21.0f);
        int i6 = fqd.Y6;
        int v06 = fqd.v0(null, i6, false);
        int i7 = fqd.c6;
        int p2 = fr2.p(fqd.v0(null, i7, false), 76);
        hrd.R(frameLayout, fqd.h0(M4, M4, M4, M4, v06, p2, p2), hrd.M(i6), hrd.g(i7, 76), null);
        hrd.X(textView, fqd.A6, null);
        hrd.s(imageView, fqd.l5, null, PorterDuff.Mode.SRC_ATOP);
        TextView textView5 = (TextView) ya1Var.b;
        int i8 = fqd.h6;
        hrd.X(textView5, i8, null);
        int M5 = an.M(6.0f);
        int p3 = fr2.p(fqd.v0(null, i8, false), 76);
        f3a h0 = fqd.h0(M5, M5, M5, M5, 0, p3, p3);
        drd g = hrd.g(i8, 76);
        ya1Var.setBackground(h0);
        hrd.j(ya1Var, h0, null, g, null);
        ei6 ei6Var2 = this.I;
        if (ei6Var2 != null) {
            ei6Var2.updateColors();
        }
    }

    public void setCanEdit(boolean z) {
        this.K = z;
    }

    public void setDelegate(gi6 gi6Var) {
        this.r = gi6Var;
    }

    public void setLink(String str) {
        this.b = str;
        TextView textView = this.a;
        if (str == null) {
            textView.setText(oo6.M0(2131748418, null));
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
