// default package

import android.app.Activity;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ho1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;

    public /* synthetic */ ho1(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        int i;
        int i2;
        final byte b = 2;
        vh7 vh7Var = null;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (this.a) {
            case 0:
                rx1 rx1Var = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", rx1Var.r);
                rx1Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 1:
                rx1 rx1Var2 = this.b;
                kh6.j1(rx1Var2, rx1Var2.W1, rx1Var2.X1, rx1Var2.q6, false);
                break;
            case 2:
                rx1 rx1Var3 = this.b;
                if (rx1Var3.d4 != null) {
                    rx1Var3.Cc(!rx1Var3.Pd.f);
                    break;
                }
                break;
            case 3:
                this.b.Wb(!r0.H0.R);
                break;
            case 4:
                rx1 rx1Var4 = this.b;
                wt1 wt1Var = rx1Var4.b2;
                if (wt1Var != null) {
                    wt1Var.setReversed(true);
                    rx1Var4.b2.getAdapter().o0 = true;
                    rx1Var4.F5();
                }
                rx1Var4.l3.setVisibility(8);
                rx1Var4.m3.setVisibility(8);
                rx1Var4.G3 = true;
                rx1Var4.H3 = null;
                rx1Var4.I3 = null;
                rx1Var4.o0.setSearchFieldHint(qo6.M0(2131745319, null));
                rx1Var4.o0.setSearchFieldCaption(qo6.M0(2131745328, null));
                an.J3(rx1Var4.o0.getSearchField());
                rx1Var4.o0.o();
                break;
            case 5:
                rx1 rx1Var5 = this.b;
                if (rx1Var5.getParentActivity() != null) {
                    t7 t7Var = rx1Var5.o0;
                    if (t7Var != null) {
                        an.x1(t7Var.getSearchField());
                    }
                    rx1Var5.showDialog((d01) dl.o(rx1Var5.getParentActivity(), new yu1(rx1Var5), rx1Var5.Na).b);
                    break;
                }
                break;
            case 6:
                this.b.finishPreviewFragment();
                break;
            case 7:
                rx1 rx1Var6 = this.b;
                dl.g0(rx1Var6, rx1Var6.q6, rx1Var6.f, rx1Var6.e, rx1Var6.h, rx1Var6.g2.getTag(R.id.object_tag) != null, rx1Var6.y8, new xp1(rx1Var6, b), rx1Var6.Na);
                break;
            case 8:
                this.b.J8();
                break;
            case 9:
                rx1 rx1Var7 = this.b;
                if (rx1Var7.v4 != null) {
                    u2e u2eVar = rx1Var7.getMessagesController().m4;
                    long j = rx1Var7.e.id;
                    TLRPC.TL_forumTopic tL_forumTopic = rx1Var7.v4;
                    int i3 = tL_forumTopic.id;
                    z = false;
                    tL_forumTopic.closed = false;
                    u2eVar.A(i3, j, false);
                } else {
                    z = false;
                }
                rx1Var7.Td();
                rx1Var7.fd(z);
                rx1Var7.Sd(true);
                break;
            case 10:
                rx1 rx1Var8 = this.b;
                long j2 = rx1Var8.q6;
                if (rx1Var8.h != null) {
                    j2 = rx1Var8.f.id;
                }
                rx1Var8.id = false;
                rx1Var8.getMessagesController().j2(j2, rx1Var8.f, rx1Var8.e);
                rx1Var8.Sd(true);
                rx1Var8.pd(true);
                break;
            case 11:
                rx1 rx1Var9 = this.b;
                rx1Var9.W4 = true;
                if (!rx1Var9.u8() || rx1Var9.B4) {
                    int i4 = rx1Var9.e5;
                    if (i4 != 0) {
                        if (rx1Var9.a5.isEmpty()) {
                            i = 0;
                        } else if (i4 == ((Integer) w50.g(1, rx1Var9.a5)).intValue()) {
                            i = ((Integer) rx1Var9.a5.get(0)).intValue() + 1;
                            rx1Var9.h5 = true;
                        } else {
                            rx1Var9.h5 = false;
                            i = i4 - 1;
                        }
                        rx1Var9.g5 = i;
                        if (!rx1Var9.h5) {
                            i = -i;
                        }
                        rx1Var9.l(i4, 0, true, 0, true, i);
                        rx1Var9.vd();
                        break;
                    }
                } else {
                    rx1Var9.l((int) rx1Var9.w4, 0, true, 0, true, 0);
                    break;
                }
                break;
            case 12:
                this.b.Ia(false);
                break;
            case 13:
                this.b.I8();
                break;
            case 14:
                rx1 rx1Var10 = this.b;
                rx1Var10.showDialog(new w19((e) rx1Var10, 28, true));
                break;
            case 15:
                rx1 rx1Var11 = this.b;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", rx1Var11.a());
                rx1Var11.presentFragment(new ru1(bundle2));
                break;
            case 16:
                this.b.R8();
                break;
            case 17:
                this.b.Y9();
                break;
            case 18:
                this.b.Z9();
                break;
            case 19:
                this.b.Ba(false);
                break;
            case 20:
                rx1 rx1Var12 = this.b;
                SparseArray[] sparseArrayArr = rx1Var12.t6;
                for (int i5 = 1; i5 >= 0; i5--) {
                    if (vh7Var == null && sparseArrayArr[i5].size() != 0) {
                        vh7Var = (vh7) rx1Var12.L6[i5].get(sparseArrayArr[i5].keyAt(0));
                    }
                    sparseArrayArr[i5].clear();
                    rx1Var12.u6[i5].clear();
                    rx1Var12.v6[i5].clear();
                }
                rx1Var12.K7();
                if (vh7Var != null && ((i2 = vh7Var.k.id) > 0 || (i2 < 0 && rx1Var12.h != null))) {
                    rx1Var12.sc(vh7Var);
                }
                rx1Var12.zd(0, true);
                rx1Var12.Zd(false);
                rx1Var12.Md();
                break;
            case 21:
                this.b.T5(true);
                break;
            case 22:
                rx1 rx1Var13 = this.b;
                vh7 vh7Var2 = rx1Var13.A5;
                if (vh7Var2 != null) {
                    rx1Var13.ja(vh7Var2, false, false);
                    g31.t(rx1Var13.getParentActivity(), Uri.parse(rx1Var13.A5.T0), true, false, false, null, null, false, rx1Var13.getMessagesController().r4.R2.f, false, false);
                    break;
                }
                break;
            case 23:
                rx1 rx1Var14 = this.b;
                if (an.g(rx1Var14.A5.W0)) {
                    new x51(j41.a(rx1Var14.getParentActivity()), rx1Var14.Na).i(qo6.M0(2131743643, null)).j();
                    break;
                }
                break;
            case 24:
                rx1 rx1Var15 = this.b;
                if (an.g(rx1Var15.A5.X0)) {
                    new x51(j41.a(rx1Var15.getParentActivity()), rx1Var15.Na).i(qo6.M0(2131743643, null)).j();
                    break;
                }
                break;
            case 25:
                rx1 rx1Var16 = this.b;
                if (rx1Var16.q1 != null && rx1Var16.getParentActivity() != null) {
                    d01 h = de9.h(1, null, rx1Var16.q1.getContext(), false);
                    Activity parentActivity = rx1Var16.getParentActivity();
                    px1 px1Var = rx1Var16.Na;
                    final k79 k79Var = new k79(parentActivity, (byte) 11);
                    LinearLayout m = kl4.m(parentActivity, 1);
                    TextView textView = new TextView(parentActivity);
                    textView.setText(qo6.M0(2131744707, null));
                    textView.setTypeface(an.o());
                    int i6 = ord.A6;
                    qsd.X(textView, i6, px1Var);
                    textView.setTextSize(1, 20.0f);
                    pj6 pj6Var = new pj6(parentActivity, px1Var);
                    pj6Var.setText(an.M2(qo6.N0("SponsoredMessageInfo2Description1"), px1Var, null));
                    qsd.G(pj6Var, ord.Rc, px1Var);
                    qsd.X(pj6Var, i6, px1Var);
                    pj6Var.setTextSize(1, 14.0f);
                    pj6Var.setLineSpacing(an.M(2.0f), 1.0f);
                    pj6Var.setOnLinkPressListener(new oj6() { // from class: y8b
                        @Override // oj6
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b2;
                            k79 k79Var2 = k79Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(k79Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(k79Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(k79Var2);
                                    break;
                            }
                        }
                    });
                    pj6 pj6Var2 = new pj6(parentActivity, null);
                    pj6Var2.setText(an.M2(qo6.N0("SponsoredMessageInfo2Description2"), px1Var, null));
                    qsd.X(pj6Var2, i6, px1Var);
                    pj6Var2.setTextSize(1, 14.0f);
                    pj6Var2.setLineSpacing(an.M(2.0f), 1.0f);
                    pj6Var2.setOnLinkPressListener(new oj6() { // from class: y8b
                        @Override // oj6
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b3;
                            k79 k79Var2 = k79Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(k79Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(k79Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(k79Var2);
                                    break;
                            }
                        }
                    });
                    pj6 pj6Var3 = new pj6(parentActivity, null);
                    pj6Var3.setText(an.M2(qo6.N0("SponsoredMessageInfo2Description3"), px1Var, null));
                    qsd.X(pj6Var3, i6, px1Var);
                    pj6Var3.setTextSize(1, 14.0f);
                    pj6Var3.setLineSpacing(an.M(2.0f), 1.0f);
                    pj6Var3.setOnLinkPressListener(new oj6() { // from class: y8b
                        @Override // oj6
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b;
                            k79 k79Var2 = k79Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(k79Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(k79Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(k79Var2);
                                    break;
                            }
                        }
                    });
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    int i7 = ord.xi;
                    paint.setColor(ord.u0(i7, px1Var));
                    paint.setStrokeWidth(an.M(1.0f));
                    vz0 vz0Var = new vz0(parentActivity, paint);
                    vz0Var.setOnClickListener(new h6(parentActivity, (byte) 15));
                    vz0Var.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
                    vz0Var.setText(qo6.M0(2131744708, null));
                    qsd.X(vz0Var, i7, px1Var);
                    int i8 = ord.b5;
                    e4a e = grd.e(ord.u0(i8, px1Var), 4.0f);
                    msd M = qsd.M(i8);
                    msd e2 = qsd.e(i8);
                    vz0Var.setBackground(e);
                    qsd.j(vz0Var, e, M, e2, px1Var);
                    vz0Var.setTextSize(1, 14.0f);
                    vz0Var.setGravity(16);
                    pj6 pj6Var4 = new pj6(parentActivity, null);
                    pj6Var4.setText(an.M2(qo6.N0("SponsoredMessageInfo2Description4"), px1Var, null));
                    pj6Var4.setLineSpacing(an.M(2.0f), 1.0f);
                    qsd.X(pj6Var4, i6, px1Var);
                    pj6Var4.setTextSize(1, 14.0f);
                    textView.setPadding(an.M(22.0f), 0, an.M(22.0f), 0);
                    m.addView(textView);
                    pj6Var.setPadding(an.M(22.0f), 0, an.M(22.0f), 0);
                    m.addView(pj6Var, tzg.t(-1, -2, 0, 0, 18, 0, 0));
                    pj6Var2.setPadding(an.M(22.0f), 0, an.M(22.0f), 0);
                    m.addView(pj6Var2, tzg.t(-1, -2, 0, 0, 24, 0, 0));
                    pj6Var3.setPadding(an.M(22.0f), 0, an.M(22.0f), 0);
                    m.addView(pj6Var3, tzg.t(-1, -2, 0, 0, 24, 0, 0));
                    m.addView(vz0Var, tzg.t(-2, 34, 1, 22, 14, 22, 0));
                    pj6Var4.setPadding(an.M(22.0f), 0, an.M(22.0f), 0);
                    m.addView(pj6Var4, tzg.t(-1, -2, 0, 0, 14, 0, 0));
                    ScrollView scrollView = new ScrollView(k79Var.getContext());
                    scrollView.addView(m);
                    k79Var.addView(scrollView, tzg.d(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
                    h.Q = k79Var;
                    h.show();
                    break;
                }
                break;
            case 26:
                this.b.W8();
                break;
            case 27:
                rx1 rx1Var17 = this.b;
                vh7 vh7Var3 = rx1Var17.M5;
                if (vh7Var3 != null) {
                    rx1Var17.l(vh7Var3.i1(), 0, true, 0, true, 0);
                    break;
                }
                break;
            case 28:
                rx1 rx1Var18 = this.b;
                rx1Var18.Ma(rx1Var18.t8() ? "" : null);
                break;
            default:
                rx1 rx1Var19 = this.b;
                rx1Var19.o6();
                rx1Var19.R3.m(rx1Var19.q6, qo6.M0(2131752823, null), 18);
                break;
        }
    }
}
