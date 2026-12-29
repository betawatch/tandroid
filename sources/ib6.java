// default package

import android.animation.LayoutTransition;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ib6 extends LinearLayout {
    public TextView a;
    public TextView b;
    public final mo0 c;
    public LinearLayout d;
    public final /* synthetic */ kb6 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0d40  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0d61  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0d8d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0d77  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0d52  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0ba6  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0bad  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0bfd  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0568 A[LOOP:0: B:230:0x0566->B:231:0x0568, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0785  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x078f  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0799  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0791  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0787  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0445  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ib6(kb6 kb6Var, Context context) {
        super(context);
        String str;
        String a0;
        String str2;
        boolean z;
        int f;
        int i;
        int f2;
        int i2;
        int f3;
        int i3;
        int f4;
        int i4;
        int f5;
        int i5;
        int i6;
        int i7;
        float f6;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int min;
        int i8;
        String str3;
        int size;
        int size2;
        float f7;
        int i9;
        int i10;
        final byte b;
        boolean z2;
        int i11;
        float f8;
        float f9;
        float f10;
        e eVar = kb6Var.q1;
        this.e = kb6Var;
        setOrientation(1);
        int i12 = kb6.Q2;
        setPadding(nm.M(6.0f) + kb6Var.v0, 0, nm.M(6.0f) + kb6Var.v0, 0);
        int i13 = kb6Var.b2;
        jb6 b1 = kb6.b1(i13, kb6Var.a);
        kb6Var.G2 = b1;
        int i14 = b1.a;
        mk7 w1 = mk7.w1(kb6Var.a);
        ss ssVar = w1.r4;
        boolean R3 = w1.R3();
        boolean e1 = kb6Var.e1();
        if (i13 == 31) {
            str = fj6.M0(e1 ? 2131753557 : 2131753556, null);
        } else if (i13 == 32) {
            str = kb6Var.Y0(true);
        } else if (i13 == 19) {
            pd2 pd2Var = kb6Var.a2;
            if (pd2Var != null) {
                int i15 = pd2Var.getMessageObject().k.from_boosts_applied;
                bxb a1 = kb6Var.a1();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) fj6.G(i15, "GroupBoostedByUserWithTimes", faf.k(kb6Var.a2.getCurrentUser(), true)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) fj6.a0(null, null, 2131749139, a1 == null ? "" : a1.title));
                str = spannableStringBuilder.toString();
            } else if (eVar instanceof yi5) {
                str = fj6.G(mp0.h(), "BoostingGroupBoostWhatAreBoostsDescription", new Object[0]);
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(kb6Var.Y0(true));
                if (qe2.N(kb6Var.a1()) && e1) {
                    spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) fj6.M0(2131753284, null));
                }
                str = spannableStringBuilder2.toString();
            }
        } else if (i13 == 18) {
            ujd ujdVar = kb6Var.V1;
            if (ujdVar.level == 0) {
                int i16 = e1 ? 2131749063 : 2131752284;
                int i17 = ujdVar.next_level_boosts;
                str = fj6.a0(null, null, i16, fj6.G(i17, "MoreBoosts", Integer.valueOf(i17)));
            } else {
                int i18 = e1 ? 2131749061 : 2131752282;
                int i19 = ujdVar.next_level_boosts - ujdVar.boosts;
                str = fj6.a0(null, null, i18, fj6.G(i19, "MoreBoosts", Integer.valueOf(i19)), fj6.G(kb6Var.V1.level + 1, "BoostStories", new Object[0]));
            }
        } else if (i13 == 20) {
            str = fj6.a0(null, null, e1 ? 2131749060 : 2131752280, Integer.valueOf(kb6Var.W0()));
        } else if (i13 == 24) {
            str = fj6.a0(null, null, e1 ? 2131749056 : 2131752277, Integer.valueOf(kb6Var.W0()));
        } else if (i13 == 29) {
            str = fj6.a0(null, null, 2131749059, Integer.valueOf(ssVar.v2.f()));
        } else if (i13 == 30) {
            str = fj6.a0(null, null, 2131752274, Integer.valueOf(ssVar.l2.f()));
        } else if (i13 == 35) {
            str = fj6.a0(null, null, 2131752281, Integer.valueOf(ssVar.m2.f()));
        } else if (i13 == 25) {
            if (e1) {
                f5 = ssVar.u2.f();
                i5 = 2131749057;
            } else {
                f5 = ssVar.p2.f();
                i5 = 2131752278;
            }
            str = fj6.a0(null, null, i5, Integer.valueOf(f5));
        } else if (i13 == 26) {
            if (e1) {
                f4 = ssVar.u2.f();
                i4 = 2131749052;
            } else {
                f4 = ssVar.p2.f();
                i4 = 2131752272;
            }
            str = fj6.a0(null, null, i4, Integer.valueOf(f4));
        } else if (i13 == 27) {
            str = fj6.a0(null, null, e1 ? 2131749054 : 2131752275, Integer.valueOf(ssVar.n2.f()));
        } else if (i13 == 28) {
            if (e1) {
                f3 = ssVar.w2.f();
                i3 = 2131749055;
            } else {
                f3 = ssVar.o2.f();
                i3 = 2131752276;
            }
            str = fj6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i13 == 22) {
            if (e1) {
                f2 = ssVar.t2.f();
                i2 = 2131749053;
            } else {
                f2 = ssVar.x2.f();
                i2 = 2131752273;
            }
            str = fj6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i13 == 23) {
            if (e1) {
                f = ssVar.q2.f();
                i = 2131749058;
            } else {
                f = ssVar.y2.f();
                i = 2131752279;
            }
            str = fj6.a0(null, null, i, Integer.valueOf(f));
        } else if (i13 == 21) {
            int i20 = kb6Var.L2;
            str = fj6.G(i20, "ReactionReachLvlForReaction", Integer.valueOf(i20));
        } else {
            if (i13 == 11) {
                boolean z3 = kb6Var.S1;
                bxb bxbVar = kb6Var.I2;
                if (z3) {
                    boolean V = qe2.V(bxbVar);
                    ArrayList arrayList4 = kb6Var.v2;
                    if (V) {
                        int size3 = arrayList4.size();
                        ArrayList arrayList5 = kb6Var.v2;
                        a0 = size3 == 1 ? fj6.a0(null, null, 2131748797, jx2.n((k2d) arrayList5.get(0))) : fj6.G(arrayList5.size(), "InviteChannelRestrictedUsers", Integer.valueOf(kb6Var.v2.size()));
                    } else {
                        int size4 = arrayList4.size();
                        ArrayList arrayList6 = kb6Var.v2;
                        a0 = size4 == 1 ? fj6.a0(null, null, 2131748762, jx2.n((k2d) arrayList6.get(0))) : fj6.G(arrayList6.size(), "InviteRestrictedUsers", Integer.valueOf(kb6Var.v2.size()));
                    }
                } else {
                    boolean V2 = qe2.V(bxbVar);
                    ArrayList arrayList7 = kb6Var.v2;
                    if (V2) {
                        int size5 = arrayList7.size();
                        ArrayList arrayList8 = kb6Var.v2;
                        a0 = size5 == 1 ? fj6.a0(null, null, 2131748800, jx2.n((k2d) arrayList8.get(0))) : fj6.G(arrayList8.size(), "InviteChannelRestrictedUsers2", Integer.valueOf(kb6Var.v2.size()));
                    } else {
                        int size6 = arrayList7.size();
                        ArrayList arrayList9 = kb6Var.v2;
                        a0 = size6 == 1 ? fj6.a0(null, null, 2131748765, jx2.n((k2d) arrayList9.get(0))) : fj6.G(arrayList9.size(), "InviteRestrictedUsers2", Integer.valueOf(kb6Var.v2.size()));
                    }
                }
                str2 = a0;
                z = true;
                jb6 jb6Var = kb6Var.G2;
                int i21 = jb6Var.b;
                int i22 = jb6Var.c;
                i6 = kb6Var.q2;
                if (i13 != 3) {
                    i6 = mk7.w1(kb6Var.a).L0.size() - 1;
                } else if (i13 == 7) {
                    i6 = t9f.c();
                } else if (i13 == 0) {
                    ArrayList Y0 = mk7.w1(kb6Var.a).Y0(0);
                    i7 = 1;
                    int size7 = Y0.size();
                    int i23 = 0;
                    for (int i24 = 0; i24 < size7; i24++) {
                        g0c g0cVar = (g0c) Y0.get(i24);
                        if (!(g0cVar instanceof s0c) && g0cVar.pinned) {
                            i23++;
                        }
                    }
                    i6 = i23;
                    if (!t9f.h(kb6Var.a).p() || kb6Var.H2) {
                        i6 = i22;
                        f6 = 1.0f;
                    } else {
                        i6 = i6 < 0 ? i21 : i6;
                        if (i13 != 7) {
                            f8 = i6;
                            f9 = i22;
                        } else if (i6 > i21) {
                            f8 = i6 - i21;
                            f9 = i22 - i21;
                        } else {
                            f10 = 0.5f;
                            f6 = f10;
                        }
                        f10 = f8 / f9;
                        f6 = f10;
                    }
                    float f11 = i21 / i22;
                    int i25 = (i13 != 18 || i13 == 20 || i13 == 24 || i13 == 25 || i13 == 26 || i13 == 29 || i13 == 22 || i13 == 23 || i13 == 19 || i13 == 30 || i13 == 35 || i13 == 21 || i13 == 27 || i13 == 28 || i13 == 32) ? i7 : 0;
                    int i26 = i25 != 0 ? 0 : i6;
                    if ((i13 != 11 || i13 == 34) && !mk7.w1(kb6Var.a).R3() && (!((arrayList = kb6Var.x2) == null || arrayList.isEmpty()) || ((arrayList2 = kb6Var.w2) != null && arrayList2.size() >= kb6Var.v2.size()))) {
                        arrayList3 = kb6Var.x2.isEmpty() ? kb6Var.w2 : kb6Var.x2;
                        ie0 ie0Var = new ie0(context, false);
                        ie0Var.a.q = nm.M(3.33f);
                        ie0Var.setSize(nm.M(72.0f));
                        ie0Var.setStepFactor(0.4f);
                        min = Math.min(arrayList3.size(), 3);
                        ie0Var.setCount(min);
                        for (i8 = 0; i8 < min; i8++) {
                            Long l = (Long) arrayList3.get(i8);
                            l.getClass();
                            ie0Var.b(i8, kb6Var.a, mk7.w1(kb6Var.a).b2(l));
                        }
                        ie0Var.a(false);
                        addView(ie0Var, euh.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                        TextView textView = new TextView(context);
                        textView.setGravity(17);
                        nu8.w(textView, i7, 20.0f);
                        int i27 = yle.d5;
                        nu8.y(textView, i27, kb6Var.K0, null, 2131748770);
                        addView(textView, euh.t(-1, -2, 1, 32, 0, 32, 9));
                        TextView textView2 = new TextView(context);
                        textView2.setGravity(17);
                        textView2.setTextSize(1, 14.0f);
                        ane.X(textView2, i27, kb6Var.K0);
                        addView(textView2, euh.t(-1, -2, 1, 32, 0, 32, 19));
                        boolean z4 = i13 == 34;
                        ArrayList arrayList10 = kb6Var.w2;
                        boolean z5 = arrayList10 == null && arrayList10.size() >= kb6Var.x2.size();
                        if (arrayList3.size() == 1) {
                            str3 = fj6.a0(null, null, z4 ? 2131748809 : z5 ? 2131748779 : 2131748774, faf.l(mk7.w1(kb6Var.a).b2((Long) arrayList3.get(0))));
                        } else if (arrayList3.size() == 2) {
                            str3 = fj6.a0(null, null, z4 ? 2131748807 : z5 ? 2131748777 : 2131748769, faf.l(mk7.w1(kb6Var.a).b2((Long) arrayList3.get(0))), faf.l(mk7.w1(kb6Var.a).b2((Long) arrayList3.get(1))));
                        } else if (arrayList3.size() == 3) {
                            str3 = fj6.a0(null, null, z4 ? 2131748808 : z5 ? 2131748778 : 2131748771, faf.l(mk7.w1(kb6Var.a).b2((Long) arrayList3.get(0))), faf.l(mk7.w1(kb6Var.a).b2((Long) arrayList3.get(1))), faf.l(mk7.w1(kb6Var.a).b2((Long) arrayList3.get(2))));
                        } else {
                            String G = fj6.G(arrayList3.size() - 2, z4 ? "InviteCallMessagePremiumBlockedMany" : z5 ? "InviteMessagePremiumBlockedMany" : "InvitePremiumBlockedMany", faf.l(mk7.w1(kb6Var.a).b2((Long) arrayList3.get(0))), faf.l(mk7.w1(kb6Var.a).b2((Long) arrayList3.get(1))));
                            int size8 = arrayList3.size() - 2;
                            int u0 = yle.u0(yle.b5, kb6Var.K0);
                            ie0Var.b = new gv8(yle.uk, yle.vk, -1, -1, null);
                            ie0Var.c = new mie(mob.j(size8, "+"), 12.0f, nm.r1("fonts/num.otf"));
                            Paint paint = new Paint(1);
                            ie0Var.d = paint;
                            paint.setColor(u0);
                            str3 = G;
                        }
                        textView2.setText(nm.X2(str3));
                        ArrayList arrayList11 = kb6Var.x2;
                        size = arrayList11 == null ? 0 : arrayList11.size();
                        ArrayList arrayList12 = kb6Var.w2;
                        size2 = arrayList12 == null ? 0 : arrayList12.size();
                        if (size - size2 > 0 || ((size == 1 && size2 == 1) || !kb6Var.S1)) {
                            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).bottomMargin = nm.M(8.0f);
                            kb6Var.d2 = true;
                        } else {
                            final byte b2 = 0;
                            uu8 uu8Var = new uu8(kb6Var.K0, context, false);
                            u0i.b(uu8Var, 0.02f, 1.2f);
                            uu8Var.b(fj6.L0(2131748772), new View.OnClickListener(this) { // from class: gb6
                                public final /* synthetic */ ib6 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    ib6 ib6Var = this.b;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = ib6Var.e.E2;
                                            if (eVar2 != null) {
                                                ai0 ai0Var = new ai0();
                                                ai0Var.a = true;
                                                eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), ai0Var);
                                                break;
                                            }
                                            break;
                                        default:
                                            kb6 kb6Var2 = ib6Var.e;
                                            kb6Var2.q1.presentFragment(yv1.ra(kb6Var2.U1));
                                            kb6Var2.dismiss();
                                            break;
                                    }
                                }
                            }, false);
                            float f12 = (kb6Var.v0 / nm.p) + 4.0f;
                            addView(uu8Var, euh.k(f12, 0.0f, f12, 18.0f, -1, 48));
                            u8 u8Var = new u8(this, context);
                            u8Var.setGravity(17);
                            ane.X(u8Var, yle.t6, kb6Var.K0);
                            u8Var.setText(" " + fj6.L0(2131748773) + " ");
                            u8Var.setTextSize(14.0f);
                            addView(u8Var, euh.t(ex7.T2, -2, 1, 12, 0, 12, 20));
                            TextView textView3 = new TextView(context);
                            textView3.setGravity(17);
                            nu8.w(textView3, 1, 20.0f);
                            ane.X(textView3, i27, kb6Var.K0);
                            textView3.setText(fj6.L0(2131748813));
                            addView(textView3, euh.t(-1, -2, 1, 32, 0, 32, 9));
                            TextView textView4 = new TextView(context);
                            textView4.setGravity(17);
                            textView4.setTextSize(1, 14.0f);
                            ane.X(textView4, i27, kb6Var.K0);
                            if (kb6Var.x2.size() <= 1) {
                                textView4.setText(fj6.L0(2131748814));
                            } else {
                                textView4.setText(fj6.L0(2131748815));
                            }
                            addView(textView4, euh.t(-1, -2, 1, 32, 0, 32, 19));
                        }
                        kb6Var.s1();
                    }
                    if (i13 == 31 || i13 == 34) {
                        f7 = 14.0f;
                    } else {
                        f7 = 14.0f;
                        hb6 hb6Var = new hb6(this, context, i14, i26, i22, f11, kb6Var.K0);
                        kb6Var.r2 = hb6Var;
                        if (i25 != 0) {
                            ujd ujdVar2 = kb6Var.V1;
                            if (ujdVar2 != null) {
                                ki1 ki1Var = kb6Var.W1;
                                hb6Var.h(ujdVar2, ki1Var != null && ki1Var.l);
                            }
                        } else {
                            hb6Var.setBagePosition(f6);
                            kb6Var.r2.setType(i13);
                            kb6Var.r2.x.setVisibility(8);
                            if (z) {
                                hb6 hb6Var2 = kb6Var.r2;
                                hb6Var2.M.setVisibility(8);
                                sa6 sa6Var = hb6Var2.e;
                                if (sa6Var != null) {
                                    sa6Var.setPadding(nm.M(24.0f), nm.M(3.0f), nm.M(24.0f), nm.M(3.0f));
                                }
                                hb6Var2.N = true;
                            } else if (t9f.h(kb6Var.a).p() || kb6Var.H2) {
                                kb6Var.r2.w.setVisibility(8);
                                hb6 hb6Var3 = kb6Var.r2;
                                if (i13 == 6) {
                                    hb6Var3.x.setText("2 GB");
                                } else {
                                    hb6Var3.x.setText(Integer.toString(i21));
                                }
                                z2 = false;
                                kb6Var.r2.x.setVisibility(0);
                                i11 = 2;
                                if (i13 != i11 || i13 == 5) {
                                    kb6Var.r2.L = z2;
                                }
                                addView(kb6Var.r2, euh.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                            }
                        }
                        i11 = 2;
                        z2 = false;
                        if (i13 != i11) {
                        }
                        kb6Var.r2.L = z2;
                        addView(kb6Var.r2, euh.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                    }
                    if (i13 == 31) {
                        FrameLayout frameLayout = new FrameLayout(context);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageDrawable(getContext().getDrawable(R.drawable.large_boosts));
                        i9 = 17;
                        frameLayout.addView(imageView, euh.e(-2, -2, 17));
                        int M = nm.M(79.0f);
                        int i28 = yle.xi;
                        ShapeDrawable I = yle.I(M, yle.t0(i28));
                        wme M2 = ane.M(i28);
                        frameLayout.setBackground(I);
                        ane.j(frameLayout, I, M2, null, null);
                        addView(frameLayout, euh.t(79, 79, 1, 0, 23, 0, 0));
                    } else {
                        i9 = 17;
                    }
                    TextView textView5 = new TextView(context);
                    this.a = textView5;
                    textView5.setTypeface(nm.o());
                    if (i13 == 31) {
                        this.a.setText(fj6.L0(2131753555));
                    } else if (i13 == 32) {
                        this.a.setText(kb6Var.Z0());
                    } else if (i13 == 19) {
                        boolean z6 = eVar instanceof yi5;
                        TextView textView6 = this.a;
                        if (z6) {
                            textView6.setText(fj6.L0(2131753308));
                        } else {
                            textView6.setText(kb6Var.Z0());
                        }
                    } else if (i13 == 30) {
                        this.a.setText(kb6Var.Z0());
                    } else if (i13 == 35) {
                        this.a.setText(fj6.L0(2131743290));
                    } else if (i13 == 18) {
                        int i29 = kb6Var.V1.level;
                        TextView textView7 = this.a;
                        if (i29 == 0) {
                            textView7.setText(fj6.L0(2131753484));
                        } else {
                            textView7.setText(fj6.L0(2131753299));
                        }
                    } else if (i13 == 21) {
                        this.a.setText(fj6.L0(2131745936));
                    } else if (i13 == 20) {
                        this.a.setText(fj6.L0(2131753490));
                    } else if (i13 == 24) {
                        this.a.setText(fj6.L0(2131753486));
                    } else if (i13 == 27) {
                        this.a.setText(fj6.L0(2131753487));
                    } else if (i13 == 28) {
                        this.a.setText(fj6.L0(2131753485));
                    } else if (i13 == 25) {
                        this.a.setText(fj6.L0(2131753489));
                    } else if (i13 == 26) {
                        this.a.setText(fj6.L0(2131753480));
                    } else {
                        if (i13 != 29) {
                            i10 = 22;
                            if (i13 == 22 || i13 == 23) {
                                this.a.setText(fj6.L0(2131753481));
                            } else if (i13 == 11) {
                                boolean z7 = kb6Var.S1;
                                TextView textView8 = this.a;
                                if (z7) {
                                    textView8.setText(fj6.L0(2131752333));
                                } else {
                                    textView8.setText(fj6.L0(2131752331));
                                }
                            } else if (i13 == 34) {
                                this.a.setText(fj6.L0(2131752564));
                            } else if (i13 == 6) {
                                this.a.setText(fj6.L0(2131750750));
                            } else if (i13 != 14 || kb6Var.R1 <= 1) {
                                this.a.setText(fj6.L0(2131748614));
                            } else {
                                this.a.setText(fj6.L0(2131751641));
                            }
                            this.a.setTextSize(1, 20.0f);
                            TextView textView9 = this.a;
                            int i30 = yle.A6;
                            ane.X(textView9, i30, kb6Var.K0);
                            this.a.setGravity(i9);
                            if (i13 != 19 || i13 == 32 || kb6Var.f1()) {
                                mo0 mo0Var = new mo0(context);
                                this.c = mo0Var;
                                mo0Var.a(kb6Var.W1.i, false);
                                if (i13 == 32) {
                                    mo0Var.setVisibility(8);
                                }
                                if (kb6Var.Y1) {
                                    addView(this.a, euh.t(-2, -2, 1, 0, z ? 8 : i10, 0, 0));
                                    LinearLayout linearLayout = new LinearLayout(getContext());
                                    linearLayout.setOrientation(0);
                                    linearLayout.setClipChildren(false);
                                    FrameLayout frameLayout2 = new FrameLayout(getContext());
                                    int M3 = nm.M(f7);
                                    int i31 = yle.U6;
                                    ane.B(frameLayout2, yle.Z(M3, yle.u0(i31, kb6Var.K0)), ane.M(i31), kb6Var.K0);
                                    cg0 cg0Var = new cg0(getContext());
                                    cg0Var.setRoundRadius(nm.M(f7));
                                    bxb O0 = mk7.w1(kb6Var.a).O0(Long.valueOf(-kb6Var.U1));
                                    sd0 sd0Var = new sd0();
                                    sd0Var.o(O0);
                                    cg0Var.g(O0, sd0Var);
                                    frameLayout2.addView(cg0Var, euh.c(28.0f, 28));
                                    TextView textView10 = new TextView(getContext());
                                    if (O0 != null) {
                                        textView10.setText(O0.title);
                                    }
                                    textView10.setSingleLine(true);
                                    textView10.setMaxLines(1);
                                    textView10.setEllipsize(TextUtils.TruncateAt.END);
                                    textView10.setTextSize(1, 13.0f);
                                    ane.X(textView10, i30, kb6Var.K0);
                                    frameLayout2.addView(textView10, euh.d(-2, -2.0f, 16, 36.0f, 0.0f, 12.0f, 0.0f));
                                    linearLayout.addView(frameLayout2, euh.t(-2, 28, 80, 18, 0, 18, 0));
                                    LayoutTransition layoutTransition = new LayoutTransition();
                                    layoutTransition.setDuration(100L);
                                    layoutTransition.enableTransitionType(4);
                                    linearLayout.setLayoutTransition(layoutTransition);
                                    linearLayout.addView(mo0Var, euh.t(-2, -2, 48, -30, 2, 18, 0));
                                    addView(linearLayout, euh.t(-2, 38, 17, 0, -4, 0, 12));
                                    u0i.a(linearLayout);
                                    b = 1;
                                    linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: gb6
                                        public final /* synthetic */ ib6 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b3 = b;
                                            ib6 ib6Var = this.b;
                                            switch (b3) {
                                                case 0:
                                                    e eVar2 = ib6Var.e.E2;
                                                    if (eVar2 != null) {
                                                        ai0 ai0Var = new ai0();
                                                        ai0Var.a = true;
                                                        eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), ai0Var);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    kb6 kb6Var2 = ib6Var.e;
                                                    kb6Var2.q1.presentFragment(yv1.ra(kb6Var2.U1));
                                                    kb6Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                    TextView textView11 = new TextView(context);
                                    this.b = textView11;
                                    textView11.setText(nm.X2(str2));
                                    this.b.setTextSize(b, f7);
                                    this.b.setGravity(b);
                                    TextView textView12 = this.b;
                                    textView12.setLineSpacing(textView12.getLineSpacingExtra(), this.b.getLineSpacingMultiplier() * 1.1f);
                                    if (i13 != 18) {
                                        ule uleVar = kb6Var.K0;
                                        boolean z8 = uleVar instanceof y73;
                                        TextView textView13 = this.b;
                                        if (z8) {
                                            ane.X(textView13, yle.s6, uleVar);
                                        } else {
                                            ane.X(textView13, i30, uleVar);
                                        }
                                    } else {
                                        ane.X(this.b, i30, kb6Var.K0);
                                    }
                                    View view = this.b;
                                    if (i13 != 19) {
                                        addView(view, euh.t(-2, -2, 1, 24, -2, 24, 17));
                                    } else {
                                        addView(view, euh.t(-2, -2, 1, 24, 0, 24, 24));
                                    }
                                    if (i13 == 31) {
                                        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).bottomMargin = nm.M(15.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).bottomMargin = nm.M(6.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = nm.M(12.0f);
                                    }
                                    kb6Var.s1();
                                    return;
                                }
                                LinearLayout linearLayout2 = new LinearLayout(context);
                                this.d = linearLayout2;
                                linearLayout2.setOrientation(0);
                                this.d.setWeightSum(1.0f);
                                this.d.addView(this.a, euh.p(-2, -2, 1.0f, 0));
                                this.d.addView(mo0Var, euh.t(-2, -2, 48, 0, 2, 0, 0));
                                addView(this.d, euh.t(-2, -2, 1, 12, z ? 8 : i10, 12, 9));
                            } else {
                                addView(this.a, euh.t(-2, -2, 1, 0, z ? 8 : i10, 0, 10));
                            }
                            b = 1;
                            TextView textView112 = new TextView(context);
                            this.b = textView112;
                            textView112.setText(nm.X2(str2));
                            this.b.setTextSize(b, f7);
                            this.b.setGravity(b);
                            TextView textView122 = this.b;
                            textView122.setLineSpacing(textView122.getLineSpacingExtra(), this.b.getLineSpacingMultiplier() * 1.1f);
                            if (i13 != 18) {
                            }
                            View view2 = this.b;
                            if (i13 != 19) {
                            }
                            if (i13 == 31) {
                            }
                            kb6Var.s1();
                            return;
                        }
                        this.a.setText(fj6.L0(2131753488));
                    }
                    i10 = 22;
                    this.a.setTextSize(1, 20.0f);
                    TextView textView92 = this.a;
                    int i302 = yle.A6;
                    ane.X(textView92, i302, kb6Var.K0);
                    this.a.setGravity(i9);
                    if (i13 != 19) {
                    }
                    mo0 mo0Var2 = new mo0(context);
                    this.c = mo0Var2;
                    mo0Var2.a(kb6Var.W1.i, false);
                    if (i13 == 32) {
                    }
                    if (kb6Var.Y1) {
                    }
                }
                i7 = 1;
                if (t9f.h(kb6Var.a).p()) {
                }
                i6 = i22;
                f6 = 1.0f;
                float f112 = i21 / i22;
                if (i13 != 18) {
                }
                if (i25 != 0) {
                }
                if (i13 != 11) {
                }
                if (kb6Var.x2.isEmpty()) {
                }
                ie0 ie0Var2 = new ie0(context, false);
                ie0Var2.a.q = nm.M(3.33f);
                ie0Var2.setSize(nm.M(72.0f));
                ie0Var2.setStepFactor(0.4f);
                min = Math.min(arrayList3.size(), 3);
                ie0Var2.setCount(min);
                while (i8 < min) {
                }
                ie0Var2.a(false);
                addView(ie0Var2, euh.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                TextView textView14 = new TextView(context);
                textView14.setGravity(17);
                nu8.w(textView14, i7, 20.0f);
                int i272 = yle.d5;
                nu8.y(textView14, i272, kb6Var.K0, null, 2131748770);
                addView(textView14, euh.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView22 = new TextView(context);
                textView22.setGravity(17);
                textView22.setTextSize(1, 14.0f);
                ane.X(textView22, i272, kb6Var.K0);
                addView(textView22, euh.t(-1, -2, 1, 32, 0, 32, 19));
                if (i13 == 34) {
                }
                ArrayList arrayList102 = kb6Var.w2;
                if (arrayList102 == null) {
                }
                if (arrayList3.size() == 1) {
                }
                textView22.setText(nm.X2(str3));
                ArrayList arrayList112 = kb6Var.x2;
                if (arrayList112 == null) {
                }
                ArrayList arrayList122 = kb6Var.w2;
                if (arrayList122 == null) {
                }
                if (size - size2 > 0) {
                }
                ((ViewGroup.MarginLayoutParams) textView22.getLayoutParams()).bottomMargin = nm.M(8.0f);
                kb6Var.d2 = true;
                kb6Var.s1();
            }
            if (i13 == 34) {
                int size9 = kb6Var.v2.size();
                ArrayList arrayList13 = kb6Var.v2;
                str = size9 == 1 ? fj6.a0(null, null, 2131748805, jx2.n((k2d) arrayList13.get(0))) : fj6.G(arrayList13.size(), "InviteCallRestrictedUsers", Integer.valueOf(kb6Var.v2.size()));
            } else if (R3) {
                str = (String) kb6Var.G2.f;
            } else {
                str = (String) ((t9f.h(kb6Var.a).p() || kb6Var.H2) ? kb6Var.G2.e : kb6Var.G2.d);
            }
        }
        z = R3;
        str2 = str;
        jb6 jb6Var2 = kb6Var.G2;
        int i212 = jb6Var2.b;
        int i222 = jb6Var2.c;
        i6 = kb6Var.q2;
        if (i13 != 3) {
        }
        i7 = 1;
        if (t9f.h(kb6Var.a).p()) {
        }
        i6 = i222;
        f6 = 1.0f;
        float f1122 = i212 / i222;
        if (i13 != 18) {
        }
        if (i25 != 0) {
        }
        if (i13 != 11) {
        }
        if (kb6Var.x2.isEmpty()) {
        }
        ie0 ie0Var22 = new ie0(context, false);
        ie0Var22.a.q = nm.M(3.33f);
        ie0Var22.setSize(nm.M(72.0f));
        ie0Var22.setStepFactor(0.4f);
        min = Math.min(arrayList3.size(), 3);
        ie0Var22.setCount(min);
        while (i8 < min) {
        }
        ie0Var22.a(false);
        addView(ie0Var22, euh.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
        TextView textView142 = new TextView(context);
        textView142.setGravity(17);
        nu8.w(textView142, i7, 20.0f);
        int i2722 = yle.d5;
        nu8.y(textView142, i2722, kb6Var.K0, null, 2131748770);
        addView(textView142, euh.t(-1, -2, 1, 32, 0, 32, 9));
        TextView textView222 = new TextView(context);
        textView222.setGravity(17);
        textView222.setTextSize(1, 14.0f);
        ane.X(textView222, i2722, kb6Var.K0);
        addView(textView222, euh.t(-1, -2, 1, 32, 0, 32, 19));
        if (i13 == 34) {
        }
        ArrayList arrayList1022 = kb6Var.w2;
        if (arrayList1022 == null) {
        }
        if (arrayList3.size() == 1) {
        }
        textView222.setText(nm.X2(str3));
        ArrayList arrayList1122 = kb6Var.x2;
        if (arrayList1122 == null) {
        }
        ArrayList arrayList1222 = kb6Var.w2;
        if (arrayList1222 == null) {
        }
        if (size - size2 > 0) {
        }
        ((ViewGroup.MarginLayoutParams) textView222.getLayoutParams()).bottomMargin = nm.M(8.0f);
        kb6Var.d2 = true;
        kb6Var.s1();
    }
}
