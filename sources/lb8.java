// default package

import android.content.Context;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class lb8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dd8 b;

    public /* synthetic */ lb8(dd8 dd8Var, byte b) {
        this.a = b;
        this.b = dd8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x039d  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        SpannableStringBuilder U2;
        boolean z;
        udb udbVar;
        byte b = this.a;
        dd8 dd8Var = this.b;
        switch (b) {
            case 0:
                kc8 kc8Var = dd8Var.C0;
                TL_stories.StoryItem storyItem = dd8Var.o1.a;
                if (storyItem != null) {
                    if (dd8Var.c1) {
                        boolean isEmpty = storyItem.privacy.isEmpty();
                        int i = dd8Var.c2;
                        dd8Var.r0(isEmpty ? new mhb(3, i, new ArrayList()) : new mhb(i, storyItem.privacy), storyItem);
                        break;
                    } else {
                        if (dd8Var.f0 == null) {
                            uk5 uk5Var = new uk5(dd8Var.getContext(), 1);
                            uk5Var.q(true);
                            uk5Var.L = Layout.Alignment.ALIGN_CENTER;
                            uk5Var.r0 = new kb8(dd8Var, (byte) 9);
                            dd8Var.f0 = uk5Var;
                            uk5Var.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
                            kc8Var.addView(dd8Var.f0, n0f.d(-1, 60.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
                        }
                        TLRPC.User X1 = qh7.s1(dd8Var.c2).X1(Long.valueOf(dd8Var.b1));
                        if (X1 != null) {
                            String str = X1.first_name;
                            int indexOf = str.indexOf(32);
                            if (indexOf > 0) {
                                str = str.substring(0, indexOf);
                            }
                            if (storyItem.close_friends) {
                                dd8Var.f0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                U2 = ul.U2(fg6.a0("StoryCloseFriendsHint", null, 2131744302, str));
                            } else if (storyItem.contacts) {
                                dd8Var.f0.n(11.0f, 6.0f, 11.0f, 7.0f);
                                U2 = ul.U2(fg6.a0("StoryContactsHint", null, 2131744298, str));
                                z = false;
                                CharSequence m = yx3.m(U2, dd8Var.f0.getTextPaint().getFontMetricsInt(), false, null, 0);
                                uk5 uk5Var2 = dd8Var.f0;
                                uk5Var2.h = !z ? uk5.a(m, uk5Var2.getTextPaint()) : kc8Var.getMeasuredWidth();
                                dd8Var.f0.u(m);
                                dd8Var.f0.o(1.0f, (-(kc8Var.getWidth() - dd8Var.c0.getCenterX())) / ul.p);
                                dkb dkbVar = ((ujb) dd8Var.q1).d;
                                dkbVar.i1 = true;
                                dkbVar.U();
                                if (dd8Var.f0.W) {
                                    by0.e.a();
                                }
                                dd8Var.f0.w();
                                break;
                            } else if (storyItem.selected_contacts) {
                                dd8Var.f0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                U2 = ul.U2(fg6.a0("StorySelectedContactsHint", null, 2131744075, str));
                            }
                            z = true;
                            CharSequence m2 = yx3.m(U2, dd8Var.f0.getTextPaint().getFontMetricsInt(), false, null, 0);
                            uk5 uk5Var22 = dd8Var.f0;
                            uk5Var22.h = !z ? uk5.a(m2, uk5Var22.getTextPaint()) : kc8Var.getMeasuredWidth();
                            dd8Var.f0.u(m2);
                            dd8Var.f0.o(1.0f, (-(kc8Var.getWidth() - dd8Var.c0.getCenterX())) / ul.p);
                            dkb dkbVar2 = ((ujb) dd8Var.q1).d;
                            dkbVar2.i1 = true;
                            dkbVar2.U();
                            if (dd8Var.f0.W) {
                            }
                            dd8Var.f0.w();
                        }
                    }
                }
                break;
            case 1:
                oc8 oc8Var = dd8Var.k0;
                boolean z2 = oc8Var.v0;
                cub cubVar = oc8Var.W;
                if (!z2) {
                    dd8Var.H2 = true;
                    oc8Var.E(false);
                    break;
                } else if (!cubVar.w()) {
                    oc8Var.D();
                    break;
                } else if (cubVar.w() && Math.abs(oc8Var.g0 - oc8Var.i0) < ul.e && Math.abs(oc8Var.h0 - oc8Var.j0) < ul.e) {
                    fub fubVar = cubVar.m(oc8Var.getContext()).r;
                    fubVar.k();
                    if (!fubVar.i && fubVar.e) {
                        fubVar.e(false);
                        break;
                    }
                }
                break;
            case 2:
                dd8Var.N0(true);
                break;
            case 3:
                dd8Var.V0();
                break;
            case 4:
                TL_stories.StoryItem storyItem2 = dd8Var.o1.a;
                if (storyItem2 != null && storyItem2.sent_reaction == null) {
                    dd8Var.X(new kb8(dd8Var, (byte) 10));
                    break;
                } else {
                    dd8Var.y0(null);
                    break;
                }
                break;
            case 5:
                dd8Var.l0.p(!r0.g0, true);
                break;
            case 6:
                a.t();
                boolean z3 = j21.a;
                a.q();
                q11.u(dd8Var.getContext(), j21.g);
                break;
            case 7:
                cd8 cd8Var = dd8Var.o1;
                if (cd8Var != null && (udbVar = cd8Var.b) != null) {
                    udbVar.J = false;
                    udbVar.d = false;
                    udbVar.h = 0.0f;
                    udbVar.r = 0.0f;
                    udbVar.n = 0.0f;
                    if (udbVar.e != null) {
                        try {
                            new File(udbVar.e).delete();
                            udbVar.e = null;
                        } catch (Exception unused) {
                        }
                    }
                    udbVar.d();
                    dd8Var.W0(false);
                    break;
                }
                break;
            case 8:
                dkb dkbVar3 = dd8Var.j0;
                dkbVar3.m();
                ul.f3(new nc8(dkbVar3, (byte) 1), 30L);
                break;
            case 9:
                ne6 ne6Var = ne6.N;
                if (ne6Var != null) {
                    boolean z4 = !ne6Var.r();
                    ne6.N.D(z4);
                    dd8Var.A1.b(z4, true);
                    break;
                }
                break;
            case 10:
                rb8 rb8Var = dd8Var.l0;
                if (!dd8Var.p0(false)) {
                    x4b v = x4b.v(dd8Var.c2, false);
                    if (v.e && v.f.amount <= 0) {
                        rb8Var.j(dd8Var.p0(false));
                        break;
                    } else {
                        rb8Var.o();
                        break;
                    }
                } else {
                    rb8Var.j(dd8Var.p0(false));
                    break;
                }
                break;
            case 11:
                Context context = dd8Var.getContext();
                b83 b83Var = dd8Var.b0;
                qy0 qy0Var = new qy0(1, (nvb) b83Var, context, false);
                qy0Var.G(svb.w0(svb.h5, b83Var));
                LinearLayout linearLayout = new LinearLayout(dd8Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
                gf0 gf0Var = new gf0(dd8Var.getContext());
                gf0Var.getImageReceiver().M(1);
                yw6.d0(dd8Var.c2).f2(gf0Var, "tg_superplaceholders_android_2", "😎", "150_150");
                linearLayout.addView(gf0Var, n0f.t(yt7.f2, yt7.f2, 1, 0, 16, 0, 16));
                TextView textView = new TextView(dd8Var.getContext());
                textView.setTypeface(ul.o());
                textView.setGravity(17);
                qwb.X(textView, svb.j5, b83Var);
                gu2.q(20.0f, 1, 2131744102, textView, null);
                linearLayout.addView(textView, n0f.t(-1, -2, 1, 12, 0, 12, 0));
                TextView textView2 = new TextView(dd8Var.getContext());
                textView2.setGravity(17);
                qwb.X(textView2, svb.r5, b83Var);
                textView2.setTextSize(1, 14.0f);
                textView2.setText(ul.U2(fg6.M0(2131744101, null)));
                linearLayout.addView(textView2, n0f.t(-1, -2, 1, 32, 9, 32, 19));
                g61 g61Var = new g61(b83Var, dd8Var.getContext(), true);
                g61Var.i(fg6.M0(2131744105, null), false, true);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                ro2 ro2Var = new ro2(R.drawable.mini_switch_lock, 0);
                ro2Var.n = 1;
                spannableStringBuilder.setSpan(ro2Var, 0, 1, 33);
                g61Var.g(new SpannableStringBuilder().append((CharSequence) spannableStringBuilder).append((CharSequence) fg6.M0(2131747446, null)), false);
                linearLayout.addView(g61Var, n0f.r(-1, 48, 1));
                g61Var.setOnClickListener(new hy5(dd8Var, qy0Var, (byte) 18));
                qy0Var.N = linearLayout;
                ((ujb) dd8Var.q1).h(qy0Var);
                yc8 yc8Var = dd8Var.T0;
                if (yc8Var != null) {
                    yc8Var.a();
                    break;
                }
                break;
            case 12:
                if (dd8Var.K2) {
                    v9b.y0();
                } else {
                    ((ujb) dd8Var.q1).h(new v9b(dd8Var.getContext(), dd8Var.C0.getY() + dd8Var.getY(), 0, dd8Var.b0));
                }
                yc8 yc8Var2 = dd8Var.T0;
                if (yc8Var2 != null) {
                    yc8Var2.a();
                    break;
                }
                break;
            default:
                dd8Var.getClass();
                ((ujb) dd8Var.q1).h(new v9b(dd8Var.getContext(), dd8Var.C0.getY() + dd8Var.getY(), 0, dd8Var.b0));
                yc8 yc8Var3 = dd8Var.T0;
                if (yc8Var3 != null) {
                    yc8Var3.a();
                    break;
                }
                break;
        }
    }
}
