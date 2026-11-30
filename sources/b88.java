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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b88 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t98 b;

    public /* synthetic */ b88(t98 t98Var, byte b) {
        this.a = b;
        this.b = t98Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x039b  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        SpannableStringBuilder T2;
        boolean z;
        y9b y9bVar;
        byte b = this.a;
        t98 t98Var = this.b;
        switch (b) {
            case 0:
                z88 z88Var = t98Var.S0;
                TL_stories.StoryItem storyItem = t98Var.E1.a;
                if (storyItem != null) {
                    if (t98Var.s1) {
                        boolean isEmpty = storyItem.privacy.isEmpty();
                        int i = t98Var.s2;
                        t98Var.x0(isEmpty ? new sdb(3, i, new ArrayList()) : new sdb(i, storyItem.privacy), storyItem);
                        break;
                    } else {
                        if (t98Var.v0 == null) {
                            ni5 ni5Var = new ni5(t98Var.getContext(), 1);
                            ni5Var.q(true);
                            ni5Var.L = Layout.Alignment.ALIGN_CENTER;
                            ni5Var.r0 = new a88(t98Var, (byte) 9);
                            t98Var.v0 = ni5Var;
                            ni5Var.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
                            z88Var.addView(t98Var.v0, rwe.d(-1, 60.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
                        }
                        TLRPC.User X1 = ef7.s1(t98Var.s2).X1(Long.valueOf(t98Var.r1));
                        if (X1 != null) {
                            String str = X1.first_name;
                            int indexOf = str.indexOf(32);
                            if (indexOf > 0) {
                                str = str.substring(0, indexOf);
                            }
                            if (storyItem.close_friends) {
                                t98Var.v0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                T2 = hl.T2(xd6.a0("StoryCloseFriendsHint", null, 2131744352, str));
                            } else if (storyItem.contacts) {
                                t98Var.v0.n(11.0f, 6.0f, 11.0f, 7.0f);
                                T2 = hl.T2(xd6.a0("StoryContactsHint", null, 2131744348, str));
                                z = false;
                                CharSequence m = bw3.m(T2, t98Var.v0.getTextPaint().getFontMetricsInt(), false, null, 0);
                                ni5 ni5Var2 = t98Var.v0;
                                ni5Var2.h = !z ? ni5.a(m, ni5Var2.getTextPaint()) : z88Var.getMeasuredWidth();
                                t98Var.v0.u(m);
                                t98Var.v0.o(1.0f, (-(z88Var.getWidth() - t98Var.s0.getCenterX())) / hl.p);
                                jgb jgbVar = ((agb) t98Var.G1).d;
                                jgbVar.i1 = true;
                                jgbVar.U();
                                if (t98Var.v0.W) {
                                    yw0.e.a();
                                }
                                t98Var.v0.w();
                                break;
                            } else if (storyItem.selected_contacts) {
                                t98Var.v0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                T2 = hl.T2(xd6.a0("StorySelectedContactsHint", null, 2131744125, str));
                            }
                            z = true;
                            CharSequence m2 = bw3.m(T2, t98Var.v0.getTextPaint().getFontMetricsInt(), false, null, 0);
                            ni5 ni5Var22 = t98Var.v0;
                            ni5Var22.h = !z ? ni5.a(m2, ni5Var22.getTextPaint()) : z88Var.getMeasuredWidth();
                            t98Var.v0.u(m2);
                            t98Var.v0.o(1.0f, (-(z88Var.getWidth() - t98Var.s0.getCenterX())) / hl.p);
                            jgb jgbVar2 = ((agb) t98Var.G1).d;
                            jgbVar2.i1 = true;
                            jgbVar2.U();
                            if (t98Var.v0.W) {
                            }
                            t98Var.v0.w();
                        }
                    }
                }
                break;
            case 1:
                d98 d98Var = t98Var.A0;
                boolean z2 = d98Var.v0;
                hqb hqbVar = d98Var.W;
                if (!z2) {
                    t98Var.X2 = true;
                    d98Var.E(false);
                    break;
                } else if (!hqbVar.w()) {
                    d98Var.D();
                    break;
                } else if (hqbVar.w() && Math.abs(d98Var.g0 - d98Var.i0) < hl.e && Math.abs(d98Var.h0 - d98Var.j0) < hl.e) {
                    kqb kqbVar = hqbVar.m(d98Var.getContext()).r;
                    kqbVar.k();
                    if (!kqbVar.i && kqbVar.e) {
                        kqbVar.e(false);
                        break;
                    }
                }
                break;
            case 2:
                t98Var.T0(true);
                break;
            case 3:
                t98Var.b1();
                break;
            case 4:
                TL_stories.StoryItem storyItem2 = t98Var.E1.a;
                if (storyItem2 != null && storyItem2.sent_reaction == null) {
                    t98Var.d0(new a88(t98Var, (byte) 10));
                    break;
                } else {
                    t98Var.E0(null);
                    break;
                }
                break;
            case 5:
                t98Var.B0.p(!r0.g0, true);
                break;
            case 6:
                a.t();
                boolean z3 = g11.a;
                a.q();
                n01.u(t98Var.getContext(), g11.g);
                break;
            case 7:
                s98 s98Var = t98Var.E1;
                if (s98Var != null && (y9bVar = s98Var.b) != null) {
                    y9bVar.J = false;
                    y9bVar.d = false;
                    y9bVar.h = 0.0f;
                    y9bVar.r = 0.0f;
                    y9bVar.n = 0.0f;
                    if (y9bVar.e != null) {
                        try {
                            new File(y9bVar.e).delete();
                            y9bVar.e = null;
                        } catch (Exception unused) {
                        }
                    }
                    y9bVar.d();
                    t98Var.c1(false);
                    break;
                }
                break;
            case 8:
                jgb jgbVar3 = t98Var.z0;
                jgbVar3.m();
                hl.e3(new c98(jgbVar3, (byte) 1), 30L);
                break;
            case 9:
                fc6 fc6Var = fc6.N;
                if (fc6Var != null) {
                    boolean z4 = !fc6Var.r();
                    fc6.N.D(z4);
                    t98Var.Q1.b(z4, true);
                    break;
                }
                break;
            case 10:
                h88 h88Var = t98Var.B0;
                if (!t98Var.v0(false)) {
                    e1b v = e1b.v(t98Var.s2, false);
                    if (v.e && v.f.amount <= 0) {
                        h88Var.j(t98Var.v0(false));
                        break;
                    } else {
                        h88Var.o();
                        break;
                    }
                } else {
                    h88Var.j(t98Var.v0(false));
                    break;
                }
                break;
            case 11:
                Context context = t98Var.getContext();
                j63 j63Var = t98Var.r0;
                nx0 nx0Var = new nx0(1, (trb) j63Var, context, false);
                nx0Var.K(xrb.v0(xrb.h5, j63Var));
                LinearLayout linearLayout = new LinearLayout(t98Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
                de0 de0Var = new de0(t98Var.getContext());
                de0Var.getImageReceiver().M(1);
                qu6.d0(t98Var.s2).f2(de0Var, "tg_superplaceholders_android_2", "😎", "150_150");
                linearLayout.addView(de0Var, rwe.t(lq7.f2, lq7.f2, 1, 0, 16, 0, 16));
                TextView textView = new TextView(t98Var.getContext());
                textView.setTypeface(hl.o());
                textView.setGravity(17);
                vsb.X(textView, xrb.j5, j63Var);
                ls2.q(20.0f, 1, 2131744152, textView, null);
                linearLayout.addView(textView, rwe.t(-1, -2, 1, 12, 0, 12, 0));
                TextView textView2 = new TextView(t98Var.getContext());
                textView2.setGravity(17);
                vsb.X(textView2, xrb.r5, j63Var);
                textView2.setTextSize(1, 14.0f);
                textView2.setText(hl.T2(xd6.M0(2131744151, null)));
                linearLayout.addView(textView2, rwe.t(-1, -2, 1, 32, 9, 32, 19));
                d51 d51Var = new d51(j63Var, t98Var.getContext(), true);
                d51Var.i(xd6.M0(2131744155, null), false, true);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                gn2 gn2Var = new gn2(R.drawable.mini_switch_lock, 0);
                gn2Var.n = 1;
                spannableStringBuilder.setSpan(gn2Var, 0, 1, 33);
                d51Var.g(new SpannableStringBuilder().append((CharSequence) spannableStringBuilder).append((CharSequence) xd6.M0(2131747490, null)), false);
                linearLayout.addView(d51Var, rwe.r(-1, 48, 1));
                d51Var.setOnClickListener(new yx5(t98Var, nx0Var, (byte) 17));
                nx0Var.O = linearLayout;
                ((agb) t98Var.G1).h(nx0Var);
                o98 o98Var = t98Var.j1;
                if (o98Var != null) {
                    o98Var.a();
                    break;
                }
                break;
            case 12:
                if (t98Var.a3) {
                    a6b.E0();
                } else {
                    ((agb) t98Var.G1).h(new a6b(t98Var.getContext(), t98Var.S0.getY() + t98Var.getY(), 0, t98Var.r0));
                }
                o98 o98Var2 = t98Var.j1;
                if (o98Var2 != null) {
                    o98Var2.a();
                    break;
                }
                break;
            default:
                t98Var.getClass();
                ((agb) t98Var.G1).h(new a6b(t98Var.getContext(), t98Var.S0.getY() + t98Var.getY(), 0, t98Var.r0));
                o98 o98Var3 = t98Var.j1;
                if (o98Var3 != null) {
                    o98Var3.a();
                    break;
                }
                break;
        }
    }
}
