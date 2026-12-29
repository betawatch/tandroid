// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class bb2 extends e implements pu5, ax7 {
    public long A0;
    public bxb B0;
    public dxb C0;
    public TLRPC.TL_chatAdminRights D0;
    public TLRPC.TL_chatBannedRights E0;
    public TLRPC.TL_chatBannedRights F0;
    public final long G0;
    public LinearLayout H;
    public k2d H0;
    public EditTextBoldCursor I;
    public l2d I0;
    public LinearLayout J;
    public boolean J0;
    public tma K;
    public boolean K0;
    public pie L;
    public boolean L0;
    public pie M;
    public boolean M0;
    public pie N;
    public boolean N0;
    public pie O;
    public boolean O0;
    public pie P;
    public yyb P0;
    public qd8 Q;
    public ujd Q0;
    public pie R;
    public boolean R0;
    public pie S;
    public boolean S0;
    public pie T;
    public boolean T0;
    public fje U;
    public final ArrayList U0;
    public pie V;
    public final xa2 V0;
    public LinearLayout W;
    public ic9 W0;
    public LinearLayout X;
    public ValueAnimator X0;
    public pie Y;
    public pie Z;
    public jva a;
    public pie a0;
    public ze b;
    public pie b0;
    public UndoView c;
    public pie c0;
    public LinearLayout d;
    public pie d0;
    public od0 e;
    public pie e0;
    public u91 f;
    public pie f0;
    public ya2 g0;
    public AnimatorSet h;
    public FrameLayout h0;
    public nke i0;
    public pie j0;
    public pie k0;
    public wp2 l0;
    public fje m0;
    public RadialProgressView n;
    public pie n0;
    public fje o0;
    public pie p0;
    public pie q0;
    public final sd0 r;
    public pie r0;
    public final qu5 s;
    public pie s0;
    public pie t0;
    public pie u0;
    public pie v0;
    public ay3 w;
    public fje w0;
    public t1 x;
    public fje x0;
    public m8a y;
    public pie y0;
    public TLRPC.FileLocation z0;

    public bb2(Bundle bundle) {
        super(bundle);
        this.U0 = new ArrayList();
        this.V0 = new xa2(this);
        this.r = new sd0((ule) null);
        this.A0 = bundle.getLong("chat_id", 0L);
        this.G0 = bundle.getLong("user_id", 0L);
        if (this.A0 == 0) {
            this.s = new qu5(0, false, false);
        } else {
            bxb O0 = getMessagesController().O0(Long.valueOf(this.A0));
            this.s = new qu5((O0 == null || !qe2.V(O0)) ? 2 : 1, true, true);
        }
    }

    public static SpannableStringBuilder j0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        gk4 gk4Var = new gk4(10);
        gk4Var.a.setTypeface(nm.r1("fonts/num.otf"));
        gk4Var.f = yle.v0(null, yle.uk, false);
        gk4Var.n = false;
        spannableStringBuilder.setSpan(gk4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public static String m0(k2d k2dVar) {
        String str = k2dVar.username;
        if (str != null) {
            return str;
        }
        ArrayList<a4d> arrayList = k2dVar.usernames;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            a4d a4dVar = arrayList.get(i);
            i++;
            a4d a4dVar2 = a4dVar;
            if (a4dVar2.active) {
                return a4dVar2.username;
            }
        }
        return null;
    }

    public final void A0(boolean z, boolean z2) {
        if (this.n == null) {
            return;
        }
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
        if (!z2) {
            RadialProgressView radialProgressView = this.n;
            if (z) {
                radialProgressView.setAlpha(1.0f);
                this.n.setVisibility(0);
                this.f.setAlpha(1.0f);
                this.f.setVisibility(0);
                return;
            }
            radialProgressView.setAlpha(0.0f);
            this.n.setVisibility(4);
            this.f.setAlpha(0.0f);
            this.f.setVisibility(4);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.h = animatorSet2;
        RadialProgressView radialProgressView2 = this.n;
        if (z) {
            radialProgressView2.setVisibility(0);
            this.f.setVisibility(0);
            AnimatorSet animatorSet3 = this.h;
            RadialProgressView radialProgressView3 = this.n;
            Property property = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.f, (Property<u91, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.f, (Property<u91, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new y7((Object) this, z, (byte) 15));
        this.h.start();
    }

    @Override // pu5
    public final boolean B() {
        return false;
    }

    public final void B0() {
        pie pieVar;
        pie pieVar2;
        ge8 ge8Var;
        int u0;
        ArrayList<Integer> arrayList;
        qd8 qd8Var = this.Q;
        if (qd8Var != null) {
            bxb bxbVar = this.B0;
            pie pieVar3 = this.S;
            boolean z = (pieVar3 != null && pieVar3.getVisibility() == 0) || ((pieVar = this.V) != null && pieVar.getVisibility() == 0) || ((qe2.n0(this.B0) && qe2.N(this.B0)) || ((pieVar2 = this.R) != null && pieVar2.getVisibility() == 0));
            Paint paint = qd8Var.n;
            int i = qd8Var.a;
            ule uleVar = qd8Var.d;
            if (bxbVar != null) {
                qd8Var.w = z;
                qd8Var.r = new mie(oz3.m(bxbVar.title, yle.i2.getFontMetricsInt(), false, null, 0), 13.0f, nm.o());
                ge8 ge8Var2 = qd8Var.x;
                if (ge8Var2 != null) {
                    ge8Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = bxbVar.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i2 = ge8.j;
                    int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
                    ge8Var = new ge8(i3, i3, i3, tL_emojiStatusCollectible.document_id);
                    qd8Var.x = ge8Var;
                } else {
                    if (qe2.I(bxbVar) >= 0) {
                        ge8 c = ge8.c(i, qe2.I(bxbVar));
                        c.a = nm.M(11.0f);
                        c.d();
                        ge8Var = c;
                    } else {
                        ge8Var = null;
                    }
                    qd8Var.x = ge8Var;
                }
                if (ge8Var != null) {
                    ge8Var.e(qd8Var);
                }
                TLRPC.PeerColor peerColor = bxbVar.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    boolean a = uleVar != null ? uleVar.a() : yle.I.o();
                    int i4 = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
                    if (!a || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    int intValue = arrayList.get(0).intValue() | (-16777216);
                    int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
                    int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
                    qd8Var.r.m(i4);
                    paint.setColor(yle.q1(0.1f, i4));
                    ge8 ge8Var3 = new ge8(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
                    ge8Var3.a = nm.M(11.0f);
                    ge8Var3.d();
                    qd8Var.y = ge8Var3;
                    ge8Var3.e(qd8Var);
                    return;
                }
                int F = qe2.F(bxbVar);
                if (F < 7) {
                    int i5 = yle.l8[F];
                    qd8Var.s = i5;
                    u0 = yle.u0(i5, uleVar);
                } else {
                    l01 l01Var = mk7.w1(t9f.w0).K3;
                    ck7 g = l01Var != null ? l01Var.g(F) : null;
                    if (g != null) {
                        qd8Var.s = -1;
                        u0 = g.f();
                    } else {
                        int i6 = yle.l8[0];
                        qd8Var.s = i6;
                        u0 = yle.u0(i6, uleVar);
                    }
                }
                qd8Var.r.m(u0);
                paint.setColor(yle.q1(0.1f, u0));
                ge8 a2 = ge8.a(i, F);
                a2.a = nm.M(11.0f);
                a2.d();
                qd8Var.y = a2;
                a2.e(qd8Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C0(boolean z, boolean z2) {
        boolean z3;
        int i;
        int i2;
        int i3;
        int i4;
        String str;
        int i5;
        dxb dxbVar;
        String str2;
        int i6;
        String M0;
        pie pieVar;
        pie pieVar2;
        pie pieVar3;
        pie pieVar4;
        String str3;
        int i7;
        pie pieVar5;
        pie pieVar6;
        pie pieVar7;
        pie pieVar8;
        pie pieVar9;
        bxb O0;
        if (z && (O0 = getMessagesController().O0(Long.valueOf(this.A0))) != null) {
            this.B0 = O0;
        }
        boolean t0 = qe2.t0(this.B0);
        fje fjeVar = this.U;
        if (fjeVar != null) {
            fjeVar.setVisibility((this.M == null && this.N == null && ((pieVar7 = this.O) == null || pieVar7.getVisibility() != 0) && (((pieVar8 = this.S) == null || pieVar8.getVisibility() != 0) && ((pieVar9 = this.L) == null || pieVar9.getVisibility() != 0))) ? 8 : 0);
        }
        pie pieVar10 = this.d0;
        if (pieVar10 != null) {
            pieVar10.setVisibility(qe2.T(this.B0) ? 0 : 8);
        }
        pie pieVar11 = this.O;
        if (pieVar11 != null) {
            dxb dxbVar2 = this.C0;
            if (dxbVar2 == null || (!this.N0 && dxbVar2.linked_chat_id == 0)) {
                pieVar11.setVisibility(8);
            } else {
                pieVar11.setVisibility(0);
                if (this.C0.linked_chat_id == 0) {
                    this.O.u(fj6.M0(2131751312, "Discussion"), fj6.M0(2131751304, "DiscussionInfoShort"), false, R.drawable.msg_discuss, true);
                } else {
                    bxb O02 = getMessagesController().O0(Long.valueOf(this.C0.linked_chat_id));
                    if (O02 == null) {
                        this.O.setVisibility(8);
                    } else if (this.N0) {
                        String K = qe2.K(O02, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        pie pieVar12 = this.O;
                        if (isEmpty) {
                            pieVar12.u(fj6.M0(2131751312, "Discussion"), O02.title, false, R.drawable.msg_discuss, true);
                        } else {
                            pieVar12.u(fj6.M0(2131751312, "Discussion"), h50.i("@", K), false, R.drawable.msg_discuss, true);
                        }
                    } else {
                        String K2 = qe2.K(O02, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        pie pieVar13 = this.O;
                        if (isEmpty2) {
                            String M02 = fj6.M0(2131748519, "LinkedChannel");
                            String str4 = O02.title;
                            pie pieVar14 = this.V;
                            pieVar13.u(M02, str4, false, R.drawable.msg_channel, pieVar14 != null && pieVar14.getVisibility() == 0);
                        } else {
                            String M03 = fj6.M0(2131748519, "LinkedChannel");
                            String i8 = h50.i("@", K2);
                            pie pieVar15 = this.V;
                            pieVar13.u(M03, i8, false, R.drawable.msg_channel, pieVar15 != null && pieVar15.getVisibility() == 0);
                        }
                    }
                }
            }
        }
        pie pieVar16 = this.L;
        if (pieVar16 != null) {
            dxb dxbVar3 = this.C0;
            if (dxbVar3 == null || !dxbVar3.can_set_location) {
                pieVar16.setVisibility(8);
            } else {
                pieVar16.setVisibility(0);
                qwb qwbVar = this.C0.location;
                boolean z4 = qwbVar instanceof rwb;
                pie pieVar17 = this.L;
                if (z4) {
                    pieVar17.q(fj6.M0(2131753914, "AttachLocation"), ((rwb) qwbVar).address, z2, true);
                } else {
                    pieVar17.q(fj6.M0(2131753914, "AttachLocation"), "Unknown address", z2, true);
                }
            }
        }
        if (this.M != null) {
            dxb dxbVar4 = this.C0;
            if (dxbVar4 == null || !(dxbVar4.location instanceof rwb)) {
                boolean z5 = this.B0.noforwards;
                if (this.N0) {
                    if (t0) {
                        str3 = "TypePublic";
                        i7 = 2131743335;
                    } else if (z5) {
                        str3 = "TypePrivateRestrictedForwards";
                        i7 = 2131743336;
                    } else {
                        str3 = "TypePrivate";
                        i7 = 2131743339;
                    }
                    M0 = fj6.M0(i7, str3);
                } else {
                    if (t0) {
                        str2 = "TypePublicGroup";
                        i6 = 2131743334;
                    } else if (z5) {
                        str2 = "TypePrivateGroupRestrictedForwards";
                        i6 = 2131743337;
                    } else {
                        str2 = "TypePrivateGroup";
                        i6 = 2131743338;
                    }
                    M0 = fj6.M0(i6, str2);
                }
                String str5 = M0;
                boolean z6 = this.N0;
                pie pieVar18 = this.M;
                if (z6) {
                    String M04 = fj6.M0(2131752201, "ChannelType");
                    pie pieVar19 = this.S;
                    pieVar18.u(M04, str5, false, R.drawable.msg_channel, (pieVar19 != null && pieVar19.getVisibility() == 0) || ((pieVar3 = this.O) != null && pieVar3.getVisibility() == 0) || ((pieVar4 = this.V) != null && pieVar4.getVisibility() == 0));
                } else {
                    String M05 = fj6.M0(2131749034, "GroupType");
                    pie pieVar20 = this.S;
                    pieVar18.u(M05, str5, false, R.drawable.msg_groups, (pieVar20 != null && pieVar20.getVisibility() == 0) || ((pieVar = this.O) != null && pieVar.getVisibility() == 0) || ((pieVar2 = this.V) != null && pieVar2.getVisibility() == 0));
                }
            } else {
                String M06 = !t0 ? fj6.M0(2131743344, "TypeLocationGroupEdit") : String.format(h50.k(new StringBuilder("https://"), getMessagesController().S2, "/%s"), qe2.K(this.B0, false));
                pie pieVar21 = this.M;
                String M07 = fj6.M0(2131743345, "TypeLocationGroup");
                pie pieVar22 = this.S;
                pieVar21.u(M07, M06, false, R.drawable.msg_channel, (pieVar22 != null && pieVar22.getVisibility() == 0) || ((pieVar5 = this.O) != null && pieVar5.getVisibility() == 0) || ((pieVar6 = this.V) != null && pieVar6.getVisibility() == 0));
            }
        }
        byte b = 2;
        if (this.S != null) {
            if (!this.O0 || this.J0) {
                str = "ChatHistoryVisible";
                i5 = 2131752152;
            } else {
                str = "ChatHistoryHidden";
                i5 = 2131752156;
            }
            this.S.u(fj6.M0(2131752153, "ChatHistoryShort"), fj6.M0(i5, str), z2, R.drawable.msg_discuss, this.V != null);
            this.S.setEnabled(!this.J0);
            boolean z7 = (this.J0 || t0 || ((dxbVar = this.C0) != null && (dxbVar.linked_chat_id != 0 || (dxbVar.location instanceof rwb)))) ? false : true;
            ValueAnimator valueAnimator = this.X0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (this.S.getAlpha() <= 0.0f && !z7) {
                this.S.setVisibility(8);
                B0();
            } else if (this.S.getVisibility() != 0 || this.S.getAlpha() < 1.0f || !z7) {
                ArrayList arrayList = new ArrayList();
                int i9 = 0;
                boolean z8 = false;
                while (i9 < this.J.getChildCount()) {
                    LinearLayout linearLayout = this.J;
                    if (z8) {
                        arrayList.add(linearLayout.getChildAt(i9));
                    } else if (linearLayout.getChildAt(i9) == this.S) {
                        z8 = true;
                    }
                    i9++;
                    z8 = z8;
                }
                int i10 = 0;
                boolean z9 = false;
                while (i10 < this.x.getChildCount()) {
                    t1 t1Var = this.x;
                    if (z9) {
                        arrayList.add(t1Var.getChildAt(i10));
                    } else if (t1Var.getChildAt(i10) == this.J) {
                        z9 = true;
                    }
                    i10++;
                    z9 = z9;
                }
                if (this.S.getVisibility() != 0) {
                    this.S.setAlpha(0.0f);
                    this.S.setTranslationY((-r5.getHeight()) / 2.0f);
                }
                this.S.setVisibility(0);
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    ((View) arrayList.get(i11)).setTranslationY((1.0f - this.S.getAlpha()) * (-this.S.getHeight()));
                }
                pie pieVar23 = this.S;
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(pieVar23.getAlpha(), z7 ? 1.0f : 0.0f);
                    this.X0 = ofFloat;
                    ofFloat.addUpdateListener(new rl(this, arrayList, (byte) 9));
                    this.X0.addListener(new yx(this, z7, arrayList, b));
                    this.X0.setDuration(320L);
                    this.X0.setInterpolator(i63.h);
                    this.X0.start();
                } else {
                    pieVar23.setAlpha(z7 ? 1.0f : 0.0f);
                    this.S.setTranslationY(((-r5.getHeight()) / 2.0f) * (z7 ? 0.0f : 1.0f));
                    this.S.setScaleY(((z7 ? 1.0f : 0.0f) * 0.8f) + 0.2f);
                    this.S.setVisibility(z7 ? 0 : 8);
                    for (int i12 = 0; i12 < arrayList.size(); i12++) {
                        ((View) arrayList.get(i12)).setTranslationY(0.0f);
                    }
                    this.X0 = null;
                }
            }
        }
        if (this.Y != null) {
            if (this.C0 != null) {
                pie pieVar24 = this.Z;
                if (pieVar24 != null) {
                    if (pieVar24.getParent() == null) {
                        i = 0;
                        this.W.addView(this.Z, this.W.indexOfChild(this.Y) + 1, euh.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    this.Z.setVisibility(this.C0.requests_pending > 0 ? i : 8);
                } else {
                    i = 0;
                }
                if (!this.N0 || qe2.Y(this.B0)) {
                    boolean T = qe2.T(this.B0);
                    pie pieVar25 = this.Y;
                    if (T) {
                        CharSequence M08 = fj6.M0(2131752308, "ChannelMembers");
                        Object[] objArr = new Object[1];
                        objArr[i] = Integer.valueOf(this.C0.participants_count);
                        pieVar25.u(M08, String.format("%d", objArr), false, R.drawable.msg_groups, true);
                    } else {
                        CharSequence M09 = fj6.M0(2131752308, "ChannelMembers");
                        Object[] objArr2 = new Object[1];
                        objArr2[i] = Integer.valueOf(this.C0.participants.participants.size());
                        pieVar25.u(M09, String.format("%d", objArr2), false, R.drawable.msg_groups, this.Z.getVisibility() == 0 ? 1 : i);
                    }
                    bxb bxbVar = this.B0;
                    if (!bxbVar.gigagroup || qe2.Y(bxbVar)) {
                        int i13 = this.J0 ? 16 : 15;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.B0.default_banned_rights;
                        if (tL_chatBannedRights != null) {
                            int i14 = !tL_chatBannedRights.send_plain ? 1 : 0;
                            if (!tL_chatBannedRights.edit_rank) {
                                i14++;
                            }
                            i2 = vh2.w0(tL_chatBannedRights) + i14;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = this.B0.default_banned_rights;
                            if (!tL_chatBannedRights2.pin_messages) {
                                i2++;
                            }
                            if (!tL_chatBannedRights2.invite_users) {
                                i2++;
                            }
                            if (this.J0 && !tL_chatBannedRights2.manage_topics) {
                                i2++;
                            }
                            if (!tL_chatBannedRights2.change_info) {
                                i2++;
                            }
                            i3 = i13;
                        } else {
                            i2 = i13;
                            i3 = i2;
                        }
                        pie pieVar26 = this.c0;
                        String M010 = fj6.M0(2131752262, null);
                        Integer valueOf = Integer.valueOf(i2);
                        Integer valueOf2 = Integer.valueOf(i3);
                        Object[] objArr3 = new Object[2];
                        objArr3[i] = valueOf;
                        objArr3[1] = valueOf2;
                        pieVar26.u(M010, String.format("%d/%d", objArr3), z2, R.drawable.msg_permissions, true);
                        z3 = z2;
                    } else {
                        pie pieVar27 = this.c0;
                        CharSequence M011 = fj6.M0(2131752389, null);
                        dxb dxbVar5 = this.C0;
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(Math.max(dxbVar5.banned_count, dxbVar5.kicked_count));
                        CharSequence format = String.format("%d", objArr4);
                        pie pieVar28 = this.d0;
                        pieVar27.u(M011, format, false, R.drawable.msg_user_remove, (pieVar28 == null || pieVar28.getVisibility() != 0) ? i : 1);
                        z3 = z2;
                    }
                    pie pieVar29 = this.Z;
                    if (pieVar29 != null) {
                        CharSequence M012 = fj6.M0(2131748241, "MemberRequests");
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(this.C0.requests_pending);
                        CharSequence format2 = String.format("%d", objArr5);
                        pie pieVar30 = this.d0;
                        pieVar29.u(M012, format2, false, R.drawable.msg_requests, (pieVar30 == null || pieVar30.getVisibility() != 0) ? i : 1);
                    }
                } else {
                    pie pieVar31 = this.Y;
                    String M013 = fj6.M0(2131752214, "ChannelSubscribers");
                    Object[] objArr6 = new Object[1];
                    objArr6[i] = Integer.valueOf(this.C0.participants_count);
                    pieVar31.u(M013, String.format("%d", objArr6), false, R.drawable.msg_groups, true);
                    pie pieVar32 = this.c0;
                    CharSequence M014 = fj6.M0(2131752389, null);
                    dxb dxbVar6 = this.C0;
                    Object[] objArr7 = new Object[1];
                    objArr7[i] = Integer.valueOf(Math.max(dxbVar6.banned_count, dxbVar6.kicked_count));
                    CharSequence format3 = String.format("%d", objArr7);
                    pie pieVar33 = this.d0;
                    pieVar32.u(M014, format3, false, R.drawable.msg_user_remove, (pieVar33 == null || pieVar33.getVisibility() != 0) ? i : 1);
                    z3 = z2;
                }
                pie pieVar34 = this.b0;
                String M015 = fj6.M0(2131752454, "ChannelAdministrators");
                boolean T2 = qe2.T(this.B0);
                dxb dxbVar7 = this.C0;
                if (T2) {
                    i4 = dxbVar7.admins_count;
                } else if (dxbVar7 == null) {
                    i4 = 1;
                } else {
                    int size = dxbVar7.participants.participants.size();
                    int i15 = i;
                    int i16 = i15;
                    while (i15 < size) {
                        TLRPC.ChatParticipant chatParticipant = this.C0.participants.participants.get(i15);
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            i16++;
                        }
                        i15++;
                    }
                    i4 = i16;
                }
                Object[] objArr8 = new Object[1];
                objArr8[i] = Integer.valueOf(i4);
                pieVar34.u(M015, String.format("%d", objArr8), false, R.drawable.msg_admins, true);
            } else {
                z3 = z2;
                i = 0;
                if (!this.N0 || qe2.Y(this.B0)) {
                    pie pieVar35 = this.Y;
                    String M016 = fj6.M0(2131752308, "ChannelMembers");
                    pie pieVar36 = this.d0;
                    pieVar35.o(R.drawable.msg_groups, M016, pieVar36 != null && pieVar36.getVisibility() == 0);
                    boolean z10 = this.B0.gigagroup;
                    pie pieVar37 = this.c0;
                    if (z10) {
                        String M017 = fj6.M0(2131752389, null);
                        pie pieVar38 = this.d0;
                        pieVar37.o(R.drawable.msg_chats_remove, M017, pieVar38 != null && pieVar38.getVisibility() == 0);
                    } else {
                        pieVar37.o(R.drawable.msg_permissions, fj6.M0(2131752262, null), true);
                    }
                } else {
                    this.Y.o(R.drawable.msg_groups, fj6.M0(2131752214, "ChannelSubscribers"), true);
                    pie pieVar39 = this.c0;
                    String M018 = fj6.M0(2131752389, null);
                    pie pieVar40 = this.d0;
                    pieVar39.o(R.drawable.msg_chats_remove, M018, pieVar40 != null && pieVar40.getVisibility() == 0);
                }
                this.b0.o(R.drawable.msg_admins, fj6.M0(2131752454, "ChannelAdministrators"), true);
            }
            this.T.setVisibility(qe2.w(1, this.B0) ? i : 8);
            F0(z3);
            if (this.C0 == null || !qe2.y(3, this.B0) || (t0 && this.B0.creator)) {
                this.a0.setVisibility(8);
            } else {
                int i17 = this.C0.invitesCount;
                pie pieVar41 = this.a0;
                if (i17 > 0) {
                    pieVar41.u(fj6.M0(2131748782, "InviteLinks"), Integer.toString(this.C0.invitesCount), false, R.drawable.msg_link2, true);
                } else {
                    pieVar41.u(fj6.M0(2131748782, "InviteLinks"), "1", false, R.drawable.msg_link2, true);
                }
            }
        }
        if (this.P != null) {
            G0(null);
        }
    }

    public final void D0(boolean z) {
        an3 an3Var;
        ul3 ul3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof yv1) {
                    yv1 yv1Var = (yv1) fragmentStack.get(i);
                    if (yv1Var.getArguments().getLong("chat_id") == this.A0) {
                        ((ActionBarLayout) getParentLayout()).c0(yv1Var, false);
                        yv1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, yv1Var)) {
                            ex7.e().j(yv1Var.pa);
                        }
                        if (z && !this.L0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.A0);
                            ((ActionBarLayout) getParentLayout()).b(i, new xxe(bundle));
                            i++;
                        }
                    }
                } else if (z && this.L0 && (fragmentStack.get(i) instanceof xxe)) {
                    xxe xxeVar = (xxe) fragmentStack.get(i);
                    if (xxeVar.e() != null && xxeVar.e().id == this.A0) {
                        ((ActionBarLayout) getParentLayout()).c0(xxeVar, false);
                        i--;
                    }
                } else if (z && this.L0 && (fragmentStack.get(i) instanceof an3) && (an3Var = (an3) fragmentStack.get(i)) != null && (ul3Var = an3Var.K3) != null && ul3Var.c()) {
                    an3Var.K3.a();
                }
                i++;
            }
        }
    }

    public final void E0() {
        if (this.p0 == null) {
            return;
        }
        if (this.H0.usernames.size() <= 1) {
            this.p0.u(fj6.M0(2131752948, null), "t.me/" + this.H0.username, false, R.drawable.msg_link2, true);
            return;
        }
        ArrayList<a4d> arrayList = this.H0.usernames;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            a4d a4dVar = arrayList.get(i2);
            i2++;
            if (a4dVar.active) {
                i++;
            }
        }
        this.p0.u(fj6.M0(2131752947, null), fj6.a0(null, null, 2131752946, Integer.valueOf(i), Integer.valueOf(this.H0.usernames.size())), false, R.drawable.msg_link2, true);
    }

    public final void F0(boolean z) {
        String str;
        String str2;
        int i;
        dxb P0 = getMessagesController().P0(this.A0);
        boolean V = qe2.V(this.B0);
        yyb yybVar = this.P0;
        if (yybVar == null || (yybVar instanceof azb)) {
            String M0 = fj6.M0(2131745910, null);
            if (P0 == null || !P0.paid_reactions_available) {
                str = M0;
                this.T.u(fj6.M0(2131745918, null), str, z, R.drawable.msg_reactions2, true);
            }
            str2 = "1";
        } else if (yybVar instanceof bzb) {
            bzb bzbVar = (bzb) yybVar;
            int i2 = 0;
            for (0; i < bzbVar.reactions.size(); i + 1) {
                TLRPC.Reaction reaction = bzbVar.reactions.get(i);
                if (reaction instanceof TLRPC.TL_reactionEmoji) {
                    lsb lsbVar = (lsb) getMediaDataController().r.get(((TLRPC.TL_reactionEmoji) reaction).emoticon);
                    if (lsbVar != null) {
                        if (lsbVar.inactive) {
                        }
                        i2++;
                    }
                } else {
                    i = reaction instanceof TLRPC.TL_reactionCustomEmoji ? 0 : i + 1;
                    i2++;
                }
            }
            if (V) {
                if (P0 != null && P0.paid_reactions_available) {
                    i2++;
                }
                str2 = i2 == 0 ? fj6.M0(2131745910, null) : String.valueOf(i2);
            } else {
                int min = Math.min(getMediaDataController().n.size(), i2);
                str2 = min == 0 ? fj6.M0(2131745910, null) : fj6.a0(null, null, 2131745915, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
            }
        } else {
            str2 = fj6.M0(2131745917, null);
        }
        str = str2;
        this.T.u(fj6.M0(2131745918, null), str, z, R.drawable.msg_reactions2, true);
    }

    public final void G0(Long l) {
        bxb bxbVar = this.B0;
        if (bxbVar == null || this.P == null) {
            return;
        }
        long j = 0;
        if (!(l != null ? l.longValue() >= 0 : bxbVar.broadcast_messages_allowed)) {
            this.P.u(fj6.M0(2131746627, null), fj6.M0(2131746617, null), false, R.drawable.msg_markunread, true);
            return;
        }
        bxb O0 = getMessagesController().O0(Long.valueOf(this.B0.linked_monoforum_id));
        if (l != null) {
            j = l.longValue();
        } else if (O0 != null) {
            j = O0.send_paid_messages_stars;
        }
        this.P.u(fj6.M0(2131746627, null), l9b.j1(false, fj6.a0(null, null, 2131746601, Long.valueOf(j)), 0.66f, null), false, R.drawable.msg_markunread, true);
    }

    @Override // pu5
    public final void N(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // pu5
    public final void W(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.g6));
        hashSet.add(Integer.valueOf(yle.qj));
        hashSet.add(Integer.valueOf(yle.pj));
        hashSet.add(Integer.valueOf(yle.oj));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x0854  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x08b8  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x094f  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x098e  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x09b0  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x09ea  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0a11  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0a1e  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0a2b  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0a58  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0875  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x108a  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x1097  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x10f7  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x1123  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x112b  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x10fc  */
    /* JADX WARN: Type inference failed for: r22v18 */
    /* JADX WARN: Type inference failed for: r22v20 */
    /* JADX WARN: Type inference failed for: r22v21 */
    /* JADX WARN: Type inference failed for: r22v4, types: [boolean] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        ?? r22;
        int i;
        int i2;
        Context context2;
        Integer num;
        final bb2 bb2Var;
        wme wmeVar;
        int i3;
        int i4;
        Integer num2;
        boolean z;
        wsb wsbVar;
        wsb wsbVar2;
        bxb bxbVar;
        k2d k2dVar;
        final bb2 bb2Var2;
        float f;
        bxb bxbVar2;
        dxb dxbVar;
        long j;
        long j2;
        boolean z2;
        String format;
        int i5;
        boolean z3;
        pie pieVar;
        pie pieVar2;
        int i6;
        pie pieVar3;
        pie pieVar4;
        pie pieVar5;
        pie pieVar6;
        dxb dxbVar2;
        boolean z4;
        int i7;
        Context context3;
        FrameLayout frameLayout;
        dxb dxbVar3;
        final byte b = 1;
        setHasOwnBackground(true);
        ay3 ay3Var = this.w;
        if (ay3Var != null) {
            ay3Var.q();
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 25));
        zz0 zz0Var = new zz0(this, context, (byte) 2);
        zz0Var.setOnTouchListener(new r52((byte) 1));
        this.fragmentView = zz0Var;
        t1 t1Var = new t1(context, (byte) 12);
        this.x = t1Var;
        m8a m8aVar = new m8a(context, this.x, this.resourceProvider, false);
        this.y = m8aVar;
        m8aVar.setFillViewport(true);
        this.y.setDrawBackground(true);
        zz0Var.addView(this.y, euh.c(-1.0f, -1));
        this.y.addView(t1Var, new FrameLayout.LayoutParams(-1, -2));
        t1Var.setOrientation(1);
        this.simpleActionBar.setTitle(fj6.L0(2131752346));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = this.d;
        int i8 = yle.X5;
        ane.h(i8, null, linearLayout2);
        t1Var.addView(this.d, euh.o(-1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d.addView(frameLayout2, euh.o(-1, -2));
        byte b2 = 3;
        od0 od0Var = new od0(b2, context, this);
        this.e = od0Var;
        od0Var.setRoundRadius(this.J0 ? nm.M(16.0f) : nm.M(32.0f));
        if (this.H0 != null || qe2.d(this.B0)) {
            od0 od0Var2 = this.e;
            boolean z5 = fj6.a0;
            frameLayout2.addView(od0Var2, euh.d(64, 64.0f, (z5 ? 5 : 3) | 48, z5 ? 0.0f : 16.0f, 12.0f, z5 ? 16.0f : 0.0f, 8.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            u91 u91Var = new u91(this, context, paint, b2);
            this.f = u91Var;
            boolean z6 = fj6.a0;
            frameLayout2.addView(u91Var, euh.d(64, 64.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 16.0f, 12.0f, z6 ? 16.0f : 0.0f, 8.0f));
            RadialProgressView radialProgressView = new RadialProgressView(context);
            this.n = radialProgressView;
            radialProgressView.setSize(nm.M(30.0f));
            this.n.setProgressColor(-1);
            this.n.setNoProgress(false);
            RadialProgressView radialProgressView2 = this.n;
            boolean z7 = fj6.a0;
            frameLayout2.addView(radialProgressView2, euh.d(64, 64.0f, (z7 ? 5 : 3) | 48, z7 ? 0.0f : 16.0f, 12.0f, z7 ? 16.0f : 0.0f, 8.0f));
            A0(false, false);
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: na2
                public final /* synthetic */ bb2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b;
                    au5 au5Var = null;
                    byte b4 = 4;
                    bb2 bb2Var3 = this.b;
                    switch (b3) {
                        case 0:
                            Bundle i9 = y69.i(9, "chatMode");
                            i9.putLong("chat_id", bb2Var3.A0);
                            i9.putLong("welcome_messages_chat_id", bb2Var3.A0);
                            bb2Var3.presentFragment(new yv1(i9));
                            break;
                        case 1:
                            xa2 xa2Var = bb2Var3.V0;
                            long j3 = bb2Var3.G0;
                            if (!bb2Var3.s.g()) {
                                k2d b22 = j3 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j3));
                                if (b22 == null) {
                                    bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i10 = chatPhoto2.dc_id;
                                        if (i10 != 0) {
                                            chatPhoto2.photo_big.dc_id = i10;
                                        }
                                        dxb dxbVar4 = bb2Var3.C0;
                                        if (dxbVar4 != null) {
                                            TLRPC.Photo photo = dxbVar4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i11 = userProfilePhoto2.dc_id;
                                        if (i11 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i11;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bb2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            vh2 vh2Var = new vh2(bundle);
                            vh2Var.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bb2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            vh2 vh2Var2 = new vh2(bundle2);
                            vh2Var2.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var2);
                            break;
                        case 4:
                            bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                            break;
                        case 5:
                            bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                            break;
                        case 6:
                            bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                            break;
                        case 7:
                            bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bb2Var3.G0);
                            bb2Var3.presentFragment(new ng1(bundle3));
                            break;
                        case 9:
                            bb2Var3.presentFragment(new dc(bb2Var3.G0));
                            break;
                        case 10:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bb2Var3.v0();
                            break;
                        case 13:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                            break;
                        case 14:
                            bb2Var3.q0();
                            break;
                        case 15:
                            bb2 bb2Var4 = this.b;
                            qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(bb2Var3)) {
                                lk6 lk6Var = new lk6(4);
                                lk6Var.p0 = -bb2Var3.A0;
                                dxb dxbVar5 = bb2Var3.C0;
                                if (dxbVar5 != null) {
                                    qwb qwbVar = dxbVar5.location;
                                    if (qwbVar instanceof rwb) {
                                        lk6Var.L0 = (rwb) qwbVar;
                                    }
                                }
                                lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                bb2Var3.presentFragment(lk6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j4 = bb2Var3.A0;
                            pie pieVar7 = bb2Var3.L;
                            ob2 ob2Var = new ob2(j4, pieVar7 != null && pieVar7.getVisibility() == 0);
                            dxb dxbVar6 = bb2Var3.C0;
                            ob2Var.c0 = dxbVar6;
                            if (dxbVar6 != null) {
                                o2c o2cVar = dxbVar6.exported_invite;
                                if (o2cVar != null) {
                                    ob2Var.p0 = o2cVar;
                                } else {
                                    ob2Var.l0(false);
                                }
                            }
                            bb2Var3.presentFragment(ob2Var);
                            break;
                        case 18:
                            ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                            ob2Var2.u0 = true;
                            bb2Var3.presentFragment(ob2Var2);
                            break;
                        case 19:
                            long j5 = bb2Var3.A0;
                            ec2 ec2Var = new ec2(null);
                            ec2Var.w = new ArrayList();
                            ec2Var.S = false;
                            ec2Var.T = false;
                            ec2Var.I = j5;
                            bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                            ec2Var.f = O02;
                            ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                            ec2Var.h = bb2Var3.C0;
                            bb2Var3.presentFragment(ec2Var);
                            break;
                        case 20:
                            nt8 nt8Var = new nt8(bb2Var3.A0);
                            nt8Var.s = new ta2(bb2Var3, b4);
                            bb2Var3.presentFragment(nt8Var);
                            break;
                        case 21:
                            bb2Var3.n0();
                            break;
                        case 22:
                            yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                            yi5Var.c = bb2Var3.Q0;
                            yi5Var.p0 = bb2Var3;
                            bb2Var3.presentFragment(yi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bb2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                            vh2 vh2Var3 = new vh2(bundle4);
                            vh2Var3.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var3);
                            break;
                        case 24:
                            sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                            dxb dxbVar7 = bb2Var3.C0;
                            sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                            bb2Var3.presentFragment(sr6Var);
                            break;
                        default:
                            if (!qe2.V(bb2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bb2Var3.A0);
                                af2 af2Var = new af2(bundle5);
                                dxb dxbVar8 = bb2Var3.C0;
                                af2Var.b = dxbVar8;
                                if (dxbVar8 != null) {
                                    if (af2Var.a == null) {
                                        af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                    }
                                    af2Var.d = new ArrayList();
                                    yyb yybVar = dxbVar8.available_reactions;
                                    if (yybVar instanceof zyb) {
                                        af2Var.w = (byte) 0;
                                    } else if (yybVar instanceof azb) {
                                        af2Var.w = (byte) 2;
                                    } else if (yybVar instanceof bzb) {
                                        bzb bzbVar = (bzb) yybVar;
                                        while (r9 < bzbVar.reactions.size()) {
                                            if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        af2Var.w = (byte) 1;
                                    }
                                }
                                bb2Var3.presentFragment(af2Var);
                                break;
                            } else {
                                bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                break;
                            }
                    }
                }
            });
        } else {
            od0 od0Var3 = this.e;
            boolean z8 = fj6.a0;
            frameLayout2.addView(od0Var3, euh.d(64, 64.0f, (z8 ? 5 : 3) | 48, z8 ? 0.0f : 16.0f, 12.0f, z8 ? 16.0f : 0.0f, 12.0f));
        }
        ay3 ay3Var2 = new ay3(context, zz0Var, this);
        this.w = ay3Var2;
        long j3 = this.G0;
        if (j3 != 0) {
            r22 = 0;
            ay3Var2.setHint(fj6.L0(2131752967));
        } else if (this.N0) {
            ay3Var2.setHint(fj6.M0(2131751047, "EnterChannelName"));
            r22 = false;
        } else {
            ay3Var2.setHint(fj6.M0(2131749064, "GroupName"));
            r22 = false;
        }
        ay3 ay3Var3 = this.w;
        bxb bxbVar3 = this.B0;
        ay3Var3.setEnabled((bxbVar3 != null || qe2.d(bxbVar3)) ? true : r22);
        ay3 ay3Var4 = this.w;
        ay3Var4.setFocusable(ay3Var4.isEnabled());
        this.w.getEditText().addTextChangedListener(new u(this, (byte) 13));
        InputFilter[] inputFilterArr = new InputFilter[1];
        inputFilterArr[r22] = new InputFilter.LengthFilter(128);
        this.w.setFilters(inputFilterArr);
        ay3 ay3Var5 = this.w;
        boolean z9 = fj6.a0;
        frameLayout2.addView(ay3Var5, euh.d(-1, -2.0f, 16, z9 ? 5.0f : 96.0f, 0.0f, z9 ? 96.0f : 5.0f, 0.0f));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.H = linearLayout3;
        linearLayout3.setOrientation(1);
        t1Var.addView(this.H, euh.o(-1, -2));
        if (this.H0 != null || qe2.d(this.B0)) {
            ya2 ya2Var = new ya2(context);
            this.g0 = ya2Var;
            ane.Q(ya2Var, yle.L0(r22), null, ane.M(yle.c6));
            this.g0.g(yle.p6, yle.o6);
            final byte b3 = 12;
            this.g0.setOnClickListener(new View.OnClickListener(this) { // from class: na2
                public final /* synthetic */ bb2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    au5 au5Var = null;
                    byte b4 = 4;
                    bb2 bb2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i9 = y69.i(9, "chatMode");
                            i9.putLong("chat_id", bb2Var3.A0);
                            i9.putLong("welcome_messages_chat_id", bb2Var3.A0);
                            bb2Var3.presentFragment(new yv1(i9));
                            break;
                        case 1:
                            xa2 xa2Var = bb2Var3.V0;
                            long j32 = bb2Var3.G0;
                            if (!bb2Var3.s.g()) {
                                k2d b22 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i10 = chatPhoto2.dc_id;
                                        if (i10 != 0) {
                                            chatPhoto2.photo_big.dc_id = i10;
                                        }
                                        dxb dxbVar4 = bb2Var3.C0;
                                        if (dxbVar4 != null) {
                                            TLRPC.Photo photo = dxbVar4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i11 = userProfilePhoto2.dc_id;
                                        if (i11 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i11;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bb2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            vh2 vh2Var = new vh2(bundle);
                            vh2Var.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bb2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            vh2 vh2Var2 = new vh2(bundle2);
                            vh2Var2.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var2);
                            break;
                        case 4:
                            bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                            break;
                        case 5:
                            bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                            break;
                        case 6:
                            bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                            break;
                        case 7:
                            bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bb2Var3.G0);
                            bb2Var3.presentFragment(new ng1(bundle3));
                            break;
                        case 9:
                            bb2Var3.presentFragment(new dc(bb2Var3.G0));
                            break;
                        case 10:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bb2Var3.v0();
                            break;
                        case 13:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                            break;
                        case 14:
                            bb2Var3.q0();
                            break;
                        case 15:
                            bb2 bb2Var4 = this.b;
                            qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(bb2Var3)) {
                                lk6 lk6Var = new lk6(4);
                                lk6Var.p0 = -bb2Var3.A0;
                                dxb dxbVar5 = bb2Var3.C0;
                                if (dxbVar5 != null) {
                                    qwb qwbVar = dxbVar5.location;
                                    if (qwbVar instanceof rwb) {
                                        lk6Var.L0 = (rwb) qwbVar;
                                    }
                                }
                                lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                bb2Var3.presentFragment(lk6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j4 = bb2Var3.A0;
                            pie pieVar7 = bb2Var3.L;
                            ob2 ob2Var = new ob2(j4, pieVar7 != null && pieVar7.getVisibility() == 0);
                            dxb dxbVar6 = bb2Var3.C0;
                            ob2Var.c0 = dxbVar6;
                            if (dxbVar6 != null) {
                                o2c o2cVar = dxbVar6.exported_invite;
                                if (o2cVar != null) {
                                    ob2Var.p0 = o2cVar;
                                } else {
                                    ob2Var.l0(false);
                                }
                            }
                            bb2Var3.presentFragment(ob2Var);
                            break;
                        case 18:
                            ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                            ob2Var2.u0 = true;
                            bb2Var3.presentFragment(ob2Var2);
                            break;
                        case 19:
                            long j5 = bb2Var3.A0;
                            ec2 ec2Var = new ec2(null);
                            ec2Var.w = new ArrayList();
                            ec2Var.S = false;
                            ec2Var.T = false;
                            ec2Var.I = j5;
                            bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                            ec2Var.f = O02;
                            ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                            ec2Var.h = bb2Var3.C0;
                            bb2Var3.presentFragment(ec2Var);
                            break;
                        case 20:
                            nt8 nt8Var = new nt8(bb2Var3.A0);
                            nt8Var.s = new ta2(bb2Var3, b4);
                            bb2Var3.presentFragment(nt8Var);
                            break;
                        case 21:
                            bb2Var3.n0();
                            break;
                        case 22:
                            yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                            yi5Var.c = bb2Var3.Q0;
                            yi5Var.p0 = bb2Var3;
                            bb2Var3.presentFragment(yi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bb2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                            vh2 vh2Var3 = new vh2(bundle4);
                            vh2Var3.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var3);
                            break;
                        case 24:
                            sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                            dxb dxbVar7 = bb2Var3.C0;
                            sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                            bb2Var3.presentFragment(sr6Var);
                            break;
                        default:
                            if (!qe2.V(bb2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bb2Var3.A0);
                                af2 af2Var = new af2(bundle5);
                                dxb dxbVar8 = bb2Var3.C0;
                                af2Var.b = dxbVar8;
                                if (dxbVar8 != null) {
                                    if (af2Var.a == null) {
                                        af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                    }
                                    af2Var.d = new ArrayList();
                                    yyb yybVar = dxbVar8.available_reactions;
                                    if (yybVar instanceof zyb) {
                                        af2Var.w = (byte) 0;
                                    } else if (yybVar instanceof azb) {
                                        af2Var.w = (byte) 2;
                                    } else if (yybVar instanceof bzb) {
                                        bzb bzbVar = (bzb) yybVar;
                                        while (r9 < bzbVar.reactions.size()) {
                                            if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        af2Var.w = (byte) 1;
                                    }
                                }
                                bb2Var3.presentFragment(af2Var);
                                break;
                            } else {
                                bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                break;
                            }
                    }
                }
            });
            this.H.addView(this.g0, euh.o(-1, -2));
        }
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.I = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        ane.E(this.I, yle.B6);
        EditTextBoldCursor editTextBoldCursor2 = this.I;
        int i9 = yle.A6;
        ane.X(editTextBoldCursor2, i9, null);
        int i10 = r22;
        this.I.setPadding(i10, i10, i10, nm.M(6.0f));
        this.I.setBackgroundDrawable(null);
        this.I.setGravity(fj6.a0 ? 5 : 3);
        this.I.setInputType(180225);
        this.I.setImeOptions(6);
        this.I.setEnabled(this.H0 != null || qe2.d(this.B0));
        EditTextBoldCursor editTextBoldCursor3 = this.I;
        editTextBoldCursor3.setFocusable(editTextBoldCursor3.isEnabled());
        this.I.setFilters(new InputFilter[]{new InputFilter.LengthFilter(ex7.d4)});
        this.I.setHint(fj6.M0(2131751383, "DescriptionOptionalPlaceholder"));
        ane.u(this.I, i9);
        this.I.setCursorSize(nm.M(20.0f));
        this.I.setCursorWidth(1.5f);
        boolean isEnabled = this.I.isEnabled();
        LinearLayout linearLayout4 = this.H;
        EditTextBoldCursor editTextBoldCursor4 = this.I;
        if (isEnabled) {
            linearLayout4.addView(editTextBoldCursor4, euh.k(23.0f, 15.0f, 23.0f, 9.0f, -1, -2));
        } else {
            linearLayout4.addView(editTextBoldCursor4, euh.k(23.0f, 12.0f, 23.0f, 6.0f, -1, -2));
        }
        this.I.setOnEditorActionListener(new s6(this, (byte) 8));
        this.I.addTextChangedListener(new za2());
        tma tmaVar = new tma(context);
        this.K = tmaVar;
        t1Var.addView(tmaVar, euh.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.J = linearLayout5;
        linearLayout5.setOrientation(1);
        t1Var.addView(this.J, euh.o(-1, -2));
        bxb bxbVar4 = this.B0;
        CharSequence charSequence = "";
        if (bxbVar4 != null) {
            final byte b4 = 16;
            if (bxbVar4.megagroup && ((dxbVar3 = this.C0) == null || dxbVar3.can_set_location)) {
                pie pieVar7 = new pie(context);
                this.L = pieVar7;
                z4 = true;
                ane.Q(pieVar7, yle.L0(true), ane.M(i8), ane.M(yle.c6));
                this.J.addView(this.L, euh.o(-1, -2));
                this.L.setOnClickListener(new View.OnClickListener(this) { // from class: na2
                    public final /* synthetic */ bb2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b4;
                        au5 au5Var = null;
                        byte b42 = 4;
                        bb2 bb2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = y69.i(9, "chatMode");
                                i92.putLong("chat_id", bb2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                                bb2Var3.presentFragment(new yv1(i92));
                                break;
                            case 1:
                                xa2 xa2Var = bb2Var3.V0;
                                long j32 = bb2Var3.G0;
                                if (!bb2Var3.s.g()) {
                                    k2d b22 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, bb2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            dxb dxbVar4 = bb2Var3.C0;
                                            if (dxbVar4 != null) {
                                                TLRPC.Photo photo = dxbVar4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, bb2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", bb2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                vh2 vh2Var = new vh2(bundle);
                                vh2Var.J0(bb2Var3.C0);
                                bb2Var3.presentFragment(vh2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", bb2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                vh2 vh2Var2 = new vh2(bundle2);
                                vh2Var2.J0(bb2Var3.C0);
                                bb2Var3.presentFragment(vh2Var2);
                                break;
                            case 4:
                                bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                                break;
                            case 5:
                                bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                                break;
                            case 6:
                                bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                                break;
                            case 7:
                                bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", bb2Var3.G0);
                                bb2Var3.presentFragment(new ng1(bundle3));
                                break;
                            case 9:
                                bb2Var3.presentFragment(new dc(bb2Var3.G0));
                                break;
                            case 10:
                                f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                                break;
                            case 11:
                                f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                                break;
                            case 12:
                                bb2Var3.v0();
                                break;
                            case 13:
                                f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                                break;
                            case 14:
                                bb2Var3.q0();
                                break;
                            case 15:
                                bb2 bb2Var4 = this.b;
                                qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                                break;
                            case 16:
                                if (nm.L1(bb2Var3)) {
                                    lk6 lk6Var = new lk6(4);
                                    lk6Var.p0 = -bb2Var3.A0;
                                    dxb dxbVar5 = bb2Var3.C0;
                                    if (dxbVar5 != null) {
                                        qwb qwbVar = dxbVar5.location;
                                        if (qwbVar instanceof rwb) {
                                            lk6Var.L0 = (rwb) qwbVar;
                                        }
                                    }
                                    lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                    bb2Var3.presentFragment(lk6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = bb2Var3.A0;
                                pie pieVar72 = bb2Var3.L;
                                ob2 ob2Var = new ob2(j4, pieVar72 != null && pieVar72.getVisibility() == 0);
                                dxb dxbVar6 = bb2Var3.C0;
                                ob2Var.c0 = dxbVar6;
                                if (dxbVar6 != null) {
                                    o2c o2cVar = dxbVar6.exported_invite;
                                    if (o2cVar != null) {
                                        ob2Var.p0 = o2cVar;
                                    } else {
                                        ob2Var.l0(false);
                                    }
                                }
                                bb2Var3.presentFragment(ob2Var);
                                break;
                            case 18:
                                ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                                ob2Var2.u0 = true;
                                bb2Var3.presentFragment(ob2Var2);
                                break;
                            case 19:
                                long j5 = bb2Var3.A0;
                                ec2 ec2Var = new ec2(null);
                                ec2Var.w = new ArrayList();
                                ec2Var.S = false;
                                ec2Var.T = false;
                                ec2Var.I = j5;
                                bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                                ec2Var.f = O02;
                                ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                                ec2Var.h = bb2Var3.C0;
                                bb2Var3.presentFragment(ec2Var);
                                break;
                            case 20:
                                nt8 nt8Var = new nt8(bb2Var3.A0);
                                nt8Var.s = new ta2(bb2Var3, b42);
                                bb2Var3.presentFragment(nt8Var);
                                break;
                            case 21:
                                bb2Var3.n0();
                                break;
                            case 22:
                                yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                                yi5Var.c = bb2Var3.Q0;
                                yi5Var.p0 = bb2Var3;
                                bb2Var3.presentFragment(yi5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", bb2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                                vh2 vh2Var3 = new vh2(bundle4);
                                vh2Var3.J0(bb2Var3.C0);
                                bb2Var3.presentFragment(vh2Var3);
                                break;
                            case 24:
                                sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                                dxb dxbVar7 = bb2Var3.C0;
                                sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                                bb2Var3.presentFragment(sr6Var);
                                break;
                            default:
                                if (!qe2.V(bb2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", bb2Var3.A0);
                                    af2 af2Var = new af2(bundle5);
                                    dxb dxbVar8 = bb2Var3.C0;
                                    af2Var.b = dxbVar8;
                                    if (dxbVar8 != null) {
                                        if (af2Var.a == null) {
                                            af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                        }
                                        af2Var.d = new ArrayList();
                                        yyb yybVar = dxbVar8.available_reactions;
                                        if (yybVar instanceof zyb) {
                                            af2Var.w = (byte) 0;
                                        } else if (yybVar instanceof azb) {
                                            af2Var.w = (byte) 2;
                                        } else if (yybVar instanceof bzb) {
                                            bzb bzbVar = (bzb) yybVar;
                                            while (r9 < bzbVar.reactions.size()) {
                                                if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            af2Var.w = (byte) 1;
                                        }
                                    }
                                    bb2Var3.presentFragment(af2Var);
                                    break;
                                } else {
                                    bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            } else {
                z4 = true;
            }
            bxb bxbVar5 = this.B0;
            if (bxbVar5.creator) {
                dxb dxbVar4 = this.C0;
                if (dxbVar4 == null || dxbVar4.can_set_username) {
                    pie pieVar8 = new pie(context);
                    this.M = pieVar8;
                    ane.Q(pieVar8, yle.L0(z4), ane.M(i8), ane.M(yle.c6));
                    this.J.addView(this.M, euh.o(-1, -2));
                    final byte b5 = 17;
                    this.M.setOnClickListener(new View.OnClickListener(this) { // from class: na2
                        public final /* synthetic */ bb2 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b5;
                            au5 au5Var = null;
                            byte b42 = 4;
                            bb2 bb2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = y69.i(9, "chatMode");
                                    i92.putLong("chat_id", bb2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                                    bb2Var3.presentFragment(new yv1(i92));
                                    break;
                                case 1:
                                    xa2 xa2Var = bb2Var3.V0;
                                    long j32 = bb2Var3.G0;
                                    if (!bb2Var3.s.g()) {
                                        k2d b22 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bb2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                dxb dxbVar42 = bb2Var3.C0;
                                                if (dxbVar42 != null) {
                                                    TLRPC.Photo photo = dxbVar42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bb2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i11 = userProfilePhoto2.dc_id;
                                                if (i11 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i11;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", bb2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    vh2 vh2Var = new vh2(bundle);
                                    vh2Var.J0(bb2Var3.C0);
                                    bb2Var3.presentFragment(vh2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", bb2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    vh2 vh2Var2 = new vh2(bundle2);
                                    vh2Var2.J0(bb2Var3.C0);
                                    bb2Var3.presentFragment(vh2Var2);
                                    break;
                                case 4:
                                    bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                                    break;
                                case 5:
                                    bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                                    break;
                                case 6:
                                    bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                                    break;
                                case 7:
                                    bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", bb2Var3.G0);
                                    bb2Var3.presentFragment(new ng1(bundle3));
                                    break;
                                case 9:
                                    bb2Var3.presentFragment(new dc(bb2Var3.G0));
                                    break;
                                case 10:
                                    f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    bb2Var3.v0();
                                    break;
                                case 13:
                                    f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                                    break;
                                case 14:
                                    bb2Var3.q0();
                                    break;
                                case 15:
                                    bb2 bb2Var4 = this.b;
                                    qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (nm.L1(bb2Var3)) {
                                        lk6 lk6Var = new lk6(4);
                                        lk6Var.p0 = -bb2Var3.A0;
                                        dxb dxbVar5 = bb2Var3.C0;
                                        if (dxbVar5 != null) {
                                            qwb qwbVar = dxbVar5.location;
                                            if (qwbVar instanceof rwb) {
                                                lk6Var.L0 = (rwb) qwbVar;
                                            }
                                        }
                                        lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                        bb2Var3.presentFragment(lk6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j4 = bb2Var3.A0;
                                    pie pieVar72 = bb2Var3.L;
                                    ob2 ob2Var = new ob2(j4, pieVar72 != null && pieVar72.getVisibility() == 0);
                                    dxb dxbVar6 = bb2Var3.C0;
                                    ob2Var.c0 = dxbVar6;
                                    if (dxbVar6 != null) {
                                        o2c o2cVar = dxbVar6.exported_invite;
                                        if (o2cVar != null) {
                                            ob2Var.p0 = o2cVar;
                                        } else {
                                            ob2Var.l0(false);
                                        }
                                    }
                                    bb2Var3.presentFragment(ob2Var);
                                    break;
                                case 18:
                                    ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                                    ob2Var2.u0 = true;
                                    bb2Var3.presentFragment(ob2Var2);
                                    break;
                                case 19:
                                    long j5 = bb2Var3.A0;
                                    ec2 ec2Var = new ec2(null);
                                    ec2Var.w = new ArrayList();
                                    ec2Var.S = false;
                                    ec2Var.T = false;
                                    ec2Var.I = j5;
                                    bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                                    ec2Var.f = O02;
                                    ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                                    ec2Var.h = bb2Var3.C0;
                                    bb2Var3.presentFragment(ec2Var);
                                    break;
                                case 20:
                                    nt8 nt8Var = new nt8(bb2Var3.A0);
                                    nt8Var.s = new ta2(bb2Var3, b42);
                                    bb2Var3.presentFragment(nt8Var);
                                    break;
                                case 21:
                                    bb2Var3.n0();
                                    break;
                                case 22:
                                    yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                                    yi5Var.c = bb2Var3.Q0;
                                    yi5Var.p0 = bb2Var3;
                                    bb2Var3.presentFragment(yi5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", bb2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                                    vh2 vh2Var3 = new vh2(bundle4);
                                    vh2Var3.J0(bb2Var3.C0);
                                    bb2Var3.presentFragment(vh2Var3);
                                    break;
                                case 24:
                                    sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                                    dxb dxbVar7 = bb2Var3.C0;
                                    sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                                    bb2Var3.presentFragment(sr6Var);
                                    break;
                                default:
                                    if (!qe2.V(bb2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", bb2Var3.A0);
                                        af2 af2Var = new af2(bundle5);
                                        dxb dxbVar8 = bb2Var3.C0;
                                        af2Var.b = dxbVar8;
                                        if (dxbVar8 != null) {
                                            if (af2Var.a == null) {
                                                af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                            }
                                            af2Var.d = new ArrayList();
                                            yyb yybVar = dxbVar8.available_reactions;
                                            if (yybVar instanceof zyb) {
                                                af2Var.w = (byte) 0;
                                            } else if (yybVar instanceof azb) {
                                                af2Var.w = (byte) 2;
                                            } else if (yybVar instanceof bzb) {
                                                bzb bzbVar = (bzb) yybVar;
                                                while (r9 < bzbVar.reactions.size()) {
                                                    if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                af2Var.w = (byte) 1;
                                            }
                                        }
                                        bb2Var3.presentFragment(af2Var);
                                        break;
                                    } else {
                                        bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                }
            } else if (qe2.T(bxbVar5) && qe2.N(this.B0) && ob2.m0(this.B0)) {
                pie pieVar9 = new pie(context);
                this.N = pieVar9;
                ane.Q(pieVar9, yle.L0(z4), ane.M(i8), ane.M(yle.c6));
                this.N.o(R.drawable.msg_link2, fj6.L0(2131752372), z4);
                this.J.addView(this.N, euh.o(-1, -2));
                final byte b6 = 18;
                this.N.setOnClickListener(new View.OnClickListener(this) { // from class: na2
                    public final /* synthetic */ bb2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b6;
                        au5 au5Var = null;
                        byte b42 = 4;
                        bb2 bb2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = y69.i(9, "chatMode");
                                i92.putLong("chat_id", bb2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                                bb2Var3.presentFragment(new yv1(i92));
                                break;
                            case 1:
                                xa2 xa2Var = bb2Var3.V0;
                                long j32 = bb2Var3.G0;
                                if (!bb2Var3.s.g()) {
                                    k2d b22 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, bb2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            dxb dxbVar42 = bb2Var3.C0;
                                            if (dxbVar42 != null) {
                                                TLRPC.Photo photo = dxbVar42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, bb2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", bb2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                vh2 vh2Var = new vh2(bundle);
                                vh2Var.J0(bb2Var3.C0);
                                bb2Var3.presentFragment(vh2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", bb2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                vh2 vh2Var2 = new vh2(bundle2);
                                vh2Var2.J0(bb2Var3.C0);
                                bb2Var3.presentFragment(vh2Var2);
                                break;
                            case 4:
                                bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                                break;
                            case 5:
                                bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                                break;
                            case 6:
                                bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                                break;
                            case 7:
                                bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", bb2Var3.G0);
                                bb2Var3.presentFragment(new ng1(bundle3));
                                break;
                            case 9:
                                bb2Var3.presentFragment(new dc(bb2Var3.G0));
                                break;
                            case 10:
                                f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                                break;
                            case 11:
                                f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                                break;
                            case 12:
                                bb2Var3.v0();
                                break;
                            case 13:
                                f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                                break;
                            case 14:
                                bb2Var3.q0();
                                break;
                            case 15:
                                bb2 bb2Var4 = this.b;
                                qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                                break;
                            case 16:
                                if (nm.L1(bb2Var3)) {
                                    lk6 lk6Var = new lk6(4);
                                    lk6Var.p0 = -bb2Var3.A0;
                                    dxb dxbVar5 = bb2Var3.C0;
                                    if (dxbVar5 != null) {
                                        qwb qwbVar = dxbVar5.location;
                                        if (qwbVar instanceof rwb) {
                                            lk6Var.L0 = (rwb) qwbVar;
                                        }
                                    }
                                    lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                    bb2Var3.presentFragment(lk6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = bb2Var3.A0;
                                pie pieVar72 = bb2Var3.L;
                                ob2 ob2Var = new ob2(j4, pieVar72 != null && pieVar72.getVisibility() == 0);
                                dxb dxbVar6 = bb2Var3.C0;
                                ob2Var.c0 = dxbVar6;
                                if (dxbVar6 != null) {
                                    o2c o2cVar = dxbVar6.exported_invite;
                                    if (o2cVar != null) {
                                        ob2Var.p0 = o2cVar;
                                    } else {
                                        ob2Var.l0(false);
                                    }
                                }
                                bb2Var3.presentFragment(ob2Var);
                                break;
                            case 18:
                                ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                                ob2Var2.u0 = true;
                                bb2Var3.presentFragment(ob2Var2);
                                break;
                            case 19:
                                long j5 = bb2Var3.A0;
                                ec2 ec2Var = new ec2(null);
                                ec2Var.w = new ArrayList();
                                ec2Var.S = false;
                                ec2Var.T = false;
                                ec2Var.I = j5;
                                bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                                ec2Var.f = O02;
                                ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                                ec2Var.h = bb2Var3.C0;
                                bb2Var3.presentFragment(ec2Var);
                                break;
                            case 20:
                                nt8 nt8Var = new nt8(bb2Var3.A0);
                                nt8Var.s = new ta2(bb2Var3, b42);
                                bb2Var3.presentFragment(nt8Var);
                                break;
                            case 21:
                                bb2Var3.n0();
                                break;
                            case 22:
                                yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                                yi5Var.c = bb2Var3.Q0;
                                yi5Var.p0 = bb2Var3;
                                bb2Var3.presentFragment(yi5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", bb2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                                vh2 vh2Var3 = new vh2(bundle4);
                                vh2Var3.J0(bb2Var3.C0);
                                bb2Var3.presentFragment(vh2Var3);
                                break;
                            case 24:
                                sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                                dxb dxbVar7 = bb2Var3.C0;
                                sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                                bb2Var3.presentFragment(sr6Var);
                                break;
                            default:
                                if (!qe2.V(bb2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", bb2Var3.A0);
                                    af2 af2Var = new af2(bundle5);
                                    dxb dxbVar8 = bb2Var3.C0;
                                    af2Var.b = dxbVar8;
                                    if (dxbVar8 != null) {
                                        if (af2Var.a == null) {
                                            af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                        }
                                        af2Var.d = new ArrayList();
                                        yyb yybVar = dxbVar8.available_reactions;
                                        if (yybVar instanceof zyb) {
                                            af2Var.w = (byte) 0;
                                        } else if (yybVar instanceof azb) {
                                            af2Var.w = (byte) 2;
                                        } else if (yybVar instanceof bzb) {
                                            bzb bzbVar = (bzb) yybVar;
                                            while (r9 < bzbVar.reactions.size()) {
                                                if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            af2Var.w = (byte) 1;
                                        }
                                    }
                                    bb2Var3.presentFragment(af2Var);
                                    break;
                                } else {
                                    bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            }
            if (qe2.T(this.B0) && ((this.N0 && qe2.y(1, this.B0)) || (!this.N0 && qe2.y(0, this.B0)))) {
                pie pieVar10 = new pie(context);
                this.O = pieVar10;
                ane.Q(pieVar10, yle.L0(true), ane.M(i8), ane.M(yle.c6));
                this.J.addView(this.O, euh.o(-1, -2));
                final byte b7 = 19;
                this.O.setOnClickListener(new View.OnClickListener(this) { // from class: na2
                    public final /* synthetic */ bb2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b7;
                        au5 au5Var = null;
                        byte b42 = 4;
                        bb2 bb2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = y69.i(9, "chatMode");
                                i92.putLong("chat_id", bb2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                                bb2Var3.presentFragment(new yv1(i92));
                                break;
                            case 1:
                                xa2 xa2Var = bb2Var3.V0;
                                long j32 = bb2Var3.G0;
                                if (!bb2Var3.s.g()) {
                                    k2d b22 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, bb2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            dxb dxbVar42 = bb2Var3.C0;
                                            if (dxbVar42 != null) {
                                                TLRPC.Photo photo = dxbVar42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, bb2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", bb2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                vh2 vh2Var = new vh2(bundle);
                                vh2Var.J0(bb2Var3.C0);
                                bb2Var3.presentFragment(vh2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", bb2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                vh2 vh2Var2 = new vh2(bundle2);
                                vh2Var2.J0(bb2Var3.C0);
                                bb2Var3.presentFragment(vh2Var2);
                                break;
                            case 4:
                                bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                                break;
                            case 5:
                                bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                                break;
                            case 6:
                                bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                                break;
                            case 7:
                                bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", bb2Var3.G0);
                                bb2Var3.presentFragment(new ng1(bundle3));
                                break;
                            case 9:
                                bb2Var3.presentFragment(new dc(bb2Var3.G0));
                                break;
                            case 10:
                                f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                                break;
                            case 11:
                                f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                                break;
                            case 12:
                                bb2Var3.v0();
                                break;
                            case 13:
                                f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                                break;
                            case 14:
                                bb2Var3.q0();
                                break;
                            case 15:
                                bb2 bb2Var4 = this.b;
                                qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                                break;
                            case 16:
                                if (nm.L1(bb2Var3)) {
                                    lk6 lk6Var = new lk6(4);
                                    lk6Var.p0 = -bb2Var3.A0;
                                    dxb dxbVar5 = bb2Var3.C0;
                                    if (dxbVar5 != null) {
                                        qwb qwbVar = dxbVar5.location;
                                        if (qwbVar instanceof rwb) {
                                            lk6Var.L0 = (rwb) qwbVar;
                                        }
                                    }
                                    lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                    bb2Var3.presentFragment(lk6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = bb2Var3.A0;
                                pie pieVar72 = bb2Var3.L;
                                ob2 ob2Var = new ob2(j4, pieVar72 != null && pieVar72.getVisibility() == 0);
                                dxb dxbVar6 = bb2Var3.C0;
                                ob2Var.c0 = dxbVar6;
                                if (dxbVar6 != null) {
                                    o2c o2cVar = dxbVar6.exported_invite;
                                    if (o2cVar != null) {
                                        ob2Var.p0 = o2cVar;
                                    } else {
                                        ob2Var.l0(false);
                                    }
                                }
                                bb2Var3.presentFragment(ob2Var);
                                break;
                            case 18:
                                ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                                ob2Var2.u0 = true;
                                bb2Var3.presentFragment(ob2Var2);
                                break;
                            case 19:
                                long j5 = bb2Var3.A0;
                                ec2 ec2Var = new ec2(null);
                                ec2Var.w = new ArrayList();
                                ec2Var.S = false;
                                ec2Var.T = false;
                                ec2Var.I = j5;
                                bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                                ec2Var.f = O02;
                                ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                                ec2Var.h = bb2Var3.C0;
                                bb2Var3.presentFragment(ec2Var);
                                break;
                            case 20:
                                nt8 nt8Var = new nt8(bb2Var3.A0);
                                nt8Var.s = new ta2(bb2Var3, b42);
                                bb2Var3.presentFragment(nt8Var);
                                break;
                            case 21:
                                bb2Var3.n0();
                                break;
                            case 22:
                                yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                                yi5Var.c = bb2Var3.Q0;
                                yi5Var.p0 = bb2Var3;
                                bb2Var3.presentFragment(yi5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", bb2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                                vh2 vh2Var3 = new vh2(bundle4);
                                vh2Var3.J0(bb2Var3.C0);
                                bb2Var3.presentFragment(vh2Var3);
                                break;
                            case 24:
                                sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                                dxb dxbVar7 = bb2Var3.C0;
                                sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                                bb2Var3.presentFragment(sr6Var);
                                break;
                            default:
                                if (!qe2.V(bb2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", bb2Var3.A0);
                                    af2 af2Var = new af2(bundle5);
                                    dxb dxbVar8 = bb2Var3.C0;
                                    af2Var.b = dxbVar8;
                                    if (dxbVar8 != null) {
                                        if (af2Var.a == null) {
                                            af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                        }
                                        af2Var.d = new ArrayList();
                                        yyb yybVar = dxbVar8.available_reactions;
                                        if (yybVar instanceof zyb) {
                                            af2Var.w = (byte) 0;
                                        } else if (yybVar instanceof azb) {
                                            af2Var.w = (byte) 2;
                                        } else if (yybVar instanceof bzb) {
                                            bzb bzbVar = (bzb) yybVar;
                                            while (r9 < bzbVar.reactions.size()) {
                                                if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            af2Var.w = (byte) 1;
                                        }
                                    }
                                    bb2Var3.presentFragment(af2Var);
                                    break;
                                } else {
                                    bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            }
            if (qe2.V(this.B0) && this.N0 && qe2.y(1, this.B0)) {
                pie pieVar11 = new pie(context);
                this.P = pieVar11;
                ane.Q(pieVar11, yle.L0(true), ane.M(i8), ane.M(yle.c6));
                this.P.s(fj6.L0(2131746627), "", R.drawable.msg_markunread, true);
                i7 = -1;
                this.J.addView(this.P, euh.o(-1, -2));
                final byte b8 = 20;
                this.P.setOnClickListener(new View.OnClickListener(this) { // from class: na2
                    public final /* synthetic */ bb2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b8;
                        au5 au5Var = null;
                        byte b42 = 4;
                        bb2 bb2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = y69.i(9, "chatMode");
                                i92.putLong("chat_id", bb2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                                bb2Var3.presentFragment(new yv1(i92));
                                break;
                            case 1:
                                xa2 xa2Var = bb2Var3.V0;
                                long j32 = bb2Var3.G0;
                                if (!bb2Var3.s.g()) {
                                    k2d b22 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, bb2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            dxb dxbVar42 = bb2Var3.C0;
                                            if (dxbVar42 != null) {
                                                TLRPC.Photo photo = dxbVar42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, bb2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", bb2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                vh2 vh2Var = new vh2(bundle);
                                vh2Var.J0(bb2Var3.C0);
                                bb2Var3.presentFragment(vh2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", bb2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                vh2 vh2Var2 = new vh2(bundle2);
                                vh2Var2.J0(bb2Var3.C0);
                                bb2Var3.presentFragment(vh2Var2);
                                break;
                            case 4:
                                bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                                break;
                            case 5:
                                bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                                break;
                            case 6:
                                bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                                break;
                            case 7:
                                bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", bb2Var3.G0);
                                bb2Var3.presentFragment(new ng1(bundle3));
                                break;
                            case 9:
                                bb2Var3.presentFragment(new dc(bb2Var3.G0));
                                break;
                            case 10:
                                f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                                break;
                            case 11:
                                f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                                break;
                            case 12:
                                bb2Var3.v0();
                                break;
                            case 13:
                                f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                                break;
                            case 14:
                                bb2Var3.q0();
                                break;
                            case 15:
                                bb2 bb2Var4 = this.b;
                                qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                                break;
                            case 16:
                                if (nm.L1(bb2Var3)) {
                                    lk6 lk6Var = new lk6(4);
                                    lk6Var.p0 = -bb2Var3.A0;
                                    dxb dxbVar5 = bb2Var3.C0;
                                    if (dxbVar5 != null) {
                                        qwb qwbVar = dxbVar5.location;
                                        if (qwbVar instanceof rwb) {
                                            lk6Var.L0 = (rwb) qwbVar;
                                        }
                                    }
                                    lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                    bb2Var3.presentFragment(lk6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = bb2Var3.A0;
                                pie pieVar72 = bb2Var3.L;
                                ob2 ob2Var = new ob2(j4, pieVar72 != null && pieVar72.getVisibility() == 0);
                                dxb dxbVar6 = bb2Var3.C0;
                                ob2Var.c0 = dxbVar6;
                                if (dxbVar6 != null) {
                                    o2c o2cVar = dxbVar6.exported_invite;
                                    if (o2cVar != null) {
                                        ob2Var.p0 = o2cVar;
                                    } else {
                                        ob2Var.l0(false);
                                    }
                                }
                                bb2Var3.presentFragment(ob2Var);
                                break;
                            case 18:
                                ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                                ob2Var2.u0 = true;
                                bb2Var3.presentFragment(ob2Var2);
                                break;
                            case 19:
                                long j5 = bb2Var3.A0;
                                ec2 ec2Var = new ec2(null);
                                ec2Var.w = new ArrayList();
                                ec2Var.S = false;
                                ec2Var.T = false;
                                ec2Var.I = j5;
                                bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                                ec2Var.f = O02;
                                ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                                ec2Var.h = bb2Var3.C0;
                                bb2Var3.presentFragment(ec2Var);
                                break;
                            case 20:
                                nt8 nt8Var = new nt8(bb2Var3.A0);
                                nt8Var.s = new ta2(bb2Var3, b42);
                                bb2Var3.presentFragment(nt8Var);
                                break;
                            case 21:
                                bb2Var3.n0();
                                break;
                            case 22:
                                yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                                yi5Var.c = bb2Var3.Q0;
                                yi5Var.p0 = bb2Var3;
                                bb2Var3.presentFragment(yi5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", bb2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                                vh2 vh2Var3 = new vh2(bundle4);
                                vh2Var3.J0(bb2Var3.C0);
                                bb2Var3.presentFragment(vh2Var3);
                                break;
                            case 24:
                                sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                                dxb dxbVar7 = bb2Var3.C0;
                                sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                                bb2Var3.presentFragment(sr6Var);
                                break;
                            default:
                                if (!qe2.V(bb2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", bb2Var3.A0);
                                    af2 af2Var = new af2(bundle5);
                                    dxb dxbVar8 = bb2Var3.C0;
                                    af2Var.b = dxbVar8;
                                    if (dxbVar8 != null) {
                                        if (af2Var.a == null) {
                                            af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                        }
                                        af2Var.d = new ArrayList();
                                        yyb yybVar = dxbVar8.available_reactions;
                                        if (yybVar instanceof zyb) {
                                            af2Var.w = (byte) 0;
                                        } else if (yybVar instanceof azb) {
                                            af2Var.w = (byte) 2;
                                        } else if (yybVar instanceof bzb) {
                                            bzb bzbVar = (bzb) yybVar;
                                            while (r9 < bzbVar.reactions.size()) {
                                                if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            af2Var.w = (byte) 1;
                                        }
                                    }
                                    bb2Var3.presentFragment(af2Var);
                                    break;
                                } else {
                                    bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            } else {
                i7 = -1;
            }
            if (qe2.V(this.B0) && qe2.d(this.B0)) {
                i = i8;
                i2 = -2;
                qd8 qd8Var = new qd8(this.currentAccount, -this.B0.id, getResourceProvider(), context);
                this.Q = qd8Var;
                ane.Q(qd8Var, yle.L0(true), ane.M(i), ane.M(yle.c6));
                this.J.addView(this.Q, euh.o(i7, -2));
                final byte b9 = 21;
                this.Q.setOnClickListener(new View.OnClickListener(this) { // from class: na2
                    public final /* synthetic */ bb2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b9;
                        au5 au5Var = null;
                        byte b42 = 4;
                        bb2 bb2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = y69.i(9, "chatMode");
                                i92.putLong("chat_id", bb2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                                bb2Var3.presentFragment(new yv1(i92));
                                break;
                            case 1:
                                xa2 xa2Var = bb2Var3.V0;
                                long j32 = bb2Var3.G0;
                                if (!bb2Var3.s.g()) {
                                    k2d b22 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, bb2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            dxb dxbVar42 = bb2Var3.C0;
                                            if (dxbVar42 != null) {
                                                TLRPC.Photo photo = dxbVar42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, bb2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", bb2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                vh2 vh2Var = new vh2(bundle);
                                vh2Var.J0(bb2Var3.C0);
                                bb2Var3.presentFragment(vh2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", bb2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                vh2 vh2Var2 = new vh2(bundle2);
                                vh2Var2.J0(bb2Var3.C0);
                                bb2Var3.presentFragment(vh2Var2);
                                break;
                            case 4:
                                bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                                break;
                            case 5:
                                bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                                break;
                            case 6:
                                bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                                break;
                            case 7:
                                bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", bb2Var3.G0);
                                bb2Var3.presentFragment(new ng1(bundle3));
                                break;
                            case 9:
                                bb2Var3.presentFragment(new dc(bb2Var3.G0));
                                break;
                            case 10:
                                f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                                break;
                            case 11:
                                f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                                break;
                            case 12:
                                bb2Var3.v0();
                                break;
                            case 13:
                                f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                                break;
                            case 14:
                                bb2Var3.q0();
                                break;
                            case 15:
                                bb2 bb2Var4 = this.b;
                                qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                                break;
                            case 16:
                                if (nm.L1(bb2Var3)) {
                                    lk6 lk6Var = new lk6(4);
                                    lk6Var.p0 = -bb2Var3.A0;
                                    dxb dxbVar5 = bb2Var3.C0;
                                    if (dxbVar5 != null) {
                                        qwb qwbVar = dxbVar5.location;
                                        if (qwbVar instanceof rwb) {
                                            lk6Var.L0 = (rwb) qwbVar;
                                        }
                                    }
                                    lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                    bb2Var3.presentFragment(lk6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = bb2Var3.A0;
                                pie pieVar72 = bb2Var3.L;
                                ob2 ob2Var = new ob2(j4, pieVar72 != null && pieVar72.getVisibility() == 0);
                                dxb dxbVar6 = bb2Var3.C0;
                                ob2Var.c0 = dxbVar6;
                                if (dxbVar6 != null) {
                                    o2c o2cVar = dxbVar6.exported_invite;
                                    if (o2cVar != null) {
                                        ob2Var.p0 = o2cVar;
                                    } else {
                                        ob2Var.l0(false);
                                    }
                                }
                                bb2Var3.presentFragment(ob2Var);
                                break;
                            case 18:
                                ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                                ob2Var2.u0 = true;
                                bb2Var3.presentFragment(ob2Var2);
                                break;
                            case 19:
                                long j5 = bb2Var3.A0;
                                ec2 ec2Var = new ec2(null);
                                ec2Var.w = new ArrayList();
                                ec2Var.S = false;
                                ec2Var.T = false;
                                ec2Var.I = j5;
                                bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                                ec2Var.f = O02;
                                ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                                ec2Var.h = bb2Var3.C0;
                                bb2Var3.presentFragment(ec2Var);
                                break;
                            case 20:
                                nt8 nt8Var = new nt8(bb2Var3.A0);
                                nt8Var.s = new ta2(bb2Var3, b42);
                                bb2Var3.presentFragment(nt8Var);
                                break;
                            case 21:
                                bb2Var3.n0();
                                break;
                            case 22:
                                yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                                yi5Var.c = bb2Var3.Q0;
                                yi5Var.p0 = bb2Var3;
                                bb2Var3.presentFragment(yi5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", bb2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                                vh2 vh2Var3 = new vh2(bundle4);
                                vh2Var3.J0(bb2Var3.C0);
                                bb2Var3.presentFragment(vh2Var3);
                                break;
                            case 24:
                                sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                                dxb dxbVar7 = bb2Var3.C0;
                                sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                                bb2Var3.presentFragment(sr6Var);
                                break;
                            default:
                                if (!qe2.V(bb2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", bb2Var3.A0);
                                    af2 af2Var = new af2(bundle5);
                                    dxb dxbVar8 = bb2Var3.C0;
                                    af2Var.b = dxbVar8;
                                    if (dxbVar8 != null) {
                                        if (af2Var.a == null) {
                                            af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                        }
                                        af2Var.d = new ArrayList();
                                        yyb yybVar = dxbVar8.available_reactions;
                                        if (yybVar instanceof zyb) {
                                            af2Var.w = (byte) 0;
                                        } else if (yybVar instanceof azb) {
                                            af2Var.w = (byte) 2;
                                        } else if (yybVar instanceof bzb) {
                                            bzb bzbVar = (bzb) yybVar;
                                            while (r9 < bzbVar.reactions.size()) {
                                                if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            af2Var.w = (byte) 1;
                                        }
                                    }
                                    bb2Var3.presentFragment(af2Var);
                                    break;
                                } else {
                                    bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            } else {
                i = i8;
                i2 = -2;
            }
            if (!qe2.V(this.B0) || qe2.Y(this.B0)) {
                context3 = context;
                frameLayout = frameLayout2;
                num = 1;
                bb2Var = this;
            } else {
                long j4 = -this.B0.id;
                num = 1;
                pie pieVar12 = new pie(23, this.resourceProvider, context, false, true);
                context3 = context;
                this.R = pieVar12;
                ane.Q(pieVar12, yle.L0(true), ane.M(i), ane.M(yle.c6));
                this.R.n(R.drawable.msg_translate, fj6.L0(2131752394), this.B0.autotranslation);
                final byte b10 = 0;
                getMessagesController().I0().a(j4, new ubf(this) { // from class: oa2
                    public final /* synthetic */ bb2 b;

                    {
                        this.b = this;
                    }

                    @Override // ubf
                    public final void a(Object obj) {
                        byte b11 = b10;
                        bb2 bb2Var3 = this.b;
                        ujd ujdVar = (ujd) obj;
                        switch (b11) {
                            case 0:
                                if (ujdVar != null) {
                                    bb2Var3.R.getCheckBox().setIcon(ujdVar.level < bb2Var3.getMessagesController().r4.m2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                bb2Var3.Q0 = ujdVar;
                                break;
                        }
                    }
                });
                this.J.addView(this.R, euh.o(-1, i2));
                frameLayout = frameLayout2;
                bb2Var = this;
                this.R.setOnClickListener(new uh(this, new boolean[]{false}, j4, (byte) 2));
            }
            if (!bb2Var.N0 && qe2.w(2, bb2Var.B0) && (qe2.T(bb2Var.B0) || bb2Var.B0.creator)) {
                pie pieVar13 = new pie(context3);
                bb2Var.S = pieVar13;
                ane.Q(pieVar13, yle.L0(true), ane.M(i), ane.M(yle.c6));
                bb2Var.J.addView(bb2Var.S, euh.o(-1, i2));
                bb2Var.S.setOnClickListener(new hd1((Object) bb2Var, (Object) context3, (byte) 15));
            }
            if (qe2.n0(bb2Var.B0) && qe2.N(bb2Var.B0) && !qe2.Y(bb2Var.B0)) {
                final byte b11 = 1;
                mk7.w1(bb2Var.currentAccount).I0().a(-bb2Var.B0.id, new ubf(bb2Var) { // from class: oa2
                    public final /* synthetic */ bb2 b;

                    {
                        this.b = bb2Var;
                    }

                    @Override // ubf
                    public final void a(Object obj) {
                        byte b112 = b11;
                        bb2 bb2Var3 = this.b;
                        ujd ujdVar = (ujd) obj;
                        switch (b112) {
                            case 0:
                                if (ujdVar != null) {
                                    bb2Var3.R.getCheckBox().setIcon(ujdVar.level < bb2Var3.getMessagesController().r4.m2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                bb2Var3.Q0 = ujdVar;
                                break;
                        }
                    }
                });
                qd8 qd8Var2 = new qd8(bb2Var.currentAccount, -bb2Var.B0.id, bb2Var.getResourceProvider(), context3);
                bb2Var.Q = qd8Var2;
                ane.Q(qd8Var2, yle.L0(true), ane.M(i), ane.M(yle.c6));
                bb2Var.J.addView(bb2Var.Q, euh.o(-1, i2));
                final byte b12 = 22;
                bb2Var.Q.setOnClickListener(new View.OnClickListener(bb2Var) { // from class: na2
                    public final /* synthetic */ bb2 b;

                    {
                        this.b = bb2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b12;
                        au5 au5Var = null;
                        byte b42 = 4;
                        bb2 bb2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = y69.i(9, "chatMode");
                                i92.putLong("chat_id", bb2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                                bb2Var3.presentFragment(new yv1(i92));
                                break;
                            case 1:
                                xa2 xa2Var = bb2Var3.V0;
                                long j32 = bb2Var3.G0;
                                if (!bb2Var3.s.g()) {
                                    k2d b22 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, bb2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            dxb dxbVar42 = bb2Var3.C0;
                                            if (dxbVar42 != null) {
                                                TLRPC.Photo photo = dxbVar42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, bb2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", bb2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                vh2 vh2Var = new vh2(bundle);
                                vh2Var.J0(bb2Var3.C0);
                                bb2Var3.presentFragment(vh2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", bb2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                vh2 vh2Var2 = new vh2(bundle2);
                                vh2Var2.J0(bb2Var3.C0);
                                bb2Var3.presentFragment(vh2Var2);
                                break;
                            case 4:
                                bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                                break;
                            case 5:
                                bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                                break;
                            case 6:
                                bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                                break;
                            case 7:
                                bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", bb2Var3.G0);
                                bb2Var3.presentFragment(new ng1(bundle3));
                                break;
                            case 9:
                                bb2Var3.presentFragment(new dc(bb2Var3.G0));
                                break;
                            case 10:
                                f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                                break;
                            case 11:
                                f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                                break;
                            case 12:
                                bb2Var3.v0();
                                break;
                            case 13:
                                f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                                break;
                            case 14:
                                bb2Var3.q0();
                                break;
                            case 15:
                                bb2 bb2Var4 = this.b;
                                qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                                break;
                            case 16:
                                if (nm.L1(bb2Var3)) {
                                    lk6 lk6Var = new lk6(4);
                                    lk6Var.p0 = -bb2Var3.A0;
                                    dxb dxbVar5 = bb2Var3.C0;
                                    if (dxbVar5 != null) {
                                        qwb qwbVar = dxbVar5.location;
                                        if (qwbVar instanceof rwb) {
                                            lk6Var.L0 = (rwb) qwbVar;
                                        }
                                    }
                                    lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                    bb2Var3.presentFragment(lk6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j42 = bb2Var3.A0;
                                pie pieVar72 = bb2Var3.L;
                                ob2 ob2Var = new ob2(j42, pieVar72 != null && pieVar72.getVisibility() == 0);
                                dxb dxbVar6 = bb2Var3.C0;
                                ob2Var.c0 = dxbVar6;
                                if (dxbVar6 != null) {
                                    o2c o2cVar = dxbVar6.exported_invite;
                                    if (o2cVar != null) {
                                        ob2Var.p0 = o2cVar;
                                    } else {
                                        ob2Var.l0(false);
                                    }
                                }
                                bb2Var3.presentFragment(ob2Var);
                                break;
                            case 18:
                                ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                                ob2Var2.u0 = true;
                                bb2Var3.presentFragment(ob2Var2);
                                break;
                            case 19:
                                long j5 = bb2Var3.A0;
                                ec2 ec2Var = new ec2(null);
                                ec2Var.w = new ArrayList();
                                ec2Var.S = false;
                                ec2Var.T = false;
                                ec2Var.I = j5;
                                bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                                ec2Var.f = O02;
                                ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                                ec2Var.h = bb2Var3.C0;
                                bb2Var3.presentFragment(ec2Var);
                                break;
                            case 20:
                                nt8 nt8Var = new nt8(bb2Var3.A0);
                                nt8Var.s = new ta2(bb2Var3, b42);
                                bb2Var3.presentFragment(nt8Var);
                                break;
                            case 21:
                                bb2Var3.n0();
                                break;
                            case 22:
                                yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                                yi5Var.c = bb2Var3.Q0;
                                yi5Var.p0 = bb2Var3;
                                bb2Var3.presentFragment(yi5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", bb2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                                vh2 vh2Var3 = new vh2(bundle4);
                                vh2Var3.J0(bb2Var3.C0);
                                bb2Var3.presentFragment(vh2Var3);
                                break;
                            case 24:
                                sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                                dxb dxbVar7 = bb2Var3.C0;
                                sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                                bb2Var3.presentFragment(sr6Var);
                                break;
                            default:
                                if (!qe2.V(bb2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", bb2Var3.A0);
                                    af2 af2Var = new af2(bundle5);
                                    dxb dxbVar8 = bb2Var3.C0;
                                    af2Var.b = dxbVar8;
                                    if (dxbVar8 != null) {
                                        if (af2Var.a == null) {
                                            af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                        }
                                        af2Var.d = new ArrayList();
                                        yyb yybVar = dxbVar8.available_reactions;
                                        if (yybVar instanceof zyb) {
                                            af2Var.w = (byte) 0;
                                        } else if (yybVar instanceof azb) {
                                            af2Var.w = (byte) 2;
                                        } else if (yybVar instanceof bzb) {
                                            bzb bzbVar = (bzb) yybVar;
                                            while (r9 < bzbVar.reactions.size()) {
                                                if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            af2Var.w = (byte) 1;
                                        }
                                    }
                                    bb2Var3.presentFragment(af2Var);
                                    break;
                                } else {
                                    bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            }
            if (bb2Var.N0 || !bb2Var.B0.creator) {
                context2 = context;
            } else {
                pie pieVar14 = new pie(23, null, context, false, true);
                context2 = context;
                bb2Var.V = pieVar14;
                ane.Q(pieVar14, yle.L0(true), ane.M(i), ane.M(yle.c6));
                bb2Var.V.n(R.drawable.msg_topics, fj6.L0(2131752206), bb2Var.J0);
                bb2Var.V.getCheckBox().setIcon(bb2Var.K0 ? 0 : R.drawable.permission_locked);
                bb2Var.J.addView(bb2Var.V, euh.c(-2.0f, -1));
                bb2Var.V.setOnClickListener(new hd1((Object) bb2Var, (Object) frameLayout, (byte) 16));
            }
            bb2Var.B0();
        } else {
            i = i8;
            i2 = -2;
            context2 = context;
            num = 1;
            bb2Var = this;
        }
        bb2Var.simpleActionBar.E();
        if (bb2Var.H0 == null && !qe2.d(bb2Var.B0) && bb2Var.S == null) {
            wmeVar = null;
        } else {
            wmeVar = null;
            bb2Var.a = bb2Var.simpleActionBar.D(1, fj6.L0(2131745475), null, null);
        }
        if (bb2Var.L == null && bb2Var.S == null && bb2Var.M == null && bb2Var.N == null && bb2Var.O == null && bb2Var.V == null) {
            i3 = -1;
        } else {
            fje fjeVar = new fje(12, bb2Var.resourceProvider, context2);
            bb2Var.U = fjeVar;
            if (bb2Var.V != null) {
                fjeVar.setText(fj6.L0(2131750506));
            } else {
                fjeVar.setFixedSize(12);
            }
            i3 = -1;
            t1Var.addView(bb2Var.U, euh.o(-1, i2));
        }
        LinearLayout linearLayout6 = new LinearLayout(context2);
        bb2Var.W = linearLayout6;
        linearLayout6.setOrientation(1);
        t1Var.addView(bb2Var.W, euh.o(i3, i2));
        if (bb2Var.B0 != null) {
            pie pieVar15 = new pie(context2);
            bb2Var.c0 = pieVar15;
            qw9 L0 = yle.L0(false);
            int i11 = yle.c6;
            ane.Q(pieVar15, L0, wmeVar, ane.M(i11));
            pie pieVar16 = bb2Var.c0;
            if (!qe2.T(bb2Var.B0)) {
                bxb bxbVar6 = bb2Var.B0;
                if (!bxbVar6.creator && (!qe2.N(bxbVar6) || !qe2.d(bb2Var.B0))) {
                    i5 = 8;
                    pieVar16.setVisibility(i5);
                    final byte b13 = 23;
                    bb2Var.c0.setOnClickListener(new View.OnClickListener(bb2Var) { // from class: na2
                        public final /* synthetic */ bb2 b;

                        {
                            this.b = bb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b13;
                            au5 au5Var = null;
                            byte b42 = 4;
                            bb2 bb2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = y69.i(9, "chatMode");
                                    i92.putLong("chat_id", bb2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                                    bb2Var3.presentFragment(new yv1(i92));
                                    break;
                                case 1:
                                    xa2 xa2Var = bb2Var3.V0;
                                    long j32 = bb2Var3.G0;
                                    if (!bb2Var3.s.g()) {
                                        k2d b22 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bb2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                dxb dxbVar42 = bb2Var3.C0;
                                                if (dxbVar42 != null) {
                                                    TLRPC.Photo photo = dxbVar42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bb2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", bb2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    vh2 vh2Var = new vh2(bundle);
                                    vh2Var.J0(bb2Var3.C0);
                                    bb2Var3.presentFragment(vh2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", bb2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    vh2 vh2Var2 = new vh2(bundle2);
                                    vh2Var2.J0(bb2Var3.C0);
                                    bb2Var3.presentFragment(vh2Var2);
                                    break;
                                case 4:
                                    bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                                    break;
                                case 5:
                                    bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                                    break;
                                case 6:
                                    bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                                    break;
                                case 7:
                                    bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", bb2Var3.G0);
                                    bb2Var3.presentFragment(new ng1(bundle3));
                                    break;
                                case 9:
                                    bb2Var3.presentFragment(new dc(bb2Var3.G0));
                                    break;
                                case 10:
                                    f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    bb2Var3.v0();
                                    break;
                                case 13:
                                    f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                                    break;
                                case 14:
                                    bb2Var3.q0();
                                    break;
                                case 15:
                                    bb2 bb2Var4 = this.b;
                                    qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (nm.L1(bb2Var3)) {
                                        lk6 lk6Var = new lk6(4);
                                        lk6Var.p0 = -bb2Var3.A0;
                                        dxb dxbVar5 = bb2Var3.C0;
                                        if (dxbVar5 != null) {
                                            qwb qwbVar = dxbVar5.location;
                                            if (qwbVar instanceof rwb) {
                                                lk6Var.L0 = (rwb) qwbVar;
                                            }
                                        }
                                        lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                        bb2Var3.presentFragment(lk6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = bb2Var3.A0;
                                    pie pieVar72 = bb2Var3.L;
                                    ob2 ob2Var = new ob2(j42, pieVar72 != null && pieVar72.getVisibility() == 0);
                                    dxb dxbVar6 = bb2Var3.C0;
                                    ob2Var.c0 = dxbVar6;
                                    if (dxbVar6 != null) {
                                        o2c o2cVar = dxbVar6.exported_invite;
                                        if (o2cVar != null) {
                                            ob2Var.p0 = o2cVar;
                                        } else {
                                            ob2Var.l0(false);
                                        }
                                    }
                                    bb2Var3.presentFragment(ob2Var);
                                    break;
                                case 18:
                                    ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                                    ob2Var2.u0 = true;
                                    bb2Var3.presentFragment(ob2Var2);
                                    break;
                                case 19:
                                    long j5 = bb2Var3.A0;
                                    ec2 ec2Var = new ec2(null);
                                    ec2Var.w = new ArrayList();
                                    ec2Var.S = false;
                                    ec2Var.T = false;
                                    ec2Var.I = j5;
                                    bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                                    ec2Var.f = O02;
                                    ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                                    ec2Var.h = bb2Var3.C0;
                                    bb2Var3.presentFragment(ec2Var);
                                    break;
                                case 20:
                                    nt8 nt8Var = new nt8(bb2Var3.A0);
                                    nt8Var.s = new ta2(bb2Var3, b42);
                                    bb2Var3.presentFragment(nt8Var);
                                    break;
                                case 21:
                                    bb2Var3.n0();
                                    break;
                                case 22:
                                    yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                                    yi5Var.c = bb2Var3.Q0;
                                    yi5Var.p0 = bb2Var3;
                                    bb2Var3.presentFragment(yi5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", bb2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                                    vh2 vh2Var3 = new vh2(bundle4);
                                    vh2Var3.J0(bb2Var3.C0);
                                    bb2Var3.presentFragment(vh2Var3);
                                    break;
                                case 24:
                                    sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                                    dxb dxbVar7 = bb2Var3.C0;
                                    sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                                    bb2Var3.presentFragment(sr6Var);
                                    break;
                                default:
                                    if (!qe2.V(bb2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", bb2Var3.A0);
                                        af2 af2Var = new af2(bundle5);
                                        dxb dxbVar8 = bb2Var3.C0;
                                        af2Var.b = dxbVar8;
                                        if (dxbVar8 != null) {
                                            if (af2Var.a == null) {
                                                af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                            }
                                            af2Var.d = new ArrayList();
                                            yyb yybVar = dxbVar8.available_reactions;
                                            if (yybVar instanceof zyb) {
                                                af2Var.w = (byte) 0;
                                            } else if (yybVar instanceof azb) {
                                                af2Var.w = (byte) 2;
                                            } else if (yybVar instanceof bzb) {
                                                bzb bzbVar = (bzb) yybVar;
                                                while (r9 < bzbVar.reactions.size()) {
                                                    if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                af2Var.w = (byte) 1;
                                            }
                                        }
                                        bb2Var3.presentFragment(af2Var);
                                        break;
                                    } else {
                                        bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    pie pieVar17 = new pie(context2);
                    bb2Var.a0 = pieVar17;
                    ane.Q(pieVar17, yle.L0(false), wmeVar, ane.M(i11));
                    final byte b14 = 24;
                    bb2Var.a0.setOnClickListener(new View.OnClickListener(bb2Var) { // from class: na2
                        public final /* synthetic */ bb2 b;

                        {
                            this.b = bb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b14;
                            au5 au5Var = null;
                            byte b42 = 4;
                            bb2 bb2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = y69.i(9, "chatMode");
                                    i92.putLong("chat_id", bb2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                                    bb2Var3.presentFragment(new yv1(i92));
                                    break;
                                case 1:
                                    xa2 xa2Var = bb2Var3.V0;
                                    long j32 = bb2Var3.G0;
                                    if (!bb2Var3.s.g()) {
                                        k2d b22 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bb2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                dxb dxbVar42 = bb2Var3.C0;
                                                if (dxbVar42 != null) {
                                                    TLRPC.Photo photo = dxbVar42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bb2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", bb2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    vh2 vh2Var = new vh2(bundle);
                                    vh2Var.J0(bb2Var3.C0);
                                    bb2Var3.presentFragment(vh2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", bb2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    vh2 vh2Var2 = new vh2(bundle2);
                                    vh2Var2.J0(bb2Var3.C0);
                                    bb2Var3.presentFragment(vh2Var2);
                                    break;
                                case 4:
                                    bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                                    break;
                                case 5:
                                    bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                                    break;
                                case 6:
                                    bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                                    break;
                                case 7:
                                    bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", bb2Var3.G0);
                                    bb2Var3.presentFragment(new ng1(bundle3));
                                    break;
                                case 9:
                                    bb2Var3.presentFragment(new dc(bb2Var3.G0));
                                    break;
                                case 10:
                                    f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    bb2Var3.v0();
                                    break;
                                case 13:
                                    f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                                    break;
                                case 14:
                                    bb2Var3.q0();
                                    break;
                                case 15:
                                    bb2 bb2Var4 = this.b;
                                    qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (nm.L1(bb2Var3)) {
                                        lk6 lk6Var = new lk6(4);
                                        lk6Var.p0 = -bb2Var3.A0;
                                        dxb dxbVar5 = bb2Var3.C0;
                                        if (dxbVar5 != null) {
                                            qwb qwbVar = dxbVar5.location;
                                            if (qwbVar instanceof rwb) {
                                                lk6Var.L0 = (rwb) qwbVar;
                                            }
                                        }
                                        lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                        bb2Var3.presentFragment(lk6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = bb2Var3.A0;
                                    pie pieVar72 = bb2Var3.L;
                                    ob2 ob2Var = new ob2(j42, pieVar72 != null && pieVar72.getVisibility() == 0);
                                    dxb dxbVar6 = bb2Var3.C0;
                                    ob2Var.c0 = dxbVar6;
                                    if (dxbVar6 != null) {
                                        o2c o2cVar = dxbVar6.exported_invite;
                                        if (o2cVar != null) {
                                            ob2Var.p0 = o2cVar;
                                        } else {
                                            ob2Var.l0(false);
                                        }
                                    }
                                    bb2Var3.presentFragment(ob2Var);
                                    break;
                                case 18:
                                    ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                                    ob2Var2.u0 = true;
                                    bb2Var3.presentFragment(ob2Var2);
                                    break;
                                case 19:
                                    long j5 = bb2Var3.A0;
                                    ec2 ec2Var = new ec2(null);
                                    ec2Var.w = new ArrayList();
                                    ec2Var.S = false;
                                    ec2Var.T = false;
                                    ec2Var.I = j5;
                                    bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                                    ec2Var.f = O02;
                                    ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                                    ec2Var.h = bb2Var3.C0;
                                    bb2Var3.presentFragment(ec2Var);
                                    break;
                                case 20:
                                    nt8 nt8Var = new nt8(bb2Var3.A0);
                                    nt8Var.s = new ta2(bb2Var3, b42);
                                    bb2Var3.presentFragment(nt8Var);
                                    break;
                                case 21:
                                    bb2Var3.n0();
                                    break;
                                case 22:
                                    yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                                    yi5Var.c = bb2Var3.Q0;
                                    yi5Var.p0 = bb2Var3;
                                    bb2Var3.presentFragment(yi5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", bb2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                                    vh2 vh2Var3 = new vh2(bundle4);
                                    vh2Var3.J0(bb2Var3.C0);
                                    bb2Var3.presentFragment(vh2Var3);
                                    break;
                                case 24:
                                    sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                                    dxb dxbVar7 = bb2Var3.C0;
                                    sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                                    bb2Var3.presentFragment(sr6Var);
                                    break;
                                default:
                                    if (!qe2.V(bb2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", bb2Var3.A0);
                                        af2 af2Var = new af2(bundle5);
                                        dxb dxbVar8 = bb2Var3.C0;
                                        af2Var.b = dxbVar8;
                                        if (dxbVar8 != null) {
                                            if (af2Var.a == null) {
                                                af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                            }
                                            af2Var.d = new ArrayList();
                                            yyb yybVar = dxbVar8.available_reactions;
                                            if (yybVar instanceof zyb) {
                                                af2Var.w = (byte) 0;
                                            } else if (yybVar instanceof azb) {
                                                af2Var.w = (byte) 2;
                                            } else if (yybVar instanceof bzb) {
                                                bzb bzbVar = (bzb) yybVar;
                                                while (r9 < bzbVar.reactions.size()) {
                                                    if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                af2Var.w = (byte) 1;
                                            }
                                        }
                                        bb2Var3.presentFragment(af2Var);
                                        break;
                                    } else {
                                        bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    pie pieVar18 = new pie(context2);
                    bb2Var.T = pieVar18;
                    ane.Q(pieVar18, yle.L0(false), wmeVar, ane.M(i11));
                    final byte b15 = 25;
                    bb2Var.T.setOnClickListener(new View.OnClickListener(bb2Var) { // from class: na2
                        public final /* synthetic */ bb2 b;

                        {
                            this.b = bb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b15;
                            au5 au5Var = null;
                            byte b42 = 4;
                            bb2 bb2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = y69.i(9, "chatMode");
                                    i92.putLong("chat_id", bb2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                                    bb2Var3.presentFragment(new yv1(i92));
                                    break;
                                case 1:
                                    xa2 xa2Var = bb2Var3.V0;
                                    long j32 = bb2Var3.G0;
                                    if (!bb2Var3.s.g()) {
                                        k2d b22 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bb2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                dxb dxbVar42 = bb2Var3.C0;
                                                if (dxbVar42 != null) {
                                                    TLRPC.Photo photo = dxbVar42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bb2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", bb2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    vh2 vh2Var = new vh2(bundle);
                                    vh2Var.J0(bb2Var3.C0);
                                    bb2Var3.presentFragment(vh2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", bb2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    vh2 vh2Var2 = new vh2(bundle2);
                                    vh2Var2.J0(bb2Var3.C0);
                                    bb2Var3.presentFragment(vh2Var2);
                                    break;
                                case 4:
                                    bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                                    break;
                                case 5:
                                    bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                                    break;
                                case 6:
                                    bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                                    break;
                                case 7:
                                    bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", bb2Var3.G0);
                                    bb2Var3.presentFragment(new ng1(bundle3));
                                    break;
                                case 9:
                                    bb2Var3.presentFragment(new dc(bb2Var3.G0));
                                    break;
                                case 10:
                                    f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    bb2Var3.v0();
                                    break;
                                case 13:
                                    f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                                    break;
                                case 14:
                                    bb2Var3.q0();
                                    break;
                                case 15:
                                    bb2 bb2Var4 = this.b;
                                    qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (nm.L1(bb2Var3)) {
                                        lk6 lk6Var = new lk6(4);
                                        lk6Var.p0 = -bb2Var3.A0;
                                        dxb dxbVar5 = bb2Var3.C0;
                                        if (dxbVar5 != null) {
                                            qwb qwbVar = dxbVar5.location;
                                            if (qwbVar instanceof rwb) {
                                                lk6Var.L0 = (rwb) qwbVar;
                                            }
                                        }
                                        lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                        bb2Var3.presentFragment(lk6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = bb2Var3.A0;
                                    pie pieVar72 = bb2Var3.L;
                                    ob2 ob2Var = new ob2(j42, pieVar72 != null && pieVar72.getVisibility() == 0);
                                    dxb dxbVar6 = bb2Var3.C0;
                                    ob2Var.c0 = dxbVar6;
                                    if (dxbVar6 != null) {
                                        o2c o2cVar = dxbVar6.exported_invite;
                                        if (o2cVar != null) {
                                            ob2Var.p0 = o2cVar;
                                        } else {
                                            ob2Var.l0(false);
                                        }
                                    }
                                    bb2Var3.presentFragment(ob2Var);
                                    break;
                                case 18:
                                    ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                                    ob2Var2.u0 = true;
                                    bb2Var3.presentFragment(ob2Var2);
                                    break;
                                case 19:
                                    long j5 = bb2Var3.A0;
                                    ec2 ec2Var = new ec2(null);
                                    ec2Var.w = new ArrayList();
                                    ec2Var.S = false;
                                    ec2Var.T = false;
                                    ec2Var.I = j5;
                                    bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                                    ec2Var.f = O02;
                                    ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                                    ec2Var.h = bb2Var3.C0;
                                    bb2Var3.presentFragment(ec2Var);
                                    break;
                                case 20:
                                    nt8 nt8Var = new nt8(bb2Var3.A0);
                                    nt8Var.s = new ta2(bb2Var3, b42);
                                    bb2Var3.presentFragment(nt8Var);
                                    break;
                                case 21:
                                    bb2Var3.n0();
                                    break;
                                case 22:
                                    yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                                    yi5Var.c = bb2Var3.Q0;
                                    yi5Var.p0 = bb2Var3;
                                    bb2Var3.presentFragment(yi5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", bb2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                                    vh2 vh2Var3 = new vh2(bundle4);
                                    vh2Var3.J0(bb2Var3.C0);
                                    bb2Var3.presentFragment(vh2Var3);
                                    break;
                                case 24:
                                    sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                                    dxb dxbVar7 = bb2Var3.C0;
                                    sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                                    bb2Var3.presentFragment(sr6Var);
                                    break;
                                default:
                                    if (!qe2.V(bb2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", bb2Var3.A0);
                                        af2 af2Var = new af2(bundle5);
                                        dxb dxbVar8 = bb2Var3.C0;
                                        af2Var.b = dxbVar8;
                                        if (dxbVar8 != null) {
                                            if (af2Var.a == null) {
                                                af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                            }
                                            af2Var.d = new ArrayList();
                                            yyb yybVar = dxbVar8.available_reactions;
                                            if (yybVar instanceof zyb) {
                                                af2Var.w = (byte) 0;
                                            } else if (yybVar instanceof azb) {
                                                af2Var.w = (byte) 2;
                                            } else if (yybVar instanceof bzb) {
                                                bzb bzbVar = (bzb) yybVar;
                                                while (r9 < bzbVar.reactions.size()) {
                                                    if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                af2Var.w = (byte) 1;
                                            }
                                        }
                                        bb2Var3.presentFragment(af2Var);
                                        break;
                                    } else {
                                        bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    if (qe2.y(28, bb2Var.B0)) {
                        z3 = false;
                    } else {
                        pie pieVar19 = new pie(context2);
                        bb2Var.j0 = pieVar19;
                        z3 = false;
                        ane.Q(pieVar19, yle.L0(false), wmeVar, ane.M(i11));
                        pie pieVar20 = bb2Var.j0;
                        final boolean z10 = false ? 1 : 0;
                        pieVar20.setOnClickListener(new View.OnClickListener(bb2Var) { // from class: na2
                            public final /* synthetic */ bb2 b;

                            {
                                this.b = bb2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = z10;
                                au5 au5Var = null;
                                byte b42 = 4;
                                bb2 bb2Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle i92 = y69.i(9, "chatMode");
                                        i92.putLong("chat_id", bb2Var3.A0);
                                        i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                                        bb2Var3.presentFragment(new yv1(i92));
                                        break;
                                    case 1:
                                        xa2 xa2Var = bb2Var3.V0;
                                        long j32 = bb2Var3.G0;
                                        if (!bb2Var3.s.g()) {
                                            k2d b22 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                            if (b22 == null) {
                                                bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                                TLRPC.ChatPhoto chatPhoto = O0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, bb2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    dxb dxbVar42 = bb2Var3.C0;
                                                    if (dxbVar42 != null) {
                                                        TLRPC.Photo photo = dxbVar42.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, bb2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", bb2Var3.A0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        vh2 vh2Var = new vh2(bundle);
                                        vh2Var.J0(bb2Var3.C0);
                                        bb2Var3.presentFragment(vh2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", bb2Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        vh2 vh2Var2 = new vh2(bundle2);
                                        vh2Var2.J0(bb2Var3.C0);
                                        bb2Var3.presentFragment(vh2Var2);
                                        break;
                                    case 4:
                                        bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                                        break;
                                    case 5:
                                        bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                                        break;
                                    case 6:
                                        bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                                        break;
                                    case 7:
                                        bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", bb2Var3.G0);
                                        bb2Var3.presentFragment(new ng1(bundle3));
                                        break;
                                    case 9:
                                        bb2Var3.presentFragment(new dc(bb2Var3.G0));
                                        break;
                                    case 10:
                                        f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                                        break;
                                    case 11:
                                        f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                                        break;
                                    case 12:
                                        bb2Var3.v0();
                                        break;
                                    case 13:
                                        f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                                        break;
                                    case 14:
                                        bb2Var3.q0();
                                        break;
                                    case 15:
                                        bb2 bb2Var4 = this.b;
                                        qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (nm.L1(bb2Var3)) {
                                            lk6 lk6Var = new lk6(4);
                                            lk6Var.p0 = -bb2Var3.A0;
                                            dxb dxbVar5 = bb2Var3.C0;
                                            if (dxbVar5 != null) {
                                                qwb qwbVar = dxbVar5.location;
                                                if (qwbVar instanceof rwb) {
                                                    lk6Var.L0 = (rwb) qwbVar;
                                                }
                                            }
                                            lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                            bb2Var3.presentFragment(lk6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j42 = bb2Var3.A0;
                                        pie pieVar72 = bb2Var3.L;
                                        ob2 ob2Var = new ob2(j42, pieVar72 != null && pieVar72.getVisibility() == 0);
                                        dxb dxbVar6 = bb2Var3.C0;
                                        ob2Var.c0 = dxbVar6;
                                        if (dxbVar6 != null) {
                                            o2c o2cVar = dxbVar6.exported_invite;
                                            if (o2cVar != null) {
                                                ob2Var.p0 = o2cVar;
                                            } else {
                                                ob2Var.l0(false);
                                            }
                                        }
                                        bb2Var3.presentFragment(ob2Var);
                                        break;
                                    case 18:
                                        ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                                        ob2Var2.u0 = true;
                                        bb2Var3.presentFragment(ob2Var2);
                                        break;
                                    case 19:
                                        long j5 = bb2Var3.A0;
                                        ec2 ec2Var = new ec2(null);
                                        ec2Var.w = new ArrayList();
                                        ec2Var.S = false;
                                        ec2Var.T = false;
                                        ec2Var.I = j5;
                                        bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                                        ec2Var.f = O02;
                                        ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                                        ec2Var.h = bb2Var3.C0;
                                        bb2Var3.presentFragment(ec2Var);
                                        break;
                                    case 20:
                                        nt8 nt8Var = new nt8(bb2Var3.A0);
                                        nt8Var.s = new ta2(bb2Var3, b42);
                                        bb2Var3.presentFragment(nt8Var);
                                        break;
                                    case 21:
                                        bb2Var3.n0();
                                        break;
                                    case 22:
                                        yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                                        yi5Var.c = bb2Var3.Q0;
                                        yi5Var.p0 = bb2Var3;
                                        bb2Var3.presentFragment(yi5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", bb2Var3.A0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                                        vh2 vh2Var3 = new vh2(bundle4);
                                        vh2Var3.J0(bb2Var3.C0);
                                        bb2Var3.presentFragment(vh2Var3);
                                        break;
                                    case 24:
                                        sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                                        dxb dxbVar7 = bb2Var3.C0;
                                        sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                                        bb2Var3.presentFragment(sr6Var);
                                        break;
                                    default:
                                        if (!qe2.V(bb2Var3.B0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", bb2Var3.A0);
                                            af2 af2Var = new af2(bundle5);
                                            dxb dxbVar8 = bb2Var3.C0;
                                            af2Var.b = dxbVar8;
                                            if (dxbVar8 != null) {
                                                if (af2Var.a == null) {
                                                    af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                                }
                                                af2Var.d = new ArrayList();
                                                yyb yybVar = dxbVar8.available_reactions;
                                                if (yybVar instanceof zyb) {
                                                    af2Var.w = (byte) 0;
                                                } else if (yybVar instanceof azb) {
                                                    af2Var.w = (byte) 2;
                                                } else if (yybVar instanceof bzb) {
                                                    bzb bzbVar = (bzb) yybVar;
                                                    while (r9 < bzbVar.reactions.size()) {
                                                        if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    af2Var.w = (byte) 1;
                                                }
                                            }
                                            bb2Var3.presentFragment(af2Var);
                                            break;
                                        } else {
                                            bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                            break;
                                        }
                                }
                            }
                        });
                        bb2Var.l0();
                    }
                    pie pieVar21 = new pie(context2);
                    bb2Var.b0 = pieVar21;
                    ane.Q(pieVar21, yle.L0(z3), wmeVar, ane.M(i11));
                    final byte b16 = 2;
                    bb2Var.b0.setOnClickListener(new View.OnClickListener(bb2Var) { // from class: na2
                        public final /* synthetic */ bb2 b;

                        {
                            this.b = bb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b16;
                            au5 au5Var = null;
                            byte b42 = 4;
                            bb2 bb2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = y69.i(9, "chatMode");
                                    i92.putLong("chat_id", bb2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                                    bb2Var3.presentFragment(new yv1(i92));
                                    break;
                                case 1:
                                    xa2 xa2Var = bb2Var3.V0;
                                    long j32 = bb2Var3.G0;
                                    if (!bb2Var3.s.g()) {
                                        k2d b22 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bb2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                dxb dxbVar42 = bb2Var3.C0;
                                                if (dxbVar42 != null) {
                                                    TLRPC.Photo photo = dxbVar42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bb2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", bb2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    vh2 vh2Var = new vh2(bundle);
                                    vh2Var.J0(bb2Var3.C0);
                                    bb2Var3.presentFragment(vh2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", bb2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    vh2 vh2Var2 = new vh2(bundle2);
                                    vh2Var2.J0(bb2Var3.C0);
                                    bb2Var3.presentFragment(vh2Var2);
                                    break;
                                case 4:
                                    bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                                    break;
                                case 5:
                                    bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                                    break;
                                case 6:
                                    bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                                    break;
                                case 7:
                                    bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", bb2Var3.G0);
                                    bb2Var3.presentFragment(new ng1(bundle3));
                                    break;
                                case 9:
                                    bb2Var3.presentFragment(new dc(bb2Var3.G0));
                                    break;
                                case 10:
                                    f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    bb2Var3.v0();
                                    break;
                                case 13:
                                    f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                                    break;
                                case 14:
                                    bb2Var3.q0();
                                    break;
                                case 15:
                                    bb2 bb2Var4 = this.b;
                                    qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (nm.L1(bb2Var3)) {
                                        lk6 lk6Var = new lk6(4);
                                        lk6Var.p0 = -bb2Var3.A0;
                                        dxb dxbVar5 = bb2Var3.C0;
                                        if (dxbVar5 != null) {
                                            qwb qwbVar = dxbVar5.location;
                                            if (qwbVar instanceof rwb) {
                                                lk6Var.L0 = (rwb) qwbVar;
                                            }
                                        }
                                        lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                        bb2Var3.presentFragment(lk6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = bb2Var3.A0;
                                    pie pieVar72 = bb2Var3.L;
                                    ob2 ob2Var = new ob2(j42, pieVar72 != null && pieVar72.getVisibility() == 0);
                                    dxb dxbVar6 = bb2Var3.C0;
                                    ob2Var.c0 = dxbVar6;
                                    if (dxbVar6 != null) {
                                        o2c o2cVar = dxbVar6.exported_invite;
                                        if (o2cVar != null) {
                                            ob2Var.p0 = o2cVar;
                                        } else {
                                            ob2Var.l0(false);
                                        }
                                    }
                                    bb2Var3.presentFragment(ob2Var);
                                    break;
                                case 18:
                                    ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                                    ob2Var2.u0 = true;
                                    bb2Var3.presentFragment(ob2Var2);
                                    break;
                                case 19:
                                    long j5 = bb2Var3.A0;
                                    ec2 ec2Var = new ec2(null);
                                    ec2Var.w = new ArrayList();
                                    ec2Var.S = false;
                                    ec2Var.T = false;
                                    ec2Var.I = j5;
                                    bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                                    ec2Var.f = O02;
                                    ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                                    ec2Var.h = bb2Var3.C0;
                                    bb2Var3.presentFragment(ec2Var);
                                    break;
                                case 20:
                                    nt8 nt8Var = new nt8(bb2Var3.A0);
                                    nt8Var.s = new ta2(bb2Var3, b42);
                                    bb2Var3.presentFragment(nt8Var);
                                    break;
                                case 21:
                                    bb2Var3.n0();
                                    break;
                                case 22:
                                    yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                                    yi5Var.c = bb2Var3.Q0;
                                    yi5Var.p0 = bb2Var3;
                                    bb2Var3.presentFragment(yi5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", bb2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                                    vh2 vh2Var3 = new vh2(bundle4);
                                    vh2Var3.J0(bb2Var3.C0);
                                    bb2Var3.presentFragment(vh2Var3);
                                    break;
                                case 24:
                                    sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                                    dxb dxbVar7 = bb2Var3.C0;
                                    sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                                    bb2Var3.presentFragment(sr6Var);
                                    break;
                                default:
                                    if (!qe2.V(bb2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", bb2Var3.A0);
                                        af2 af2Var = new af2(bundle5);
                                        dxb dxbVar8 = bb2Var3.C0;
                                        af2Var.b = dxbVar8;
                                        if (dxbVar8 != null) {
                                            if (af2Var.a == null) {
                                                af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                            }
                                            af2Var.d = new ArrayList();
                                            yyb yybVar = dxbVar8.available_reactions;
                                            if (yybVar instanceof zyb) {
                                                af2Var.w = (byte) 0;
                                            } else if (yybVar instanceof azb) {
                                                af2Var.w = (byte) 2;
                                            } else if (yybVar instanceof bzb) {
                                                bzb bzbVar = (bzb) yybVar;
                                                while (r9 < bzbVar.reactions.size()) {
                                                    if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                af2Var.w = (byte) 1;
                                            }
                                        }
                                        bb2Var3.presentFragment(af2Var);
                                        break;
                                    } else {
                                        bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    pie pieVar22 = new pie(context2);
                    bb2Var.Y = pieVar22;
                    ane.Q(pieVar22, yle.L0(z3), wmeVar, ane.M(i11));
                    final byte b17 = 3;
                    bb2Var.Y.setOnClickListener(new View.OnClickListener(bb2Var) { // from class: na2
                        public final /* synthetic */ bb2 b;

                        {
                            this.b = bb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b17;
                            au5 au5Var = null;
                            byte b42 = 4;
                            bb2 bb2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = y69.i(9, "chatMode");
                                    i92.putLong("chat_id", bb2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                                    bb2Var3.presentFragment(new yv1(i92));
                                    break;
                                case 1:
                                    xa2 xa2Var = bb2Var3.V0;
                                    long j32 = bb2Var3.G0;
                                    if (!bb2Var3.s.g()) {
                                        k2d b22 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bb2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                dxb dxbVar42 = bb2Var3.C0;
                                                if (dxbVar42 != null) {
                                                    TLRPC.Photo photo = dxbVar42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bb2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", bb2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    vh2 vh2Var = new vh2(bundle);
                                    vh2Var.J0(bb2Var3.C0);
                                    bb2Var3.presentFragment(vh2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", bb2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    vh2 vh2Var2 = new vh2(bundle2);
                                    vh2Var2.J0(bb2Var3.C0);
                                    bb2Var3.presentFragment(vh2Var2);
                                    break;
                                case 4:
                                    bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                                    break;
                                case 5:
                                    bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                                    break;
                                case 6:
                                    bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                                    break;
                                case 7:
                                    bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", bb2Var3.G0);
                                    bb2Var3.presentFragment(new ng1(bundle3));
                                    break;
                                case 9:
                                    bb2Var3.presentFragment(new dc(bb2Var3.G0));
                                    break;
                                case 10:
                                    f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    bb2Var3.v0();
                                    break;
                                case 13:
                                    f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                                    break;
                                case 14:
                                    bb2Var3.q0();
                                    break;
                                case 15:
                                    bb2 bb2Var4 = this.b;
                                    qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (nm.L1(bb2Var3)) {
                                        lk6 lk6Var = new lk6(4);
                                        lk6Var.p0 = -bb2Var3.A0;
                                        dxb dxbVar5 = bb2Var3.C0;
                                        if (dxbVar5 != null) {
                                            qwb qwbVar = dxbVar5.location;
                                            if (qwbVar instanceof rwb) {
                                                lk6Var.L0 = (rwb) qwbVar;
                                            }
                                        }
                                        lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                        bb2Var3.presentFragment(lk6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = bb2Var3.A0;
                                    pie pieVar72 = bb2Var3.L;
                                    ob2 ob2Var = new ob2(j42, pieVar72 != null && pieVar72.getVisibility() == 0);
                                    dxb dxbVar6 = bb2Var3.C0;
                                    ob2Var.c0 = dxbVar6;
                                    if (dxbVar6 != null) {
                                        o2c o2cVar = dxbVar6.exported_invite;
                                        if (o2cVar != null) {
                                            ob2Var.p0 = o2cVar;
                                        } else {
                                            ob2Var.l0(false);
                                        }
                                    }
                                    bb2Var3.presentFragment(ob2Var);
                                    break;
                                case 18:
                                    ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                                    ob2Var2.u0 = true;
                                    bb2Var3.presentFragment(ob2Var2);
                                    break;
                                case 19:
                                    long j5 = bb2Var3.A0;
                                    ec2 ec2Var = new ec2(null);
                                    ec2Var.w = new ArrayList();
                                    ec2Var.S = false;
                                    ec2Var.T = false;
                                    ec2Var.I = j5;
                                    bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                                    ec2Var.f = O02;
                                    ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                                    ec2Var.h = bb2Var3.C0;
                                    bb2Var3.presentFragment(ec2Var);
                                    break;
                                case 20:
                                    nt8 nt8Var = new nt8(bb2Var3.A0);
                                    nt8Var.s = new ta2(bb2Var3, b42);
                                    bb2Var3.presentFragment(nt8Var);
                                    break;
                                case 21:
                                    bb2Var3.n0();
                                    break;
                                case 22:
                                    yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                                    yi5Var.c = bb2Var3.Q0;
                                    yi5Var.p0 = bb2Var3;
                                    bb2Var3.presentFragment(yi5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", bb2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                                    vh2 vh2Var3 = new vh2(bundle4);
                                    vh2Var3.J0(bb2Var3.C0);
                                    bb2Var3.presentFragment(vh2Var3);
                                    break;
                                case 24:
                                    sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                                    dxb dxbVar7 = bb2Var3.C0;
                                    sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                                    bb2Var3.presentFragment(sr6Var);
                                    break;
                                default:
                                    if (!qe2.V(bb2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", bb2Var3.A0);
                                        af2 af2Var = new af2(bundle5);
                                        dxb dxbVar8 = bb2Var3.C0;
                                        af2Var.b = dxbVar8;
                                        if (dxbVar8 != null) {
                                            if (af2Var.a == null) {
                                                af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                            }
                                            af2Var.d = new ArrayList();
                                            yyb yybVar = dxbVar8.available_reactions;
                                            if (yybVar instanceof zyb) {
                                                af2Var.w = (byte) 0;
                                            } else if (yybVar instanceof azb) {
                                                af2Var.w = (byte) 2;
                                            } else if (yybVar instanceof bzb) {
                                                bzb bzbVar = (bzb) yybVar;
                                                while (r9 < bzbVar.reactions.size()) {
                                                    if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                af2Var.w = (byte) 1;
                                            }
                                        }
                                        bb2Var3.presentFragment(af2Var);
                                        break;
                                    } else {
                                        bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    if (!qe2.V(bb2Var.B0)) {
                        pie pieVar23 = new pie(context2);
                        bb2Var.Z = pieVar23;
                        ane.Q(pieVar23, yle.L0(false), wmeVar, ane.M(i11));
                        final byte b18 = 4;
                        bb2Var.Z.setOnClickListener(new View.OnClickListener(bb2Var) { // from class: na2
                            public final /* synthetic */ bb2 b;

                            {
                                this.b = bb2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b18;
                                au5 au5Var = null;
                                byte b42 = 4;
                                bb2 bb2Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle i92 = y69.i(9, "chatMode");
                                        i92.putLong("chat_id", bb2Var3.A0);
                                        i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                                        bb2Var3.presentFragment(new yv1(i92));
                                        break;
                                    case 1:
                                        xa2 xa2Var = bb2Var3.V0;
                                        long j32 = bb2Var3.G0;
                                        if (!bb2Var3.s.g()) {
                                            k2d b22 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                            if (b22 == null) {
                                                bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                                TLRPC.ChatPhoto chatPhoto = O0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, bb2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    dxb dxbVar42 = bb2Var3.C0;
                                                    if (dxbVar42 != null) {
                                                        TLRPC.Photo photo = dxbVar42.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, bb2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", bb2Var3.A0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        vh2 vh2Var = new vh2(bundle);
                                        vh2Var.J0(bb2Var3.C0);
                                        bb2Var3.presentFragment(vh2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", bb2Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        vh2 vh2Var2 = new vh2(bundle2);
                                        vh2Var2.J0(bb2Var3.C0);
                                        bb2Var3.presentFragment(vh2Var2);
                                        break;
                                    case 4:
                                        bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                                        break;
                                    case 5:
                                        bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                                        break;
                                    case 6:
                                        bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                                        break;
                                    case 7:
                                        bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", bb2Var3.G0);
                                        bb2Var3.presentFragment(new ng1(bundle3));
                                        break;
                                    case 9:
                                        bb2Var3.presentFragment(new dc(bb2Var3.G0));
                                        break;
                                    case 10:
                                        f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                                        break;
                                    case 11:
                                        f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                                        break;
                                    case 12:
                                        bb2Var3.v0();
                                        break;
                                    case 13:
                                        f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                                        break;
                                    case 14:
                                        bb2Var3.q0();
                                        break;
                                    case 15:
                                        bb2 bb2Var4 = this.b;
                                        qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (nm.L1(bb2Var3)) {
                                            lk6 lk6Var = new lk6(4);
                                            lk6Var.p0 = -bb2Var3.A0;
                                            dxb dxbVar5 = bb2Var3.C0;
                                            if (dxbVar5 != null) {
                                                qwb qwbVar = dxbVar5.location;
                                                if (qwbVar instanceof rwb) {
                                                    lk6Var.L0 = (rwb) qwbVar;
                                                }
                                            }
                                            lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                            bb2Var3.presentFragment(lk6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j42 = bb2Var3.A0;
                                        pie pieVar72 = bb2Var3.L;
                                        ob2 ob2Var = new ob2(j42, pieVar72 != null && pieVar72.getVisibility() == 0);
                                        dxb dxbVar6 = bb2Var3.C0;
                                        ob2Var.c0 = dxbVar6;
                                        if (dxbVar6 != null) {
                                            o2c o2cVar = dxbVar6.exported_invite;
                                            if (o2cVar != null) {
                                                ob2Var.p0 = o2cVar;
                                            } else {
                                                ob2Var.l0(false);
                                            }
                                        }
                                        bb2Var3.presentFragment(ob2Var);
                                        break;
                                    case 18:
                                        ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                                        ob2Var2.u0 = true;
                                        bb2Var3.presentFragment(ob2Var2);
                                        break;
                                    case 19:
                                        long j5 = bb2Var3.A0;
                                        ec2 ec2Var = new ec2(null);
                                        ec2Var.w = new ArrayList();
                                        ec2Var.S = false;
                                        ec2Var.T = false;
                                        ec2Var.I = j5;
                                        bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                                        ec2Var.f = O02;
                                        ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                                        ec2Var.h = bb2Var3.C0;
                                        bb2Var3.presentFragment(ec2Var);
                                        break;
                                    case 20:
                                        nt8 nt8Var = new nt8(bb2Var3.A0);
                                        nt8Var.s = new ta2(bb2Var3, b42);
                                        bb2Var3.presentFragment(nt8Var);
                                        break;
                                    case 21:
                                        bb2Var3.n0();
                                        break;
                                    case 22:
                                        yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                                        yi5Var.c = bb2Var3.Q0;
                                        yi5Var.p0 = bb2Var3;
                                        bb2Var3.presentFragment(yi5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", bb2Var3.A0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                                        vh2 vh2Var3 = new vh2(bundle4);
                                        vh2Var3.J0(bb2Var3.C0);
                                        bb2Var3.presentFragment(vh2Var3);
                                        break;
                                    case 24:
                                        sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                                        dxb dxbVar7 = bb2Var3.C0;
                                        sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                                        bb2Var3.presentFragment(sr6Var);
                                        break;
                                    default:
                                        if (!qe2.V(bb2Var3.B0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", bb2Var3.A0);
                                            af2 af2Var = new af2(bundle5);
                                            dxb dxbVar8 = bb2Var3.C0;
                                            af2Var.b = dxbVar8;
                                            if (dxbVar8 != null) {
                                                if (af2Var.a == null) {
                                                    af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                                }
                                                af2Var.d = new ArrayList();
                                                yyb yybVar = dxbVar8.available_reactions;
                                                if (yybVar instanceof zyb) {
                                                    af2Var.w = (byte) 0;
                                                } else if (yybVar instanceof azb) {
                                                    af2Var.w = (byte) 2;
                                                } else if (yybVar instanceof bzb) {
                                                    bzb bzbVar = (bzb) yybVar;
                                                    while (r9 < bzbVar.reactions.size()) {
                                                        if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    af2Var.w = (byte) 1;
                                                }
                                            }
                                            bb2Var3.presentFragment(af2Var);
                                            break;
                                        } else {
                                            bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                            break;
                                        }
                                }
                            }
                        });
                    }
                    pie pieVar24 = new pie(context2);
                    bb2Var.e0 = pieVar24;
                    pieVar24.o(R.drawable.menu_feature_premium, j0(fj6.L0(2131752408)), false);
                    ane.Q(bb2Var.e0, yle.L0(false), wmeVar, ane.M(i11));
                    final byte b19 = 5;
                    bb2Var.e0.setOnClickListener(new View.OnClickListener(bb2Var) { // from class: na2
                        public final /* synthetic */ bb2 b;

                        {
                            this.b = bb2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b19;
                            au5 au5Var = null;
                            byte b42 = 4;
                            bb2 bb2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = y69.i(9, "chatMode");
                                    i92.putLong("chat_id", bb2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                                    bb2Var3.presentFragment(new yv1(i92));
                                    break;
                                case 1:
                                    xa2 xa2Var = bb2Var3.V0;
                                    long j32 = bb2Var3.G0;
                                    if (!bb2Var3.s.g()) {
                                        k2d b22 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bb2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                dxb dxbVar42 = bb2Var3.C0;
                                                if (dxbVar42 != null) {
                                                    TLRPC.Photo photo = dxbVar42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bb2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", bb2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    vh2 vh2Var = new vh2(bundle);
                                    vh2Var.J0(bb2Var3.C0);
                                    bb2Var3.presentFragment(vh2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", bb2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    vh2 vh2Var2 = new vh2(bundle2);
                                    vh2Var2.J0(bb2Var3.C0);
                                    bb2Var3.presentFragment(vh2Var2);
                                    break;
                                case 4:
                                    bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                                    break;
                                case 5:
                                    bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                                    break;
                                case 6:
                                    bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                                    break;
                                case 7:
                                    bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", bb2Var3.G0);
                                    bb2Var3.presentFragment(new ng1(bundle3));
                                    break;
                                case 9:
                                    bb2Var3.presentFragment(new dc(bb2Var3.G0));
                                    break;
                                case 10:
                                    f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    bb2Var3.v0();
                                    break;
                                case 13:
                                    f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                                    break;
                                case 14:
                                    bb2Var3.q0();
                                    break;
                                case 15:
                                    bb2 bb2Var4 = this.b;
                                    qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (nm.L1(bb2Var3)) {
                                        lk6 lk6Var = new lk6(4);
                                        lk6Var.p0 = -bb2Var3.A0;
                                        dxb dxbVar5 = bb2Var3.C0;
                                        if (dxbVar5 != null) {
                                            qwb qwbVar = dxbVar5.location;
                                            if (qwbVar instanceof rwb) {
                                                lk6Var.L0 = (rwb) qwbVar;
                                            }
                                        }
                                        lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                        bb2Var3.presentFragment(lk6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = bb2Var3.A0;
                                    pie pieVar72 = bb2Var3.L;
                                    ob2 ob2Var = new ob2(j42, pieVar72 != null && pieVar72.getVisibility() == 0);
                                    dxb dxbVar6 = bb2Var3.C0;
                                    ob2Var.c0 = dxbVar6;
                                    if (dxbVar6 != null) {
                                        o2c o2cVar = dxbVar6.exported_invite;
                                        if (o2cVar != null) {
                                            ob2Var.p0 = o2cVar;
                                        } else {
                                            ob2Var.l0(false);
                                        }
                                    }
                                    bb2Var3.presentFragment(ob2Var);
                                    break;
                                case 18:
                                    ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                                    ob2Var2.u0 = true;
                                    bb2Var3.presentFragment(ob2Var2);
                                    break;
                                case 19:
                                    long j5 = bb2Var3.A0;
                                    ec2 ec2Var = new ec2(null);
                                    ec2Var.w = new ArrayList();
                                    ec2Var.S = false;
                                    ec2Var.T = false;
                                    ec2Var.I = j5;
                                    bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                                    ec2Var.f = O02;
                                    ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                                    ec2Var.h = bb2Var3.C0;
                                    bb2Var3.presentFragment(ec2Var);
                                    break;
                                case 20:
                                    nt8 nt8Var = new nt8(bb2Var3.A0);
                                    nt8Var.s = new ta2(bb2Var3, b42);
                                    bb2Var3.presentFragment(nt8Var);
                                    break;
                                case 21:
                                    bb2Var3.n0();
                                    break;
                                case 22:
                                    yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                                    yi5Var.c = bb2Var3.Q0;
                                    yi5Var.p0 = bb2Var3;
                                    bb2Var3.presentFragment(yi5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", bb2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                                    vh2 vh2Var3 = new vh2(bundle4);
                                    vh2Var3.J0(bb2Var3.C0);
                                    bb2Var3.presentFragment(vh2Var3);
                                    break;
                                case 24:
                                    sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                                    dxb dxbVar7 = bb2Var3.C0;
                                    sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                                    bb2Var3.presentFragment(sr6Var);
                                    break;
                                default:
                                    if (!qe2.V(bb2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", bb2Var3.A0);
                                        af2 af2Var = new af2(bundle5);
                                        dxb dxbVar8 = bb2Var3.C0;
                                        af2Var.b = dxbVar8;
                                        if (dxbVar8 != null) {
                                            if (af2Var.a == null) {
                                                af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                            }
                                            af2Var.d = new ArrayList();
                                            yyb yybVar = dxbVar8.available_reactions;
                                            if (yybVar instanceof zyb) {
                                                af2Var.w = (byte) 0;
                                            } else if (yybVar instanceof azb) {
                                                af2Var.w = (byte) 2;
                                            } else if (yybVar instanceof bzb) {
                                                bzb bzbVar = (bzb) yybVar;
                                                while (r9 < bzbVar.reactions.size()) {
                                                    if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                af2Var.w = (byte) 1;
                                            }
                                        }
                                        bb2Var3.presentFragment(af2Var);
                                        break;
                                    } else {
                                        bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    bb2Var.e0.setVisibility(8);
                    if (!qe2.T(bb2Var.B0) || bb2Var.B0.gigagroup) {
                        pie pieVar25 = new pie(context2);
                        bb2Var.d0 = pieVar25;
                        pieVar25.o(R.drawable.msg_log, fj6.L0(2131751002), false);
                        ane.Q(bb2Var.d0, yle.L0(false), wmeVar, ane.M(i11));
                        final byte b20 = 6;
                        bb2Var.d0.setOnClickListener(new View.OnClickListener(bb2Var) { // from class: na2
                            public final /* synthetic */ bb2 b;

                            {
                                this.b = bb2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b20;
                                au5 au5Var = null;
                                byte b42 = 4;
                                bb2 bb2Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle i92 = y69.i(9, "chatMode");
                                        i92.putLong("chat_id", bb2Var3.A0);
                                        i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                                        bb2Var3.presentFragment(new yv1(i92));
                                        break;
                                    case 1:
                                        xa2 xa2Var = bb2Var3.V0;
                                        long j32 = bb2Var3.G0;
                                        if (!bb2Var3.s.g()) {
                                            k2d b22 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                            if (b22 == null) {
                                                bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                                TLRPC.ChatPhoto chatPhoto = O0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, bb2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    dxb dxbVar42 = bb2Var3.C0;
                                                    if (dxbVar42 != null) {
                                                        TLRPC.Photo photo = dxbVar42.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, bb2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", bb2Var3.A0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        vh2 vh2Var = new vh2(bundle);
                                        vh2Var.J0(bb2Var3.C0);
                                        bb2Var3.presentFragment(vh2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", bb2Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        vh2 vh2Var2 = new vh2(bundle2);
                                        vh2Var2.J0(bb2Var3.C0);
                                        bb2Var3.presentFragment(vh2Var2);
                                        break;
                                    case 4:
                                        bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                                        break;
                                    case 5:
                                        bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                                        break;
                                    case 6:
                                        bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                                        break;
                                    case 7:
                                        bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", bb2Var3.G0);
                                        bb2Var3.presentFragment(new ng1(bundle3));
                                        break;
                                    case 9:
                                        bb2Var3.presentFragment(new dc(bb2Var3.G0));
                                        break;
                                    case 10:
                                        f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                                        break;
                                    case 11:
                                        f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                                        break;
                                    case 12:
                                        bb2Var3.v0();
                                        break;
                                    case 13:
                                        f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                                        break;
                                    case 14:
                                        bb2Var3.q0();
                                        break;
                                    case 15:
                                        bb2 bb2Var4 = this.b;
                                        qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (nm.L1(bb2Var3)) {
                                            lk6 lk6Var = new lk6(4);
                                            lk6Var.p0 = -bb2Var3.A0;
                                            dxb dxbVar5 = bb2Var3.C0;
                                            if (dxbVar5 != null) {
                                                qwb qwbVar = dxbVar5.location;
                                                if (qwbVar instanceof rwb) {
                                                    lk6Var.L0 = (rwb) qwbVar;
                                                }
                                            }
                                            lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                            bb2Var3.presentFragment(lk6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j42 = bb2Var3.A0;
                                        pie pieVar72 = bb2Var3.L;
                                        ob2 ob2Var = new ob2(j42, pieVar72 != null && pieVar72.getVisibility() == 0);
                                        dxb dxbVar6 = bb2Var3.C0;
                                        ob2Var.c0 = dxbVar6;
                                        if (dxbVar6 != null) {
                                            o2c o2cVar = dxbVar6.exported_invite;
                                            if (o2cVar != null) {
                                                ob2Var.p0 = o2cVar;
                                            } else {
                                                ob2Var.l0(false);
                                            }
                                        }
                                        bb2Var3.presentFragment(ob2Var);
                                        break;
                                    case 18:
                                        ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                                        ob2Var2.u0 = true;
                                        bb2Var3.presentFragment(ob2Var2);
                                        break;
                                    case 19:
                                        long j5 = bb2Var3.A0;
                                        ec2 ec2Var = new ec2(null);
                                        ec2Var.w = new ArrayList();
                                        ec2Var.S = false;
                                        ec2Var.T = false;
                                        ec2Var.I = j5;
                                        bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                                        ec2Var.f = O02;
                                        ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                                        ec2Var.h = bb2Var3.C0;
                                        bb2Var3.presentFragment(ec2Var);
                                        break;
                                    case 20:
                                        nt8 nt8Var = new nt8(bb2Var3.A0);
                                        nt8Var.s = new ta2(bb2Var3, b42);
                                        bb2Var3.presentFragment(nt8Var);
                                        break;
                                    case 21:
                                        bb2Var3.n0();
                                        break;
                                    case 22:
                                        yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                                        yi5Var.c = bb2Var3.Q0;
                                        yi5Var.p0 = bb2Var3;
                                        bb2Var3.presentFragment(yi5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", bb2Var3.A0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                                        vh2 vh2Var3 = new vh2(bundle4);
                                        vh2Var3.J0(bb2Var3.C0);
                                        bb2Var3.presentFragment(vh2Var3);
                                        break;
                                    case 24:
                                        sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                                        dxb dxbVar7 = bb2Var3.C0;
                                        sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                                        bb2Var3.presentFragment(sr6Var);
                                        break;
                                    default:
                                        if (!qe2.V(bb2Var3.B0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", bb2Var3.A0);
                                            af2 af2Var = new af2(bundle5);
                                            dxb dxbVar8 = bb2Var3.C0;
                                            af2Var.b = dxbVar8;
                                            if (dxbVar8 != null) {
                                                if (af2Var.a == null) {
                                                    af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                                }
                                                af2Var.d = new ArrayList();
                                                yyb yybVar = dxbVar8.available_reactions;
                                                if (yybVar instanceof zyb) {
                                                    af2Var.w = (byte) 0;
                                                } else if (yybVar instanceof azb) {
                                                    af2Var.w = (byte) 2;
                                                } else if (yybVar instanceof bzb) {
                                                    bzb bzbVar = (bzb) yybVar;
                                                    while (r9 < bzbVar.reactions.size()) {
                                                        if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    af2Var.w = (byte) 1;
                                                }
                                            }
                                            bb2Var3.presentFragment(af2Var);
                                            break;
                                        } else {
                                            bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                            break;
                                        }
                                }
                            }
                        });
                    }
                    if (qe2.R(bb2Var.B0)) {
                        pie pieVar26 = new pie(context2);
                        bb2Var.f0 = pieVar26;
                        pieVar26.o(R.drawable.msg_stats, fj6.L0(2131744311), true);
                        ane.Q(bb2Var.f0, yle.L0(false), wmeVar, ane.M(i11));
                        final byte b21 = 7;
                        bb2Var.f0.setOnClickListener(new View.OnClickListener(bb2Var) { // from class: na2
                            public final /* synthetic */ bb2 b;

                            {
                                this.b = bb2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b21;
                                au5 au5Var = null;
                                byte b42 = 4;
                                bb2 bb2Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle i92 = y69.i(9, "chatMode");
                                        i92.putLong("chat_id", bb2Var3.A0);
                                        i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                                        bb2Var3.presentFragment(new yv1(i92));
                                        break;
                                    case 1:
                                        xa2 xa2Var = bb2Var3.V0;
                                        long j32 = bb2Var3.G0;
                                        if (!bb2Var3.s.g()) {
                                            k2d b22 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                            if (b22 == null) {
                                                bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                                TLRPC.ChatPhoto chatPhoto = O0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, bb2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    dxb dxbVar42 = bb2Var3.C0;
                                                    if (dxbVar42 != null) {
                                                        TLRPC.Photo photo = dxbVar42.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, bb2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", bb2Var3.A0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        vh2 vh2Var = new vh2(bundle);
                                        vh2Var.J0(bb2Var3.C0);
                                        bb2Var3.presentFragment(vh2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", bb2Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        vh2 vh2Var2 = new vh2(bundle2);
                                        vh2Var2.J0(bb2Var3.C0);
                                        bb2Var3.presentFragment(vh2Var2);
                                        break;
                                    case 4:
                                        bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                                        break;
                                    case 5:
                                        bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                                        break;
                                    case 6:
                                        bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                                        break;
                                    case 7:
                                        bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", bb2Var3.G0);
                                        bb2Var3.presentFragment(new ng1(bundle3));
                                        break;
                                    case 9:
                                        bb2Var3.presentFragment(new dc(bb2Var3.G0));
                                        break;
                                    case 10:
                                        f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                                        break;
                                    case 11:
                                        f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                                        break;
                                    case 12:
                                        bb2Var3.v0();
                                        break;
                                    case 13:
                                        f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                                        break;
                                    case 14:
                                        bb2Var3.q0();
                                        break;
                                    case 15:
                                        bb2 bb2Var4 = this.b;
                                        qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (nm.L1(bb2Var3)) {
                                            lk6 lk6Var = new lk6(4);
                                            lk6Var.p0 = -bb2Var3.A0;
                                            dxb dxbVar5 = bb2Var3.C0;
                                            if (dxbVar5 != null) {
                                                qwb qwbVar = dxbVar5.location;
                                                if (qwbVar instanceof rwb) {
                                                    lk6Var.L0 = (rwb) qwbVar;
                                                }
                                            }
                                            lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                            bb2Var3.presentFragment(lk6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j42 = bb2Var3.A0;
                                        pie pieVar72 = bb2Var3.L;
                                        ob2 ob2Var = new ob2(j42, pieVar72 != null && pieVar72.getVisibility() == 0);
                                        dxb dxbVar6 = bb2Var3.C0;
                                        ob2Var.c0 = dxbVar6;
                                        if (dxbVar6 != null) {
                                            o2c o2cVar = dxbVar6.exported_invite;
                                            if (o2cVar != null) {
                                                ob2Var.p0 = o2cVar;
                                            } else {
                                                ob2Var.l0(false);
                                            }
                                        }
                                        bb2Var3.presentFragment(ob2Var);
                                        break;
                                    case 18:
                                        ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                                        ob2Var2.u0 = true;
                                        bb2Var3.presentFragment(ob2Var2);
                                        break;
                                    case 19:
                                        long j5 = bb2Var3.A0;
                                        ec2 ec2Var = new ec2(null);
                                        ec2Var.w = new ArrayList();
                                        ec2Var.S = false;
                                        ec2Var.T = false;
                                        ec2Var.I = j5;
                                        bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                                        ec2Var.f = O02;
                                        ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                                        ec2Var.h = bb2Var3.C0;
                                        bb2Var3.presentFragment(ec2Var);
                                        break;
                                    case 20:
                                        nt8 nt8Var = new nt8(bb2Var3.A0);
                                        nt8Var.s = new ta2(bb2Var3, b42);
                                        bb2Var3.presentFragment(nt8Var);
                                        break;
                                    case 21:
                                        bb2Var3.n0();
                                        break;
                                    case 22:
                                        yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                                        yi5Var.c = bb2Var3.Q0;
                                        yi5Var.p0 = bb2Var3;
                                        bb2Var3.presentFragment(yi5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", bb2Var3.A0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                                        vh2 vh2Var3 = new vh2(bundle4);
                                        vh2Var3.J0(bb2Var3.C0);
                                        bb2Var3.presentFragment(vh2Var3);
                                        break;
                                    case 24:
                                        sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                                        dxb dxbVar7 = bb2Var3.C0;
                                        sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                                        bb2Var3.presentFragment(sr6Var);
                                        break;
                                    default:
                                        if (!qe2.V(bb2Var3.B0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", bb2Var3.A0);
                                            af2 af2Var = new af2(bundle5);
                                            dxb dxbVar8 = bb2Var3.C0;
                                            af2Var.b = dxbVar8;
                                            if (dxbVar8 != null) {
                                                if (af2Var.a == null) {
                                                    af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                                }
                                                af2Var.d = new ArrayList();
                                                yyb yybVar = dxbVar8.available_reactions;
                                                if (yybVar instanceof zyb) {
                                                    af2Var.w = (byte) 0;
                                                } else if (yybVar instanceof azb) {
                                                    af2Var.w = (byte) 2;
                                                } else if (yybVar instanceof bzb) {
                                                    bzb bzbVar = (bzb) yybVar;
                                                    while (r9 < bzbVar.reactions.size()) {
                                                        if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    af2Var.w = (byte) 1;
                                                }
                                            }
                                            bb2Var3.presentFragment(af2Var);
                                            break;
                                        } else {
                                            bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                            break;
                                        }
                                }
                            }
                        });
                    }
                    bb2Var.W.addView(bb2Var.T, euh.o(-1, i2));
                    pieVar = bb2Var.j0;
                    if (pieVar != null) {
                        bb2Var.W.addView(pieVar, euh.o(-1, i2));
                    }
                    if (!bb2Var.N0 && !bb2Var.B0.gigagroup) {
                        bb2Var.W.addView(bb2Var.c0, euh.o(-1, i2));
                    }
                    if (!bb2Var.N0) {
                        bb2Var.W.addView(bb2Var.a0, euh.o(-1, i2));
                    }
                    bb2Var.W.addView(bb2Var.b0, euh.o(-1, i2));
                    bb2Var.W.addView(bb2Var.Y, euh.o(-1, i2));
                    pieVar2 = bb2Var.Z;
                    if (pieVar2 != null && (dxbVar2 = bb2Var.C0) != null && dxbVar2.requests_pending > 0) {
                        bb2Var.W.addView(pieVar2, euh.o(-1, i2));
                    }
                    if (bb2Var.N0) {
                        bb2Var.W.addView(bb2Var.a0, euh.o(-1, i2));
                    }
                    if (!bb2Var.N0 || bb2Var.B0.gigagroup) {
                        i6 = -1;
                        bb2Var.W.addView(bb2Var.c0, euh.o(-1, i2));
                    } else {
                        i6 = -1;
                    }
                    pieVar3 = bb2Var.f0;
                    if (pieVar3 != null) {
                        bb2Var.W.addView(pieVar3, euh.o(i6, i2));
                    }
                    pieVar4 = bb2Var.d0;
                    if (pieVar4 != null) {
                        bb2Var.W.addView(pieVar4, euh.o(i6, i2));
                    }
                    pieVar5 = bb2Var.e0;
                    if (pieVar5 != null) {
                        bb2Var.W.addView(pieVar5, euh.o(i6, i2));
                    }
                    if (bb2Var.e0 != null && bb2Var.getMessagesController().r4.U2.f() && qe2.V(bb2Var.B0)) {
                        bb2Var.e0.setVisibility(0);
                    }
                    pieVar6 = bb2Var.d0;
                    if (pieVar6 != null) {
                        pie pieVar27 = bb2Var.e0;
                        pieVar6.setNeedDivider(pieVar27 != null && pieVar27.getVisibility() == 0);
                    }
                }
            }
            i5 = 0;
            pieVar16.setVisibility(i5);
            final byte b132 = 23;
            bb2Var.c0.setOnClickListener(new View.OnClickListener(bb2Var) { // from class: na2
                public final /* synthetic */ bb2 b;

                {
                    this.b = bb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b132;
                    au5 au5Var = null;
                    byte b42 = 4;
                    bb2 bb2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = y69.i(9, "chatMode");
                            i92.putLong("chat_id", bb2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                            bb2Var3.presentFragment(new yv1(i92));
                            break;
                        case 1:
                            xa2 xa2Var = bb2Var3.V0;
                            long j32 = bb2Var3.G0;
                            if (!bb2Var3.s.g()) {
                                k2d b22 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        dxb dxbVar42 = bb2Var3.C0;
                                        if (dxbVar42 != null) {
                                            TLRPC.Photo photo = dxbVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bb2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            vh2 vh2Var = new vh2(bundle);
                            vh2Var.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bb2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            vh2 vh2Var2 = new vh2(bundle2);
                            vh2Var2.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var2);
                            break;
                        case 4:
                            bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                            break;
                        case 5:
                            bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                            break;
                        case 6:
                            bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                            break;
                        case 7:
                            bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bb2Var3.G0);
                            bb2Var3.presentFragment(new ng1(bundle3));
                            break;
                        case 9:
                            bb2Var3.presentFragment(new dc(bb2Var3.G0));
                            break;
                        case 10:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bb2Var3.v0();
                            break;
                        case 13:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                            break;
                        case 14:
                            bb2Var3.q0();
                            break;
                        case 15:
                            bb2 bb2Var4 = this.b;
                            qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(bb2Var3)) {
                                lk6 lk6Var = new lk6(4);
                                lk6Var.p0 = -bb2Var3.A0;
                                dxb dxbVar5 = bb2Var3.C0;
                                if (dxbVar5 != null) {
                                    qwb qwbVar = dxbVar5.location;
                                    if (qwbVar instanceof rwb) {
                                        lk6Var.L0 = (rwb) qwbVar;
                                    }
                                }
                                lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                bb2Var3.presentFragment(lk6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = bb2Var3.A0;
                            pie pieVar72 = bb2Var3.L;
                            ob2 ob2Var = new ob2(j42, pieVar72 != null && pieVar72.getVisibility() == 0);
                            dxb dxbVar6 = bb2Var3.C0;
                            ob2Var.c0 = dxbVar6;
                            if (dxbVar6 != null) {
                                o2c o2cVar = dxbVar6.exported_invite;
                                if (o2cVar != null) {
                                    ob2Var.p0 = o2cVar;
                                } else {
                                    ob2Var.l0(false);
                                }
                            }
                            bb2Var3.presentFragment(ob2Var);
                            break;
                        case 18:
                            ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                            ob2Var2.u0 = true;
                            bb2Var3.presentFragment(ob2Var2);
                            break;
                        case 19:
                            long j5 = bb2Var3.A0;
                            ec2 ec2Var = new ec2(null);
                            ec2Var.w = new ArrayList();
                            ec2Var.S = false;
                            ec2Var.T = false;
                            ec2Var.I = j5;
                            bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                            ec2Var.f = O02;
                            ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                            ec2Var.h = bb2Var3.C0;
                            bb2Var3.presentFragment(ec2Var);
                            break;
                        case 20:
                            nt8 nt8Var = new nt8(bb2Var3.A0);
                            nt8Var.s = new ta2(bb2Var3, b42);
                            bb2Var3.presentFragment(nt8Var);
                            break;
                        case 21:
                            bb2Var3.n0();
                            break;
                        case 22:
                            yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                            yi5Var.c = bb2Var3.Q0;
                            yi5Var.p0 = bb2Var3;
                            bb2Var3.presentFragment(yi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bb2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                            vh2 vh2Var3 = new vh2(bundle4);
                            vh2Var3.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var3);
                            break;
                        case 24:
                            sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                            dxb dxbVar7 = bb2Var3.C0;
                            sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                            bb2Var3.presentFragment(sr6Var);
                            break;
                        default:
                            if (!qe2.V(bb2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bb2Var3.A0);
                                af2 af2Var = new af2(bundle5);
                                dxb dxbVar8 = bb2Var3.C0;
                                af2Var.b = dxbVar8;
                                if (dxbVar8 != null) {
                                    if (af2Var.a == null) {
                                        af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                    }
                                    af2Var.d = new ArrayList();
                                    yyb yybVar = dxbVar8.available_reactions;
                                    if (yybVar instanceof zyb) {
                                        af2Var.w = (byte) 0;
                                    } else if (yybVar instanceof azb) {
                                        af2Var.w = (byte) 2;
                                    } else if (yybVar instanceof bzb) {
                                        bzb bzbVar = (bzb) yybVar;
                                        while (r9 < bzbVar.reactions.size()) {
                                            if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        af2Var.w = (byte) 1;
                                    }
                                }
                                bb2Var3.presentFragment(af2Var);
                                break;
                            } else {
                                bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                break;
                            }
                    }
                }
            });
            pie pieVar172 = new pie(context2);
            bb2Var.a0 = pieVar172;
            ane.Q(pieVar172, yle.L0(false), wmeVar, ane.M(i11));
            final byte b142 = 24;
            bb2Var.a0.setOnClickListener(new View.OnClickListener(bb2Var) { // from class: na2
                public final /* synthetic */ bb2 b;

                {
                    this.b = bb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b142;
                    au5 au5Var = null;
                    byte b42 = 4;
                    bb2 bb2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = y69.i(9, "chatMode");
                            i92.putLong("chat_id", bb2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                            bb2Var3.presentFragment(new yv1(i92));
                            break;
                        case 1:
                            xa2 xa2Var = bb2Var3.V0;
                            long j32 = bb2Var3.G0;
                            if (!bb2Var3.s.g()) {
                                k2d b22 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        dxb dxbVar42 = bb2Var3.C0;
                                        if (dxbVar42 != null) {
                                            TLRPC.Photo photo = dxbVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bb2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            vh2 vh2Var = new vh2(bundle);
                            vh2Var.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bb2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            vh2 vh2Var2 = new vh2(bundle2);
                            vh2Var2.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var2);
                            break;
                        case 4:
                            bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                            break;
                        case 5:
                            bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                            break;
                        case 6:
                            bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                            break;
                        case 7:
                            bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bb2Var3.G0);
                            bb2Var3.presentFragment(new ng1(bundle3));
                            break;
                        case 9:
                            bb2Var3.presentFragment(new dc(bb2Var3.G0));
                            break;
                        case 10:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bb2Var3.v0();
                            break;
                        case 13:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                            break;
                        case 14:
                            bb2Var3.q0();
                            break;
                        case 15:
                            bb2 bb2Var4 = this.b;
                            qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(bb2Var3)) {
                                lk6 lk6Var = new lk6(4);
                                lk6Var.p0 = -bb2Var3.A0;
                                dxb dxbVar5 = bb2Var3.C0;
                                if (dxbVar5 != null) {
                                    qwb qwbVar = dxbVar5.location;
                                    if (qwbVar instanceof rwb) {
                                        lk6Var.L0 = (rwb) qwbVar;
                                    }
                                }
                                lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                bb2Var3.presentFragment(lk6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = bb2Var3.A0;
                            pie pieVar72 = bb2Var3.L;
                            ob2 ob2Var = new ob2(j42, pieVar72 != null && pieVar72.getVisibility() == 0);
                            dxb dxbVar6 = bb2Var3.C0;
                            ob2Var.c0 = dxbVar6;
                            if (dxbVar6 != null) {
                                o2c o2cVar = dxbVar6.exported_invite;
                                if (o2cVar != null) {
                                    ob2Var.p0 = o2cVar;
                                } else {
                                    ob2Var.l0(false);
                                }
                            }
                            bb2Var3.presentFragment(ob2Var);
                            break;
                        case 18:
                            ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                            ob2Var2.u0 = true;
                            bb2Var3.presentFragment(ob2Var2);
                            break;
                        case 19:
                            long j5 = bb2Var3.A0;
                            ec2 ec2Var = new ec2(null);
                            ec2Var.w = new ArrayList();
                            ec2Var.S = false;
                            ec2Var.T = false;
                            ec2Var.I = j5;
                            bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                            ec2Var.f = O02;
                            ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                            ec2Var.h = bb2Var3.C0;
                            bb2Var3.presentFragment(ec2Var);
                            break;
                        case 20:
                            nt8 nt8Var = new nt8(bb2Var3.A0);
                            nt8Var.s = new ta2(bb2Var3, b42);
                            bb2Var3.presentFragment(nt8Var);
                            break;
                        case 21:
                            bb2Var3.n0();
                            break;
                        case 22:
                            yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                            yi5Var.c = bb2Var3.Q0;
                            yi5Var.p0 = bb2Var3;
                            bb2Var3.presentFragment(yi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bb2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                            vh2 vh2Var3 = new vh2(bundle4);
                            vh2Var3.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var3);
                            break;
                        case 24:
                            sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                            dxb dxbVar7 = bb2Var3.C0;
                            sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                            bb2Var3.presentFragment(sr6Var);
                            break;
                        default:
                            if (!qe2.V(bb2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bb2Var3.A0);
                                af2 af2Var = new af2(bundle5);
                                dxb dxbVar8 = bb2Var3.C0;
                                af2Var.b = dxbVar8;
                                if (dxbVar8 != null) {
                                    if (af2Var.a == null) {
                                        af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                    }
                                    af2Var.d = new ArrayList();
                                    yyb yybVar = dxbVar8.available_reactions;
                                    if (yybVar instanceof zyb) {
                                        af2Var.w = (byte) 0;
                                    } else if (yybVar instanceof azb) {
                                        af2Var.w = (byte) 2;
                                    } else if (yybVar instanceof bzb) {
                                        bzb bzbVar = (bzb) yybVar;
                                        while (r9 < bzbVar.reactions.size()) {
                                            if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        af2Var.w = (byte) 1;
                                    }
                                }
                                bb2Var3.presentFragment(af2Var);
                                break;
                            } else {
                                bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                break;
                            }
                    }
                }
            });
            pie pieVar182 = new pie(context2);
            bb2Var.T = pieVar182;
            ane.Q(pieVar182, yle.L0(false), wmeVar, ane.M(i11));
            final byte b152 = 25;
            bb2Var.T.setOnClickListener(new View.OnClickListener(bb2Var) { // from class: na2
                public final /* synthetic */ bb2 b;

                {
                    this.b = bb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b152;
                    au5 au5Var = null;
                    byte b42 = 4;
                    bb2 bb2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = y69.i(9, "chatMode");
                            i92.putLong("chat_id", bb2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                            bb2Var3.presentFragment(new yv1(i92));
                            break;
                        case 1:
                            xa2 xa2Var = bb2Var3.V0;
                            long j32 = bb2Var3.G0;
                            if (!bb2Var3.s.g()) {
                                k2d b22 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        dxb dxbVar42 = bb2Var3.C0;
                                        if (dxbVar42 != null) {
                                            TLRPC.Photo photo = dxbVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bb2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            vh2 vh2Var = new vh2(bundle);
                            vh2Var.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bb2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            vh2 vh2Var2 = new vh2(bundle2);
                            vh2Var2.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var2);
                            break;
                        case 4:
                            bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                            break;
                        case 5:
                            bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                            break;
                        case 6:
                            bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                            break;
                        case 7:
                            bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bb2Var3.G0);
                            bb2Var3.presentFragment(new ng1(bundle3));
                            break;
                        case 9:
                            bb2Var3.presentFragment(new dc(bb2Var3.G0));
                            break;
                        case 10:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bb2Var3.v0();
                            break;
                        case 13:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                            break;
                        case 14:
                            bb2Var3.q0();
                            break;
                        case 15:
                            bb2 bb2Var4 = this.b;
                            qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(bb2Var3)) {
                                lk6 lk6Var = new lk6(4);
                                lk6Var.p0 = -bb2Var3.A0;
                                dxb dxbVar5 = bb2Var3.C0;
                                if (dxbVar5 != null) {
                                    qwb qwbVar = dxbVar5.location;
                                    if (qwbVar instanceof rwb) {
                                        lk6Var.L0 = (rwb) qwbVar;
                                    }
                                }
                                lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                bb2Var3.presentFragment(lk6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = bb2Var3.A0;
                            pie pieVar72 = bb2Var3.L;
                            ob2 ob2Var = new ob2(j42, pieVar72 != null && pieVar72.getVisibility() == 0);
                            dxb dxbVar6 = bb2Var3.C0;
                            ob2Var.c0 = dxbVar6;
                            if (dxbVar6 != null) {
                                o2c o2cVar = dxbVar6.exported_invite;
                                if (o2cVar != null) {
                                    ob2Var.p0 = o2cVar;
                                } else {
                                    ob2Var.l0(false);
                                }
                            }
                            bb2Var3.presentFragment(ob2Var);
                            break;
                        case 18:
                            ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                            ob2Var2.u0 = true;
                            bb2Var3.presentFragment(ob2Var2);
                            break;
                        case 19:
                            long j5 = bb2Var3.A0;
                            ec2 ec2Var = new ec2(null);
                            ec2Var.w = new ArrayList();
                            ec2Var.S = false;
                            ec2Var.T = false;
                            ec2Var.I = j5;
                            bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                            ec2Var.f = O02;
                            ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                            ec2Var.h = bb2Var3.C0;
                            bb2Var3.presentFragment(ec2Var);
                            break;
                        case 20:
                            nt8 nt8Var = new nt8(bb2Var3.A0);
                            nt8Var.s = new ta2(bb2Var3, b42);
                            bb2Var3.presentFragment(nt8Var);
                            break;
                        case 21:
                            bb2Var3.n0();
                            break;
                        case 22:
                            yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                            yi5Var.c = bb2Var3.Q0;
                            yi5Var.p0 = bb2Var3;
                            bb2Var3.presentFragment(yi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bb2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                            vh2 vh2Var3 = new vh2(bundle4);
                            vh2Var3.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var3);
                            break;
                        case 24:
                            sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                            dxb dxbVar7 = bb2Var3.C0;
                            sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                            bb2Var3.presentFragment(sr6Var);
                            break;
                        default:
                            if (!qe2.V(bb2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bb2Var3.A0);
                                af2 af2Var = new af2(bundle5);
                                dxb dxbVar8 = bb2Var3.C0;
                                af2Var.b = dxbVar8;
                                if (dxbVar8 != null) {
                                    if (af2Var.a == null) {
                                        af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                    }
                                    af2Var.d = new ArrayList();
                                    yyb yybVar = dxbVar8.available_reactions;
                                    if (yybVar instanceof zyb) {
                                        af2Var.w = (byte) 0;
                                    } else if (yybVar instanceof azb) {
                                        af2Var.w = (byte) 2;
                                    } else if (yybVar instanceof bzb) {
                                        bzb bzbVar = (bzb) yybVar;
                                        while (r9 < bzbVar.reactions.size()) {
                                            if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        af2Var.w = (byte) 1;
                                    }
                                }
                                bb2Var3.presentFragment(af2Var);
                                break;
                            } else {
                                bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                break;
                            }
                    }
                }
            });
            if (qe2.y(28, bb2Var.B0)) {
            }
            pie pieVar212 = new pie(context2);
            bb2Var.b0 = pieVar212;
            ane.Q(pieVar212, yle.L0(z3), wmeVar, ane.M(i11));
            final byte b162 = 2;
            bb2Var.b0.setOnClickListener(new View.OnClickListener(bb2Var) { // from class: na2
                public final /* synthetic */ bb2 b;

                {
                    this.b = bb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b162;
                    au5 au5Var = null;
                    byte b42 = 4;
                    bb2 bb2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = y69.i(9, "chatMode");
                            i92.putLong("chat_id", bb2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                            bb2Var3.presentFragment(new yv1(i92));
                            break;
                        case 1:
                            xa2 xa2Var = bb2Var3.V0;
                            long j32 = bb2Var3.G0;
                            if (!bb2Var3.s.g()) {
                                k2d b22 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        dxb dxbVar42 = bb2Var3.C0;
                                        if (dxbVar42 != null) {
                                            TLRPC.Photo photo = dxbVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bb2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            vh2 vh2Var = new vh2(bundle);
                            vh2Var.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bb2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            vh2 vh2Var2 = new vh2(bundle2);
                            vh2Var2.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var2);
                            break;
                        case 4:
                            bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                            break;
                        case 5:
                            bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                            break;
                        case 6:
                            bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                            break;
                        case 7:
                            bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bb2Var3.G0);
                            bb2Var3.presentFragment(new ng1(bundle3));
                            break;
                        case 9:
                            bb2Var3.presentFragment(new dc(bb2Var3.G0));
                            break;
                        case 10:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bb2Var3.v0();
                            break;
                        case 13:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                            break;
                        case 14:
                            bb2Var3.q0();
                            break;
                        case 15:
                            bb2 bb2Var4 = this.b;
                            qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(bb2Var3)) {
                                lk6 lk6Var = new lk6(4);
                                lk6Var.p0 = -bb2Var3.A0;
                                dxb dxbVar5 = bb2Var3.C0;
                                if (dxbVar5 != null) {
                                    qwb qwbVar = dxbVar5.location;
                                    if (qwbVar instanceof rwb) {
                                        lk6Var.L0 = (rwb) qwbVar;
                                    }
                                }
                                lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                bb2Var3.presentFragment(lk6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = bb2Var3.A0;
                            pie pieVar72 = bb2Var3.L;
                            ob2 ob2Var = new ob2(j42, pieVar72 != null && pieVar72.getVisibility() == 0);
                            dxb dxbVar6 = bb2Var3.C0;
                            ob2Var.c0 = dxbVar6;
                            if (dxbVar6 != null) {
                                o2c o2cVar = dxbVar6.exported_invite;
                                if (o2cVar != null) {
                                    ob2Var.p0 = o2cVar;
                                } else {
                                    ob2Var.l0(false);
                                }
                            }
                            bb2Var3.presentFragment(ob2Var);
                            break;
                        case 18:
                            ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                            ob2Var2.u0 = true;
                            bb2Var3.presentFragment(ob2Var2);
                            break;
                        case 19:
                            long j5 = bb2Var3.A0;
                            ec2 ec2Var = new ec2(null);
                            ec2Var.w = new ArrayList();
                            ec2Var.S = false;
                            ec2Var.T = false;
                            ec2Var.I = j5;
                            bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                            ec2Var.f = O02;
                            ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                            ec2Var.h = bb2Var3.C0;
                            bb2Var3.presentFragment(ec2Var);
                            break;
                        case 20:
                            nt8 nt8Var = new nt8(bb2Var3.A0);
                            nt8Var.s = new ta2(bb2Var3, b42);
                            bb2Var3.presentFragment(nt8Var);
                            break;
                        case 21:
                            bb2Var3.n0();
                            break;
                        case 22:
                            yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                            yi5Var.c = bb2Var3.Q0;
                            yi5Var.p0 = bb2Var3;
                            bb2Var3.presentFragment(yi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bb2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                            vh2 vh2Var3 = new vh2(bundle4);
                            vh2Var3.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var3);
                            break;
                        case 24:
                            sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                            dxb dxbVar7 = bb2Var3.C0;
                            sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                            bb2Var3.presentFragment(sr6Var);
                            break;
                        default:
                            if (!qe2.V(bb2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bb2Var3.A0);
                                af2 af2Var = new af2(bundle5);
                                dxb dxbVar8 = bb2Var3.C0;
                                af2Var.b = dxbVar8;
                                if (dxbVar8 != null) {
                                    if (af2Var.a == null) {
                                        af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                    }
                                    af2Var.d = new ArrayList();
                                    yyb yybVar = dxbVar8.available_reactions;
                                    if (yybVar instanceof zyb) {
                                        af2Var.w = (byte) 0;
                                    } else if (yybVar instanceof azb) {
                                        af2Var.w = (byte) 2;
                                    } else if (yybVar instanceof bzb) {
                                        bzb bzbVar = (bzb) yybVar;
                                        while (r9 < bzbVar.reactions.size()) {
                                            if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        af2Var.w = (byte) 1;
                                    }
                                }
                                bb2Var3.presentFragment(af2Var);
                                break;
                            } else {
                                bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                break;
                            }
                    }
                }
            });
            pie pieVar222 = new pie(context2);
            bb2Var.Y = pieVar222;
            ane.Q(pieVar222, yle.L0(z3), wmeVar, ane.M(i11));
            final byte b172 = 3;
            bb2Var.Y.setOnClickListener(new View.OnClickListener(bb2Var) { // from class: na2
                public final /* synthetic */ bb2 b;

                {
                    this.b = bb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b172;
                    au5 au5Var = null;
                    byte b42 = 4;
                    bb2 bb2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = y69.i(9, "chatMode");
                            i92.putLong("chat_id", bb2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                            bb2Var3.presentFragment(new yv1(i92));
                            break;
                        case 1:
                            xa2 xa2Var = bb2Var3.V0;
                            long j32 = bb2Var3.G0;
                            if (!bb2Var3.s.g()) {
                                k2d b22 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        dxb dxbVar42 = bb2Var3.C0;
                                        if (dxbVar42 != null) {
                                            TLRPC.Photo photo = dxbVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bb2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            vh2 vh2Var = new vh2(bundle);
                            vh2Var.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bb2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            vh2 vh2Var2 = new vh2(bundle2);
                            vh2Var2.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var2);
                            break;
                        case 4:
                            bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                            break;
                        case 5:
                            bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                            break;
                        case 6:
                            bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                            break;
                        case 7:
                            bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bb2Var3.G0);
                            bb2Var3.presentFragment(new ng1(bundle3));
                            break;
                        case 9:
                            bb2Var3.presentFragment(new dc(bb2Var3.G0));
                            break;
                        case 10:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bb2Var3.v0();
                            break;
                        case 13:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                            break;
                        case 14:
                            bb2Var3.q0();
                            break;
                        case 15:
                            bb2 bb2Var4 = this.b;
                            qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(bb2Var3)) {
                                lk6 lk6Var = new lk6(4);
                                lk6Var.p0 = -bb2Var3.A0;
                                dxb dxbVar5 = bb2Var3.C0;
                                if (dxbVar5 != null) {
                                    qwb qwbVar = dxbVar5.location;
                                    if (qwbVar instanceof rwb) {
                                        lk6Var.L0 = (rwb) qwbVar;
                                    }
                                }
                                lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                bb2Var3.presentFragment(lk6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = bb2Var3.A0;
                            pie pieVar72 = bb2Var3.L;
                            ob2 ob2Var = new ob2(j42, pieVar72 != null && pieVar72.getVisibility() == 0);
                            dxb dxbVar6 = bb2Var3.C0;
                            ob2Var.c0 = dxbVar6;
                            if (dxbVar6 != null) {
                                o2c o2cVar = dxbVar6.exported_invite;
                                if (o2cVar != null) {
                                    ob2Var.p0 = o2cVar;
                                } else {
                                    ob2Var.l0(false);
                                }
                            }
                            bb2Var3.presentFragment(ob2Var);
                            break;
                        case 18:
                            ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                            ob2Var2.u0 = true;
                            bb2Var3.presentFragment(ob2Var2);
                            break;
                        case 19:
                            long j5 = bb2Var3.A0;
                            ec2 ec2Var = new ec2(null);
                            ec2Var.w = new ArrayList();
                            ec2Var.S = false;
                            ec2Var.T = false;
                            ec2Var.I = j5;
                            bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                            ec2Var.f = O02;
                            ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                            ec2Var.h = bb2Var3.C0;
                            bb2Var3.presentFragment(ec2Var);
                            break;
                        case 20:
                            nt8 nt8Var = new nt8(bb2Var3.A0);
                            nt8Var.s = new ta2(bb2Var3, b42);
                            bb2Var3.presentFragment(nt8Var);
                            break;
                        case 21:
                            bb2Var3.n0();
                            break;
                        case 22:
                            yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                            yi5Var.c = bb2Var3.Q0;
                            yi5Var.p0 = bb2Var3;
                            bb2Var3.presentFragment(yi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bb2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                            vh2 vh2Var3 = new vh2(bundle4);
                            vh2Var3.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var3);
                            break;
                        case 24:
                            sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                            dxb dxbVar7 = bb2Var3.C0;
                            sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                            bb2Var3.presentFragment(sr6Var);
                            break;
                        default:
                            if (!qe2.V(bb2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bb2Var3.A0);
                                af2 af2Var = new af2(bundle5);
                                dxb dxbVar8 = bb2Var3.C0;
                                af2Var.b = dxbVar8;
                                if (dxbVar8 != null) {
                                    if (af2Var.a == null) {
                                        af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                    }
                                    af2Var.d = new ArrayList();
                                    yyb yybVar = dxbVar8.available_reactions;
                                    if (yybVar instanceof zyb) {
                                        af2Var.w = (byte) 0;
                                    } else if (yybVar instanceof azb) {
                                        af2Var.w = (byte) 2;
                                    } else if (yybVar instanceof bzb) {
                                        bzb bzbVar = (bzb) yybVar;
                                        while (r9 < bzbVar.reactions.size()) {
                                            if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        af2Var.w = (byte) 1;
                                    }
                                }
                                bb2Var3.presentFragment(af2Var);
                                break;
                            } else {
                                bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                break;
                            }
                    }
                }
            });
            if (!qe2.V(bb2Var.B0)) {
            }
            pie pieVar242 = new pie(context2);
            bb2Var.e0 = pieVar242;
            pieVar242.o(R.drawable.menu_feature_premium, j0(fj6.L0(2131752408)), false);
            ane.Q(bb2Var.e0, yle.L0(false), wmeVar, ane.M(i11));
            final byte b192 = 5;
            bb2Var.e0.setOnClickListener(new View.OnClickListener(bb2Var) { // from class: na2
                public final /* synthetic */ bb2 b;

                {
                    this.b = bb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b192;
                    au5 au5Var = null;
                    byte b42 = 4;
                    bb2 bb2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = y69.i(9, "chatMode");
                            i92.putLong("chat_id", bb2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                            bb2Var3.presentFragment(new yv1(i92));
                            break;
                        case 1:
                            xa2 xa2Var = bb2Var3.V0;
                            long j32 = bb2Var3.G0;
                            if (!bb2Var3.s.g()) {
                                k2d b22 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        dxb dxbVar42 = bb2Var3.C0;
                                        if (dxbVar42 != null) {
                                            TLRPC.Photo photo = dxbVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bb2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            vh2 vh2Var = new vh2(bundle);
                            vh2Var.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bb2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            vh2 vh2Var2 = new vh2(bundle2);
                            vh2Var2.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var2);
                            break;
                        case 4:
                            bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                            break;
                        case 5:
                            bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                            break;
                        case 6:
                            bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                            break;
                        case 7:
                            bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bb2Var3.G0);
                            bb2Var3.presentFragment(new ng1(bundle3));
                            break;
                        case 9:
                            bb2Var3.presentFragment(new dc(bb2Var3.G0));
                            break;
                        case 10:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bb2Var3.v0();
                            break;
                        case 13:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                            break;
                        case 14:
                            bb2Var3.q0();
                            break;
                        case 15:
                            bb2 bb2Var4 = this.b;
                            qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(bb2Var3)) {
                                lk6 lk6Var = new lk6(4);
                                lk6Var.p0 = -bb2Var3.A0;
                                dxb dxbVar5 = bb2Var3.C0;
                                if (dxbVar5 != null) {
                                    qwb qwbVar = dxbVar5.location;
                                    if (qwbVar instanceof rwb) {
                                        lk6Var.L0 = (rwb) qwbVar;
                                    }
                                }
                                lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                bb2Var3.presentFragment(lk6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = bb2Var3.A0;
                            pie pieVar72 = bb2Var3.L;
                            ob2 ob2Var = new ob2(j42, pieVar72 != null && pieVar72.getVisibility() == 0);
                            dxb dxbVar6 = bb2Var3.C0;
                            ob2Var.c0 = dxbVar6;
                            if (dxbVar6 != null) {
                                o2c o2cVar = dxbVar6.exported_invite;
                                if (o2cVar != null) {
                                    ob2Var.p0 = o2cVar;
                                } else {
                                    ob2Var.l0(false);
                                }
                            }
                            bb2Var3.presentFragment(ob2Var);
                            break;
                        case 18:
                            ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                            ob2Var2.u0 = true;
                            bb2Var3.presentFragment(ob2Var2);
                            break;
                        case 19:
                            long j5 = bb2Var3.A0;
                            ec2 ec2Var = new ec2(null);
                            ec2Var.w = new ArrayList();
                            ec2Var.S = false;
                            ec2Var.T = false;
                            ec2Var.I = j5;
                            bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                            ec2Var.f = O02;
                            ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                            ec2Var.h = bb2Var3.C0;
                            bb2Var3.presentFragment(ec2Var);
                            break;
                        case 20:
                            nt8 nt8Var = new nt8(bb2Var3.A0);
                            nt8Var.s = new ta2(bb2Var3, b42);
                            bb2Var3.presentFragment(nt8Var);
                            break;
                        case 21:
                            bb2Var3.n0();
                            break;
                        case 22:
                            yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                            yi5Var.c = bb2Var3.Q0;
                            yi5Var.p0 = bb2Var3;
                            bb2Var3.presentFragment(yi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bb2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                            vh2 vh2Var3 = new vh2(bundle4);
                            vh2Var3.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var3);
                            break;
                        case 24:
                            sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                            dxb dxbVar7 = bb2Var3.C0;
                            sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                            bb2Var3.presentFragment(sr6Var);
                            break;
                        default:
                            if (!qe2.V(bb2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bb2Var3.A0);
                                af2 af2Var = new af2(bundle5);
                                dxb dxbVar8 = bb2Var3.C0;
                                af2Var.b = dxbVar8;
                                if (dxbVar8 != null) {
                                    if (af2Var.a == null) {
                                        af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                    }
                                    af2Var.d = new ArrayList();
                                    yyb yybVar = dxbVar8.available_reactions;
                                    if (yybVar instanceof zyb) {
                                        af2Var.w = (byte) 0;
                                    } else if (yybVar instanceof azb) {
                                        af2Var.w = (byte) 2;
                                    } else if (yybVar instanceof bzb) {
                                        bzb bzbVar = (bzb) yybVar;
                                        while (r9 < bzbVar.reactions.size()) {
                                            if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        af2Var.w = (byte) 1;
                                    }
                                }
                                bb2Var3.presentFragment(af2Var);
                                break;
                            } else {
                                bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                break;
                            }
                    }
                }
            });
            bb2Var.e0.setVisibility(8);
            if (!qe2.T(bb2Var.B0)) {
            }
            pie pieVar252 = new pie(context2);
            bb2Var.d0 = pieVar252;
            pieVar252.o(R.drawable.msg_log, fj6.L0(2131751002), false);
            ane.Q(bb2Var.d0, yle.L0(false), wmeVar, ane.M(i11));
            final byte b202 = 6;
            bb2Var.d0.setOnClickListener(new View.OnClickListener(bb2Var) { // from class: na2
                public final /* synthetic */ bb2 b;

                {
                    this.b = bb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b202;
                    au5 au5Var = null;
                    byte b42 = 4;
                    bb2 bb2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = y69.i(9, "chatMode");
                            i92.putLong("chat_id", bb2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                            bb2Var3.presentFragment(new yv1(i92));
                            break;
                        case 1:
                            xa2 xa2Var = bb2Var3.V0;
                            long j32 = bb2Var3.G0;
                            if (!bb2Var3.s.g()) {
                                k2d b22 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        dxb dxbVar42 = bb2Var3.C0;
                                        if (dxbVar42 != null) {
                                            TLRPC.Photo photo = dxbVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bb2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            vh2 vh2Var = new vh2(bundle);
                            vh2Var.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bb2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            vh2 vh2Var2 = new vh2(bundle2);
                            vh2Var2.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var2);
                            break;
                        case 4:
                            bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                            break;
                        case 5:
                            bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                            break;
                        case 6:
                            bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                            break;
                        case 7:
                            bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bb2Var3.G0);
                            bb2Var3.presentFragment(new ng1(bundle3));
                            break;
                        case 9:
                            bb2Var3.presentFragment(new dc(bb2Var3.G0));
                            break;
                        case 10:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bb2Var3.v0();
                            break;
                        case 13:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                            break;
                        case 14:
                            bb2Var3.q0();
                            break;
                        case 15:
                            bb2 bb2Var4 = this.b;
                            qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(bb2Var3)) {
                                lk6 lk6Var = new lk6(4);
                                lk6Var.p0 = -bb2Var3.A0;
                                dxb dxbVar5 = bb2Var3.C0;
                                if (dxbVar5 != null) {
                                    qwb qwbVar = dxbVar5.location;
                                    if (qwbVar instanceof rwb) {
                                        lk6Var.L0 = (rwb) qwbVar;
                                    }
                                }
                                lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                bb2Var3.presentFragment(lk6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = bb2Var3.A0;
                            pie pieVar72 = bb2Var3.L;
                            ob2 ob2Var = new ob2(j42, pieVar72 != null && pieVar72.getVisibility() == 0);
                            dxb dxbVar6 = bb2Var3.C0;
                            ob2Var.c0 = dxbVar6;
                            if (dxbVar6 != null) {
                                o2c o2cVar = dxbVar6.exported_invite;
                                if (o2cVar != null) {
                                    ob2Var.p0 = o2cVar;
                                } else {
                                    ob2Var.l0(false);
                                }
                            }
                            bb2Var3.presentFragment(ob2Var);
                            break;
                        case 18:
                            ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                            ob2Var2.u0 = true;
                            bb2Var3.presentFragment(ob2Var2);
                            break;
                        case 19:
                            long j5 = bb2Var3.A0;
                            ec2 ec2Var = new ec2(null);
                            ec2Var.w = new ArrayList();
                            ec2Var.S = false;
                            ec2Var.T = false;
                            ec2Var.I = j5;
                            bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                            ec2Var.f = O02;
                            ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                            ec2Var.h = bb2Var3.C0;
                            bb2Var3.presentFragment(ec2Var);
                            break;
                        case 20:
                            nt8 nt8Var = new nt8(bb2Var3.A0);
                            nt8Var.s = new ta2(bb2Var3, b42);
                            bb2Var3.presentFragment(nt8Var);
                            break;
                        case 21:
                            bb2Var3.n0();
                            break;
                        case 22:
                            yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                            yi5Var.c = bb2Var3.Q0;
                            yi5Var.p0 = bb2Var3;
                            bb2Var3.presentFragment(yi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bb2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                            vh2 vh2Var3 = new vh2(bundle4);
                            vh2Var3.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var3);
                            break;
                        case 24:
                            sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                            dxb dxbVar7 = bb2Var3.C0;
                            sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                            bb2Var3.presentFragment(sr6Var);
                            break;
                        default:
                            if (!qe2.V(bb2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bb2Var3.A0);
                                af2 af2Var = new af2(bundle5);
                                dxb dxbVar8 = bb2Var3.C0;
                                af2Var.b = dxbVar8;
                                if (dxbVar8 != null) {
                                    if (af2Var.a == null) {
                                        af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                    }
                                    af2Var.d = new ArrayList();
                                    yyb yybVar = dxbVar8.available_reactions;
                                    if (yybVar instanceof zyb) {
                                        af2Var.w = (byte) 0;
                                    } else if (yybVar instanceof azb) {
                                        af2Var.w = (byte) 2;
                                    } else if (yybVar instanceof bzb) {
                                        bzb bzbVar = (bzb) yybVar;
                                        while (r9 < bzbVar.reactions.size()) {
                                            if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        af2Var.w = (byte) 1;
                                    }
                                }
                                bb2Var3.presentFragment(af2Var);
                                break;
                            } else {
                                bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                break;
                            }
                    }
                }
            });
            if (qe2.R(bb2Var.B0)) {
            }
            bb2Var.W.addView(bb2Var.T, euh.o(-1, i2));
            pieVar = bb2Var.j0;
            if (pieVar != null) {
            }
            if (!bb2Var.N0) {
                bb2Var.W.addView(bb2Var.c0, euh.o(-1, i2));
            }
            if (!bb2Var.N0) {
            }
            bb2Var.W.addView(bb2Var.b0, euh.o(-1, i2));
            bb2Var.W.addView(bb2Var.Y, euh.o(-1, i2));
            pieVar2 = bb2Var.Z;
            if (pieVar2 != null) {
                bb2Var.W.addView(pieVar2, euh.o(-1, i2));
            }
            if (bb2Var.N0) {
            }
            if (bb2Var.N0) {
            }
            i6 = -1;
            bb2Var.W.addView(bb2Var.c0, euh.o(-1, i2));
            pieVar3 = bb2Var.f0;
            if (pieVar3 != null) {
            }
            pieVar4 = bb2Var.d0;
            if (pieVar4 != null) {
            }
            pieVar5 = bb2Var.e0;
            if (pieVar5 != null) {
            }
            if (bb2Var.e0 != null) {
                bb2Var.e0.setVisibility(0);
            }
            pieVar6 = bb2Var.d0;
            if (pieVar6 != null) {
            }
        }
        if (bb2Var.H0 != null) {
            pie pieVar28 = new pie(context2);
            bb2Var.p0 = pieVar28;
            qw9 L02 = yle.L0(false);
            int i12 = yle.c6;
            ane.Q(pieVar28, L02, wmeVar, ane.M(i12));
            bb2Var.p0.setPrioritizeTitleOverValue(true);
            bb2Var.W.addView(bb2Var.p0, euh.o(-1, i2));
            final byte b22 = 8;
            bb2Var.p0.setOnClickListener(new View.OnClickListener(bb2Var) { // from class: na2
                public final /* synthetic */ bb2 b;

                {
                    this.b = bb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b22;
                    au5 au5Var = null;
                    byte b42 = 4;
                    bb2 bb2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = y69.i(9, "chatMode");
                            i92.putLong("chat_id", bb2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                            bb2Var3.presentFragment(new yv1(i92));
                            break;
                        case 1:
                            xa2 xa2Var = bb2Var3.V0;
                            long j32 = bb2Var3.G0;
                            if (!bb2Var3.s.g()) {
                                k2d b222 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        dxb dxbVar42 = bb2Var3.C0;
                                        if (dxbVar42 != null) {
                                            TLRPC.Photo photo = dxbVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bb2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            vh2 vh2Var = new vh2(bundle);
                            vh2Var.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bb2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            vh2 vh2Var2 = new vh2(bundle2);
                            vh2Var2.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var2);
                            break;
                        case 4:
                            bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                            break;
                        case 5:
                            bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                            break;
                        case 6:
                            bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                            break;
                        case 7:
                            bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bb2Var3.G0);
                            bb2Var3.presentFragment(new ng1(bundle3));
                            break;
                        case 9:
                            bb2Var3.presentFragment(new dc(bb2Var3.G0));
                            break;
                        case 10:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bb2Var3.v0();
                            break;
                        case 13:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                            break;
                        case 14:
                            bb2Var3.q0();
                            break;
                        case 15:
                            bb2 bb2Var4 = this.b;
                            qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(bb2Var3)) {
                                lk6 lk6Var = new lk6(4);
                                lk6Var.p0 = -bb2Var3.A0;
                                dxb dxbVar5 = bb2Var3.C0;
                                if (dxbVar5 != null) {
                                    qwb qwbVar = dxbVar5.location;
                                    if (qwbVar instanceof rwb) {
                                        lk6Var.L0 = (rwb) qwbVar;
                                    }
                                }
                                lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                bb2Var3.presentFragment(lk6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = bb2Var3.A0;
                            pie pieVar72 = bb2Var3.L;
                            ob2 ob2Var = new ob2(j42, pieVar72 != null && pieVar72.getVisibility() == 0);
                            dxb dxbVar6 = bb2Var3.C0;
                            ob2Var.c0 = dxbVar6;
                            if (dxbVar6 != null) {
                                o2c o2cVar = dxbVar6.exported_invite;
                                if (o2cVar != null) {
                                    ob2Var.p0 = o2cVar;
                                } else {
                                    ob2Var.l0(false);
                                }
                            }
                            bb2Var3.presentFragment(ob2Var);
                            break;
                        case 18:
                            ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                            ob2Var2.u0 = true;
                            bb2Var3.presentFragment(ob2Var2);
                            break;
                        case 19:
                            long j5 = bb2Var3.A0;
                            ec2 ec2Var = new ec2(null);
                            ec2Var.w = new ArrayList();
                            ec2Var.S = false;
                            ec2Var.T = false;
                            ec2Var.I = j5;
                            bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                            ec2Var.f = O02;
                            ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                            ec2Var.h = bb2Var3.C0;
                            bb2Var3.presentFragment(ec2Var);
                            break;
                        case 20:
                            nt8 nt8Var = new nt8(bb2Var3.A0);
                            nt8Var.s = new ta2(bb2Var3, b42);
                            bb2Var3.presentFragment(nt8Var);
                            break;
                        case 21:
                            bb2Var3.n0();
                            break;
                        case 22:
                            yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                            yi5Var.c = bb2Var3.Q0;
                            yi5Var.p0 = bb2Var3;
                            bb2Var3.presentFragment(yi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bb2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                            vh2 vh2Var3 = new vh2(bundle4);
                            vh2Var3.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var3);
                            break;
                        case 24:
                            sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                            dxb dxbVar7 = bb2Var3.C0;
                            sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                            bb2Var3.presentFragment(sr6Var);
                            break;
                        default:
                            if (!qe2.V(bb2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bb2Var3.A0);
                                af2 af2Var = new af2(bundle5);
                                dxb dxbVar8 = bb2Var3.C0;
                                af2Var.b = dxbVar8;
                                if (dxbVar8 != null) {
                                    if (af2Var.a == null) {
                                        af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                    }
                                    af2Var.d = new ArrayList();
                                    yyb yybVar = dxbVar8.available_reactions;
                                    if (yybVar instanceof zyb) {
                                        af2Var.w = (byte) 0;
                                    } else if (yybVar instanceof azb) {
                                        af2Var.w = (byte) 2;
                                    } else if (yybVar instanceof bzb) {
                                        bzb bzbVar = (bzb) yybVar;
                                        while (r9 < bzbVar.reactions.size()) {
                                            if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        af2Var.w = (byte) 1;
                                    }
                                }
                                bb2Var3.presentFragment(af2Var);
                                break;
                            } else {
                                bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                break;
                            }
                    }
                }
            });
            bb2Var.E0();
            pie pieVar29 = new pie(context2);
            bb2Var.s0 = pieVar29;
            ane.Q(pieVar29, yle.L0(false), wmeVar, ane.M(i12));
            bb2Var.s0.s(j0(fj6.L0(2131754331)), "", R.drawable.msg_shareout, true);
            bb2Var.W.addView(bb2Var.s0, euh.o(-1, i2));
            final byte b23 = 9;
            bb2Var.s0.setOnClickListener(new View.OnClickListener(bb2Var) { // from class: na2
                public final /* synthetic */ bb2 b;

                {
                    this.b = bb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b23;
                    au5 au5Var = null;
                    byte b42 = 4;
                    bb2 bb2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = y69.i(9, "chatMode");
                            i92.putLong("chat_id", bb2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                            bb2Var3.presentFragment(new yv1(i92));
                            break;
                        case 1:
                            xa2 xa2Var = bb2Var3.V0;
                            long j32 = bb2Var3.G0;
                            if (!bb2Var3.s.g()) {
                                k2d b222 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        dxb dxbVar42 = bb2Var3.C0;
                                        if (dxbVar42 != null) {
                                            TLRPC.Photo photo = dxbVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bb2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            vh2 vh2Var = new vh2(bundle);
                            vh2Var.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bb2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            vh2 vh2Var2 = new vh2(bundle2);
                            vh2Var2.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var2);
                            break;
                        case 4:
                            bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                            break;
                        case 5:
                            bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                            break;
                        case 6:
                            bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                            break;
                        case 7:
                            bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bb2Var3.G0);
                            bb2Var3.presentFragment(new ng1(bundle3));
                            break;
                        case 9:
                            bb2Var3.presentFragment(new dc(bb2Var3.G0));
                            break;
                        case 10:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bb2Var3.v0();
                            break;
                        case 13:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                            break;
                        case 14:
                            bb2Var3.q0();
                            break;
                        case 15:
                            bb2 bb2Var4 = this.b;
                            qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(bb2Var3)) {
                                lk6 lk6Var = new lk6(4);
                                lk6Var.p0 = -bb2Var3.A0;
                                dxb dxbVar5 = bb2Var3.C0;
                                if (dxbVar5 != null) {
                                    qwb qwbVar = dxbVar5.location;
                                    if (qwbVar instanceof rwb) {
                                        lk6Var.L0 = (rwb) qwbVar;
                                    }
                                }
                                lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                bb2Var3.presentFragment(lk6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = bb2Var3.A0;
                            pie pieVar72 = bb2Var3.L;
                            ob2 ob2Var = new ob2(j42, pieVar72 != null && pieVar72.getVisibility() == 0);
                            dxb dxbVar6 = bb2Var3.C0;
                            ob2Var.c0 = dxbVar6;
                            if (dxbVar6 != null) {
                                o2c o2cVar = dxbVar6.exported_invite;
                                if (o2cVar != null) {
                                    ob2Var.p0 = o2cVar;
                                } else {
                                    ob2Var.l0(false);
                                }
                            }
                            bb2Var3.presentFragment(ob2Var);
                            break;
                        case 18:
                            ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                            ob2Var2.u0 = true;
                            bb2Var3.presentFragment(ob2Var2);
                            break;
                        case 19:
                            long j5 = bb2Var3.A0;
                            ec2 ec2Var = new ec2(null);
                            ec2Var.w = new ArrayList();
                            ec2Var.S = false;
                            ec2Var.T = false;
                            ec2Var.I = j5;
                            bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                            ec2Var.f = O02;
                            ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                            ec2Var.h = bb2Var3.C0;
                            bb2Var3.presentFragment(ec2Var);
                            break;
                        case 20:
                            nt8 nt8Var = new nt8(bb2Var3.A0);
                            nt8Var.s = new ta2(bb2Var3, b42);
                            bb2Var3.presentFragment(nt8Var);
                            break;
                        case 21:
                            bb2Var3.n0();
                            break;
                        case 22:
                            yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                            yi5Var.c = bb2Var3.Q0;
                            yi5Var.p0 = bb2Var3;
                            bb2Var3.presentFragment(yi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bb2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                            vh2 vh2Var3 = new vh2(bundle4);
                            vh2Var3.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var3);
                            break;
                        case 24:
                            sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                            dxb dxbVar7 = bb2Var3.C0;
                            sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                            bb2Var3.presentFragment(sr6Var);
                            break;
                        default:
                            if (!qe2.V(bb2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bb2Var3.A0);
                                af2 af2Var = new af2(bundle5);
                                dxb dxbVar8 = bb2Var3.C0;
                                af2Var.b = dxbVar8;
                                if (dxbVar8 != null) {
                                    if (af2Var.a == null) {
                                        af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                    }
                                    af2Var.d = new ArrayList();
                                    yyb yybVar = dxbVar8.available_reactions;
                                    if (yybVar instanceof zyb) {
                                        af2Var.w = (byte) 0;
                                    } else if (yybVar instanceof azb) {
                                        af2Var.w = (byte) 2;
                                    } else if (yybVar instanceof bzb) {
                                        bzb bzbVar = (bzb) yybVar;
                                        while (r9 < bzbVar.reactions.size()) {
                                            if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        af2Var.w = (byte) 1;
                                    }
                                }
                                bb2Var3.presentFragment(af2Var);
                                break;
                            } else {
                                bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                break;
                            }
                    }
                }
            });
            bb2Var.s0.h(45, bb2Var.I0 == null, false);
            l2d l2dVar = bb2Var.I0;
            if (l2dVar != null) {
                pie pieVar30 = bb2Var.s0;
                if (l2dVar.starref_program == null) {
                    format = fj6.L0(2131754330);
                    z2 = false;
                } else {
                    z2 = false;
                    format = String.format(Locale.US, "%.1f%%", Float.valueOf(r0.commission_permille / 10.0f));
                }
                pieVar30.w(format, z2);
            }
            if (!bb2Var.getMessagesController().r4.T2.f()) {
                bb2Var.s0.setVisibility(8);
            }
            pie pieVar31 = new pie(context2);
            bb2Var.t0 = pieVar31;
            ane.Q(pieVar31, yle.L0(false), wmeVar, ane.M(i12));
            bb2Var.t0.o(R.drawable.msg_log, fj6.L0(2131753047), true);
            bb2Var.W.addView(bb2Var.t0, euh.o(-1, i2));
            final byte b24 = 10;
            bb2Var.t0.setOnClickListener(new View.OnClickListener(bb2Var) { // from class: na2
                public final /* synthetic */ bb2 b;

                {
                    this.b = bb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b24;
                    au5 au5Var = null;
                    byte b42 = 4;
                    bb2 bb2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = y69.i(9, "chatMode");
                            i92.putLong("chat_id", bb2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                            bb2Var3.presentFragment(new yv1(i92));
                            break;
                        case 1:
                            xa2 xa2Var = bb2Var3.V0;
                            long j32 = bb2Var3.G0;
                            if (!bb2Var3.s.g()) {
                                k2d b222 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        dxb dxbVar42 = bb2Var3.C0;
                                        if (dxbVar42 != null) {
                                            TLRPC.Photo photo = dxbVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bb2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            vh2 vh2Var = new vh2(bundle);
                            vh2Var.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bb2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            vh2 vh2Var2 = new vh2(bundle2);
                            vh2Var2.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var2);
                            break;
                        case 4:
                            bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                            break;
                        case 5:
                            bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                            break;
                        case 6:
                            bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                            break;
                        case 7:
                            bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bb2Var3.G0);
                            bb2Var3.presentFragment(new ng1(bundle3));
                            break;
                        case 9:
                            bb2Var3.presentFragment(new dc(bb2Var3.G0));
                            break;
                        case 10:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bb2Var3.v0();
                            break;
                        case 13:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                            break;
                        case 14:
                            bb2Var3.q0();
                            break;
                        case 15:
                            bb2 bb2Var4 = this.b;
                            qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(bb2Var3)) {
                                lk6 lk6Var = new lk6(4);
                                lk6Var.p0 = -bb2Var3.A0;
                                dxb dxbVar5 = bb2Var3.C0;
                                if (dxbVar5 != null) {
                                    qwb qwbVar = dxbVar5.location;
                                    if (qwbVar instanceof rwb) {
                                        lk6Var.L0 = (rwb) qwbVar;
                                    }
                                }
                                lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                bb2Var3.presentFragment(lk6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = bb2Var3.A0;
                            pie pieVar72 = bb2Var3.L;
                            ob2 ob2Var = new ob2(j42, pieVar72 != null && pieVar72.getVisibility() == 0);
                            dxb dxbVar6 = bb2Var3.C0;
                            ob2Var.c0 = dxbVar6;
                            if (dxbVar6 != null) {
                                o2c o2cVar = dxbVar6.exported_invite;
                                if (o2cVar != null) {
                                    ob2Var.p0 = o2cVar;
                                } else {
                                    ob2Var.l0(false);
                                }
                            }
                            bb2Var3.presentFragment(ob2Var);
                            break;
                        case 18:
                            ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                            ob2Var2.u0 = true;
                            bb2Var3.presentFragment(ob2Var2);
                            break;
                        case 19:
                            long j5 = bb2Var3.A0;
                            ec2 ec2Var = new ec2(null);
                            ec2Var.w = new ArrayList();
                            ec2Var.S = false;
                            ec2Var.T = false;
                            ec2Var.I = j5;
                            bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                            ec2Var.f = O02;
                            ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                            ec2Var.h = bb2Var3.C0;
                            bb2Var3.presentFragment(ec2Var);
                            break;
                        case 20:
                            nt8 nt8Var = new nt8(bb2Var3.A0);
                            nt8Var.s = new ta2(bb2Var3, b42);
                            bb2Var3.presentFragment(nt8Var);
                            break;
                        case 21:
                            bb2Var3.n0();
                            break;
                        case 22:
                            yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                            yi5Var.c = bb2Var3.Q0;
                            yi5Var.p0 = bb2Var3;
                            bb2Var3.presentFragment(yi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bb2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                            vh2 vh2Var3 = new vh2(bundle4);
                            vh2Var3.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var3);
                            break;
                        case 24:
                            sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                            dxb dxbVar7 = bb2Var3.C0;
                            sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                            bb2Var3.presentFragment(sr6Var);
                            break;
                        default:
                            if (!qe2.V(bb2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bb2Var3.A0);
                                af2 af2Var = new af2(bundle5);
                                dxb dxbVar8 = bb2Var3.C0;
                                af2Var.b = dxbVar8;
                                if (dxbVar8 != null) {
                                    if (af2Var.a == null) {
                                        af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                    }
                                    af2Var.d = new ArrayList();
                                    yyb yybVar = dxbVar8.available_reactions;
                                    if (yybVar instanceof zyb) {
                                        af2Var.w = (byte) 0;
                                    } else if (yybVar instanceof azb) {
                                        af2Var.w = (byte) 2;
                                    } else if (yybVar instanceof bzb) {
                                        bzb bzbVar = (bzb) yybVar;
                                        while (r9 < bzbVar.reactions.size()) {
                                            if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        af2Var.w = (byte) 1;
                                    }
                                }
                                bb2Var3.presentFragment(af2Var);
                                break;
                            } else {
                                bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                break;
                            }
                    }
                }
            });
            pie pieVar32 = new pie(context2);
            bb2Var.u0 = pieVar32;
            ane.Q(pieVar32, yle.L0(false), wmeVar, ane.M(i12));
            bb2Var.u0.o(R.drawable.msg_media, fj6.L0(2131753048), true);
            bb2Var.W.addView(bb2Var.u0, euh.o(-1, i2));
            final byte b25 = 11;
            bb2Var.u0.setOnClickListener(new View.OnClickListener(bb2Var) { // from class: na2
                public final /* synthetic */ bb2 b;

                {
                    this.b = bb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b25;
                    au5 au5Var = null;
                    byte b42 = 4;
                    bb2 bb2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = y69.i(9, "chatMode");
                            i92.putLong("chat_id", bb2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                            bb2Var3.presentFragment(new yv1(i92));
                            break;
                        case 1:
                            xa2 xa2Var = bb2Var3.V0;
                            long j32 = bb2Var3.G0;
                            if (!bb2Var3.s.g()) {
                                k2d b222 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        dxb dxbVar42 = bb2Var3.C0;
                                        if (dxbVar42 != null) {
                                            TLRPC.Photo photo = dxbVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bb2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            vh2 vh2Var = new vh2(bundle);
                            vh2Var.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bb2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            vh2 vh2Var2 = new vh2(bundle2);
                            vh2Var2.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var2);
                            break;
                        case 4:
                            bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                            break;
                        case 5:
                            bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                            break;
                        case 6:
                            bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                            break;
                        case 7:
                            bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bb2Var3.G0);
                            bb2Var3.presentFragment(new ng1(bundle3));
                            break;
                        case 9:
                            bb2Var3.presentFragment(new dc(bb2Var3.G0));
                            break;
                        case 10:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bb2Var3.v0();
                            break;
                        case 13:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                            break;
                        case 14:
                            bb2Var3.q0();
                            break;
                        case 15:
                            bb2 bb2Var4 = this.b;
                            qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(bb2Var3)) {
                                lk6 lk6Var = new lk6(4);
                                lk6Var.p0 = -bb2Var3.A0;
                                dxb dxbVar5 = bb2Var3.C0;
                                if (dxbVar5 != null) {
                                    qwb qwbVar = dxbVar5.location;
                                    if (qwbVar instanceof rwb) {
                                        lk6Var.L0 = (rwb) qwbVar;
                                    }
                                }
                                lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                bb2Var3.presentFragment(lk6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = bb2Var3.A0;
                            pie pieVar72 = bb2Var3.L;
                            ob2 ob2Var = new ob2(j42, pieVar72 != null && pieVar72.getVisibility() == 0);
                            dxb dxbVar6 = bb2Var3.C0;
                            ob2Var.c0 = dxbVar6;
                            if (dxbVar6 != null) {
                                o2c o2cVar = dxbVar6.exported_invite;
                                if (o2cVar != null) {
                                    ob2Var.p0 = o2cVar;
                                } else {
                                    ob2Var.l0(false);
                                }
                            }
                            bb2Var3.presentFragment(ob2Var);
                            break;
                        case 18:
                            ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                            ob2Var2.u0 = true;
                            bb2Var3.presentFragment(ob2Var2);
                            break;
                        case 19:
                            long j5 = bb2Var3.A0;
                            ec2 ec2Var = new ec2(null);
                            ec2Var.w = new ArrayList();
                            ec2Var.S = false;
                            ec2Var.T = false;
                            ec2Var.I = j5;
                            bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                            ec2Var.f = O02;
                            ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                            ec2Var.h = bb2Var3.C0;
                            bb2Var3.presentFragment(ec2Var);
                            break;
                        case 20:
                            nt8 nt8Var = new nt8(bb2Var3.A0);
                            nt8Var.s = new ta2(bb2Var3, b42);
                            bb2Var3.presentFragment(nt8Var);
                            break;
                        case 21:
                            bb2Var3.n0();
                            break;
                        case 22:
                            yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                            yi5Var.c = bb2Var3.Q0;
                            yi5Var.p0 = bb2Var3;
                            bb2Var3.presentFragment(yi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bb2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                            vh2 vh2Var3 = new vh2(bundle4);
                            vh2Var3.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var3);
                            break;
                        case 24:
                            sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                            dxb dxbVar7 = bb2Var3.C0;
                            sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                            bb2Var3.presentFragment(sr6Var);
                            break;
                        default:
                            if (!qe2.V(bb2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bb2Var3.A0);
                                af2 af2Var = new af2(bundle5);
                                dxb dxbVar8 = bb2Var3.C0;
                                af2Var.b = dxbVar8;
                                if (dxbVar8 != null) {
                                    if (af2Var.a == null) {
                                        af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                    }
                                    af2Var.d = new ArrayList();
                                    yyb yybVar = dxbVar8.available_reactions;
                                    if (yybVar instanceof zyb) {
                                        af2Var.w = (byte) 0;
                                    } else if (yybVar instanceof azb) {
                                        af2Var.w = (byte) 2;
                                    } else if (yybVar instanceof bzb) {
                                        bzb bzbVar = (bzb) yybVar;
                                        while (r9 < bzbVar.reactions.size()) {
                                            if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        af2Var.w = (byte) 1;
                                    }
                                }
                                bb2Var3.presentFragment(af2Var);
                                break;
                            } else {
                                bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                break;
                            }
                    }
                }
            });
            pie pieVar33 = new pie(context2);
            bb2Var.v0 = pieVar33;
            ane.Q(pieVar33, yle.L0(false), wmeVar, ane.M(i12));
            bb2Var.v0.o(R.drawable.msg_bot, fj6.L0(2131753056), true);
            bb2Var.W.addView(bb2Var.v0, euh.o(-1, i2));
            final byte b26 = 13;
            bb2Var.v0.setOnClickListener(new View.OnClickListener(bb2Var) { // from class: na2
                public final /* synthetic */ bb2 b;

                {
                    this.b = bb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b26;
                    au5 au5Var = null;
                    byte b42 = 4;
                    bb2 bb2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = y69.i(9, "chatMode");
                            i92.putLong("chat_id", bb2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                            bb2Var3.presentFragment(new yv1(i92));
                            break;
                        case 1:
                            xa2 xa2Var = bb2Var3.V0;
                            long j32 = bb2Var3.G0;
                            if (!bb2Var3.s.g()) {
                                k2d b222 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        dxb dxbVar42 = bb2Var3.C0;
                                        if (dxbVar42 != null) {
                                            TLRPC.Photo photo = dxbVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bb2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            vh2 vh2Var = new vh2(bundle);
                            vh2Var.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bb2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            vh2 vh2Var2 = new vh2(bundle2);
                            vh2Var2.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var2);
                            break;
                        case 4:
                            bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                            break;
                        case 5:
                            bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                            break;
                        case 6:
                            bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                            break;
                        case 7:
                            bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bb2Var3.G0);
                            bb2Var3.presentFragment(new ng1(bundle3));
                            break;
                        case 9:
                            bb2Var3.presentFragment(new dc(bb2Var3.G0));
                            break;
                        case 10:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bb2Var3.v0();
                            break;
                        case 13:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                            break;
                        case 14:
                            bb2Var3.q0();
                            break;
                        case 15:
                            bb2 bb2Var4 = this.b;
                            qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(bb2Var3)) {
                                lk6 lk6Var = new lk6(4);
                                lk6Var.p0 = -bb2Var3.A0;
                                dxb dxbVar5 = bb2Var3.C0;
                                if (dxbVar5 != null) {
                                    qwb qwbVar = dxbVar5.location;
                                    if (qwbVar instanceof rwb) {
                                        lk6Var.L0 = (rwb) qwbVar;
                                    }
                                }
                                lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                bb2Var3.presentFragment(lk6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = bb2Var3.A0;
                            pie pieVar72 = bb2Var3.L;
                            ob2 ob2Var = new ob2(j42, pieVar72 != null && pieVar72.getVisibility() == 0);
                            dxb dxbVar6 = bb2Var3.C0;
                            ob2Var.c0 = dxbVar6;
                            if (dxbVar6 != null) {
                                o2c o2cVar = dxbVar6.exported_invite;
                                if (o2cVar != null) {
                                    ob2Var.p0 = o2cVar;
                                } else {
                                    ob2Var.l0(false);
                                }
                            }
                            bb2Var3.presentFragment(ob2Var);
                            break;
                        case 18:
                            ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                            ob2Var2.u0 = true;
                            bb2Var3.presentFragment(ob2Var2);
                            break;
                        case 19:
                            long j5 = bb2Var3.A0;
                            ec2 ec2Var = new ec2(null);
                            ec2Var.w = new ArrayList();
                            ec2Var.S = false;
                            ec2Var.T = false;
                            ec2Var.I = j5;
                            bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                            ec2Var.f = O02;
                            ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                            ec2Var.h = bb2Var3.C0;
                            bb2Var3.presentFragment(ec2Var);
                            break;
                        case 20:
                            nt8 nt8Var = new nt8(bb2Var3.A0);
                            nt8Var.s = new ta2(bb2Var3, b42);
                            bb2Var3.presentFragment(nt8Var);
                            break;
                        case 21:
                            bb2Var3.n0();
                            break;
                        case 22:
                            yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                            yi5Var.c = bb2Var3.Q0;
                            yi5Var.p0 = bb2Var3;
                            bb2Var3.presentFragment(yi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bb2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                            vh2 vh2Var3 = new vh2(bundle4);
                            vh2Var3.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var3);
                            break;
                        case 24:
                            sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                            dxb dxbVar7 = bb2Var3.C0;
                            sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                            bb2Var3.presentFragment(sr6Var);
                            break;
                        default:
                            if (!qe2.V(bb2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bb2Var3.A0);
                                af2 af2Var = new af2(bundle5);
                                dxb dxbVar8 = bb2Var3.C0;
                                af2Var.b = dxbVar8;
                                if (dxbVar8 != null) {
                                    if (af2Var.a == null) {
                                        af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                    }
                                    af2Var.d = new ArrayList();
                                    yyb yybVar = dxbVar8.available_reactions;
                                    if (yybVar instanceof zyb) {
                                        af2Var.w = (byte) 0;
                                    } else if (yybVar instanceof azb) {
                                        af2Var.w = (byte) 2;
                                    } else if (yybVar instanceof bzb) {
                                        bzb bzbVar = (bzb) yybVar;
                                        while (r9 < bzbVar.reactions.size()) {
                                            if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        af2Var.w = (byte) 1;
                                    }
                                }
                                bb2Var3.presentFragment(af2Var);
                                break;
                            } else {
                                bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                break;
                            }
                    }
                }
            });
        }
        bxb bxbVar7 = bb2Var.B0;
        final byte b27 = 14;
        if (bxbVar7 != null) {
            if (!qe2.N(bxbVar7)) {
                bb2Var.W.setVisibility(8);
                bb2Var.K.setVisibility(8);
            }
            t1Var.addView(new tma(context2), euh.o(-1, i2));
        } else if (bb2Var.H0 != null) {
            bb2Var.w0 = new fje(12, bb2Var.resourceProvider, context2);
            String L03 = fj6.L0(2131752998);
            SpannableString valueOf = SpannableString.valueOf(L03);
            int indexOf = L03.indexOf("@BotFather");
            if (indexOf != -1) {
                valueOf.setSpan(new ab2((byte) 0), indexOf, indexOf + 10, 33);
            }
            bb2Var.w0.setText(valueOf);
            t1Var.addView(bb2Var.w0, euh.o(-1, i2));
            pie pieVar34 = new pie(context2);
            bb2Var.y0 = pieVar34;
            qw9 L04 = yle.L0(true);
            wme M = ane.M(i);
            int i13 = yle.c6;
            ane.Q(pieVar34, L04, M, ane.M(i13));
            bb2Var.y0.o(R.drawable.menu_factcheck, fj6.L0(2131752872), false);
            pie pieVar35 = bb2Var.y0;
            int i14 = yle.k6;
            pieVar35.g(i14, i14);
            t1Var.addView(bb2Var.y0, euh.o(-1, i2));
            bb2Var.y0.setOnClickListener(new View.OnClickListener(bb2Var) { // from class: na2
                public final /* synthetic */ bb2 b;

                {
                    this.b = bb2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b27;
                    au5 au5Var = null;
                    byte b42 = 4;
                    bb2 bb2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = y69.i(9, "chatMode");
                            i92.putLong("chat_id", bb2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                            bb2Var3.presentFragment(new yv1(i92));
                            break;
                        case 1:
                            xa2 xa2Var = bb2Var3.V0;
                            long j32 = bb2Var3.G0;
                            if (!bb2Var3.s.g()) {
                                k2d b222 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        dxb dxbVar42 = bb2Var3.C0;
                                        if (dxbVar42 != null) {
                                            TLRPC.Photo photo = dxbVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bb2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            vh2 vh2Var = new vh2(bundle);
                            vh2Var.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bb2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            vh2 vh2Var2 = new vh2(bundle2);
                            vh2Var2.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var2);
                            break;
                        case 4:
                            bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                            break;
                        case 5:
                            bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                            break;
                        case 6:
                            bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                            break;
                        case 7:
                            bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bb2Var3.G0);
                            bb2Var3.presentFragment(new ng1(bundle3));
                            break;
                        case 9:
                            bb2Var3.presentFragment(new dc(bb2Var3.G0));
                            break;
                        case 10:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bb2Var3.v0();
                            break;
                        case 13:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                            break;
                        case 14:
                            bb2Var3.q0();
                            break;
                        case 15:
                            bb2 bb2Var4 = this.b;
                            qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(bb2Var3)) {
                                lk6 lk6Var = new lk6(4);
                                lk6Var.p0 = -bb2Var3.A0;
                                dxb dxbVar5 = bb2Var3.C0;
                                if (dxbVar5 != null) {
                                    qwb qwbVar = dxbVar5.location;
                                    if (qwbVar instanceof rwb) {
                                        lk6Var.L0 = (rwb) qwbVar;
                                    }
                                }
                                lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                bb2Var3.presentFragment(lk6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = bb2Var3.A0;
                            pie pieVar72 = bb2Var3.L;
                            ob2 ob2Var = new ob2(j42, pieVar72 != null && pieVar72.getVisibility() == 0);
                            dxb dxbVar6 = bb2Var3.C0;
                            ob2Var.c0 = dxbVar6;
                            if (dxbVar6 != null) {
                                o2c o2cVar = dxbVar6.exported_invite;
                                if (o2cVar != null) {
                                    ob2Var.p0 = o2cVar;
                                } else {
                                    ob2Var.l0(false);
                                }
                            }
                            bb2Var3.presentFragment(ob2Var);
                            break;
                        case 18:
                            ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                            ob2Var2.u0 = true;
                            bb2Var3.presentFragment(ob2Var2);
                            break;
                        case 19:
                            long j5 = bb2Var3.A0;
                            ec2 ec2Var = new ec2(null);
                            ec2Var.w = new ArrayList();
                            ec2Var.S = false;
                            ec2Var.T = false;
                            ec2Var.I = j5;
                            bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j5));
                            ec2Var.f = O02;
                            ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                            ec2Var.h = bb2Var3.C0;
                            bb2Var3.presentFragment(ec2Var);
                            break;
                        case 20:
                            nt8 nt8Var = new nt8(bb2Var3.A0);
                            nt8Var.s = new ta2(bb2Var3, b42);
                            bb2Var3.presentFragment(nt8Var);
                            break;
                        case 21:
                            bb2Var3.n0();
                            break;
                        case 22:
                            yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                            yi5Var.c = bb2Var3.Q0;
                            yi5Var.p0 = bb2Var3;
                            bb2Var3.presentFragment(yi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bb2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                            vh2 vh2Var3 = new vh2(bundle4);
                            vh2Var3.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var3);
                            break;
                        case 24:
                            sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                            dxb dxbVar7 = bb2Var3.C0;
                            sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                            bb2Var3.presentFragment(sr6Var);
                            break;
                        default:
                            if (!qe2.V(bb2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bb2Var3.A0);
                                af2 af2Var = new af2(bundle5);
                                dxb dxbVar8 = bb2Var3.C0;
                                af2Var.b = dxbVar8;
                                if (dxbVar8 != null) {
                                    if (af2Var.a == null) {
                                        af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                    }
                                    af2Var.d = new ArrayList();
                                    yyb yybVar = dxbVar8.available_reactions;
                                    if (yybVar instanceof zyb) {
                                        af2Var.w = (byte) 0;
                                    } else if (yybVar instanceof azb) {
                                        af2Var.w = (byte) 2;
                                    } else if (yybVar instanceof bzb) {
                                        bzb bzbVar = (bzb) yybVar;
                                        while (r9 < bzbVar.reactions.size()) {
                                            if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        af2Var.w = (byte) 1;
                                    }
                                }
                                bb2Var3.presentFragment(af2Var);
                                break;
                            } else {
                                bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                break;
                            }
                    }
                }
            });
            fje fjeVar2 = new fje(12, bb2Var.resourceProvider, context2);
            bb2Var.x0 = fjeVar2;
            fjeVar2.setFixedSize(12);
            t1Var.addView(bb2Var.x0, euh.o(-1, i2));
            pie pieVar36 = bb2Var.y0;
            l2d l2dVar2 = bb2Var.I0;
            pieVar36.setVisibility((l2dVar2 == null || (wsbVar2 = l2dVar2.bot_info) == null || wsbVar2.verifier_settings == null) ? 8 : 0);
            fje fjeVar3 = bb2Var.x0;
            l2d l2dVar3 = bb2Var.I0;
            fjeVar3.setVisibility((l2dVar3 == null || (wsbVar = l2dVar3.bot_info) == null || wsbVar.verifier_settings == null) ? 8 : 0);
            k2d k2dVar2 = bb2Var.H0;
            if (k2dVar2.bot && k2dVar2.bot_can_edit) {
                LinearLayout linearLayout7 = new LinearLayout(context2);
                bb2Var.X = linearLayout7;
                linearLayout7.setOrientation(1);
                t1Var.addView(bb2Var.X, euh.o(-1, i2));
                bm5 bm5Var = new bm5(context2);
                bm5Var.setText(fj6.L0(2131753067));
                bb2Var.X.addView(bm5Var, euh.o(-1, i2));
                pie pieVar37 = new pie(context2);
                bb2Var.q0 = pieVar37;
                ane.Q(pieVar37, yle.L0(false), wmeVar, ane.M(i13));
                bb2Var.q0.setPrioritizeTitleOverValue(true);
                bb2Var.X.addView(bb2Var.q0, euh.o(-1, i2));
                final bv0 g = bv0.g(bb2Var.currentAccount);
                final byte b28 = 0;
                bb2Var.q0.setOnClickListener(new View.OnClickListener(bb2Var) { // from class: pa2
                    public final /* synthetic */ bb2 b;

                    {
                        this.b = bb2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b29 = b28;
                        bv0 bv0Var = g;
                        bb2 bb2Var3 = this.b;
                        switch (b29) {
                            case 0:
                                long j5 = bb2Var3.G0;
                                if (bv0Var.h(j5, false) != null) {
                                    bb2Var3.presentFragment(new ru0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = bb2Var3.G0;
                                if (bv0Var.h(j6, false) != null) {
                                    bb2Var3.presentFragment(new ru0(0, j6));
                                    break;
                                }
                                break;
                        }
                    }
                });
                if (g.m(j3)) {
                    long i15 = g.i(j3);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i15 > 0) {
                        double d = i15 / 1.0E9d;
                        if (d > 1000.0d) {
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) nm.p0((int) d, 0));
                        } else {
                            DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                            decimalFormatSymbols.setDecimalSeparator('.');
                            i4 = i13;
                            DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                            decimalFormat.setMinimumFractionDigits(2);
                            decimalFormat.setMaximumFractionDigits(3);
                            decimalFormat.setGroupingUsed(false);
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) decimalFormat.format(d));
                            bb2Var.q0.s(fj6.L0(2131753065), spannableStringBuilder, R.drawable.outline_gram_24, true);
                        }
                    }
                    i4 = i13;
                    bb2Var.q0.s(fj6.L0(2131753065), spannableStringBuilder, R.drawable.outline_gram_24, true);
                } else {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
                    spannableStringBuilder2.setSpan(new xh6(nm.M(30.0f), bb2Var.q0.c), 0, spannableStringBuilder2.length(), 33);
                    bb2Var.q0.s(fj6.L0(2131753065), spannableStringBuilder2, R.drawable.outline_gram_24, false);
                    i4 = i13;
                }
                bb2Var.q0.setVisibility(g.b(j3) ? 0 : 8);
                pie pieVar38 = new pie(context2);
                bb2Var.r0 = pieVar38;
                ane.Q(pieVar38, yle.L0(false), null, ane.M(i4));
                final byte b29 = 1;
                bb2Var.r0.setPrioritizeTitleOverValue(true);
                bb2Var.X.addView(bb2Var.r0, euh.o(-1, -2));
                bb2Var.r0.setOnClickListener(new View.OnClickListener(bb2Var) { // from class: pa2
                    public final /* synthetic */ bb2 b;

                    {
                        this.b = bb2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b292 = b29;
                        bv0 bv0Var = g;
                        bb2 bb2Var3 = this.b;
                        switch (b292) {
                            case 0:
                                long j5 = bb2Var3.G0;
                                if (bv0Var.h(j5, false) != null) {
                                    bb2Var3.presentFragment(new ru0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = bb2Var3.G0;
                                if (bv0Var.h(j6, false) != null) {
                                    bb2Var3.presentFragment(new ru0(0, j6));
                                    break;
                                }
                                break;
                        }
                    }
                });
                if (g.h(j3, false) != null) {
                    pie pieVar39 = bb2Var.r0;
                    String L05 = fj6.L0(2131753066);
                    if (g.c(j3).amount <= 0) {
                        z = false;
                    } else {
                        z = false;
                        charSequence = l9b.j1(false, TextUtils.concat("XTR", l9b.Q0(g.c(j3), 0.85f, ' ')), 0.85f, null);
                    }
                    pieVar39.s(L05, charSequence, R.drawable.menu_premium_main, z);
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x");
                    spannableStringBuilder3.setSpan(new xh6(nm.M(30.0f), bb2Var.r0.c), 0, spannableStringBuilder3.length(), 33);
                    bb2Var.r0.s(fj6.L0(2131753066), spannableStringBuilder3, R.drawable.menu_premium_main, false);
                }
                bb2Var.r0.setVisibility(g.a(j3) ? 0 : 8);
                fje fjeVar4 = new fje(12, bb2Var.getResourceProvider(), context2);
                fjeVar4.setFixedSize(12);
                num2 = num;
                fjeVar4.setTag(R.id.fit_width_tag, num2);
                t1Var.addView(fjeVar4, euh.o(-1, 12));
                bb2Var.X.setVisibility((bb2Var.r0.getVisibility() == 0 || bb2Var.q0.getVisibility() == 0) ? 0 : 8);
                bxbVar = bb2Var.B0;
                if ((bxbVar == null && bxbVar.creator) || ((k2dVar = bb2Var.H0) != null && k2dVar.bot && k2dVar.bot_can_edit)) {
                    if (bxbVar != null) {
                        j = bxbVar.linked_community_id;
                        j2 = -bxbVar.id;
                    } else {
                        k2d k2dVar3 = bb2Var.H0;
                        j = k2dVar3.linked_community_id;
                        j2 = k2dVar3.id;
                    }
                    final long j5 = j2;
                    final long j6 = j;
                    final boolean z11 = bb2Var.H0 != null;
                    if (j6 != 0) {
                        wp2 wp2Var = new wp2(context2, bb2Var.resourceProvider);
                        bb2Var.l0 = wp2Var;
                        wp2Var.a(bb2Var.currentAccount, bb2Var.getMessagesController().O0(Long.valueOf(j6)));
                        wp2 wp2Var2 = bb2Var.l0;
                        final byte b30 = 0;
                        qw9 L06 = yle.L0(false);
                        int i16 = yle.c6;
                        ane.Q(wp2Var2, L06, null, ane.M(i16));
                        bb2Var.l0.setOnClickListener(new View.OnClickListener(bb2Var) { // from class: qa2
                            public final /* synthetic */ bb2 b;

                            {
                                this.b = bb2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (b30) {
                                    case 0:
                                        bb2 bb2Var3 = this.b;
                                        mk7 messagesController = bb2Var3.getMessagesController();
                                        long j7 = j6;
                                        if (!qe2.N(messagesController.O0(Long.valueOf(j7)))) {
                                            bb2Var3.showDialog(new uq2(bb2Var3, j7, null, null));
                                            break;
                                        } else {
                                            bb2Var3.presentFragment(new up2(zt6.k(j7, "community_id")));
                                            break;
                                        }
                                    default:
                                        this.b.presentFragment(new np2(zt6.k(j6, "dialog_id")));
                                        break;
                                }
                            }
                        });
                        t1Var.addView(bb2Var.l0, euh.o(-1, -2));
                        pie pieVar40 = new pie(context2);
                        bb2Var.n0 = pieVar40;
                        pieVar40.o(R.drawable.outline_community_remove_24, fj6.L0(z11 ? 2131751807 : bb2Var.N0 ? 2131751806 : 2131751805), false);
                        pie pieVar41 = bb2Var.n0;
                        int i17 = yle.j7;
                        pieVar41.g(i17, i17);
                        ane.Q(bb2Var.n0, yle.L0(false), null, ane.M(i16));
                        bb2Var2 = bb2Var;
                        f = -2.0f;
                        bb2Var.n0.setOnClickListener(new View.OnClickListener() { // from class: ra2
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                String M0 = fj6.M0(2131751838, null);
                                bb2 bb2Var3 = bb2.this;
                                qk.s0(bb2Var3, M0, fj6.M0(z11 ? 2131751840 : bb2Var3.N0 ? 2131751839 : 2131751837, null), fj6.M0(2131745852, null), true, new x40(bb2Var3, j5, j6, (byte) 2));
                            }
                        });
                        t1Var.addView(bb2Var2.n0, euh.o(-1, -2));
                        fje fjeVar5 = new fje(12, bb2Var2.getResourceProvider(), context2);
                        bb2Var2.o0 = fjeVar5;
                        fjeVar5.setFixedSize(14);
                        bb2Var2.o0.setTag(R.id.fit_width_tag, num2);
                        t1Var.addView(bb2Var2.o0, euh.o(-1, 14));
                    } else {
                        bb2Var2 = bb2Var;
                        f = -2.0f;
                        pie pieVar42 = new pie(context2);
                        bb2Var2.k0 = pieVar42;
                        pieVar42.g(yle.p6, yle.o6);
                        ane.V(bb2Var2.k0.getTextView(), yle.Rl);
                        ane.Q(bb2Var2.k0, yle.L0(false), null, ane.M(yle.c6));
                        bb2Var2.k0.o(R.drawable.msg_groups, fj6.L0(z11 ? 2131751904 : bb2Var2.N0 ? 2131751902 : 2131751899), false);
                        final byte b31 = 1;
                        bb2Var2.k0.setOnClickListener(new View.OnClickListener(bb2Var2) { // from class: qa2
                            public final /* synthetic */ bb2 b;

                            {
                                this.b = bb2Var2;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (b31) {
                                    case 0:
                                        bb2 bb2Var3 = this.b;
                                        mk7 messagesController = bb2Var3.getMessagesController();
                                        long j7 = j5;
                                        if (!qe2.N(messagesController.O0(Long.valueOf(j7)))) {
                                            bb2Var3.showDialog(new uq2(bb2Var3, j7, null, null));
                                            break;
                                        } else {
                                            bb2Var3.presentFragment(new up2(zt6.k(j7, "community_id")));
                                            break;
                                        }
                                    default:
                                        this.b.presentFragment(new np2(zt6.k(j5, "dialog_id")));
                                        break;
                                }
                            }
                        });
                        fje fjeVar6 = new fje(12, bb2Var2.resourceProvider, context2);
                        bb2Var2.m0 = fjeVar6;
                        fjeVar6.setText(fj6.L0(z11 ? 2131751903 : bb2Var2.N0 ? 2131751901 : 2131751898));
                        t1Var.addView(bb2Var2.k0, euh.o(-1, -2));
                        t1Var.addView(bb2Var2.m0, euh.o(-1, -2));
                    }
                } else {
                    bb2Var2 = bb2Var;
                    f = -2.0f;
                }
                bxbVar2 = bb2Var2.B0;
                if (bxbVar2 != null && bxbVar2.creator) {
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    bb2Var2.h0 = frameLayout3;
                    t1Var.addView(frameLayout3, euh.o(-1, -2));
                    nke nkeVar = new nke(context2);
                    bb2Var2.i0 = nkeVar;
                    ane.X(nkeVar.getTextView(), yle.j7, null);
                    ane.Q(bb2Var2.i0, yle.L0(false), null, ane.M(yle.c6));
                    if (bb2Var2.H0 == null) {
                        bb2Var2.i0.b(fj6.L0(2131751489), false);
                    } else {
                        boolean z12 = bb2Var2.N0;
                        nke nkeVar2 = bb2Var2.i0;
                        if (z12) {
                            nkeVar2.b(fj6.L0(2131752355), false);
                        } else {
                            nkeVar2.b(fj6.L0(2131751495), false);
                        }
                    }
                    bb2Var2.h0.addView(bb2Var2.i0, euh.c(f, -1));
                    final byte b32 = 15;
                    bb2Var2.i0.setOnClickListener(new View.OnClickListener(bb2Var2) { // from class: na2
                        public final /* synthetic */ bb2 b;

                        {
                            this.b = bb2Var2;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b322 = b32;
                            au5 au5Var = null;
                            byte b42 = 4;
                            bb2 bb2Var3 = this.b;
                            switch (b322) {
                                case 0:
                                    Bundle i92 = y69.i(9, "chatMode");
                                    i92.putLong("chat_id", bb2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                                    bb2Var3.presentFragment(new yv1(i92));
                                    break;
                                case 1:
                                    xa2 xa2Var = bb2Var3.V0;
                                    long j32 = bb2Var3.G0;
                                    if (!bb2Var3.s.g()) {
                                        k2d b222 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b222 == null) {
                                            bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bb2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                dxb dxbVar42 = bb2Var3.C0;
                                                if (dxbVar42 != null) {
                                                    TLRPC.Photo photo = dxbVar42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bb2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", bb2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    vh2 vh2Var = new vh2(bundle);
                                    vh2Var.J0(bb2Var3.C0);
                                    bb2Var3.presentFragment(vh2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", bb2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    vh2 vh2Var2 = new vh2(bundle2);
                                    vh2Var2.J0(bb2Var3.C0);
                                    bb2Var3.presentFragment(vh2Var2);
                                    break;
                                case 4:
                                    bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                                    break;
                                case 5:
                                    bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                                    break;
                                case 6:
                                    bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                                    break;
                                case 7:
                                    bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", bb2Var3.G0);
                                    bb2Var3.presentFragment(new ng1(bundle3));
                                    break;
                                case 9:
                                    bb2Var3.presentFragment(new dc(bb2Var3.G0));
                                    break;
                                case 10:
                                    f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    bb2Var3.v0();
                                    break;
                                case 13:
                                    f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                                    break;
                                case 14:
                                    bb2Var3.q0();
                                    break;
                                case 15:
                                    bb2 bb2Var4 = this.b;
                                    qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (nm.L1(bb2Var3)) {
                                        lk6 lk6Var = new lk6(4);
                                        lk6Var.p0 = -bb2Var3.A0;
                                        dxb dxbVar5 = bb2Var3.C0;
                                        if (dxbVar5 != null) {
                                            qwb qwbVar = dxbVar5.location;
                                            if (qwbVar instanceof rwb) {
                                                lk6Var.L0 = (rwb) qwbVar;
                                            }
                                        }
                                        lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                        bb2Var3.presentFragment(lk6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = bb2Var3.A0;
                                    pie pieVar72 = bb2Var3.L;
                                    ob2 ob2Var = new ob2(j42, pieVar72 != null && pieVar72.getVisibility() == 0);
                                    dxb dxbVar6 = bb2Var3.C0;
                                    ob2Var.c0 = dxbVar6;
                                    if (dxbVar6 != null) {
                                        o2c o2cVar = dxbVar6.exported_invite;
                                        if (o2cVar != null) {
                                            ob2Var.p0 = o2cVar;
                                        } else {
                                            ob2Var.l0(false);
                                        }
                                    }
                                    bb2Var3.presentFragment(ob2Var);
                                    break;
                                case 18:
                                    ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                                    ob2Var2.u0 = true;
                                    bb2Var3.presentFragment(ob2Var2);
                                    break;
                                case 19:
                                    long j52 = bb2Var3.A0;
                                    ec2 ec2Var = new ec2(null);
                                    ec2Var.w = new ArrayList();
                                    ec2Var.S = false;
                                    ec2Var.T = false;
                                    ec2Var.I = j52;
                                    bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j52));
                                    ec2Var.f = O02;
                                    ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                                    ec2Var.h = bb2Var3.C0;
                                    bb2Var3.presentFragment(ec2Var);
                                    break;
                                case 20:
                                    nt8 nt8Var = new nt8(bb2Var3.A0);
                                    nt8Var.s = new ta2(bb2Var3, b42);
                                    bb2Var3.presentFragment(nt8Var);
                                    break;
                                case 21:
                                    bb2Var3.n0();
                                    break;
                                case 22:
                                    yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                                    yi5Var.c = bb2Var3.Q0;
                                    yi5Var.p0 = bb2Var3;
                                    bb2Var3.presentFragment(yi5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", bb2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                                    vh2 vh2Var3 = new vh2(bundle4);
                                    vh2Var3.J0(bb2Var3.C0);
                                    bb2Var3.presentFragment(vh2Var3);
                                    break;
                                case 24:
                                    sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                                    dxb dxbVar7 = bb2Var3.C0;
                                    sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                                    bb2Var3.presentFragment(sr6Var);
                                    break;
                                default:
                                    if (!qe2.V(bb2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", bb2Var3.A0);
                                        af2 af2Var = new af2(bundle5);
                                        dxb dxbVar8 = bb2Var3.C0;
                                        af2Var.b = dxbVar8;
                                        if (dxbVar8 != null) {
                                            if (af2Var.a == null) {
                                                af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                            }
                                            af2Var.d = new ArrayList();
                                            yyb yybVar = dxbVar8.available_reactions;
                                            if (yybVar instanceof zyb) {
                                                af2Var.w = (byte) 0;
                                            } else if (yybVar instanceof azb) {
                                                af2Var.w = (byte) 2;
                                            } else if (yybVar instanceof bzb) {
                                                bzb bzbVar = (bzb) yybVar;
                                                while (r9 < bzbVar.reactions.size()) {
                                                    if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                af2Var.w = (byte) 1;
                                            }
                                        }
                                        bb2Var3.presentFragment(af2Var);
                                        break;
                                    } else {
                                        bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    t1Var.addView(new tma(context2), euh.o(-1, -2));
                }
                UndoView undoView = new UndoView(context2);
                bb2Var2.c = undoView;
                zz0Var.addView(undoView, euh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
                ay3 ay3Var6 = bb2Var2.w;
                k2d k2dVar4 = bb2Var2.H0;
                ay3Var6.setText(oz3.l(k2dVar4 == null ? jx2.n(k2dVar4) : bb2Var2.B0.title, bb2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
                ay3 ay3Var7 = bb2Var2.w;
                ay3Var7.setSelection(ay3Var7.p());
                dxbVar = bb2Var2.C0;
                if (dxbVar == null) {
                    bb2Var2.I.setText(dxbVar.about);
                } else {
                    l2d l2dVar4 = bb2Var2.I0;
                    if (l2dVar4 != null) {
                        bb2Var2.I.setText(l2dVar4.about);
                    }
                }
                bb2Var2.x0();
                bb2Var2.C0(true, false);
                return bb2Var2.fragmentView;
            }
        }
        num2 = num;
        bxbVar = bb2Var.B0;
        if (bxbVar == null) {
        }
        bb2Var2 = bb2Var;
        f = -2.0f;
        bxbVar2 = bb2Var2.B0;
        if (bxbVar2 != null) {
            FrameLayout frameLayout32 = new FrameLayout(context2);
            bb2Var2.h0 = frameLayout32;
            t1Var.addView(frameLayout32, euh.o(-1, -2));
            nke nkeVar3 = new nke(context2);
            bb2Var2.i0 = nkeVar3;
            ane.X(nkeVar3.getTextView(), yle.j7, null);
            ane.Q(bb2Var2.i0, yle.L0(false), null, ane.M(yle.c6));
            if (bb2Var2.H0 == null) {
            }
            bb2Var2.h0.addView(bb2Var2.i0, euh.c(f, -1));
            final byte b322 = 15;
            bb2Var2.i0.setOnClickListener(new View.OnClickListener(bb2Var2) { // from class: na2
                public final /* synthetic */ bb2 b;

                {
                    this.b = bb2Var2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3222 = b322;
                    au5 au5Var = null;
                    byte b42 = 4;
                    bb2 bb2Var3 = this.b;
                    switch (b3222) {
                        case 0:
                            Bundle i92 = y69.i(9, "chatMode");
                            i92.putLong("chat_id", bb2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", bb2Var3.A0);
                            bb2Var3.presentFragment(new yv1(i92));
                            break;
                        case 1:
                            xa2 xa2Var = bb2Var3.V0;
                            long j32 = bb2Var3.G0;
                            if (!bb2Var3.s.g()) {
                                k2d b222 = j32 == 0 ? null : bb2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    bxb O0 = bb2Var3.getMessagesController().O0(Long.valueOf(bb2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        dxb dxbVar42 = bb2Var3.C0;
                                        if (dxbVar42 != null) {
                                            TLRPC.Photo photo = dxbVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                au5Var = au5.j(bb2Var3.C0.chat_photo.video_sizes.get(0), bb2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bb2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, xa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bb2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            vh2 vh2Var = new vh2(bundle);
                            vh2Var.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bb2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            vh2 vh2Var2 = new vh2(bundle2);
                            vh2Var2.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var2);
                            break;
                        case 4:
                            bb2Var3.presentFragment(new hw0(bb2Var3.A0));
                            break;
                        case 5:
                            bb2Var3.presentFragment(new bi1(-bb2Var3.A0));
                            break;
                        case 6:
                            bb2Var3.presentFragment(new kh1(bb2Var3.B0));
                            break;
                        case 7:
                            bb2Var3.presentFragment(sbb.m0(bb2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bb2Var3.G0);
                            bb2Var3.presentFragment(new ng1(bundle3));
                            break;
                        case 9:
                            bb2Var3.presentFragment(new dc(bb2Var3.G0));
                            break;
                        case 10:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bb2Var3.v0();
                            break;
                        case 13:
                            f21.u(view.getContext(), "https://t.me/BotFather?start=" + bb2.m0(bb2Var3.H0));
                            break;
                        case 14:
                            bb2Var3.q0();
                            break;
                        case 15:
                            bb2 bb2Var4 = this.b;
                            qk.r(bb2Var4, false, bb2Var4.B0, null, false, true, true, false, new ta2(bb2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(bb2Var3)) {
                                lk6 lk6Var = new lk6(4);
                                lk6Var.p0 = -bb2Var3.A0;
                                dxb dxbVar5 = bb2Var3.C0;
                                if (dxbVar5 != null) {
                                    qwb qwbVar = dxbVar5.location;
                                    if (qwbVar instanceof rwb) {
                                        lk6Var.L0 = (rwb) qwbVar;
                                    }
                                }
                                lk6Var.P0 = new ta2(bb2Var3, (byte) 7);
                                bb2Var3.presentFragment(lk6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = bb2Var3.A0;
                            pie pieVar72 = bb2Var3.L;
                            ob2 ob2Var = new ob2(j42, pieVar72 != null && pieVar72.getVisibility() == 0);
                            dxb dxbVar6 = bb2Var3.C0;
                            ob2Var.c0 = dxbVar6;
                            if (dxbVar6 != null) {
                                o2c o2cVar = dxbVar6.exported_invite;
                                if (o2cVar != null) {
                                    ob2Var.p0 = o2cVar;
                                } else {
                                    ob2Var.l0(false);
                                }
                            }
                            bb2Var3.presentFragment(ob2Var);
                            break;
                        case 18:
                            ob2 ob2Var2 = new ob2(bb2Var3.A0, false);
                            ob2Var2.u0 = true;
                            bb2Var3.presentFragment(ob2Var2);
                            break;
                        case 19:
                            long j52 = bb2Var3.A0;
                            ec2 ec2Var = new ec2(null);
                            ec2Var.w = new ArrayList();
                            ec2Var.S = false;
                            ec2Var.T = false;
                            ec2Var.I = j52;
                            bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(j52));
                            ec2Var.f = O02;
                            ec2Var.s = qe2.T(O02) && !ec2Var.f.megagroup;
                            ec2Var.h = bb2Var3.C0;
                            bb2Var3.presentFragment(ec2Var);
                            break;
                        case 20:
                            nt8 nt8Var = new nt8(bb2Var3.A0);
                            nt8Var.s = new ta2(bb2Var3, b42);
                            bb2Var3.presentFragment(nt8Var);
                            break;
                        case 21:
                            bb2Var3.n0();
                            break;
                        case 22:
                            yi5 yi5Var = new yi5(-bb2Var3.B0.id);
                            yi5Var.c = bb2Var3.Q0;
                            yi5Var.p0 = bb2Var3;
                            bb2Var3.presentFragment(yi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bb2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bb2Var3.N0 || bb2Var3.B0.gigagroup) || qe2.Y(bb2Var3.B0)) ? 3 : 0);
                            vh2 vh2Var3 = new vh2(bundle4);
                            vh2Var3.J0(bb2Var3.C0);
                            bb2Var3.presentFragment(vh2Var3);
                            break;
                        case 24:
                            sr6 sr6Var = new sr6(bb2Var3.A0, 0, 0L);
                            dxb dxbVar7 = bb2Var3.C0;
                            sr6Var.u0(dxbVar7, dxbVar7.exported_invite);
                            bb2Var3.presentFragment(sr6Var);
                            break;
                        default:
                            if (!qe2.V(bb2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bb2Var3.A0);
                                af2 af2Var = new af2(bundle5);
                                dxb dxbVar8 = bb2Var3.C0;
                                af2Var.b = dxbVar8;
                                if (dxbVar8 != null) {
                                    if (af2Var.a == null) {
                                        af2Var.a = af2Var.getMessagesController().O0(Long.valueOf(af2Var.c));
                                    }
                                    af2Var.d = new ArrayList();
                                    yyb yybVar = dxbVar8.available_reactions;
                                    if (yybVar instanceof zyb) {
                                        af2Var.w = (byte) 0;
                                    } else if (yybVar instanceof azb) {
                                        af2Var.w = (byte) 2;
                                    } else if (yybVar instanceof bzb) {
                                        bzb bzbVar = (bzb) yybVar;
                                        while (r9 < bzbVar.reactions.size()) {
                                            if (bzbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                af2Var.d.add(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        af2Var.w = (byte) 1;
                                    }
                                }
                                bb2Var3.presentFragment(af2Var);
                                break;
                            } else {
                                bb2Var3.presentFragment(new ma2(bb2Var3.A0, bb2Var3.C0));
                                break;
                            }
                    }
                }
            });
            t1Var.addView(new tma(context2), euh.o(-1, -2));
        }
        UndoView undoView2 = new UndoView(context2);
        bb2Var2.c = undoView2;
        zz0Var.addView(undoView2, euh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        ay3 ay3Var62 = bb2Var2.w;
        k2d k2dVar42 = bb2Var2.H0;
        ay3Var62.setText(oz3.l(k2dVar42 == null ? jx2.n(k2dVar42) : bb2Var2.B0.title, bb2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
        ay3 ay3Var72 = bb2Var2.w;
        ay3Var72.setSelection(ay3Var72.p());
        dxbVar = bb2Var2.C0;
        if (dxbVar == null) {
        }
        bb2Var2.x0();
        bb2Var2.C0(true, false);
        return bb2Var2.fragmentView;
    }

    @Override // pu5
    public final boolean d() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        if (java.lang.Math.max(r13 == null ? 0 : r13.participants_count, r12.B0.participants_count) >= getMessagesController().r4.G1.f()) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    @Override // ax7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        boolean z;
        pie pieVar;
        EditTextBoldCursor editTextBoldCursor;
        int i3 = ex7.V;
        boolean z2 = true;
        long j = this.G0;
        int i4 = 0;
        if (i == i3) {
            dxb dxbVar = (dxb) objArr[0];
            if (dxbVar.id == this.A0) {
                if (this.C0 == null && (editTextBoldCursor = this.I) != null) {
                    editTextBoldCursor.setText(dxbVar.about);
                }
                boolean z3 = this.C0 == null;
                this.C0 = dxbVar;
                l0();
                if (j != 0) {
                    this.K0 = false;
                } else {
                    if (!this.J0) {
                        dxb dxbVar2 = this.C0;
                    }
                    dxb dxbVar3 = this.C0;
                    if (dxbVar3 == null || dxbVar3.linked_chat_id == 0) {
                        z = true;
                        this.K0 = z;
                        pieVar = this.V;
                        if (pieVar != null) {
                            pieVar.getCheckBox().setIcon(this.K0 ? 0 : R.drawable.permission_locked);
                        }
                    }
                    z = false;
                    this.K0 = z;
                    pieVar = this.V;
                    if (pieVar != null) {
                    }
                }
                if (qe2.T(this.B0) && !this.C0.hidden_prehistory) {
                    z2 = false;
                }
                this.O0 = z2;
                C0(false, false);
                if (z3) {
                    u0();
                    return;
                }
                return;
            }
            return;
        }
        if (i == ex7.A5) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            boolean booleanValue2 = ((Boolean) objArr[2]).booleanValue();
            if (this.A0 == longValue) {
                this.J0 = booleanValue;
                this.L0 = booleanValue2;
                if (objArr.length > 3) {
                    this.M0 = ((Boolean) objArr[3]).booleanValue();
                }
                pie pieVar2 = this.V;
                if (pieVar2 != null) {
                    pieVar2.setChecked(this.J0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i5 = mk7.A5;
            if ((intValue & 2) != 0) {
                x0();
            }
            if ((intValue & 1) != 0) {
                E0();
                return;
            }
            return;
        }
        if (i == ex7.d1) {
            bxb bxbVar = (bxb) objArr[0];
            if (bxbVar == null || bxbVar.id != this.A0) {
                return;
            }
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.D0;
            if ((tL_chatAdminRights == null || tL_chatAdminRights.equals(bxbVar.admin_rights)) && (((tL_chatBannedRights = this.E0) == null || tL_chatBannedRights.equals(bxbVar.banned_rights)) && ((tL_chatBannedRights2 = this.F0) == null || tL_chatBannedRights2.equals(bxbVar.default_banned_rights)))) {
                return;
            }
            lr5 lr5Var = this.parentLayout;
            if (lr5Var == null || lr5Var.getLastFragment() != this) {
                removeSelfFromStack();
                return;
            } else {
                finishFragment();
                return;
            }
        }
        if (i == ex7.g5) {
            long longValue2 = ((Long) objArr[0]).longValue();
            if (longValue2 == this.A0) {
                dxb P0 = getMessagesController().P0(longValue2);
                this.C0 = P0;
                if (P0 != null) {
                    this.P0 = P0.available_reactions;
                }
                F0(true);
                return;
            }
            return;
        }
        if (i != ex7.I3) {
            if (i == ex7.G0) {
                if (((Long) objArr[0]).longValue() == j) {
                    z0(getMessagesController().c2(j));
                    return;
                }
                return;
            } else {
                if (i == ex7.S3) {
                    ((Long) objArr[0]).getClass();
                    return;
                }
                if (i == ex7.A1 && (-this.A0) == ((Long) objArr[0]).longValue()) {
                    lr5 lr5Var2 = this.parentLayout;
                    if (lr5Var2 == null || lr5Var2.getLastFragment() != this) {
                        removeSelfFromStack();
                        return;
                    } else {
                        finishFragment();
                        return;
                    }
                }
                return;
            }
        }
        if (((Long) objArr[0]).longValue() == j) {
            if (this.r0 != null) {
                bv0 g = bv0.g(this.currentAccount);
                this.r0.setVisibility(g.a(j) ? 0 : 8);
                this.r0.w(l9b.j1(false, TextUtils.concat("XTR", l9b.P0(g.c(j), 0.8f, ' ')), 0.85f, null), true);
                pie pieVar3 = this.p0;
                if (pieVar3 != null) {
                    pieVar3.setNeedDivider(g.a(j) || g.b(j));
                }
                this.X.setVisibility((this.r0.getVisibility() == 0 || this.q0.getVisibility() == 0) ? 0 : 8);
            }
            if (this.q0 != null) {
                bv0 g2 = bv0.g(this.currentAccount);
                this.q0.setVisibility(g2.b(j) ? 0 : 8);
                long i6 = g2.i(j);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (i6 > 0) {
                    double d = i6 / 1.0E9d;
                    if (d > 1000.0d) {
                        spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) nm.p0((int) d, 0));
                    } else {
                        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                        decimalFormatSymbols.setDecimalSeparator('.');
                        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                        decimalFormat.setMinimumFractionDigits(2);
                        decimalFormat.setMaximumFractionDigits(3);
                        decimalFormat.setGroupingUsed(false);
                        spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) decimalFormat.format(d));
                    }
                }
                this.q0.w(spannableStringBuilder, true);
                pie pieVar4 = this.p0;
                if (pieVar4 != null) {
                    if (!g2.a(j) && !g2.b(j)) {
                        z2 = false;
                    }
                    pieVar4.setNeedDivider(z2);
                }
                LinearLayout linearLayout = this.X;
                if (this.r0.getVisibility() != 0 && this.q0.getVisibility() != 0) {
                    i4 = 8;
                }
                linearLayout.setVisibility(i4);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        if (this.s.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return dialog != this.s.c && super.dismissDialogOnPause(dialog);
    }

    @Override // pu5
    public final gn8 getCloseIntoObject() {
        return null;
    }

    @Override // pu5
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final m8a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ya2 ya2Var = this.g0;
        int i = yle.c6;
        arrayList.add(new cne(ya2Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.g0, 4, new Class[]{pie.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.o6));
        arrayList.add(new cne(this.g0, 0, new Class[]{pie.class}, new String[]{"imageView"}, (Drawable[]) null, (bne) null, yle.p6));
        arrayList.add(new cne(this.Y, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.b0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.a0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        pie pieVar = this.Z;
        if (pieVar != null) {
            arrayList.add(new cne(pieVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        }
        arrayList.add(new cne(this.c0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.d0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.M, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.S, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.L, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.e6));
        arrayList.add(new cne(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.f6));
        LinearLayout linearLayout = this.H;
        int i2 = yle.X5;
        arrayList.add(new cne(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(this.J, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(this.h0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(this.W, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(this.i0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.i0, 4, new Class[]{nke.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.j7));
        arrayList.add(new cne((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.T, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        pie pieVar2 = this.P;
        if (pieVar2 != null) {
            arrayList.add(new cne(pieVar2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        }
        pie pieVar3 = this.f0;
        if (pieVar3 != null) {
            arrayList.add(new cne(pieVar3, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean k0(boolean z) {
        ay3 ay3Var;
        EditTextBoldCursor editTextBoldCursor;
        String str;
        EditTextBoldCursor editTextBoldCursor2;
        String str2;
        byte b = 1;
        byte b2 = 0;
        String str3 = "";
        if (this.G0 != 0) {
            l2d l2dVar = this.I0;
            if (l2dVar != null && (str2 = l2dVar.about) != null) {
                str3 = str2;
            }
            ay3 ay3Var2 = this.w;
            if ((ay3Var2 != null && !this.H0.first_name.equals(ay3Var2.getText().toString())) || ((editTextBoldCursor2 = this.I) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = fj6.M0(2131743141, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = fj6.M0(2131752926, null);
                    alertDialog$Builder.j(fj6.M0(2131754169, null), new ta2(this, b2));
                    alertDialog$Builder.g(fj6.M0(2131747112, null), new ta2(this, b));
                    showDialog(zeVar);
                    return false;
                }
                return false;
            }
            return true;
        }
        dxb dxbVar = this.C0;
        if (dxbVar != null && (str = dxbVar.about) != null) {
            str3 = str;
        }
        if ((dxbVar != null && qe2.T(this.B0) && this.C0.hidden_prehistory != this.O0) || (((ay3Var = this.w) != null && !this.B0.title.equals(ay3Var.getText().toString())) || (((editTextBoldCursor = this.I) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.J0 != this.B0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = fj6.M0(2131743141, "UserRestrictionsApplyChanges");
                ze zeVar2 = alertDialog$Builder2.a;
                zeVar2.V = M02;
                if (this.N0) {
                    zeVar2.X = fj6.M0(2131752230, "ChannelSettingsChangedAlert");
                } else {
                    zeVar2.X = fj6.M0(2131749043, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(fj6.M0(2131754169, "ApplyTheme"), new ta2(this, (byte) 2));
                alertDialog$Builder2.g(fj6.M0(2131747112, "PassportDiscard"), new ta2(this, (byte) 3));
                showDialog(zeVar2);
            }
            return false;
        }
        return true;
    }

    public final void l0() {
        String str;
        if (this.j0 == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) getMessagesController().M2.f(-this.A0);
        if (arrayList == null || arrayList.isEmpty()) {
            str = null;
        } else {
            dc7 dc7Var = (dc7) h50.g(1, arrayList);
            str = !TextUtils.isEmpty(dc7Var.z) ? dc7Var.z.toString() : !TextUtils.isEmpty(dc7Var.v) ? dc7Var.v.toString() : "";
        }
        dxb dxbVar = this.C0;
        if (dxbVar != null && !dxbVar.has_welcome_messages && str == null) {
            str = fj6.M0(2131742203, null);
        }
        this.j0.u(fj6.M0(2131742209, null), str, false, R.drawable.menu_welcome_messages, true);
    }

    public final void n0() {
        kj1 kj1Var = new kj1(-this.B0.id);
        kj1Var.p0 = this;
        presentFragment(kj1Var);
        mk7.w1(this.currentAccount).d4.edit().putInt("boostingappearance", mk7.w1(this.currentAccount).d4.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void o0(ze zeVar, ujd ujdVar, long j, ki1 ki1Var) {
        zeVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        kb6 kb6Var = new kb6(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        kb6Var.n1(ki1Var);
        kb6Var.m1(ujdVar, true);
        kb6Var.o1(j);
        bxb O0 = getMessagesController().O0(Long.valueOf(-j));
        if (O0 != null) {
            kb6Var.K2 = new bz1(this, O0, (byte) 25);
        }
        showDialog(kb6Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        ay3 ay3Var = this.w;
        if (ay3Var == null || !ay3Var.e) {
            return k0(z);
        }
        if (!z) {
            return false;
        }
        ay3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.c;
        if (undoView != null) {
            undoView.d(0, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0060, code lost:
    
        if (r1 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0127, code lost:
    
        if (java.lang.Math.max(r5 == null ? 0 : r5.participants_count, r1.participants_count) >= getMessagesController().r4.G1.f()) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0131, code lost:
    
        if (r1.linked_chat_id != 0) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x015b  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onFragmentCreate() {
        bxb bxbVar;
        long j = this.A0;
        long j2 = this.G0;
        boolean z = true;
        if (j == 0) {
            k2d b2 = j2 == 0 ? null : getMessagesController().b2(Long.valueOf(j2));
            this.H0 = b2;
            if (b2 == null) {
                k2d l0 = cn7.c0(this.currentAccount).l0(j2);
                this.H0 = l0;
                if (l0 != null) {
                    getMessagesController().n4(this.H0, true, false);
                    if (this.I0 == null) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(j2));
                        ArrayList Q0 = cn7.c0(this.currentAccount).Q0(hashSet);
                        if (!Q0.isEmpty()) {
                            this.I0 = (l2d) Q0.get(0);
                        }
                    }
                }
                return false;
            }
            bxbVar = this.B0;
            sd0 sd0Var = this.r;
            if (bxbVar == null) {
            }
            qu5 qu5Var = this.s;
            qu5Var.a = this;
            qu5Var.b = this;
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, ex7.A1);
            getNotificationCenter().b(this, ex7.d1);
            if (this.C0 != null) {
            }
            return super.onFragmentCreate();
        }
        bxb O0 = getMessagesController().O0(Long.valueOf(this.A0));
        this.B0 = O0;
        if (O0 == null) {
            bxb S = cn7.c0(this.currentAccount).S(this.A0);
            this.B0 = S;
            if (S != null) {
                getMessagesController().f4(this.B0, true);
                if (this.C0 == null) {
                    dxb J0 = cn7.c0(this.currentAccount).J0(this.A0, qe2.T(this.B0), new CountDownLatch(1), false, false, 0);
                    this.C0 = J0;
                }
            }
            return false;
        }
        bxbVar = this.B0;
        sd0 sd0Var2 = this.r;
        if (bxbVar == null) {
            this.D0 = TLRPC.TL_chatAdminRights.clone(bxbVar.admin_rights);
            this.E0 = TLRPC.TL_chatBannedRights.clone(this.B0.banned_rights);
            this.F0 = TLRPC.TL_chatBannedRights.clone(this.B0.default_banned_rights);
            sd0Var2.j(5L, this.B0.title, null, null);
            this.N0 = qe2.T(this.B0) && !this.B0.megagroup;
            bxb bxbVar2 = this.B0;
            boolean z2 = bxbVar2.forum;
            this.J0 = z2;
            this.L0 = bxbVar2.forum_tabs;
            this.M0 = bxbVar2.forum_sidebar;
            if (j2 == 0) {
                if (!z2) {
                    dxb dxbVar = this.C0;
                }
                dxb dxbVar2 = this.C0;
                if (dxbVar2 != null) {
                }
                this.K0 = z;
                getNotificationCenter().b(this, ex7.V);
                getNotificationCenter().b(this, ex7.A5);
                getNotificationCenter().b(this, ex7.g5);
                getNotificationCenter().b(this, ex7.S3);
            }
            z = false;
            this.K0 = z;
            getNotificationCenter().b(this, ex7.V);
            getNotificationCenter().b(this, ex7.A5);
            getNotificationCenter().b(this, ex7.g5);
            getNotificationCenter().b(this, ex7.S3);
        } else {
            sd0Var2.j(5L, this.H0.first_name, null, null);
            this.N0 = false;
            this.J0 = false;
            this.L0 = false;
            this.M0 = false;
            this.K0 = false;
            getNotificationCenter().b(this, ex7.G0);
            if (this.H0.bot) {
                getNotificationCenter().b(this, ex7.I3);
            }
        }
        qu5 qu5Var2 = this.s;
        qu5Var2.a = this;
        qu5Var2.b = this;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, ex7.A1);
        getNotificationCenter().b(this, ex7.d1);
        if (this.C0 != null) {
            u0();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        qu5 qu5Var = this.s;
        if (qu5Var != null) {
            qu5Var.c();
        }
        if (this.B0 != null) {
            getNotificationCenter().n(this, ex7.V);
            getNotificationCenter().n(this, ex7.A5);
            getNotificationCenter().n(this, ex7.g5);
            getNotificationCenter().n(this, ex7.S3);
        } else {
            getNotificationCenter().n(this, ex7.G0);
            if (this.H0.bot) {
                getNotificationCenter().n(this, ex7.I3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ex7.A1);
        getNotificationCenter().n(this, ex7.d1);
        ay3 ay3Var = this.w;
        if (ay3Var != null) {
            ay3Var.q();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        UndoView undoView = this.c;
        if (undoView != null) {
            undoView.setTranslationY(-i4);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ArrayList arrayList = this.U0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((cn) obj).n(null);
        }
        ay3 ay3Var = this.w;
        if (ay3Var != null) {
            ay3Var.u();
        }
        UndoView undoView = this.c;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.s.i();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        this.s.j(i, strArr, iArr);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ay3 ay3Var = this.w;
        if (ay3Var != null) {
            ay3Var.v();
            this.w.getEditText().requestFocus();
        }
        B0();
        nm.a3(getParentActivity(), this.classGuid);
        C0(true, true);
        this.s.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.I;
            if (editTextBoldCursor != null) {
                ane.l(editTextBoldCursor, 30, yle.A6, null);
            }
            od0 od0Var = this.e;
            if (od0Var != null) {
                od0Var.invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // pu5
    public final void p(g6c g6cVar, g6c g6cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        nm.h3(new lj1(this, photoSize2, g6cVar, g6cVar2, videoSize, photoSize, d, str));
    }

    public final void p0(FrameLayout frameLayout, View view) {
        if (!this.K0) {
            dxb dxbVar = this.C0;
            v41.b0(this).Q(R.raw.topics, 36, (dxbVar == null || dxbVar.linked_chat_id == 0) ? nm.X2(fj6.G(getMessagesController().r4.G1.f(), "ChannelTopicsForbidden", new Object[0])) : nm.X2(fj6.M0(2131752205, "ChannelTopicsDiscussionForbidden"))).j();
            try {
                frameLayout.performHapticFeedback(3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        long j = -this.A0;
        n64 n64Var = new n64(null);
        n64Var.a = j;
        n64Var.setResourceProvider(this.resourceProvider);
        boolean z = this.J0;
        boolean z2 = this.L0;
        boolean z3 = this.M0;
        mq0 mq0Var = new mq0(this, view, (byte) 1);
        n64Var.c = z;
        n64Var.d = z2;
        n64Var.e = z3;
        n64Var.h = mq0Var;
        presentFragment(n64Var);
    }

    public final void q0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.I0.bot_info.verifier_settings;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        Bundle k = sh4.k(16, "onlySelect", "dialogsType", true);
        k.putBoolean("resetDelegate", false);
        an3 an3Var = new an3(k);
        an3Var.setCurrentAccount(i);
        an3Var.H2 = new xg(an3Var, i, this.G0, botVerifierSettings);
        T.presentFragment(an3Var);
    }

    public final void r0(long j, long j2) {
        mk7.w1(this.currentAccount).b3(j, j2, true, false, new ga2(this, (byte) 1));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        qu5 qu5Var = this.s;
        if (qu5Var != null) {
            qu5Var.f = bundle.getString("path");
        }
    }

    public final /* synthetic */ void s0() {
        this.T0 = true;
        ex7 f = ex7.f(this.currentAccount);
        int i = mk7.A5;
        f.k(2, 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        qu5 qu5Var = this.s;
        if (qu5Var != null && (str = qu5Var.f) != null) {
            bundle.putString("path", str);
        }
        ay3 ay3Var = this.w;
        if (ay3Var != null) {
            String obj = ay3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        this.z0 = null;
        long j = this.G0;
        if (j == 0) {
            mk7.w1(this.currentAccount).z(this.A0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            zbe zbeVar = new zbe();
            zbeVar.bot = getMessagesController().s1(j);
            zbeVar.id = new w8c((byte) 1);
            getConnectionsManager().sendRequest(zbeVar, new sa2(this, (byte) 2));
        }
        A0(false, true);
        od0 od0Var = this.e;
        Object obj = this.H0;
        if (obj == null) {
            obj = this.B0;
        }
        od0Var.m(null, null, this.r, obj);
        this.W0.I(0);
        this.g0.e.d();
    }

    public final void u0() {
        g1e g1eVar = new g1e();
        g1eVar.peer = getMessagesController().n1(-this.A0);
        g1eVar.admin_id = getMessagesController().u1(getUserConfig().f());
        g1eVar.limit = 0;
        getConnectionsManager().sendRequest(g1eVar, new sa2(this, (byte) 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        this.s.n(this.z0 != null, new ua2(this, (byte) 0), new n1(this, (byte) 18), 0);
        this.W0.I(0);
        this.W0.L(43);
        this.g0.e.d();
    }

    public final void w0() {
        ay3 ay3Var;
        String str;
        String str2;
        if (this.S0 || (ay3Var = this.w) == null) {
            return;
        }
        if (ay3Var.a.length() == 0) {
            Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
            if (vibrator != null) {
                vibrator.vibrate(200L);
            }
            nm.E3(this.w);
            return;
        }
        this.S0 = true;
        String str3 = "";
        if (this.H0 != null) {
            qsd qsdVar = new qsd();
            qsdVar.bot = getMessagesController().u1(this.H0);
            qsdVar.lang_code = "";
            if (!this.H0.first_name.equals(this.w.getText().toString())) {
                qsdVar.name = this.w.getText().toString();
            }
            l2d l2dVar = this.I0;
            if (l2dVar != null && (str2 = l2dVar.about) != null) {
                str3 = str2;
            }
            EditTextBoldCursor editTextBoldCursor = this.I;
            if (editTextBoldCursor != null && !str3.equals(editTextBoldCursor.getText().toString())) {
                qsdVar.about = this.I.getText().toString();
            }
            this.b = new ze(3, null, getParentActivity());
            this.b.setOnCancelListener(new xu0(this, getConnectionsManager().sendRequest(qsdVar, new wm(this, qsdVar, (byte) 20)), (byte) 4));
            this.b.show();
            return;
        }
        byte b = 6;
        if (!qe2.T(this.B0) && (!this.O0 || this.J0)) {
            getMessagesController().R(getParentActivity(), this.A0, this, new ta2(this, b), null);
            return;
        }
        if (this.C0 != null && qe2.T(this.B0)) {
            dxb dxbVar = this.C0;
            boolean z = dxbVar.hidden_prehistory;
            boolean z2 = this.O0;
            if (z != z2) {
                dxbVar.hidden_prehistory = z2;
                getMessagesController().u5(this.A0, this.O0);
            }
        }
        if (this.s.g()) {
            this.R0 = true;
            ze zeVar = new ze(3, null, getParentActivity());
            this.b = zeVar;
            zeVar.setOnCancelListener(new vt0(this, b));
            this.b.show();
            return;
        }
        if (!this.B0.title.equals(this.w.getText().toString())) {
            getMessagesController().A(this.A0, this.w.getText().toString(), null);
        }
        dxb dxbVar2 = this.C0;
        if (dxbVar2 != null && (str = dxbVar2.about) != null) {
            str3 = str;
        }
        EditTextBoldCursor editTextBoldCursor2 = this.I;
        if (editTextBoldCursor2 != null && !str3.equals(editTextBoldCursor2.getText().toString())) {
            mk7 messagesController = getMessagesController();
            long j = this.A0;
            String obj = this.I.getText().toString();
            dxb dxbVar3 = this.C0;
            messagesController.getClass();
            ozd ozdVar = new ozd();
            ozdVar.peer = messagesController.n1(-j);
            ozdVar.about = obj;
            messagesController.getConnectionsManager().sendRequest(ozdVar, new oe5(messagesController, dxbVar3, obj, (byte) 23), 64);
        }
        boolean z3 = this.J0;
        bxb bxbVar = this.B0;
        boolean z4 = bxbVar.forum;
        if (z3 != z4 || this.L0 != bxbVar.forum_tabs || this.M0 != bxbVar.forum_sidebar) {
            boolean z5 = this.L0 != bxbVar.forum_tabs;
            boolean z6 = this.M0 != bxbVar.forum_sidebar;
            boolean z7 = z3 != z4;
            getMessagesController().t5(this.A0, this.J0, this.L0, this.M0);
            if (this.J0 && !this.L0 && (z7 || z5)) {
                List fragmentStack = getParentLayout().getFragmentStack();
                for (int i = 0; i < fragmentStack.size(); i++) {
                    if ((fragmentStack.get(i) instanceof yv1) && ((yv1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.A0) {
                        ((ActionBarLayout) getParentLayout()).a0(i);
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.A0);
                        lr5 parentLayout = getParentLayout();
                        HashSet hashSet = xxe.v1;
                        ((ActionBarLayout) parentLayout).b(i, xxe.N0(getMessagesController(), getMessagesStorage(), bundle));
                    }
                }
            }
            if (z5 || z6) {
                D0(z5);
            }
        }
        finishFragment();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x0() {
        TLRPC.FileLocation fileLocation;
        boolean z;
        au5 m;
        if (this.e == null || this.T0) {
            return;
        }
        bxb O0 = getMessagesController().O0(Long.valueOf(this.A0));
        k2d b2 = this.G0 == 0 ? null : getMessagesController().b2(Long.valueOf(this.G0));
        if (O0 == null && b2 == null) {
            return;
        }
        this.H0 = b2;
        this.B0 = O0;
        if (b2 != null) {
            TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
            if (userProfilePhoto != null) {
                fileLocation = userProfilePhoto.photo_small;
                this.z0 = fileLocation;
                m = au5.m(this.currentAccount, 1, b2);
                this.e.g(b2, this.r);
                if (m != null) {
                    z = true;
                }
                z = false;
            }
            this.e.setImageDrawable(this.r);
            z = false;
        } else {
            TLRPC.ChatPhoto chatPhoto = O0.photo;
            if (chatPhoto != null) {
                TLRPC.FileLocation fileLocation2 = chatPhoto.photo_small;
                b2 = O0;
                fileLocation = fileLocation2;
                this.z0 = fileLocation;
                m = au5.m(this.currentAccount, 1, b2);
                this.e.g(b2, this.r);
                if (m != null) {
                }
                z = false;
            }
            this.e.setImageDrawable(this.r);
            z = false;
        }
        if (this.g0 != null) {
            if (z || this.s.g()) {
                this.g0.o(R.drawable.msg_addphoto, fj6.M0(2131752137, "ChatSetNewPhoto"), true);
            } else {
                this.g0.o(R.drawable.msg_addphoto, fj6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
            }
            if (this.W0 == null) {
                this.W0 = new ic9(R.raw.camera_outline, nm.M(50.0f), nm.M(50.0f), false, null);
            }
            this.g0.e.setTranslationX(-nm.M(8.0f));
            this.g0.e.setAnimation(this.W0);
        }
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().s();
        }
        if (this.e0 != null && getMessagesController().r4.U2.f && qe2.V(this.B0)) {
            this.e0.setVisibility(0);
        }
    }

    public final void y0(dxb dxbVar) {
        cn m;
        this.C0 = dxbVar;
        if (dxbVar != null) {
            bxb bxbVar = this.B0;
            if (bxbVar == null) {
                bxbVar = getMessagesController().O0(Long.valueOf(this.A0));
                this.B0 = bxbVar;
            }
            this.O0 = !qe2.T(bxbVar) || this.C0.hidden_prehistory;
            this.P0 = this.C0.available_reactions;
            this.U0.clear();
            ArrayList arrayList = this.U0;
            bxb bxbVar2 = this.B0;
            dxb dxbVar2 = this.C0;
            ArrayList arrayList2 = new ArrayList();
            if (dxbVar2 != null && qe2.V(bxbVar2)) {
                yyb yybVar = dxbVar2.available_reactions;
                if (yybVar instanceof bzb) {
                    ArrayList<TLRPC.Reaction> arrayList3 = ((bzb) yybVar).reactions;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        TLRPC.Reaction reaction = arrayList3.get(i);
                        i++;
                        TLRPC.Reaction reaction2 = reaction;
                        if (reaction2 instanceof TLRPC.TL_reactionEmoji) {
                            lsb lsbVar = (lsb) zz6.e0(t9f.w0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (lsbVar != null) {
                                m = cn.l(t9f.w0, cn.f(), lsbVar.activate_animation);
                            }
                        } else {
                            m = reaction2 instanceof TLRPC.TL_reactionCustomEmoji ? cn.m(t9f.w0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, cn.f()) : null;
                        }
                        if (m != null) {
                            arrayList2.add(m);
                            m.a(null);
                        }
                    }
                } else if (yybVar instanceof zyb) {
                    ArrayList arrayList4 = zz6.e0(t9f.w0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        lsb lsbVar2 = (lsb) obj;
                        if (lsbVar2 != null) {
                            cn l = cn.l(t9f.w0, cn.f(), lsbVar2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.e0 != null && getMessagesController().r4.U2.f && qe2.V(this.B0)) {
                this.e0.setVisibility(0);
            }
        }
        l0();
    }

    public final void z0(l2d l2dVar) {
        wsb wsbVar;
        wsb wsbVar2;
        this.I0 = l2dVar;
        if (l2dVar != null) {
            if (this.H0 == null) {
                long j = this.G0;
                this.H0 = j == 0 ? null : getMessagesController().b2(Long.valueOf(j));
            }
            pie pieVar = this.s0;
            if (pieVar != null) {
                pieVar.h(45, this.I0 == null, true);
                l2d l2dVar2 = this.I0;
                if (l2dVar2 != null) {
                    this.s0.w(l2dVar2.starref_program == null ? fj6.M0(2131754330, null) : String.format(Locale.US, "%.1f%%", Float.valueOf(r6.commission_permille / 10.0f)), false);
                }
            }
            pie pieVar2 = this.y0;
            if (pieVar2 != null) {
                l2d l2dVar3 = this.I0;
                pieVar2.setVisibility((l2dVar3 == null || (wsbVar2 = l2dVar3.bot_info) == null || wsbVar2.verifier_settings == null) ? 8 : 0);
            }
            fje fjeVar = this.x0;
            if (fjeVar != null) {
                l2d l2dVar4 = this.I0;
                fjeVar.setVisibility((l2dVar4 == null || (wsbVar = l2dVar4.bot_info) == null || wsbVar.verifier_settings == null) ? 8 : 0);
            }
        }
    }

    @Override // pu5
    public final void c0() {
    }
}
