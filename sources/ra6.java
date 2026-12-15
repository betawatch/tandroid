// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ra6 extends zf9 {
    public final /* synthetic */ za6 c;

    public ra6(za6 za6Var) {
        this.c = za6Var;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        za6 za6Var = this.c;
        int i = za6Var.Y1;
        if ((i == 11 || i == 34) && !za6Var.P1) {
            return false;
        }
        int i2 = bh9Var.f;
        return i2 == 1 || i2 == 4;
    }

    @Override // fg9
    public final int b() {
        return this.c.b2;
    }

    @Override // fg9
    public final int d(int i) {
        int i2;
        za6 za6Var = this.c;
        if (za6Var.c2 == i) {
            return 0;
        }
        if (za6Var.d2 == i) {
            return 2;
        }
        if (za6Var.e2 == i) {
            return 3;
        }
        if (za6Var.h2 == i) {
            return 5;
        }
        if (za6Var.i2 == i) {
            return 6;
        }
        if (za6Var.Q1 == i) {
            return 7;
        }
        if (za6Var.j2 == i) {
            return 8;
        }
        ArrayList arrayList = za6Var.l2;
        if (arrayList != null && i >= (i2 = za6Var.k2) && i <= arrayList.size() + i2) {
            return 9;
        }
        int i3 = za6Var.Y1;
        return (i3 == 5 || i3 == 11 || i3 == 34) ? 4 : 1;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        za6 za6Var = this.c;
        int i2 = za6Var.Y1;
        HashSet hashSet = za6Var.p2;
        int i3 = bh9Var.f;
        View view = bh9Var.a;
        if (i3 == 1) {
            TLRPC.Chat chat = (TLRPC.Chat) za6Var.Z1.get(i - za6Var.f2);
            nb nbVar = (nb) view;
            TLRPC.Chat currentChannel = nbVar.getCurrentChannel();
            nbVar.a(chat, false);
            nbVar.r.a(hashSet.contains(chat), currentChannel == chat);
            return;
        }
        if (i3 != 9) {
            if (i3 == 3) {
                tl5 tl5Var = (tl5) view;
                if (i2 != 11 && i2 != 34) {
                    if (i2 == 2) {
                        tl5Var.setText(fi6.M0(2131742248, null));
                        return;
                    } else {
                        tl5Var.setText(fi6.M0(2131748751, null));
                        return;
                    }
                }
                if (za6Var.P1) {
                    tl5Var.setText(fi6.M0(2131752368, null));
                    return;
                } else if (za6Var.s2.size() == 1) {
                    tl5Var.setText(fi6.M0(2131752365, null));
                    return;
                } else {
                    tl5Var.setText(fi6.M0(2131752364, null));
                    return;
                }
            }
            if (i3 == 4) {
                hj5 hj5Var = (hj5) view;
                if (i2 == 5) {
                    TLRPC.Chat chat2 = (TLRPC.Chat) za6Var.q2.get(i - za6Var.f2);
                    hj5Var.e(chat2, chat2.title, (String) za6Var.r2.get(i - za6Var.f2), ((float) i) != ((float) za6Var.g2) - 1.0f);
                    hj5Var.c(hashSet.contains(chat2), false);
                    return;
                } else {
                    if (i2 == 11 || i2 == 34) {
                        TLRPC.User user = (TLRPC.User) za6Var.s2.get(i - za6Var.f2);
                        ArrayList arrayList = za6Var.t2;
                        boolean z = arrayList != null && arrayList.contains(Long.valueOf(user.id));
                        TL_account.requirementToContactPremium requirementtocontactpremium = z ? new TL_account.requirementToContactPremium() : null;
                        hj5Var.S = true;
                        hj5Var.R = requirementtocontactpremium;
                        hj5Var.g();
                        hj5Var.e(user, by2.m(0, user.first_name, user.last_name), z ? fi6.M0(2131748847, null) : fi6.d0(za6Var.a, user, null, null), ((float) i) != ((float) za6Var.g2) - 1.0f);
                        hj5Var.c(hashSet.contains(user), false);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        int i4 = i - za6Var.k2;
        ArrayList arrayList2 = za6Var.l2;
        if (arrayList2 == null || i4 < 0 || i4 >= arrayList2.size()) {
            return;
        }
        ua6 ua6Var = (ua6) view;
        ta6 ta6Var = (ta6) za6Var.l2.get(i4);
        sp0 sp0Var = ua6Var.c;
        ImageView imageView = ua6Var.a;
        sva svaVar = ua6Var.b;
        if (ta6Var instanceof sa6) {
            ua6Var.f = (sa6) ta6Var;
            ua6Var.e = null;
            imageView.setVisibility(8);
            svaVar.setVisibility(8);
            sp0Var.setVisibility(0);
            sva svaVar2 = ua6Var.d;
            sa6 sa6Var = ua6Var.f;
            svaVar2.l(fi6.G(sa6Var.g, sa6Var.h ? "BoostLevelUnlocks" : "BoostLevel", new Object[0]), false);
            return;
        }
        if (ta6Var != null) {
            ua6Var.f = null;
            ua6Var.e = ta6Var;
            imageView.setVisibility(0);
            imageView.setImageResource(ua6Var.e.a);
            svaVar.setVisibility(0);
            ta6 ta6Var2 = ua6Var.e;
            if (ta6Var2.d != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(ua6Var.e.d);
                sb.append("_");
                int i5 = ua6Var.e.e;
                fi6.D0();
                sb.append(fi6.f1(fi6.D0().A.a(i5)));
                String N0 = fi6.N0(sb.toString());
                if (N0.startsWith("LOC_ERR")) {
                    N0 = fi6.N0(ua6Var.e.d + "_other");
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
                int indexOf = N0.indexOf("%d");
                if (indexOf >= 0) {
                    spannableStringBuilder = new SpannableStringBuilder(N0);
                    SpannableString spannableString = new SpannableString(ms9.k(new StringBuilder(), ua6Var.e.e, ""));
                    spannableString.setSpan(new whc(bm.o()), 0, spannableString.length(), 33);
                    spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                }
                svaVar.l(spannableStringBuilder, false);
            } else {
                String M0 = fi6.M0(ta6Var2.b, null);
                if (ua6Var.e.c != null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                    int indexOf2 = M0.indexOf("%s");
                    if (indexOf2 >= 0) {
                        spannableStringBuilder2 = new SpannableStringBuilder(M0);
                        SpannableString spannableString2 = new SpannableString(ua6Var.e.c);
                        spannableString2.setSpan(new whc(bm.o()), 0, spannableString2.length(), 33);
                        spannableStringBuilder2.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                    }
                    svaVar.l(spannableStringBuilder2, false);
                } else {
                    svaVar.l(M0, false);
                }
            }
            sp0Var.setVisibility(8);
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        ViewGroup nbVar;
        View view;
        Context context = viewGroup.getContext();
        final byte b = 0;
        za6 za6Var = this.c;
        switch (i) {
            case 1:
                nbVar = new nb(context, new qa6(this), true, 9);
                view = nbVar;
                break;
            case 2:
                int i2 = vxb.U6;
                View wlaVar = new wla(context, vxb.u0(i2, za6Var.H0), 0);
                xyb.h(i2, za6Var.H0, wlaVar);
                view = wlaVar;
                break;
            case 3:
                View tl5Var = new tl5(context);
                tl5Var.setPadding(0, 0, 0, bm.M(8.0f));
                view = tl5Var;
                break;
            case 4:
                View hj5Var = new hj5(1, 0, za6Var.H0, context, false, false);
                int i3 = za6Var.s0;
                hj5Var.setPadding(i3, 0, i3, 0);
                view = hj5Var;
                break;
            case 5:
                oo4 oo4Var = new oo4(context, null);
                oo4Var.setViewType(za6Var.Y1 == 2 ? 22 : 21);
                oo4Var.setIsSingleCell(true);
                oo4Var.setIgnoreHeightCheck(true);
                oo4Var.setItemsCount(10);
                view = oo4Var;
                break;
            case 6:
                view = new n82(za6Var.getContext(), (byte) 11);
                break;
            case 7:
                nbVar = new FrameLayout(za6Var.getContext());
                nbVar.setPadding(bm.M(6.0f) + za6Var.s0, 0, bm.M(6.0f) + za6Var.s0, 0);
                TextView textView = new TextView(context);
                if (za6Var.H2 == null && bf2.N(za6Var.Z0())) {
                    za6Var.H2 = new d86(this, (byte) 2);
                }
                textView.setPadding(bm.M(18.0f), bm.M(13.0f), bm.M(za6Var.H2 == null ? 18.0f : 50.0f), bm.M(13.0f));
                textView.setTextSize(1, 16.0f);
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setSingleLine(true);
                nbVar.addView(textView, x2f.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                int M = bm.M(8.0f);
                int i4 = vxb.Y6;
                int u0 = vxb.u0(i4, za6Var.H0);
                int i5 = vxb.c6;
                int o = hp2.o(vxb.u0(i5, za6Var.H0), 76);
                tv9 g0 = vxb.g0(M, M, M, M, u0, o, o);
                tyb M2 = xyb.M(i4);
                tyb g = xyb.g(i5, 76);
                rxb rxbVar = za6Var.H0;
                textView.setBackground(g0);
                xyb.j(textView, g0, M2, g, rxbVar);
                xyb.X(textView, vxb.A6, za6Var.H0);
                final byte b2 = 2;
                textView.setOnClickListener(new View.OnClickListener(this) { // from class: pa6
                    public final /* synthetic */ ra6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b2;
                        ra6 ra6Var = this.b;
                        switch (b3) {
                            case 0:
                                za6 za6Var2 = ra6Var.c;
                                mo0.y0(za6Var2.n1, za6Var2.H0, za6Var2.R1, null);
                                break;
                            case 1:
                                za6 za6Var3 = ra6Var.c;
                                bm.g(za6Var3.W0());
                                za6Var3.dismiss();
                                break;
                            case 2:
                                bm.g(ra6Var.c.W0());
                                break;
                            default:
                                za6 za6Var4 = ra6Var.c;
                                za6Var4.H2.run();
                                za6Var4.dismiss();
                                break;
                        }
                    }
                });
                if (za6Var.H2 != null) {
                    ImageView imageView = new ImageView(za6Var.getContext());
                    imageView.setImageResource(R.drawable.msg_stats);
                    xyb.s(imageView, vxb.d5, za6Var.H0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                    int M3 = bm.M(20.0f);
                    int o2 = hp2.o(vxb.u0(i5, za6Var.H0), 76);
                    tv9 g02 = vxb.g0(M3, M3, M3, M3, 0, o2, o2);
                    tyb g2 = xyb.g(i5, 76);
                    rxb rxbVar2 = za6Var.H0;
                    imageView.setBackground(g02);
                    xyb.j(imageView, g02, null, g2, rxbVar2);
                    nbVar.addView(imageView, x2f.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                    final byte b3 = 3;
                    imageView.setOnClickListener(new View.OnClickListener(this) { // from class: pa6
                        public final /* synthetic */ ra6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b32 = b3;
                            ra6 ra6Var = this.b;
                            switch (b32) {
                                case 0:
                                    za6 za6Var2 = ra6Var.c;
                                    mo0.y0(za6Var2.n1, za6Var2.H0, za6Var2.R1, null);
                                    break;
                                case 1:
                                    za6 za6Var3 = ra6Var.c;
                                    bm.g(za6Var3.W0());
                                    za6Var3.dismiss();
                                    break;
                                case 2:
                                    bm.g(ra6Var.c.W0());
                                    break;
                                default:
                                    za6 za6Var4 = ra6Var.c;
                                    za6Var4.H2.run();
                                    za6Var4.dismiss();
                                    break;
                            }
                        }
                    });
                }
                textView.setText(za6Var.W0());
                textView.setGravity(17);
                view = nbVar;
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setPadding(bm.M(6.0f) + za6Var.s0, 0, bm.M(6.0f) + za6Var.s0, 0);
                linearLayout.setOrientation(1);
                jo6 jo6Var = new jo6(context);
                dd6 dd6Var = new dd6(context, null);
                SpannableStringBuilder V2 = bm.V2(fi6.M0(za6Var.d1() ? 2131753176 : 2131753177, null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fi6.M0(2131753175, null));
                spannableStringBuilder.setSpan(new j41(this, (byte) 8), 0, spannableStringBuilder.length(), 33);
                SpannableString spannableString = new SpannableString(">");
                Drawable mutate = za6Var.getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
                int i6 = vxb.Rc;
                mutate.setColorFilter(new PorterDuffColorFilter(i6, PorterDuff.Mode.SRC_IN));
                ip2 ip2Var = new ip2(0, mutate);
                ip2Var.a(i6);
                ip2Var.c(bm.M(18.0f));
                ip2Var.F = bm.M(11.0f);
                ip2Var.r = -bm.M(5.0f);
                spannableString.setSpan(ip2Var, 0, spannableString.length(), 33);
                dd6Var.setText(TextUtils.concat(V2, " ", bm.J2(spannableStringBuilder, spannableString, ">")));
                dd6Var.setTextSize(1, 14.0f);
                dd6Var.setLineSpacing(bm.M(3.0f), 1.0f);
                rxb rxbVar3 = za6Var.H0;
                if (rxbVar3 instanceof s83) {
                    xyb.X(dd6Var, vxb.s6, rxbVar3);
                } else {
                    xyb.X(dd6Var, vxb.A6, rxbVar3);
                }
                dd6Var.setGravity(1);
                dd6Var.setOnClickListener(new View.OnClickListener(this) { // from class: pa6
                    public final /* synthetic */ ra6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b32 = b;
                        ra6 ra6Var = this.b;
                        switch (b32) {
                            case 0:
                                za6 za6Var2 = ra6Var.c;
                                mo0.y0(za6Var2.n1, za6Var2.H0, za6Var2.R1, null);
                                break;
                            case 1:
                                za6 za6Var3 = ra6Var.c;
                                bm.g(za6Var3.W0());
                                za6Var3.dismiss();
                                break;
                            case 2:
                                bm.g(ra6Var.c.W0());
                                break;
                            default:
                                za6 za6Var4 = ra6Var.c;
                                za6Var4.H2.run();
                                za6Var4.dismiss();
                                break;
                        }
                    }
                });
                jo6Var.setOnClickListener(new og5(dd6Var, (byte) 20));
                if (za6Var.e1()) {
                    final byte b4 = 1;
                    o61 o61Var = new o61(za6Var.H0, context, true);
                    o61Var.i(fi6.M0(2131751726, null), false, true);
                    o61Var.setOnClickListener(new View.OnClickListener(this) { // from class: pa6
                        public final /* synthetic */ ra6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b32 = b4;
                            ra6 ra6Var = this.b;
                            switch (b32) {
                                case 0:
                                    za6 za6Var2 = ra6Var.c;
                                    mo0.y0(za6Var2.n1, za6Var2.H0, za6Var2.R1, null);
                                    break;
                                case 1:
                                    za6 za6Var3 = ra6Var.c;
                                    bm.g(za6Var3.W0());
                                    za6Var3.dismiss();
                                    break;
                                case 2:
                                    bm.g(ra6Var.c.W0());
                                    break;
                                default:
                                    za6 za6Var4 = ra6Var.c;
                                    za6Var4.H2.run();
                                    za6Var4.dismiss();
                                    break;
                            }
                        }
                    });
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.addView(za6Var.x2, x2f.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                    linearLayout2.addView(o61Var, x2f.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                    linearLayout.addView(linearLayout2, x2f.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                } else {
                    linearLayout.addView(za6Var.w2, x2f.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                }
                linearLayout.addView(jo6Var, x2f.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                linearLayout.addView(dd6Var, x2f.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                view = linearLayout;
                break;
            case 9:
                view = new ua6(za6Var, context, za6Var.H0);
                break;
            default:
                xa6 xa6Var = new xa6(za6Var, context);
                za6Var.U1 = xa6Var;
                view = xa6Var;
                break;
        }
        return a37.h(view, view, -1, -2);
    }
}
