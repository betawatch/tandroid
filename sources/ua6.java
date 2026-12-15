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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ua6 extends dg9 {
    public final /* synthetic */ cb6 c;

    public ua6(cb6 cb6Var) {
        this.c = cb6Var;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        cb6 cb6Var = this.c;
        int i = cb6Var.Y1;
        if ((i == 11 || i == 34) && !cb6Var.P1) {
            return false;
        }
        int i2 = fh9Var.f;
        return i2 == 1 || i2 == 4;
    }

    @Override // jg9
    public final int b() {
        return this.c.b2;
    }

    @Override // jg9
    public final int d(int i) {
        int i2;
        cb6 cb6Var = this.c;
        if (cb6Var.c2 == i) {
            return 0;
        }
        if (cb6Var.d2 == i) {
            return 2;
        }
        if (cb6Var.e2 == i) {
            return 3;
        }
        if (cb6Var.h2 == i) {
            return 5;
        }
        if (cb6Var.i2 == i) {
            return 6;
        }
        if (cb6Var.Q1 == i) {
            return 7;
        }
        if (cb6Var.j2 == i) {
            return 8;
        }
        ArrayList arrayList = cb6Var.l2;
        if (arrayList != null && i >= (i2 = cb6Var.k2) && i <= arrayList.size() + i2) {
            return 9;
        }
        int i3 = cb6Var.Y1;
        return (i3 == 5 || i3 == 11 || i3 == 34) ? 4 : 1;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        cb6 cb6Var = this.c;
        int i2 = cb6Var.Y1;
        HashSet hashSet = cb6Var.p2;
        int i3 = fh9Var.f;
        View view = fh9Var.a;
        if (i3 == 1) {
            TLRPC.Chat chat = (TLRPC.Chat) cb6Var.Z1.get(i - cb6Var.f2);
            nb nbVar = (nb) view;
            TLRPC.Chat currentChannel = nbVar.getCurrentChannel();
            nbVar.a(chat, false);
            nbVar.r.a(hashSet.contains(chat), currentChannel == chat);
            return;
        }
        if (i3 != 9) {
            if (i3 == 3) {
                wl5 wl5Var = (wl5) view;
                if (i2 != 11 && i2 != 34) {
                    if (i2 == 2) {
                        wl5Var.setText(ii6.M0(2131742248, null));
                        return;
                    } else {
                        wl5Var.setText(ii6.M0(2131748751, null));
                        return;
                    }
                }
                if (cb6Var.P1) {
                    wl5Var.setText(ii6.M0(2131752368, null));
                    return;
                } else if (cb6Var.s2.size() == 1) {
                    wl5Var.setText(ii6.M0(2131752365, null));
                    return;
                } else {
                    wl5Var.setText(ii6.M0(2131752364, null));
                    return;
                }
            }
            if (i3 == 4) {
                kj5 kj5Var = (kj5) view;
                if (i2 == 5) {
                    TLRPC.Chat chat2 = (TLRPC.Chat) cb6Var.q2.get(i - cb6Var.f2);
                    kj5Var.e(chat2, chat2.title, (String) cb6Var.r2.get(i - cb6Var.f2), ((float) i) != ((float) cb6Var.g2) - 1.0f);
                    kj5Var.c(hashSet.contains(chat2), false);
                    return;
                } else {
                    if (i2 == 11 || i2 == 34) {
                        TLRPC.User user = (TLRPC.User) cb6Var.s2.get(i - cb6Var.f2);
                        ArrayList arrayList = cb6Var.t2;
                        boolean z = arrayList != null && arrayList.contains(Long.valueOf(user.id));
                        TL_account.requirementToContactPremium requirementtocontactpremium = z ? new TL_account.requirementToContactPremium() : null;
                        kj5Var.S = true;
                        kj5Var.R = requirementtocontactpremium;
                        kj5Var.g();
                        kj5Var.e(user, by2.m(0, user.first_name, user.last_name), z ? ii6.M0(2131748847, null) : ii6.d0(cb6Var.a, user, null, null), ((float) i) != ((float) cb6Var.g2) - 1.0f);
                        kj5Var.c(hashSet.contains(user), false);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        int i4 = i - cb6Var.k2;
        ArrayList arrayList2 = cb6Var.l2;
        if (arrayList2 == null || i4 < 0 || i4 >= arrayList2.size()) {
            return;
        }
        xa6 xa6Var = (xa6) view;
        wa6 wa6Var = (wa6) cb6Var.l2.get(i4);
        sp0 sp0Var = xa6Var.c;
        ImageView imageView = xa6Var.a;
        wva wvaVar = xa6Var.b;
        if (wa6Var instanceof va6) {
            xa6Var.f = (va6) wa6Var;
            xa6Var.e = null;
            imageView.setVisibility(8);
            wvaVar.setVisibility(8);
            sp0Var.setVisibility(0);
            wva wvaVar2 = xa6Var.d;
            va6 va6Var = xa6Var.f;
            wvaVar2.l(ii6.G(va6Var.g, va6Var.h ? "BoostLevelUnlocks" : "BoostLevel", new Object[0]), false);
            return;
        }
        if (wa6Var != null) {
            xa6Var.f = null;
            xa6Var.e = wa6Var;
            imageView.setVisibility(0);
            imageView.setImageResource(xa6Var.e.a);
            wvaVar.setVisibility(0);
            wa6 wa6Var2 = xa6Var.e;
            if (wa6Var2.d != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(xa6Var.e.d);
                sb.append("_");
                int i5 = xa6Var.e.e;
                ii6.D0();
                sb.append(ii6.f1(ii6.D0().A.a(i5)));
                String N0 = ii6.N0(sb.toString());
                if (N0.startsWith("LOC_ERR")) {
                    N0 = ii6.N0(xa6Var.e.d + "_other");
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
                int indexOf = N0.indexOf("%d");
                if (indexOf >= 0) {
                    spannableStringBuilder = new SpannableStringBuilder(N0);
                    SpannableString spannableString = new SpannableString(qs9.k(new StringBuilder(), xa6Var.e.e, ""));
                    spannableString.setSpan(new fic(bm.o()), 0, spannableString.length(), 33);
                    spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                }
                wvaVar.l(spannableStringBuilder, false);
            } else {
                String M0 = ii6.M0(wa6Var2.b, null);
                if (xa6Var.e.c != null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                    int indexOf2 = M0.indexOf("%s");
                    if (indexOf2 >= 0) {
                        spannableStringBuilder2 = new SpannableStringBuilder(M0);
                        SpannableString spannableString2 = new SpannableString(xa6Var.e.c);
                        spannableString2.setSpan(new fic(bm.o()), 0, spannableString2.length(), 33);
                        spannableStringBuilder2.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                    }
                    wvaVar.l(spannableStringBuilder2, false);
                } else {
                    wvaVar.l(M0, false);
                }
            }
            sp0Var.setVisibility(8);
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        ViewGroup nbVar;
        View view;
        Context context = viewGroup.getContext();
        final byte b = 0;
        cb6 cb6Var = this.c;
        switch (i) {
            case 1:
                nbVar = new nb(context, new ta6(this), true, 9);
                view = nbVar;
                break;
            case 2:
                int i2 = eyb.U6;
                View amaVar = new ama(context, eyb.u0(i2, cb6Var.H0), 0);
                gzb.h(i2, cb6Var.H0, amaVar);
                view = amaVar;
                break;
            case 3:
                View wl5Var = new wl5(context);
                wl5Var.setPadding(0, 0, 0, bm.M(8.0f));
                view = wl5Var;
                break;
            case 4:
                View kj5Var = new kj5(1, 0, cb6Var.H0, context, false, false);
                int i3 = cb6Var.s0;
                kj5Var.setPadding(i3, 0, i3, 0);
                view = kj5Var;
                break;
            case 5:
                ro4 ro4Var = new ro4(context, null);
                ro4Var.setViewType(cb6Var.Y1 == 2 ? 22 : 21);
                ro4Var.setIsSingleCell(true);
                ro4Var.setIgnoreHeightCheck(true);
                ro4Var.setItemsCount(10);
                view = ro4Var;
                break;
            case 6:
                view = new n82(cb6Var.getContext(), (byte) 11);
                break;
            case 7:
                nbVar = new FrameLayout(cb6Var.getContext());
                nbVar.setPadding(bm.M(6.0f) + cb6Var.s0, 0, bm.M(6.0f) + cb6Var.s0, 0);
                TextView textView = new TextView(context);
                if (cb6Var.H2 == null && bf2.N(cb6Var.Z0())) {
                    cb6Var.H2 = new g86(this, (byte) 2);
                }
                textView.setPadding(bm.M(18.0f), bm.M(13.0f), bm.M(cb6Var.H2 == null ? 18.0f : 50.0f), bm.M(13.0f));
                textView.setTextSize(1, 16.0f);
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setSingleLine(true);
                nbVar.addView(textView, j3f.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                int M = bm.M(8.0f);
                int i4 = eyb.Y6;
                int u0 = eyb.u0(i4, cb6Var.H0);
                int i5 = eyb.c6;
                int o = hp2.o(eyb.u0(i5, cb6Var.H0), 76);
                xv9 g0 = eyb.g0(M, M, M, M, u0, o, o);
                czb M2 = gzb.M(i4);
                czb g = gzb.g(i5, 76);
                ayb aybVar = cb6Var.H0;
                textView.setBackground(g0);
                gzb.j(textView, g0, M2, g, aybVar);
                gzb.X(textView, eyb.A6, cb6Var.H0);
                final byte b2 = 2;
                textView.setOnClickListener(new View.OnClickListener(this) { // from class: sa6
                    public final /* synthetic */ ua6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b2;
                        ua6 ua6Var = this.b;
                        switch (b3) {
                            case 0:
                                cb6 cb6Var2 = ua6Var.c;
                                mo0.y0(cb6Var2.n1, cb6Var2.H0, cb6Var2.R1, null);
                                break;
                            case 1:
                                cb6 cb6Var3 = ua6Var.c;
                                bm.g(cb6Var3.W0());
                                cb6Var3.dismiss();
                                break;
                            case 2:
                                bm.g(ua6Var.c.W0());
                                break;
                            default:
                                cb6 cb6Var4 = ua6Var.c;
                                cb6Var4.H2.run();
                                cb6Var4.dismiss();
                                break;
                        }
                    }
                });
                if (cb6Var.H2 != null) {
                    ImageView imageView = new ImageView(cb6Var.getContext());
                    imageView.setImageResource(R.drawable.msg_stats);
                    gzb.s(imageView, eyb.d5, cb6Var.H0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                    int M3 = bm.M(20.0f);
                    int o2 = hp2.o(eyb.u0(i5, cb6Var.H0), 76);
                    xv9 g02 = eyb.g0(M3, M3, M3, M3, 0, o2, o2);
                    czb g2 = gzb.g(i5, 76);
                    ayb aybVar2 = cb6Var.H0;
                    imageView.setBackground(g02);
                    gzb.j(imageView, g02, null, g2, aybVar2);
                    nbVar.addView(imageView, j3f.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                    final byte b3 = 3;
                    imageView.setOnClickListener(new View.OnClickListener(this) { // from class: sa6
                        public final /* synthetic */ ua6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b32 = b3;
                            ua6 ua6Var = this.b;
                            switch (b32) {
                                case 0:
                                    cb6 cb6Var2 = ua6Var.c;
                                    mo0.y0(cb6Var2.n1, cb6Var2.H0, cb6Var2.R1, null);
                                    break;
                                case 1:
                                    cb6 cb6Var3 = ua6Var.c;
                                    bm.g(cb6Var3.W0());
                                    cb6Var3.dismiss();
                                    break;
                                case 2:
                                    bm.g(ua6Var.c.W0());
                                    break;
                                default:
                                    cb6 cb6Var4 = ua6Var.c;
                                    cb6Var4.H2.run();
                                    cb6Var4.dismiss();
                                    break;
                            }
                        }
                    });
                }
                textView.setText(cb6Var.W0());
                textView.setGravity(17);
                view = nbVar;
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setPadding(bm.M(6.0f) + cb6Var.s0, 0, bm.M(6.0f) + cb6Var.s0, 0);
                linearLayout.setOrientation(1);
                mo6 mo6Var = new mo6(context);
                gd6 gd6Var = new gd6(context, null);
                SpannableStringBuilder V2 = bm.V2(ii6.M0(cb6Var.d1() ? 2131753176 : 2131753177, null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ii6.M0(2131753175, null));
                spannableStringBuilder.setSpan(new j41(this, (byte) 8), 0, spannableStringBuilder.length(), 33);
                SpannableString spannableString = new SpannableString(">");
                Drawable mutate = cb6Var.getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
                int i6 = eyb.Rc;
                mutate.setColorFilter(new PorterDuffColorFilter(i6, PorterDuff.Mode.SRC_IN));
                ip2 ip2Var = new ip2(0, mutate);
                ip2Var.a(i6);
                ip2Var.c(bm.M(18.0f));
                ip2Var.F = bm.M(11.0f);
                ip2Var.r = -bm.M(5.0f);
                spannableString.setSpan(ip2Var, 0, spannableString.length(), 33);
                gd6Var.setText(TextUtils.concat(V2, " ", bm.J2(spannableStringBuilder, spannableString, ">")));
                gd6Var.setTextSize(1, 14.0f);
                gd6Var.setLineSpacing(bm.M(3.0f), 1.0f);
                ayb aybVar3 = cb6Var.H0;
                if (aybVar3 instanceof s83) {
                    gzb.X(gd6Var, eyb.s6, aybVar3);
                } else {
                    gzb.X(gd6Var, eyb.A6, aybVar3);
                }
                gd6Var.setGravity(1);
                gd6Var.setOnClickListener(new View.OnClickListener(this) { // from class: sa6
                    public final /* synthetic */ ua6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b32 = b;
                        ua6 ua6Var = this.b;
                        switch (b32) {
                            case 0:
                                cb6 cb6Var2 = ua6Var.c;
                                mo0.y0(cb6Var2.n1, cb6Var2.H0, cb6Var2.R1, null);
                                break;
                            case 1:
                                cb6 cb6Var3 = ua6Var.c;
                                bm.g(cb6Var3.W0());
                                cb6Var3.dismiss();
                                break;
                            case 2:
                                bm.g(ua6Var.c.W0());
                                break;
                            default:
                                cb6 cb6Var4 = ua6Var.c;
                                cb6Var4.H2.run();
                                cb6Var4.dismiss();
                                break;
                        }
                    }
                });
                mo6Var.setOnClickListener(new rg5(gd6Var, (byte) 20));
                if (cb6Var.e1()) {
                    final byte b4 = 1;
                    o61 o61Var = new o61(cb6Var.H0, context, true);
                    o61Var.i(ii6.M0(2131751726, null), false, true);
                    o61Var.setOnClickListener(new View.OnClickListener(this) { // from class: sa6
                        public final /* synthetic */ ua6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b32 = b4;
                            ua6 ua6Var = this.b;
                            switch (b32) {
                                case 0:
                                    cb6 cb6Var2 = ua6Var.c;
                                    mo0.y0(cb6Var2.n1, cb6Var2.H0, cb6Var2.R1, null);
                                    break;
                                case 1:
                                    cb6 cb6Var3 = ua6Var.c;
                                    bm.g(cb6Var3.W0());
                                    cb6Var3.dismiss();
                                    break;
                                case 2:
                                    bm.g(ua6Var.c.W0());
                                    break;
                                default:
                                    cb6 cb6Var4 = ua6Var.c;
                                    cb6Var4.H2.run();
                                    cb6Var4.dismiss();
                                    break;
                            }
                        }
                    });
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.addView(cb6Var.x2, j3f.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                    linearLayout2.addView(o61Var, j3f.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                    linearLayout.addView(linearLayout2, j3f.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                } else {
                    linearLayout.addView(cb6Var.w2, j3f.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                }
                linearLayout.addView(mo6Var, j3f.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                linearLayout.addView(gd6Var, j3f.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                view = linearLayout;
                break;
            case 9:
                view = new xa6(cb6Var, context, cb6Var.H0);
                break;
            default:
                ab6 ab6Var = new ab6(cb6Var, context);
                cb6Var.U1 = ab6Var;
                view = ab6Var;
                break;
        }
        return e37.h(view, view, -1, -2);
    }
}
