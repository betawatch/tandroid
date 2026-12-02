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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class g76 extends tb9 {
    public final /* synthetic */ o76 c;

    public g76(o76 o76Var) {
        this.c = o76Var;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        o76 o76Var = this.c;
        int i = o76Var.Y1;
        if ((i == 11 || i == 34) && !o76Var.P1) {
            return false;
        }
        int i2 = zc9Var.f;
        return i2 == 1 || i2 == 4;
    }

    @Override // cc9
    public final int b() {
        return this.c.b2;
    }

    @Override // cc9
    public final int d(int i) {
        int i2;
        o76 o76Var = this.c;
        if (o76Var.c2 == i) {
            return 0;
        }
        if (o76Var.d2 == i) {
            return 2;
        }
        if (o76Var.e2 == i) {
            return 3;
        }
        if (o76Var.h2 == i) {
            return 5;
        }
        if (o76Var.i2 == i) {
            return 6;
        }
        if (o76Var.Q1 == i) {
            return 7;
        }
        if (o76Var.j2 == i) {
            return 8;
        }
        ArrayList arrayList = o76Var.l2;
        if (arrayList != null && i >= (i2 = o76Var.k2) && i <= arrayList.size() + i2) {
            return 9;
        }
        int i3 = o76Var.Y1;
        return (i3 == 5 || i3 == 11 || i3 == 34) ? 4 : 1;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        o76 o76Var = this.c;
        int i2 = o76Var.Y1;
        HashSet hashSet = o76Var.p2;
        int i3 = zc9Var.f;
        View view = zc9Var.a;
        if (i3 == 1) {
            TLRPC.Chat chat = (TLRPC.Chat) o76Var.Z1.get(i - o76Var.f2);
            jb jbVar = (jb) view;
            TLRPC.Chat currentChannel = jbVar.getCurrentChannel();
            jbVar.a(chat, false);
            jbVar.r.a(hashSet.contains(chat), currentChannel == chat);
            return;
        }
        if (i3 != 9) {
            if (i3 == 3) {
                li5 li5Var = (li5) view;
                if (i2 != 11 && i2 != 34) {
                    if (i2 == 2) {
                        li5Var.setText(ue6.M0(2131742336, null));
                        return;
                    } else {
                        li5Var.setText(ue6.M0(2131748776, null));
                        return;
                    }
                }
                if (o76Var.P1) {
                    li5Var.setText(ue6.M0(2131752366, null));
                    return;
                } else if (o76Var.s2.size() == 1) {
                    li5Var.setText(ue6.M0(2131752363, null));
                    return;
                } else {
                    li5Var.setText(ue6.M0(2131752362, null));
                    return;
                }
            }
            if (i3 == 4) {
                ag5 ag5Var = (ag5) view;
                if (i2 == 5) {
                    TLRPC.Chat chat2 = (TLRPC.Chat) o76Var.q2.get(i - o76Var.f2);
                    ag5Var.e(chat2, chat2.title, (String) o76Var.r2.get(i - o76Var.f2), ((float) i) != ((float) o76Var.g2) - 1.0f);
                    ag5Var.c(hashSet.contains(chat2), false);
                    return;
                } else {
                    if (i2 == 11 || i2 == 34) {
                        TLRPC.User user = (TLRPC.User) o76Var.s2.get(i - o76Var.f2);
                        ArrayList arrayList = o76Var.t2;
                        boolean z = arrayList != null && arrayList.contains(Long.valueOf(user.id));
                        TL_account.requirementToContactPremium requirementtocontactpremium = z ? new TL_account.requirementToContactPremium() : null;
                        ag5Var.S = true;
                        ag5Var.R = requirementtocontactpremium;
                        ag5Var.g();
                        ag5Var.e(user, pw2.m(0, user.first_name, user.last_name), z ? ue6.M0(2131748872, null) : ue6.d0(o76Var.a, user, null, null), ((float) i) != ((float) o76Var.g2) - 1.0f);
                        ag5Var.c(hashSet.contains(user), false);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        int i4 = i - o76Var.k2;
        ArrayList arrayList2 = o76Var.l2;
        if (arrayList2 == null || i4 < 0 || i4 >= arrayList2.size()) {
            return;
        }
        j76 j76Var = (j76) view;
        i76 i76Var = (i76) o76Var.l2.get(i4);
        uo0 uo0Var = j76Var.c;
        ImageView imageView = j76Var.a;
        era eraVar = j76Var.b;
        if (i76Var instanceof h76) {
            j76Var.f = (h76) i76Var;
            j76Var.e = null;
            imageView.setVisibility(8);
            eraVar.setVisibility(8);
            uo0Var.setVisibility(0);
            era eraVar2 = j76Var.d;
            h76 h76Var = j76Var.f;
            eraVar2.l(ue6.G(h76Var.g, h76Var.h ? "BoostLevelUnlocks" : "BoostLevel", new Object[0]), false);
            return;
        }
        if (i76Var != null) {
            j76Var.f = null;
            j76Var.e = i76Var;
            imageView.setVisibility(0);
            imageView.setImageResource(j76Var.e.a);
            eraVar.setVisibility(0);
            i76 i76Var2 = j76Var.e;
            if (i76Var2.d != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(j76Var.e.d);
                sb.append("_");
                int i5 = j76Var.e.e;
                ue6.D0();
                sb.append(ue6.f1(ue6.D0().A.a(i5)));
                String N0 = ue6.N0(sb.toString());
                if (N0.startsWith("LOC_ERR")) {
                    N0 = ue6.N0(j76Var.e.d + "_other");
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
                int indexOf = N0.indexOf("%d");
                if (indexOf >= 0) {
                    spannableStringBuilder = new SpannableStringBuilder(N0);
                    SpannableString spannableString = new SpannableString(nm9.k(new StringBuilder(), j76Var.e.e, ""));
                    spannableString.setSpan(new edc(gl.o()), 0, spannableString.length(), 33);
                    spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                }
                eraVar.l(spannableStringBuilder, false);
            } else {
                String M0 = ue6.M0(i76Var2.b, null);
                if (j76Var.e.c != null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                    int indexOf2 = M0.indexOf("%s");
                    if (indexOf2 >= 0) {
                        spannableStringBuilder2 = new SpannableStringBuilder(M0);
                        SpannableString spannableString2 = new SpannableString(j76Var.e.c);
                        spannableString2.setSpan(new edc(gl.o()), 0, spannableString2.length(), 33);
                        spannableStringBuilder2.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                    }
                    eraVar.l(spannableStringBuilder2, false);
                } else {
                    eraVar.l(M0, false);
                }
            }
            uo0Var.setVisibility(8);
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        ViewGroup jbVar;
        View view;
        Context context = viewGroup.getContext();
        final byte b = 0;
        o76 o76Var = this.c;
        switch (i) {
            case 1:
                jbVar = new jb(context, new f76(this), true, 9);
                view = jbVar;
                break;
            case 2:
                int i2 = etb.a7;
                View phaVar = new pha(context, etb.v0(i2, o76Var.H0), 0);
                cub.h(i2, o76Var.H0, phaVar);
                view = phaVar;
                break;
            case 3:
                View li5Var = new li5(context);
                li5Var.setPadding(0, 0, 0, gl.M(8.0f));
                view = li5Var;
                break;
            case 4:
                View ag5Var = new ag5(1, 0, o76Var.H0, context, false, false);
                int i3 = o76Var.s0;
                ag5Var.setPadding(i3, 0, i3, 0);
                view = ag5Var;
                break;
            case 5:
                rm4 rm4Var = new rm4(context, null);
                rm4Var.setViewType(o76Var.Y1 == 2 ? 22 : 21);
                rm4Var.setIsSingleCell(true);
                rm4Var.setIgnoreHeightCheck(true);
                rm4Var.setItemsCount(10);
                view = rm4Var;
                break;
            case 6:
                view = new u72(o76Var.getContext(), (byte) 11);
                break;
            case 7:
                final byte b2 = 2;
                jbVar = new FrameLayout(o76Var.getContext());
                jbVar.setPadding(gl.M(6.0f) + o76Var.s0, 0, gl.M(6.0f) + o76Var.s0, 0);
                TextView textView = new TextView(context);
                if (o76Var.H2 == null && ae2.N(o76Var.Z0())) {
                    o76Var.H2 = new tb5(this, (byte) 29);
                }
                textView.setPadding(gl.M(18.0f), gl.M(13.0f), gl.M(o76Var.H2 == null ? 18.0f : 50.0f), gl.M(13.0f));
                textView.setTextSize(1, 16.0f);
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setSingleLine(true);
                jbVar.addView(textView, vxe.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                int M = gl.M(8.0f);
                int i4 = etb.e7;
                int v0 = etb.v0(i4, o76Var.H0);
                int i5 = etb.i6;
                int o = yn2.o(etb.v0(i5, o76Var.H0), 76);
                rf0 i0 = etb.i0(M, M, M, M, v0, o, o);
                ytb M2 = cub.M(i4);
                ytb g = cub.g(i5, 76);
                atb atbVar = o76Var.H0;
                textView.setBackground(i0);
                cub.j(textView, i0, M2, g, atbVar);
                cub.X(textView, etb.G6, o76Var.H0);
                textView.setOnClickListener(new View.OnClickListener(this) { // from class: e76
                    public final /* synthetic */ g76 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b2;
                        g76 g76Var = this.b;
                        switch (b3) {
                            case 0:
                                o76 o76Var2 = g76Var.c;
                                on0.y0(o76Var2.n1, o76Var2.H0, o76Var2.R1, null);
                                break;
                            case 1:
                                o76 o76Var3 = g76Var.c;
                                gl.g(o76Var3.W0());
                                o76Var3.dismiss();
                                break;
                            case 2:
                                gl.g(g76Var.c.W0());
                                break;
                            default:
                                o76 o76Var4 = g76Var.c;
                                o76Var4.H2.run();
                                o76Var4.dismiss();
                                break;
                        }
                    }
                });
                if (o76Var.H2 != null) {
                    ImageView imageView = new ImageView(o76Var.getContext());
                    imageView.setImageResource(R.drawable.msg_stats);
                    cub.s(imageView, etb.j5, o76Var.H0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
                    int M3 = gl.M(20.0f);
                    int o2 = yn2.o(etb.v0(i5, o76Var.H0), 76);
                    rf0 i02 = etb.i0(M3, M3, M3, M3, 0, o2, o2);
                    ytb g2 = cub.g(i5, 76);
                    atb atbVar2 = o76Var.H0;
                    imageView.setBackground(i02);
                    cub.j(imageView, i02, null, g2, atbVar2);
                    jbVar.addView(imageView, vxe.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                    final byte b3 = 3;
                    imageView.setOnClickListener(new View.OnClickListener(this) { // from class: e76
                        public final /* synthetic */ g76 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b32 = b3;
                            g76 g76Var = this.b;
                            switch (b32) {
                                case 0:
                                    o76 o76Var2 = g76Var.c;
                                    on0.y0(o76Var2.n1, o76Var2.H0, o76Var2.R1, null);
                                    break;
                                case 1:
                                    o76 o76Var3 = g76Var.c;
                                    gl.g(o76Var3.W0());
                                    o76Var3.dismiss();
                                    break;
                                case 2:
                                    gl.g(g76Var.c.W0());
                                    break;
                                default:
                                    o76 o76Var4 = g76Var.c;
                                    o76Var4.H2.run();
                                    o76Var4.dismiss();
                                    break;
                            }
                        }
                    });
                }
                textView.setText(o76Var.W0());
                textView.setGravity(17);
                view = jbVar;
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setPadding(gl.M(6.0f) + o76Var.s0, 0, gl.M(6.0f) + o76Var.s0, 0);
                linearLayout.setOrientation(1);
                yk6 yk6Var = new yk6(context);
                t96 t96Var = new t96(context, null);
                SpannableStringBuilder T2 = gl.T2(ue6.M0(o76Var.d1() ? 2131753174 : 2131753175, null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ue6.M0(2131753173, null));
                spannableStringBuilder.setSpan(new m31(this, (byte) 7), 0, spannableStringBuilder.length(), 33);
                SpannableString spannableString = new SpannableString(">");
                Drawable mutate = o76Var.getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
                int i6 = etb.Xc;
                mutate.setColorFilter(new PorterDuffColorFilter(i6, PorterDuff.Mode.SRC_IN));
                zn2 zn2Var = new zn2(0, mutate);
                zn2Var.a(i6);
                zn2Var.c(gl.M(18.0f));
                zn2Var.F = gl.M(11.0f);
                zn2Var.r = -gl.M(5.0f);
                spannableString.setSpan(zn2Var, 0, spannableString.length(), 33);
                t96Var.setText(TextUtils.concat(T2, " ", gl.H2(spannableStringBuilder, spannableString, ">")));
                t96Var.setTextSize(1, 14.0f);
                t96Var.setLineSpacing(gl.M(3.0f), 1.0f);
                atb atbVar3 = o76Var.H0;
                if (atbVar3 instanceof d73) {
                    cub.X(t96Var, etb.y6, atbVar3);
                } else {
                    cub.X(t96Var, etb.G6, atbVar3);
                }
                final byte b4 = 1;
                t96Var.setGravity(1);
                t96Var.setOnClickListener(new View.OnClickListener(this) { // from class: e76
                    public final /* synthetic */ g76 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b32 = b;
                        g76 g76Var = this.b;
                        switch (b32) {
                            case 0:
                                o76 o76Var2 = g76Var.c;
                                on0.y0(o76Var2.n1, o76Var2.H0, o76Var2.R1, null);
                                break;
                            case 1:
                                o76 o76Var3 = g76Var.c;
                                gl.g(o76Var3.W0());
                                o76Var3.dismiss();
                                break;
                            case 2:
                                gl.g(g76Var.c.W0());
                                break;
                            default:
                                o76 o76Var4 = g76Var.c;
                                o76Var4.H2.run();
                                o76Var4.dismiss();
                                break;
                        }
                    }
                });
                yk6Var.setOnClickListener(new sd5(t96Var, (byte) 17));
                if (o76Var.e1()) {
                    o51 o51Var = new o51(o76Var.H0, context, true);
                    o51Var.i(ue6.M0(2131751724, null), false, true);
                    o51Var.setOnClickListener(new View.OnClickListener(this) { // from class: e76
                        public final /* synthetic */ g76 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b32 = b4;
                            g76 g76Var = this.b;
                            switch (b32) {
                                case 0:
                                    o76 o76Var2 = g76Var.c;
                                    on0.y0(o76Var2.n1, o76Var2.H0, o76Var2.R1, null);
                                    break;
                                case 1:
                                    o76 o76Var3 = g76Var.c;
                                    gl.g(o76Var3.W0());
                                    o76Var3.dismiss();
                                    break;
                                case 2:
                                    gl.g(g76Var.c.W0());
                                    break;
                                default:
                                    o76 o76Var4 = g76Var.c;
                                    o76Var4.H2.run();
                                    o76Var4.dismiss();
                                    break;
                            }
                        }
                    });
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.addView(o76Var.x2, vxe.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                    linearLayout2.addView(o51Var, vxe.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                    linearLayout.addView(linearLayout2, vxe.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                } else {
                    linearLayout.addView(o76Var.w2, vxe.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                }
                linearLayout.addView(yk6Var, vxe.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                linearLayout.addView(t96Var, vxe.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                view = linearLayout;
                break;
            case 9:
                view = new j76(o76Var, context, o76Var.H0);
                break;
            default:
                m76 m76Var = new m76(o76Var, context);
                o76Var.U1 = m76Var;
                view = m76Var;
                break;
        }
        return rw6.h(view, view, -1, -2);
    }
}
