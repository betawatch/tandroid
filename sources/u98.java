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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class u98 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nb8 b;

    public /* synthetic */ u98(nb8 nb8Var, byte b) {
        this.a = b;
        this.b = nb8Var;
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
        vbb vbbVar;
        byte b = this.a;
        nb8 nb8Var = this.b;
        switch (b) {
            case 0:
                sa8 sa8Var = nb8Var.W0;
                TL_stories.StoryItem storyItem = nb8Var.I1.a;
                if (storyItem != null) {
                    if (nb8Var.w1) {
                        boolean isEmpty = storyItem.privacy.isEmpty();
                        int i = nb8Var.w2;
                        nb8Var.z0(isEmpty ? new pfb(3, i, new ArrayList()) : new pfb(i, storyItem.privacy), storyItem);
                        break;
                    } else {
                        if (nb8Var.z0 == null) {
                            ek5 ek5Var = new ek5(nb8Var.getContext(), 1);
                            ek5Var.q(true);
                            ek5Var.L = Layout.Alignment.ALIGN_CENTER;
                            ek5Var.r0 = new t98(nb8Var, (byte) 9);
                            nb8Var.z0 = ek5Var;
                            ek5Var.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
                            sa8Var.addView(nb8Var.z0, sye.d(-1, 60.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
                        }
                        TLRPC.User X1 = yg7.s1(nb8Var.w2).X1(Long.valueOf(nb8Var.v1));
                        if (X1 != null) {
                            String str = X1.first_name;
                            int indexOf = str.indexOf(32);
                            if (indexOf > 0) {
                                str = str.substring(0, indexOf);
                            }
                            if (storyItem.close_friends) {
                                nb8Var.z0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                T2 = ol.T2(of6.a0("StoryCloseFriendsHint", null, 2131744346, str));
                            } else if (storyItem.contacts) {
                                nb8Var.z0.n(11.0f, 6.0f, 11.0f, 7.0f);
                                T2 = ol.T2(of6.a0("StoryContactsHint", null, 2131744342, str));
                                z = false;
                                CharSequence m = sx3.m(T2, nb8Var.z0.getTextPaint().getFontMetricsInt(), false, null, 0);
                                ek5 ek5Var2 = nb8Var.z0;
                                ek5Var2.h = !z ? ek5.a(m, ek5Var2.getTextPaint()) : sa8Var.getMeasuredWidth();
                                nb8Var.z0.u(m);
                                nb8Var.z0.o(1.0f, (-(sa8Var.getWidth() - nb8Var.w0.getCenterX())) / ol.p);
                                gib gibVar = ((xhb) nb8Var.K1).d;
                                gibVar.i1 = true;
                                gibVar.U();
                                if (nb8Var.z0.W) {
                                    vx0.e.a();
                                }
                                nb8Var.z0.w();
                                break;
                            } else if (storyItem.selected_contacts) {
                                nb8Var.z0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                T2 = ol.T2(of6.a0("StorySelectedContactsHint", null, 2131744119, str));
                            }
                            z = true;
                            CharSequence m2 = sx3.m(T2, nb8Var.z0.getTextPaint().getFontMetricsInt(), false, null, 0);
                            ek5 ek5Var22 = nb8Var.z0;
                            ek5Var22.h = !z ? ek5.a(m2, ek5Var22.getTextPaint()) : sa8Var.getMeasuredWidth();
                            nb8Var.z0.u(m2);
                            nb8Var.z0.o(1.0f, (-(sa8Var.getWidth() - nb8Var.w0.getCenterX())) / ol.p);
                            gib gibVar2 = ((xhb) nb8Var.K1).d;
                            gibVar2.i1 = true;
                            gibVar2.U();
                            if (nb8Var.z0.W) {
                            }
                            nb8Var.z0.w();
                        }
                    }
                }
                break;
            case 1:
                wa8 wa8Var = nb8Var.E0;
                boolean z2 = wa8Var.v0;
                hsb hsbVar = wa8Var.W;
                if (!z2) {
                    nb8Var.b3 = true;
                    wa8Var.E(false);
                    break;
                } else if (!hsbVar.w()) {
                    wa8Var.D();
                    break;
                } else if (hsbVar.w() && Math.abs(wa8Var.g0 - wa8Var.i0) < ol.e && Math.abs(wa8Var.h0 - wa8Var.j0) < ol.e) {
                    ksb ksbVar = hsbVar.m(wa8Var.getContext()).r;
                    ksbVar.k();
                    if (!ksbVar.i && ksbVar.e) {
                        ksbVar.e(false);
                        break;
                    }
                }
                break;
            case 2:
                nb8Var.V0(true);
                break;
            case 3:
                nb8Var.d1();
                break;
            case 4:
                TL_stories.StoryItem storyItem2 = nb8Var.I1.a;
                if (storyItem2 != null && storyItem2.sent_reaction == null) {
                    nb8Var.f0(new t98(nb8Var, (byte) 10));
                    break;
                } else {
                    nb8Var.G0(null);
                    break;
                }
                break;
            case 5:
                nb8Var.F0.p(!r0.g0, true);
                break;
            case 6:
                a.t();
                boolean z3 = d21.a;
                a.q();
                k11.u(nb8Var.getContext(), d21.g);
                break;
            case 7:
                mb8 mb8Var = nb8Var.I1;
                if (mb8Var != null && (vbbVar = mb8Var.b) != null) {
                    vbbVar.J = false;
                    vbbVar.d = false;
                    vbbVar.h = 0.0f;
                    vbbVar.r = 0.0f;
                    vbbVar.n = 0.0f;
                    if (vbbVar.e != null) {
                        try {
                            new File(vbbVar.e).delete();
                            vbbVar.e = null;
                        } catch (Exception unused) {
                        }
                    }
                    vbbVar.d();
                    nb8Var.e1(false);
                    break;
                }
                break;
            case 8:
                gib gibVar3 = nb8Var.D0;
                gibVar3.m();
                ol.e3(new va8(gibVar3, (byte) 1), 30L);
                break;
            case 9:
                wd6 wd6Var = wd6.N;
                if (wd6Var != null) {
                    boolean z4 = !wd6Var.r();
                    wd6.N.D(z4);
                    nb8Var.U1.b(z4, true);
                    break;
                }
                break;
            case 10:
                aa8 aa8Var = nb8Var.F0;
                if (!nb8Var.x0(false)) {
                    b3b v = b3b.v(nb8Var.w2, false);
                    if (v.e && v.f.amount <= 0) {
                        aa8Var.j(nb8Var.x0(false));
                        break;
                    } else {
                        aa8Var.o();
                        break;
                    }
                } else {
                    aa8Var.j(nb8Var.x0(false));
                    break;
                }
                break;
            case 11:
                Context context = nb8Var.getContext();
                w73 w73Var = nb8Var.v0;
                ky0 ky0Var = new ky0(1, (rtb) w73Var, context, false);
                ky0Var.H(wtb.v0(wtb.h5, w73Var));
                LinearLayout linearLayout = new LinearLayout(nb8Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
                af0 af0Var = new af0(nb8Var.getContext());
                af0Var.getImageReceiver().M(1);
                gw6.d0(nb8Var.w2).f2(af0Var, "tg_superplaceholders_android_2", "😎", "150_150");
                linearLayout.addView(af0Var, sye.t(ds7.f2, ds7.f2, 1, 0, 16, 0, 16));
                TextView textView = new TextView(nb8Var.getContext());
                textView.setTypeface(ol.o());
                textView.setGravity(17);
                uub.X(textView, wtb.j5, w73Var);
                wt2.r(20.0f, 1, 2131744146, textView, null);
                linearLayout.addView(textView, sye.t(-1, -2, 1, 12, 0, 12, 0));
                TextView textView2 = new TextView(nb8Var.getContext());
                textView2.setGravity(17);
                uub.X(textView2, wtb.r5, w73Var);
                textView2.setTextSize(1, 14.0f);
                textView2.setText(ol.T2(of6.M0(2131744145, null)));
                linearLayout.addView(textView2, sye.t(-1, -2, 1, 32, 9, 32, 19));
                a61 a61Var = new a61(w73Var, nb8Var.getContext(), true);
                a61Var.i(of6.M0(2131744149, null), false, true);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                mo2 mo2Var = new mo2(R.drawable.mini_switch_lock, 0);
                mo2Var.n = 1;
                spannableStringBuilder.setSpan(mo2Var, 0, 1, 33);
                a61Var.g(new SpannableStringBuilder().append((CharSequence) spannableStringBuilder).append((CharSequence) of6.M0(2131747485, null)), false);
                linearLayout.addView(a61Var, sye.r(-1, 48, 1));
                a61Var.setOnClickListener(new qz5(nb8Var, ky0Var, (byte) 17));
                ky0Var.N = linearLayout;
                ((xhb) nb8Var.K1).h(ky0Var);
                hb8 hb8Var = nb8Var.n1;
                if (hb8Var != null) {
                    hb8Var.a();
                    break;
                }
                break;
            case 12:
                if (nb8Var.e3) {
                    y7b.y0();
                } else {
                    ((xhb) nb8Var.K1).h(new y7b(nb8Var.getContext(), nb8Var.W0.getY() + nb8Var.getY(), 0, nb8Var.v0));
                }
                hb8 hb8Var2 = nb8Var.n1;
                if (hb8Var2 != null) {
                    hb8Var2.a();
                    break;
                }
                break;
            default:
                nb8Var.getClass();
                ((xhb) nb8Var.K1).h(new y7b(nb8Var.getContext(), nb8Var.W0.getY() + nb8Var.getY(), 0, nb8Var.v0));
                hb8 hb8Var3 = nb8Var.n1;
                if (hb8Var3 != null) {
                    hb8Var3.a();
                    break;
                }
                break;
        }
    }
}
