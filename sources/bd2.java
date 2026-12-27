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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class bd2 extends e implements b06, m28 {
    public long A0;
    public TLRPC.Chat B0;
    public TLRPC.ChatFull C0;
    public TLRPC.TL_chatAdminRights D0;
    public TLRPC.TL_chatBannedRights E0;
    public TLRPC.TL_chatBannedRights F0;
    public final long G0;
    public LinearLayout H;
    public TLRPC.User H0;
    public EditTextBoldCursor I;
    public TLRPC.UserFull I0;
    public LinearLayout J;
    public boolean J0;
    public iua K;
    public boolean K0;
    public ymd L;
    public boolean L0;
    public ymd M;
    public boolean M0;
    public ymd N;
    public boolean N0;
    public ymd O;
    public boolean O0;
    public ymd P;
    public x0c P0;
    public aj8 Q;
    public goc Q0;
    public ymd R;
    public boolean R0;
    public ymd S;
    public boolean S0;
    public ymd T;
    public boolean T0;
    public ond U;
    public final ArrayList U0;
    public ymd V;
    public final xc2 V0;
    public LinearLayout W;
    public qi9 W0;
    public LinearLayout X;
    public ValueAnimator X0;
    public ymd Y;
    public ymd Z;
    public r3b a;
    public ymd a0;
    public df b;
    public ymd b0;
    public UndoView c;
    public ymd c0;
    public LinearLayout d;
    public ymd d0;
    public ee0 e;
    public ymd e0;
    public xa1 f;
    public ymd f0;
    public yc2 g0;
    public AnimatorSet h;
    public FrameLayout h0;
    public wod i0;
    public ymd j0;
    public ymd k0;
    public js2 l0;
    public ond m0;
    public RadialProgressView n;
    public ymd n0;
    public ond o0;
    public ymd p0;
    public ymd q0;
    public final je0 r;
    public ymd r0;
    public final c06 s;
    public ymd s0;
    public ymd t0;
    public ymd u0;
    public ymd v0;
    public a14 w;
    public ond w0;
    public t1 x;
    public ond x0;
    public mfa y;
    public ymd y0;
    public TLRPC.FileLocation z0;

    public bd2(Bundle bundle) {
        super(bundle);
        this.U0 = new ArrayList();
        this.V0 = new xc2(this);
        this.r = new je0((bqd) null);
        this.A0 = bundle.getLong("chat_id", 0L);
        this.G0 = bundle.getLong("user_id", 0L);
        if (this.A0 == 0) {
            this.s = new c06(0, false, false);
        } else {
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.A0));
            this.s = new c06((O0 == null || !xg2.V(O0)) ? 2 : 1, true, true);
        }
    }

    public static SpannableStringBuilder j0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        wn4 wn4Var = new wn4(10);
        wn4Var.a.setTypeface(an.r1("fonts/num.otf"));
        wn4Var.f = fqd.v0(null, fqd.uk, false);
        wn4Var.n = false;
        spannableStringBuilder.setSpan(wn4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public static String m0(TLRPC.User user) {
        String str = user.username;
        if (str != null) {
            return str;
        }
        ArrayList<uec> arrayList = user.usernames;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            uec uecVar = arrayList.get(i);
            i++;
            uec uecVar2 = uecVar;
            if (uecVar2.active) {
                return uecVar2.username;
            }
        }
        return null;
    }

    @Override // b06
    public final boolean A() {
        return false;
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.f, (Property<xa1, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.f, (Property<xa1, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new a8((byte) 15, (Object) this, z));
        this.h.start();
    }

    public final void B0() {
        ymd ymdVar;
        ymd ymdVar2;
        rj8 rj8Var;
        int u0;
        ArrayList<Integer> arrayList;
        aj8 aj8Var = this.Q;
        if (aj8Var != null) {
            TLRPC.Chat chat = this.B0;
            ymd ymdVar3 = this.S;
            boolean z = (ymdVar3 != null && ymdVar3.getVisibility() == 0) || ((ymdVar = this.V) != null && ymdVar.getVisibility() == 0) || ((xg2.n0(this.B0) && xg2.N(this.B0)) || ((ymdVar2 = this.R) != null && ymdVar2.getVisibility() == 0));
            Paint paint = aj8Var.n;
            int i = aj8Var.a;
            bqd bqdVar = aj8Var.d;
            if (chat != null) {
                aj8Var.w = z;
                aj8Var.r = new vmd(o24.m(chat.title, fqd.i2.getFontMetricsInt(), false, null, 0), 13.0f, an.o());
                rj8 rj8Var2 = aj8Var.x;
                if (rj8Var2 != null) {
                    rj8Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i2 = rj8.j;
                    int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
                    rj8Var = new rj8(i3, i3, i3, tL_emojiStatusCollectible.document_id);
                    aj8Var.x = rj8Var;
                } else {
                    if (xg2.I(chat) >= 0) {
                        rj8 c = rj8.c(i, xg2.I(chat));
                        c.a = an.M(11.0f);
                        c.d();
                        rj8Var = c;
                    } else {
                        rj8Var = null;
                    }
                    aj8Var.x = rj8Var;
                }
                if (rj8Var != null) {
                    rj8Var.e(aj8Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    boolean a = bqdVar != null ? bqdVar.a() : fqd.I.o();
                    int i4 = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
                    if (!a || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    int intValue = arrayList.get(0).intValue() | (-16777216);
                    int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
                    int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
                    aj8Var.r.m(i4);
                    paint.setColor(fqd.q1(0.1f, i4));
                    rj8 rj8Var3 = new rj8(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
                    rj8Var3.a = an.M(11.0f);
                    rj8Var3.d();
                    aj8Var.y = rj8Var3;
                    rj8Var3.e(aj8Var);
                    return;
                }
                int F = xg2.F(chat);
                if (F < 7) {
                    int i5 = fqd.l8[F];
                    aj8Var.s = i5;
                    u0 = fqd.u0(i5, bqdVar);
                } else {
                    np7 np7Var = wp7.w1(aee.w0).K3;
                    mp7 d = np7Var != null ? np7Var.d(F) : null;
                    if (d != null) {
                        aj8Var.s = -1;
                        u0 = d.f();
                    } else {
                        int i6 = fqd.l8[0];
                        aj8Var.s = i6;
                        u0 = fqd.u0(i6, bqdVar);
                    }
                }
                aj8Var.r.m(u0);
                paint.setColor(fqd.q1(0.1f, u0));
                rj8 a2 = rj8.a(i, F);
                a2.a = an.M(11.0f);
                a2.d();
                aj8Var.y = a2;
                a2.e(aj8Var);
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
        TLRPC.ChatFull chatFull;
        String str2;
        int i6;
        String M0;
        ymd ymdVar;
        ymd ymdVar2;
        ymd ymdVar3;
        ymd ymdVar4;
        String str3;
        int i7;
        ymd ymdVar5;
        ymd ymdVar6;
        ymd ymdVar7;
        ymd ymdVar8;
        ymd ymdVar9;
        TLRPC.Chat O0;
        if (z && (O0 = getMessagesController().O0(Long.valueOf(this.A0))) != null) {
            this.B0 = O0;
        }
        boolean t0 = xg2.t0(this.B0);
        ond ondVar = this.U;
        if (ondVar != null) {
            ondVar.setVisibility((this.M == null && this.N == null && ((ymdVar7 = this.O) == null || ymdVar7.getVisibility() != 0) && (((ymdVar8 = this.S) == null || ymdVar8.getVisibility() != 0) && ((ymdVar9 = this.L) == null || ymdVar9.getVisibility() != 0))) ? 8 : 0);
        }
        ymd ymdVar10 = this.d0;
        if (ymdVar10 != null) {
            ymdVar10.setVisibility(xg2.T(this.B0) ? 0 : 8);
        }
        ymd ymdVar11 = this.O;
        if (ymdVar11 != null) {
            TLRPC.ChatFull chatFull2 = this.C0;
            if (chatFull2 == null || (!this.N0 && chatFull2.linked_chat_id == 0)) {
                ymdVar11.setVisibility(8);
            } else {
                ymdVar11.setVisibility(0);
                if (this.C0.linked_chat_id == 0) {
                    this.O.u(oo6.M0(2131751312, "Discussion"), oo6.M0(2131751304, "DiscussionInfoShort"), false, R.drawable.msg_discuss, true);
                } else {
                    TLRPC.Chat O02 = getMessagesController().O0(Long.valueOf(this.C0.linked_chat_id));
                    if (O02 == null) {
                        this.O.setVisibility(8);
                    } else if (this.N0) {
                        String K = xg2.K(O02, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        ymd ymdVar12 = this.O;
                        if (isEmpty) {
                            ymdVar12.u(oo6.M0(2131751312, "Discussion"), O02.title, false, R.drawable.msg_discuss, true);
                        } else {
                            ymdVar12.u(oo6.M0(2131751312, "Discussion"), w50.i("@", K), false, R.drawable.msg_discuss, true);
                        }
                    } else {
                        String K2 = xg2.K(O02, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        ymd ymdVar13 = this.O;
                        if (isEmpty2) {
                            String M02 = oo6.M0(2131748522, "LinkedChannel");
                            String str4 = O02.title;
                            ymd ymdVar14 = this.V;
                            ymdVar13.u(M02, str4, false, R.drawable.msg_channel, ymdVar14 != null && ymdVar14.getVisibility() == 0);
                        } else {
                            String M03 = oo6.M0(2131748522, "LinkedChannel");
                            String i8 = w50.i("@", K2);
                            ymd ymdVar15 = this.V;
                            ymdVar13.u(M03, i8, false, R.drawable.msg_channel, ymdVar15 != null && ymdVar15.getVisibility() == 0);
                        }
                    }
                }
            }
        }
        ymd ymdVar16 = this.L;
        if (ymdVar16 != null) {
            TLRPC.ChatFull chatFull3 = this.C0;
            if (chatFull3 == null || !chatFull3.can_set_location) {
                ymdVar16.setVisibility(8);
            } else {
                ymdVar16.setVisibility(0);
                t0c t0cVar = this.C0.location;
                boolean z4 = t0cVar instanceof u0c;
                ymd ymdVar17 = this.L;
                if (z4) {
                    ymdVar17.q(oo6.M0(2131753914, "AttachLocation"), ((u0c) t0cVar).address, z2, true);
                } else {
                    ymdVar17.q(oo6.M0(2131753914, "AttachLocation"), "Unknown address", z2, true);
                }
            }
        }
        if (this.M != null) {
            TLRPC.ChatFull chatFull4 = this.C0;
            if (chatFull4 == null || !(chatFull4.location instanceof u0c)) {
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
                    M0 = oo6.M0(i7, str3);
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
                    M0 = oo6.M0(i6, str2);
                }
                String str5 = M0;
                boolean z6 = this.N0;
                ymd ymdVar18 = this.M;
                if (z6) {
                    String M04 = oo6.M0(2131752201, "ChannelType");
                    ymd ymdVar19 = this.S;
                    ymdVar18.u(M04, str5, false, R.drawable.msg_channel, (ymdVar19 != null && ymdVar19.getVisibility() == 0) || ((ymdVar3 = this.O) != null && ymdVar3.getVisibility() == 0) || ((ymdVar4 = this.V) != null && ymdVar4.getVisibility() == 0));
                } else {
                    String M05 = oo6.M0(2131749034, "GroupType");
                    ymd ymdVar20 = this.S;
                    ymdVar18.u(M05, str5, false, R.drawable.msg_groups, (ymdVar20 != null && ymdVar20.getVisibility() == 0) || ((ymdVar = this.O) != null && ymdVar.getVisibility() == 0) || ((ymdVar2 = this.V) != null && ymdVar2.getVisibility() == 0));
                }
            } else {
                String M06 = !t0 ? oo6.M0(2131743378, "TypeLocationGroupEdit") : String.format(w50.k(new StringBuilder("https://"), getMessagesController().S2, "/%s"), xg2.K(this.B0, false));
                ymd ymdVar21 = this.M;
                String M07 = oo6.M0(2131743379, "TypeLocationGroup");
                ymd ymdVar22 = this.S;
                ymdVar21.u(M07, M06, false, R.drawable.msg_channel, (ymdVar22 != null && ymdVar22.getVisibility() == 0) || ((ymdVar5 = this.O) != null && ymdVar5.getVisibility() == 0) || ((ymdVar6 = this.V) != null && ymdVar6.getVisibility() == 0));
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
            this.S.u(oo6.M0(2131752153, "ChatHistoryShort"), oo6.M0(i5, str), z2, R.drawable.msg_discuss, this.V != null);
            this.S.setEnabled(!this.J0);
            boolean z7 = (this.J0 || t0 || ((chatFull = this.C0) != null && (chatFull.linked_chat_id != 0 || (chatFull.location instanceof u0c)))) ? false : true;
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
                ymd ymdVar23 = this.S;
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(ymdVar23.getAlpha(), z7 ? 1.0f : 0.0f);
                    this.X0 = ofFloat;
                    ofFloat.addUpdateListener(new em(this, arrayList, (byte) 9));
                    this.X0.addListener(new oy(this, z7, arrayList, b));
                    this.X0.setDuration(320L);
                    this.X0.setInterpolator(c93.h);
                    this.X0.start();
                } else {
                    ymdVar23.setAlpha(z7 ? 1.0f : 0.0f);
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
                ymd ymdVar24 = this.Z;
                if (ymdVar24 != null) {
                    if (ymdVar24.getParent() == null) {
                        i = 0;
                        this.W.addView(this.Z, this.W.indexOfChild(this.Y) + 1, hyg.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    this.Z.setVisibility(this.C0.requests_pending > 0 ? i : 8);
                } else {
                    i = 0;
                }
                if (!this.N0 || xg2.Y(this.B0)) {
                    boolean T = xg2.T(this.B0);
                    ymd ymdVar25 = this.Y;
                    if (T) {
                        CharSequence M08 = oo6.M0(2131752308, "ChannelMembers");
                        Object[] objArr = new Object[1];
                        objArr[i] = Integer.valueOf(this.C0.participants_count);
                        ymdVar25.u(M08, String.format("%d", objArr), false, R.drawable.msg_groups, true);
                    } else {
                        CharSequence M09 = oo6.M0(2131752308, "ChannelMembers");
                        Object[] objArr2 = new Object[1];
                        objArr2[i] = Integer.valueOf(this.C0.participants.participants.size());
                        ymdVar25.u(M09, String.format("%d", objArr2), false, R.drawable.msg_groups, this.Z.getVisibility() == 0 ? 1 : i);
                    }
                    TLRPC.Chat chat = this.B0;
                    if (!chat.gigagroup || xg2.Y(chat)) {
                        int i13 = this.J0 ? 16 : 15;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.B0.default_banned_rights;
                        if (tL_chatBannedRights != null) {
                            int i14 = !tL_chatBannedRights.send_plain ? 1 : 0;
                            if (!tL_chatBannedRights.edit_rank) {
                                i14++;
                            }
                            i2 = gk2.w0(tL_chatBannedRights) + i14;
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
                        ymd ymdVar26 = this.c0;
                        String M010 = oo6.M0(2131752262, null);
                        Integer valueOf = Integer.valueOf(i2);
                        Integer valueOf2 = Integer.valueOf(i3);
                        Object[] objArr3 = new Object[2];
                        objArr3[i] = valueOf;
                        objArr3[1] = valueOf2;
                        ymdVar26.u(M010, String.format("%d/%d", objArr3), z2, R.drawable.msg_permissions, true);
                        z3 = z2;
                    } else {
                        ymd ymdVar27 = this.c0;
                        CharSequence M011 = oo6.M0(2131752389, null);
                        TLRPC.ChatFull chatFull5 = this.C0;
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                        CharSequence format = String.format("%d", objArr4);
                        ymd ymdVar28 = this.d0;
                        ymdVar27.u(M011, format, false, R.drawable.msg_user_remove, (ymdVar28 == null || ymdVar28.getVisibility() != 0) ? i : 1);
                        z3 = z2;
                    }
                    ymd ymdVar29 = this.Z;
                    if (ymdVar29 != null) {
                        CharSequence M012 = oo6.M0(2131748274, "MemberRequests");
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(this.C0.requests_pending);
                        CharSequence format2 = String.format("%d", objArr5);
                        ymd ymdVar30 = this.d0;
                        ymdVar29.u(M012, format2, false, R.drawable.msg_requests, (ymdVar30 == null || ymdVar30.getVisibility() != 0) ? i : 1);
                    }
                } else {
                    ymd ymdVar31 = this.Y;
                    String M013 = oo6.M0(2131752214, "ChannelSubscribers");
                    Object[] objArr6 = new Object[1];
                    objArr6[i] = Integer.valueOf(this.C0.participants_count);
                    ymdVar31.u(M013, String.format("%d", objArr6), false, R.drawable.msg_groups, true);
                    ymd ymdVar32 = this.c0;
                    CharSequence M014 = oo6.M0(2131752389, null);
                    TLRPC.ChatFull chatFull6 = this.C0;
                    Object[] objArr7 = new Object[1];
                    objArr7[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                    CharSequence format3 = String.format("%d", objArr7);
                    ymd ymdVar33 = this.d0;
                    ymdVar32.u(M014, format3, false, R.drawable.msg_user_remove, (ymdVar33 == null || ymdVar33.getVisibility() != 0) ? i : 1);
                    z3 = z2;
                }
                ymd ymdVar34 = this.b0;
                String M015 = oo6.M0(2131752454, "ChannelAdministrators");
                boolean T2 = xg2.T(this.B0);
                TLRPC.ChatFull chatFull7 = this.C0;
                if (T2) {
                    i4 = chatFull7.admins_count;
                } else if (chatFull7 == null) {
                    i4 = 1;
                } else {
                    int size = chatFull7.participants.participants.size();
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
                ymdVar34.u(M015, String.format("%d", objArr8), false, R.drawable.msg_admins, true);
            } else {
                z3 = z2;
                i = 0;
                if (!this.N0 || xg2.Y(this.B0)) {
                    ymd ymdVar35 = this.Y;
                    String M016 = oo6.M0(2131752308, "ChannelMembers");
                    ymd ymdVar36 = this.d0;
                    ymdVar35.o(R.drawable.msg_groups, M016, ymdVar36 != null && ymdVar36.getVisibility() == 0);
                    boolean z10 = this.B0.gigagroup;
                    ymd ymdVar37 = this.c0;
                    if (z10) {
                        String M017 = oo6.M0(2131752389, null);
                        ymd ymdVar38 = this.d0;
                        ymdVar37.o(R.drawable.msg_chats_remove, M017, ymdVar38 != null && ymdVar38.getVisibility() == 0);
                    } else {
                        ymdVar37.o(R.drawable.msg_permissions, oo6.M0(2131752262, null), true);
                    }
                } else {
                    this.Y.o(R.drawable.msg_groups, oo6.M0(2131752214, "ChannelSubscribers"), true);
                    ymd ymdVar39 = this.c0;
                    String M018 = oo6.M0(2131752389, null);
                    ymd ymdVar40 = this.d0;
                    ymdVar39.o(R.drawable.msg_chats_remove, M018, ymdVar40 != null && ymdVar40.getVisibility() == 0);
                }
                this.b0.o(R.drawable.msg_admins, oo6.M0(2131752454, "ChannelAdministrators"), true);
            }
            this.T.setVisibility(xg2.w(1, this.B0) ? i : 8);
            F0(z3);
            if (this.C0 == null || !xg2.y(3, this.B0) || (t0 && this.B0.creator)) {
                this.a0.setVisibility(8);
            } else {
                int i17 = this.C0.invitesCount;
                ymd ymdVar41 = this.a0;
                if (i17 > 0) {
                    ymdVar41.u(oo6.M0(2131748782, "InviteLinks"), Integer.toString(this.C0.invitesCount), false, R.drawable.msg_link2, true);
                } else {
                    ymdVar41.u(oo6.M0(2131748782, "InviteLinks"), "1", false, R.drawable.msg_link2, true);
                }
            }
        }
        if (this.P != null) {
            G0(null);
        }
    }

    public final void D0(boolean z) {
        yp3 yp3Var;
        qo3 qo3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof qx1) {
                    qx1 qx1Var = (qx1) fragmentStack.get(i);
                    if (qx1Var.getArguments().getLong("chat_id") == this.A0) {
                        ((ActionBarLayout) getParentLayout()).c0(qx1Var, false);
                        qx1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, qx1Var)) {
                            q28.e().j(qx1Var.pa);
                        }
                        if (z && !this.L0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.A0);
                            ((ActionBarLayout) getParentLayout()).b(i, new h2e(bundle));
                            i++;
                        }
                    }
                } else if (z && this.L0 && (fragmentStack.get(i) instanceof h2e)) {
                    h2e h2eVar = (h2e) fragmentStack.get(i);
                    if (h2eVar.e() != null && h2eVar.e().id == this.A0) {
                        ((ActionBarLayout) getParentLayout()).c0(h2eVar, false);
                        i--;
                    }
                } else if (z && this.L0 && (fragmentStack.get(i) instanceof yp3) && (yp3Var = (yp3) fragmentStack.get(i)) != null && (qo3Var = yp3Var.K3) != null && qo3Var.c()) {
                    yp3Var.K3.a();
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
            this.p0.u(oo6.M0(2131752948, null), "t.me/" + this.H0.username, false, R.drawable.msg_link2, true);
            return;
        }
        ArrayList<uec> arrayList = this.H0.usernames;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            uec uecVar = arrayList.get(i2);
            i2++;
            if (uecVar.active) {
                i++;
            }
        }
        this.p0.u(oo6.M0(2131752947, null), oo6.a0(null, null, 2131752946, Integer.valueOf(i), Integer.valueOf(this.H0.usernames.size())), false, R.drawable.msg_link2, true);
    }

    public final void F0(boolean z) {
        String str;
        String str2;
        int i;
        TLRPC.ChatFull P0 = getMessagesController().P0(this.A0);
        boolean V = xg2.V(this.B0);
        x0c x0cVar = this.P0;
        if (x0cVar == null || (x0cVar instanceof z0c)) {
            String M0 = oo6.M0(2131745943, null);
            if (P0 == null || !P0.paid_reactions_available) {
                str = M0;
                this.T.u(oo6.M0(2131745951, null), str, z, R.drawable.msg_reactions2, true);
            }
            str2 = "1";
        } else if (x0cVar instanceof a1c) {
            a1c a1cVar = (a1c) x0cVar;
            int i2 = 0;
            for (0; i < a1cVar.reactions.size(); i + 1) {
                TLRPC.Reaction reaction = a1cVar.reactions.get(i);
                if (reaction instanceof TLRPC.TL_reactionEmoji) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) getMediaDataController().r.get(((TLRPC.TL_reactionEmoji) reaction).emoticon);
                    if (tL_availableReaction != null) {
                        if (tL_availableReaction.inactive) {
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
                str2 = i2 == 0 ? oo6.M0(2131745943, null) : String.valueOf(i2);
            } else {
                int min = Math.min(getMediaDataController().n.size(), i2);
                str2 = min == 0 ? oo6.M0(2131745943, null) : oo6.a0(null, null, 2131745948, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
            }
        } else {
            str2 = oo6.M0(2131745950, null);
        }
        str = str2;
        this.T.u(oo6.M0(2131745951, null), str, z, R.drawable.msg_reactions2, true);
    }

    public final void G0(Long l) {
        TLRPC.Chat chat = this.B0;
        if (chat == null || this.P == null) {
            return;
        }
        long j = 0;
        if (!(l != null ? l.longValue() >= 0 : chat.broadcast_messages_allowed)) {
            this.P.u(oo6.M0(2131746660, null), oo6.M0(2131746650, null), false, R.drawable.msg_markunread, true);
            return;
        }
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.B0.linked_monoforum_id));
        if (l != null) {
            j = l.longValue();
        } else if (O0 != null) {
            j = O0.send_paid_messages_stars;
        }
        this.P.u(oo6.M0(2131746660, null), xhb.j1(false, oo6.a0(null, null, 2131746634, Long.valueOf(j)), 0.66f, null), false, R.drawable.msg_markunread, true);
    }

    @Override // b06
    public final void L(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // b06
    public final void U(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.g6));
        hashSet.add(Integer.valueOf(fqd.qj));
        hashSet.add(Integer.valueOf(fqd.pj));
        hashSet.add(Integer.valueOf(fqd.oj));
        hashSet.add(Integer.valueOf(fqd.O7));
        hashSet.add(Integer.valueOf(fqd.N7));
        hashSet.add(Integer.valueOf(fqd.M7));
        hashSet.add(Integer.valueOf(fqd.L7));
        hashSet.add(Integer.valueOf(fqd.K7));
        hashSet.add(Integer.valueOf(fqd.J7));
        hashSet.add(Integer.valueOf(fqd.I7));
        hashSet.add(Integer.valueOf(fqd.D7));
        hashSet.add(Integer.valueOf(fqd.v6));
        hashSet.add(Integer.valueOf(fqd.V6));
        hashSet.add(Integer.valueOf(fqd.t6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
    }

    @Override // b06
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        an.h3(new zk1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x0852  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x08b6  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x094d  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x098c  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x09ae  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x09e8  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0a0f  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0a1c  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0a29  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0a56  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0873  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x1083  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x1090  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x10f2  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x111e  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x1126  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x10f7  */
    /* JADX WARN: Type inference failed for: r22v10 */
    /* JADX WARN: Type inference failed for: r22v12 */
    /* JADX WARN: Type inference failed for: r22v13 */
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
        final bd2 bd2Var;
        drd drdVar;
        int i3;
        int i4;
        Integer num2;
        boolean z;
        CharSequence j1;
        TL_bots.BotInfo botInfo;
        TL_bots.BotInfo botInfo2;
        TLRPC.Chat chat;
        TLRPC.User user;
        final bd2 bd2Var2;
        TLRPC.Chat chat2;
        TLRPC.ChatFull chatFull;
        long j;
        long j2;
        boolean z2;
        String format;
        int i5;
        boolean z3;
        ymd ymdVar;
        ymd ymdVar2;
        int i6;
        ymd ymdVar3;
        ymd ymdVar4;
        ymd ymdVar5;
        ymd ymdVar6;
        TLRPC.ChatFull chatFull2;
        int i7;
        Context context3;
        FrameLayout frameLayout;
        TLRPC.ChatFull chatFull3;
        final byte b = 1;
        setHasOwnBackground(true);
        a14 a14Var = this.w;
        if (a14Var != null) {
            a14Var.q();
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 25));
        z01 z01Var = new z01(this, context, (byte) 2);
        z01Var.setOnTouchListener(new p72((byte) 1));
        this.fragmentView = z01Var;
        t1 t1Var = new t1(context, (byte) 9);
        this.x = t1Var;
        mfa mfaVar = new mfa(context, this.x, this.resourceProvider, false);
        this.y = mfaVar;
        mfaVar.setFillViewport(true);
        this.y.setDrawBackground(true);
        z01Var.addView(this.y, hyg.c(-1.0f, -1));
        this.y.addView(t1Var, new FrameLayout.LayoutParams(-1, -2));
        t1Var.setOrientation(1);
        this.simpleActionBar.setTitle(oo6.L0(2131752346));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = this.d;
        int i8 = fqd.X5;
        hrd.h(i8, null, linearLayout2);
        t1Var.addView(this.d, hyg.o(-1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d.addView(frameLayout2, hyg.o(-1, -2));
        byte b2 = 3;
        ee0 ee0Var = new ee0(b2, context, this);
        this.e = ee0Var;
        ee0Var.setRoundRadius(this.J0 ? an.M(16.0f) : an.M(32.0f));
        if (this.H0 != null || xg2.d(this.B0)) {
            ee0 ee0Var2 = this.e;
            boolean z4 = oo6.a0;
            frameLayout2.addView(ee0Var2, hyg.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 8.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            xa1 xa1Var = new xa1(this, context, paint, b2);
            this.f = xa1Var;
            boolean z5 = oo6.a0;
            frameLayout2.addView(xa1Var, hyg.d(64, 64.0f, (z5 ? 5 : 3) | 48, z5 ? 0.0f : 16.0f, 12.0f, z5 ? 16.0f : 0.0f, 8.0f));
            RadialProgressView radialProgressView = new RadialProgressView(context);
            this.n = radialProgressView;
            radialProgressView.setSize(an.M(30.0f));
            this.n.setProgressColor(-1);
            this.n.setNoProgress(false);
            RadialProgressView radialProgressView2 = this.n;
            boolean z6 = oo6.a0;
            frameLayout2.addView(radialProgressView2, hyg.d(64, 64.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 16.0f, 12.0f, z6 ? 16.0f : 0.0f, 8.0f));
            A0(false, false);
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: nc2
                public final /* synthetic */ bd2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b;
                    mz5 mz5Var = null;
                    byte b4 = 4;
                    bd2 bd2Var3 = this.b;
                    switch (b3) {
                        case 0:
                            Bundle i9 = dd9.i(9, "chatMode");
                            i9.putLong("chat_id", bd2Var3.A0);
                            i9.putLong("welcome_messages_chat_id", bd2Var3.A0);
                            bd2Var3.presentFragment(new qx1(i9));
                            break;
                        case 1:
                            xc2 xc2Var = bd2Var3.V0;
                            long j3 = bd2Var3.G0;
                            if (!bd2Var3.s.g()) {
                                TLRPC.User b22 = j3 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j3));
                                if (b22 == null) {
                                    TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i10 = chatPhoto2.dc_id;
                                        if (i10 != 0) {
                                            chatPhoto2.photo_big.dc_id = i10;
                                        }
                                        TLRPC.ChatFull chatFull4 = bd2Var3.C0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i11 = userProfilePhoto2.dc_id;
                                        if (i11 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i11;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            gk2 gk2Var = new gk2(bundle);
                            gk2Var.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            gk2 gk2Var2 = new gk2(bundle2);
                            gk2Var2.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var2);
                            break;
                        case 4:
                            bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                            break;
                        case 5:
                            bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                            break;
                        case 6:
                            bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                            break;
                        case 7:
                            bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bd2Var3.G0);
                            bd2Var3.presentFragment(new th1(bundle3));
                            break;
                        case 9:
                            bd2Var3.presentFragment(new fc(bd2Var3.G0));
                            break;
                        case 10:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bd2Var3.v0();
                            break;
                        case 13:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                            break;
                        case 14:
                            bd2Var3.q0();
                            break;
                        case 15:
                            bd2 bd2Var4 = this.b;
                            dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(bd2Var3)) {
                                vp6 vp6Var = new vp6(4);
                                vp6Var.p0 = -bd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                if (chatFull5 != null) {
                                    t0c t0cVar = chatFull5.location;
                                    if (t0cVar instanceof u0c) {
                                        vp6Var.L0 = (u0c) t0cVar;
                                    }
                                }
                                vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                bd2Var3.presentFragment(vp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j4 = bd2Var3.A0;
                            ymd ymdVar7 = bd2Var3.L;
                            pd2 pd2Var = new pd2(j4, ymdVar7 != null && ymdVar7.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                            pd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    pd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    pd2Var.l0(false);
                                }
                            }
                            bd2Var3.presentFragment(pd2Var);
                            break;
                        case 18:
                            pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                            pd2Var2.u0 = true;
                            bd2Var3.presentFragment(pd2Var2);
                            break;
                        case 19:
                            long j5 = bd2Var3.A0;
                            ke2 ke2Var = new ke2(null);
                            ke2Var.w = new ArrayList();
                            ke2Var.S = false;
                            ke2Var.T = false;
                            ke2Var.I = j5;
                            TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                            ke2Var.f = O02;
                            ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                            ke2Var.h = bd2Var3.C0;
                            bd2Var3.presentFragment(ke2Var);
                            break;
                        case 20:
                            gz8 gz8Var = new gz8(bd2Var3.A0);
                            gz8Var.s = new tc2(bd2Var3, b4);
                            bd2Var3.presentFragment(gz8Var);
                            break;
                        case 21:
                            bd2Var3.n0();
                            break;
                        case 22:
                            fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                            fo5Var.c = bd2Var3.Q0;
                            fo5Var.p0 = bd2Var3;
                            bd2Var3.presentFragment(fo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                            gk2 gk2Var3 = new gk2(bundle4);
                            gk2Var3.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var3);
                            break;
                        case 24:
                            hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                            hx6Var.u0(chatFull7, chatFull7.exported_invite);
                            bd2Var3.presentFragment(hx6Var);
                            break;
                        default:
                            if (!xg2.V(bd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bd2Var3.A0);
                                hh2 hh2Var = new hh2(bundle5);
                                TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                hh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (hh2Var.a == null) {
                                        hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                    }
                                    hh2Var.d = new ArrayList();
                                    x0c x0cVar = chatFull8.available_reactions;
                                    if (x0cVar instanceof y0c) {
                                        hh2Var.w = (byte) 0;
                                    } else if (x0cVar instanceof z0c) {
                                        hh2Var.w = (byte) 2;
                                    } else if (x0cVar instanceof a1c) {
                                        a1c a1cVar = (a1c) x0cVar;
                                        while (r9 < a1cVar.reactions.size()) {
                                            if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        hh2Var.w = (byte) 1;
                                    }
                                }
                                bd2Var3.presentFragment(hh2Var);
                                break;
                            } else {
                                bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                break;
                            }
                    }
                }
            });
        } else {
            ee0 ee0Var3 = this.e;
            boolean z7 = oo6.a0;
            frameLayout2.addView(ee0Var3, hyg.d(64, 64.0f, (z7 ? 5 : 3) | 48, z7 ? 0.0f : 16.0f, 12.0f, z7 ? 16.0f : 0.0f, 12.0f));
        }
        a14 a14Var2 = new a14(context, z01Var, this);
        this.w = a14Var2;
        long j3 = this.G0;
        if (j3 != 0) {
            r22 = 0;
            a14Var2.setHint(oo6.L0(2131752967));
        } else if (this.N0) {
            a14Var2.setHint(oo6.M0(2131751047, "EnterChannelName"));
            r22 = false;
        } else {
            a14Var2.setHint(oo6.M0(2131749064, "GroupName"));
            r22 = false;
        }
        a14 a14Var3 = this.w;
        TLRPC.Chat chat3 = this.B0;
        a14Var3.setEnabled((chat3 != null || xg2.d(chat3)) ? true : r22);
        a14 a14Var4 = this.w;
        a14Var4.setFocusable(a14Var4.isEnabled());
        this.w.getEditText().addTextChangedListener(new d7(this, (byte) 10));
        InputFilter[] inputFilterArr = new InputFilter[1];
        inputFilterArr[r22] = new InputFilter.LengthFilter(128);
        this.w.setFilters(inputFilterArr);
        a14 a14Var5 = this.w;
        boolean z8 = oo6.a0;
        frameLayout2.addView(a14Var5, hyg.d(-1, -2.0f, 16, z8 ? 5.0f : 96.0f, 0.0f, z8 ? 96.0f : 5.0f, 0.0f));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.H = linearLayout3;
        linearLayout3.setOrientation(1);
        t1Var.addView(this.H, hyg.o(-1, -2));
        final byte b3 = 12;
        if (this.H0 != null || xg2.d(this.B0)) {
            yc2 yc2Var = new yc2(context);
            this.g0 = yc2Var;
            hrd.Q(yc2Var, fqd.L0(r22), null, hrd.M(fqd.c6));
            this.g0.g(fqd.p6, fqd.o6);
            this.g0.setOnClickListener(new View.OnClickListener(this) { // from class: nc2
                public final /* synthetic */ bd2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    mz5 mz5Var = null;
                    byte b4 = 4;
                    bd2 bd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i9 = dd9.i(9, "chatMode");
                            i9.putLong("chat_id", bd2Var3.A0);
                            i9.putLong("welcome_messages_chat_id", bd2Var3.A0);
                            bd2Var3.presentFragment(new qx1(i9));
                            break;
                        case 1:
                            xc2 xc2Var = bd2Var3.V0;
                            long j32 = bd2Var3.G0;
                            if (!bd2Var3.s.g()) {
                                TLRPC.User b22 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i10 = chatPhoto2.dc_id;
                                        if (i10 != 0) {
                                            chatPhoto2.photo_big.dc_id = i10;
                                        }
                                        TLRPC.ChatFull chatFull4 = bd2Var3.C0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i11 = userProfilePhoto2.dc_id;
                                        if (i11 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i11;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            gk2 gk2Var = new gk2(bundle);
                            gk2Var.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            gk2 gk2Var2 = new gk2(bundle2);
                            gk2Var2.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var2);
                            break;
                        case 4:
                            bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                            break;
                        case 5:
                            bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                            break;
                        case 6:
                            bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                            break;
                        case 7:
                            bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bd2Var3.G0);
                            bd2Var3.presentFragment(new th1(bundle3));
                            break;
                        case 9:
                            bd2Var3.presentFragment(new fc(bd2Var3.G0));
                            break;
                        case 10:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bd2Var3.v0();
                            break;
                        case 13:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                            break;
                        case 14:
                            bd2Var3.q0();
                            break;
                        case 15:
                            bd2 bd2Var4 = this.b;
                            dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(bd2Var3)) {
                                vp6 vp6Var = new vp6(4);
                                vp6Var.p0 = -bd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                if (chatFull5 != null) {
                                    t0c t0cVar = chatFull5.location;
                                    if (t0cVar instanceof u0c) {
                                        vp6Var.L0 = (u0c) t0cVar;
                                    }
                                }
                                vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                bd2Var3.presentFragment(vp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j4 = bd2Var3.A0;
                            ymd ymdVar7 = bd2Var3.L;
                            pd2 pd2Var = new pd2(j4, ymdVar7 != null && ymdVar7.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                            pd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    pd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    pd2Var.l0(false);
                                }
                            }
                            bd2Var3.presentFragment(pd2Var);
                            break;
                        case 18:
                            pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                            pd2Var2.u0 = true;
                            bd2Var3.presentFragment(pd2Var2);
                            break;
                        case 19:
                            long j5 = bd2Var3.A0;
                            ke2 ke2Var = new ke2(null);
                            ke2Var.w = new ArrayList();
                            ke2Var.S = false;
                            ke2Var.T = false;
                            ke2Var.I = j5;
                            TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                            ke2Var.f = O02;
                            ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                            ke2Var.h = bd2Var3.C0;
                            bd2Var3.presentFragment(ke2Var);
                            break;
                        case 20:
                            gz8 gz8Var = new gz8(bd2Var3.A0);
                            gz8Var.s = new tc2(bd2Var3, b4);
                            bd2Var3.presentFragment(gz8Var);
                            break;
                        case 21:
                            bd2Var3.n0();
                            break;
                        case 22:
                            fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                            fo5Var.c = bd2Var3.Q0;
                            fo5Var.p0 = bd2Var3;
                            bd2Var3.presentFragment(fo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                            gk2 gk2Var3 = new gk2(bundle4);
                            gk2Var3.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var3);
                            break;
                        case 24:
                            hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                            hx6Var.u0(chatFull7, chatFull7.exported_invite);
                            bd2Var3.presentFragment(hx6Var);
                            break;
                        default:
                            if (!xg2.V(bd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bd2Var3.A0);
                                hh2 hh2Var = new hh2(bundle5);
                                TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                hh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (hh2Var.a == null) {
                                        hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                    }
                                    hh2Var.d = new ArrayList();
                                    x0c x0cVar = chatFull8.available_reactions;
                                    if (x0cVar instanceof y0c) {
                                        hh2Var.w = (byte) 0;
                                    } else if (x0cVar instanceof z0c) {
                                        hh2Var.w = (byte) 2;
                                    } else if (x0cVar instanceof a1c) {
                                        a1c a1cVar = (a1c) x0cVar;
                                        while (r9 < a1cVar.reactions.size()) {
                                            if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        hh2Var.w = (byte) 1;
                                    }
                                }
                                bd2Var3.presentFragment(hh2Var);
                                break;
                            } else {
                                bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            this.H.addView(this.g0, hyg.o(-1, -2));
        }
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.I = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        hrd.E(this.I, fqd.B6);
        EditTextBoldCursor editTextBoldCursor2 = this.I;
        int i9 = fqd.A6;
        hrd.X(editTextBoldCursor2, i9, null);
        int i10 = r22;
        this.I.setPadding(i10, i10, i10, an.M(6.0f));
        this.I.setBackgroundDrawable(null);
        this.I.setGravity(oo6.a0 ? 5 : 3);
        this.I.setInputType(180225);
        this.I.setImeOptions(6);
        this.I.setEnabled(this.H0 != null || xg2.d(this.B0));
        EditTextBoldCursor editTextBoldCursor3 = this.I;
        editTextBoldCursor3.setFocusable(editTextBoldCursor3.isEnabled());
        this.I.setFilters(new InputFilter[]{new InputFilter.LengthFilter(q28.d4)});
        this.I.setHint(oo6.M0(2131751383, "DescriptionOptionalPlaceholder"));
        hrd.u(this.I, i9);
        this.I.setCursorSize(an.M(20.0f));
        this.I.setCursorWidth(1.5f);
        boolean isEnabled = this.I.isEnabled();
        LinearLayout linearLayout4 = this.H;
        EditTextBoldCursor editTextBoldCursor4 = this.I;
        if (isEnabled) {
            linearLayout4.addView(editTextBoldCursor4, hyg.k(23.0f, 15.0f, 23.0f, 9.0f, -1, -2));
        } else {
            linearLayout4.addView(editTextBoldCursor4, hyg.k(23.0f, 12.0f, 23.0f, 6.0f, -1, -2));
        }
        this.I.setOnEditorActionListener(new t6(this, (byte) 8));
        this.I.addTextChangedListener(new zc2());
        iua iuaVar = new iua(context);
        this.K = iuaVar;
        t1Var.addView(iuaVar, hyg.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.J = linearLayout5;
        linearLayout5.setOrientation(1);
        t1Var.addView(this.J, hyg.o(-1, -2));
        TLRPC.Chat chat4 = this.B0;
        if (chat4 != null) {
            if (chat4.megagroup && ((chatFull3 = this.C0) == null || chatFull3.can_set_location)) {
                ymd ymdVar7 = new ymd(context);
                this.L = ymdVar7;
                hrd.Q(ymdVar7, fqd.L0(true), hrd.M(i8), hrd.M(fqd.c6));
                this.J.addView(this.L, hyg.o(-1, -2));
                final byte b4 = 16;
                this.L.setOnClickListener(new View.OnClickListener(this) { // from class: nc2
                    public final /* synthetic */ bd2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b4;
                        mz5 mz5Var = null;
                        byte b42 = 4;
                        bd2 bd2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = dd9.i(9, "chatMode");
                                i92.putLong("chat_id", bd2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                                bd2Var3.presentFragment(new qx1(i92));
                                break;
                            case 1:
                                xc2 xc2Var = bd2Var3.V0;
                                long j32 = bd2Var3.G0;
                                if (!bd2Var3.s.g()) {
                                    TLRPC.User b22 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, bd2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull4 = bd2Var3.C0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, bd2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", bd2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                gk2 gk2Var = new gk2(bundle);
                                gk2Var.J0(bd2Var3.C0);
                                bd2Var3.presentFragment(gk2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", bd2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                gk2 gk2Var2 = new gk2(bundle2);
                                gk2Var2.J0(bd2Var3.C0);
                                bd2Var3.presentFragment(gk2Var2);
                                break;
                            case 4:
                                bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                                break;
                            case 5:
                                bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                                break;
                            case 6:
                                bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                                break;
                            case 7:
                                bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", bd2Var3.G0);
                                bd2Var3.presentFragment(new th1(bundle3));
                                break;
                            case 9:
                                bd2Var3.presentFragment(new fc(bd2Var3.G0));
                                break;
                            case 10:
                                f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                                break;
                            case 11:
                                f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                                break;
                            case 12:
                                bd2Var3.v0();
                                break;
                            case 13:
                                f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                                break;
                            case 14:
                                bd2Var3.q0();
                                break;
                            case 15:
                                bd2 bd2Var4 = this.b;
                                dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                                break;
                            case 16:
                                if (an.L1(bd2Var3)) {
                                    vp6 vp6Var = new vp6(4);
                                    vp6Var.p0 = -bd2Var3.A0;
                                    TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                    if (chatFull5 != null) {
                                        t0c t0cVar = chatFull5.location;
                                        if (t0cVar instanceof u0c) {
                                            vp6Var.L0 = (u0c) t0cVar;
                                        }
                                    }
                                    vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                    bd2Var3.presentFragment(vp6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = bd2Var3.A0;
                                ymd ymdVar72 = bd2Var3.L;
                                pd2 pd2Var = new pd2(j4, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                                pd2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        pd2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        pd2Var.l0(false);
                                    }
                                }
                                bd2Var3.presentFragment(pd2Var);
                                break;
                            case 18:
                                pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                                pd2Var2.u0 = true;
                                bd2Var3.presentFragment(pd2Var2);
                                break;
                            case 19:
                                long j5 = bd2Var3.A0;
                                ke2 ke2Var = new ke2(null);
                                ke2Var.w = new ArrayList();
                                ke2Var.S = false;
                                ke2Var.T = false;
                                ke2Var.I = j5;
                                TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                                ke2Var.f = O02;
                                ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                                ke2Var.h = bd2Var3.C0;
                                bd2Var3.presentFragment(ke2Var);
                                break;
                            case 20:
                                gz8 gz8Var = new gz8(bd2Var3.A0);
                                gz8Var.s = new tc2(bd2Var3, b42);
                                bd2Var3.presentFragment(gz8Var);
                                break;
                            case 21:
                                bd2Var3.n0();
                                break;
                            case 22:
                                fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                                fo5Var.c = bd2Var3.Q0;
                                fo5Var.p0 = bd2Var3;
                                bd2Var3.presentFragment(fo5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", bd2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                                gk2 gk2Var3 = new gk2(bundle4);
                                gk2Var3.J0(bd2Var3.C0);
                                bd2Var3.presentFragment(gk2Var3);
                                break;
                            case 24:
                                hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                                hx6Var.u0(chatFull7, chatFull7.exported_invite);
                                bd2Var3.presentFragment(hx6Var);
                                break;
                            default:
                                if (!xg2.V(bd2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", bd2Var3.A0);
                                    hh2 hh2Var = new hh2(bundle5);
                                    TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                    hh2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (hh2Var.a == null) {
                                            hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                        }
                                        hh2Var.d = new ArrayList();
                                        x0c x0cVar = chatFull8.available_reactions;
                                        if (x0cVar instanceof y0c) {
                                            hh2Var.w = (byte) 0;
                                        } else if (x0cVar instanceof z0c) {
                                            hh2Var.w = (byte) 2;
                                        } else if (x0cVar instanceof a1c) {
                                            a1c a1cVar = (a1c) x0cVar;
                                            while (r9 < a1cVar.reactions.size()) {
                                                if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            hh2Var.w = (byte) 1;
                                        }
                                    }
                                    bd2Var3.presentFragment(hh2Var);
                                    break;
                                } else {
                                    bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            }
            TLRPC.Chat chat5 = this.B0;
            if (chat5.creator) {
                TLRPC.ChatFull chatFull4 = this.C0;
                if (chatFull4 == null || chatFull4.can_set_username) {
                    ymd ymdVar8 = new ymd(context);
                    this.M = ymdVar8;
                    hrd.Q(ymdVar8, fqd.L0(true), hrd.M(i8), hrd.M(fqd.c6));
                    this.J.addView(this.M, hyg.o(-1, -2));
                    final byte b5 = 17;
                    this.M.setOnClickListener(new View.OnClickListener(this) { // from class: nc2
                        public final /* synthetic */ bd2 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b5;
                            mz5 mz5Var = null;
                            byte b42 = 4;
                            bd2 bd2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = dd9.i(9, "chatMode");
                                    i92.putLong("chat_id", bd2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                                    bd2Var3.presentFragment(new qx1(i92));
                                    break;
                                case 1:
                                    xc2 xc2Var = bd2Var3.V0;
                                    long j32 = bd2Var3.G0;
                                    if (!bd2Var3.s.g()) {
                                        TLRPC.User b22 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bd2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bd2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i11 = userProfilePhoto2.dc_id;
                                                if (i11 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i11;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", bd2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    gk2 gk2Var = new gk2(bundle);
                                    gk2Var.J0(bd2Var3.C0);
                                    bd2Var3.presentFragment(gk2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", bd2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    gk2 gk2Var2 = new gk2(bundle2);
                                    gk2Var2.J0(bd2Var3.C0);
                                    bd2Var3.presentFragment(gk2Var2);
                                    break;
                                case 4:
                                    bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                                    break;
                                case 5:
                                    bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                                    break;
                                case 6:
                                    bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                                    break;
                                case 7:
                                    bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", bd2Var3.G0);
                                    bd2Var3.presentFragment(new th1(bundle3));
                                    break;
                                case 9:
                                    bd2Var3.presentFragment(new fc(bd2Var3.G0));
                                    break;
                                case 10:
                                    f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    bd2Var3.v0();
                                    break;
                                case 13:
                                    f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                                    break;
                                case 14:
                                    bd2Var3.q0();
                                    break;
                                case 15:
                                    bd2 bd2Var4 = this.b;
                                    dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (an.L1(bd2Var3)) {
                                        vp6 vp6Var = new vp6(4);
                                        vp6Var.p0 = -bd2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                        if (chatFull5 != null) {
                                            t0c t0cVar = chatFull5.location;
                                            if (t0cVar instanceof u0c) {
                                                vp6Var.L0 = (u0c) t0cVar;
                                            }
                                        }
                                        vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                        bd2Var3.presentFragment(vp6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j4 = bd2Var3.A0;
                                    ymd ymdVar72 = bd2Var3.L;
                                    pd2 pd2Var = new pd2(j4, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                                    pd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            pd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            pd2Var.l0(false);
                                        }
                                    }
                                    bd2Var3.presentFragment(pd2Var);
                                    break;
                                case 18:
                                    pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                                    pd2Var2.u0 = true;
                                    bd2Var3.presentFragment(pd2Var2);
                                    break;
                                case 19:
                                    long j5 = bd2Var3.A0;
                                    ke2 ke2Var = new ke2(null);
                                    ke2Var.w = new ArrayList();
                                    ke2Var.S = false;
                                    ke2Var.T = false;
                                    ke2Var.I = j5;
                                    TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                                    ke2Var.f = O02;
                                    ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                                    ke2Var.h = bd2Var3.C0;
                                    bd2Var3.presentFragment(ke2Var);
                                    break;
                                case 20:
                                    gz8 gz8Var = new gz8(bd2Var3.A0);
                                    gz8Var.s = new tc2(bd2Var3, b42);
                                    bd2Var3.presentFragment(gz8Var);
                                    break;
                                case 21:
                                    bd2Var3.n0();
                                    break;
                                case 22:
                                    fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                                    fo5Var.c = bd2Var3.Q0;
                                    fo5Var.p0 = bd2Var3;
                                    bd2Var3.presentFragment(fo5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", bd2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                                    gk2 gk2Var3 = new gk2(bundle4);
                                    gk2Var3.J0(bd2Var3.C0);
                                    bd2Var3.presentFragment(gk2Var3);
                                    break;
                                case 24:
                                    hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                                    hx6Var.u0(chatFull7, chatFull7.exported_invite);
                                    bd2Var3.presentFragment(hx6Var);
                                    break;
                                default:
                                    if (!xg2.V(bd2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", bd2Var3.A0);
                                        hh2 hh2Var = new hh2(bundle5);
                                        TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                        hh2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (hh2Var.a == null) {
                                                hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                            }
                                            hh2Var.d = new ArrayList();
                                            x0c x0cVar = chatFull8.available_reactions;
                                            if (x0cVar instanceof y0c) {
                                                hh2Var.w = (byte) 0;
                                            } else if (x0cVar instanceof z0c) {
                                                hh2Var.w = (byte) 2;
                                            } else if (x0cVar instanceof a1c) {
                                                a1c a1cVar = (a1c) x0cVar;
                                                while (r9 < a1cVar.reactions.size()) {
                                                    if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                hh2Var.w = (byte) 1;
                                            }
                                        }
                                        bd2Var3.presentFragment(hh2Var);
                                        break;
                                    } else {
                                        bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                }
            } else if (xg2.T(chat5) && xg2.N(this.B0) && pd2.m0(this.B0)) {
                ymd ymdVar9 = new ymd(context);
                this.N = ymdVar9;
                hrd.Q(ymdVar9, fqd.L0(true), hrd.M(i8), hrd.M(fqd.c6));
                this.N.o(R.drawable.msg_link2, oo6.L0(2131752372), true);
                this.J.addView(this.N, hyg.o(-1, -2));
                final byte b6 = 18;
                this.N.setOnClickListener(new View.OnClickListener(this) { // from class: nc2
                    public final /* synthetic */ bd2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b6;
                        mz5 mz5Var = null;
                        byte b42 = 4;
                        bd2 bd2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = dd9.i(9, "chatMode");
                                i92.putLong("chat_id", bd2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                                bd2Var3.presentFragment(new qx1(i92));
                                break;
                            case 1:
                                xc2 xc2Var = bd2Var3.V0;
                                long j32 = bd2Var3.G0;
                                if (!bd2Var3.s.g()) {
                                    TLRPC.User b22 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, bd2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                            if (chatFull42 != null) {
                                                TLRPC.Photo photo = chatFull42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, bd2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", bd2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                gk2 gk2Var = new gk2(bundle);
                                gk2Var.J0(bd2Var3.C0);
                                bd2Var3.presentFragment(gk2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", bd2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                gk2 gk2Var2 = new gk2(bundle2);
                                gk2Var2.J0(bd2Var3.C0);
                                bd2Var3.presentFragment(gk2Var2);
                                break;
                            case 4:
                                bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                                break;
                            case 5:
                                bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                                break;
                            case 6:
                                bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                                break;
                            case 7:
                                bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", bd2Var3.G0);
                                bd2Var3.presentFragment(new th1(bundle3));
                                break;
                            case 9:
                                bd2Var3.presentFragment(new fc(bd2Var3.G0));
                                break;
                            case 10:
                                f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                                break;
                            case 11:
                                f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                                break;
                            case 12:
                                bd2Var3.v0();
                                break;
                            case 13:
                                f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                                break;
                            case 14:
                                bd2Var3.q0();
                                break;
                            case 15:
                                bd2 bd2Var4 = this.b;
                                dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                                break;
                            case 16:
                                if (an.L1(bd2Var3)) {
                                    vp6 vp6Var = new vp6(4);
                                    vp6Var.p0 = -bd2Var3.A0;
                                    TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                    if (chatFull5 != null) {
                                        t0c t0cVar = chatFull5.location;
                                        if (t0cVar instanceof u0c) {
                                            vp6Var.L0 = (u0c) t0cVar;
                                        }
                                    }
                                    vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                    bd2Var3.presentFragment(vp6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = bd2Var3.A0;
                                ymd ymdVar72 = bd2Var3.L;
                                pd2 pd2Var = new pd2(j4, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                                pd2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        pd2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        pd2Var.l0(false);
                                    }
                                }
                                bd2Var3.presentFragment(pd2Var);
                                break;
                            case 18:
                                pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                                pd2Var2.u0 = true;
                                bd2Var3.presentFragment(pd2Var2);
                                break;
                            case 19:
                                long j5 = bd2Var3.A0;
                                ke2 ke2Var = new ke2(null);
                                ke2Var.w = new ArrayList();
                                ke2Var.S = false;
                                ke2Var.T = false;
                                ke2Var.I = j5;
                                TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                                ke2Var.f = O02;
                                ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                                ke2Var.h = bd2Var3.C0;
                                bd2Var3.presentFragment(ke2Var);
                                break;
                            case 20:
                                gz8 gz8Var = new gz8(bd2Var3.A0);
                                gz8Var.s = new tc2(bd2Var3, b42);
                                bd2Var3.presentFragment(gz8Var);
                                break;
                            case 21:
                                bd2Var3.n0();
                                break;
                            case 22:
                                fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                                fo5Var.c = bd2Var3.Q0;
                                fo5Var.p0 = bd2Var3;
                                bd2Var3.presentFragment(fo5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", bd2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                                gk2 gk2Var3 = new gk2(bundle4);
                                gk2Var3.J0(bd2Var3.C0);
                                bd2Var3.presentFragment(gk2Var3);
                                break;
                            case 24:
                                hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                                hx6Var.u0(chatFull7, chatFull7.exported_invite);
                                bd2Var3.presentFragment(hx6Var);
                                break;
                            default:
                                if (!xg2.V(bd2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", bd2Var3.A0);
                                    hh2 hh2Var = new hh2(bundle5);
                                    TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                    hh2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (hh2Var.a == null) {
                                            hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                        }
                                        hh2Var.d = new ArrayList();
                                        x0c x0cVar = chatFull8.available_reactions;
                                        if (x0cVar instanceof y0c) {
                                            hh2Var.w = (byte) 0;
                                        } else if (x0cVar instanceof z0c) {
                                            hh2Var.w = (byte) 2;
                                        } else if (x0cVar instanceof a1c) {
                                            a1c a1cVar = (a1c) x0cVar;
                                            while (r9 < a1cVar.reactions.size()) {
                                                if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            hh2Var.w = (byte) 1;
                                        }
                                    }
                                    bd2Var3.presentFragment(hh2Var);
                                    break;
                                } else {
                                    bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            }
            if (xg2.T(this.B0) && ((this.N0 && xg2.y(1, this.B0)) || (!this.N0 && xg2.y(0, this.B0)))) {
                ymd ymdVar10 = new ymd(context);
                this.O = ymdVar10;
                hrd.Q(ymdVar10, fqd.L0(true), hrd.M(i8), hrd.M(fqd.c6));
                this.J.addView(this.O, hyg.o(-1, -2));
                final byte b7 = 19;
                this.O.setOnClickListener(new View.OnClickListener(this) { // from class: nc2
                    public final /* synthetic */ bd2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b7;
                        mz5 mz5Var = null;
                        byte b42 = 4;
                        bd2 bd2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = dd9.i(9, "chatMode");
                                i92.putLong("chat_id", bd2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                                bd2Var3.presentFragment(new qx1(i92));
                                break;
                            case 1:
                                xc2 xc2Var = bd2Var3.V0;
                                long j32 = bd2Var3.G0;
                                if (!bd2Var3.s.g()) {
                                    TLRPC.User b22 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, bd2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                            if (chatFull42 != null) {
                                                TLRPC.Photo photo = chatFull42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, bd2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", bd2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                gk2 gk2Var = new gk2(bundle);
                                gk2Var.J0(bd2Var3.C0);
                                bd2Var3.presentFragment(gk2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", bd2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                gk2 gk2Var2 = new gk2(bundle2);
                                gk2Var2.J0(bd2Var3.C0);
                                bd2Var3.presentFragment(gk2Var2);
                                break;
                            case 4:
                                bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                                break;
                            case 5:
                                bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                                break;
                            case 6:
                                bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                                break;
                            case 7:
                                bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", bd2Var3.G0);
                                bd2Var3.presentFragment(new th1(bundle3));
                                break;
                            case 9:
                                bd2Var3.presentFragment(new fc(bd2Var3.G0));
                                break;
                            case 10:
                                f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                                break;
                            case 11:
                                f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                                break;
                            case 12:
                                bd2Var3.v0();
                                break;
                            case 13:
                                f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                                break;
                            case 14:
                                bd2Var3.q0();
                                break;
                            case 15:
                                bd2 bd2Var4 = this.b;
                                dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                                break;
                            case 16:
                                if (an.L1(bd2Var3)) {
                                    vp6 vp6Var = new vp6(4);
                                    vp6Var.p0 = -bd2Var3.A0;
                                    TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                    if (chatFull5 != null) {
                                        t0c t0cVar = chatFull5.location;
                                        if (t0cVar instanceof u0c) {
                                            vp6Var.L0 = (u0c) t0cVar;
                                        }
                                    }
                                    vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                    bd2Var3.presentFragment(vp6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = bd2Var3.A0;
                                ymd ymdVar72 = bd2Var3.L;
                                pd2 pd2Var = new pd2(j4, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                                pd2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        pd2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        pd2Var.l0(false);
                                    }
                                }
                                bd2Var3.presentFragment(pd2Var);
                                break;
                            case 18:
                                pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                                pd2Var2.u0 = true;
                                bd2Var3.presentFragment(pd2Var2);
                                break;
                            case 19:
                                long j5 = bd2Var3.A0;
                                ke2 ke2Var = new ke2(null);
                                ke2Var.w = new ArrayList();
                                ke2Var.S = false;
                                ke2Var.T = false;
                                ke2Var.I = j5;
                                TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                                ke2Var.f = O02;
                                ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                                ke2Var.h = bd2Var3.C0;
                                bd2Var3.presentFragment(ke2Var);
                                break;
                            case 20:
                                gz8 gz8Var = new gz8(bd2Var3.A0);
                                gz8Var.s = new tc2(bd2Var3, b42);
                                bd2Var3.presentFragment(gz8Var);
                                break;
                            case 21:
                                bd2Var3.n0();
                                break;
                            case 22:
                                fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                                fo5Var.c = bd2Var3.Q0;
                                fo5Var.p0 = bd2Var3;
                                bd2Var3.presentFragment(fo5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", bd2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                                gk2 gk2Var3 = new gk2(bundle4);
                                gk2Var3.J0(bd2Var3.C0);
                                bd2Var3.presentFragment(gk2Var3);
                                break;
                            case 24:
                                hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                                hx6Var.u0(chatFull7, chatFull7.exported_invite);
                                bd2Var3.presentFragment(hx6Var);
                                break;
                            default:
                                if (!xg2.V(bd2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", bd2Var3.A0);
                                    hh2 hh2Var = new hh2(bundle5);
                                    TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                    hh2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (hh2Var.a == null) {
                                            hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                        }
                                        hh2Var.d = new ArrayList();
                                        x0c x0cVar = chatFull8.available_reactions;
                                        if (x0cVar instanceof y0c) {
                                            hh2Var.w = (byte) 0;
                                        } else if (x0cVar instanceof z0c) {
                                            hh2Var.w = (byte) 2;
                                        } else if (x0cVar instanceof a1c) {
                                            a1c a1cVar = (a1c) x0cVar;
                                            while (r9 < a1cVar.reactions.size()) {
                                                if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            hh2Var.w = (byte) 1;
                                        }
                                    }
                                    bd2Var3.presentFragment(hh2Var);
                                    break;
                                } else {
                                    bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            }
            if (xg2.V(this.B0) && this.N0 && xg2.y(1, this.B0)) {
                ymd ymdVar11 = new ymd(context);
                this.P = ymdVar11;
                hrd.Q(ymdVar11, fqd.L0(true), hrd.M(i8), hrd.M(fqd.c6));
                this.P.s(oo6.L0(2131746660), "", R.drawable.msg_markunread, true);
                i7 = -1;
                this.J.addView(this.P, hyg.o(-1, -2));
                final byte b8 = 20;
                this.P.setOnClickListener(new View.OnClickListener(this) { // from class: nc2
                    public final /* synthetic */ bd2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b8;
                        mz5 mz5Var = null;
                        byte b42 = 4;
                        bd2 bd2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = dd9.i(9, "chatMode");
                                i92.putLong("chat_id", bd2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                                bd2Var3.presentFragment(new qx1(i92));
                                break;
                            case 1:
                                xc2 xc2Var = bd2Var3.V0;
                                long j32 = bd2Var3.G0;
                                if (!bd2Var3.s.g()) {
                                    TLRPC.User b22 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, bd2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                            if (chatFull42 != null) {
                                                TLRPC.Photo photo = chatFull42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, bd2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", bd2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                gk2 gk2Var = new gk2(bundle);
                                gk2Var.J0(bd2Var3.C0);
                                bd2Var3.presentFragment(gk2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", bd2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                gk2 gk2Var2 = new gk2(bundle2);
                                gk2Var2.J0(bd2Var3.C0);
                                bd2Var3.presentFragment(gk2Var2);
                                break;
                            case 4:
                                bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                                break;
                            case 5:
                                bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                                break;
                            case 6:
                                bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                                break;
                            case 7:
                                bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", bd2Var3.G0);
                                bd2Var3.presentFragment(new th1(bundle3));
                                break;
                            case 9:
                                bd2Var3.presentFragment(new fc(bd2Var3.G0));
                                break;
                            case 10:
                                f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                                break;
                            case 11:
                                f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                                break;
                            case 12:
                                bd2Var3.v0();
                                break;
                            case 13:
                                f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                                break;
                            case 14:
                                bd2Var3.q0();
                                break;
                            case 15:
                                bd2 bd2Var4 = this.b;
                                dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                                break;
                            case 16:
                                if (an.L1(bd2Var3)) {
                                    vp6 vp6Var = new vp6(4);
                                    vp6Var.p0 = -bd2Var3.A0;
                                    TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                    if (chatFull5 != null) {
                                        t0c t0cVar = chatFull5.location;
                                        if (t0cVar instanceof u0c) {
                                            vp6Var.L0 = (u0c) t0cVar;
                                        }
                                    }
                                    vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                    bd2Var3.presentFragment(vp6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = bd2Var3.A0;
                                ymd ymdVar72 = bd2Var3.L;
                                pd2 pd2Var = new pd2(j4, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                                pd2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        pd2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        pd2Var.l0(false);
                                    }
                                }
                                bd2Var3.presentFragment(pd2Var);
                                break;
                            case 18:
                                pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                                pd2Var2.u0 = true;
                                bd2Var3.presentFragment(pd2Var2);
                                break;
                            case 19:
                                long j5 = bd2Var3.A0;
                                ke2 ke2Var = new ke2(null);
                                ke2Var.w = new ArrayList();
                                ke2Var.S = false;
                                ke2Var.T = false;
                                ke2Var.I = j5;
                                TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                                ke2Var.f = O02;
                                ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                                ke2Var.h = bd2Var3.C0;
                                bd2Var3.presentFragment(ke2Var);
                                break;
                            case 20:
                                gz8 gz8Var = new gz8(bd2Var3.A0);
                                gz8Var.s = new tc2(bd2Var3, b42);
                                bd2Var3.presentFragment(gz8Var);
                                break;
                            case 21:
                                bd2Var3.n0();
                                break;
                            case 22:
                                fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                                fo5Var.c = bd2Var3.Q0;
                                fo5Var.p0 = bd2Var3;
                                bd2Var3.presentFragment(fo5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", bd2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                                gk2 gk2Var3 = new gk2(bundle4);
                                gk2Var3.J0(bd2Var3.C0);
                                bd2Var3.presentFragment(gk2Var3);
                                break;
                            case 24:
                                hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                                hx6Var.u0(chatFull7, chatFull7.exported_invite);
                                bd2Var3.presentFragment(hx6Var);
                                break;
                            default:
                                if (!xg2.V(bd2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", bd2Var3.A0);
                                    hh2 hh2Var = new hh2(bundle5);
                                    TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                    hh2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (hh2Var.a == null) {
                                            hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                        }
                                        hh2Var.d = new ArrayList();
                                        x0c x0cVar = chatFull8.available_reactions;
                                        if (x0cVar instanceof y0c) {
                                            hh2Var.w = (byte) 0;
                                        } else if (x0cVar instanceof z0c) {
                                            hh2Var.w = (byte) 2;
                                        } else if (x0cVar instanceof a1c) {
                                            a1c a1cVar = (a1c) x0cVar;
                                            while (r9 < a1cVar.reactions.size()) {
                                                if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            hh2Var.w = (byte) 1;
                                        }
                                    }
                                    bd2Var3.presentFragment(hh2Var);
                                    break;
                                } else {
                                    bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            } else {
                i7 = -1;
            }
            if (xg2.V(this.B0) && xg2.d(this.B0)) {
                i = i8;
                i2 = -2;
                aj8 aj8Var = new aj8(this.currentAccount, -this.B0.id, getResourceProvider(), context);
                this.Q = aj8Var;
                hrd.Q(aj8Var, fqd.L0(true), hrd.M(i), hrd.M(fqd.c6));
                this.J.addView(this.Q, hyg.o(i7, -2));
                final byte b9 = 21;
                this.Q.setOnClickListener(new View.OnClickListener(this) { // from class: nc2
                    public final /* synthetic */ bd2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b9;
                        mz5 mz5Var = null;
                        byte b42 = 4;
                        bd2 bd2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = dd9.i(9, "chatMode");
                                i92.putLong("chat_id", bd2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                                bd2Var3.presentFragment(new qx1(i92));
                                break;
                            case 1:
                                xc2 xc2Var = bd2Var3.V0;
                                long j32 = bd2Var3.G0;
                                if (!bd2Var3.s.g()) {
                                    TLRPC.User b22 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, bd2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                            if (chatFull42 != null) {
                                                TLRPC.Photo photo = chatFull42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, bd2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", bd2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                gk2 gk2Var = new gk2(bundle);
                                gk2Var.J0(bd2Var3.C0);
                                bd2Var3.presentFragment(gk2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", bd2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                gk2 gk2Var2 = new gk2(bundle2);
                                gk2Var2.J0(bd2Var3.C0);
                                bd2Var3.presentFragment(gk2Var2);
                                break;
                            case 4:
                                bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                                break;
                            case 5:
                                bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                                break;
                            case 6:
                                bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                                break;
                            case 7:
                                bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", bd2Var3.G0);
                                bd2Var3.presentFragment(new th1(bundle3));
                                break;
                            case 9:
                                bd2Var3.presentFragment(new fc(bd2Var3.G0));
                                break;
                            case 10:
                                f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                                break;
                            case 11:
                                f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                                break;
                            case 12:
                                bd2Var3.v0();
                                break;
                            case 13:
                                f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                                break;
                            case 14:
                                bd2Var3.q0();
                                break;
                            case 15:
                                bd2 bd2Var4 = this.b;
                                dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                                break;
                            case 16:
                                if (an.L1(bd2Var3)) {
                                    vp6 vp6Var = new vp6(4);
                                    vp6Var.p0 = -bd2Var3.A0;
                                    TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                    if (chatFull5 != null) {
                                        t0c t0cVar = chatFull5.location;
                                        if (t0cVar instanceof u0c) {
                                            vp6Var.L0 = (u0c) t0cVar;
                                        }
                                    }
                                    vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                    bd2Var3.presentFragment(vp6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = bd2Var3.A0;
                                ymd ymdVar72 = bd2Var3.L;
                                pd2 pd2Var = new pd2(j4, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                                pd2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        pd2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        pd2Var.l0(false);
                                    }
                                }
                                bd2Var3.presentFragment(pd2Var);
                                break;
                            case 18:
                                pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                                pd2Var2.u0 = true;
                                bd2Var3.presentFragment(pd2Var2);
                                break;
                            case 19:
                                long j5 = bd2Var3.A0;
                                ke2 ke2Var = new ke2(null);
                                ke2Var.w = new ArrayList();
                                ke2Var.S = false;
                                ke2Var.T = false;
                                ke2Var.I = j5;
                                TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                                ke2Var.f = O02;
                                ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                                ke2Var.h = bd2Var3.C0;
                                bd2Var3.presentFragment(ke2Var);
                                break;
                            case 20:
                                gz8 gz8Var = new gz8(bd2Var3.A0);
                                gz8Var.s = new tc2(bd2Var3, b42);
                                bd2Var3.presentFragment(gz8Var);
                                break;
                            case 21:
                                bd2Var3.n0();
                                break;
                            case 22:
                                fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                                fo5Var.c = bd2Var3.Q0;
                                fo5Var.p0 = bd2Var3;
                                bd2Var3.presentFragment(fo5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", bd2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                                gk2 gk2Var3 = new gk2(bundle4);
                                gk2Var3.J0(bd2Var3.C0);
                                bd2Var3.presentFragment(gk2Var3);
                                break;
                            case 24:
                                hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                                hx6Var.u0(chatFull7, chatFull7.exported_invite);
                                bd2Var3.presentFragment(hx6Var);
                                break;
                            default:
                                if (!xg2.V(bd2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", bd2Var3.A0);
                                    hh2 hh2Var = new hh2(bundle5);
                                    TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                    hh2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (hh2Var.a == null) {
                                            hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                        }
                                        hh2Var.d = new ArrayList();
                                        x0c x0cVar = chatFull8.available_reactions;
                                        if (x0cVar instanceof y0c) {
                                            hh2Var.w = (byte) 0;
                                        } else if (x0cVar instanceof z0c) {
                                            hh2Var.w = (byte) 2;
                                        } else if (x0cVar instanceof a1c) {
                                            a1c a1cVar = (a1c) x0cVar;
                                            while (r9 < a1cVar.reactions.size()) {
                                                if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            hh2Var.w = (byte) 1;
                                        }
                                    }
                                    bd2Var3.presentFragment(hh2Var);
                                    break;
                                } else {
                                    bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            } else {
                i = i8;
                i2 = -2;
            }
            if (!xg2.V(this.B0) || xg2.Y(this.B0)) {
                context3 = context;
                frameLayout = frameLayout2;
                num = 1;
                bd2Var = this;
            } else {
                long j4 = -this.B0.id;
                num = 1;
                ymd ymdVar12 = new ymd(23, this.resourceProvider, context, false, true);
                context3 = context;
                this.R = ymdVar12;
                hrd.Q(ymdVar12, fqd.L0(true), hrd.M(i), hrd.M(fqd.c6));
                this.R.n(R.drawable.msg_translate, oo6.L0(2131752394), this.B0.autotranslation);
                final byte b10 = 0;
                getMessagesController().I0().a(j4, new ege(this) { // from class: oc2
                    public final /* synthetic */ bd2 b;

                    {
                        this.b = this;
                    }

                    @Override // ege
                    public final void a(Object obj) {
                        byte b11 = b10;
                        bd2 bd2Var3 = this.b;
                        goc gocVar = (goc) obj;
                        switch (b11) {
                            case 0:
                                if (gocVar != null) {
                                    bd2Var3.R.getCheckBox().setIcon(gocVar.level < bd2Var3.getMessagesController().r4.k2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                bd2Var3.Q0 = gocVar;
                                break;
                        }
                    }
                });
                this.J.addView(this.R, hyg.o(-1, i2));
                frameLayout = frameLayout2;
                bd2Var = this;
                this.R.setOnClickListener(new xh(this, new boolean[]{false}, j4, (byte) 2));
            }
            if (!bd2Var.N0 && xg2.w(2, bd2Var.B0) && (xg2.T(bd2Var.B0) || bd2Var.B0.creator)) {
                ymd ymdVar13 = new ymd(context3);
                bd2Var.S = ymdVar13;
                hrd.Q(ymdVar13, fqd.L0(true), hrd.M(i), hrd.M(fqd.c6));
                bd2Var.J.addView(bd2Var.S, hyg.o(-1, i2));
                bd2Var.S.setOnClickListener(new oe1((Object) bd2Var, (Object) context3, (byte) 15));
            }
            if (xg2.n0(bd2Var.B0) && xg2.N(bd2Var.B0) && !xg2.Y(bd2Var.B0)) {
                final byte b11 = 1;
                wp7.w1(bd2Var.currentAccount).I0().a(-bd2Var.B0.id, new ege(bd2Var) { // from class: oc2
                    public final /* synthetic */ bd2 b;

                    {
                        this.b = bd2Var;
                    }

                    @Override // ege
                    public final void a(Object obj) {
                        byte b112 = b11;
                        bd2 bd2Var3 = this.b;
                        goc gocVar = (goc) obj;
                        switch (b112) {
                            case 0:
                                if (gocVar != null) {
                                    bd2Var3.R.getCheckBox().setIcon(gocVar.level < bd2Var3.getMessagesController().r4.k2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                bd2Var3.Q0 = gocVar;
                                break;
                        }
                    }
                });
                aj8 aj8Var2 = new aj8(bd2Var.currentAccount, -bd2Var.B0.id, bd2Var.getResourceProvider(), context3);
                bd2Var.Q = aj8Var2;
                hrd.Q(aj8Var2, fqd.L0(true), hrd.M(i), hrd.M(fqd.c6));
                bd2Var.J.addView(bd2Var.Q, hyg.o(-1, i2));
                final byte b12 = 22;
                bd2Var.Q.setOnClickListener(new View.OnClickListener(bd2Var) { // from class: nc2
                    public final /* synthetic */ bd2 b;

                    {
                        this.b = bd2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b12;
                        mz5 mz5Var = null;
                        byte b42 = 4;
                        bd2 bd2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = dd9.i(9, "chatMode");
                                i92.putLong("chat_id", bd2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                                bd2Var3.presentFragment(new qx1(i92));
                                break;
                            case 1:
                                xc2 xc2Var = bd2Var3.V0;
                                long j32 = bd2Var3.G0;
                                if (!bd2Var3.s.g()) {
                                    TLRPC.User b22 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, bd2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                            if (chatFull42 != null) {
                                                TLRPC.Photo photo = chatFull42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.s0().U1(null, bd2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", bd2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                gk2 gk2Var = new gk2(bundle);
                                gk2Var.J0(bd2Var3.C0);
                                bd2Var3.presentFragment(gk2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", bd2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                gk2 gk2Var2 = new gk2(bundle2);
                                gk2Var2.J0(bd2Var3.C0);
                                bd2Var3.presentFragment(gk2Var2);
                                break;
                            case 4:
                                bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                                break;
                            case 5:
                                bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                                break;
                            case 6:
                                bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                                break;
                            case 7:
                                bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", bd2Var3.G0);
                                bd2Var3.presentFragment(new th1(bundle3));
                                break;
                            case 9:
                                bd2Var3.presentFragment(new fc(bd2Var3.G0));
                                break;
                            case 10:
                                f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                                break;
                            case 11:
                                f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                                break;
                            case 12:
                                bd2Var3.v0();
                                break;
                            case 13:
                                f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                                break;
                            case 14:
                                bd2Var3.q0();
                                break;
                            case 15:
                                bd2 bd2Var4 = this.b;
                                dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                                break;
                            case 16:
                                if (an.L1(bd2Var3)) {
                                    vp6 vp6Var = new vp6(4);
                                    vp6Var.p0 = -bd2Var3.A0;
                                    TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                    if (chatFull5 != null) {
                                        t0c t0cVar = chatFull5.location;
                                        if (t0cVar instanceof u0c) {
                                            vp6Var.L0 = (u0c) t0cVar;
                                        }
                                    }
                                    vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                    bd2Var3.presentFragment(vp6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j42 = bd2Var3.A0;
                                ymd ymdVar72 = bd2Var3.L;
                                pd2 pd2Var = new pd2(j42, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                                pd2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        pd2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        pd2Var.l0(false);
                                    }
                                }
                                bd2Var3.presentFragment(pd2Var);
                                break;
                            case 18:
                                pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                                pd2Var2.u0 = true;
                                bd2Var3.presentFragment(pd2Var2);
                                break;
                            case 19:
                                long j5 = bd2Var3.A0;
                                ke2 ke2Var = new ke2(null);
                                ke2Var.w = new ArrayList();
                                ke2Var.S = false;
                                ke2Var.T = false;
                                ke2Var.I = j5;
                                TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                                ke2Var.f = O02;
                                ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                                ke2Var.h = bd2Var3.C0;
                                bd2Var3.presentFragment(ke2Var);
                                break;
                            case 20:
                                gz8 gz8Var = new gz8(bd2Var3.A0);
                                gz8Var.s = new tc2(bd2Var3, b42);
                                bd2Var3.presentFragment(gz8Var);
                                break;
                            case 21:
                                bd2Var3.n0();
                                break;
                            case 22:
                                fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                                fo5Var.c = bd2Var3.Q0;
                                fo5Var.p0 = bd2Var3;
                                bd2Var3.presentFragment(fo5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", bd2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                                gk2 gk2Var3 = new gk2(bundle4);
                                gk2Var3.J0(bd2Var3.C0);
                                bd2Var3.presentFragment(gk2Var3);
                                break;
                            case 24:
                                hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                                hx6Var.u0(chatFull7, chatFull7.exported_invite);
                                bd2Var3.presentFragment(hx6Var);
                                break;
                            default:
                                if (!xg2.V(bd2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", bd2Var3.A0);
                                    hh2 hh2Var = new hh2(bundle5);
                                    TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                    hh2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (hh2Var.a == null) {
                                            hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                        }
                                        hh2Var.d = new ArrayList();
                                        x0c x0cVar = chatFull8.available_reactions;
                                        if (x0cVar instanceof y0c) {
                                            hh2Var.w = (byte) 0;
                                        } else if (x0cVar instanceof z0c) {
                                            hh2Var.w = (byte) 2;
                                        } else if (x0cVar instanceof a1c) {
                                            a1c a1cVar = (a1c) x0cVar;
                                            while (r9 < a1cVar.reactions.size()) {
                                                if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            hh2Var.w = (byte) 1;
                                        }
                                    }
                                    bd2Var3.presentFragment(hh2Var);
                                    break;
                                } else {
                                    bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            }
            if (bd2Var.N0 || !bd2Var.B0.creator) {
                context2 = context;
            } else {
                ymd ymdVar14 = new ymd(23, null, context, false, true);
                context2 = context;
                bd2Var.V = ymdVar14;
                hrd.Q(ymdVar14, fqd.L0(true), hrd.M(i), hrd.M(fqd.c6));
                bd2Var.V.n(R.drawable.msg_topics, oo6.L0(2131752206), bd2Var.J0);
                bd2Var.V.getCheckBox().setIcon(bd2Var.K0 ? 0 : R.drawable.permission_locked);
                bd2Var.J.addView(bd2Var.V, hyg.c(-2.0f, -1));
                bd2Var.V.setOnClickListener(new oe1((Object) bd2Var, (Object) frameLayout, (byte) 16));
            }
            bd2Var.B0();
        } else {
            i = i8;
            i2 = -2;
            context2 = context;
            num = 1;
            bd2Var = this;
        }
        bd2Var.simpleActionBar.E();
        if (bd2Var.H0 == null && !xg2.d(bd2Var.B0) && bd2Var.S == null) {
            drdVar = null;
        } else {
            drdVar = null;
            bd2Var.a = bd2Var.simpleActionBar.D(1, oo6.L0(2131745508), null, null);
        }
        if (bd2Var.L == null && bd2Var.S == null && bd2Var.M == null && bd2Var.N == null && bd2Var.O == null && bd2Var.V == null) {
            i3 = -1;
        } else {
            ond ondVar = new ond(12, bd2Var.resourceProvider, context2);
            bd2Var.U = ondVar;
            if (bd2Var.V != null) {
                ondVar.setText(oo6.L0(2131750506));
            } else {
                ondVar.setFixedSize(12);
            }
            i3 = -1;
            t1Var.addView(bd2Var.U, hyg.o(-1, i2));
        }
        LinearLayout linearLayout6 = new LinearLayout(context2);
        bd2Var.W = linearLayout6;
        linearLayout6.setOrientation(1);
        t1Var.addView(bd2Var.W, hyg.o(i3, i2));
        if (bd2Var.B0 != null) {
            ymd ymdVar15 = new ymd(context2);
            bd2Var.c0 = ymdVar15;
            f3a L0 = fqd.L0(false);
            int i11 = fqd.c6;
            hrd.Q(ymdVar15, L0, drdVar, hrd.M(i11));
            ymd ymdVar16 = bd2Var.c0;
            if (!xg2.T(bd2Var.B0)) {
                TLRPC.Chat chat6 = bd2Var.B0;
                if (!chat6.creator && (!xg2.N(chat6) || !xg2.d(bd2Var.B0))) {
                    i5 = 8;
                    ymdVar16.setVisibility(i5);
                    final byte b13 = 23;
                    bd2Var.c0.setOnClickListener(new View.OnClickListener(bd2Var) { // from class: nc2
                        public final /* synthetic */ bd2 b;

                        {
                            this.b = bd2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b13;
                            mz5 mz5Var = null;
                            byte b42 = 4;
                            bd2 bd2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = dd9.i(9, "chatMode");
                                    i92.putLong("chat_id", bd2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                                    bd2Var3.presentFragment(new qx1(i92));
                                    break;
                                case 1:
                                    xc2 xc2Var = bd2Var3.V0;
                                    long j32 = bd2Var3.G0;
                                    if (!bd2Var3.s.g()) {
                                        TLRPC.User b22 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bd2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bd2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", bd2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    gk2 gk2Var = new gk2(bundle);
                                    gk2Var.J0(bd2Var3.C0);
                                    bd2Var3.presentFragment(gk2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", bd2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    gk2 gk2Var2 = new gk2(bundle2);
                                    gk2Var2.J0(bd2Var3.C0);
                                    bd2Var3.presentFragment(gk2Var2);
                                    break;
                                case 4:
                                    bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                                    break;
                                case 5:
                                    bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                                    break;
                                case 6:
                                    bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                                    break;
                                case 7:
                                    bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", bd2Var3.G0);
                                    bd2Var3.presentFragment(new th1(bundle3));
                                    break;
                                case 9:
                                    bd2Var3.presentFragment(new fc(bd2Var3.G0));
                                    break;
                                case 10:
                                    f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    bd2Var3.v0();
                                    break;
                                case 13:
                                    f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                                    break;
                                case 14:
                                    bd2Var3.q0();
                                    break;
                                case 15:
                                    bd2 bd2Var4 = this.b;
                                    dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (an.L1(bd2Var3)) {
                                        vp6 vp6Var = new vp6(4);
                                        vp6Var.p0 = -bd2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                        if (chatFull5 != null) {
                                            t0c t0cVar = chatFull5.location;
                                            if (t0cVar instanceof u0c) {
                                                vp6Var.L0 = (u0c) t0cVar;
                                            }
                                        }
                                        vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                        bd2Var3.presentFragment(vp6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = bd2Var3.A0;
                                    ymd ymdVar72 = bd2Var3.L;
                                    pd2 pd2Var = new pd2(j42, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                                    pd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            pd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            pd2Var.l0(false);
                                        }
                                    }
                                    bd2Var3.presentFragment(pd2Var);
                                    break;
                                case 18:
                                    pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                                    pd2Var2.u0 = true;
                                    bd2Var3.presentFragment(pd2Var2);
                                    break;
                                case 19:
                                    long j5 = bd2Var3.A0;
                                    ke2 ke2Var = new ke2(null);
                                    ke2Var.w = new ArrayList();
                                    ke2Var.S = false;
                                    ke2Var.T = false;
                                    ke2Var.I = j5;
                                    TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                                    ke2Var.f = O02;
                                    ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                                    ke2Var.h = bd2Var3.C0;
                                    bd2Var3.presentFragment(ke2Var);
                                    break;
                                case 20:
                                    gz8 gz8Var = new gz8(bd2Var3.A0);
                                    gz8Var.s = new tc2(bd2Var3, b42);
                                    bd2Var3.presentFragment(gz8Var);
                                    break;
                                case 21:
                                    bd2Var3.n0();
                                    break;
                                case 22:
                                    fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                                    fo5Var.c = bd2Var3.Q0;
                                    fo5Var.p0 = bd2Var3;
                                    bd2Var3.presentFragment(fo5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", bd2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                                    gk2 gk2Var3 = new gk2(bundle4);
                                    gk2Var3.J0(bd2Var3.C0);
                                    bd2Var3.presentFragment(gk2Var3);
                                    break;
                                case 24:
                                    hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                                    hx6Var.u0(chatFull7, chatFull7.exported_invite);
                                    bd2Var3.presentFragment(hx6Var);
                                    break;
                                default:
                                    if (!xg2.V(bd2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", bd2Var3.A0);
                                        hh2 hh2Var = new hh2(bundle5);
                                        TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                        hh2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (hh2Var.a == null) {
                                                hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                            }
                                            hh2Var.d = new ArrayList();
                                            x0c x0cVar = chatFull8.available_reactions;
                                            if (x0cVar instanceof y0c) {
                                                hh2Var.w = (byte) 0;
                                            } else if (x0cVar instanceof z0c) {
                                                hh2Var.w = (byte) 2;
                                            } else if (x0cVar instanceof a1c) {
                                                a1c a1cVar = (a1c) x0cVar;
                                                while (r9 < a1cVar.reactions.size()) {
                                                    if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                hh2Var.w = (byte) 1;
                                            }
                                        }
                                        bd2Var3.presentFragment(hh2Var);
                                        break;
                                    } else {
                                        bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    ymd ymdVar17 = new ymd(context2);
                    bd2Var.a0 = ymdVar17;
                    hrd.Q(ymdVar17, fqd.L0(false), drdVar, hrd.M(i11));
                    final byte b14 = 24;
                    bd2Var.a0.setOnClickListener(new View.OnClickListener(bd2Var) { // from class: nc2
                        public final /* synthetic */ bd2 b;

                        {
                            this.b = bd2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b14;
                            mz5 mz5Var = null;
                            byte b42 = 4;
                            bd2 bd2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = dd9.i(9, "chatMode");
                                    i92.putLong("chat_id", bd2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                                    bd2Var3.presentFragment(new qx1(i92));
                                    break;
                                case 1:
                                    xc2 xc2Var = bd2Var3.V0;
                                    long j32 = bd2Var3.G0;
                                    if (!bd2Var3.s.g()) {
                                        TLRPC.User b22 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bd2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bd2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", bd2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    gk2 gk2Var = new gk2(bundle);
                                    gk2Var.J0(bd2Var3.C0);
                                    bd2Var3.presentFragment(gk2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", bd2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    gk2 gk2Var2 = new gk2(bundle2);
                                    gk2Var2.J0(bd2Var3.C0);
                                    bd2Var3.presentFragment(gk2Var2);
                                    break;
                                case 4:
                                    bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                                    break;
                                case 5:
                                    bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                                    break;
                                case 6:
                                    bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                                    break;
                                case 7:
                                    bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", bd2Var3.G0);
                                    bd2Var3.presentFragment(new th1(bundle3));
                                    break;
                                case 9:
                                    bd2Var3.presentFragment(new fc(bd2Var3.G0));
                                    break;
                                case 10:
                                    f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    bd2Var3.v0();
                                    break;
                                case 13:
                                    f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                                    break;
                                case 14:
                                    bd2Var3.q0();
                                    break;
                                case 15:
                                    bd2 bd2Var4 = this.b;
                                    dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (an.L1(bd2Var3)) {
                                        vp6 vp6Var = new vp6(4);
                                        vp6Var.p0 = -bd2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                        if (chatFull5 != null) {
                                            t0c t0cVar = chatFull5.location;
                                            if (t0cVar instanceof u0c) {
                                                vp6Var.L0 = (u0c) t0cVar;
                                            }
                                        }
                                        vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                        bd2Var3.presentFragment(vp6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = bd2Var3.A0;
                                    ymd ymdVar72 = bd2Var3.L;
                                    pd2 pd2Var = new pd2(j42, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                                    pd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            pd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            pd2Var.l0(false);
                                        }
                                    }
                                    bd2Var3.presentFragment(pd2Var);
                                    break;
                                case 18:
                                    pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                                    pd2Var2.u0 = true;
                                    bd2Var3.presentFragment(pd2Var2);
                                    break;
                                case 19:
                                    long j5 = bd2Var3.A0;
                                    ke2 ke2Var = new ke2(null);
                                    ke2Var.w = new ArrayList();
                                    ke2Var.S = false;
                                    ke2Var.T = false;
                                    ke2Var.I = j5;
                                    TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                                    ke2Var.f = O02;
                                    ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                                    ke2Var.h = bd2Var3.C0;
                                    bd2Var3.presentFragment(ke2Var);
                                    break;
                                case 20:
                                    gz8 gz8Var = new gz8(bd2Var3.A0);
                                    gz8Var.s = new tc2(bd2Var3, b42);
                                    bd2Var3.presentFragment(gz8Var);
                                    break;
                                case 21:
                                    bd2Var3.n0();
                                    break;
                                case 22:
                                    fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                                    fo5Var.c = bd2Var3.Q0;
                                    fo5Var.p0 = bd2Var3;
                                    bd2Var3.presentFragment(fo5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", bd2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                                    gk2 gk2Var3 = new gk2(bundle4);
                                    gk2Var3.J0(bd2Var3.C0);
                                    bd2Var3.presentFragment(gk2Var3);
                                    break;
                                case 24:
                                    hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                                    hx6Var.u0(chatFull7, chatFull7.exported_invite);
                                    bd2Var3.presentFragment(hx6Var);
                                    break;
                                default:
                                    if (!xg2.V(bd2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", bd2Var3.A0);
                                        hh2 hh2Var = new hh2(bundle5);
                                        TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                        hh2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (hh2Var.a == null) {
                                                hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                            }
                                            hh2Var.d = new ArrayList();
                                            x0c x0cVar = chatFull8.available_reactions;
                                            if (x0cVar instanceof y0c) {
                                                hh2Var.w = (byte) 0;
                                            } else if (x0cVar instanceof z0c) {
                                                hh2Var.w = (byte) 2;
                                            } else if (x0cVar instanceof a1c) {
                                                a1c a1cVar = (a1c) x0cVar;
                                                while (r9 < a1cVar.reactions.size()) {
                                                    if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                hh2Var.w = (byte) 1;
                                            }
                                        }
                                        bd2Var3.presentFragment(hh2Var);
                                        break;
                                    } else {
                                        bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    ymd ymdVar18 = new ymd(context2);
                    bd2Var.T = ymdVar18;
                    hrd.Q(ymdVar18, fqd.L0(false), drdVar, hrd.M(i11));
                    final byte b15 = 25;
                    bd2Var.T.setOnClickListener(new View.OnClickListener(bd2Var) { // from class: nc2
                        public final /* synthetic */ bd2 b;

                        {
                            this.b = bd2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b15;
                            mz5 mz5Var = null;
                            byte b42 = 4;
                            bd2 bd2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = dd9.i(9, "chatMode");
                                    i92.putLong("chat_id", bd2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                                    bd2Var3.presentFragment(new qx1(i92));
                                    break;
                                case 1:
                                    xc2 xc2Var = bd2Var3.V0;
                                    long j32 = bd2Var3.G0;
                                    if (!bd2Var3.s.g()) {
                                        TLRPC.User b22 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bd2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bd2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", bd2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    gk2 gk2Var = new gk2(bundle);
                                    gk2Var.J0(bd2Var3.C0);
                                    bd2Var3.presentFragment(gk2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", bd2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    gk2 gk2Var2 = new gk2(bundle2);
                                    gk2Var2.J0(bd2Var3.C0);
                                    bd2Var3.presentFragment(gk2Var2);
                                    break;
                                case 4:
                                    bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                                    break;
                                case 5:
                                    bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                                    break;
                                case 6:
                                    bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                                    break;
                                case 7:
                                    bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", bd2Var3.G0);
                                    bd2Var3.presentFragment(new th1(bundle3));
                                    break;
                                case 9:
                                    bd2Var3.presentFragment(new fc(bd2Var3.G0));
                                    break;
                                case 10:
                                    f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    bd2Var3.v0();
                                    break;
                                case 13:
                                    f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                                    break;
                                case 14:
                                    bd2Var3.q0();
                                    break;
                                case 15:
                                    bd2 bd2Var4 = this.b;
                                    dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (an.L1(bd2Var3)) {
                                        vp6 vp6Var = new vp6(4);
                                        vp6Var.p0 = -bd2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                        if (chatFull5 != null) {
                                            t0c t0cVar = chatFull5.location;
                                            if (t0cVar instanceof u0c) {
                                                vp6Var.L0 = (u0c) t0cVar;
                                            }
                                        }
                                        vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                        bd2Var3.presentFragment(vp6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = bd2Var3.A0;
                                    ymd ymdVar72 = bd2Var3.L;
                                    pd2 pd2Var = new pd2(j42, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                                    pd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            pd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            pd2Var.l0(false);
                                        }
                                    }
                                    bd2Var3.presentFragment(pd2Var);
                                    break;
                                case 18:
                                    pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                                    pd2Var2.u0 = true;
                                    bd2Var3.presentFragment(pd2Var2);
                                    break;
                                case 19:
                                    long j5 = bd2Var3.A0;
                                    ke2 ke2Var = new ke2(null);
                                    ke2Var.w = new ArrayList();
                                    ke2Var.S = false;
                                    ke2Var.T = false;
                                    ke2Var.I = j5;
                                    TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                                    ke2Var.f = O02;
                                    ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                                    ke2Var.h = bd2Var3.C0;
                                    bd2Var3.presentFragment(ke2Var);
                                    break;
                                case 20:
                                    gz8 gz8Var = new gz8(bd2Var3.A0);
                                    gz8Var.s = new tc2(bd2Var3, b42);
                                    bd2Var3.presentFragment(gz8Var);
                                    break;
                                case 21:
                                    bd2Var3.n0();
                                    break;
                                case 22:
                                    fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                                    fo5Var.c = bd2Var3.Q0;
                                    fo5Var.p0 = bd2Var3;
                                    bd2Var3.presentFragment(fo5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", bd2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                                    gk2 gk2Var3 = new gk2(bundle4);
                                    gk2Var3.J0(bd2Var3.C0);
                                    bd2Var3.presentFragment(gk2Var3);
                                    break;
                                case 24:
                                    hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                                    hx6Var.u0(chatFull7, chatFull7.exported_invite);
                                    bd2Var3.presentFragment(hx6Var);
                                    break;
                                default:
                                    if (!xg2.V(bd2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", bd2Var3.A0);
                                        hh2 hh2Var = new hh2(bundle5);
                                        TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                        hh2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (hh2Var.a == null) {
                                                hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                            }
                                            hh2Var.d = new ArrayList();
                                            x0c x0cVar = chatFull8.available_reactions;
                                            if (x0cVar instanceof y0c) {
                                                hh2Var.w = (byte) 0;
                                            } else if (x0cVar instanceof z0c) {
                                                hh2Var.w = (byte) 2;
                                            } else if (x0cVar instanceof a1c) {
                                                a1c a1cVar = (a1c) x0cVar;
                                                while (r9 < a1cVar.reactions.size()) {
                                                    if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                hh2Var.w = (byte) 1;
                                            }
                                        }
                                        bd2Var3.presentFragment(hh2Var);
                                        break;
                                    } else {
                                        bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    if (xg2.y(28, bd2Var.B0)) {
                        z3 = false;
                    } else {
                        ymd ymdVar19 = new ymd(context2);
                        bd2Var.j0 = ymdVar19;
                        z3 = false;
                        hrd.Q(ymdVar19, fqd.L0(false), drdVar, hrd.M(i11));
                        ymd ymdVar20 = bd2Var.j0;
                        final boolean z9 = false ? 1 : 0;
                        ymdVar20.setOnClickListener(new View.OnClickListener(bd2Var) { // from class: nc2
                            public final /* synthetic */ bd2 b;

                            {
                                this.b = bd2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = z9;
                                mz5 mz5Var = null;
                                byte b42 = 4;
                                bd2 bd2Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle i92 = dd9.i(9, "chatMode");
                                        i92.putLong("chat_id", bd2Var3.A0);
                                        i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                                        bd2Var3.presentFragment(new qx1(i92));
                                        break;
                                    case 1:
                                        xc2 xc2Var = bd2Var3.V0;
                                        long j32 = bd2Var3.G0;
                                        if (!bd2Var3.s.g()) {
                                            TLRPC.User b22 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                            if (b22 == null) {
                                                TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                                TLRPC.ChatPhoto chatPhoto = O0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, bd2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                                    if (chatFull42 != null) {
                                                        TLRPC.Photo photo = chatFull42.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, bd2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", bd2Var3.A0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        gk2 gk2Var = new gk2(bundle);
                                        gk2Var.J0(bd2Var3.C0);
                                        bd2Var3.presentFragment(gk2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", bd2Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        gk2 gk2Var2 = new gk2(bundle2);
                                        gk2Var2.J0(bd2Var3.C0);
                                        bd2Var3.presentFragment(gk2Var2);
                                        break;
                                    case 4:
                                        bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                                        break;
                                    case 5:
                                        bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                                        break;
                                    case 6:
                                        bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                                        break;
                                    case 7:
                                        bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", bd2Var3.G0);
                                        bd2Var3.presentFragment(new th1(bundle3));
                                        break;
                                    case 9:
                                        bd2Var3.presentFragment(new fc(bd2Var3.G0));
                                        break;
                                    case 10:
                                        f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                                        break;
                                    case 11:
                                        f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                                        break;
                                    case 12:
                                        bd2Var3.v0();
                                        break;
                                    case 13:
                                        f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                                        break;
                                    case 14:
                                        bd2Var3.q0();
                                        break;
                                    case 15:
                                        bd2 bd2Var4 = this.b;
                                        dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (an.L1(bd2Var3)) {
                                            vp6 vp6Var = new vp6(4);
                                            vp6Var.p0 = -bd2Var3.A0;
                                            TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                            if (chatFull5 != null) {
                                                t0c t0cVar = chatFull5.location;
                                                if (t0cVar instanceof u0c) {
                                                    vp6Var.L0 = (u0c) t0cVar;
                                                }
                                            }
                                            vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                            bd2Var3.presentFragment(vp6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j42 = bd2Var3.A0;
                                        ymd ymdVar72 = bd2Var3.L;
                                        pd2 pd2Var = new pd2(j42, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                                        TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                                        pd2Var.c0 = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                pd2Var.p0 = tL_chatInviteExported;
                                            } else {
                                                pd2Var.l0(false);
                                            }
                                        }
                                        bd2Var3.presentFragment(pd2Var);
                                        break;
                                    case 18:
                                        pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                                        pd2Var2.u0 = true;
                                        bd2Var3.presentFragment(pd2Var2);
                                        break;
                                    case 19:
                                        long j5 = bd2Var3.A0;
                                        ke2 ke2Var = new ke2(null);
                                        ke2Var.w = new ArrayList();
                                        ke2Var.S = false;
                                        ke2Var.T = false;
                                        ke2Var.I = j5;
                                        TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                                        ke2Var.f = O02;
                                        ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                                        ke2Var.h = bd2Var3.C0;
                                        bd2Var3.presentFragment(ke2Var);
                                        break;
                                    case 20:
                                        gz8 gz8Var = new gz8(bd2Var3.A0);
                                        gz8Var.s = new tc2(bd2Var3, b42);
                                        bd2Var3.presentFragment(gz8Var);
                                        break;
                                    case 21:
                                        bd2Var3.n0();
                                        break;
                                    case 22:
                                        fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                                        fo5Var.c = bd2Var3.Q0;
                                        fo5Var.p0 = bd2Var3;
                                        bd2Var3.presentFragment(fo5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", bd2Var3.A0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                                        gk2 gk2Var3 = new gk2(bundle4);
                                        gk2Var3.J0(bd2Var3.C0);
                                        bd2Var3.presentFragment(gk2Var3);
                                        break;
                                    case 24:
                                        hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                                        hx6Var.u0(chatFull7, chatFull7.exported_invite);
                                        bd2Var3.presentFragment(hx6Var);
                                        break;
                                    default:
                                        if (!xg2.V(bd2Var3.B0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", bd2Var3.A0);
                                            hh2 hh2Var = new hh2(bundle5);
                                            TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                            hh2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (hh2Var.a == null) {
                                                    hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                                }
                                                hh2Var.d = new ArrayList();
                                                x0c x0cVar = chatFull8.available_reactions;
                                                if (x0cVar instanceof y0c) {
                                                    hh2Var.w = (byte) 0;
                                                } else if (x0cVar instanceof z0c) {
                                                    hh2Var.w = (byte) 2;
                                                } else if (x0cVar instanceof a1c) {
                                                    a1c a1cVar = (a1c) x0cVar;
                                                    while (r9 < a1cVar.reactions.size()) {
                                                        if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    hh2Var.w = (byte) 1;
                                                }
                                            }
                                            bd2Var3.presentFragment(hh2Var);
                                            break;
                                        } else {
                                            bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                            break;
                                        }
                                }
                            }
                        });
                        bd2Var.l0();
                    }
                    ymd ymdVar21 = new ymd(context2);
                    bd2Var.b0 = ymdVar21;
                    hrd.Q(ymdVar21, fqd.L0(z3), drdVar, hrd.M(i11));
                    final byte b16 = 2;
                    bd2Var.b0.setOnClickListener(new View.OnClickListener(bd2Var) { // from class: nc2
                        public final /* synthetic */ bd2 b;

                        {
                            this.b = bd2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b16;
                            mz5 mz5Var = null;
                            byte b42 = 4;
                            bd2 bd2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = dd9.i(9, "chatMode");
                                    i92.putLong("chat_id", bd2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                                    bd2Var3.presentFragment(new qx1(i92));
                                    break;
                                case 1:
                                    xc2 xc2Var = bd2Var3.V0;
                                    long j32 = bd2Var3.G0;
                                    if (!bd2Var3.s.g()) {
                                        TLRPC.User b22 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bd2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bd2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", bd2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    gk2 gk2Var = new gk2(bundle);
                                    gk2Var.J0(bd2Var3.C0);
                                    bd2Var3.presentFragment(gk2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", bd2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    gk2 gk2Var2 = new gk2(bundle2);
                                    gk2Var2.J0(bd2Var3.C0);
                                    bd2Var3.presentFragment(gk2Var2);
                                    break;
                                case 4:
                                    bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                                    break;
                                case 5:
                                    bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                                    break;
                                case 6:
                                    bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                                    break;
                                case 7:
                                    bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", bd2Var3.G0);
                                    bd2Var3.presentFragment(new th1(bundle3));
                                    break;
                                case 9:
                                    bd2Var3.presentFragment(new fc(bd2Var3.G0));
                                    break;
                                case 10:
                                    f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    bd2Var3.v0();
                                    break;
                                case 13:
                                    f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                                    break;
                                case 14:
                                    bd2Var3.q0();
                                    break;
                                case 15:
                                    bd2 bd2Var4 = this.b;
                                    dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (an.L1(bd2Var3)) {
                                        vp6 vp6Var = new vp6(4);
                                        vp6Var.p0 = -bd2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                        if (chatFull5 != null) {
                                            t0c t0cVar = chatFull5.location;
                                            if (t0cVar instanceof u0c) {
                                                vp6Var.L0 = (u0c) t0cVar;
                                            }
                                        }
                                        vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                        bd2Var3.presentFragment(vp6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = bd2Var3.A0;
                                    ymd ymdVar72 = bd2Var3.L;
                                    pd2 pd2Var = new pd2(j42, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                                    pd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            pd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            pd2Var.l0(false);
                                        }
                                    }
                                    bd2Var3.presentFragment(pd2Var);
                                    break;
                                case 18:
                                    pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                                    pd2Var2.u0 = true;
                                    bd2Var3.presentFragment(pd2Var2);
                                    break;
                                case 19:
                                    long j5 = bd2Var3.A0;
                                    ke2 ke2Var = new ke2(null);
                                    ke2Var.w = new ArrayList();
                                    ke2Var.S = false;
                                    ke2Var.T = false;
                                    ke2Var.I = j5;
                                    TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                                    ke2Var.f = O02;
                                    ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                                    ke2Var.h = bd2Var3.C0;
                                    bd2Var3.presentFragment(ke2Var);
                                    break;
                                case 20:
                                    gz8 gz8Var = new gz8(bd2Var3.A0);
                                    gz8Var.s = new tc2(bd2Var3, b42);
                                    bd2Var3.presentFragment(gz8Var);
                                    break;
                                case 21:
                                    bd2Var3.n0();
                                    break;
                                case 22:
                                    fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                                    fo5Var.c = bd2Var3.Q0;
                                    fo5Var.p0 = bd2Var3;
                                    bd2Var3.presentFragment(fo5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", bd2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                                    gk2 gk2Var3 = new gk2(bundle4);
                                    gk2Var3.J0(bd2Var3.C0);
                                    bd2Var3.presentFragment(gk2Var3);
                                    break;
                                case 24:
                                    hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                                    hx6Var.u0(chatFull7, chatFull7.exported_invite);
                                    bd2Var3.presentFragment(hx6Var);
                                    break;
                                default:
                                    if (!xg2.V(bd2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", bd2Var3.A0);
                                        hh2 hh2Var = new hh2(bundle5);
                                        TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                        hh2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (hh2Var.a == null) {
                                                hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                            }
                                            hh2Var.d = new ArrayList();
                                            x0c x0cVar = chatFull8.available_reactions;
                                            if (x0cVar instanceof y0c) {
                                                hh2Var.w = (byte) 0;
                                            } else if (x0cVar instanceof z0c) {
                                                hh2Var.w = (byte) 2;
                                            } else if (x0cVar instanceof a1c) {
                                                a1c a1cVar = (a1c) x0cVar;
                                                while (r9 < a1cVar.reactions.size()) {
                                                    if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                hh2Var.w = (byte) 1;
                                            }
                                        }
                                        bd2Var3.presentFragment(hh2Var);
                                        break;
                                    } else {
                                        bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    ymd ymdVar22 = new ymd(context2);
                    bd2Var.Y = ymdVar22;
                    hrd.Q(ymdVar22, fqd.L0(z3), drdVar, hrd.M(i11));
                    final byte b17 = 3;
                    bd2Var.Y.setOnClickListener(new View.OnClickListener(bd2Var) { // from class: nc2
                        public final /* synthetic */ bd2 b;

                        {
                            this.b = bd2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b17;
                            mz5 mz5Var = null;
                            byte b42 = 4;
                            bd2 bd2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = dd9.i(9, "chatMode");
                                    i92.putLong("chat_id", bd2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                                    bd2Var3.presentFragment(new qx1(i92));
                                    break;
                                case 1:
                                    xc2 xc2Var = bd2Var3.V0;
                                    long j32 = bd2Var3.G0;
                                    if (!bd2Var3.s.g()) {
                                        TLRPC.User b22 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bd2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bd2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", bd2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    gk2 gk2Var = new gk2(bundle);
                                    gk2Var.J0(bd2Var3.C0);
                                    bd2Var3.presentFragment(gk2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", bd2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    gk2 gk2Var2 = new gk2(bundle2);
                                    gk2Var2.J0(bd2Var3.C0);
                                    bd2Var3.presentFragment(gk2Var2);
                                    break;
                                case 4:
                                    bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                                    break;
                                case 5:
                                    bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                                    break;
                                case 6:
                                    bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                                    break;
                                case 7:
                                    bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", bd2Var3.G0);
                                    bd2Var3.presentFragment(new th1(bundle3));
                                    break;
                                case 9:
                                    bd2Var3.presentFragment(new fc(bd2Var3.G0));
                                    break;
                                case 10:
                                    f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    bd2Var3.v0();
                                    break;
                                case 13:
                                    f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                                    break;
                                case 14:
                                    bd2Var3.q0();
                                    break;
                                case 15:
                                    bd2 bd2Var4 = this.b;
                                    dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (an.L1(bd2Var3)) {
                                        vp6 vp6Var = new vp6(4);
                                        vp6Var.p0 = -bd2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                        if (chatFull5 != null) {
                                            t0c t0cVar = chatFull5.location;
                                            if (t0cVar instanceof u0c) {
                                                vp6Var.L0 = (u0c) t0cVar;
                                            }
                                        }
                                        vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                        bd2Var3.presentFragment(vp6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = bd2Var3.A0;
                                    ymd ymdVar72 = bd2Var3.L;
                                    pd2 pd2Var = new pd2(j42, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                                    pd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            pd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            pd2Var.l0(false);
                                        }
                                    }
                                    bd2Var3.presentFragment(pd2Var);
                                    break;
                                case 18:
                                    pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                                    pd2Var2.u0 = true;
                                    bd2Var3.presentFragment(pd2Var2);
                                    break;
                                case 19:
                                    long j5 = bd2Var3.A0;
                                    ke2 ke2Var = new ke2(null);
                                    ke2Var.w = new ArrayList();
                                    ke2Var.S = false;
                                    ke2Var.T = false;
                                    ke2Var.I = j5;
                                    TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                                    ke2Var.f = O02;
                                    ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                                    ke2Var.h = bd2Var3.C0;
                                    bd2Var3.presentFragment(ke2Var);
                                    break;
                                case 20:
                                    gz8 gz8Var = new gz8(bd2Var3.A0);
                                    gz8Var.s = new tc2(bd2Var3, b42);
                                    bd2Var3.presentFragment(gz8Var);
                                    break;
                                case 21:
                                    bd2Var3.n0();
                                    break;
                                case 22:
                                    fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                                    fo5Var.c = bd2Var3.Q0;
                                    fo5Var.p0 = bd2Var3;
                                    bd2Var3.presentFragment(fo5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", bd2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                                    gk2 gk2Var3 = new gk2(bundle4);
                                    gk2Var3.J0(bd2Var3.C0);
                                    bd2Var3.presentFragment(gk2Var3);
                                    break;
                                case 24:
                                    hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                                    hx6Var.u0(chatFull7, chatFull7.exported_invite);
                                    bd2Var3.presentFragment(hx6Var);
                                    break;
                                default:
                                    if (!xg2.V(bd2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", bd2Var3.A0);
                                        hh2 hh2Var = new hh2(bundle5);
                                        TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                        hh2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (hh2Var.a == null) {
                                                hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                            }
                                            hh2Var.d = new ArrayList();
                                            x0c x0cVar = chatFull8.available_reactions;
                                            if (x0cVar instanceof y0c) {
                                                hh2Var.w = (byte) 0;
                                            } else if (x0cVar instanceof z0c) {
                                                hh2Var.w = (byte) 2;
                                            } else if (x0cVar instanceof a1c) {
                                                a1c a1cVar = (a1c) x0cVar;
                                                while (r9 < a1cVar.reactions.size()) {
                                                    if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                hh2Var.w = (byte) 1;
                                            }
                                        }
                                        bd2Var3.presentFragment(hh2Var);
                                        break;
                                    } else {
                                        bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    if (!xg2.V(bd2Var.B0)) {
                        ymd ymdVar23 = new ymd(context2);
                        bd2Var.Z = ymdVar23;
                        hrd.Q(ymdVar23, fqd.L0(false), drdVar, hrd.M(i11));
                        final byte b18 = 4;
                        bd2Var.Z.setOnClickListener(new View.OnClickListener(bd2Var) { // from class: nc2
                            public final /* synthetic */ bd2 b;

                            {
                                this.b = bd2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b18;
                                mz5 mz5Var = null;
                                byte b42 = 4;
                                bd2 bd2Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle i92 = dd9.i(9, "chatMode");
                                        i92.putLong("chat_id", bd2Var3.A0);
                                        i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                                        bd2Var3.presentFragment(new qx1(i92));
                                        break;
                                    case 1:
                                        xc2 xc2Var = bd2Var3.V0;
                                        long j32 = bd2Var3.G0;
                                        if (!bd2Var3.s.g()) {
                                            TLRPC.User b22 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                            if (b22 == null) {
                                                TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                                TLRPC.ChatPhoto chatPhoto = O0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, bd2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                                    if (chatFull42 != null) {
                                                        TLRPC.Photo photo = chatFull42.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, bd2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", bd2Var3.A0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        gk2 gk2Var = new gk2(bundle);
                                        gk2Var.J0(bd2Var3.C0);
                                        bd2Var3.presentFragment(gk2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", bd2Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        gk2 gk2Var2 = new gk2(bundle2);
                                        gk2Var2.J0(bd2Var3.C0);
                                        bd2Var3.presentFragment(gk2Var2);
                                        break;
                                    case 4:
                                        bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                                        break;
                                    case 5:
                                        bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                                        break;
                                    case 6:
                                        bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                                        break;
                                    case 7:
                                        bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", bd2Var3.G0);
                                        bd2Var3.presentFragment(new th1(bundle3));
                                        break;
                                    case 9:
                                        bd2Var3.presentFragment(new fc(bd2Var3.G0));
                                        break;
                                    case 10:
                                        f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                                        break;
                                    case 11:
                                        f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                                        break;
                                    case 12:
                                        bd2Var3.v0();
                                        break;
                                    case 13:
                                        f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                                        break;
                                    case 14:
                                        bd2Var3.q0();
                                        break;
                                    case 15:
                                        bd2 bd2Var4 = this.b;
                                        dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (an.L1(bd2Var3)) {
                                            vp6 vp6Var = new vp6(4);
                                            vp6Var.p0 = -bd2Var3.A0;
                                            TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                            if (chatFull5 != null) {
                                                t0c t0cVar = chatFull5.location;
                                                if (t0cVar instanceof u0c) {
                                                    vp6Var.L0 = (u0c) t0cVar;
                                                }
                                            }
                                            vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                            bd2Var3.presentFragment(vp6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j42 = bd2Var3.A0;
                                        ymd ymdVar72 = bd2Var3.L;
                                        pd2 pd2Var = new pd2(j42, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                                        TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                                        pd2Var.c0 = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                pd2Var.p0 = tL_chatInviteExported;
                                            } else {
                                                pd2Var.l0(false);
                                            }
                                        }
                                        bd2Var3.presentFragment(pd2Var);
                                        break;
                                    case 18:
                                        pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                                        pd2Var2.u0 = true;
                                        bd2Var3.presentFragment(pd2Var2);
                                        break;
                                    case 19:
                                        long j5 = bd2Var3.A0;
                                        ke2 ke2Var = new ke2(null);
                                        ke2Var.w = new ArrayList();
                                        ke2Var.S = false;
                                        ke2Var.T = false;
                                        ke2Var.I = j5;
                                        TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                                        ke2Var.f = O02;
                                        ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                                        ke2Var.h = bd2Var3.C0;
                                        bd2Var3.presentFragment(ke2Var);
                                        break;
                                    case 20:
                                        gz8 gz8Var = new gz8(bd2Var3.A0);
                                        gz8Var.s = new tc2(bd2Var3, b42);
                                        bd2Var3.presentFragment(gz8Var);
                                        break;
                                    case 21:
                                        bd2Var3.n0();
                                        break;
                                    case 22:
                                        fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                                        fo5Var.c = bd2Var3.Q0;
                                        fo5Var.p0 = bd2Var3;
                                        bd2Var3.presentFragment(fo5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", bd2Var3.A0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                                        gk2 gk2Var3 = new gk2(bundle4);
                                        gk2Var3.J0(bd2Var3.C0);
                                        bd2Var3.presentFragment(gk2Var3);
                                        break;
                                    case 24:
                                        hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                                        hx6Var.u0(chatFull7, chatFull7.exported_invite);
                                        bd2Var3.presentFragment(hx6Var);
                                        break;
                                    default:
                                        if (!xg2.V(bd2Var3.B0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", bd2Var3.A0);
                                            hh2 hh2Var = new hh2(bundle5);
                                            TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                            hh2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (hh2Var.a == null) {
                                                    hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                                }
                                                hh2Var.d = new ArrayList();
                                                x0c x0cVar = chatFull8.available_reactions;
                                                if (x0cVar instanceof y0c) {
                                                    hh2Var.w = (byte) 0;
                                                } else if (x0cVar instanceof z0c) {
                                                    hh2Var.w = (byte) 2;
                                                } else if (x0cVar instanceof a1c) {
                                                    a1c a1cVar = (a1c) x0cVar;
                                                    while (r9 < a1cVar.reactions.size()) {
                                                        if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    hh2Var.w = (byte) 1;
                                                }
                                            }
                                            bd2Var3.presentFragment(hh2Var);
                                            break;
                                        } else {
                                            bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                            break;
                                        }
                                }
                            }
                        });
                    }
                    ymd ymdVar24 = new ymd(context2);
                    bd2Var.e0 = ymdVar24;
                    ymdVar24.o(R.drawable.menu_feature_premium, j0(oo6.L0(2131752408)), false);
                    hrd.Q(bd2Var.e0, fqd.L0(false), drdVar, hrd.M(i11));
                    final byte b19 = 5;
                    bd2Var.e0.setOnClickListener(new View.OnClickListener(bd2Var) { // from class: nc2
                        public final /* synthetic */ bd2 b;

                        {
                            this.b = bd2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b19;
                            mz5 mz5Var = null;
                            byte b42 = 4;
                            bd2 bd2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = dd9.i(9, "chatMode");
                                    i92.putLong("chat_id", bd2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                                    bd2Var3.presentFragment(new qx1(i92));
                                    break;
                                case 1:
                                    xc2 xc2Var = bd2Var3.V0;
                                    long j32 = bd2Var3.G0;
                                    if (!bd2Var3.s.g()) {
                                        TLRPC.User b22 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bd2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bd2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", bd2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    gk2 gk2Var = new gk2(bundle);
                                    gk2Var.J0(bd2Var3.C0);
                                    bd2Var3.presentFragment(gk2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", bd2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    gk2 gk2Var2 = new gk2(bundle2);
                                    gk2Var2.J0(bd2Var3.C0);
                                    bd2Var3.presentFragment(gk2Var2);
                                    break;
                                case 4:
                                    bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                                    break;
                                case 5:
                                    bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                                    break;
                                case 6:
                                    bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                                    break;
                                case 7:
                                    bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", bd2Var3.G0);
                                    bd2Var3.presentFragment(new th1(bundle3));
                                    break;
                                case 9:
                                    bd2Var3.presentFragment(new fc(bd2Var3.G0));
                                    break;
                                case 10:
                                    f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    bd2Var3.v0();
                                    break;
                                case 13:
                                    f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                                    break;
                                case 14:
                                    bd2Var3.q0();
                                    break;
                                case 15:
                                    bd2 bd2Var4 = this.b;
                                    dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (an.L1(bd2Var3)) {
                                        vp6 vp6Var = new vp6(4);
                                        vp6Var.p0 = -bd2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                        if (chatFull5 != null) {
                                            t0c t0cVar = chatFull5.location;
                                            if (t0cVar instanceof u0c) {
                                                vp6Var.L0 = (u0c) t0cVar;
                                            }
                                        }
                                        vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                        bd2Var3.presentFragment(vp6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = bd2Var3.A0;
                                    ymd ymdVar72 = bd2Var3.L;
                                    pd2 pd2Var = new pd2(j42, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                                    pd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            pd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            pd2Var.l0(false);
                                        }
                                    }
                                    bd2Var3.presentFragment(pd2Var);
                                    break;
                                case 18:
                                    pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                                    pd2Var2.u0 = true;
                                    bd2Var3.presentFragment(pd2Var2);
                                    break;
                                case 19:
                                    long j5 = bd2Var3.A0;
                                    ke2 ke2Var = new ke2(null);
                                    ke2Var.w = new ArrayList();
                                    ke2Var.S = false;
                                    ke2Var.T = false;
                                    ke2Var.I = j5;
                                    TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                                    ke2Var.f = O02;
                                    ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                                    ke2Var.h = bd2Var3.C0;
                                    bd2Var3.presentFragment(ke2Var);
                                    break;
                                case 20:
                                    gz8 gz8Var = new gz8(bd2Var3.A0);
                                    gz8Var.s = new tc2(bd2Var3, b42);
                                    bd2Var3.presentFragment(gz8Var);
                                    break;
                                case 21:
                                    bd2Var3.n0();
                                    break;
                                case 22:
                                    fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                                    fo5Var.c = bd2Var3.Q0;
                                    fo5Var.p0 = bd2Var3;
                                    bd2Var3.presentFragment(fo5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", bd2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                                    gk2 gk2Var3 = new gk2(bundle4);
                                    gk2Var3.J0(bd2Var3.C0);
                                    bd2Var3.presentFragment(gk2Var3);
                                    break;
                                case 24:
                                    hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                                    hx6Var.u0(chatFull7, chatFull7.exported_invite);
                                    bd2Var3.presentFragment(hx6Var);
                                    break;
                                default:
                                    if (!xg2.V(bd2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", bd2Var3.A0);
                                        hh2 hh2Var = new hh2(bundle5);
                                        TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                        hh2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (hh2Var.a == null) {
                                                hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                            }
                                            hh2Var.d = new ArrayList();
                                            x0c x0cVar = chatFull8.available_reactions;
                                            if (x0cVar instanceof y0c) {
                                                hh2Var.w = (byte) 0;
                                            } else if (x0cVar instanceof z0c) {
                                                hh2Var.w = (byte) 2;
                                            } else if (x0cVar instanceof a1c) {
                                                a1c a1cVar = (a1c) x0cVar;
                                                while (r9 < a1cVar.reactions.size()) {
                                                    if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                hh2Var.w = (byte) 1;
                                            }
                                        }
                                        bd2Var3.presentFragment(hh2Var);
                                        break;
                                    } else {
                                        bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    bd2Var.e0.setVisibility(8);
                    if (!xg2.T(bd2Var.B0) || bd2Var.B0.gigagroup) {
                        ymd ymdVar25 = new ymd(context2);
                        bd2Var.d0 = ymdVar25;
                        ymdVar25.o(R.drawable.msg_log, oo6.L0(2131751002), false);
                        hrd.Q(bd2Var.d0, fqd.L0(false), drdVar, hrd.M(i11));
                        final byte b20 = 6;
                        bd2Var.d0.setOnClickListener(new View.OnClickListener(bd2Var) { // from class: nc2
                            public final /* synthetic */ bd2 b;

                            {
                                this.b = bd2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b20;
                                mz5 mz5Var = null;
                                byte b42 = 4;
                                bd2 bd2Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle i92 = dd9.i(9, "chatMode");
                                        i92.putLong("chat_id", bd2Var3.A0);
                                        i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                                        bd2Var3.presentFragment(new qx1(i92));
                                        break;
                                    case 1:
                                        xc2 xc2Var = bd2Var3.V0;
                                        long j32 = bd2Var3.G0;
                                        if (!bd2Var3.s.g()) {
                                            TLRPC.User b22 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                            if (b22 == null) {
                                                TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                                TLRPC.ChatPhoto chatPhoto = O0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, bd2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                                    if (chatFull42 != null) {
                                                        TLRPC.Photo photo = chatFull42.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, bd2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", bd2Var3.A0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        gk2 gk2Var = new gk2(bundle);
                                        gk2Var.J0(bd2Var3.C0);
                                        bd2Var3.presentFragment(gk2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", bd2Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        gk2 gk2Var2 = new gk2(bundle2);
                                        gk2Var2.J0(bd2Var3.C0);
                                        bd2Var3.presentFragment(gk2Var2);
                                        break;
                                    case 4:
                                        bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                                        break;
                                    case 5:
                                        bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                                        break;
                                    case 6:
                                        bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                                        break;
                                    case 7:
                                        bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", bd2Var3.G0);
                                        bd2Var3.presentFragment(new th1(bundle3));
                                        break;
                                    case 9:
                                        bd2Var3.presentFragment(new fc(bd2Var3.G0));
                                        break;
                                    case 10:
                                        f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                                        break;
                                    case 11:
                                        f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                                        break;
                                    case 12:
                                        bd2Var3.v0();
                                        break;
                                    case 13:
                                        f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                                        break;
                                    case 14:
                                        bd2Var3.q0();
                                        break;
                                    case 15:
                                        bd2 bd2Var4 = this.b;
                                        dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (an.L1(bd2Var3)) {
                                            vp6 vp6Var = new vp6(4);
                                            vp6Var.p0 = -bd2Var3.A0;
                                            TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                            if (chatFull5 != null) {
                                                t0c t0cVar = chatFull5.location;
                                                if (t0cVar instanceof u0c) {
                                                    vp6Var.L0 = (u0c) t0cVar;
                                                }
                                            }
                                            vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                            bd2Var3.presentFragment(vp6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j42 = bd2Var3.A0;
                                        ymd ymdVar72 = bd2Var3.L;
                                        pd2 pd2Var = new pd2(j42, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                                        TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                                        pd2Var.c0 = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                pd2Var.p0 = tL_chatInviteExported;
                                            } else {
                                                pd2Var.l0(false);
                                            }
                                        }
                                        bd2Var3.presentFragment(pd2Var);
                                        break;
                                    case 18:
                                        pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                                        pd2Var2.u0 = true;
                                        bd2Var3.presentFragment(pd2Var2);
                                        break;
                                    case 19:
                                        long j5 = bd2Var3.A0;
                                        ke2 ke2Var = new ke2(null);
                                        ke2Var.w = new ArrayList();
                                        ke2Var.S = false;
                                        ke2Var.T = false;
                                        ke2Var.I = j5;
                                        TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                                        ke2Var.f = O02;
                                        ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                                        ke2Var.h = bd2Var3.C0;
                                        bd2Var3.presentFragment(ke2Var);
                                        break;
                                    case 20:
                                        gz8 gz8Var = new gz8(bd2Var3.A0);
                                        gz8Var.s = new tc2(bd2Var3, b42);
                                        bd2Var3.presentFragment(gz8Var);
                                        break;
                                    case 21:
                                        bd2Var3.n0();
                                        break;
                                    case 22:
                                        fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                                        fo5Var.c = bd2Var3.Q0;
                                        fo5Var.p0 = bd2Var3;
                                        bd2Var3.presentFragment(fo5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", bd2Var3.A0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                                        gk2 gk2Var3 = new gk2(bundle4);
                                        gk2Var3.J0(bd2Var3.C0);
                                        bd2Var3.presentFragment(gk2Var3);
                                        break;
                                    case 24:
                                        hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                                        hx6Var.u0(chatFull7, chatFull7.exported_invite);
                                        bd2Var3.presentFragment(hx6Var);
                                        break;
                                    default:
                                        if (!xg2.V(bd2Var3.B0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", bd2Var3.A0);
                                            hh2 hh2Var = new hh2(bundle5);
                                            TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                            hh2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (hh2Var.a == null) {
                                                    hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                                }
                                                hh2Var.d = new ArrayList();
                                                x0c x0cVar = chatFull8.available_reactions;
                                                if (x0cVar instanceof y0c) {
                                                    hh2Var.w = (byte) 0;
                                                } else if (x0cVar instanceof z0c) {
                                                    hh2Var.w = (byte) 2;
                                                } else if (x0cVar instanceof a1c) {
                                                    a1c a1cVar = (a1c) x0cVar;
                                                    while (r9 < a1cVar.reactions.size()) {
                                                        if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    hh2Var.w = (byte) 1;
                                                }
                                            }
                                            bd2Var3.presentFragment(hh2Var);
                                            break;
                                        } else {
                                            bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                            break;
                                        }
                                }
                            }
                        });
                    }
                    if (xg2.R(bd2Var.B0)) {
                        ymd ymdVar26 = new ymd(context2);
                        bd2Var.f0 = ymdVar26;
                        ymdVar26.o(R.drawable.msg_stats, oo6.L0(2131744344), true);
                        hrd.Q(bd2Var.f0, fqd.L0(false), drdVar, hrd.M(i11));
                        final byte b21 = 7;
                        bd2Var.f0.setOnClickListener(new View.OnClickListener(bd2Var) { // from class: nc2
                            public final /* synthetic */ bd2 b;

                            {
                                this.b = bd2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b21;
                                mz5 mz5Var = null;
                                byte b42 = 4;
                                bd2 bd2Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle i92 = dd9.i(9, "chatMode");
                                        i92.putLong("chat_id", bd2Var3.A0);
                                        i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                                        bd2Var3.presentFragment(new qx1(i92));
                                        break;
                                    case 1:
                                        xc2 xc2Var = bd2Var3.V0;
                                        long j32 = bd2Var3.G0;
                                        if (!bd2Var3.s.g()) {
                                            TLRPC.User b22 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                            if (b22 == null) {
                                                TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                                TLRPC.ChatPhoto chatPhoto = O0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, bd2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                                    if (chatFull42 != null) {
                                                        TLRPC.Photo photo = chatFull42.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.s0().U1(null, bd2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", bd2Var3.A0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        gk2 gk2Var = new gk2(bundle);
                                        gk2Var.J0(bd2Var3.C0);
                                        bd2Var3.presentFragment(gk2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", bd2Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        gk2 gk2Var2 = new gk2(bundle2);
                                        gk2Var2.J0(bd2Var3.C0);
                                        bd2Var3.presentFragment(gk2Var2);
                                        break;
                                    case 4:
                                        bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                                        break;
                                    case 5:
                                        bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                                        break;
                                    case 6:
                                        bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                                        break;
                                    case 7:
                                        bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", bd2Var3.G0);
                                        bd2Var3.presentFragment(new th1(bundle3));
                                        break;
                                    case 9:
                                        bd2Var3.presentFragment(new fc(bd2Var3.G0));
                                        break;
                                    case 10:
                                        f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                                        break;
                                    case 11:
                                        f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                                        break;
                                    case 12:
                                        bd2Var3.v0();
                                        break;
                                    case 13:
                                        f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                                        break;
                                    case 14:
                                        bd2Var3.q0();
                                        break;
                                    case 15:
                                        bd2 bd2Var4 = this.b;
                                        dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (an.L1(bd2Var3)) {
                                            vp6 vp6Var = new vp6(4);
                                            vp6Var.p0 = -bd2Var3.A0;
                                            TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                            if (chatFull5 != null) {
                                                t0c t0cVar = chatFull5.location;
                                                if (t0cVar instanceof u0c) {
                                                    vp6Var.L0 = (u0c) t0cVar;
                                                }
                                            }
                                            vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                            bd2Var3.presentFragment(vp6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j42 = bd2Var3.A0;
                                        ymd ymdVar72 = bd2Var3.L;
                                        pd2 pd2Var = new pd2(j42, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                                        TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                                        pd2Var.c0 = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                pd2Var.p0 = tL_chatInviteExported;
                                            } else {
                                                pd2Var.l0(false);
                                            }
                                        }
                                        bd2Var3.presentFragment(pd2Var);
                                        break;
                                    case 18:
                                        pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                                        pd2Var2.u0 = true;
                                        bd2Var3.presentFragment(pd2Var2);
                                        break;
                                    case 19:
                                        long j5 = bd2Var3.A0;
                                        ke2 ke2Var = new ke2(null);
                                        ke2Var.w = new ArrayList();
                                        ke2Var.S = false;
                                        ke2Var.T = false;
                                        ke2Var.I = j5;
                                        TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                                        ke2Var.f = O02;
                                        ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                                        ke2Var.h = bd2Var3.C0;
                                        bd2Var3.presentFragment(ke2Var);
                                        break;
                                    case 20:
                                        gz8 gz8Var = new gz8(bd2Var3.A0);
                                        gz8Var.s = new tc2(bd2Var3, b42);
                                        bd2Var3.presentFragment(gz8Var);
                                        break;
                                    case 21:
                                        bd2Var3.n0();
                                        break;
                                    case 22:
                                        fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                                        fo5Var.c = bd2Var3.Q0;
                                        fo5Var.p0 = bd2Var3;
                                        bd2Var3.presentFragment(fo5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", bd2Var3.A0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                                        gk2 gk2Var3 = new gk2(bundle4);
                                        gk2Var3.J0(bd2Var3.C0);
                                        bd2Var3.presentFragment(gk2Var3);
                                        break;
                                    case 24:
                                        hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                                        hx6Var.u0(chatFull7, chatFull7.exported_invite);
                                        bd2Var3.presentFragment(hx6Var);
                                        break;
                                    default:
                                        if (!xg2.V(bd2Var3.B0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", bd2Var3.A0);
                                            hh2 hh2Var = new hh2(bundle5);
                                            TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                            hh2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (hh2Var.a == null) {
                                                    hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                                }
                                                hh2Var.d = new ArrayList();
                                                x0c x0cVar = chatFull8.available_reactions;
                                                if (x0cVar instanceof y0c) {
                                                    hh2Var.w = (byte) 0;
                                                } else if (x0cVar instanceof z0c) {
                                                    hh2Var.w = (byte) 2;
                                                } else if (x0cVar instanceof a1c) {
                                                    a1c a1cVar = (a1c) x0cVar;
                                                    while (r9 < a1cVar.reactions.size()) {
                                                        if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    hh2Var.w = (byte) 1;
                                                }
                                            }
                                            bd2Var3.presentFragment(hh2Var);
                                            break;
                                        } else {
                                            bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                            break;
                                        }
                                }
                            }
                        });
                    }
                    bd2Var.W.addView(bd2Var.T, hyg.o(-1, i2));
                    ymdVar = bd2Var.j0;
                    if (ymdVar != null) {
                        bd2Var.W.addView(ymdVar, hyg.o(-1, i2));
                    }
                    if (!bd2Var.N0 && !bd2Var.B0.gigagroup) {
                        bd2Var.W.addView(bd2Var.c0, hyg.o(-1, i2));
                    }
                    if (!bd2Var.N0) {
                        bd2Var.W.addView(bd2Var.a0, hyg.o(-1, i2));
                    }
                    bd2Var.W.addView(bd2Var.b0, hyg.o(-1, i2));
                    bd2Var.W.addView(bd2Var.Y, hyg.o(-1, i2));
                    ymdVar2 = bd2Var.Z;
                    if (ymdVar2 != null && (chatFull2 = bd2Var.C0) != null && chatFull2.requests_pending > 0) {
                        bd2Var.W.addView(ymdVar2, hyg.o(-1, i2));
                    }
                    if (bd2Var.N0) {
                        bd2Var.W.addView(bd2Var.a0, hyg.o(-1, i2));
                    }
                    if (!bd2Var.N0 || bd2Var.B0.gigagroup) {
                        i6 = -1;
                        bd2Var.W.addView(bd2Var.c0, hyg.o(-1, i2));
                    } else {
                        i6 = -1;
                    }
                    ymdVar3 = bd2Var.f0;
                    if (ymdVar3 != null) {
                        bd2Var.W.addView(ymdVar3, hyg.o(i6, i2));
                    }
                    ymdVar4 = bd2Var.d0;
                    if (ymdVar4 != null) {
                        bd2Var.W.addView(ymdVar4, hyg.o(i6, i2));
                    }
                    ymdVar5 = bd2Var.e0;
                    if (ymdVar5 != null) {
                        bd2Var.W.addView(ymdVar5, hyg.o(i6, i2));
                    }
                    if (bd2Var.e0 != null && bd2Var.getMessagesController().r4.S2.f() && xg2.V(bd2Var.B0)) {
                        bd2Var.e0.setVisibility(0);
                    }
                    ymdVar6 = bd2Var.d0;
                    if (ymdVar6 != null) {
                        ymd ymdVar27 = bd2Var.e0;
                        ymdVar6.setNeedDivider(ymdVar27 != null && ymdVar27.getVisibility() == 0);
                    }
                }
            }
            i5 = 0;
            ymdVar16.setVisibility(i5);
            final byte b132 = 23;
            bd2Var.c0.setOnClickListener(new View.OnClickListener(bd2Var) { // from class: nc2
                public final /* synthetic */ bd2 b;

                {
                    this.b = bd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b132;
                    mz5 mz5Var = null;
                    byte b42 = 4;
                    bd2 bd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = dd9.i(9, "chatMode");
                            i92.putLong("chat_id", bd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                            bd2Var3.presentFragment(new qx1(i92));
                            break;
                        case 1:
                            xc2 xc2Var = bd2Var3.V0;
                            long j32 = bd2Var3.G0;
                            if (!bd2Var3.s.g()) {
                                TLRPC.User b22 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            gk2 gk2Var = new gk2(bundle);
                            gk2Var.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            gk2 gk2Var2 = new gk2(bundle2);
                            gk2Var2.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var2);
                            break;
                        case 4:
                            bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                            break;
                        case 5:
                            bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                            break;
                        case 6:
                            bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                            break;
                        case 7:
                            bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bd2Var3.G0);
                            bd2Var3.presentFragment(new th1(bundle3));
                            break;
                        case 9:
                            bd2Var3.presentFragment(new fc(bd2Var3.G0));
                            break;
                        case 10:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bd2Var3.v0();
                            break;
                        case 13:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                            break;
                        case 14:
                            bd2Var3.q0();
                            break;
                        case 15:
                            bd2 bd2Var4 = this.b;
                            dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(bd2Var3)) {
                                vp6 vp6Var = new vp6(4);
                                vp6Var.p0 = -bd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                if (chatFull5 != null) {
                                    t0c t0cVar = chatFull5.location;
                                    if (t0cVar instanceof u0c) {
                                        vp6Var.L0 = (u0c) t0cVar;
                                    }
                                }
                                vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                bd2Var3.presentFragment(vp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = bd2Var3.A0;
                            ymd ymdVar72 = bd2Var3.L;
                            pd2 pd2Var = new pd2(j42, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                            pd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    pd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    pd2Var.l0(false);
                                }
                            }
                            bd2Var3.presentFragment(pd2Var);
                            break;
                        case 18:
                            pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                            pd2Var2.u0 = true;
                            bd2Var3.presentFragment(pd2Var2);
                            break;
                        case 19:
                            long j5 = bd2Var3.A0;
                            ke2 ke2Var = new ke2(null);
                            ke2Var.w = new ArrayList();
                            ke2Var.S = false;
                            ke2Var.T = false;
                            ke2Var.I = j5;
                            TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                            ke2Var.f = O02;
                            ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                            ke2Var.h = bd2Var3.C0;
                            bd2Var3.presentFragment(ke2Var);
                            break;
                        case 20:
                            gz8 gz8Var = new gz8(bd2Var3.A0);
                            gz8Var.s = new tc2(bd2Var3, b42);
                            bd2Var3.presentFragment(gz8Var);
                            break;
                        case 21:
                            bd2Var3.n0();
                            break;
                        case 22:
                            fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                            fo5Var.c = bd2Var3.Q0;
                            fo5Var.p0 = bd2Var3;
                            bd2Var3.presentFragment(fo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                            gk2 gk2Var3 = new gk2(bundle4);
                            gk2Var3.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var3);
                            break;
                        case 24:
                            hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                            hx6Var.u0(chatFull7, chatFull7.exported_invite);
                            bd2Var3.presentFragment(hx6Var);
                            break;
                        default:
                            if (!xg2.V(bd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bd2Var3.A0);
                                hh2 hh2Var = new hh2(bundle5);
                                TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                hh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (hh2Var.a == null) {
                                        hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                    }
                                    hh2Var.d = new ArrayList();
                                    x0c x0cVar = chatFull8.available_reactions;
                                    if (x0cVar instanceof y0c) {
                                        hh2Var.w = (byte) 0;
                                    } else if (x0cVar instanceof z0c) {
                                        hh2Var.w = (byte) 2;
                                    } else if (x0cVar instanceof a1c) {
                                        a1c a1cVar = (a1c) x0cVar;
                                        while (r9 < a1cVar.reactions.size()) {
                                            if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        hh2Var.w = (byte) 1;
                                    }
                                }
                                bd2Var3.presentFragment(hh2Var);
                                break;
                            } else {
                                bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            ymd ymdVar172 = new ymd(context2);
            bd2Var.a0 = ymdVar172;
            hrd.Q(ymdVar172, fqd.L0(false), drdVar, hrd.M(i11));
            final byte b142 = 24;
            bd2Var.a0.setOnClickListener(new View.OnClickListener(bd2Var) { // from class: nc2
                public final /* synthetic */ bd2 b;

                {
                    this.b = bd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b142;
                    mz5 mz5Var = null;
                    byte b42 = 4;
                    bd2 bd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = dd9.i(9, "chatMode");
                            i92.putLong("chat_id", bd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                            bd2Var3.presentFragment(new qx1(i92));
                            break;
                        case 1:
                            xc2 xc2Var = bd2Var3.V0;
                            long j32 = bd2Var3.G0;
                            if (!bd2Var3.s.g()) {
                                TLRPC.User b22 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            gk2 gk2Var = new gk2(bundle);
                            gk2Var.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            gk2 gk2Var2 = new gk2(bundle2);
                            gk2Var2.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var2);
                            break;
                        case 4:
                            bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                            break;
                        case 5:
                            bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                            break;
                        case 6:
                            bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                            break;
                        case 7:
                            bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bd2Var3.G0);
                            bd2Var3.presentFragment(new th1(bundle3));
                            break;
                        case 9:
                            bd2Var3.presentFragment(new fc(bd2Var3.G0));
                            break;
                        case 10:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bd2Var3.v0();
                            break;
                        case 13:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                            break;
                        case 14:
                            bd2Var3.q0();
                            break;
                        case 15:
                            bd2 bd2Var4 = this.b;
                            dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(bd2Var3)) {
                                vp6 vp6Var = new vp6(4);
                                vp6Var.p0 = -bd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                if (chatFull5 != null) {
                                    t0c t0cVar = chatFull5.location;
                                    if (t0cVar instanceof u0c) {
                                        vp6Var.L0 = (u0c) t0cVar;
                                    }
                                }
                                vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                bd2Var3.presentFragment(vp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = bd2Var3.A0;
                            ymd ymdVar72 = bd2Var3.L;
                            pd2 pd2Var = new pd2(j42, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                            pd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    pd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    pd2Var.l0(false);
                                }
                            }
                            bd2Var3.presentFragment(pd2Var);
                            break;
                        case 18:
                            pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                            pd2Var2.u0 = true;
                            bd2Var3.presentFragment(pd2Var2);
                            break;
                        case 19:
                            long j5 = bd2Var3.A0;
                            ke2 ke2Var = new ke2(null);
                            ke2Var.w = new ArrayList();
                            ke2Var.S = false;
                            ke2Var.T = false;
                            ke2Var.I = j5;
                            TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                            ke2Var.f = O02;
                            ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                            ke2Var.h = bd2Var3.C0;
                            bd2Var3.presentFragment(ke2Var);
                            break;
                        case 20:
                            gz8 gz8Var = new gz8(bd2Var3.A0);
                            gz8Var.s = new tc2(bd2Var3, b42);
                            bd2Var3.presentFragment(gz8Var);
                            break;
                        case 21:
                            bd2Var3.n0();
                            break;
                        case 22:
                            fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                            fo5Var.c = bd2Var3.Q0;
                            fo5Var.p0 = bd2Var3;
                            bd2Var3.presentFragment(fo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                            gk2 gk2Var3 = new gk2(bundle4);
                            gk2Var3.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var3);
                            break;
                        case 24:
                            hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                            hx6Var.u0(chatFull7, chatFull7.exported_invite);
                            bd2Var3.presentFragment(hx6Var);
                            break;
                        default:
                            if (!xg2.V(bd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bd2Var3.A0);
                                hh2 hh2Var = new hh2(bundle5);
                                TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                hh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (hh2Var.a == null) {
                                        hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                    }
                                    hh2Var.d = new ArrayList();
                                    x0c x0cVar = chatFull8.available_reactions;
                                    if (x0cVar instanceof y0c) {
                                        hh2Var.w = (byte) 0;
                                    } else if (x0cVar instanceof z0c) {
                                        hh2Var.w = (byte) 2;
                                    } else if (x0cVar instanceof a1c) {
                                        a1c a1cVar = (a1c) x0cVar;
                                        while (r9 < a1cVar.reactions.size()) {
                                            if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        hh2Var.w = (byte) 1;
                                    }
                                }
                                bd2Var3.presentFragment(hh2Var);
                                break;
                            } else {
                                bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            ymd ymdVar182 = new ymd(context2);
            bd2Var.T = ymdVar182;
            hrd.Q(ymdVar182, fqd.L0(false), drdVar, hrd.M(i11));
            final byte b152 = 25;
            bd2Var.T.setOnClickListener(new View.OnClickListener(bd2Var) { // from class: nc2
                public final /* synthetic */ bd2 b;

                {
                    this.b = bd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b152;
                    mz5 mz5Var = null;
                    byte b42 = 4;
                    bd2 bd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = dd9.i(9, "chatMode");
                            i92.putLong("chat_id", bd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                            bd2Var3.presentFragment(new qx1(i92));
                            break;
                        case 1:
                            xc2 xc2Var = bd2Var3.V0;
                            long j32 = bd2Var3.G0;
                            if (!bd2Var3.s.g()) {
                                TLRPC.User b22 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            gk2 gk2Var = new gk2(bundle);
                            gk2Var.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            gk2 gk2Var2 = new gk2(bundle2);
                            gk2Var2.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var2);
                            break;
                        case 4:
                            bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                            break;
                        case 5:
                            bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                            break;
                        case 6:
                            bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                            break;
                        case 7:
                            bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bd2Var3.G0);
                            bd2Var3.presentFragment(new th1(bundle3));
                            break;
                        case 9:
                            bd2Var3.presentFragment(new fc(bd2Var3.G0));
                            break;
                        case 10:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bd2Var3.v0();
                            break;
                        case 13:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                            break;
                        case 14:
                            bd2Var3.q0();
                            break;
                        case 15:
                            bd2 bd2Var4 = this.b;
                            dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(bd2Var3)) {
                                vp6 vp6Var = new vp6(4);
                                vp6Var.p0 = -bd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                if (chatFull5 != null) {
                                    t0c t0cVar = chatFull5.location;
                                    if (t0cVar instanceof u0c) {
                                        vp6Var.L0 = (u0c) t0cVar;
                                    }
                                }
                                vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                bd2Var3.presentFragment(vp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = bd2Var3.A0;
                            ymd ymdVar72 = bd2Var3.L;
                            pd2 pd2Var = new pd2(j42, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                            pd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    pd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    pd2Var.l0(false);
                                }
                            }
                            bd2Var3.presentFragment(pd2Var);
                            break;
                        case 18:
                            pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                            pd2Var2.u0 = true;
                            bd2Var3.presentFragment(pd2Var2);
                            break;
                        case 19:
                            long j5 = bd2Var3.A0;
                            ke2 ke2Var = new ke2(null);
                            ke2Var.w = new ArrayList();
                            ke2Var.S = false;
                            ke2Var.T = false;
                            ke2Var.I = j5;
                            TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                            ke2Var.f = O02;
                            ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                            ke2Var.h = bd2Var3.C0;
                            bd2Var3.presentFragment(ke2Var);
                            break;
                        case 20:
                            gz8 gz8Var = new gz8(bd2Var3.A0);
                            gz8Var.s = new tc2(bd2Var3, b42);
                            bd2Var3.presentFragment(gz8Var);
                            break;
                        case 21:
                            bd2Var3.n0();
                            break;
                        case 22:
                            fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                            fo5Var.c = bd2Var3.Q0;
                            fo5Var.p0 = bd2Var3;
                            bd2Var3.presentFragment(fo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                            gk2 gk2Var3 = new gk2(bundle4);
                            gk2Var3.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var3);
                            break;
                        case 24:
                            hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                            hx6Var.u0(chatFull7, chatFull7.exported_invite);
                            bd2Var3.presentFragment(hx6Var);
                            break;
                        default:
                            if (!xg2.V(bd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bd2Var3.A0);
                                hh2 hh2Var = new hh2(bundle5);
                                TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                hh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (hh2Var.a == null) {
                                        hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                    }
                                    hh2Var.d = new ArrayList();
                                    x0c x0cVar = chatFull8.available_reactions;
                                    if (x0cVar instanceof y0c) {
                                        hh2Var.w = (byte) 0;
                                    } else if (x0cVar instanceof z0c) {
                                        hh2Var.w = (byte) 2;
                                    } else if (x0cVar instanceof a1c) {
                                        a1c a1cVar = (a1c) x0cVar;
                                        while (r9 < a1cVar.reactions.size()) {
                                            if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        hh2Var.w = (byte) 1;
                                    }
                                }
                                bd2Var3.presentFragment(hh2Var);
                                break;
                            } else {
                                bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            if (xg2.y(28, bd2Var.B0)) {
            }
            ymd ymdVar212 = new ymd(context2);
            bd2Var.b0 = ymdVar212;
            hrd.Q(ymdVar212, fqd.L0(z3), drdVar, hrd.M(i11));
            final byte b162 = 2;
            bd2Var.b0.setOnClickListener(new View.OnClickListener(bd2Var) { // from class: nc2
                public final /* synthetic */ bd2 b;

                {
                    this.b = bd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b162;
                    mz5 mz5Var = null;
                    byte b42 = 4;
                    bd2 bd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = dd9.i(9, "chatMode");
                            i92.putLong("chat_id", bd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                            bd2Var3.presentFragment(new qx1(i92));
                            break;
                        case 1:
                            xc2 xc2Var = bd2Var3.V0;
                            long j32 = bd2Var3.G0;
                            if (!bd2Var3.s.g()) {
                                TLRPC.User b22 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            gk2 gk2Var = new gk2(bundle);
                            gk2Var.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            gk2 gk2Var2 = new gk2(bundle2);
                            gk2Var2.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var2);
                            break;
                        case 4:
                            bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                            break;
                        case 5:
                            bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                            break;
                        case 6:
                            bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                            break;
                        case 7:
                            bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bd2Var3.G0);
                            bd2Var3.presentFragment(new th1(bundle3));
                            break;
                        case 9:
                            bd2Var3.presentFragment(new fc(bd2Var3.G0));
                            break;
                        case 10:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bd2Var3.v0();
                            break;
                        case 13:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                            break;
                        case 14:
                            bd2Var3.q0();
                            break;
                        case 15:
                            bd2 bd2Var4 = this.b;
                            dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(bd2Var3)) {
                                vp6 vp6Var = new vp6(4);
                                vp6Var.p0 = -bd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                if (chatFull5 != null) {
                                    t0c t0cVar = chatFull5.location;
                                    if (t0cVar instanceof u0c) {
                                        vp6Var.L0 = (u0c) t0cVar;
                                    }
                                }
                                vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                bd2Var3.presentFragment(vp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = bd2Var3.A0;
                            ymd ymdVar72 = bd2Var3.L;
                            pd2 pd2Var = new pd2(j42, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                            pd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    pd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    pd2Var.l0(false);
                                }
                            }
                            bd2Var3.presentFragment(pd2Var);
                            break;
                        case 18:
                            pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                            pd2Var2.u0 = true;
                            bd2Var3.presentFragment(pd2Var2);
                            break;
                        case 19:
                            long j5 = bd2Var3.A0;
                            ke2 ke2Var = new ke2(null);
                            ke2Var.w = new ArrayList();
                            ke2Var.S = false;
                            ke2Var.T = false;
                            ke2Var.I = j5;
                            TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                            ke2Var.f = O02;
                            ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                            ke2Var.h = bd2Var3.C0;
                            bd2Var3.presentFragment(ke2Var);
                            break;
                        case 20:
                            gz8 gz8Var = new gz8(bd2Var3.A0);
                            gz8Var.s = new tc2(bd2Var3, b42);
                            bd2Var3.presentFragment(gz8Var);
                            break;
                        case 21:
                            bd2Var3.n0();
                            break;
                        case 22:
                            fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                            fo5Var.c = bd2Var3.Q0;
                            fo5Var.p0 = bd2Var3;
                            bd2Var3.presentFragment(fo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                            gk2 gk2Var3 = new gk2(bundle4);
                            gk2Var3.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var3);
                            break;
                        case 24:
                            hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                            hx6Var.u0(chatFull7, chatFull7.exported_invite);
                            bd2Var3.presentFragment(hx6Var);
                            break;
                        default:
                            if (!xg2.V(bd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bd2Var3.A0);
                                hh2 hh2Var = new hh2(bundle5);
                                TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                hh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (hh2Var.a == null) {
                                        hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                    }
                                    hh2Var.d = new ArrayList();
                                    x0c x0cVar = chatFull8.available_reactions;
                                    if (x0cVar instanceof y0c) {
                                        hh2Var.w = (byte) 0;
                                    } else if (x0cVar instanceof z0c) {
                                        hh2Var.w = (byte) 2;
                                    } else if (x0cVar instanceof a1c) {
                                        a1c a1cVar = (a1c) x0cVar;
                                        while (r9 < a1cVar.reactions.size()) {
                                            if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        hh2Var.w = (byte) 1;
                                    }
                                }
                                bd2Var3.presentFragment(hh2Var);
                                break;
                            } else {
                                bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            ymd ymdVar222 = new ymd(context2);
            bd2Var.Y = ymdVar222;
            hrd.Q(ymdVar222, fqd.L0(z3), drdVar, hrd.M(i11));
            final byte b172 = 3;
            bd2Var.Y.setOnClickListener(new View.OnClickListener(bd2Var) { // from class: nc2
                public final /* synthetic */ bd2 b;

                {
                    this.b = bd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b172;
                    mz5 mz5Var = null;
                    byte b42 = 4;
                    bd2 bd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = dd9.i(9, "chatMode");
                            i92.putLong("chat_id", bd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                            bd2Var3.presentFragment(new qx1(i92));
                            break;
                        case 1:
                            xc2 xc2Var = bd2Var3.V0;
                            long j32 = bd2Var3.G0;
                            if (!bd2Var3.s.g()) {
                                TLRPC.User b22 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            gk2 gk2Var = new gk2(bundle);
                            gk2Var.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            gk2 gk2Var2 = new gk2(bundle2);
                            gk2Var2.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var2);
                            break;
                        case 4:
                            bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                            break;
                        case 5:
                            bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                            break;
                        case 6:
                            bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                            break;
                        case 7:
                            bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bd2Var3.G0);
                            bd2Var3.presentFragment(new th1(bundle3));
                            break;
                        case 9:
                            bd2Var3.presentFragment(new fc(bd2Var3.G0));
                            break;
                        case 10:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bd2Var3.v0();
                            break;
                        case 13:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                            break;
                        case 14:
                            bd2Var3.q0();
                            break;
                        case 15:
                            bd2 bd2Var4 = this.b;
                            dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(bd2Var3)) {
                                vp6 vp6Var = new vp6(4);
                                vp6Var.p0 = -bd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                if (chatFull5 != null) {
                                    t0c t0cVar = chatFull5.location;
                                    if (t0cVar instanceof u0c) {
                                        vp6Var.L0 = (u0c) t0cVar;
                                    }
                                }
                                vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                bd2Var3.presentFragment(vp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = bd2Var3.A0;
                            ymd ymdVar72 = bd2Var3.L;
                            pd2 pd2Var = new pd2(j42, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                            pd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    pd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    pd2Var.l0(false);
                                }
                            }
                            bd2Var3.presentFragment(pd2Var);
                            break;
                        case 18:
                            pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                            pd2Var2.u0 = true;
                            bd2Var3.presentFragment(pd2Var2);
                            break;
                        case 19:
                            long j5 = bd2Var3.A0;
                            ke2 ke2Var = new ke2(null);
                            ke2Var.w = new ArrayList();
                            ke2Var.S = false;
                            ke2Var.T = false;
                            ke2Var.I = j5;
                            TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                            ke2Var.f = O02;
                            ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                            ke2Var.h = bd2Var3.C0;
                            bd2Var3.presentFragment(ke2Var);
                            break;
                        case 20:
                            gz8 gz8Var = new gz8(bd2Var3.A0);
                            gz8Var.s = new tc2(bd2Var3, b42);
                            bd2Var3.presentFragment(gz8Var);
                            break;
                        case 21:
                            bd2Var3.n0();
                            break;
                        case 22:
                            fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                            fo5Var.c = bd2Var3.Q0;
                            fo5Var.p0 = bd2Var3;
                            bd2Var3.presentFragment(fo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                            gk2 gk2Var3 = new gk2(bundle4);
                            gk2Var3.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var3);
                            break;
                        case 24:
                            hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                            hx6Var.u0(chatFull7, chatFull7.exported_invite);
                            bd2Var3.presentFragment(hx6Var);
                            break;
                        default:
                            if (!xg2.V(bd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bd2Var3.A0);
                                hh2 hh2Var = new hh2(bundle5);
                                TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                hh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (hh2Var.a == null) {
                                        hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                    }
                                    hh2Var.d = new ArrayList();
                                    x0c x0cVar = chatFull8.available_reactions;
                                    if (x0cVar instanceof y0c) {
                                        hh2Var.w = (byte) 0;
                                    } else if (x0cVar instanceof z0c) {
                                        hh2Var.w = (byte) 2;
                                    } else if (x0cVar instanceof a1c) {
                                        a1c a1cVar = (a1c) x0cVar;
                                        while (r9 < a1cVar.reactions.size()) {
                                            if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        hh2Var.w = (byte) 1;
                                    }
                                }
                                bd2Var3.presentFragment(hh2Var);
                                break;
                            } else {
                                bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            if (!xg2.V(bd2Var.B0)) {
            }
            ymd ymdVar242 = new ymd(context2);
            bd2Var.e0 = ymdVar242;
            ymdVar242.o(R.drawable.menu_feature_premium, j0(oo6.L0(2131752408)), false);
            hrd.Q(bd2Var.e0, fqd.L0(false), drdVar, hrd.M(i11));
            final byte b192 = 5;
            bd2Var.e0.setOnClickListener(new View.OnClickListener(bd2Var) { // from class: nc2
                public final /* synthetic */ bd2 b;

                {
                    this.b = bd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b192;
                    mz5 mz5Var = null;
                    byte b42 = 4;
                    bd2 bd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = dd9.i(9, "chatMode");
                            i92.putLong("chat_id", bd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                            bd2Var3.presentFragment(new qx1(i92));
                            break;
                        case 1:
                            xc2 xc2Var = bd2Var3.V0;
                            long j32 = bd2Var3.G0;
                            if (!bd2Var3.s.g()) {
                                TLRPC.User b22 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            gk2 gk2Var = new gk2(bundle);
                            gk2Var.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            gk2 gk2Var2 = new gk2(bundle2);
                            gk2Var2.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var2);
                            break;
                        case 4:
                            bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                            break;
                        case 5:
                            bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                            break;
                        case 6:
                            bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                            break;
                        case 7:
                            bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bd2Var3.G0);
                            bd2Var3.presentFragment(new th1(bundle3));
                            break;
                        case 9:
                            bd2Var3.presentFragment(new fc(bd2Var3.G0));
                            break;
                        case 10:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bd2Var3.v0();
                            break;
                        case 13:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                            break;
                        case 14:
                            bd2Var3.q0();
                            break;
                        case 15:
                            bd2 bd2Var4 = this.b;
                            dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(bd2Var3)) {
                                vp6 vp6Var = new vp6(4);
                                vp6Var.p0 = -bd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                if (chatFull5 != null) {
                                    t0c t0cVar = chatFull5.location;
                                    if (t0cVar instanceof u0c) {
                                        vp6Var.L0 = (u0c) t0cVar;
                                    }
                                }
                                vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                bd2Var3.presentFragment(vp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = bd2Var3.A0;
                            ymd ymdVar72 = bd2Var3.L;
                            pd2 pd2Var = new pd2(j42, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                            pd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    pd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    pd2Var.l0(false);
                                }
                            }
                            bd2Var3.presentFragment(pd2Var);
                            break;
                        case 18:
                            pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                            pd2Var2.u0 = true;
                            bd2Var3.presentFragment(pd2Var2);
                            break;
                        case 19:
                            long j5 = bd2Var3.A0;
                            ke2 ke2Var = new ke2(null);
                            ke2Var.w = new ArrayList();
                            ke2Var.S = false;
                            ke2Var.T = false;
                            ke2Var.I = j5;
                            TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                            ke2Var.f = O02;
                            ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                            ke2Var.h = bd2Var3.C0;
                            bd2Var3.presentFragment(ke2Var);
                            break;
                        case 20:
                            gz8 gz8Var = new gz8(bd2Var3.A0);
                            gz8Var.s = new tc2(bd2Var3, b42);
                            bd2Var3.presentFragment(gz8Var);
                            break;
                        case 21:
                            bd2Var3.n0();
                            break;
                        case 22:
                            fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                            fo5Var.c = bd2Var3.Q0;
                            fo5Var.p0 = bd2Var3;
                            bd2Var3.presentFragment(fo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                            gk2 gk2Var3 = new gk2(bundle4);
                            gk2Var3.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var3);
                            break;
                        case 24:
                            hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                            hx6Var.u0(chatFull7, chatFull7.exported_invite);
                            bd2Var3.presentFragment(hx6Var);
                            break;
                        default:
                            if (!xg2.V(bd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bd2Var3.A0);
                                hh2 hh2Var = new hh2(bundle5);
                                TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                hh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (hh2Var.a == null) {
                                        hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                    }
                                    hh2Var.d = new ArrayList();
                                    x0c x0cVar = chatFull8.available_reactions;
                                    if (x0cVar instanceof y0c) {
                                        hh2Var.w = (byte) 0;
                                    } else if (x0cVar instanceof z0c) {
                                        hh2Var.w = (byte) 2;
                                    } else if (x0cVar instanceof a1c) {
                                        a1c a1cVar = (a1c) x0cVar;
                                        while (r9 < a1cVar.reactions.size()) {
                                            if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        hh2Var.w = (byte) 1;
                                    }
                                }
                                bd2Var3.presentFragment(hh2Var);
                                break;
                            } else {
                                bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            bd2Var.e0.setVisibility(8);
            if (!xg2.T(bd2Var.B0)) {
            }
            ymd ymdVar252 = new ymd(context2);
            bd2Var.d0 = ymdVar252;
            ymdVar252.o(R.drawable.msg_log, oo6.L0(2131751002), false);
            hrd.Q(bd2Var.d0, fqd.L0(false), drdVar, hrd.M(i11));
            final byte b202 = 6;
            bd2Var.d0.setOnClickListener(new View.OnClickListener(bd2Var) { // from class: nc2
                public final /* synthetic */ bd2 b;

                {
                    this.b = bd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b202;
                    mz5 mz5Var = null;
                    byte b42 = 4;
                    bd2 bd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = dd9.i(9, "chatMode");
                            i92.putLong("chat_id", bd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                            bd2Var3.presentFragment(new qx1(i92));
                            break;
                        case 1:
                            xc2 xc2Var = bd2Var3.V0;
                            long j32 = bd2Var3.G0;
                            if (!bd2Var3.s.g()) {
                                TLRPC.User b22 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            gk2 gk2Var = new gk2(bundle);
                            gk2Var.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            gk2 gk2Var2 = new gk2(bundle2);
                            gk2Var2.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var2);
                            break;
                        case 4:
                            bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                            break;
                        case 5:
                            bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                            break;
                        case 6:
                            bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                            break;
                        case 7:
                            bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bd2Var3.G0);
                            bd2Var3.presentFragment(new th1(bundle3));
                            break;
                        case 9:
                            bd2Var3.presentFragment(new fc(bd2Var3.G0));
                            break;
                        case 10:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bd2Var3.v0();
                            break;
                        case 13:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                            break;
                        case 14:
                            bd2Var3.q0();
                            break;
                        case 15:
                            bd2 bd2Var4 = this.b;
                            dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(bd2Var3)) {
                                vp6 vp6Var = new vp6(4);
                                vp6Var.p0 = -bd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                if (chatFull5 != null) {
                                    t0c t0cVar = chatFull5.location;
                                    if (t0cVar instanceof u0c) {
                                        vp6Var.L0 = (u0c) t0cVar;
                                    }
                                }
                                vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                bd2Var3.presentFragment(vp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = bd2Var3.A0;
                            ymd ymdVar72 = bd2Var3.L;
                            pd2 pd2Var = new pd2(j42, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                            pd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    pd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    pd2Var.l0(false);
                                }
                            }
                            bd2Var3.presentFragment(pd2Var);
                            break;
                        case 18:
                            pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                            pd2Var2.u0 = true;
                            bd2Var3.presentFragment(pd2Var2);
                            break;
                        case 19:
                            long j5 = bd2Var3.A0;
                            ke2 ke2Var = new ke2(null);
                            ke2Var.w = new ArrayList();
                            ke2Var.S = false;
                            ke2Var.T = false;
                            ke2Var.I = j5;
                            TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                            ke2Var.f = O02;
                            ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                            ke2Var.h = bd2Var3.C0;
                            bd2Var3.presentFragment(ke2Var);
                            break;
                        case 20:
                            gz8 gz8Var = new gz8(bd2Var3.A0);
                            gz8Var.s = new tc2(bd2Var3, b42);
                            bd2Var3.presentFragment(gz8Var);
                            break;
                        case 21:
                            bd2Var3.n0();
                            break;
                        case 22:
                            fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                            fo5Var.c = bd2Var3.Q0;
                            fo5Var.p0 = bd2Var3;
                            bd2Var3.presentFragment(fo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                            gk2 gk2Var3 = new gk2(bundle4);
                            gk2Var3.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var3);
                            break;
                        case 24:
                            hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                            hx6Var.u0(chatFull7, chatFull7.exported_invite);
                            bd2Var3.presentFragment(hx6Var);
                            break;
                        default:
                            if (!xg2.V(bd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bd2Var3.A0);
                                hh2 hh2Var = new hh2(bundle5);
                                TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                hh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (hh2Var.a == null) {
                                        hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                    }
                                    hh2Var.d = new ArrayList();
                                    x0c x0cVar = chatFull8.available_reactions;
                                    if (x0cVar instanceof y0c) {
                                        hh2Var.w = (byte) 0;
                                    } else if (x0cVar instanceof z0c) {
                                        hh2Var.w = (byte) 2;
                                    } else if (x0cVar instanceof a1c) {
                                        a1c a1cVar = (a1c) x0cVar;
                                        while (r9 < a1cVar.reactions.size()) {
                                            if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        hh2Var.w = (byte) 1;
                                    }
                                }
                                bd2Var3.presentFragment(hh2Var);
                                break;
                            } else {
                                bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            if (xg2.R(bd2Var.B0)) {
            }
            bd2Var.W.addView(bd2Var.T, hyg.o(-1, i2));
            ymdVar = bd2Var.j0;
            if (ymdVar != null) {
            }
            if (!bd2Var.N0) {
                bd2Var.W.addView(bd2Var.c0, hyg.o(-1, i2));
            }
            if (!bd2Var.N0) {
            }
            bd2Var.W.addView(bd2Var.b0, hyg.o(-1, i2));
            bd2Var.W.addView(bd2Var.Y, hyg.o(-1, i2));
            ymdVar2 = bd2Var.Z;
            if (ymdVar2 != null) {
                bd2Var.W.addView(ymdVar2, hyg.o(-1, i2));
            }
            if (bd2Var.N0) {
            }
            if (bd2Var.N0) {
            }
            i6 = -1;
            bd2Var.W.addView(bd2Var.c0, hyg.o(-1, i2));
            ymdVar3 = bd2Var.f0;
            if (ymdVar3 != null) {
            }
            ymdVar4 = bd2Var.d0;
            if (ymdVar4 != null) {
            }
            ymdVar5 = bd2Var.e0;
            if (ymdVar5 != null) {
            }
            if (bd2Var.e0 != null) {
                bd2Var.e0.setVisibility(0);
            }
            ymdVar6 = bd2Var.d0;
            if (ymdVar6 != null) {
            }
        }
        if (bd2Var.H0 != null) {
            ymd ymdVar28 = new ymd(context2);
            bd2Var.p0 = ymdVar28;
            f3a L02 = fqd.L0(false);
            int i12 = fqd.c6;
            hrd.Q(ymdVar28, L02, drdVar, hrd.M(i12));
            bd2Var.p0.setPrioritizeTitleOverValue(true);
            bd2Var.W.addView(bd2Var.p0, hyg.o(-1, i2));
            final byte b22 = 8;
            bd2Var.p0.setOnClickListener(new View.OnClickListener(bd2Var) { // from class: nc2
                public final /* synthetic */ bd2 b;

                {
                    this.b = bd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b22;
                    mz5 mz5Var = null;
                    byte b42 = 4;
                    bd2 bd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = dd9.i(9, "chatMode");
                            i92.putLong("chat_id", bd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                            bd2Var3.presentFragment(new qx1(i92));
                            break;
                        case 1:
                            xc2 xc2Var = bd2Var3.V0;
                            long j32 = bd2Var3.G0;
                            if (!bd2Var3.s.g()) {
                                TLRPC.User b222 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            gk2 gk2Var = new gk2(bundle);
                            gk2Var.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            gk2 gk2Var2 = new gk2(bundle2);
                            gk2Var2.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var2);
                            break;
                        case 4:
                            bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                            break;
                        case 5:
                            bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                            break;
                        case 6:
                            bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                            break;
                        case 7:
                            bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bd2Var3.G0);
                            bd2Var3.presentFragment(new th1(bundle3));
                            break;
                        case 9:
                            bd2Var3.presentFragment(new fc(bd2Var3.G0));
                            break;
                        case 10:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bd2Var3.v0();
                            break;
                        case 13:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                            break;
                        case 14:
                            bd2Var3.q0();
                            break;
                        case 15:
                            bd2 bd2Var4 = this.b;
                            dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(bd2Var3)) {
                                vp6 vp6Var = new vp6(4);
                                vp6Var.p0 = -bd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                if (chatFull5 != null) {
                                    t0c t0cVar = chatFull5.location;
                                    if (t0cVar instanceof u0c) {
                                        vp6Var.L0 = (u0c) t0cVar;
                                    }
                                }
                                vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                bd2Var3.presentFragment(vp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = bd2Var3.A0;
                            ymd ymdVar72 = bd2Var3.L;
                            pd2 pd2Var = new pd2(j42, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                            pd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    pd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    pd2Var.l0(false);
                                }
                            }
                            bd2Var3.presentFragment(pd2Var);
                            break;
                        case 18:
                            pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                            pd2Var2.u0 = true;
                            bd2Var3.presentFragment(pd2Var2);
                            break;
                        case 19:
                            long j5 = bd2Var3.A0;
                            ke2 ke2Var = new ke2(null);
                            ke2Var.w = new ArrayList();
                            ke2Var.S = false;
                            ke2Var.T = false;
                            ke2Var.I = j5;
                            TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                            ke2Var.f = O02;
                            ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                            ke2Var.h = bd2Var3.C0;
                            bd2Var3.presentFragment(ke2Var);
                            break;
                        case 20:
                            gz8 gz8Var = new gz8(bd2Var3.A0);
                            gz8Var.s = new tc2(bd2Var3, b42);
                            bd2Var3.presentFragment(gz8Var);
                            break;
                        case 21:
                            bd2Var3.n0();
                            break;
                        case 22:
                            fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                            fo5Var.c = bd2Var3.Q0;
                            fo5Var.p0 = bd2Var3;
                            bd2Var3.presentFragment(fo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                            gk2 gk2Var3 = new gk2(bundle4);
                            gk2Var3.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var3);
                            break;
                        case 24:
                            hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                            hx6Var.u0(chatFull7, chatFull7.exported_invite);
                            bd2Var3.presentFragment(hx6Var);
                            break;
                        default:
                            if (!xg2.V(bd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bd2Var3.A0);
                                hh2 hh2Var = new hh2(bundle5);
                                TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                hh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (hh2Var.a == null) {
                                        hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                    }
                                    hh2Var.d = new ArrayList();
                                    x0c x0cVar = chatFull8.available_reactions;
                                    if (x0cVar instanceof y0c) {
                                        hh2Var.w = (byte) 0;
                                    } else if (x0cVar instanceof z0c) {
                                        hh2Var.w = (byte) 2;
                                    } else if (x0cVar instanceof a1c) {
                                        a1c a1cVar = (a1c) x0cVar;
                                        while (r9 < a1cVar.reactions.size()) {
                                            if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        hh2Var.w = (byte) 1;
                                    }
                                }
                                bd2Var3.presentFragment(hh2Var);
                                break;
                            } else {
                                bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            bd2Var.E0();
            ymd ymdVar29 = new ymd(context2);
            bd2Var.s0 = ymdVar29;
            hrd.Q(ymdVar29, fqd.L0(false), drdVar, hrd.M(i12));
            bd2Var.s0.s(j0(oo6.L0(2131754331)), "", R.drawable.msg_shareout, true);
            bd2Var.W.addView(bd2Var.s0, hyg.o(-1, i2));
            final byte b23 = 9;
            bd2Var.s0.setOnClickListener(new View.OnClickListener(bd2Var) { // from class: nc2
                public final /* synthetic */ bd2 b;

                {
                    this.b = bd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b23;
                    mz5 mz5Var = null;
                    byte b42 = 4;
                    bd2 bd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = dd9.i(9, "chatMode");
                            i92.putLong("chat_id", bd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                            bd2Var3.presentFragment(new qx1(i92));
                            break;
                        case 1:
                            xc2 xc2Var = bd2Var3.V0;
                            long j32 = bd2Var3.G0;
                            if (!bd2Var3.s.g()) {
                                TLRPC.User b222 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            gk2 gk2Var = new gk2(bundle);
                            gk2Var.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            gk2 gk2Var2 = new gk2(bundle2);
                            gk2Var2.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var2);
                            break;
                        case 4:
                            bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                            break;
                        case 5:
                            bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                            break;
                        case 6:
                            bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                            break;
                        case 7:
                            bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bd2Var3.G0);
                            bd2Var3.presentFragment(new th1(bundle3));
                            break;
                        case 9:
                            bd2Var3.presentFragment(new fc(bd2Var3.G0));
                            break;
                        case 10:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bd2Var3.v0();
                            break;
                        case 13:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                            break;
                        case 14:
                            bd2Var3.q0();
                            break;
                        case 15:
                            bd2 bd2Var4 = this.b;
                            dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(bd2Var3)) {
                                vp6 vp6Var = new vp6(4);
                                vp6Var.p0 = -bd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                if (chatFull5 != null) {
                                    t0c t0cVar = chatFull5.location;
                                    if (t0cVar instanceof u0c) {
                                        vp6Var.L0 = (u0c) t0cVar;
                                    }
                                }
                                vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                bd2Var3.presentFragment(vp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = bd2Var3.A0;
                            ymd ymdVar72 = bd2Var3.L;
                            pd2 pd2Var = new pd2(j42, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                            pd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    pd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    pd2Var.l0(false);
                                }
                            }
                            bd2Var3.presentFragment(pd2Var);
                            break;
                        case 18:
                            pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                            pd2Var2.u0 = true;
                            bd2Var3.presentFragment(pd2Var2);
                            break;
                        case 19:
                            long j5 = bd2Var3.A0;
                            ke2 ke2Var = new ke2(null);
                            ke2Var.w = new ArrayList();
                            ke2Var.S = false;
                            ke2Var.T = false;
                            ke2Var.I = j5;
                            TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                            ke2Var.f = O02;
                            ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                            ke2Var.h = bd2Var3.C0;
                            bd2Var3.presentFragment(ke2Var);
                            break;
                        case 20:
                            gz8 gz8Var = new gz8(bd2Var3.A0);
                            gz8Var.s = new tc2(bd2Var3, b42);
                            bd2Var3.presentFragment(gz8Var);
                            break;
                        case 21:
                            bd2Var3.n0();
                            break;
                        case 22:
                            fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                            fo5Var.c = bd2Var3.Q0;
                            fo5Var.p0 = bd2Var3;
                            bd2Var3.presentFragment(fo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                            gk2 gk2Var3 = new gk2(bundle4);
                            gk2Var3.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var3);
                            break;
                        case 24:
                            hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                            hx6Var.u0(chatFull7, chatFull7.exported_invite);
                            bd2Var3.presentFragment(hx6Var);
                            break;
                        default:
                            if (!xg2.V(bd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bd2Var3.A0);
                                hh2 hh2Var = new hh2(bundle5);
                                TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                hh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (hh2Var.a == null) {
                                        hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                    }
                                    hh2Var.d = new ArrayList();
                                    x0c x0cVar = chatFull8.available_reactions;
                                    if (x0cVar instanceof y0c) {
                                        hh2Var.w = (byte) 0;
                                    } else if (x0cVar instanceof z0c) {
                                        hh2Var.w = (byte) 2;
                                    } else if (x0cVar instanceof a1c) {
                                        a1c a1cVar = (a1c) x0cVar;
                                        while (r9 < a1cVar.reactions.size()) {
                                            if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        hh2Var.w = (byte) 1;
                                    }
                                }
                                bd2Var3.presentFragment(hh2Var);
                                break;
                            } else {
                                bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            bd2Var.s0.h(45, bd2Var.I0 == null, false);
            TLRPC.UserFull userFull = bd2Var.I0;
            if (userFull != null) {
                ymd ymdVar30 = bd2Var.s0;
                if (userFull.starref_program == null) {
                    format = oo6.L0(2131754330);
                    z2 = false;
                } else {
                    z2 = false;
                    format = String.format(Locale.US, "%.1f%%", Float.valueOf(r0.commission_permille / 10.0f));
                }
                ymdVar30.w(format, z2);
            }
            if (!bd2Var.getMessagesController().r4.R2.f()) {
                bd2Var.s0.setVisibility(8);
            }
            ymd ymdVar31 = new ymd(context2);
            bd2Var.t0 = ymdVar31;
            hrd.Q(ymdVar31, fqd.L0(false), drdVar, hrd.M(i12));
            bd2Var.t0.o(R.drawable.msg_log, oo6.L0(2131753047), true);
            bd2Var.W.addView(bd2Var.t0, hyg.o(-1, i2));
            final byte b24 = 10;
            bd2Var.t0.setOnClickListener(new View.OnClickListener(bd2Var) { // from class: nc2
                public final /* synthetic */ bd2 b;

                {
                    this.b = bd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b24;
                    mz5 mz5Var = null;
                    byte b42 = 4;
                    bd2 bd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = dd9.i(9, "chatMode");
                            i92.putLong("chat_id", bd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                            bd2Var3.presentFragment(new qx1(i92));
                            break;
                        case 1:
                            xc2 xc2Var = bd2Var3.V0;
                            long j32 = bd2Var3.G0;
                            if (!bd2Var3.s.g()) {
                                TLRPC.User b222 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            gk2 gk2Var = new gk2(bundle);
                            gk2Var.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            gk2 gk2Var2 = new gk2(bundle2);
                            gk2Var2.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var2);
                            break;
                        case 4:
                            bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                            break;
                        case 5:
                            bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                            break;
                        case 6:
                            bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                            break;
                        case 7:
                            bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bd2Var3.G0);
                            bd2Var3.presentFragment(new th1(bundle3));
                            break;
                        case 9:
                            bd2Var3.presentFragment(new fc(bd2Var3.G0));
                            break;
                        case 10:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bd2Var3.v0();
                            break;
                        case 13:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                            break;
                        case 14:
                            bd2Var3.q0();
                            break;
                        case 15:
                            bd2 bd2Var4 = this.b;
                            dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(bd2Var3)) {
                                vp6 vp6Var = new vp6(4);
                                vp6Var.p0 = -bd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                if (chatFull5 != null) {
                                    t0c t0cVar = chatFull5.location;
                                    if (t0cVar instanceof u0c) {
                                        vp6Var.L0 = (u0c) t0cVar;
                                    }
                                }
                                vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                bd2Var3.presentFragment(vp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = bd2Var3.A0;
                            ymd ymdVar72 = bd2Var3.L;
                            pd2 pd2Var = new pd2(j42, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                            pd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    pd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    pd2Var.l0(false);
                                }
                            }
                            bd2Var3.presentFragment(pd2Var);
                            break;
                        case 18:
                            pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                            pd2Var2.u0 = true;
                            bd2Var3.presentFragment(pd2Var2);
                            break;
                        case 19:
                            long j5 = bd2Var3.A0;
                            ke2 ke2Var = new ke2(null);
                            ke2Var.w = new ArrayList();
                            ke2Var.S = false;
                            ke2Var.T = false;
                            ke2Var.I = j5;
                            TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                            ke2Var.f = O02;
                            ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                            ke2Var.h = bd2Var3.C0;
                            bd2Var3.presentFragment(ke2Var);
                            break;
                        case 20:
                            gz8 gz8Var = new gz8(bd2Var3.A0);
                            gz8Var.s = new tc2(bd2Var3, b42);
                            bd2Var3.presentFragment(gz8Var);
                            break;
                        case 21:
                            bd2Var3.n0();
                            break;
                        case 22:
                            fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                            fo5Var.c = bd2Var3.Q0;
                            fo5Var.p0 = bd2Var3;
                            bd2Var3.presentFragment(fo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                            gk2 gk2Var3 = new gk2(bundle4);
                            gk2Var3.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var3);
                            break;
                        case 24:
                            hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                            hx6Var.u0(chatFull7, chatFull7.exported_invite);
                            bd2Var3.presentFragment(hx6Var);
                            break;
                        default:
                            if (!xg2.V(bd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bd2Var3.A0);
                                hh2 hh2Var = new hh2(bundle5);
                                TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                hh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (hh2Var.a == null) {
                                        hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                    }
                                    hh2Var.d = new ArrayList();
                                    x0c x0cVar = chatFull8.available_reactions;
                                    if (x0cVar instanceof y0c) {
                                        hh2Var.w = (byte) 0;
                                    } else if (x0cVar instanceof z0c) {
                                        hh2Var.w = (byte) 2;
                                    } else if (x0cVar instanceof a1c) {
                                        a1c a1cVar = (a1c) x0cVar;
                                        while (r9 < a1cVar.reactions.size()) {
                                            if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        hh2Var.w = (byte) 1;
                                    }
                                }
                                bd2Var3.presentFragment(hh2Var);
                                break;
                            } else {
                                bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            ymd ymdVar32 = new ymd(context2);
            bd2Var.u0 = ymdVar32;
            hrd.Q(ymdVar32, fqd.L0(false), drdVar, hrd.M(i12));
            bd2Var.u0.o(R.drawable.msg_media, oo6.L0(2131753048), true);
            bd2Var.W.addView(bd2Var.u0, hyg.o(-1, i2));
            final byte b25 = 11;
            bd2Var.u0.setOnClickListener(new View.OnClickListener(bd2Var) { // from class: nc2
                public final /* synthetic */ bd2 b;

                {
                    this.b = bd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b25;
                    mz5 mz5Var = null;
                    byte b42 = 4;
                    bd2 bd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = dd9.i(9, "chatMode");
                            i92.putLong("chat_id", bd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                            bd2Var3.presentFragment(new qx1(i92));
                            break;
                        case 1:
                            xc2 xc2Var = bd2Var3.V0;
                            long j32 = bd2Var3.G0;
                            if (!bd2Var3.s.g()) {
                                TLRPC.User b222 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            gk2 gk2Var = new gk2(bundle);
                            gk2Var.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            gk2 gk2Var2 = new gk2(bundle2);
                            gk2Var2.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var2);
                            break;
                        case 4:
                            bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                            break;
                        case 5:
                            bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                            break;
                        case 6:
                            bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                            break;
                        case 7:
                            bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bd2Var3.G0);
                            bd2Var3.presentFragment(new th1(bundle3));
                            break;
                        case 9:
                            bd2Var3.presentFragment(new fc(bd2Var3.G0));
                            break;
                        case 10:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bd2Var3.v0();
                            break;
                        case 13:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                            break;
                        case 14:
                            bd2Var3.q0();
                            break;
                        case 15:
                            bd2 bd2Var4 = this.b;
                            dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(bd2Var3)) {
                                vp6 vp6Var = new vp6(4);
                                vp6Var.p0 = -bd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                if (chatFull5 != null) {
                                    t0c t0cVar = chatFull5.location;
                                    if (t0cVar instanceof u0c) {
                                        vp6Var.L0 = (u0c) t0cVar;
                                    }
                                }
                                vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                bd2Var3.presentFragment(vp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = bd2Var3.A0;
                            ymd ymdVar72 = bd2Var3.L;
                            pd2 pd2Var = new pd2(j42, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                            pd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    pd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    pd2Var.l0(false);
                                }
                            }
                            bd2Var3.presentFragment(pd2Var);
                            break;
                        case 18:
                            pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                            pd2Var2.u0 = true;
                            bd2Var3.presentFragment(pd2Var2);
                            break;
                        case 19:
                            long j5 = bd2Var3.A0;
                            ke2 ke2Var = new ke2(null);
                            ke2Var.w = new ArrayList();
                            ke2Var.S = false;
                            ke2Var.T = false;
                            ke2Var.I = j5;
                            TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                            ke2Var.f = O02;
                            ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                            ke2Var.h = bd2Var3.C0;
                            bd2Var3.presentFragment(ke2Var);
                            break;
                        case 20:
                            gz8 gz8Var = new gz8(bd2Var3.A0);
                            gz8Var.s = new tc2(bd2Var3, b42);
                            bd2Var3.presentFragment(gz8Var);
                            break;
                        case 21:
                            bd2Var3.n0();
                            break;
                        case 22:
                            fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                            fo5Var.c = bd2Var3.Q0;
                            fo5Var.p0 = bd2Var3;
                            bd2Var3.presentFragment(fo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                            gk2 gk2Var3 = new gk2(bundle4);
                            gk2Var3.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var3);
                            break;
                        case 24:
                            hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                            hx6Var.u0(chatFull7, chatFull7.exported_invite);
                            bd2Var3.presentFragment(hx6Var);
                            break;
                        default:
                            if (!xg2.V(bd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bd2Var3.A0);
                                hh2 hh2Var = new hh2(bundle5);
                                TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                hh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (hh2Var.a == null) {
                                        hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                    }
                                    hh2Var.d = new ArrayList();
                                    x0c x0cVar = chatFull8.available_reactions;
                                    if (x0cVar instanceof y0c) {
                                        hh2Var.w = (byte) 0;
                                    } else if (x0cVar instanceof z0c) {
                                        hh2Var.w = (byte) 2;
                                    } else if (x0cVar instanceof a1c) {
                                        a1c a1cVar = (a1c) x0cVar;
                                        while (r9 < a1cVar.reactions.size()) {
                                            if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        hh2Var.w = (byte) 1;
                                    }
                                }
                                bd2Var3.presentFragment(hh2Var);
                                break;
                            } else {
                                bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            ymd ymdVar33 = new ymd(context2);
            bd2Var.v0 = ymdVar33;
            hrd.Q(ymdVar33, fqd.L0(false), drdVar, hrd.M(i12));
            bd2Var.v0.o(R.drawable.msg_bot, oo6.L0(2131753056), true);
            bd2Var.W.addView(bd2Var.v0, hyg.o(-1, i2));
            final byte b26 = 13;
            bd2Var.v0.setOnClickListener(new View.OnClickListener(bd2Var) { // from class: nc2
                public final /* synthetic */ bd2 b;

                {
                    this.b = bd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b26;
                    mz5 mz5Var = null;
                    byte b42 = 4;
                    bd2 bd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = dd9.i(9, "chatMode");
                            i92.putLong("chat_id", bd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                            bd2Var3.presentFragment(new qx1(i92));
                            break;
                        case 1:
                            xc2 xc2Var = bd2Var3.V0;
                            long j32 = bd2Var3.G0;
                            if (!bd2Var3.s.g()) {
                                TLRPC.User b222 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            gk2 gk2Var = new gk2(bundle);
                            gk2Var.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            gk2 gk2Var2 = new gk2(bundle2);
                            gk2Var2.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var2);
                            break;
                        case 4:
                            bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                            break;
                        case 5:
                            bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                            break;
                        case 6:
                            bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                            break;
                        case 7:
                            bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bd2Var3.G0);
                            bd2Var3.presentFragment(new th1(bundle3));
                            break;
                        case 9:
                            bd2Var3.presentFragment(new fc(bd2Var3.G0));
                            break;
                        case 10:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bd2Var3.v0();
                            break;
                        case 13:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                            break;
                        case 14:
                            bd2Var3.q0();
                            break;
                        case 15:
                            bd2 bd2Var4 = this.b;
                            dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(bd2Var3)) {
                                vp6 vp6Var = new vp6(4);
                                vp6Var.p0 = -bd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                if (chatFull5 != null) {
                                    t0c t0cVar = chatFull5.location;
                                    if (t0cVar instanceof u0c) {
                                        vp6Var.L0 = (u0c) t0cVar;
                                    }
                                }
                                vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                bd2Var3.presentFragment(vp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = bd2Var3.A0;
                            ymd ymdVar72 = bd2Var3.L;
                            pd2 pd2Var = new pd2(j42, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                            pd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    pd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    pd2Var.l0(false);
                                }
                            }
                            bd2Var3.presentFragment(pd2Var);
                            break;
                        case 18:
                            pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                            pd2Var2.u0 = true;
                            bd2Var3.presentFragment(pd2Var2);
                            break;
                        case 19:
                            long j5 = bd2Var3.A0;
                            ke2 ke2Var = new ke2(null);
                            ke2Var.w = new ArrayList();
                            ke2Var.S = false;
                            ke2Var.T = false;
                            ke2Var.I = j5;
                            TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                            ke2Var.f = O02;
                            ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                            ke2Var.h = bd2Var3.C0;
                            bd2Var3.presentFragment(ke2Var);
                            break;
                        case 20:
                            gz8 gz8Var = new gz8(bd2Var3.A0);
                            gz8Var.s = new tc2(bd2Var3, b42);
                            bd2Var3.presentFragment(gz8Var);
                            break;
                        case 21:
                            bd2Var3.n0();
                            break;
                        case 22:
                            fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                            fo5Var.c = bd2Var3.Q0;
                            fo5Var.p0 = bd2Var3;
                            bd2Var3.presentFragment(fo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                            gk2 gk2Var3 = new gk2(bundle4);
                            gk2Var3.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var3);
                            break;
                        case 24:
                            hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                            hx6Var.u0(chatFull7, chatFull7.exported_invite);
                            bd2Var3.presentFragment(hx6Var);
                            break;
                        default:
                            if (!xg2.V(bd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bd2Var3.A0);
                                hh2 hh2Var = new hh2(bundle5);
                                TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                hh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (hh2Var.a == null) {
                                        hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                    }
                                    hh2Var.d = new ArrayList();
                                    x0c x0cVar = chatFull8.available_reactions;
                                    if (x0cVar instanceof y0c) {
                                        hh2Var.w = (byte) 0;
                                    } else if (x0cVar instanceof z0c) {
                                        hh2Var.w = (byte) 2;
                                    } else if (x0cVar instanceof a1c) {
                                        a1c a1cVar = (a1c) x0cVar;
                                        while (r9 < a1cVar.reactions.size()) {
                                            if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        hh2Var.w = (byte) 1;
                                    }
                                }
                                bd2Var3.presentFragment(hh2Var);
                                break;
                            } else {
                                bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                break;
                            }
                    }
                }
            });
        }
        TLRPC.Chat chat7 = bd2Var.B0;
        final byte b27 = 14;
        if (chat7 != null) {
            if (!xg2.N(chat7)) {
                bd2Var.W.setVisibility(8);
                bd2Var.K.setVisibility(8);
            }
            t1Var.addView(new iua(context2), hyg.o(-1, i2));
        } else if (bd2Var.H0 != null) {
            bd2Var.w0 = new ond(12, bd2Var.resourceProvider, context2);
            String L03 = oo6.L0(2131752998);
            SpannableString valueOf = SpannableString.valueOf(L03);
            int indexOf = L03.indexOf("@BotFather");
            if (indexOf != -1) {
                valueOf.setSpan(new ad2((byte) 0), indexOf, indexOf + 10, 33);
            }
            bd2Var.w0.setText(valueOf);
            t1Var.addView(bd2Var.w0, hyg.o(-1, i2));
            ymd ymdVar34 = new ymd(context2);
            bd2Var.y0 = ymdVar34;
            f3a L04 = fqd.L0(true);
            drd M = hrd.M(i);
            int i13 = fqd.c6;
            hrd.Q(ymdVar34, L04, M, hrd.M(i13));
            bd2Var.y0.o(R.drawable.menu_factcheck, oo6.L0(2131752872), false);
            ymd ymdVar35 = bd2Var.y0;
            int i14 = fqd.k6;
            ymdVar35.g(i14, i14);
            t1Var.addView(bd2Var.y0, hyg.o(-1, i2));
            bd2Var.y0.setOnClickListener(new View.OnClickListener(bd2Var) { // from class: nc2
                public final /* synthetic */ bd2 b;

                {
                    this.b = bd2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b27;
                    mz5 mz5Var = null;
                    byte b42 = 4;
                    bd2 bd2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = dd9.i(9, "chatMode");
                            i92.putLong("chat_id", bd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                            bd2Var3.presentFragment(new qx1(i92));
                            break;
                        case 1:
                            xc2 xc2Var = bd2Var3.V0;
                            long j32 = bd2Var3.G0;
                            if (!bd2Var3.s.g()) {
                                TLRPC.User b222 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            gk2 gk2Var = new gk2(bundle);
                            gk2Var.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            gk2 gk2Var2 = new gk2(bundle2);
                            gk2Var2.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var2);
                            break;
                        case 4:
                            bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                            break;
                        case 5:
                            bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                            break;
                        case 6:
                            bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                            break;
                        case 7:
                            bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bd2Var3.G0);
                            bd2Var3.presentFragment(new th1(bundle3));
                            break;
                        case 9:
                            bd2Var3.presentFragment(new fc(bd2Var3.G0));
                            break;
                        case 10:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bd2Var3.v0();
                            break;
                        case 13:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                            break;
                        case 14:
                            bd2Var3.q0();
                            break;
                        case 15:
                            bd2 bd2Var4 = this.b;
                            dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(bd2Var3)) {
                                vp6 vp6Var = new vp6(4);
                                vp6Var.p0 = -bd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                if (chatFull5 != null) {
                                    t0c t0cVar = chatFull5.location;
                                    if (t0cVar instanceof u0c) {
                                        vp6Var.L0 = (u0c) t0cVar;
                                    }
                                }
                                vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                bd2Var3.presentFragment(vp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = bd2Var3.A0;
                            ymd ymdVar72 = bd2Var3.L;
                            pd2 pd2Var = new pd2(j42, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                            pd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    pd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    pd2Var.l0(false);
                                }
                            }
                            bd2Var3.presentFragment(pd2Var);
                            break;
                        case 18:
                            pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                            pd2Var2.u0 = true;
                            bd2Var3.presentFragment(pd2Var2);
                            break;
                        case 19:
                            long j5 = bd2Var3.A0;
                            ke2 ke2Var = new ke2(null);
                            ke2Var.w = new ArrayList();
                            ke2Var.S = false;
                            ke2Var.T = false;
                            ke2Var.I = j5;
                            TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j5));
                            ke2Var.f = O02;
                            ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                            ke2Var.h = bd2Var3.C0;
                            bd2Var3.presentFragment(ke2Var);
                            break;
                        case 20:
                            gz8 gz8Var = new gz8(bd2Var3.A0);
                            gz8Var.s = new tc2(bd2Var3, b42);
                            bd2Var3.presentFragment(gz8Var);
                            break;
                        case 21:
                            bd2Var3.n0();
                            break;
                        case 22:
                            fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                            fo5Var.c = bd2Var3.Q0;
                            fo5Var.p0 = bd2Var3;
                            bd2Var3.presentFragment(fo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                            gk2 gk2Var3 = new gk2(bundle4);
                            gk2Var3.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var3);
                            break;
                        case 24:
                            hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                            hx6Var.u0(chatFull7, chatFull7.exported_invite);
                            bd2Var3.presentFragment(hx6Var);
                            break;
                        default:
                            if (!xg2.V(bd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bd2Var3.A0);
                                hh2 hh2Var = new hh2(bundle5);
                                TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                hh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (hh2Var.a == null) {
                                        hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                    }
                                    hh2Var.d = new ArrayList();
                                    x0c x0cVar = chatFull8.available_reactions;
                                    if (x0cVar instanceof y0c) {
                                        hh2Var.w = (byte) 0;
                                    } else if (x0cVar instanceof z0c) {
                                        hh2Var.w = (byte) 2;
                                    } else if (x0cVar instanceof a1c) {
                                        a1c a1cVar = (a1c) x0cVar;
                                        while (r9 < a1cVar.reactions.size()) {
                                            if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        hh2Var.w = (byte) 1;
                                    }
                                }
                                bd2Var3.presentFragment(hh2Var);
                                break;
                            } else {
                                bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            ond ondVar2 = new ond(12, bd2Var.resourceProvider, context2);
            bd2Var.x0 = ondVar2;
            ondVar2.setFixedSize(12);
            t1Var.addView(bd2Var.x0, hyg.o(-1, i2));
            ymd ymdVar36 = bd2Var.y0;
            TLRPC.UserFull userFull2 = bd2Var.I0;
            ymdVar36.setVisibility((userFull2 == null || (botInfo2 = userFull2.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            ond ondVar3 = bd2Var.x0;
            TLRPC.UserFull userFull3 = bd2Var.I0;
            ondVar3.setVisibility((userFull3 == null || (botInfo = userFull3.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            TLRPC.User user2 = bd2Var.H0;
            if (user2.bot && user2.bot_can_edit) {
                LinearLayout linearLayout7 = new LinearLayout(context2);
                bd2Var.X = linearLayout7;
                linearLayout7.setOrientation(1);
                t1Var.addView(bd2Var.X, hyg.o(-1, i2));
                mr5 mr5Var = new mr5(context2);
                mr5Var.setText(oo6.L0(2131753067));
                bd2Var.X.addView(mr5Var, hyg.o(-1, i2));
                ymd ymdVar37 = new ymd(context2);
                bd2Var.q0 = ymdVar37;
                hrd.Q(ymdVar37, fqd.L0(false), drdVar, hrd.M(i13));
                bd2Var.q0.setPrioritizeTitleOverValue(true);
                bd2Var.X.addView(bd2Var.q0, hyg.o(-1, i2));
                final bw0 g = bw0.g(bd2Var.currentAccount);
                final byte b28 = 0;
                bd2Var.q0.setOnClickListener(new View.OnClickListener(bd2Var) { // from class: pc2
                    public final /* synthetic */ bd2 b;

                    {
                        this.b = bd2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b29 = b28;
                        bw0 bw0Var = g;
                        bd2 bd2Var3 = this.b;
                        switch (b29) {
                            case 0:
                                long j5 = bd2Var3.G0;
                                if (bw0Var.h(j5, false) != null) {
                                    bd2Var3.presentFragment(new rv0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = bd2Var3.G0;
                                if (bw0Var.h(j6, false) != null) {
                                    bd2Var3.presentFragment(new rv0(0, j6));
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
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) an.p0((int) d, 0));
                        } else {
                            DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                            decimalFormatSymbols.setDecimalSeparator('.');
                            i4 = i13;
                            DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                            decimalFormat.setMinimumFractionDigits(2);
                            decimalFormat.setMaximumFractionDigits(3);
                            decimalFormat.setGroupingUsed(false);
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) decimalFormat.format(d));
                            bd2Var.q0.s(oo6.L0(2131753065), spannableStringBuilder, R.drawable.outline_gram_24, true);
                        }
                    }
                    i4 = i13;
                    bd2Var.q0.s(oo6.L0(2131753065), spannableStringBuilder, R.drawable.outline_gram_24, true);
                } else {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
                    spannableStringBuilder2.setSpan(new xn6(an.M(30.0f), bd2Var.q0.c), 0, spannableStringBuilder2.length(), 33);
                    bd2Var.q0.s(oo6.L0(2131753065), spannableStringBuilder2, R.drawable.outline_gram_24, false);
                    i4 = i13;
                }
                bd2Var.q0.setVisibility(g.b(j3) ? 0 : 8);
                ymd ymdVar38 = new ymd(context2);
                bd2Var.r0 = ymdVar38;
                hrd.Q(ymdVar38, fqd.L0(false), null, hrd.M(i4));
                final byte b29 = 1;
                bd2Var.r0.setPrioritizeTitleOverValue(true);
                bd2Var.X.addView(bd2Var.r0, hyg.o(-1, -2));
                bd2Var.r0.setOnClickListener(new View.OnClickListener(bd2Var) { // from class: pc2
                    public final /* synthetic */ bd2 b;

                    {
                        this.b = bd2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b292 = b29;
                        bw0 bw0Var = g;
                        bd2 bd2Var3 = this.b;
                        switch (b292) {
                            case 0:
                                long j5 = bd2Var3.G0;
                                if (bw0Var.h(j5, false) != null) {
                                    bd2Var3.presentFragment(new rv0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = bd2Var3.G0;
                                if (bw0Var.h(j6, false) != null) {
                                    bd2Var3.presentFragment(new rv0(0, j6));
                                    break;
                                }
                                break;
                        }
                    }
                });
                if (g.h(j3, false) != null) {
                    ymd ymdVar39 = bd2Var.r0;
                    String L05 = oo6.L0(2131753066);
                    if (g.c(j3).amount <= 0) {
                        j1 = "";
                        z = false;
                    } else {
                        z = false;
                        j1 = xhb.j1(false, TextUtils.concat("XTR", xhb.Q0(g.c(j3), 0.85f, ' ')), 0.85f, null);
                    }
                    ymdVar39.s(L05, j1, R.drawable.menu_premium_main, z);
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x");
                    spannableStringBuilder3.setSpan(new xn6(an.M(30.0f), bd2Var.r0.c), 0, spannableStringBuilder3.length(), 33);
                    bd2Var.r0.s(oo6.L0(2131753066), spannableStringBuilder3, R.drawable.menu_premium_main, false);
                }
                bd2Var.r0.setVisibility(g.a(j3) ? 0 : 8);
                ond ondVar4 = new ond(12, bd2Var.getResourceProvider(), context2);
                ondVar4.setFixedSize(12);
                num2 = num;
                ondVar4.setTag(R.id.fit_width_tag, num2);
                t1Var.addView(ondVar4, hyg.o(-1, 12));
                bd2Var.X.setVisibility((bd2Var.r0.getVisibility() == 0 || bd2Var.q0.getVisibility() == 0) ? 0 : 8);
                chat = bd2Var.B0;
                if ((chat == null && chat.creator) || ((user = bd2Var.H0) != null && user.bot && user.bot_can_edit)) {
                    if (chat != null) {
                        j = chat.linked_community_id;
                        j2 = -chat.id;
                    } else {
                        TLRPC.User user3 = bd2Var.H0;
                        j = user3.linked_community_id;
                        j2 = user3.id;
                    }
                    final long j5 = j2;
                    final long j6 = j;
                    final boolean z10 = bd2Var.H0 != null;
                    if (j6 != 0) {
                        js2 js2Var = new js2(context2, bd2Var.resourceProvider);
                        bd2Var.l0 = js2Var;
                        js2Var.a(bd2Var.currentAccount, bd2Var.getMessagesController().O0(Long.valueOf(j6)));
                        js2 js2Var2 = bd2Var.l0;
                        final byte b30 = 0;
                        f3a L06 = fqd.L0(false);
                        int i16 = fqd.c6;
                        hrd.Q(js2Var2, L06, null, hrd.M(i16));
                        bd2Var.l0.setOnClickListener(new View.OnClickListener(bd2Var) { // from class: qc2
                            public final /* synthetic */ bd2 b;

                            {
                                this.b = bd2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (b30) {
                                    case 0:
                                        bd2 bd2Var3 = this.b;
                                        wp7 messagesController = bd2Var3.getMessagesController();
                                        long j7 = j6;
                                        if (!xg2.N(messagesController.O0(Long.valueOf(j7)))) {
                                            bd2Var3.showDialog(new ht2(bd2Var3, j7, null, null));
                                            break;
                                        } else {
                                            bd2Var3.presentFragment(new hs2(cz6.j(j7, "community_id")));
                                            break;
                                        }
                                    default:
                                        this.b.presentFragment(new as2(cz6.j(j6, "dialog_id")));
                                        break;
                                }
                            }
                        });
                        t1Var.addView(bd2Var.l0, hyg.o(-1, -2));
                        ymd ymdVar40 = new ymd(context2);
                        bd2Var.n0 = ymdVar40;
                        ymdVar40.o(R.drawable.outline_community_remove_24, oo6.L0(z10 ? 2131751807 : bd2Var.N0 ? 2131751806 : 2131751805), false);
                        ymd ymdVar41 = bd2Var.n0;
                        int i17 = fqd.j7;
                        ymdVar41.g(i17, i17);
                        hrd.Q(bd2Var.n0, fqd.L0(false), null, hrd.M(i16));
                        bd2Var2 = bd2Var;
                        bd2Var.n0.setOnClickListener(new View.OnClickListener() { // from class: rc2
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                String M0 = oo6.M0(2131751838, null);
                                bd2 bd2Var3 = bd2.this;
                                dl.s0(bd2Var3, M0, oo6.M0(z10 ? 2131751840 : bd2Var3.N0 ? 2131751839 : 2131751837, null), oo6.M0(2131745885, null), true, new m50(bd2Var3, j5, j6, (byte) 2));
                            }
                        });
                        t1Var.addView(bd2Var2.n0, hyg.o(-1, -2));
                        ond ondVar5 = new ond(12, bd2Var2.getResourceProvider(), context2);
                        bd2Var2.o0 = ondVar5;
                        ondVar5.setFixedSize(14);
                        bd2Var2.o0.setTag(R.id.fit_width_tag, num2);
                        t1Var.addView(bd2Var2.o0, hyg.o(-1, 14));
                    } else {
                        bd2Var2 = bd2Var;
                        ymd ymdVar42 = new ymd(context2);
                        bd2Var2.k0 = ymdVar42;
                        ymdVar42.g(fqd.p6, fqd.o6);
                        hrd.V(bd2Var2.k0.getTextView(), fqd.Rl);
                        hrd.Q(bd2Var2.k0, fqd.L0(false), null, hrd.M(fqd.c6));
                        bd2Var2.k0.o(R.drawable.msg_groups, oo6.L0(z10 ? 2131751904 : bd2Var2.N0 ? 2131751902 : 2131751899), false);
                        final byte b31 = 1;
                        bd2Var2.k0.setOnClickListener(new View.OnClickListener(bd2Var2) { // from class: qc2
                            public final /* synthetic */ bd2 b;

                            {
                                this.b = bd2Var2;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (b31) {
                                    case 0:
                                        bd2 bd2Var3 = this.b;
                                        wp7 messagesController = bd2Var3.getMessagesController();
                                        long j7 = j5;
                                        if (!xg2.N(messagesController.O0(Long.valueOf(j7)))) {
                                            bd2Var3.showDialog(new ht2(bd2Var3, j7, null, null));
                                            break;
                                        } else {
                                            bd2Var3.presentFragment(new hs2(cz6.j(j7, "community_id")));
                                            break;
                                        }
                                    default:
                                        this.b.presentFragment(new as2(cz6.j(j5, "dialog_id")));
                                        break;
                                }
                            }
                        });
                        ond ondVar6 = new ond(12, bd2Var2.resourceProvider, context2);
                        bd2Var2.m0 = ondVar6;
                        ondVar6.setText(oo6.L0(z10 ? 2131751903 : bd2Var2.N0 ? 2131751901 : 2131751898));
                        t1Var.addView(bd2Var2.k0, hyg.o(-1, -2));
                        t1Var.addView(bd2Var2.m0, hyg.o(-1, -2));
                    }
                } else {
                    bd2Var2 = bd2Var;
                }
                chat2 = bd2Var2.B0;
                if (chat2 != null && chat2.creator) {
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    bd2Var2.h0 = frameLayout3;
                    t1Var.addView(frameLayout3, hyg.o(-1, -2));
                    wod wodVar = new wod(context2);
                    bd2Var2.i0 = wodVar;
                    hrd.X(wodVar.getTextView(), fqd.j7, null);
                    hrd.Q(bd2Var2.i0, fqd.L0(false), null, hrd.M(fqd.c6));
                    if (bd2Var2.H0 == null) {
                        bd2Var2.i0.b(oo6.L0(2131751489), false);
                    } else {
                        boolean z11 = bd2Var2.N0;
                        wod wodVar2 = bd2Var2.i0;
                        if (z11) {
                            wodVar2.b(oo6.L0(2131752355), false);
                        } else {
                            wodVar2.b(oo6.L0(2131751495), false);
                        }
                    }
                    bd2Var2.h0.addView(bd2Var2.i0, hyg.c(-2.0f, -1));
                    final byte b32 = 15;
                    bd2Var2.i0.setOnClickListener(new View.OnClickListener(bd2Var2) { // from class: nc2
                        public final /* synthetic */ bd2 b;

                        {
                            this.b = bd2Var2;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b322 = b32;
                            mz5 mz5Var = null;
                            byte b42 = 4;
                            bd2 bd2Var3 = this.b;
                            switch (b322) {
                                case 0:
                                    Bundle i92 = dd9.i(9, "chatMode");
                                    i92.putLong("chat_id", bd2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                                    bd2Var3.presentFragment(new qx1(i92));
                                    break;
                                case 1:
                                    xc2 xc2Var = bd2Var3.V0;
                                    long j32 = bd2Var3.G0;
                                    if (!bd2Var3.s.g()) {
                                        TLRPC.User b222 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b222 == null) {
                                            TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bd2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.s0().U1(null, bd2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", bd2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    gk2 gk2Var = new gk2(bundle);
                                    gk2Var.J0(bd2Var3.C0);
                                    bd2Var3.presentFragment(gk2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", bd2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    gk2 gk2Var2 = new gk2(bundle2);
                                    gk2Var2.J0(bd2Var3.C0);
                                    bd2Var3.presentFragment(gk2Var2);
                                    break;
                                case 4:
                                    bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                                    break;
                                case 5:
                                    bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                                    break;
                                case 6:
                                    bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                                    break;
                                case 7:
                                    bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", bd2Var3.G0);
                                    bd2Var3.presentFragment(new th1(bundle3));
                                    break;
                                case 9:
                                    bd2Var3.presentFragment(new fc(bd2Var3.G0));
                                    break;
                                case 10:
                                    f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    bd2Var3.v0();
                                    break;
                                case 13:
                                    f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                                    break;
                                case 14:
                                    bd2Var3.q0();
                                    break;
                                case 15:
                                    bd2 bd2Var4 = this.b;
                                    dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (an.L1(bd2Var3)) {
                                        vp6 vp6Var = new vp6(4);
                                        vp6Var.p0 = -bd2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                        if (chatFull5 != null) {
                                            t0c t0cVar = chatFull5.location;
                                            if (t0cVar instanceof u0c) {
                                                vp6Var.L0 = (u0c) t0cVar;
                                            }
                                        }
                                        vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                        bd2Var3.presentFragment(vp6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = bd2Var3.A0;
                                    ymd ymdVar72 = bd2Var3.L;
                                    pd2 pd2Var = new pd2(j42, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                                    pd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            pd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            pd2Var.l0(false);
                                        }
                                    }
                                    bd2Var3.presentFragment(pd2Var);
                                    break;
                                case 18:
                                    pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                                    pd2Var2.u0 = true;
                                    bd2Var3.presentFragment(pd2Var2);
                                    break;
                                case 19:
                                    long j52 = bd2Var3.A0;
                                    ke2 ke2Var = new ke2(null);
                                    ke2Var.w = new ArrayList();
                                    ke2Var.S = false;
                                    ke2Var.T = false;
                                    ke2Var.I = j52;
                                    TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j52));
                                    ke2Var.f = O02;
                                    ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                                    ke2Var.h = bd2Var3.C0;
                                    bd2Var3.presentFragment(ke2Var);
                                    break;
                                case 20:
                                    gz8 gz8Var = new gz8(bd2Var3.A0);
                                    gz8Var.s = new tc2(bd2Var3, b42);
                                    bd2Var3.presentFragment(gz8Var);
                                    break;
                                case 21:
                                    bd2Var3.n0();
                                    break;
                                case 22:
                                    fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                                    fo5Var.c = bd2Var3.Q0;
                                    fo5Var.p0 = bd2Var3;
                                    bd2Var3.presentFragment(fo5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", bd2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                                    gk2 gk2Var3 = new gk2(bundle4);
                                    gk2Var3.J0(bd2Var3.C0);
                                    bd2Var3.presentFragment(gk2Var3);
                                    break;
                                case 24:
                                    hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                                    hx6Var.u0(chatFull7, chatFull7.exported_invite);
                                    bd2Var3.presentFragment(hx6Var);
                                    break;
                                default:
                                    if (!xg2.V(bd2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", bd2Var3.A0);
                                        hh2 hh2Var = new hh2(bundle5);
                                        TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                        hh2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (hh2Var.a == null) {
                                                hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                            }
                                            hh2Var.d = new ArrayList();
                                            x0c x0cVar = chatFull8.available_reactions;
                                            if (x0cVar instanceof y0c) {
                                                hh2Var.w = (byte) 0;
                                            } else if (x0cVar instanceof z0c) {
                                                hh2Var.w = (byte) 2;
                                            } else if (x0cVar instanceof a1c) {
                                                a1c a1cVar = (a1c) x0cVar;
                                                while (r9 < a1cVar.reactions.size()) {
                                                    if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                hh2Var.w = (byte) 1;
                                            }
                                        }
                                        bd2Var3.presentFragment(hh2Var);
                                        break;
                                    } else {
                                        bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    t1Var.addView(new iua(context2), hyg.o(-1, -2));
                }
                UndoView undoView = new UndoView(context2);
                bd2Var2.c = undoView;
                z01Var.addView(undoView, hyg.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
                a14 a14Var6 = bd2Var2.w;
                TLRPC.User user4 = bd2Var2.H0;
                a14Var6.setText(o24.l(user4 == null ? a03.p(user4) : bd2Var2.B0.title, bd2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
                a14 a14Var7 = bd2Var2.w;
                a14Var7.setSelection(a14Var7.p());
                chatFull = bd2Var2.C0;
                if (chatFull == null) {
                    bd2Var2.I.setText(chatFull.about);
                } else {
                    TLRPC.UserFull userFull4 = bd2Var2.I0;
                    if (userFull4 != null) {
                        bd2Var2.I.setText(userFull4.about);
                    }
                }
                bd2Var2.x0();
                bd2Var2.C0(true, false);
                return bd2Var2.fragmentView;
            }
        }
        num2 = num;
        chat = bd2Var.B0;
        if (chat == null) {
        }
        bd2Var2 = bd2Var;
        chat2 = bd2Var2.B0;
        if (chat2 != null) {
            FrameLayout frameLayout32 = new FrameLayout(context2);
            bd2Var2.h0 = frameLayout32;
            t1Var.addView(frameLayout32, hyg.o(-1, -2));
            wod wodVar3 = new wod(context2);
            bd2Var2.i0 = wodVar3;
            hrd.X(wodVar3.getTextView(), fqd.j7, null);
            hrd.Q(bd2Var2.i0, fqd.L0(false), null, hrd.M(fqd.c6));
            if (bd2Var2.H0 == null) {
            }
            bd2Var2.h0.addView(bd2Var2.i0, hyg.c(-2.0f, -1));
            final byte b322 = 15;
            bd2Var2.i0.setOnClickListener(new View.OnClickListener(bd2Var2) { // from class: nc2
                public final /* synthetic */ bd2 b;

                {
                    this.b = bd2Var2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3222 = b322;
                    mz5 mz5Var = null;
                    byte b42 = 4;
                    bd2 bd2Var3 = this.b;
                    switch (b3222) {
                        case 0:
                            Bundle i92 = dd9.i(9, "chatMode");
                            i92.putLong("chat_id", bd2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", bd2Var3.A0);
                            bd2Var3.presentFragment(new qx1(i92));
                            break;
                        case 1:
                            xc2 xc2Var = bd2Var3.V0;
                            long j32 = bd2Var3.G0;
                            if (!bd2Var3.s.g()) {
                                TLRPC.User b222 = j32 == 0 ? null : bd2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    TLRPC.Chat O0 = bd2Var3.getMessagesController().O0(Long.valueOf(bd2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = bd2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                mz5Var = mz5.j(bd2Var3.C0.chat_photo.video_sizes.get(0), bd2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.s0().U1(null, bd2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.s0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, xc2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bd2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            gk2 gk2Var = new gk2(bundle);
                            gk2Var.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", bd2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            gk2 gk2Var2 = new gk2(bundle2);
                            gk2Var2.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var2);
                            break;
                        case 4:
                            bd2Var3.presentFragment(new hx0(bd2Var3.A0));
                            break;
                        case 5:
                            bd2Var3.presentFragment(new kj1(-bd2Var3.A0));
                            break;
                        case 6:
                            bd2Var3.presentFragment(new ti1(bd2Var3.B0));
                            break;
                        case 7:
                            bd2Var3.presentFragment(fkb.m0(bd2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", bd2Var3.G0);
                            bd2Var3.presentFragment(new th1(bundle3));
                            break;
                        case 9:
                            bd2Var3.presentFragment(new fc(bd2Var3.G0));
                            break;
                        case 10:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-intro");
                            break;
                        case 11:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0) + "-commands");
                            break;
                        case 12:
                            bd2Var3.v0();
                            break;
                        case 13:
                            f31.u(view.getContext(), "https://t.me/BotFather?start=" + bd2.m0(bd2Var3.H0));
                            break;
                        case 14:
                            bd2Var3.q0();
                            break;
                        case 15:
                            bd2 bd2Var4 = this.b;
                            dl.r(bd2Var4, false, bd2Var4.B0, null, false, true, true, false, new tc2(bd2Var4, (byte) 5));
                            break;
                        case 16:
                            if (an.L1(bd2Var3)) {
                                vp6 vp6Var = new vp6(4);
                                vp6Var.p0 = -bd2Var3.A0;
                                TLRPC.ChatFull chatFull5 = bd2Var3.C0;
                                if (chatFull5 != null) {
                                    t0c t0cVar = chatFull5.location;
                                    if (t0cVar instanceof u0c) {
                                        vp6Var.L0 = (u0c) t0cVar;
                                    }
                                }
                                vp6Var.P0 = new tc2(bd2Var3, (byte) 7);
                                bd2Var3.presentFragment(vp6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = bd2Var3.A0;
                            ymd ymdVar72 = bd2Var3.L;
                            pd2 pd2Var = new pd2(j42, ymdVar72 != null && ymdVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = bd2Var3.C0;
                            pd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    pd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    pd2Var.l0(false);
                                }
                            }
                            bd2Var3.presentFragment(pd2Var);
                            break;
                        case 18:
                            pd2 pd2Var2 = new pd2(bd2Var3.A0, false);
                            pd2Var2.u0 = true;
                            bd2Var3.presentFragment(pd2Var2);
                            break;
                        case 19:
                            long j52 = bd2Var3.A0;
                            ke2 ke2Var = new ke2(null);
                            ke2Var.w = new ArrayList();
                            ke2Var.S = false;
                            ke2Var.T = false;
                            ke2Var.I = j52;
                            TLRPC.Chat O02 = ke2Var.getMessagesController().O0(Long.valueOf(j52));
                            ke2Var.f = O02;
                            ke2Var.s = xg2.T(O02) && !ke2Var.f.megagroup;
                            ke2Var.h = bd2Var3.C0;
                            bd2Var3.presentFragment(ke2Var);
                            break;
                        case 20:
                            gz8 gz8Var = new gz8(bd2Var3.A0);
                            gz8Var.s = new tc2(bd2Var3, b42);
                            bd2Var3.presentFragment(gz8Var);
                            break;
                        case 21:
                            bd2Var3.n0();
                            break;
                        case 22:
                            fo5 fo5Var = new fo5(-bd2Var3.B0.id);
                            fo5Var.c = bd2Var3.Q0;
                            fo5Var.p0 = bd2Var3;
                            bd2Var3.presentFragment(fo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", bd2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(bd2Var3.N0 || bd2Var3.B0.gigagroup) || xg2.Y(bd2Var3.B0)) ? 3 : 0);
                            gk2 gk2Var3 = new gk2(bundle4);
                            gk2Var3.J0(bd2Var3.C0);
                            bd2Var3.presentFragment(gk2Var3);
                            break;
                        case 24:
                            hx6 hx6Var = new hx6(bd2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = bd2Var3.C0;
                            hx6Var.u0(chatFull7, chatFull7.exported_invite);
                            bd2Var3.presentFragment(hx6Var);
                            break;
                        default:
                            if (!xg2.V(bd2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", bd2Var3.A0);
                                hh2 hh2Var = new hh2(bundle5);
                                TLRPC.ChatFull chatFull8 = bd2Var3.C0;
                                hh2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (hh2Var.a == null) {
                                        hh2Var.a = hh2Var.getMessagesController().O0(Long.valueOf(hh2Var.c));
                                    }
                                    hh2Var.d = new ArrayList();
                                    x0c x0cVar = chatFull8.available_reactions;
                                    if (x0cVar instanceof y0c) {
                                        hh2Var.w = (byte) 0;
                                    } else if (x0cVar instanceof z0c) {
                                        hh2Var.w = (byte) 2;
                                    } else if (x0cVar instanceof a1c) {
                                        a1c a1cVar = (a1c) x0cVar;
                                        while (r9 < a1cVar.reactions.size()) {
                                            if (a1cVar.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                hh2Var.d.add(((TLRPC.TL_reactionEmoji) a1cVar.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        hh2Var.w = (byte) 1;
                                    }
                                }
                                bd2Var3.presentFragment(hh2Var);
                                break;
                            } else {
                                bd2Var3.presentFragment(new mc2(bd2Var3.A0, bd2Var3.C0));
                                break;
                            }
                    }
                }
            });
            t1Var.addView(new iua(context2), hyg.o(-1, -2));
        }
        UndoView undoView2 = new UndoView(context2);
        bd2Var2.c = undoView2;
        z01Var.addView(undoView2, hyg.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        a14 a14Var62 = bd2Var2.w;
        TLRPC.User user42 = bd2Var2.H0;
        a14Var62.setText(o24.l(user42 == null ? a03.p(user42) : bd2Var2.B0.title, bd2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
        a14 a14Var72 = bd2Var2.w;
        a14Var72.setSelection(a14Var72.p());
        chatFull = bd2Var2.C0;
        if (chatFull == null) {
        }
        bd2Var2.x0();
        bd2Var2.C0(true, false);
        return bd2Var2.fragmentView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        if (java.lang.Math.max(r13 == null ? 0 : r13.participants_count, r12.B0.participants_count) >= getMessagesController().r4.E1.f()) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    @Override // m28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        boolean z;
        ymd ymdVar;
        EditTextBoldCursor editTextBoldCursor;
        int i3 = q28.V;
        boolean z2 = true;
        long j = this.G0;
        int i4 = 0;
        if (i == i3) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.A0) {
                if (this.C0 == null && (editTextBoldCursor = this.I) != null) {
                    editTextBoldCursor.setText(chatFull.about);
                }
                boolean z3 = this.C0 == null;
                this.C0 = chatFull;
                l0();
                if (j != 0) {
                    this.K0 = false;
                } else {
                    if (!this.J0) {
                        TLRPC.ChatFull chatFull2 = this.C0;
                    }
                    TLRPC.ChatFull chatFull3 = this.C0;
                    if (chatFull3 == null || chatFull3.linked_chat_id == 0) {
                        z = true;
                        this.K0 = z;
                        ymdVar = this.V;
                        if (ymdVar != null) {
                            ymdVar.getCheckBox().setIcon(this.K0 ? 0 : R.drawable.permission_locked);
                        }
                    }
                    z = false;
                    this.K0 = z;
                    ymdVar = this.V;
                    if (ymdVar != null) {
                    }
                }
                if (xg2.T(this.B0) && !this.C0.hidden_prehistory) {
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
        if (i == q28.A5) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            boolean booleanValue2 = ((Boolean) objArr[2]).booleanValue();
            if (this.A0 == longValue) {
                this.J0 = booleanValue;
                this.L0 = booleanValue2;
                if (objArr.length > 3) {
                    this.M0 = ((Boolean) objArr[3]).booleanValue();
                }
                ymd ymdVar2 = this.V;
                if (ymdVar2 != null) {
                    ymdVar2.setChecked(this.J0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i5 = wp7.A5;
            if ((intValue & 2) != 0) {
                x0();
            }
            if ((intValue & 1) != 0) {
                E0();
                return;
            }
            return;
        }
        if (i == q28.d1) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            if (chat == null || chat.id != this.A0) {
                return;
            }
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.D0;
            if ((tL_chatAdminRights == null || tL_chatAdminRights.equals(chat.admin_rights)) && (((tL_chatBannedRights = this.E0) == null || tL_chatBannedRights.equals(chat.banned_rights)) && ((tL_chatBannedRights2 = this.F0) == null || tL_chatBannedRights2.equals(chat.default_banned_rights)))) {
                return;
            }
            ww5 ww5Var = this.parentLayout;
            if (ww5Var == null || ww5Var.getLastFragment() != this) {
                removeSelfFromStack();
                return;
            } else {
                finishFragment();
                return;
            }
        }
        if (i == q28.g5) {
            long longValue2 = ((Long) objArr[0]).longValue();
            if (longValue2 == this.A0) {
                TLRPC.ChatFull P0 = getMessagesController().P0(longValue2);
                this.C0 = P0;
                if (P0 != null) {
                    this.P0 = P0.available_reactions;
                }
                F0(true);
                return;
            }
            return;
        }
        if (i != q28.I3) {
            if (i == q28.G0) {
                if (((Long) objArr[0]).longValue() == j) {
                    z0(getMessagesController().c2(j));
                    return;
                }
                return;
            } else {
                if (i == q28.S3) {
                    ((Long) objArr[0]).getClass();
                    return;
                }
                if (i == q28.A1 && (-this.A0) == ((Long) objArr[0]).longValue()) {
                    ww5 ww5Var2 = this.parentLayout;
                    if (ww5Var2 == null || ww5Var2.getLastFragment() != this) {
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
                bw0 g = bw0.g(this.currentAccount);
                this.r0.setVisibility(g.a(j) ? 0 : 8);
                this.r0.w(xhb.j1(false, TextUtils.concat("XTR", xhb.P0(g.c(j), 0.8f, ' ')), 0.85f, null), true);
                ymd ymdVar3 = this.p0;
                if (ymdVar3 != null) {
                    ymdVar3.setNeedDivider(g.a(j) || g.b(j));
                }
                this.X.setVisibility((this.r0.getVisibility() == 0 || this.q0.getVisibility() == 0) ? 0 : 8);
            }
            if (this.q0 != null) {
                bw0 g2 = bw0.g(this.currentAccount);
                this.q0.setVisibility(g2.b(j) ? 0 : 8);
                long i6 = g2.i(j);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (i6 > 0) {
                    double d = i6 / 1.0E9d;
                    if (d > 1000.0d) {
                        spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) an.p0((int) d, 0));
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
                ymd ymdVar4 = this.p0;
                if (ymdVar4 != null) {
                    if (!g2.a(j) && !g2.b(j)) {
                        z2 = false;
                    }
                    ymdVar4.setNeedDivider(z2);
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

    @Override // b06
    public final boolean g() {
        return true;
    }

    @Override // b06
    public final zs8 getCloseIntoObject() {
        return null;
    }

    @Override // b06
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mfa getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        yc2 yc2Var = this.g0;
        int i = fqd.c6;
        arrayList.add(new jrd(yc2Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(this.g0, 4, new Class[]{ymd.class}, new String[]{"textView"}, (Drawable[]) null, (ird) null, fqd.o6));
        arrayList.add(new jrd(this.g0, 0, new Class[]{ymd.class}, new String[]{"imageView"}, (Drawable[]) null, (ird) null, fqd.p6));
        arrayList.add(new jrd(this.Y, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(this.b0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(this.a0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        ymd ymdVar = this.Z;
        if (ymdVar != null) {
            arrayList.add(new jrd(ymdVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        }
        arrayList.add(new jrd(this.c0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(this.d0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(this.M, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(this.S, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(this.L, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.e6));
        arrayList.add(new jrd(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.f6));
        LinearLayout linearLayout = this.H;
        int i2 = fqd.X5;
        arrayList.add(new jrd(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i2));
        arrayList.add(new jrd(this.J, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i2));
        arrayList.add(new jrd(this.h0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i2));
        arrayList.add(new jrd((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i2));
        arrayList.add(new jrd(this.W, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i2));
        arrayList.add(new jrd(this.i0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(this.i0, 4, new Class[]{wod.class}, new String[]{"textView"}, (Drawable[]) null, (ird) null, fqd.j7));
        arrayList.add(new jrd((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(this.T, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        ymd ymdVar2 = this.P;
        if (ymdVar2 != null) {
            arrayList.add(new jrd(ymdVar2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        }
        ymd ymdVar3 = this.f0;
        if (ymdVar3 != null) {
            arrayList.add(new jrd(ymdVar3, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean k0(boolean z) {
        a14 a14Var;
        EditTextBoldCursor editTextBoldCursor;
        String str;
        EditTextBoldCursor editTextBoldCursor2;
        String str2;
        byte b = 1;
        byte b2 = 0;
        String str3 = "";
        if (this.G0 != 0) {
            TLRPC.UserFull userFull = this.I0;
            if (userFull != null && (str2 = userFull.about) != null) {
                str3 = str2;
            }
            a14 a14Var2 = this.w;
            if ((a14Var2 != null && !this.H0.first_name.equals(a14Var2.getText().toString())) || ((editTextBoldCursor2 = this.I) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = oo6.M0(2131743175, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = oo6.M0(2131752926, null);
                    alertDialog$Builder.j(oo6.M0(2131754169, null), new tc2(this, b2));
                    alertDialog$Builder.g(oo6.M0(2131747145, null), new tc2(this, b));
                    showDialog(dfVar);
                    return false;
                }
                return false;
            }
            return true;
        }
        TLRPC.ChatFull chatFull = this.C0;
        if (chatFull != null && (str = chatFull.about) != null) {
            str3 = str;
        }
        if ((chatFull != null && xg2.T(this.B0) && this.C0.hidden_prehistory != this.O0) || (((a14Var = this.w) != null && !this.B0.title.equals(a14Var.getText().toString())) || (((editTextBoldCursor = this.I) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.J0 != this.B0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = oo6.M0(2131743175, "UserRestrictionsApplyChanges");
                df dfVar2 = alertDialog$Builder2.a;
                dfVar2.V = M02;
                if (this.N0) {
                    dfVar2.X = oo6.M0(2131752230, "ChannelSettingsChangedAlert");
                } else {
                    dfVar2.X = oo6.M0(2131749043, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(oo6.M0(2131754169, "ApplyTheme"), new tc2(this, (byte) 2));
                alertDialog$Builder2.g(oo6.M0(2131747145, "PassportDiscard"), new tc2(this, (byte) 3));
                showDialog(dfVar2);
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
            hh7 hh7Var = (hh7) w50.g(1, arrayList);
            str = !TextUtils.isEmpty(hh7Var.z) ? hh7Var.z.toString() : !TextUtils.isEmpty(hh7Var.v) ? hh7Var.v.toString() : "";
        }
        TLRPC.ChatFull chatFull = this.C0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = oo6.M0(2131742238, null);
        }
        this.j0.u(oo6.M0(2131742244, null), str, false, R.drawable.menu_welcome_messages, true);
    }

    public final void n0() {
        tk1 tk1Var = new tk1(-this.B0.id);
        tk1Var.p0 = this;
        presentFragment(tk1Var);
        wp7.w1(this.currentAccount).d4.edit().putInt("boostingappearance", wp7.w1(this.currentAccount).d4.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void o0(df dfVar, goc gocVar, long j, tj1 tj1Var) {
        dfVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        ih6 ih6Var = new ih6(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        ih6Var.n1(tj1Var);
        ih6Var.m1(gocVar, true);
        ih6Var.o1(j);
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-j));
        if (O0 != null) {
            ih6Var.K2 = new u02(this, O0, (byte) 25);
        }
        showDialog(ih6Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        a14 a14Var = this.w;
        if (a14Var == null || !a14Var.e) {
            return k0(z);
        }
        if (!z) {
            return false;
        }
        a14Var.m(true);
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
        TLRPC.Chat chat;
        long j = this.A0;
        long j2 = this.G0;
        boolean z = true;
        if (j == 0) {
            TLRPC.User b2 = j2 == 0 ? null : getMessagesController().b2(Long.valueOf(j2));
            this.H0 = b2;
            if (b2 == null) {
                TLRPC.User k0 = ms7.b0(this.currentAccount).k0(j2);
                this.H0 = k0;
                if (k0 != null) {
                    getMessagesController().p4(this.H0, true, false);
                    if (this.I0 == null) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(j2));
                        ArrayList P0 = ms7.b0(this.currentAccount).P0(hashSet);
                        if (!P0.isEmpty()) {
                            this.I0 = (TLRPC.UserFull) P0.get(0);
                        }
                    }
                }
                return false;
            }
            chat = this.B0;
            je0 je0Var = this.r;
            if (chat == null) {
            }
            c06 c06Var = this.s;
            c06Var.a = this;
            c06Var.b = this;
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, q28.A1);
            getNotificationCenter().b(this, q28.d1);
            if (this.C0 != null) {
            }
            return super.onFragmentCreate();
        }
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.A0));
        this.B0 = O0;
        if (O0 == null) {
            TLRPC.Chat R = ms7.b0(this.currentAccount).R(this.A0);
            this.B0 = R;
            if (R != null) {
                getMessagesController().h4(this.B0, true);
                if (this.C0 == null) {
                    TLRPC.ChatFull I0 = ms7.b0(this.currentAccount).I0(this.A0, xg2.T(this.B0), new CountDownLatch(1), false, false, 0);
                    this.C0 = I0;
                }
            }
            return false;
        }
        chat = this.B0;
        je0 je0Var2 = this.r;
        if (chat == null) {
            this.D0 = TLRPC.TL_chatAdminRights.clone(chat.admin_rights);
            this.E0 = TLRPC.TL_chatBannedRights.clone(this.B0.banned_rights);
            this.F0 = TLRPC.TL_chatBannedRights.clone(this.B0.default_banned_rights);
            je0Var2.j(5L, this.B0.title, null, null);
            this.N0 = xg2.T(this.B0) && !this.B0.megagroup;
            TLRPC.Chat chat2 = this.B0;
            boolean z2 = chat2.forum;
            this.J0 = z2;
            this.L0 = chat2.forum_tabs;
            this.M0 = chat2.forum_sidebar;
            if (j2 == 0) {
                if (!z2) {
                    TLRPC.ChatFull chatFull = this.C0;
                }
                TLRPC.ChatFull chatFull2 = this.C0;
                if (chatFull2 != null) {
                }
                this.K0 = z;
                getNotificationCenter().b(this, q28.V);
                getNotificationCenter().b(this, q28.A5);
                getNotificationCenter().b(this, q28.g5);
                getNotificationCenter().b(this, q28.S3);
            }
            z = false;
            this.K0 = z;
            getNotificationCenter().b(this, q28.V);
            getNotificationCenter().b(this, q28.A5);
            getNotificationCenter().b(this, q28.g5);
            getNotificationCenter().b(this, q28.S3);
        } else {
            je0Var2.j(5L, this.H0.first_name, null, null);
            this.N0 = false;
            this.J0 = false;
            this.L0 = false;
            this.M0 = false;
            this.K0 = false;
            getNotificationCenter().b(this, q28.G0);
            if (this.H0.bot) {
                getNotificationCenter().b(this, q28.I3);
            }
        }
        c06 c06Var2 = this.s;
        c06Var2.a = this;
        c06Var2.b = this;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, q28.A1);
        getNotificationCenter().b(this, q28.d1);
        if (this.C0 != null) {
            u0();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        c06 c06Var = this.s;
        if (c06Var != null) {
            c06Var.c();
        }
        if (this.B0 != null) {
            getNotificationCenter().n(this, q28.V);
            getNotificationCenter().n(this, q28.A5);
            getNotificationCenter().n(this, q28.g5);
            getNotificationCenter().n(this, q28.S3);
        } else {
            getNotificationCenter().n(this, q28.G0);
            if (this.H0.bot) {
                getNotificationCenter().n(this, q28.I3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, q28.A1);
        getNotificationCenter().n(this, q28.d1);
        a14 a14Var = this.w;
        if (a14Var != null) {
            a14Var.q();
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
            ((pn) obj).n(null);
        }
        a14 a14Var = this.w;
        if (a14Var != null) {
            a14Var.u();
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
        a14 a14Var = this.w;
        if (a14Var != null) {
            a14Var.v();
            this.w.getEditText().requestFocus();
        }
        B0();
        an.a3(getParentActivity(), this.classGuid);
        C0(true, true);
        this.s.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.I;
            if (editTextBoldCursor != null) {
                hrd.l(editTextBoldCursor, 30, fqd.A6, null);
            }
            ee0 ee0Var = this.e;
            if (ee0Var != null) {
                ee0Var.invalidate();
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void p0(FrameLayout frameLayout, View view) {
        if (!this.K0) {
            TLRPC.ChatFull chatFull = this.C0;
            w51.b0(this).Q(R.raw.topics, 36, (chatFull == null || chatFull.linked_chat_id == 0) ? an.X2(oo6.G(getMessagesController().r4.E1.f(), "ChannelTopicsForbidden", new Object[0])) : an.X2(oo6.M0(2131752205, "ChannelTopicsDiscussionForbidden"))).j();
            try {
                frameLayout.performHapticFeedback(3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        long j = -this.A0;
        ba4 ba4Var = new ba4(null);
        ba4Var.a = j;
        ba4Var.setResourceProvider(this.resourceProvider);
        boolean z = this.J0;
        boolean z2 = this.L0;
        boolean z3 = this.M0;
        kr0 kr0Var = new kr0(this, view, (byte) 1);
        ba4Var.c = z;
        ba4Var.d = z2;
        ba4Var.e = z3;
        ba4Var.h = kr0Var;
        presentFragment(ba4Var);
    }

    public final void q0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.I0.bot_info.verifier_settings;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        Bundle k = jl4.k(16, "onlySelect", "dialogsType", true);
        k.putBoolean("resetDelegate", false);
        yp3 yp3Var = new yp3(k);
        yp3Var.setCurrentAccount(i);
        yp3Var.H2 = new ah(yp3Var, i, this.G0, botVerifierSettings);
        T.presentFragment(yp3Var);
    }

    public final void r0(long j, long j2) {
        wp7.w1(this.currentAccount).d3(j, j2, true, false, new gc2(this, (byte) 1));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        c06 c06Var = this.s;
        if (c06Var != null) {
            c06Var.f = bundle.getString("path");
        }
    }

    public final /* synthetic */ void s0() {
        this.T0 = true;
        q28 f = q28.f(this.currentAccount);
        int i = wp7.A5;
        f.k(2, 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        c06 c06Var = this.s;
        if (c06Var != null && (str = c06Var.f) != null) {
            bundle.putString("path", str);
        }
        a14 a14Var = this.w;
        if (a14Var != null) {
            String obj = a14Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        this.z0 = null;
        long j = this.G0;
        if (j == 0) {
            wp7.w1(this.currentAccount).z(this.A0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            ufd ufdVar = new ufd();
            ufdVar.bot = getMessagesController().s1(j);
            ufdVar.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(ufdVar, new sc2(this, (byte) 2));
        }
        A0(false, true);
        ee0 ee0Var = this.e;
        Object obj = this.H0;
        if (obj == null) {
            obj = this.B0;
        }
        ee0Var.m(null, null, this.r, obj);
        this.W0.I(0);
        this.g0.e.d();
    }

    public final void u0() {
        c5d c5dVar = new c5d();
        c5dVar.peer = getMessagesController().n1(-this.A0);
        c5dVar.admin_id = getMessagesController().u1(getUserConfig().f());
        c5dVar.limit = 0;
        getConnectionsManager().sendRequest(c5dVar, new sc2(this, (byte) 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        this.s.n(this.z0 != null, new uc2(this, (byte) 0), new n1(this, (byte) 18), 0);
        this.W0.I(0);
        this.W0.L(43);
        this.g0.e.d();
    }

    public final void w0() {
        a14 a14Var;
        String str;
        String str2;
        if (this.S0 || (a14Var = this.w) == null) {
            return;
        }
        if (a14Var.a.length() == 0) {
            Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
            if (vibrator != null) {
                vibrator.vibrate(200L);
            }
            an.E3(this.w);
            return;
        }
        this.S0 = true;
        byte b = 20;
        String str3 = "";
        if (this.H0 != null) {
            kwc kwcVar = new kwc();
            kwcVar.bot = getMessagesController().u1(this.H0);
            kwcVar.lang_code = "";
            if (!this.H0.first_name.equals(this.w.getText().toString())) {
                kwcVar.name = this.w.getText().toString();
            }
            TLRPC.UserFull userFull = this.I0;
            if (userFull != null && (str2 = userFull.about) != null) {
                str3 = str2;
            }
            EditTextBoldCursor editTextBoldCursor = this.I;
            if (editTextBoldCursor != null && !str3.equals(editTextBoldCursor.getText().toString())) {
                kwcVar.about = this.I.getText().toString();
            }
            this.b = new df(3, null, getParentActivity());
            this.b.setOnCancelListener(new xv0(this, getConnectionsManager().sendRequest(kwcVar, new jn(this, kwcVar, b)), (byte) 4));
            this.b.show();
            return;
        }
        byte b2 = 6;
        if (!xg2.T(this.B0) && (!this.O0 || this.J0)) {
            getMessagesController().R(getParentActivity(), this.A0, this, new tc2(this, b2), null);
            return;
        }
        if (this.C0 != null && xg2.T(this.B0)) {
            TLRPC.ChatFull chatFull = this.C0;
            boolean z = chatFull.hidden_prehistory;
            boolean z2 = this.O0;
            if (z != z2) {
                chatFull.hidden_prehistory = z2;
                getMessagesController().w5(this.A0, this.O0);
            }
        }
        if (this.s.g()) {
            this.R0 = true;
            df dfVar = new df(3, null, getParentActivity());
            this.b = dfVar;
            dfVar.setOnCancelListener(new tu0(this, b2));
            this.b.show();
            return;
        }
        if (!this.B0.title.equals(this.w.getText().toString())) {
            getMessagesController().A(this.A0, this.w.getText().toString(), null);
        }
        TLRPC.ChatFull chatFull2 = this.C0;
        if (chatFull2 != null && (str = chatFull2.about) != null) {
            str3 = str;
        }
        EditTextBoldCursor editTextBoldCursor2 = this.I;
        if (editTextBoldCursor2 != null && !str3.equals(editTextBoldCursor2.getText().toString())) {
            wp7 messagesController = getMessagesController();
            long j = this.A0;
            String obj = this.I.getText().toString();
            TLRPC.ChatFull chatFull3 = this.C0;
            messagesController.getClass();
            j3d j3dVar = new j3d();
            j3dVar.peer = messagesController.n1(-j);
            j3dVar.about = obj;
            messagesController.getConnectionsManager().sendRequest(j3dVar, new oi5(messagesController, chatFull3, obj, b), 64);
        }
        boolean z3 = this.J0;
        TLRPC.Chat chat = this.B0;
        boolean z4 = chat.forum;
        if (z3 != z4 || this.L0 != chat.forum_tabs || this.M0 != chat.forum_sidebar) {
            boolean z5 = this.L0 != chat.forum_tabs;
            boolean z6 = this.M0 != chat.forum_sidebar;
            boolean z7 = z3 != z4;
            getMessagesController().v5(this.A0, this.J0, this.L0, this.M0);
            if (this.J0 && !this.L0 && (z7 || z5)) {
                List fragmentStack = getParentLayout().getFragmentStack();
                for (int i = 0; i < fragmentStack.size(); i++) {
                    if ((fragmentStack.get(i) instanceof qx1) && ((qx1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.A0) {
                        ((ActionBarLayout) getParentLayout()).a0(i);
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.A0);
                        ww5 parentLayout = getParentLayout();
                        HashSet hashSet = h2e.v1;
                        ((ActionBarLayout) parentLayout).b(i, h2e.N0(getMessagesController(), getMessagesStorage(), bundle));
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
        mz5 m;
        if (this.e == null || this.T0) {
            return;
        }
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.A0));
        TLRPC.User b2 = this.G0 == 0 ? null : getMessagesController().b2(Long.valueOf(this.G0));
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
                m = mz5.m(this.currentAccount, 1, b2);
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
                m = mz5.m(this.currentAccount, 1, b2);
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
                this.g0.o(R.drawable.msg_addphoto, oo6.M0(2131752137, "ChatSetNewPhoto"), true);
            } else {
                this.g0.o(R.drawable.msg_addphoto, oo6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
            }
            if (this.W0 == null) {
                this.W0 = new qi9(R.raw.camera_outline, an.M(50.0f), an.M(50.0f), false, null);
            }
            this.g0.e.setTranslationX(-an.M(8.0f));
            this.g0.e.setAnimation(this.W0);
        }
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().s();
        }
        if (this.e0 != null && getMessagesController().r4.S2.f && xg2.V(this.B0)) {
            this.e0.setVisibility(0);
        }
    }

    public final void y0(TLRPC.ChatFull chatFull) {
        pn m;
        this.C0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.B0;
            if (chat == null) {
                chat = getMessagesController().O0(Long.valueOf(this.A0));
                this.B0 = chat;
            }
            this.O0 = !xg2.T(chat) || this.C0.hidden_prehistory;
            this.P0 = this.C0.available_reactions;
            this.U0.clear();
            ArrayList arrayList = this.U0;
            TLRPC.Chat chat2 = this.B0;
            TLRPC.ChatFull chatFull2 = this.C0;
            ArrayList arrayList2 = new ArrayList();
            if (chatFull2 != null && xg2.V(chat2)) {
                x0c x0cVar = chatFull2.available_reactions;
                if (x0cVar instanceof a1c) {
                    ArrayList<TLRPC.Reaction> arrayList3 = ((a1c) x0cVar).reactions;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        TLRPC.Reaction reaction = arrayList3.get(i);
                        i++;
                        TLRPC.Reaction reaction2 = reaction;
                        if (reaction2 instanceof TLRPC.TL_reactionEmoji) {
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) c57.e0(aee.w0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                m = pn.l(aee.w0, pn.f(), tL_availableReaction.activate_animation);
                            }
                        } else {
                            m = reaction2 instanceof TLRPC.TL_reactionCustomEmoji ? pn.m(aee.w0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, pn.f()) : null;
                        }
                        if (m != null) {
                            arrayList2.add(m);
                            m.a(null);
                        }
                    }
                } else if (x0cVar instanceof y0c) {
                    ArrayList arrayList4 = c57.e0(aee.w0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            pn l = pn.l(aee.w0, pn.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.e0 != null && getMessagesController().r4.S2.f && xg2.V(this.B0)) {
                this.e0.setVisibility(0);
            }
        }
        l0();
    }

    public final void z0(TLRPC.UserFull userFull) {
        TL_bots.BotInfo botInfo;
        TL_bots.BotInfo botInfo2;
        this.I0 = userFull;
        if (userFull != null) {
            if (this.H0 == null) {
                long j = this.G0;
                this.H0 = j == 0 ? null : getMessagesController().b2(Long.valueOf(j));
            }
            ymd ymdVar = this.s0;
            if (ymdVar != null) {
                ymdVar.h(45, this.I0 == null, true);
                TLRPC.UserFull userFull2 = this.I0;
                if (userFull2 != null) {
                    this.s0.w(userFull2.starref_program == null ? oo6.M0(2131754330, null) : String.format(Locale.US, "%.1f%%", Float.valueOf(r6.commission_permille / 10.0f)), false);
                }
            }
            ymd ymdVar2 = this.y0;
            if (ymdVar2 != null) {
                TLRPC.UserFull userFull3 = this.I0;
                ymdVar2.setVisibility((userFull3 == null || (botInfo2 = userFull3.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            }
            ond ondVar = this.x0;
            if (ondVar != null) {
                TLRPC.UserFull userFull4 = this.I0;
                ondVar.setVisibility((userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            }
        }
    }

    @Override // b06
    public final void a0() {
    }
}
