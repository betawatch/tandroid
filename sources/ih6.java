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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ih6 extends LinearLayout {
    public TextView a;
    public TextView b;
    public final ip0 c;
    public LinearLayout d;
    public final /* synthetic */ kh6 e;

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
    /* JADX WARN: Removed duplicated region for block: B:227:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0568 A[LOOP:0: B:229:0x0566->B:230:0x0568, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0785  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x078f  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0799  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0791  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0787  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0445  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ih6(kh6 kh6Var, Context context) {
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
        int i9;
        float f7;
        int i10;
        int i11;
        final byte b;
        boolean z2;
        int i12;
        float f8;
        float f9;
        float f10;
        e eVar = kh6Var.q1;
        this.e = kh6Var;
        setOrientation(1);
        int i13 = kh6.Q2;
        setPadding(an.M(6.0f) + kh6Var.v0, 0, an.M(6.0f) + kh6Var.v0, 0);
        int i14 = kh6Var.b2;
        jh6 b1 = kh6.b1(i14, kh6Var.a);
        kh6Var.G2 = b1;
        int i15 = b1.a;
        kq7 w1 = kq7.w1(kh6Var.a);
        ft ftVar = w1.r4;
        boolean T3 = w1.T3();
        boolean e1 = kh6Var.e1();
        if (i14 == 31) {
            str = qo6.M0(e1 ? 2131753557 : 2131753556, null);
        } else if (i14 == 32) {
            str = kh6Var.Y0(true);
        } else if (i14 == 19) {
            wf2 wf2Var = kh6Var.a2;
            if (wf2Var != null) {
                int i16 = wf2Var.getMessageObject().k.from_boosts_applied;
                TLRPC.Chat a1 = kh6Var.a1();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) qo6.G(i16, "GroupBoostedByUserWithTimes", zfe.k(kh6Var.a2.getCurrentUser(), true)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) qo6.a0(null, null, 2131749139, a1 == null ? "" : a1.title));
                str = spannableStringBuilder.toString();
            } else if (eVar instanceof ho5) {
                str = qo6.G(jq0.h(), "BoostingGroupBoostWhatAreBoostsDescription", new Object[0]);
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(kh6Var.Y0(true));
                if (yg2.N(kh6Var.a1()) && e1) {
                    spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) qo6.M0(2131753284, null));
                }
                str = spannableStringBuilder2.toString();
            }
        } else if (i14 == 18) {
            opc opcVar = kh6Var.V1;
            if (opcVar.level == 0) {
                int i17 = e1 ? 2131749063 : 2131752284;
                int i18 = opcVar.next_level_boosts;
                str = qo6.a0(null, null, i17, qo6.G(i18, "MoreBoosts", Integer.valueOf(i18)));
            } else {
                int i19 = e1 ? 2131749061 : 2131752282;
                int i20 = opcVar.next_level_boosts - opcVar.boosts;
                str = qo6.a0(null, null, i19, qo6.G(i20, "MoreBoosts", Integer.valueOf(i20)), qo6.G(kh6Var.V1.level + 1, "BoostStories", new Object[0]));
            }
        } else if (i14 == 20) {
            str = qo6.a0(null, null, e1 ? 2131749060 : 2131752280, Integer.valueOf(kh6Var.W0()));
        } else if (i14 == 24) {
            str = qo6.a0(null, null, e1 ? 2131749056 : 2131752277, Integer.valueOf(kh6Var.W0()));
        } else if (i14 == 29) {
            str = qo6.a0(null, null, 2131749059, Integer.valueOf(ftVar.u2.f()));
        } else if (i14 == 30) {
            str = qo6.a0(null, null, 2131752274, Integer.valueOf(ftVar.k2.f()));
        } else if (i14 == 35) {
            str = qo6.a0(null, null, 2131752281, Integer.valueOf(ftVar.l2.f()));
        } else if (i14 == 25) {
            if (e1) {
                f5 = ftVar.t2.f();
                i5 = 2131749057;
            } else {
                f5 = ftVar.o2.f();
                i5 = 2131752278;
            }
            str = qo6.a0(null, null, i5, Integer.valueOf(f5));
        } else if (i14 == 26) {
            if (e1) {
                f4 = ftVar.t2.f();
                i4 = 2131749052;
            } else {
                f4 = ftVar.o2.f();
                i4 = 2131752272;
            }
            str = qo6.a0(null, null, i4, Integer.valueOf(f4));
        } else if (i14 == 27) {
            str = qo6.a0(null, null, e1 ? 2131749054 : 2131752275, Integer.valueOf(ftVar.m2.f()));
        } else if (i14 == 28) {
            if (e1) {
                f3 = ftVar.v2.f();
                i3 = 2131749055;
            } else {
                f3 = ftVar.n2.f();
                i3 = 2131752276;
            }
            str = qo6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i14 == 22) {
            if (e1) {
                f2 = ftVar.s2.f();
                i2 = 2131749053;
            } else {
                f2 = ftVar.w2.f();
                i2 = 2131752273;
            }
            str = qo6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i14 == 23) {
            if (e1) {
                f = ftVar.p2.f();
                i = 2131749058;
            } else {
                f = ftVar.x2.f();
                i = 2131752279;
            }
            str = qo6.a0(null, null, i, Integer.valueOf(f));
        } else if (i14 == 21) {
            int i21 = kh6Var.L2;
            str = qo6.G(i21, "ReactionReachLvlForReaction", Integer.valueOf(i21));
        } else {
            if (i14 == 11) {
                boolean z3 = kh6Var.S1;
                TLRPC.Chat chat = kh6Var.I2;
                if (z3) {
                    boolean V = yg2.V(chat);
                    ArrayList arrayList4 = kh6Var.v2;
                    if (V) {
                        int size3 = arrayList4.size();
                        ArrayList arrayList5 = kh6Var.v2;
                        a0 = size3 == 1 ? qo6.a0(null, null, 2131748797, b03.p((TLRPC.User) arrayList5.get(0))) : qo6.G(arrayList5.size(), "InviteChannelRestrictedUsers", Integer.valueOf(kh6Var.v2.size()));
                    } else {
                        int size4 = arrayList4.size();
                        ArrayList arrayList6 = kh6Var.v2;
                        a0 = size4 == 1 ? qo6.a0(null, null, 2131748762, b03.p((TLRPC.User) arrayList6.get(0))) : qo6.G(arrayList6.size(), "InviteRestrictedUsers", Integer.valueOf(kh6Var.v2.size()));
                    }
                } else {
                    boolean V2 = yg2.V(chat);
                    ArrayList arrayList7 = kh6Var.v2;
                    if (V2) {
                        int size5 = arrayList7.size();
                        ArrayList arrayList8 = kh6Var.v2;
                        a0 = size5 == 1 ? qo6.a0(null, null, 2131748800, b03.p((TLRPC.User) arrayList8.get(0))) : qo6.G(arrayList8.size(), "InviteChannelRestrictedUsers2", Integer.valueOf(kh6Var.v2.size()));
                    } else {
                        int size6 = arrayList7.size();
                        ArrayList arrayList9 = kh6Var.v2;
                        a0 = size6 == 1 ? qo6.a0(null, null, 2131748765, b03.p((TLRPC.User) arrayList9.get(0))) : qo6.G(arrayList9.size(), "InviteRestrictedUsers2", Integer.valueOf(kh6Var.v2.size()));
                    }
                }
                str2 = a0;
                z = true;
                jh6 jh6Var = kh6Var.G2;
                int i22 = jh6Var.b;
                int i23 = jh6Var.c;
                i6 = kh6Var.q2;
                if (i14 != 3) {
                    i6 = kq7.w1(kh6Var.a).L0.size() - 1;
                } else if (i14 == 7) {
                    i6 = mfe.c();
                } else if (i14 == 0) {
                    ArrayList Y0 = kq7.w1(kh6Var.a).Y0(0);
                    i7 = 1;
                    int size7 = Y0.size();
                    int i24 = 0;
                    for (int i25 = 0; i25 < size7; i25++) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) Y0.get(i25);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && dialog.pinned) {
                            i24++;
                        }
                    }
                    i6 = i24;
                    if (!mfe.h(kh6Var.a).p() || kh6Var.H2) {
                        i6 = i23;
                        f6 = 1.0f;
                    } else {
                        i6 = i6 < 0 ? i22 : i6;
                        if (i14 != 7) {
                            f8 = i6;
                            f9 = i23;
                        } else if (i6 > i22) {
                            f8 = i6 - i22;
                            f9 = i23 - i22;
                        } else {
                            f10 = 0.5f;
                            f6 = f10;
                        }
                        f10 = f8 / f9;
                        f6 = f10;
                    }
                    float f11 = i22 / i23;
                    int i26 = (i14 != 18 || i14 == 20 || i14 == 24 || i14 == 25 || i14 == 26 || i14 == 29 || i14 == 22 || i14 == 23 || i14 == 19 || i14 == 30 || i14 == 35 || i14 == 21 || i14 == 27 || i14 == 28 || i14 == 32) ? i7 : 0;
                    int i27 = i26 != 0 ? 0 : i6;
                    if ((i14 != 11 || i14 == 34) && !kq7.w1(kh6Var.a).T3() && (!((arrayList = kh6Var.x2) == null || arrayList.isEmpty()) || ((arrayList2 = kh6Var.w2) != null && arrayList2.size() >= kh6Var.v2.size()))) {
                        arrayList3 = kh6Var.x2.isEmpty() ? kh6Var.w2 : kh6Var.x2;
                        bf0 bf0Var = new bf0(context, false);
                        bf0Var.a.q = an.M(3.33f);
                        bf0Var.setSize(an.M(72.0f));
                        bf0Var.setStepFactor(0.4f);
                        min = Math.min(arrayList3.size(), 3);
                        bf0Var.setCount(min);
                        for (i8 = 0; i8 < min; i8++) {
                            Long l = (Long) arrayList3.get(i8);
                            l.getClass();
                            bf0Var.b(i8, kh6Var.a, kq7.w1(kh6Var.a).b2(l));
                        }
                        bf0Var.a(false);
                        addView(bf0Var, tzg.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                        TextView textView = new TextView(context);
                        textView.setGravity(17);
                        g19.w(textView, i7, 20.0f);
                        int i28 = ord.d5;
                        g19.y(textView, i28, kh6Var.K0, null, 2131748770);
                        addView(textView, tzg.t(-1, -2, 1, 32, 0, 32, 9));
                        TextView textView2 = new TextView(context);
                        textView2.setGravity(17);
                        textView2.setTextSize(1, 14.0f);
                        qsd.X(textView2, i28, kh6Var.K0);
                        addView(textView2, tzg.t(-1, -2, 1, 32, 0, 32, 19));
                        boolean z4 = i14 == 34;
                        ArrayList arrayList10 = kh6Var.w2;
                        boolean z5 = arrayList10 == null && arrayList10.size() >= kh6Var.x2.size();
                        if (arrayList3.size() == 1) {
                            str3 = qo6.a0(null, null, z4 ? 2131748809 : z5 ? 2131748779 : 2131748774, zfe.l(kq7.w1(kh6Var.a).b2((Long) arrayList3.get(0))));
                        } else if (arrayList3.size() == 2) {
                            str3 = qo6.a0(null, null, z4 ? 2131748807 : z5 ? 2131748777 : 2131748769, zfe.l(kq7.w1(kh6Var.a).b2((Long) arrayList3.get(0))), zfe.l(kq7.w1(kh6Var.a).b2((Long) arrayList3.get(1))));
                        } else if (arrayList3.size() == 3) {
                            str3 = qo6.a0(null, null, z4 ? 2131748808 : z5 ? 2131748778 : 2131748771, zfe.l(kq7.w1(kh6Var.a).b2((Long) arrayList3.get(0))), zfe.l(kq7.w1(kh6Var.a).b2((Long) arrayList3.get(1))), zfe.l(kq7.w1(kh6Var.a).b2((Long) arrayList3.get(2))));
                        } else {
                            String G = qo6.G(arrayList3.size() - 2, z4 ? "InviteCallMessagePremiumBlockedMany" : z5 ? "InviteMessagePremiumBlockedMany" : "InvitePremiumBlockedMany", zfe.l(kq7.w1(kh6Var.a).b2((Long) arrayList3.get(0))), zfe.l(kq7.w1(kh6Var.a).b2((Long) arrayList3.get(1))));
                            int size8 = arrayList3.size() - 2;
                            int u0 = ord.u0(ord.b5, kh6Var.K0);
                            bf0Var.b = new z19(ord.uk, ord.vk, -1, -1, null);
                            bf0Var.c = new eod(ayb.i(size8, "+"), 12.0f, an.r1("fonts/num.otf"));
                            Paint paint = new Paint(1);
                            bf0Var.d = paint;
                            paint.setColor(u0);
                            str3 = G;
                        }
                        textView2.setText(an.X2(str3));
                        ArrayList arrayList11 = kh6Var.x2;
                        size = arrayList11 == null ? 0 : arrayList11.size();
                        ArrayList arrayList12 = kh6Var.w2;
                        size2 = arrayList12 == null ? 0 : arrayList12.size();
                        if (size - size2 > 0 || ((size == 1 && size2 == 1) || !kh6Var.S1)) {
                            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).bottomMargin = an.M(8.0f);
                            kh6Var.d2 = true;
                        } else {
                            final byte b2 = 0;
                            n19 n19Var = new n19(kh6Var.K0, context, false);
                            m6h.b(n19Var, 0.02f, 1.2f);
                            n19Var.b(qo6.M0(2131748772, null), new View.OnClickListener(this) { // from class: gh6
                                public final /* synthetic */ ih6 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    ih6 ih6Var = this.b;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = ih6Var.e.E2;
                                            if (eVar2 != null) {
                                                ti0 ti0Var = new ti0();
                                                ti0Var.a = true;
                                                eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), ti0Var);
                                                break;
                                            }
                                            break;
                                        default:
                                            kh6 kh6Var2 = ih6Var.e;
                                            kh6Var2.q1.presentFragment(rx1.ra(kh6Var2.U1));
                                            kh6Var2.dismiss();
                                            break;
                                    }
                                }
                            }, false);
                            float f12 = (kh6Var.v0 / an.p) + 4.0f;
                            addView(n19Var, tzg.k(f12, 0.0f, f12, 18.0f, -1, 48));
                            w8 w8Var = new w8(this, context);
                            w8Var.setGravity(17);
                            qsd.X(w8Var, ord.t6, kh6Var.K0);
                            w8Var.setText(" " + qo6.M0(2131748773, null) + " ");
                            w8Var.setTextSize(14.0f);
                            addView(w8Var, tzg.t(e38.T2, -2, 1, 12, 0, 12, 20));
                            TextView textView3 = new TextView(context);
                            textView3.setGravity(17);
                            g19.w(textView3, 1, 20.0f);
                            g19.y(textView3, i28, kh6Var.K0, null, 2131748813);
                            addView(textView3, tzg.t(-1, -2, 1, 32, 0, 32, 9));
                            TextView textView4 = new TextView(context);
                            textView4.setGravity(17);
                            textView4.setTextSize(1, 14.0f);
                            qsd.X(textView4, i28, kh6Var.K0);
                            if (kh6Var.x2.size() <= 1) {
                                textView4.setText(qo6.M0(2131748814, null));
                            } else {
                                textView4.setText(qo6.L0(2131748815));
                            }
                            addView(textView4, tzg.t(-1, -2, 1, 32, 0, 32, 19));
                        }
                        kh6Var.s1();
                    }
                    if (i14 == 31 || i14 == 34) {
                        i9 = 6;
                        f7 = 14.0f;
                    } else {
                        f7 = 14.0f;
                        hh6 hh6Var = new hh6(this, context, i15, i27, i23, f11, kh6Var.K0);
                        kh6Var.r2 = hh6Var;
                        if (i26 != 0) {
                            opc opcVar2 = kh6Var.V1;
                            if (opcVar2 != null) {
                                uj1 uj1Var = kh6Var.W1;
                                hh6Var.h(opcVar2, uj1Var != null && uj1Var.l);
                            }
                        } else {
                            hh6Var.setBagePosition(f6);
                            kh6Var.r2.setType(i14);
                            kh6Var.r2.x.setVisibility(8);
                            if (z) {
                                hh6 hh6Var2 = kh6Var.r2;
                                hh6Var2.M.setVisibility(8);
                                qg6 qg6Var = hh6Var2.e;
                                if (qg6Var != null) {
                                    qg6Var.setPadding(an.M(24.0f), an.M(3.0f), an.M(24.0f), an.M(3.0f));
                                }
                                hh6Var2.N = true;
                            } else if (mfe.h(kh6Var.a).p() || kh6Var.H2) {
                                kh6Var.r2.w.setVisibility(8);
                                hh6 hh6Var3 = kh6Var.r2;
                                i9 = 6;
                                if (i14 == 6) {
                                    hh6Var3.x.setText("2 GB");
                                } else {
                                    hh6Var3.x.setText(Integer.toString(i22));
                                }
                                z2 = false;
                                kh6Var.r2.x.setVisibility(0);
                                i12 = 2;
                                if (i14 != i12 || i14 == 5) {
                                    kh6Var.r2.L = z2;
                                }
                                addView(kh6Var.r2, tzg.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                            }
                        }
                        i12 = 2;
                        i9 = 6;
                        z2 = false;
                        if (i14 != i12) {
                        }
                        kh6Var.r2.L = z2;
                        addView(kh6Var.r2, tzg.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                    }
                    if (i14 == 31) {
                        FrameLayout frameLayout = new FrameLayout(context);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageDrawable(getContext().getDrawable(R.drawable.large_boosts));
                        i10 = 17;
                        frameLayout.addView(imageView, tzg.e(-2, -2, 17));
                        int M = an.M(79.0f);
                        int i29 = ord.xi;
                        ShapeDrawable I = ord.I(M, ord.t0(i29));
                        msd M2 = qsd.M(i29);
                        frameLayout.setBackground(I);
                        qsd.j(frameLayout, I, M2, null, null);
                        addView(frameLayout, tzg.t(79, 79, 1, 0, 23, 0, 0));
                    } else {
                        i10 = 17;
                    }
                    TextView textView5 = new TextView(context);
                    this.a = textView5;
                    textView5.setTypeface(an.o());
                    if (i14 == 31) {
                        this.a.setText(qo6.L0(2131753555));
                    } else if (i14 == 32) {
                        this.a.setText(kh6Var.Z0());
                    } else if (i14 == 19) {
                        boolean z6 = eVar instanceof ho5;
                        TextView textView6 = this.a;
                        if (z6) {
                            textView6.setText(qo6.L0(2131753308));
                        } else {
                            textView6.setText(kh6Var.Z0());
                        }
                    } else if (i14 == 30) {
                        this.a.setText(kh6Var.Z0());
                    } else if (i14 == 35) {
                        this.a.setText(qo6.L0(2131743324));
                    } else if (i14 == 18) {
                        int i30 = kh6Var.V1.level;
                        TextView textView7 = this.a;
                        if (i30 == 0) {
                            textView7.setText(qo6.L0(2131753484));
                        } else {
                            textView7.setText(qo6.L0(2131753299));
                        }
                    } else if (i14 == 21) {
                        this.a.setText(qo6.L0(2131745969));
                    } else if (i14 == 20) {
                        this.a.setText(qo6.L0(2131753490));
                    } else if (i14 == 24) {
                        this.a.setText(qo6.L0(2131753486));
                    } else if (i14 == 27) {
                        this.a.setText(qo6.L0(2131753487));
                    } else if (i14 == 28) {
                        this.a.setText(qo6.L0(2131753485));
                    } else if (i14 == 25) {
                        this.a.setText(qo6.L0(2131753489));
                    } else if (i14 == 26) {
                        this.a.setText(qo6.L0(2131753480));
                    } else {
                        if (i14 != 29) {
                            i11 = 22;
                            if (i14 == 22 || i14 == 23) {
                                this.a.setText(qo6.L0(2131753481));
                            } else if (i14 == 11) {
                                boolean z7 = kh6Var.S1;
                                TextView textView8 = this.a;
                                if (z7) {
                                    textView8.setText(qo6.L0(2131752333));
                                } else {
                                    textView8.setText(qo6.L0(2131752331));
                                }
                            } else if (i14 == 34) {
                                this.a.setText(qo6.L0(2131752564));
                            } else if (i14 == i9) {
                                this.a.setText(qo6.L0(2131750750));
                            } else if (i14 != 14 || kh6Var.R1 <= 1) {
                                this.a.setText(qo6.L0(2131748617));
                            } else {
                                this.a.setText(qo6.L0(2131751641));
                            }
                            this.a.setTextSize(1, 20.0f);
                            TextView textView9 = this.a;
                            int i31 = ord.A6;
                            qsd.X(textView9, i31, kh6Var.K0);
                            this.a.setGravity(i10);
                            if (i14 != 19 || i14 == 32 || kh6Var.f1()) {
                                ip0 ip0Var = new ip0(context);
                                this.c = ip0Var;
                                ip0Var.a(kh6Var.W1.i, false);
                                if (i14 == 32) {
                                    ip0Var.setVisibility(8);
                                }
                                if (kh6Var.Y1) {
                                    addView(this.a, tzg.t(-2, -2, 1, 0, z ? 8 : i11, 0, 0));
                                    LinearLayout linearLayout = new LinearLayout(getContext());
                                    linearLayout.setOrientation(0);
                                    linearLayout.setClipChildren(false);
                                    FrameLayout frameLayout2 = new FrameLayout(getContext());
                                    int M3 = an.M(f7);
                                    int i32 = ord.U6;
                                    qsd.B(frameLayout2, ord.Z(M3, ord.u0(i32, kh6Var.K0)), qsd.M(i32), kh6Var.K0);
                                    vg0 vg0Var = new vg0(getContext());
                                    vg0Var.setRoundRadius(an.M(f7));
                                    TLRPC.Chat O0 = kq7.w1(kh6Var.a).O0(Long.valueOf(-kh6Var.U1));
                                    je0 je0Var = new je0();
                                    je0Var.p(O0);
                                    vg0Var.g(O0, je0Var);
                                    frameLayout2.addView(vg0Var, tzg.c(28.0f, 28));
                                    TextView textView10 = new TextView(getContext());
                                    if (O0 != null) {
                                        textView10.setText(O0.title);
                                    }
                                    textView10.setSingleLine(true);
                                    textView10.setMaxLines(1);
                                    textView10.setEllipsize(TextUtils.TruncateAt.END);
                                    textView10.setTextSize(1, 13.0f);
                                    qsd.X(textView10, i31, kh6Var.K0);
                                    frameLayout2.addView(textView10, tzg.d(-2, -2.0f, 16, 36.0f, 0.0f, 12.0f, 0.0f));
                                    linearLayout.addView(frameLayout2, tzg.t(-2, 28, 80, 18, 0, 18, 0));
                                    LayoutTransition layoutTransition = new LayoutTransition();
                                    layoutTransition.setDuration(100L);
                                    layoutTransition.enableTransitionType(4);
                                    linearLayout.setLayoutTransition(layoutTransition);
                                    linearLayout.addView(ip0Var, tzg.t(-2, -2, 48, -30, 2, 18, 0));
                                    addView(linearLayout, tzg.t(-2, 38, 17, 0, -4, 0, 12));
                                    m6h.a(linearLayout);
                                    b = 1;
                                    linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: gh6
                                        public final /* synthetic */ ih6 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b3 = b;
                                            ih6 ih6Var = this.b;
                                            switch (b3) {
                                                case 0:
                                                    e eVar2 = ih6Var.e.E2;
                                                    if (eVar2 != null) {
                                                        ti0 ti0Var = new ti0();
                                                        ti0Var.a = true;
                                                        eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), ti0Var);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    kh6 kh6Var2 = ih6Var.e;
                                                    kh6Var2.q1.presentFragment(rx1.ra(kh6Var2.U1));
                                                    kh6Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                    TextView textView11 = new TextView(context);
                                    this.b = textView11;
                                    textView11.setText(an.X2(str2));
                                    this.b.setTextSize(b, f7);
                                    this.b.setGravity(b);
                                    TextView textView12 = this.b;
                                    textView12.setLineSpacing(textView12.getLineSpacingExtra(), this.b.getLineSpacingMultiplier() * 1.1f);
                                    if (i14 != 18) {
                                        krd krdVar = kh6Var.K0;
                                        boolean z8 = krdVar instanceof ua3;
                                        TextView textView13 = this.b;
                                        if (z8) {
                                            qsd.X(textView13, ord.s6, krdVar);
                                        } else {
                                            qsd.X(textView13, i31, krdVar);
                                        }
                                    } else {
                                        qsd.X(this.b, i31, kh6Var.K0);
                                    }
                                    View view = this.b;
                                    if (i14 != 19) {
                                        addView(view, tzg.t(-2, -2, 1, 24, -2, 24, 17));
                                    } else {
                                        addView(view, tzg.t(-2, -2, 1, 24, 0, 24, 24));
                                    }
                                    if (i14 == 31) {
                                        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).bottomMargin = an.M(15.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).bottomMargin = an.M(6.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = an.M(12.0f);
                                    }
                                    kh6Var.s1();
                                    return;
                                }
                                LinearLayout linearLayout2 = new LinearLayout(context);
                                this.d = linearLayout2;
                                linearLayout2.setOrientation(0);
                                this.d.setWeightSum(1.0f);
                                this.d.addView(this.a, tzg.p(-2, -2, 1.0f, 0));
                                this.d.addView(ip0Var, tzg.t(-2, -2, 48, 0, 2, 0, 0));
                                addView(this.d, tzg.t(-2, -2, 1, 12, z ? 8 : i11, 12, 9));
                            } else {
                                addView(this.a, tzg.t(-2, -2, 1, 0, z ? 8 : i11, 0, 10));
                            }
                            b = 1;
                            TextView textView112 = new TextView(context);
                            this.b = textView112;
                            textView112.setText(an.X2(str2));
                            this.b.setTextSize(b, f7);
                            this.b.setGravity(b);
                            TextView textView122 = this.b;
                            textView122.setLineSpacing(textView122.getLineSpacingExtra(), this.b.getLineSpacingMultiplier() * 1.1f);
                            if (i14 != 18) {
                            }
                            View view2 = this.b;
                            if (i14 != 19) {
                            }
                            if (i14 == 31) {
                            }
                            kh6Var.s1();
                            return;
                        }
                        this.a.setText(qo6.L0(2131753488));
                    }
                    i11 = 22;
                    this.a.setTextSize(1, 20.0f);
                    TextView textView92 = this.a;
                    int i312 = ord.A6;
                    qsd.X(textView92, i312, kh6Var.K0);
                    this.a.setGravity(i10);
                    if (i14 != 19) {
                    }
                    ip0 ip0Var2 = new ip0(context);
                    this.c = ip0Var2;
                    ip0Var2.a(kh6Var.W1.i, false);
                    if (i14 == 32) {
                    }
                    if (kh6Var.Y1) {
                    }
                }
                i7 = 1;
                if (mfe.h(kh6Var.a).p()) {
                }
                i6 = i23;
                f6 = 1.0f;
                float f112 = i22 / i23;
                if (i14 != 18) {
                }
                if (i26 != 0) {
                }
                if (i14 != 11) {
                }
                if (kh6Var.x2.isEmpty()) {
                }
                bf0 bf0Var2 = new bf0(context, false);
                bf0Var2.a.q = an.M(3.33f);
                bf0Var2.setSize(an.M(72.0f));
                bf0Var2.setStepFactor(0.4f);
                min = Math.min(arrayList3.size(), 3);
                bf0Var2.setCount(min);
                while (i8 < min) {
                }
                bf0Var2.a(false);
                addView(bf0Var2, tzg.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                TextView textView14 = new TextView(context);
                textView14.setGravity(17);
                g19.w(textView14, i7, 20.0f);
                int i282 = ord.d5;
                g19.y(textView14, i282, kh6Var.K0, null, 2131748770);
                addView(textView14, tzg.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView22 = new TextView(context);
                textView22.setGravity(17);
                textView22.setTextSize(1, 14.0f);
                qsd.X(textView22, i282, kh6Var.K0);
                addView(textView22, tzg.t(-1, -2, 1, 32, 0, 32, 19));
                if (i14 == 34) {
                }
                ArrayList arrayList102 = kh6Var.w2;
                if (arrayList102 == null) {
                }
                if (arrayList3.size() == 1) {
                }
                textView22.setText(an.X2(str3));
                ArrayList arrayList112 = kh6Var.x2;
                if (arrayList112 == null) {
                }
                ArrayList arrayList122 = kh6Var.w2;
                if (arrayList122 == null) {
                }
                if (size - size2 > 0) {
                }
                ((ViewGroup.MarginLayoutParams) textView22.getLayoutParams()).bottomMargin = an.M(8.0f);
                kh6Var.d2 = true;
                kh6Var.s1();
            }
            if (i14 == 34) {
                int size9 = kh6Var.v2.size();
                ArrayList arrayList13 = kh6Var.v2;
                str = size9 == 1 ? qo6.a0(null, null, 2131748805, b03.p((TLRPC.User) arrayList13.get(0))) : qo6.G(arrayList13.size(), "InviteCallRestrictedUsers", Integer.valueOf(kh6Var.v2.size()));
            } else if (T3) {
                str = (String) kh6Var.G2.f;
            } else {
                str = (String) ((mfe.h(kh6Var.a).p() || kh6Var.H2) ? kh6Var.G2.e : kh6Var.G2.d);
            }
        }
        z = T3;
        str2 = str;
        jh6 jh6Var2 = kh6Var.G2;
        int i222 = jh6Var2.b;
        int i232 = jh6Var2.c;
        i6 = kh6Var.q2;
        if (i14 != 3) {
        }
        i7 = 1;
        if (mfe.h(kh6Var.a).p()) {
        }
        i6 = i232;
        f6 = 1.0f;
        float f1122 = i222 / i232;
        if (i14 != 18) {
        }
        if (i26 != 0) {
        }
        if (i14 != 11) {
        }
        if (kh6Var.x2.isEmpty()) {
        }
        bf0 bf0Var22 = new bf0(context, false);
        bf0Var22.a.q = an.M(3.33f);
        bf0Var22.setSize(an.M(72.0f));
        bf0Var22.setStepFactor(0.4f);
        min = Math.min(arrayList3.size(), 3);
        bf0Var22.setCount(min);
        while (i8 < min) {
        }
        bf0Var22.a(false);
        addView(bf0Var22, tzg.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
        TextView textView142 = new TextView(context);
        textView142.setGravity(17);
        g19.w(textView142, i7, 20.0f);
        int i2822 = ord.d5;
        g19.y(textView142, i2822, kh6Var.K0, null, 2131748770);
        addView(textView142, tzg.t(-1, -2, 1, 32, 0, 32, 9));
        TextView textView222 = new TextView(context);
        textView222.setGravity(17);
        textView222.setTextSize(1, 14.0f);
        qsd.X(textView222, i2822, kh6Var.K0);
        addView(textView222, tzg.t(-1, -2, 1, 32, 0, 32, 19));
        if (i14 == 34) {
        }
        ArrayList arrayList1022 = kh6Var.w2;
        if (arrayList1022 == null) {
        }
        if (arrayList3.size() == 1) {
        }
        textView222.setText(an.X2(str3));
        ArrayList arrayList1122 = kh6Var.x2;
        if (arrayList1122 == null) {
        }
        ArrayList arrayList1222 = kh6Var.w2;
        if (arrayList1222 == null) {
        }
        if (size - size2 > 0) {
        }
        ((ViewGroup.MarginLayoutParams) textView222.getLayoutParams()).bottomMargin = an.M(8.0f);
        kh6Var.d2 = true;
        kh6Var.s1();
    }
}
