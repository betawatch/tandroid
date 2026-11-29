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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d78 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x88 b;

    public /* synthetic */ d78(x88 x88Var, byte b) {
        this.a = b;
        this.b = x88Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x039d  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        SpannableStringBuilder S2;
        boolean z;
        y8b y8bVar;
        byte b = this.a;
        x88 x88Var = this.b;
        switch (b) {
            case 0:
                c88 c88Var = x88Var.S0;
                TL_stories.StoryItem storyItem = x88Var.E1.a;
                if (storyItem != null) {
                    if (x88Var.s1) {
                        boolean isEmpty = storyItem.privacy.isEmpty();
                        int i = x88Var.s2;
                        x88Var.x0(isEmpty ? new ucb(3, i, new ArrayList()) : new ucb(i, storyItem.privacy), storyItem);
                        break;
                    } else {
                        if (x88Var.v0 == null) {
                            ei5 ei5Var = new ei5(x88Var.getContext(), 1);
                            ei5Var.q(true);
                            ei5Var.L = Layout.Alignment.ALIGN_CENTER;
                            ei5Var.r0 = new c78(x88Var, (byte) 9);
                            x88Var.v0 = ei5Var;
                            ei5Var.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
                            c88Var.addView(x88Var.v0, dve.d(-1, 60.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
                        }
                        TLRPC.User Y1 = ye7.t1(x88Var.s2).Y1(Long.valueOf(x88Var.r1));
                        if (Y1 != null) {
                            String str = Y1.first_name;
                            int indexOf = str.indexOf(32);
                            if (indexOf > 0) {
                                str = str.substring(0, indexOf);
                            }
                            if (storyItem.close_friends) {
                                x88Var.v0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                S2 = hm.S2(nd6.a0("StoryCloseFriendsHint", null, 2131744328, str));
                            } else if (storyItem.contacts) {
                                x88Var.v0.n(11.0f, 6.0f, 11.0f, 7.0f);
                                S2 = hm.S2(nd6.a0("StoryContactsHint", null, 2131744324, str));
                                z = false;
                                CharSequence m = uw3.m(S2, x88Var.v0.getTextPaint().getFontMetricsInt(), false, null, 0);
                                ei5 ei5Var2 = x88Var.v0;
                                ei5Var2.h = !z ? ei5.a(m, ei5Var2.getTextPaint()) : c88Var.getMeasuredWidth();
                                x88Var.v0.u(m);
                                x88Var.v0.o(1.0f, (-(c88Var.getWidth() - x88Var.s0.getCenterX())) / hm.p);
                                lfb lfbVar = ((cfb) x88Var.G1).d;
                                lfbVar.i1 = true;
                                lfbVar.U();
                                if (x88Var.v0.W) {
                                    xx0.e.a();
                                }
                                x88Var.v0.w();
                                break;
                            } else if (storyItem.selected_contacts) {
                                x88Var.v0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                S2 = hm.S2(nd6.a0("StorySelectedContactsHint", null, 2131744101, str));
                            }
                            z = true;
                            CharSequence m2 = uw3.m(S2, x88Var.v0.getTextPaint().getFontMetricsInt(), false, null, 0);
                            ei5 ei5Var22 = x88Var.v0;
                            ei5Var22.h = !z ? ei5.a(m2, ei5Var22.getTextPaint()) : c88Var.getMeasuredWidth();
                            x88Var.v0.u(m2);
                            x88Var.v0.o(1.0f, (-(c88Var.getWidth() - x88Var.s0.getCenterX())) / hm.p);
                            lfb lfbVar2 = ((cfb) x88Var.G1).d;
                            lfbVar2.i1 = true;
                            lfbVar2.U();
                            if (x88Var.v0.W) {
                            }
                            x88Var.v0.w();
                        }
                    }
                }
                break;
            case 1:
                h88 h88Var = x88Var.A0;
                boolean z2 = h88Var.v0;
                lpb lpbVar = h88Var.W;
                if (!z2) {
                    x88Var.X2 = true;
                    h88Var.E(false);
                    break;
                } else if (!lpbVar.w()) {
                    h88Var.D();
                    break;
                } else if (lpbVar.w() && Math.abs(h88Var.g0 - h88Var.i0) < hm.e && Math.abs(h88Var.h0 - h88Var.j0) < hm.e) {
                    opb opbVar = lpbVar.m(h88Var.getContext()).r;
                    opbVar.k();
                    if (!opbVar.i && opbVar.e) {
                        opbVar.e(false);
                        break;
                    }
                }
                break;
            case 2:
                x88Var.T0(true);
                break;
            case 3:
                x88Var.b1();
                break;
            case 4:
                TL_stories.StoryItem storyItem2 = x88Var.E1.a;
                if (storyItem2 != null && storyItem2.sent_reaction == null) {
                    x88Var.d0(new c78(x88Var, (byte) 10));
                    break;
                } else {
                    x88Var.E0(null);
                    break;
                }
                break;
            case 5:
                x88Var.B0.p(!r0.g0, true);
                break;
            case 6:
                a.t();
                boolean z3 = f21.a;
                a.q();
                m11.u(x88Var.getContext(), f21.g);
                break;
            case 7:
                w88 w88Var = x88Var.E1;
                if (w88Var != null && (y8bVar = w88Var.b) != null) {
                    y8bVar.J = false;
                    y8bVar.d = false;
                    y8bVar.h = 0.0f;
                    y8bVar.r = 0.0f;
                    y8bVar.n = 0.0f;
                    if (y8bVar.e != null) {
                        try {
                            new File(y8bVar.e).delete();
                            y8bVar.e = null;
                        } catch (Exception unused) {
                        }
                    }
                    y8bVar.d();
                    x88Var.c1(false);
                    break;
                }
                break;
            case 8:
                lfb lfbVar3 = x88Var.z0;
                lfbVar3.m();
                hm.d3(new g88(lfbVar3, (byte) 1), 30L);
                break;
            case 9:
                wb6 wb6Var = wb6.N;
                if (wb6Var != null) {
                    boolean z4 = !wb6Var.r();
                    wb6.N.D(z4);
                    x88Var.Q1.b(z4, true);
                    break;
                }
                break;
            case 10:
                k78 k78Var = x88Var.B0;
                if (!x88Var.v0(false)) {
                    e0b v = e0b.v(x88Var.s2, false);
                    if (v.e && v.f.amount <= 0) {
                        k78Var.j(x88Var.v0(false));
                        break;
                    } else {
                        k78Var.o();
                        break;
                    }
                } else {
                    k78Var.j(x88Var.v0(false));
                    break;
                }
                break;
            case 11:
                Context context = x88Var.getContext();
                f73 f73Var = x88Var.r0;
                my0 my0Var = new my0(1, (wqb) f73Var, context, false);
                my0Var.K(brb.v0(brb.h5, f73Var));
                LinearLayout linearLayout = new LinearLayout(x88Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
                df0 df0Var = new df0(x88Var.getContext());
                df0Var.getImageReceiver().M(1);
                iu6.d0(x88Var.s2).f2(df0Var, "tg_superplaceholders_android_2", "😎", "150_150");
                linearLayout.addView(df0Var, dve.t(op7.f2, op7.f2, 1, 0, 16, 0, 16));
                TextView textView = new TextView(x88Var.getContext());
                textView.setTypeface(hm.o());
                textView.setGravity(17);
                asb.X(textView, brb.j5, f73Var);
                ht2.r(20.0f, 1, 2131744128, textView, null);
                linearLayout.addView(textView, dve.t(-1, -2, 1, 12, 0, 12, 0));
                TextView textView2 = new TextView(x88Var.getContext());
                textView2.setGravity(17);
                asb.X(textView2, brb.r5, f73Var);
                textView2.setTextSize(1, 14.0f);
                textView2.setText(hm.S2(nd6.M0(2131744127, null)));
                linearLayout.addView(textView2, dve.t(-1, -2, 1, 32, 9, 32, 19));
                c61 c61Var = new c61(f73Var, x88Var.getContext(), true);
                c61Var.i(nd6.M0(2131744131, null), false, true);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                do2 do2Var = new do2(R.drawable.mini_switch_lock, 0);
                do2Var.n = 1;
                spannableStringBuilder.setSpan(do2Var, 0, 1, 33);
                c61Var.g(new SpannableStringBuilder().append((CharSequence) spannableStringBuilder).append((CharSequence) nd6.M0(2131747466, null)), false);
                linearLayout.addView(c61Var, dve.r(-1, 48, 1));
                c61Var.setOnClickListener(new qx5(x88Var, my0Var, (byte) 16));
                my0Var.O = linearLayout;
                ((cfb) x88Var.G1).h(my0Var);
                r88 r88Var = x88Var.j1;
                if (r88Var != null) {
                    r88Var.a();
                    break;
                }
                break;
            case 12:
                if (x88Var.a3) {
                    a5b.E0();
                } else {
                    ((cfb) x88Var.G1).h(new a5b(x88Var.getContext(), x88Var.S0.getY() + x88Var.getY(), 0, x88Var.r0));
                }
                r88 r88Var2 = x88Var.j1;
                if (r88Var2 != null) {
                    r88Var2.a();
                    break;
                }
                break;
            default:
                x88Var.getClass();
                ((cfb) x88Var.G1).h(new a5b(x88Var.getContext(), x88Var.S0.getY() + x88Var.getY(), 0, x88Var.r0));
                r88 r88Var3 = x88Var.j1;
                if (r88Var3 != null) {
                    r88Var3.a();
                    break;
                }
                break;
        }
    }
}
