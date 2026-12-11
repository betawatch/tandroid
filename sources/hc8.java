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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class hc8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zd8 b;

    public /* synthetic */ hc8(zd8 zd8Var, byte b) {
        this.a = b;
        this.b = zd8Var;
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
        leb lebVar;
        byte b = this.a;
        zd8 zd8Var = this.b;
        switch (b) {
            case 0:
                fd8 fd8Var = zd8Var.C0;
                TL_stories.StoryItem storyItem = zd8Var.o1.a;
                if (storyItem != null) {
                    if (zd8Var.c1) {
                        boolean isEmpty = storyItem.privacy.isEmpty();
                        int i = zd8Var.c2;
                        zd8Var.r0(isEmpty ? new cib(3, i, new ArrayList()) : new cib(i, storyItem.privacy), storyItem);
                        break;
                    } else {
                        if (zd8Var.f0 == null) {
                            xl5 xl5Var = new xl5(zd8Var.getContext(), 1);
                            xl5Var.q(true);
                            xl5Var.L = Layout.Alignment.ALIGN_CENTER;
                            xl5Var.r0 = new gc8(zd8Var, (byte) 9);
                            zd8Var.f0 = xl5Var;
                            xl5Var.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
                            fd8Var.addView(zd8Var.f0, b1f.d(-1, 60.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
                        }
                        TLRPC.User X1 = li7.s1(zd8Var.c2).X1(Long.valueOf(zd8Var.b1));
                        if (X1 != null) {
                            String str = X1.first_name;
                            int indexOf = str.indexOf(32);
                            if (indexOf > 0) {
                                str = str.substring(0, indexOf);
                            }
                            if (storyItem.close_friends) {
                                zd8Var.f0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                V2 = am.V2(jh6.a0("StoryCloseFriendsHint", null, 2131744279, str));
                            } else if (storyItem.contacts) {
                                zd8Var.f0.n(11.0f, 6.0f, 11.0f, 7.0f);
                                V2 = am.V2(jh6.a0("StoryContactsHint", null, 2131744275, str));
                                z = false;
                                CharSequence m = ay3.m(V2, zd8Var.f0.getTextPaint().getFontMetricsInt(), false, null, 0);
                                xl5 xl5Var2 = zd8Var.f0;
                                xl5Var2.h = !z ? xl5.a(m, xl5Var2.getTextPaint()) : fd8Var.getMeasuredWidth();
                                zd8Var.f0.u(m);
                                zd8Var.f0.o(1.0f, (-(fd8Var.getWidth() - zd8Var.c0.getCenterX())) / am.p);
                                ukb ukbVar = ((lkb) zd8Var.q1).d;
                                ukbVar.i1 = true;
                                ukbVar.U();
                                if (zd8Var.f0.W) {
                                    gy0.e.a();
                                }
                                zd8Var.f0.w();
                                break;
                            } else if (storyItem.selected_contacts) {
                                zd8Var.f0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                V2 = am.V2(jh6.a0("StorySelectedContactsHint", null, 2131744052, str));
                            }
                            z = true;
                            CharSequence m2 = ay3.m(V2, zd8Var.f0.getTextPaint().getFontMetricsInt(), false, null, 0);
                            xl5 xl5Var22 = zd8Var.f0;
                            xl5Var22.h = !z ? xl5.a(m2, xl5Var22.getTextPaint()) : fd8Var.getMeasuredWidth();
                            zd8Var.f0.u(m2);
                            zd8Var.f0.o(1.0f, (-(fd8Var.getWidth() - zd8Var.c0.getCenterX())) / am.p);
                            ukb ukbVar2 = ((lkb) zd8Var.q1).d;
                            ukbVar2.i1 = true;
                            ukbVar2.U();
                            if (zd8Var.f0.W) {
                            }
                            zd8Var.f0.w();
                        }
                    }
                }
                break;
            case 1:
                jd8 jd8Var = zd8Var.k0;
                boolean z2 = jd8Var.v0;
                uub uubVar = jd8Var.W;
                if (!z2) {
                    zd8Var.H2 = true;
                    jd8Var.E(false);
                    break;
                } else if (!uubVar.w()) {
                    jd8Var.D();
                    break;
                } else if (uubVar.w() && Math.abs(jd8Var.g0 - jd8Var.i0) < am.e && Math.abs(jd8Var.h0 - jd8Var.j0) < am.e) {
                    xub xubVar = uubVar.m(jd8Var.getContext()).r;
                    xubVar.k();
                    if (!xubVar.i && xubVar.e) {
                        xubVar.e(false);
                        break;
                    }
                }
                break;
            case 2:
                zd8Var.N0(true);
                break;
            case 3:
                zd8Var.V0();
                break;
            case 4:
                TL_stories.StoryItem storyItem2 = zd8Var.o1.a;
                if (storyItem2 != null && storyItem2.sent_reaction == null) {
                    zd8Var.X(new gc8(zd8Var, (byte) 10));
                    break;
                } else {
                    zd8Var.y0(null);
                    break;
                }
                break;
            case 5:
                zd8Var.l0.p(!r0.g0, true);
                break;
            case 6:
                a.t();
                boolean z3 = o21.a;
                a.q();
                v11.u(zd8Var.getContext(), o21.g);
                break;
            case 7:
                yd8 yd8Var = zd8Var.o1;
                if (yd8Var != null && (lebVar = yd8Var.b) != null) {
                    lebVar.J = false;
                    lebVar.d = false;
                    lebVar.h = 0.0f;
                    lebVar.r = 0.0f;
                    lebVar.n = 0.0f;
                    if (lebVar.e != null) {
                        try {
                            new File(lebVar.e).delete();
                            lebVar.e = null;
                        } catch (Exception unused) {
                        }
                    }
                    lebVar.d();
                    zd8Var.W0(false);
                    break;
                }
                break;
            case 8:
                ukb ukbVar3 = zd8Var.j0;
                ukbVar3.m();
                am.g3(new id8(ukbVar3, (byte) 1), 30L);
                break;
            case 9:
                rf6 rf6Var = rf6.N;
                if (rf6Var != null) {
                    boolean z4 = !rf6Var.r();
                    rf6.N.D(z4);
                    zd8Var.A1.b(z4, true);
                    break;
                }
                break;
            case 10:
                nc8 nc8Var = zd8Var.l0;
                if (!zd8Var.p0(false)) {
                    o5b v = o5b.v(zd8Var.c2, false);
                    if (v.e && v.f.amount <= 0) {
                        nc8Var.j(zd8Var.p0(false));
                        break;
                    } else {
                        nc8Var.o();
                        break;
                    }
                } else {
                    nc8Var.j(zd8Var.p0(false));
                    break;
                }
                break;
            case 11:
                Context context = zd8Var.getContext();
                e83 e83Var = zd8Var.b0;
                vy0 vy0Var = new vy0(1, (ewb) e83Var, context, false);
                vy0Var.G(jwb.w0(jwb.h5, e83Var));
                LinearLayout linearLayout = new LinearLayout(zd8Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
                lf0 lf0Var = new lf0(zd8Var.getContext());
                lf0Var.getImageReceiver().M(1);
                rx6.d0(zd8Var.c2).f2(lf0Var, "tg_superplaceholders_android_2", "😎", "150_150");
                linearLayout.addView(lf0Var, b1f.t(ru7.f2, ru7.f2, 1, 0, 16, 0, 16));
                TextView textView = new TextView(zd8Var.getContext());
                textView.setTypeface(am.o());
                textView.setGravity(17);
                hxb.X(textView, jwb.j5, e83Var);
                ku2.q(20.0f, 1, 2131744079, textView, null);
                linearLayout.addView(textView, b1f.t(-1, -2, 1, 12, 0, 12, 0));
                TextView textView2 = new TextView(zd8Var.getContext());
                textView2.setGravity(17);
                hxb.X(textView2, jwb.r5, e83Var);
                textView2.setTextSize(1, 14.0f);
                textView2.setText(am.V2(jh6.M0(2131744078, null)));
                linearLayout.addView(textView2, b1f.t(-1, -2, 1, 32, 9, 32, 19));
                l61 l61Var = new l61(e83Var, zd8Var.getContext(), true);
                l61Var.i(jh6.M0(2131744082, null), false, true);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                wo2 wo2Var = new wo2(R.drawable.mini_switch_lock, 0);
                wo2Var.n = 1;
                spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
                l61Var.g(new SpannableStringBuilder().append((CharSequence) spannableStringBuilder).append((CharSequence) jh6.M0(2131747429, null)), false);
                linearLayout.addView(l61Var, b1f.r(-1, 48, 1));
                l61Var.setOnClickListener(new gx5(zd8Var, vy0Var, (byte) 20));
                vy0Var.N = linearLayout;
                ((lkb) zd8Var.q1).h(vy0Var);
                ud8 ud8Var = zd8Var.T0;
                if (ud8Var != null) {
                    ud8Var.a();
                    break;
                }
                break;
            case 12:
                if (zd8Var.K2) {
                    mab.y0();
                } else {
                    ((lkb) zd8Var.q1).h(new mab(zd8Var.getContext(), zd8Var.C0.getY() + zd8Var.getY(), 0, zd8Var.b0));
                }
                ud8 ud8Var2 = zd8Var.T0;
                if (ud8Var2 != null) {
                    ud8Var2.a();
                    break;
                }
                break;
            default:
                zd8Var.getClass();
                ((lkb) zd8Var.q1).h(new mab(zd8Var.getContext(), zd8Var.C0.getY() + zd8Var.getY(), 0, zd8Var.b0));
                ud8 ud8Var3 = zd8Var.T0;
                if (ud8Var3 != null) {
                    ud8Var3.a();
                    break;
                }
                break;
        }
    }
}
