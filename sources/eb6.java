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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class eb6 extends LinearLayout {
    public TextView a;
    public TextView b;
    public final mo0 c;
    public LinearLayout d;
    public final /* synthetic */ gb6 e;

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
    public eb6(gb6 gb6Var, Context context) {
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
        e eVar = gb6Var.q1;
        this.e = gb6Var;
        setOrientation(1);
        int i12 = gb6.Q2;
        setPadding(nm.M(6.0f) + gb6Var.v0, 0, nm.M(6.0f) + gb6Var.v0, 0);
        int i13 = gb6Var.b2;
        fb6 b1 = gb6.b1(i13, gb6Var.a);
        gb6Var.G2 = b1;
        int i14 = b1.a;
        gj7 w1 = gj7.w1(gb6Var.a);
        ss ssVar = w1.r4;
        boolean T3 = w1.T3();
        boolean e1 = gb6Var.e1();
        if (i13 == 31) {
            str = ki6.M0(e1 ? 2131753557 : 2131753556, null);
        } else if (i13 == 32) {
            str = gb6Var.Y0(true);
        } else if (i13 == 19) {
            od2 od2Var = gb6Var.a2;
            if (od2Var != null) {
                int i15 = od2Var.getMessageObject().k.from_boosts_applied;
                tub a1 = gb6Var.a1();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) ki6.G(i15, "GroupBoostedByUserWithTimes", n6f.k(gb6Var.a2.getCurrentUser(), true)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) ki6.a0(null, null, 2131749139, a1 == null ? "" : a1.title));
                str = spannableStringBuilder.toString();
            } else if (eVar instanceof wi5) {
                str = ki6.G(mp0.h(), "BoostingGroupBoostWhatAreBoostsDescription", new Object[0]);
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(gb6Var.Y0(true));
                if (pe2.N(gb6Var.a1()) && e1) {
                    spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) ki6.M0(2131753284, null));
                }
                str = spannableStringBuilder2.toString();
            }
        } else if (i13 == 18) {
            ahd ahdVar = gb6Var.V1;
            if (ahdVar.level == 0) {
                int i16 = e1 ? 2131749063 : 2131752284;
                int i17 = ahdVar.next_level_boosts;
                str = ki6.a0(null, null, i16, ki6.G(i17, "MoreBoosts", Integer.valueOf(i17)));
            } else {
                int i18 = e1 ? 2131749061 : 2131752282;
                int i19 = ahdVar.next_level_boosts - ahdVar.boosts;
                str = ki6.a0(null, null, i18, ki6.G(i19, "MoreBoosts", Integer.valueOf(i19)), ki6.G(gb6Var.V1.level + 1, "BoostStories", new Object[0]));
            }
        } else if (i13 == 20) {
            str = ki6.a0(null, null, e1 ? 2131749060 : 2131752280, Integer.valueOf(gb6Var.W0()));
        } else if (i13 == 24) {
            str = ki6.a0(null, null, e1 ? 2131749056 : 2131752277, Integer.valueOf(gb6Var.W0()));
        } else if (i13 == 29) {
            str = ki6.a0(null, null, 2131749059, Integer.valueOf(ssVar.t2.f()));
        } else if (i13 == 30) {
            str = ki6.a0(null, null, 2131752274, Integer.valueOf(ssVar.j2.f()));
        } else if (i13 == 35) {
            str = ki6.a0(null, null, 2131752281, Integer.valueOf(ssVar.k2.f()));
        } else if (i13 == 25) {
            if (e1) {
                f5 = ssVar.s2.f();
                i5 = 2131749057;
            } else {
                f5 = ssVar.n2.f();
                i5 = 2131752278;
            }
            str = ki6.a0(null, null, i5, Integer.valueOf(f5));
        } else if (i13 == 26) {
            if (e1) {
                f4 = ssVar.s2.f();
                i4 = 2131749052;
            } else {
                f4 = ssVar.n2.f();
                i4 = 2131752272;
            }
            str = ki6.a0(null, null, i4, Integer.valueOf(f4));
        } else if (i13 == 27) {
            str = ki6.a0(null, null, e1 ? 2131749054 : 2131752275, Integer.valueOf(ssVar.l2.f()));
        } else if (i13 == 28) {
            if (e1) {
                f3 = ssVar.u2.f();
                i3 = 2131749055;
            } else {
                f3 = ssVar.m2.f();
                i3 = 2131752276;
            }
            str = ki6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i13 == 22) {
            if (e1) {
                f2 = ssVar.r2.f();
                i2 = 2131749053;
            } else {
                f2 = ssVar.v2.f();
                i2 = 2131752273;
            }
            str = ki6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i13 == 23) {
            if (e1) {
                f = ssVar.o2.f();
                i = 2131749058;
            } else {
                f = ssVar.w2.f();
                i = 2131752279;
            }
            str = ki6.a0(null, null, i, Integer.valueOf(f));
        } else if (i13 == 21) {
            int i20 = gb6Var.L2;
            str = ki6.G(i20, "ReactionReachLvlForReaction", Integer.valueOf(i20));
        } else {
            if (i13 == 11) {
                boolean z3 = gb6Var.S1;
                tub tubVar = gb6Var.I2;
                if (z3) {
                    boolean V = pe2.V(tubVar);
                    ArrayList arrayList4 = gb6Var.v2;
                    if (V) {
                        int size3 = arrayList4.size();
                        ArrayList arrayList5 = gb6Var.v2;
                        a0 = size3 == 1 ? ki6.a0(null, null, 2131748797, hx2.n((qzc) arrayList5.get(0))) : ki6.G(arrayList5.size(), "InviteChannelRestrictedUsers", Integer.valueOf(gb6Var.v2.size()));
                    } else {
                        int size4 = arrayList4.size();
                        ArrayList arrayList6 = gb6Var.v2;
                        a0 = size4 == 1 ? ki6.a0(null, null, 2131748762, hx2.n((qzc) arrayList6.get(0))) : ki6.G(arrayList6.size(), "InviteRestrictedUsers", Integer.valueOf(gb6Var.v2.size()));
                    }
                } else {
                    boolean V2 = pe2.V(tubVar);
                    ArrayList arrayList7 = gb6Var.v2;
                    if (V2) {
                        int size5 = arrayList7.size();
                        ArrayList arrayList8 = gb6Var.v2;
                        a0 = size5 == 1 ? ki6.a0(null, null, 2131748800, hx2.n((qzc) arrayList8.get(0))) : ki6.G(arrayList8.size(), "InviteChannelRestrictedUsers2", Integer.valueOf(gb6Var.v2.size()));
                    } else {
                        int size6 = arrayList7.size();
                        ArrayList arrayList9 = gb6Var.v2;
                        a0 = size6 == 1 ? ki6.a0(null, null, 2131748765, hx2.n((qzc) arrayList9.get(0))) : ki6.G(arrayList9.size(), "InviteRestrictedUsers2", Integer.valueOf(gb6Var.v2.size()));
                    }
                }
                str2 = a0;
                z = true;
                fb6 fb6Var = gb6Var.G2;
                int i21 = fb6Var.b;
                int i22 = fb6Var.c;
                i6 = gb6Var.q2;
                if (i13 != 3) {
                    i6 = gj7.w1(gb6Var.a).L0.size() - 1;
                } else if (i13 == 7) {
                    i6 = b6f.c();
                } else if (i13 == 0) {
                    ArrayList Y0 = gj7.w1(gb6Var.a).Y0(0);
                    i7 = 1;
                    int size7 = Y0.size();
                    int i23 = 0;
                    for (int i24 = 0; i24 < size7; i24++) {
                        yxb yxbVar = (yxb) Y0.get(i24);
                        if (!(yxbVar instanceof kyb) && yxbVar.pinned) {
                            i23++;
                        }
                    }
                    i6 = i23;
                    if (!b6f.h(gb6Var.a).p() || gb6Var.H2) {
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
                    if ((i13 != 11 || i13 == 34) && !gj7.w1(gb6Var.a).T3() && (!((arrayList = gb6Var.x2) == null || arrayList.isEmpty()) || ((arrayList2 = gb6Var.w2) != null && arrayList2.size() >= gb6Var.v2.size()))) {
                        arrayList3 = gb6Var.x2.isEmpty() ? gb6Var.w2 : gb6Var.x2;
                        ie0 ie0Var = new ie0(context, false);
                        ie0Var.a.q = nm.M(3.33f);
                        ie0Var.setSize(nm.M(72.0f));
                        ie0Var.setStepFactor(0.4f);
                        min = Math.min(arrayList3.size(), 3);
                        ie0Var.setCount(min);
                        for (i8 = 0; i8 < min; i8++) {
                            Long l = (Long) arrayList3.get(i8);
                            l.getClass();
                            ie0Var.b(i8, gb6Var.a, gj7.w1(gb6Var.a).b2(l));
                        }
                        ie0Var.a(false);
                        addView(ie0Var, nqh.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                        TextView textView = new TextView(context);
                        textView.setGravity(17);
                        vs8.w(textView, i7, 20.0f);
                        int i27 = aje.d5;
                        vs8.y(textView, i27, gb6Var.K0, null, 2131748770);
                        addView(textView, nqh.t(-1, -2, 1, 32, 0, 32, 9));
                        TextView textView2 = new TextView(context);
                        textView2.setGravity(17);
                        textView2.setTextSize(1, 14.0f);
                        cke.X(textView2, i27, gb6Var.K0);
                        addView(textView2, nqh.t(-1, -2, 1, 32, 0, 32, 19));
                        boolean z4 = i13 == 34;
                        ArrayList arrayList10 = gb6Var.w2;
                        boolean z5 = arrayList10 == null && arrayList10.size() >= gb6Var.x2.size();
                        if (arrayList3.size() == 1) {
                            str3 = ki6.a0(null, null, z4 ? 2131748809 : z5 ? 2131748779 : 2131748774, n6f.l(gj7.w1(gb6Var.a).b2((Long) arrayList3.get(0))));
                        } else if (arrayList3.size() == 2) {
                            str3 = ki6.a0(null, null, z4 ? 2131748807 : z5 ? 2131748777 : 2131748769, n6f.l(gj7.w1(gb6Var.a).b2((Long) arrayList3.get(0))), n6f.l(gj7.w1(gb6Var.a).b2((Long) arrayList3.get(1))));
                        } else if (arrayList3.size() == 3) {
                            str3 = ki6.a0(null, null, z4 ? 2131748808 : z5 ? 2131748778 : 2131748771, n6f.l(gj7.w1(gb6Var.a).b2((Long) arrayList3.get(0))), n6f.l(gj7.w1(gb6Var.a).b2((Long) arrayList3.get(1))), n6f.l(gj7.w1(gb6Var.a).b2((Long) arrayList3.get(2))));
                        } else {
                            String G = ki6.G(arrayList3.size() - 2, z4 ? "InviteCallMessagePremiumBlockedMany" : z5 ? "InviteMessagePremiumBlockedMany" : "InvitePremiumBlockedMany", n6f.l(gj7.w1(gb6Var.a).b2((Long) arrayList3.get(0))), n6f.l(gj7.w1(gb6Var.a).b2((Long) arrayList3.get(1))));
                            int size8 = arrayList3.size() - 2;
                            int u0 = aje.u0(aje.b5, gb6Var.K0);
                            ie0Var.b = new ot8(aje.uk, aje.vk, -1, -1, null);
                            ie0Var.c = new qfe(emb.j(size8, "+"), 12.0f, nm.r1("fonts/num.otf"));
                            Paint paint = new Paint(1);
                            ie0Var.d = paint;
                            paint.setColor(u0);
                            str3 = G;
                        }
                        textView2.setText(nm.X2(str3));
                        ArrayList arrayList11 = gb6Var.x2;
                        size = arrayList11 == null ? 0 : arrayList11.size();
                        ArrayList arrayList12 = gb6Var.w2;
                        size2 = arrayList12 == null ? 0 : arrayList12.size();
                        if (size - size2 > 0 || ((size == 1 && size2 == 1) || !gb6Var.S1)) {
                            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).bottomMargin = nm.M(8.0f);
                            gb6Var.d2 = true;
                        } else {
                            final byte b2 = 0;
                            ct8 ct8Var = new ct8(gb6Var.K0, context, false);
                            cxh.b(ct8Var, 0.02f, 1.2f);
                            ct8Var.b(ki6.L0(2131748772), new View.OnClickListener(this) { // from class: cb6
                                public final /* synthetic */ eb6 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    eb6 eb6Var = this.b;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = eb6Var.e.E2;
                                            if (eVar2 != null) {
                                                ai0 ai0Var = new ai0();
                                                ai0Var.a = true;
                                                eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), ai0Var);
                                                break;
                                            }
                                            break;
                                        default:
                                            gb6 gb6Var2 = eb6Var.e;
                                            gb6Var2.q1.presentFragment(yv1.ra(gb6Var2.U1));
                                            gb6Var2.dismiss();
                                            break;
                                    }
                                }
                            }, false);
                            float f12 = (gb6Var.v0 / nm.p) + 4.0f;
                            addView(ct8Var, nqh.k(f12, 0.0f, f12, 18.0f, -1, 48));
                            u8 u8Var = new u8(this, context);
                            u8Var.setGravity(17);
                            cke.X(u8Var, aje.t6, gb6Var.K0);
                            u8Var.setText(" " + ki6.L0(2131748773) + " ");
                            u8Var.setTextSize(14.0f);
                            addView(u8Var, nqh.t(yv7.T2, -2, 1, 12, 0, 12, 20));
                            TextView textView3 = new TextView(context);
                            textView3.setGravity(17);
                            vs8.w(textView3, 1, 20.0f);
                            cke.X(textView3, i27, gb6Var.K0);
                            textView3.setText(ki6.L0(2131748813));
                            addView(textView3, nqh.t(-1, -2, 1, 32, 0, 32, 9));
                            TextView textView4 = new TextView(context);
                            textView4.setGravity(17);
                            textView4.setTextSize(1, 14.0f);
                            cke.X(textView4, i27, gb6Var.K0);
                            if (gb6Var.x2.size() <= 1) {
                                textView4.setText(ki6.L0(2131748814));
                            } else {
                                textView4.setText(ki6.L0(2131748815));
                            }
                            addView(textView4, nqh.t(-1, -2, 1, 32, 0, 32, 19));
                        }
                        gb6Var.s1();
                    }
                    if (i13 == 31 || i13 == 34) {
                        f7 = 14.0f;
                    } else {
                        f7 = 14.0f;
                        db6 db6Var = new db6(this, context, i14, i26, i22, f11, gb6Var.K0);
                        gb6Var.r2 = db6Var;
                        if (i25 != 0) {
                            ahd ahdVar2 = gb6Var.V1;
                            if (ahdVar2 != null) {
                                ji1 ji1Var = gb6Var.W1;
                                db6Var.h(ahdVar2, ji1Var != null && ji1Var.l);
                            }
                        } else {
                            db6Var.setBagePosition(f6);
                            gb6Var.r2.setType(i13);
                            gb6Var.r2.x.setVisibility(8);
                            if (z) {
                                db6 db6Var2 = gb6Var.r2;
                                db6Var2.M.setVisibility(8);
                                oa6 oa6Var = db6Var2.e;
                                if (oa6Var != null) {
                                    oa6Var.setPadding(nm.M(24.0f), nm.M(3.0f), nm.M(24.0f), nm.M(3.0f));
                                }
                                db6Var2.N = true;
                            } else if (b6f.h(gb6Var.a).p() || gb6Var.H2) {
                                gb6Var.r2.w.setVisibility(8);
                                db6 db6Var3 = gb6Var.r2;
                                if (i13 == 6) {
                                    db6Var3.x.setText("2 GB");
                                } else {
                                    db6Var3.x.setText(Integer.toString(i21));
                                }
                                z2 = false;
                                gb6Var.r2.x.setVisibility(0);
                                i11 = 2;
                                if (i13 != i11 || i13 == 5) {
                                    gb6Var.r2.L = z2;
                                }
                                addView(gb6Var.r2, nqh.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                            }
                        }
                        i11 = 2;
                        z2 = false;
                        if (i13 != i11) {
                        }
                        gb6Var.r2.L = z2;
                        addView(gb6Var.r2, nqh.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                    }
                    if (i13 == 31) {
                        FrameLayout frameLayout = new FrameLayout(context);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageDrawable(getContext().getDrawable(R.drawable.large_boosts));
                        i9 = 17;
                        frameLayout.addView(imageView, nqh.e(-2, -2, 17));
                        int M = nm.M(79.0f);
                        int i28 = aje.xi;
                        ShapeDrawable I = aje.I(M, aje.t0(i28));
                        yje M2 = cke.M(i28);
                        frameLayout.setBackground(I);
                        cke.j(frameLayout, I, M2, null, null);
                        addView(frameLayout, nqh.t(79, 79, 1, 0, 23, 0, 0));
                    } else {
                        i9 = 17;
                    }
                    TextView textView5 = new TextView(context);
                    this.a = textView5;
                    textView5.setTypeface(nm.o());
                    if (i13 == 31) {
                        this.a.setText(ki6.L0(2131753555));
                    } else if (i13 == 32) {
                        this.a.setText(gb6Var.Z0());
                    } else if (i13 == 19) {
                        boolean z6 = eVar instanceof wi5;
                        TextView textView6 = this.a;
                        if (z6) {
                            textView6.setText(ki6.L0(2131753308));
                        } else {
                            textView6.setText(gb6Var.Z0());
                        }
                    } else if (i13 == 30) {
                        this.a.setText(gb6Var.Z0());
                    } else if (i13 == 35) {
                        this.a.setText(ki6.L0(2131743324));
                    } else if (i13 == 18) {
                        int i29 = gb6Var.V1.level;
                        TextView textView7 = this.a;
                        if (i29 == 0) {
                            textView7.setText(ki6.L0(2131753484));
                        } else {
                            textView7.setText(ki6.L0(2131753299));
                        }
                    } else if (i13 == 21) {
                        this.a.setText(ki6.L0(2131745969));
                    } else if (i13 == 20) {
                        this.a.setText(ki6.L0(2131753490));
                    } else if (i13 == 24) {
                        this.a.setText(ki6.L0(2131753486));
                    } else if (i13 == 27) {
                        this.a.setText(ki6.L0(2131753487));
                    } else if (i13 == 28) {
                        this.a.setText(ki6.L0(2131753485));
                    } else if (i13 == 25) {
                        this.a.setText(ki6.L0(2131753489));
                    } else if (i13 == 26) {
                        this.a.setText(ki6.L0(2131753480));
                    } else {
                        if (i13 != 29) {
                            i10 = 22;
                            if (i13 == 22 || i13 == 23) {
                                this.a.setText(ki6.L0(2131753481));
                            } else if (i13 == 11) {
                                boolean z7 = gb6Var.S1;
                                TextView textView8 = this.a;
                                if (z7) {
                                    textView8.setText(ki6.L0(2131752333));
                                } else {
                                    textView8.setText(ki6.L0(2131752331));
                                }
                            } else if (i13 == 34) {
                                this.a.setText(ki6.L0(2131752564));
                            } else if (i13 == 6) {
                                this.a.setText(ki6.L0(2131750750));
                            } else if (i13 != 14 || gb6Var.R1 <= 1) {
                                this.a.setText(ki6.L0(2131748617));
                            } else {
                                this.a.setText(ki6.L0(2131751641));
                            }
                            this.a.setTextSize(1, 20.0f);
                            TextView textView9 = this.a;
                            int i30 = aje.A6;
                            cke.X(textView9, i30, gb6Var.K0);
                            this.a.setGravity(i9);
                            if (i13 != 19 || i13 == 32 || gb6Var.f1()) {
                                mo0 mo0Var = new mo0(context);
                                this.c = mo0Var;
                                mo0Var.a(gb6Var.W1.i, false);
                                if (i13 == 32) {
                                    mo0Var.setVisibility(8);
                                }
                                if (gb6Var.Y1) {
                                    addView(this.a, nqh.t(-2, -2, 1, 0, z ? 8 : i10, 0, 0));
                                    LinearLayout linearLayout = new LinearLayout(getContext());
                                    linearLayout.setOrientation(0);
                                    linearLayout.setClipChildren(false);
                                    FrameLayout frameLayout2 = new FrameLayout(getContext());
                                    int M3 = nm.M(f7);
                                    int i31 = aje.U6;
                                    cke.B(frameLayout2, aje.Z(M3, aje.u0(i31, gb6Var.K0)), cke.M(i31), gb6Var.K0);
                                    cg0 cg0Var = new cg0(getContext());
                                    cg0Var.setRoundRadius(nm.M(f7));
                                    tub O0 = gj7.w1(gb6Var.a).O0(Long.valueOf(-gb6Var.U1));
                                    sd0 sd0Var = new sd0();
                                    sd0Var.o(O0);
                                    cg0Var.g(O0, sd0Var);
                                    frameLayout2.addView(cg0Var, nqh.c(28.0f, 28));
                                    TextView textView10 = new TextView(getContext());
                                    if (O0 != null) {
                                        textView10.setText(O0.title);
                                    }
                                    textView10.setSingleLine(true);
                                    textView10.setMaxLines(1);
                                    textView10.setEllipsize(TextUtils.TruncateAt.END);
                                    textView10.setTextSize(1, 13.0f);
                                    cke.X(textView10, i30, gb6Var.K0);
                                    frameLayout2.addView(textView10, nqh.d(-2, -2.0f, 16, 36.0f, 0.0f, 12.0f, 0.0f));
                                    linearLayout.addView(frameLayout2, nqh.t(-2, 28, 80, 18, 0, 18, 0));
                                    LayoutTransition layoutTransition = new LayoutTransition();
                                    layoutTransition.setDuration(100L);
                                    layoutTransition.enableTransitionType(4);
                                    linearLayout.setLayoutTransition(layoutTransition);
                                    linearLayout.addView(mo0Var, nqh.t(-2, -2, 48, -30, 2, 18, 0));
                                    addView(linearLayout, nqh.t(-2, 38, 17, 0, -4, 0, 12));
                                    cxh.a(linearLayout);
                                    b = 1;
                                    linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: cb6
                                        public final /* synthetic */ eb6 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b3 = b;
                                            eb6 eb6Var = this.b;
                                            switch (b3) {
                                                case 0:
                                                    e eVar2 = eb6Var.e.E2;
                                                    if (eVar2 != null) {
                                                        ai0 ai0Var = new ai0();
                                                        ai0Var.a = true;
                                                        eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), ai0Var);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    gb6 gb6Var2 = eb6Var.e;
                                                    gb6Var2.q1.presentFragment(yv1.ra(gb6Var2.U1));
                                                    gb6Var2.dismiss();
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
                                        wie wieVar = gb6Var.K0;
                                        boolean z8 = wieVar instanceof x73;
                                        TextView textView13 = this.b;
                                        if (z8) {
                                            cke.X(textView13, aje.s6, wieVar);
                                        } else {
                                            cke.X(textView13, i30, wieVar);
                                        }
                                    } else {
                                        cke.X(this.b, i30, gb6Var.K0);
                                    }
                                    View view = this.b;
                                    if (i13 != 19) {
                                        addView(view, nqh.t(-2, -2, 1, 24, -2, 24, 17));
                                    } else {
                                        addView(view, nqh.t(-2, -2, 1, 24, 0, 24, 24));
                                    }
                                    if (i13 == 31) {
                                        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).bottomMargin = nm.M(15.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).bottomMargin = nm.M(6.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = nm.M(12.0f);
                                    }
                                    gb6Var.s1();
                                    return;
                                }
                                LinearLayout linearLayout2 = new LinearLayout(context);
                                this.d = linearLayout2;
                                linearLayout2.setOrientation(0);
                                this.d.setWeightSum(1.0f);
                                this.d.addView(this.a, nqh.p(-2, -2, 1.0f, 0));
                                this.d.addView(mo0Var, nqh.t(-2, -2, 48, 0, 2, 0, 0));
                                addView(this.d, nqh.t(-2, -2, 1, 12, z ? 8 : i10, 12, 9));
                            } else {
                                addView(this.a, nqh.t(-2, -2, 1, 0, z ? 8 : i10, 0, 10));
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
                            gb6Var.s1();
                            return;
                        }
                        this.a.setText(ki6.L0(2131753488));
                    }
                    i10 = 22;
                    this.a.setTextSize(1, 20.0f);
                    TextView textView92 = this.a;
                    int i302 = aje.A6;
                    cke.X(textView92, i302, gb6Var.K0);
                    this.a.setGravity(i9);
                    if (i13 != 19) {
                    }
                    mo0 mo0Var2 = new mo0(context);
                    this.c = mo0Var2;
                    mo0Var2.a(gb6Var.W1.i, false);
                    if (i13 == 32) {
                    }
                    if (gb6Var.Y1) {
                    }
                }
                i7 = 1;
                if (b6f.h(gb6Var.a).p()) {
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
                if (gb6Var.x2.isEmpty()) {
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
                addView(ie0Var2, nqh.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                TextView textView14 = new TextView(context);
                textView14.setGravity(17);
                vs8.w(textView14, i7, 20.0f);
                int i272 = aje.d5;
                vs8.y(textView14, i272, gb6Var.K0, null, 2131748770);
                addView(textView14, nqh.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView22 = new TextView(context);
                textView22.setGravity(17);
                textView22.setTextSize(1, 14.0f);
                cke.X(textView22, i272, gb6Var.K0);
                addView(textView22, nqh.t(-1, -2, 1, 32, 0, 32, 19));
                if (i13 == 34) {
                }
                ArrayList arrayList102 = gb6Var.w2;
                if (arrayList102 == null) {
                }
                if (arrayList3.size() == 1) {
                }
                textView22.setText(nm.X2(str3));
                ArrayList arrayList112 = gb6Var.x2;
                if (arrayList112 == null) {
                }
                ArrayList arrayList122 = gb6Var.w2;
                if (arrayList122 == null) {
                }
                if (size - size2 > 0) {
                }
                ((ViewGroup.MarginLayoutParams) textView22.getLayoutParams()).bottomMargin = nm.M(8.0f);
                gb6Var.d2 = true;
                gb6Var.s1();
            }
            if (i13 == 34) {
                int size9 = gb6Var.v2.size();
                ArrayList arrayList13 = gb6Var.v2;
                str = size9 == 1 ? ki6.a0(null, null, 2131748805, hx2.n((qzc) arrayList13.get(0))) : ki6.G(arrayList13.size(), "InviteCallRestrictedUsers", Integer.valueOf(gb6Var.v2.size()));
            } else if (T3) {
                str = (String) gb6Var.G2.f;
            } else {
                str = (String) ((b6f.h(gb6Var.a).p() || gb6Var.H2) ? gb6Var.G2.e : gb6Var.G2.d);
            }
        }
        z = T3;
        str2 = str;
        fb6 fb6Var2 = gb6Var.G2;
        int i212 = fb6Var2.b;
        int i222 = fb6Var2.c;
        i6 = gb6Var.q2;
        if (i13 != 3) {
        }
        i7 = 1;
        if (b6f.h(gb6Var.a).p()) {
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
        if (gb6Var.x2.isEmpty()) {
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
        addView(ie0Var22, nqh.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
        TextView textView142 = new TextView(context);
        textView142.setGravity(17);
        vs8.w(textView142, i7, 20.0f);
        int i2722 = aje.d5;
        vs8.y(textView142, i2722, gb6Var.K0, null, 2131748770);
        addView(textView142, nqh.t(-1, -2, 1, 32, 0, 32, 9));
        TextView textView222 = new TextView(context);
        textView222.setGravity(17);
        textView222.setTextSize(1, 14.0f);
        cke.X(textView222, i2722, gb6Var.K0);
        addView(textView222, nqh.t(-1, -2, 1, 32, 0, 32, 19));
        if (i13 == 34) {
        }
        ArrayList arrayList1022 = gb6Var.w2;
        if (arrayList1022 == null) {
        }
        if (arrayList3.size() == 1) {
        }
        textView222.setText(nm.X2(str3));
        ArrayList arrayList1122 = gb6Var.x2;
        if (arrayList1122 == null) {
        }
        ArrayList arrayList1222 = gb6Var.w2;
        if (arrayList1222 == null) {
        }
        if (size - size2 > 0) {
        }
        ((ViewGroup.MarginLayoutParams) textView222.getLayoutParams()).bottomMargin = nm.M(8.0f);
        gb6Var.d2 = true;
        gb6Var.s1();
    }
}
