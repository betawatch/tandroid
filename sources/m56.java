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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class m56 extends LinearLayout {
    public TextView a;
    public TextView b;
    public final mm0 c;
    public LinearLayout d;
    public final /* synthetic */ o56 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0d3d  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0d5e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0d8a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0d74  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0d4f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0ba3  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0baa  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0bfa  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0565 A[LOOP:0: B:229:0x0563->B:230:0x0565, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05f5  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0782  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x078c  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0796  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x078e  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x063b  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0442  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m56(o56 o56Var, Context context) {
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
        e eVar = o56Var.r1;
        this.e = o56Var;
        setOrientation(1);
        int i13 = o56.R2;
        setPadding(gl.M(6.0f) + o56Var.u0, 0, gl.M(6.0f) + o56Var.u0, 0);
        int i14 = o56Var.c2;
        n56 g1 = o56.g1(i14, o56Var.a);
        o56Var.H2 = g1;
        int i15 = g1.a;
        ce7 s1 = ce7.s1(o56Var.a);
        gr grVar = s1.l4;
        boolean M3 = s1.M3();
        boolean j1 = o56Var.j1();
        if (i14 == 31) {
            str = sc6.M0(j1 ? 2131753587 : 2131753586, null);
        } else if (i14 == 32) {
            str = o56Var.d1(true);
        } else if (i14 == 19) {
            ec2 ec2Var = o56Var.b2;
            if (ec2Var != null) {
                int i16 = ec2Var.getMessageObject().k.from_boosts_applied;
                TLRPC.Chat f1 = o56Var.f1();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) sc6.G(i16, "GroupBoostedByUserWithTimes", cec.k(o56Var.b2.getCurrentUser(), true)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) sc6.a0(null, null, 2131749243, f1 == null ? "" : f1.title));
                str = spannableStringBuilder.toString();
            } else if (eVar instanceof bd5) {
                str = sc6.G(on0.h(), "BoostingGroupBoostWhatAreBoostsDescription", new Object[0]);
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(o56Var.d1(true));
                if (fd2.N(o56Var.f1()) && j1) {
                    spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) sc6.M0(2131753314, null));
                }
                str = spannableStringBuilder2.toString();
            }
        } else if (i14 == 18) {
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = o56Var.W1;
            if (tL_premium_boostsStatus.level == 0) {
                int i17 = j1 ? 2131749167 : 2131752317;
                int i18 = tL_premium_boostsStatus.next_level_boosts;
                str = sc6.a0(null, null, i17, sc6.G(i18, "MoreBoosts", Integer.valueOf(i18)));
            } else {
                int i19 = j1 ? 2131749165 : 2131752315;
                int i20 = tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts;
                str = sc6.a0(null, null, i19, sc6.G(i20, "MoreBoosts", Integer.valueOf(i20)), sc6.G(o56Var.W1.level + 1, "BoostStories", new Object[0]));
            }
        } else if (i14 == 20) {
            str = sc6.a0(null, null, j1 ? 2131749164 : 2131752313, Integer.valueOf(o56Var.b1()));
        } else if (i14 == 24) {
            str = sc6.a0(null, null, j1 ? 2131749160 : 2131752310, Integer.valueOf(o56Var.b1()));
        } else if (i14 == 29) {
            str = sc6.a0(null, null, 2131749163, Integer.valueOf(grVar.l2.f()));
        } else if (i14 == 30) {
            str = sc6.a0(null, null, 2131752307, Integer.valueOf(grVar.b2.f()));
        } else if (i14 == 35) {
            str = sc6.a0(null, null, 2131752314, Integer.valueOf(grVar.c2.f()));
        } else if (i14 == 25) {
            if (j1) {
                f5 = grVar.k2.f();
                i5 = 2131749161;
            } else {
                f5 = grVar.f2.f();
                i5 = 2131752311;
            }
            str = sc6.a0(null, null, i5, Integer.valueOf(f5));
        } else if (i14 == 26) {
            if (j1) {
                f4 = grVar.k2.f();
                i4 = 2131749156;
            } else {
                f4 = grVar.f2.f();
                i4 = 2131752305;
            }
            str = sc6.a0(null, null, i4, Integer.valueOf(f4));
        } else if (i14 == 27) {
            str = sc6.a0(null, null, j1 ? 2131749158 : 2131752308, Integer.valueOf(grVar.d2.f()));
        } else if (i14 == 28) {
            if (j1) {
                f3 = grVar.m2.f();
                i3 = 2131749159;
            } else {
                f3 = grVar.e2.f();
                i3 = 2131752309;
            }
            str = sc6.a0(null, null, i3, Integer.valueOf(f3));
        } else if (i14 == 22) {
            if (j1) {
                f2 = grVar.j2.f();
                i2 = 2131749157;
            } else {
                f2 = grVar.n2.f();
                i2 = 2131752306;
            }
            str = sc6.a0(null, null, i2, Integer.valueOf(f2));
        } else if (i14 == 23) {
            if (j1) {
                f = grVar.g2.f();
                i = 2131749162;
            } else {
                f = grVar.o2.f();
                i = 2131752312;
            }
            str = sc6.a0(null, null, i, Integer.valueOf(f));
        } else if (i14 == 21) {
            int i21 = o56Var.M2;
            str = sc6.G(i21, "ReactionReachLvlForReaction", Integer.valueOf(i21));
        } else {
            if (i14 == 11) {
                boolean z3 = o56Var.T1;
                TLRPC.Chat chat = o56Var.J2;
                if (z3) {
                    boolean V = fd2.V(chat);
                    ArrayList arrayList4 = o56Var.w2;
                    if (V) {
                        int size3 = arrayList4.size();
                        ArrayList arrayList5 = o56Var.w2;
                        a0 = size3 == 1 ? sc6.a0(null, null, 2131748901, uv2.p((TLRPC.User) arrayList5.get(0))) : sc6.G(arrayList5.size(), "InviteChannelRestrictedUsers", Integer.valueOf(o56Var.w2.size()));
                    } else {
                        int size4 = arrayList4.size();
                        ArrayList arrayList6 = o56Var.w2;
                        a0 = size4 == 1 ? sc6.a0(null, null, 2131748866, uv2.p((TLRPC.User) arrayList6.get(0))) : sc6.G(arrayList6.size(), "InviteRestrictedUsers", Integer.valueOf(o56Var.w2.size()));
                    }
                } else {
                    boolean V2 = fd2.V(chat);
                    ArrayList arrayList7 = o56Var.w2;
                    if (V2) {
                        int size5 = arrayList7.size();
                        ArrayList arrayList8 = o56Var.w2;
                        a0 = size5 == 1 ? sc6.a0(null, null, 2131748904, uv2.p((TLRPC.User) arrayList8.get(0))) : sc6.G(arrayList8.size(), "InviteChannelRestrictedUsers2", Integer.valueOf(o56Var.w2.size()));
                    } else {
                        int size6 = arrayList7.size();
                        ArrayList arrayList9 = o56Var.w2;
                        a0 = size6 == 1 ? sc6.a0(null, null, 2131748869, uv2.p((TLRPC.User) arrayList9.get(0))) : sc6.G(arrayList9.size(), "InviteRestrictedUsers2", Integer.valueOf(o56Var.w2.size()));
                    }
                }
                str2 = a0;
                z = true;
                n56 n56Var = o56Var.H2;
                int i22 = n56Var.e;
                int i23 = n56Var.f;
                i6 = o56Var.r2;
                if (i14 != 3) {
                    i6 = ce7.s1(o56Var.a).G0.size() - 1;
                } else if (i14 == 7) {
                    i6 = pdc.c();
                } else if (i14 == 0) {
                    ArrayList W0 = ce7.s1(o56Var.a).W0(0);
                    i7 = 1;
                    int size7 = W0.size();
                    int i24 = 0;
                    for (int i25 = 0; i25 < size7; i25++) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) W0.get(i25);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && dialog.pinned) {
                            i24++;
                        }
                    }
                    i6 = i24;
                    if (!pdc.h(o56Var.a).p() || o56Var.I2) {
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
                    if ((i14 != 11 || i14 == 34) && !ce7.s1(o56Var.a).M3() && (!((arrayList = o56Var.y2) == null || arrayList.isEmpty()) || ((arrayList2 = o56Var.x2) != null && arrayList2.size() >= o56Var.w2.size()))) {
                        arrayList3 = o56Var.y2.isEmpty() ? o56Var.x2 : o56Var.y2;
                        jc0 jc0Var = new jc0(context, false);
                        jc0Var.a.q = gl.M(3.33f);
                        jc0Var.setSize(gl.M(72.0f));
                        jc0Var.setStepFactor(0.4f);
                        min = Math.min(arrayList3.size(), 3);
                        jc0Var.setCount(min);
                        for (i8 = 0; i8 < min; i8++) {
                            Long l = (Long) arrayList3.get(i8);
                            l.getClass();
                            jc0Var.b(i8, o56Var.a, ce7.s1(o56Var.a).X1(l));
                        }
                        jc0Var.a(false);
                        addView(jc0Var, que.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                        TextView textView = new TextView(context);
                        textView.setGravity(17);
                        km8.v(textView, i7, 20.0f);
                        int i28 = pqb.j5;
                        km8.x(textView, i28, o56Var.J0, null, 2131748874);
                        addView(textView, que.t(-1, -2, 1, 32, 0, 32, 9));
                        TextView textView2 = new TextView(context);
                        textView2.setGravity(17);
                        textView2.setTextSize(1, 14.0f);
                        nrb.X(textView2, i28, o56Var.J0);
                        addView(textView2, que.t(-1, -2, 1, 32, 0, 32, 19));
                        boolean z4 = i14 == 34;
                        ArrayList arrayList10 = o56Var.x2;
                        boolean z5 = arrayList10 == null && arrayList10.size() >= o56Var.y2.size();
                        if (arrayList3.size() == 1) {
                            str3 = sc6.a0(null, null, z4 ? 2131748913 : z5 ? 2131748883 : 2131748878, cec.l(ce7.s1(o56Var.a).X1((Long) arrayList3.get(0))));
                        } else if (arrayList3.size() == 2) {
                            str3 = sc6.a0(null, null, z4 ? 2131748911 : z5 ? 2131748881 : 2131748873, cec.l(ce7.s1(o56Var.a).X1((Long) arrayList3.get(0))), cec.l(ce7.s1(o56Var.a).X1((Long) arrayList3.get(1))));
                        } else if (arrayList3.size() == 3) {
                            str3 = sc6.a0(null, null, z4 ? 2131748912 : z5 ? 2131748882 : 2131748875, cec.l(ce7.s1(o56Var.a).X1((Long) arrayList3.get(0))), cec.l(ce7.s1(o56Var.a).X1((Long) arrayList3.get(1))), cec.l(ce7.s1(o56Var.a).X1((Long) arrayList3.get(2))));
                        } else {
                            String G = sc6.G(arrayList3.size() - 2, z4 ? "InviteCallMessagePremiumBlockedMany" : z5 ? "InviteMessagePremiumBlockedMany" : "InvitePremiumBlockedMany", cec.l(ce7.s1(o56Var.a).X1((Long) arrayList3.get(0))), cec.l(ce7.s1(o56Var.a).X1((Long) arrayList3.get(1))));
                            int size8 = arrayList3.size() - 2;
                            int v0 = pqb.v0(pqb.h5, o56Var.J0);
                            jc0Var.b = new dn8(pqb.Ck, pqb.Dk, -1, -1, null);
                            jc0Var.c = new enb(ck9.k(size8, "+"), 12.0f, gl.o1("fonts/num.otf"));
                            Paint paint = new Paint(1);
                            jc0Var.d = paint;
                            paint.setColor(v0);
                            str3 = G;
                        }
                        textView2.setText(gl.T2(str3));
                        ArrayList arrayList11 = o56Var.y2;
                        size = arrayList11 == null ? 0 : arrayList11.size();
                        ArrayList arrayList12 = o56Var.x2;
                        size2 = arrayList12 == null ? 0 : arrayList12.size();
                        if (size - size2 > 0 || ((size == 1 && size2 == 1) || !o56Var.T1)) {
                            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).bottomMargin = gl.M(8.0f);
                            o56Var.e2 = true;
                        } else {
                            final byte b2 = 0;
                            rm8 rm8Var = new rm8(o56Var.J0, context, false);
                            g1f.b(rm8Var, 0.02f, 1.2f);
                            rm8Var.b(sc6.M0(2131748876, null), new View.OnClickListener(this) { // from class: k56
                                public final /* synthetic */ m56 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b3 = b2;
                                    m56 m56Var = this.b;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = m56Var.e.F2;
                                            if (eVar2 != null) {
                                                bg0 bg0Var = new bg0();
                                                bg0Var.a = true;
                                                eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), bg0Var);
                                                break;
                                            }
                                            break;
                                        default:
                                            o56 o56Var2 = m56Var.e;
                                            o56Var2.r1.presentFragment(cv1.ga(o56Var2.V1));
                                            o56Var2.dismiss();
                                            break;
                                    }
                                }
                            }, false);
                            float f12 = (o56Var.u0 / gl.p) + 4.0f;
                            addView(rm8Var, que.k(f12, 0.0f, f12, 18.0f, -1, 48));
                            t8 t8Var = new t8(this, context);
                            t8Var.setGravity(17);
                            nrb.X(t8Var, pqb.z6, o56Var.J0);
                            t8Var.setText(" " + sc6.M0(2131748877, null) + " ");
                            t8Var.setTextSize(14.0f);
                            addView(t8Var, que.t(ep7.T2, -2, 1, 12, 0, 12, 20));
                            TextView textView3 = new TextView(context);
                            textView3.setGravity(17);
                            km8.v(textView3, 1, 20.0f);
                            km8.x(textView3, i28, o56Var.J0, null, 2131748917);
                            addView(textView3, que.t(-1, -2, 1, 32, 0, 32, 9));
                            TextView textView4 = new TextView(context);
                            textView4.setGravity(17);
                            textView4.setTextSize(1, 14.0f);
                            nrb.X(textView4, i28, o56Var.J0);
                            if (o56Var.y2.size() <= 1) {
                                textView4.setText(sc6.M0(2131748918, null));
                            } else {
                                textView4.setText(sc6.L0(2131748919));
                            }
                            addView(textView4, que.t(-1, -2, 1, 32, 0, 32, 19));
                        }
                        o56Var.x1();
                    }
                    if (i14 == 31 || i14 == 34) {
                        i9 = 6;
                        f7 = 14.0f;
                    } else {
                        f7 = 14.0f;
                        l56 l56Var = new l56(this, context, i15, i27, i23, f11, o56Var.J0);
                        o56Var.s2 = l56Var;
                        if (i26 != 0) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = o56Var.W1;
                            if (tL_premium_boostsStatus2 != null) {
                                yg1 yg1Var = o56Var.X1;
                                l56Var.h(tL_premium_boostsStatus2, yg1Var != null && yg1Var.l);
                            }
                        } else {
                            l56Var.setBagePosition(f6);
                            o56Var.s2.setType(i14);
                            o56Var.s2.x.setVisibility(8);
                            if (z) {
                                l56 l56Var2 = o56Var.s2;
                                l56Var2.J.setVisibility(8);
                                u46 u46Var = l56Var2.e;
                                if (u46Var != null) {
                                    u46Var.setPadding(gl.M(24.0f), gl.M(3.0f), gl.M(24.0f), gl.M(3.0f));
                                }
                                l56Var2.K = true;
                            } else if (pdc.h(o56Var.a).p() || o56Var.I2) {
                                o56Var.s2.w.setVisibility(8);
                                l56 l56Var3 = o56Var.s2;
                                i9 = 6;
                                if (i14 == 6) {
                                    l56Var3.x.setText("2 GB");
                                } else {
                                    l56Var3.x.setText(Integer.toString(i22));
                                }
                                z2 = false;
                                o56Var.s2.x.setVisibility(0);
                                i12 = 2;
                                if (i14 != i12 || i14 == 5) {
                                    o56Var.s2.I = z2;
                                }
                                addView(o56Var.s2, que.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                            }
                        }
                        i12 = 2;
                        i9 = 6;
                        z2 = false;
                        if (i14 != i12) {
                        }
                        o56Var.s2.I = z2;
                        addView(o56Var.s2, que.q(-1, -2, 0.0f, 0, -4, 0, -4, 0));
                    }
                    if (i14 == 31) {
                        FrameLayout frameLayout = new FrameLayout(context);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageDrawable(getContext().getDrawable(R.drawable.large_boosts));
                        i10 = 17;
                        frameLayout.addView(imageView, que.e(-2, -2, 17));
                        int M = gl.M(79.0f);
                        int i29 = pqb.Fi;
                        ShapeDrawable K = pqb.K(M, pqb.u0(i29));
                        jrb M2 = nrb.M(i29);
                        frameLayout.setBackground(K);
                        nrb.j(frameLayout, K, M2, null, null);
                        addView(frameLayout, que.t(79, 79, 1, 0, 23, 0, 0));
                    } else {
                        i10 = 17;
                    }
                    TextView textView5 = new TextView(context);
                    this.a = textView5;
                    textView5.setTypeface(gl.o());
                    if (i14 == 31) {
                        this.a.setText(sc6.L0(2131753585));
                    } else if (i14 == 32) {
                        this.a.setText(o56Var.e1());
                    } else if (i14 == 19) {
                        boolean z6 = eVar instanceof bd5;
                        TextView textView6 = this.a;
                        if (z6) {
                            textView6.setText(sc6.L0(2131753338));
                        } else {
                            textView6.setText(o56Var.e1());
                        }
                    } else if (i14 == 30) {
                        this.a.setText(o56Var.e1());
                    } else if (i14 == 35) {
                        this.a.setText(sc6.L0(2131743522));
                    } else if (i14 == 18) {
                        int i30 = o56Var.W1.level;
                        TextView textView7 = this.a;
                        if (i30 == 0) {
                            textView7.setText(sc6.L0(2131753514));
                        } else {
                            textView7.setText(sc6.L0(2131753329));
                        }
                    } else if (i14 == 21) {
                        this.a.setText(sc6.L0(2131746124));
                    } else if (i14 == 20) {
                        this.a.setText(sc6.L0(2131753520));
                    } else if (i14 == 24) {
                        this.a.setText(sc6.L0(2131753516));
                    } else if (i14 == 27) {
                        this.a.setText(sc6.L0(2131753517));
                    } else if (i14 == 28) {
                        this.a.setText(sc6.L0(2131753515));
                    } else if (i14 == 25) {
                        this.a.setText(sc6.L0(2131753519));
                    } else if (i14 == 26) {
                        this.a.setText(sc6.L0(2131753510));
                    } else {
                        if (i14 != 29) {
                            i11 = 22;
                            if (i14 == 22 || i14 == 23) {
                                this.a.setText(sc6.L0(2131753511));
                            } else if (i14 == 11) {
                                boolean z7 = o56Var.T1;
                                TextView textView8 = this.a;
                                if (z7) {
                                    textView8.setText(sc6.L0(2131752366));
                                } else {
                                    textView8.setText(sc6.L0(2131752364));
                                }
                            } else if (i14 == 34) {
                                this.a.setText(sc6.L0(2131752594));
                            } else if (i14 == i9) {
                                this.a.setText(sc6.L0(2131750784));
                            } else if (i14 != 14 || o56Var.S1 <= 1) {
                                this.a.setText(sc6.L0(2131748724));
                            } else {
                                this.a.setText(sc6.L0(2131751675));
                            }
                            this.a.setTextSize(1, 20.0f);
                            TextView textView9 = this.a;
                            int i31 = pqb.G6;
                            nrb.X(textView9, i31, o56Var.J0);
                            this.a.setGravity(i10);
                            if (i14 != 19 || i14 == 32 || o56Var.k1()) {
                                mm0 mm0Var = new mm0(context);
                                this.c = mm0Var;
                                mm0Var.a(o56Var.X1.i, false);
                                if (i14 == 32) {
                                    mm0Var.setVisibility(8);
                                }
                                if (o56Var.Z1) {
                                    addView(this.a, que.t(-2, -2, 1, 0, z ? 8 : i11, 0, 0));
                                    LinearLayout linearLayout = new LinearLayout(getContext());
                                    linearLayout.setOrientation(0);
                                    linearLayout.setClipChildren(false);
                                    FrameLayout frameLayout2 = new FrameLayout(getContext());
                                    int M4 = gl.M(f7);
                                    int i32 = pqb.a7;
                                    nrb.B(frameLayout2, pqb.b0(M4, pqb.v0(i32, o56Var.J0)), nrb.M(i32), o56Var.J0);
                                    de0 de0Var = new de0(getContext());
                                    de0Var.setRoundRadius(gl.M(f7));
                                    TLRPC.Chat M0 = ce7.s1(o56Var.a).M0(Long.valueOf(-o56Var.V1));
                                    rb0 rb0Var = new rb0();
                                    rb0Var.p(M0);
                                    de0Var.g(M0, rb0Var);
                                    frameLayout2.addView(de0Var, que.c(28.0f, 28));
                                    TextView textView10 = new TextView(getContext());
                                    if (M0 != null) {
                                        textView10.setText(M0.title);
                                    }
                                    textView10.setSingleLine(true);
                                    textView10.setMaxLines(1);
                                    textView10.setEllipsize(TextUtils.TruncateAt.END);
                                    textView10.setTextSize(1, 13.0f);
                                    nrb.X(textView10, i31, o56Var.J0);
                                    frameLayout2.addView(textView10, que.d(-2, -2.0f, 16, 36.0f, 0.0f, 12.0f, 0.0f));
                                    linearLayout.addView(frameLayout2, que.t(-2, 28, 80, 18, 0, 18, 0));
                                    LayoutTransition layoutTransition = new LayoutTransition();
                                    layoutTransition.setDuration(100L);
                                    layoutTransition.enableTransitionType(4);
                                    linearLayout.setLayoutTransition(layoutTransition);
                                    linearLayout.addView(mm0Var, que.t(-2, -2, 48, -30, 2, 18, 0));
                                    addView(linearLayout, que.t(-2, 38, 17, 0, -4, 0, 12));
                                    g1f.a(linearLayout);
                                    b = 1;
                                    linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: k56
                                        public final /* synthetic */ m56 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b3 = b;
                                            m56 m56Var = this.b;
                                            switch (b3) {
                                                case 0:
                                                    e eVar2 = m56Var.e.F2;
                                                    if (eVar2 != null) {
                                                        bg0 bg0Var = new bg0();
                                                        bg0Var.a = true;
                                                        eVar2.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), bg0Var);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    o56 o56Var2 = m56Var.e;
                                                    o56Var2.r1.presentFragment(cv1.ga(o56Var2.V1));
                                                    o56Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                    TextView textView11 = new TextView(context);
                                    this.b = textView11;
                                    textView11.setText(gl.T2(str2));
                                    this.b.setTextSize(b, f7);
                                    this.b.setGravity(b);
                                    TextView textView12 = this.b;
                                    textView12.setLineSpacing(textView12.getLineSpacingExtra(), this.b.getLineSpacingMultiplier() * 1.1f);
                                    if (i14 != 18) {
                                        kqb kqbVar = o56Var.J0;
                                        boolean z8 = kqbVar instanceof g63;
                                        TextView textView13 = this.b;
                                        if (z8) {
                                            nrb.X(textView13, pqb.y6, kqbVar);
                                        } else {
                                            nrb.X(textView13, i31, kqbVar);
                                        }
                                    } else {
                                        nrb.X(this.b, i31, o56Var.J0);
                                    }
                                    View view = this.b;
                                    if (i14 != 19) {
                                        addView(view, que.t(-2, -2, 1, 24, -2, 24, 17));
                                    } else {
                                        addView(view, que.t(-2, -2, 1, 24, 0, 24, 24));
                                    }
                                    if (i14 == 31) {
                                        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).bottomMargin = gl.M(15.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).bottomMargin = gl.M(6.0f);
                                        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = gl.M(12.0f);
                                    }
                                    o56Var.x1();
                                    return;
                                }
                                LinearLayout linearLayout2 = new LinearLayout(context);
                                this.d = linearLayout2;
                                linearLayout2.setOrientation(0);
                                this.d.setWeightSum(1.0f);
                                this.d.addView(this.a, que.p(-2, -2, 1.0f, 0));
                                this.d.addView(mm0Var, que.t(-2, -2, 48, 0, 2, 0, 0));
                                addView(this.d, que.t(-2, -2, 1, 12, z ? 8 : i11, 12, 9));
                            } else {
                                addView(this.a, que.t(-2, -2, 1, 0, z ? 8 : i11, 0, 10));
                            }
                            b = 1;
                            TextView textView112 = new TextView(context);
                            this.b = textView112;
                            textView112.setText(gl.T2(str2));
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
                            o56Var.x1();
                            return;
                        }
                        this.a.setText(sc6.L0(2131753518));
                    }
                    i11 = 22;
                    this.a.setTextSize(1, 20.0f);
                    TextView textView92 = this.a;
                    int i312 = pqb.G6;
                    nrb.X(textView92, i312, o56Var.J0);
                    this.a.setGravity(i10);
                    if (i14 != 19) {
                    }
                    mm0 mm0Var2 = new mm0(context);
                    this.c = mm0Var2;
                    mm0Var2.a(o56Var.X1.i, false);
                    if (i14 == 32) {
                    }
                    if (o56Var.Z1) {
                    }
                }
                i7 = 1;
                if (pdc.h(o56Var.a).p()) {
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
                if (o56Var.y2.isEmpty()) {
                }
                jc0 jc0Var2 = new jc0(context, false);
                jc0Var2.a.q = gl.M(3.33f);
                jc0Var2.setSize(gl.M(72.0f));
                jc0Var2.setStepFactor(0.4f);
                min = Math.min(arrayList3.size(), 3);
                jc0Var2.setCount(min);
                while (i8 < min) {
                }
                jc0Var2.a(false);
                addView(jc0Var2, que.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
                TextView textView14 = new TextView(context);
                textView14.setGravity(17);
                km8.v(textView14, i7, 20.0f);
                int i282 = pqb.j5;
                km8.x(textView14, i282, o56Var.J0, null, 2131748874);
                addView(textView14, que.t(-1, -2, 1, 32, 0, 32, 9));
                TextView textView22 = new TextView(context);
                textView22.setGravity(17);
                textView22.setTextSize(1, 14.0f);
                nrb.X(textView22, i282, o56Var.J0);
                addView(textView22, que.t(-1, -2, 1, 32, 0, 32, 19));
                if (i14 == 34) {
                }
                ArrayList arrayList102 = o56Var.x2;
                if (arrayList102 == null) {
                }
                if (arrayList3.size() == 1) {
                }
                textView22.setText(gl.T2(str3));
                ArrayList arrayList112 = o56Var.y2;
                if (arrayList112 == null) {
                }
                ArrayList arrayList122 = o56Var.x2;
                if (arrayList122 == null) {
                }
                if (size - size2 > 0) {
                }
                ((ViewGroup.MarginLayoutParams) textView22.getLayoutParams()).bottomMargin = gl.M(8.0f);
                o56Var.e2 = true;
                o56Var.x1();
            }
            if (i14 == 34) {
                int size9 = o56Var.w2.size();
                ArrayList arrayList13 = o56Var.w2;
                str = size9 == 1 ? sc6.a0(null, null, 2131748909, uv2.p((TLRPC.User) arrayList13.get(0))) : sc6.G(arrayList13.size(), "InviteCallRestrictedUsers", Integer.valueOf(o56Var.w2.size()));
            } else {
                str = M3 ? o56Var.H2.d : (pdc.h(o56Var.a).p() || o56Var.I2) ? o56Var.H2.c : o56Var.H2.b;
            }
        }
        z = M3;
        str2 = str;
        n56 n56Var2 = o56Var.H2;
        int i222 = n56Var2.e;
        int i232 = n56Var2.f;
        i6 = o56Var.r2;
        if (i14 != 3) {
        }
        i7 = 1;
        if (pdc.h(o56Var.a).p()) {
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
        if (o56Var.y2.isEmpty()) {
        }
        jc0 jc0Var22 = new jc0(context, false);
        jc0Var22.a.q = gl.M(3.33f);
        jc0Var22.setSize(gl.M(72.0f));
        jc0Var22.setStepFactor(0.4f);
        min = Math.min(arrayList3.size(), 3);
        jc0Var22.setCount(min);
        while (i8 < min) {
        }
        jc0Var22.a(false);
        addView(jc0Var22, que.t(((min - 1) * 30) + 72, 72, 1, 0, 16, 0, 13));
        TextView textView142 = new TextView(context);
        textView142.setGravity(17);
        km8.v(textView142, i7, 20.0f);
        int i2822 = pqb.j5;
        km8.x(textView142, i2822, o56Var.J0, null, 2131748874);
        addView(textView142, que.t(-1, -2, 1, 32, 0, 32, 9));
        TextView textView222 = new TextView(context);
        textView222.setGravity(17);
        textView222.setTextSize(1, 14.0f);
        nrb.X(textView222, i2822, o56Var.J0);
        addView(textView222, que.t(-1, -2, 1, 32, 0, 32, 19));
        if (i14 == 34) {
        }
        ArrayList arrayList1022 = o56Var.x2;
        if (arrayList1022 == null) {
        }
        if (arrayList3.size() == 1) {
        }
        textView222.setText(gl.T2(str3));
        ArrayList arrayList1122 = o56Var.y2;
        if (arrayList1122 == null) {
        }
        ArrayList arrayList1222 = o56Var.x2;
        if (arrayList1222 == null) {
        }
        if (size - size2 > 0) {
        }
        ((ViewGroup.MarginLayoutParams) textView222.getLayoutParams()).bottomMargin = gl.M(8.0f);
        o56Var.e2 = true;
        o56Var.x1();
    }
}
