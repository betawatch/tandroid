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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class ab2 extends e implements nu5, uv7 {
    public long A0;
    public tub B0;
    public vub C0;
    public TLRPC.TL_chatAdminRights D0;
    public TLRPC.TL_chatBannedRights E0;
    public TLRPC.TL_chatBannedRights F0;
    public final long G0;
    public LinearLayout H;
    public qzc H0;
    public EditTextBoldCursor I;
    public rzc I0;
    public LinearLayout J;
    public boolean J0;
    public yka K;
    public boolean K0;
    public tfe L;
    public boolean L0;
    public tfe M;
    public boolean M0;
    public tfe N;
    public boolean N0;
    public tfe O;
    public boolean O0;
    public tfe P;
    public qwb P0;
    public wb8 Q;
    public ahd Q0;
    public tfe R;
    public boolean R0;
    public tfe S;
    public boolean S0;
    public tfe T;
    public boolean T0;
    public jge U;
    public final ArrayList U0;
    public tfe V;
    public final wa2 V0;
    public LinearLayout W;
    public pa9 W0;
    public LinearLayout X;
    public ValueAnimator X0;
    public tfe Y;
    public tfe Z;
    public pta a;
    public tfe a0;
    public ze b;
    public tfe b0;
    public UndoView c;
    public tfe c0;
    public LinearLayout d;
    public tfe d0;
    public od0 e;
    public tfe e0;
    public t91 f;
    public tfe f0;
    public xa2 g0;
    public AnimatorSet h;
    public FrameLayout h0;
    public rhe i0;
    public tfe j0;
    public tfe k0;
    public vp2 l0;
    public jge m0;
    public RadialProgressView n;
    public tfe n0;
    public jge o0;
    public tfe p0;
    public tfe q0;
    public final sd0 r;
    public tfe r0;
    public final ou5 s;
    public tfe s0;
    public tfe t0;
    public tfe u0;
    public tfe v0;
    public zx3 w;
    public jge w0;
    public t1 x;
    public jge x0;
    public q6a y;
    public tfe y0;
    public TLRPC.FileLocation z0;

    public ab2(Bundle bundle) {
        super(bundle);
        this.U0 = new ArrayList();
        this.V0 = new wa2(this);
        this.r = new sd0((wie) null);
        this.A0 = bundle.getLong("chat_id", 0L);
        this.G0 = bundle.getLong("user_id", 0L);
        if (this.A0 == 0) {
            this.s = new ou5(0, false, false);
        } else {
            tub O0 = getMessagesController().O0(Long.valueOf(this.A0));
            this.s = new ou5((O0 == null || !pe2.V(O0)) ? 2 : 1, true, true);
        }
    }

    public static SpannableStringBuilder j0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        fk4 fk4Var = new fk4(10);
        fk4Var.a.setTypeface(nm.r1("fonts/num.otf"));
        fk4Var.f = aje.v0(null, aje.uk, false);
        fk4Var.n = false;
        spannableStringBuilder.setSpan(fk4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public static String m0(qzc qzcVar) {
        String str = qzcVar.username;
        if (str != null) {
            return str;
        }
        ArrayList<g1d> arrayList = qzcVar.usernames;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            g1d g1dVar = arrayList.get(i);
            i++;
            g1d g1dVar2 = g1dVar;
            if (g1dVar2.active) {
                return g1dVar2.username;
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.f, (Property<t91, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.f, (Property<t91, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new y7((Object) this, z, (byte) 15));
        this.h.start();
    }

    @Override // nu5
    public final boolean B() {
        return false;
    }

    public final void B0() {
        tfe tfeVar;
        tfe tfeVar2;
        nc8 nc8Var;
        int u0;
        ArrayList<Integer> arrayList;
        wb8 wb8Var = this.Q;
        if (wb8Var != null) {
            tub tubVar = this.B0;
            tfe tfeVar3 = this.S;
            boolean z = (tfeVar3 != null && tfeVar3.getVisibility() == 0) || ((tfeVar = this.V) != null && tfeVar.getVisibility() == 0) || ((pe2.n0(this.B0) && pe2.N(this.B0)) || ((tfeVar2 = this.R) != null && tfeVar2.getVisibility() == 0));
            Paint paint = wb8Var.n;
            int i = wb8Var.a;
            wie wieVar = wb8Var.d;
            if (tubVar != null) {
                wb8Var.w = z;
                wb8Var.r = new qfe(nz3.m(tubVar.title, aje.i2.getFontMetricsInt(), false, null, 0), 13.0f, nm.o());
                nc8 nc8Var2 = wb8Var.x;
                if (nc8Var2 != null) {
                    nc8Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = tubVar.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i2 = nc8.j;
                    int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
                    nc8Var = new nc8(i3, i3, i3, tL_emojiStatusCollectible.document_id);
                    wb8Var.x = nc8Var;
                } else {
                    if (pe2.I(tubVar) >= 0) {
                        nc8 c = nc8.c(i, pe2.I(tubVar));
                        c.a = nm.M(11.0f);
                        c.d();
                        nc8Var = c;
                    } else {
                        nc8Var = null;
                    }
                    wb8Var.x = nc8Var;
                }
                if (nc8Var != null) {
                    nc8Var.e(wb8Var);
                }
                TLRPC.PeerColor peerColor = tubVar.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    boolean a = wieVar != null ? wieVar.a() : aje.I.o();
                    int i4 = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
                    if (!a || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    int intValue = arrayList.get(0).intValue() | (-16777216);
                    int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
                    int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
                    wb8Var.r.m(i4);
                    paint.setColor(aje.q1(0.1f, i4));
                    nc8 nc8Var3 = new nc8(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
                    nc8Var3.a = nm.M(11.0f);
                    nc8Var3.d();
                    wb8Var.y = nc8Var3;
                    nc8Var3.e(wb8Var);
                    return;
                }
                int F = pe2.F(tubVar);
                if (F < 7) {
                    int i5 = aje.l8[F];
                    wb8Var.s = i5;
                    u0 = aje.u0(i5, wieVar);
                } else {
                    l01 l01Var = gj7.w1(b6f.w0).K3;
                    xi7 g = l01Var != null ? l01Var.g(F) : null;
                    if (g != null) {
                        wb8Var.s = -1;
                        u0 = g.f();
                    } else {
                        int i6 = aje.l8[0];
                        wb8Var.s = i6;
                        u0 = aje.u0(i6, wieVar);
                    }
                }
                wb8Var.r.m(u0);
                paint.setColor(aje.q1(0.1f, u0));
                nc8 a2 = nc8.a(i, F);
                a2.a = nm.M(11.0f);
                a2.d();
                wb8Var.y = a2;
                a2.e(wb8Var);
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
        vub vubVar;
        String str2;
        int i6;
        String M0;
        tfe tfeVar;
        tfe tfeVar2;
        tfe tfeVar3;
        tfe tfeVar4;
        String str3;
        int i7;
        tfe tfeVar5;
        tfe tfeVar6;
        tfe tfeVar7;
        tfe tfeVar8;
        tfe tfeVar9;
        tub O0;
        if (z && (O0 = getMessagesController().O0(Long.valueOf(this.A0))) != null) {
            this.B0 = O0;
        }
        boolean t0 = pe2.t0(this.B0);
        jge jgeVar = this.U;
        if (jgeVar != null) {
            jgeVar.setVisibility((this.M == null && this.N == null && ((tfeVar7 = this.O) == null || tfeVar7.getVisibility() != 0) && (((tfeVar8 = this.S) == null || tfeVar8.getVisibility() != 0) && ((tfeVar9 = this.L) == null || tfeVar9.getVisibility() != 0))) ? 8 : 0);
        }
        tfe tfeVar10 = this.d0;
        if (tfeVar10 != null) {
            tfeVar10.setVisibility(pe2.T(this.B0) ? 0 : 8);
        }
        tfe tfeVar11 = this.O;
        if (tfeVar11 != null) {
            vub vubVar2 = this.C0;
            if (vubVar2 == null || (!this.N0 && vubVar2.linked_chat_id == 0)) {
                tfeVar11.setVisibility(8);
            } else {
                tfeVar11.setVisibility(0);
                if (this.C0.linked_chat_id == 0) {
                    this.O.u(ki6.M0(2131751312, "Discussion"), ki6.M0(2131751304, "DiscussionInfoShort"), false, R.drawable.msg_discuss, true);
                } else {
                    tub O02 = getMessagesController().O0(Long.valueOf(this.C0.linked_chat_id));
                    if (O02 == null) {
                        this.O.setVisibility(8);
                    } else if (this.N0) {
                        String K = pe2.K(O02, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        tfe tfeVar12 = this.O;
                        if (isEmpty) {
                            tfeVar12.u(ki6.M0(2131751312, "Discussion"), O02.title, false, R.drawable.msg_discuss, true);
                        } else {
                            tfeVar12.u(ki6.M0(2131751312, "Discussion"), h50.i("@", K), false, R.drawable.msg_discuss, true);
                        }
                    } else {
                        String K2 = pe2.K(O02, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        tfe tfeVar13 = this.O;
                        if (isEmpty2) {
                            String M02 = ki6.M0(2131748522, "LinkedChannel");
                            String str4 = O02.title;
                            tfe tfeVar14 = this.V;
                            tfeVar13.u(M02, str4, false, R.drawable.msg_channel, tfeVar14 != null && tfeVar14.getVisibility() == 0);
                        } else {
                            String M03 = ki6.M0(2131748522, "LinkedChannel");
                            String i8 = h50.i("@", K2);
                            tfe tfeVar15 = this.V;
                            tfeVar13.u(M03, i8, false, R.drawable.msg_channel, tfeVar15 != null && tfeVar15.getVisibility() == 0);
                        }
                    }
                }
            }
        }
        tfe tfeVar16 = this.L;
        if (tfeVar16 != null) {
            vub vubVar3 = this.C0;
            if (vubVar3 == null || !vubVar3.can_set_location) {
                tfeVar16.setVisibility(8);
            } else {
                tfeVar16.setVisibility(0);
                iub iubVar = this.C0.location;
                boolean z4 = iubVar instanceof jub;
                tfe tfeVar17 = this.L;
                if (z4) {
                    tfeVar17.q(ki6.M0(2131753914, "AttachLocation"), ((jub) iubVar).address, z2, true);
                } else {
                    tfeVar17.q(ki6.M0(2131753914, "AttachLocation"), "Unknown address", z2, true);
                }
            }
        }
        if (this.M != null) {
            vub vubVar4 = this.C0;
            if (vubVar4 == null || !(vubVar4.location instanceof jub)) {
                boolean z5 = this.B0.noforwards;
                if (this.N0) {
                    if (t0) {
                        str3 = "TypePublic";
                        i7 = 2131743369;
                    } else if (z5) {
                        str3 = "TypePrivateRestrictedForwards";
                        i7 = 2131743370;
                    } else {
                        str3 = "TypePrivate";
                        i7 = 2131743373;
                    }
                    M0 = ki6.M0(i7, str3);
                } else {
                    if (t0) {
                        str2 = "TypePublicGroup";
                        i6 = 2131743368;
                    } else if (z5) {
                        str2 = "TypePrivateGroupRestrictedForwards";
                        i6 = 2131743371;
                    } else {
                        str2 = "TypePrivateGroup";
                        i6 = 2131743372;
                    }
                    M0 = ki6.M0(i6, str2);
                }
                String str5 = M0;
                boolean z6 = this.N0;
                tfe tfeVar18 = this.M;
                if (z6) {
                    String M04 = ki6.M0(2131752201, "ChannelType");
                    tfe tfeVar19 = this.S;
                    tfeVar18.u(M04, str5, false, R.drawable.msg_channel, (tfeVar19 != null && tfeVar19.getVisibility() == 0) || ((tfeVar3 = this.O) != null && tfeVar3.getVisibility() == 0) || ((tfeVar4 = this.V) != null && tfeVar4.getVisibility() == 0));
                } else {
                    String M05 = ki6.M0(2131749034, "GroupType");
                    tfe tfeVar20 = this.S;
                    tfeVar18.u(M05, str5, false, R.drawable.msg_groups, (tfeVar20 != null && tfeVar20.getVisibility() == 0) || ((tfeVar = this.O) != null && tfeVar.getVisibility() == 0) || ((tfeVar2 = this.V) != null && tfeVar2.getVisibility() == 0));
                }
            } else {
                String M06 = !t0 ? ki6.M0(2131743378, "TypeLocationGroupEdit") : String.format(h50.k(new StringBuilder("https://"), getMessagesController().S2, "/%s"), pe2.K(this.B0, false));
                tfe tfeVar21 = this.M;
                String M07 = ki6.M0(2131743379, "TypeLocationGroup");
                tfe tfeVar22 = this.S;
                tfeVar21.u(M07, M06, false, R.drawable.msg_channel, (tfeVar22 != null && tfeVar22.getVisibility() == 0) || ((tfeVar5 = this.O) != null && tfeVar5.getVisibility() == 0) || ((tfeVar6 = this.V) != null && tfeVar6.getVisibility() == 0));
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
            this.S.u(ki6.M0(2131752153, "ChatHistoryShort"), ki6.M0(i5, str), z2, R.drawable.msg_discuss, this.V != null);
            this.S.setEnabled(!this.J0);
            boolean z7 = (this.J0 || t0 || ((vubVar = this.C0) != null && (vubVar.linked_chat_id != 0 || (vubVar.location instanceof jub)))) ? false : true;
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
                tfe tfeVar23 = this.S;
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(tfeVar23.getAlpha(), z7 ? 1.0f : 0.0f);
                    this.X0 = ofFloat;
                    ofFloat.addUpdateListener(new rl(this, arrayList, (byte) 9));
                    this.X0.addListener(new yx(this, z7, arrayList, b));
                    this.X0.setDuration(320L);
                    this.X0.setInterpolator(h63.h);
                    this.X0.start();
                } else {
                    tfeVar23.setAlpha(z7 ? 1.0f : 0.0f);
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
                tfe tfeVar24 = this.Z;
                if (tfeVar24 != null) {
                    if (tfeVar24.getParent() == null) {
                        i = 0;
                        this.W.addView(this.Z, this.W.indexOfChild(this.Y) + 1, nqh.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    this.Z.setVisibility(this.C0.requests_pending > 0 ? i : 8);
                } else {
                    i = 0;
                }
                if (!this.N0 || pe2.Y(this.B0)) {
                    boolean T = pe2.T(this.B0);
                    tfe tfeVar25 = this.Y;
                    if (T) {
                        CharSequence M08 = ki6.M0(2131752308, "ChannelMembers");
                        Object[] objArr = new Object[1];
                        objArr[i] = Integer.valueOf(this.C0.participants_count);
                        tfeVar25.u(M08, String.format("%d", objArr), false, R.drawable.msg_groups, true);
                    } else {
                        CharSequence M09 = ki6.M0(2131752308, "ChannelMembers");
                        Object[] objArr2 = new Object[1];
                        objArr2[i] = Integer.valueOf(this.C0.participants.participants.size());
                        tfeVar25.u(M09, String.format("%d", objArr2), false, R.drawable.msg_groups, this.Z.getVisibility() == 0 ? 1 : i);
                    }
                    tub tubVar = this.B0;
                    if (!tubVar.gigagroup || pe2.Y(tubVar)) {
                        int i13 = this.J0 ? 16 : 15;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.B0.default_banned_rights;
                        if (tL_chatBannedRights != null) {
                            int i14 = !tL_chatBannedRights.send_plain ? 1 : 0;
                            if (!tL_chatBannedRights.edit_rank) {
                                i14++;
                            }
                            i2 = uh2.w0(tL_chatBannedRights) + i14;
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
                        tfe tfeVar26 = this.c0;
                        String M010 = ki6.M0(2131752262, null);
                        Integer valueOf = Integer.valueOf(i2);
                        Integer valueOf2 = Integer.valueOf(i3);
                        Object[] objArr3 = new Object[2];
                        objArr3[i] = valueOf;
                        objArr3[1] = valueOf2;
                        tfeVar26.u(M010, String.format("%d/%d", objArr3), z2, R.drawable.msg_permissions, true);
                        z3 = z2;
                    } else {
                        tfe tfeVar27 = this.c0;
                        CharSequence M011 = ki6.M0(2131752389, null);
                        vub vubVar5 = this.C0;
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(Math.max(vubVar5.banned_count, vubVar5.kicked_count));
                        CharSequence format = String.format("%d", objArr4);
                        tfe tfeVar28 = this.d0;
                        tfeVar27.u(M011, format, false, R.drawable.msg_user_remove, (tfeVar28 == null || tfeVar28.getVisibility() != 0) ? i : 1);
                        z3 = z2;
                    }
                    tfe tfeVar29 = this.Z;
                    if (tfeVar29 != null) {
                        CharSequence M012 = ki6.M0(2131748274, "MemberRequests");
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(this.C0.requests_pending);
                        CharSequence format2 = String.format("%d", objArr5);
                        tfe tfeVar30 = this.d0;
                        tfeVar29.u(M012, format2, false, R.drawable.msg_requests, (tfeVar30 == null || tfeVar30.getVisibility() != 0) ? i : 1);
                    }
                } else {
                    tfe tfeVar31 = this.Y;
                    String M013 = ki6.M0(2131752214, "ChannelSubscribers");
                    Object[] objArr6 = new Object[1];
                    objArr6[i] = Integer.valueOf(this.C0.participants_count);
                    tfeVar31.u(M013, String.format("%d", objArr6), false, R.drawable.msg_groups, true);
                    tfe tfeVar32 = this.c0;
                    CharSequence M014 = ki6.M0(2131752389, null);
                    vub vubVar6 = this.C0;
                    Object[] objArr7 = new Object[1];
                    objArr7[i] = Integer.valueOf(Math.max(vubVar6.banned_count, vubVar6.kicked_count));
                    CharSequence format3 = String.format("%d", objArr7);
                    tfe tfeVar33 = this.d0;
                    tfeVar32.u(M014, format3, false, R.drawable.msg_user_remove, (tfeVar33 == null || tfeVar33.getVisibility() != 0) ? i : 1);
                    z3 = z2;
                }
                tfe tfeVar34 = this.b0;
                String M015 = ki6.M0(2131752454, "ChannelAdministrators");
                boolean T2 = pe2.T(this.B0);
                vub vubVar7 = this.C0;
                if (T2) {
                    i4 = vubVar7.admins_count;
                } else if (vubVar7 == null) {
                    i4 = 1;
                } else {
                    int size = vubVar7.participants.participants.size();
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
                tfeVar34.u(M015, String.format("%d", objArr8), false, R.drawable.msg_admins, true);
            } else {
                z3 = z2;
                i = 0;
                if (!this.N0 || pe2.Y(this.B0)) {
                    tfe tfeVar35 = this.Y;
                    String M016 = ki6.M0(2131752308, "ChannelMembers");
                    tfe tfeVar36 = this.d0;
                    tfeVar35.o(R.drawable.msg_groups, M016, tfeVar36 != null && tfeVar36.getVisibility() == 0);
                    boolean z10 = this.B0.gigagroup;
                    tfe tfeVar37 = this.c0;
                    if (z10) {
                        String M017 = ki6.M0(2131752389, null);
                        tfe tfeVar38 = this.d0;
                        tfeVar37.o(R.drawable.msg_chats_remove, M017, tfeVar38 != null && tfeVar38.getVisibility() == 0);
                    } else {
                        tfeVar37.o(R.drawable.msg_permissions, ki6.M0(2131752262, null), true);
                    }
                } else {
                    this.Y.o(R.drawable.msg_groups, ki6.M0(2131752214, "ChannelSubscribers"), true);
                    tfe tfeVar39 = this.c0;
                    String M018 = ki6.M0(2131752389, null);
                    tfe tfeVar40 = this.d0;
                    tfeVar39.o(R.drawable.msg_chats_remove, M018, tfeVar40 != null && tfeVar40.getVisibility() == 0);
                }
                this.b0.o(R.drawable.msg_admins, ki6.M0(2131752454, "ChannelAdministrators"), true);
            }
            this.T.setVisibility(pe2.w(1, this.B0) ? i : 8);
            F0(z3);
            if (this.C0 == null || !pe2.y(3, this.B0) || (t0 && this.B0.creator)) {
                this.a0.setVisibility(8);
            } else {
                int i17 = this.C0.invitesCount;
                tfe tfeVar41 = this.a0;
                if (i17 > 0) {
                    tfeVar41.u(ki6.M0(2131748782, "InviteLinks"), Integer.toString(this.C0.invitesCount), false, R.drawable.msg_link2, true);
                } else {
                    tfeVar41.u(ki6.M0(2131748782, "InviteLinks"), "1", false, R.drawable.msg_link2, true);
                }
            }
        }
        if (this.P != null) {
            G0(null);
        }
    }

    public final void D0(boolean z) {
        zm3 zm3Var;
        tl3 tl3Var;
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
                            yv7.e().j(yv1Var.pa);
                        }
                        if (z && !this.L0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.A0);
                            ((ActionBarLayout) getParentLayout()).b(i, new uue(bundle));
                            i++;
                        }
                    }
                } else if (z && this.L0 && (fragmentStack.get(i) instanceof uue)) {
                    uue uueVar = (uue) fragmentStack.get(i);
                    if (uueVar.e() != null && uueVar.e().id == this.A0) {
                        ((ActionBarLayout) getParentLayout()).c0(uueVar, false);
                        i--;
                    }
                } else if (z && this.L0 && (fragmentStack.get(i) instanceof zm3) && (zm3Var = (zm3) fragmentStack.get(i)) != null && (tl3Var = zm3Var.K3) != null && tl3Var.c()) {
                    zm3Var.K3.a();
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
            this.p0.u(ki6.M0(2131752948, null), "t.me/" + this.H0.username, false, R.drawable.msg_link2, true);
            return;
        }
        ArrayList<g1d> arrayList = this.H0.usernames;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            g1d g1dVar = arrayList.get(i2);
            i2++;
            if (g1dVar.active) {
                i++;
            }
        }
        this.p0.u(ki6.M0(2131752947, null), ki6.a0(null, null, 2131752946, Integer.valueOf(i), Integer.valueOf(this.H0.usernames.size())), false, R.drawable.msg_link2, true);
    }

    public final void F0(boolean z) {
        String str;
        String str2;
        int i;
        vub P0 = getMessagesController().P0(this.A0);
        boolean V = pe2.V(this.B0);
        qwb qwbVar = this.P0;
        if (qwbVar == null || (qwbVar instanceof swb)) {
            String M0 = ki6.M0(2131745943, null);
            if (P0 == null || !P0.paid_reactions_available) {
                str = M0;
                this.T.u(ki6.M0(2131745951, null), str, z, R.drawable.msg_reactions2, true);
            }
            str2 = "1";
        } else if (qwbVar instanceof twb) {
            twb twbVar = (twb) qwbVar;
            int i2 = 0;
            for (0; i < twbVar.reactions.size(); i + 1) {
                TLRPC.Reaction reaction = twbVar.reactions.get(i);
                if (reaction instanceof TLRPC.TL_reactionEmoji) {
                    dqb dqbVar = (dqb) getMediaDataController().r.get(((TLRPC.TL_reactionEmoji) reaction).emoticon);
                    if (dqbVar != null) {
                        if (dqbVar.inactive) {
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
                str2 = i2 == 0 ? ki6.M0(2131745943, null) : String.valueOf(i2);
            } else {
                int min = Math.min(getMediaDataController().n.size(), i2);
                str2 = min == 0 ? ki6.M0(2131745943, null) : ki6.a0(null, null, 2131745948, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
            }
        } else {
            str2 = ki6.M0(2131745950, null);
        }
        str = str2;
        this.T.u(ki6.M0(2131745951, null), str, z, R.drawable.msg_reactions2, true);
    }

    public final void G0(Long l) {
        tub tubVar = this.B0;
        if (tubVar == null || this.P == null) {
            return;
        }
        long j = 0;
        if (!(l != null ? l.longValue() >= 0 : tubVar.broadcast_messages_allowed)) {
            this.P.u(ki6.M0(2131746660, null), ki6.M0(2131746650, null), false, R.drawable.msg_markunread, true);
            return;
        }
        tub O0 = getMessagesController().O0(Long.valueOf(this.B0.linked_monoforum_id));
        if (l != null) {
            j = l.longValue();
        } else if (O0 != null) {
            j = O0.send_paid_messages_stars;
        }
        this.P.u(ki6.M0(2131746660, null), s7b.j1(false, ki6.a0(null, null, 2131746634, Long.valueOf(j)), 0.66f, null), false, R.drawable.msg_markunread, true);
    }

    @Override // nu5
    public final void N(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // nu5
    public final void V(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.g6));
        hashSet.add(Integer.valueOf(aje.qj));
        hashSet.add(Integer.valueOf(aje.pj));
        hashSet.add(Integer.valueOf(aje.oj));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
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
        final ab2 ab2Var;
        yje yjeVar;
        int i3;
        int i4;
        Integer num2;
        boolean z;
        oqb oqbVar;
        oqb oqbVar2;
        tub tubVar;
        qzc qzcVar;
        final ab2 ab2Var2;
        float f;
        tub tubVar2;
        vub vubVar;
        long j;
        long j2;
        boolean z2;
        String format;
        int i5;
        boolean z3;
        tfe tfeVar;
        tfe tfeVar2;
        int i6;
        tfe tfeVar3;
        tfe tfeVar4;
        tfe tfeVar5;
        tfe tfeVar6;
        vub vubVar2;
        boolean z4;
        int i7;
        Context context3;
        FrameLayout frameLayout;
        vub vubVar3;
        final byte b = 1;
        setHasOwnBackground(true);
        zx3 zx3Var = this.w;
        if (zx3Var != null) {
            zx3Var.q();
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 25));
        zz0 zz0Var = new zz0(this, context, (byte) 2);
        zz0Var.setOnTouchListener(new q52((byte) 1));
        this.fragmentView = zz0Var;
        t1 t1Var = new t1(context, (byte) 12);
        this.x = t1Var;
        q6a q6aVar = new q6a(context, this.x, this.resourceProvider, false);
        this.y = q6aVar;
        q6aVar.setFillViewport(true);
        this.y.setDrawBackground(true);
        zz0Var.addView(this.y, nqh.c(-1.0f, -1));
        this.y.addView(t1Var, new FrameLayout.LayoutParams(-1, -2));
        t1Var.setOrientation(1);
        this.simpleActionBar.setTitle(ki6.L0(2131752346));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = this.d;
        int i8 = aje.X5;
        cke.h(i8, null, linearLayout2);
        t1Var.addView(this.d, nqh.o(-1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d.addView(frameLayout2, nqh.o(-1, -2));
        byte b2 = 3;
        od0 od0Var = new od0(b2, context, this);
        this.e = od0Var;
        od0Var.setRoundRadius(this.J0 ? nm.M(16.0f) : nm.M(32.0f));
        if (this.H0 != null || pe2.d(this.B0)) {
            od0 od0Var2 = this.e;
            boolean z5 = ki6.a0;
            frameLayout2.addView(od0Var2, nqh.d(64, 64.0f, (z5 ? 5 : 3) | 48, z5 ? 0.0f : 16.0f, 12.0f, z5 ? 16.0f : 0.0f, 8.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            t91 t91Var = new t91(this, context, paint, b2);
            this.f = t91Var;
            boolean z6 = ki6.a0;
            frameLayout2.addView(t91Var, nqh.d(64, 64.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 16.0f, 12.0f, z6 ? 16.0f : 0.0f, 8.0f));
            RadialProgressView radialProgressView = new RadialProgressView(context);
            this.n = radialProgressView;
            radialProgressView.setSize(nm.M(30.0f));
            this.n.setProgressColor(-1);
            this.n.setNoProgress(false);
            RadialProgressView radialProgressView2 = this.n;
            boolean z7 = ki6.a0;
            frameLayout2.addView(radialProgressView2, nqh.d(64, 64.0f, (z7 ? 5 : 3) | 48, z7 ? 0.0f : 16.0f, 12.0f, z7 ? 16.0f : 0.0f, 8.0f));
            A0(false, false);
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: ma2
                public final /* synthetic */ ab2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b;
                    yt5 yt5Var = null;
                    byte b4 = 4;
                    ab2 ab2Var3 = this.b;
                    switch (b3) {
                        case 0:
                            Bundle i9 = g59.i(9, "chatMode");
                            i9.putLong("chat_id", ab2Var3.A0);
                            i9.putLong("welcome_messages_chat_id", ab2Var3.A0);
                            ab2Var3.presentFragment(new yv1(i9));
                            break;
                        case 1:
                            wa2 wa2Var = ab2Var3.V0;
                            long j3 = ab2Var3.G0;
                            if (!ab2Var3.s.g()) {
                                qzc b22 = j3 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j3));
                                if (b22 == null) {
                                    tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i10 = chatPhoto2.dc_id;
                                        if (i10 != 0) {
                                            chatPhoto2.photo_big.dc_id = i10;
                                        }
                                        vub vubVar4 = ab2Var3.C0;
                                        if (vubVar4 != null) {
                                            TLRPC.Photo photo = vubVar4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i11 = userProfilePhoto2.dc_id;
                                        if (i11 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i11;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ab2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            uh2 uh2Var = new uh2(bundle);
                            uh2Var.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ab2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            uh2 uh2Var2 = new uh2(bundle2);
                            uh2Var2.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var2);
                            break;
                        case 4:
                            ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                            break;
                        case 5:
                            ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                            break;
                        case 6:
                            ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                            break;
                        case 7:
                            ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ab2Var3.G0);
                            ab2Var3.presentFragment(new mg1(bundle3));
                            break;
                        case 9:
                            ab2Var3.presentFragment(new dc(ab2Var3.G0));
                            break;
                        case 10:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                            break;
                        case 11:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                            break;
                        case 12:
                            ab2Var3.v0();
                            break;
                        case 13:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                            break;
                        case 14:
                            ab2Var3.q0();
                            break;
                        case 15:
                            ab2 ab2Var4 = this.b;
                            qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(ab2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.p0 = -ab2Var3.A0;
                                vub vubVar5 = ab2Var3.C0;
                                if (vubVar5 != null) {
                                    iub iubVar = vubVar5.location;
                                    if (iubVar instanceof jub) {
                                        qj6Var.L0 = (jub) iubVar;
                                    }
                                }
                                qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                ab2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j4 = ab2Var3.A0;
                            tfe tfeVar7 = ab2Var3.L;
                            nb2 nb2Var = new nb2(j4, tfeVar7 != null && tfeVar7.getVisibility() == 0);
                            vub vubVar6 = ab2Var3.C0;
                            nb2Var.c0 = vubVar6;
                            if (vubVar6 != null) {
                                xzb xzbVar = vubVar6.exported_invite;
                                if (xzbVar != null) {
                                    nb2Var.p0 = xzbVar;
                                } else {
                                    nb2Var.l0(false);
                                }
                            }
                            ab2Var3.presentFragment(nb2Var);
                            break;
                        case 18:
                            nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                            nb2Var2.u0 = true;
                            ab2Var3.presentFragment(nb2Var2);
                            break;
                        case 19:
                            long j5 = ab2Var3.A0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.S = false;
                            dc2Var.T = false;
                            dc2Var.I = j5;
                            tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                            dc2Var.f = O02;
                            dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                            dc2Var.h = ab2Var3.C0;
                            ab2Var3.presentFragment(dc2Var);
                            break;
                        case 20:
                            vr8 vr8Var = new vr8(ab2Var3.A0);
                            vr8Var.s = new sa2(ab2Var3, b4);
                            ab2Var3.presentFragment(vr8Var);
                            break;
                        case 21:
                            ab2Var3.n0();
                            break;
                        case 22:
                            wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                            wi5Var.c = ab2Var3.Q0;
                            wi5Var.p0 = ab2Var3;
                            ab2Var3.presentFragment(wi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ab2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                            uh2 uh2Var3 = new uh2(bundle4);
                            uh2Var3.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var3);
                            break;
                        case 24:
                            xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                            vub vubVar7 = ab2Var3.C0;
                            xq6Var.u0(vubVar7, vubVar7.exported_invite);
                            ab2Var3.presentFragment(xq6Var);
                            break;
                        default:
                            if (!pe2.V(ab2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ab2Var3.A0);
                                ze2 ze2Var = new ze2(bundle5);
                                vub vubVar8 = ab2Var3.C0;
                                ze2Var.b = vubVar8;
                                if (vubVar8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    qwb qwbVar = vubVar8.available_reactions;
                                    if (qwbVar instanceof rwb) {
                                        ze2Var.w = (byte) 0;
                                    } else if (qwbVar instanceof swb) {
                                        ze2Var.w = (byte) 2;
                                    } else if (qwbVar instanceof twb) {
                                        twb twbVar = (twb) qwbVar;
                                        while (r9 < twbVar.reactions.size()) {
                                            if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                ab2Var3.presentFragment(ze2Var);
                                break;
                            } else {
                                ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                break;
                            }
                    }
                }
            });
        } else {
            od0 od0Var3 = this.e;
            boolean z8 = ki6.a0;
            frameLayout2.addView(od0Var3, nqh.d(64, 64.0f, (z8 ? 5 : 3) | 48, z8 ? 0.0f : 16.0f, 12.0f, z8 ? 16.0f : 0.0f, 12.0f));
        }
        zx3 zx3Var2 = new zx3(context, zz0Var, this);
        this.w = zx3Var2;
        long j3 = this.G0;
        if (j3 != 0) {
            r22 = 0;
            zx3Var2.setHint(ki6.L0(2131752967));
        } else if (this.N0) {
            zx3Var2.setHint(ki6.M0(2131751047, "EnterChannelName"));
            r22 = false;
        } else {
            zx3Var2.setHint(ki6.M0(2131749064, "GroupName"));
            r22 = false;
        }
        zx3 zx3Var3 = this.w;
        tub tubVar3 = this.B0;
        zx3Var3.setEnabled((tubVar3 != null || pe2.d(tubVar3)) ? true : r22);
        zx3 zx3Var4 = this.w;
        zx3Var4.setFocusable(zx3Var4.isEnabled());
        this.w.getEditText().addTextChangedListener(new u(this, (byte) 13));
        InputFilter[] inputFilterArr = new InputFilter[1];
        inputFilterArr[r22] = new InputFilter.LengthFilter(128);
        this.w.setFilters(inputFilterArr);
        zx3 zx3Var5 = this.w;
        boolean z9 = ki6.a0;
        frameLayout2.addView(zx3Var5, nqh.d(-1, -2.0f, 16, z9 ? 5.0f : 96.0f, 0.0f, z9 ? 96.0f : 5.0f, 0.0f));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.H = linearLayout3;
        linearLayout3.setOrientation(1);
        t1Var.addView(this.H, nqh.o(-1, -2));
        if (this.H0 != null || pe2.d(this.B0)) {
            xa2 xa2Var = new xa2(context);
            this.g0 = xa2Var;
            cke.Q(xa2Var, aje.L0(r22), null, cke.M(aje.c6));
            this.g0.g(aje.p6, aje.o6);
            final byte b3 = 12;
            this.g0.setOnClickListener(new View.OnClickListener(this) { // from class: ma2
                public final /* synthetic */ ab2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    yt5 yt5Var = null;
                    byte b4 = 4;
                    ab2 ab2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i9 = g59.i(9, "chatMode");
                            i9.putLong("chat_id", ab2Var3.A0);
                            i9.putLong("welcome_messages_chat_id", ab2Var3.A0);
                            ab2Var3.presentFragment(new yv1(i9));
                            break;
                        case 1:
                            wa2 wa2Var = ab2Var3.V0;
                            long j32 = ab2Var3.G0;
                            if (!ab2Var3.s.g()) {
                                qzc b22 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i10 = chatPhoto2.dc_id;
                                        if (i10 != 0) {
                                            chatPhoto2.photo_big.dc_id = i10;
                                        }
                                        vub vubVar4 = ab2Var3.C0;
                                        if (vubVar4 != null) {
                                            TLRPC.Photo photo = vubVar4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i11 = userProfilePhoto2.dc_id;
                                        if (i11 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i11;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ab2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            uh2 uh2Var = new uh2(bundle);
                            uh2Var.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ab2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            uh2 uh2Var2 = new uh2(bundle2);
                            uh2Var2.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var2);
                            break;
                        case 4:
                            ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                            break;
                        case 5:
                            ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                            break;
                        case 6:
                            ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                            break;
                        case 7:
                            ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ab2Var3.G0);
                            ab2Var3.presentFragment(new mg1(bundle3));
                            break;
                        case 9:
                            ab2Var3.presentFragment(new dc(ab2Var3.G0));
                            break;
                        case 10:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                            break;
                        case 11:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                            break;
                        case 12:
                            ab2Var3.v0();
                            break;
                        case 13:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                            break;
                        case 14:
                            ab2Var3.q0();
                            break;
                        case 15:
                            ab2 ab2Var4 = this.b;
                            qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(ab2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.p0 = -ab2Var3.A0;
                                vub vubVar5 = ab2Var3.C0;
                                if (vubVar5 != null) {
                                    iub iubVar = vubVar5.location;
                                    if (iubVar instanceof jub) {
                                        qj6Var.L0 = (jub) iubVar;
                                    }
                                }
                                qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                ab2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j4 = ab2Var3.A0;
                            tfe tfeVar7 = ab2Var3.L;
                            nb2 nb2Var = new nb2(j4, tfeVar7 != null && tfeVar7.getVisibility() == 0);
                            vub vubVar6 = ab2Var3.C0;
                            nb2Var.c0 = vubVar6;
                            if (vubVar6 != null) {
                                xzb xzbVar = vubVar6.exported_invite;
                                if (xzbVar != null) {
                                    nb2Var.p0 = xzbVar;
                                } else {
                                    nb2Var.l0(false);
                                }
                            }
                            ab2Var3.presentFragment(nb2Var);
                            break;
                        case 18:
                            nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                            nb2Var2.u0 = true;
                            ab2Var3.presentFragment(nb2Var2);
                            break;
                        case 19:
                            long j5 = ab2Var3.A0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.S = false;
                            dc2Var.T = false;
                            dc2Var.I = j5;
                            tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                            dc2Var.f = O02;
                            dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                            dc2Var.h = ab2Var3.C0;
                            ab2Var3.presentFragment(dc2Var);
                            break;
                        case 20:
                            vr8 vr8Var = new vr8(ab2Var3.A0);
                            vr8Var.s = new sa2(ab2Var3, b4);
                            ab2Var3.presentFragment(vr8Var);
                            break;
                        case 21:
                            ab2Var3.n0();
                            break;
                        case 22:
                            wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                            wi5Var.c = ab2Var3.Q0;
                            wi5Var.p0 = ab2Var3;
                            ab2Var3.presentFragment(wi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ab2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                            uh2 uh2Var3 = new uh2(bundle4);
                            uh2Var3.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var3);
                            break;
                        case 24:
                            xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                            vub vubVar7 = ab2Var3.C0;
                            xq6Var.u0(vubVar7, vubVar7.exported_invite);
                            ab2Var3.presentFragment(xq6Var);
                            break;
                        default:
                            if (!pe2.V(ab2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ab2Var3.A0);
                                ze2 ze2Var = new ze2(bundle5);
                                vub vubVar8 = ab2Var3.C0;
                                ze2Var.b = vubVar8;
                                if (vubVar8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    qwb qwbVar = vubVar8.available_reactions;
                                    if (qwbVar instanceof rwb) {
                                        ze2Var.w = (byte) 0;
                                    } else if (qwbVar instanceof swb) {
                                        ze2Var.w = (byte) 2;
                                    } else if (qwbVar instanceof twb) {
                                        twb twbVar = (twb) qwbVar;
                                        while (r9 < twbVar.reactions.size()) {
                                            if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                ab2Var3.presentFragment(ze2Var);
                                break;
                            } else {
                                ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                break;
                            }
                    }
                }
            });
            this.H.addView(this.g0, nqh.o(-1, -2));
        }
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.I = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        cke.E(this.I, aje.B6);
        EditTextBoldCursor editTextBoldCursor2 = this.I;
        int i9 = aje.A6;
        cke.X(editTextBoldCursor2, i9, null);
        int i10 = r22;
        this.I.setPadding(i10, i10, i10, nm.M(6.0f));
        this.I.setBackgroundDrawable(null);
        this.I.setGravity(ki6.a0 ? 5 : 3);
        this.I.setInputType(180225);
        this.I.setImeOptions(6);
        this.I.setEnabled(this.H0 != null || pe2.d(this.B0));
        EditTextBoldCursor editTextBoldCursor3 = this.I;
        editTextBoldCursor3.setFocusable(editTextBoldCursor3.isEnabled());
        this.I.setFilters(new InputFilter[]{new InputFilter.LengthFilter(yv7.d4)});
        this.I.setHint(ki6.M0(2131751383, "DescriptionOptionalPlaceholder"));
        cke.u(this.I, i9);
        this.I.setCursorSize(nm.M(20.0f));
        this.I.setCursorWidth(1.5f);
        boolean isEnabled = this.I.isEnabled();
        LinearLayout linearLayout4 = this.H;
        EditTextBoldCursor editTextBoldCursor4 = this.I;
        if (isEnabled) {
            linearLayout4.addView(editTextBoldCursor4, nqh.k(23.0f, 15.0f, 23.0f, 9.0f, -1, -2));
        } else {
            linearLayout4.addView(editTextBoldCursor4, nqh.k(23.0f, 12.0f, 23.0f, 6.0f, -1, -2));
        }
        this.I.setOnEditorActionListener(new s6(this, (byte) 8));
        this.I.addTextChangedListener(new ya2());
        yka ykaVar = new yka(context);
        this.K = ykaVar;
        t1Var.addView(ykaVar, nqh.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.J = linearLayout5;
        linearLayout5.setOrientation(1);
        t1Var.addView(this.J, nqh.o(-1, -2));
        tub tubVar4 = this.B0;
        CharSequence charSequence = "";
        if (tubVar4 != null) {
            final byte b4 = 16;
            if (tubVar4.megagroup && ((vubVar3 = this.C0) == null || vubVar3.can_set_location)) {
                tfe tfeVar7 = new tfe(context);
                this.L = tfeVar7;
                z4 = true;
                cke.Q(tfeVar7, aje.L0(true), cke.M(i8), cke.M(aje.c6));
                this.J.addView(this.L, nqh.o(-1, -2));
                this.L.setOnClickListener(new View.OnClickListener(this) { // from class: ma2
                    public final /* synthetic */ ab2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b4;
                        yt5 yt5Var = null;
                        byte b42 = 4;
                        ab2 ab2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = g59.i(9, "chatMode");
                                i92.putLong("chat_id", ab2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                                ab2Var3.presentFragment(new yv1(i92));
                                break;
                            case 1:
                                wa2 wa2Var = ab2Var3.V0;
                                long j32 = ab2Var3.G0;
                                if (!ab2Var3.s.g()) {
                                    qzc b22 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, ab2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            vub vubVar4 = ab2Var3.C0;
                                            if (vubVar4 != null) {
                                                TLRPC.Photo photo = vubVar4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, ab2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ab2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                uh2 uh2Var = new uh2(bundle);
                                uh2Var.J0(ab2Var3.C0);
                                ab2Var3.presentFragment(uh2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", ab2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                uh2 uh2Var2 = new uh2(bundle2);
                                uh2Var2.J0(ab2Var3.C0);
                                ab2Var3.presentFragment(uh2Var2);
                                break;
                            case 4:
                                ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                                break;
                            case 5:
                                ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                                break;
                            case 6:
                                ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                                break;
                            case 7:
                                ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", ab2Var3.G0);
                                ab2Var3.presentFragment(new mg1(bundle3));
                                break;
                            case 9:
                                ab2Var3.presentFragment(new dc(ab2Var3.G0));
                                break;
                            case 10:
                                e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                                break;
                            case 11:
                                e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                                break;
                            case 12:
                                ab2Var3.v0();
                                break;
                            case 13:
                                e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                                break;
                            case 14:
                                ab2Var3.q0();
                                break;
                            case 15:
                                ab2 ab2Var4 = this.b;
                                qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                                break;
                            case 16:
                                if (nm.L1(ab2Var3)) {
                                    qj6 qj6Var = new qj6(4);
                                    qj6Var.p0 = -ab2Var3.A0;
                                    vub vubVar5 = ab2Var3.C0;
                                    if (vubVar5 != null) {
                                        iub iubVar = vubVar5.location;
                                        if (iubVar instanceof jub) {
                                            qj6Var.L0 = (jub) iubVar;
                                        }
                                    }
                                    qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                    ab2Var3.presentFragment(qj6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = ab2Var3.A0;
                                tfe tfeVar72 = ab2Var3.L;
                                nb2 nb2Var = new nb2(j4, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                                vub vubVar6 = ab2Var3.C0;
                                nb2Var.c0 = vubVar6;
                                if (vubVar6 != null) {
                                    xzb xzbVar = vubVar6.exported_invite;
                                    if (xzbVar != null) {
                                        nb2Var.p0 = xzbVar;
                                    } else {
                                        nb2Var.l0(false);
                                    }
                                }
                                ab2Var3.presentFragment(nb2Var);
                                break;
                            case 18:
                                nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                                nb2Var2.u0 = true;
                                ab2Var3.presentFragment(nb2Var2);
                                break;
                            case 19:
                                long j5 = ab2Var3.A0;
                                dc2 dc2Var = new dc2(null);
                                dc2Var.w = new ArrayList();
                                dc2Var.S = false;
                                dc2Var.T = false;
                                dc2Var.I = j5;
                                tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                                dc2Var.f = O02;
                                dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                                dc2Var.h = ab2Var3.C0;
                                ab2Var3.presentFragment(dc2Var);
                                break;
                            case 20:
                                vr8 vr8Var = new vr8(ab2Var3.A0);
                                vr8Var.s = new sa2(ab2Var3, b42);
                                ab2Var3.presentFragment(vr8Var);
                                break;
                            case 21:
                                ab2Var3.n0();
                                break;
                            case 22:
                                wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                                wi5Var.c = ab2Var3.Q0;
                                wi5Var.p0 = ab2Var3;
                                ab2Var3.presentFragment(wi5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ab2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                                uh2 uh2Var3 = new uh2(bundle4);
                                uh2Var3.J0(ab2Var3.C0);
                                ab2Var3.presentFragment(uh2Var3);
                                break;
                            case 24:
                                xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                                vub vubVar7 = ab2Var3.C0;
                                xq6Var.u0(vubVar7, vubVar7.exported_invite);
                                ab2Var3.presentFragment(xq6Var);
                                break;
                            default:
                                if (!pe2.V(ab2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ab2Var3.A0);
                                    ze2 ze2Var = new ze2(bundle5);
                                    vub vubVar8 = ab2Var3.C0;
                                    ze2Var.b = vubVar8;
                                    if (vubVar8 != null) {
                                        if (ze2Var.a == null) {
                                            ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                        }
                                        ze2Var.d = new ArrayList();
                                        qwb qwbVar = vubVar8.available_reactions;
                                        if (qwbVar instanceof rwb) {
                                            ze2Var.w = (byte) 0;
                                        } else if (qwbVar instanceof swb) {
                                            ze2Var.w = (byte) 2;
                                        } else if (qwbVar instanceof twb) {
                                            twb twbVar = (twb) qwbVar;
                                            while (r9 < twbVar.reactions.size()) {
                                                if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ze2Var.w = (byte) 1;
                                        }
                                    }
                                    ab2Var3.presentFragment(ze2Var);
                                    break;
                                } else {
                                    ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            } else {
                z4 = true;
            }
            tub tubVar5 = this.B0;
            if (tubVar5.creator) {
                vub vubVar4 = this.C0;
                if (vubVar4 == null || vubVar4.can_set_username) {
                    tfe tfeVar8 = new tfe(context);
                    this.M = tfeVar8;
                    cke.Q(tfeVar8, aje.L0(z4), cke.M(i8), cke.M(aje.c6));
                    this.J.addView(this.M, nqh.o(-1, -2));
                    final byte b5 = 17;
                    this.M.setOnClickListener(new View.OnClickListener(this) { // from class: ma2
                        public final /* synthetic */ ab2 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b5;
                            yt5 yt5Var = null;
                            byte b42 = 4;
                            ab2 ab2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = g59.i(9, "chatMode");
                                    i92.putLong("chat_id", ab2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                                    ab2Var3.presentFragment(new yv1(i92));
                                    break;
                                case 1:
                                    wa2 wa2Var = ab2Var3.V0;
                                    long j32 = ab2Var3.G0;
                                    if (!ab2Var3.s.g()) {
                                        qzc b22 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, ab2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                vub vubVar42 = ab2Var3.C0;
                                                if (vubVar42 != null) {
                                                    TLRPC.Photo photo = vubVar42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, ab2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i11 = userProfilePhoto2.dc_id;
                                                if (i11 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i11;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ab2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    uh2 uh2Var = new uh2(bundle);
                                    uh2Var.J0(ab2Var3.C0);
                                    ab2Var3.presentFragment(uh2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ab2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    uh2 uh2Var2 = new uh2(bundle2);
                                    uh2Var2.J0(ab2Var3.C0);
                                    ab2Var3.presentFragment(uh2Var2);
                                    break;
                                case 4:
                                    ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                                    break;
                                case 5:
                                    ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                                    break;
                                case 6:
                                    ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                                    break;
                                case 7:
                                    ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ab2Var3.G0);
                                    ab2Var3.presentFragment(new mg1(bundle3));
                                    break;
                                case 9:
                                    ab2Var3.presentFragment(new dc(ab2Var3.G0));
                                    break;
                                case 10:
                                    e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    ab2Var3.v0();
                                    break;
                                case 13:
                                    e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                                    break;
                                case 14:
                                    ab2Var3.q0();
                                    break;
                                case 15:
                                    ab2 ab2Var4 = this.b;
                                    qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (nm.L1(ab2Var3)) {
                                        qj6 qj6Var = new qj6(4);
                                        qj6Var.p0 = -ab2Var3.A0;
                                        vub vubVar5 = ab2Var3.C0;
                                        if (vubVar5 != null) {
                                            iub iubVar = vubVar5.location;
                                            if (iubVar instanceof jub) {
                                                qj6Var.L0 = (jub) iubVar;
                                            }
                                        }
                                        qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                        ab2Var3.presentFragment(qj6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j4 = ab2Var3.A0;
                                    tfe tfeVar72 = ab2Var3.L;
                                    nb2 nb2Var = new nb2(j4, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                                    vub vubVar6 = ab2Var3.C0;
                                    nb2Var.c0 = vubVar6;
                                    if (vubVar6 != null) {
                                        xzb xzbVar = vubVar6.exported_invite;
                                        if (xzbVar != null) {
                                            nb2Var.p0 = xzbVar;
                                        } else {
                                            nb2Var.l0(false);
                                        }
                                    }
                                    ab2Var3.presentFragment(nb2Var);
                                    break;
                                case 18:
                                    nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                                    nb2Var2.u0 = true;
                                    ab2Var3.presentFragment(nb2Var2);
                                    break;
                                case 19:
                                    long j5 = ab2Var3.A0;
                                    dc2 dc2Var = new dc2(null);
                                    dc2Var.w = new ArrayList();
                                    dc2Var.S = false;
                                    dc2Var.T = false;
                                    dc2Var.I = j5;
                                    tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                                    dc2Var.f = O02;
                                    dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                                    dc2Var.h = ab2Var3.C0;
                                    ab2Var3.presentFragment(dc2Var);
                                    break;
                                case 20:
                                    vr8 vr8Var = new vr8(ab2Var3.A0);
                                    vr8Var.s = new sa2(ab2Var3, b42);
                                    ab2Var3.presentFragment(vr8Var);
                                    break;
                                case 21:
                                    ab2Var3.n0();
                                    break;
                                case 22:
                                    wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                                    wi5Var.c = ab2Var3.Q0;
                                    wi5Var.p0 = ab2Var3;
                                    ab2Var3.presentFragment(wi5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ab2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                                    uh2 uh2Var3 = new uh2(bundle4);
                                    uh2Var3.J0(ab2Var3.C0);
                                    ab2Var3.presentFragment(uh2Var3);
                                    break;
                                case 24:
                                    xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                                    vub vubVar7 = ab2Var3.C0;
                                    xq6Var.u0(vubVar7, vubVar7.exported_invite);
                                    ab2Var3.presentFragment(xq6Var);
                                    break;
                                default:
                                    if (!pe2.V(ab2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ab2Var3.A0);
                                        ze2 ze2Var = new ze2(bundle5);
                                        vub vubVar8 = ab2Var3.C0;
                                        ze2Var.b = vubVar8;
                                        if (vubVar8 != null) {
                                            if (ze2Var.a == null) {
                                                ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                            }
                                            ze2Var.d = new ArrayList();
                                            qwb qwbVar = vubVar8.available_reactions;
                                            if (qwbVar instanceof rwb) {
                                                ze2Var.w = (byte) 0;
                                            } else if (qwbVar instanceof swb) {
                                                ze2Var.w = (byte) 2;
                                            } else if (qwbVar instanceof twb) {
                                                twb twbVar = (twb) qwbVar;
                                                while (r9 < twbVar.reactions.size()) {
                                                    if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ze2Var.w = (byte) 1;
                                            }
                                        }
                                        ab2Var3.presentFragment(ze2Var);
                                        break;
                                    } else {
                                        ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                }
            } else if (pe2.T(tubVar5) && pe2.N(this.B0) && nb2.m0(this.B0)) {
                tfe tfeVar9 = new tfe(context);
                this.N = tfeVar9;
                cke.Q(tfeVar9, aje.L0(z4), cke.M(i8), cke.M(aje.c6));
                this.N.o(R.drawable.msg_link2, ki6.L0(2131752372), z4);
                this.J.addView(this.N, nqh.o(-1, -2));
                final byte b6 = 18;
                this.N.setOnClickListener(new View.OnClickListener(this) { // from class: ma2
                    public final /* synthetic */ ab2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b6;
                        yt5 yt5Var = null;
                        byte b42 = 4;
                        ab2 ab2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = g59.i(9, "chatMode");
                                i92.putLong("chat_id", ab2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                                ab2Var3.presentFragment(new yv1(i92));
                                break;
                            case 1:
                                wa2 wa2Var = ab2Var3.V0;
                                long j32 = ab2Var3.G0;
                                if (!ab2Var3.s.g()) {
                                    qzc b22 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, ab2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            vub vubVar42 = ab2Var3.C0;
                                            if (vubVar42 != null) {
                                                TLRPC.Photo photo = vubVar42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, ab2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ab2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                uh2 uh2Var = new uh2(bundle);
                                uh2Var.J0(ab2Var3.C0);
                                ab2Var3.presentFragment(uh2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", ab2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                uh2 uh2Var2 = new uh2(bundle2);
                                uh2Var2.J0(ab2Var3.C0);
                                ab2Var3.presentFragment(uh2Var2);
                                break;
                            case 4:
                                ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                                break;
                            case 5:
                                ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                                break;
                            case 6:
                                ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                                break;
                            case 7:
                                ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", ab2Var3.G0);
                                ab2Var3.presentFragment(new mg1(bundle3));
                                break;
                            case 9:
                                ab2Var3.presentFragment(new dc(ab2Var3.G0));
                                break;
                            case 10:
                                e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                                break;
                            case 11:
                                e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                                break;
                            case 12:
                                ab2Var3.v0();
                                break;
                            case 13:
                                e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                                break;
                            case 14:
                                ab2Var3.q0();
                                break;
                            case 15:
                                ab2 ab2Var4 = this.b;
                                qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                                break;
                            case 16:
                                if (nm.L1(ab2Var3)) {
                                    qj6 qj6Var = new qj6(4);
                                    qj6Var.p0 = -ab2Var3.A0;
                                    vub vubVar5 = ab2Var3.C0;
                                    if (vubVar5 != null) {
                                        iub iubVar = vubVar5.location;
                                        if (iubVar instanceof jub) {
                                            qj6Var.L0 = (jub) iubVar;
                                        }
                                    }
                                    qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                    ab2Var3.presentFragment(qj6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = ab2Var3.A0;
                                tfe tfeVar72 = ab2Var3.L;
                                nb2 nb2Var = new nb2(j4, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                                vub vubVar6 = ab2Var3.C0;
                                nb2Var.c0 = vubVar6;
                                if (vubVar6 != null) {
                                    xzb xzbVar = vubVar6.exported_invite;
                                    if (xzbVar != null) {
                                        nb2Var.p0 = xzbVar;
                                    } else {
                                        nb2Var.l0(false);
                                    }
                                }
                                ab2Var3.presentFragment(nb2Var);
                                break;
                            case 18:
                                nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                                nb2Var2.u0 = true;
                                ab2Var3.presentFragment(nb2Var2);
                                break;
                            case 19:
                                long j5 = ab2Var3.A0;
                                dc2 dc2Var = new dc2(null);
                                dc2Var.w = new ArrayList();
                                dc2Var.S = false;
                                dc2Var.T = false;
                                dc2Var.I = j5;
                                tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                                dc2Var.f = O02;
                                dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                                dc2Var.h = ab2Var3.C0;
                                ab2Var3.presentFragment(dc2Var);
                                break;
                            case 20:
                                vr8 vr8Var = new vr8(ab2Var3.A0);
                                vr8Var.s = new sa2(ab2Var3, b42);
                                ab2Var3.presentFragment(vr8Var);
                                break;
                            case 21:
                                ab2Var3.n0();
                                break;
                            case 22:
                                wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                                wi5Var.c = ab2Var3.Q0;
                                wi5Var.p0 = ab2Var3;
                                ab2Var3.presentFragment(wi5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ab2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                                uh2 uh2Var3 = new uh2(bundle4);
                                uh2Var3.J0(ab2Var3.C0);
                                ab2Var3.presentFragment(uh2Var3);
                                break;
                            case 24:
                                xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                                vub vubVar7 = ab2Var3.C0;
                                xq6Var.u0(vubVar7, vubVar7.exported_invite);
                                ab2Var3.presentFragment(xq6Var);
                                break;
                            default:
                                if (!pe2.V(ab2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ab2Var3.A0);
                                    ze2 ze2Var = new ze2(bundle5);
                                    vub vubVar8 = ab2Var3.C0;
                                    ze2Var.b = vubVar8;
                                    if (vubVar8 != null) {
                                        if (ze2Var.a == null) {
                                            ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                        }
                                        ze2Var.d = new ArrayList();
                                        qwb qwbVar = vubVar8.available_reactions;
                                        if (qwbVar instanceof rwb) {
                                            ze2Var.w = (byte) 0;
                                        } else if (qwbVar instanceof swb) {
                                            ze2Var.w = (byte) 2;
                                        } else if (qwbVar instanceof twb) {
                                            twb twbVar = (twb) qwbVar;
                                            while (r9 < twbVar.reactions.size()) {
                                                if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ze2Var.w = (byte) 1;
                                        }
                                    }
                                    ab2Var3.presentFragment(ze2Var);
                                    break;
                                } else {
                                    ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            }
            if (pe2.T(this.B0) && ((this.N0 && pe2.y(1, this.B0)) || (!this.N0 && pe2.y(0, this.B0)))) {
                tfe tfeVar10 = new tfe(context);
                this.O = tfeVar10;
                cke.Q(tfeVar10, aje.L0(true), cke.M(i8), cke.M(aje.c6));
                this.J.addView(this.O, nqh.o(-1, -2));
                final byte b7 = 19;
                this.O.setOnClickListener(new View.OnClickListener(this) { // from class: ma2
                    public final /* synthetic */ ab2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b7;
                        yt5 yt5Var = null;
                        byte b42 = 4;
                        ab2 ab2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = g59.i(9, "chatMode");
                                i92.putLong("chat_id", ab2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                                ab2Var3.presentFragment(new yv1(i92));
                                break;
                            case 1:
                                wa2 wa2Var = ab2Var3.V0;
                                long j32 = ab2Var3.G0;
                                if (!ab2Var3.s.g()) {
                                    qzc b22 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, ab2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            vub vubVar42 = ab2Var3.C0;
                                            if (vubVar42 != null) {
                                                TLRPC.Photo photo = vubVar42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, ab2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ab2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                uh2 uh2Var = new uh2(bundle);
                                uh2Var.J0(ab2Var3.C0);
                                ab2Var3.presentFragment(uh2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", ab2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                uh2 uh2Var2 = new uh2(bundle2);
                                uh2Var2.J0(ab2Var3.C0);
                                ab2Var3.presentFragment(uh2Var2);
                                break;
                            case 4:
                                ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                                break;
                            case 5:
                                ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                                break;
                            case 6:
                                ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                                break;
                            case 7:
                                ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", ab2Var3.G0);
                                ab2Var3.presentFragment(new mg1(bundle3));
                                break;
                            case 9:
                                ab2Var3.presentFragment(new dc(ab2Var3.G0));
                                break;
                            case 10:
                                e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                                break;
                            case 11:
                                e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                                break;
                            case 12:
                                ab2Var3.v0();
                                break;
                            case 13:
                                e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                                break;
                            case 14:
                                ab2Var3.q0();
                                break;
                            case 15:
                                ab2 ab2Var4 = this.b;
                                qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                                break;
                            case 16:
                                if (nm.L1(ab2Var3)) {
                                    qj6 qj6Var = new qj6(4);
                                    qj6Var.p0 = -ab2Var3.A0;
                                    vub vubVar5 = ab2Var3.C0;
                                    if (vubVar5 != null) {
                                        iub iubVar = vubVar5.location;
                                        if (iubVar instanceof jub) {
                                            qj6Var.L0 = (jub) iubVar;
                                        }
                                    }
                                    qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                    ab2Var3.presentFragment(qj6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = ab2Var3.A0;
                                tfe tfeVar72 = ab2Var3.L;
                                nb2 nb2Var = new nb2(j4, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                                vub vubVar6 = ab2Var3.C0;
                                nb2Var.c0 = vubVar6;
                                if (vubVar6 != null) {
                                    xzb xzbVar = vubVar6.exported_invite;
                                    if (xzbVar != null) {
                                        nb2Var.p0 = xzbVar;
                                    } else {
                                        nb2Var.l0(false);
                                    }
                                }
                                ab2Var3.presentFragment(nb2Var);
                                break;
                            case 18:
                                nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                                nb2Var2.u0 = true;
                                ab2Var3.presentFragment(nb2Var2);
                                break;
                            case 19:
                                long j5 = ab2Var3.A0;
                                dc2 dc2Var = new dc2(null);
                                dc2Var.w = new ArrayList();
                                dc2Var.S = false;
                                dc2Var.T = false;
                                dc2Var.I = j5;
                                tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                                dc2Var.f = O02;
                                dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                                dc2Var.h = ab2Var3.C0;
                                ab2Var3.presentFragment(dc2Var);
                                break;
                            case 20:
                                vr8 vr8Var = new vr8(ab2Var3.A0);
                                vr8Var.s = new sa2(ab2Var3, b42);
                                ab2Var3.presentFragment(vr8Var);
                                break;
                            case 21:
                                ab2Var3.n0();
                                break;
                            case 22:
                                wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                                wi5Var.c = ab2Var3.Q0;
                                wi5Var.p0 = ab2Var3;
                                ab2Var3.presentFragment(wi5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ab2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                                uh2 uh2Var3 = new uh2(bundle4);
                                uh2Var3.J0(ab2Var3.C0);
                                ab2Var3.presentFragment(uh2Var3);
                                break;
                            case 24:
                                xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                                vub vubVar7 = ab2Var3.C0;
                                xq6Var.u0(vubVar7, vubVar7.exported_invite);
                                ab2Var3.presentFragment(xq6Var);
                                break;
                            default:
                                if (!pe2.V(ab2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ab2Var3.A0);
                                    ze2 ze2Var = new ze2(bundle5);
                                    vub vubVar8 = ab2Var3.C0;
                                    ze2Var.b = vubVar8;
                                    if (vubVar8 != null) {
                                        if (ze2Var.a == null) {
                                            ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                        }
                                        ze2Var.d = new ArrayList();
                                        qwb qwbVar = vubVar8.available_reactions;
                                        if (qwbVar instanceof rwb) {
                                            ze2Var.w = (byte) 0;
                                        } else if (qwbVar instanceof swb) {
                                            ze2Var.w = (byte) 2;
                                        } else if (qwbVar instanceof twb) {
                                            twb twbVar = (twb) qwbVar;
                                            while (r9 < twbVar.reactions.size()) {
                                                if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ze2Var.w = (byte) 1;
                                        }
                                    }
                                    ab2Var3.presentFragment(ze2Var);
                                    break;
                                } else {
                                    ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            }
            if (pe2.V(this.B0) && this.N0 && pe2.y(1, this.B0)) {
                tfe tfeVar11 = new tfe(context);
                this.P = tfeVar11;
                cke.Q(tfeVar11, aje.L0(true), cke.M(i8), cke.M(aje.c6));
                this.P.s(ki6.L0(2131746660), "", R.drawable.msg_markunread, true);
                i7 = -1;
                this.J.addView(this.P, nqh.o(-1, -2));
                final byte b8 = 20;
                this.P.setOnClickListener(new View.OnClickListener(this) { // from class: ma2
                    public final /* synthetic */ ab2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b8;
                        yt5 yt5Var = null;
                        byte b42 = 4;
                        ab2 ab2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = g59.i(9, "chatMode");
                                i92.putLong("chat_id", ab2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                                ab2Var3.presentFragment(new yv1(i92));
                                break;
                            case 1:
                                wa2 wa2Var = ab2Var3.V0;
                                long j32 = ab2Var3.G0;
                                if (!ab2Var3.s.g()) {
                                    qzc b22 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, ab2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            vub vubVar42 = ab2Var3.C0;
                                            if (vubVar42 != null) {
                                                TLRPC.Photo photo = vubVar42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, ab2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ab2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                uh2 uh2Var = new uh2(bundle);
                                uh2Var.J0(ab2Var3.C0);
                                ab2Var3.presentFragment(uh2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", ab2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                uh2 uh2Var2 = new uh2(bundle2);
                                uh2Var2.J0(ab2Var3.C0);
                                ab2Var3.presentFragment(uh2Var2);
                                break;
                            case 4:
                                ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                                break;
                            case 5:
                                ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                                break;
                            case 6:
                                ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                                break;
                            case 7:
                                ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", ab2Var3.G0);
                                ab2Var3.presentFragment(new mg1(bundle3));
                                break;
                            case 9:
                                ab2Var3.presentFragment(new dc(ab2Var3.G0));
                                break;
                            case 10:
                                e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                                break;
                            case 11:
                                e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                                break;
                            case 12:
                                ab2Var3.v0();
                                break;
                            case 13:
                                e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                                break;
                            case 14:
                                ab2Var3.q0();
                                break;
                            case 15:
                                ab2 ab2Var4 = this.b;
                                qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                                break;
                            case 16:
                                if (nm.L1(ab2Var3)) {
                                    qj6 qj6Var = new qj6(4);
                                    qj6Var.p0 = -ab2Var3.A0;
                                    vub vubVar5 = ab2Var3.C0;
                                    if (vubVar5 != null) {
                                        iub iubVar = vubVar5.location;
                                        if (iubVar instanceof jub) {
                                            qj6Var.L0 = (jub) iubVar;
                                        }
                                    }
                                    qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                    ab2Var3.presentFragment(qj6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = ab2Var3.A0;
                                tfe tfeVar72 = ab2Var3.L;
                                nb2 nb2Var = new nb2(j4, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                                vub vubVar6 = ab2Var3.C0;
                                nb2Var.c0 = vubVar6;
                                if (vubVar6 != null) {
                                    xzb xzbVar = vubVar6.exported_invite;
                                    if (xzbVar != null) {
                                        nb2Var.p0 = xzbVar;
                                    } else {
                                        nb2Var.l0(false);
                                    }
                                }
                                ab2Var3.presentFragment(nb2Var);
                                break;
                            case 18:
                                nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                                nb2Var2.u0 = true;
                                ab2Var3.presentFragment(nb2Var2);
                                break;
                            case 19:
                                long j5 = ab2Var3.A0;
                                dc2 dc2Var = new dc2(null);
                                dc2Var.w = new ArrayList();
                                dc2Var.S = false;
                                dc2Var.T = false;
                                dc2Var.I = j5;
                                tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                                dc2Var.f = O02;
                                dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                                dc2Var.h = ab2Var3.C0;
                                ab2Var3.presentFragment(dc2Var);
                                break;
                            case 20:
                                vr8 vr8Var = new vr8(ab2Var3.A0);
                                vr8Var.s = new sa2(ab2Var3, b42);
                                ab2Var3.presentFragment(vr8Var);
                                break;
                            case 21:
                                ab2Var3.n0();
                                break;
                            case 22:
                                wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                                wi5Var.c = ab2Var3.Q0;
                                wi5Var.p0 = ab2Var3;
                                ab2Var3.presentFragment(wi5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ab2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                                uh2 uh2Var3 = new uh2(bundle4);
                                uh2Var3.J0(ab2Var3.C0);
                                ab2Var3.presentFragment(uh2Var3);
                                break;
                            case 24:
                                xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                                vub vubVar7 = ab2Var3.C0;
                                xq6Var.u0(vubVar7, vubVar7.exported_invite);
                                ab2Var3.presentFragment(xq6Var);
                                break;
                            default:
                                if (!pe2.V(ab2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ab2Var3.A0);
                                    ze2 ze2Var = new ze2(bundle5);
                                    vub vubVar8 = ab2Var3.C0;
                                    ze2Var.b = vubVar8;
                                    if (vubVar8 != null) {
                                        if (ze2Var.a == null) {
                                            ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                        }
                                        ze2Var.d = new ArrayList();
                                        qwb qwbVar = vubVar8.available_reactions;
                                        if (qwbVar instanceof rwb) {
                                            ze2Var.w = (byte) 0;
                                        } else if (qwbVar instanceof swb) {
                                            ze2Var.w = (byte) 2;
                                        } else if (qwbVar instanceof twb) {
                                            twb twbVar = (twb) qwbVar;
                                            while (r9 < twbVar.reactions.size()) {
                                                if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ze2Var.w = (byte) 1;
                                        }
                                    }
                                    ab2Var3.presentFragment(ze2Var);
                                    break;
                                } else {
                                    ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            } else {
                i7 = -1;
            }
            if (pe2.V(this.B0) && pe2.d(this.B0)) {
                i = i8;
                i2 = -2;
                wb8 wb8Var = new wb8(this.currentAccount, -this.B0.id, getResourceProvider(), context);
                this.Q = wb8Var;
                cke.Q(wb8Var, aje.L0(true), cke.M(i), cke.M(aje.c6));
                this.J.addView(this.Q, nqh.o(i7, -2));
                final byte b9 = 21;
                this.Q.setOnClickListener(new View.OnClickListener(this) { // from class: ma2
                    public final /* synthetic */ ab2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b9;
                        yt5 yt5Var = null;
                        byte b42 = 4;
                        ab2 ab2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = g59.i(9, "chatMode");
                                i92.putLong("chat_id", ab2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                                ab2Var3.presentFragment(new yv1(i92));
                                break;
                            case 1:
                                wa2 wa2Var = ab2Var3.V0;
                                long j32 = ab2Var3.G0;
                                if (!ab2Var3.s.g()) {
                                    qzc b22 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, ab2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            vub vubVar42 = ab2Var3.C0;
                                            if (vubVar42 != null) {
                                                TLRPC.Photo photo = vubVar42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, ab2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ab2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                uh2 uh2Var = new uh2(bundle);
                                uh2Var.J0(ab2Var3.C0);
                                ab2Var3.presentFragment(uh2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", ab2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                uh2 uh2Var2 = new uh2(bundle2);
                                uh2Var2.J0(ab2Var3.C0);
                                ab2Var3.presentFragment(uh2Var2);
                                break;
                            case 4:
                                ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                                break;
                            case 5:
                                ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                                break;
                            case 6:
                                ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                                break;
                            case 7:
                                ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", ab2Var3.G0);
                                ab2Var3.presentFragment(new mg1(bundle3));
                                break;
                            case 9:
                                ab2Var3.presentFragment(new dc(ab2Var3.G0));
                                break;
                            case 10:
                                e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                                break;
                            case 11:
                                e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                                break;
                            case 12:
                                ab2Var3.v0();
                                break;
                            case 13:
                                e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                                break;
                            case 14:
                                ab2Var3.q0();
                                break;
                            case 15:
                                ab2 ab2Var4 = this.b;
                                qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                                break;
                            case 16:
                                if (nm.L1(ab2Var3)) {
                                    qj6 qj6Var = new qj6(4);
                                    qj6Var.p0 = -ab2Var3.A0;
                                    vub vubVar5 = ab2Var3.C0;
                                    if (vubVar5 != null) {
                                        iub iubVar = vubVar5.location;
                                        if (iubVar instanceof jub) {
                                            qj6Var.L0 = (jub) iubVar;
                                        }
                                    }
                                    qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                    ab2Var3.presentFragment(qj6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = ab2Var3.A0;
                                tfe tfeVar72 = ab2Var3.L;
                                nb2 nb2Var = new nb2(j4, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                                vub vubVar6 = ab2Var3.C0;
                                nb2Var.c0 = vubVar6;
                                if (vubVar6 != null) {
                                    xzb xzbVar = vubVar6.exported_invite;
                                    if (xzbVar != null) {
                                        nb2Var.p0 = xzbVar;
                                    } else {
                                        nb2Var.l0(false);
                                    }
                                }
                                ab2Var3.presentFragment(nb2Var);
                                break;
                            case 18:
                                nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                                nb2Var2.u0 = true;
                                ab2Var3.presentFragment(nb2Var2);
                                break;
                            case 19:
                                long j5 = ab2Var3.A0;
                                dc2 dc2Var = new dc2(null);
                                dc2Var.w = new ArrayList();
                                dc2Var.S = false;
                                dc2Var.T = false;
                                dc2Var.I = j5;
                                tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                                dc2Var.f = O02;
                                dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                                dc2Var.h = ab2Var3.C0;
                                ab2Var3.presentFragment(dc2Var);
                                break;
                            case 20:
                                vr8 vr8Var = new vr8(ab2Var3.A0);
                                vr8Var.s = new sa2(ab2Var3, b42);
                                ab2Var3.presentFragment(vr8Var);
                                break;
                            case 21:
                                ab2Var3.n0();
                                break;
                            case 22:
                                wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                                wi5Var.c = ab2Var3.Q0;
                                wi5Var.p0 = ab2Var3;
                                ab2Var3.presentFragment(wi5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ab2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                                uh2 uh2Var3 = new uh2(bundle4);
                                uh2Var3.J0(ab2Var3.C0);
                                ab2Var3.presentFragment(uh2Var3);
                                break;
                            case 24:
                                xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                                vub vubVar7 = ab2Var3.C0;
                                xq6Var.u0(vubVar7, vubVar7.exported_invite);
                                ab2Var3.presentFragment(xq6Var);
                                break;
                            default:
                                if (!pe2.V(ab2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ab2Var3.A0);
                                    ze2 ze2Var = new ze2(bundle5);
                                    vub vubVar8 = ab2Var3.C0;
                                    ze2Var.b = vubVar8;
                                    if (vubVar8 != null) {
                                        if (ze2Var.a == null) {
                                            ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                        }
                                        ze2Var.d = new ArrayList();
                                        qwb qwbVar = vubVar8.available_reactions;
                                        if (qwbVar instanceof rwb) {
                                            ze2Var.w = (byte) 0;
                                        } else if (qwbVar instanceof swb) {
                                            ze2Var.w = (byte) 2;
                                        } else if (qwbVar instanceof twb) {
                                            twb twbVar = (twb) qwbVar;
                                            while (r9 < twbVar.reactions.size()) {
                                                if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ze2Var.w = (byte) 1;
                                        }
                                    }
                                    ab2Var3.presentFragment(ze2Var);
                                    break;
                                } else {
                                    ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            } else {
                i = i8;
                i2 = -2;
            }
            if (!pe2.V(this.B0) || pe2.Y(this.B0)) {
                context3 = context;
                frameLayout = frameLayout2;
                num = 1;
                ab2Var = this;
            } else {
                long j4 = -this.B0.id;
                num = 1;
                tfe tfeVar12 = new tfe(23, this.resourceProvider, context, false, true);
                context3 = context;
                this.R = tfeVar12;
                cke.Q(tfeVar12, aje.L0(true), cke.M(i), cke.M(aje.c6));
                this.R.n(R.drawable.msg_translate, ki6.L0(2131752394), this.B0.autotranslation);
                final byte b10 = 0;
                getMessagesController().I0().a(j4, new d8f(this) { // from class: na2
                    public final /* synthetic */ ab2 b;

                    {
                        this.b = this;
                    }

                    @Override // d8f
                    public final void a(Object obj) {
                        byte b11 = b10;
                        ab2 ab2Var3 = this.b;
                        ahd ahdVar = (ahd) obj;
                        switch (b11) {
                            case 0:
                                if (ahdVar != null) {
                                    ab2Var3.R.getCheckBox().setIcon(ahdVar.level < ab2Var3.getMessagesController().r4.k2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                ab2Var3.Q0 = ahdVar;
                                break;
                        }
                    }
                });
                this.J.addView(this.R, nqh.o(-1, i2));
                frameLayout = frameLayout2;
                ab2Var = this;
                this.R.setOnClickListener(new uh(this, new boolean[]{false}, j4, (byte) 2));
            }
            if (!ab2Var.N0 && pe2.w(2, ab2Var.B0) && (pe2.T(ab2Var.B0) || ab2Var.B0.creator)) {
                tfe tfeVar13 = new tfe(context3);
                ab2Var.S = tfeVar13;
                cke.Q(tfeVar13, aje.L0(true), cke.M(i), cke.M(aje.c6));
                ab2Var.J.addView(ab2Var.S, nqh.o(-1, i2));
                ab2Var.S.setOnClickListener(new gd1((Object) ab2Var, (Object) context3, (byte) 15));
            }
            if (pe2.n0(ab2Var.B0) && pe2.N(ab2Var.B0) && !pe2.Y(ab2Var.B0)) {
                final byte b11 = 1;
                gj7.w1(ab2Var.currentAccount).I0().a(-ab2Var.B0.id, new d8f(ab2Var) { // from class: na2
                    public final /* synthetic */ ab2 b;

                    {
                        this.b = ab2Var;
                    }

                    @Override // d8f
                    public final void a(Object obj) {
                        byte b112 = b11;
                        ab2 ab2Var3 = this.b;
                        ahd ahdVar = (ahd) obj;
                        switch (b112) {
                            case 0:
                                if (ahdVar != null) {
                                    ab2Var3.R.getCheckBox().setIcon(ahdVar.level < ab2Var3.getMessagesController().r4.k2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                ab2Var3.Q0 = ahdVar;
                                break;
                        }
                    }
                });
                wb8 wb8Var2 = new wb8(ab2Var.currentAccount, -ab2Var.B0.id, ab2Var.getResourceProvider(), context3);
                ab2Var.Q = wb8Var2;
                cke.Q(wb8Var2, aje.L0(true), cke.M(i), cke.M(aje.c6));
                ab2Var.J.addView(ab2Var.Q, nqh.o(-1, i2));
                final byte b12 = 22;
                ab2Var.Q.setOnClickListener(new View.OnClickListener(ab2Var) { // from class: ma2
                    public final /* synthetic */ ab2 b;

                    {
                        this.b = ab2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b12;
                        yt5 yt5Var = null;
                        byte b42 = 4;
                        ab2 ab2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = g59.i(9, "chatMode");
                                i92.putLong("chat_id", ab2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                                ab2Var3.presentFragment(new yv1(i92));
                                break;
                            case 1:
                                wa2 wa2Var = ab2Var3.V0;
                                long j32 = ab2Var3.G0;
                                if (!ab2Var3.s.g()) {
                                    qzc b22 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, ab2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            vub vubVar42 = ab2Var3.C0;
                                            if (vubVar42 != null) {
                                                TLRPC.Photo photo = vubVar42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, ab2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", ab2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                uh2 uh2Var = new uh2(bundle);
                                uh2Var.J0(ab2Var3.C0);
                                ab2Var3.presentFragment(uh2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", ab2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                uh2 uh2Var2 = new uh2(bundle2);
                                uh2Var2.J0(ab2Var3.C0);
                                ab2Var3.presentFragment(uh2Var2);
                                break;
                            case 4:
                                ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                                break;
                            case 5:
                                ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                                break;
                            case 6:
                                ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                                break;
                            case 7:
                                ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", ab2Var3.G0);
                                ab2Var3.presentFragment(new mg1(bundle3));
                                break;
                            case 9:
                                ab2Var3.presentFragment(new dc(ab2Var3.G0));
                                break;
                            case 10:
                                e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                                break;
                            case 11:
                                e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                                break;
                            case 12:
                                ab2Var3.v0();
                                break;
                            case 13:
                                e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                                break;
                            case 14:
                                ab2Var3.q0();
                                break;
                            case 15:
                                ab2 ab2Var4 = this.b;
                                qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                                break;
                            case 16:
                                if (nm.L1(ab2Var3)) {
                                    qj6 qj6Var = new qj6(4);
                                    qj6Var.p0 = -ab2Var3.A0;
                                    vub vubVar5 = ab2Var3.C0;
                                    if (vubVar5 != null) {
                                        iub iubVar = vubVar5.location;
                                        if (iubVar instanceof jub) {
                                            qj6Var.L0 = (jub) iubVar;
                                        }
                                    }
                                    qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                    ab2Var3.presentFragment(qj6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j42 = ab2Var3.A0;
                                tfe tfeVar72 = ab2Var3.L;
                                nb2 nb2Var = new nb2(j42, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                                vub vubVar6 = ab2Var3.C0;
                                nb2Var.c0 = vubVar6;
                                if (vubVar6 != null) {
                                    xzb xzbVar = vubVar6.exported_invite;
                                    if (xzbVar != null) {
                                        nb2Var.p0 = xzbVar;
                                    } else {
                                        nb2Var.l0(false);
                                    }
                                }
                                ab2Var3.presentFragment(nb2Var);
                                break;
                            case 18:
                                nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                                nb2Var2.u0 = true;
                                ab2Var3.presentFragment(nb2Var2);
                                break;
                            case 19:
                                long j5 = ab2Var3.A0;
                                dc2 dc2Var = new dc2(null);
                                dc2Var.w = new ArrayList();
                                dc2Var.S = false;
                                dc2Var.T = false;
                                dc2Var.I = j5;
                                tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                                dc2Var.f = O02;
                                dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                                dc2Var.h = ab2Var3.C0;
                                ab2Var3.presentFragment(dc2Var);
                                break;
                            case 20:
                                vr8 vr8Var = new vr8(ab2Var3.A0);
                                vr8Var.s = new sa2(ab2Var3, b42);
                                ab2Var3.presentFragment(vr8Var);
                                break;
                            case 21:
                                ab2Var3.n0();
                                break;
                            case 22:
                                wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                                wi5Var.c = ab2Var3.Q0;
                                wi5Var.p0 = ab2Var3;
                                ab2Var3.presentFragment(wi5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", ab2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                                uh2 uh2Var3 = new uh2(bundle4);
                                uh2Var3.J0(ab2Var3.C0);
                                ab2Var3.presentFragment(uh2Var3);
                                break;
                            case 24:
                                xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                                vub vubVar7 = ab2Var3.C0;
                                xq6Var.u0(vubVar7, vubVar7.exported_invite);
                                ab2Var3.presentFragment(xq6Var);
                                break;
                            default:
                                if (!pe2.V(ab2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", ab2Var3.A0);
                                    ze2 ze2Var = new ze2(bundle5);
                                    vub vubVar8 = ab2Var3.C0;
                                    ze2Var.b = vubVar8;
                                    if (vubVar8 != null) {
                                        if (ze2Var.a == null) {
                                            ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                        }
                                        ze2Var.d = new ArrayList();
                                        qwb qwbVar = vubVar8.available_reactions;
                                        if (qwbVar instanceof rwb) {
                                            ze2Var.w = (byte) 0;
                                        } else if (qwbVar instanceof swb) {
                                            ze2Var.w = (byte) 2;
                                        } else if (qwbVar instanceof twb) {
                                            twb twbVar = (twb) qwbVar;
                                            while (r9 < twbVar.reactions.size()) {
                                                if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ze2Var.w = (byte) 1;
                                        }
                                    }
                                    ab2Var3.presentFragment(ze2Var);
                                    break;
                                } else {
                                    ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            }
            if (ab2Var.N0 || !ab2Var.B0.creator) {
                context2 = context;
            } else {
                tfe tfeVar14 = new tfe(23, null, context, false, true);
                context2 = context;
                ab2Var.V = tfeVar14;
                cke.Q(tfeVar14, aje.L0(true), cke.M(i), cke.M(aje.c6));
                ab2Var.V.n(R.drawable.msg_topics, ki6.L0(2131752206), ab2Var.J0);
                ab2Var.V.getCheckBox().setIcon(ab2Var.K0 ? 0 : R.drawable.permission_locked);
                ab2Var.J.addView(ab2Var.V, nqh.c(-2.0f, -1));
                ab2Var.V.setOnClickListener(new gd1((Object) ab2Var, (Object) frameLayout, (byte) 16));
            }
            ab2Var.B0();
        } else {
            i = i8;
            i2 = -2;
            context2 = context;
            num = 1;
            ab2Var = this;
        }
        ab2Var.simpleActionBar.E();
        if (ab2Var.H0 == null && !pe2.d(ab2Var.B0) && ab2Var.S == null) {
            yjeVar = null;
        } else {
            yjeVar = null;
            ab2Var.a = ab2Var.simpleActionBar.D(1, ki6.L0(2131745508), null, null);
        }
        if (ab2Var.L == null && ab2Var.S == null && ab2Var.M == null && ab2Var.N == null && ab2Var.O == null && ab2Var.V == null) {
            i3 = -1;
        } else {
            jge jgeVar = new jge(12, ab2Var.resourceProvider, context2);
            ab2Var.U = jgeVar;
            if (ab2Var.V != null) {
                jgeVar.setText(ki6.L0(2131750506));
            } else {
                jgeVar.setFixedSize(12);
            }
            i3 = -1;
            t1Var.addView(ab2Var.U, nqh.o(-1, i2));
        }
        LinearLayout linearLayout6 = new LinearLayout(context2);
        ab2Var.W = linearLayout6;
        linearLayout6.setOrientation(1);
        t1Var.addView(ab2Var.W, nqh.o(i3, i2));
        if (ab2Var.B0 != null) {
            tfe tfeVar15 = new tfe(context2);
            ab2Var.c0 = tfeVar15;
            wu9 L0 = aje.L0(false);
            int i11 = aje.c6;
            cke.Q(tfeVar15, L0, yjeVar, cke.M(i11));
            tfe tfeVar16 = ab2Var.c0;
            if (!pe2.T(ab2Var.B0)) {
                tub tubVar6 = ab2Var.B0;
                if (!tubVar6.creator && (!pe2.N(tubVar6) || !pe2.d(ab2Var.B0))) {
                    i5 = 8;
                    tfeVar16.setVisibility(i5);
                    final byte b13 = 23;
                    ab2Var.c0.setOnClickListener(new View.OnClickListener(ab2Var) { // from class: ma2
                        public final /* synthetic */ ab2 b;

                        {
                            this.b = ab2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b13;
                            yt5 yt5Var = null;
                            byte b42 = 4;
                            ab2 ab2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = g59.i(9, "chatMode");
                                    i92.putLong("chat_id", ab2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                                    ab2Var3.presentFragment(new yv1(i92));
                                    break;
                                case 1:
                                    wa2 wa2Var = ab2Var3.V0;
                                    long j32 = ab2Var3.G0;
                                    if (!ab2Var3.s.g()) {
                                        qzc b22 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, ab2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                vub vubVar42 = ab2Var3.C0;
                                                if (vubVar42 != null) {
                                                    TLRPC.Photo photo = vubVar42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, ab2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ab2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    uh2 uh2Var = new uh2(bundle);
                                    uh2Var.J0(ab2Var3.C0);
                                    ab2Var3.presentFragment(uh2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ab2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    uh2 uh2Var2 = new uh2(bundle2);
                                    uh2Var2.J0(ab2Var3.C0);
                                    ab2Var3.presentFragment(uh2Var2);
                                    break;
                                case 4:
                                    ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                                    break;
                                case 5:
                                    ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                                    break;
                                case 6:
                                    ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                                    break;
                                case 7:
                                    ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ab2Var3.G0);
                                    ab2Var3.presentFragment(new mg1(bundle3));
                                    break;
                                case 9:
                                    ab2Var3.presentFragment(new dc(ab2Var3.G0));
                                    break;
                                case 10:
                                    e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    ab2Var3.v0();
                                    break;
                                case 13:
                                    e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                                    break;
                                case 14:
                                    ab2Var3.q0();
                                    break;
                                case 15:
                                    ab2 ab2Var4 = this.b;
                                    qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (nm.L1(ab2Var3)) {
                                        qj6 qj6Var = new qj6(4);
                                        qj6Var.p0 = -ab2Var3.A0;
                                        vub vubVar5 = ab2Var3.C0;
                                        if (vubVar5 != null) {
                                            iub iubVar = vubVar5.location;
                                            if (iubVar instanceof jub) {
                                                qj6Var.L0 = (jub) iubVar;
                                            }
                                        }
                                        qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                        ab2Var3.presentFragment(qj6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = ab2Var3.A0;
                                    tfe tfeVar72 = ab2Var3.L;
                                    nb2 nb2Var = new nb2(j42, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                                    vub vubVar6 = ab2Var3.C0;
                                    nb2Var.c0 = vubVar6;
                                    if (vubVar6 != null) {
                                        xzb xzbVar = vubVar6.exported_invite;
                                        if (xzbVar != null) {
                                            nb2Var.p0 = xzbVar;
                                        } else {
                                            nb2Var.l0(false);
                                        }
                                    }
                                    ab2Var3.presentFragment(nb2Var);
                                    break;
                                case 18:
                                    nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                                    nb2Var2.u0 = true;
                                    ab2Var3.presentFragment(nb2Var2);
                                    break;
                                case 19:
                                    long j5 = ab2Var3.A0;
                                    dc2 dc2Var = new dc2(null);
                                    dc2Var.w = new ArrayList();
                                    dc2Var.S = false;
                                    dc2Var.T = false;
                                    dc2Var.I = j5;
                                    tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                                    dc2Var.f = O02;
                                    dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                                    dc2Var.h = ab2Var3.C0;
                                    ab2Var3.presentFragment(dc2Var);
                                    break;
                                case 20:
                                    vr8 vr8Var = new vr8(ab2Var3.A0);
                                    vr8Var.s = new sa2(ab2Var3, b42);
                                    ab2Var3.presentFragment(vr8Var);
                                    break;
                                case 21:
                                    ab2Var3.n0();
                                    break;
                                case 22:
                                    wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                                    wi5Var.c = ab2Var3.Q0;
                                    wi5Var.p0 = ab2Var3;
                                    ab2Var3.presentFragment(wi5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ab2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                                    uh2 uh2Var3 = new uh2(bundle4);
                                    uh2Var3.J0(ab2Var3.C0);
                                    ab2Var3.presentFragment(uh2Var3);
                                    break;
                                case 24:
                                    xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                                    vub vubVar7 = ab2Var3.C0;
                                    xq6Var.u0(vubVar7, vubVar7.exported_invite);
                                    ab2Var3.presentFragment(xq6Var);
                                    break;
                                default:
                                    if (!pe2.V(ab2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ab2Var3.A0);
                                        ze2 ze2Var = new ze2(bundle5);
                                        vub vubVar8 = ab2Var3.C0;
                                        ze2Var.b = vubVar8;
                                        if (vubVar8 != null) {
                                            if (ze2Var.a == null) {
                                                ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                            }
                                            ze2Var.d = new ArrayList();
                                            qwb qwbVar = vubVar8.available_reactions;
                                            if (qwbVar instanceof rwb) {
                                                ze2Var.w = (byte) 0;
                                            } else if (qwbVar instanceof swb) {
                                                ze2Var.w = (byte) 2;
                                            } else if (qwbVar instanceof twb) {
                                                twb twbVar = (twb) qwbVar;
                                                while (r9 < twbVar.reactions.size()) {
                                                    if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ze2Var.w = (byte) 1;
                                            }
                                        }
                                        ab2Var3.presentFragment(ze2Var);
                                        break;
                                    } else {
                                        ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    tfe tfeVar17 = new tfe(context2);
                    ab2Var.a0 = tfeVar17;
                    cke.Q(tfeVar17, aje.L0(false), yjeVar, cke.M(i11));
                    final byte b14 = 24;
                    ab2Var.a0.setOnClickListener(new View.OnClickListener(ab2Var) { // from class: ma2
                        public final /* synthetic */ ab2 b;

                        {
                            this.b = ab2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b14;
                            yt5 yt5Var = null;
                            byte b42 = 4;
                            ab2 ab2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = g59.i(9, "chatMode");
                                    i92.putLong("chat_id", ab2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                                    ab2Var3.presentFragment(new yv1(i92));
                                    break;
                                case 1:
                                    wa2 wa2Var = ab2Var3.V0;
                                    long j32 = ab2Var3.G0;
                                    if (!ab2Var3.s.g()) {
                                        qzc b22 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, ab2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                vub vubVar42 = ab2Var3.C0;
                                                if (vubVar42 != null) {
                                                    TLRPC.Photo photo = vubVar42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, ab2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ab2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    uh2 uh2Var = new uh2(bundle);
                                    uh2Var.J0(ab2Var3.C0);
                                    ab2Var3.presentFragment(uh2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ab2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    uh2 uh2Var2 = new uh2(bundle2);
                                    uh2Var2.J0(ab2Var3.C0);
                                    ab2Var3.presentFragment(uh2Var2);
                                    break;
                                case 4:
                                    ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                                    break;
                                case 5:
                                    ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                                    break;
                                case 6:
                                    ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                                    break;
                                case 7:
                                    ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ab2Var3.G0);
                                    ab2Var3.presentFragment(new mg1(bundle3));
                                    break;
                                case 9:
                                    ab2Var3.presentFragment(new dc(ab2Var3.G0));
                                    break;
                                case 10:
                                    e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    ab2Var3.v0();
                                    break;
                                case 13:
                                    e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                                    break;
                                case 14:
                                    ab2Var3.q0();
                                    break;
                                case 15:
                                    ab2 ab2Var4 = this.b;
                                    qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (nm.L1(ab2Var3)) {
                                        qj6 qj6Var = new qj6(4);
                                        qj6Var.p0 = -ab2Var3.A0;
                                        vub vubVar5 = ab2Var3.C0;
                                        if (vubVar5 != null) {
                                            iub iubVar = vubVar5.location;
                                            if (iubVar instanceof jub) {
                                                qj6Var.L0 = (jub) iubVar;
                                            }
                                        }
                                        qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                        ab2Var3.presentFragment(qj6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = ab2Var3.A0;
                                    tfe tfeVar72 = ab2Var3.L;
                                    nb2 nb2Var = new nb2(j42, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                                    vub vubVar6 = ab2Var3.C0;
                                    nb2Var.c0 = vubVar6;
                                    if (vubVar6 != null) {
                                        xzb xzbVar = vubVar6.exported_invite;
                                        if (xzbVar != null) {
                                            nb2Var.p0 = xzbVar;
                                        } else {
                                            nb2Var.l0(false);
                                        }
                                    }
                                    ab2Var3.presentFragment(nb2Var);
                                    break;
                                case 18:
                                    nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                                    nb2Var2.u0 = true;
                                    ab2Var3.presentFragment(nb2Var2);
                                    break;
                                case 19:
                                    long j5 = ab2Var3.A0;
                                    dc2 dc2Var = new dc2(null);
                                    dc2Var.w = new ArrayList();
                                    dc2Var.S = false;
                                    dc2Var.T = false;
                                    dc2Var.I = j5;
                                    tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                                    dc2Var.f = O02;
                                    dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                                    dc2Var.h = ab2Var3.C0;
                                    ab2Var3.presentFragment(dc2Var);
                                    break;
                                case 20:
                                    vr8 vr8Var = new vr8(ab2Var3.A0);
                                    vr8Var.s = new sa2(ab2Var3, b42);
                                    ab2Var3.presentFragment(vr8Var);
                                    break;
                                case 21:
                                    ab2Var3.n0();
                                    break;
                                case 22:
                                    wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                                    wi5Var.c = ab2Var3.Q0;
                                    wi5Var.p0 = ab2Var3;
                                    ab2Var3.presentFragment(wi5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ab2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                                    uh2 uh2Var3 = new uh2(bundle4);
                                    uh2Var3.J0(ab2Var3.C0);
                                    ab2Var3.presentFragment(uh2Var3);
                                    break;
                                case 24:
                                    xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                                    vub vubVar7 = ab2Var3.C0;
                                    xq6Var.u0(vubVar7, vubVar7.exported_invite);
                                    ab2Var3.presentFragment(xq6Var);
                                    break;
                                default:
                                    if (!pe2.V(ab2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ab2Var3.A0);
                                        ze2 ze2Var = new ze2(bundle5);
                                        vub vubVar8 = ab2Var3.C0;
                                        ze2Var.b = vubVar8;
                                        if (vubVar8 != null) {
                                            if (ze2Var.a == null) {
                                                ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                            }
                                            ze2Var.d = new ArrayList();
                                            qwb qwbVar = vubVar8.available_reactions;
                                            if (qwbVar instanceof rwb) {
                                                ze2Var.w = (byte) 0;
                                            } else if (qwbVar instanceof swb) {
                                                ze2Var.w = (byte) 2;
                                            } else if (qwbVar instanceof twb) {
                                                twb twbVar = (twb) qwbVar;
                                                while (r9 < twbVar.reactions.size()) {
                                                    if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ze2Var.w = (byte) 1;
                                            }
                                        }
                                        ab2Var3.presentFragment(ze2Var);
                                        break;
                                    } else {
                                        ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    tfe tfeVar18 = new tfe(context2);
                    ab2Var.T = tfeVar18;
                    cke.Q(tfeVar18, aje.L0(false), yjeVar, cke.M(i11));
                    final byte b15 = 25;
                    ab2Var.T.setOnClickListener(new View.OnClickListener(ab2Var) { // from class: ma2
                        public final /* synthetic */ ab2 b;

                        {
                            this.b = ab2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b15;
                            yt5 yt5Var = null;
                            byte b42 = 4;
                            ab2 ab2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = g59.i(9, "chatMode");
                                    i92.putLong("chat_id", ab2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                                    ab2Var3.presentFragment(new yv1(i92));
                                    break;
                                case 1:
                                    wa2 wa2Var = ab2Var3.V0;
                                    long j32 = ab2Var3.G0;
                                    if (!ab2Var3.s.g()) {
                                        qzc b22 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, ab2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                vub vubVar42 = ab2Var3.C0;
                                                if (vubVar42 != null) {
                                                    TLRPC.Photo photo = vubVar42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, ab2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ab2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    uh2 uh2Var = new uh2(bundle);
                                    uh2Var.J0(ab2Var3.C0);
                                    ab2Var3.presentFragment(uh2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ab2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    uh2 uh2Var2 = new uh2(bundle2);
                                    uh2Var2.J0(ab2Var3.C0);
                                    ab2Var3.presentFragment(uh2Var2);
                                    break;
                                case 4:
                                    ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                                    break;
                                case 5:
                                    ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                                    break;
                                case 6:
                                    ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                                    break;
                                case 7:
                                    ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ab2Var3.G0);
                                    ab2Var3.presentFragment(new mg1(bundle3));
                                    break;
                                case 9:
                                    ab2Var3.presentFragment(new dc(ab2Var3.G0));
                                    break;
                                case 10:
                                    e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    ab2Var3.v0();
                                    break;
                                case 13:
                                    e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                                    break;
                                case 14:
                                    ab2Var3.q0();
                                    break;
                                case 15:
                                    ab2 ab2Var4 = this.b;
                                    qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (nm.L1(ab2Var3)) {
                                        qj6 qj6Var = new qj6(4);
                                        qj6Var.p0 = -ab2Var3.A0;
                                        vub vubVar5 = ab2Var3.C0;
                                        if (vubVar5 != null) {
                                            iub iubVar = vubVar5.location;
                                            if (iubVar instanceof jub) {
                                                qj6Var.L0 = (jub) iubVar;
                                            }
                                        }
                                        qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                        ab2Var3.presentFragment(qj6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = ab2Var3.A0;
                                    tfe tfeVar72 = ab2Var3.L;
                                    nb2 nb2Var = new nb2(j42, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                                    vub vubVar6 = ab2Var3.C0;
                                    nb2Var.c0 = vubVar6;
                                    if (vubVar6 != null) {
                                        xzb xzbVar = vubVar6.exported_invite;
                                        if (xzbVar != null) {
                                            nb2Var.p0 = xzbVar;
                                        } else {
                                            nb2Var.l0(false);
                                        }
                                    }
                                    ab2Var3.presentFragment(nb2Var);
                                    break;
                                case 18:
                                    nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                                    nb2Var2.u0 = true;
                                    ab2Var3.presentFragment(nb2Var2);
                                    break;
                                case 19:
                                    long j5 = ab2Var3.A0;
                                    dc2 dc2Var = new dc2(null);
                                    dc2Var.w = new ArrayList();
                                    dc2Var.S = false;
                                    dc2Var.T = false;
                                    dc2Var.I = j5;
                                    tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                                    dc2Var.f = O02;
                                    dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                                    dc2Var.h = ab2Var3.C0;
                                    ab2Var3.presentFragment(dc2Var);
                                    break;
                                case 20:
                                    vr8 vr8Var = new vr8(ab2Var3.A0);
                                    vr8Var.s = new sa2(ab2Var3, b42);
                                    ab2Var3.presentFragment(vr8Var);
                                    break;
                                case 21:
                                    ab2Var3.n0();
                                    break;
                                case 22:
                                    wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                                    wi5Var.c = ab2Var3.Q0;
                                    wi5Var.p0 = ab2Var3;
                                    ab2Var3.presentFragment(wi5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ab2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                                    uh2 uh2Var3 = new uh2(bundle4);
                                    uh2Var3.J0(ab2Var3.C0);
                                    ab2Var3.presentFragment(uh2Var3);
                                    break;
                                case 24:
                                    xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                                    vub vubVar7 = ab2Var3.C0;
                                    xq6Var.u0(vubVar7, vubVar7.exported_invite);
                                    ab2Var3.presentFragment(xq6Var);
                                    break;
                                default:
                                    if (!pe2.V(ab2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ab2Var3.A0);
                                        ze2 ze2Var = new ze2(bundle5);
                                        vub vubVar8 = ab2Var3.C0;
                                        ze2Var.b = vubVar8;
                                        if (vubVar8 != null) {
                                            if (ze2Var.a == null) {
                                                ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                            }
                                            ze2Var.d = new ArrayList();
                                            qwb qwbVar = vubVar8.available_reactions;
                                            if (qwbVar instanceof rwb) {
                                                ze2Var.w = (byte) 0;
                                            } else if (qwbVar instanceof swb) {
                                                ze2Var.w = (byte) 2;
                                            } else if (qwbVar instanceof twb) {
                                                twb twbVar = (twb) qwbVar;
                                                while (r9 < twbVar.reactions.size()) {
                                                    if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ze2Var.w = (byte) 1;
                                            }
                                        }
                                        ab2Var3.presentFragment(ze2Var);
                                        break;
                                    } else {
                                        ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    if (pe2.y(28, ab2Var.B0)) {
                        z3 = false;
                    } else {
                        tfe tfeVar19 = new tfe(context2);
                        ab2Var.j0 = tfeVar19;
                        z3 = false;
                        cke.Q(tfeVar19, aje.L0(false), yjeVar, cke.M(i11));
                        tfe tfeVar20 = ab2Var.j0;
                        final boolean z10 = false ? 1 : 0;
                        tfeVar20.setOnClickListener(new View.OnClickListener(ab2Var) { // from class: ma2
                            public final /* synthetic */ ab2 b;

                            {
                                this.b = ab2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = z10;
                                yt5 yt5Var = null;
                                byte b42 = 4;
                                ab2 ab2Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle i92 = g59.i(9, "chatMode");
                                        i92.putLong("chat_id", ab2Var3.A0);
                                        i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                                        ab2Var3.presentFragment(new yv1(i92));
                                        break;
                                    case 1:
                                        wa2 wa2Var = ab2Var3.V0;
                                        long j32 = ab2Var3.G0;
                                        if (!ab2Var3.s.g()) {
                                            qzc b22 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                            if (b22 == null) {
                                                tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                                TLRPC.ChatPhoto chatPhoto = O0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, ab2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    vub vubVar42 = ab2Var3.C0;
                                                    if (vubVar42 != null) {
                                                        TLRPC.Photo photo = vubVar42.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, ab2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", ab2Var3.A0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        uh2 uh2Var = new uh2(bundle);
                                        uh2Var.J0(ab2Var3.C0);
                                        ab2Var3.presentFragment(uh2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", ab2Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        uh2 uh2Var2 = new uh2(bundle2);
                                        uh2Var2.J0(ab2Var3.C0);
                                        ab2Var3.presentFragment(uh2Var2);
                                        break;
                                    case 4:
                                        ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                                        break;
                                    case 5:
                                        ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                                        break;
                                    case 6:
                                        ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                                        break;
                                    case 7:
                                        ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", ab2Var3.G0);
                                        ab2Var3.presentFragment(new mg1(bundle3));
                                        break;
                                    case 9:
                                        ab2Var3.presentFragment(new dc(ab2Var3.G0));
                                        break;
                                    case 10:
                                        e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                                        break;
                                    case 11:
                                        e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                                        break;
                                    case 12:
                                        ab2Var3.v0();
                                        break;
                                    case 13:
                                        e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                                        break;
                                    case 14:
                                        ab2Var3.q0();
                                        break;
                                    case 15:
                                        ab2 ab2Var4 = this.b;
                                        qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (nm.L1(ab2Var3)) {
                                            qj6 qj6Var = new qj6(4);
                                            qj6Var.p0 = -ab2Var3.A0;
                                            vub vubVar5 = ab2Var3.C0;
                                            if (vubVar5 != null) {
                                                iub iubVar = vubVar5.location;
                                                if (iubVar instanceof jub) {
                                                    qj6Var.L0 = (jub) iubVar;
                                                }
                                            }
                                            qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                            ab2Var3.presentFragment(qj6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j42 = ab2Var3.A0;
                                        tfe tfeVar72 = ab2Var3.L;
                                        nb2 nb2Var = new nb2(j42, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                                        vub vubVar6 = ab2Var3.C0;
                                        nb2Var.c0 = vubVar6;
                                        if (vubVar6 != null) {
                                            xzb xzbVar = vubVar6.exported_invite;
                                            if (xzbVar != null) {
                                                nb2Var.p0 = xzbVar;
                                            } else {
                                                nb2Var.l0(false);
                                            }
                                        }
                                        ab2Var3.presentFragment(nb2Var);
                                        break;
                                    case 18:
                                        nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                                        nb2Var2.u0 = true;
                                        ab2Var3.presentFragment(nb2Var2);
                                        break;
                                    case 19:
                                        long j5 = ab2Var3.A0;
                                        dc2 dc2Var = new dc2(null);
                                        dc2Var.w = new ArrayList();
                                        dc2Var.S = false;
                                        dc2Var.T = false;
                                        dc2Var.I = j5;
                                        tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                                        dc2Var.f = O02;
                                        dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                                        dc2Var.h = ab2Var3.C0;
                                        ab2Var3.presentFragment(dc2Var);
                                        break;
                                    case 20:
                                        vr8 vr8Var = new vr8(ab2Var3.A0);
                                        vr8Var.s = new sa2(ab2Var3, b42);
                                        ab2Var3.presentFragment(vr8Var);
                                        break;
                                    case 21:
                                        ab2Var3.n0();
                                        break;
                                    case 22:
                                        wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                                        wi5Var.c = ab2Var3.Q0;
                                        wi5Var.p0 = ab2Var3;
                                        ab2Var3.presentFragment(wi5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", ab2Var3.A0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                                        uh2 uh2Var3 = new uh2(bundle4);
                                        uh2Var3.J0(ab2Var3.C0);
                                        ab2Var3.presentFragment(uh2Var3);
                                        break;
                                    case 24:
                                        xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                                        vub vubVar7 = ab2Var3.C0;
                                        xq6Var.u0(vubVar7, vubVar7.exported_invite);
                                        ab2Var3.presentFragment(xq6Var);
                                        break;
                                    default:
                                        if (!pe2.V(ab2Var3.B0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", ab2Var3.A0);
                                            ze2 ze2Var = new ze2(bundle5);
                                            vub vubVar8 = ab2Var3.C0;
                                            ze2Var.b = vubVar8;
                                            if (vubVar8 != null) {
                                                if (ze2Var.a == null) {
                                                    ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                                }
                                                ze2Var.d = new ArrayList();
                                                qwb qwbVar = vubVar8.available_reactions;
                                                if (qwbVar instanceof rwb) {
                                                    ze2Var.w = (byte) 0;
                                                } else if (qwbVar instanceof swb) {
                                                    ze2Var.w = (byte) 2;
                                                } else if (qwbVar instanceof twb) {
                                                    twb twbVar = (twb) qwbVar;
                                                    while (r9 < twbVar.reactions.size()) {
                                                        if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ze2Var.w = (byte) 1;
                                                }
                                            }
                                            ab2Var3.presentFragment(ze2Var);
                                            break;
                                        } else {
                                            ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                            break;
                                        }
                                }
                            }
                        });
                        ab2Var.l0();
                    }
                    tfe tfeVar21 = new tfe(context2);
                    ab2Var.b0 = tfeVar21;
                    cke.Q(tfeVar21, aje.L0(z3), yjeVar, cke.M(i11));
                    final byte b16 = 2;
                    ab2Var.b0.setOnClickListener(new View.OnClickListener(ab2Var) { // from class: ma2
                        public final /* synthetic */ ab2 b;

                        {
                            this.b = ab2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b16;
                            yt5 yt5Var = null;
                            byte b42 = 4;
                            ab2 ab2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = g59.i(9, "chatMode");
                                    i92.putLong("chat_id", ab2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                                    ab2Var3.presentFragment(new yv1(i92));
                                    break;
                                case 1:
                                    wa2 wa2Var = ab2Var3.V0;
                                    long j32 = ab2Var3.G0;
                                    if (!ab2Var3.s.g()) {
                                        qzc b22 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, ab2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                vub vubVar42 = ab2Var3.C0;
                                                if (vubVar42 != null) {
                                                    TLRPC.Photo photo = vubVar42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, ab2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ab2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    uh2 uh2Var = new uh2(bundle);
                                    uh2Var.J0(ab2Var3.C0);
                                    ab2Var3.presentFragment(uh2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ab2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    uh2 uh2Var2 = new uh2(bundle2);
                                    uh2Var2.J0(ab2Var3.C0);
                                    ab2Var3.presentFragment(uh2Var2);
                                    break;
                                case 4:
                                    ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                                    break;
                                case 5:
                                    ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                                    break;
                                case 6:
                                    ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                                    break;
                                case 7:
                                    ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ab2Var3.G0);
                                    ab2Var3.presentFragment(new mg1(bundle3));
                                    break;
                                case 9:
                                    ab2Var3.presentFragment(new dc(ab2Var3.G0));
                                    break;
                                case 10:
                                    e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    ab2Var3.v0();
                                    break;
                                case 13:
                                    e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                                    break;
                                case 14:
                                    ab2Var3.q0();
                                    break;
                                case 15:
                                    ab2 ab2Var4 = this.b;
                                    qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (nm.L1(ab2Var3)) {
                                        qj6 qj6Var = new qj6(4);
                                        qj6Var.p0 = -ab2Var3.A0;
                                        vub vubVar5 = ab2Var3.C0;
                                        if (vubVar5 != null) {
                                            iub iubVar = vubVar5.location;
                                            if (iubVar instanceof jub) {
                                                qj6Var.L0 = (jub) iubVar;
                                            }
                                        }
                                        qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                        ab2Var3.presentFragment(qj6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = ab2Var3.A0;
                                    tfe tfeVar72 = ab2Var3.L;
                                    nb2 nb2Var = new nb2(j42, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                                    vub vubVar6 = ab2Var3.C0;
                                    nb2Var.c0 = vubVar6;
                                    if (vubVar6 != null) {
                                        xzb xzbVar = vubVar6.exported_invite;
                                        if (xzbVar != null) {
                                            nb2Var.p0 = xzbVar;
                                        } else {
                                            nb2Var.l0(false);
                                        }
                                    }
                                    ab2Var3.presentFragment(nb2Var);
                                    break;
                                case 18:
                                    nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                                    nb2Var2.u0 = true;
                                    ab2Var3.presentFragment(nb2Var2);
                                    break;
                                case 19:
                                    long j5 = ab2Var3.A0;
                                    dc2 dc2Var = new dc2(null);
                                    dc2Var.w = new ArrayList();
                                    dc2Var.S = false;
                                    dc2Var.T = false;
                                    dc2Var.I = j5;
                                    tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                                    dc2Var.f = O02;
                                    dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                                    dc2Var.h = ab2Var3.C0;
                                    ab2Var3.presentFragment(dc2Var);
                                    break;
                                case 20:
                                    vr8 vr8Var = new vr8(ab2Var3.A0);
                                    vr8Var.s = new sa2(ab2Var3, b42);
                                    ab2Var3.presentFragment(vr8Var);
                                    break;
                                case 21:
                                    ab2Var3.n0();
                                    break;
                                case 22:
                                    wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                                    wi5Var.c = ab2Var3.Q0;
                                    wi5Var.p0 = ab2Var3;
                                    ab2Var3.presentFragment(wi5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ab2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                                    uh2 uh2Var3 = new uh2(bundle4);
                                    uh2Var3.J0(ab2Var3.C0);
                                    ab2Var3.presentFragment(uh2Var3);
                                    break;
                                case 24:
                                    xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                                    vub vubVar7 = ab2Var3.C0;
                                    xq6Var.u0(vubVar7, vubVar7.exported_invite);
                                    ab2Var3.presentFragment(xq6Var);
                                    break;
                                default:
                                    if (!pe2.V(ab2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ab2Var3.A0);
                                        ze2 ze2Var = new ze2(bundle5);
                                        vub vubVar8 = ab2Var3.C0;
                                        ze2Var.b = vubVar8;
                                        if (vubVar8 != null) {
                                            if (ze2Var.a == null) {
                                                ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                            }
                                            ze2Var.d = new ArrayList();
                                            qwb qwbVar = vubVar8.available_reactions;
                                            if (qwbVar instanceof rwb) {
                                                ze2Var.w = (byte) 0;
                                            } else if (qwbVar instanceof swb) {
                                                ze2Var.w = (byte) 2;
                                            } else if (qwbVar instanceof twb) {
                                                twb twbVar = (twb) qwbVar;
                                                while (r9 < twbVar.reactions.size()) {
                                                    if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ze2Var.w = (byte) 1;
                                            }
                                        }
                                        ab2Var3.presentFragment(ze2Var);
                                        break;
                                    } else {
                                        ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    tfe tfeVar22 = new tfe(context2);
                    ab2Var.Y = tfeVar22;
                    cke.Q(tfeVar22, aje.L0(z3), yjeVar, cke.M(i11));
                    final byte b17 = 3;
                    ab2Var.Y.setOnClickListener(new View.OnClickListener(ab2Var) { // from class: ma2
                        public final /* synthetic */ ab2 b;

                        {
                            this.b = ab2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b17;
                            yt5 yt5Var = null;
                            byte b42 = 4;
                            ab2 ab2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = g59.i(9, "chatMode");
                                    i92.putLong("chat_id", ab2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                                    ab2Var3.presentFragment(new yv1(i92));
                                    break;
                                case 1:
                                    wa2 wa2Var = ab2Var3.V0;
                                    long j32 = ab2Var3.G0;
                                    if (!ab2Var3.s.g()) {
                                        qzc b22 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, ab2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                vub vubVar42 = ab2Var3.C0;
                                                if (vubVar42 != null) {
                                                    TLRPC.Photo photo = vubVar42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, ab2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ab2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    uh2 uh2Var = new uh2(bundle);
                                    uh2Var.J0(ab2Var3.C0);
                                    ab2Var3.presentFragment(uh2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ab2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    uh2 uh2Var2 = new uh2(bundle2);
                                    uh2Var2.J0(ab2Var3.C0);
                                    ab2Var3.presentFragment(uh2Var2);
                                    break;
                                case 4:
                                    ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                                    break;
                                case 5:
                                    ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                                    break;
                                case 6:
                                    ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                                    break;
                                case 7:
                                    ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ab2Var3.G0);
                                    ab2Var3.presentFragment(new mg1(bundle3));
                                    break;
                                case 9:
                                    ab2Var3.presentFragment(new dc(ab2Var3.G0));
                                    break;
                                case 10:
                                    e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    ab2Var3.v0();
                                    break;
                                case 13:
                                    e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                                    break;
                                case 14:
                                    ab2Var3.q0();
                                    break;
                                case 15:
                                    ab2 ab2Var4 = this.b;
                                    qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (nm.L1(ab2Var3)) {
                                        qj6 qj6Var = new qj6(4);
                                        qj6Var.p0 = -ab2Var3.A0;
                                        vub vubVar5 = ab2Var3.C0;
                                        if (vubVar5 != null) {
                                            iub iubVar = vubVar5.location;
                                            if (iubVar instanceof jub) {
                                                qj6Var.L0 = (jub) iubVar;
                                            }
                                        }
                                        qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                        ab2Var3.presentFragment(qj6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = ab2Var3.A0;
                                    tfe tfeVar72 = ab2Var3.L;
                                    nb2 nb2Var = new nb2(j42, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                                    vub vubVar6 = ab2Var3.C0;
                                    nb2Var.c0 = vubVar6;
                                    if (vubVar6 != null) {
                                        xzb xzbVar = vubVar6.exported_invite;
                                        if (xzbVar != null) {
                                            nb2Var.p0 = xzbVar;
                                        } else {
                                            nb2Var.l0(false);
                                        }
                                    }
                                    ab2Var3.presentFragment(nb2Var);
                                    break;
                                case 18:
                                    nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                                    nb2Var2.u0 = true;
                                    ab2Var3.presentFragment(nb2Var2);
                                    break;
                                case 19:
                                    long j5 = ab2Var3.A0;
                                    dc2 dc2Var = new dc2(null);
                                    dc2Var.w = new ArrayList();
                                    dc2Var.S = false;
                                    dc2Var.T = false;
                                    dc2Var.I = j5;
                                    tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                                    dc2Var.f = O02;
                                    dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                                    dc2Var.h = ab2Var3.C0;
                                    ab2Var3.presentFragment(dc2Var);
                                    break;
                                case 20:
                                    vr8 vr8Var = new vr8(ab2Var3.A0);
                                    vr8Var.s = new sa2(ab2Var3, b42);
                                    ab2Var3.presentFragment(vr8Var);
                                    break;
                                case 21:
                                    ab2Var3.n0();
                                    break;
                                case 22:
                                    wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                                    wi5Var.c = ab2Var3.Q0;
                                    wi5Var.p0 = ab2Var3;
                                    ab2Var3.presentFragment(wi5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ab2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                                    uh2 uh2Var3 = new uh2(bundle4);
                                    uh2Var3.J0(ab2Var3.C0);
                                    ab2Var3.presentFragment(uh2Var3);
                                    break;
                                case 24:
                                    xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                                    vub vubVar7 = ab2Var3.C0;
                                    xq6Var.u0(vubVar7, vubVar7.exported_invite);
                                    ab2Var3.presentFragment(xq6Var);
                                    break;
                                default:
                                    if (!pe2.V(ab2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ab2Var3.A0);
                                        ze2 ze2Var = new ze2(bundle5);
                                        vub vubVar8 = ab2Var3.C0;
                                        ze2Var.b = vubVar8;
                                        if (vubVar8 != null) {
                                            if (ze2Var.a == null) {
                                                ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                            }
                                            ze2Var.d = new ArrayList();
                                            qwb qwbVar = vubVar8.available_reactions;
                                            if (qwbVar instanceof rwb) {
                                                ze2Var.w = (byte) 0;
                                            } else if (qwbVar instanceof swb) {
                                                ze2Var.w = (byte) 2;
                                            } else if (qwbVar instanceof twb) {
                                                twb twbVar = (twb) qwbVar;
                                                while (r9 < twbVar.reactions.size()) {
                                                    if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ze2Var.w = (byte) 1;
                                            }
                                        }
                                        ab2Var3.presentFragment(ze2Var);
                                        break;
                                    } else {
                                        ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    if (!pe2.V(ab2Var.B0)) {
                        tfe tfeVar23 = new tfe(context2);
                        ab2Var.Z = tfeVar23;
                        cke.Q(tfeVar23, aje.L0(false), yjeVar, cke.M(i11));
                        final byte b18 = 4;
                        ab2Var.Z.setOnClickListener(new View.OnClickListener(ab2Var) { // from class: ma2
                            public final /* synthetic */ ab2 b;

                            {
                                this.b = ab2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b18;
                                yt5 yt5Var = null;
                                byte b42 = 4;
                                ab2 ab2Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle i92 = g59.i(9, "chatMode");
                                        i92.putLong("chat_id", ab2Var3.A0);
                                        i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                                        ab2Var3.presentFragment(new yv1(i92));
                                        break;
                                    case 1:
                                        wa2 wa2Var = ab2Var3.V0;
                                        long j32 = ab2Var3.G0;
                                        if (!ab2Var3.s.g()) {
                                            qzc b22 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                            if (b22 == null) {
                                                tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                                TLRPC.ChatPhoto chatPhoto = O0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, ab2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    vub vubVar42 = ab2Var3.C0;
                                                    if (vubVar42 != null) {
                                                        TLRPC.Photo photo = vubVar42.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, ab2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", ab2Var3.A0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        uh2 uh2Var = new uh2(bundle);
                                        uh2Var.J0(ab2Var3.C0);
                                        ab2Var3.presentFragment(uh2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", ab2Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        uh2 uh2Var2 = new uh2(bundle2);
                                        uh2Var2.J0(ab2Var3.C0);
                                        ab2Var3.presentFragment(uh2Var2);
                                        break;
                                    case 4:
                                        ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                                        break;
                                    case 5:
                                        ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                                        break;
                                    case 6:
                                        ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                                        break;
                                    case 7:
                                        ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", ab2Var3.G0);
                                        ab2Var3.presentFragment(new mg1(bundle3));
                                        break;
                                    case 9:
                                        ab2Var3.presentFragment(new dc(ab2Var3.G0));
                                        break;
                                    case 10:
                                        e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                                        break;
                                    case 11:
                                        e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                                        break;
                                    case 12:
                                        ab2Var3.v0();
                                        break;
                                    case 13:
                                        e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                                        break;
                                    case 14:
                                        ab2Var3.q0();
                                        break;
                                    case 15:
                                        ab2 ab2Var4 = this.b;
                                        qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (nm.L1(ab2Var3)) {
                                            qj6 qj6Var = new qj6(4);
                                            qj6Var.p0 = -ab2Var3.A0;
                                            vub vubVar5 = ab2Var3.C0;
                                            if (vubVar5 != null) {
                                                iub iubVar = vubVar5.location;
                                                if (iubVar instanceof jub) {
                                                    qj6Var.L0 = (jub) iubVar;
                                                }
                                            }
                                            qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                            ab2Var3.presentFragment(qj6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j42 = ab2Var3.A0;
                                        tfe tfeVar72 = ab2Var3.L;
                                        nb2 nb2Var = new nb2(j42, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                                        vub vubVar6 = ab2Var3.C0;
                                        nb2Var.c0 = vubVar6;
                                        if (vubVar6 != null) {
                                            xzb xzbVar = vubVar6.exported_invite;
                                            if (xzbVar != null) {
                                                nb2Var.p0 = xzbVar;
                                            } else {
                                                nb2Var.l0(false);
                                            }
                                        }
                                        ab2Var3.presentFragment(nb2Var);
                                        break;
                                    case 18:
                                        nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                                        nb2Var2.u0 = true;
                                        ab2Var3.presentFragment(nb2Var2);
                                        break;
                                    case 19:
                                        long j5 = ab2Var3.A0;
                                        dc2 dc2Var = new dc2(null);
                                        dc2Var.w = new ArrayList();
                                        dc2Var.S = false;
                                        dc2Var.T = false;
                                        dc2Var.I = j5;
                                        tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                                        dc2Var.f = O02;
                                        dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                                        dc2Var.h = ab2Var3.C0;
                                        ab2Var3.presentFragment(dc2Var);
                                        break;
                                    case 20:
                                        vr8 vr8Var = new vr8(ab2Var3.A0);
                                        vr8Var.s = new sa2(ab2Var3, b42);
                                        ab2Var3.presentFragment(vr8Var);
                                        break;
                                    case 21:
                                        ab2Var3.n0();
                                        break;
                                    case 22:
                                        wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                                        wi5Var.c = ab2Var3.Q0;
                                        wi5Var.p0 = ab2Var3;
                                        ab2Var3.presentFragment(wi5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", ab2Var3.A0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                                        uh2 uh2Var3 = new uh2(bundle4);
                                        uh2Var3.J0(ab2Var3.C0);
                                        ab2Var3.presentFragment(uh2Var3);
                                        break;
                                    case 24:
                                        xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                                        vub vubVar7 = ab2Var3.C0;
                                        xq6Var.u0(vubVar7, vubVar7.exported_invite);
                                        ab2Var3.presentFragment(xq6Var);
                                        break;
                                    default:
                                        if (!pe2.V(ab2Var3.B0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", ab2Var3.A0);
                                            ze2 ze2Var = new ze2(bundle5);
                                            vub vubVar8 = ab2Var3.C0;
                                            ze2Var.b = vubVar8;
                                            if (vubVar8 != null) {
                                                if (ze2Var.a == null) {
                                                    ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                                }
                                                ze2Var.d = new ArrayList();
                                                qwb qwbVar = vubVar8.available_reactions;
                                                if (qwbVar instanceof rwb) {
                                                    ze2Var.w = (byte) 0;
                                                } else if (qwbVar instanceof swb) {
                                                    ze2Var.w = (byte) 2;
                                                } else if (qwbVar instanceof twb) {
                                                    twb twbVar = (twb) qwbVar;
                                                    while (r9 < twbVar.reactions.size()) {
                                                        if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ze2Var.w = (byte) 1;
                                                }
                                            }
                                            ab2Var3.presentFragment(ze2Var);
                                            break;
                                        } else {
                                            ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                            break;
                                        }
                                }
                            }
                        });
                    }
                    tfe tfeVar24 = new tfe(context2);
                    ab2Var.e0 = tfeVar24;
                    tfeVar24.o(R.drawable.menu_feature_premium, j0(ki6.L0(2131752408)), false);
                    cke.Q(ab2Var.e0, aje.L0(false), yjeVar, cke.M(i11));
                    final byte b19 = 5;
                    ab2Var.e0.setOnClickListener(new View.OnClickListener(ab2Var) { // from class: ma2
                        public final /* synthetic */ ab2 b;

                        {
                            this.b = ab2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b19;
                            yt5 yt5Var = null;
                            byte b42 = 4;
                            ab2 ab2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = g59.i(9, "chatMode");
                                    i92.putLong("chat_id", ab2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                                    ab2Var3.presentFragment(new yv1(i92));
                                    break;
                                case 1:
                                    wa2 wa2Var = ab2Var3.V0;
                                    long j32 = ab2Var3.G0;
                                    if (!ab2Var3.s.g()) {
                                        qzc b22 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, ab2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                vub vubVar42 = ab2Var3.C0;
                                                if (vubVar42 != null) {
                                                    TLRPC.Photo photo = vubVar42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, ab2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ab2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    uh2 uh2Var = new uh2(bundle);
                                    uh2Var.J0(ab2Var3.C0);
                                    ab2Var3.presentFragment(uh2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ab2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    uh2 uh2Var2 = new uh2(bundle2);
                                    uh2Var2.J0(ab2Var3.C0);
                                    ab2Var3.presentFragment(uh2Var2);
                                    break;
                                case 4:
                                    ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                                    break;
                                case 5:
                                    ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                                    break;
                                case 6:
                                    ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                                    break;
                                case 7:
                                    ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ab2Var3.G0);
                                    ab2Var3.presentFragment(new mg1(bundle3));
                                    break;
                                case 9:
                                    ab2Var3.presentFragment(new dc(ab2Var3.G0));
                                    break;
                                case 10:
                                    e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    ab2Var3.v0();
                                    break;
                                case 13:
                                    e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                                    break;
                                case 14:
                                    ab2Var3.q0();
                                    break;
                                case 15:
                                    ab2 ab2Var4 = this.b;
                                    qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (nm.L1(ab2Var3)) {
                                        qj6 qj6Var = new qj6(4);
                                        qj6Var.p0 = -ab2Var3.A0;
                                        vub vubVar5 = ab2Var3.C0;
                                        if (vubVar5 != null) {
                                            iub iubVar = vubVar5.location;
                                            if (iubVar instanceof jub) {
                                                qj6Var.L0 = (jub) iubVar;
                                            }
                                        }
                                        qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                        ab2Var3.presentFragment(qj6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = ab2Var3.A0;
                                    tfe tfeVar72 = ab2Var3.L;
                                    nb2 nb2Var = new nb2(j42, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                                    vub vubVar6 = ab2Var3.C0;
                                    nb2Var.c0 = vubVar6;
                                    if (vubVar6 != null) {
                                        xzb xzbVar = vubVar6.exported_invite;
                                        if (xzbVar != null) {
                                            nb2Var.p0 = xzbVar;
                                        } else {
                                            nb2Var.l0(false);
                                        }
                                    }
                                    ab2Var3.presentFragment(nb2Var);
                                    break;
                                case 18:
                                    nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                                    nb2Var2.u0 = true;
                                    ab2Var3.presentFragment(nb2Var2);
                                    break;
                                case 19:
                                    long j5 = ab2Var3.A0;
                                    dc2 dc2Var = new dc2(null);
                                    dc2Var.w = new ArrayList();
                                    dc2Var.S = false;
                                    dc2Var.T = false;
                                    dc2Var.I = j5;
                                    tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                                    dc2Var.f = O02;
                                    dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                                    dc2Var.h = ab2Var3.C0;
                                    ab2Var3.presentFragment(dc2Var);
                                    break;
                                case 20:
                                    vr8 vr8Var = new vr8(ab2Var3.A0);
                                    vr8Var.s = new sa2(ab2Var3, b42);
                                    ab2Var3.presentFragment(vr8Var);
                                    break;
                                case 21:
                                    ab2Var3.n0();
                                    break;
                                case 22:
                                    wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                                    wi5Var.c = ab2Var3.Q0;
                                    wi5Var.p0 = ab2Var3;
                                    ab2Var3.presentFragment(wi5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ab2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                                    uh2 uh2Var3 = new uh2(bundle4);
                                    uh2Var3.J0(ab2Var3.C0);
                                    ab2Var3.presentFragment(uh2Var3);
                                    break;
                                case 24:
                                    xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                                    vub vubVar7 = ab2Var3.C0;
                                    xq6Var.u0(vubVar7, vubVar7.exported_invite);
                                    ab2Var3.presentFragment(xq6Var);
                                    break;
                                default:
                                    if (!pe2.V(ab2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ab2Var3.A0);
                                        ze2 ze2Var = new ze2(bundle5);
                                        vub vubVar8 = ab2Var3.C0;
                                        ze2Var.b = vubVar8;
                                        if (vubVar8 != null) {
                                            if (ze2Var.a == null) {
                                                ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                            }
                                            ze2Var.d = new ArrayList();
                                            qwb qwbVar = vubVar8.available_reactions;
                                            if (qwbVar instanceof rwb) {
                                                ze2Var.w = (byte) 0;
                                            } else if (qwbVar instanceof swb) {
                                                ze2Var.w = (byte) 2;
                                            } else if (qwbVar instanceof twb) {
                                                twb twbVar = (twb) qwbVar;
                                                while (r9 < twbVar.reactions.size()) {
                                                    if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ze2Var.w = (byte) 1;
                                            }
                                        }
                                        ab2Var3.presentFragment(ze2Var);
                                        break;
                                    } else {
                                        ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    ab2Var.e0.setVisibility(8);
                    if (!pe2.T(ab2Var.B0) || ab2Var.B0.gigagroup) {
                        tfe tfeVar25 = new tfe(context2);
                        ab2Var.d0 = tfeVar25;
                        tfeVar25.o(R.drawable.msg_log, ki6.L0(2131751002), false);
                        cke.Q(ab2Var.d0, aje.L0(false), yjeVar, cke.M(i11));
                        final byte b20 = 6;
                        ab2Var.d0.setOnClickListener(new View.OnClickListener(ab2Var) { // from class: ma2
                            public final /* synthetic */ ab2 b;

                            {
                                this.b = ab2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b20;
                                yt5 yt5Var = null;
                                byte b42 = 4;
                                ab2 ab2Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle i92 = g59.i(9, "chatMode");
                                        i92.putLong("chat_id", ab2Var3.A0);
                                        i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                                        ab2Var3.presentFragment(new yv1(i92));
                                        break;
                                    case 1:
                                        wa2 wa2Var = ab2Var3.V0;
                                        long j32 = ab2Var3.G0;
                                        if (!ab2Var3.s.g()) {
                                            qzc b22 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                            if (b22 == null) {
                                                tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                                TLRPC.ChatPhoto chatPhoto = O0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, ab2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    vub vubVar42 = ab2Var3.C0;
                                                    if (vubVar42 != null) {
                                                        TLRPC.Photo photo = vubVar42.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, ab2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", ab2Var3.A0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        uh2 uh2Var = new uh2(bundle);
                                        uh2Var.J0(ab2Var3.C0);
                                        ab2Var3.presentFragment(uh2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", ab2Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        uh2 uh2Var2 = new uh2(bundle2);
                                        uh2Var2.J0(ab2Var3.C0);
                                        ab2Var3.presentFragment(uh2Var2);
                                        break;
                                    case 4:
                                        ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                                        break;
                                    case 5:
                                        ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                                        break;
                                    case 6:
                                        ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                                        break;
                                    case 7:
                                        ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", ab2Var3.G0);
                                        ab2Var3.presentFragment(new mg1(bundle3));
                                        break;
                                    case 9:
                                        ab2Var3.presentFragment(new dc(ab2Var3.G0));
                                        break;
                                    case 10:
                                        e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                                        break;
                                    case 11:
                                        e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                                        break;
                                    case 12:
                                        ab2Var3.v0();
                                        break;
                                    case 13:
                                        e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                                        break;
                                    case 14:
                                        ab2Var3.q0();
                                        break;
                                    case 15:
                                        ab2 ab2Var4 = this.b;
                                        qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (nm.L1(ab2Var3)) {
                                            qj6 qj6Var = new qj6(4);
                                            qj6Var.p0 = -ab2Var3.A0;
                                            vub vubVar5 = ab2Var3.C0;
                                            if (vubVar5 != null) {
                                                iub iubVar = vubVar5.location;
                                                if (iubVar instanceof jub) {
                                                    qj6Var.L0 = (jub) iubVar;
                                                }
                                            }
                                            qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                            ab2Var3.presentFragment(qj6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j42 = ab2Var3.A0;
                                        tfe tfeVar72 = ab2Var3.L;
                                        nb2 nb2Var = new nb2(j42, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                                        vub vubVar6 = ab2Var3.C0;
                                        nb2Var.c0 = vubVar6;
                                        if (vubVar6 != null) {
                                            xzb xzbVar = vubVar6.exported_invite;
                                            if (xzbVar != null) {
                                                nb2Var.p0 = xzbVar;
                                            } else {
                                                nb2Var.l0(false);
                                            }
                                        }
                                        ab2Var3.presentFragment(nb2Var);
                                        break;
                                    case 18:
                                        nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                                        nb2Var2.u0 = true;
                                        ab2Var3.presentFragment(nb2Var2);
                                        break;
                                    case 19:
                                        long j5 = ab2Var3.A0;
                                        dc2 dc2Var = new dc2(null);
                                        dc2Var.w = new ArrayList();
                                        dc2Var.S = false;
                                        dc2Var.T = false;
                                        dc2Var.I = j5;
                                        tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                                        dc2Var.f = O02;
                                        dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                                        dc2Var.h = ab2Var3.C0;
                                        ab2Var3.presentFragment(dc2Var);
                                        break;
                                    case 20:
                                        vr8 vr8Var = new vr8(ab2Var3.A0);
                                        vr8Var.s = new sa2(ab2Var3, b42);
                                        ab2Var3.presentFragment(vr8Var);
                                        break;
                                    case 21:
                                        ab2Var3.n0();
                                        break;
                                    case 22:
                                        wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                                        wi5Var.c = ab2Var3.Q0;
                                        wi5Var.p0 = ab2Var3;
                                        ab2Var3.presentFragment(wi5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", ab2Var3.A0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                                        uh2 uh2Var3 = new uh2(bundle4);
                                        uh2Var3.J0(ab2Var3.C0);
                                        ab2Var3.presentFragment(uh2Var3);
                                        break;
                                    case 24:
                                        xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                                        vub vubVar7 = ab2Var3.C0;
                                        xq6Var.u0(vubVar7, vubVar7.exported_invite);
                                        ab2Var3.presentFragment(xq6Var);
                                        break;
                                    default:
                                        if (!pe2.V(ab2Var3.B0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", ab2Var3.A0);
                                            ze2 ze2Var = new ze2(bundle5);
                                            vub vubVar8 = ab2Var3.C0;
                                            ze2Var.b = vubVar8;
                                            if (vubVar8 != null) {
                                                if (ze2Var.a == null) {
                                                    ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                                }
                                                ze2Var.d = new ArrayList();
                                                qwb qwbVar = vubVar8.available_reactions;
                                                if (qwbVar instanceof rwb) {
                                                    ze2Var.w = (byte) 0;
                                                } else if (qwbVar instanceof swb) {
                                                    ze2Var.w = (byte) 2;
                                                } else if (qwbVar instanceof twb) {
                                                    twb twbVar = (twb) qwbVar;
                                                    while (r9 < twbVar.reactions.size()) {
                                                        if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ze2Var.w = (byte) 1;
                                                }
                                            }
                                            ab2Var3.presentFragment(ze2Var);
                                            break;
                                        } else {
                                            ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                            break;
                                        }
                                }
                            }
                        });
                    }
                    if (pe2.R(ab2Var.B0)) {
                        tfe tfeVar26 = new tfe(context2);
                        ab2Var.f0 = tfeVar26;
                        tfeVar26.o(R.drawable.msg_stats, ki6.L0(2131744344), true);
                        cke.Q(ab2Var.f0, aje.L0(false), yjeVar, cke.M(i11));
                        final byte b21 = 7;
                        ab2Var.f0.setOnClickListener(new View.OnClickListener(ab2Var) { // from class: ma2
                            public final /* synthetic */ ab2 b;

                            {
                                this.b = ab2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b21;
                                yt5 yt5Var = null;
                                byte b42 = 4;
                                ab2 ab2Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle i92 = g59.i(9, "chatMode");
                                        i92.putLong("chat_id", ab2Var3.A0);
                                        i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                                        ab2Var3.presentFragment(new yv1(i92));
                                        break;
                                    case 1:
                                        wa2 wa2Var = ab2Var3.V0;
                                        long j32 = ab2Var3.G0;
                                        if (!ab2Var3.s.g()) {
                                            qzc b22 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                            if (b22 == null) {
                                                tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                                TLRPC.ChatPhoto chatPhoto = O0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, ab2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    vub vubVar42 = ab2Var3.C0;
                                                    if (vubVar42 != null) {
                                                        TLRPC.Photo photo = vubVar42.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, ab2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", ab2Var3.A0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        uh2 uh2Var = new uh2(bundle);
                                        uh2Var.J0(ab2Var3.C0);
                                        ab2Var3.presentFragment(uh2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", ab2Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        uh2 uh2Var2 = new uh2(bundle2);
                                        uh2Var2.J0(ab2Var3.C0);
                                        ab2Var3.presentFragment(uh2Var2);
                                        break;
                                    case 4:
                                        ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                                        break;
                                    case 5:
                                        ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                                        break;
                                    case 6:
                                        ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                                        break;
                                    case 7:
                                        ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", ab2Var3.G0);
                                        ab2Var3.presentFragment(new mg1(bundle3));
                                        break;
                                    case 9:
                                        ab2Var3.presentFragment(new dc(ab2Var3.G0));
                                        break;
                                    case 10:
                                        e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                                        break;
                                    case 11:
                                        e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                                        break;
                                    case 12:
                                        ab2Var3.v0();
                                        break;
                                    case 13:
                                        e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                                        break;
                                    case 14:
                                        ab2Var3.q0();
                                        break;
                                    case 15:
                                        ab2 ab2Var4 = this.b;
                                        qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (nm.L1(ab2Var3)) {
                                            qj6 qj6Var = new qj6(4);
                                            qj6Var.p0 = -ab2Var3.A0;
                                            vub vubVar5 = ab2Var3.C0;
                                            if (vubVar5 != null) {
                                                iub iubVar = vubVar5.location;
                                                if (iubVar instanceof jub) {
                                                    qj6Var.L0 = (jub) iubVar;
                                                }
                                            }
                                            qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                            ab2Var3.presentFragment(qj6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j42 = ab2Var3.A0;
                                        tfe tfeVar72 = ab2Var3.L;
                                        nb2 nb2Var = new nb2(j42, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                                        vub vubVar6 = ab2Var3.C0;
                                        nb2Var.c0 = vubVar6;
                                        if (vubVar6 != null) {
                                            xzb xzbVar = vubVar6.exported_invite;
                                            if (xzbVar != null) {
                                                nb2Var.p0 = xzbVar;
                                            } else {
                                                nb2Var.l0(false);
                                            }
                                        }
                                        ab2Var3.presentFragment(nb2Var);
                                        break;
                                    case 18:
                                        nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                                        nb2Var2.u0 = true;
                                        ab2Var3.presentFragment(nb2Var2);
                                        break;
                                    case 19:
                                        long j5 = ab2Var3.A0;
                                        dc2 dc2Var = new dc2(null);
                                        dc2Var.w = new ArrayList();
                                        dc2Var.S = false;
                                        dc2Var.T = false;
                                        dc2Var.I = j5;
                                        tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                                        dc2Var.f = O02;
                                        dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                                        dc2Var.h = ab2Var3.C0;
                                        ab2Var3.presentFragment(dc2Var);
                                        break;
                                    case 20:
                                        vr8 vr8Var = new vr8(ab2Var3.A0);
                                        vr8Var.s = new sa2(ab2Var3, b42);
                                        ab2Var3.presentFragment(vr8Var);
                                        break;
                                    case 21:
                                        ab2Var3.n0();
                                        break;
                                    case 22:
                                        wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                                        wi5Var.c = ab2Var3.Q0;
                                        wi5Var.p0 = ab2Var3;
                                        ab2Var3.presentFragment(wi5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", ab2Var3.A0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                                        uh2 uh2Var3 = new uh2(bundle4);
                                        uh2Var3.J0(ab2Var3.C0);
                                        ab2Var3.presentFragment(uh2Var3);
                                        break;
                                    case 24:
                                        xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                                        vub vubVar7 = ab2Var3.C0;
                                        xq6Var.u0(vubVar7, vubVar7.exported_invite);
                                        ab2Var3.presentFragment(xq6Var);
                                        break;
                                    default:
                                        if (!pe2.V(ab2Var3.B0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", ab2Var3.A0);
                                            ze2 ze2Var = new ze2(bundle5);
                                            vub vubVar8 = ab2Var3.C0;
                                            ze2Var.b = vubVar8;
                                            if (vubVar8 != null) {
                                                if (ze2Var.a == null) {
                                                    ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                                }
                                                ze2Var.d = new ArrayList();
                                                qwb qwbVar = vubVar8.available_reactions;
                                                if (qwbVar instanceof rwb) {
                                                    ze2Var.w = (byte) 0;
                                                } else if (qwbVar instanceof swb) {
                                                    ze2Var.w = (byte) 2;
                                                } else if (qwbVar instanceof twb) {
                                                    twb twbVar = (twb) qwbVar;
                                                    while (r9 < twbVar.reactions.size()) {
                                                        if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ze2Var.w = (byte) 1;
                                                }
                                            }
                                            ab2Var3.presentFragment(ze2Var);
                                            break;
                                        } else {
                                            ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                            break;
                                        }
                                }
                            }
                        });
                    }
                    ab2Var.W.addView(ab2Var.T, nqh.o(-1, i2));
                    tfeVar = ab2Var.j0;
                    if (tfeVar != null) {
                        ab2Var.W.addView(tfeVar, nqh.o(-1, i2));
                    }
                    if (!ab2Var.N0 && !ab2Var.B0.gigagroup) {
                        ab2Var.W.addView(ab2Var.c0, nqh.o(-1, i2));
                    }
                    if (!ab2Var.N0) {
                        ab2Var.W.addView(ab2Var.a0, nqh.o(-1, i2));
                    }
                    ab2Var.W.addView(ab2Var.b0, nqh.o(-1, i2));
                    ab2Var.W.addView(ab2Var.Y, nqh.o(-1, i2));
                    tfeVar2 = ab2Var.Z;
                    if (tfeVar2 != null && (vubVar2 = ab2Var.C0) != null && vubVar2.requests_pending > 0) {
                        ab2Var.W.addView(tfeVar2, nqh.o(-1, i2));
                    }
                    if (ab2Var.N0) {
                        ab2Var.W.addView(ab2Var.a0, nqh.o(-1, i2));
                    }
                    if (!ab2Var.N0 || ab2Var.B0.gigagroup) {
                        i6 = -1;
                        ab2Var.W.addView(ab2Var.c0, nqh.o(-1, i2));
                    } else {
                        i6 = -1;
                    }
                    tfeVar3 = ab2Var.f0;
                    if (tfeVar3 != null) {
                        ab2Var.W.addView(tfeVar3, nqh.o(i6, i2));
                    }
                    tfeVar4 = ab2Var.d0;
                    if (tfeVar4 != null) {
                        ab2Var.W.addView(tfeVar4, nqh.o(i6, i2));
                    }
                    tfeVar5 = ab2Var.e0;
                    if (tfeVar5 != null) {
                        ab2Var.W.addView(tfeVar5, nqh.o(i6, i2));
                    }
                    if (ab2Var.e0 != null && ab2Var.getMessagesController().r4.S2.f() && pe2.V(ab2Var.B0)) {
                        ab2Var.e0.setVisibility(0);
                    }
                    tfeVar6 = ab2Var.d0;
                    if (tfeVar6 != null) {
                        tfe tfeVar27 = ab2Var.e0;
                        tfeVar6.setNeedDivider(tfeVar27 != null && tfeVar27.getVisibility() == 0);
                    }
                }
            }
            i5 = 0;
            tfeVar16.setVisibility(i5);
            final byte b132 = 23;
            ab2Var.c0.setOnClickListener(new View.OnClickListener(ab2Var) { // from class: ma2
                public final /* synthetic */ ab2 b;

                {
                    this.b = ab2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b132;
                    yt5 yt5Var = null;
                    byte b42 = 4;
                    ab2 ab2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = g59.i(9, "chatMode");
                            i92.putLong("chat_id", ab2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                            ab2Var3.presentFragment(new yv1(i92));
                            break;
                        case 1:
                            wa2 wa2Var = ab2Var3.V0;
                            long j32 = ab2Var3.G0;
                            if (!ab2Var3.s.g()) {
                                qzc b22 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        vub vubVar42 = ab2Var3.C0;
                                        if (vubVar42 != null) {
                                            TLRPC.Photo photo = vubVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ab2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            uh2 uh2Var = new uh2(bundle);
                            uh2Var.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ab2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            uh2 uh2Var2 = new uh2(bundle2);
                            uh2Var2.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var2);
                            break;
                        case 4:
                            ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                            break;
                        case 5:
                            ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                            break;
                        case 6:
                            ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                            break;
                        case 7:
                            ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ab2Var3.G0);
                            ab2Var3.presentFragment(new mg1(bundle3));
                            break;
                        case 9:
                            ab2Var3.presentFragment(new dc(ab2Var3.G0));
                            break;
                        case 10:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                            break;
                        case 11:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                            break;
                        case 12:
                            ab2Var3.v0();
                            break;
                        case 13:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                            break;
                        case 14:
                            ab2Var3.q0();
                            break;
                        case 15:
                            ab2 ab2Var4 = this.b;
                            qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(ab2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.p0 = -ab2Var3.A0;
                                vub vubVar5 = ab2Var3.C0;
                                if (vubVar5 != null) {
                                    iub iubVar = vubVar5.location;
                                    if (iubVar instanceof jub) {
                                        qj6Var.L0 = (jub) iubVar;
                                    }
                                }
                                qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                ab2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = ab2Var3.A0;
                            tfe tfeVar72 = ab2Var3.L;
                            nb2 nb2Var = new nb2(j42, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                            vub vubVar6 = ab2Var3.C0;
                            nb2Var.c0 = vubVar6;
                            if (vubVar6 != null) {
                                xzb xzbVar = vubVar6.exported_invite;
                                if (xzbVar != null) {
                                    nb2Var.p0 = xzbVar;
                                } else {
                                    nb2Var.l0(false);
                                }
                            }
                            ab2Var3.presentFragment(nb2Var);
                            break;
                        case 18:
                            nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                            nb2Var2.u0 = true;
                            ab2Var3.presentFragment(nb2Var2);
                            break;
                        case 19:
                            long j5 = ab2Var3.A0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.S = false;
                            dc2Var.T = false;
                            dc2Var.I = j5;
                            tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                            dc2Var.f = O02;
                            dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                            dc2Var.h = ab2Var3.C0;
                            ab2Var3.presentFragment(dc2Var);
                            break;
                        case 20:
                            vr8 vr8Var = new vr8(ab2Var3.A0);
                            vr8Var.s = new sa2(ab2Var3, b42);
                            ab2Var3.presentFragment(vr8Var);
                            break;
                        case 21:
                            ab2Var3.n0();
                            break;
                        case 22:
                            wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                            wi5Var.c = ab2Var3.Q0;
                            wi5Var.p0 = ab2Var3;
                            ab2Var3.presentFragment(wi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ab2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                            uh2 uh2Var3 = new uh2(bundle4);
                            uh2Var3.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var3);
                            break;
                        case 24:
                            xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                            vub vubVar7 = ab2Var3.C0;
                            xq6Var.u0(vubVar7, vubVar7.exported_invite);
                            ab2Var3.presentFragment(xq6Var);
                            break;
                        default:
                            if (!pe2.V(ab2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ab2Var3.A0);
                                ze2 ze2Var = new ze2(bundle5);
                                vub vubVar8 = ab2Var3.C0;
                                ze2Var.b = vubVar8;
                                if (vubVar8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    qwb qwbVar = vubVar8.available_reactions;
                                    if (qwbVar instanceof rwb) {
                                        ze2Var.w = (byte) 0;
                                    } else if (qwbVar instanceof swb) {
                                        ze2Var.w = (byte) 2;
                                    } else if (qwbVar instanceof twb) {
                                        twb twbVar = (twb) qwbVar;
                                        while (r9 < twbVar.reactions.size()) {
                                            if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                ab2Var3.presentFragment(ze2Var);
                                break;
                            } else {
                                ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                break;
                            }
                    }
                }
            });
            tfe tfeVar172 = new tfe(context2);
            ab2Var.a0 = tfeVar172;
            cke.Q(tfeVar172, aje.L0(false), yjeVar, cke.M(i11));
            final byte b142 = 24;
            ab2Var.a0.setOnClickListener(new View.OnClickListener(ab2Var) { // from class: ma2
                public final /* synthetic */ ab2 b;

                {
                    this.b = ab2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b142;
                    yt5 yt5Var = null;
                    byte b42 = 4;
                    ab2 ab2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = g59.i(9, "chatMode");
                            i92.putLong("chat_id", ab2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                            ab2Var3.presentFragment(new yv1(i92));
                            break;
                        case 1:
                            wa2 wa2Var = ab2Var3.V0;
                            long j32 = ab2Var3.G0;
                            if (!ab2Var3.s.g()) {
                                qzc b22 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        vub vubVar42 = ab2Var3.C0;
                                        if (vubVar42 != null) {
                                            TLRPC.Photo photo = vubVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ab2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            uh2 uh2Var = new uh2(bundle);
                            uh2Var.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ab2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            uh2 uh2Var2 = new uh2(bundle2);
                            uh2Var2.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var2);
                            break;
                        case 4:
                            ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                            break;
                        case 5:
                            ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                            break;
                        case 6:
                            ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                            break;
                        case 7:
                            ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ab2Var3.G0);
                            ab2Var3.presentFragment(new mg1(bundle3));
                            break;
                        case 9:
                            ab2Var3.presentFragment(new dc(ab2Var3.G0));
                            break;
                        case 10:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                            break;
                        case 11:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                            break;
                        case 12:
                            ab2Var3.v0();
                            break;
                        case 13:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                            break;
                        case 14:
                            ab2Var3.q0();
                            break;
                        case 15:
                            ab2 ab2Var4 = this.b;
                            qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(ab2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.p0 = -ab2Var3.A0;
                                vub vubVar5 = ab2Var3.C0;
                                if (vubVar5 != null) {
                                    iub iubVar = vubVar5.location;
                                    if (iubVar instanceof jub) {
                                        qj6Var.L0 = (jub) iubVar;
                                    }
                                }
                                qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                ab2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = ab2Var3.A0;
                            tfe tfeVar72 = ab2Var3.L;
                            nb2 nb2Var = new nb2(j42, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                            vub vubVar6 = ab2Var3.C0;
                            nb2Var.c0 = vubVar6;
                            if (vubVar6 != null) {
                                xzb xzbVar = vubVar6.exported_invite;
                                if (xzbVar != null) {
                                    nb2Var.p0 = xzbVar;
                                } else {
                                    nb2Var.l0(false);
                                }
                            }
                            ab2Var3.presentFragment(nb2Var);
                            break;
                        case 18:
                            nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                            nb2Var2.u0 = true;
                            ab2Var3.presentFragment(nb2Var2);
                            break;
                        case 19:
                            long j5 = ab2Var3.A0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.S = false;
                            dc2Var.T = false;
                            dc2Var.I = j5;
                            tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                            dc2Var.f = O02;
                            dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                            dc2Var.h = ab2Var3.C0;
                            ab2Var3.presentFragment(dc2Var);
                            break;
                        case 20:
                            vr8 vr8Var = new vr8(ab2Var3.A0);
                            vr8Var.s = new sa2(ab2Var3, b42);
                            ab2Var3.presentFragment(vr8Var);
                            break;
                        case 21:
                            ab2Var3.n0();
                            break;
                        case 22:
                            wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                            wi5Var.c = ab2Var3.Q0;
                            wi5Var.p0 = ab2Var3;
                            ab2Var3.presentFragment(wi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ab2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                            uh2 uh2Var3 = new uh2(bundle4);
                            uh2Var3.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var3);
                            break;
                        case 24:
                            xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                            vub vubVar7 = ab2Var3.C0;
                            xq6Var.u0(vubVar7, vubVar7.exported_invite);
                            ab2Var3.presentFragment(xq6Var);
                            break;
                        default:
                            if (!pe2.V(ab2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ab2Var3.A0);
                                ze2 ze2Var = new ze2(bundle5);
                                vub vubVar8 = ab2Var3.C0;
                                ze2Var.b = vubVar8;
                                if (vubVar8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    qwb qwbVar = vubVar8.available_reactions;
                                    if (qwbVar instanceof rwb) {
                                        ze2Var.w = (byte) 0;
                                    } else if (qwbVar instanceof swb) {
                                        ze2Var.w = (byte) 2;
                                    } else if (qwbVar instanceof twb) {
                                        twb twbVar = (twb) qwbVar;
                                        while (r9 < twbVar.reactions.size()) {
                                            if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                ab2Var3.presentFragment(ze2Var);
                                break;
                            } else {
                                ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                break;
                            }
                    }
                }
            });
            tfe tfeVar182 = new tfe(context2);
            ab2Var.T = tfeVar182;
            cke.Q(tfeVar182, aje.L0(false), yjeVar, cke.M(i11));
            final byte b152 = 25;
            ab2Var.T.setOnClickListener(new View.OnClickListener(ab2Var) { // from class: ma2
                public final /* synthetic */ ab2 b;

                {
                    this.b = ab2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b152;
                    yt5 yt5Var = null;
                    byte b42 = 4;
                    ab2 ab2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = g59.i(9, "chatMode");
                            i92.putLong("chat_id", ab2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                            ab2Var3.presentFragment(new yv1(i92));
                            break;
                        case 1:
                            wa2 wa2Var = ab2Var3.V0;
                            long j32 = ab2Var3.G0;
                            if (!ab2Var3.s.g()) {
                                qzc b22 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        vub vubVar42 = ab2Var3.C0;
                                        if (vubVar42 != null) {
                                            TLRPC.Photo photo = vubVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ab2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            uh2 uh2Var = new uh2(bundle);
                            uh2Var.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ab2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            uh2 uh2Var2 = new uh2(bundle2);
                            uh2Var2.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var2);
                            break;
                        case 4:
                            ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                            break;
                        case 5:
                            ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                            break;
                        case 6:
                            ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                            break;
                        case 7:
                            ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ab2Var3.G0);
                            ab2Var3.presentFragment(new mg1(bundle3));
                            break;
                        case 9:
                            ab2Var3.presentFragment(new dc(ab2Var3.G0));
                            break;
                        case 10:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                            break;
                        case 11:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                            break;
                        case 12:
                            ab2Var3.v0();
                            break;
                        case 13:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                            break;
                        case 14:
                            ab2Var3.q0();
                            break;
                        case 15:
                            ab2 ab2Var4 = this.b;
                            qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(ab2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.p0 = -ab2Var3.A0;
                                vub vubVar5 = ab2Var3.C0;
                                if (vubVar5 != null) {
                                    iub iubVar = vubVar5.location;
                                    if (iubVar instanceof jub) {
                                        qj6Var.L0 = (jub) iubVar;
                                    }
                                }
                                qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                ab2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = ab2Var3.A0;
                            tfe tfeVar72 = ab2Var3.L;
                            nb2 nb2Var = new nb2(j42, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                            vub vubVar6 = ab2Var3.C0;
                            nb2Var.c0 = vubVar6;
                            if (vubVar6 != null) {
                                xzb xzbVar = vubVar6.exported_invite;
                                if (xzbVar != null) {
                                    nb2Var.p0 = xzbVar;
                                } else {
                                    nb2Var.l0(false);
                                }
                            }
                            ab2Var3.presentFragment(nb2Var);
                            break;
                        case 18:
                            nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                            nb2Var2.u0 = true;
                            ab2Var3.presentFragment(nb2Var2);
                            break;
                        case 19:
                            long j5 = ab2Var3.A0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.S = false;
                            dc2Var.T = false;
                            dc2Var.I = j5;
                            tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                            dc2Var.f = O02;
                            dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                            dc2Var.h = ab2Var3.C0;
                            ab2Var3.presentFragment(dc2Var);
                            break;
                        case 20:
                            vr8 vr8Var = new vr8(ab2Var3.A0);
                            vr8Var.s = new sa2(ab2Var3, b42);
                            ab2Var3.presentFragment(vr8Var);
                            break;
                        case 21:
                            ab2Var3.n0();
                            break;
                        case 22:
                            wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                            wi5Var.c = ab2Var3.Q0;
                            wi5Var.p0 = ab2Var3;
                            ab2Var3.presentFragment(wi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ab2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                            uh2 uh2Var3 = new uh2(bundle4);
                            uh2Var3.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var3);
                            break;
                        case 24:
                            xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                            vub vubVar7 = ab2Var3.C0;
                            xq6Var.u0(vubVar7, vubVar7.exported_invite);
                            ab2Var3.presentFragment(xq6Var);
                            break;
                        default:
                            if (!pe2.V(ab2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ab2Var3.A0);
                                ze2 ze2Var = new ze2(bundle5);
                                vub vubVar8 = ab2Var3.C0;
                                ze2Var.b = vubVar8;
                                if (vubVar8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    qwb qwbVar = vubVar8.available_reactions;
                                    if (qwbVar instanceof rwb) {
                                        ze2Var.w = (byte) 0;
                                    } else if (qwbVar instanceof swb) {
                                        ze2Var.w = (byte) 2;
                                    } else if (qwbVar instanceof twb) {
                                        twb twbVar = (twb) qwbVar;
                                        while (r9 < twbVar.reactions.size()) {
                                            if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                ab2Var3.presentFragment(ze2Var);
                                break;
                            } else {
                                ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                break;
                            }
                    }
                }
            });
            if (pe2.y(28, ab2Var.B0)) {
            }
            tfe tfeVar212 = new tfe(context2);
            ab2Var.b0 = tfeVar212;
            cke.Q(tfeVar212, aje.L0(z3), yjeVar, cke.M(i11));
            final byte b162 = 2;
            ab2Var.b0.setOnClickListener(new View.OnClickListener(ab2Var) { // from class: ma2
                public final /* synthetic */ ab2 b;

                {
                    this.b = ab2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b162;
                    yt5 yt5Var = null;
                    byte b42 = 4;
                    ab2 ab2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = g59.i(9, "chatMode");
                            i92.putLong("chat_id", ab2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                            ab2Var3.presentFragment(new yv1(i92));
                            break;
                        case 1:
                            wa2 wa2Var = ab2Var3.V0;
                            long j32 = ab2Var3.G0;
                            if (!ab2Var3.s.g()) {
                                qzc b22 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        vub vubVar42 = ab2Var3.C0;
                                        if (vubVar42 != null) {
                                            TLRPC.Photo photo = vubVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ab2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            uh2 uh2Var = new uh2(bundle);
                            uh2Var.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ab2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            uh2 uh2Var2 = new uh2(bundle2);
                            uh2Var2.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var2);
                            break;
                        case 4:
                            ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                            break;
                        case 5:
                            ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                            break;
                        case 6:
                            ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                            break;
                        case 7:
                            ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ab2Var3.G0);
                            ab2Var3.presentFragment(new mg1(bundle3));
                            break;
                        case 9:
                            ab2Var3.presentFragment(new dc(ab2Var3.G0));
                            break;
                        case 10:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                            break;
                        case 11:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                            break;
                        case 12:
                            ab2Var3.v0();
                            break;
                        case 13:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                            break;
                        case 14:
                            ab2Var3.q0();
                            break;
                        case 15:
                            ab2 ab2Var4 = this.b;
                            qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(ab2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.p0 = -ab2Var3.A0;
                                vub vubVar5 = ab2Var3.C0;
                                if (vubVar5 != null) {
                                    iub iubVar = vubVar5.location;
                                    if (iubVar instanceof jub) {
                                        qj6Var.L0 = (jub) iubVar;
                                    }
                                }
                                qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                ab2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = ab2Var3.A0;
                            tfe tfeVar72 = ab2Var3.L;
                            nb2 nb2Var = new nb2(j42, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                            vub vubVar6 = ab2Var3.C0;
                            nb2Var.c0 = vubVar6;
                            if (vubVar6 != null) {
                                xzb xzbVar = vubVar6.exported_invite;
                                if (xzbVar != null) {
                                    nb2Var.p0 = xzbVar;
                                } else {
                                    nb2Var.l0(false);
                                }
                            }
                            ab2Var3.presentFragment(nb2Var);
                            break;
                        case 18:
                            nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                            nb2Var2.u0 = true;
                            ab2Var3.presentFragment(nb2Var2);
                            break;
                        case 19:
                            long j5 = ab2Var3.A0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.S = false;
                            dc2Var.T = false;
                            dc2Var.I = j5;
                            tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                            dc2Var.f = O02;
                            dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                            dc2Var.h = ab2Var3.C0;
                            ab2Var3.presentFragment(dc2Var);
                            break;
                        case 20:
                            vr8 vr8Var = new vr8(ab2Var3.A0);
                            vr8Var.s = new sa2(ab2Var3, b42);
                            ab2Var3.presentFragment(vr8Var);
                            break;
                        case 21:
                            ab2Var3.n0();
                            break;
                        case 22:
                            wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                            wi5Var.c = ab2Var3.Q0;
                            wi5Var.p0 = ab2Var3;
                            ab2Var3.presentFragment(wi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ab2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                            uh2 uh2Var3 = new uh2(bundle4);
                            uh2Var3.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var3);
                            break;
                        case 24:
                            xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                            vub vubVar7 = ab2Var3.C0;
                            xq6Var.u0(vubVar7, vubVar7.exported_invite);
                            ab2Var3.presentFragment(xq6Var);
                            break;
                        default:
                            if (!pe2.V(ab2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ab2Var3.A0);
                                ze2 ze2Var = new ze2(bundle5);
                                vub vubVar8 = ab2Var3.C0;
                                ze2Var.b = vubVar8;
                                if (vubVar8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    qwb qwbVar = vubVar8.available_reactions;
                                    if (qwbVar instanceof rwb) {
                                        ze2Var.w = (byte) 0;
                                    } else if (qwbVar instanceof swb) {
                                        ze2Var.w = (byte) 2;
                                    } else if (qwbVar instanceof twb) {
                                        twb twbVar = (twb) qwbVar;
                                        while (r9 < twbVar.reactions.size()) {
                                            if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                ab2Var3.presentFragment(ze2Var);
                                break;
                            } else {
                                ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                break;
                            }
                    }
                }
            });
            tfe tfeVar222 = new tfe(context2);
            ab2Var.Y = tfeVar222;
            cke.Q(tfeVar222, aje.L0(z3), yjeVar, cke.M(i11));
            final byte b172 = 3;
            ab2Var.Y.setOnClickListener(new View.OnClickListener(ab2Var) { // from class: ma2
                public final /* synthetic */ ab2 b;

                {
                    this.b = ab2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b172;
                    yt5 yt5Var = null;
                    byte b42 = 4;
                    ab2 ab2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = g59.i(9, "chatMode");
                            i92.putLong("chat_id", ab2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                            ab2Var3.presentFragment(new yv1(i92));
                            break;
                        case 1:
                            wa2 wa2Var = ab2Var3.V0;
                            long j32 = ab2Var3.G0;
                            if (!ab2Var3.s.g()) {
                                qzc b22 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        vub vubVar42 = ab2Var3.C0;
                                        if (vubVar42 != null) {
                                            TLRPC.Photo photo = vubVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ab2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            uh2 uh2Var = new uh2(bundle);
                            uh2Var.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ab2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            uh2 uh2Var2 = new uh2(bundle2);
                            uh2Var2.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var2);
                            break;
                        case 4:
                            ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                            break;
                        case 5:
                            ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                            break;
                        case 6:
                            ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                            break;
                        case 7:
                            ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ab2Var3.G0);
                            ab2Var3.presentFragment(new mg1(bundle3));
                            break;
                        case 9:
                            ab2Var3.presentFragment(new dc(ab2Var3.G0));
                            break;
                        case 10:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                            break;
                        case 11:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                            break;
                        case 12:
                            ab2Var3.v0();
                            break;
                        case 13:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                            break;
                        case 14:
                            ab2Var3.q0();
                            break;
                        case 15:
                            ab2 ab2Var4 = this.b;
                            qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(ab2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.p0 = -ab2Var3.A0;
                                vub vubVar5 = ab2Var3.C0;
                                if (vubVar5 != null) {
                                    iub iubVar = vubVar5.location;
                                    if (iubVar instanceof jub) {
                                        qj6Var.L0 = (jub) iubVar;
                                    }
                                }
                                qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                ab2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = ab2Var3.A0;
                            tfe tfeVar72 = ab2Var3.L;
                            nb2 nb2Var = new nb2(j42, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                            vub vubVar6 = ab2Var3.C0;
                            nb2Var.c0 = vubVar6;
                            if (vubVar6 != null) {
                                xzb xzbVar = vubVar6.exported_invite;
                                if (xzbVar != null) {
                                    nb2Var.p0 = xzbVar;
                                } else {
                                    nb2Var.l0(false);
                                }
                            }
                            ab2Var3.presentFragment(nb2Var);
                            break;
                        case 18:
                            nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                            nb2Var2.u0 = true;
                            ab2Var3.presentFragment(nb2Var2);
                            break;
                        case 19:
                            long j5 = ab2Var3.A0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.S = false;
                            dc2Var.T = false;
                            dc2Var.I = j5;
                            tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                            dc2Var.f = O02;
                            dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                            dc2Var.h = ab2Var3.C0;
                            ab2Var3.presentFragment(dc2Var);
                            break;
                        case 20:
                            vr8 vr8Var = new vr8(ab2Var3.A0);
                            vr8Var.s = new sa2(ab2Var3, b42);
                            ab2Var3.presentFragment(vr8Var);
                            break;
                        case 21:
                            ab2Var3.n0();
                            break;
                        case 22:
                            wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                            wi5Var.c = ab2Var3.Q0;
                            wi5Var.p0 = ab2Var3;
                            ab2Var3.presentFragment(wi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ab2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                            uh2 uh2Var3 = new uh2(bundle4);
                            uh2Var3.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var3);
                            break;
                        case 24:
                            xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                            vub vubVar7 = ab2Var3.C0;
                            xq6Var.u0(vubVar7, vubVar7.exported_invite);
                            ab2Var3.presentFragment(xq6Var);
                            break;
                        default:
                            if (!pe2.V(ab2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ab2Var3.A0);
                                ze2 ze2Var = new ze2(bundle5);
                                vub vubVar8 = ab2Var3.C0;
                                ze2Var.b = vubVar8;
                                if (vubVar8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    qwb qwbVar = vubVar8.available_reactions;
                                    if (qwbVar instanceof rwb) {
                                        ze2Var.w = (byte) 0;
                                    } else if (qwbVar instanceof swb) {
                                        ze2Var.w = (byte) 2;
                                    } else if (qwbVar instanceof twb) {
                                        twb twbVar = (twb) qwbVar;
                                        while (r9 < twbVar.reactions.size()) {
                                            if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                ab2Var3.presentFragment(ze2Var);
                                break;
                            } else {
                                ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                break;
                            }
                    }
                }
            });
            if (!pe2.V(ab2Var.B0)) {
            }
            tfe tfeVar242 = new tfe(context2);
            ab2Var.e0 = tfeVar242;
            tfeVar242.o(R.drawable.menu_feature_premium, j0(ki6.L0(2131752408)), false);
            cke.Q(ab2Var.e0, aje.L0(false), yjeVar, cke.M(i11));
            final byte b192 = 5;
            ab2Var.e0.setOnClickListener(new View.OnClickListener(ab2Var) { // from class: ma2
                public final /* synthetic */ ab2 b;

                {
                    this.b = ab2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b192;
                    yt5 yt5Var = null;
                    byte b42 = 4;
                    ab2 ab2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = g59.i(9, "chatMode");
                            i92.putLong("chat_id", ab2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                            ab2Var3.presentFragment(new yv1(i92));
                            break;
                        case 1:
                            wa2 wa2Var = ab2Var3.V0;
                            long j32 = ab2Var3.G0;
                            if (!ab2Var3.s.g()) {
                                qzc b22 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        vub vubVar42 = ab2Var3.C0;
                                        if (vubVar42 != null) {
                                            TLRPC.Photo photo = vubVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ab2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            uh2 uh2Var = new uh2(bundle);
                            uh2Var.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ab2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            uh2 uh2Var2 = new uh2(bundle2);
                            uh2Var2.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var2);
                            break;
                        case 4:
                            ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                            break;
                        case 5:
                            ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                            break;
                        case 6:
                            ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                            break;
                        case 7:
                            ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ab2Var3.G0);
                            ab2Var3.presentFragment(new mg1(bundle3));
                            break;
                        case 9:
                            ab2Var3.presentFragment(new dc(ab2Var3.G0));
                            break;
                        case 10:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                            break;
                        case 11:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                            break;
                        case 12:
                            ab2Var3.v0();
                            break;
                        case 13:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                            break;
                        case 14:
                            ab2Var3.q0();
                            break;
                        case 15:
                            ab2 ab2Var4 = this.b;
                            qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(ab2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.p0 = -ab2Var3.A0;
                                vub vubVar5 = ab2Var3.C0;
                                if (vubVar5 != null) {
                                    iub iubVar = vubVar5.location;
                                    if (iubVar instanceof jub) {
                                        qj6Var.L0 = (jub) iubVar;
                                    }
                                }
                                qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                ab2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = ab2Var3.A0;
                            tfe tfeVar72 = ab2Var3.L;
                            nb2 nb2Var = new nb2(j42, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                            vub vubVar6 = ab2Var3.C0;
                            nb2Var.c0 = vubVar6;
                            if (vubVar6 != null) {
                                xzb xzbVar = vubVar6.exported_invite;
                                if (xzbVar != null) {
                                    nb2Var.p0 = xzbVar;
                                } else {
                                    nb2Var.l0(false);
                                }
                            }
                            ab2Var3.presentFragment(nb2Var);
                            break;
                        case 18:
                            nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                            nb2Var2.u0 = true;
                            ab2Var3.presentFragment(nb2Var2);
                            break;
                        case 19:
                            long j5 = ab2Var3.A0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.S = false;
                            dc2Var.T = false;
                            dc2Var.I = j5;
                            tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                            dc2Var.f = O02;
                            dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                            dc2Var.h = ab2Var3.C0;
                            ab2Var3.presentFragment(dc2Var);
                            break;
                        case 20:
                            vr8 vr8Var = new vr8(ab2Var3.A0);
                            vr8Var.s = new sa2(ab2Var3, b42);
                            ab2Var3.presentFragment(vr8Var);
                            break;
                        case 21:
                            ab2Var3.n0();
                            break;
                        case 22:
                            wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                            wi5Var.c = ab2Var3.Q0;
                            wi5Var.p0 = ab2Var3;
                            ab2Var3.presentFragment(wi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ab2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                            uh2 uh2Var3 = new uh2(bundle4);
                            uh2Var3.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var3);
                            break;
                        case 24:
                            xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                            vub vubVar7 = ab2Var3.C0;
                            xq6Var.u0(vubVar7, vubVar7.exported_invite);
                            ab2Var3.presentFragment(xq6Var);
                            break;
                        default:
                            if (!pe2.V(ab2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ab2Var3.A0);
                                ze2 ze2Var = new ze2(bundle5);
                                vub vubVar8 = ab2Var3.C0;
                                ze2Var.b = vubVar8;
                                if (vubVar8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    qwb qwbVar = vubVar8.available_reactions;
                                    if (qwbVar instanceof rwb) {
                                        ze2Var.w = (byte) 0;
                                    } else if (qwbVar instanceof swb) {
                                        ze2Var.w = (byte) 2;
                                    } else if (qwbVar instanceof twb) {
                                        twb twbVar = (twb) qwbVar;
                                        while (r9 < twbVar.reactions.size()) {
                                            if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                ab2Var3.presentFragment(ze2Var);
                                break;
                            } else {
                                ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                break;
                            }
                    }
                }
            });
            ab2Var.e0.setVisibility(8);
            if (!pe2.T(ab2Var.B0)) {
            }
            tfe tfeVar252 = new tfe(context2);
            ab2Var.d0 = tfeVar252;
            tfeVar252.o(R.drawable.msg_log, ki6.L0(2131751002), false);
            cke.Q(ab2Var.d0, aje.L0(false), yjeVar, cke.M(i11));
            final byte b202 = 6;
            ab2Var.d0.setOnClickListener(new View.OnClickListener(ab2Var) { // from class: ma2
                public final /* synthetic */ ab2 b;

                {
                    this.b = ab2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b202;
                    yt5 yt5Var = null;
                    byte b42 = 4;
                    ab2 ab2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = g59.i(9, "chatMode");
                            i92.putLong("chat_id", ab2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                            ab2Var3.presentFragment(new yv1(i92));
                            break;
                        case 1:
                            wa2 wa2Var = ab2Var3.V0;
                            long j32 = ab2Var3.G0;
                            if (!ab2Var3.s.g()) {
                                qzc b22 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        vub vubVar42 = ab2Var3.C0;
                                        if (vubVar42 != null) {
                                            TLRPC.Photo photo = vubVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ab2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            uh2 uh2Var = new uh2(bundle);
                            uh2Var.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ab2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            uh2 uh2Var2 = new uh2(bundle2);
                            uh2Var2.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var2);
                            break;
                        case 4:
                            ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                            break;
                        case 5:
                            ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                            break;
                        case 6:
                            ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                            break;
                        case 7:
                            ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ab2Var3.G0);
                            ab2Var3.presentFragment(new mg1(bundle3));
                            break;
                        case 9:
                            ab2Var3.presentFragment(new dc(ab2Var3.G0));
                            break;
                        case 10:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                            break;
                        case 11:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                            break;
                        case 12:
                            ab2Var3.v0();
                            break;
                        case 13:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                            break;
                        case 14:
                            ab2Var3.q0();
                            break;
                        case 15:
                            ab2 ab2Var4 = this.b;
                            qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(ab2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.p0 = -ab2Var3.A0;
                                vub vubVar5 = ab2Var3.C0;
                                if (vubVar5 != null) {
                                    iub iubVar = vubVar5.location;
                                    if (iubVar instanceof jub) {
                                        qj6Var.L0 = (jub) iubVar;
                                    }
                                }
                                qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                ab2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = ab2Var3.A0;
                            tfe tfeVar72 = ab2Var3.L;
                            nb2 nb2Var = new nb2(j42, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                            vub vubVar6 = ab2Var3.C0;
                            nb2Var.c0 = vubVar6;
                            if (vubVar6 != null) {
                                xzb xzbVar = vubVar6.exported_invite;
                                if (xzbVar != null) {
                                    nb2Var.p0 = xzbVar;
                                } else {
                                    nb2Var.l0(false);
                                }
                            }
                            ab2Var3.presentFragment(nb2Var);
                            break;
                        case 18:
                            nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                            nb2Var2.u0 = true;
                            ab2Var3.presentFragment(nb2Var2);
                            break;
                        case 19:
                            long j5 = ab2Var3.A0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.S = false;
                            dc2Var.T = false;
                            dc2Var.I = j5;
                            tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                            dc2Var.f = O02;
                            dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                            dc2Var.h = ab2Var3.C0;
                            ab2Var3.presentFragment(dc2Var);
                            break;
                        case 20:
                            vr8 vr8Var = new vr8(ab2Var3.A0);
                            vr8Var.s = new sa2(ab2Var3, b42);
                            ab2Var3.presentFragment(vr8Var);
                            break;
                        case 21:
                            ab2Var3.n0();
                            break;
                        case 22:
                            wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                            wi5Var.c = ab2Var3.Q0;
                            wi5Var.p0 = ab2Var3;
                            ab2Var3.presentFragment(wi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ab2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                            uh2 uh2Var3 = new uh2(bundle4);
                            uh2Var3.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var3);
                            break;
                        case 24:
                            xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                            vub vubVar7 = ab2Var3.C0;
                            xq6Var.u0(vubVar7, vubVar7.exported_invite);
                            ab2Var3.presentFragment(xq6Var);
                            break;
                        default:
                            if (!pe2.V(ab2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ab2Var3.A0);
                                ze2 ze2Var = new ze2(bundle5);
                                vub vubVar8 = ab2Var3.C0;
                                ze2Var.b = vubVar8;
                                if (vubVar8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    qwb qwbVar = vubVar8.available_reactions;
                                    if (qwbVar instanceof rwb) {
                                        ze2Var.w = (byte) 0;
                                    } else if (qwbVar instanceof swb) {
                                        ze2Var.w = (byte) 2;
                                    } else if (qwbVar instanceof twb) {
                                        twb twbVar = (twb) qwbVar;
                                        while (r9 < twbVar.reactions.size()) {
                                            if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                ab2Var3.presentFragment(ze2Var);
                                break;
                            } else {
                                ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                break;
                            }
                    }
                }
            });
            if (pe2.R(ab2Var.B0)) {
            }
            ab2Var.W.addView(ab2Var.T, nqh.o(-1, i2));
            tfeVar = ab2Var.j0;
            if (tfeVar != null) {
            }
            if (!ab2Var.N0) {
                ab2Var.W.addView(ab2Var.c0, nqh.o(-1, i2));
            }
            if (!ab2Var.N0) {
            }
            ab2Var.W.addView(ab2Var.b0, nqh.o(-1, i2));
            ab2Var.W.addView(ab2Var.Y, nqh.o(-1, i2));
            tfeVar2 = ab2Var.Z;
            if (tfeVar2 != null) {
                ab2Var.W.addView(tfeVar2, nqh.o(-1, i2));
            }
            if (ab2Var.N0) {
            }
            if (ab2Var.N0) {
            }
            i6 = -1;
            ab2Var.W.addView(ab2Var.c0, nqh.o(-1, i2));
            tfeVar3 = ab2Var.f0;
            if (tfeVar3 != null) {
            }
            tfeVar4 = ab2Var.d0;
            if (tfeVar4 != null) {
            }
            tfeVar5 = ab2Var.e0;
            if (tfeVar5 != null) {
            }
            if (ab2Var.e0 != null) {
                ab2Var.e0.setVisibility(0);
            }
            tfeVar6 = ab2Var.d0;
            if (tfeVar6 != null) {
            }
        }
        if (ab2Var.H0 != null) {
            tfe tfeVar28 = new tfe(context2);
            ab2Var.p0 = tfeVar28;
            wu9 L02 = aje.L0(false);
            int i12 = aje.c6;
            cke.Q(tfeVar28, L02, yjeVar, cke.M(i12));
            ab2Var.p0.setPrioritizeTitleOverValue(true);
            ab2Var.W.addView(ab2Var.p0, nqh.o(-1, i2));
            final byte b22 = 8;
            ab2Var.p0.setOnClickListener(new View.OnClickListener(ab2Var) { // from class: ma2
                public final /* synthetic */ ab2 b;

                {
                    this.b = ab2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b22;
                    yt5 yt5Var = null;
                    byte b42 = 4;
                    ab2 ab2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = g59.i(9, "chatMode");
                            i92.putLong("chat_id", ab2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                            ab2Var3.presentFragment(new yv1(i92));
                            break;
                        case 1:
                            wa2 wa2Var = ab2Var3.V0;
                            long j32 = ab2Var3.G0;
                            if (!ab2Var3.s.g()) {
                                qzc b222 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        vub vubVar42 = ab2Var3.C0;
                                        if (vubVar42 != null) {
                                            TLRPC.Photo photo = vubVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ab2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            uh2 uh2Var = new uh2(bundle);
                            uh2Var.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ab2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            uh2 uh2Var2 = new uh2(bundle2);
                            uh2Var2.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var2);
                            break;
                        case 4:
                            ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                            break;
                        case 5:
                            ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                            break;
                        case 6:
                            ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                            break;
                        case 7:
                            ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ab2Var3.G0);
                            ab2Var3.presentFragment(new mg1(bundle3));
                            break;
                        case 9:
                            ab2Var3.presentFragment(new dc(ab2Var3.G0));
                            break;
                        case 10:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                            break;
                        case 11:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                            break;
                        case 12:
                            ab2Var3.v0();
                            break;
                        case 13:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                            break;
                        case 14:
                            ab2Var3.q0();
                            break;
                        case 15:
                            ab2 ab2Var4 = this.b;
                            qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(ab2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.p0 = -ab2Var3.A0;
                                vub vubVar5 = ab2Var3.C0;
                                if (vubVar5 != null) {
                                    iub iubVar = vubVar5.location;
                                    if (iubVar instanceof jub) {
                                        qj6Var.L0 = (jub) iubVar;
                                    }
                                }
                                qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                ab2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = ab2Var3.A0;
                            tfe tfeVar72 = ab2Var3.L;
                            nb2 nb2Var = new nb2(j42, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                            vub vubVar6 = ab2Var3.C0;
                            nb2Var.c0 = vubVar6;
                            if (vubVar6 != null) {
                                xzb xzbVar = vubVar6.exported_invite;
                                if (xzbVar != null) {
                                    nb2Var.p0 = xzbVar;
                                } else {
                                    nb2Var.l0(false);
                                }
                            }
                            ab2Var3.presentFragment(nb2Var);
                            break;
                        case 18:
                            nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                            nb2Var2.u0 = true;
                            ab2Var3.presentFragment(nb2Var2);
                            break;
                        case 19:
                            long j5 = ab2Var3.A0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.S = false;
                            dc2Var.T = false;
                            dc2Var.I = j5;
                            tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                            dc2Var.f = O02;
                            dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                            dc2Var.h = ab2Var3.C0;
                            ab2Var3.presentFragment(dc2Var);
                            break;
                        case 20:
                            vr8 vr8Var = new vr8(ab2Var3.A0);
                            vr8Var.s = new sa2(ab2Var3, b42);
                            ab2Var3.presentFragment(vr8Var);
                            break;
                        case 21:
                            ab2Var3.n0();
                            break;
                        case 22:
                            wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                            wi5Var.c = ab2Var3.Q0;
                            wi5Var.p0 = ab2Var3;
                            ab2Var3.presentFragment(wi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ab2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                            uh2 uh2Var3 = new uh2(bundle4);
                            uh2Var3.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var3);
                            break;
                        case 24:
                            xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                            vub vubVar7 = ab2Var3.C0;
                            xq6Var.u0(vubVar7, vubVar7.exported_invite);
                            ab2Var3.presentFragment(xq6Var);
                            break;
                        default:
                            if (!pe2.V(ab2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ab2Var3.A0);
                                ze2 ze2Var = new ze2(bundle5);
                                vub vubVar8 = ab2Var3.C0;
                                ze2Var.b = vubVar8;
                                if (vubVar8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    qwb qwbVar = vubVar8.available_reactions;
                                    if (qwbVar instanceof rwb) {
                                        ze2Var.w = (byte) 0;
                                    } else if (qwbVar instanceof swb) {
                                        ze2Var.w = (byte) 2;
                                    } else if (qwbVar instanceof twb) {
                                        twb twbVar = (twb) qwbVar;
                                        while (r9 < twbVar.reactions.size()) {
                                            if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                ab2Var3.presentFragment(ze2Var);
                                break;
                            } else {
                                ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                break;
                            }
                    }
                }
            });
            ab2Var.E0();
            tfe tfeVar29 = new tfe(context2);
            ab2Var.s0 = tfeVar29;
            cke.Q(tfeVar29, aje.L0(false), yjeVar, cke.M(i12));
            ab2Var.s0.s(j0(ki6.L0(2131754331)), "", R.drawable.msg_shareout, true);
            ab2Var.W.addView(ab2Var.s0, nqh.o(-1, i2));
            final byte b23 = 9;
            ab2Var.s0.setOnClickListener(new View.OnClickListener(ab2Var) { // from class: ma2
                public final /* synthetic */ ab2 b;

                {
                    this.b = ab2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b23;
                    yt5 yt5Var = null;
                    byte b42 = 4;
                    ab2 ab2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = g59.i(9, "chatMode");
                            i92.putLong("chat_id", ab2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                            ab2Var3.presentFragment(new yv1(i92));
                            break;
                        case 1:
                            wa2 wa2Var = ab2Var3.V0;
                            long j32 = ab2Var3.G0;
                            if (!ab2Var3.s.g()) {
                                qzc b222 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        vub vubVar42 = ab2Var3.C0;
                                        if (vubVar42 != null) {
                                            TLRPC.Photo photo = vubVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ab2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            uh2 uh2Var = new uh2(bundle);
                            uh2Var.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ab2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            uh2 uh2Var2 = new uh2(bundle2);
                            uh2Var2.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var2);
                            break;
                        case 4:
                            ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                            break;
                        case 5:
                            ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                            break;
                        case 6:
                            ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                            break;
                        case 7:
                            ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ab2Var3.G0);
                            ab2Var3.presentFragment(new mg1(bundle3));
                            break;
                        case 9:
                            ab2Var3.presentFragment(new dc(ab2Var3.G0));
                            break;
                        case 10:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                            break;
                        case 11:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                            break;
                        case 12:
                            ab2Var3.v0();
                            break;
                        case 13:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                            break;
                        case 14:
                            ab2Var3.q0();
                            break;
                        case 15:
                            ab2 ab2Var4 = this.b;
                            qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(ab2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.p0 = -ab2Var3.A0;
                                vub vubVar5 = ab2Var3.C0;
                                if (vubVar5 != null) {
                                    iub iubVar = vubVar5.location;
                                    if (iubVar instanceof jub) {
                                        qj6Var.L0 = (jub) iubVar;
                                    }
                                }
                                qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                ab2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = ab2Var3.A0;
                            tfe tfeVar72 = ab2Var3.L;
                            nb2 nb2Var = new nb2(j42, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                            vub vubVar6 = ab2Var3.C0;
                            nb2Var.c0 = vubVar6;
                            if (vubVar6 != null) {
                                xzb xzbVar = vubVar6.exported_invite;
                                if (xzbVar != null) {
                                    nb2Var.p0 = xzbVar;
                                } else {
                                    nb2Var.l0(false);
                                }
                            }
                            ab2Var3.presentFragment(nb2Var);
                            break;
                        case 18:
                            nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                            nb2Var2.u0 = true;
                            ab2Var3.presentFragment(nb2Var2);
                            break;
                        case 19:
                            long j5 = ab2Var3.A0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.S = false;
                            dc2Var.T = false;
                            dc2Var.I = j5;
                            tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                            dc2Var.f = O02;
                            dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                            dc2Var.h = ab2Var3.C0;
                            ab2Var3.presentFragment(dc2Var);
                            break;
                        case 20:
                            vr8 vr8Var = new vr8(ab2Var3.A0);
                            vr8Var.s = new sa2(ab2Var3, b42);
                            ab2Var3.presentFragment(vr8Var);
                            break;
                        case 21:
                            ab2Var3.n0();
                            break;
                        case 22:
                            wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                            wi5Var.c = ab2Var3.Q0;
                            wi5Var.p0 = ab2Var3;
                            ab2Var3.presentFragment(wi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ab2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                            uh2 uh2Var3 = new uh2(bundle4);
                            uh2Var3.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var3);
                            break;
                        case 24:
                            xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                            vub vubVar7 = ab2Var3.C0;
                            xq6Var.u0(vubVar7, vubVar7.exported_invite);
                            ab2Var3.presentFragment(xq6Var);
                            break;
                        default:
                            if (!pe2.V(ab2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ab2Var3.A0);
                                ze2 ze2Var = new ze2(bundle5);
                                vub vubVar8 = ab2Var3.C0;
                                ze2Var.b = vubVar8;
                                if (vubVar8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    qwb qwbVar = vubVar8.available_reactions;
                                    if (qwbVar instanceof rwb) {
                                        ze2Var.w = (byte) 0;
                                    } else if (qwbVar instanceof swb) {
                                        ze2Var.w = (byte) 2;
                                    } else if (qwbVar instanceof twb) {
                                        twb twbVar = (twb) qwbVar;
                                        while (r9 < twbVar.reactions.size()) {
                                            if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                ab2Var3.presentFragment(ze2Var);
                                break;
                            } else {
                                ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                break;
                            }
                    }
                }
            });
            ab2Var.s0.h(45, ab2Var.I0 == null, false);
            rzc rzcVar = ab2Var.I0;
            if (rzcVar != null) {
                tfe tfeVar30 = ab2Var.s0;
                if (rzcVar.starref_program == null) {
                    format = ki6.L0(2131754330);
                    z2 = false;
                } else {
                    z2 = false;
                    format = String.format(Locale.US, "%.1f%%", Float.valueOf(r0.commission_permille / 10.0f));
                }
                tfeVar30.w(format, z2);
            }
            if (!ab2Var.getMessagesController().r4.R2.f()) {
                ab2Var.s0.setVisibility(8);
            }
            tfe tfeVar31 = new tfe(context2);
            ab2Var.t0 = tfeVar31;
            cke.Q(tfeVar31, aje.L0(false), yjeVar, cke.M(i12));
            ab2Var.t0.o(R.drawable.msg_log, ki6.L0(2131753047), true);
            ab2Var.W.addView(ab2Var.t0, nqh.o(-1, i2));
            final byte b24 = 10;
            ab2Var.t0.setOnClickListener(new View.OnClickListener(ab2Var) { // from class: ma2
                public final /* synthetic */ ab2 b;

                {
                    this.b = ab2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b24;
                    yt5 yt5Var = null;
                    byte b42 = 4;
                    ab2 ab2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = g59.i(9, "chatMode");
                            i92.putLong("chat_id", ab2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                            ab2Var3.presentFragment(new yv1(i92));
                            break;
                        case 1:
                            wa2 wa2Var = ab2Var3.V0;
                            long j32 = ab2Var3.G0;
                            if (!ab2Var3.s.g()) {
                                qzc b222 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        vub vubVar42 = ab2Var3.C0;
                                        if (vubVar42 != null) {
                                            TLRPC.Photo photo = vubVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ab2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            uh2 uh2Var = new uh2(bundle);
                            uh2Var.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ab2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            uh2 uh2Var2 = new uh2(bundle2);
                            uh2Var2.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var2);
                            break;
                        case 4:
                            ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                            break;
                        case 5:
                            ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                            break;
                        case 6:
                            ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                            break;
                        case 7:
                            ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ab2Var3.G0);
                            ab2Var3.presentFragment(new mg1(bundle3));
                            break;
                        case 9:
                            ab2Var3.presentFragment(new dc(ab2Var3.G0));
                            break;
                        case 10:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                            break;
                        case 11:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                            break;
                        case 12:
                            ab2Var3.v0();
                            break;
                        case 13:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                            break;
                        case 14:
                            ab2Var3.q0();
                            break;
                        case 15:
                            ab2 ab2Var4 = this.b;
                            qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(ab2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.p0 = -ab2Var3.A0;
                                vub vubVar5 = ab2Var3.C0;
                                if (vubVar5 != null) {
                                    iub iubVar = vubVar5.location;
                                    if (iubVar instanceof jub) {
                                        qj6Var.L0 = (jub) iubVar;
                                    }
                                }
                                qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                ab2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = ab2Var3.A0;
                            tfe tfeVar72 = ab2Var3.L;
                            nb2 nb2Var = new nb2(j42, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                            vub vubVar6 = ab2Var3.C0;
                            nb2Var.c0 = vubVar6;
                            if (vubVar6 != null) {
                                xzb xzbVar = vubVar6.exported_invite;
                                if (xzbVar != null) {
                                    nb2Var.p0 = xzbVar;
                                } else {
                                    nb2Var.l0(false);
                                }
                            }
                            ab2Var3.presentFragment(nb2Var);
                            break;
                        case 18:
                            nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                            nb2Var2.u0 = true;
                            ab2Var3.presentFragment(nb2Var2);
                            break;
                        case 19:
                            long j5 = ab2Var3.A0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.S = false;
                            dc2Var.T = false;
                            dc2Var.I = j5;
                            tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                            dc2Var.f = O02;
                            dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                            dc2Var.h = ab2Var3.C0;
                            ab2Var3.presentFragment(dc2Var);
                            break;
                        case 20:
                            vr8 vr8Var = new vr8(ab2Var3.A0);
                            vr8Var.s = new sa2(ab2Var3, b42);
                            ab2Var3.presentFragment(vr8Var);
                            break;
                        case 21:
                            ab2Var3.n0();
                            break;
                        case 22:
                            wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                            wi5Var.c = ab2Var3.Q0;
                            wi5Var.p0 = ab2Var3;
                            ab2Var3.presentFragment(wi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ab2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                            uh2 uh2Var3 = new uh2(bundle4);
                            uh2Var3.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var3);
                            break;
                        case 24:
                            xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                            vub vubVar7 = ab2Var3.C0;
                            xq6Var.u0(vubVar7, vubVar7.exported_invite);
                            ab2Var3.presentFragment(xq6Var);
                            break;
                        default:
                            if (!pe2.V(ab2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ab2Var3.A0);
                                ze2 ze2Var = new ze2(bundle5);
                                vub vubVar8 = ab2Var3.C0;
                                ze2Var.b = vubVar8;
                                if (vubVar8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    qwb qwbVar = vubVar8.available_reactions;
                                    if (qwbVar instanceof rwb) {
                                        ze2Var.w = (byte) 0;
                                    } else if (qwbVar instanceof swb) {
                                        ze2Var.w = (byte) 2;
                                    } else if (qwbVar instanceof twb) {
                                        twb twbVar = (twb) qwbVar;
                                        while (r9 < twbVar.reactions.size()) {
                                            if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                ab2Var3.presentFragment(ze2Var);
                                break;
                            } else {
                                ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                break;
                            }
                    }
                }
            });
            tfe tfeVar32 = new tfe(context2);
            ab2Var.u0 = tfeVar32;
            cke.Q(tfeVar32, aje.L0(false), yjeVar, cke.M(i12));
            ab2Var.u0.o(R.drawable.msg_media, ki6.L0(2131753048), true);
            ab2Var.W.addView(ab2Var.u0, nqh.o(-1, i2));
            final byte b25 = 11;
            ab2Var.u0.setOnClickListener(new View.OnClickListener(ab2Var) { // from class: ma2
                public final /* synthetic */ ab2 b;

                {
                    this.b = ab2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b25;
                    yt5 yt5Var = null;
                    byte b42 = 4;
                    ab2 ab2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = g59.i(9, "chatMode");
                            i92.putLong("chat_id", ab2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                            ab2Var3.presentFragment(new yv1(i92));
                            break;
                        case 1:
                            wa2 wa2Var = ab2Var3.V0;
                            long j32 = ab2Var3.G0;
                            if (!ab2Var3.s.g()) {
                                qzc b222 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        vub vubVar42 = ab2Var3.C0;
                                        if (vubVar42 != null) {
                                            TLRPC.Photo photo = vubVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ab2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            uh2 uh2Var = new uh2(bundle);
                            uh2Var.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ab2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            uh2 uh2Var2 = new uh2(bundle2);
                            uh2Var2.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var2);
                            break;
                        case 4:
                            ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                            break;
                        case 5:
                            ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                            break;
                        case 6:
                            ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                            break;
                        case 7:
                            ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ab2Var3.G0);
                            ab2Var3.presentFragment(new mg1(bundle3));
                            break;
                        case 9:
                            ab2Var3.presentFragment(new dc(ab2Var3.G0));
                            break;
                        case 10:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                            break;
                        case 11:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                            break;
                        case 12:
                            ab2Var3.v0();
                            break;
                        case 13:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                            break;
                        case 14:
                            ab2Var3.q0();
                            break;
                        case 15:
                            ab2 ab2Var4 = this.b;
                            qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(ab2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.p0 = -ab2Var3.A0;
                                vub vubVar5 = ab2Var3.C0;
                                if (vubVar5 != null) {
                                    iub iubVar = vubVar5.location;
                                    if (iubVar instanceof jub) {
                                        qj6Var.L0 = (jub) iubVar;
                                    }
                                }
                                qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                ab2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = ab2Var3.A0;
                            tfe tfeVar72 = ab2Var3.L;
                            nb2 nb2Var = new nb2(j42, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                            vub vubVar6 = ab2Var3.C0;
                            nb2Var.c0 = vubVar6;
                            if (vubVar6 != null) {
                                xzb xzbVar = vubVar6.exported_invite;
                                if (xzbVar != null) {
                                    nb2Var.p0 = xzbVar;
                                } else {
                                    nb2Var.l0(false);
                                }
                            }
                            ab2Var3.presentFragment(nb2Var);
                            break;
                        case 18:
                            nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                            nb2Var2.u0 = true;
                            ab2Var3.presentFragment(nb2Var2);
                            break;
                        case 19:
                            long j5 = ab2Var3.A0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.S = false;
                            dc2Var.T = false;
                            dc2Var.I = j5;
                            tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                            dc2Var.f = O02;
                            dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                            dc2Var.h = ab2Var3.C0;
                            ab2Var3.presentFragment(dc2Var);
                            break;
                        case 20:
                            vr8 vr8Var = new vr8(ab2Var3.A0);
                            vr8Var.s = new sa2(ab2Var3, b42);
                            ab2Var3.presentFragment(vr8Var);
                            break;
                        case 21:
                            ab2Var3.n0();
                            break;
                        case 22:
                            wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                            wi5Var.c = ab2Var3.Q0;
                            wi5Var.p0 = ab2Var3;
                            ab2Var3.presentFragment(wi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ab2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                            uh2 uh2Var3 = new uh2(bundle4);
                            uh2Var3.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var3);
                            break;
                        case 24:
                            xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                            vub vubVar7 = ab2Var3.C0;
                            xq6Var.u0(vubVar7, vubVar7.exported_invite);
                            ab2Var3.presentFragment(xq6Var);
                            break;
                        default:
                            if (!pe2.V(ab2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ab2Var3.A0);
                                ze2 ze2Var = new ze2(bundle5);
                                vub vubVar8 = ab2Var3.C0;
                                ze2Var.b = vubVar8;
                                if (vubVar8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    qwb qwbVar = vubVar8.available_reactions;
                                    if (qwbVar instanceof rwb) {
                                        ze2Var.w = (byte) 0;
                                    } else if (qwbVar instanceof swb) {
                                        ze2Var.w = (byte) 2;
                                    } else if (qwbVar instanceof twb) {
                                        twb twbVar = (twb) qwbVar;
                                        while (r9 < twbVar.reactions.size()) {
                                            if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                ab2Var3.presentFragment(ze2Var);
                                break;
                            } else {
                                ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                break;
                            }
                    }
                }
            });
            tfe tfeVar33 = new tfe(context2);
            ab2Var.v0 = tfeVar33;
            cke.Q(tfeVar33, aje.L0(false), yjeVar, cke.M(i12));
            ab2Var.v0.o(R.drawable.msg_bot, ki6.L0(2131753056), true);
            ab2Var.W.addView(ab2Var.v0, nqh.o(-1, i2));
            final byte b26 = 13;
            ab2Var.v0.setOnClickListener(new View.OnClickListener(ab2Var) { // from class: ma2
                public final /* synthetic */ ab2 b;

                {
                    this.b = ab2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b26;
                    yt5 yt5Var = null;
                    byte b42 = 4;
                    ab2 ab2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = g59.i(9, "chatMode");
                            i92.putLong("chat_id", ab2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                            ab2Var3.presentFragment(new yv1(i92));
                            break;
                        case 1:
                            wa2 wa2Var = ab2Var3.V0;
                            long j32 = ab2Var3.G0;
                            if (!ab2Var3.s.g()) {
                                qzc b222 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        vub vubVar42 = ab2Var3.C0;
                                        if (vubVar42 != null) {
                                            TLRPC.Photo photo = vubVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ab2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            uh2 uh2Var = new uh2(bundle);
                            uh2Var.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ab2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            uh2 uh2Var2 = new uh2(bundle2);
                            uh2Var2.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var2);
                            break;
                        case 4:
                            ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                            break;
                        case 5:
                            ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                            break;
                        case 6:
                            ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                            break;
                        case 7:
                            ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ab2Var3.G0);
                            ab2Var3.presentFragment(new mg1(bundle3));
                            break;
                        case 9:
                            ab2Var3.presentFragment(new dc(ab2Var3.G0));
                            break;
                        case 10:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                            break;
                        case 11:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                            break;
                        case 12:
                            ab2Var3.v0();
                            break;
                        case 13:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                            break;
                        case 14:
                            ab2Var3.q0();
                            break;
                        case 15:
                            ab2 ab2Var4 = this.b;
                            qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(ab2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.p0 = -ab2Var3.A0;
                                vub vubVar5 = ab2Var3.C0;
                                if (vubVar5 != null) {
                                    iub iubVar = vubVar5.location;
                                    if (iubVar instanceof jub) {
                                        qj6Var.L0 = (jub) iubVar;
                                    }
                                }
                                qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                ab2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = ab2Var3.A0;
                            tfe tfeVar72 = ab2Var3.L;
                            nb2 nb2Var = new nb2(j42, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                            vub vubVar6 = ab2Var3.C0;
                            nb2Var.c0 = vubVar6;
                            if (vubVar6 != null) {
                                xzb xzbVar = vubVar6.exported_invite;
                                if (xzbVar != null) {
                                    nb2Var.p0 = xzbVar;
                                } else {
                                    nb2Var.l0(false);
                                }
                            }
                            ab2Var3.presentFragment(nb2Var);
                            break;
                        case 18:
                            nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                            nb2Var2.u0 = true;
                            ab2Var3.presentFragment(nb2Var2);
                            break;
                        case 19:
                            long j5 = ab2Var3.A0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.S = false;
                            dc2Var.T = false;
                            dc2Var.I = j5;
                            tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                            dc2Var.f = O02;
                            dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                            dc2Var.h = ab2Var3.C0;
                            ab2Var3.presentFragment(dc2Var);
                            break;
                        case 20:
                            vr8 vr8Var = new vr8(ab2Var3.A0);
                            vr8Var.s = new sa2(ab2Var3, b42);
                            ab2Var3.presentFragment(vr8Var);
                            break;
                        case 21:
                            ab2Var3.n0();
                            break;
                        case 22:
                            wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                            wi5Var.c = ab2Var3.Q0;
                            wi5Var.p0 = ab2Var3;
                            ab2Var3.presentFragment(wi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ab2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                            uh2 uh2Var3 = new uh2(bundle4);
                            uh2Var3.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var3);
                            break;
                        case 24:
                            xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                            vub vubVar7 = ab2Var3.C0;
                            xq6Var.u0(vubVar7, vubVar7.exported_invite);
                            ab2Var3.presentFragment(xq6Var);
                            break;
                        default:
                            if (!pe2.V(ab2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ab2Var3.A0);
                                ze2 ze2Var = new ze2(bundle5);
                                vub vubVar8 = ab2Var3.C0;
                                ze2Var.b = vubVar8;
                                if (vubVar8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    qwb qwbVar = vubVar8.available_reactions;
                                    if (qwbVar instanceof rwb) {
                                        ze2Var.w = (byte) 0;
                                    } else if (qwbVar instanceof swb) {
                                        ze2Var.w = (byte) 2;
                                    } else if (qwbVar instanceof twb) {
                                        twb twbVar = (twb) qwbVar;
                                        while (r9 < twbVar.reactions.size()) {
                                            if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                ab2Var3.presentFragment(ze2Var);
                                break;
                            } else {
                                ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                break;
                            }
                    }
                }
            });
        }
        tub tubVar7 = ab2Var.B0;
        final byte b27 = 14;
        if (tubVar7 != null) {
            if (!pe2.N(tubVar7)) {
                ab2Var.W.setVisibility(8);
                ab2Var.K.setVisibility(8);
            }
            t1Var.addView(new yka(context2), nqh.o(-1, i2));
        } else if (ab2Var.H0 != null) {
            ab2Var.w0 = new jge(12, ab2Var.resourceProvider, context2);
            String L03 = ki6.L0(2131752998);
            SpannableString valueOf = SpannableString.valueOf(L03);
            int indexOf = L03.indexOf("@BotFather");
            if (indexOf != -1) {
                valueOf.setSpan(new za2((byte) 0), indexOf, indexOf + 10, 33);
            }
            ab2Var.w0.setText(valueOf);
            t1Var.addView(ab2Var.w0, nqh.o(-1, i2));
            tfe tfeVar34 = new tfe(context2);
            ab2Var.y0 = tfeVar34;
            wu9 L04 = aje.L0(true);
            yje M = cke.M(i);
            int i13 = aje.c6;
            cke.Q(tfeVar34, L04, M, cke.M(i13));
            ab2Var.y0.o(R.drawable.menu_factcheck, ki6.L0(2131752872), false);
            tfe tfeVar35 = ab2Var.y0;
            int i14 = aje.k6;
            tfeVar35.g(i14, i14);
            t1Var.addView(ab2Var.y0, nqh.o(-1, i2));
            ab2Var.y0.setOnClickListener(new View.OnClickListener(ab2Var) { // from class: ma2
                public final /* synthetic */ ab2 b;

                {
                    this.b = ab2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b27;
                    yt5 yt5Var = null;
                    byte b42 = 4;
                    ab2 ab2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = g59.i(9, "chatMode");
                            i92.putLong("chat_id", ab2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                            ab2Var3.presentFragment(new yv1(i92));
                            break;
                        case 1:
                            wa2 wa2Var = ab2Var3.V0;
                            long j32 = ab2Var3.G0;
                            if (!ab2Var3.s.g()) {
                                qzc b222 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        vub vubVar42 = ab2Var3.C0;
                                        if (vubVar42 != null) {
                                            TLRPC.Photo photo = vubVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ab2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            uh2 uh2Var = new uh2(bundle);
                            uh2Var.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ab2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            uh2 uh2Var2 = new uh2(bundle2);
                            uh2Var2.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var2);
                            break;
                        case 4:
                            ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                            break;
                        case 5:
                            ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                            break;
                        case 6:
                            ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                            break;
                        case 7:
                            ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ab2Var3.G0);
                            ab2Var3.presentFragment(new mg1(bundle3));
                            break;
                        case 9:
                            ab2Var3.presentFragment(new dc(ab2Var3.G0));
                            break;
                        case 10:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                            break;
                        case 11:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                            break;
                        case 12:
                            ab2Var3.v0();
                            break;
                        case 13:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                            break;
                        case 14:
                            ab2Var3.q0();
                            break;
                        case 15:
                            ab2 ab2Var4 = this.b;
                            qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(ab2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.p0 = -ab2Var3.A0;
                                vub vubVar5 = ab2Var3.C0;
                                if (vubVar5 != null) {
                                    iub iubVar = vubVar5.location;
                                    if (iubVar instanceof jub) {
                                        qj6Var.L0 = (jub) iubVar;
                                    }
                                }
                                qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                ab2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = ab2Var3.A0;
                            tfe tfeVar72 = ab2Var3.L;
                            nb2 nb2Var = new nb2(j42, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                            vub vubVar6 = ab2Var3.C0;
                            nb2Var.c0 = vubVar6;
                            if (vubVar6 != null) {
                                xzb xzbVar = vubVar6.exported_invite;
                                if (xzbVar != null) {
                                    nb2Var.p0 = xzbVar;
                                } else {
                                    nb2Var.l0(false);
                                }
                            }
                            ab2Var3.presentFragment(nb2Var);
                            break;
                        case 18:
                            nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                            nb2Var2.u0 = true;
                            ab2Var3.presentFragment(nb2Var2);
                            break;
                        case 19:
                            long j5 = ab2Var3.A0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.S = false;
                            dc2Var.T = false;
                            dc2Var.I = j5;
                            tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j5));
                            dc2Var.f = O02;
                            dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                            dc2Var.h = ab2Var3.C0;
                            ab2Var3.presentFragment(dc2Var);
                            break;
                        case 20:
                            vr8 vr8Var = new vr8(ab2Var3.A0);
                            vr8Var.s = new sa2(ab2Var3, b42);
                            ab2Var3.presentFragment(vr8Var);
                            break;
                        case 21:
                            ab2Var3.n0();
                            break;
                        case 22:
                            wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                            wi5Var.c = ab2Var3.Q0;
                            wi5Var.p0 = ab2Var3;
                            ab2Var3.presentFragment(wi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ab2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                            uh2 uh2Var3 = new uh2(bundle4);
                            uh2Var3.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var3);
                            break;
                        case 24:
                            xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                            vub vubVar7 = ab2Var3.C0;
                            xq6Var.u0(vubVar7, vubVar7.exported_invite);
                            ab2Var3.presentFragment(xq6Var);
                            break;
                        default:
                            if (!pe2.V(ab2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ab2Var3.A0);
                                ze2 ze2Var = new ze2(bundle5);
                                vub vubVar8 = ab2Var3.C0;
                                ze2Var.b = vubVar8;
                                if (vubVar8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    qwb qwbVar = vubVar8.available_reactions;
                                    if (qwbVar instanceof rwb) {
                                        ze2Var.w = (byte) 0;
                                    } else if (qwbVar instanceof swb) {
                                        ze2Var.w = (byte) 2;
                                    } else if (qwbVar instanceof twb) {
                                        twb twbVar = (twb) qwbVar;
                                        while (r9 < twbVar.reactions.size()) {
                                            if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                ab2Var3.presentFragment(ze2Var);
                                break;
                            } else {
                                ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                break;
                            }
                    }
                }
            });
            jge jgeVar2 = new jge(12, ab2Var.resourceProvider, context2);
            ab2Var.x0 = jgeVar2;
            jgeVar2.setFixedSize(12);
            t1Var.addView(ab2Var.x0, nqh.o(-1, i2));
            tfe tfeVar36 = ab2Var.y0;
            rzc rzcVar2 = ab2Var.I0;
            tfeVar36.setVisibility((rzcVar2 == null || (oqbVar2 = rzcVar2.bot_info) == null || oqbVar2.verifier_settings == null) ? 8 : 0);
            jge jgeVar3 = ab2Var.x0;
            rzc rzcVar3 = ab2Var.I0;
            jgeVar3.setVisibility((rzcVar3 == null || (oqbVar = rzcVar3.bot_info) == null || oqbVar.verifier_settings == null) ? 8 : 0);
            qzc qzcVar2 = ab2Var.H0;
            if (qzcVar2.bot && qzcVar2.bot_can_edit) {
                LinearLayout linearLayout7 = new LinearLayout(context2);
                ab2Var.X = linearLayout7;
                linearLayout7.setOrientation(1);
                t1Var.addView(ab2Var.X, nqh.o(-1, i2));
                zl5 zl5Var = new zl5(context2);
                zl5Var.setText(ki6.L0(2131753067));
                ab2Var.X.addView(zl5Var, nqh.o(-1, i2));
                tfe tfeVar37 = new tfe(context2);
                ab2Var.q0 = tfeVar37;
                cke.Q(tfeVar37, aje.L0(false), yjeVar, cke.M(i13));
                ab2Var.q0.setPrioritizeTitleOverValue(true);
                ab2Var.X.addView(ab2Var.q0, nqh.o(-1, i2));
                final bv0 g = bv0.g(ab2Var.currentAccount);
                final byte b28 = 0;
                ab2Var.q0.setOnClickListener(new View.OnClickListener(ab2Var) { // from class: oa2
                    public final /* synthetic */ ab2 b;

                    {
                        this.b = ab2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b29 = b28;
                        bv0 bv0Var = g;
                        ab2 ab2Var3 = this.b;
                        switch (b29) {
                            case 0:
                                long j5 = ab2Var3.G0;
                                if (bv0Var.h(j5, false) != null) {
                                    ab2Var3.presentFragment(new ru0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = ab2Var3.G0;
                                if (bv0Var.h(j6, false) != null) {
                                    ab2Var3.presentFragment(new ru0(0, j6));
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
                            ab2Var.q0.s(ki6.L0(2131753065), spannableStringBuilder, R.drawable.outline_gram_24, true);
                        }
                    }
                    i4 = i13;
                    ab2Var.q0.s(ki6.L0(2131753065), spannableStringBuilder, R.drawable.outline_gram_24, true);
                } else {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
                    spannableStringBuilder2.setSpan(new th6(nm.M(30.0f), ab2Var.q0.c), 0, spannableStringBuilder2.length(), 33);
                    ab2Var.q0.s(ki6.L0(2131753065), spannableStringBuilder2, R.drawable.outline_gram_24, false);
                    i4 = i13;
                }
                ab2Var.q0.setVisibility(g.b(j3) ? 0 : 8);
                tfe tfeVar38 = new tfe(context2);
                ab2Var.r0 = tfeVar38;
                cke.Q(tfeVar38, aje.L0(false), null, cke.M(i4));
                final byte b29 = 1;
                ab2Var.r0.setPrioritizeTitleOverValue(true);
                ab2Var.X.addView(ab2Var.r0, nqh.o(-1, -2));
                ab2Var.r0.setOnClickListener(new View.OnClickListener(ab2Var) { // from class: oa2
                    public final /* synthetic */ ab2 b;

                    {
                        this.b = ab2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b292 = b29;
                        bv0 bv0Var = g;
                        ab2 ab2Var3 = this.b;
                        switch (b292) {
                            case 0:
                                long j5 = ab2Var3.G0;
                                if (bv0Var.h(j5, false) != null) {
                                    ab2Var3.presentFragment(new ru0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = ab2Var3.G0;
                                if (bv0Var.h(j6, false) != null) {
                                    ab2Var3.presentFragment(new ru0(0, j6));
                                    break;
                                }
                                break;
                        }
                    }
                });
                if (g.h(j3, false) != null) {
                    tfe tfeVar39 = ab2Var.r0;
                    String L05 = ki6.L0(2131753066);
                    if (g.c(j3).amount <= 0) {
                        z = false;
                    } else {
                        z = false;
                        charSequence = s7b.j1(false, TextUtils.concat("XTR", s7b.Q0(g.c(j3), 0.85f, ' ')), 0.85f, null);
                    }
                    tfeVar39.s(L05, charSequence, R.drawable.menu_premium_main, z);
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x");
                    spannableStringBuilder3.setSpan(new th6(nm.M(30.0f), ab2Var.r0.c), 0, spannableStringBuilder3.length(), 33);
                    ab2Var.r0.s(ki6.L0(2131753066), spannableStringBuilder3, R.drawable.menu_premium_main, false);
                }
                ab2Var.r0.setVisibility(g.a(j3) ? 0 : 8);
                jge jgeVar4 = new jge(12, ab2Var.getResourceProvider(), context2);
                jgeVar4.setFixedSize(12);
                num2 = num;
                jgeVar4.setTag(R.id.fit_width_tag, num2);
                t1Var.addView(jgeVar4, nqh.o(-1, 12));
                ab2Var.X.setVisibility((ab2Var.r0.getVisibility() == 0 || ab2Var.q0.getVisibility() == 0) ? 0 : 8);
                tubVar = ab2Var.B0;
                if ((tubVar == null && tubVar.creator) || ((qzcVar = ab2Var.H0) != null && qzcVar.bot && qzcVar.bot_can_edit)) {
                    if (tubVar != null) {
                        j = tubVar.linked_community_id;
                        j2 = -tubVar.id;
                    } else {
                        qzc qzcVar3 = ab2Var.H0;
                        j = qzcVar3.linked_community_id;
                        j2 = qzcVar3.id;
                    }
                    final long j5 = j2;
                    final long j6 = j;
                    final boolean z11 = ab2Var.H0 != null;
                    if (j6 != 0) {
                        vp2 vp2Var = new vp2(context2, ab2Var.resourceProvider);
                        ab2Var.l0 = vp2Var;
                        vp2Var.a(ab2Var.currentAccount, ab2Var.getMessagesController().O0(Long.valueOf(j6)));
                        vp2 vp2Var2 = ab2Var.l0;
                        final byte b30 = 0;
                        wu9 L06 = aje.L0(false);
                        int i16 = aje.c6;
                        cke.Q(vp2Var2, L06, null, cke.M(i16));
                        ab2Var.l0.setOnClickListener(new View.OnClickListener(ab2Var) { // from class: pa2
                            public final /* synthetic */ ab2 b;

                            {
                                this.b = ab2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (b30) {
                                    case 0:
                                        ab2 ab2Var3 = this.b;
                                        gj7 messagesController = ab2Var3.getMessagesController();
                                        long j7 = j6;
                                        if (!pe2.N(messagesController.O0(Long.valueOf(j7)))) {
                                            ab2Var3.showDialog(new tq2(ab2Var3, j7, null, null));
                                            break;
                                        } else {
                                            ab2Var3.presentFragment(new tp2(ss6.k(j7, "community_id")));
                                            break;
                                        }
                                    default:
                                        this.b.presentFragment(new mp2(ss6.k(j6, "dialog_id")));
                                        break;
                                }
                            }
                        });
                        t1Var.addView(ab2Var.l0, nqh.o(-1, -2));
                        tfe tfeVar40 = new tfe(context2);
                        ab2Var.n0 = tfeVar40;
                        tfeVar40.o(R.drawable.outline_community_remove_24, ki6.L0(z11 ? 2131751807 : ab2Var.N0 ? 2131751806 : 2131751805), false);
                        tfe tfeVar41 = ab2Var.n0;
                        int i17 = aje.j7;
                        tfeVar41.g(i17, i17);
                        cke.Q(ab2Var.n0, aje.L0(false), null, cke.M(i16));
                        ab2Var2 = ab2Var;
                        f = -2.0f;
                        ab2Var.n0.setOnClickListener(new View.OnClickListener() { // from class: qa2
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                String M0 = ki6.M0(2131751838, null);
                                ab2 ab2Var3 = ab2.this;
                                qk.s0(ab2Var3, M0, ki6.M0(z11 ? 2131751840 : ab2Var3.N0 ? 2131751839 : 2131751837, null), ki6.M0(2131745885, null), true, new x40(ab2Var3, j5, j6, (byte) 2));
                            }
                        });
                        t1Var.addView(ab2Var2.n0, nqh.o(-1, -2));
                        jge jgeVar5 = new jge(12, ab2Var2.getResourceProvider(), context2);
                        ab2Var2.o0 = jgeVar5;
                        jgeVar5.setFixedSize(14);
                        ab2Var2.o0.setTag(R.id.fit_width_tag, num2);
                        t1Var.addView(ab2Var2.o0, nqh.o(-1, 14));
                    } else {
                        ab2Var2 = ab2Var;
                        f = -2.0f;
                        tfe tfeVar42 = new tfe(context2);
                        ab2Var2.k0 = tfeVar42;
                        tfeVar42.g(aje.p6, aje.o6);
                        cke.V(ab2Var2.k0.getTextView(), aje.Rl);
                        cke.Q(ab2Var2.k0, aje.L0(false), null, cke.M(aje.c6));
                        ab2Var2.k0.o(R.drawable.msg_groups, ki6.L0(z11 ? 2131751904 : ab2Var2.N0 ? 2131751902 : 2131751899), false);
                        final byte b31 = 1;
                        ab2Var2.k0.setOnClickListener(new View.OnClickListener(ab2Var2) { // from class: pa2
                            public final /* synthetic */ ab2 b;

                            {
                                this.b = ab2Var2;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (b31) {
                                    case 0:
                                        ab2 ab2Var3 = this.b;
                                        gj7 messagesController = ab2Var3.getMessagesController();
                                        long j7 = j5;
                                        if (!pe2.N(messagesController.O0(Long.valueOf(j7)))) {
                                            ab2Var3.showDialog(new tq2(ab2Var3, j7, null, null));
                                            break;
                                        } else {
                                            ab2Var3.presentFragment(new tp2(ss6.k(j7, "community_id")));
                                            break;
                                        }
                                    default:
                                        this.b.presentFragment(new mp2(ss6.k(j5, "dialog_id")));
                                        break;
                                }
                            }
                        });
                        jge jgeVar6 = new jge(12, ab2Var2.resourceProvider, context2);
                        ab2Var2.m0 = jgeVar6;
                        jgeVar6.setText(ki6.L0(z11 ? 2131751903 : ab2Var2.N0 ? 2131751901 : 2131751898));
                        t1Var.addView(ab2Var2.k0, nqh.o(-1, -2));
                        t1Var.addView(ab2Var2.m0, nqh.o(-1, -2));
                    }
                } else {
                    ab2Var2 = ab2Var;
                    f = -2.0f;
                }
                tubVar2 = ab2Var2.B0;
                if (tubVar2 != null && tubVar2.creator) {
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    ab2Var2.h0 = frameLayout3;
                    t1Var.addView(frameLayout3, nqh.o(-1, -2));
                    rhe rheVar = new rhe(context2);
                    ab2Var2.i0 = rheVar;
                    cke.X(rheVar.getTextView(), aje.j7, null);
                    cke.Q(ab2Var2.i0, aje.L0(false), null, cke.M(aje.c6));
                    if (ab2Var2.H0 == null) {
                        ab2Var2.i0.b(ki6.L0(2131751489), false);
                    } else {
                        boolean z12 = ab2Var2.N0;
                        rhe rheVar2 = ab2Var2.i0;
                        if (z12) {
                            rheVar2.b(ki6.L0(2131752355), false);
                        } else {
                            rheVar2.b(ki6.L0(2131751495), false);
                        }
                    }
                    ab2Var2.h0.addView(ab2Var2.i0, nqh.c(f, -1));
                    final byte b32 = 15;
                    ab2Var2.i0.setOnClickListener(new View.OnClickListener(ab2Var2) { // from class: ma2
                        public final /* synthetic */ ab2 b;

                        {
                            this.b = ab2Var2;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b322 = b32;
                            yt5 yt5Var = null;
                            byte b42 = 4;
                            ab2 ab2Var3 = this.b;
                            switch (b322) {
                                case 0:
                                    Bundle i92 = g59.i(9, "chatMode");
                                    i92.putLong("chat_id", ab2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                                    ab2Var3.presentFragment(new yv1(i92));
                                    break;
                                case 1:
                                    wa2 wa2Var = ab2Var3.V0;
                                    long j32 = ab2Var3.G0;
                                    if (!ab2Var3.s.g()) {
                                        qzc b222 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b222 == null) {
                                            tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, ab2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                vub vubVar42 = ab2Var3.C0;
                                                if (vubVar42 != null) {
                                                    TLRPC.Photo photo = vubVar42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, ab2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", ab2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    uh2 uh2Var = new uh2(bundle);
                                    uh2Var.J0(ab2Var3.C0);
                                    ab2Var3.presentFragment(uh2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", ab2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    uh2 uh2Var2 = new uh2(bundle2);
                                    uh2Var2.J0(ab2Var3.C0);
                                    ab2Var3.presentFragment(uh2Var2);
                                    break;
                                case 4:
                                    ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                                    break;
                                case 5:
                                    ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                                    break;
                                case 6:
                                    ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                                    break;
                                case 7:
                                    ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", ab2Var3.G0);
                                    ab2Var3.presentFragment(new mg1(bundle3));
                                    break;
                                case 9:
                                    ab2Var3.presentFragment(new dc(ab2Var3.G0));
                                    break;
                                case 10:
                                    e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    ab2Var3.v0();
                                    break;
                                case 13:
                                    e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                                    break;
                                case 14:
                                    ab2Var3.q0();
                                    break;
                                case 15:
                                    ab2 ab2Var4 = this.b;
                                    qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (nm.L1(ab2Var3)) {
                                        qj6 qj6Var = new qj6(4);
                                        qj6Var.p0 = -ab2Var3.A0;
                                        vub vubVar5 = ab2Var3.C0;
                                        if (vubVar5 != null) {
                                            iub iubVar = vubVar5.location;
                                            if (iubVar instanceof jub) {
                                                qj6Var.L0 = (jub) iubVar;
                                            }
                                        }
                                        qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                        ab2Var3.presentFragment(qj6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = ab2Var3.A0;
                                    tfe tfeVar72 = ab2Var3.L;
                                    nb2 nb2Var = new nb2(j42, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                                    vub vubVar6 = ab2Var3.C0;
                                    nb2Var.c0 = vubVar6;
                                    if (vubVar6 != null) {
                                        xzb xzbVar = vubVar6.exported_invite;
                                        if (xzbVar != null) {
                                            nb2Var.p0 = xzbVar;
                                        } else {
                                            nb2Var.l0(false);
                                        }
                                    }
                                    ab2Var3.presentFragment(nb2Var);
                                    break;
                                case 18:
                                    nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                                    nb2Var2.u0 = true;
                                    ab2Var3.presentFragment(nb2Var2);
                                    break;
                                case 19:
                                    long j52 = ab2Var3.A0;
                                    dc2 dc2Var = new dc2(null);
                                    dc2Var.w = new ArrayList();
                                    dc2Var.S = false;
                                    dc2Var.T = false;
                                    dc2Var.I = j52;
                                    tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j52));
                                    dc2Var.f = O02;
                                    dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                                    dc2Var.h = ab2Var3.C0;
                                    ab2Var3.presentFragment(dc2Var);
                                    break;
                                case 20:
                                    vr8 vr8Var = new vr8(ab2Var3.A0);
                                    vr8Var.s = new sa2(ab2Var3, b42);
                                    ab2Var3.presentFragment(vr8Var);
                                    break;
                                case 21:
                                    ab2Var3.n0();
                                    break;
                                case 22:
                                    wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                                    wi5Var.c = ab2Var3.Q0;
                                    wi5Var.p0 = ab2Var3;
                                    ab2Var3.presentFragment(wi5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", ab2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                                    uh2 uh2Var3 = new uh2(bundle4);
                                    uh2Var3.J0(ab2Var3.C0);
                                    ab2Var3.presentFragment(uh2Var3);
                                    break;
                                case 24:
                                    xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                                    vub vubVar7 = ab2Var3.C0;
                                    xq6Var.u0(vubVar7, vubVar7.exported_invite);
                                    ab2Var3.presentFragment(xq6Var);
                                    break;
                                default:
                                    if (!pe2.V(ab2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", ab2Var3.A0);
                                        ze2 ze2Var = new ze2(bundle5);
                                        vub vubVar8 = ab2Var3.C0;
                                        ze2Var.b = vubVar8;
                                        if (vubVar8 != null) {
                                            if (ze2Var.a == null) {
                                                ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                            }
                                            ze2Var.d = new ArrayList();
                                            qwb qwbVar = vubVar8.available_reactions;
                                            if (qwbVar instanceof rwb) {
                                                ze2Var.w = (byte) 0;
                                            } else if (qwbVar instanceof swb) {
                                                ze2Var.w = (byte) 2;
                                            } else if (qwbVar instanceof twb) {
                                                twb twbVar = (twb) qwbVar;
                                                while (r9 < twbVar.reactions.size()) {
                                                    if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ze2Var.w = (byte) 1;
                                            }
                                        }
                                        ab2Var3.presentFragment(ze2Var);
                                        break;
                                    } else {
                                        ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    t1Var.addView(new yka(context2), nqh.o(-1, -2));
                }
                UndoView undoView = new UndoView(context2);
                ab2Var2.c = undoView;
                zz0Var.addView(undoView, nqh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
                zx3 zx3Var6 = ab2Var2.w;
                qzc qzcVar4 = ab2Var2.H0;
                zx3Var6.setText(nz3.l(qzcVar4 == null ? hx2.n(qzcVar4) : ab2Var2.B0.title, ab2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
                zx3 zx3Var7 = ab2Var2.w;
                zx3Var7.setSelection(zx3Var7.p());
                vubVar = ab2Var2.C0;
                if (vubVar == null) {
                    ab2Var2.I.setText(vubVar.about);
                } else {
                    rzc rzcVar4 = ab2Var2.I0;
                    if (rzcVar4 != null) {
                        ab2Var2.I.setText(rzcVar4.about);
                    }
                }
                ab2Var2.x0();
                ab2Var2.C0(true, false);
                return ab2Var2.fragmentView;
            }
        }
        num2 = num;
        tubVar = ab2Var.B0;
        if (tubVar == null) {
        }
        ab2Var2 = ab2Var;
        f = -2.0f;
        tubVar2 = ab2Var2.B0;
        if (tubVar2 != null) {
            FrameLayout frameLayout32 = new FrameLayout(context2);
            ab2Var2.h0 = frameLayout32;
            t1Var.addView(frameLayout32, nqh.o(-1, -2));
            rhe rheVar3 = new rhe(context2);
            ab2Var2.i0 = rheVar3;
            cke.X(rheVar3.getTextView(), aje.j7, null);
            cke.Q(ab2Var2.i0, aje.L0(false), null, cke.M(aje.c6));
            if (ab2Var2.H0 == null) {
            }
            ab2Var2.h0.addView(ab2Var2.i0, nqh.c(f, -1));
            final byte b322 = 15;
            ab2Var2.i0.setOnClickListener(new View.OnClickListener(ab2Var2) { // from class: ma2
                public final /* synthetic */ ab2 b;

                {
                    this.b = ab2Var2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3222 = b322;
                    yt5 yt5Var = null;
                    byte b42 = 4;
                    ab2 ab2Var3 = this.b;
                    switch (b3222) {
                        case 0:
                            Bundle i92 = g59.i(9, "chatMode");
                            i92.putLong("chat_id", ab2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", ab2Var3.A0);
                            ab2Var3.presentFragment(new yv1(i92));
                            break;
                        case 1:
                            wa2 wa2Var = ab2Var3.V0;
                            long j32 = ab2Var3.G0;
                            if (!ab2Var3.s.g()) {
                                qzc b222 = j32 == 0 ? null : ab2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    tub O0 = ab2Var3.getMessagesController().O0(Long.valueOf(ab2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        vub vubVar42 = ab2Var3.C0;
                                        if (vubVar42 != null) {
                                            TLRPC.Photo photo = vubVar42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                yt5Var = yt5.j(ab2Var3.C0.chat_photo.video_sizes.get(0), ab2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, ab2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", ab2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            uh2 uh2Var = new uh2(bundle);
                            uh2Var.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", ab2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            uh2 uh2Var2 = new uh2(bundle2);
                            uh2Var2.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var2);
                            break;
                        case 4:
                            ab2Var3.presentFragment(new hw0(ab2Var3.A0));
                            break;
                        case 5:
                            ab2Var3.presentFragment(new ai1(-ab2Var3.A0));
                            break;
                        case 6:
                            ab2Var3.presentFragment(new jh1(ab2Var3.B0));
                            break;
                        case 7:
                            ab2Var3.presentFragment(z9b.m0(ab2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", ab2Var3.G0);
                            ab2Var3.presentFragment(new mg1(bundle3));
                            break;
                        case 9:
                            ab2Var3.presentFragment(new dc(ab2Var3.G0));
                            break;
                        case 10:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-intro");
                            break;
                        case 11:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0) + "-commands");
                            break;
                        case 12:
                            ab2Var3.v0();
                            break;
                        case 13:
                            e21.u(view.getContext(), "https://t.me/BotFather?start=" + ab2.m0(ab2Var3.H0));
                            break;
                        case 14:
                            ab2Var3.q0();
                            break;
                        case 15:
                            ab2 ab2Var4 = this.b;
                            qk.r(ab2Var4, false, ab2Var4.B0, null, false, true, true, false, new sa2(ab2Var4, (byte) 5));
                            break;
                        case 16:
                            if (nm.L1(ab2Var3)) {
                                qj6 qj6Var = new qj6(4);
                                qj6Var.p0 = -ab2Var3.A0;
                                vub vubVar5 = ab2Var3.C0;
                                if (vubVar5 != null) {
                                    iub iubVar = vubVar5.location;
                                    if (iubVar instanceof jub) {
                                        qj6Var.L0 = (jub) iubVar;
                                    }
                                }
                                qj6Var.P0 = new sa2(ab2Var3, (byte) 7);
                                ab2Var3.presentFragment(qj6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = ab2Var3.A0;
                            tfe tfeVar72 = ab2Var3.L;
                            nb2 nb2Var = new nb2(j42, tfeVar72 != null && tfeVar72.getVisibility() == 0);
                            vub vubVar6 = ab2Var3.C0;
                            nb2Var.c0 = vubVar6;
                            if (vubVar6 != null) {
                                xzb xzbVar = vubVar6.exported_invite;
                                if (xzbVar != null) {
                                    nb2Var.p0 = xzbVar;
                                } else {
                                    nb2Var.l0(false);
                                }
                            }
                            ab2Var3.presentFragment(nb2Var);
                            break;
                        case 18:
                            nb2 nb2Var2 = new nb2(ab2Var3.A0, false);
                            nb2Var2.u0 = true;
                            ab2Var3.presentFragment(nb2Var2);
                            break;
                        case 19:
                            long j52 = ab2Var3.A0;
                            dc2 dc2Var = new dc2(null);
                            dc2Var.w = new ArrayList();
                            dc2Var.S = false;
                            dc2Var.T = false;
                            dc2Var.I = j52;
                            tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(j52));
                            dc2Var.f = O02;
                            dc2Var.s = pe2.T(O02) && !dc2Var.f.megagroup;
                            dc2Var.h = ab2Var3.C0;
                            ab2Var3.presentFragment(dc2Var);
                            break;
                        case 20:
                            vr8 vr8Var = new vr8(ab2Var3.A0);
                            vr8Var.s = new sa2(ab2Var3, b42);
                            ab2Var3.presentFragment(vr8Var);
                            break;
                        case 21:
                            ab2Var3.n0();
                            break;
                        case 22:
                            wi5 wi5Var = new wi5(-ab2Var3.B0.id);
                            wi5Var.c = ab2Var3.Q0;
                            wi5Var.p0 = ab2Var3;
                            ab2Var3.presentFragment(wi5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", ab2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(ab2Var3.N0 || ab2Var3.B0.gigagroup) || pe2.Y(ab2Var3.B0)) ? 3 : 0);
                            uh2 uh2Var3 = new uh2(bundle4);
                            uh2Var3.J0(ab2Var3.C0);
                            ab2Var3.presentFragment(uh2Var3);
                            break;
                        case 24:
                            xq6 xq6Var = new xq6(ab2Var3.A0, 0, 0L);
                            vub vubVar7 = ab2Var3.C0;
                            xq6Var.u0(vubVar7, vubVar7.exported_invite);
                            ab2Var3.presentFragment(xq6Var);
                            break;
                        default:
                            if (!pe2.V(ab2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", ab2Var3.A0);
                                ze2 ze2Var = new ze2(bundle5);
                                vub vubVar8 = ab2Var3.C0;
                                ze2Var.b = vubVar8;
                                if (vubVar8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().O0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    qwb qwbVar = vubVar8.available_reactions;
                                    if (qwbVar instanceof rwb) {
                                        ze2Var.w = (byte) 0;
                                    } else if (qwbVar instanceof swb) {
                                        ze2Var.w = (byte) 2;
                                    } else if (qwbVar instanceof twb) {
                                        twb twbVar = (twb) qwbVar;
                                        while (r9 < twbVar.reactions.size()) {
                                            if (twbVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                ab2Var3.presentFragment(ze2Var);
                                break;
                            } else {
                                ab2Var3.presentFragment(new la2(ab2Var3.A0, ab2Var3.C0));
                                break;
                            }
                    }
                }
            });
            t1Var.addView(new yka(context2), nqh.o(-1, -2));
        }
        UndoView undoView2 = new UndoView(context2);
        ab2Var2.c = undoView2;
        zz0Var.addView(undoView2, nqh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        zx3 zx3Var62 = ab2Var2.w;
        qzc qzcVar42 = ab2Var2.H0;
        zx3Var62.setText(nz3.l(qzcVar42 == null ? hx2.n(qzcVar42) : ab2Var2.B0.title, ab2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
        zx3 zx3Var72 = ab2Var2.w;
        zx3Var72.setSelection(zx3Var72.p());
        vubVar = ab2Var2.C0;
        if (vubVar == null) {
        }
        ab2Var2.x0();
        ab2Var2.C0(true, false);
        return ab2Var2.fragmentView;
    }

    @Override // nu5
    public final boolean d() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        if (java.lang.Math.max(r13 == null ? 0 : r13.participants_count, r12.B0.participants_count) >= getMessagesController().r4.E1.f()) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    @Override // uv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        boolean z;
        tfe tfeVar;
        EditTextBoldCursor editTextBoldCursor;
        int i3 = yv7.V;
        boolean z2 = true;
        long j = this.G0;
        int i4 = 0;
        if (i == i3) {
            vub vubVar = (vub) objArr[0];
            if (vubVar.id == this.A0) {
                if (this.C0 == null && (editTextBoldCursor = this.I) != null) {
                    editTextBoldCursor.setText(vubVar.about);
                }
                boolean z3 = this.C0 == null;
                this.C0 = vubVar;
                l0();
                if (j != 0) {
                    this.K0 = false;
                } else {
                    if (!this.J0) {
                        vub vubVar2 = this.C0;
                    }
                    vub vubVar3 = this.C0;
                    if (vubVar3 == null || vubVar3.linked_chat_id == 0) {
                        z = true;
                        this.K0 = z;
                        tfeVar = this.V;
                        if (tfeVar != null) {
                            tfeVar.getCheckBox().setIcon(this.K0 ? 0 : R.drawable.permission_locked);
                        }
                    }
                    z = false;
                    this.K0 = z;
                    tfeVar = this.V;
                    if (tfeVar != null) {
                    }
                }
                if (pe2.T(this.B0) && !this.C0.hidden_prehistory) {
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
        if (i == yv7.A5) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            boolean booleanValue2 = ((Boolean) objArr[2]).booleanValue();
            if (this.A0 == longValue) {
                this.J0 = booleanValue;
                this.L0 = booleanValue2;
                if (objArr.length > 3) {
                    this.M0 = ((Boolean) objArr[3]).booleanValue();
                }
                tfe tfeVar2 = this.V;
                if (tfeVar2 != null) {
                    tfeVar2.setChecked(this.J0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i5 = gj7.A5;
            if ((intValue & 2) != 0) {
                x0();
            }
            if ((intValue & 1) != 0) {
                E0();
                return;
            }
            return;
        }
        if (i == yv7.d1) {
            tub tubVar = (tub) objArr[0];
            if (tubVar == null || tubVar.id != this.A0) {
                return;
            }
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.D0;
            if ((tL_chatAdminRights == null || tL_chatAdminRights.equals(tubVar.admin_rights)) && (((tL_chatBannedRights = this.E0) == null || tL_chatBannedRights.equals(tubVar.banned_rights)) && ((tL_chatBannedRights2 = this.F0) == null || tL_chatBannedRights2.equals(tubVar.default_banned_rights)))) {
                return;
            }
            jr5 jr5Var = this.parentLayout;
            if (jr5Var == null || jr5Var.getLastFragment() != this) {
                removeSelfFromStack();
                return;
            } else {
                finishFragment();
                return;
            }
        }
        if (i == yv7.g5) {
            long longValue2 = ((Long) objArr[0]).longValue();
            if (longValue2 == this.A0) {
                vub P0 = getMessagesController().P0(longValue2);
                this.C0 = P0;
                if (P0 != null) {
                    this.P0 = P0.available_reactions;
                }
                F0(true);
                return;
            }
            return;
        }
        if (i != yv7.I3) {
            if (i == yv7.G0) {
                if (((Long) objArr[0]).longValue() == j) {
                    z0(getMessagesController().c2(j));
                    return;
                }
                return;
            } else {
                if (i == yv7.S3) {
                    ((Long) objArr[0]).getClass();
                    return;
                }
                if (i == yv7.A1 && (-this.A0) == ((Long) objArr[0]).longValue()) {
                    jr5 jr5Var2 = this.parentLayout;
                    if (jr5Var2 == null || jr5Var2.getLastFragment() != this) {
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
                this.r0.w(s7b.j1(false, TextUtils.concat("XTR", s7b.P0(g.c(j), 0.8f, ' ')), 0.85f, null), true);
                tfe tfeVar3 = this.p0;
                if (tfeVar3 != null) {
                    tfeVar3.setNeedDivider(g.a(j) || g.b(j));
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
                tfe tfeVar4 = this.p0;
                if (tfeVar4 != null) {
                    if (!g2.a(j) && !g2.b(j)) {
                        z2 = false;
                    }
                    tfeVar4.setNeedDivider(z2);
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

    @Override // nu5
    public final ol8 getCloseIntoObject() {
        return null;
    }

    @Override // nu5
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final q6a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        xa2 xa2Var = this.g0;
        int i = aje.c6;
        arrayList.add(new eke(xa2Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.g0, 4, new Class[]{tfe.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.o6));
        arrayList.add(new eke(this.g0, 0, new Class[]{tfe.class}, new String[]{"imageView"}, (Drawable[]) null, (dke) null, aje.p6));
        arrayList.add(new eke(this.Y, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.b0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.a0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        tfe tfeVar = this.Z;
        if (tfeVar != null) {
            arrayList.add(new eke(tfeVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        }
        arrayList.add(new eke(this.c0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.d0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.M, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.S, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.L, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.e6));
        arrayList.add(new eke(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.f6));
        LinearLayout linearLayout = this.H;
        int i2 = aje.X5;
        arrayList.add(new eke(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(this.J, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(this.h0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(this.W, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(this.i0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.i0, 4, new Class[]{rhe.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.j7));
        arrayList.add(new eke((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.T, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        tfe tfeVar2 = this.P;
        if (tfeVar2 != null) {
            arrayList.add(new eke(tfeVar2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        }
        tfe tfeVar3 = this.f0;
        if (tfeVar3 != null) {
            arrayList.add(new eke(tfeVar3, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean k0(boolean z) {
        zx3 zx3Var;
        EditTextBoldCursor editTextBoldCursor;
        String str;
        EditTextBoldCursor editTextBoldCursor2;
        String str2;
        byte b = 1;
        byte b2 = 0;
        String str3 = "";
        if (this.G0 != 0) {
            rzc rzcVar = this.I0;
            if (rzcVar != null && (str2 = rzcVar.about) != null) {
                str3 = str2;
            }
            zx3 zx3Var2 = this.w;
            if ((zx3Var2 != null && !this.H0.first_name.equals(zx3Var2.getText().toString())) || ((editTextBoldCursor2 = this.I) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ki6.M0(2131743175, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = ki6.M0(2131752926, null);
                    alertDialog$Builder.j(ki6.M0(2131754169, null), new sa2(this, b2));
                    alertDialog$Builder.g(ki6.M0(2131747145, null), new sa2(this, b));
                    showDialog(zeVar);
                    return false;
                }
                return false;
            }
            return true;
        }
        vub vubVar = this.C0;
        if (vubVar != null && (str = vubVar.about) != null) {
            str3 = str;
        }
        if ((vubVar != null && pe2.T(this.B0) && this.C0.hidden_prehistory != this.O0) || (((zx3Var = this.w) != null && !this.B0.title.equals(zx3Var.getText().toString())) || (((editTextBoldCursor = this.I) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.J0 != this.B0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = ki6.M0(2131743175, "UserRestrictionsApplyChanges");
                ze zeVar2 = alertDialog$Builder2.a;
                zeVar2.V = M02;
                if (this.N0) {
                    zeVar2.X = ki6.M0(2131752230, "ChannelSettingsChangedAlert");
                } else {
                    zeVar2.X = ki6.M0(2131749043, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(ki6.M0(2131754169, "ApplyTheme"), new sa2(this, (byte) 2));
                alertDialog$Builder2.g(ki6.M0(2131747145, "PassportDiscard"), new sa2(this, (byte) 3));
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
            xa7 xa7Var = (xa7) h50.g(1, arrayList);
            str = !TextUtils.isEmpty(xa7Var.z) ? xa7Var.z.toString() : !TextUtils.isEmpty(xa7Var.v) ? xa7Var.v.toString() : "";
        }
        vub vubVar = this.C0;
        if (vubVar != null && !vubVar.has_welcome_messages && str == null) {
            str = ki6.M0(2131742238, null);
        }
        this.j0.u(ki6.M0(2131742244, null), str, false, R.drawable.menu_welcome_messages, true);
    }

    public final void n0() {
        jj1 jj1Var = new jj1(-this.B0.id);
        jj1Var.p0 = this;
        presentFragment(jj1Var);
        gj7.w1(this.currentAccount).d4.edit().putInt("boostingappearance", gj7.w1(this.currentAccount).d4.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void o0(ze zeVar, ahd ahdVar, long j, ji1 ji1Var) {
        zeVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        gb6 gb6Var = new gb6(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        gb6Var.n1(ji1Var);
        gb6Var.m1(ahdVar, true);
        gb6Var.o1(j);
        tub O0 = getMessagesController().O0(Long.valueOf(-j));
        if (O0 != null) {
            gb6Var.K2 = new az1(this, O0, (byte) 25);
        }
        showDialog(gb6Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        zx3 zx3Var = this.w;
        if (zx3Var == null || !zx3Var.e) {
            return k0(z);
        }
        if (!z) {
            return false;
        }
        zx3Var.m(true);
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
    
        if (java.lang.Math.max(r5 == null ? 0 : r5.participants_count, r1.participants_count) >= getMessagesController().r4.E1.f()) goto L44;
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
        tub tubVar;
        long j = this.A0;
        long j2 = this.G0;
        boolean z = true;
        if (j == 0) {
            qzc b2 = j2 == 0 ? null : getMessagesController().b2(Long.valueOf(j2));
            this.H0 = b2;
            if (b2 == null) {
                qzc k0 = xl7.b0(this.currentAccount).k0(j2);
                this.H0 = k0;
                if (k0 != null) {
                    getMessagesController().p4(this.H0, true, false);
                    if (this.I0 == null) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(j2));
                        ArrayList P0 = xl7.b0(this.currentAccount).P0(hashSet);
                        if (!P0.isEmpty()) {
                            this.I0 = (rzc) P0.get(0);
                        }
                    }
                }
                return false;
            }
            tubVar = this.B0;
            sd0 sd0Var = this.r;
            if (tubVar == null) {
            }
            ou5 ou5Var = this.s;
            ou5Var.a = this;
            ou5Var.b = this;
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, yv7.A1);
            getNotificationCenter().b(this, yv7.d1);
            if (this.C0 != null) {
            }
            return super.onFragmentCreate();
        }
        tub O0 = getMessagesController().O0(Long.valueOf(this.A0));
        this.B0 = O0;
        if (O0 == null) {
            tub R = xl7.b0(this.currentAccount).R(this.A0);
            this.B0 = R;
            if (R != null) {
                getMessagesController().h4(this.B0, true);
                if (this.C0 == null) {
                    vub I0 = xl7.b0(this.currentAccount).I0(this.A0, pe2.T(this.B0), new CountDownLatch(1), false, false, 0);
                    this.C0 = I0;
                }
            }
            return false;
        }
        tubVar = this.B0;
        sd0 sd0Var2 = this.r;
        if (tubVar == null) {
            this.D0 = TLRPC.TL_chatAdminRights.clone(tubVar.admin_rights);
            this.E0 = TLRPC.TL_chatBannedRights.clone(this.B0.banned_rights);
            this.F0 = TLRPC.TL_chatBannedRights.clone(this.B0.default_banned_rights);
            sd0Var2.j(5L, this.B0.title, null, null);
            this.N0 = pe2.T(this.B0) && !this.B0.megagroup;
            tub tubVar2 = this.B0;
            boolean z2 = tubVar2.forum;
            this.J0 = z2;
            this.L0 = tubVar2.forum_tabs;
            this.M0 = tubVar2.forum_sidebar;
            if (j2 == 0) {
                if (!z2) {
                    vub vubVar = this.C0;
                }
                vub vubVar2 = this.C0;
                if (vubVar2 != null) {
                }
                this.K0 = z;
                getNotificationCenter().b(this, yv7.V);
                getNotificationCenter().b(this, yv7.A5);
                getNotificationCenter().b(this, yv7.g5);
                getNotificationCenter().b(this, yv7.S3);
            }
            z = false;
            this.K0 = z;
            getNotificationCenter().b(this, yv7.V);
            getNotificationCenter().b(this, yv7.A5);
            getNotificationCenter().b(this, yv7.g5);
            getNotificationCenter().b(this, yv7.S3);
        } else {
            sd0Var2.j(5L, this.H0.first_name, null, null);
            this.N0 = false;
            this.J0 = false;
            this.L0 = false;
            this.M0 = false;
            this.K0 = false;
            getNotificationCenter().b(this, yv7.G0);
            if (this.H0.bot) {
                getNotificationCenter().b(this, yv7.I3);
            }
        }
        ou5 ou5Var2 = this.s;
        ou5Var2.a = this;
        ou5Var2.b = this;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, yv7.A1);
        getNotificationCenter().b(this, yv7.d1);
        if (this.C0 != null) {
            u0();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ou5 ou5Var = this.s;
        if (ou5Var != null) {
            ou5Var.c();
        }
        if (this.B0 != null) {
            getNotificationCenter().n(this, yv7.V);
            getNotificationCenter().n(this, yv7.A5);
            getNotificationCenter().n(this, yv7.g5);
            getNotificationCenter().n(this, yv7.S3);
        } else {
            getNotificationCenter().n(this, yv7.G0);
            if (this.H0.bot) {
                getNotificationCenter().n(this, yv7.I3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, yv7.A1);
        getNotificationCenter().n(this, yv7.d1);
        zx3 zx3Var = this.w;
        if (zx3Var != null) {
            zx3Var.q();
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
        zx3 zx3Var = this.w;
        if (zx3Var != null) {
            zx3Var.u();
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
        zx3 zx3Var = this.w;
        if (zx3Var != null) {
            zx3Var.v();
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
                cke.l(editTextBoldCursor, 30, aje.A6, null);
            }
            od0 od0Var = this.e;
            if (od0Var != null) {
                od0Var.invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // nu5
    public final void p(p3c p3cVar, p3c p3cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        nm.h3(new kj1(this, photoSize2, p3cVar, p3cVar2, videoSize, photoSize, d, str));
    }

    public final void p0(FrameLayout frameLayout, View view) {
        if (!this.K0) {
            vub vubVar = this.C0;
            u41.b0(this).Q(R.raw.topics, 36, (vubVar == null || vubVar.linked_chat_id == 0) ? nm.X2(ki6.G(getMessagesController().r4.E1.f(), "ChannelTopicsForbidden", new Object[0])) : nm.X2(ki6.M0(2131752205, "ChannelTopicsDiscussionForbidden"))).j();
            try {
                frameLayout.performHapticFeedback(3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        long j = -this.A0;
        m64 m64Var = new m64(null);
        m64Var.a = j;
        m64Var.setResourceProvider(this.resourceProvider);
        boolean z = this.J0;
        boolean z2 = this.L0;
        boolean z3 = this.M0;
        mq0 mq0Var = new mq0(this, view, (byte) 1);
        m64Var.c = z;
        m64Var.d = z2;
        m64Var.e = z3;
        m64Var.h = mq0Var;
        presentFragment(m64Var);
    }

    public final void q0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.I0.bot_info.verifier_settings;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        Bundle k = rh4.k(16, "onlySelect", "dialogsType", true);
        k.putBoolean("resetDelegate", false);
        zm3 zm3Var = new zm3(k);
        zm3Var.setCurrentAccount(i);
        zm3Var.H2 = new xg(zm3Var, i, this.G0, botVerifierSettings);
        T.presentFragment(zm3Var);
    }

    public final void r0(long j, long j2) {
        gj7.w1(this.currentAccount).d3(j, j2, true, false, new fa2(this, (byte) 1));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        ou5 ou5Var = this.s;
        if (ou5Var != null) {
            ou5Var.f = bundle.getString("path");
        }
    }

    public final /* synthetic */ void s0() {
        this.T0 = true;
        yv7 f = yv7.f(this.currentAccount);
        int i = gj7.A5;
        f.k(2, 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        ou5 ou5Var = this.s;
        if (ou5Var != null && (str = ou5Var.f) != null) {
            bundle.putString("path", str);
        }
        zx3 zx3Var = this.w;
        if (zx3Var != null) {
            String obj = zx3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        this.z0 = null;
        long j = this.G0;
        if (j == 0) {
            gj7.w1(this.currentAccount).z(this.A0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            c9e c9eVar = new c9e();
            c9eVar.bot = getMessagesController().s1(j);
            c9eVar.id = new f6c((byte) 1);
            getConnectionsManager().sendRequest(c9eVar, new ra2(this, (byte) 2));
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
        lyd lydVar = new lyd();
        lydVar.peer = getMessagesController().n1(-this.A0);
        lydVar.admin_id = getMessagesController().u1(getUserConfig().f());
        lydVar.limit = 0;
        getConnectionsManager().sendRequest(lydVar, new ra2(this, (byte) 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        this.s.n(this.z0 != null, new ta2(this, (byte) 0), new n1(this, (byte) 18), 0);
        this.W0.I(0);
        this.W0.L(43);
        this.g0.e.d();
    }

    public final void w0() {
        zx3 zx3Var;
        String str;
        String str2;
        if (this.S0 || (zx3Var = this.w) == null) {
            return;
        }
        if (zx3Var.a.length() == 0) {
            Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
            if (vibrator != null) {
                vibrator.vibrate(200L);
            }
            nm.E3(this.w);
            return;
        }
        this.S0 = true;
        byte b = 20;
        String str3 = "";
        if (this.H0 != null) {
            vpd vpdVar = new vpd();
            vpdVar.bot = getMessagesController().u1(this.H0);
            vpdVar.lang_code = "";
            if (!this.H0.first_name.equals(this.w.getText().toString())) {
                vpdVar.name = this.w.getText().toString();
            }
            rzc rzcVar = this.I0;
            if (rzcVar != null && (str2 = rzcVar.about) != null) {
                str3 = str2;
            }
            EditTextBoldCursor editTextBoldCursor = this.I;
            if (editTextBoldCursor != null && !str3.equals(editTextBoldCursor.getText().toString())) {
                vpdVar.about = this.I.getText().toString();
            }
            this.b = new ze(3, null, getParentActivity());
            this.b.setOnCancelListener(new xu0(this, getConnectionsManager().sendRequest(vpdVar, new wm(this, vpdVar, b)), (byte) 4));
            this.b.show();
            return;
        }
        byte b2 = 6;
        if (!pe2.T(this.B0) && (!this.O0 || this.J0)) {
            getMessagesController().R(getParentActivity(), this.A0, this, new sa2(this, b2), null);
            return;
        }
        if (this.C0 != null && pe2.T(this.B0)) {
            vub vubVar = this.C0;
            boolean z = vubVar.hidden_prehistory;
            boolean z2 = this.O0;
            if (z != z2) {
                vubVar.hidden_prehistory = z2;
                getMessagesController().w5(this.A0, this.O0);
            }
        }
        if (this.s.g()) {
            this.R0 = true;
            ze zeVar = new ze(3, null, getParentActivity());
            this.b = zeVar;
            zeVar.setOnCancelListener(new vt0(this, b2));
            this.b.show();
            return;
        }
        if (!this.B0.title.equals(this.w.getText().toString())) {
            getMessagesController().A(this.A0, this.w.getText().toString(), null);
        }
        vub vubVar2 = this.C0;
        if (vubVar2 != null && (str = vubVar2.about) != null) {
            str3 = str;
        }
        EditTextBoldCursor editTextBoldCursor2 = this.I;
        if (editTextBoldCursor2 != null && !str3.equals(editTextBoldCursor2.getText().toString())) {
            gj7 messagesController = getMessagesController();
            long j = this.A0;
            String obj = this.I.getText().toString();
            vub vubVar3 = this.C0;
            messagesController.getClass();
            twd twdVar = new twd();
            twdVar.peer = messagesController.n1(-j);
            twdVar.about = obj;
            messagesController.getConnectionsManager().sendRequest(twdVar, new me5(messagesController, vubVar3, obj, b), 64);
        }
        boolean z3 = this.J0;
        tub tubVar = this.B0;
        boolean z4 = tubVar.forum;
        if (z3 != z4 || this.L0 != tubVar.forum_tabs || this.M0 != tubVar.forum_sidebar) {
            boolean z5 = this.L0 != tubVar.forum_tabs;
            boolean z6 = this.M0 != tubVar.forum_sidebar;
            boolean z7 = z3 != z4;
            getMessagesController().v5(this.A0, this.J0, this.L0, this.M0);
            if (this.J0 && !this.L0 && (z7 || z5)) {
                List fragmentStack = getParentLayout().getFragmentStack();
                for (int i = 0; i < fragmentStack.size(); i++) {
                    if ((fragmentStack.get(i) instanceof yv1) && ((yv1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.A0) {
                        ((ActionBarLayout) getParentLayout()).a0(i);
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.A0);
                        jr5 parentLayout = getParentLayout();
                        HashSet hashSet = uue.v1;
                        ((ActionBarLayout) parentLayout).b(i, uue.N0(getMessagesController(), getMessagesStorage(), bundle));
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
        yt5 m;
        if (this.e == null || this.T0) {
            return;
        }
        tub O0 = getMessagesController().O0(Long.valueOf(this.A0));
        qzc b2 = this.G0 == 0 ? null : getMessagesController().b2(Long.valueOf(this.G0));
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
                m = yt5.m(this.currentAccount, 1, b2);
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
                m = yt5.m(this.currentAccount, 1, b2);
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
                this.g0.o(R.drawable.msg_addphoto, ki6.M0(2131752137, "ChatSetNewPhoto"), true);
            } else {
                this.g0.o(R.drawable.msg_addphoto, ki6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
            }
            if (this.W0 == null) {
                this.W0 = new pa9(R.raw.camera_outline, nm.M(50.0f), nm.M(50.0f), false, null);
            }
            this.g0.e.setTranslationX(-nm.M(8.0f));
            this.g0.e.setAnimation(this.W0);
        }
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().s();
        }
        if (this.e0 != null && getMessagesController().r4.S2.f && pe2.V(this.B0)) {
            this.e0.setVisibility(0);
        }
    }

    public final void y0(vub vubVar) {
        cn m;
        this.C0 = vubVar;
        if (vubVar != null) {
            tub tubVar = this.B0;
            if (tubVar == null) {
                tubVar = getMessagesController().O0(Long.valueOf(this.A0));
                this.B0 = tubVar;
            }
            this.O0 = !pe2.T(tubVar) || this.C0.hidden_prehistory;
            this.P0 = this.C0.available_reactions;
            this.U0.clear();
            ArrayList arrayList = this.U0;
            tub tubVar2 = this.B0;
            vub vubVar2 = this.C0;
            ArrayList arrayList2 = new ArrayList();
            if (vubVar2 != null && pe2.V(tubVar2)) {
                qwb qwbVar = vubVar2.available_reactions;
                if (qwbVar instanceof twb) {
                    ArrayList<TLRPC.Reaction> arrayList3 = ((twb) qwbVar).reactions;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        TLRPC.Reaction reaction = arrayList3.get(i);
                        i++;
                        TLRPC.Reaction reaction2 = reaction;
                        if (reaction2 instanceof TLRPC.TL_reactionEmoji) {
                            dqb dqbVar = (dqb) sy6.e0(b6f.w0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (dqbVar != null) {
                                m = cn.l(b6f.w0, cn.f(), dqbVar.activate_animation);
                            }
                        } else {
                            m = reaction2 instanceof TLRPC.TL_reactionCustomEmoji ? cn.m(b6f.w0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, cn.f()) : null;
                        }
                        if (m != null) {
                            arrayList2.add(m);
                            m.a(null);
                        }
                    }
                } else if (qwbVar instanceof rwb) {
                    ArrayList arrayList4 = sy6.e0(b6f.w0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        dqb dqbVar2 = (dqb) obj;
                        if (dqbVar2 != null) {
                            cn l = cn.l(b6f.w0, cn.f(), dqbVar2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.e0 != null && getMessagesController().r4.S2.f && pe2.V(this.B0)) {
                this.e0.setVisibility(0);
            }
        }
        l0();
    }

    public final void z0(rzc rzcVar) {
        oqb oqbVar;
        oqb oqbVar2;
        this.I0 = rzcVar;
        if (rzcVar != null) {
            if (this.H0 == null) {
                long j = this.G0;
                this.H0 = j == 0 ? null : getMessagesController().b2(Long.valueOf(j));
            }
            tfe tfeVar = this.s0;
            if (tfeVar != null) {
                tfeVar.h(45, this.I0 == null, true);
                rzc rzcVar2 = this.I0;
                if (rzcVar2 != null) {
                    this.s0.w(rzcVar2.starref_program == null ? ki6.M0(2131754330, null) : String.format(Locale.US, "%.1f%%", Float.valueOf(r6.commission_permille / 10.0f)), false);
                }
            }
            tfe tfeVar2 = this.y0;
            if (tfeVar2 != null) {
                rzc rzcVar3 = this.I0;
                tfeVar2.setVisibility((rzcVar3 == null || (oqbVar2 = rzcVar3.bot_info) == null || oqbVar2.verifier_settings == null) ? 8 : 0);
            }
            jge jgeVar = this.x0;
            if (jgeVar != null) {
                rzc rzcVar4 = this.I0;
                jgeVar.setVisibility((rzcVar4 == null || (oqbVar = rzcVar4.bot_info) == null || oqbVar.verifier_settings == null) ? 8 : 0);
            }
        }
    }

    @Override // nu5
    public final void c0() {
    }
}
