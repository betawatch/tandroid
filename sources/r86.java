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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class r86 extends be9 {
    public final /* synthetic */ z86 c;

    public r86(z86 z86Var) {
        this.c = z86Var;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        z86 z86Var = this.c;
        int i = z86Var.Y1;
        if ((i == 11 || i == 34) && !z86Var.P1) {
            return false;
        }
        int i2 = ef9Var.f;
        return i2 == 1 || i2 == 4;
    }

    @Override // ie9
    public final int b() {
        return this.c.b2;
    }

    @Override // ie9
    public final int d(int i) {
        int i2;
        z86 z86Var = this.c;
        if (z86Var.c2 == i) {
            return 0;
        }
        if (z86Var.d2 == i) {
            return 2;
        }
        if (z86Var.e2 == i) {
            return 3;
        }
        if (z86Var.h2 == i) {
            return 5;
        }
        if (z86Var.i2 == i) {
            return 6;
        }
        if (z86Var.Q1 == i) {
            return 7;
        }
        if (z86Var.j2 == i) {
            return 8;
        }
        ArrayList arrayList = z86Var.l2;
        if (arrayList != null && i >= (i2 = z86Var.k2) && i <= arrayList.size() + i2) {
            return 9;
        }
        int i3 = z86Var.Y1;
        return (i3 == 5 || i3 == 11 || i3 == 34) ? 4 : 1;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        z86 z86Var = this.c;
        int i2 = z86Var.Y1;
        HashSet hashSet = z86Var.p2;
        int i3 = ef9Var.f;
        View view = ef9Var.a;
        if (i3 == 1) {
            TLRPC.Chat chat = (TLRPC.Chat) z86Var.Z1.get(i - z86Var.f2);
            mb mbVar = (mb) view;
            TLRPC.Chat currentChannel = mbVar.getCurrentChannel();
            mbVar.a(chat, false);
            mbVar.r.a(hashSet.contains(chat), currentChannel == chat);
            return;
        }
        if (i3 != 9) {
            if (i3 == 3) {
                vj5 vj5Var = (vj5) view;
                if (i2 != 11 && i2 != 34) {
                    if (i2 == 2) {
                        vj5Var.setText(fg6.M0(2131742291, null));
                        return;
                    } else {
                        vj5Var.setText(fg6.M0(2131748777, null));
                        return;
                    }
                }
                if (z86Var.P1) {
                    vj5Var.setText(fg6.M0(2131752367, null));
                    return;
                } else if (z86Var.s2.size() == 1) {
                    vj5Var.setText(fg6.M0(2131752364, null));
                    return;
                } else {
                    vj5Var.setText(fg6.M0(2131752363, null));
                    return;
                }
            }
            if (i3 == 4) {
                jh5 jh5Var = (jh5) view;
                if (i2 == 5) {
                    TLRPC.Chat chat2 = (TLRPC.Chat) z86Var.q2.get(i - z86Var.f2);
                    jh5Var.e(chat2, chat2.title, (String) z86Var.r2.get(i - z86Var.f2), ((float) i) != ((float) z86Var.g2) - 1.0f);
                    jh5Var.c(hashSet.contains(chat2), false);
                    return;
                } else {
                    if (i2 == 11 || i2 == 34) {
                        TLRPC.User user = (TLRPC.User) z86Var.s2.get(i - z86Var.f2);
                        ArrayList arrayList = z86Var.t2;
                        boolean z = arrayList != null && arrayList.contains(Long.valueOf(user.id));
                        TL_account.requirementToContactPremium requirementtocontactpremium = z ? new TL_account.requirementToContactPremium() : null;
                        jh5Var.S = true;
                        jh5Var.R = requirementtocontactpremium;
                        jh5Var.g();
                        jh5Var.e(user, nx2.m(0, user.first_name, user.last_name), z ? fg6.M0(2131748873, null) : fg6.d0(z86Var.a, user, null, null), ((float) i) != ((float) z86Var.g2) - 1.0f);
                        jh5Var.c(hashSet.contains(user), false);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        int i4 = i - z86Var.k2;
        ArrayList arrayList2 = z86Var.l2;
        if (arrayList2 == null || i4 < 0 || i4 >= arrayList2.size()) {
            return;
        }
        u86 u86Var = (u86) view;
        t86 t86Var = (t86) z86Var.l2.get(i4);
        mp0 mp0Var = u86Var.c;
        ImageView imageView = u86Var.a;
        tta ttaVar = u86Var.b;
        if (t86Var instanceof s86) {
            u86Var.f = (s86) t86Var;
            u86Var.e = null;
            imageView.setVisibility(8);
            ttaVar.setVisibility(8);
            mp0Var.setVisibility(0);
            tta ttaVar2 = u86Var.d;
            s86 s86Var = u86Var.f;
            ttaVar2.l(fg6.G(s86Var.g, s86Var.h ? "BoostLevelUnlocks" : "BoostLevel", new Object[0]), false);
            return;
        }
        if (t86Var != null) {
            u86Var.f = null;
            u86Var.e = t86Var;
            imageView.setVisibility(0);
            imageView.setImageResource(u86Var.e.a);
            ttaVar.setVisibility(0);
            t86 t86Var2 = u86Var.e;
            if (t86Var2.d != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(u86Var.e.d);
                sb.append("_");
                int i5 = u86Var.e.e;
                fg6.D0();
                sb.append(fg6.f1(fg6.D0().A.a(i5)));
                String N0 = fg6.N0(sb.toString());
                if (N0.startsWith("LOC_ERR")) {
                    N0 = fg6.N0(u86Var.e.d + "_other");
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
                int indexOf = N0.indexOf("%d");
                if (indexOf >= 0) {
                    spannableStringBuilder = new SpannableStringBuilder(N0);
                    SpannableString spannableString = new SpannableString(to9.l(new StringBuilder(), u86Var.e.e, ""));
                    spannableString.setSpan(new vfc(ul.o()), 0, spannableString.length(), 33);
                    spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                }
                ttaVar.l(spannableStringBuilder, false);
            } else {
                String M0 = fg6.M0(t86Var2.b, null);
                if (u86Var.e.c != null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                    int indexOf2 = M0.indexOf("%s");
                    if (indexOf2 >= 0) {
                        spannableStringBuilder2 = new SpannableStringBuilder(M0);
                        SpannableString spannableString2 = new SpannableString(u86Var.e.c);
                        spannableString2.setSpan(new vfc(ul.o()), 0, spannableString2.length(), 33);
                        spannableStringBuilder2.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                    }
                    ttaVar.l(spannableStringBuilder2, false);
                } else {
                    ttaVar.l(M0, false);
                }
            }
            mp0Var.setVisibility(8);
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        ViewGroup mbVar;
        View view;
        Context context = viewGroup.getContext();
        final byte b = 0;
        z86 z86Var = this.c;
        switch (i) {
            case 1:
                mbVar = new mb(context, new q86(this), true, 9);
                view = mbVar;
                break;
            case 2:
                int i2 = svb.a7;
                View xjaVar = new xja(context, svb.w0(i2, z86Var.H0), 0);
                qwb.h(i2, z86Var.H0, xjaVar);
                view = xjaVar;
                break;
            case 3:
                View vj5Var = new vj5(context);
                vj5Var.setPadding(0, 0, 0, ul.M(8.0f));
                view = vj5Var;
                break;
            case 4:
                View jh5Var = new jh5(1, 0, z86Var.H0, context, false, false);
                int i3 = z86Var.s0;
                jh5Var.setPadding(i3, 0, i3, 0);
                view = jh5Var;
                break;
            case 5:
                wn4 wn4Var = new wn4(context, null);
                wn4Var.setViewType(z86Var.Y1 == 2 ? 22 : 21);
                wn4Var.setIsSingleCell(true);
                wn4Var.setIgnoreHeightCheck(true);
                wn4Var.setItemsCount(10);
                view = wn4Var;
                break;
            case 6:
                view = new m82(z86Var.getContext(), (byte) 11);
                break;
            case 7:
                final byte b2 = 2;
                mbVar = new FrameLayout(z86Var.getContext());
                mbVar.setPadding(ul.M(6.0f) + z86Var.s0, 0, ul.M(6.0f) + z86Var.s0, 0);
                TextView textView = new TextView(context);
                if (z86Var.H2 == null && se2.N(z86Var.Z0())) {
                    z86Var.H2 = new dd5(this, (byte) 29);
                }
                textView.setPadding(ul.M(18.0f), ul.M(13.0f), ul.M(z86Var.H2 == null ? 18.0f : 50.0f), ul.M(13.0f));
                textView.setTextSize(1, 16.0f);
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setSingleLine(true);
                mbVar.addView(textView, n0f.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                int M = ul.M(8.0f);
                int i4 = svb.e7;
                int w0 = svb.w0(i4, z86Var.H0);
                int i5 = svb.i6;
                int o = qo2.o(svb.w0(i5, z86Var.H0), 76);
                kg0 i0 = svb.i0(M, M, M, M, w0, o, o);
                mwb M2 = qwb.M(i4);
                mwb g = qwb.g(i5, 76);
                nvb nvbVar = z86Var.H0;
                textView.setBackground(i0);
                qwb.j(textView, i0, M2, g, nvbVar);
                qwb.X(textView, svb.G6, z86Var.H0);
                textView.setOnClickListener(new View.OnClickListener(this) { // from class: p86
                    public final /* synthetic */ r86 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b2;
                        r86 r86Var = this.b;
                        switch (b3) {
                            case 0:
                                z86 z86Var2 = r86Var.c;
                                go0.y0(z86Var2.n1, z86Var2.H0, z86Var2.R1, null);
                                break;
                            case 1:
                                z86 z86Var3 = r86Var.c;
                                ul.g(z86Var3.W0());
                                z86Var3.dismiss();
                                break;
                            case 2:
                                ul.g(r86Var.c.W0());
                                break;
                            default:
                                z86 z86Var4 = r86Var.c;
                                z86Var4.H2.run();
                                z86Var4.dismiss();
                                break;
                        }
                    }
                });
                if (z86Var.H2 != null) {
                    ImageView imageView = new ImageView(z86Var.getContext());
                    imageView.setImageResource(R.drawable.msg_stats);
                    qwb.s(imageView, svb.j5, z86Var.H0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
                    int M3 = ul.M(20.0f);
                    int o2 = qo2.o(svb.w0(i5, z86Var.H0), 76);
                    kg0 i02 = svb.i0(M3, M3, M3, M3, 0, o2, o2);
                    mwb g2 = qwb.g(i5, 76);
                    nvb nvbVar2 = z86Var.H0;
                    imageView.setBackground(i02);
                    qwb.j(imageView, i02, null, g2, nvbVar2);
                    mbVar.addView(imageView, n0f.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                    final byte b3 = 3;
                    imageView.setOnClickListener(new View.OnClickListener(this) { // from class: p86
                        public final /* synthetic */ r86 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b32 = b3;
                            r86 r86Var = this.b;
                            switch (b32) {
                                case 0:
                                    z86 z86Var2 = r86Var.c;
                                    go0.y0(z86Var2.n1, z86Var2.H0, z86Var2.R1, null);
                                    break;
                                case 1:
                                    z86 z86Var3 = r86Var.c;
                                    ul.g(z86Var3.W0());
                                    z86Var3.dismiss();
                                    break;
                                case 2:
                                    ul.g(r86Var.c.W0());
                                    break;
                                default:
                                    z86 z86Var4 = r86Var.c;
                                    z86Var4.H2.run();
                                    z86Var4.dismiss();
                                    break;
                            }
                        }
                    });
                }
                textView.setText(z86Var.W0());
                textView.setGravity(17);
                view = mbVar;
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setPadding(ul.M(6.0f) + z86Var.s0, 0, ul.M(6.0f) + z86Var.s0, 0);
                linearLayout.setOrientation(1);
                jm6 jm6Var = new jm6(context);
                db6 db6Var = new db6(context, null);
                SpannableStringBuilder U2 = ul.U2(fg6.M0(z86Var.d1() ? 2131753175 : 2131753176, null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.M0(2131753174, null));
                spannableStringBuilder.setSpan(new e41(this, (byte) 8), 0, spannableStringBuilder.length(), 33);
                SpannableString spannableString = new SpannableString(">");
                Drawable mutate = z86Var.getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
                int i6 = svb.Xc;
                mutate.setColorFilter(new PorterDuffColorFilter(i6, PorterDuff.Mode.SRC_IN));
                ro2 ro2Var = new ro2(0, mutate);
                ro2Var.a(i6);
                ro2Var.c(ul.M(18.0f));
                ro2Var.F = ul.M(11.0f);
                ro2Var.r = -ul.M(5.0f);
                spannableString.setSpan(ro2Var, 0, spannableString.length(), 33);
                db6Var.setText(TextUtils.concat(U2, " ", ul.I2(spannableStringBuilder, spannableString, ">")));
                db6Var.setTextSize(1, 14.0f);
                db6Var.setLineSpacing(ul.M(3.0f), 1.0f);
                nvb nvbVar3 = z86Var.H0;
                if (nvbVar3 instanceof b83) {
                    qwb.X(db6Var, svb.y6, nvbVar3);
                } else {
                    qwb.X(db6Var, svb.G6, nvbVar3);
                }
                final byte b4 = 1;
                db6Var.setGravity(1);
                db6Var.setOnClickListener(new View.OnClickListener(this) { // from class: p86
                    public final /* synthetic */ r86 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b32 = b;
                        r86 r86Var = this.b;
                        switch (b32) {
                            case 0:
                                z86 z86Var2 = r86Var.c;
                                go0.y0(z86Var2.n1, z86Var2.H0, z86Var2.R1, null);
                                break;
                            case 1:
                                z86 z86Var3 = r86Var.c;
                                ul.g(z86Var3.W0());
                                z86Var3.dismiss();
                                break;
                            case 2:
                                ul.g(r86Var.c.W0());
                                break;
                            default:
                                z86 z86Var4 = r86Var.c;
                                z86Var4.H2.run();
                                z86Var4.dismiss();
                                break;
                        }
                    }
                });
                jm6Var.setOnClickListener(new bf5(db6Var, (byte) 17));
                if (z86Var.e1()) {
                    g61 g61Var = new g61(z86Var.H0, context, true);
                    g61Var.i(fg6.M0(2131751725, null), false, true);
                    g61Var.setOnClickListener(new View.OnClickListener(this) { // from class: p86
                        public final /* synthetic */ r86 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b32 = b4;
                            r86 r86Var = this.b;
                            switch (b32) {
                                case 0:
                                    z86 z86Var2 = r86Var.c;
                                    go0.y0(z86Var2.n1, z86Var2.H0, z86Var2.R1, null);
                                    break;
                                case 1:
                                    z86 z86Var3 = r86Var.c;
                                    ul.g(z86Var3.W0());
                                    z86Var3.dismiss();
                                    break;
                                case 2:
                                    ul.g(r86Var.c.W0());
                                    break;
                                default:
                                    z86 z86Var4 = r86Var.c;
                                    z86Var4.H2.run();
                                    z86Var4.dismiss();
                                    break;
                            }
                        }
                    });
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.addView(z86Var.x2, n0f.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                    linearLayout2.addView(g61Var, n0f.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                    linearLayout.addView(linearLayout2, n0f.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                } else {
                    linearLayout.addView(z86Var.w2, n0f.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                }
                linearLayout.addView(jm6Var, n0f.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                linearLayout.addView(db6Var, n0f.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                view = linearLayout;
                break;
            case 9:
                view = new u86(z86Var, context, z86Var.H0);
                break;
            default:
                x86 x86Var = new x86(z86Var, context);
                z86Var.U1 = x86Var;
                view = x86Var;
                break;
        }
        return ez6.h(view, view, -1, -2);
    }
}
