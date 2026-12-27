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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mk8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fm8 b;

    public /* synthetic */ mk8(fm8 fm8Var, byte b) {
        this.a = b;
        this.b = fm8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x039d  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        SpannableStringBuilder X2;
        boolean z;
        mob mobVar;
        byte b = this.a;
        fm8 fm8Var = this.b;
        switch (b) {
            case 0:
                ml8 ml8Var = fm8Var.G0;
                TL_stories.StoryItem storyItem = fm8Var.s1.a;
                if (storyItem != null) {
                    if (fm8Var.g1) {
                        boolean isEmpty = storyItem.privacy.isEmpty();
                        int i = fm8Var.g2;
                        fm8Var.r0(isEmpty ? new osb(3, i, new ArrayList()) : new osb(i, storyItem.privacy), storyItem);
                        break;
                    } else {
                        if (fm8Var.j0 == null) {
                            ls5 ls5Var = new ls5(fm8Var.getContext(), 1);
                            ls5Var.r(true);
                            ls5Var.O = Layout.Alignment.ALIGN_CENTER;
                            ls5Var.u0 = new lk8(fm8Var, (byte) 9);
                            fm8Var.j0 = ls5Var;
                            ls5Var.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
                            ml8Var.addView(fm8Var.j0, hyg.d(-1, 60.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
                        }
                        TLRPC.User b2 = wp7.w1(fm8Var.g2).b2(Long.valueOf(fm8Var.f1));
                        if (b2 != null) {
                            String str = b2.first_name;
                            int indexOf = str.indexOf(32);
                            if (indexOf > 0) {
                                str = str.substring(0, indexOf);
                            }
                            if (storyItem.close_friends) {
                                fm8Var.j0.o(15.0f, 8.0f, 15.0f, 8.0f);
                                X2 = an.X2(oo6.a0("StoryCloseFriendsHint", null, 2131744156, str));
                            } else if (storyItem.contacts) {
                                fm8Var.j0.o(11.0f, 6.0f, 11.0f, 7.0f);
                                X2 = an.X2(oo6.a0("StoryContactsHint", null, 2131744152, str));
                                z = false;
                                CharSequence m = o24.m(X2, fm8Var.j0.getTextPaint().getFontMetricsInt(), false, null, 0);
                                ls5 ls5Var2 = fm8Var.j0;
                                ls5Var2.h = !z ? ls5.a(m, ls5Var2.getTextPaint()) : ml8Var.getMeasuredWidth();
                                fm8Var.j0.v(m);
                                fm8Var.j0.p(1.0f, (-(ml8Var.getWidth() - fm8Var.g0.getCenterX())) / an.p);
                                gvb gvbVar = ((xub) fm8Var.u1).d;
                                gvbVar.l1 = true;
                                gvbVar.U();
                                if (fm8Var.j0.c0) {
                                    oz0.e.a();
                                }
                                fm8Var.j0.y();
                                break;
                            } else if (storyItem.selected_contacts) {
                                fm8Var.j0.o(15.0f, 8.0f, 15.0f, 8.0f);
                                X2 = an.X2(oo6.a0("StorySelectedContactsHint", null, 2131743929, str));
                            }
                            z = true;
                            CharSequence m2 = o24.m(X2, fm8Var.j0.getTextPaint().getFontMetricsInt(), false, null, 0);
                            ls5 ls5Var22 = fm8Var.j0;
                            ls5Var22.h = !z ? ls5.a(m2, ls5Var22.getTextPaint()) : ml8Var.getMeasuredWidth();
                            fm8Var.j0.v(m2);
                            fm8Var.j0.p(1.0f, (-(ml8Var.getWidth() - fm8Var.g0.getCenterX())) / an.p);
                            gvb gvbVar2 = ((xub) fm8Var.u1).d;
                            gvbVar2.l1 = true;
                            gvbVar2.U();
                            if (fm8Var.j0.c0) {
                            }
                            fm8Var.j0.y();
                        }
                    }
                }
                break;
            case 1:
                ql8 ql8Var = fm8Var.o0;
                boolean z2 = ql8Var.y0;
                qod qodVar = ql8Var.c0;
                if (!z2) {
                    fm8Var.L2 = true;
                    ql8Var.E(false);
                    break;
                } else if (!qodVar.w()) {
                    ql8Var.D();
                    break;
                } else if (qodVar.w() && Math.abs(ql8Var.j0 - ql8Var.l0) < an.e && Math.abs(ql8Var.k0 - ql8Var.m0) < an.e) {
                    tod todVar = qodVar.m(ql8Var.getContext()).r;
                    todVar.k();
                    if (!todVar.i && todVar.e) {
                        todVar.e(false);
                        break;
                    }
                }
                break;
            case 2:
                fm8Var.N0(true);
                break;
            case 3:
                fm8Var.V0();
                break;
            case 4:
                TL_stories.StoryItem storyItem2 = fm8Var.s1.a;
                if (storyItem2 != null && storyItem2.sent_reaction == null) {
                    fm8Var.X(new lk8(fm8Var, (byte) 10));
                    break;
                } else {
                    fm8Var.y0(null);
                    break;
                }
                break;
            case 5:
                fm8Var.p0.p(!r0.j0, true);
                break;
            case 6:
                a.t();
                boolean z3 = z31.a;
                a.q();
                f31.u(fm8Var.getContext(), z31.g);
                break;
            case 7:
                em8 em8Var = fm8Var.s1;
                if (em8Var != null && (mobVar = em8Var.b) != null) {
                    mobVar.M = false;
                    mobVar.d = false;
                    mobVar.h = 0.0f;
                    mobVar.r = 0.0f;
                    mobVar.n = 0.0f;
                    if (mobVar.e != null) {
                        try {
                            new File(mobVar.e).delete();
                            mobVar.e = null;
                        } catch (Exception unused) {
                        }
                    }
                    mobVar.d();
                    fm8Var.W0(false);
                    break;
                }
                break;
            case 8:
                gvb gvbVar3 = fm8Var.n0;
                gvbVar3.n();
                an.i3(new pl8(gvbVar3, (byte) 1), 30L);
                break;
            case 9:
                wm6 wm6Var = wm6.Q;
                if (wm6Var != null) {
                    boolean z4 = !wm6Var.r();
                    wm6.Q.D(z4);
                    fm8Var.E1.b(z4, true);
                    break;
                }
                break;
            case 10:
                tk8 tk8Var = fm8Var.p0;
                if (!fm8Var.p0(false)) {
                    tfb v = tfb.v(fm8Var.g2, false);
                    if (v.e && v.f.amount <= 0) {
                        tk8Var.j(fm8Var.p0(false));
                        break;
                    } else {
                        tk8Var.o();
                        break;
                    }
                } else {
                    tk8Var.j(fm8Var.p0(false));
                    break;
                }
                break;
            case 11:
                Context context = fm8Var.getContext();
                ta3 ta3Var = fm8Var.f0;
                d01 d01Var = new d01(1, (bqd) ta3Var, context, false);
                d01Var.E(fqd.u0(fqd.b5, ta3Var));
                LinearLayout linearLayout = new LinearLayout(fm8Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
                vg0 vg0Var = new vg0(fm8Var.getContext());
                vg0Var.getImageReceiver().L(1);
                c57.e0(fm8Var.g2).g2(vg0Var, "tg_superplaceholders_android_2", "😎", "150_150");
                linearLayout.addView(vg0Var, hyg.t(q28.f2, q28.f2, 1, 0, 16, 0, 16));
                TextView textView = new TextView(fm8Var.getContext());
                textView.setTypeface(an.o());
                textView.setGravity(17);
                hrd.X(textView, fqd.d5, ta3Var);
                rw2.q(20.0f, 1, 2131743956, textView, null);
                linearLayout.addView(textView, hyg.t(-1, -2, 1, 12, 0, 12, 0));
                TextView textView2 = new TextView(fm8Var.getContext());
                textView2.setGravity(17);
                hrd.X(textView2, fqd.l5, ta3Var);
                textView2.setTextSize(1, 14.0f);
                textView2.setText(an.X2(oo6.M0(2131743955, null)));
                linearLayout.addView(textView2, hyg.t(-1, -2, 1, 32, 9, 32, 19));
                y71 y71Var = new y71(ta3Var, fm8Var.getContext(), true);
                y71Var.i(oo6.M0(2131743959, null), false, true);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                gr2 gr2Var = new gr2(R.drawable.mini_switch_lock, 0);
                gr2Var.n = 1;
                spannableStringBuilder.setSpan(gr2Var, 0, 1, 33);
                y71Var.g(new SpannableStringBuilder().append((CharSequence) spannableStringBuilder).append((CharSequence) oo6.M0(2131747336, null)), false);
                linearLayout.addView(y71Var, hyg.r(-1, 48, 1));
                y71Var.setOnClickListener(new h46(fm8Var, d01Var, (byte) 20));
                d01Var.Q = linearLayout;
                ((xub) fm8Var.u1).h(d01Var);
                am8 am8Var = fm8Var.X0;
                if (am8Var != null) {
                    am8Var.a();
                    break;
                }
                break;
            case 12:
                if (fm8Var.O2) {
                    pkb.z0();
                } else {
                    ((xub) fm8Var.u1).h(new pkb(fm8Var.getContext(), fm8Var.G0.getY() + fm8Var.getY(), 0, fm8Var.f0));
                }
                am8 am8Var2 = fm8Var.X0;
                if (am8Var2 != null) {
                    am8Var2.a();
                    break;
                }
                break;
            default:
                fm8Var.getClass();
                ((xub) fm8Var.u1).h(new pkb(fm8Var.getContext(), fm8Var.G0.getY() + fm8Var.getY(), 0, fm8Var.f0));
                am8 am8Var3 = fm8Var.X0;
                if (am8Var3 != null) {
                    am8Var3.a();
                    break;
                }
                break;
        }
    }
}
