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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class b66 extends t99 {
    public final /* synthetic */ j66 c;

    public b66(j66 j66Var) {
        this.c = j66Var;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        j66 j66Var = this.c;
        int i = j66Var.c2;
        if ((i == 11 || i == 34) && !j66Var.T1) {
            return false;
        }
        int i2 = xa9Var.f;
        return i2 == 1 || i2 == 4;
    }

    @Override // aa9
    public final int b() {
        return this.c.f2;
    }

    @Override // aa9
    public final int d(int i) {
        int i2;
        j66 j66Var = this.c;
        if (j66Var.g2 == i) {
            return 0;
        }
        if (j66Var.h2 == i) {
            return 2;
        }
        if (j66Var.i2 == i) {
            return 3;
        }
        if (j66Var.l2 == i) {
            return 5;
        }
        if (j66Var.m2 == i) {
            return 6;
        }
        if (j66Var.U1 == i) {
            return 7;
        }
        if (j66Var.n2 == i) {
            return 8;
        }
        ArrayList arrayList = j66Var.p2;
        if (arrayList != null && i >= (i2 = j66Var.o2) && i <= arrayList.size() + i2) {
            return 9;
        }
        int i3 = j66Var.c2;
        return (i3 == 5 || i3 == 11 || i3 == 34) ? 4 : 1;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        j66 j66Var = this.c;
        int i2 = j66Var.c2;
        HashSet hashSet = j66Var.t2;
        int i3 = xa9Var.f;
        View view = xa9Var.a;
        if (i3 == 1) {
            TLRPC.Chat chat = (TLRPC.Chat) j66Var.d2.get(i - j66Var.j2);
            kb kbVar = (kb) view;
            TLRPC.Chat currentChannel = kbVar.getCurrentChannel();
            kbVar.a(chat, false);
            kbVar.r.a(hashSet.contains(chat), currentChannel == chat);
            return;
        }
        if (i3 != 9) {
            if (i3 == 3) {
                fh5 fh5Var = (fh5) view;
                if (i2 != 11 && i2 != 34) {
                    if (i2 == 2) {
                        fh5Var.setText(nd6.M0(2131742390, null));
                        return;
                    } else {
                        fh5Var.setText(nd6.M0(2131748755, null));
                        return;
                    }
                }
                if (j66Var.T1) {
                    fh5Var.setText(nd6.M0(2131752342, null));
                    return;
                } else if (j66Var.w2.size() == 1) {
                    fh5Var.setText(nd6.M0(2131752339, null));
                    return;
                } else {
                    fh5Var.setText(nd6.M0(2131752338, null));
                    return;
                }
            }
            if (i3 == 4) {
                ue5 ue5Var = (ue5) view;
                if (i2 == 5) {
                    TLRPC.Chat chat2 = (TLRPC.Chat) j66Var.u2.get(i - j66Var.j2);
                    ue5Var.e(chat2, chat2.title, (String) j66Var.v2.get(i - j66Var.j2), ((float) i) != ((float) j66Var.k2) - 1.0f);
                    ue5Var.c(hashSet.contains(chat2), false);
                    return;
                } else {
                    if (i2 == 11 || i2 == 34) {
                        TLRPC.User user = (TLRPC.User) j66Var.w2.get(i - j66Var.j2);
                        ArrayList arrayList = j66Var.x2;
                        boolean z = arrayList != null && arrayList.contains(Long.valueOf(user.id));
                        TL_account.requirementToContactPremium requirementtocontactpremium = z ? new TL_account.requirementToContactPremium() : null;
                        ue5Var.S = true;
                        ue5Var.R = requirementtocontactpremium;
                        ue5Var.g();
                        ue5Var.e(user, rw2.m(0, user.first_name, user.last_name), z ? nd6.M0(2131748848, null) : nd6.d0(j66Var.a, user, null, null), ((float) i) != ((float) j66Var.k2) - 1.0f);
                        ue5Var.c(hashSet.contains(user), false);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        int i4 = i - j66Var.o2;
        ArrayList arrayList2 = j66Var.p2;
        if (arrayList2 == null || i4 < 0 || i4 >= arrayList2.size()) {
            return;
        }
        e66 e66Var = (e66) view;
        d66 d66Var = (d66) j66Var.p2.get(i4);
        jp0 jp0Var = e66Var.c;
        ImageView imageView = e66Var.a;
        yoa yoaVar = e66Var.b;
        if (d66Var instanceof c66) {
            e66Var.f = (c66) d66Var;
            e66Var.e = null;
            imageView.setVisibility(8);
            yoaVar.setVisibility(8);
            jp0Var.setVisibility(0);
            yoa yoaVar2 = e66Var.d;
            c66 c66Var = e66Var.f;
            yoaVar2.l(nd6.G(c66Var.g, c66Var.h ? "BoostLevelUnlocks" : "BoostLevel", new Object[0]), false);
            return;
        }
        if (d66Var != null) {
            e66Var.f = null;
            e66Var.e = d66Var;
            imageView.setVisibility(0);
            imageView.setImageResource(e66Var.e.a);
            yoaVar.setVisibility(0);
            d66 d66Var2 = e66Var.e;
            if (d66Var2.d != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(e66Var.e.d);
                sb.append("_");
                int i5 = e66Var.e.e;
                nd6.D0();
                sb.append(nd6.f1(nd6.D0().A.a(i5)));
                String N0 = nd6.N0(sb.toString());
                if (N0.startsWith("LOC_ERR")) {
                    N0 = nd6.N0(e66Var.e.d + "_other");
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
                int indexOf = N0.indexOf("%d");
                if (indexOf >= 0) {
                    spannableStringBuilder = new SpannableStringBuilder(N0);
                    SpannableString spannableString = new SpannableString(mk9.l(new StringBuilder(), e66Var.e.e, ""));
                    spannableString.setSpan(new bbc(hm.o()), 0, spannableString.length(), 33);
                    spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                }
                yoaVar.l(spannableStringBuilder, false);
            } else {
                String M0 = nd6.M0(d66Var2.b, null);
                if (e66Var.e.c != null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                    int indexOf2 = M0.indexOf("%s");
                    if (indexOf2 >= 0) {
                        spannableStringBuilder2 = new SpannableStringBuilder(M0);
                        SpannableString spannableString2 = new SpannableString(e66Var.e.c);
                        spannableString2.setSpan(new bbc(hm.o()), 0, spannableString2.length(), 33);
                        spannableStringBuilder2.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                    }
                    yoaVar.l(spannableStringBuilder2, false);
                } else {
                    yoaVar.l(M0, false);
                }
            }
            jp0Var.setVisibility(8);
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        ViewGroup kbVar;
        View view;
        Context context = viewGroup.getContext();
        final byte b = 0;
        j66 j66Var = this.c;
        switch (i) {
            case 1:
                kbVar = new kb(context, new a66(this), true, 9);
                view = kbVar;
                break;
            case 2:
                int i2 = brb.a7;
                View kfaVar = new kfa(context, brb.v0(i2, j66Var.J0), 0);
                asb.h(i2, j66Var.J0, kfaVar);
                view = kfaVar;
                break;
            case 3:
                View fh5Var = new fh5(context);
                fh5Var.setPadding(0, 0, 0, hm.L(8.0f));
                view = fh5Var;
                break;
            case 4:
                View ue5Var = new ue5(1, 0, j66Var.J0, context, false, false);
                int i3 = j66Var.u0;
                ue5Var.setPadding(i3, 0, i3, 0);
                view = ue5Var;
                break;
            case 5:
                xl4 xl4Var = new xl4(context, null);
                xl4Var.setViewType(j66Var.c2 == 2 ? 22 : 21);
                xl4Var.setIsSingleCell(true);
                xl4Var.setIgnoreHeightCheck(true);
                xl4Var.setItemsCount(10);
                view = xl4Var;
                break;
            case 6:
                view = new w72(j66Var.getContext(), (byte) 11);
                break;
            case 7:
                final byte b2 = 2;
                kbVar = new FrameLayout(j66Var.getContext());
                kbVar.setPadding(hm.L(6.0f) + j66Var.u0, 0, hm.L(6.0f) + j66Var.u0, 0);
                TextView textView = new TextView(context);
                if (j66Var.L2 == null && de2.N(j66Var.f1())) {
                    j66Var.L2 = new na5(this, (byte) 29);
                }
                textView.setPadding(hm.L(18.0f), hm.L(13.0f), hm.L(j66Var.L2 == null ? 18.0f : 50.0f), hm.L(13.0f));
                textView.setTextSize(1, 16.0f);
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setSingleLine(true);
                kbVar.addView(textView, dve.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                int L = hm.L(8.0f);
                int i4 = brb.e7;
                int v0 = brb.v0(i4, j66Var.J0);
                int i5 = brb.i6;
                int p = co2.p(brb.v0(i5, j66Var.J0), 76);
                hg0 i0 = brb.i0(L, L, L, L, v0, p, p);
                wrb M = asb.M(i4);
                wrb g = asb.g(i5, 76);
                wqb wqbVar = j66Var.J0;
                textView.setBackground(i0);
                asb.j(textView, i0, M, g, wqbVar);
                asb.X(textView, brb.G6, j66Var.J0);
                textView.setOnClickListener(new View.OnClickListener(this) { // from class: z56
                    public final /* synthetic */ b66 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b2;
                        b66 b66Var = this.b;
                        switch (b3) {
                            case 0:
                                j66 j66Var2 = b66Var.c;
                                do0.E0(j66Var2.r1, j66Var2.J0, j66Var2.V1, null);
                                break;
                            case 1:
                                j66 j66Var3 = b66Var.c;
                                hm.g(j66Var3.c1());
                                j66Var3.dismiss();
                                break;
                            case 2:
                                hm.g(b66Var.c.c1());
                                break;
                            default:
                                j66 j66Var4 = b66Var.c;
                                j66Var4.L2.run();
                                j66Var4.dismiss();
                                break;
                        }
                    }
                });
                if (j66Var.L2 != null) {
                    ImageView imageView = new ImageView(j66Var.getContext());
                    imageView.setImageResource(R.drawable.msg_stats);
                    asb.s(imageView, brb.j5, j66Var.J0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
                    int L2 = hm.L(20.0f);
                    int p2 = co2.p(brb.v0(i5, j66Var.J0), 76);
                    hg0 i02 = brb.i0(L2, L2, L2, L2, 0, p2, p2);
                    wrb g2 = asb.g(i5, 76);
                    wqb wqbVar2 = j66Var.J0;
                    imageView.setBackground(i02);
                    asb.j(imageView, i02, null, g2, wqbVar2);
                    kbVar.addView(imageView, dve.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                    final byte b3 = 3;
                    imageView.setOnClickListener(new View.OnClickListener(this) { // from class: z56
                        public final /* synthetic */ b66 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b32 = b3;
                            b66 b66Var = this.b;
                            switch (b32) {
                                case 0:
                                    j66 j66Var2 = b66Var.c;
                                    do0.E0(j66Var2.r1, j66Var2.J0, j66Var2.V1, null);
                                    break;
                                case 1:
                                    j66 j66Var3 = b66Var.c;
                                    hm.g(j66Var3.c1());
                                    j66Var3.dismiss();
                                    break;
                                case 2:
                                    hm.g(b66Var.c.c1());
                                    break;
                                default:
                                    j66 j66Var4 = b66Var.c;
                                    j66Var4.L2.run();
                                    j66Var4.dismiss();
                                    break;
                            }
                        }
                    });
                }
                textView.setText(j66Var.c1());
                textView.setGravity(17);
                view = kbVar;
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setPadding(hm.L(6.0f) + j66Var.u0, 0, hm.L(6.0f) + j66Var.u0, 0);
                linearLayout.setOrientation(1);
                sj6 sj6Var = new sj6(context);
                n86 n86Var = new n86(context, null);
                SpannableStringBuilder S2 = hm.S2(nd6.M0(j66Var.j1() ? 2131753150 : 2131753151, null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.M0(2131753149, null));
                spannableStringBuilder.setSpan(new a41(this, (byte) 7), 0, spannableStringBuilder.length(), 33);
                SpannableString spannableString = new SpannableString(">");
                Drawable mutate = j66Var.getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
                int i6 = brb.Xc;
                mutate.setColorFilter(new PorterDuffColorFilter(i6, PorterDuff.Mode.SRC_IN));
                do2 do2Var = new do2(0, mutate);
                do2Var.a(i6);
                do2Var.c(hm.L(18.0f));
                do2Var.F = hm.L(11.0f);
                do2Var.r = -hm.L(5.0f);
                spannableString.setSpan(do2Var, 0, spannableString.length(), 33);
                n86Var.setText(TextUtils.concat(S2, " ", hm.G2(spannableStringBuilder, spannableString, ">")));
                n86Var.setTextSize(1, 14.0f);
                n86Var.setLineSpacing(hm.L(3.0f), 1.0f);
                wqb wqbVar3 = j66Var.J0;
                if (wqbVar3 instanceof f73) {
                    asb.X(n86Var, brb.y6, wqbVar3);
                } else {
                    asb.X(n86Var, brb.G6, wqbVar3);
                }
                n86Var.setGravity(1);
                n86Var.setOnClickListener(new View.OnClickListener(this) { // from class: z56
                    public final /* synthetic */ b66 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b32 = b;
                        b66 b66Var = this.b;
                        switch (b32) {
                            case 0:
                                j66 j66Var2 = b66Var.c;
                                do0.E0(j66Var2.r1, j66Var2.J0, j66Var2.V1, null);
                                break;
                            case 1:
                                j66 j66Var3 = b66Var.c;
                                hm.g(j66Var3.c1());
                                j66Var3.dismiss();
                                break;
                            case 2:
                                hm.g(b66Var.c.c1());
                                break;
                            default:
                                j66 j66Var4 = b66Var.c;
                                j66Var4.L2.run();
                                j66Var4.dismiss();
                                break;
                        }
                    }
                });
                sj6Var.setOnClickListener(new fc5(n86Var, (byte) 18));
                if (j66Var.k1()) {
                    final byte b4 = 1;
                    c61 c61Var = new c61(j66Var.J0, context, true);
                    c61Var.i(nd6.M0(2131751700, null), false, true);
                    c61Var.setOnClickListener(new View.OnClickListener(this) { // from class: z56
                        public final /* synthetic */ b66 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b32 = b4;
                            b66 b66Var = this.b;
                            switch (b32) {
                                case 0:
                                    j66 j66Var2 = b66Var.c;
                                    do0.E0(j66Var2.r1, j66Var2.J0, j66Var2.V1, null);
                                    break;
                                case 1:
                                    j66 j66Var3 = b66Var.c;
                                    hm.g(j66Var3.c1());
                                    j66Var3.dismiss();
                                    break;
                                case 2:
                                    hm.g(b66Var.c.c1());
                                    break;
                                default:
                                    j66 j66Var4 = b66Var.c;
                                    j66Var4.L2.run();
                                    j66Var4.dismiss();
                                    break;
                            }
                        }
                    });
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.addView(j66Var.B2, dve.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                    linearLayout2.addView(c61Var, dve.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                    linearLayout.addView(linearLayout2, dve.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                } else {
                    linearLayout.addView(j66Var.A2, dve.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                }
                linearLayout.addView(sj6Var, dve.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                linearLayout.addView(n86Var, dve.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                view = linearLayout;
                break;
            case 9:
                view = new e66(j66Var, context, j66Var.J0);
                break;
            default:
                h66 h66Var = new h66(j66Var, context);
                j66Var.Y1 = h66Var;
                view = h66Var;
                break;
        }
        return ow6.h(view, view, -1, -2);
    }
}
