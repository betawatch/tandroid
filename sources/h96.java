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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public class h96 extends LinearLayout {
    public boolean E;
    public e96 F;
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
    public g96 r;
    public m8 s;
    public final b91 w;
    public int x;
    public boolean y;

    public h96(Context context, final e eVar, ly0 ly0Var, boolean z, boolean z2) {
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
        textView.setPadding(pl.M(18.0f), pl.M(13.0f), pl.M(40.0f), pl.M(13.0f));
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setSingleLine(true);
        frameLayout.addView(textView);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
        imageView.setContentDescription(qf6.M0(2131754834, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, sye.e(40, 48, 21));
        addView(frameLayout, sye.t(-1, -2, 0, 4, 0, 4, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        final byte b = 0;
        linearLayout.setOrientation(0);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        d5f.b(textView2, 0.025f, 1.2f);
        textView2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "..").setSpan(new no2(0, context.getDrawable(R.drawable.msg_copy_filled)), 0, 1, 0);
        spannableStringBuilder.setSpan(new lh3(pl.M(6.0f)), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) qf6.M0(2131748669, null));
        textView2.setText(spannableStringBuilder);
        textView2.setContentDescription(qf6.M0(2131748669, null));
        textView2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pl.o());
        textView2.setSingleLine(true);
        TextView m = op8.m(linearLayout, textView2, sye.q(0, 42, 1.0f, 0, 4, 0, 4, 0), context);
        this.f = m;
        d5f.b(m, 0.025f, 1.2f);
        m.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "..").setSpan(new no2(0, context.getDrawable(R.drawable.msg_share_filled)), 0, 1, 0);
        spannableStringBuilder2.setSpan(new lh3(pl.M(6.0f)), 1, 2, 0);
        spannableStringBuilder2.append((CharSequence) qf6.M0(2131748668, null));
        m.setText(spannableStringBuilder2);
        m.setContentDescription(qf6.M0(2131748668, null));
        m.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        m.setTextSize(1, 14.0f);
        m.setTypeface(pl.o());
        m.setSingleLine(true);
        TextView m2 = op8.m(linearLayout, m, sye.m(1.0f, 0, 42, 4, 4, 0), context);
        this.h = m2;
        d5f.b(m2, 0.025f, 1.2f);
        m2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "..").setSpan(new no2(0, context.getDrawable(R.drawable.msg_delete_filled)), 0, 1, 0);
        spannableStringBuilder3.setSpan(new lh3(pl.M(8.0f)), 1, 2, 0);
        spannableStringBuilder3.append((CharSequence) qf6.M0(2131751491, null));
        spannableStringBuilder3.append((CharSequence) ".").setSpan(new lh3(pl.M(5.0f)), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 0);
        m2.setText(spannableStringBuilder3);
        m2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        m2.setTextSize(1, 14.0f);
        m2.setTypeface(pl.o());
        m2.setSingleLine(true);
        linearLayout.addView(m2, sye.m(1.0f, 0, 42, 4, 4, 0));
        linearLayout.setClickable(true);
        byte b2 = 8;
        m2.setVisibility(8);
        addView(linearLayout, sye.k(0.0f, 12.0f, 0.0f, 0.0f, -1, -2));
        b91 b91Var = new b91(this, context);
        this.w = b91Var;
        ((f96) b91Var.c).setAvatarsTextSize(pl.M(18.0f));
        addView(b91Var, sye.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 44));
        textView2.setOnClickListener(new vz4(this, ly0Var, eVar, (byte) 6));
        if (z) {
            b91Var.setOnClickListener(new b96(this, b));
        }
        m.setOnClickListener(new View.OnClickListener(this) { // from class: c96
            public final /* synthetic */ h96 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                e eVar2 = eVar;
                switch (b3) {
                    case 0:
                        h96 h96Var = this.b;
                        try {
                            if (h96Var.b != null) {
                                Context context2 = h96Var.getContext();
                                String str = h96Var.b;
                                eVar2.showDialog(new d96(h96Var, context2, str, str, eVar2.getResourceProvider()));
                                break;
                            }
                        } catch (Exception e) {
                            ve4.g(e, true);
                            return;
                        }
                        break;
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = qf6.M0(2131751491, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        qdVar.U = qf6.M0(2131751490, null);
                        alertDialog$Builder.j(qf6.M0(2131751555, null), new a96(this.b, (byte) 0));
                        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                        eVar2.showDialog(qdVar);
                        break;
                }
            }
        });
        final byte b3 = 1;
        m2.setOnClickListener(new View.OnClickListener(this) { // from class: c96
            public final /* synthetic */ h96 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        h96 h96Var = this.b;
                        try {
                            if (h96Var.b != null) {
                                Context context2 = h96Var.getContext();
                                String str = h96Var.b;
                                eVar2.showDialog(new d96(h96Var, context2, str, str, eVar2.getResourceProvider()));
                                break;
                            }
                        } catch (Exception e) {
                            ve4.g(e, true);
                            return;
                        }
                        break;
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = qf6.M0(2131751491, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        qdVar.U = qf6.M0(2131751490, null);
                        alertDialog$Builder.j(qf6.M0(2131751555, null), new a96(this.b, (byte) 0));
                        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                        eVar2.showDialog(qdVar);
                        break;
                }
            }
        });
        imageView.setOnClickListener(new kg((Object) this, (Object) context, (Object) ly0Var, (Object) eVar, (byte) 11));
        frameLayout.setOnClickListener(new g6(this, b2));
        f();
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
            d(0, null, false);
            return;
        }
        if (TextUtils.equals(this.M, tL_chatInviteExported.link)) {
            return;
        }
        d(tL_chatInviteExported.usage, tL_chatInviteExported.importers, false);
        if (tL_chatInviteExported.usage <= 0 || tL_chatInviteExported.importers != null || this.E) {
            return;
        }
        TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
        String str = tL_chatInviteExported.link;
        if (str != null) {
            tL_messages_getChatInviteImporters.flags |= 2;
            tL_messages_getChatInviteImporters.link = str;
        }
        tL_messages_getChatInviteImporters.peer = ah7.s1(ygc.t0).j1(-j);
        tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
        tL_messages_getChatInviteImporters.limit = Math.min(tL_chatInviteExported.usage, 3);
        this.E = true;
        ConnectionsManager.getInstance(ygc.t0).sendRequest(tL_messages_getChatInviteImporters, new qy3(this, tL_chatInviteExported, (byte) 15));
    }

    public final void d(int i, ArrayList arrayList, boolean z) {
        this.x = i;
        b91 b91Var = this.w;
        if (i == 0) {
            b91Var.setVisibility(8);
            setPadding(pl.M(19.0f), pl.M(18.0f), pl.M(19.0f), pl.M(18.0f));
        } else {
            b91Var.setVisibility(0);
            setPadding(pl.M(19.0f), pl.M(18.0f), pl.M(19.0f), pl.M(10.0f));
            ((TextView) b91Var.b).setText(qf6.G(i, "PeopleJoined", new Object[0]));
            b91Var.requestLayout();
        }
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ah7.s1(ygc.t0).j4((TLRPC.User) arrayList.get(i2), false, false);
            }
            int min = Math.min(3, Math.min(i, arrayList.size()));
            ((f96) b91Var.c).setCount(min);
            for (int i3 = 0; i3 < min; i3++) {
                ((f96) b91Var.c).b(i3, ygc.t0, (TLObject) arrayList.get(i3));
            }
        } else {
            ((f96) b91Var.c).setCount(0);
        }
        ((f96) b91Var.c).a(z);
    }

    public void e(SpannableStringBuilder spannableStringBuilder) {
        u31 Q = c41.b0(this.c).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }

    public final void f() {
        boolean z = this.L;
        ImageView imageView = this.d;
        TextView textView = this.a;
        FrameLayout frameLayout = this.n;
        TextView textView2 = this.h;
        TextView textView3 = this.f;
        TextView textView4 = this.e;
        b91 b91Var = this.w;
        if (z) {
            uub.a0(textView4);
            uub.a0(textView3);
            uub.a0(textView2);
            uub.a0(frameLayout);
            uub.a0(textView);
            uub.a0(imageView);
            uub.a0((TextView) b91Var.b);
            uub.a0(b91Var);
            e96 e96Var = this.F;
            if (e96Var != null) {
                e96Var.updateColors();
                return;
            }
            return;
        }
        this.L = true;
        int i = wtb.Ji;
        uub.X(textView4, i, null);
        uub.X(textView3, i, null);
        uub.X(textView2, i, null);
        int M = pl.M(21.0f);
        int i2 = wtb.Fi;
        int w0 = wtb.w0(null, i2, false);
        int i3 = wtb.Hi;
        int w02 = wtb.w0(null, i3, false);
        uub.R(textView4, wtb.i0(M, M, M, M, w0, w02, w02), uub.M(i2), uub.M(i3), null);
        int M2 = pl.M(21.0f);
        int w03 = wtb.w0(null, i2, false);
        int w04 = wtb.w0(null, i3, false);
        uub.R(textView3, wtb.i0(M2, M2, M2, M2, w03, w04, w04), uub.M(i2), uub.M(i3), null);
        int M3 = pl.M(21.0f);
        int i4 = wtb.ka;
        int w05 = wtb.w0(null, i4, false);
        int i5 = wtb.d6;
        int o = mo2.o(wtb.w0(null, i5, false), es7.E1);
        uub.R(textView2, wtb.i0(M3, M3, M3, M3, w05, o, o), uub.M(i4), uub.g(i5, es7.E1), null);
        int M4 = pl.M(21.0f);
        int i6 = wtb.e7;
        int w06 = wtb.w0(null, i6, false);
        int i7 = wtb.i6;
        int o2 = mo2.o(wtb.w0(null, i7, false), 76);
        uub.R(frameLayout, wtb.i0(M4, M4, M4, M4, w06, o2, o2), uub.M(i6), uub.g(i7, 76), null);
        uub.X(textView, wtb.G6, null);
        uub.s(imageView, wtb.r5, null, PorterDuff.Mode.SRC_ATOP);
        TextView textView5 = (TextView) b91Var.b;
        int i8 = wtb.n6;
        uub.X(textView5, i8, null);
        int M5 = pl.M(6.0f);
        int o3 = mo2.o(wtb.w0(null, i8, false), 76);
        fg0 i0 = wtb.i0(M5, M5, M5, M5, 0, o3, o3);
        qub g = uub.g(i8, 76);
        b91Var.setBackground(i0);
        uub.j(b91Var, i0, null, g, null);
        e96 e96Var2 = this.F;
        if (e96Var2 != null) {
            e96Var2.updateColors();
        }
    }

    public void setCanEdit(boolean z) {
        this.H = z;
    }

    public void setDelegate(g96 g96Var) {
        this.r = g96Var;
    }

    public void setLink(String str) {
        this.b = str;
        TextView textView = this.a;
        if (str == null) {
            textView.setText(qf6.M0(2131748522, null));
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
