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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class hh6 extends tn9 {
    public final /* synthetic */ ph6 c;

    public hh6(ph6 ph6Var) {
        this.c = ph6Var;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        ph6 ph6Var = this.c;
        int i = ph6Var.b2;
        if ((i == 11 || i == 34) && !ph6Var.S1) {
            return false;
        }
        int i2 = vo9Var.f;
        return i2 == 1 || i2 == 4;
    }

    @Override // zn9
    public final int b() {
        return this.c.e2;
    }

    @Override // zn9
    public final int d(int i) {
        int i2;
        ph6 ph6Var = this.c;
        if (ph6Var.f2 == i) {
            return 0;
        }
        if (ph6Var.g2 == i) {
            return 2;
        }
        if (ph6Var.h2 == i) {
            return 3;
        }
        if (ph6Var.k2 == i) {
            return 5;
        }
        if (ph6Var.l2 == i) {
            return 6;
        }
        if (ph6Var.T1 == i) {
            return 7;
        }
        if (ph6Var.m2 == i) {
            return 8;
        }
        ArrayList arrayList = ph6Var.o2;
        if (arrayList != null && i >= (i2 = ph6Var.n2) && i <= arrayList.size() + i2) {
            return 9;
        }
        int i3 = ph6Var.b2;
        return (i3 == 5 || i3 == 11 || i3 == 34) ? 4 : 1;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        ph6 ph6Var = this.c;
        int i2 = ph6Var.b2;
        HashSet hashSet = ph6Var.s2;
        int i3 = vo9Var.f;
        View view = vo9Var.a;
        if (i3 == 1) {
            TLRPC.Chat chat = (TLRPC.Chat) ph6Var.c2.get(i - ph6Var.i2);
            nb nbVar = (nb) view;
            TLRPC.Chat currentChannel = nbVar.getCurrentChannel();
            nbVar.a(chat, false);
            nbVar.r.a(hashSet.contains(chat), currentChannel == chat);
            return;
        }
        if (i3 != 9) {
            if (i3 == 3) {
                tr5 tr5Var = (tr5) view;
                if (i2 != 11 && i2 != 34) {
                    if (i2 == 2) {
                        tr5Var.setText(uo6.M0(2131742137, null));
                        return;
                    } else {
                        tr5Var.setText(uo6.M0(2131748672, null));
                        return;
                    }
                }
                if (ph6Var.S1) {
                    tr5Var.setText(uo6.M0(2131752333, null));
                    return;
                } else if (ph6Var.v2.size() == 1) {
                    tr5Var.setText(uo6.M0(2131752330, null));
                    return;
                } else {
                    tr5Var.setText(uo6.M0(2131752329, null));
                    return;
                }
            }
            if (i3 == 4) {
                ip5 ip5Var = (ip5) view;
                if (i2 == 5) {
                    TLRPC.Chat chat2 = (TLRPC.Chat) ph6Var.t2.get(i - ph6Var.i2);
                    ip5Var.e(chat2, chat2.title, (String) ph6Var.u2.get(i - ph6Var.i2), ((float) i) != ((float) ph6Var.j2) - 1.0f);
                    ip5Var.c(hashSet.contains(chat2), false);
                    return;
                } else {
                    if (i2 == 11 || i2 == 34) {
                        TLRPC.User user = (TLRPC.User) ph6Var.v2.get(i - ph6Var.i2);
                        ArrayList arrayList = ph6Var.w2;
                        boolean z = arrayList != null && arrayList.contains(Long.valueOf(user.id));
                        TL_account.requirementToContactPremium requirementtocontactpremium = z ? new TL_account.requirementToContactPremium() : null;
                        ip5Var.V = true;
                        ip5Var.U = requirementtocontactpremium;
                        ip5Var.g();
                        ip5Var.e(user, h03.m(0, user.first_name, user.last_name), z ? uo6.M0(2131748768, null) : uo6.d0(ph6Var.a, user, null, null), ((float) i) != ((float) ph6Var.j2) - 1.0f);
                        ip5Var.c(hashSet.contains(user), false);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        int i4 = i - ph6Var.n2;
        ArrayList arrayList2 = ph6Var.o2;
        if (arrayList2 == null || i4 < 0 || i4 >= arrayList2.size()) {
            return;
        }
        kh6 kh6Var = (kh6) view;
        jh6 jh6Var = (jh6) ph6Var.o2.get(i4);
        hr0 hr0Var = kh6Var.c;
        ImageView imageView = kh6Var.a;
        q4b q4bVar = kh6Var.b;
        if (jh6Var instanceof ih6) {
            kh6Var.f = (ih6) jh6Var;
            kh6Var.e = null;
            imageView.setVisibility(8);
            q4bVar.setVisibility(8);
            hr0Var.setVisibility(0);
            q4b q4bVar2 = kh6Var.d;
            ih6 ih6Var = kh6Var.f;
            q4bVar2.l(uo6.G(ih6Var.g, ih6Var.h ? "BoostLevelUnlocks" : "BoostLevel", new Object[0]), false);
            return;
        }
        if (jh6Var != null) {
            kh6Var.f = null;
            kh6Var.e = jh6Var;
            imageView.setVisibility(0);
            imageView.setImageResource(kh6Var.e.a);
            q4bVar.setVisibility(0);
            jh6 jh6Var2 = kh6Var.e;
            if (jh6Var2.d != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(kh6Var.e.d);
                sb.append("_");
                int i5 = kh6Var.e.e;
                uo6.D0();
                sb.append(uo6.f1(uo6.D0().A.a(i5)));
                String N0 = uo6.N0(sb.toString());
                if (N0.startsWith("LOC_ERR")) {
                    N0 = uo6.N0(kh6Var.e.d + "_other");
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
                int indexOf = N0.indexOf("%d");
                if (indexOf >= 0) {
                    spannableStringBuilder = new SpannableStringBuilder(N0);
                    SpannableString spannableString = new SpannableString(bxb.j(new StringBuilder(), kh6Var.e.e, ""));
                    spannableString.setSpan(new vrc(cn.o()), 0, spannableString.length(), 33);
                    spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                }
                q4bVar.l(spannableStringBuilder, false);
            } else {
                String M0 = uo6.M0(jh6Var2.b, null);
                if (kh6Var.e.c != null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                    int indexOf2 = M0.indexOf("%s");
                    if (indexOf2 >= 0) {
                        spannableStringBuilder2 = new SpannableStringBuilder(M0);
                        SpannableString spannableString2 = new SpannableString(kh6Var.e.c);
                        spannableString2.setSpan(new vrc(cn.o()), 0, spannableString2.length(), 33);
                        spannableStringBuilder2.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                    }
                    q4bVar.l(spannableStringBuilder2, false);
                } else {
                    q4bVar.l(M0, false);
                }
            }
            hr0Var.setVisibility(8);
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        final byte b = 0;
        ph6 ph6Var = this.c;
        switch (i) {
            case 1:
                view2 = new nb(context, new gh6(this), true, 9);
                view = view2;
                break;
            case 2:
                int i2 = d7c.U6;
                View quaVar = new qua(context, d7c.u0(i2, ph6Var.K0), 0);
                f8c.h(i2, ph6Var.K0, quaVar);
                view = quaVar;
                break;
            case 3:
                View tr5Var = new tr5(context);
                tr5Var.setPadding(0, 0, 0, cn.M(8.0f));
                view = tr5Var;
                break;
            case 4:
                View ip5Var = new ip5(1, 0, ph6Var.K0, context, false, false);
                int i3 = ph6Var.v0;
                ip5Var.setPadding(i3, 0, i3, 0);
                view = ip5Var;
                break;
            case 5:
                nt4 nt4Var = new nt4(context, null);
                nt4Var.setViewType(ph6Var.b2 == 2 ? 22 : 21);
                nt4Var.setIsSingleCell(true);
                nt4Var.setIgnoreHeightCheck(true);
                nt4Var.setItemsCount(10);
                view = nt4Var;
                break;
            case 6:
                view = new la2(ph6Var.getContext(), (byte) 11);
                break;
            case 7:
                final byte b2 = 2;
                FrameLayout frameLayout = new FrameLayout(ph6Var.getContext());
                frameLayout.setPadding(cn.M(6.0f) + ph6Var.v0, 0, cn.M(6.0f) + ph6Var.v0, 0);
                TextView textView = new TextView(context);
                if (ph6Var.K2 == null && fh2.N(ph6Var.a1())) {
                    ph6Var.K2 = new q46(this, (byte) 10);
                }
                textView.setPadding(cn.M(18.0f), cn.M(13.0f), cn.M(ph6Var.K2 == null ? 18.0f : 50.0f), cn.M(13.0f));
                textView.setTextSize(1, 16.0f);
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setSingleLine(true);
                frameLayout.addView(textView, eff.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                int M = cn.M(8.0f);
                int i4 = d7c.Y6;
                int u0 = d7c.u0(i4, ph6Var.K0);
                int i5 = d7c.c6;
                int p = mr2.p(d7c.u0(i5, ph6Var.K0), 76);
                k3a h0 = d7c.h0(M, M, M, M, u0, p, p);
                b8c M2 = f8c.M(i4);
                b8c g = f8c.g(i5, 76);
                z6c z6cVar = ph6Var.K0;
                textView.setBackground(h0);
                f8c.j(textView, h0, M2, g, z6cVar);
                f8c.X(textView, d7c.A6, ph6Var.K0);
                textView.setOnClickListener(new View.OnClickListener(this) { // from class: fh6
                    public final /* synthetic */ hh6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        byte b3 = b2;
                        hh6 hh6Var = this.b;
                        switch (b3) {
                            case 0:
                                ph6 ph6Var2 = hh6Var.c;
                                bq0.z0(ph6Var2.q1, ph6Var2.K0, ph6Var2.U1, null);
                                break;
                            case 1:
                                ph6 ph6Var3 = hh6Var.c;
                                cn.g(ph6Var3.X0());
                                ph6Var3.dismiss();
                                break;
                            case 2:
                                cn.g(hh6Var.c.X0());
                                break;
                            default:
                                ph6 ph6Var4 = hh6Var.c;
                                ph6Var4.K2.run();
                                ph6Var4.dismiss();
                                break;
                        }
                    }
                });
                if (ph6Var.K2 != null) {
                    ImageView imageView = new ImageView(ph6Var.getContext());
                    imageView.setImageResource(R.drawable.msg_stats);
                    f8c.s(imageView, d7c.d5, ph6Var.K0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
                    int M3 = cn.M(20.0f);
                    int p2 = mr2.p(d7c.u0(i5, ph6Var.K0), 76);
                    k3a h02 = d7c.h0(M3, M3, M3, M3, 0, p2, p2);
                    b8c g2 = f8c.g(i5, 76);
                    z6c z6cVar2 = ph6Var.K0;
                    imageView.setBackground(h02);
                    f8c.j(imageView, h02, null, g2, z6cVar2);
                    frameLayout.addView(imageView, eff.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                    final byte b3 = 3;
                    imageView.setOnClickListener(new View.OnClickListener(this) { // from class: fh6
                        public final /* synthetic */ hh6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            byte b32 = b3;
                            hh6 hh6Var = this.b;
                            switch (b32) {
                                case 0:
                                    ph6 ph6Var2 = hh6Var.c;
                                    bq0.z0(ph6Var2.q1, ph6Var2.K0, ph6Var2.U1, null);
                                    break;
                                case 1:
                                    ph6 ph6Var3 = hh6Var.c;
                                    cn.g(ph6Var3.X0());
                                    ph6Var3.dismiss();
                                    break;
                                case 2:
                                    cn.g(hh6Var.c.X0());
                                    break;
                                default:
                                    ph6 ph6Var4 = hh6Var.c;
                                    ph6Var4.K2.run();
                                    ph6Var4.dismiss();
                                    break;
                            }
                        }
                    });
                }
                textView.setText(ph6Var.X0());
                textView.setGravity(17);
                view = frameLayout;
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setPadding(cn.M(6.0f) + ph6Var.v0, 0, cn.M(6.0f) + ph6Var.v0, 0);
                linearLayout.setOrientation(1);
                cv6 cv6Var = new cv6(context);
                tj6 tj6Var = new tj6(context, null);
                SpannableStringBuilder W2 = cn.W2(uo6.M0(ph6Var.e1() ? 2131753144 : 2131753145, null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.M0(2131753143, null));
                spannableStringBuilder.setSpan(new y51(this, (byte) 8), 0, spannableStringBuilder.length(), 33);
                SpannableString spannableString = new SpannableString(">");
                Drawable mutate = ph6Var.getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
                int i6 = d7c.Rc;
                mutate.setColorFilter(new PorterDuffColorFilter(i6, PorterDuff.Mode.SRC_IN));
                nr2 nr2Var = new nr2(0, mutate);
                nr2Var.a(i6);
                nr2Var.c(cn.M(18.0f));
                nr2Var.I = cn.M(11.0f);
                nr2Var.r = -cn.M(5.0f);
                spannableString.setSpan(nr2Var, 0, spannableString.length(), 33);
                tj6Var.setText(TextUtils.concat(W2, " ", cn.K2(spannableStringBuilder, spannableString, ">")));
                tj6Var.setTextSize(1, 14.0f);
                tj6Var.setLineSpacing(cn.M(3.0f), 1.0f);
                z6c z6cVar3 = ph6Var.K0;
                if (z6cVar3 instanceof ab3) {
                    f8c.X(tj6Var, d7c.s6, z6cVar3);
                } else {
                    f8c.X(tj6Var, d7c.A6, z6cVar3);
                }
                tj6Var.setGravity(1);
                tj6Var.setOnClickListener(new View.OnClickListener(this) { // from class: fh6
                    public final /* synthetic */ hh6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        byte b32 = b;
                        hh6 hh6Var = this.b;
                        switch (b32) {
                            case 0:
                                ph6 ph6Var2 = hh6Var.c;
                                bq0.z0(ph6Var2.q1, ph6Var2.K0, ph6Var2.U1, null);
                                break;
                            case 1:
                                ph6 ph6Var3 = hh6Var.c;
                                cn.g(ph6Var3.X0());
                                ph6Var3.dismiss();
                                break;
                            case 2:
                                cn.g(hh6Var.c.X0());
                                break;
                            default:
                                ph6 ph6Var4 = hh6Var.c;
                                ph6Var4.K2.run();
                                ph6Var4.dismiss();
                                break;
                        }
                    }
                });
                cv6Var.setOnClickListener(new w75(tj6Var, (byte) 23));
                if (ph6Var.f1()) {
                    final byte b4 = 1;
                    d81 d81Var = new d81(ph6Var.K0, context, true);
                    d81Var.i(uo6.M0(2131751690, null), false, true);
                    d81Var.setOnClickListener(new View.OnClickListener(this) { // from class: fh6
                        public final /* synthetic */ hh6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            byte b32 = b4;
                            hh6 hh6Var = this.b;
                            switch (b32) {
                                case 0:
                                    ph6 ph6Var2 = hh6Var.c;
                                    bq0.z0(ph6Var2.q1, ph6Var2.K0, ph6Var2.U1, null);
                                    break;
                                case 1:
                                    ph6 ph6Var3 = hh6Var.c;
                                    cn.g(ph6Var3.X0());
                                    ph6Var3.dismiss();
                                    break;
                                case 2:
                                    cn.g(hh6Var.c.X0());
                                    break;
                                default:
                                    ph6 ph6Var4 = hh6Var.c;
                                    ph6Var4.K2.run();
                                    ph6Var4.dismiss();
                                    break;
                            }
                        }
                    });
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.addView(ph6Var.A2, eff.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                    linearLayout2.addView(d81Var, eff.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                    linearLayout.addView(linearLayout2, eff.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                } else {
                    linearLayout.addView(ph6Var.z2, eff.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                }
                linearLayout.addView(cv6Var, eff.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                linearLayout.addView(tj6Var, eff.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                view2 = linearLayout;
                view = view2;
                break;
            case 9:
                view = new kh6(ph6Var, context, ph6Var.K0);
                break;
            default:
                nh6 nh6Var = new nh6(ph6Var, context);
                ph6Var.X1 = nh6Var;
                view = nh6Var;
                break;
        }
        return jz6.h(view, view, -1, -2);
    }
}
