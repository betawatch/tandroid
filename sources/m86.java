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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class m86 extends sd9 {
    public final /* synthetic */ u86 c;

    public m86(u86 u86Var) {
        this.c = u86Var;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        u86 u86Var = this.c;
        int i = u86Var.Y1;
        if ((i == 11 || i == 34) && !u86Var.P1) {
            return false;
        }
        int i2 = ue9Var.f;
        return i2 == 1 || i2 == 4;
    }

    @Override // yd9
    public final int b() {
        return this.c.b2;
    }

    @Override // yd9
    public final int d(int i) {
        int i2;
        u86 u86Var = this.c;
        if (u86Var.c2 == i) {
            return 0;
        }
        if (u86Var.d2 == i) {
            return 2;
        }
        if (u86Var.e2 == i) {
            return 3;
        }
        if (u86Var.h2 == i) {
            return 5;
        }
        if (u86Var.i2 == i) {
            return 6;
        }
        if (u86Var.Q1 == i) {
            return 7;
        }
        if (u86Var.j2 == i) {
            return 8;
        }
        ArrayList arrayList = u86Var.l2;
        if (arrayList != null && i >= (i2 = u86Var.k2) && i <= arrayList.size() + i2) {
            return 9;
        }
        int i3 = u86Var.Y1;
        return (i3 == 5 || i3 == 11 || i3 == 34) ? 4 : 1;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        u86 u86Var = this.c;
        int i2 = u86Var.Y1;
        HashSet hashSet = u86Var.p2;
        int i3 = ue9Var.f;
        View view = ue9Var.a;
        if (i3 == 1) {
            TLRPC.Chat chat = (TLRPC.Chat) u86Var.Z1.get(i - u86Var.f2);
            kb kbVar = (kb) view;
            TLRPC.Chat currentChannel = kbVar.getCurrentChannel();
            kbVar.a(chat, false);
            kbVar.r.a(hashSet.contains(chat), currentChannel == chat);
            return;
        }
        if (i3 != 9) {
            if (i3 == 3) {
                pj5 pj5Var = (pj5) view;
                if (i2 != 11 && i2 != 34) {
                    if (i2 == 2) {
                        pj5Var.setText(ag6.M0(2131742290, null));
                        return;
                    } else {
                        pj5Var.setText(ag6.M0(2131748776, null));
                        return;
                    }
                }
                if (u86Var.P1) {
                    pj5Var.setText(ag6.M0(2131752366, null));
                    return;
                } else if (u86Var.s2.size() == 1) {
                    pj5Var.setText(ag6.M0(2131752363, null));
                    return;
                } else {
                    pj5Var.setText(ag6.M0(2131752362, null));
                    return;
                }
            }
            if (i3 == 4) {
                dh5 dh5Var = (dh5) view;
                if (i2 == 5) {
                    TLRPC.Chat chat2 = (TLRPC.Chat) u86Var.q2.get(i - u86Var.f2);
                    dh5Var.e(chat2, chat2.title, (String) u86Var.r2.get(i - u86Var.f2), ((float) i) != ((float) u86Var.g2) - 1.0f);
                    dh5Var.c(hashSet.contains(chat2), false);
                    return;
                } else {
                    if (i2 == 11 || i2 == 34) {
                        TLRPC.User user = (TLRPC.User) u86Var.s2.get(i - u86Var.f2);
                        ArrayList arrayList = u86Var.t2;
                        boolean z = arrayList != null && arrayList.contains(Long.valueOf(user.id));
                        TL_account.requirementToContactPremium requirementtocontactpremium = z ? new TL_account.requirementToContactPremium() : null;
                        dh5Var.S = true;
                        dh5Var.R = requirementtocontactpremium;
                        dh5Var.g();
                        dh5Var.e(user, ix2.m(0, user.first_name, user.last_name), z ? ag6.M0(2131748872, null) : ag6.d0(u86Var.a, user, null, null), ((float) i) != ((float) u86Var.g2) - 1.0f);
                        dh5Var.c(hashSet.contains(user), false);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        int i4 = i - u86Var.k2;
        ArrayList arrayList2 = u86Var.l2;
        if (arrayList2 == null || i4 < 0 || i4 >= arrayList2.size()) {
            return;
        }
        p86 p86Var = (p86) view;
        o86 o86Var = (o86) u86Var.l2.get(i4);
        hp0 hp0Var = p86Var.c;
        ImageView imageView = p86Var.a;
        gta gtaVar = p86Var.b;
        if (o86Var instanceof n86) {
            p86Var.f = (n86) o86Var;
            p86Var.e = null;
            imageView.setVisibility(8);
            gtaVar.setVisibility(8);
            hp0Var.setVisibility(0);
            gta gtaVar2 = p86Var.d;
            n86 n86Var = p86Var.f;
            gtaVar2.l(ag6.G(n86Var.g, n86Var.h ? "BoostLevelUnlocks" : "BoostLevel", new Object[0]), false);
            return;
        }
        if (o86Var != null) {
            p86Var.f = null;
            p86Var.e = o86Var;
            imageView.setVisibility(0);
            imageView.setImageResource(p86Var.e.a);
            gtaVar.setVisibility(0);
            o86 o86Var2 = p86Var.e;
            if (o86Var2.d != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(p86Var.e.d);
                sb.append("_");
                int i5 = p86Var.e.e;
                ag6.D0();
                sb.append(ag6.f1(ag6.D0().A.a(i5)));
                String N0 = ag6.N0(sb.toString());
                if (N0.startsWith("LOC_ERR")) {
                    N0 = ag6.N0(p86Var.e.d + "_other");
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
                int indexOf = N0.indexOf("%d");
                if (indexOf >= 0) {
                    spannableStringBuilder = new SpannableStringBuilder(N0);
                    SpannableString spannableString = new SpannableString(io9.k(new StringBuilder(), p86Var.e.e, ""));
                    spannableString.setSpan(new ofc(pl.o()), 0, spannableString.length(), 33);
                    spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                }
                gtaVar.l(spannableStringBuilder, false);
            } else {
                String M0 = ag6.M0(o86Var2.b, null);
                if (p86Var.e.c != null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                    int indexOf2 = M0.indexOf("%s");
                    if (indexOf2 >= 0) {
                        spannableStringBuilder2 = new SpannableStringBuilder(M0);
                        SpannableString spannableString2 = new SpannableString(p86Var.e.c);
                        spannableString2.setSpan(new ofc(pl.o()), 0, spannableString2.length(), 33);
                        spannableStringBuilder2.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                    }
                    gtaVar.l(spannableStringBuilder2, false);
                } else {
                    gtaVar.l(M0, false);
                }
            }
            hp0Var.setVisibility(8);
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        ViewGroup kbVar;
        View view;
        Context context = viewGroup.getContext();
        final byte b = 0;
        u86 u86Var = this.c;
        switch (i) {
            case 1:
                kbVar = new kb(context, new l86(this), true, 9);
                view = kbVar;
                break;
            case 2:
                int i2 = lvb.a7;
                View mjaVar = new mja(context, lvb.v0(i2, u86Var.H0), 0);
                jwb.h(i2, u86Var.H0, mjaVar);
                view = mjaVar;
                break;
            case 3:
                View pj5Var = new pj5(context);
                pj5Var.setPadding(0, 0, 0, pl.M(8.0f));
                view = pj5Var;
                break;
            case 4:
                View dh5Var = new dh5(1, 0, u86Var.H0, context, false, false);
                int i3 = u86Var.s0;
                dh5Var.setPadding(i3, 0, i3, 0);
                view = dh5Var;
                break;
            case 5:
                vn4 vn4Var = new vn4(context, null);
                vn4Var.setViewType(u86Var.Y1 == 2 ? 22 : 21);
                vn4Var.setIsSingleCell(true);
                vn4Var.setIgnoreHeightCheck(true);
                vn4Var.setItemsCount(10);
                view = vn4Var;
                break;
            case 6:
                view = new h82(u86Var.getContext(), (byte) 11);
                break;
            case 7:
                final byte b2 = 2;
                kbVar = new FrameLayout(u86Var.getContext());
                kbVar.setPadding(pl.M(6.0f) + u86Var.s0, 0, pl.M(6.0f) + u86Var.s0, 0);
                TextView textView = new TextView(context);
                if (u86Var.H2 == null && ne2.N(u86Var.Z0())) {
                    u86Var.H2 = new xc5(this, (byte) 29);
                }
                textView.setPadding(pl.M(18.0f), pl.M(13.0f), pl.M(u86Var.H2 == null ? 18.0f : 50.0f), pl.M(13.0f));
                textView.setTextSize(1, 16.0f);
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setSingleLine(true);
                kbVar.addView(textView, j0f.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                int M = pl.M(8.0f);
                int i4 = lvb.e7;
                int v0 = lvb.v0(i4, u86Var.H0);
                int i5 = lvb.i6;
                int o = mo2.o(lvb.v0(i5, u86Var.H0), 76);
                fg0 i0 = lvb.i0(M, M, M, M, v0, o, o);
                fwb M2 = jwb.M(i4);
                fwb g = jwb.g(i5, 76);
                hvb hvbVar = u86Var.H0;
                textView.setBackground(i0);
                jwb.j(textView, i0, M2, g, hvbVar);
                jwb.X(textView, lvb.G6, u86Var.H0);
                textView.setOnClickListener(new View.OnClickListener(this) { // from class: k86
                    public final /* synthetic */ m86 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b2;
                        m86 m86Var = this.b;
                        switch (b3) {
                            case 0:
                                u86 u86Var2 = m86Var.c;
                                bo0.y0(u86Var2.n1, u86Var2.H0, u86Var2.R1, null);
                                break;
                            case 1:
                                u86 u86Var3 = m86Var.c;
                                pl.g(u86Var3.W0());
                                u86Var3.dismiss();
                                break;
                            case 2:
                                pl.g(m86Var.c.W0());
                                break;
                            default:
                                u86 u86Var4 = m86Var.c;
                                u86Var4.H2.run();
                                u86Var4.dismiss();
                                break;
                        }
                    }
                });
                if (u86Var.H2 != null) {
                    ImageView imageView = new ImageView(u86Var.getContext());
                    imageView.setImageResource(R.drawable.msg_stats);
                    jwb.s(imageView, lvb.j5, u86Var.H0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
                    int M3 = pl.M(20.0f);
                    int o2 = mo2.o(lvb.v0(i5, u86Var.H0), 76);
                    fg0 i02 = lvb.i0(M3, M3, M3, M3, 0, o2, o2);
                    fwb g2 = jwb.g(i5, 76);
                    hvb hvbVar2 = u86Var.H0;
                    imageView.setBackground(i02);
                    jwb.j(imageView, i02, null, g2, hvbVar2);
                    kbVar.addView(imageView, j0f.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                    final byte b3 = 3;
                    imageView.setOnClickListener(new View.OnClickListener(this) { // from class: k86
                        public final /* synthetic */ m86 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b32 = b3;
                            m86 m86Var = this.b;
                            switch (b32) {
                                case 0:
                                    u86 u86Var2 = m86Var.c;
                                    bo0.y0(u86Var2.n1, u86Var2.H0, u86Var2.R1, null);
                                    break;
                                case 1:
                                    u86 u86Var3 = m86Var.c;
                                    pl.g(u86Var3.W0());
                                    u86Var3.dismiss();
                                    break;
                                case 2:
                                    pl.g(m86Var.c.W0());
                                    break;
                                default:
                                    u86 u86Var4 = m86Var.c;
                                    u86Var4.H2.run();
                                    u86Var4.dismiss();
                                    break;
                            }
                        }
                    });
                }
                textView.setText(u86Var.W0());
                textView.setGravity(17);
                view = kbVar;
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setPadding(pl.M(6.0f) + u86Var.s0, 0, pl.M(6.0f) + u86Var.s0, 0);
                linearLayout.setOrientation(1);
                em6 em6Var = new em6(context);
                ya6 ya6Var = new ya6(context, null);
                SpannableStringBuilder U2 = pl.U2(ag6.M0(u86Var.d1() ? 2131753174 : 2131753175, null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ag6.M0(2131753173, null));
                spannableStringBuilder.setSpan(new z31(this, (byte) 8), 0, spannableStringBuilder.length(), 33);
                SpannableString spannableString = new SpannableString(">");
                Drawable mutate = u86Var.getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
                int i6 = lvb.Xc;
                mutate.setColorFilter(new PorterDuffColorFilter(i6, PorterDuff.Mode.SRC_IN));
                no2 no2Var = new no2(0, mutate);
                no2Var.a(i6);
                no2Var.c(pl.M(18.0f));
                no2Var.F = pl.M(11.0f);
                no2Var.r = -pl.M(5.0f);
                spannableString.setSpan(no2Var, 0, spannableString.length(), 33);
                ya6Var.setText(TextUtils.concat(U2, " ", pl.I2(spannableStringBuilder, spannableString, ">")));
                ya6Var.setTextSize(1, 14.0f);
                ya6Var.setLineSpacing(pl.M(3.0f), 1.0f);
                hvb hvbVar3 = u86Var.H0;
                if (hvbVar3 instanceof w73) {
                    jwb.X(ya6Var, lvb.y6, hvbVar3);
                } else {
                    jwb.X(ya6Var, lvb.G6, hvbVar3);
                }
                final byte b4 = 1;
                ya6Var.setGravity(1);
                ya6Var.setOnClickListener(new View.OnClickListener(this) { // from class: k86
                    public final /* synthetic */ m86 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b32 = b;
                        m86 m86Var = this.b;
                        switch (b32) {
                            case 0:
                                u86 u86Var2 = m86Var.c;
                                bo0.y0(u86Var2.n1, u86Var2.H0, u86Var2.R1, null);
                                break;
                            case 1:
                                u86 u86Var3 = m86Var.c;
                                pl.g(u86Var3.W0());
                                u86Var3.dismiss();
                                break;
                            case 2:
                                pl.g(m86Var.c.W0());
                                break;
                            default:
                                u86 u86Var4 = m86Var.c;
                                u86Var4.H2.run();
                                u86Var4.dismiss();
                                break;
                        }
                    }
                });
                em6Var.setOnClickListener(new ve5(ya6Var, (byte) 17));
                if (u86Var.e1()) {
                    b61 b61Var = new b61(u86Var.H0, context, true);
                    b61Var.i(ag6.M0(2131751724, null), false, true);
                    b61Var.setOnClickListener(new View.OnClickListener(this) { // from class: k86
                        public final /* synthetic */ m86 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b32 = b4;
                            m86 m86Var = this.b;
                            switch (b32) {
                                case 0:
                                    u86 u86Var2 = m86Var.c;
                                    bo0.y0(u86Var2.n1, u86Var2.H0, u86Var2.R1, null);
                                    break;
                                case 1:
                                    u86 u86Var3 = m86Var.c;
                                    pl.g(u86Var3.W0());
                                    u86Var3.dismiss();
                                    break;
                                case 2:
                                    pl.g(m86Var.c.W0());
                                    break;
                                default:
                                    u86 u86Var4 = m86Var.c;
                                    u86Var4.H2.run();
                                    u86Var4.dismiss();
                                    break;
                            }
                        }
                    });
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.addView(u86Var.x2, j0f.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                    linearLayout2.addView(b61Var, j0f.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                    linearLayout.addView(linearLayout2, j0f.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                } else {
                    linearLayout.addView(u86Var.w2, j0f.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                }
                linearLayout.addView(em6Var, j0f.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                linearLayout.addView(ya6Var, j0f.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                view = linearLayout;
                break;
            case 9:
                view = new p86(u86Var, context, u86Var.H0);
                break;
            default:
                s86 s86Var = new s86(u86Var, context);
                u86Var.U1 = s86Var;
                view = s86Var;
                break;
        }
        return wx6.h(view, view, -1, -2);
    }
}
