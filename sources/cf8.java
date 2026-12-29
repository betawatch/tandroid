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
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class cf8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tg8 b;

    public /* synthetic */ cf8(tg8 tg8Var, byte b) {
        this.a = b;
        this.b = tg8Var;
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
        wfb wfbVar;
        byte b = this.a;
        tg8 tg8Var = this.b;
        switch (b) {
            case 0:
                ag8 ag8Var = tg8Var.G0;
                TL_stories.StoryItem storyItem = tg8Var.s1.a;
                if (storyItem != null) {
                    if (tg8Var.g1) {
                        boolean isEmpty = storyItem.privacy.isEmpty();
                        int i = tg8Var.g2;
                        tg8Var.r0(isEmpty ? new vjb(3, i, new ArrayList()) : new vjb(i, storyItem.privacy), storyItem);
                        break;
                    } else {
                        if (tg8Var.j0 == null) {
                            an5 an5Var = new an5(tg8Var.getContext(), 1);
                            an5Var.r(true);
                            an5Var.O = Layout.Alignment.ALIGN_CENTER;
                            an5Var.u0 = new bf8(tg8Var, (byte) 9);
                            tg8Var.j0 = an5Var;
                            an5Var.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                            ag8Var.addView(tg8Var.j0, euh.d(-1, 60.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
                        }
                        k2d b2 = mk7.w1(tg8Var.g2).b2(Long.valueOf(tg8Var.f1));
                        if (b2 != null) {
                            String str = b2.first_name;
                            int indexOf = str.indexOf(32);
                            if (indexOf > 0) {
                                str = str.substring(0, indexOf);
                            }
                            if (storyItem.close_friends) {
                                tg8Var.j0.o(15.0f, 8.0f, 15.0f, 8.0f);
                                X2 = nm.X2(fj6.a0("StoryCloseFriendsHint", null, 2131744122, str));
                            } else if (storyItem.contacts) {
                                tg8Var.j0.o(11.0f, 6.0f, 11.0f, 7.0f);
                                X2 = nm.X2(fj6.a0("StoryContactsHint", null, 2131744118, str));
                                z = false;
                                CharSequence m = oz3.m(X2, tg8Var.j0.getTextPaint().getFontMetricsInt(), false, null, 0);
                                an5 an5Var2 = tg8Var.j0;
                                an5Var2.h = !z ? an5.a(m, an5Var2.getTextPaint()) : ag8Var.getMeasuredWidth();
                                tg8Var.j0.v(m);
                                tg8Var.j0.p(1.0f, (-(ag8Var.getWidth() - tg8Var.g0.getCenterX())) / nm.p);
                                lmb lmbVar = ((cmb) tg8Var.u1).d;
                                lmbVar.l1 = true;
                                lmbVar.U();
                                if (tg8Var.j0.c0) {
                                    oy0.e.a();
                                }
                                tg8Var.j0.y();
                                break;
                            } else if (storyItem.selected_contacts) {
                                tg8Var.j0.o(15.0f, 8.0f, 15.0f, 8.0f);
                                X2 = nm.X2(fj6.a0("StorySelectedContactsHint", null, 2131743895, str));
                            }
                            z = true;
                            CharSequence m2 = oz3.m(X2, tg8Var.j0.getTextPaint().getFontMetricsInt(), false, null, 0);
                            an5 an5Var22 = tg8Var.j0;
                            an5Var22.h = !z ? an5.a(m2, an5Var22.getTextPaint()) : ag8Var.getMeasuredWidth();
                            tg8Var.j0.v(m2);
                            tg8Var.j0.p(1.0f, (-(ag8Var.getWidth() - tg8Var.g0.getCenterX())) / nm.p);
                            lmb lmbVar2 = ((cmb) tg8Var.u1).d;
                            lmbVar2.l1 = true;
                            lmbVar2.U();
                            if (tg8Var.j0.c0) {
                            }
                            tg8Var.j0.y();
                        }
                    }
                }
                break;
            case 1:
                eg8 eg8Var = tg8Var.o0;
                boolean z2 = eg8Var.y0;
                hke hkeVar = eg8Var.c0;
                if (!z2) {
                    tg8Var.L2 = true;
                    eg8Var.E(false);
                    break;
                } else if (!hkeVar.w()) {
                    eg8Var.D();
                    break;
                } else if (hkeVar.w() && Math.abs(eg8Var.j0 - eg8Var.l0) < nm.e && Math.abs(eg8Var.k0 - eg8Var.m0) < nm.e) {
                    kke kkeVar = hkeVar.m(eg8Var.getContext()).r;
                    kkeVar.k();
                    if (!kkeVar.i && kkeVar.e) {
                        kkeVar.e(false);
                        break;
                    }
                }
                break;
            case 2:
                tg8Var.N0(true);
                break;
            case 3:
                tg8Var.V0();
                break;
            case 4:
                TL_stories.StoryItem storyItem2 = tg8Var.s1.a;
                if (storyItem2 != null && storyItem2.sent_reaction == null) {
                    tg8Var.X(new bf8(tg8Var, (byte) 10));
                    break;
                } else {
                    tg8Var.y0(null);
                    break;
                }
                break;
            case 5:
                tg8Var.p0.p(!r0.j0, true);
                break;
            case 6:
                a.t();
                boolean z3 = z21.a;
                a.q();
                f21.u(tg8Var.getContext(), z21.g);
                break;
            case 7:
                sg8 sg8Var = tg8Var.s1;
                if (sg8Var != null && (wfbVar = sg8Var.b) != null) {
                    wfbVar.M = false;
                    wfbVar.d = false;
                    wfbVar.h = 0.0f;
                    wfbVar.r = 0.0f;
                    wfbVar.n = 0.0f;
                    if (wfbVar.e != null) {
                        try {
                            new File(wfbVar.e).delete();
                            wfbVar.e = null;
                        } catch (Exception unused) {
                        }
                    }
                    wfbVar.d();
                    tg8Var.W0(false);
                    break;
                }
                break;
            case 8:
                lmb lmbVar3 = tg8Var.n0;
                lmbVar3.n();
                nm.i3(new dg8(lmbVar3, (byte) 1), 30L);
                break;
            case 9:
                wg6 wg6Var = wg6.Q;
                if (wg6Var != null) {
                    boolean z4 = !wg6Var.r();
                    wg6.Q.D(z4);
                    tg8Var.E1.b(z4, true);
                    break;
                }
                break;
            case 10:
                if8 if8Var = tg8Var.p0;
                if (!tg8Var.p0(false)) {
                    h7b v = h7b.v(tg8Var.g2, false);
                    if (v.e && v.f.amount <= 0) {
                        if8Var.j(tg8Var.p0(false));
                        break;
                    } else {
                        if8Var.o();
                        break;
                    }
                } else {
                    if8Var.j(tg8Var.p0(false));
                    break;
                }
                break;
            case 11:
                Context context = tg8Var.getContext();
                y73 y73Var = tg8Var.f0;
                dz0 dz0Var = new dz0(1, (ule) y73Var, context, false);
                dz0Var.E(yle.u0(yle.b5, y73Var));
                LinearLayout linearLayout = new LinearLayout(tg8Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
                cg0 cg0Var = new cg0(tg8Var.getContext());
                cg0Var.getImageReceiver().L(1);
                zz6.e0(tg8Var.g2).g2(cg0Var, "tg_superplaceholders_android_2", "😎", "150_150");
                linearLayout.addView(cg0Var, euh.t(ex7.f2, ex7.f2, 1, 0, 16, 0, 16));
                TextView textView = new TextView(tg8Var.getContext());
                textView.setTypeface(nm.o());
                textView.setGravity(17);
                ane.X(textView, yle.d5, y73Var);
                eu2.q(20.0f, 1, 2131743922, textView, null);
                linearLayout.addView(textView, euh.t(-1, -2, 1, 12, 0, 12, 0));
                TextView textView2 = new TextView(tg8Var.getContext());
                textView2.setGravity(17);
                ane.X(textView2, yle.l5, y73Var);
                textView2.setTextSize(1, 14.0f);
                textView2.setText(nm.X2(fj6.M0(2131743921, null)));
                linearLayout.addView(textView2, euh.t(-1, -2, 1, 32, 9, 32, 19));
                w61 w61Var = new w61(y73Var, tg8Var.getContext(), true);
                w61Var.i(fj6.M0(2131743925, null), false, true);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                to2 to2Var = new to2(R.drawable.mini_switch_lock, 0);
                to2Var.n = 1;
                spannableStringBuilder.setSpan(to2Var, 0, 1, 33);
                w61Var.g(new SpannableStringBuilder().append((CharSequence) spannableStringBuilder).append((CharSequence) fj6.M0(2131747303, null)), false);
                linearLayout.addView(w61Var, euh.r(-1, 48, 1));
                w61Var.setOnClickListener(new wy5(tg8Var, dz0Var, (byte) 20));
                dz0Var.Q = linearLayout;
                ((cmb) tg8Var.u1).h(dz0Var);
                og8 og8Var = tg8Var.X0;
                if (og8Var != null) {
                    og8Var.a();
                    break;
                }
                break;
            case 12:
                if (tg8Var.O2) {
                    zbb.z0();
                } else {
                    ((cmb) tg8Var.u1).h(new zbb(tg8Var.getContext(), tg8Var.G0.getY() + tg8Var.getY(), 0, tg8Var.f0));
                }
                og8 og8Var2 = tg8Var.X0;
                if (og8Var2 != null) {
                    og8Var2.a();
                    break;
                }
                break;
            default:
                tg8Var.getClass();
                ((cmb) tg8Var.u1).h(new zbb(tg8Var.getContext(), tg8Var.G0.getY() + tg8Var.getY(), 0, tg8Var.f0));
                og8 og8Var3 = tg8Var.X0;
                if (og8Var3 != null) {
                    og8Var3.a();
                    break;
                }
                break;
        }
    }
}
