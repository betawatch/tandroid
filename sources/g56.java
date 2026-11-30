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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class g56 extends k99 {
    public final /* synthetic */ o56 c;

    public g56(o56 o56Var) {
        this.c = o56Var;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        o56 o56Var = this.c;
        int i = o56Var.c2;
        if ((i == 11 || i == 34) && !o56Var.T1) {
            return false;
        }
        int i2 = na9Var.f;
        return i2 == 1 || i2 == 4;
    }

    @Override // r99
    public final int b() {
        return this.c.f2;
    }

    @Override // r99
    public final int d(int i) {
        int i2;
        o56 o56Var = this.c;
        if (o56Var.g2 == i) {
            return 0;
        }
        if (o56Var.h2 == i) {
            return 2;
        }
        if (o56Var.i2 == i) {
            return 3;
        }
        if (o56Var.l2 == i) {
            return 5;
        }
        if (o56Var.m2 == i) {
            return 6;
        }
        if (o56Var.U1 == i) {
            return 7;
        }
        if (o56Var.n2 == i) {
            return 8;
        }
        ArrayList arrayList = o56Var.p2;
        if (arrayList != null && i >= (i2 = o56Var.o2) && i <= arrayList.size() + i2) {
            return 9;
        }
        int i3 = o56Var.c2;
        return (i3 == 5 || i3 == 11 || i3 == 34) ? 4 : 1;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        o56 o56Var = this.c;
        int i2 = o56Var.c2;
        HashSet hashSet = o56Var.t2;
        int i3 = na9Var.f;
        View view = na9Var.a;
        if (i3 == 1) {
            TLRPC.Chat chat = (TLRPC.Chat) o56Var.d2.get(i - o56Var.j2);
            jb jbVar = (jb) view;
            TLRPC.Chat currentChannel = jbVar.getCurrentChannel();
            jbVar.a(chat, false);
            jbVar.r.a(hashSet.contains(chat), currentChannel == chat);
            return;
        }
        if (i3 != 9) {
            if (i3 == 3) {
                kg5 kg5Var = (kg5) view;
                if (i2 != 11 && i2 != 34) {
                    if (i2 == 2) {
                        kg5Var.setText(sc6.M0(2131742414, null));
                        return;
                    } else {
                        kg5Var.setText(sc6.M0(2131748779, null));
                        return;
                    }
                }
                if (o56Var.T1) {
                    kg5Var.setText(sc6.M0(2131752366, null));
                    return;
                } else if (o56Var.w2.size() == 1) {
                    kg5Var.setText(sc6.M0(2131752363, null));
                    return;
                } else {
                    kg5Var.setText(sc6.M0(2131752362, null));
                    return;
                }
            }
            if (i3 == 4) {
                zd5 zd5Var = (zd5) view;
                if (i2 == 5) {
                    TLRPC.Chat chat2 = (TLRPC.Chat) o56Var.u2.get(i - o56Var.j2);
                    zd5Var.e(chat2, chat2.title, (String) o56Var.v2.get(i - o56Var.j2), ((float) i) != ((float) o56Var.k2) - 1.0f);
                    zd5Var.c(hashSet.contains(chat2), false);
                    return;
                } else {
                    if (i2 == 11 || i2 == 34) {
                        TLRPC.User user = (TLRPC.User) o56Var.w2.get(i - o56Var.j2);
                        ArrayList arrayList = o56Var.x2;
                        boolean z = arrayList != null && arrayList.contains(Long.valueOf(user.id));
                        TL_account.requirementToContactPremium requirementtocontactpremium = z ? new TL_account.requirementToContactPremium() : null;
                        zd5Var.S = true;
                        zd5Var.R = requirementtocontactpremium;
                        zd5Var.g();
                        zd5Var.e(user, uv2.m(0, user.first_name, user.last_name), z ? sc6.M0(2131748872, null) : sc6.d0(o56Var.a, user, null, null), ((float) i) != ((float) o56Var.k2) - 1.0f);
                        zd5Var.c(hashSet.contains(user), false);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        int i4 = i - o56Var.o2;
        ArrayList arrayList2 = o56Var.p2;
        if (arrayList2 == null || i4 < 0 || i4 >= arrayList2.size()) {
            return;
        }
        j56 j56Var = (j56) view;
        i56 i56Var = (i56) o56Var.p2.get(i4);
        jo0 jo0Var = j56Var.c;
        ImageView imageView = j56Var.a;
        qoa qoaVar = j56Var.b;
        if (i56Var instanceof h56) {
            j56Var.f = (h56) i56Var;
            j56Var.e = null;
            imageView.setVisibility(8);
            qoaVar.setVisibility(8);
            jo0Var.setVisibility(0);
            qoa qoaVar2 = j56Var.d;
            h56 h56Var = j56Var.f;
            qoaVar2.l(sc6.G(h56Var.g, h56Var.h ? "BoostLevelUnlocks" : "BoostLevel", new Object[0]), false);
            return;
        }
        if (i56Var != null) {
            j56Var.f = null;
            j56Var.e = i56Var;
            imageView.setVisibility(0);
            imageView.setImageResource(j56Var.e.a);
            qoaVar.setVisibility(0);
            i56 i56Var2 = j56Var.e;
            if (i56Var2.d != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(j56Var.e.d);
                sb.append("_");
                int i5 = j56Var.e.e;
                sc6.D0();
                sb.append(sc6.f1(sc6.D0().A.a(i5)));
                String N0 = sc6.N0(sb.toString());
                if (N0.startsWith("LOC_ERR")) {
                    N0 = sc6.N0(j56Var.e.d + "_other");
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
                int indexOf = N0.indexOf("%d");
                if (indexOf >= 0) {
                    spannableStringBuilder = new SpannableStringBuilder(N0);
                    SpannableString spannableString = new SpannableString(ck9.l(new StringBuilder(), j56Var.e.e, ""));
                    spannableString.setSpan(new qac(gl.o()), 0, spannableString.length(), 33);
                    spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                }
                qoaVar.l(spannableStringBuilder, false);
            } else {
                String M0 = sc6.M0(i56Var2.b, null);
                if (j56Var.e.c != null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                    int indexOf2 = M0.indexOf("%s");
                    if (indexOf2 >= 0) {
                        spannableStringBuilder2 = new SpannableStringBuilder(M0);
                        SpannableString spannableString2 = new SpannableString(j56Var.e.c);
                        spannableString2.setSpan(new qac(gl.o()), 0, spannableString2.length(), 33);
                        spannableStringBuilder2.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                    }
                    qoaVar.l(spannableStringBuilder2, false);
                } else {
                    qoaVar.l(M0, false);
                }
            }
            jo0Var.setVisibility(8);
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        ViewGroup jbVar;
        View view;
        Context context = viewGroup.getContext();
        final byte b = 0;
        o56 o56Var = this.c;
        switch (i) {
            case 1:
                jbVar = new jb(context, new f56(this), true, 9);
                view = jbVar;
                break;
            case 2:
                int i2 = pqb.a7;
                View efaVar = new efa(context, pqb.v0(i2, o56Var.J0), 0);
                nrb.h(i2, o56Var.J0, efaVar);
                view = efaVar;
                break;
            case 3:
                View kg5Var = new kg5(context);
                kg5Var.setPadding(0, 0, 0, gl.M(8.0f));
                view = kg5Var;
                break;
            case 4:
                View zd5Var = new zd5(1, 0, o56Var.J0, context, false, false);
                int i3 = o56Var.u0;
                zd5Var.setPadding(i3, 0, i3, 0);
                view = zd5Var;
                break;
            case 5:
                pl4 pl4Var = new pl4(context, null);
                pl4Var.setViewType(o56Var.c2 == 2 ? 22 : 21);
                pl4Var.setIsSingleCell(true);
                pl4Var.setIgnoreHeightCheck(true);
                pl4Var.setItemsCount(10);
                view = pl4Var;
                break;
            case 6:
                view = new z62(o56Var.getContext(), (byte) 11);
                break;
            case 7:
                final byte b2 = 2;
                jbVar = new FrameLayout(o56Var.getContext());
                jbVar.setPadding(gl.M(6.0f) + o56Var.u0, 0, gl.M(6.0f) + o56Var.u0, 0);
                TextView textView = new TextView(context);
                if (o56Var.L2 == null && fd2.N(o56Var.f1())) {
                    o56Var.L2 = new ib5(this, (byte) 24);
                }
                textView.setPadding(gl.M(18.0f), gl.M(13.0f), gl.M(o56Var.L2 == null ? 18.0f : 50.0f), gl.M(13.0f));
                textView.setTextSize(1, 16.0f);
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setSingleLine(true);
                jbVar.addView(textView, que.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                int M = gl.M(8.0f);
                int i4 = pqb.e7;
                int v0 = pqb.v0(i4, o56Var.J0);
                int i5 = pqb.i6;
                int o = en2.o(pqb.v0(i5, o56Var.J0), 76);
                hf0 i0 = pqb.i0(M, M, M, M, v0, o, o);
                jrb M2 = nrb.M(i4);
                jrb g = nrb.g(i5, 76);
                kqb kqbVar = o56Var.J0;
                textView.setBackground(i0);
                nrb.j(textView, i0, M2, g, kqbVar);
                nrb.X(textView, pqb.G6, o56Var.J0);
                textView.setOnClickListener(new View.OnClickListener(this) { // from class: e56
                    public final /* synthetic */ g56 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b2;
                        g56 g56Var = this.b;
                        switch (b3) {
                            case 0:
                                o56 o56Var2 = g56Var.c;
                                dn0.E0(o56Var2.r1, o56Var2.J0, o56Var2.V1, null);
                                break;
                            case 1:
                                o56 o56Var3 = g56Var.c;
                                gl.g(o56Var3.c1());
                                o56Var3.dismiss();
                                break;
                            case 2:
                                gl.g(g56Var.c.c1());
                                break;
                            default:
                                o56 o56Var4 = g56Var.c;
                                o56Var4.L2.run();
                                o56Var4.dismiss();
                                break;
                        }
                    }
                });
                if (o56Var.L2 != null) {
                    ImageView imageView = new ImageView(o56Var.getContext());
                    imageView.setImageResource(R.drawable.msg_stats);
                    nrb.s(imageView, pqb.j5, o56Var.J0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
                    int M3 = gl.M(20.0f);
                    int o2 = en2.o(pqb.v0(i5, o56Var.J0), 76);
                    hf0 i02 = pqb.i0(M3, M3, M3, M3, 0, o2, o2);
                    jrb g2 = nrb.g(i5, 76);
                    kqb kqbVar2 = o56Var.J0;
                    imageView.setBackground(i02);
                    nrb.j(imageView, i02, null, g2, kqbVar2);
                    jbVar.addView(imageView, que.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                    final byte b3 = 3;
                    imageView.setOnClickListener(new View.OnClickListener(this) { // from class: e56
                        public final /* synthetic */ g56 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b32 = b3;
                            g56 g56Var = this.b;
                            switch (b32) {
                                case 0:
                                    o56 o56Var2 = g56Var.c;
                                    dn0.E0(o56Var2.r1, o56Var2.J0, o56Var2.V1, null);
                                    break;
                                case 1:
                                    o56 o56Var3 = g56Var.c;
                                    gl.g(o56Var3.c1());
                                    o56Var3.dismiss();
                                    break;
                                case 2:
                                    gl.g(g56Var.c.c1());
                                    break;
                                default:
                                    o56 o56Var4 = g56Var.c;
                                    o56Var4.L2.run();
                                    o56Var4.dismiss();
                                    break;
                            }
                        }
                    });
                }
                textView.setText(o56Var.c1());
                textView.setGravity(17);
                view = jbVar;
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setPadding(gl.M(6.0f) + o56Var.u0, 0, gl.M(6.0f) + o56Var.u0, 0);
                linearLayout.setOrientation(1);
                wi6 wi6Var = new wi6(context);
                s76 s76Var = new s76(context, null);
                SpannableStringBuilder T2 = gl.T2(sc6.M0(o56Var.j1() ? 2131753174 : 2131753175, null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.M0(2131753173, null));
                spannableStringBuilder.setSpan(new b31(this, (byte) 7), 0, spannableStringBuilder.length(), 33);
                SpannableString spannableString = new SpannableString(">");
                Drawable mutate = o56Var.getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
                int i6 = pqb.Xc;
                mutate.setColorFilter(new PorterDuffColorFilter(i6, PorterDuff.Mode.SRC_IN));
                fn2 fn2Var = new fn2(0, mutate);
                fn2Var.a(i6);
                fn2Var.c(gl.M(18.0f));
                fn2Var.F = gl.M(11.0f);
                fn2Var.r = -gl.M(5.0f);
                spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
                s76Var.setText(TextUtils.concat(T2, " ", gl.H2(spannableStringBuilder, spannableString, ">")));
                s76Var.setTextSize(1, 14.0f);
                s76Var.setLineSpacing(gl.M(3.0f), 1.0f);
                kqb kqbVar3 = o56Var.J0;
                if (kqbVar3 instanceof g63) {
                    nrb.X(s76Var, pqb.y6, kqbVar3);
                } else {
                    nrb.X(s76Var, pqb.G6, kqbVar3);
                }
                final byte b4 = 1;
                s76Var.setGravity(1);
                s76Var.setOnClickListener(new View.OnClickListener(this) { // from class: e56
                    public final /* synthetic */ g56 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b32 = b;
                        g56 g56Var = this.b;
                        switch (b32) {
                            case 0:
                                o56 o56Var2 = g56Var.c;
                                dn0.E0(o56Var2.r1, o56Var2.J0, o56Var2.V1, null);
                                break;
                            case 1:
                                o56 o56Var3 = g56Var.c;
                                gl.g(o56Var3.c1());
                                o56Var3.dismiss();
                                break;
                            case 2:
                                gl.g(g56Var.c.c1());
                                break;
                            default:
                                o56 o56Var4 = g56Var.c;
                                o56Var4.L2.run();
                                o56Var4.dismiss();
                                break;
                        }
                    }
                });
                wi6Var.setOnClickListener(new qb5(s76Var, (byte) 17));
                if (o56Var.k1()) {
                    d51 d51Var = new d51(o56Var.J0, context, true);
                    d51Var.i(sc6.M0(2131751724, null), false, true);
                    d51Var.setOnClickListener(new View.OnClickListener(this) { // from class: e56
                        public final /* synthetic */ g56 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b32 = b4;
                            g56 g56Var = this.b;
                            switch (b32) {
                                case 0:
                                    o56 o56Var2 = g56Var.c;
                                    dn0.E0(o56Var2.r1, o56Var2.J0, o56Var2.V1, null);
                                    break;
                                case 1:
                                    o56 o56Var3 = g56Var.c;
                                    gl.g(o56Var3.c1());
                                    o56Var3.dismiss();
                                    break;
                                case 2:
                                    gl.g(g56Var.c.c1());
                                    break;
                                default:
                                    o56 o56Var4 = g56Var.c;
                                    o56Var4.L2.run();
                                    o56Var4.dismiss();
                                    break;
                            }
                        }
                    });
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.addView(o56Var.B2, que.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                    linearLayout2.addView(d51Var, que.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                    linearLayout.addView(linearLayout2, que.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                } else {
                    linearLayout.addView(o56Var.A2, que.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                }
                linearLayout.addView(wi6Var, que.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                linearLayout.addView(s76Var, que.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                view = linearLayout;
                break;
            case 9:
                view = new j56(o56Var, context, o56Var.J0);
                break;
            default:
                m56 m56Var = new m56(o56Var, context);
                o56Var.Y1 = m56Var;
                view = m56Var;
                break;
        }
        return uv6.h(view, view, -1, -2);
    }
}
