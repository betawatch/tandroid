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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class rk8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jm8 b;

    public /* synthetic */ rk8(jm8 jm8Var, byte b) {
        this.a = b;
        this.b = jm8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x039d  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        SpannableStringBuilder W2;
        boolean z;
        tob tobVar;
        byte b = this.a;
        jm8 jm8Var = this.b;
        switch (b) {
            case 0:
                ql8 ql8Var = jm8Var.G0;
                TL_stories.StoryItem storyItem = jm8Var.s1.a;
                if (storyItem != null) {
                    if (jm8Var.g1) {
                        boolean isEmpty = storyItem.privacy.isEmpty();
                        int i = jm8Var.g2;
                        jm8Var.r0(isEmpty ? new wsb(3, i, new ArrayList()) : new wsb(i, storyItem.privacy), storyItem);
                        break;
                    } else {
                        if (jm8Var.j0 == null) {
                            ss5 ss5Var = new ss5(jm8Var.getContext(), 1);
                            ss5Var.r(true);
                            ss5Var.O = Layout.Alignment.ALIGN_CENTER;
                            ss5Var.u0 = new qk8(jm8Var, (byte) 9);
                            jm8Var.j0 = ss5Var;
                            ss5Var.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                            ql8Var.addView(jm8Var.j0, eff.d(-1, 60.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
                        }
                        TLRPC.User b2 = cq7.w1(jm8Var.g2).b2(Long.valueOf(jm8Var.f1));
                        if (b2 != null) {
                            String str = b2.first_name;
                            int indexOf = str.indexOf(32);
                            if (indexOf > 0) {
                                str = str.substring(0, indexOf);
                            }
                            if (storyItem.close_friends) {
                                jm8Var.j0.o(15.0f, 8.0f, 15.0f, 8.0f);
                                W2 = cn.W2(uo6.a0("StoryCloseFriendsHint", null, 2131744156, str));
                            } else if (storyItem.contacts) {
                                jm8Var.j0.o(11.0f, 6.0f, 11.0f, 7.0f);
                                W2 = cn.W2(uo6.a0("StoryContactsHint", null, 2131744152, str));
                                z = false;
                                CharSequence m = s24.m(W2, jm8Var.j0.getTextPaint().getFontMetricsInt(), false, null, 0);
                                ss5 ss5Var2 = jm8Var.j0;
                                ss5Var2.h = !z ? ss5.a(m, ss5Var2.getTextPaint()) : ql8Var.getMeasuredWidth();
                                jm8Var.j0.v(m);
                                jm8Var.j0.p(1.0f, (-(ql8Var.getWidth() - jm8Var.g0.getCenterX())) / cn.p);
                                nvb nvbVar = ((evb) jm8Var.u1).d;
                                nvbVar.l1 = true;
                                nvbVar.U();
                                if (jm8Var.j0.c0) {
                                    sz0.e.a();
                                }
                                jm8Var.j0.y();
                                break;
                            } else if (storyItem.selected_contacts) {
                                jm8Var.j0.o(15.0f, 8.0f, 15.0f, 8.0f);
                                W2 = cn.W2(uo6.a0("StorySelectedContactsHint", null, 2131743929, str));
                            }
                            z = true;
                            CharSequence m2 = s24.m(W2, jm8Var.j0.getTextPaint().getFontMetricsInt(), false, null, 0);
                            ss5 ss5Var22 = jm8Var.j0;
                            ss5Var22.h = !z ? ss5.a(m2, ss5Var22.getTextPaint()) : ql8Var.getMeasuredWidth();
                            jm8Var.j0.v(m2);
                            jm8Var.j0.p(1.0f, (-(ql8Var.getWidth() - jm8Var.g0.getCenterX())) / cn.p);
                            nvb nvbVar2 = ((evb) jm8Var.u1).d;
                            nvbVar2.l1 = true;
                            nvbVar2.U();
                            if (jm8Var.j0.c0) {
                            }
                            jm8Var.j0.y();
                        }
                    }
                }
                break;
            case 1:
                ul8 ul8Var = jm8Var.o0;
                boolean z2 = ul8Var.y0;
                o5c o5cVar = ul8Var.c0;
                if (!z2) {
                    jm8Var.L2 = true;
                    ul8Var.E(false);
                    break;
                } else if (!o5cVar.w()) {
                    ul8Var.D();
                    break;
                } else if (o5cVar.w() && Math.abs(ul8Var.j0 - ul8Var.l0) < cn.e && Math.abs(ul8Var.k0 - ul8Var.m0) < cn.e) {
                    r5c r5cVar = o5cVar.m(ul8Var.getContext()).r;
                    r5cVar.k();
                    if (!r5cVar.i && r5cVar.e) {
                        r5cVar.e(false);
                        break;
                    }
                }
                break;
            case 2:
                jm8Var.N0(true);
                break;
            case 3:
                jm8Var.V0();
                break;
            case 4:
                TL_stories.StoryItem storyItem2 = jm8Var.s1.a;
                if (storyItem2 != null && storyItem2.sent_reaction == null) {
                    jm8Var.X(new qk8(jm8Var, (byte) 10));
                    break;
                } else {
                    jm8Var.y0(null);
                    break;
                }
                break;
            case 5:
                jm8Var.p0.p(!r0.j0, true);
                break;
            case 6:
                a.t();
                boolean z3 = e41.a;
                a.q();
                k31.u(jm8Var.getContext(), e41.g);
                break;
            case 7:
                im8 im8Var = jm8Var.s1;
                if (im8Var != null && (tobVar = im8Var.b) != null) {
                    tobVar.M = false;
                    tobVar.d = false;
                    tobVar.h = 0.0f;
                    tobVar.r = 0.0f;
                    tobVar.n = 0.0f;
                    if (tobVar.e != null) {
                        try {
                            new File(tobVar.e).delete();
                            tobVar.e = null;
                        } catch (Exception unused) {
                        }
                    }
                    tobVar.d();
                    jm8Var.W0(false);
                    break;
                }
                break;
            case 8:
                nvb nvbVar3 = jm8Var.n0;
                nvbVar3.n();
                cn.h3(new tl8(nvbVar3, (byte) 1), 30L);
                break;
            case 9:
                cn6 cn6Var = cn6.Q;
                if (cn6Var != null) {
                    boolean z4 = !cn6Var.r();
                    cn6.Q.D(z4);
                    jm8Var.E1.b(z4, true);
                    break;
                }
                break;
            case 10:
                yk8 yk8Var = jm8Var.p0;
                if (!jm8Var.p0(false)) {
                    zfb v = zfb.v(jm8Var.g2, false);
                    if (v.e && v.f.amount <= 0) {
                        yk8Var.j(jm8Var.p0(false));
                        break;
                    } else {
                        yk8Var.o();
                        break;
                    }
                } else {
                    yk8Var.j(jm8Var.p0(false));
                    break;
                }
                break;
            case 11:
                Context context = jm8Var.getContext();
                ab3 ab3Var = jm8Var.f0;
                h01 h01Var = new h01(1, (z6c) ab3Var, context, false);
                h01Var.F(d7c.u0(d7c.b5, ab3Var));
                LinearLayout linearLayout = new LinearLayout(jm8Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
                yg0 yg0Var = new yg0(jm8Var.getContext());
                yg0Var.getImageReceiver().L(1);
                i57.e0(jm8Var.g2).g2(yg0Var, "tg_superplaceholders_android_2", "😎", "150_150");
                linearLayout.addView(yg0Var, eff.t(v28.f2, v28.f2, 1, 0, 16, 0, 16));
                TextView textView = new TextView(jm8Var.getContext());
                textView.setTypeface(cn.o());
                textView.setGravity(17);
                f8c.X(textView, d7c.d5, ab3Var);
                yw2.q(20.0f, 1, 2131743956, textView, null);
                linearLayout.addView(textView, eff.t(-1, -2, 1, 12, 0, 12, 0));
                TextView textView2 = new TextView(jm8Var.getContext());
                textView2.setGravity(17);
                f8c.X(textView2, d7c.l5, ab3Var);
                textView2.setTextSize(1, 14.0f);
                textView2.setText(cn.W2(uo6.M0(2131743955, null)));
                linearLayout.addView(textView2, eff.t(-1, -2, 1, 32, 9, 32, 19));
                d81 d81Var = new d81(ab3Var, jm8Var.getContext(), true);
                d81Var.i(uo6.M0(2131743959, null), false, true);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                nr2 nr2Var = new nr2(R.drawable.mini_switch_lock, 0);
                nr2Var.n = 1;
                spannableStringBuilder.setSpan(nr2Var, 0, 1, 33);
                d81Var.g(new SpannableStringBuilder().append((CharSequence) spannableStringBuilder).append((CharSequence) uo6.M0(2131747336, null)), false);
                linearLayout.addView(d81Var, eff.r(-1, 48, 1));
                d81Var.setOnClickListener(new o46(jm8Var, h01Var, (byte) 20));
                h01Var.Q = linearLayout;
                ((evb) jm8Var.u1).h(h01Var);
                em8 em8Var = jm8Var.X0;
                if (em8Var != null) {
                    em8Var.a();
                    break;
                }
                break;
            case 12:
                if (jm8Var.O2) {
                    wkb.z0();
                } else {
                    ((evb) jm8Var.u1).h(new wkb(jm8Var.getContext(), jm8Var.G0.getY() + jm8Var.getY(), 0, jm8Var.f0));
                }
                em8 em8Var2 = jm8Var.X0;
                if (em8Var2 != null) {
                    em8Var2.a();
                    break;
                }
                break;
            default:
                jm8Var.getClass();
                ((evb) jm8Var.u1).h(new wkb(jm8Var.getContext(), jm8Var.G0.getY() + jm8Var.getY(), 0, jm8Var.f0));
                em8 em8Var3 = jm8Var.X0;
                if (em8Var3 != null) {
                    em8Var3.a();
                    break;
                }
                break;
        }
    }
}
