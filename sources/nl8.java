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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nl8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fn8 b;

    public /* synthetic */ nl8(fn8 fn8Var, byte b) {
        this.a = b;
        this.b = fn8Var;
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
        mpb mpbVar;
        byte b = this.a;
        fn8 fn8Var = this.b;
        switch (b) {
            case 0:
                mm8 mm8Var = fn8Var.G0;
                TL_stories.StoryItem storyItem = fn8Var.s1.a;
                if (storyItem != null) {
                    if (fn8Var.g1) {
                        boolean isEmpty = storyItem.privacy.isEmpty();
                        int i = fn8Var.g2;
                        fn8Var.r0(isEmpty ? new ntb(3, i, new ArrayList()) : new ntb(i, storyItem.privacy), storyItem);
                        break;
                    } else {
                        if (fn8Var.j0 == null) {
                            ns5 ns5Var = new ns5(fn8Var.getContext(), 1);
                            ns5Var.r(true);
                            ns5Var.O = Layout.Alignment.ALIGN_CENTER;
                            ns5Var.u0 = new ml8(fn8Var, (byte) 9);
                            fn8Var.j0 = ns5Var;
                            ns5Var.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
                            mm8Var.addView(fn8Var.j0, tzg.d(-1, 60.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
                        }
                        TLRPC.User b2 = kq7.w1(fn8Var.g2).b2(Long.valueOf(fn8Var.f1));
                        if (b2 != null) {
                            String str = b2.first_name;
                            int indexOf = str.indexOf(32);
                            if (indexOf > 0) {
                                str = str.substring(0, indexOf);
                            }
                            if (storyItem.close_friends) {
                                fn8Var.j0.o(15.0f, 8.0f, 15.0f, 8.0f);
                                X2 = an.X2(qo6.a0("StoryCloseFriendsHint", null, 2131744156, str));
                            } else if (storyItem.contacts) {
                                fn8Var.j0.o(11.0f, 6.0f, 11.0f, 7.0f);
                                X2 = an.X2(qo6.a0("StoryContactsHint", null, 2131744152, str));
                                z = false;
                                CharSequence m = p24.m(X2, fn8Var.j0.getTextPaint().getFontMetricsInt(), false, null, 0);
                                ns5 ns5Var2 = fn8Var.j0;
                                ns5Var2.h = !z ? ns5.a(m, ns5Var2.getTextPaint()) : mm8Var.getMeasuredWidth();
                                fn8Var.j0.v(m);
                                fn8Var.j0.p(1.0f, (-(mm8Var.getWidth() - fn8Var.g0.getCenterX())) / an.p);
                                ewb ewbVar = ((vvb) fn8Var.u1).d;
                                ewbVar.l1 = true;
                                ewbVar.U();
                                if (fn8Var.j0.c0) {
                                    oz0.e.a();
                                }
                                fn8Var.j0.y();
                                break;
                            } else if (storyItem.selected_contacts) {
                                fn8Var.j0.o(15.0f, 8.0f, 15.0f, 8.0f);
                                X2 = an.X2(qo6.a0("StorySelectedContactsHint", null, 2131743929, str));
                            }
                            z = true;
                            CharSequence m2 = p24.m(X2, fn8Var.j0.getTextPaint().getFontMetricsInt(), false, null, 0);
                            ns5 ns5Var22 = fn8Var.j0;
                            ns5Var22.h = !z ? ns5.a(m2, ns5Var22.getTextPaint()) : mm8Var.getMeasuredWidth();
                            fn8Var.j0.v(m2);
                            fn8Var.j0.p(1.0f, (-(mm8Var.getWidth() - fn8Var.g0.getCenterX())) / an.p);
                            ewb ewbVar2 = ((vvb) fn8Var.u1).d;
                            ewbVar2.l1 = true;
                            ewbVar2.U();
                            if (fn8Var.j0.c0) {
                            }
                            fn8Var.j0.y();
                        }
                    }
                }
                break;
            case 1:
                qm8 qm8Var = fn8Var.o0;
                boolean z2 = qm8Var.y0;
                zpd zpdVar = qm8Var.c0;
                if (!z2) {
                    fn8Var.L2 = true;
                    qm8Var.E(false);
                    break;
                } else if (!zpdVar.w()) {
                    qm8Var.D();
                    break;
                } else if (zpdVar.w() && Math.abs(qm8Var.j0 - qm8Var.l0) < an.e && Math.abs(qm8Var.k0 - qm8Var.m0) < an.e) {
                    cqd cqdVar = zpdVar.m(qm8Var.getContext()).r;
                    cqdVar.k();
                    if (!cqdVar.i && cqdVar.e) {
                        cqdVar.e(false);
                        break;
                    }
                }
                break;
            case 2:
                fn8Var.N0(true);
                break;
            case 3:
                fn8Var.V0();
                break;
            case 4:
                TL_stories.StoryItem storyItem2 = fn8Var.s1.a;
                if (storyItem2 != null && storyItem2.sent_reaction == null) {
                    fn8Var.X(new ml8(fn8Var, (byte) 10));
                    break;
                } else {
                    fn8Var.y0(null);
                    break;
                }
                break;
            case 5:
                fn8Var.p0.p(!r0.j0, true);
                break;
            case 6:
                a.t();
                boolean z3 = a41.a;
                a.q();
                g31.u(fn8Var.getContext(), a41.g);
                break;
            case 7:
                en8 en8Var = fn8Var.s1;
                if (en8Var != null && (mpbVar = en8Var.b) != null) {
                    mpbVar.M = false;
                    mpbVar.d = false;
                    mpbVar.h = 0.0f;
                    mpbVar.r = 0.0f;
                    mpbVar.n = 0.0f;
                    if (mpbVar.e != null) {
                        try {
                            new File(mpbVar.e).delete();
                            mpbVar.e = null;
                        } catch (Exception unused) {
                        }
                    }
                    mpbVar.d();
                    fn8Var.W0(false);
                    break;
                }
                break;
            case 8:
                ewb ewbVar3 = fn8Var.n0;
                ewbVar3.n();
                an.i3(new pm8(ewbVar3, (byte) 1), 30L);
                break;
            case 9:
                ym6 ym6Var = ym6.Q;
                if (ym6Var != null) {
                    boolean z4 = !ym6Var.r();
                    ym6.Q.D(z4);
                    fn8Var.E1.b(z4, true);
                    break;
                }
                break;
            case 10:
                tl8 tl8Var = fn8Var.p0;
                if (!fn8Var.p0(false)) {
                    sgb v = sgb.v(fn8Var.g2, false);
                    if (v.e && v.f.amount <= 0) {
                        tl8Var.j(fn8Var.p0(false));
                        break;
                    } else {
                        tl8Var.o();
                        break;
                    }
                } else {
                    tl8Var.j(fn8Var.p0(false));
                    break;
                }
                break;
            case 11:
                Context context = fn8Var.getContext();
                ua3 ua3Var = fn8Var.f0;
                d01 d01Var = new d01(1, (krd) ua3Var, context, false);
                d01Var.E(ord.u0(ord.b5, ua3Var));
                LinearLayout linearLayout = new LinearLayout(fn8Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
                vg0 vg0Var = new vg0(fn8Var.getContext());
                vg0Var.getImageReceiver().L(1);
                q57.e0(fn8Var.g2).g2(vg0Var, "tg_superplaceholders_android_2", "😎", "150_150");
                linearLayout.addView(vg0Var, tzg.t(e38.f2, e38.f2, 1, 0, 16, 0, 16));
                TextView textView = new TextView(fn8Var.getContext());
                textView.setTypeface(an.o());
                textView.setGravity(17);
                qsd.X(textView, ord.d5, ua3Var);
                sw2.q(20.0f, 1, 2131743956, textView, null);
                linearLayout.addView(textView, tzg.t(-1, -2, 1, 12, 0, 12, 0));
                TextView textView2 = new TextView(fn8Var.getContext());
                textView2.setGravity(17);
                qsd.X(textView2, ord.l5, ua3Var);
                textView2.setTextSize(1, 14.0f);
                textView2.setText(an.X2(qo6.M0(2131743955, null)));
                linearLayout.addView(textView2, tzg.t(-1, -2, 1, 32, 9, 32, 19));
                z71 z71Var = new z71(ua3Var, fn8Var.getContext(), true);
                z71Var.i(qo6.M0(2131743959, null), false, true);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                hr2 hr2Var = new hr2(R.drawable.mini_switch_lock, 0);
                hr2Var.n = 1;
                spannableStringBuilder.setSpan(hr2Var, 0, 1, 33);
                z71Var.g(new SpannableStringBuilder().append((CharSequence) spannableStringBuilder).append((CharSequence) qo6.M0(2131747336, null)), false);
                linearLayout.addView(z71Var, tzg.r(-1, 48, 1));
                z71Var.setOnClickListener(new j46(fn8Var, d01Var, (byte) 20));
                d01Var.Q = linearLayout;
                ((vvb) fn8Var.u1).h(d01Var);
                an8 an8Var = fn8Var.X0;
                if (an8Var != null) {
                    an8Var.a();
                    break;
                }
                break;
            case 12:
                if (fn8Var.O2) {
                    olb.z0();
                } else {
                    ((vvb) fn8Var.u1).h(new olb(fn8Var.getContext(), fn8Var.G0.getY() + fn8Var.getY(), 0, fn8Var.f0));
                }
                an8 an8Var2 = fn8Var.X0;
                if (an8Var2 != null) {
                    an8Var2.a();
                    break;
                }
                break;
            default:
                fn8Var.getClass();
                ((vvb) fn8Var.u1).h(new olb(fn8Var.getContext(), fn8Var.G0.getY() + fn8Var.getY(), 0, fn8Var.f0));
                an8 an8Var3 = fn8Var.X0;
                if (an8Var3 != null) {
                    an8Var3.a();
                    break;
                }
                break;
        }
    }
}
