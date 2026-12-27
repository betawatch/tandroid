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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class go1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;

    public /* synthetic */ go1(qx1 qx1Var, byte b) {
        this.a = b;
        this.b = qx1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        int i;
        int i2;
        final byte b = 2;
        hh7 hh7Var = null;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (this.a) {
            case 0:
                qx1 qx1Var = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", qx1Var.r);
                qx1Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 1:
                qx1 qx1Var2 = this.b;
                ih6.j1(qx1Var2, qx1Var2.W1, qx1Var2.X1, qx1Var2.q6, false);
                break;
            case 2:
                qx1 qx1Var3 = this.b;
                if (qx1Var3.d4 != null) {
                    qx1Var3.Cc(!qx1Var3.Pd.f);
                    break;
                }
                break;
            case 3:
                this.b.Wb(!r0.H0.R);
                break;
            case 4:
                qx1 qx1Var4 = this.b;
                vt1 vt1Var = qx1Var4.b2;
                if (vt1Var != null) {
                    vt1Var.setReversed(true);
                    qx1Var4.b2.getAdapter().o0 = true;
                    qx1Var4.F5();
                }
                qx1Var4.l3.setVisibility(8);
                qx1Var4.m3.setVisibility(8);
                qx1Var4.G3 = true;
                qx1Var4.H3 = null;
                qx1Var4.I3 = null;
                qx1Var4.o0.setSearchFieldHint(oo6.M0(2131745319, null));
                qx1Var4.o0.setSearchFieldCaption(oo6.M0(2131745328, null));
                an.J3(qx1Var4.o0.getSearchField());
                qx1Var4.o0.o();
                break;
            case 5:
                qx1 qx1Var5 = this.b;
                if (qx1Var5.getParentActivity() != null) {
                    t7 t7Var = qx1Var5.o0;
                    if (t7Var != null) {
                        an.x1(t7Var.getSearchField());
                    }
                    qx1Var5.showDialog((d01) dl.o(qx1Var5.getParentActivity(), new xu1(qx1Var5), qx1Var5.Na).b);
                    break;
                }
                break;
            case 6:
                this.b.finishPreviewFragment();
                break;
            case 7:
                qx1 qx1Var6 = this.b;
                dl.g0(qx1Var6, qx1Var6.q6, qx1Var6.f, qx1Var6.e, qx1Var6.h, qx1Var6.g2.getTag(R.id.object_tag) != null, qx1Var6.y8, new wp1(qx1Var6, b), qx1Var6.Na);
                break;
            case 8:
                this.b.J8();
                break;
            case 9:
                qx1 qx1Var7 = this.b;
                if (qx1Var7.v4 != null) {
                    h1e h1eVar = qx1Var7.getMessagesController().m4;
                    long j = qx1Var7.e.id;
                    TLRPC.TL_forumTopic tL_forumTopic = qx1Var7.v4;
                    int i3 = tL_forumTopic.id;
                    z = false;
                    tL_forumTopic.closed = false;
                    h1eVar.A(i3, j, false);
                } else {
                    z = false;
                }
                qx1Var7.Td();
                qx1Var7.fd(z);
                qx1Var7.Sd(true);
                break;
            case 10:
                qx1 qx1Var8 = this.b;
                long j2 = qx1Var8.q6;
                if (qx1Var8.h != null) {
                    j2 = qx1Var8.f.id;
                }
                qx1Var8.id = false;
                qx1Var8.getMessagesController().j2(j2, qx1Var8.f, qx1Var8.e);
                qx1Var8.Sd(true);
                qx1Var8.pd(true);
                break;
            case 11:
                qx1 qx1Var9 = this.b;
                qx1Var9.W4 = true;
                if (!qx1Var9.u8() || qx1Var9.B4) {
                    int i4 = qx1Var9.e5;
                    if (i4 != 0) {
                        if (qx1Var9.a5.isEmpty()) {
                            i = 0;
                        } else if (i4 == ((Integer) w50.g(1, qx1Var9.a5)).intValue()) {
                            i = ((Integer) qx1Var9.a5.get(0)).intValue() + 1;
                            qx1Var9.h5 = true;
                        } else {
                            qx1Var9.h5 = false;
                            i = i4 - 1;
                        }
                        qx1Var9.g5 = i;
                        if (!qx1Var9.h5) {
                            i = -i;
                        }
                        qx1Var9.l(i4, 0, true, 0, true, i);
                        qx1Var9.vd();
                        break;
                    }
                } else {
                    qx1Var9.l((int) qx1Var9.w4, 0, true, 0, true, 0);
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
                qx1 qx1Var10 = this.b;
                qx1Var10.showDialog(new w09((e) qx1Var10, 28, true));
                break;
            case 15:
                qx1 qx1Var11 = this.b;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", qx1Var11.a());
                qx1Var11.presentFragment(new qu1(bundle2));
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
                qx1 qx1Var12 = this.b;
                SparseArray[] sparseArrayArr = qx1Var12.t6;
                for (int i5 = 1; i5 >= 0; i5--) {
                    if (hh7Var == null && sparseArrayArr[i5].size() != 0) {
                        hh7Var = (hh7) qx1Var12.L6[i5].get(sparseArrayArr[i5].keyAt(0));
                    }
                    sparseArrayArr[i5].clear();
                    qx1Var12.u6[i5].clear();
                    qx1Var12.v6[i5].clear();
                }
                qx1Var12.K7();
                if (hh7Var != null && ((i2 = hh7Var.k.id) > 0 || (i2 < 0 && qx1Var12.h != null))) {
                    qx1Var12.sc(hh7Var);
                }
                qx1Var12.zd(0, true);
                qx1Var12.Zd(false);
                qx1Var12.Md();
                break;
            case 21:
                this.b.T5(true);
                break;
            case 22:
                qx1 qx1Var13 = this.b;
                hh7 hh7Var2 = qx1Var13.A5;
                if (hh7Var2 != null) {
                    qx1Var13.ja(hh7Var2, false, false);
                    f31.t(qx1Var13.getParentActivity(), Uri.parse(qx1Var13.A5.T0), true, false, false, null, null, false, qx1Var13.getMessagesController().r4.Q2.f, false, false);
                    break;
                }
                break;
            case 23:
                qx1 qx1Var14 = this.b;
                if (an.g(qx1Var14.A5.W0)) {
                    new w51(i41.a(qx1Var14.getParentActivity()), qx1Var14.Na).i(oo6.M0(2131743643, null)).j();
                    break;
                }
                break;
            case 24:
                qx1 qx1Var15 = this.b;
                if (an.g(qx1Var15.A5.X0)) {
                    new w51(i41.a(qx1Var15.getParentActivity()), qx1Var15.Na).i(oo6.M0(2131743643, null)).j();
                    break;
                }
                break;
            case 25:
                qx1 qx1Var16 = this.b;
                if (qx1Var16.q1 != null && qx1Var16.getParentActivity() != null) {
                    d01 h = dd9.h(1, null, qx1Var16.q1.getContext(), false);
                    Activity parentActivity = qx1Var16.getParentActivity();
                    ox1 ox1Var = qx1Var16.Na;
                    final l69 l69Var = new l69(parentActivity, (byte) 11);
                    LinearLayout m = jl4.m(parentActivity, 1);
                    TextView textView = new TextView(parentActivity);
                    textView.setText(oo6.M0(2131744707, null));
                    textView.setTypeface(an.o());
                    int i6 = fqd.A6;
                    hrd.X(textView, i6, ox1Var);
                    textView.setTextSize(1, 20.0f);
                    nj6 nj6Var = new nj6(parentActivity, ox1Var);
                    nj6Var.setText(an.M2(oo6.N0("SponsoredMessageInfo2Description1"), ox1Var, null));
                    hrd.G(nj6Var, fqd.Rc, ox1Var);
                    hrd.X(nj6Var, i6, ox1Var);
                    nj6Var.setTextSize(1, 14.0f);
                    nj6Var.setLineSpacing(an.M(2.0f), 1.0f);
                    nj6Var.setOnLinkPressListener(new mj6() { // from class: z7b
                        @Override // mj6
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b2;
                            l69 l69Var2 = l69Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(l69Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(l69Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(l69Var2);
                                    break;
                            }
                        }
                    });
                    nj6 nj6Var2 = new nj6(parentActivity, null);
                    nj6Var2.setText(an.M2(oo6.N0("SponsoredMessageInfo2Description2"), ox1Var, null));
                    hrd.X(nj6Var2, i6, ox1Var);
                    nj6Var2.setTextSize(1, 14.0f);
                    nj6Var2.setLineSpacing(an.M(2.0f), 1.0f);
                    nj6Var2.setOnLinkPressListener(new mj6() { // from class: z7b
                        @Override // mj6
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b3;
                            l69 l69Var2 = l69Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(l69Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(l69Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(l69Var2);
                                    break;
                            }
                        }
                    });
                    nj6 nj6Var3 = new nj6(parentActivity, null);
                    nj6Var3.setText(an.M2(oo6.N0("SponsoredMessageInfo2Description3"), ox1Var, null));
                    hrd.X(nj6Var3, i6, ox1Var);
                    nj6Var3.setTextSize(1, 14.0f);
                    nj6Var3.setLineSpacing(an.M(2.0f), 1.0f);
                    nj6Var3.setOnLinkPressListener(new mj6() { // from class: z7b
                        @Override // mj6
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b;
                            l69 l69Var2 = l69Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(l69Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(l69Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(l69Var2);
                                    break;
                            }
                        }
                    });
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    int i7 = fqd.xi;
                    paint.setColor(fqd.u0(i7, ox1Var));
                    paint.setStrokeWidth(an.M(1.0f));
                    vz0 vz0Var = new vz0(parentActivity, paint);
                    vz0Var.setOnClickListener(new h6(parentActivity, (byte) 15));
                    vz0Var.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
                    vz0Var.setText(oo6.M0(2131744708, null));
                    hrd.X(vz0Var, i7, ox1Var);
                    int i8 = fqd.b5;
                    f3a e = xpd.e(fqd.u0(i8, ox1Var), 4.0f);
                    drd M = hrd.M(i8);
                    drd e2 = hrd.e(i8);
                    vz0Var.setBackground(e);
                    hrd.j(vz0Var, e, M, e2, ox1Var);
                    vz0Var.setTextSize(1, 14.0f);
                    vz0Var.setGravity(16);
                    nj6 nj6Var4 = new nj6(parentActivity, null);
                    nj6Var4.setText(an.M2(oo6.N0("SponsoredMessageInfo2Description4"), ox1Var, null));
                    nj6Var4.setLineSpacing(an.M(2.0f), 1.0f);
                    hrd.X(nj6Var4, i6, ox1Var);
                    nj6Var4.setTextSize(1, 14.0f);
                    textView.setPadding(an.M(22.0f), 0, an.M(22.0f), 0);
                    m.addView(textView);
                    nj6Var.setPadding(an.M(22.0f), 0, an.M(22.0f), 0);
                    m.addView(nj6Var, hyg.t(-1, -2, 0, 0, 18, 0, 0));
                    nj6Var2.setPadding(an.M(22.0f), 0, an.M(22.0f), 0);
                    m.addView(nj6Var2, hyg.t(-1, -2, 0, 0, 24, 0, 0));
                    nj6Var3.setPadding(an.M(22.0f), 0, an.M(22.0f), 0);
                    m.addView(nj6Var3, hyg.t(-1, -2, 0, 0, 24, 0, 0));
                    m.addView(vz0Var, hyg.t(-2, 34, 1, 22, 14, 22, 0));
                    nj6Var4.setPadding(an.M(22.0f), 0, an.M(22.0f), 0);
                    m.addView(nj6Var4, hyg.t(-1, -2, 0, 0, 14, 0, 0));
                    ScrollView scrollView = new ScrollView(l69Var.getContext());
                    scrollView.addView(m);
                    l69Var.addView(scrollView, hyg.d(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
                    h.Q = l69Var;
                    h.show();
                    break;
                }
                break;
            case 26:
                this.b.W8();
                break;
            case 27:
                qx1 qx1Var17 = this.b;
                hh7 hh7Var3 = qx1Var17.M5;
                if (hh7Var3 != null) {
                    qx1Var17.l(hh7Var3.i1(), 0, true, 0, true, 0);
                    break;
                }
                break;
            case 28:
                qx1 qx1Var18 = this.b;
                qx1Var18.Ma(qx1Var18.t8() ? "" : null);
                break;
            default:
                qx1 qx1Var19 = this.b;
                qx1Var19.o6();
                qx1Var19.R3.m(qx1Var19.q6, oo6.M0(2131752823, null), 18);
                break;
        }
    }
}
