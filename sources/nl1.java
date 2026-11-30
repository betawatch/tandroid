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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nl1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;

    public /* synthetic */ nl1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        int i;
        int i2;
        final byte b = 2;
        y57 y57Var = null;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (this.a) {
            case 0:
                cv1 cv1Var = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", cv1Var.r);
                cv1Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 1:
                cv1 cv1Var2 = this.b;
                o56.o1(cv1Var2, cv1Var2.S1, cv1Var2.T1, cv1Var2.l6, false);
                break;
            case 2:
                cv1 cv1Var3 = this.b;
                if (cv1Var3.Z3 != null) {
                    cv1Var3.mc(!cv1Var3.vd.f);
                    break;
                }
                break;
            case 3:
                this.b.Ib(!r0.D0.O);
                break;
            case 4:
                cv1 cv1Var4 = this.b;
                hr1 hr1Var = cv1Var4.X1;
                if (hr1Var != null) {
                    hr1Var.setReversed(true);
                    cv1Var4.X1.getAdapter().l0 = true;
                    cv1Var4.x5();
                }
                cv1Var4.h3.setVisibility(8);
                cv1Var4.i3.setVisibility(8);
                cv1Var4.C3 = true;
                cv1Var4.D3 = null;
                cv1Var4.E3 = null;
                cv1Var4.k0.setSearchFieldHint(sc6.M0(2131745477, null));
                cv1Var4.k0.setSearchFieldCaption(sc6.M0(2131745486, null));
                gl.F3(cv1Var4.k0.getSearchField());
                cv1Var4.k0.o();
                break;
            case 5:
                cv1 cv1Var5 = this.b;
                if (cv1Var5.getParentActivity() != null) {
                    r7 r7Var = cv1Var5.k0;
                    if (r7Var != null) {
                        gl.u1(r7Var.getSearchField());
                    }
                    cv1Var5.showDialog((nx0) ij.o(cv1Var5.getParentActivity(), new ks1(cv1Var5), cv1Var5.Ca).b);
                    break;
                }
                break;
            case 6:
                this.b.finishPreviewFragment();
                break;
            case 7:
                cv1 cv1Var6 = this.b;
                ij.g0(cv1Var6, cv1Var6.l6, cv1Var6.f, cv1Var6.e, cv1Var6.h, cv1Var6.c2.getTag(R.id.object_tag) != null, cv1Var6.r8, new en1(cv1Var6, b), cv1Var6.Ca);
                break;
            case 8:
                this.b.y8();
                break;
            case 9:
                cv1 cv1Var7 = this.b;
                if (cv1Var7.r4 != null) {
                    h1c h1cVar = cv1Var7.getMessagesController().h4;
                    long j = cv1Var7.e.id;
                    TLRPC.TL_forumTopic tL_forumTopic = cv1Var7.r4;
                    int i3 = tL_forumTopic.id;
                    z = false;
                    tL_forumTopic.closed = false;
                    h1cVar.z(i3, j, false);
                } else {
                    z = false;
                }
                cv1Var7.zd();
                cv1Var7.Oc(z);
                cv1Var7.yd(true);
                break;
            case 10:
                cv1 cv1Var8 = this.b;
                long j2 = cv1Var8.l6;
                if (cv1Var8.h != null) {
                    j2 = cv1Var8.f.id;
                }
                cv1Var8.Oc = false;
                cv1Var8.getMessagesController().f2(j2, cv1Var8.f, cv1Var8.e);
                cv1Var8.yd(true);
                cv1Var8.Vc(true);
                break;
            case 11:
                cv1 cv1Var9 = this.b;
                cv1Var9.R4 = true;
                if (!cv1Var9.j8() || cv1Var9.x4) {
                    int i4 = cv1Var9.Z4;
                    if (i4 != 0) {
                        if (cv1Var9.V4.isEmpty()) {
                            i = 0;
                        } else if (i4 == ((Integer) b00.g(1, cv1Var9.V4)).intValue()) {
                            i = ((Integer) cv1Var9.V4.get(0)).intValue() + 1;
                            cv1Var9.c5 = true;
                        } else {
                            cv1Var9.c5 = false;
                            i = i4 - 1;
                        }
                        cv1Var9.b5 = i;
                        if (!cv1Var9.c5) {
                            i = -i;
                        }
                        cv1Var9.I(i4, 0, 0, i, true, true);
                        cv1Var9.bd();
                        break;
                    }
                } else {
                    cv1Var9.I((int) cv1Var9.s4, 0, 0, 0, true, true);
                    break;
                }
                break;
            case 12:
                this.b.xa(false);
                break;
            case 13:
                this.b.x8();
                break;
            case 14:
                cv1 cv1Var10 = this.b;
                cv1Var10.showDialog(new an8((e) cv1Var10, 28, true));
                break;
            case 15:
                this.b.G8();
                break;
            case 16:
                cv1 cv1Var11 = this.b;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", cv1Var11.a());
                cv1Var11.presentFragment(new ds1(bundle2));
                break;
            case 17:
                this.b.N9();
                break;
            case 18:
                this.b.O9();
                break;
            case 19:
                this.b.qa(false);
                break;
            case 20:
                cv1 cv1Var12 = this.b;
                SparseArray[] sparseArrayArr = cv1Var12.o6;
                for (int i5 = 1; i5 >= 0; i5--) {
                    if (y57Var == null && sparseArrayArr[i5].size() != 0) {
                        y57Var = (y57) cv1Var12.G6[i5].get(sparseArrayArr[i5].keyAt(0));
                    }
                    sparseArrayArr[i5].clear();
                    cv1Var12.p6[i5].clear();
                    cv1Var12.q6[i5].clear();
                }
                cv1Var12.B7();
                if (y57Var != null && ((i2 = y57Var.k.id) > 0 || (i2 < 0 && cv1Var12.h != null))) {
                    cv1Var12.cc(y57Var);
                }
                cv1Var12.fd(0, true);
                cv1Var12.Fd(false);
                cv1Var12.sd();
                break;
            case 21:
                this.b.L5(true);
                break;
            case 22:
                cv1 cv1Var13 = this.b;
                y57 y57Var2 = cv1Var13.v5;
                if (y57Var2 != null) {
                    cv1Var13.Y9(y57Var2, false, false);
                    n01.t(cv1Var13.getParentActivity(), Uri.parse(cv1Var13.v5.T0), true, false, false, null, null, false, cv1Var13.getMessagesController().l4.I2.f, false, false);
                    break;
                }
                break;
            case 23:
                this.b.L8();
                break;
            case 24:
                cv1 cv1Var14 = this.b;
                if (gl.g(cv1Var14.v5.W0)) {
                    new e31(p11.a(cv1Var14.getParentActivity()), cv1Var14.Ca).i(sc6.M0(2131743839, null)).j();
                    break;
                }
                break;
            case 25:
                cv1 cv1Var15 = this.b;
                if (gl.g(cv1Var15.v5.X0)) {
                    new e31(p11.a(cv1Var15.getParentActivity()), cv1Var15.Ca).i(sc6.M0(2131743839, null)).j();
                    break;
                }
                break;
            case 26:
                cv1 cv1Var16 = this.b;
                if (cv1Var16.m1 != null && cv1Var16.getParentActivity() != null) {
                    nx0 h = ck9.h(1, null, cv1Var16.m1.getContext(), false);
                    Activity parentActivity = cv1Var16.getParentActivity();
                    av1 av1Var = cv1Var16.Ca;
                    final ot8 ot8Var = new ot8(parentActivity, (byte) 11);
                    LinearLayout m = ks2.m(parentActivity, 1);
                    TextView textView = new TextView(parentActivity);
                    textView.setText(sc6.M0(2131744903, null));
                    textView.setTypeface(gl.o());
                    int i6 = pqb.G6;
                    nrb.X(textView, i6, av1Var);
                    textView.setTextSize(1, 20.0f);
                    s76 s76Var = new s76(parentActivity, av1Var);
                    s76Var.setText(gl.I2(sc6.N0("SponsoredMessageInfo2Description1"), av1Var, null));
                    nrb.G(s76Var, pqb.Xc, av1Var);
                    nrb.X(s76Var, i6, av1Var);
                    s76Var.setTextSize(1, 14.0f);
                    s76Var.setLineSpacing(gl.M(2.0f), 1.0f);
                    s76Var.setOnLinkPressListener(new r76() { // from class: gsa
                        @Override // r76
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b2;
                            ot8 ot8Var2 = ot8Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(ot8Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(ot8Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(ot8Var2);
                                    break;
                            }
                        }
                    });
                    s76 s76Var2 = new s76(parentActivity, null);
                    s76Var2.setText(gl.I2(sc6.N0("SponsoredMessageInfo2Description2"), av1Var, null));
                    nrb.X(s76Var2, i6, av1Var);
                    s76Var2.setTextSize(1, 14.0f);
                    s76Var2.setLineSpacing(gl.M(2.0f), 1.0f);
                    s76Var2.setOnLinkPressListener(new r76() { // from class: gsa
                        @Override // r76
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b3;
                            ot8 ot8Var2 = ot8Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(ot8Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(ot8Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(ot8Var2);
                                    break;
                            }
                        }
                    });
                    s76 s76Var3 = new s76(parentActivity, null);
                    s76Var3.setText(gl.I2(sc6.N0("SponsoredMessageInfo2Description3"), av1Var, null));
                    nrb.X(s76Var3, i6, av1Var);
                    s76Var3.setTextSize(1, 14.0f);
                    s76Var3.setLineSpacing(gl.M(2.0f), 1.0f);
                    s76Var3.setOnLinkPressListener(new r76() { // from class: gsa
                        @Override // r76
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b;
                            ot8 ot8Var2 = ot8Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(ot8Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(ot8Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(ot8Var2);
                                    break;
                            }
                        }
                    });
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    int i7 = pqb.Fi;
                    paint.setColor(pqb.v0(i7, av1Var));
                    paint.setStrokeWidth(gl.M(1.0f));
                    fx0 fx0Var = new fx0(parentActivity, paint);
                    fx0Var.setOnClickListener(new g6(parentActivity, (byte) 15));
                    fx0Var.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
                    fx0Var.setText(sc6.M0(2131744904, null));
                    nrb.X(fx0Var, i7, av1Var);
                    int i8 = pqb.h5;
                    hf0 e = gqb.e(pqb.v0(i8, av1Var), 4.0f);
                    jrb M = nrb.M(i8);
                    jrb e2 = nrb.e(i8);
                    fx0Var.setBackground(e);
                    nrb.j(fx0Var, e, M, e2, av1Var);
                    fx0Var.setTextSize(1, 14.0f);
                    fx0Var.setGravity(16);
                    s76 s76Var4 = new s76(parentActivity, null);
                    s76Var4.setText(gl.I2(sc6.N0("SponsoredMessageInfo2Description4"), av1Var, null));
                    s76Var4.setLineSpacing(gl.M(2.0f), 1.0f);
                    nrb.X(s76Var4, i6, av1Var);
                    s76Var4.setTextSize(1, 14.0f);
                    textView.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
                    m.addView(textView);
                    s76Var.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
                    m.addView(s76Var, que.t(-1, -2, 0, 0, 18, 0, 0));
                    s76Var2.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
                    m.addView(s76Var2, que.t(-1, -2, 0, 0, 24, 0, 0));
                    s76Var3.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
                    m.addView(s76Var3, que.t(-1, -2, 0, 0, 24, 0, 0));
                    m.addView(fx0Var, que.t(-2, 34, 1, 22, 14, 22, 0));
                    s76Var4.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
                    m.addView(s76Var4, que.t(-1, -2, 0, 0, 14, 0, 0));
                    ScrollView scrollView = new ScrollView(ot8Var.getContext());
                    scrollView.addView(m);
                    ot8Var.addView(scrollView, que.d(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
                    h.O = ot8Var;
                    h.show();
                    break;
                }
                break;
            case 27:
                cv1 cv1Var17 = this.b;
                y57 y57Var3 = cv1Var17.H5;
                if (y57Var3 != null) {
                    cv1Var17.I(y57Var3.e1(), 0, 0, 0, true, true);
                    break;
                }
                break;
            case 28:
                cv1 cv1Var18 = this.b;
                cv1Var18.Ba(cv1Var18.i8() ? "" : null);
                break;
            default:
                cv1 cv1Var19 = this.b;
                cv1Var19.h6();
                cv1Var19.N3.m(cv1Var19.l6, sc6.M0(2131752853, null), 18);
                break;
        }
    }
}
