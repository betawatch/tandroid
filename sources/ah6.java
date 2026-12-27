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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ah6 extends on9 {
    public final /* synthetic */ ih6 c;

    public ah6(ih6 ih6Var) {
        this.c = ih6Var;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        ih6 ih6Var = this.c;
        int i = ih6Var.b2;
        if ((i == 11 || i == 34) && !ih6Var.S1) {
            return false;
        }
        int i2 = qo9Var.f;
        return i2 == 1 || i2 == 4;
    }

    @Override // un9
    public final int b() {
        return this.c.e2;
    }

    @Override // un9
    public final int d(int i) {
        int i2;
        ih6 ih6Var = this.c;
        if (ih6Var.f2 == i) {
            return 0;
        }
        if (ih6Var.g2 == i) {
            return 2;
        }
        if (ih6Var.h2 == i) {
            return 3;
        }
        if (ih6Var.k2 == i) {
            return 5;
        }
        if (ih6Var.l2 == i) {
            return 6;
        }
        if (ih6Var.T1 == i) {
            return 7;
        }
        if (ih6Var.m2 == i) {
            return 8;
        }
        ArrayList arrayList = ih6Var.o2;
        if (arrayList != null && i >= (i2 = ih6Var.n2) && i <= arrayList.size() + i2) {
            return 9;
        }
        int i3 = ih6Var.b2;
        return (i3 == 5 || i3 == 11 || i3 == 34) ? 4 : 1;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        ih6 ih6Var = this.c;
        int i2 = ih6Var.b2;
        HashSet hashSet = ih6Var.s2;
        int i3 = qo9Var.f;
        View view = qo9Var.a;
        if (i3 == 1) {
            TLRPC.Chat chat = (TLRPC.Chat) ih6Var.c2.get(i - ih6Var.i2);
            nb nbVar = (nb) view;
            TLRPC.Chat currentChannel = nbVar.getCurrentChannel();
            nbVar.a(chat, false);
            nbVar.r.a(hashSet.contains(chat), currentChannel == chat);
            return;
        }
        if (i3 != 9) {
            if (i3 == 3) {
                mr5 mr5Var = (mr5) view;
                if (i2 != 11 && i2 != 34) {
                    if (i2 == 2) {
                        mr5Var.setText(oo6.M0(2131742137, null));
                        return;
                    } else {
                        mr5Var.setText(oo6.M0(2131748672, null));
                        return;
                    }
                }
                if (ih6Var.S1) {
                    mr5Var.setText(oo6.M0(2131752333, null));
                    return;
                } else if (ih6Var.v2.size() == 1) {
                    mr5Var.setText(oo6.M0(2131752330, null));
                    return;
                } else {
                    mr5Var.setText(oo6.M0(2131752329, null));
                    return;
                }
            }
            if (i3 == 4) {
                bp5 bp5Var = (bp5) view;
                if (i2 == 5) {
                    TLRPC.Chat chat2 = (TLRPC.Chat) ih6Var.t2.get(i - ih6Var.i2);
                    bp5Var.e(chat2, chat2.title, (String) ih6Var.u2.get(i - ih6Var.i2), ((float) i) != ((float) ih6Var.j2) - 1.0f);
                    bp5Var.c(hashSet.contains(chat2), false);
                    return;
                } else {
                    if (i2 == 11 || i2 == 34) {
                        TLRPC.User user = (TLRPC.User) ih6Var.v2.get(i - ih6Var.i2);
                        ArrayList arrayList = ih6Var.w2;
                        boolean z = arrayList != null && arrayList.contains(Long.valueOf(user.id));
                        TL_account.requirementToContactPremium requirementtocontactpremium = z ? new TL_account.requirementToContactPremium() : null;
                        bp5Var.V = true;
                        bp5Var.U = requirementtocontactpremium;
                        bp5Var.g();
                        bp5Var.e(user, a03.m(0, user.first_name, user.last_name), z ? oo6.M0(2131748768, null) : oo6.d0(ih6Var.a, user, null, null), ((float) i) != ((float) ih6Var.j2) - 1.0f);
                        bp5Var.c(hashSet.contains(user), false);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        int i4 = i - ih6Var.n2;
        ArrayList arrayList2 = ih6Var.o2;
        if (arrayList2 == null || i4 < 0 || i4 >= arrayList2.size()) {
            return;
        }
        dh6 dh6Var = (dh6) view;
        ch6 ch6Var = (ch6) ih6Var.o2.get(i4);
        dr0 dr0Var = dh6Var.c;
        ImageView imageView = dh6Var.a;
        j4b j4bVar = dh6Var.b;
        if (ch6Var instanceof bh6) {
            dh6Var.f = (bh6) ch6Var;
            dh6Var.e = null;
            imageView.setVisibility(8);
            j4bVar.setVisibility(8);
            dr0Var.setVisibility(0);
            j4b j4bVar2 = dh6Var.d;
            bh6 bh6Var = dh6Var.f;
            j4bVar2.l(oo6.G(bh6Var.g, bh6Var.h ? "BoostLevelUnlocks" : "BoostLevel", new Object[0]), false);
            return;
        }
        if (ch6Var != null) {
            dh6Var.f = null;
            dh6Var.e = ch6Var;
            imageView.setVisibility(0);
            imageView.setImageResource(dh6Var.e.a);
            j4bVar.setVisibility(0);
            ch6 ch6Var2 = dh6Var.e;
            if (ch6Var2.d != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(dh6Var.e.d);
                sb.append("_");
                int i5 = dh6Var.e.e;
                oo6.D0();
                sb.append(oo6.f1(oo6.D0().A.a(i5)));
                String N0 = oo6.N0(sb.toString());
                if (N0.startsWith("LOC_ERR")) {
                    N0 = oo6.N0(dh6Var.e.d + "_other");
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
                int indexOf = N0.indexOf("%d");
                if (indexOf >= 0) {
                    spannableStringBuilder = new SpannableStringBuilder(N0);
                    SpannableString spannableString = new SpannableString(uwb.j(new StringBuilder(), dh6Var.e.e, ""));
                    spannableString.setSpan(new wae(an.o()), 0, spannableString.length(), 33);
                    spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                }
                j4bVar.l(spannableStringBuilder, false);
            } else {
                String M0 = oo6.M0(ch6Var2.b, null);
                if (dh6Var.e.c != null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                    int indexOf2 = M0.indexOf("%s");
                    if (indexOf2 >= 0) {
                        spannableStringBuilder2 = new SpannableStringBuilder(M0);
                        SpannableString spannableString2 = new SpannableString(dh6Var.e.c);
                        spannableString2.setSpan(new wae(an.o()), 0, spannableString2.length(), 33);
                        spannableStringBuilder2.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                    }
                    j4bVar.l(spannableStringBuilder2, false);
                } else {
                    j4bVar.l(M0, false);
                }
            }
            dr0Var.setVisibility(8);
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        ViewGroup nbVar;
        View view;
        Context context = viewGroup.getContext();
        byte b = 8;
        final byte b2 = 0;
        ih6 ih6Var = this.c;
        switch (i) {
            case 1:
                nbVar = new nb(context, new zg6(this), true, 9);
                view = nbVar;
                break;
            case 2:
                int i2 = fqd.U6;
                View iuaVar = new iua(context, fqd.u0(i2, ih6Var.K0), 0);
                hrd.h(i2, ih6Var.K0, iuaVar);
                view = iuaVar;
                break;
            case 3:
                View mr5Var = new mr5(context);
                mr5Var.setPadding(0, 0, 0, an.M(8.0f));
                view = mr5Var;
                break;
            case 4:
                View bp5Var = new bp5(1, 0, ih6Var.K0, context, false, false);
                int i3 = ih6Var.v0;
                bp5Var.setPadding(i3, 0, i3, 0);
                view = bp5Var;
                break;
            case 5:
                ht4 ht4Var = new ht4(context, null);
                ht4Var.setViewType(ih6Var.b2 == 2 ? 22 : 21);
                ht4Var.setIsSingleCell(true);
                ht4Var.setIgnoreHeightCheck(true);
                ht4Var.setItemsCount(10);
                view = ht4Var;
                break;
            case 6:
                view = new fa2(ih6Var.getContext(), (byte) 11);
                break;
            case 7:
                final byte b3 = 2;
                nbVar = new FrameLayout(ih6Var.getContext());
                nbVar.setPadding(an.M(6.0f) + ih6Var.v0, 0, an.M(6.0f) + ih6Var.v0, 0);
                TextView textView = new TextView(context);
                if (ih6Var.K2 == null && xg2.N(ih6Var.a1())) {
                    ih6Var.K2 = new k46(this, (byte) 8);
                }
                textView.setPadding(an.M(18.0f), an.M(13.0f), an.M(ih6Var.K2 == null ? 18.0f : 50.0f), an.M(13.0f));
                textView.setTextSize(1, 16.0f);
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setSingleLine(true);
                nbVar.addView(textView, hyg.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                int M = an.M(8.0f);
                int i4 = fqd.Y6;
                int u0 = fqd.u0(i4, ih6Var.K0);
                int i5 = fqd.c6;
                int p = fr2.p(fqd.u0(i5, ih6Var.K0), 76);
                f3a h0 = fqd.h0(M, M, M, M, u0, p, p);
                drd M2 = hrd.M(i4);
                drd g = hrd.g(i5, 76);
                bqd bqdVar = ih6Var.K0;
                textView.setBackground(h0);
                hrd.j(textView, h0, M2, g, bqdVar);
                hrd.X(textView, fqd.A6, ih6Var.K0);
                textView.setOnClickListener(new View.OnClickListener(this) { // from class: yg6
                    public final /* synthetic */ ah6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b4 = b3;
                        ah6 ah6Var = this.b;
                        switch (b4) {
                            case 0:
                                ih6 ih6Var2 = ah6Var.c;
                                yp0.z0(ih6Var2.q1, ih6Var2.K0, ih6Var2.U1, null);
                                break;
                            case 1:
                                ih6 ih6Var3 = ah6Var.c;
                                an.g(ih6Var3.X0());
                                ih6Var3.dismiss();
                                break;
                            case 2:
                                an.g(ah6Var.c.X0());
                                break;
                            default:
                                ih6 ih6Var4 = ah6Var.c;
                                ih6Var4.K2.run();
                                ih6Var4.dismiss();
                                break;
                        }
                    }
                });
                if (ih6Var.K2 != null) {
                    ImageView imageView = new ImageView(ih6Var.getContext());
                    imageView.setImageResource(R.drawable.msg_stats);
                    hrd.s(imageView, fqd.d5, ih6Var.K0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
                    int M3 = an.M(20.0f);
                    int p2 = fr2.p(fqd.u0(i5, ih6Var.K0), 76);
                    f3a h02 = fqd.h0(M3, M3, M3, M3, 0, p2, p2);
                    drd g2 = hrd.g(i5, 76);
                    bqd bqdVar2 = ih6Var.K0;
                    imageView.setBackground(h02);
                    hrd.j(imageView, h02, null, g2, bqdVar2);
                    nbVar.addView(imageView, hyg.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                    final byte b4 = 3;
                    imageView.setOnClickListener(new View.OnClickListener(this) { // from class: yg6
                        public final /* synthetic */ ah6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b42 = b4;
                            ah6 ah6Var = this.b;
                            switch (b42) {
                                case 0:
                                    ih6 ih6Var2 = ah6Var.c;
                                    yp0.z0(ih6Var2.q1, ih6Var2.K0, ih6Var2.U1, null);
                                    break;
                                case 1:
                                    ih6 ih6Var3 = ah6Var.c;
                                    an.g(ih6Var3.X0());
                                    ih6Var3.dismiss();
                                    break;
                                case 2:
                                    an.g(ah6Var.c.X0());
                                    break;
                                default:
                                    ih6 ih6Var4 = ah6Var.c;
                                    ih6Var4.K2.run();
                                    ih6Var4.dismiss();
                                    break;
                            }
                        }
                    });
                }
                textView.setText(ih6Var.X0());
                textView.setGravity(17);
                view = nbVar;
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setPadding(an.M(6.0f) + ih6Var.v0, 0, an.M(6.0f) + ih6Var.v0, 0);
                linearLayout.setOrientation(1);
                wu6 wu6Var = new wu6(context);
                nj6 nj6Var = new nj6(context, null);
                SpannableStringBuilder X2 = an.X2(oo6.M0(ih6Var.e1() ? 2131753144 : 2131753145, null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oo6.M0(2131753143, null));
                spannableStringBuilder.setSpan(new t51(this, b), 0, spannableStringBuilder.length(), 33);
                SpannableString spannableString = new SpannableString(">");
                Drawable mutate = ih6Var.getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
                int i6 = fqd.Rc;
                mutate.setColorFilter(new PorterDuffColorFilter(i6, PorterDuff.Mode.SRC_IN));
                gr2 gr2Var = new gr2(0, mutate);
                gr2Var.a(i6);
                gr2Var.c(an.M(18.0f));
                gr2Var.I = an.M(11.0f);
                gr2Var.r = -an.M(5.0f);
                spannableString.setSpan(gr2Var, 0, spannableString.length(), 33);
                nj6Var.setText(TextUtils.concat(X2, " ", an.L2(spannableStringBuilder, spannableString, ">")));
                nj6Var.setTextSize(1, 14.0f);
                nj6Var.setLineSpacing(an.M(3.0f), 1.0f);
                bqd bqdVar3 = ih6Var.K0;
                if (bqdVar3 instanceof ta3) {
                    hrd.X(nj6Var, fqd.s6, bqdVar3);
                } else {
                    hrd.X(nj6Var, fqd.A6, bqdVar3);
                }
                nj6Var.setGravity(1);
                nj6Var.setOnClickListener(new View.OnClickListener(this) { // from class: yg6
                    public final /* synthetic */ ah6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b42 = b2;
                        ah6 ah6Var = this.b;
                        switch (b42) {
                            case 0:
                                ih6 ih6Var2 = ah6Var.c;
                                yp0.z0(ih6Var2.q1, ih6Var2.K0, ih6Var2.U1, null);
                                break;
                            case 1:
                                ih6 ih6Var3 = ah6Var.c;
                                an.g(ih6Var3.X0());
                                ih6Var3.dismiss();
                                break;
                            case 2:
                                an.g(ah6Var.c.X0());
                                break;
                            default:
                                ih6 ih6Var4 = ah6Var.c;
                                ih6Var4.K2.run();
                                ih6Var4.dismiss();
                                break;
                        }
                    }
                });
                wu6Var.setOnClickListener(new s75(nj6Var, (byte) 23));
                if (ih6Var.f1()) {
                    final byte b5 = 1;
                    y71 y71Var = new y71(ih6Var.K0, context, true);
                    y71Var.i(oo6.M0(2131751690, null), false, true);
                    y71Var.setOnClickListener(new View.OnClickListener(this) { // from class: yg6
                        public final /* synthetic */ ah6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b42 = b5;
                            ah6 ah6Var = this.b;
                            switch (b42) {
                                case 0:
                                    ih6 ih6Var2 = ah6Var.c;
                                    yp0.z0(ih6Var2.q1, ih6Var2.K0, ih6Var2.U1, null);
                                    break;
                                case 1:
                                    ih6 ih6Var3 = ah6Var.c;
                                    an.g(ih6Var3.X0());
                                    ih6Var3.dismiss();
                                    break;
                                case 2:
                                    an.g(ah6Var.c.X0());
                                    break;
                                default:
                                    ih6 ih6Var4 = ah6Var.c;
                                    ih6Var4.K2.run();
                                    ih6Var4.dismiss();
                                    break;
                            }
                        }
                    });
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.addView(ih6Var.A2, hyg.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                    linearLayout2.addView(y71Var, hyg.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                    linearLayout.addView(linearLayout2, hyg.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                } else {
                    linearLayout.addView(ih6Var.z2, hyg.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                }
                linearLayout.addView(wu6Var, hyg.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                linearLayout.addView(nj6Var, hyg.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                view = linearLayout;
                break;
            case 9:
                view = new dh6(ih6Var, context, ih6Var.K0);
                break;
            default:
                gh6 gh6Var = new gh6(ih6Var, context);
                ih6Var.X1 = gh6Var;
                view = gh6Var;
                break;
        }
        return cz6.h(view, view, -1, -2);
    }
}
