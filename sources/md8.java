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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class md8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef8 b;

    public /* synthetic */ md8(ef8 ef8Var, byte b) {
        this.a = b;
        this.b = ef8Var;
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
        agb agbVar;
        byte b = this.a;
        ef8 ef8Var = this.b;
        switch (b) {
            case 0:
                ke8 ke8Var = ef8Var.D0;
                TL_stories.StoryItem storyItem = ef8Var.p1.a;
                if (storyItem != null) {
                    if (ef8Var.d1) {
                        boolean isEmpty = storyItem.privacy.isEmpty();
                        int i = ef8Var.d2;
                        ef8Var.r0(isEmpty ? new wjb(3, i, new ArrayList()) : new wjb(i, storyItem.privacy), storyItem);
                        break;
                    } else {
                        if (ef8Var.g0 == null) {
                            um5 um5Var = new um5(ef8Var.getContext(), 1);
                            um5Var.q(true);
                            um5Var.L = Layout.Alignment.ALIGN_CENTER;
                            um5Var.r0 = new ld8(ef8Var, (byte) 9);
                            ef8Var.g0 = um5Var;
                            um5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            ke8Var.addView(ef8Var.g0, h3f.d(-1, 60.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
                        }
                        TLRPC.User X1 = lj7.s1(ef8Var.d2).X1(Long.valueOf(ef8Var.c1));
                        if (X1 != null) {
                            String str = X1.first_name;
                            int indexOf = str.indexOf(32);
                            if (indexOf > 0) {
                                str = str.substring(0, indexOf);
                            }
                            if (storyItem.close_friends) {
                                ef8Var.g0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                V2 = bm.V2(hi6.a0("StoryCloseFriendsHint", null, 2131744263, str));
                            } else if (storyItem.contacts) {
                                ef8Var.g0.n(11.0f, 6.0f, 11.0f, 7.0f);
                                V2 = bm.V2(hi6.a0("StoryContactsHint", null, 2131744259, str));
                                z = false;
                                CharSequence m = qy3.m(V2, ef8Var.g0.getTextPaint().getFontMetricsInt(), false, null, 0);
                                um5 um5Var2 = ef8Var.g0;
                                um5Var2.h = !z ? um5.a(m, um5Var2.getTextPaint()) : ke8Var.getMeasuredWidth();
                                ef8Var.g0.u(m);
                                ef8Var.g0.o(1.0f, (-(ke8Var.getWidth() - ef8Var.d0.getCenterX())) / bm.p);
                                nmb nmbVar = ((emb) ef8Var.r1).d;
                                nmbVar.i1 = true;
                                nmbVar.U();
                                if (ef8Var.g0.W) {
                                    gy0.e.a();
                                }
                                ef8Var.g0.w();
                                break;
                            } else if (storyItem.selected_contacts) {
                                ef8Var.g0.n(15.0f, 8.0f, 15.0f, 8.0f);
                                V2 = bm.V2(hi6.a0("StorySelectedContactsHint", null, 2131744036, str));
                            }
                            z = true;
                            CharSequence m2 = qy3.m(V2, ef8Var.g0.getTextPaint().getFontMetricsInt(), false, null, 0);
                            um5 um5Var22 = ef8Var.g0;
                            um5Var22.h = !z ? um5.a(m2, um5Var22.getTextPaint()) : ke8Var.getMeasuredWidth();
                            ef8Var.g0.u(m2);
                            ef8Var.g0.o(1.0f, (-(ke8Var.getWidth() - ef8Var.d0.getCenterX())) / bm.p);
                            nmb nmbVar2 = ((emb) ef8Var.r1).d;
                            nmbVar2.i1 = true;
                            nmbVar2.U();
                            if (ef8Var.g0.W) {
                            }
                            ef8Var.g0.w();
                        }
                    }
                }
                break;
            case 1:
                oe8 oe8Var = ef8Var.l0;
                boolean z2 = oe8Var.v0;
                owb owbVar = oe8Var.W;
                if (!z2) {
                    ef8Var.I2 = true;
                    oe8Var.E(false);
                    break;
                } else if (!owbVar.w()) {
                    oe8Var.D();
                    break;
                } else if (owbVar.w() && Math.abs(oe8Var.g0 - oe8Var.i0) < bm.e && Math.abs(oe8Var.h0 - oe8Var.j0) < bm.e) {
                    rwb rwbVar = owbVar.m(oe8Var.getContext()).r;
                    rwbVar.k();
                    if (!rwbVar.i && rwbVar.e) {
                        rwbVar.e(false);
                        break;
                    }
                }
                break;
            case 2:
                ef8Var.N0(true);
                break;
            case 3:
                ef8Var.V0();
                break;
            case 4:
                TL_stories.StoryItem storyItem2 = ef8Var.p1.a;
                if (storyItem2 != null && storyItem2.sent_reaction == null) {
                    ef8Var.X(new ld8(ef8Var, (byte) 10));
                    break;
                } else {
                    ef8Var.y0(null);
                    break;
                }
                break;
            case 5:
                ef8Var.m0.p(!r0.g0, true);
                break;
            case 6:
                a.t();
                boolean z3 = o21.a;
                a.q();
                v11.u(ef8Var.getContext(), o21.g);
                break;
            case 7:
                df8 df8Var = ef8Var.p1;
                if (df8Var != null && (agbVar = df8Var.b) != null) {
                    agbVar.J = false;
                    agbVar.d = false;
                    agbVar.h = 0.0f;
                    agbVar.r = 0.0f;
                    agbVar.n = 0.0f;
                    if (agbVar.e != null) {
                        try {
                            new File(agbVar.e).delete();
                            agbVar.e = null;
                        } catch (Exception unused) {
                        }
                    }
                    agbVar.d();
                    ef8Var.W0(false);
                    break;
                }
                break;
            case 8:
                nmb nmbVar3 = ef8Var.k0;
                nmbVar3.m();
                bm.g3(new ne8(nmbVar3, (byte) 1), 30L);
                break;
            case 9:
                pg6 pg6Var = pg6.N;
                if (pg6Var != null) {
                    boolean z4 = !pg6Var.r();
                    pg6.N.D(z4);
                    ef8Var.B1.b(z4, true);
                    break;
                }
                break;
            case 10:
                sd8 sd8Var = ef8Var.m0;
                if (!ef8Var.p0(false)) {
                    d7b v = d7b.v(ef8Var.d2, false);
                    if (v.e && v.f.amount <= 0) {
                        sd8Var.j(ef8Var.p0(false));
                        break;
                    } else {
                        sd8Var.o();
                        break;
                    }
                } else {
                    sd8Var.j(ef8Var.p0(false));
                    break;
                }
                break;
            case 11:
                Context context = ef8Var.getContext();
                s83 s83Var = ef8Var.c0;
                vy0 vy0Var = new vy0(1, (yxb) s83Var, context, false);
                vy0Var.H(cyb.u0(cyb.b5, s83Var));
                LinearLayout linearLayout = new LinearLayout(ef8Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                mf0 mf0Var = new mf0(ef8Var.getContext());
                mf0Var.getImageReceiver().M(1);
                py6.d0(ef8Var.d2).f2(mf0Var, "tg_superplaceholders_android_2", "😎", "150_150");
                linearLayout.addView(mf0Var, h3f.t(rv7.f2, rv7.f2, 1, 0, 16, 0, 16));
                TextView textView = new TextView(ef8Var.getContext());
                textView.setTypeface(bm.o());
                textView.setGravity(17);
                ezb.X(textView, cyb.d5, s83Var);
                zu2.p(20.0f, 1, 2131744063, textView, null);
                linearLayout.addView(textView, h3f.t(-1, -2, 1, 12, 0, 12, 0));
                TextView textView2 = new TextView(ef8Var.getContext());
                textView2.setGravity(17);
                ezb.X(textView2, cyb.l5, s83Var);
                textView2.setTextSize(1, 14.0f);
                textView2.setText(bm.V2(hi6.M0(2131744062, null)));
                linearLayout.addView(textView2, h3f.t(-1, -2, 1, 32, 9, 32, 19));
                o61 o61Var = new o61(s83Var, ef8Var.getContext(), true);
                o61Var.i(hi6.M0(2131744066, null), false, true);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                ip2 ip2Var = new ip2(R.drawable.mini_switch_lock, 0);
                ip2Var.n = 1;
                spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
                o61Var.g(new SpannableStringBuilder().append((CharSequence) spannableStringBuilder).append((CharSequence) hi6.M0(2131747413, null)), false);
                linearLayout.addView(o61Var, h3f.r(-1, 48, 1));
                o61Var.setOnClickListener(new ey5(ef8Var, vy0Var, (byte) 20));
                vy0Var.N = linearLayout;
                ((emb) ef8Var.r1).h(vy0Var);
                ze8 ze8Var = ef8Var.U0;
                if (ze8Var != null) {
                    ze8Var.a();
                    break;
                }
                break;
            case 12:
                if (ef8Var.L2) {
                    bcb.y0();
                } else {
                    ((emb) ef8Var.r1).h(new bcb(ef8Var.getContext(), ef8Var.D0.getY() + ef8Var.getY(), 0, ef8Var.c0));
                }
                ze8 ze8Var2 = ef8Var.U0;
                if (ze8Var2 != null) {
                    ze8Var2.a();
                    break;
                }
                break;
            default:
                ef8Var.getClass();
                ((emb) ef8Var.r1).h(new bcb(ef8Var.getContext(), ef8Var.D0.getY() + ef8Var.getY(), 0, ef8Var.c0));
                ze8 ze8Var3 = ef8Var.U0;
                if (ze8Var3 != null) {
                    ze8Var3.a();
                    break;
                }
                break;
        }
    }
}
