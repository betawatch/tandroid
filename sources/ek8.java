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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ek8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xl8 b;

    public /* synthetic */ ek8(xl8 xl8Var, byte b) {
        this.a = b;
        this.b = xl8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x039d  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        SpannableStringBuilder V2;
        boolean z;
        unb unbVar;
        byte b = this.a;
        xl8 xl8Var = this.b;
        switch (b) {
            case 0:
                el8 el8Var = xl8Var.G0;
                TL_stories.StoryItem storyItem = xl8Var.s1.a;
                if (storyItem != null) {
                    if (xl8Var.g1) {
                        boolean isEmpty = storyItem.privacy.isEmpty();
                        int i = xl8Var.g2;
                        xl8Var.r0(isEmpty ? new srb(3, i, new ArrayList()) : new srb(i, storyItem.privacy), storyItem);
                        break;
                    } else {
                        if (xl8Var.j0 == null) {
                            pr5 pr5Var = new pr5(xl8Var.getContext(), 1);
                            pr5Var.r(true);
                            pr5Var.O = Layout.Alignment.ALIGN_CENTER;
                            pr5Var.u0 = new dk8(xl8Var, (byte) 9);
                            xl8Var.j0 = pr5Var;
                            pr5Var.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
                            el8Var.addView(xl8Var.j0, zdf.d(-1, 60.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
                        }
                        TLRPC.User X1 = ep7.s1(xl8Var.g2).X1(Long.valueOf(xl8Var.f1));
                        if (X1 != null) {
                            String str = X1.first_name;
                            int indexOf = str.indexOf(32);
                            if (indexOf > 0) {
                                str = str.substring(0, indexOf);
                            }
                            if (storyItem.close_friends) {
                                xl8Var.j0.o(15.0f, 8.0f, 15.0f, 8.0f);
                                V2 = cm.V2(on6.a0("StoryCloseFriendsHint", null, 2131744227, str));
                            } else if (storyItem.contacts) {
                                xl8Var.j0.o(11.0f, 6.0f, 11.0f, 7.0f);
                                V2 = cm.V2(on6.a0("StoryContactsHint", null, 2131744223, str));
                                z = false;
                                CharSequence m = m14.m(V2, xl8Var.j0.getTextPaint().getFontMetricsInt(), false, null, 0);
                                pr5 pr5Var2 = xl8Var.j0;
                                pr5Var2.h = !z ? pr5.a(m, pr5Var2.getTextPaint()) : el8Var.getMeasuredWidth();
                                xl8Var.j0.v(m);
                                xl8Var.j0.p(1.0f, (-(el8Var.getWidth() - xl8Var.g0.getCenterX())) / cm.p);
                                kub kubVar = ((bub) xl8Var.u1).d;
                                kubVar.l1 = true;
                                kubVar.U();
                                if (xl8Var.j0.c0) {
                                    uy0.e.a();
                                }
                                xl8Var.j0.x();
                                break;
                            } else if (storyItem.selected_contacts) {
                                xl8Var.j0.o(15.0f, 8.0f, 15.0f, 8.0f);
                                V2 = cm.V2(on6.a0("StorySelectedContactsHint", null, 2131744000, str));
                            }
                            z = true;
                            CharSequence m2 = m14.m(V2, xl8Var.j0.getTextPaint().getFontMetricsInt(), false, null, 0);
                            pr5 pr5Var22 = xl8Var.j0;
                            pr5Var22.h = !z ? pr5.a(m2, pr5Var22.getTextPaint()) : el8Var.getMeasuredWidth();
                            xl8Var.j0.v(m2);
                            xl8Var.j0.p(1.0f, (-(el8Var.getWidth() - xl8Var.g0.getCenterX())) / cm.p);
                            kub kubVar2 = ((bub) xl8Var.u1).d;
                            kubVar2.l1 = true;
                            kubVar2.U();
                            if (xl8Var.j0.c0) {
                            }
                            xl8Var.j0.x();
                        }
                    }
                }
                break;
            case 1:
                il8 il8Var = xl8Var.o0;
                boolean z2 = il8Var.y0;
                t4c t4cVar = il8Var.c0;
                if (!z2) {
                    xl8Var.L2 = true;
                    il8Var.E(false);
                    break;
                } else if (!t4cVar.w()) {
                    il8Var.D();
                    break;
                } else if (t4cVar.w() && Math.abs(il8Var.j0 - il8Var.l0) < cm.e && Math.abs(il8Var.k0 - il8Var.m0) < cm.e) {
                    w4c w4cVar = t4cVar.m(il8Var.getContext()).r;
                    w4cVar.k();
                    if (!w4cVar.i && w4cVar.e) {
                        w4cVar.e(false);
                        break;
                    }
                }
                break;
            case 2:
                xl8Var.N0(true);
                break;
            case 3:
                xl8Var.V0();
                break;
            case 4:
                TL_stories.StoryItem storyItem2 = xl8Var.s1.a;
                if (storyItem2 != null && storyItem2.sent_reaction == null) {
                    xl8Var.X(new dk8(xl8Var, (byte) 10));
                    break;
                } else {
                    xl8Var.y0(null);
                    break;
                }
                break;
            case 5:
                xl8Var.p0.p(!r0.j0, true);
                break;
            case 6:
                a.t();
                boolean z3 = g31.a;
                a.q();
                l21.u(xl8Var.getContext(), g31.g);
                break;
            case 7:
                wl8 wl8Var = xl8Var.s1;
                if (wl8Var != null && (unbVar = wl8Var.b) != null) {
                    unbVar.M = false;
                    unbVar.d = false;
                    unbVar.h = 0.0f;
                    unbVar.r = 0.0f;
                    unbVar.n = 0.0f;
                    if (unbVar.e != null) {
                        try {
                            new File(unbVar.e).delete();
                            unbVar.e = null;
                        } catch (Exception unused) {
                        }
                    }
                    unbVar.d();
                    xl8Var.W0(false);
                    break;
                }
                break;
            case 8:
                kub kubVar3 = xl8Var.n0;
                kubVar3.n();
                cm.g3(new hl8(kubVar3, (byte) 1), 30L);
                break;
            case 9:
                wl6 wl6Var = wl6.Q;
                if (wl6Var != null) {
                    boolean z4 = !wl6Var.r();
                    wl6.Q.D(z4);
                    xl8Var.E1.b(z4, true);
                    break;
                }
                break;
            case 10:
                mk8 mk8Var = xl8Var.p0;
                if (!xl8Var.p0(false)) {
                    afb v = afb.v(xl8Var.g2, false);
                    if (v.e && v.f.amount <= 0) {
                        mk8Var.j(xl8Var.p0(false));
                        break;
                    } else {
                        mk8Var.o();
                        break;
                    }
                } else {
                    mk8Var.j(xl8Var.p0(false));
                    break;
                }
                break;
            case 11:
                Context context = xl8Var.getContext();
                y93 y93Var = xl8Var.f0;
                jz0 jz0Var = new jz0(1, (f6c) y93Var, context, false);
                jz0Var.E(j6c.u0(j6c.b5, y93Var));
                LinearLayout linearLayout = new LinearLayout(xl8Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
                xf0 xf0Var = new xf0(xl8Var.getContext());
                xf0Var.getImageReceiver().L(1);
                l47.d0(xl8Var.g2).f2(xf0Var, "tg_superplaceholders_android_2", "😎", "150_150");
                linearLayout.addView(xf0Var, zdf.t(v18.f2, v18.f2, 1, 0, 16, 0, 16));
                TextView textView = new TextView(xl8Var.getContext());
                textView.setTypeface(cm.o());
                textView.setGravity(17);
                m7c.X(textView, j6c.d5, y93Var);
                xv2.q(20.0f, 1, 2131744027, textView, null);
                linearLayout.addView(textView, zdf.t(-1, -2, 1, 12, 0, 12, 0));
                TextView textView2 = new TextView(xl8Var.getContext());
                textView2.setGravity(17);
                m7c.X(textView2, j6c.l5, y93Var);
                textView2.setTextSize(1, 14.0f);
                textView2.setText(cm.V2(on6.M0(2131744026, null)));
                linearLayout.addView(textView2, zdf.t(-1, -2, 1, 32, 9, 32, 19));
                f71 f71Var = new f71(y93Var, xl8Var.getContext(), true);
                f71Var.i(on6.M0(2131744030, null), false, true);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                mq2 mq2Var = new mq2(R.drawable.mini_switch_lock, 0);
                mq2Var.n = 1;
                spannableStringBuilder.setSpan(mq2Var, 0, 1, 33);
                f71Var.g(new SpannableStringBuilder().append((CharSequence) spannableStringBuilder).append((CharSequence) on6.M0(2131747377, null)), false);
                linearLayout.addView(f71Var, zdf.r(-1, 48, 1));
                f71Var.setOnClickListener(new k36(xl8Var, jz0Var, (byte) 20));
                jz0Var.Q = linearLayout;
                ((bub) xl8Var.u1).h(jz0Var);
                sl8 sl8Var = xl8Var.X0;
                if (sl8Var != null) {
                    sl8Var.a();
                    break;
                }
                break;
            case 12:
                if (xl8Var.O2) {
                    xjb.x0();
                } else {
                    ((bub) xl8Var.u1).h(new xjb(xl8Var.getContext(), xl8Var.G0.getY() + xl8Var.getY(), 0, xl8Var.f0));
                }
                sl8 sl8Var2 = xl8Var.X0;
                if (sl8Var2 != null) {
                    sl8Var2.a();
                    break;
                }
                break;
            default:
                xl8Var.getClass();
                ((bub) xl8Var.u1).h(new xjb(xl8Var.getContext(), xl8Var.G0.getY() + xl8Var.getY(), 0, xl8Var.f0));
                sl8 sl8Var3 = xl8Var.X0;
                if (sl8Var3 != null) {
                    sl8Var3.a();
                    break;
                }
                break;
        }
    }
}
