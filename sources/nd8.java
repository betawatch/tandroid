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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nd8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ff8 b;

    public /* synthetic */ nd8(ff8 ff8Var, byte b) {
        this.a = b;
        this.b = ff8Var;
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
        bgb bgbVar;
        byte b = this.a;
        ff8 ff8Var = this.b;
        switch (b) {
            case 0:
                le8 le8Var = ff8Var.D0;
                TL_stories.StoryItem storyItem = ff8Var.p1.a;
                if (storyItem != null) {
                    if (ff8Var.d1) {
                        boolean isEmpty = storyItem.privacy.isEmpty();
                        int i = ff8Var.d2;
                        ff8Var.r0(isEmpty ? new zjb(3, i, new ArrayList()) : new zjb(i, storyItem.privacy), storyItem);
                        break;
                    } else {
                        if (ff8Var.g0 == null) {
                            vm5 vm5Var = new vm5(ff8Var.getContext(), 1);
                            vm5Var.q(true);
                            vm5Var.L = Layout.Alignment.ALIGN_CENTER;
                            vm5Var.r0 = new md8(ff8Var, (byte) 9);
                            ff8Var.g0 = vm5Var;
                            vm5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            le8Var.addView(ff8Var.g0, j3f.d(-1, 60.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
                        }
                        TLRPC.User X1 = mj7.s1(ff8Var.d2).X1(Long.valueOf(ff8Var.c1));
                        if (X1 != null) {
                            String str = X1.first_name;
                            int indexOf = str.indexOf(32);
                            if (indexOf > 0) {
                                str = str.substring(0, indexOf);
                            }
                            if (storyItem.close_friends) {
                                ff8Var.g0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                V2 = bm.V2(ii6.a0("StoryCloseFriendsHint", null, 2131744263, str));
                            } else if (storyItem.contacts) {
                                ff8Var.g0.n(11.0f, 6.0f, 11.0f, 7.0f);
                                V2 = bm.V2(ii6.a0("StoryContactsHint", null, 2131744259, str));
                                z = false;
                                CharSequence m = ry3.m(V2, ff8Var.g0.getTextPaint().getFontMetricsInt(), false, null, 0);
                                vm5 vm5Var2 = ff8Var.g0;
                                vm5Var2.h = !z ? vm5.a(m, vm5Var2.getTextPaint()) : le8Var.getMeasuredWidth();
                                ff8Var.g0.u(m);
                                ff8Var.g0.o(1.0f, (-(le8Var.getWidth() - ff8Var.d0.getCenterX())) / bm.p);
                                qmb qmbVar = ((hmb) ff8Var.r1).d;
                                qmbVar.i1 = true;
                                qmbVar.U();
                                if (ff8Var.g0.W) {
                                    gy0.e.a();
                                }
                                ff8Var.g0.w();
                                break;
                            } else if (storyItem.selected_contacts) {
                                ff8Var.g0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                V2 = bm.V2(ii6.a0("StorySelectedContactsHint", null, 2131744036, str));
                            }
                            z = true;
                            CharSequence m2 = ry3.m(V2, ff8Var.g0.getTextPaint().getFontMetricsInt(), false, null, 0);
                            vm5 vm5Var22 = ff8Var.g0;
                            vm5Var22.h = !z ? vm5.a(m2, vm5Var22.getTextPaint()) : le8Var.getMeasuredWidth();
                            ff8Var.g0.u(m2);
                            ff8Var.g0.o(1.0f, (-(le8Var.getWidth() - ff8Var.d0.getCenterX())) / bm.p);
                            qmb qmbVar2 = ((hmb) ff8Var.r1).d;
                            qmbVar2.i1 = true;
                            qmbVar2.U();
                            if (ff8Var.g0.W) {
                            }
                            ff8Var.g0.w();
                        }
                    }
                }
                break;
            case 1:
                pe8 pe8Var = ff8Var.l0;
                boolean z2 = pe8Var.v0;
                qwb qwbVar = pe8Var.W;
                if (!z2) {
                    ff8Var.I2 = true;
                    pe8Var.E(false);
                    break;
                } else if (!qwbVar.w()) {
                    pe8Var.D();
                    break;
                } else if (qwbVar.w() && Math.abs(pe8Var.g0 - pe8Var.i0) < bm.e && Math.abs(pe8Var.h0 - pe8Var.j0) < bm.e) {
                    twb twbVar = qwbVar.m(pe8Var.getContext()).r;
                    twbVar.k();
                    if (!twbVar.i && twbVar.e) {
                        twbVar.e(false);
                        break;
                    }
                }
                break;
            case 2:
                ff8Var.N0(true);
                break;
            case 3:
                ff8Var.V0();
                break;
            case 4:
                TL_stories.StoryItem storyItem2 = ff8Var.p1.a;
                if (storyItem2 != null && storyItem2.sent_reaction == null) {
                    ff8Var.X(new md8(ff8Var, (byte) 10));
                    break;
                } else {
                    ff8Var.y0(null);
                    break;
                }
                break;
            case 5:
                ff8Var.m0.p(!r0.g0, true);
                break;
            case 6:
                a.t();
                boolean z3 = o21.a;
                a.q();
                v11.u(ff8Var.getContext(), o21.g);
                break;
            case 7:
                ef8 ef8Var = ff8Var.p1;
                if (ef8Var != null && (bgbVar = ef8Var.b) != null) {
                    bgbVar.J = false;
                    bgbVar.d = false;
                    bgbVar.h = 0.0f;
                    bgbVar.r = 0.0f;
                    bgbVar.n = 0.0f;
                    if (bgbVar.e != null) {
                        try {
                            new File(bgbVar.e).delete();
                            bgbVar.e = null;
                        } catch (Exception unused) {
                        }
                    }
                    bgbVar.d();
                    ff8Var.W0(false);
                    break;
                }
                break;
            case 8:
                qmb qmbVar3 = ff8Var.k0;
                qmbVar3.m();
                bm.g3(new oe8(qmbVar3, (byte) 1), 30L);
                break;
            case 9:
                qg6 qg6Var = qg6.N;
                if (qg6Var != null) {
                    boolean z4 = !qg6Var.r();
                    qg6.N.D(z4);
                    ff8Var.B1.b(z4, true);
                    break;
                }
                break;
            case 10:
                td8 td8Var = ff8Var.m0;
                if (!ff8Var.p0(false)) {
                    e7b v = e7b.v(ff8Var.d2, false);
                    if (v.e && v.f.amount <= 0) {
                        td8Var.j(ff8Var.p0(false));
                        break;
                    } else {
                        td8Var.o();
                        break;
                    }
                } else {
                    td8Var.j(ff8Var.p0(false));
                    break;
                }
                break;
            case 11:
                Context context = ff8Var.getContext();
                s83 s83Var = ff8Var.c0;
                vy0 vy0Var = new vy0(1, (ayb) s83Var, context, false);
                vy0Var.H(eyb.u0(eyb.b5, s83Var));
                LinearLayout linearLayout = new LinearLayout(ff8Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                mf0 mf0Var = new mf0(ff8Var.getContext());
                mf0Var.getImageReceiver().M(1);
                qy6.d0(ff8Var.d2).f2(mf0Var, "tg_superplaceholders_android_2", "😎", "150_150");
                linearLayout.addView(mf0Var, j3f.t(sv7.f2, sv7.f2, 1, 0, 16, 0, 16));
                TextView textView = new TextView(ff8Var.getContext());
                textView.setTypeface(bm.o());
                textView.setGravity(17);
                gzb.X(textView, eyb.d5, s83Var);
                zu2.p(20.0f, 1, 2131744063, textView, null);
                linearLayout.addView(textView, j3f.t(-1, -2, 1, 12, 0, 12, 0));
                TextView textView2 = new TextView(ff8Var.getContext());
                textView2.setGravity(17);
                gzb.X(textView2, eyb.l5, s83Var);
                textView2.setTextSize(1, 14.0f);
                textView2.setText(bm.V2(ii6.M0(2131744062, null)));
                linearLayout.addView(textView2, j3f.t(-1, -2, 1, 32, 9, 32, 19));
                o61 o61Var = new o61(s83Var, ff8Var.getContext(), true);
                o61Var.i(ii6.M0(2131744066, null), false, true);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                ip2 ip2Var = new ip2(R.drawable.mini_switch_lock, 0);
                ip2Var.n = 1;
                spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
                o61Var.g(new SpannableStringBuilder().append((CharSequence) spannableStringBuilder).append((CharSequence) ii6.M0(2131747413, null)), false);
                linearLayout.addView(o61Var, j3f.r(-1, 48, 1));
                o61Var.setOnClickListener(new fy5(ff8Var, vy0Var, (byte) 20));
                vy0Var.N = linearLayout;
                ((hmb) ff8Var.r1).h(vy0Var);
                af8 af8Var = ff8Var.U0;
                if (af8Var != null) {
                    af8Var.a();
                    break;
                }
                break;
            case 12:
                if (ff8Var.L2) {
                    ccb.y0();
                } else {
                    ((hmb) ff8Var.r1).h(new ccb(ff8Var.getContext(), ff8Var.D0.getY() + ff8Var.getY(), 0, ff8Var.c0));
                }
                af8 af8Var2 = ff8Var.U0;
                if (af8Var2 != null) {
                    af8Var2.a();
                    break;
                }
                break;
            default:
                ff8Var.getClass();
                ((hmb) ff8Var.r1).h(new ccb(ff8Var.getContext(), ff8Var.D0.getY() + ff8Var.getY(), 0, ff8Var.c0));
                af8 af8Var3 = ff8Var.U0;
                if (af8Var3 != null) {
                    af8Var3.a();
                    break;
                }
                break;
        }
    }
}
