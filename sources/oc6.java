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
import org.telegram.tlgen.TLMethod_messages_getChatInviteImporters;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class oc6 extends LinearLayout {
    public boolean E;
    public lc6 F;
    public boolean G;
    public boolean H;
    public final boolean I;
    public final float[] J;
    public String K;
    public boolean L;
    public String M;
    public final TextView a;
    public String b;
    public final e c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final FrameLayout n;
    public nc6 r;
    public o8 s;
    public final m91 w;
    public int x;
    public boolean y;

    public oc6(Context context, final e eVar, ry0 ry0Var, boolean z, boolean z2) {
        super(context);
        this.H = true;
        this.J = new float[2];
        this.c = eVar;
        this.y = z;
        this.I = z2;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(bm.M(18.0f), bm.M(13.0f), bm.M(52.0f), bm.M(13.0f));
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setSingleLine(true);
        frameLayout.addView(textView);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
        imageView.setContentDescription(wi6.M0(2131754834, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        final byte b = 0;
        imageView.setPadding(bm.M(16.0f), 0, 0, 0);
        frameLayout.addView(imageView, n6f.e(56, -1, 21));
        addView(frameLayout, n6f.t(-1, -2, 0, 4, 0, 4, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        bdf.b(textView2, 0.025f, 1.2f);
        textView2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "..").setSpan(new gp2(0, context.getDrawable(R.drawable.msg_copy_filled)), 0, 1, 0);
        spannableStringBuilder.setSpan(new gi3(bm.M(6.0f)), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) wi6.M0(2131748595, null));
        textView2.setText(spannableStringBuilder);
        textView2.setContentDescription(wi6.M0(2131748595, null));
        textView2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setSingleLine(true);
        TextView j = nu9.j(linearLayout, textView2, n6f.q(0, 42, 1.0f, 0, 4, 0, 4, 0), context);
        this.f = j;
        bdf.b(j, 0.025f, 1.2f);
        j.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "..").setSpan(new gp2(0, context.getDrawable(R.drawable.msg_share_filled)), 0, 1, 0);
        spannableStringBuilder2.setSpan(new gi3(bm.M(6.0f)), 1, 2, 0);
        spannableStringBuilder2.append((CharSequence) wi6.M0(2131748594, null));
        j.setText(spannableStringBuilder2);
        j.setContentDescription(wi6.M0(2131748594, null));
        j.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        j.setTextSize(1, 14.0f);
        j.setTypeface(bm.o());
        j.setSingleLine(true);
        TextView j2 = nu9.j(linearLayout, j, n6f.m(1.0f, 0, 42, 4, 4, 0), context);
        this.h = j2;
        bdf.b(j2, 0.025f, 1.2f);
        j2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "..").setSpan(new gp2(0, context.getDrawable(R.drawable.msg_delete_filled)), 0, 1, 0);
        spannableStringBuilder3.setSpan(new gi3(bm.M(8.0f)), 1, 2, 0);
        spannableStringBuilder3.append((CharSequence) wi6.M0(2131751490, null));
        spannableStringBuilder3.append((CharSequence) ".").setSpan(new gi3(bm.M(5.0f)), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 0);
        j2.setText(spannableStringBuilder3);
        j2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        j2.setTextSize(1, 14.0f);
        j2.setTypeface(bm.o());
        j2.setSingleLine(true);
        linearLayout.addView(j2, n6f.m(1.0f, 0, 42, 4, 4, 0));
        linearLayout.setClickable(true);
        byte b2 = 8;
        j2.setVisibility(8);
        addView(linearLayout, n6f.k(0.0f, 12.0f, 0.0f, 0.0f, -1, -2));
        m91 m91Var = new m91(this, context);
        this.w = m91Var;
        ((mc6) m91Var.c).setAvatarsTextSize(bm.M(18.0f));
        addView(m91Var, n6f.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 44));
        textView2.setOnClickListener(new p25(this, ry0Var, eVar, (byte) 6));
        if (z) {
            m91Var.setOnClickListener(new gc6(this, (byte) 3));
        }
        j.setOnClickListener(new View.OnClickListener(this) { // from class: ic6
            public final /* synthetic */ oc6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                e eVar2 = eVar;
                switch (b3) {
                    case 0:
                        oc6 oc6Var = this.b;
                        try {
                            if (oc6Var.b != null) {
                                Context context2 = oc6Var.getContext();
                                String str = oc6Var.b;
                                eVar2.showDialog(new kc6(oc6Var, context2, str, str, eVar2.getResourceProvider()));
                                break;
                            }
                        } catch (Exception e) {
                            zf4.g(e, true);
                            return;
                        }
                        break;
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = wi6.M0(2131751490, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = wi6.M0(2131751489, null);
                        alertDialog$Builder.j(wi6.M0(2131751554, null), new hc6(this.b, (byte) 2));
                        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                        eVar2.showDialog(deVar);
                        break;
                }
            }
        });
        final byte b3 = 1;
        j2.setOnClickListener(new View.OnClickListener(this) { // from class: ic6
            public final /* synthetic */ oc6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        oc6 oc6Var = this.b;
                        try {
                            if (oc6Var.b != null) {
                                Context context2 = oc6Var.getContext();
                                String str = oc6Var.b;
                                eVar2.showDialog(new kc6(oc6Var, context2, str, str, eVar2.getResourceProvider()));
                                break;
                            }
                        } catch (Exception e) {
                            zf4.g(e, true);
                            return;
                        }
                        break;
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = wi6.M0(2131751490, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = wi6.M0(2131751489, null);
                        alertDialog$Builder.j(wi6.M0(2131751554, null), new hc6(this.b, (byte) 2));
                        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                        eVar2.showDialog(deVar);
                        break;
                }
            }
        });
        imageView.setOnClickListener(new wg((Object) this, (Object) ry0Var, (Object) eVar, (Object) context, (byte) 11));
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
        if (this.G != z) {
            this.G = z;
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
        if (TextUtils.equals(this.M, tL_chatInviteExported.link)) {
            return;
        }
        e(tL_chatInviteExported.usage, tL_chatInviteExported.importers, false);
        if (tL_chatInviteExported.usage <= 0 || tL_chatInviteExported.importers != null || this.E) {
            return;
        }
        TLMethod_messages_getChatInviteImporters tLMethod_messages_getChatInviteImporters = new TLMethod_messages_getChatInviteImporters();
        String str = tL_chatInviteExported.link;
        if (str != null) {
            tLMethod_messages_getChatInviteImporters.link = str;
        }
        tLMethod_messages_getChatInviteImporters.peer = pk7.u1(znc.t0).l1(-j);
        tLMethod_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
        tLMethod_messages_getChatInviteImporters.limit = Math.min(tL_chatInviteExported.usage, 3);
        this.E = true;
        ConnectionsManager.getInstance(znc.t0).sendRequest(tLMethod_messages_getChatInviteImporters, new oz3(this, tL_chatInviteExported, (byte) 16));
    }

    public final void d() {
        e eVar = this.c;
        if (eVar.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        String M0 = wi6.M0(2131745612, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131745615, null);
        alertDialog$Builder.j(wi6.M0(2131745613, null), new hc6(this, (byte) 1));
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            r1c.X(textView, p0c.k7, null);
        }
        alertDialog$Builder.o();
    }

    public final void e(int i, ArrayList arrayList, boolean z) {
        this.x = i;
        m91 m91Var = this.w;
        if (i == 0) {
            m91Var.setVisibility(8);
            setPadding(bm.M(19.0f), bm.M(18.0f), bm.M(19.0f), bm.M(18.0f));
        } else {
            m91Var.setVisibility(0);
            setPadding(bm.M(19.0f), bm.M(18.0f), bm.M(19.0f), bm.M(10.0f));
            ((TextView) m91Var.b).setText(wi6.G(i, "PeopleJoined", new Object[0]));
            m91Var.requestLayout();
        }
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                pk7.u1(znc.t0).l4((TLRPC.User) arrayList.get(i2), false, false);
            }
            int min = Math.min(3, Math.min(i, arrayList.size()));
            ((mc6) m91Var.c).setCount(min);
            for (int i3 = 0; i3 < min; i3++) {
                ((mc6) m91Var.c).b(i3, znc.t0, (TLObject) arrayList.get(i3));
            }
        } else {
            ((mc6) m91Var.c).setCount(0);
        }
        ((mc6) m91Var.c).a(z);
    }

    public void f(SpannableStringBuilder spannableStringBuilder) {
        b41 Q = j41.b0(this.c).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }

    public final void g() {
        String str = this.b;
        boolean z = str != null && str.endsWith("?direct");
        Context context = getContext();
        String M0 = wi6.M0(2131748842, null);
        String str2 = this.b;
        String str3 = this.K;
        if (str3 == null) {
            str3 = wi6.M0(this.I ? z ? 2131746099 : 2131746100 : 2131746097, null);
        }
        lc6 lc6Var = new lc6(this, context, M0, str2, str3);
        this.F = lc6Var;
        lc6Var.z0();
        this.F.show();
        o8 o8Var = this.s;
        if (o8Var != null) {
            o8Var.d(true);
        }
    }

    public final void h() {
        boolean z = this.L;
        ImageView imageView = this.d;
        TextView textView = this.a;
        FrameLayout frameLayout = this.n;
        TextView textView2 = this.h;
        TextView textView3 = this.f;
        TextView textView4 = this.e;
        m91 m91Var = this.w;
        if (z) {
            r1c.a0(textView4);
            r1c.a0(textView3);
            r1c.a0(textView2);
            r1c.a0(frameLayout);
            r1c.a0(textView);
            r1c.a0(imageView);
            r1c.a0((TextView) m91Var.b);
            r1c.a0(m91Var);
            lc6 lc6Var = this.F;
            if (lc6Var != null) {
                lc6Var.updateColors();
                return;
            }
            return;
        }
        this.L = true;
        int i = p0c.Bi;
        r1c.X(textView4, i, null);
        r1c.X(textView3, i, null);
        r1c.X(textView2, i, null);
        int M = bm.M(21.0f);
        int i2 = p0c.xi;
        int v0 = p0c.v0(null, i2, false);
        int i3 = p0c.zi;
        int v02 = p0c.v0(null, i3, false);
        r1c.R(textView4, p0c.h0(M, M, M, M, v0, v02, v02), r1c.M(i2), r1c.M(i3), null);
        int M2 = bm.M(21.0f);
        int v03 = p0c.v0(null, i2, false);
        int v04 = p0c.v0(null, i3, false);
        r1c.R(textView3, p0c.h0(M2, M2, M2, M2, v03, v04, v04), r1c.M(i2), r1c.M(i3), null);
        int M3 = bm.M(21.0f);
        int i4 = p0c.ea;
        int v05 = p0c.v0(null, i4, false);
        int i5 = p0c.X5;
        int p = fp2.p(p0c.v0(null, i5, false), xw7.E1);
        r1c.R(textView2, p0c.h0(M3, M3, M3, M3, v05, p, p), r1c.M(i4), r1c.g(i5, xw7.E1), null);
        int M4 = bm.M(21.0f);
        int i6 = p0c.Y6;
        int v06 = p0c.v0(null, i6, false);
        int i7 = p0c.c6;
        int p2 = fp2.p(p0c.v0(null, i7, false), 76);
        r1c.R(frameLayout, p0c.h0(M4, M4, M4, M4, v06, p2, p2), r1c.M(i6), r1c.g(i7, 76), null);
        r1c.X(textView, p0c.A6, null);
        r1c.s(imageView, p0c.l5, null, PorterDuff.Mode.SRC_ATOP);
        TextView textView5 = (TextView) m91Var.b;
        int i8 = p0c.h6;
        r1c.X(textView5, i8, null);
        int M5 = bm.M(6.0f);
        int p3 = fp2.p(p0c.v0(null, i8, false), 76);
        tx9 h0 = p0c.h0(M5, M5, M5, M5, 0, p3, p3);
        n1c g = r1c.g(i8, 76);
        m91Var.setBackground(h0);
        r1c.j(m91Var, h0, null, g, null);
        lc6 lc6Var2 = this.F;
        if (lc6Var2 != null) {
            lc6Var2.updateColors();
        }
    }

    public void setCanEdit(boolean z) {
        this.H = z;
    }

    public void setDelegate(nc6 nc6Var) {
        this.r = nc6Var;
    }

    public void setLink(String str) {
        this.b = str;
        TextView textView = this.a;
        if (str == null) {
            textView.setText(wi6.M0(2131748448, null));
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
        this.K = str;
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
