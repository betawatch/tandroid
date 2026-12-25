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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_bots_setBotInfo;
import org.telegram.tlgen.TLMethod_messages_editChatAbout;
import org.telegram.tlgen.TLMethod_messages_getExportedChatInvites;
import org.telegram.tlgen.TLMethod_photos_updateProfilePhoto;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class id2 extends e implements h06, r28 {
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
    public qua K;
    public boolean K0;
    public w3c L;
    public boolean L0;
    public w3c M;
    public boolean M0;
    public w3c N;
    public boolean N0;
    public w3c O;
    public boolean O0;
    public w3c P;
    public TLRPC.ChatReactions P0;
    public fj8 Q;
    public TL_stories.TL_premium_boostsStatus Q0;
    public w3c R;
    public boolean R0;
    public w3c S;
    public boolean S0;
    public w3c T;
    public boolean T0;
    public m4c U;
    public final ArrayList U0;
    public w3c V;
    public final ed2 V0;
    public LinearLayout W;
    public vi9 W0;
    public LinearLayout X;
    public ValueAnimator X0;
    public w3c Y;
    public w3c Z;
    public y3b a;
    public w3c a0;
    public ef b;
    public w3c b0;
    public UndoView c;
    public w3c c0;
    public LinearLayout d;
    public w3c d0;
    public ge0 e;
    public w3c e0;
    public cb1 f;
    public w3c f0;
    public fd2 g0;
    public AnimatorSet h;
    public FrameLayout h0;
    public u5c i0;
    public w3c j0;
    public w3c k0;
    public qs2 l0;
    public m4c m0;
    public RadialProgressView n;
    public w3c n0;
    public m4c o0;
    public w3c p0;
    public w3c q0;
    public final le0 r;
    public w3c r0;
    public final i06 s;
    public w3c s0;
    public w3c t0;
    public w3c u0;
    public w3c v0;
    public e14 w;
    public m4c w0;
    public t1 x;
    public m4c x0;
    public tfa y;
    public w3c y0;
    public TLRPC.FileLocation z0;

    public id2(Bundle bundle) {
        super(bundle);
        this.U0 = new ArrayList();
        this.V0 = new ed2(this);
        this.r = new le0((z6c) null);
        this.A0 = bundle.getLong("chat_id", 0L);
        this.G0 = bundle.getLong("user_id", 0L);
        if (this.A0 == 0) {
            this.s = new i06(0, false, false);
        } else {
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.A0));
            this.s = new i06((O0 == null || !fh2.V(O0)) ? 2 : 1, true, true);
        }
    }

    public static SpannableStringBuilder i0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        co4 co4Var = new co4(10);
        co4Var.a.setTypeface(cn.r1("fonts/num.otf"));
        co4Var.f = d7c.v0(null, d7c.uk, false);
        co4Var.n = false;
        spannableStringBuilder.setSpan(co4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public static String l0(TLRPC.User user) {
        String str = user.username;
        if (str != null) {
            return str;
        }
        ArrayList<TLRPC.TL_username> arrayList = user.usernames;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_username tL_username = arrayList.get(i);
            i++;
            TLRPC.TL_username tL_username2 = tL_username;
            if (tL_username2.active) {
                return tL_username2.username;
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.f, (Property<cb1, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.f, (Property<cb1, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new a8((byte) 15, (Object) this, z));
        this.h.start();
    }

    public final void B0() {
        w3c w3cVar;
        w3c w3cVar2;
        wj8 wj8Var;
        int u0;
        ArrayList<Integer> arrayList;
        fj8 fj8Var = this.Q;
        if (fj8Var != null) {
            TLRPC.Chat chat = this.B0;
            w3c w3cVar3 = this.S;
            boolean z = (w3cVar3 != null && w3cVar3.getVisibility() == 0) || ((w3cVar = this.V) != null && w3cVar.getVisibility() == 0) || ((fh2.n0(this.B0) && fh2.N(this.B0)) || ((w3cVar2 = this.R) != null && w3cVar2.getVisibility() == 0));
            Paint paint = fj8Var.n;
            int i = fj8Var.a;
            z6c z6cVar = fj8Var.d;
            if (chat != null) {
                fj8Var.w = z;
                fj8Var.r = new t3c(s24.m(chat.title, d7c.i2.getFontMetricsInt(), false, null, 0), 13.0f, cn.o());
                wj8 wj8Var2 = fj8Var.x;
                if (wj8Var2 != null) {
                    wj8Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i2 = wj8.j;
                    int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
                    wj8Var = new wj8(i3, i3, i3, tL_emojiStatusCollectible.document_id);
                    fj8Var.x = wj8Var;
                } else {
                    if (fh2.I(chat) >= 0) {
                        wj8 c = wj8.c(i, fh2.I(chat));
                        c.a = cn.M(11.0f);
                        c.d();
                        wj8Var = c;
                    } else {
                        wj8Var = null;
                    }
                    fj8Var.x = wj8Var;
                }
                if (wj8Var != null) {
                    wj8Var.e(fj8Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    boolean a = z6cVar != null ? z6cVar.a() : d7c.I.o();
                    int i4 = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
                    if (!a || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    int intValue = arrayList.get(0).intValue() | (-16777216);
                    int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
                    int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
                    fj8Var.r.m(i4);
                    paint.setColor(d7c.q1(0.1f, i4));
                    wj8 wj8Var3 = new wj8(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
                    wj8Var3.a = cn.M(11.0f);
                    wj8Var3.d();
                    fj8Var.y = wj8Var3;
                    wj8Var3.e(fj8Var);
                    return;
                }
                int F = fh2.F(chat);
                if (F < 7) {
                    int i5 = d7c.l8[F];
                    fj8Var.s = i5;
                    u0 = d7c.u0(i5, z6cVar);
                } else {
                    tp7 tp7Var = cq7.w1(yuc.w0).K3;
                    sp7 d = tp7Var != null ? tp7Var.d(F) : null;
                    if (d != null) {
                        fj8Var.s = -1;
                        u0 = d.f();
                    } else {
                        int i6 = d7c.l8[0];
                        fj8Var.s = i6;
                        u0 = d7c.u0(i6, z6cVar);
                    }
                }
                fj8Var.r.m(u0);
                paint.setColor(d7c.q1(0.1f, u0));
                wj8 a2 = wj8.a(i, F);
                a2.a = cn.M(11.0f);
                a2.d();
                fj8Var.y = a2;
                a2.e(fj8Var);
            }
        }
    }

    @Override // h06
    public final boolean C() {
        return false;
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
        w3c w3cVar;
        w3c w3cVar2;
        w3c w3cVar3;
        w3c w3cVar4;
        String str3;
        int i7;
        w3c w3cVar5;
        w3c w3cVar6;
        w3c w3cVar7;
        w3c w3cVar8;
        w3c w3cVar9;
        TLRPC.Chat O0;
        if (z && (O0 = getMessagesController().O0(Long.valueOf(this.A0))) != null) {
            this.B0 = O0;
        }
        boolean t0 = fh2.t0(this.B0);
        m4c m4cVar = this.U;
        if (m4cVar != null) {
            m4cVar.setVisibility((this.M == null && this.N == null && ((w3cVar7 = this.O) == null || w3cVar7.getVisibility() != 0) && (((w3cVar8 = this.S) == null || w3cVar8.getVisibility() != 0) && ((w3cVar9 = this.L) == null || w3cVar9.getVisibility() != 0))) ? 8 : 0);
        }
        w3c w3cVar10 = this.d0;
        if (w3cVar10 != null) {
            w3cVar10.setVisibility(fh2.T(this.B0) ? 0 : 8);
        }
        w3c w3cVar11 = this.O;
        if (w3cVar11 != null) {
            TLRPC.ChatFull chatFull2 = this.C0;
            if (chatFull2 == null || (!this.N0 && chatFull2.linked_chat_id == 0)) {
                w3cVar11.setVisibility(8);
            } else {
                w3cVar11.setVisibility(0);
                if (this.C0.linked_chat_id == 0) {
                    this.O.u(uo6.M0(2131751312, "Discussion"), uo6.M0(2131751304, "DiscussionInfoShort"), false, R.drawable.msg_discuss, true);
                } else {
                    TLRPC.Chat O02 = getMessagesController().O0(Long.valueOf(this.C0.linked_chat_id));
                    if (O02 == null) {
                        this.O.setVisibility(8);
                    } else if (this.N0) {
                        String K = fh2.K(O02, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        w3c w3cVar12 = this.O;
                        if (isEmpty) {
                            w3cVar12.u(uo6.M0(2131751312, "Discussion"), O02.title, false, R.drawable.msg_discuss, true);
                        } else {
                            w3cVar12.u(uo6.M0(2131751312, "Discussion"), y50.i("@", K), false, R.drawable.msg_discuss, true);
                        }
                    } else {
                        String K2 = fh2.K(O02, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        w3c w3cVar13 = this.O;
                        if (isEmpty2) {
                            String M02 = uo6.M0(2131748522, "LinkedChannel");
                            String str4 = O02.title;
                            w3c w3cVar14 = this.V;
                            w3cVar13.u(M02, str4, false, R.drawable.msg_channel, w3cVar14 != null && w3cVar14.getVisibility() == 0);
                        } else {
                            String M03 = uo6.M0(2131748522, "LinkedChannel");
                            String i8 = y50.i("@", K2);
                            w3c w3cVar15 = this.V;
                            w3cVar13.u(M03, i8, false, R.drawable.msg_channel, w3cVar15 != null && w3cVar15.getVisibility() == 0);
                        }
                    }
                }
            }
        }
        w3c w3cVar16 = this.L;
        if (w3cVar16 != null) {
            TLRPC.ChatFull chatFull3 = this.C0;
            if (chatFull3 == null || !chatFull3.can_set_location) {
                w3cVar16.setVisibility(8);
            } else {
                w3cVar16.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.C0.location;
                boolean z4 = channelLocation instanceof TLRPC.TL_channelLocation;
                w3c w3cVar17 = this.L;
                if (z4) {
                    w3cVar17.q(uo6.M0(2131753914, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    w3cVar17.q(uo6.M0(2131753914, "AttachLocation"), "Unknown address", z2, true);
                }
            }
        }
        if (this.M != null) {
            TLRPC.ChatFull chatFull4 = this.C0;
            if (chatFull4 == null || !(chatFull4.location instanceof TLRPC.TL_channelLocation)) {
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
                    M0 = uo6.M0(i7, str3);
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
                    M0 = uo6.M0(i6, str2);
                }
                String str5 = M0;
                boolean z6 = this.N0;
                w3c w3cVar18 = this.M;
                if (z6) {
                    String M04 = uo6.M0(2131752201, "ChannelType");
                    w3c w3cVar19 = this.S;
                    w3cVar18.u(M04, str5, false, R.drawable.msg_channel, (w3cVar19 != null && w3cVar19.getVisibility() == 0) || ((w3cVar3 = this.O) != null && w3cVar3.getVisibility() == 0) || ((w3cVar4 = this.V) != null && w3cVar4.getVisibility() == 0));
                } else {
                    String M05 = uo6.M0(2131749034, "GroupType");
                    w3c w3cVar20 = this.S;
                    w3cVar18.u(M05, str5, false, R.drawable.msg_groups, (w3cVar20 != null && w3cVar20.getVisibility() == 0) || ((w3cVar = this.O) != null && w3cVar.getVisibility() == 0) || ((w3cVar2 = this.V) != null && w3cVar2.getVisibility() == 0));
                }
            } else {
                String M06 = !t0 ? uo6.M0(2131743378, "TypeLocationGroupEdit") : String.format(y50.k(new StringBuilder("https://"), getMessagesController().S2, "/%s"), fh2.K(this.B0, false));
                w3c w3cVar21 = this.M;
                String M07 = uo6.M0(2131743379, "TypeLocationGroup");
                w3c w3cVar22 = this.S;
                w3cVar21.u(M07, M06, false, R.drawable.msg_channel, (w3cVar22 != null && w3cVar22.getVisibility() == 0) || ((w3cVar5 = this.O) != null && w3cVar5.getVisibility() == 0) || ((w3cVar6 = this.V) != null && w3cVar6.getVisibility() == 0));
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
            this.S.u(uo6.M0(2131752153, "ChatHistoryShort"), uo6.M0(i5, str), z2, R.drawable.msg_discuss, this.V != null);
            this.S.setEnabled(!this.J0);
            boolean z7 = (this.J0 || t0 || ((chatFull = this.C0) != null && (chatFull.linked_chat_id != 0 || (chatFull.location instanceof TLRPC.TL_channelLocation)))) ? false : true;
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
                w3c w3cVar23 = this.S;
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(w3cVar23.getAlpha(), z7 ? 1.0f : 0.0f);
                    this.X0 = ofFloat;
                    ofFloat.addUpdateListener(new gm(this, arrayList, (byte) 9));
                    this.X0.addListener(new qy(this, z7, arrayList, b));
                    this.X0.setDuration(320L);
                    this.X0.setInterpolator(k93.h);
                    this.X0.start();
                } else {
                    w3cVar23.setAlpha(z7 ? 1.0f : 0.0f);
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
                w3c w3cVar24 = this.Z;
                if (w3cVar24 != null) {
                    if (w3cVar24.getParent() == null) {
                        i = 0;
                        this.W.addView(this.Z, this.W.indexOfChild(this.Y) + 1, eff.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    this.Z.setVisibility(this.C0.requests_pending > 0 ? i : 8);
                } else {
                    i = 0;
                }
                if (!this.N0 || fh2.Y(this.B0)) {
                    boolean T = fh2.T(this.B0);
                    w3c w3cVar25 = this.Y;
                    if (T) {
                        CharSequence M08 = uo6.M0(2131752308, "ChannelMembers");
                        Object[] objArr = new Object[1];
                        objArr[i] = Integer.valueOf(this.C0.participants_count);
                        w3cVar25.u(M08, String.format("%d", objArr), false, R.drawable.msg_groups, true);
                    } else {
                        CharSequence M09 = uo6.M0(2131752308, "ChannelMembers");
                        Object[] objArr2 = new Object[1];
                        objArr2[i] = Integer.valueOf(this.C0.participants.participants.size());
                        w3cVar25.u(M09, String.format("%d", objArr2), false, R.drawable.msg_groups, this.Z.getVisibility() == 0 ? 1 : i);
                    }
                    TLRPC.Chat chat = this.B0;
                    if (!chat.gigagroup || fh2.Y(chat)) {
                        int i13 = this.J0 ? 16 : 15;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.B0.default_banned_rights;
                        if (tL_chatBannedRights != null) {
                            int i14 = !tL_chatBannedRights.send_plain ? 1 : 0;
                            if (!tL_chatBannedRights.edit_rank) {
                                i14++;
                            }
                            i2 = ok2.w0(tL_chatBannedRights) + i14;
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
                        w3c w3cVar26 = this.c0;
                        String M010 = uo6.M0(2131752262, null);
                        Integer valueOf = Integer.valueOf(i2);
                        Integer valueOf2 = Integer.valueOf(i3);
                        Object[] objArr3 = new Object[2];
                        objArr3[i] = valueOf;
                        objArr3[1] = valueOf2;
                        w3cVar26.u(M010, String.format("%d/%d", objArr3), z2, R.drawable.msg_permissions, true);
                        z3 = z2;
                    } else {
                        w3c w3cVar27 = this.c0;
                        CharSequence M011 = uo6.M0(2131752389, null);
                        TLRPC.ChatFull chatFull5 = this.C0;
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                        CharSequence format = String.format("%d", objArr4);
                        w3c w3cVar28 = this.d0;
                        w3cVar27.u(M011, format, false, R.drawable.msg_user_remove, (w3cVar28 == null || w3cVar28.getVisibility() != 0) ? i : 1);
                        z3 = z2;
                    }
                    w3c w3cVar29 = this.Z;
                    if (w3cVar29 != null) {
                        CharSequence M012 = uo6.M0(2131748274, "MemberRequests");
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(this.C0.requests_pending);
                        CharSequence format2 = String.format("%d", objArr5);
                        w3c w3cVar30 = this.d0;
                        w3cVar29.u(M012, format2, false, R.drawable.msg_requests, (w3cVar30 == null || w3cVar30.getVisibility() != 0) ? i : 1);
                    }
                } else {
                    w3c w3cVar31 = this.Y;
                    String M013 = uo6.M0(2131752214, "ChannelSubscribers");
                    Object[] objArr6 = new Object[1];
                    objArr6[i] = Integer.valueOf(this.C0.participants_count);
                    w3cVar31.u(M013, String.format("%d", objArr6), false, R.drawable.msg_groups, true);
                    w3c w3cVar32 = this.c0;
                    CharSequence M014 = uo6.M0(2131752389, null);
                    TLRPC.ChatFull chatFull6 = this.C0;
                    Object[] objArr7 = new Object[1];
                    objArr7[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                    CharSequence format3 = String.format("%d", objArr7);
                    w3c w3cVar33 = this.d0;
                    w3cVar32.u(M014, format3, false, R.drawable.msg_user_remove, (w3cVar33 == null || w3cVar33.getVisibility() != 0) ? i : 1);
                    z3 = z2;
                }
                w3c w3cVar34 = this.b0;
                String M015 = uo6.M0(2131752454, "ChannelAdministrators");
                boolean T2 = fh2.T(this.B0);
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
                w3cVar34.u(M015, String.format("%d", objArr8), false, R.drawable.msg_admins, true);
            } else {
                z3 = z2;
                i = 0;
                if (!this.N0 || fh2.Y(this.B0)) {
                    w3c w3cVar35 = this.Y;
                    String M016 = uo6.M0(2131752308, "ChannelMembers");
                    w3c w3cVar36 = this.d0;
                    w3cVar35.o(R.drawable.msg_groups, M016, w3cVar36 != null && w3cVar36.getVisibility() == 0);
                    boolean z10 = this.B0.gigagroup;
                    w3c w3cVar37 = this.c0;
                    if (z10) {
                        String M017 = uo6.M0(2131752389, null);
                        w3c w3cVar38 = this.d0;
                        w3cVar37.o(R.drawable.msg_chats_remove, M017, w3cVar38 != null && w3cVar38.getVisibility() == 0);
                    } else {
                        w3cVar37.o(R.drawable.msg_permissions, uo6.M0(2131752262, null), true);
                    }
                } else {
                    this.Y.o(R.drawable.msg_groups, uo6.M0(2131752214, "ChannelSubscribers"), true);
                    w3c w3cVar39 = this.c0;
                    String M018 = uo6.M0(2131752389, null);
                    w3c w3cVar40 = this.d0;
                    w3cVar39.o(R.drawable.msg_chats_remove, M018, w3cVar40 != null && w3cVar40.getVisibility() == 0);
                }
                this.b0.o(R.drawable.msg_admins, uo6.M0(2131752454, "ChannelAdministrators"), true);
            }
            this.T.setVisibility(fh2.w(1, this.B0) ? i : 8);
            F0(z3);
            if (this.C0 == null || !fh2.y(3, this.B0) || (t0 && this.B0.creator)) {
                this.a0.setVisibility(8);
            } else {
                int i17 = this.C0.invitesCount;
                w3c w3cVar41 = this.a0;
                if (i17 > 0) {
                    w3cVar41.u(uo6.M0(2131748782, "InviteLinks"), Integer.toString(this.C0.invitesCount), false, R.drawable.msg_link2, true);
                } else {
                    w3cVar41.u(uo6.M0(2131748782, "InviteLinks"), "1", false, R.drawable.msg_link2, true);
                }
            }
        }
        if (this.P != null) {
            G0(null);
        }
    }

    public final void D0(boolean z) {
        eq3 eq3Var;
        wo3 wo3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof wx1) {
                    wx1 wx1Var = (wx1) fragmentStack.get(i);
                    if (wx1Var.getArguments().getLong("chat_id") == this.A0) {
                        ((ActionBarLayout) getParentLayout()).c0(wx1Var, false);
                        wx1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, wx1Var)) {
                            v28.e().j(wx1Var.oa);
                        }
                        if (z && !this.L0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.A0);
                            ((ActionBarLayout) getParentLayout()).b(i, new gjc(bundle));
                            i++;
                        }
                    }
                } else if (z && this.L0 && (fragmentStack.get(i) instanceof gjc)) {
                    gjc gjcVar = (gjc) fragmentStack.get(i);
                    if (gjcVar.e() != null && gjcVar.e().id == this.A0) {
                        ((ActionBarLayout) getParentLayout()).c0(gjcVar, false);
                        i--;
                    }
                } else if (z && this.L0 && (fragmentStack.get(i) instanceof eq3) && (eq3Var = (eq3) fragmentStack.get(i)) != null && (wo3Var = eq3Var.K3) != null && wo3Var.c()) {
                    eq3Var.K3.a();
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
            this.p0.u(uo6.M0(2131752948, null), "t.me/" + this.H0.username, false, R.drawable.msg_link2, true);
            return;
        }
        ArrayList<TLRPC.TL_username> arrayList = this.H0.usernames;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            TLRPC.TL_username tL_username = arrayList.get(i2);
            i2++;
            if (tL_username.active) {
                i++;
            }
        }
        this.p0.u(uo6.M0(2131752947, null), uo6.a0(null, null, 2131752946, Integer.valueOf(i), Integer.valueOf(this.H0.usernames.size())), false, R.drawable.msg_link2, true);
    }

    public final void F0(boolean z) {
        String str;
        String str2;
        int i;
        TLRPC.ChatFull P0 = getMessagesController().P0(this.A0);
        boolean V = fh2.V(this.B0);
        TLRPC.ChatReactions chatReactions = this.P0;
        if (chatReactions == null || (chatReactions instanceof TLRPC.TL_chatReactionsNone)) {
            String M0 = uo6.M0(2131745943, null);
            if (P0 == null || !P0.paid_reactions_available) {
                str = M0;
                this.T.u(uo6.M0(2131745951, null), str, z, R.drawable.msg_reactions2, true);
            }
            str2 = "1";
        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
            int i2 = 0;
            for (0; i < tL_chatReactionsSome.reactions.size(); i + 1) {
                TLRPC.Reaction reaction = tL_chatReactionsSome.reactions.get(i);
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
                str2 = i2 == 0 ? uo6.M0(2131745943, null) : String.valueOf(i2);
            } else {
                int min = Math.min(getMediaDataController().n.size(), i2);
                str2 = min == 0 ? uo6.M0(2131745943, null) : uo6.a0(null, null, 2131745948, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
            }
        } else {
            str2 = uo6.M0(2131745950, null);
        }
        str = str2;
        this.T.u(uo6.M0(2131745951, null), str, z, R.drawable.msg_reactions2, true);
    }

    public final void G0(Long l) {
        TLRPC.Chat chat = this.B0;
        if (chat == null || this.P == null) {
            return;
        }
        long j = 0;
        if (!(l != null ? l.longValue() >= 0 : chat.broadcast_messages_allowed)) {
            this.P.u(uo6.M0(2131746660, null), uo6.M0(2131746650, null), false, R.drawable.msg_markunread, true);
            return;
        }
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.B0.linked_monoforum_id));
        if (l != null) {
            j = l.longValue();
        } else if (O0 != null) {
            j = O0.send_paid_messages_stars;
        }
        this.P.u(uo6.M0(2131746660, null), eib.j1(false, uo6.a0(null, null, 2131746634, Long.valueOf(j)), 0.66f, null), false, R.drawable.msg_markunread, true);
    }

    @Override // h06
    public final void M(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // h06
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
        hashSet.add(Integer.valueOf(d7c.g6));
        hashSet.add(Integer.valueOf(d7c.qj));
        hashSet.add(Integer.valueOf(d7c.pj));
        hashSet.add(Integer.valueOf(d7c.oj));
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
    }

    @Override // h06
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cn.g3(new el1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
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
        final id2 id2Var;
        b8c b8cVar;
        int i3;
        int i4;
        Integer num2;
        boolean z;
        CharSequence j1;
        TL_bots.BotInfo botInfo;
        TL_bots.BotInfo botInfo2;
        TLRPC.Chat chat;
        TLRPC.User user;
        final id2 id2Var2;
        TLRPC.Chat chat2;
        TLRPC.ChatFull chatFull;
        long j;
        long j2;
        boolean z2;
        String format;
        int i5;
        boolean z3;
        w3c w3cVar;
        w3c w3cVar2;
        int i6;
        w3c w3cVar3;
        w3c w3cVar4;
        w3c w3cVar5;
        w3c w3cVar6;
        TLRPC.ChatFull chatFull2;
        int i7;
        Context context3;
        FrameLayout frameLayout;
        TLRPC.ChatFull chatFull3;
        final byte b = 1;
        setHasOwnBackground(true);
        e14 e14Var = this.w;
        if (e14Var != null) {
            e14Var.q();
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 25));
        e11 e11Var = new e11(this, context, (byte) 2);
        e11Var.setOnTouchListener(new v72((byte) 1));
        this.fragmentView = e11Var;
        t1 t1Var = new t1(context, (byte) 9);
        this.x = t1Var;
        tfa tfaVar = new tfa(context, this.x, this.resourceProvider, false);
        this.y = tfaVar;
        tfaVar.setFillViewport(true);
        this.y.setDrawBackground(true);
        e11Var.addView(this.y, eff.c(-1.0f, -1));
        this.y.addView(t1Var, new FrameLayout.LayoutParams(-1, -2));
        t1Var.setOrientation(1);
        this.simpleActionBar.setTitle(uo6.L0(2131752346));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = this.d;
        int i8 = d7c.X5;
        f8c.h(i8, null, linearLayout2);
        t1Var.addView(this.d, eff.o(-1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d.addView(frameLayout2, eff.o(-1, -2));
        byte b2 = 3;
        ge0 ge0Var = new ge0(b2, context, this);
        this.e = ge0Var;
        ge0Var.setRoundRadius(this.J0 ? cn.M(16.0f) : cn.M(32.0f));
        if (this.H0 != null || fh2.d(this.B0)) {
            ge0 ge0Var2 = this.e;
            boolean z4 = uo6.a0;
            frameLayout2.addView(ge0Var2, eff.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 8.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            cb1 cb1Var = new cb1(this, context, paint, b2);
            this.f = cb1Var;
            boolean z5 = uo6.a0;
            frameLayout2.addView(cb1Var, eff.d(64, 64.0f, (z5 ? 5 : 3) | 48, z5 ? 0.0f : 16.0f, 12.0f, z5 ? 16.0f : 0.0f, 8.0f));
            RadialProgressView radialProgressView = new RadialProgressView(context);
            this.n = radialProgressView;
            radialProgressView.setSize(cn.M(30.0f));
            this.n.setProgressColor(-1);
            this.n.setNoProgress(false);
            RadialProgressView radialProgressView2 = this.n;
            boolean z6 = uo6.a0;
            frameLayout2.addView(radialProgressView2, eff.d(64, 64.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 16.0f, 12.0f, z6 ? 16.0f : 0.0f, 8.0f));
            A0(false, false);
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: uc2
                public final /* synthetic */ id2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b;
                    tz5 tz5Var = null;
                    byte b4 = 4;
                    id2 id2Var3 = this.b;
                    switch (b3) {
                        case 0:
                            Bundle i9 = hd9.i(9, "chatMode");
                            i9.putLong("chat_id", id2Var3.A0);
                            i9.putLong("welcome_messages_chat_id", id2Var3.A0);
                            id2Var3.presentFragment(new wx1(i9));
                            break;
                        case 1:
                            ed2 ed2Var = id2Var3.V0;
                            long j3 = id2Var3.G0;
                            if (!id2Var3.s.g()) {
                                TLRPC.User b22 = j3 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j3));
                                if (b22 == null) {
                                    TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i10 = chatPhoto2.dc_id;
                                        if (i10 != 0) {
                                            chatPhoto2.photo_big.dc_id = i10;
                                        }
                                        TLRPC.ChatFull chatFull4 = id2Var3.C0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i11 = userProfilePhoto2.dc_id;
                                        if (i11 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i11;
                                        }
                                        PhotoViewer.r0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", id2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ok2 ok2Var = new ok2(bundle);
                            ok2Var.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", id2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ok2 ok2Var2 = new ok2(bundle2);
                            ok2Var2.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var2);
                            break;
                        case 4:
                            id2Var3.presentFragment(new lx0(id2Var3.A0));
                            break;
                        case 5:
                            id2Var3.presentFragment(new pj1(-id2Var3.A0));
                            break;
                        case 6:
                            id2Var3.presentFragment(new yi1(id2Var3.B0));
                            break;
                        case 7:
                            id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", id2Var3.G0);
                            id2Var3.presentFragment(new yh1(bundle3));
                            break;
                        case 9:
                            id2Var3.presentFragment(new fc(id2Var3.G0));
                            break;
                        case 10:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                            break;
                        case 11:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                            break;
                        case 12:
                            id2Var3.v0();
                            break;
                        case 13:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                            break;
                        case 14:
                            id2Var3.p0();
                            break;
                        case 15:
                            id2 id2Var4 = this.b;
                            el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(id2Var3)) {
                                bq6 bq6Var = new bq6(4);
                                bq6Var.p0 = -id2Var3.A0;
                                TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                id2Var3.presentFragment(bq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j4 = id2Var3.A0;
                            w3c w3cVar7 = id2Var3.L;
                            xd2 xd2Var = new xd2(j4, w3cVar7 != null && w3cVar7.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = id2Var3.C0;
                            xd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xd2Var.k0(false);
                                }
                            }
                            id2Var3.presentFragment(xd2Var);
                            break;
                        case 18:
                            xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                            xd2Var2.u0 = true;
                            id2Var3.presentFragment(xd2Var2);
                            break;
                        case 19:
                            long j5 = id2Var3.A0;
                            se2 se2Var = new se2(null);
                            se2Var.w = new ArrayList();
                            se2Var.S = false;
                            se2Var.T = false;
                            se2Var.I = j5;
                            TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                            se2Var.f = O02;
                            se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                            se2Var.h = id2Var3.C0;
                            id2Var3.presentFragment(se2Var);
                            break;
                        case 20:
                            kz8 kz8Var = new kz8(id2Var3.A0);
                            kz8Var.s = new ad2(id2Var3, b4);
                            id2Var3.presentFragment(kz8Var);
                            break;
                        case 21:
                            id2Var3.m0();
                            break;
                        case 22:
                            mo5 mo5Var = new mo5(-id2Var3.B0.id);
                            mo5Var.c = id2Var3.Q0;
                            mo5Var.p0 = id2Var3;
                            id2Var3.presentFragment(mo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", id2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                            ok2 ok2Var3 = new ok2(bundle4);
                            ok2Var3.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var3);
                            break;
                        case 24:
                            nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = id2Var3.C0;
                            nx6Var.t0(chatFull7, chatFull7.exported_invite);
                            id2Var3.presentFragment(nx6Var);
                            break;
                        default:
                            if (!fh2.V(id2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", id2Var3.A0);
                                ph2 ph2Var = new ph2(bundle5);
                                TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                ph2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ph2Var.a == null) {
                                        ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                    }
                                    ph2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ph2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ph2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ph2Var.w = (byte) 1;
                                    }
                                }
                                id2Var3.presentFragment(ph2Var);
                                break;
                            } else {
                                id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                break;
                            }
                    }
                }
            });
        } else {
            ge0 ge0Var3 = this.e;
            boolean z7 = uo6.a0;
            frameLayout2.addView(ge0Var3, eff.d(64, 64.0f, (z7 ? 5 : 3) | 48, z7 ? 0.0f : 16.0f, 12.0f, z7 ? 16.0f : 0.0f, 12.0f));
        }
        e14 e14Var2 = new e14(context, e11Var, this);
        this.w = e14Var2;
        long j3 = this.G0;
        if (j3 != 0) {
            r22 = 0;
            e14Var2.setHint(uo6.L0(2131752967));
        } else if (this.N0) {
            e14Var2.setHint(uo6.M0(2131751047, "EnterChannelName"));
            r22 = false;
        } else {
            e14Var2.setHint(uo6.M0(2131749064, "GroupName"));
            r22 = false;
        }
        e14 e14Var3 = this.w;
        TLRPC.Chat chat3 = this.B0;
        e14Var3.setEnabled((chat3 != null || fh2.d(chat3)) ? true : r22);
        e14 e14Var4 = this.w;
        e14Var4.setFocusable(e14Var4.isEnabled());
        this.w.getEditText().addTextChangedListener(new d7(this, (byte) 10));
        InputFilter[] inputFilterArr = new InputFilter[1];
        inputFilterArr[r22] = new InputFilter.LengthFilter(128);
        this.w.setFilters(inputFilterArr);
        e14 e14Var5 = this.w;
        boolean z8 = uo6.a0;
        frameLayout2.addView(e14Var5, eff.d(-1, -2.0f, 16, z8 ? 5.0f : 96.0f, 0.0f, z8 ? 96.0f : 5.0f, 0.0f));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.H = linearLayout3;
        linearLayout3.setOrientation(1);
        t1Var.addView(this.H, eff.o(-1, -2));
        final byte b3 = 12;
        if (this.H0 != null || fh2.d(this.B0)) {
            fd2 fd2Var = new fd2(context);
            this.g0 = fd2Var;
            f8c.Q(fd2Var, d7c.L0(r22), null, f8c.M(d7c.c6));
            this.g0.g(d7c.p6, d7c.o6);
            this.g0.setOnClickListener(new View.OnClickListener(this) { // from class: uc2
                public final /* synthetic */ id2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    tz5 tz5Var = null;
                    byte b4 = 4;
                    id2 id2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i9 = hd9.i(9, "chatMode");
                            i9.putLong("chat_id", id2Var3.A0);
                            i9.putLong("welcome_messages_chat_id", id2Var3.A0);
                            id2Var3.presentFragment(new wx1(i9));
                            break;
                        case 1:
                            ed2 ed2Var = id2Var3.V0;
                            long j32 = id2Var3.G0;
                            if (!id2Var3.s.g()) {
                                TLRPC.User b22 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i10 = chatPhoto2.dc_id;
                                        if (i10 != 0) {
                                            chatPhoto2.photo_big.dc_id = i10;
                                        }
                                        TLRPC.ChatFull chatFull4 = id2Var3.C0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i11 = userProfilePhoto2.dc_id;
                                        if (i11 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i11;
                                        }
                                        PhotoViewer.r0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", id2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ok2 ok2Var = new ok2(bundle);
                            ok2Var.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", id2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ok2 ok2Var2 = new ok2(bundle2);
                            ok2Var2.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var2);
                            break;
                        case 4:
                            id2Var3.presentFragment(new lx0(id2Var3.A0));
                            break;
                        case 5:
                            id2Var3.presentFragment(new pj1(-id2Var3.A0));
                            break;
                        case 6:
                            id2Var3.presentFragment(new yi1(id2Var3.B0));
                            break;
                        case 7:
                            id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", id2Var3.G0);
                            id2Var3.presentFragment(new yh1(bundle3));
                            break;
                        case 9:
                            id2Var3.presentFragment(new fc(id2Var3.G0));
                            break;
                        case 10:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                            break;
                        case 11:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                            break;
                        case 12:
                            id2Var3.v0();
                            break;
                        case 13:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                            break;
                        case 14:
                            id2Var3.p0();
                            break;
                        case 15:
                            id2 id2Var4 = this.b;
                            el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(id2Var3)) {
                                bq6 bq6Var = new bq6(4);
                                bq6Var.p0 = -id2Var3.A0;
                                TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                id2Var3.presentFragment(bq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j4 = id2Var3.A0;
                            w3c w3cVar7 = id2Var3.L;
                            xd2 xd2Var = new xd2(j4, w3cVar7 != null && w3cVar7.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = id2Var3.C0;
                            xd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xd2Var.k0(false);
                                }
                            }
                            id2Var3.presentFragment(xd2Var);
                            break;
                        case 18:
                            xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                            xd2Var2.u0 = true;
                            id2Var3.presentFragment(xd2Var2);
                            break;
                        case 19:
                            long j5 = id2Var3.A0;
                            se2 se2Var = new se2(null);
                            se2Var.w = new ArrayList();
                            se2Var.S = false;
                            se2Var.T = false;
                            se2Var.I = j5;
                            TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                            se2Var.f = O02;
                            se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                            se2Var.h = id2Var3.C0;
                            id2Var3.presentFragment(se2Var);
                            break;
                        case 20:
                            kz8 kz8Var = new kz8(id2Var3.A0);
                            kz8Var.s = new ad2(id2Var3, b4);
                            id2Var3.presentFragment(kz8Var);
                            break;
                        case 21:
                            id2Var3.m0();
                            break;
                        case 22:
                            mo5 mo5Var = new mo5(-id2Var3.B0.id);
                            mo5Var.c = id2Var3.Q0;
                            mo5Var.p0 = id2Var3;
                            id2Var3.presentFragment(mo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", id2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                            ok2 ok2Var3 = new ok2(bundle4);
                            ok2Var3.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var3);
                            break;
                        case 24:
                            nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = id2Var3.C0;
                            nx6Var.t0(chatFull7, chatFull7.exported_invite);
                            id2Var3.presentFragment(nx6Var);
                            break;
                        default:
                            if (!fh2.V(id2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", id2Var3.A0);
                                ph2 ph2Var = new ph2(bundle5);
                                TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                ph2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ph2Var.a == null) {
                                        ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                    }
                                    ph2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ph2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ph2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ph2Var.w = (byte) 1;
                                    }
                                }
                                id2Var3.presentFragment(ph2Var);
                                break;
                            } else {
                                id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                break;
                            }
                    }
                }
            });
            this.H.addView(this.g0, eff.o(-1, -2));
        }
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.I = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        f8c.E(this.I, d7c.B6);
        EditTextBoldCursor editTextBoldCursor2 = this.I;
        int i9 = d7c.A6;
        f8c.X(editTextBoldCursor2, i9, null);
        int i10 = r22;
        this.I.setPadding(i10, i10, i10, cn.M(6.0f));
        this.I.setBackgroundDrawable(null);
        this.I.setGravity(uo6.a0 ? 5 : 3);
        this.I.setInputType(180225);
        this.I.setImeOptions(6);
        this.I.setEnabled(this.H0 != null || fh2.d(this.B0));
        EditTextBoldCursor editTextBoldCursor3 = this.I;
        editTextBoldCursor3.setFocusable(editTextBoldCursor3.isEnabled());
        this.I.setFilters(new InputFilter[]{new InputFilter.LengthFilter(v28.d4)});
        this.I.setHint(uo6.M0(2131751383, "DescriptionOptionalPlaceholder"));
        f8c.u(this.I, i9);
        this.I.setCursorSize(cn.M(20.0f));
        this.I.setCursorWidth(1.5f);
        boolean isEnabled = this.I.isEnabled();
        LinearLayout linearLayout4 = this.H;
        EditTextBoldCursor editTextBoldCursor4 = this.I;
        if (isEnabled) {
            linearLayout4.addView(editTextBoldCursor4, eff.k(23.0f, 15.0f, 23.0f, 9.0f, -1, -2));
        } else {
            linearLayout4.addView(editTextBoldCursor4, eff.k(23.0f, 12.0f, 23.0f, 6.0f, -1, -2));
        }
        this.I.setOnEditorActionListener(new t6(this, (byte) 8));
        this.I.addTextChangedListener(new gd2());
        qua quaVar = new qua(context);
        this.K = quaVar;
        t1Var.addView(quaVar, eff.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.J = linearLayout5;
        linearLayout5.setOrientation(1);
        t1Var.addView(this.J, eff.o(-1, -2));
        TLRPC.Chat chat4 = this.B0;
        if (chat4 != null) {
            if (chat4.megagroup && ((chatFull3 = this.C0) == null || chatFull3.can_set_location)) {
                w3c w3cVar7 = new w3c(context);
                this.L = w3cVar7;
                f8c.Q(w3cVar7, d7c.L0(true), f8c.M(i8), f8c.M(d7c.c6));
                this.J.addView(this.L, eff.o(-1, -2));
                final byte b4 = 16;
                this.L.setOnClickListener(new View.OnClickListener(this) { // from class: uc2
                    public final /* synthetic */ id2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b4;
                        tz5 tz5Var = null;
                        byte b42 = 4;
                        id2 id2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = hd9.i(9, "chatMode");
                                i92.putLong("chat_id", id2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                                id2Var3.presentFragment(new wx1(i92));
                                break;
                            case 1:
                                ed2 ed2Var = id2Var3.V0;
                                long j32 = id2Var3.G0;
                                if (!id2Var3.s.g()) {
                                    TLRPC.User b22 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().U1(null, id2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull4 = id2Var3.C0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().U1(null, id2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.r0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", id2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ok2 ok2Var = new ok2(bundle);
                                ok2Var.J0(id2Var3.C0);
                                id2Var3.presentFragment(ok2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", id2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ok2 ok2Var2 = new ok2(bundle2);
                                ok2Var2.J0(id2Var3.C0);
                                id2Var3.presentFragment(ok2Var2);
                                break;
                            case 4:
                                id2Var3.presentFragment(new lx0(id2Var3.A0));
                                break;
                            case 5:
                                id2Var3.presentFragment(new pj1(-id2Var3.A0));
                                break;
                            case 6:
                                id2Var3.presentFragment(new yi1(id2Var3.B0));
                                break;
                            case 7:
                                id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", id2Var3.G0);
                                id2Var3.presentFragment(new yh1(bundle3));
                                break;
                            case 9:
                                id2Var3.presentFragment(new fc(id2Var3.G0));
                                break;
                            case 10:
                                k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                                break;
                            case 11:
                                k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                                break;
                            case 12:
                                id2Var3.v0();
                                break;
                            case 13:
                                k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                                break;
                            case 14:
                                id2Var3.p0();
                                break;
                            case 15:
                                id2 id2Var4 = this.b;
                                el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                                break;
                            case 16:
                                if (cn.L1(id2Var3)) {
                                    bq6 bq6Var = new bq6(4);
                                    bq6Var.p0 = -id2Var3.A0;
                                    TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                    id2Var3.presentFragment(bq6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = id2Var3.A0;
                                w3c w3cVar72 = id2Var3.L;
                                xd2 xd2Var = new xd2(j4, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull6 = id2Var3.C0;
                                xd2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        xd2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        xd2Var.k0(false);
                                    }
                                }
                                id2Var3.presentFragment(xd2Var);
                                break;
                            case 18:
                                xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                                xd2Var2.u0 = true;
                                id2Var3.presentFragment(xd2Var2);
                                break;
                            case 19:
                                long j5 = id2Var3.A0;
                                se2 se2Var = new se2(null);
                                se2Var.w = new ArrayList();
                                se2Var.S = false;
                                se2Var.T = false;
                                se2Var.I = j5;
                                TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                                se2Var.f = O02;
                                se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                                se2Var.h = id2Var3.C0;
                                id2Var3.presentFragment(se2Var);
                                break;
                            case 20:
                                kz8 kz8Var = new kz8(id2Var3.A0);
                                kz8Var.s = new ad2(id2Var3, b42);
                                id2Var3.presentFragment(kz8Var);
                                break;
                            case 21:
                                id2Var3.m0();
                                break;
                            case 22:
                                mo5 mo5Var = new mo5(-id2Var3.B0.id);
                                mo5Var.c = id2Var3.Q0;
                                mo5Var.p0 = id2Var3;
                                id2Var3.presentFragment(mo5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", id2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                                ok2 ok2Var3 = new ok2(bundle4);
                                ok2Var3.J0(id2Var3.C0);
                                id2Var3.presentFragment(ok2Var3);
                                break;
                            case 24:
                                nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = id2Var3.C0;
                                nx6Var.t0(chatFull7, chatFull7.exported_invite);
                                id2Var3.presentFragment(nx6Var);
                                break;
                            default:
                                if (!fh2.V(id2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", id2Var3.A0);
                                    ph2 ph2Var = new ph2(bundle5);
                                    TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                    ph2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ph2Var.a == null) {
                                            ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                        }
                                        ph2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ph2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ph2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ph2Var.w = (byte) 1;
                                        }
                                    }
                                    id2Var3.presentFragment(ph2Var);
                                    break;
                                } else {
                                    id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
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
                    w3c w3cVar8 = new w3c(context);
                    this.M = w3cVar8;
                    f8c.Q(w3cVar8, d7c.L0(true), f8c.M(i8), f8c.M(d7c.c6));
                    this.J.addView(this.M, eff.o(-1, -2));
                    final byte b5 = 17;
                    this.M.setOnClickListener(new View.OnClickListener(this) { // from class: uc2
                        public final /* synthetic */ id2 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b5;
                            tz5 tz5Var = null;
                            byte b42 = 4;
                            id2 id2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = hd9.i(9, "chatMode");
                                    i92.putLong("chat_id", id2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                                    id2Var3.presentFragment(new wx1(i92));
                                    break;
                                case 1:
                                    ed2 ed2Var = id2Var3.V0;
                                    long j32 = id2Var3.G0;
                                    if (!id2Var3.s.g()) {
                                        TLRPC.User b22 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, id2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, id2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i11 = userProfilePhoto2.dc_id;
                                                if (i11 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i11;
                                                }
                                                PhotoViewer.r0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", id2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ok2 ok2Var = new ok2(bundle);
                                    ok2Var.J0(id2Var3.C0);
                                    id2Var3.presentFragment(ok2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", id2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ok2 ok2Var2 = new ok2(bundle2);
                                    ok2Var2.J0(id2Var3.C0);
                                    id2Var3.presentFragment(ok2Var2);
                                    break;
                                case 4:
                                    id2Var3.presentFragment(new lx0(id2Var3.A0));
                                    break;
                                case 5:
                                    id2Var3.presentFragment(new pj1(-id2Var3.A0));
                                    break;
                                case 6:
                                    id2Var3.presentFragment(new yi1(id2Var3.B0));
                                    break;
                                case 7:
                                    id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", id2Var3.G0);
                                    id2Var3.presentFragment(new yh1(bundle3));
                                    break;
                                case 9:
                                    id2Var3.presentFragment(new fc(id2Var3.G0));
                                    break;
                                case 10:
                                    k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    id2Var3.v0();
                                    break;
                                case 13:
                                    k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                                    break;
                                case 14:
                                    id2Var3.p0();
                                    break;
                                case 15:
                                    id2 id2Var4 = this.b;
                                    el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (cn.L1(id2Var3)) {
                                        bq6 bq6Var = new bq6(4);
                                        bq6Var.p0 = -id2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                        id2Var3.presentFragment(bq6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j4 = id2Var3.A0;
                                    w3c w3cVar72 = id2Var3.L;
                                    xd2 xd2Var = new xd2(j4, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = id2Var3.C0;
                                    xd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            xd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            xd2Var.k0(false);
                                        }
                                    }
                                    id2Var3.presentFragment(xd2Var);
                                    break;
                                case 18:
                                    xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                                    xd2Var2.u0 = true;
                                    id2Var3.presentFragment(xd2Var2);
                                    break;
                                case 19:
                                    long j5 = id2Var3.A0;
                                    se2 se2Var = new se2(null);
                                    se2Var.w = new ArrayList();
                                    se2Var.S = false;
                                    se2Var.T = false;
                                    se2Var.I = j5;
                                    TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                                    se2Var.f = O02;
                                    se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                                    se2Var.h = id2Var3.C0;
                                    id2Var3.presentFragment(se2Var);
                                    break;
                                case 20:
                                    kz8 kz8Var = new kz8(id2Var3.A0);
                                    kz8Var.s = new ad2(id2Var3, b42);
                                    id2Var3.presentFragment(kz8Var);
                                    break;
                                case 21:
                                    id2Var3.m0();
                                    break;
                                case 22:
                                    mo5 mo5Var = new mo5(-id2Var3.B0.id);
                                    mo5Var.c = id2Var3.Q0;
                                    mo5Var.p0 = id2Var3;
                                    id2Var3.presentFragment(mo5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", id2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                                    ok2 ok2Var3 = new ok2(bundle4);
                                    ok2Var3.J0(id2Var3.C0);
                                    id2Var3.presentFragment(ok2Var3);
                                    break;
                                case 24:
                                    nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = id2Var3.C0;
                                    nx6Var.t0(chatFull7, chatFull7.exported_invite);
                                    id2Var3.presentFragment(nx6Var);
                                    break;
                                default:
                                    if (!fh2.V(id2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", id2Var3.A0);
                                        ph2 ph2Var = new ph2(bundle5);
                                        TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                        ph2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ph2Var.a == null) {
                                                ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                            }
                                            ph2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ph2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ph2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ph2Var.w = (byte) 1;
                                            }
                                        }
                                        id2Var3.presentFragment(ph2Var);
                                        break;
                                    } else {
                                        id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                }
            } else if (fh2.T(chat5) && fh2.N(this.B0) && xd2.l0(this.B0)) {
                w3c w3cVar9 = new w3c(context);
                this.N = w3cVar9;
                f8c.Q(w3cVar9, d7c.L0(true), f8c.M(i8), f8c.M(d7c.c6));
                this.N.o(R.drawable.msg_link2, uo6.L0(2131752372), true);
                this.J.addView(this.N, eff.o(-1, -2));
                final byte b6 = 18;
                this.N.setOnClickListener(new View.OnClickListener(this) { // from class: uc2
                    public final /* synthetic */ id2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b6;
                        tz5 tz5Var = null;
                        byte b42 = 4;
                        id2 id2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = hd9.i(9, "chatMode");
                                i92.putLong("chat_id", id2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                                id2Var3.presentFragment(new wx1(i92));
                                break;
                            case 1:
                                ed2 ed2Var = id2Var3.V0;
                                long j32 = id2Var3.G0;
                                if (!id2Var3.s.g()) {
                                    TLRPC.User b22 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().U1(null, id2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                            if (chatFull42 != null) {
                                                TLRPC.Photo photo = chatFull42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().U1(null, id2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.r0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", id2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ok2 ok2Var = new ok2(bundle);
                                ok2Var.J0(id2Var3.C0);
                                id2Var3.presentFragment(ok2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", id2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ok2 ok2Var2 = new ok2(bundle2);
                                ok2Var2.J0(id2Var3.C0);
                                id2Var3.presentFragment(ok2Var2);
                                break;
                            case 4:
                                id2Var3.presentFragment(new lx0(id2Var3.A0));
                                break;
                            case 5:
                                id2Var3.presentFragment(new pj1(-id2Var3.A0));
                                break;
                            case 6:
                                id2Var3.presentFragment(new yi1(id2Var3.B0));
                                break;
                            case 7:
                                id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", id2Var3.G0);
                                id2Var3.presentFragment(new yh1(bundle3));
                                break;
                            case 9:
                                id2Var3.presentFragment(new fc(id2Var3.G0));
                                break;
                            case 10:
                                k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                                break;
                            case 11:
                                k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                                break;
                            case 12:
                                id2Var3.v0();
                                break;
                            case 13:
                                k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                                break;
                            case 14:
                                id2Var3.p0();
                                break;
                            case 15:
                                id2 id2Var4 = this.b;
                                el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                                break;
                            case 16:
                                if (cn.L1(id2Var3)) {
                                    bq6 bq6Var = new bq6(4);
                                    bq6Var.p0 = -id2Var3.A0;
                                    TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                    id2Var3.presentFragment(bq6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = id2Var3.A0;
                                w3c w3cVar72 = id2Var3.L;
                                xd2 xd2Var = new xd2(j4, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull6 = id2Var3.C0;
                                xd2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        xd2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        xd2Var.k0(false);
                                    }
                                }
                                id2Var3.presentFragment(xd2Var);
                                break;
                            case 18:
                                xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                                xd2Var2.u0 = true;
                                id2Var3.presentFragment(xd2Var2);
                                break;
                            case 19:
                                long j5 = id2Var3.A0;
                                se2 se2Var = new se2(null);
                                se2Var.w = new ArrayList();
                                se2Var.S = false;
                                se2Var.T = false;
                                se2Var.I = j5;
                                TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                                se2Var.f = O02;
                                se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                                se2Var.h = id2Var3.C0;
                                id2Var3.presentFragment(se2Var);
                                break;
                            case 20:
                                kz8 kz8Var = new kz8(id2Var3.A0);
                                kz8Var.s = new ad2(id2Var3, b42);
                                id2Var3.presentFragment(kz8Var);
                                break;
                            case 21:
                                id2Var3.m0();
                                break;
                            case 22:
                                mo5 mo5Var = new mo5(-id2Var3.B0.id);
                                mo5Var.c = id2Var3.Q0;
                                mo5Var.p0 = id2Var3;
                                id2Var3.presentFragment(mo5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", id2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                                ok2 ok2Var3 = new ok2(bundle4);
                                ok2Var3.J0(id2Var3.C0);
                                id2Var3.presentFragment(ok2Var3);
                                break;
                            case 24:
                                nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = id2Var3.C0;
                                nx6Var.t0(chatFull7, chatFull7.exported_invite);
                                id2Var3.presentFragment(nx6Var);
                                break;
                            default:
                                if (!fh2.V(id2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", id2Var3.A0);
                                    ph2 ph2Var = new ph2(bundle5);
                                    TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                    ph2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ph2Var.a == null) {
                                            ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                        }
                                        ph2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ph2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ph2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ph2Var.w = (byte) 1;
                                        }
                                    }
                                    id2Var3.presentFragment(ph2Var);
                                    break;
                                } else {
                                    id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            }
            if (fh2.T(this.B0) && ((this.N0 && fh2.y(1, this.B0)) || (!this.N0 && fh2.y(0, this.B0)))) {
                w3c w3cVar10 = new w3c(context);
                this.O = w3cVar10;
                f8c.Q(w3cVar10, d7c.L0(true), f8c.M(i8), f8c.M(d7c.c6));
                this.J.addView(this.O, eff.o(-1, -2));
                final byte b7 = 19;
                this.O.setOnClickListener(new View.OnClickListener(this) { // from class: uc2
                    public final /* synthetic */ id2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b7;
                        tz5 tz5Var = null;
                        byte b42 = 4;
                        id2 id2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = hd9.i(9, "chatMode");
                                i92.putLong("chat_id", id2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                                id2Var3.presentFragment(new wx1(i92));
                                break;
                            case 1:
                                ed2 ed2Var = id2Var3.V0;
                                long j32 = id2Var3.G0;
                                if (!id2Var3.s.g()) {
                                    TLRPC.User b22 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().U1(null, id2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                            if (chatFull42 != null) {
                                                TLRPC.Photo photo = chatFull42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().U1(null, id2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.r0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", id2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ok2 ok2Var = new ok2(bundle);
                                ok2Var.J0(id2Var3.C0);
                                id2Var3.presentFragment(ok2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", id2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ok2 ok2Var2 = new ok2(bundle2);
                                ok2Var2.J0(id2Var3.C0);
                                id2Var3.presentFragment(ok2Var2);
                                break;
                            case 4:
                                id2Var3.presentFragment(new lx0(id2Var3.A0));
                                break;
                            case 5:
                                id2Var3.presentFragment(new pj1(-id2Var3.A0));
                                break;
                            case 6:
                                id2Var3.presentFragment(new yi1(id2Var3.B0));
                                break;
                            case 7:
                                id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", id2Var3.G0);
                                id2Var3.presentFragment(new yh1(bundle3));
                                break;
                            case 9:
                                id2Var3.presentFragment(new fc(id2Var3.G0));
                                break;
                            case 10:
                                k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                                break;
                            case 11:
                                k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                                break;
                            case 12:
                                id2Var3.v0();
                                break;
                            case 13:
                                k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                                break;
                            case 14:
                                id2Var3.p0();
                                break;
                            case 15:
                                id2 id2Var4 = this.b;
                                el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                                break;
                            case 16:
                                if (cn.L1(id2Var3)) {
                                    bq6 bq6Var = new bq6(4);
                                    bq6Var.p0 = -id2Var3.A0;
                                    TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                    id2Var3.presentFragment(bq6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = id2Var3.A0;
                                w3c w3cVar72 = id2Var3.L;
                                xd2 xd2Var = new xd2(j4, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull6 = id2Var3.C0;
                                xd2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        xd2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        xd2Var.k0(false);
                                    }
                                }
                                id2Var3.presentFragment(xd2Var);
                                break;
                            case 18:
                                xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                                xd2Var2.u0 = true;
                                id2Var3.presentFragment(xd2Var2);
                                break;
                            case 19:
                                long j5 = id2Var3.A0;
                                se2 se2Var = new se2(null);
                                se2Var.w = new ArrayList();
                                se2Var.S = false;
                                se2Var.T = false;
                                se2Var.I = j5;
                                TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                                se2Var.f = O02;
                                se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                                se2Var.h = id2Var3.C0;
                                id2Var3.presentFragment(se2Var);
                                break;
                            case 20:
                                kz8 kz8Var = new kz8(id2Var3.A0);
                                kz8Var.s = new ad2(id2Var3, b42);
                                id2Var3.presentFragment(kz8Var);
                                break;
                            case 21:
                                id2Var3.m0();
                                break;
                            case 22:
                                mo5 mo5Var = new mo5(-id2Var3.B0.id);
                                mo5Var.c = id2Var3.Q0;
                                mo5Var.p0 = id2Var3;
                                id2Var3.presentFragment(mo5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", id2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                                ok2 ok2Var3 = new ok2(bundle4);
                                ok2Var3.J0(id2Var3.C0);
                                id2Var3.presentFragment(ok2Var3);
                                break;
                            case 24:
                                nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = id2Var3.C0;
                                nx6Var.t0(chatFull7, chatFull7.exported_invite);
                                id2Var3.presentFragment(nx6Var);
                                break;
                            default:
                                if (!fh2.V(id2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", id2Var3.A0);
                                    ph2 ph2Var = new ph2(bundle5);
                                    TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                    ph2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ph2Var.a == null) {
                                            ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                        }
                                        ph2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ph2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ph2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ph2Var.w = (byte) 1;
                                        }
                                    }
                                    id2Var3.presentFragment(ph2Var);
                                    break;
                                } else {
                                    id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            }
            if (fh2.V(this.B0) && this.N0 && fh2.y(1, this.B0)) {
                w3c w3cVar11 = new w3c(context);
                this.P = w3cVar11;
                f8c.Q(w3cVar11, d7c.L0(true), f8c.M(i8), f8c.M(d7c.c6));
                this.P.s(uo6.L0(2131746660), "", R.drawable.msg_markunread, true);
                i7 = -1;
                this.J.addView(this.P, eff.o(-1, -2));
                final byte b8 = 20;
                this.P.setOnClickListener(new View.OnClickListener(this) { // from class: uc2
                    public final /* synthetic */ id2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b8;
                        tz5 tz5Var = null;
                        byte b42 = 4;
                        id2 id2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = hd9.i(9, "chatMode");
                                i92.putLong("chat_id", id2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                                id2Var3.presentFragment(new wx1(i92));
                                break;
                            case 1:
                                ed2 ed2Var = id2Var3.V0;
                                long j32 = id2Var3.G0;
                                if (!id2Var3.s.g()) {
                                    TLRPC.User b22 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().U1(null, id2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                            if (chatFull42 != null) {
                                                TLRPC.Photo photo = chatFull42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().U1(null, id2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.r0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", id2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ok2 ok2Var = new ok2(bundle);
                                ok2Var.J0(id2Var3.C0);
                                id2Var3.presentFragment(ok2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", id2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ok2 ok2Var2 = new ok2(bundle2);
                                ok2Var2.J0(id2Var3.C0);
                                id2Var3.presentFragment(ok2Var2);
                                break;
                            case 4:
                                id2Var3.presentFragment(new lx0(id2Var3.A0));
                                break;
                            case 5:
                                id2Var3.presentFragment(new pj1(-id2Var3.A0));
                                break;
                            case 6:
                                id2Var3.presentFragment(new yi1(id2Var3.B0));
                                break;
                            case 7:
                                id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", id2Var3.G0);
                                id2Var3.presentFragment(new yh1(bundle3));
                                break;
                            case 9:
                                id2Var3.presentFragment(new fc(id2Var3.G0));
                                break;
                            case 10:
                                k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                                break;
                            case 11:
                                k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                                break;
                            case 12:
                                id2Var3.v0();
                                break;
                            case 13:
                                k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                                break;
                            case 14:
                                id2Var3.p0();
                                break;
                            case 15:
                                id2 id2Var4 = this.b;
                                el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                                break;
                            case 16:
                                if (cn.L1(id2Var3)) {
                                    bq6 bq6Var = new bq6(4);
                                    bq6Var.p0 = -id2Var3.A0;
                                    TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                    id2Var3.presentFragment(bq6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = id2Var3.A0;
                                w3c w3cVar72 = id2Var3.L;
                                xd2 xd2Var = new xd2(j4, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull6 = id2Var3.C0;
                                xd2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        xd2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        xd2Var.k0(false);
                                    }
                                }
                                id2Var3.presentFragment(xd2Var);
                                break;
                            case 18:
                                xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                                xd2Var2.u0 = true;
                                id2Var3.presentFragment(xd2Var2);
                                break;
                            case 19:
                                long j5 = id2Var3.A0;
                                se2 se2Var = new se2(null);
                                se2Var.w = new ArrayList();
                                se2Var.S = false;
                                se2Var.T = false;
                                se2Var.I = j5;
                                TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                                se2Var.f = O02;
                                se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                                se2Var.h = id2Var3.C0;
                                id2Var3.presentFragment(se2Var);
                                break;
                            case 20:
                                kz8 kz8Var = new kz8(id2Var3.A0);
                                kz8Var.s = new ad2(id2Var3, b42);
                                id2Var3.presentFragment(kz8Var);
                                break;
                            case 21:
                                id2Var3.m0();
                                break;
                            case 22:
                                mo5 mo5Var = new mo5(-id2Var3.B0.id);
                                mo5Var.c = id2Var3.Q0;
                                mo5Var.p0 = id2Var3;
                                id2Var3.presentFragment(mo5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", id2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                                ok2 ok2Var3 = new ok2(bundle4);
                                ok2Var3.J0(id2Var3.C0);
                                id2Var3.presentFragment(ok2Var3);
                                break;
                            case 24:
                                nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = id2Var3.C0;
                                nx6Var.t0(chatFull7, chatFull7.exported_invite);
                                id2Var3.presentFragment(nx6Var);
                                break;
                            default:
                                if (!fh2.V(id2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", id2Var3.A0);
                                    ph2 ph2Var = new ph2(bundle5);
                                    TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                    ph2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ph2Var.a == null) {
                                            ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                        }
                                        ph2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ph2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ph2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ph2Var.w = (byte) 1;
                                        }
                                    }
                                    id2Var3.presentFragment(ph2Var);
                                    break;
                                } else {
                                    id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            } else {
                i7 = -1;
            }
            if (fh2.V(this.B0) && fh2.d(this.B0)) {
                i = i8;
                i2 = -2;
                fj8 fj8Var = new fj8(this.currentAccount, -this.B0.id, getResourceProvider(), context);
                this.Q = fj8Var;
                f8c.Q(fj8Var, d7c.L0(true), f8c.M(i), f8c.M(d7c.c6));
                this.J.addView(this.Q, eff.o(i7, -2));
                final byte b9 = 21;
                this.Q.setOnClickListener(new View.OnClickListener(this) { // from class: uc2
                    public final /* synthetic */ id2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b9;
                        tz5 tz5Var = null;
                        byte b42 = 4;
                        id2 id2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = hd9.i(9, "chatMode");
                                i92.putLong("chat_id", id2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                                id2Var3.presentFragment(new wx1(i92));
                                break;
                            case 1:
                                ed2 ed2Var = id2Var3.V0;
                                long j32 = id2Var3.G0;
                                if (!id2Var3.s.g()) {
                                    TLRPC.User b22 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().U1(null, id2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                            if (chatFull42 != null) {
                                                TLRPC.Photo photo = chatFull42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().U1(null, id2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.r0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", id2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ok2 ok2Var = new ok2(bundle);
                                ok2Var.J0(id2Var3.C0);
                                id2Var3.presentFragment(ok2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", id2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ok2 ok2Var2 = new ok2(bundle2);
                                ok2Var2.J0(id2Var3.C0);
                                id2Var3.presentFragment(ok2Var2);
                                break;
                            case 4:
                                id2Var3.presentFragment(new lx0(id2Var3.A0));
                                break;
                            case 5:
                                id2Var3.presentFragment(new pj1(-id2Var3.A0));
                                break;
                            case 6:
                                id2Var3.presentFragment(new yi1(id2Var3.B0));
                                break;
                            case 7:
                                id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", id2Var3.G0);
                                id2Var3.presentFragment(new yh1(bundle3));
                                break;
                            case 9:
                                id2Var3.presentFragment(new fc(id2Var3.G0));
                                break;
                            case 10:
                                k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                                break;
                            case 11:
                                k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                                break;
                            case 12:
                                id2Var3.v0();
                                break;
                            case 13:
                                k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                                break;
                            case 14:
                                id2Var3.p0();
                                break;
                            case 15:
                                id2 id2Var4 = this.b;
                                el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                                break;
                            case 16:
                                if (cn.L1(id2Var3)) {
                                    bq6 bq6Var = new bq6(4);
                                    bq6Var.p0 = -id2Var3.A0;
                                    TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                    id2Var3.presentFragment(bq6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j4 = id2Var3.A0;
                                w3c w3cVar72 = id2Var3.L;
                                xd2 xd2Var = new xd2(j4, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull6 = id2Var3.C0;
                                xd2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        xd2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        xd2Var.k0(false);
                                    }
                                }
                                id2Var3.presentFragment(xd2Var);
                                break;
                            case 18:
                                xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                                xd2Var2.u0 = true;
                                id2Var3.presentFragment(xd2Var2);
                                break;
                            case 19:
                                long j5 = id2Var3.A0;
                                se2 se2Var = new se2(null);
                                se2Var.w = new ArrayList();
                                se2Var.S = false;
                                se2Var.T = false;
                                se2Var.I = j5;
                                TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                                se2Var.f = O02;
                                se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                                se2Var.h = id2Var3.C0;
                                id2Var3.presentFragment(se2Var);
                                break;
                            case 20:
                                kz8 kz8Var = new kz8(id2Var3.A0);
                                kz8Var.s = new ad2(id2Var3, b42);
                                id2Var3.presentFragment(kz8Var);
                                break;
                            case 21:
                                id2Var3.m0();
                                break;
                            case 22:
                                mo5 mo5Var = new mo5(-id2Var3.B0.id);
                                mo5Var.c = id2Var3.Q0;
                                mo5Var.p0 = id2Var3;
                                id2Var3.presentFragment(mo5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", id2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                                ok2 ok2Var3 = new ok2(bundle4);
                                ok2Var3.J0(id2Var3.C0);
                                id2Var3.presentFragment(ok2Var3);
                                break;
                            case 24:
                                nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = id2Var3.C0;
                                nx6Var.t0(chatFull7, chatFull7.exported_invite);
                                id2Var3.presentFragment(nx6Var);
                                break;
                            default:
                                if (!fh2.V(id2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", id2Var3.A0);
                                    ph2 ph2Var = new ph2(bundle5);
                                    TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                    ph2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ph2Var.a == null) {
                                            ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                        }
                                        ph2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ph2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ph2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ph2Var.w = (byte) 1;
                                        }
                                    }
                                    id2Var3.presentFragment(ph2Var);
                                    break;
                                } else {
                                    id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            } else {
                i = i8;
                i2 = -2;
            }
            if (!fh2.V(this.B0) || fh2.Y(this.B0)) {
                context3 = context;
                frameLayout = frameLayout2;
                num = 1;
                id2Var = this;
            } else {
                long j4 = -this.B0.id;
                num = 1;
                w3c w3cVar12 = new w3c(23, this.resourceProvider, context, false, true);
                context3 = context;
                this.R = w3cVar12;
                f8c.Q(w3cVar12, d7c.L0(true), f8c.M(i), f8c.M(d7c.c6));
                this.R.n(R.drawable.msg_translate, uo6.L0(2131752394), this.B0.autotranslation);
                final byte b10 = 0;
                getMessagesController().I0().a(j4, new cxc(this) { // from class: vc2
                    public final /* synthetic */ id2 b;

                    {
                        this.b = this;
                    }

                    @Override // cxc
                    public final void a(Object obj) {
                        byte b11 = b10;
                        id2 id2Var3 = this.b;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                        switch (b11) {
                            case 0:
                                if (tL_premium_boostsStatus != null) {
                                    id2Var3.R.getCheckBox().setIcon(tL_premium_boostsStatus.level < id2Var3.getMessagesController().r4.j2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                id2Var3.Q0 = tL_premium_boostsStatus;
                                break;
                        }
                    }
                });
                this.J.addView(this.R, eff.o(-1, i2));
                frameLayout = frameLayout2;
                id2Var = this;
                this.R.setOnClickListener(new yh(this, new boolean[]{false}, j4, (byte) 2));
            }
            if (!id2Var.N0 && fh2.w(2, id2Var.B0) && (fh2.T(id2Var.B0) || id2Var.B0.creator)) {
                w3c w3cVar13 = new w3c(context3);
                id2Var.S = w3cVar13;
                f8c.Q(w3cVar13, d7c.L0(true), f8c.M(i), f8c.M(d7c.c6));
                id2Var.J.addView(id2Var.S, eff.o(-1, i2));
                id2Var.S.setOnClickListener(new te1((Object) id2Var, (Object) context3, (byte) 15));
            }
            if (fh2.n0(id2Var.B0) && fh2.N(id2Var.B0) && !fh2.Y(id2Var.B0)) {
                final byte b11 = 1;
                cq7.w1(id2Var.currentAccount).I0().a(-id2Var.B0.id, new cxc(id2Var) { // from class: vc2
                    public final /* synthetic */ id2 b;

                    {
                        this.b = id2Var;
                    }

                    @Override // cxc
                    public final void a(Object obj) {
                        byte b112 = b11;
                        id2 id2Var3 = this.b;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                        switch (b112) {
                            case 0:
                                if (tL_premium_boostsStatus != null) {
                                    id2Var3.R.getCheckBox().setIcon(tL_premium_boostsStatus.level < id2Var3.getMessagesController().r4.j2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                id2Var3.Q0 = tL_premium_boostsStatus;
                                break;
                        }
                    }
                });
                fj8 fj8Var2 = new fj8(id2Var.currentAccount, -id2Var.B0.id, id2Var.getResourceProvider(), context3);
                id2Var.Q = fj8Var2;
                f8c.Q(fj8Var2, d7c.L0(true), f8c.M(i), f8c.M(d7c.c6));
                id2Var.J.addView(id2Var.Q, eff.o(-1, i2));
                final byte b12 = 22;
                id2Var.Q.setOnClickListener(new View.OnClickListener(id2Var) { // from class: uc2
                    public final /* synthetic */ id2 b;

                    {
                        this.b = id2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b12;
                        tz5 tz5Var = null;
                        byte b42 = 4;
                        id2 id2Var3 = this.b;
                        switch (b32) {
                            case 0:
                                Bundle i92 = hd9.i(9, "chatMode");
                                i92.putLong("chat_id", id2Var3.A0);
                                i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                                id2Var3.presentFragment(new wx1(i92));
                                break;
                            case 1:
                                ed2 ed2Var = id2Var3.V0;
                                long j32 = id2Var3.G0;
                                if (!id2Var3.s.g()) {
                                    TLRPC.User b22 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                    if (b22 == null) {
                                        TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                        TLRPC.ChatPhoto chatPhoto = O0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().U1(null, id2Var3, null);
                                            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                            int i102 = chatPhoto2.dc_id;
                                            if (i102 != 0) {
                                                chatPhoto2.photo_big.dc_id = i102;
                                            }
                                            TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                            if (chatFull42 != null) {
                                                TLRPC.Photo photo = chatFull42.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().U1(null, id2Var3, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                            int i11 = userProfilePhoto2.dc_id;
                                            if (i11 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i11;
                                            }
                                            PhotoViewer.r0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", id2Var3.A0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                ok2 ok2Var = new ok2(bundle);
                                ok2Var.J0(id2Var3.C0);
                                id2Var3.presentFragment(ok2Var);
                                break;
                            case 3:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", id2Var3.A0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                ok2 ok2Var2 = new ok2(bundle2);
                                ok2Var2.J0(id2Var3.C0);
                                id2Var3.presentFragment(ok2Var2);
                                break;
                            case 4:
                                id2Var3.presentFragment(new lx0(id2Var3.A0));
                                break;
                            case 5:
                                id2Var3.presentFragment(new pj1(-id2Var3.A0));
                                break;
                            case 6:
                                id2Var3.presentFragment(new yi1(id2Var3.B0));
                                break;
                            case 7:
                                id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                                break;
                            case 8:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", id2Var3.G0);
                                id2Var3.presentFragment(new yh1(bundle3));
                                break;
                            case 9:
                                id2Var3.presentFragment(new fc(id2Var3.G0));
                                break;
                            case 10:
                                k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                                break;
                            case 11:
                                k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                                break;
                            case 12:
                                id2Var3.v0();
                                break;
                            case 13:
                                k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                                break;
                            case 14:
                                id2Var3.p0();
                                break;
                            case 15:
                                id2 id2Var4 = this.b;
                                el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                                break;
                            case 16:
                                if (cn.L1(id2Var3)) {
                                    bq6 bq6Var = new bq6(4);
                                    bq6Var.p0 = -id2Var3.A0;
                                    TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                    id2Var3.presentFragment(bq6Var);
                                    break;
                                }
                                break;
                            case 17:
                                long j42 = id2Var3.A0;
                                w3c w3cVar72 = id2Var3.L;
                                xd2 xd2Var = new xd2(j42, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                                TLRPC.ChatFull chatFull6 = id2Var3.C0;
                                xd2Var.c0 = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        xd2Var.p0 = tL_chatInviteExported;
                                    } else {
                                        xd2Var.k0(false);
                                    }
                                }
                                id2Var3.presentFragment(xd2Var);
                                break;
                            case 18:
                                xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                                xd2Var2.u0 = true;
                                id2Var3.presentFragment(xd2Var2);
                                break;
                            case 19:
                                long j5 = id2Var3.A0;
                                se2 se2Var = new se2(null);
                                se2Var.w = new ArrayList();
                                se2Var.S = false;
                                se2Var.T = false;
                                se2Var.I = j5;
                                TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                                se2Var.f = O02;
                                se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                                se2Var.h = id2Var3.C0;
                                id2Var3.presentFragment(se2Var);
                                break;
                            case 20:
                                kz8 kz8Var = new kz8(id2Var3.A0);
                                kz8Var.s = new ad2(id2Var3, b42);
                                id2Var3.presentFragment(kz8Var);
                                break;
                            case 21:
                                id2Var3.m0();
                                break;
                            case 22:
                                mo5 mo5Var = new mo5(-id2Var3.B0.id);
                                mo5Var.c = id2Var3.Q0;
                                mo5Var.p0 = id2Var3;
                                id2Var3.presentFragment(mo5Var);
                                break;
                            case 23:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", id2Var3.A0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                                ok2 ok2Var3 = new ok2(bundle4);
                                ok2Var3.J0(id2Var3.C0);
                                id2Var3.presentFragment(ok2Var3);
                                break;
                            case 24:
                                nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = id2Var3.C0;
                                nx6Var.t0(chatFull7, chatFull7.exported_invite);
                                id2Var3.presentFragment(nx6Var);
                                break;
                            default:
                                if (!fh2.V(id2Var3.B0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", id2Var3.A0);
                                    ph2 ph2Var = new ph2(bundle5);
                                    TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                    ph2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ph2Var.a == null) {
                                            ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                        }
                                        ph2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ph2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ph2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ph2Var.w = (byte) 1;
                                        }
                                    }
                                    id2Var3.presentFragment(ph2Var);
                                    break;
                                } else {
                                    id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                    break;
                                }
                        }
                    }
                });
            }
            if (id2Var.N0 || !id2Var.B0.creator) {
                context2 = context;
            } else {
                w3c w3cVar14 = new w3c(23, null, context, false, true);
                context2 = context;
                id2Var.V = w3cVar14;
                f8c.Q(w3cVar14, d7c.L0(true), f8c.M(i), f8c.M(d7c.c6));
                id2Var.V.n(R.drawable.msg_topics, uo6.L0(2131752206), id2Var.J0);
                id2Var.V.getCheckBox().setIcon(id2Var.K0 ? 0 : R.drawable.permission_locked);
                id2Var.J.addView(id2Var.V, eff.c(-2.0f, -1));
                id2Var.V.setOnClickListener(new te1((Object) id2Var, (Object) frameLayout, (byte) 16));
            }
            id2Var.B0();
        } else {
            i = i8;
            i2 = -2;
            context2 = context;
            num = 1;
            id2Var = this;
        }
        id2Var.simpleActionBar.F();
        if (id2Var.H0 == null && !fh2.d(id2Var.B0) && id2Var.S == null) {
            b8cVar = null;
        } else {
            b8cVar = null;
            id2Var.a = id2Var.simpleActionBar.E(1, uo6.L0(2131745508), null, null);
        }
        if (id2Var.L == null && id2Var.S == null && id2Var.M == null && id2Var.N == null && id2Var.O == null && id2Var.V == null) {
            i3 = -1;
        } else {
            m4c m4cVar = new m4c(12, id2Var.resourceProvider, context2);
            id2Var.U = m4cVar;
            if (id2Var.V != null) {
                m4cVar.setText(uo6.L0(2131750506));
            } else {
                m4cVar.setFixedSize(12);
            }
            i3 = -1;
            t1Var.addView(id2Var.U, eff.o(-1, i2));
        }
        LinearLayout linearLayout6 = new LinearLayout(context2);
        id2Var.W = linearLayout6;
        linearLayout6.setOrientation(1);
        t1Var.addView(id2Var.W, eff.o(i3, i2));
        if (id2Var.B0 != null) {
            w3c w3cVar15 = new w3c(context2);
            id2Var.c0 = w3cVar15;
            k3a L0 = d7c.L0(false);
            int i11 = d7c.c6;
            f8c.Q(w3cVar15, L0, b8cVar, f8c.M(i11));
            w3c w3cVar16 = id2Var.c0;
            if (!fh2.T(id2Var.B0)) {
                TLRPC.Chat chat6 = id2Var.B0;
                if (!chat6.creator && (!fh2.N(chat6) || !fh2.d(id2Var.B0))) {
                    i5 = 8;
                    w3cVar16.setVisibility(i5);
                    final byte b13 = 23;
                    id2Var.c0.setOnClickListener(new View.OnClickListener(id2Var) { // from class: uc2
                        public final /* synthetic */ id2 b;

                        {
                            this.b = id2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b13;
                            tz5 tz5Var = null;
                            byte b42 = 4;
                            id2 id2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = hd9.i(9, "chatMode");
                                    i92.putLong("chat_id", id2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                                    id2Var3.presentFragment(new wx1(i92));
                                    break;
                                case 1:
                                    ed2 ed2Var = id2Var3.V0;
                                    long j32 = id2Var3.G0;
                                    if (!id2Var3.s.g()) {
                                        TLRPC.User b22 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, id2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, id2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.r0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", id2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ok2 ok2Var = new ok2(bundle);
                                    ok2Var.J0(id2Var3.C0);
                                    id2Var3.presentFragment(ok2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", id2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ok2 ok2Var2 = new ok2(bundle2);
                                    ok2Var2.J0(id2Var3.C0);
                                    id2Var3.presentFragment(ok2Var2);
                                    break;
                                case 4:
                                    id2Var3.presentFragment(new lx0(id2Var3.A0));
                                    break;
                                case 5:
                                    id2Var3.presentFragment(new pj1(-id2Var3.A0));
                                    break;
                                case 6:
                                    id2Var3.presentFragment(new yi1(id2Var3.B0));
                                    break;
                                case 7:
                                    id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", id2Var3.G0);
                                    id2Var3.presentFragment(new yh1(bundle3));
                                    break;
                                case 9:
                                    id2Var3.presentFragment(new fc(id2Var3.G0));
                                    break;
                                case 10:
                                    k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    id2Var3.v0();
                                    break;
                                case 13:
                                    k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                                    break;
                                case 14:
                                    id2Var3.p0();
                                    break;
                                case 15:
                                    id2 id2Var4 = this.b;
                                    el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (cn.L1(id2Var3)) {
                                        bq6 bq6Var = new bq6(4);
                                        bq6Var.p0 = -id2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                        id2Var3.presentFragment(bq6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = id2Var3.A0;
                                    w3c w3cVar72 = id2Var3.L;
                                    xd2 xd2Var = new xd2(j42, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = id2Var3.C0;
                                    xd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            xd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            xd2Var.k0(false);
                                        }
                                    }
                                    id2Var3.presentFragment(xd2Var);
                                    break;
                                case 18:
                                    xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                                    xd2Var2.u0 = true;
                                    id2Var3.presentFragment(xd2Var2);
                                    break;
                                case 19:
                                    long j5 = id2Var3.A0;
                                    se2 se2Var = new se2(null);
                                    se2Var.w = new ArrayList();
                                    se2Var.S = false;
                                    se2Var.T = false;
                                    se2Var.I = j5;
                                    TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                                    se2Var.f = O02;
                                    se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                                    se2Var.h = id2Var3.C0;
                                    id2Var3.presentFragment(se2Var);
                                    break;
                                case 20:
                                    kz8 kz8Var = new kz8(id2Var3.A0);
                                    kz8Var.s = new ad2(id2Var3, b42);
                                    id2Var3.presentFragment(kz8Var);
                                    break;
                                case 21:
                                    id2Var3.m0();
                                    break;
                                case 22:
                                    mo5 mo5Var = new mo5(-id2Var3.B0.id);
                                    mo5Var.c = id2Var3.Q0;
                                    mo5Var.p0 = id2Var3;
                                    id2Var3.presentFragment(mo5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", id2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                                    ok2 ok2Var3 = new ok2(bundle4);
                                    ok2Var3.J0(id2Var3.C0);
                                    id2Var3.presentFragment(ok2Var3);
                                    break;
                                case 24:
                                    nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = id2Var3.C0;
                                    nx6Var.t0(chatFull7, chatFull7.exported_invite);
                                    id2Var3.presentFragment(nx6Var);
                                    break;
                                default:
                                    if (!fh2.V(id2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", id2Var3.A0);
                                        ph2 ph2Var = new ph2(bundle5);
                                        TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                        ph2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ph2Var.a == null) {
                                                ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                            }
                                            ph2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ph2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ph2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ph2Var.w = (byte) 1;
                                            }
                                        }
                                        id2Var3.presentFragment(ph2Var);
                                        break;
                                    } else {
                                        id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    w3c w3cVar17 = new w3c(context2);
                    id2Var.a0 = w3cVar17;
                    f8c.Q(w3cVar17, d7c.L0(false), b8cVar, f8c.M(i11));
                    final byte b14 = 24;
                    id2Var.a0.setOnClickListener(new View.OnClickListener(id2Var) { // from class: uc2
                        public final /* synthetic */ id2 b;

                        {
                            this.b = id2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b14;
                            tz5 tz5Var = null;
                            byte b42 = 4;
                            id2 id2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = hd9.i(9, "chatMode");
                                    i92.putLong("chat_id", id2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                                    id2Var3.presentFragment(new wx1(i92));
                                    break;
                                case 1:
                                    ed2 ed2Var = id2Var3.V0;
                                    long j32 = id2Var3.G0;
                                    if (!id2Var3.s.g()) {
                                        TLRPC.User b22 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, id2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, id2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.r0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", id2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ok2 ok2Var = new ok2(bundle);
                                    ok2Var.J0(id2Var3.C0);
                                    id2Var3.presentFragment(ok2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", id2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ok2 ok2Var2 = new ok2(bundle2);
                                    ok2Var2.J0(id2Var3.C0);
                                    id2Var3.presentFragment(ok2Var2);
                                    break;
                                case 4:
                                    id2Var3.presentFragment(new lx0(id2Var3.A0));
                                    break;
                                case 5:
                                    id2Var3.presentFragment(new pj1(-id2Var3.A0));
                                    break;
                                case 6:
                                    id2Var3.presentFragment(new yi1(id2Var3.B0));
                                    break;
                                case 7:
                                    id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", id2Var3.G0);
                                    id2Var3.presentFragment(new yh1(bundle3));
                                    break;
                                case 9:
                                    id2Var3.presentFragment(new fc(id2Var3.G0));
                                    break;
                                case 10:
                                    k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    id2Var3.v0();
                                    break;
                                case 13:
                                    k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                                    break;
                                case 14:
                                    id2Var3.p0();
                                    break;
                                case 15:
                                    id2 id2Var4 = this.b;
                                    el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (cn.L1(id2Var3)) {
                                        bq6 bq6Var = new bq6(4);
                                        bq6Var.p0 = -id2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                        id2Var3.presentFragment(bq6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = id2Var3.A0;
                                    w3c w3cVar72 = id2Var3.L;
                                    xd2 xd2Var = new xd2(j42, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = id2Var3.C0;
                                    xd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            xd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            xd2Var.k0(false);
                                        }
                                    }
                                    id2Var3.presentFragment(xd2Var);
                                    break;
                                case 18:
                                    xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                                    xd2Var2.u0 = true;
                                    id2Var3.presentFragment(xd2Var2);
                                    break;
                                case 19:
                                    long j5 = id2Var3.A0;
                                    se2 se2Var = new se2(null);
                                    se2Var.w = new ArrayList();
                                    se2Var.S = false;
                                    se2Var.T = false;
                                    se2Var.I = j5;
                                    TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                                    se2Var.f = O02;
                                    se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                                    se2Var.h = id2Var3.C0;
                                    id2Var3.presentFragment(se2Var);
                                    break;
                                case 20:
                                    kz8 kz8Var = new kz8(id2Var3.A0);
                                    kz8Var.s = new ad2(id2Var3, b42);
                                    id2Var3.presentFragment(kz8Var);
                                    break;
                                case 21:
                                    id2Var3.m0();
                                    break;
                                case 22:
                                    mo5 mo5Var = new mo5(-id2Var3.B0.id);
                                    mo5Var.c = id2Var3.Q0;
                                    mo5Var.p0 = id2Var3;
                                    id2Var3.presentFragment(mo5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", id2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                                    ok2 ok2Var3 = new ok2(bundle4);
                                    ok2Var3.J0(id2Var3.C0);
                                    id2Var3.presentFragment(ok2Var3);
                                    break;
                                case 24:
                                    nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = id2Var3.C0;
                                    nx6Var.t0(chatFull7, chatFull7.exported_invite);
                                    id2Var3.presentFragment(nx6Var);
                                    break;
                                default:
                                    if (!fh2.V(id2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", id2Var3.A0);
                                        ph2 ph2Var = new ph2(bundle5);
                                        TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                        ph2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ph2Var.a == null) {
                                                ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                            }
                                            ph2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ph2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ph2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ph2Var.w = (byte) 1;
                                            }
                                        }
                                        id2Var3.presentFragment(ph2Var);
                                        break;
                                    } else {
                                        id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    w3c w3cVar18 = new w3c(context2);
                    id2Var.T = w3cVar18;
                    f8c.Q(w3cVar18, d7c.L0(false), b8cVar, f8c.M(i11));
                    final byte b15 = 25;
                    id2Var.T.setOnClickListener(new View.OnClickListener(id2Var) { // from class: uc2
                        public final /* synthetic */ id2 b;

                        {
                            this.b = id2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b15;
                            tz5 tz5Var = null;
                            byte b42 = 4;
                            id2 id2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = hd9.i(9, "chatMode");
                                    i92.putLong("chat_id", id2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                                    id2Var3.presentFragment(new wx1(i92));
                                    break;
                                case 1:
                                    ed2 ed2Var = id2Var3.V0;
                                    long j32 = id2Var3.G0;
                                    if (!id2Var3.s.g()) {
                                        TLRPC.User b22 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, id2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, id2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.r0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", id2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ok2 ok2Var = new ok2(bundle);
                                    ok2Var.J0(id2Var3.C0);
                                    id2Var3.presentFragment(ok2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", id2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ok2 ok2Var2 = new ok2(bundle2);
                                    ok2Var2.J0(id2Var3.C0);
                                    id2Var3.presentFragment(ok2Var2);
                                    break;
                                case 4:
                                    id2Var3.presentFragment(new lx0(id2Var3.A0));
                                    break;
                                case 5:
                                    id2Var3.presentFragment(new pj1(-id2Var3.A0));
                                    break;
                                case 6:
                                    id2Var3.presentFragment(new yi1(id2Var3.B0));
                                    break;
                                case 7:
                                    id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", id2Var3.G0);
                                    id2Var3.presentFragment(new yh1(bundle3));
                                    break;
                                case 9:
                                    id2Var3.presentFragment(new fc(id2Var3.G0));
                                    break;
                                case 10:
                                    k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    id2Var3.v0();
                                    break;
                                case 13:
                                    k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                                    break;
                                case 14:
                                    id2Var3.p0();
                                    break;
                                case 15:
                                    id2 id2Var4 = this.b;
                                    el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (cn.L1(id2Var3)) {
                                        bq6 bq6Var = new bq6(4);
                                        bq6Var.p0 = -id2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                        id2Var3.presentFragment(bq6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = id2Var3.A0;
                                    w3c w3cVar72 = id2Var3.L;
                                    xd2 xd2Var = new xd2(j42, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = id2Var3.C0;
                                    xd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            xd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            xd2Var.k0(false);
                                        }
                                    }
                                    id2Var3.presentFragment(xd2Var);
                                    break;
                                case 18:
                                    xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                                    xd2Var2.u0 = true;
                                    id2Var3.presentFragment(xd2Var2);
                                    break;
                                case 19:
                                    long j5 = id2Var3.A0;
                                    se2 se2Var = new se2(null);
                                    se2Var.w = new ArrayList();
                                    se2Var.S = false;
                                    se2Var.T = false;
                                    se2Var.I = j5;
                                    TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                                    se2Var.f = O02;
                                    se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                                    se2Var.h = id2Var3.C0;
                                    id2Var3.presentFragment(se2Var);
                                    break;
                                case 20:
                                    kz8 kz8Var = new kz8(id2Var3.A0);
                                    kz8Var.s = new ad2(id2Var3, b42);
                                    id2Var3.presentFragment(kz8Var);
                                    break;
                                case 21:
                                    id2Var3.m0();
                                    break;
                                case 22:
                                    mo5 mo5Var = new mo5(-id2Var3.B0.id);
                                    mo5Var.c = id2Var3.Q0;
                                    mo5Var.p0 = id2Var3;
                                    id2Var3.presentFragment(mo5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", id2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                                    ok2 ok2Var3 = new ok2(bundle4);
                                    ok2Var3.J0(id2Var3.C0);
                                    id2Var3.presentFragment(ok2Var3);
                                    break;
                                case 24:
                                    nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = id2Var3.C0;
                                    nx6Var.t0(chatFull7, chatFull7.exported_invite);
                                    id2Var3.presentFragment(nx6Var);
                                    break;
                                default:
                                    if (!fh2.V(id2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", id2Var3.A0);
                                        ph2 ph2Var = new ph2(bundle5);
                                        TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                        ph2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ph2Var.a == null) {
                                                ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                            }
                                            ph2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ph2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ph2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ph2Var.w = (byte) 1;
                                            }
                                        }
                                        id2Var3.presentFragment(ph2Var);
                                        break;
                                    } else {
                                        id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    if (fh2.y(28, id2Var.B0)) {
                        z3 = false;
                    } else {
                        w3c w3cVar19 = new w3c(context2);
                        id2Var.j0 = w3cVar19;
                        z3 = false;
                        f8c.Q(w3cVar19, d7c.L0(false), b8cVar, f8c.M(i11));
                        w3c w3cVar20 = id2Var.j0;
                        final boolean z9 = false ? 1 : 0;
                        w3cVar20.setOnClickListener(new View.OnClickListener(id2Var) { // from class: uc2
                            public final /* synthetic */ id2 b;

                            {
                                this.b = id2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = z9;
                                tz5 tz5Var = null;
                                byte b42 = 4;
                                id2 id2Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle i92 = hd9.i(9, "chatMode");
                                        i92.putLong("chat_id", id2Var3.A0);
                                        i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                                        id2Var3.presentFragment(new wx1(i92));
                                        break;
                                    case 1:
                                        ed2 ed2Var = id2Var3.V0;
                                        long j32 = id2Var3.G0;
                                        if (!id2Var3.s.g()) {
                                            TLRPC.User b22 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                            if (b22 == null) {
                                                TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                                TLRPC.ChatPhoto chatPhoto = O0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().U1(null, id2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                                    if (chatFull42 != null) {
                                                        TLRPC.Photo photo = chatFull42.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().U1(null, id2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.r0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", id2Var3.A0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        ok2 ok2Var = new ok2(bundle);
                                        ok2Var.J0(id2Var3.C0);
                                        id2Var3.presentFragment(ok2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", id2Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        ok2 ok2Var2 = new ok2(bundle2);
                                        ok2Var2.J0(id2Var3.C0);
                                        id2Var3.presentFragment(ok2Var2);
                                        break;
                                    case 4:
                                        id2Var3.presentFragment(new lx0(id2Var3.A0));
                                        break;
                                    case 5:
                                        id2Var3.presentFragment(new pj1(-id2Var3.A0));
                                        break;
                                    case 6:
                                        id2Var3.presentFragment(new yi1(id2Var3.B0));
                                        break;
                                    case 7:
                                        id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", id2Var3.G0);
                                        id2Var3.presentFragment(new yh1(bundle3));
                                        break;
                                    case 9:
                                        id2Var3.presentFragment(new fc(id2Var3.G0));
                                        break;
                                    case 10:
                                        k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                                        break;
                                    case 11:
                                        k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                                        break;
                                    case 12:
                                        id2Var3.v0();
                                        break;
                                    case 13:
                                        k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                                        break;
                                    case 14:
                                        id2Var3.p0();
                                        break;
                                    case 15:
                                        id2 id2Var4 = this.b;
                                        el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (cn.L1(id2Var3)) {
                                            bq6 bq6Var = new bq6(4);
                                            bq6Var.p0 = -id2Var3.A0;
                                            TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                            id2Var3.presentFragment(bq6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j42 = id2Var3.A0;
                                        w3c w3cVar72 = id2Var3.L;
                                        xd2 xd2Var = new xd2(j42, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                                        TLRPC.ChatFull chatFull6 = id2Var3.C0;
                                        xd2Var.c0 = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                xd2Var.p0 = tL_chatInviteExported;
                                            } else {
                                                xd2Var.k0(false);
                                            }
                                        }
                                        id2Var3.presentFragment(xd2Var);
                                        break;
                                    case 18:
                                        xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                                        xd2Var2.u0 = true;
                                        id2Var3.presentFragment(xd2Var2);
                                        break;
                                    case 19:
                                        long j5 = id2Var3.A0;
                                        se2 se2Var = new se2(null);
                                        se2Var.w = new ArrayList();
                                        se2Var.S = false;
                                        se2Var.T = false;
                                        se2Var.I = j5;
                                        TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                                        se2Var.f = O02;
                                        se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                                        se2Var.h = id2Var3.C0;
                                        id2Var3.presentFragment(se2Var);
                                        break;
                                    case 20:
                                        kz8 kz8Var = new kz8(id2Var3.A0);
                                        kz8Var.s = new ad2(id2Var3, b42);
                                        id2Var3.presentFragment(kz8Var);
                                        break;
                                    case 21:
                                        id2Var3.m0();
                                        break;
                                    case 22:
                                        mo5 mo5Var = new mo5(-id2Var3.B0.id);
                                        mo5Var.c = id2Var3.Q0;
                                        mo5Var.p0 = id2Var3;
                                        id2Var3.presentFragment(mo5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", id2Var3.A0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                                        ok2 ok2Var3 = new ok2(bundle4);
                                        ok2Var3.J0(id2Var3.C0);
                                        id2Var3.presentFragment(ok2Var3);
                                        break;
                                    case 24:
                                        nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = id2Var3.C0;
                                        nx6Var.t0(chatFull7, chatFull7.exported_invite);
                                        id2Var3.presentFragment(nx6Var);
                                        break;
                                    default:
                                        if (!fh2.V(id2Var3.B0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", id2Var3.A0);
                                            ph2 ph2Var = new ph2(bundle5);
                                            TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                            ph2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (ph2Var.a == null) {
                                                    ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                                }
                                                ph2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    ph2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    ph2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ph2Var.w = (byte) 1;
                                                }
                                            }
                                            id2Var3.presentFragment(ph2Var);
                                            break;
                                        } else {
                                            id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                            break;
                                        }
                                }
                            }
                        });
                        id2Var.k0();
                    }
                    w3c w3cVar21 = new w3c(context2);
                    id2Var.b0 = w3cVar21;
                    f8c.Q(w3cVar21, d7c.L0(z3), b8cVar, f8c.M(i11));
                    final byte b16 = 2;
                    id2Var.b0.setOnClickListener(new View.OnClickListener(id2Var) { // from class: uc2
                        public final /* synthetic */ id2 b;

                        {
                            this.b = id2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b16;
                            tz5 tz5Var = null;
                            byte b42 = 4;
                            id2 id2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = hd9.i(9, "chatMode");
                                    i92.putLong("chat_id", id2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                                    id2Var3.presentFragment(new wx1(i92));
                                    break;
                                case 1:
                                    ed2 ed2Var = id2Var3.V0;
                                    long j32 = id2Var3.G0;
                                    if (!id2Var3.s.g()) {
                                        TLRPC.User b22 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, id2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, id2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.r0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", id2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ok2 ok2Var = new ok2(bundle);
                                    ok2Var.J0(id2Var3.C0);
                                    id2Var3.presentFragment(ok2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", id2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ok2 ok2Var2 = new ok2(bundle2);
                                    ok2Var2.J0(id2Var3.C0);
                                    id2Var3.presentFragment(ok2Var2);
                                    break;
                                case 4:
                                    id2Var3.presentFragment(new lx0(id2Var3.A0));
                                    break;
                                case 5:
                                    id2Var3.presentFragment(new pj1(-id2Var3.A0));
                                    break;
                                case 6:
                                    id2Var3.presentFragment(new yi1(id2Var3.B0));
                                    break;
                                case 7:
                                    id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", id2Var3.G0);
                                    id2Var3.presentFragment(new yh1(bundle3));
                                    break;
                                case 9:
                                    id2Var3.presentFragment(new fc(id2Var3.G0));
                                    break;
                                case 10:
                                    k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    id2Var3.v0();
                                    break;
                                case 13:
                                    k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                                    break;
                                case 14:
                                    id2Var3.p0();
                                    break;
                                case 15:
                                    id2 id2Var4 = this.b;
                                    el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (cn.L1(id2Var3)) {
                                        bq6 bq6Var = new bq6(4);
                                        bq6Var.p0 = -id2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                        id2Var3.presentFragment(bq6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = id2Var3.A0;
                                    w3c w3cVar72 = id2Var3.L;
                                    xd2 xd2Var = new xd2(j42, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = id2Var3.C0;
                                    xd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            xd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            xd2Var.k0(false);
                                        }
                                    }
                                    id2Var3.presentFragment(xd2Var);
                                    break;
                                case 18:
                                    xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                                    xd2Var2.u0 = true;
                                    id2Var3.presentFragment(xd2Var2);
                                    break;
                                case 19:
                                    long j5 = id2Var3.A0;
                                    se2 se2Var = new se2(null);
                                    se2Var.w = new ArrayList();
                                    se2Var.S = false;
                                    se2Var.T = false;
                                    se2Var.I = j5;
                                    TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                                    se2Var.f = O02;
                                    se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                                    se2Var.h = id2Var3.C0;
                                    id2Var3.presentFragment(se2Var);
                                    break;
                                case 20:
                                    kz8 kz8Var = new kz8(id2Var3.A0);
                                    kz8Var.s = new ad2(id2Var3, b42);
                                    id2Var3.presentFragment(kz8Var);
                                    break;
                                case 21:
                                    id2Var3.m0();
                                    break;
                                case 22:
                                    mo5 mo5Var = new mo5(-id2Var3.B0.id);
                                    mo5Var.c = id2Var3.Q0;
                                    mo5Var.p0 = id2Var3;
                                    id2Var3.presentFragment(mo5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", id2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                                    ok2 ok2Var3 = new ok2(bundle4);
                                    ok2Var3.J0(id2Var3.C0);
                                    id2Var3.presentFragment(ok2Var3);
                                    break;
                                case 24:
                                    nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = id2Var3.C0;
                                    nx6Var.t0(chatFull7, chatFull7.exported_invite);
                                    id2Var3.presentFragment(nx6Var);
                                    break;
                                default:
                                    if (!fh2.V(id2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", id2Var3.A0);
                                        ph2 ph2Var = new ph2(bundle5);
                                        TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                        ph2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ph2Var.a == null) {
                                                ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                            }
                                            ph2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ph2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ph2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ph2Var.w = (byte) 1;
                                            }
                                        }
                                        id2Var3.presentFragment(ph2Var);
                                        break;
                                    } else {
                                        id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    w3c w3cVar22 = new w3c(context2);
                    id2Var.Y = w3cVar22;
                    f8c.Q(w3cVar22, d7c.L0(z3), b8cVar, f8c.M(i11));
                    final byte b17 = 3;
                    id2Var.Y.setOnClickListener(new View.OnClickListener(id2Var) { // from class: uc2
                        public final /* synthetic */ id2 b;

                        {
                            this.b = id2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b17;
                            tz5 tz5Var = null;
                            byte b42 = 4;
                            id2 id2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = hd9.i(9, "chatMode");
                                    i92.putLong("chat_id", id2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                                    id2Var3.presentFragment(new wx1(i92));
                                    break;
                                case 1:
                                    ed2 ed2Var = id2Var3.V0;
                                    long j32 = id2Var3.G0;
                                    if (!id2Var3.s.g()) {
                                        TLRPC.User b22 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, id2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, id2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.r0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", id2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ok2 ok2Var = new ok2(bundle);
                                    ok2Var.J0(id2Var3.C0);
                                    id2Var3.presentFragment(ok2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", id2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ok2 ok2Var2 = new ok2(bundle2);
                                    ok2Var2.J0(id2Var3.C0);
                                    id2Var3.presentFragment(ok2Var2);
                                    break;
                                case 4:
                                    id2Var3.presentFragment(new lx0(id2Var3.A0));
                                    break;
                                case 5:
                                    id2Var3.presentFragment(new pj1(-id2Var3.A0));
                                    break;
                                case 6:
                                    id2Var3.presentFragment(new yi1(id2Var3.B0));
                                    break;
                                case 7:
                                    id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", id2Var3.G0);
                                    id2Var3.presentFragment(new yh1(bundle3));
                                    break;
                                case 9:
                                    id2Var3.presentFragment(new fc(id2Var3.G0));
                                    break;
                                case 10:
                                    k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    id2Var3.v0();
                                    break;
                                case 13:
                                    k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                                    break;
                                case 14:
                                    id2Var3.p0();
                                    break;
                                case 15:
                                    id2 id2Var4 = this.b;
                                    el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (cn.L1(id2Var3)) {
                                        bq6 bq6Var = new bq6(4);
                                        bq6Var.p0 = -id2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                        id2Var3.presentFragment(bq6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = id2Var3.A0;
                                    w3c w3cVar72 = id2Var3.L;
                                    xd2 xd2Var = new xd2(j42, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = id2Var3.C0;
                                    xd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            xd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            xd2Var.k0(false);
                                        }
                                    }
                                    id2Var3.presentFragment(xd2Var);
                                    break;
                                case 18:
                                    xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                                    xd2Var2.u0 = true;
                                    id2Var3.presentFragment(xd2Var2);
                                    break;
                                case 19:
                                    long j5 = id2Var3.A0;
                                    se2 se2Var = new se2(null);
                                    se2Var.w = new ArrayList();
                                    se2Var.S = false;
                                    se2Var.T = false;
                                    se2Var.I = j5;
                                    TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                                    se2Var.f = O02;
                                    se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                                    se2Var.h = id2Var3.C0;
                                    id2Var3.presentFragment(se2Var);
                                    break;
                                case 20:
                                    kz8 kz8Var = new kz8(id2Var3.A0);
                                    kz8Var.s = new ad2(id2Var3, b42);
                                    id2Var3.presentFragment(kz8Var);
                                    break;
                                case 21:
                                    id2Var3.m0();
                                    break;
                                case 22:
                                    mo5 mo5Var = new mo5(-id2Var3.B0.id);
                                    mo5Var.c = id2Var3.Q0;
                                    mo5Var.p0 = id2Var3;
                                    id2Var3.presentFragment(mo5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", id2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                                    ok2 ok2Var3 = new ok2(bundle4);
                                    ok2Var3.J0(id2Var3.C0);
                                    id2Var3.presentFragment(ok2Var3);
                                    break;
                                case 24:
                                    nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = id2Var3.C0;
                                    nx6Var.t0(chatFull7, chatFull7.exported_invite);
                                    id2Var3.presentFragment(nx6Var);
                                    break;
                                default:
                                    if (!fh2.V(id2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", id2Var3.A0);
                                        ph2 ph2Var = new ph2(bundle5);
                                        TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                        ph2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ph2Var.a == null) {
                                                ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                            }
                                            ph2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ph2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ph2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ph2Var.w = (byte) 1;
                                            }
                                        }
                                        id2Var3.presentFragment(ph2Var);
                                        break;
                                    } else {
                                        id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    if (!fh2.V(id2Var.B0)) {
                        w3c w3cVar23 = new w3c(context2);
                        id2Var.Z = w3cVar23;
                        f8c.Q(w3cVar23, d7c.L0(false), b8cVar, f8c.M(i11));
                        final byte b18 = 4;
                        id2Var.Z.setOnClickListener(new View.OnClickListener(id2Var) { // from class: uc2
                            public final /* synthetic */ id2 b;

                            {
                                this.b = id2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b18;
                                tz5 tz5Var = null;
                                byte b42 = 4;
                                id2 id2Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle i92 = hd9.i(9, "chatMode");
                                        i92.putLong("chat_id", id2Var3.A0);
                                        i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                                        id2Var3.presentFragment(new wx1(i92));
                                        break;
                                    case 1:
                                        ed2 ed2Var = id2Var3.V0;
                                        long j32 = id2Var3.G0;
                                        if (!id2Var3.s.g()) {
                                            TLRPC.User b22 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                            if (b22 == null) {
                                                TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                                TLRPC.ChatPhoto chatPhoto = O0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().U1(null, id2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                                    if (chatFull42 != null) {
                                                        TLRPC.Photo photo = chatFull42.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().U1(null, id2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.r0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", id2Var3.A0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        ok2 ok2Var = new ok2(bundle);
                                        ok2Var.J0(id2Var3.C0);
                                        id2Var3.presentFragment(ok2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", id2Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        ok2 ok2Var2 = new ok2(bundle2);
                                        ok2Var2.J0(id2Var3.C0);
                                        id2Var3.presentFragment(ok2Var2);
                                        break;
                                    case 4:
                                        id2Var3.presentFragment(new lx0(id2Var3.A0));
                                        break;
                                    case 5:
                                        id2Var3.presentFragment(new pj1(-id2Var3.A0));
                                        break;
                                    case 6:
                                        id2Var3.presentFragment(new yi1(id2Var3.B0));
                                        break;
                                    case 7:
                                        id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", id2Var3.G0);
                                        id2Var3.presentFragment(new yh1(bundle3));
                                        break;
                                    case 9:
                                        id2Var3.presentFragment(new fc(id2Var3.G0));
                                        break;
                                    case 10:
                                        k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                                        break;
                                    case 11:
                                        k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                                        break;
                                    case 12:
                                        id2Var3.v0();
                                        break;
                                    case 13:
                                        k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                                        break;
                                    case 14:
                                        id2Var3.p0();
                                        break;
                                    case 15:
                                        id2 id2Var4 = this.b;
                                        el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (cn.L1(id2Var3)) {
                                            bq6 bq6Var = new bq6(4);
                                            bq6Var.p0 = -id2Var3.A0;
                                            TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                            id2Var3.presentFragment(bq6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j42 = id2Var3.A0;
                                        w3c w3cVar72 = id2Var3.L;
                                        xd2 xd2Var = new xd2(j42, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                                        TLRPC.ChatFull chatFull6 = id2Var3.C0;
                                        xd2Var.c0 = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                xd2Var.p0 = tL_chatInviteExported;
                                            } else {
                                                xd2Var.k0(false);
                                            }
                                        }
                                        id2Var3.presentFragment(xd2Var);
                                        break;
                                    case 18:
                                        xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                                        xd2Var2.u0 = true;
                                        id2Var3.presentFragment(xd2Var2);
                                        break;
                                    case 19:
                                        long j5 = id2Var3.A0;
                                        se2 se2Var = new se2(null);
                                        se2Var.w = new ArrayList();
                                        se2Var.S = false;
                                        se2Var.T = false;
                                        se2Var.I = j5;
                                        TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                                        se2Var.f = O02;
                                        se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                                        se2Var.h = id2Var3.C0;
                                        id2Var3.presentFragment(se2Var);
                                        break;
                                    case 20:
                                        kz8 kz8Var = new kz8(id2Var3.A0);
                                        kz8Var.s = new ad2(id2Var3, b42);
                                        id2Var3.presentFragment(kz8Var);
                                        break;
                                    case 21:
                                        id2Var3.m0();
                                        break;
                                    case 22:
                                        mo5 mo5Var = new mo5(-id2Var3.B0.id);
                                        mo5Var.c = id2Var3.Q0;
                                        mo5Var.p0 = id2Var3;
                                        id2Var3.presentFragment(mo5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", id2Var3.A0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                                        ok2 ok2Var3 = new ok2(bundle4);
                                        ok2Var3.J0(id2Var3.C0);
                                        id2Var3.presentFragment(ok2Var3);
                                        break;
                                    case 24:
                                        nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = id2Var3.C0;
                                        nx6Var.t0(chatFull7, chatFull7.exported_invite);
                                        id2Var3.presentFragment(nx6Var);
                                        break;
                                    default:
                                        if (!fh2.V(id2Var3.B0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", id2Var3.A0);
                                            ph2 ph2Var = new ph2(bundle5);
                                            TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                            ph2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (ph2Var.a == null) {
                                                    ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                                }
                                                ph2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    ph2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    ph2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ph2Var.w = (byte) 1;
                                                }
                                            }
                                            id2Var3.presentFragment(ph2Var);
                                            break;
                                        } else {
                                            id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                            break;
                                        }
                                }
                            }
                        });
                    }
                    w3c w3cVar24 = new w3c(context2);
                    id2Var.e0 = w3cVar24;
                    w3cVar24.o(R.drawable.menu_feature_premium, i0(uo6.L0(2131752408)), false);
                    f8c.Q(id2Var.e0, d7c.L0(false), b8cVar, f8c.M(i11));
                    final byte b19 = 5;
                    id2Var.e0.setOnClickListener(new View.OnClickListener(id2Var) { // from class: uc2
                        public final /* synthetic */ id2 b;

                        {
                            this.b = id2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b19;
                            tz5 tz5Var = null;
                            byte b42 = 4;
                            id2 id2Var3 = this.b;
                            switch (b32) {
                                case 0:
                                    Bundle i92 = hd9.i(9, "chatMode");
                                    i92.putLong("chat_id", id2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                                    id2Var3.presentFragment(new wx1(i92));
                                    break;
                                case 1:
                                    ed2 ed2Var = id2Var3.V0;
                                    long j32 = id2Var3.G0;
                                    if (!id2Var3.s.g()) {
                                        TLRPC.User b22 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b22 == null) {
                                            TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, id2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, id2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.r0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", id2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ok2 ok2Var = new ok2(bundle);
                                    ok2Var.J0(id2Var3.C0);
                                    id2Var3.presentFragment(ok2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", id2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ok2 ok2Var2 = new ok2(bundle2);
                                    ok2Var2.J0(id2Var3.C0);
                                    id2Var3.presentFragment(ok2Var2);
                                    break;
                                case 4:
                                    id2Var3.presentFragment(new lx0(id2Var3.A0));
                                    break;
                                case 5:
                                    id2Var3.presentFragment(new pj1(-id2Var3.A0));
                                    break;
                                case 6:
                                    id2Var3.presentFragment(new yi1(id2Var3.B0));
                                    break;
                                case 7:
                                    id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", id2Var3.G0);
                                    id2Var3.presentFragment(new yh1(bundle3));
                                    break;
                                case 9:
                                    id2Var3.presentFragment(new fc(id2Var3.G0));
                                    break;
                                case 10:
                                    k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    id2Var3.v0();
                                    break;
                                case 13:
                                    k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                                    break;
                                case 14:
                                    id2Var3.p0();
                                    break;
                                case 15:
                                    id2 id2Var4 = this.b;
                                    el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (cn.L1(id2Var3)) {
                                        bq6 bq6Var = new bq6(4);
                                        bq6Var.p0 = -id2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                        id2Var3.presentFragment(bq6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = id2Var3.A0;
                                    w3c w3cVar72 = id2Var3.L;
                                    xd2 xd2Var = new xd2(j42, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = id2Var3.C0;
                                    xd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            xd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            xd2Var.k0(false);
                                        }
                                    }
                                    id2Var3.presentFragment(xd2Var);
                                    break;
                                case 18:
                                    xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                                    xd2Var2.u0 = true;
                                    id2Var3.presentFragment(xd2Var2);
                                    break;
                                case 19:
                                    long j5 = id2Var3.A0;
                                    se2 se2Var = new se2(null);
                                    se2Var.w = new ArrayList();
                                    se2Var.S = false;
                                    se2Var.T = false;
                                    se2Var.I = j5;
                                    TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                                    se2Var.f = O02;
                                    se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                                    se2Var.h = id2Var3.C0;
                                    id2Var3.presentFragment(se2Var);
                                    break;
                                case 20:
                                    kz8 kz8Var = new kz8(id2Var3.A0);
                                    kz8Var.s = new ad2(id2Var3, b42);
                                    id2Var3.presentFragment(kz8Var);
                                    break;
                                case 21:
                                    id2Var3.m0();
                                    break;
                                case 22:
                                    mo5 mo5Var = new mo5(-id2Var3.B0.id);
                                    mo5Var.c = id2Var3.Q0;
                                    mo5Var.p0 = id2Var3;
                                    id2Var3.presentFragment(mo5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", id2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                                    ok2 ok2Var3 = new ok2(bundle4);
                                    ok2Var3.J0(id2Var3.C0);
                                    id2Var3.presentFragment(ok2Var3);
                                    break;
                                case 24:
                                    nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = id2Var3.C0;
                                    nx6Var.t0(chatFull7, chatFull7.exported_invite);
                                    id2Var3.presentFragment(nx6Var);
                                    break;
                                default:
                                    if (!fh2.V(id2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", id2Var3.A0);
                                        ph2 ph2Var = new ph2(bundle5);
                                        TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                        ph2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ph2Var.a == null) {
                                                ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                            }
                                            ph2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ph2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ph2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ph2Var.w = (byte) 1;
                                            }
                                        }
                                        id2Var3.presentFragment(ph2Var);
                                        break;
                                    } else {
                                        id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    id2Var.e0.setVisibility(8);
                    if (!fh2.T(id2Var.B0) || id2Var.B0.gigagroup) {
                        w3c w3cVar25 = new w3c(context2);
                        id2Var.d0 = w3cVar25;
                        w3cVar25.o(R.drawable.msg_log, uo6.L0(2131751002), false);
                        f8c.Q(id2Var.d0, d7c.L0(false), b8cVar, f8c.M(i11));
                        final byte b20 = 6;
                        id2Var.d0.setOnClickListener(new View.OnClickListener(id2Var) { // from class: uc2
                            public final /* synthetic */ id2 b;

                            {
                                this.b = id2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b20;
                                tz5 tz5Var = null;
                                byte b42 = 4;
                                id2 id2Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle i92 = hd9.i(9, "chatMode");
                                        i92.putLong("chat_id", id2Var3.A0);
                                        i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                                        id2Var3.presentFragment(new wx1(i92));
                                        break;
                                    case 1:
                                        ed2 ed2Var = id2Var3.V0;
                                        long j32 = id2Var3.G0;
                                        if (!id2Var3.s.g()) {
                                            TLRPC.User b22 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                            if (b22 == null) {
                                                TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                                TLRPC.ChatPhoto chatPhoto = O0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().U1(null, id2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                                    if (chatFull42 != null) {
                                                        TLRPC.Photo photo = chatFull42.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().U1(null, id2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.r0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", id2Var3.A0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        ok2 ok2Var = new ok2(bundle);
                                        ok2Var.J0(id2Var3.C0);
                                        id2Var3.presentFragment(ok2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", id2Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        ok2 ok2Var2 = new ok2(bundle2);
                                        ok2Var2.J0(id2Var3.C0);
                                        id2Var3.presentFragment(ok2Var2);
                                        break;
                                    case 4:
                                        id2Var3.presentFragment(new lx0(id2Var3.A0));
                                        break;
                                    case 5:
                                        id2Var3.presentFragment(new pj1(-id2Var3.A0));
                                        break;
                                    case 6:
                                        id2Var3.presentFragment(new yi1(id2Var3.B0));
                                        break;
                                    case 7:
                                        id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", id2Var3.G0);
                                        id2Var3.presentFragment(new yh1(bundle3));
                                        break;
                                    case 9:
                                        id2Var3.presentFragment(new fc(id2Var3.G0));
                                        break;
                                    case 10:
                                        k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                                        break;
                                    case 11:
                                        k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                                        break;
                                    case 12:
                                        id2Var3.v0();
                                        break;
                                    case 13:
                                        k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                                        break;
                                    case 14:
                                        id2Var3.p0();
                                        break;
                                    case 15:
                                        id2 id2Var4 = this.b;
                                        el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (cn.L1(id2Var3)) {
                                            bq6 bq6Var = new bq6(4);
                                            bq6Var.p0 = -id2Var3.A0;
                                            TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                            id2Var3.presentFragment(bq6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j42 = id2Var3.A0;
                                        w3c w3cVar72 = id2Var3.L;
                                        xd2 xd2Var = new xd2(j42, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                                        TLRPC.ChatFull chatFull6 = id2Var3.C0;
                                        xd2Var.c0 = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                xd2Var.p0 = tL_chatInviteExported;
                                            } else {
                                                xd2Var.k0(false);
                                            }
                                        }
                                        id2Var3.presentFragment(xd2Var);
                                        break;
                                    case 18:
                                        xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                                        xd2Var2.u0 = true;
                                        id2Var3.presentFragment(xd2Var2);
                                        break;
                                    case 19:
                                        long j5 = id2Var3.A0;
                                        se2 se2Var = new se2(null);
                                        se2Var.w = new ArrayList();
                                        se2Var.S = false;
                                        se2Var.T = false;
                                        se2Var.I = j5;
                                        TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                                        se2Var.f = O02;
                                        se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                                        se2Var.h = id2Var3.C0;
                                        id2Var3.presentFragment(se2Var);
                                        break;
                                    case 20:
                                        kz8 kz8Var = new kz8(id2Var3.A0);
                                        kz8Var.s = new ad2(id2Var3, b42);
                                        id2Var3.presentFragment(kz8Var);
                                        break;
                                    case 21:
                                        id2Var3.m0();
                                        break;
                                    case 22:
                                        mo5 mo5Var = new mo5(-id2Var3.B0.id);
                                        mo5Var.c = id2Var3.Q0;
                                        mo5Var.p0 = id2Var3;
                                        id2Var3.presentFragment(mo5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", id2Var3.A0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                                        ok2 ok2Var3 = new ok2(bundle4);
                                        ok2Var3.J0(id2Var3.C0);
                                        id2Var3.presentFragment(ok2Var3);
                                        break;
                                    case 24:
                                        nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = id2Var3.C0;
                                        nx6Var.t0(chatFull7, chatFull7.exported_invite);
                                        id2Var3.presentFragment(nx6Var);
                                        break;
                                    default:
                                        if (!fh2.V(id2Var3.B0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", id2Var3.A0);
                                            ph2 ph2Var = new ph2(bundle5);
                                            TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                            ph2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (ph2Var.a == null) {
                                                    ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                                }
                                                ph2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    ph2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    ph2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ph2Var.w = (byte) 1;
                                                }
                                            }
                                            id2Var3.presentFragment(ph2Var);
                                            break;
                                        } else {
                                            id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                            break;
                                        }
                                }
                            }
                        });
                    }
                    if (fh2.R(id2Var.B0)) {
                        w3c w3cVar26 = new w3c(context2);
                        id2Var.f0 = w3cVar26;
                        w3cVar26.o(R.drawable.msg_stats, uo6.L0(2131744344), true);
                        f8c.Q(id2Var.f0, d7c.L0(false), b8cVar, f8c.M(i11));
                        final byte b21 = 7;
                        id2Var.f0.setOnClickListener(new View.OnClickListener(id2Var) { // from class: uc2
                            public final /* synthetic */ id2 b;

                            {
                                this.b = id2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b32 = b21;
                                tz5 tz5Var = null;
                                byte b42 = 4;
                                id2 id2Var3 = this.b;
                                switch (b32) {
                                    case 0:
                                        Bundle i92 = hd9.i(9, "chatMode");
                                        i92.putLong("chat_id", id2Var3.A0);
                                        i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                                        id2Var3.presentFragment(new wx1(i92));
                                        break;
                                    case 1:
                                        ed2 ed2Var = id2Var3.V0;
                                        long j32 = id2Var3.G0;
                                        if (!id2Var3.s.g()) {
                                            TLRPC.User b22 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                            if (b22 == null) {
                                                TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                                TLRPC.ChatPhoto chatPhoto = O0.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().U1(null, id2Var3, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                    int i102 = chatPhoto2.dc_id;
                                                    if (i102 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i102;
                                                    }
                                                    TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                                    if (chatFull42 != null) {
                                                        TLRPC.Photo photo = chatFull42.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().U1(null, id2Var3, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                                    int i112 = userProfilePhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i112;
                                                    }
                                                    PhotoViewer.r0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", id2Var3.A0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        ok2 ok2Var = new ok2(bundle);
                                        ok2Var.J0(id2Var3.C0);
                                        id2Var3.presentFragment(ok2Var);
                                        break;
                                    case 3:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", id2Var3.A0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        ok2 ok2Var2 = new ok2(bundle2);
                                        ok2Var2.J0(id2Var3.C0);
                                        id2Var3.presentFragment(ok2Var2);
                                        break;
                                    case 4:
                                        id2Var3.presentFragment(new lx0(id2Var3.A0));
                                        break;
                                    case 5:
                                        id2Var3.presentFragment(new pj1(-id2Var3.A0));
                                        break;
                                    case 6:
                                        id2Var3.presentFragment(new yi1(id2Var3.B0));
                                        break;
                                    case 7:
                                        id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                                        break;
                                    case 8:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", id2Var3.G0);
                                        id2Var3.presentFragment(new yh1(bundle3));
                                        break;
                                    case 9:
                                        id2Var3.presentFragment(new fc(id2Var3.G0));
                                        break;
                                    case 10:
                                        k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                                        break;
                                    case 11:
                                        k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                                        break;
                                    case 12:
                                        id2Var3.v0();
                                        break;
                                    case 13:
                                        k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                                        break;
                                    case 14:
                                        id2Var3.p0();
                                        break;
                                    case 15:
                                        id2 id2Var4 = this.b;
                                        el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                                        break;
                                    case 16:
                                        if (cn.L1(id2Var3)) {
                                            bq6 bq6Var = new bq6(4);
                                            bq6Var.p0 = -id2Var3.A0;
                                            TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                            id2Var3.presentFragment(bq6Var);
                                            break;
                                        }
                                        break;
                                    case 17:
                                        long j42 = id2Var3.A0;
                                        w3c w3cVar72 = id2Var3.L;
                                        xd2 xd2Var = new xd2(j42, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                                        TLRPC.ChatFull chatFull6 = id2Var3.C0;
                                        xd2Var.c0 = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                xd2Var.p0 = tL_chatInviteExported;
                                            } else {
                                                xd2Var.k0(false);
                                            }
                                        }
                                        id2Var3.presentFragment(xd2Var);
                                        break;
                                    case 18:
                                        xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                                        xd2Var2.u0 = true;
                                        id2Var3.presentFragment(xd2Var2);
                                        break;
                                    case 19:
                                        long j5 = id2Var3.A0;
                                        se2 se2Var = new se2(null);
                                        se2Var.w = new ArrayList();
                                        se2Var.S = false;
                                        se2Var.T = false;
                                        se2Var.I = j5;
                                        TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                                        se2Var.f = O02;
                                        se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                                        se2Var.h = id2Var3.C0;
                                        id2Var3.presentFragment(se2Var);
                                        break;
                                    case 20:
                                        kz8 kz8Var = new kz8(id2Var3.A0);
                                        kz8Var.s = new ad2(id2Var3, b42);
                                        id2Var3.presentFragment(kz8Var);
                                        break;
                                    case 21:
                                        id2Var3.m0();
                                        break;
                                    case 22:
                                        mo5 mo5Var = new mo5(-id2Var3.B0.id);
                                        mo5Var.c = id2Var3.Q0;
                                        mo5Var.p0 = id2Var3;
                                        id2Var3.presentFragment(mo5Var);
                                        break;
                                    case 23:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", id2Var3.A0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                                        ok2 ok2Var3 = new ok2(bundle4);
                                        ok2Var3.J0(id2Var3.C0);
                                        id2Var3.presentFragment(ok2Var3);
                                        break;
                                    case 24:
                                        nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = id2Var3.C0;
                                        nx6Var.t0(chatFull7, chatFull7.exported_invite);
                                        id2Var3.presentFragment(nx6Var);
                                        break;
                                    default:
                                        if (!fh2.V(id2Var3.B0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", id2Var3.A0);
                                            ph2 ph2Var = new ph2(bundle5);
                                            TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                            ph2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (ph2Var.a == null) {
                                                    ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                                }
                                                ph2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    ph2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    ph2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ph2Var.w = (byte) 1;
                                                }
                                            }
                                            id2Var3.presentFragment(ph2Var);
                                            break;
                                        } else {
                                            id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                            break;
                                        }
                                }
                            }
                        });
                    }
                    id2Var.W.addView(id2Var.T, eff.o(-1, i2));
                    w3cVar = id2Var.j0;
                    if (w3cVar != null) {
                        id2Var.W.addView(w3cVar, eff.o(-1, i2));
                    }
                    if (!id2Var.N0 && !id2Var.B0.gigagroup) {
                        id2Var.W.addView(id2Var.c0, eff.o(-1, i2));
                    }
                    if (!id2Var.N0) {
                        id2Var.W.addView(id2Var.a0, eff.o(-1, i2));
                    }
                    id2Var.W.addView(id2Var.b0, eff.o(-1, i2));
                    id2Var.W.addView(id2Var.Y, eff.o(-1, i2));
                    w3cVar2 = id2Var.Z;
                    if (w3cVar2 != null && (chatFull2 = id2Var.C0) != null && chatFull2.requests_pending > 0) {
                        id2Var.W.addView(w3cVar2, eff.o(-1, i2));
                    }
                    if (id2Var.N0) {
                        id2Var.W.addView(id2Var.a0, eff.o(-1, i2));
                    }
                    if (!id2Var.N0 || id2Var.B0.gigagroup) {
                        i6 = -1;
                        id2Var.W.addView(id2Var.c0, eff.o(-1, i2));
                    } else {
                        i6 = -1;
                    }
                    w3cVar3 = id2Var.f0;
                    if (w3cVar3 != null) {
                        id2Var.W.addView(w3cVar3, eff.o(i6, i2));
                    }
                    w3cVar4 = id2Var.d0;
                    if (w3cVar4 != null) {
                        id2Var.W.addView(w3cVar4, eff.o(i6, i2));
                    }
                    w3cVar5 = id2Var.e0;
                    if (w3cVar5 != null) {
                        id2Var.W.addView(w3cVar5, eff.o(i6, i2));
                    }
                    if (id2Var.e0 != null && id2Var.getMessagesController().r4.R2.f() && fh2.V(id2Var.B0)) {
                        id2Var.e0.setVisibility(0);
                    }
                    w3cVar6 = id2Var.d0;
                    if (w3cVar6 != null) {
                        w3c w3cVar27 = id2Var.e0;
                        w3cVar6.setNeedDivider(w3cVar27 != null && w3cVar27.getVisibility() == 0);
                    }
                }
            }
            i5 = 0;
            w3cVar16.setVisibility(i5);
            final byte b132 = 23;
            id2Var.c0.setOnClickListener(new View.OnClickListener(id2Var) { // from class: uc2
                public final /* synthetic */ id2 b;

                {
                    this.b = id2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b132;
                    tz5 tz5Var = null;
                    byte b42 = 4;
                    id2 id2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = hd9.i(9, "chatMode");
                            i92.putLong("chat_id", id2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                            id2Var3.presentFragment(new wx1(i92));
                            break;
                        case 1:
                            ed2 ed2Var = id2Var3.V0;
                            long j32 = id2Var3.G0;
                            if (!id2Var3.s.g()) {
                                TLRPC.User b22 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", id2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ok2 ok2Var = new ok2(bundle);
                            ok2Var.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", id2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ok2 ok2Var2 = new ok2(bundle2);
                            ok2Var2.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var2);
                            break;
                        case 4:
                            id2Var3.presentFragment(new lx0(id2Var3.A0));
                            break;
                        case 5:
                            id2Var3.presentFragment(new pj1(-id2Var3.A0));
                            break;
                        case 6:
                            id2Var3.presentFragment(new yi1(id2Var3.B0));
                            break;
                        case 7:
                            id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", id2Var3.G0);
                            id2Var3.presentFragment(new yh1(bundle3));
                            break;
                        case 9:
                            id2Var3.presentFragment(new fc(id2Var3.G0));
                            break;
                        case 10:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                            break;
                        case 11:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                            break;
                        case 12:
                            id2Var3.v0();
                            break;
                        case 13:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                            break;
                        case 14:
                            id2Var3.p0();
                            break;
                        case 15:
                            id2 id2Var4 = this.b;
                            el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(id2Var3)) {
                                bq6 bq6Var = new bq6(4);
                                bq6Var.p0 = -id2Var3.A0;
                                TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                id2Var3.presentFragment(bq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = id2Var3.A0;
                            w3c w3cVar72 = id2Var3.L;
                            xd2 xd2Var = new xd2(j42, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = id2Var3.C0;
                            xd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xd2Var.k0(false);
                                }
                            }
                            id2Var3.presentFragment(xd2Var);
                            break;
                        case 18:
                            xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                            xd2Var2.u0 = true;
                            id2Var3.presentFragment(xd2Var2);
                            break;
                        case 19:
                            long j5 = id2Var3.A0;
                            se2 se2Var = new se2(null);
                            se2Var.w = new ArrayList();
                            se2Var.S = false;
                            se2Var.T = false;
                            se2Var.I = j5;
                            TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                            se2Var.f = O02;
                            se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                            se2Var.h = id2Var3.C0;
                            id2Var3.presentFragment(se2Var);
                            break;
                        case 20:
                            kz8 kz8Var = new kz8(id2Var3.A0);
                            kz8Var.s = new ad2(id2Var3, b42);
                            id2Var3.presentFragment(kz8Var);
                            break;
                        case 21:
                            id2Var3.m0();
                            break;
                        case 22:
                            mo5 mo5Var = new mo5(-id2Var3.B0.id);
                            mo5Var.c = id2Var3.Q0;
                            mo5Var.p0 = id2Var3;
                            id2Var3.presentFragment(mo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", id2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                            ok2 ok2Var3 = new ok2(bundle4);
                            ok2Var3.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var3);
                            break;
                        case 24:
                            nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = id2Var3.C0;
                            nx6Var.t0(chatFull7, chatFull7.exported_invite);
                            id2Var3.presentFragment(nx6Var);
                            break;
                        default:
                            if (!fh2.V(id2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", id2Var3.A0);
                                ph2 ph2Var = new ph2(bundle5);
                                TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                ph2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ph2Var.a == null) {
                                        ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                    }
                                    ph2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ph2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ph2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ph2Var.w = (byte) 1;
                                    }
                                }
                                id2Var3.presentFragment(ph2Var);
                                break;
                            } else {
                                id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                break;
                            }
                    }
                }
            });
            w3c w3cVar172 = new w3c(context2);
            id2Var.a0 = w3cVar172;
            f8c.Q(w3cVar172, d7c.L0(false), b8cVar, f8c.M(i11));
            final byte b142 = 24;
            id2Var.a0.setOnClickListener(new View.OnClickListener(id2Var) { // from class: uc2
                public final /* synthetic */ id2 b;

                {
                    this.b = id2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b142;
                    tz5 tz5Var = null;
                    byte b42 = 4;
                    id2 id2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = hd9.i(9, "chatMode");
                            i92.putLong("chat_id", id2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                            id2Var3.presentFragment(new wx1(i92));
                            break;
                        case 1:
                            ed2 ed2Var = id2Var3.V0;
                            long j32 = id2Var3.G0;
                            if (!id2Var3.s.g()) {
                                TLRPC.User b22 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", id2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ok2 ok2Var = new ok2(bundle);
                            ok2Var.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", id2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ok2 ok2Var2 = new ok2(bundle2);
                            ok2Var2.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var2);
                            break;
                        case 4:
                            id2Var3.presentFragment(new lx0(id2Var3.A0));
                            break;
                        case 5:
                            id2Var3.presentFragment(new pj1(-id2Var3.A0));
                            break;
                        case 6:
                            id2Var3.presentFragment(new yi1(id2Var3.B0));
                            break;
                        case 7:
                            id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", id2Var3.G0);
                            id2Var3.presentFragment(new yh1(bundle3));
                            break;
                        case 9:
                            id2Var3.presentFragment(new fc(id2Var3.G0));
                            break;
                        case 10:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                            break;
                        case 11:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                            break;
                        case 12:
                            id2Var3.v0();
                            break;
                        case 13:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                            break;
                        case 14:
                            id2Var3.p0();
                            break;
                        case 15:
                            id2 id2Var4 = this.b;
                            el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(id2Var3)) {
                                bq6 bq6Var = new bq6(4);
                                bq6Var.p0 = -id2Var3.A0;
                                TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                id2Var3.presentFragment(bq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = id2Var3.A0;
                            w3c w3cVar72 = id2Var3.L;
                            xd2 xd2Var = new xd2(j42, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = id2Var3.C0;
                            xd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xd2Var.k0(false);
                                }
                            }
                            id2Var3.presentFragment(xd2Var);
                            break;
                        case 18:
                            xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                            xd2Var2.u0 = true;
                            id2Var3.presentFragment(xd2Var2);
                            break;
                        case 19:
                            long j5 = id2Var3.A0;
                            se2 se2Var = new se2(null);
                            se2Var.w = new ArrayList();
                            se2Var.S = false;
                            se2Var.T = false;
                            se2Var.I = j5;
                            TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                            se2Var.f = O02;
                            se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                            se2Var.h = id2Var3.C0;
                            id2Var3.presentFragment(se2Var);
                            break;
                        case 20:
                            kz8 kz8Var = new kz8(id2Var3.A0);
                            kz8Var.s = new ad2(id2Var3, b42);
                            id2Var3.presentFragment(kz8Var);
                            break;
                        case 21:
                            id2Var3.m0();
                            break;
                        case 22:
                            mo5 mo5Var = new mo5(-id2Var3.B0.id);
                            mo5Var.c = id2Var3.Q0;
                            mo5Var.p0 = id2Var3;
                            id2Var3.presentFragment(mo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", id2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                            ok2 ok2Var3 = new ok2(bundle4);
                            ok2Var3.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var3);
                            break;
                        case 24:
                            nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = id2Var3.C0;
                            nx6Var.t0(chatFull7, chatFull7.exported_invite);
                            id2Var3.presentFragment(nx6Var);
                            break;
                        default:
                            if (!fh2.V(id2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", id2Var3.A0);
                                ph2 ph2Var = new ph2(bundle5);
                                TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                ph2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ph2Var.a == null) {
                                        ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                    }
                                    ph2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ph2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ph2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ph2Var.w = (byte) 1;
                                    }
                                }
                                id2Var3.presentFragment(ph2Var);
                                break;
                            } else {
                                id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                break;
                            }
                    }
                }
            });
            w3c w3cVar182 = new w3c(context2);
            id2Var.T = w3cVar182;
            f8c.Q(w3cVar182, d7c.L0(false), b8cVar, f8c.M(i11));
            final byte b152 = 25;
            id2Var.T.setOnClickListener(new View.OnClickListener(id2Var) { // from class: uc2
                public final /* synthetic */ id2 b;

                {
                    this.b = id2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b152;
                    tz5 tz5Var = null;
                    byte b42 = 4;
                    id2 id2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = hd9.i(9, "chatMode");
                            i92.putLong("chat_id", id2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                            id2Var3.presentFragment(new wx1(i92));
                            break;
                        case 1:
                            ed2 ed2Var = id2Var3.V0;
                            long j32 = id2Var3.G0;
                            if (!id2Var3.s.g()) {
                                TLRPC.User b22 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", id2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ok2 ok2Var = new ok2(bundle);
                            ok2Var.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", id2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ok2 ok2Var2 = new ok2(bundle2);
                            ok2Var2.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var2);
                            break;
                        case 4:
                            id2Var3.presentFragment(new lx0(id2Var3.A0));
                            break;
                        case 5:
                            id2Var3.presentFragment(new pj1(-id2Var3.A0));
                            break;
                        case 6:
                            id2Var3.presentFragment(new yi1(id2Var3.B0));
                            break;
                        case 7:
                            id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", id2Var3.G0);
                            id2Var3.presentFragment(new yh1(bundle3));
                            break;
                        case 9:
                            id2Var3.presentFragment(new fc(id2Var3.G0));
                            break;
                        case 10:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                            break;
                        case 11:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                            break;
                        case 12:
                            id2Var3.v0();
                            break;
                        case 13:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                            break;
                        case 14:
                            id2Var3.p0();
                            break;
                        case 15:
                            id2 id2Var4 = this.b;
                            el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(id2Var3)) {
                                bq6 bq6Var = new bq6(4);
                                bq6Var.p0 = -id2Var3.A0;
                                TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                id2Var3.presentFragment(bq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = id2Var3.A0;
                            w3c w3cVar72 = id2Var3.L;
                            xd2 xd2Var = new xd2(j42, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = id2Var3.C0;
                            xd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xd2Var.k0(false);
                                }
                            }
                            id2Var3.presentFragment(xd2Var);
                            break;
                        case 18:
                            xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                            xd2Var2.u0 = true;
                            id2Var3.presentFragment(xd2Var2);
                            break;
                        case 19:
                            long j5 = id2Var3.A0;
                            se2 se2Var = new se2(null);
                            se2Var.w = new ArrayList();
                            se2Var.S = false;
                            se2Var.T = false;
                            se2Var.I = j5;
                            TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                            se2Var.f = O02;
                            se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                            se2Var.h = id2Var3.C0;
                            id2Var3.presentFragment(se2Var);
                            break;
                        case 20:
                            kz8 kz8Var = new kz8(id2Var3.A0);
                            kz8Var.s = new ad2(id2Var3, b42);
                            id2Var3.presentFragment(kz8Var);
                            break;
                        case 21:
                            id2Var3.m0();
                            break;
                        case 22:
                            mo5 mo5Var = new mo5(-id2Var3.B0.id);
                            mo5Var.c = id2Var3.Q0;
                            mo5Var.p0 = id2Var3;
                            id2Var3.presentFragment(mo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", id2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                            ok2 ok2Var3 = new ok2(bundle4);
                            ok2Var3.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var3);
                            break;
                        case 24:
                            nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = id2Var3.C0;
                            nx6Var.t0(chatFull7, chatFull7.exported_invite);
                            id2Var3.presentFragment(nx6Var);
                            break;
                        default:
                            if (!fh2.V(id2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", id2Var3.A0);
                                ph2 ph2Var = new ph2(bundle5);
                                TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                ph2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ph2Var.a == null) {
                                        ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                    }
                                    ph2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ph2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ph2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ph2Var.w = (byte) 1;
                                    }
                                }
                                id2Var3.presentFragment(ph2Var);
                                break;
                            } else {
                                id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                break;
                            }
                    }
                }
            });
            if (fh2.y(28, id2Var.B0)) {
            }
            w3c w3cVar212 = new w3c(context2);
            id2Var.b0 = w3cVar212;
            f8c.Q(w3cVar212, d7c.L0(z3), b8cVar, f8c.M(i11));
            final byte b162 = 2;
            id2Var.b0.setOnClickListener(new View.OnClickListener(id2Var) { // from class: uc2
                public final /* synthetic */ id2 b;

                {
                    this.b = id2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b162;
                    tz5 tz5Var = null;
                    byte b42 = 4;
                    id2 id2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = hd9.i(9, "chatMode");
                            i92.putLong("chat_id", id2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                            id2Var3.presentFragment(new wx1(i92));
                            break;
                        case 1:
                            ed2 ed2Var = id2Var3.V0;
                            long j32 = id2Var3.G0;
                            if (!id2Var3.s.g()) {
                                TLRPC.User b22 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", id2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ok2 ok2Var = new ok2(bundle);
                            ok2Var.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", id2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ok2 ok2Var2 = new ok2(bundle2);
                            ok2Var2.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var2);
                            break;
                        case 4:
                            id2Var3.presentFragment(new lx0(id2Var3.A0));
                            break;
                        case 5:
                            id2Var3.presentFragment(new pj1(-id2Var3.A0));
                            break;
                        case 6:
                            id2Var3.presentFragment(new yi1(id2Var3.B0));
                            break;
                        case 7:
                            id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", id2Var3.G0);
                            id2Var3.presentFragment(new yh1(bundle3));
                            break;
                        case 9:
                            id2Var3.presentFragment(new fc(id2Var3.G0));
                            break;
                        case 10:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                            break;
                        case 11:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                            break;
                        case 12:
                            id2Var3.v0();
                            break;
                        case 13:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                            break;
                        case 14:
                            id2Var3.p0();
                            break;
                        case 15:
                            id2 id2Var4 = this.b;
                            el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(id2Var3)) {
                                bq6 bq6Var = new bq6(4);
                                bq6Var.p0 = -id2Var3.A0;
                                TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                id2Var3.presentFragment(bq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = id2Var3.A0;
                            w3c w3cVar72 = id2Var3.L;
                            xd2 xd2Var = new xd2(j42, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = id2Var3.C0;
                            xd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xd2Var.k0(false);
                                }
                            }
                            id2Var3.presentFragment(xd2Var);
                            break;
                        case 18:
                            xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                            xd2Var2.u0 = true;
                            id2Var3.presentFragment(xd2Var2);
                            break;
                        case 19:
                            long j5 = id2Var3.A0;
                            se2 se2Var = new se2(null);
                            se2Var.w = new ArrayList();
                            se2Var.S = false;
                            se2Var.T = false;
                            se2Var.I = j5;
                            TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                            se2Var.f = O02;
                            se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                            se2Var.h = id2Var3.C0;
                            id2Var3.presentFragment(se2Var);
                            break;
                        case 20:
                            kz8 kz8Var = new kz8(id2Var3.A0);
                            kz8Var.s = new ad2(id2Var3, b42);
                            id2Var3.presentFragment(kz8Var);
                            break;
                        case 21:
                            id2Var3.m0();
                            break;
                        case 22:
                            mo5 mo5Var = new mo5(-id2Var3.B0.id);
                            mo5Var.c = id2Var3.Q0;
                            mo5Var.p0 = id2Var3;
                            id2Var3.presentFragment(mo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", id2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                            ok2 ok2Var3 = new ok2(bundle4);
                            ok2Var3.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var3);
                            break;
                        case 24:
                            nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = id2Var3.C0;
                            nx6Var.t0(chatFull7, chatFull7.exported_invite);
                            id2Var3.presentFragment(nx6Var);
                            break;
                        default:
                            if (!fh2.V(id2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", id2Var3.A0);
                                ph2 ph2Var = new ph2(bundle5);
                                TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                ph2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ph2Var.a == null) {
                                        ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                    }
                                    ph2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ph2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ph2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ph2Var.w = (byte) 1;
                                    }
                                }
                                id2Var3.presentFragment(ph2Var);
                                break;
                            } else {
                                id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                break;
                            }
                    }
                }
            });
            w3c w3cVar222 = new w3c(context2);
            id2Var.Y = w3cVar222;
            f8c.Q(w3cVar222, d7c.L0(z3), b8cVar, f8c.M(i11));
            final byte b172 = 3;
            id2Var.Y.setOnClickListener(new View.OnClickListener(id2Var) { // from class: uc2
                public final /* synthetic */ id2 b;

                {
                    this.b = id2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b172;
                    tz5 tz5Var = null;
                    byte b42 = 4;
                    id2 id2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = hd9.i(9, "chatMode");
                            i92.putLong("chat_id", id2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                            id2Var3.presentFragment(new wx1(i92));
                            break;
                        case 1:
                            ed2 ed2Var = id2Var3.V0;
                            long j32 = id2Var3.G0;
                            if (!id2Var3.s.g()) {
                                TLRPC.User b22 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", id2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ok2 ok2Var = new ok2(bundle);
                            ok2Var.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", id2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ok2 ok2Var2 = new ok2(bundle2);
                            ok2Var2.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var2);
                            break;
                        case 4:
                            id2Var3.presentFragment(new lx0(id2Var3.A0));
                            break;
                        case 5:
                            id2Var3.presentFragment(new pj1(-id2Var3.A0));
                            break;
                        case 6:
                            id2Var3.presentFragment(new yi1(id2Var3.B0));
                            break;
                        case 7:
                            id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", id2Var3.G0);
                            id2Var3.presentFragment(new yh1(bundle3));
                            break;
                        case 9:
                            id2Var3.presentFragment(new fc(id2Var3.G0));
                            break;
                        case 10:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                            break;
                        case 11:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                            break;
                        case 12:
                            id2Var3.v0();
                            break;
                        case 13:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                            break;
                        case 14:
                            id2Var3.p0();
                            break;
                        case 15:
                            id2 id2Var4 = this.b;
                            el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(id2Var3)) {
                                bq6 bq6Var = new bq6(4);
                                bq6Var.p0 = -id2Var3.A0;
                                TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                id2Var3.presentFragment(bq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = id2Var3.A0;
                            w3c w3cVar72 = id2Var3.L;
                            xd2 xd2Var = new xd2(j42, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = id2Var3.C0;
                            xd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xd2Var.k0(false);
                                }
                            }
                            id2Var3.presentFragment(xd2Var);
                            break;
                        case 18:
                            xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                            xd2Var2.u0 = true;
                            id2Var3.presentFragment(xd2Var2);
                            break;
                        case 19:
                            long j5 = id2Var3.A0;
                            se2 se2Var = new se2(null);
                            se2Var.w = new ArrayList();
                            se2Var.S = false;
                            se2Var.T = false;
                            se2Var.I = j5;
                            TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                            se2Var.f = O02;
                            se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                            se2Var.h = id2Var3.C0;
                            id2Var3.presentFragment(se2Var);
                            break;
                        case 20:
                            kz8 kz8Var = new kz8(id2Var3.A0);
                            kz8Var.s = new ad2(id2Var3, b42);
                            id2Var3.presentFragment(kz8Var);
                            break;
                        case 21:
                            id2Var3.m0();
                            break;
                        case 22:
                            mo5 mo5Var = new mo5(-id2Var3.B0.id);
                            mo5Var.c = id2Var3.Q0;
                            mo5Var.p0 = id2Var3;
                            id2Var3.presentFragment(mo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", id2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                            ok2 ok2Var3 = new ok2(bundle4);
                            ok2Var3.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var3);
                            break;
                        case 24:
                            nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = id2Var3.C0;
                            nx6Var.t0(chatFull7, chatFull7.exported_invite);
                            id2Var3.presentFragment(nx6Var);
                            break;
                        default:
                            if (!fh2.V(id2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", id2Var3.A0);
                                ph2 ph2Var = new ph2(bundle5);
                                TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                ph2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ph2Var.a == null) {
                                        ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                    }
                                    ph2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ph2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ph2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ph2Var.w = (byte) 1;
                                    }
                                }
                                id2Var3.presentFragment(ph2Var);
                                break;
                            } else {
                                id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                break;
                            }
                    }
                }
            });
            if (!fh2.V(id2Var.B0)) {
            }
            w3c w3cVar242 = new w3c(context2);
            id2Var.e0 = w3cVar242;
            w3cVar242.o(R.drawable.menu_feature_premium, i0(uo6.L0(2131752408)), false);
            f8c.Q(id2Var.e0, d7c.L0(false), b8cVar, f8c.M(i11));
            final byte b192 = 5;
            id2Var.e0.setOnClickListener(new View.OnClickListener(id2Var) { // from class: uc2
                public final /* synthetic */ id2 b;

                {
                    this.b = id2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b192;
                    tz5 tz5Var = null;
                    byte b42 = 4;
                    id2 id2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = hd9.i(9, "chatMode");
                            i92.putLong("chat_id", id2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                            id2Var3.presentFragment(new wx1(i92));
                            break;
                        case 1:
                            ed2 ed2Var = id2Var3.V0;
                            long j32 = id2Var3.G0;
                            if (!id2Var3.s.g()) {
                                TLRPC.User b22 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", id2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ok2 ok2Var = new ok2(bundle);
                            ok2Var.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", id2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ok2 ok2Var2 = new ok2(bundle2);
                            ok2Var2.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var2);
                            break;
                        case 4:
                            id2Var3.presentFragment(new lx0(id2Var3.A0));
                            break;
                        case 5:
                            id2Var3.presentFragment(new pj1(-id2Var3.A0));
                            break;
                        case 6:
                            id2Var3.presentFragment(new yi1(id2Var3.B0));
                            break;
                        case 7:
                            id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", id2Var3.G0);
                            id2Var3.presentFragment(new yh1(bundle3));
                            break;
                        case 9:
                            id2Var3.presentFragment(new fc(id2Var3.G0));
                            break;
                        case 10:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                            break;
                        case 11:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                            break;
                        case 12:
                            id2Var3.v0();
                            break;
                        case 13:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                            break;
                        case 14:
                            id2Var3.p0();
                            break;
                        case 15:
                            id2 id2Var4 = this.b;
                            el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(id2Var3)) {
                                bq6 bq6Var = new bq6(4);
                                bq6Var.p0 = -id2Var3.A0;
                                TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                id2Var3.presentFragment(bq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = id2Var3.A0;
                            w3c w3cVar72 = id2Var3.L;
                            xd2 xd2Var = new xd2(j42, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = id2Var3.C0;
                            xd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xd2Var.k0(false);
                                }
                            }
                            id2Var3.presentFragment(xd2Var);
                            break;
                        case 18:
                            xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                            xd2Var2.u0 = true;
                            id2Var3.presentFragment(xd2Var2);
                            break;
                        case 19:
                            long j5 = id2Var3.A0;
                            se2 se2Var = new se2(null);
                            se2Var.w = new ArrayList();
                            se2Var.S = false;
                            se2Var.T = false;
                            se2Var.I = j5;
                            TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                            se2Var.f = O02;
                            se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                            se2Var.h = id2Var3.C0;
                            id2Var3.presentFragment(se2Var);
                            break;
                        case 20:
                            kz8 kz8Var = new kz8(id2Var3.A0);
                            kz8Var.s = new ad2(id2Var3, b42);
                            id2Var3.presentFragment(kz8Var);
                            break;
                        case 21:
                            id2Var3.m0();
                            break;
                        case 22:
                            mo5 mo5Var = new mo5(-id2Var3.B0.id);
                            mo5Var.c = id2Var3.Q0;
                            mo5Var.p0 = id2Var3;
                            id2Var3.presentFragment(mo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", id2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                            ok2 ok2Var3 = new ok2(bundle4);
                            ok2Var3.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var3);
                            break;
                        case 24:
                            nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = id2Var3.C0;
                            nx6Var.t0(chatFull7, chatFull7.exported_invite);
                            id2Var3.presentFragment(nx6Var);
                            break;
                        default:
                            if (!fh2.V(id2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", id2Var3.A0);
                                ph2 ph2Var = new ph2(bundle5);
                                TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                ph2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ph2Var.a == null) {
                                        ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                    }
                                    ph2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ph2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ph2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ph2Var.w = (byte) 1;
                                    }
                                }
                                id2Var3.presentFragment(ph2Var);
                                break;
                            } else {
                                id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                break;
                            }
                    }
                }
            });
            id2Var.e0.setVisibility(8);
            if (!fh2.T(id2Var.B0)) {
            }
            w3c w3cVar252 = new w3c(context2);
            id2Var.d0 = w3cVar252;
            w3cVar252.o(R.drawable.msg_log, uo6.L0(2131751002), false);
            f8c.Q(id2Var.d0, d7c.L0(false), b8cVar, f8c.M(i11));
            final byte b202 = 6;
            id2Var.d0.setOnClickListener(new View.OnClickListener(id2Var) { // from class: uc2
                public final /* synthetic */ id2 b;

                {
                    this.b = id2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b202;
                    tz5 tz5Var = null;
                    byte b42 = 4;
                    id2 id2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = hd9.i(9, "chatMode");
                            i92.putLong("chat_id", id2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                            id2Var3.presentFragment(new wx1(i92));
                            break;
                        case 1:
                            ed2 ed2Var = id2Var3.V0;
                            long j32 = id2Var3.G0;
                            if (!id2Var3.s.g()) {
                                TLRPC.User b22 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b22 == null) {
                                    TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b22.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().n1(null, b22.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", id2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ok2 ok2Var = new ok2(bundle);
                            ok2Var.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", id2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ok2 ok2Var2 = new ok2(bundle2);
                            ok2Var2.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var2);
                            break;
                        case 4:
                            id2Var3.presentFragment(new lx0(id2Var3.A0));
                            break;
                        case 5:
                            id2Var3.presentFragment(new pj1(-id2Var3.A0));
                            break;
                        case 6:
                            id2Var3.presentFragment(new yi1(id2Var3.B0));
                            break;
                        case 7:
                            id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", id2Var3.G0);
                            id2Var3.presentFragment(new yh1(bundle3));
                            break;
                        case 9:
                            id2Var3.presentFragment(new fc(id2Var3.G0));
                            break;
                        case 10:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                            break;
                        case 11:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                            break;
                        case 12:
                            id2Var3.v0();
                            break;
                        case 13:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                            break;
                        case 14:
                            id2Var3.p0();
                            break;
                        case 15:
                            id2 id2Var4 = this.b;
                            el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(id2Var3)) {
                                bq6 bq6Var = new bq6(4);
                                bq6Var.p0 = -id2Var3.A0;
                                TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                id2Var3.presentFragment(bq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = id2Var3.A0;
                            w3c w3cVar72 = id2Var3.L;
                            xd2 xd2Var = new xd2(j42, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = id2Var3.C0;
                            xd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xd2Var.k0(false);
                                }
                            }
                            id2Var3.presentFragment(xd2Var);
                            break;
                        case 18:
                            xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                            xd2Var2.u0 = true;
                            id2Var3.presentFragment(xd2Var2);
                            break;
                        case 19:
                            long j5 = id2Var3.A0;
                            se2 se2Var = new se2(null);
                            se2Var.w = new ArrayList();
                            se2Var.S = false;
                            se2Var.T = false;
                            se2Var.I = j5;
                            TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                            se2Var.f = O02;
                            se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                            se2Var.h = id2Var3.C0;
                            id2Var3.presentFragment(se2Var);
                            break;
                        case 20:
                            kz8 kz8Var = new kz8(id2Var3.A0);
                            kz8Var.s = new ad2(id2Var3, b42);
                            id2Var3.presentFragment(kz8Var);
                            break;
                        case 21:
                            id2Var3.m0();
                            break;
                        case 22:
                            mo5 mo5Var = new mo5(-id2Var3.B0.id);
                            mo5Var.c = id2Var3.Q0;
                            mo5Var.p0 = id2Var3;
                            id2Var3.presentFragment(mo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", id2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                            ok2 ok2Var3 = new ok2(bundle4);
                            ok2Var3.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var3);
                            break;
                        case 24:
                            nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = id2Var3.C0;
                            nx6Var.t0(chatFull7, chatFull7.exported_invite);
                            id2Var3.presentFragment(nx6Var);
                            break;
                        default:
                            if (!fh2.V(id2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", id2Var3.A0);
                                ph2 ph2Var = new ph2(bundle5);
                                TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                ph2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ph2Var.a == null) {
                                        ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                    }
                                    ph2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ph2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ph2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ph2Var.w = (byte) 1;
                                    }
                                }
                                id2Var3.presentFragment(ph2Var);
                                break;
                            } else {
                                id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                break;
                            }
                    }
                }
            });
            if (fh2.R(id2Var.B0)) {
            }
            id2Var.W.addView(id2Var.T, eff.o(-1, i2));
            w3cVar = id2Var.j0;
            if (w3cVar != null) {
            }
            if (!id2Var.N0) {
                id2Var.W.addView(id2Var.c0, eff.o(-1, i2));
            }
            if (!id2Var.N0) {
            }
            id2Var.W.addView(id2Var.b0, eff.o(-1, i2));
            id2Var.W.addView(id2Var.Y, eff.o(-1, i2));
            w3cVar2 = id2Var.Z;
            if (w3cVar2 != null) {
                id2Var.W.addView(w3cVar2, eff.o(-1, i2));
            }
            if (id2Var.N0) {
            }
            if (id2Var.N0) {
            }
            i6 = -1;
            id2Var.W.addView(id2Var.c0, eff.o(-1, i2));
            w3cVar3 = id2Var.f0;
            if (w3cVar3 != null) {
            }
            w3cVar4 = id2Var.d0;
            if (w3cVar4 != null) {
            }
            w3cVar5 = id2Var.e0;
            if (w3cVar5 != null) {
            }
            if (id2Var.e0 != null) {
                id2Var.e0.setVisibility(0);
            }
            w3cVar6 = id2Var.d0;
            if (w3cVar6 != null) {
            }
        }
        if (id2Var.H0 != null) {
            w3c w3cVar28 = new w3c(context2);
            id2Var.p0 = w3cVar28;
            k3a L02 = d7c.L0(false);
            int i12 = d7c.c6;
            f8c.Q(w3cVar28, L02, b8cVar, f8c.M(i12));
            id2Var.p0.setPrioritizeTitleOverValue(true);
            id2Var.W.addView(id2Var.p0, eff.o(-1, i2));
            final byte b22 = 8;
            id2Var.p0.setOnClickListener(new View.OnClickListener(id2Var) { // from class: uc2
                public final /* synthetic */ id2 b;

                {
                    this.b = id2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b22;
                    tz5 tz5Var = null;
                    byte b42 = 4;
                    id2 id2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = hd9.i(9, "chatMode");
                            i92.putLong("chat_id", id2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                            id2Var3.presentFragment(new wx1(i92));
                            break;
                        case 1:
                            ed2 ed2Var = id2Var3.V0;
                            long j32 = id2Var3.G0;
                            if (!id2Var3.s.g()) {
                                TLRPC.User b222 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", id2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ok2 ok2Var = new ok2(bundle);
                            ok2Var.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", id2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ok2 ok2Var2 = new ok2(bundle2);
                            ok2Var2.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var2);
                            break;
                        case 4:
                            id2Var3.presentFragment(new lx0(id2Var3.A0));
                            break;
                        case 5:
                            id2Var3.presentFragment(new pj1(-id2Var3.A0));
                            break;
                        case 6:
                            id2Var3.presentFragment(new yi1(id2Var3.B0));
                            break;
                        case 7:
                            id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", id2Var3.G0);
                            id2Var3.presentFragment(new yh1(bundle3));
                            break;
                        case 9:
                            id2Var3.presentFragment(new fc(id2Var3.G0));
                            break;
                        case 10:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                            break;
                        case 11:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                            break;
                        case 12:
                            id2Var3.v0();
                            break;
                        case 13:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                            break;
                        case 14:
                            id2Var3.p0();
                            break;
                        case 15:
                            id2 id2Var4 = this.b;
                            el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(id2Var3)) {
                                bq6 bq6Var = new bq6(4);
                                bq6Var.p0 = -id2Var3.A0;
                                TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                id2Var3.presentFragment(bq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = id2Var3.A0;
                            w3c w3cVar72 = id2Var3.L;
                            xd2 xd2Var = new xd2(j42, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = id2Var3.C0;
                            xd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xd2Var.k0(false);
                                }
                            }
                            id2Var3.presentFragment(xd2Var);
                            break;
                        case 18:
                            xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                            xd2Var2.u0 = true;
                            id2Var3.presentFragment(xd2Var2);
                            break;
                        case 19:
                            long j5 = id2Var3.A0;
                            se2 se2Var = new se2(null);
                            se2Var.w = new ArrayList();
                            se2Var.S = false;
                            se2Var.T = false;
                            se2Var.I = j5;
                            TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                            se2Var.f = O02;
                            se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                            se2Var.h = id2Var3.C0;
                            id2Var3.presentFragment(se2Var);
                            break;
                        case 20:
                            kz8 kz8Var = new kz8(id2Var3.A0);
                            kz8Var.s = new ad2(id2Var3, b42);
                            id2Var3.presentFragment(kz8Var);
                            break;
                        case 21:
                            id2Var3.m0();
                            break;
                        case 22:
                            mo5 mo5Var = new mo5(-id2Var3.B0.id);
                            mo5Var.c = id2Var3.Q0;
                            mo5Var.p0 = id2Var3;
                            id2Var3.presentFragment(mo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", id2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                            ok2 ok2Var3 = new ok2(bundle4);
                            ok2Var3.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var3);
                            break;
                        case 24:
                            nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = id2Var3.C0;
                            nx6Var.t0(chatFull7, chatFull7.exported_invite);
                            id2Var3.presentFragment(nx6Var);
                            break;
                        default:
                            if (!fh2.V(id2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", id2Var3.A0);
                                ph2 ph2Var = new ph2(bundle5);
                                TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                ph2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ph2Var.a == null) {
                                        ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                    }
                                    ph2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ph2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ph2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ph2Var.w = (byte) 1;
                                    }
                                }
                                id2Var3.presentFragment(ph2Var);
                                break;
                            } else {
                                id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                break;
                            }
                    }
                }
            });
            id2Var.E0();
            w3c w3cVar29 = new w3c(context2);
            id2Var.s0 = w3cVar29;
            f8c.Q(w3cVar29, d7c.L0(false), b8cVar, f8c.M(i12));
            id2Var.s0.s(i0(uo6.L0(2131754331)), "", R.drawable.msg_shareout, true);
            id2Var.W.addView(id2Var.s0, eff.o(-1, i2));
            final byte b23 = 9;
            id2Var.s0.setOnClickListener(new View.OnClickListener(id2Var) { // from class: uc2
                public final /* synthetic */ id2 b;

                {
                    this.b = id2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b23;
                    tz5 tz5Var = null;
                    byte b42 = 4;
                    id2 id2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = hd9.i(9, "chatMode");
                            i92.putLong("chat_id", id2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                            id2Var3.presentFragment(new wx1(i92));
                            break;
                        case 1:
                            ed2 ed2Var = id2Var3.V0;
                            long j32 = id2Var3.G0;
                            if (!id2Var3.s.g()) {
                                TLRPC.User b222 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", id2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ok2 ok2Var = new ok2(bundle);
                            ok2Var.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", id2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ok2 ok2Var2 = new ok2(bundle2);
                            ok2Var2.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var2);
                            break;
                        case 4:
                            id2Var3.presentFragment(new lx0(id2Var3.A0));
                            break;
                        case 5:
                            id2Var3.presentFragment(new pj1(-id2Var3.A0));
                            break;
                        case 6:
                            id2Var3.presentFragment(new yi1(id2Var3.B0));
                            break;
                        case 7:
                            id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", id2Var3.G0);
                            id2Var3.presentFragment(new yh1(bundle3));
                            break;
                        case 9:
                            id2Var3.presentFragment(new fc(id2Var3.G0));
                            break;
                        case 10:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                            break;
                        case 11:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                            break;
                        case 12:
                            id2Var3.v0();
                            break;
                        case 13:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                            break;
                        case 14:
                            id2Var3.p0();
                            break;
                        case 15:
                            id2 id2Var4 = this.b;
                            el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(id2Var3)) {
                                bq6 bq6Var = new bq6(4);
                                bq6Var.p0 = -id2Var3.A0;
                                TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                id2Var3.presentFragment(bq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = id2Var3.A0;
                            w3c w3cVar72 = id2Var3.L;
                            xd2 xd2Var = new xd2(j42, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = id2Var3.C0;
                            xd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xd2Var.k0(false);
                                }
                            }
                            id2Var3.presentFragment(xd2Var);
                            break;
                        case 18:
                            xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                            xd2Var2.u0 = true;
                            id2Var3.presentFragment(xd2Var2);
                            break;
                        case 19:
                            long j5 = id2Var3.A0;
                            se2 se2Var = new se2(null);
                            se2Var.w = new ArrayList();
                            se2Var.S = false;
                            se2Var.T = false;
                            se2Var.I = j5;
                            TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                            se2Var.f = O02;
                            se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                            se2Var.h = id2Var3.C0;
                            id2Var3.presentFragment(se2Var);
                            break;
                        case 20:
                            kz8 kz8Var = new kz8(id2Var3.A0);
                            kz8Var.s = new ad2(id2Var3, b42);
                            id2Var3.presentFragment(kz8Var);
                            break;
                        case 21:
                            id2Var3.m0();
                            break;
                        case 22:
                            mo5 mo5Var = new mo5(-id2Var3.B0.id);
                            mo5Var.c = id2Var3.Q0;
                            mo5Var.p0 = id2Var3;
                            id2Var3.presentFragment(mo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", id2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                            ok2 ok2Var3 = new ok2(bundle4);
                            ok2Var3.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var3);
                            break;
                        case 24:
                            nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = id2Var3.C0;
                            nx6Var.t0(chatFull7, chatFull7.exported_invite);
                            id2Var3.presentFragment(nx6Var);
                            break;
                        default:
                            if (!fh2.V(id2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", id2Var3.A0);
                                ph2 ph2Var = new ph2(bundle5);
                                TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                ph2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ph2Var.a == null) {
                                        ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                    }
                                    ph2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ph2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ph2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ph2Var.w = (byte) 1;
                                    }
                                }
                                id2Var3.presentFragment(ph2Var);
                                break;
                            } else {
                                id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                break;
                            }
                    }
                }
            });
            id2Var.s0.h(45, id2Var.I0 == null, false);
            TLRPC.UserFull userFull = id2Var.I0;
            if (userFull != null) {
                w3c w3cVar30 = id2Var.s0;
                if (userFull.starref_program == null) {
                    format = uo6.L0(2131754330);
                    z2 = false;
                } else {
                    z2 = false;
                    format = String.format(Locale.US, "%.1f%%", Float.valueOf(r0.commission_permille / 10.0f));
                }
                w3cVar30.w(format, z2);
            }
            if (!id2Var.getMessagesController().r4.Q2.f()) {
                id2Var.s0.setVisibility(8);
            }
            w3c w3cVar31 = new w3c(context2);
            id2Var.t0 = w3cVar31;
            f8c.Q(w3cVar31, d7c.L0(false), b8cVar, f8c.M(i12));
            id2Var.t0.o(R.drawable.msg_log, uo6.L0(2131753047), true);
            id2Var.W.addView(id2Var.t0, eff.o(-1, i2));
            final byte b24 = 10;
            id2Var.t0.setOnClickListener(new View.OnClickListener(id2Var) { // from class: uc2
                public final /* synthetic */ id2 b;

                {
                    this.b = id2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b24;
                    tz5 tz5Var = null;
                    byte b42 = 4;
                    id2 id2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = hd9.i(9, "chatMode");
                            i92.putLong("chat_id", id2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                            id2Var3.presentFragment(new wx1(i92));
                            break;
                        case 1:
                            ed2 ed2Var = id2Var3.V0;
                            long j32 = id2Var3.G0;
                            if (!id2Var3.s.g()) {
                                TLRPC.User b222 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", id2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ok2 ok2Var = new ok2(bundle);
                            ok2Var.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", id2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ok2 ok2Var2 = new ok2(bundle2);
                            ok2Var2.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var2);
                            break;
                        case 4:
                            id2Var3.presentFragment(new lx0(id2Var3.A0));
                            break;
                        case 5:
                            id2Var3.presentFragment(new pj1(-id2Var3.A0));
                            break;
                        case 6:
                            id2Var3.presentFragment(new yi1(id2Var3.B0));
                            break;
                        case 7:
                            id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", id2Var3.G0);
                            id2Var3.presentFragment(new yh1(bundle3));
                            break;
                        case 9:
                            id2Var3.presentFragment(new fc(id2Var3.G0));
                            break;
                        case 10:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                            break;
                        case 11:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                            break;
                        case 12:
                            id2Var3.v0();
                            break;
                        case 13:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                            break;
                        case 14:
                            id2Var3.p0();
                            break;
                        case 15:
                            id2 id2Var4 = this.b;
                            el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(id2Var3)) {
                                bq6 bq6Var = new bq6(4);
                                bq6Var.p0 = -id2Var3.A0;
                                TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                id2Var3.presentFragment(bq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = id2Var3.A0;
                            w3c w3cVar72 = id2Var3.L;
                            xd2 xd2Var = new xd2(j42, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = id2Var3.C0;
                            xd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xd2Var.k0(false);
                                }
                            }
                            id2Var3.presentFragment(xd2Var);
                            break;
                        case 18:
                            xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                            xd2Var2.u0 = true;
                            id2Var3.presentFragment(xd2Var2);
                            break;
                        case 19:
                            long j5 = id2Var3.A0;
                            se2 se2Var = new se2(null);
                            se2Var.w = new ArrayList();
                            se2Var.S = false;
                            se2Var.T = false;
                            se2Var.I = j5;
                            TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                            se2Var.f = O02;
                            se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                            se2Var.h = id2Var3.C0;
                            id2Var3.presentFragment(se2Var);
                            break;
                        case 20:
                            kz8 kz8Var = new kz8(id2Var3.A0);
                            kz8Var.s = new ad2(id2Var3, b42);
                            id2Var3.presentFragment(kz8Var);
                            break;
                        case 21:
                            id2Var3.m0();
                            break;
                        case 22:
                            mo5 mo5Var = new mo5(-id2Var3.B0.id);
                            mo5Var.c = id2Var3.Q0;
                            mo5Var.p0 = id2Var3;
                            id2Var3.presentFragment(mo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", id2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                            ok2 ok2Var3 = new ok2(bundle4);
                            ok2Var3.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var3);
                            break;
                        case 24:
                            nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = id2Var3.C0;
                            nx6Var.t0(chatFull7, chatFull7.exported_invite);
                            id2Var3.presentFragment(nx6Var);
                            break;
                        default:
                            if (!fh2.V(id2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", id2Var3.A0);
                                ph2 ph2Var = new ph2(bundle5);
                                TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                ph2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ph2Var.a == null) {
                                        ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                    }
                                    ph2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ph2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ph2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ph2Var.w = (byte) 1;
                                    }
                                }
                                id2Var3.presentFragment(ph2Var);
                                break;
                            } else {
                                id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                break;
                            }
                    }
                }
            });
            w3c w3cVar32 = new w3c(context2);
            id2Var.u0 = w3cVar32;
            f8c.Q(w3cVar32, d7c.L0(false), b8cVar, f8c.M(i12));
            id2Var.u0.o(R.drawable.msg_media, uo6.L0(2131753048), true);
            id2Var.W.addView(id2Var.u0, eff.o(-1, i2));
            final byte b25 = 11;
            id2Var.u0.setOnClickListener(new View.OnClickListener(id2Var) { // from class: uc2
                public final /* synthetic */ id2 b;

                {
                    this.b = id2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b25;
                    tz5 tz5Var = null;
                    byte b42 = 4;
                    id2 id2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = hd9.i(9, "chatMode");
                            i92.putLong("chat_id", id2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                            id2Var3.presentFragment(new wx1(i92));
                            break;
                        case 1:
                            ed2 ed2Var = id2Var3.V0;
                            long j32 = id2Var3.G0;
                            if (!id2Var3.s.g()) {
                                TLRPC.User b222 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", id2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ok2 ok2Var = new ok2(bundle);
                            ok2Var.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", id2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ok2 ok2Var2 = new ok2(bundle2);
                            ok2Var2.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var2);
                            break;
                        case 4:
                            id2Var3.presentFragment(new lx0(id2Var3.A0));
                            break;
                        case 5:
                            id2Var3.presentFragment(new pj1(-id2Var3.A0));
                            break;
                        case 6:
                            id2Var3.presentFragment(new yi1(id2Var3.B0));
                            break;
                        case 7:
                            id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", id2Var3.G0);
                            id2Var3.presentFragment(new yh1(bundle3));
                            break;
                        case 9:
                            id2Var3.presentFragment(new fc(id2Var3.G0));
                            break;
                        case 10:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                            break;
                        case 11:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                            break;
                        case 12:
                            id2Var3.v0();
                            break;
                        case 13:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                            break;
                        case 14:
                            id2Var3.p0();
                            break;
                        case 15:
                            id2 id2Var4 = this.b;
                            el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(id2Var3)) {
                                bq6 bq6Var = new bq6(4);
                                bq6Var.p0 = -id2Var3.A0;
                                TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                id2Var3.presentFragment(bq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = id2Var3.A0;
                            w3c w3cVar72 = id2Var3.L;
                            xd2 xd2Var = new xd2(j42, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = id2Var3.C0;
                            xd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xd2Var.k0(false);
                                }
                            }
                            id2Var3.presentFragment(xd2Var);
                            break;
                        case 18:
                            xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                            xd2Var2.u0 = true;
                            id2Var3.presentFragment(xd2Var2);
                            break;
                        case 19:
                            long j5 = id2Var3.A0;
                            se2 se2Var = new se2(null);
                            se2Var.w = new ArrayList();
                            se2Var.S = false;
                            se2Var.T = false;
                            se2Var.I = j5;
                            TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                            se2Var.f = O02;
                            se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                            se2Var.h = id2Var3.C0;
                            id2Var3.presentFragment(se2Var);
                            break;
                        case 20:
                            kz8 kz8Var = new kz8(id2Var3.A0);
                            kz8Var.s = new ad2(id2Var3, b42);
                            id2Var3.presentFragment(kz8Var);
                            break;
                        case 21:
                            id2Var3.m0();
                            break;
                        case 22:
                            mo5 mo5Var = new mo5(-id2Var3.B0.id);
                            mo5Var.c = id2Var3.Q0;
                            mo5Var.p0 = id2Var3;
                            id2Var3.presentFragment(mo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", id2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                            ok2 ok2Var3 = new ok2(bundle4);
                            ok2Var3.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var3);
                            break;
                        case 24:
                            nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = id2Var3.C0;
                            nx6Var.t0(chatFull7, chatFull7.exported_invite);
                            id2Var3.presentFragment(nx6Var);
                            break;
                        default:
                            if (!fh2.V(id2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", id2Var3.A0);
                                ph2 ph2Var = new ph2(bundle5);
                                TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                ph2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ph2Var.a == null) {
                                        ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                    }
                                    ph2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ph2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ph2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ph2Var.w = (byte) 1;
                                    }
                                }
                                id2Var3.presentFragment(ph2Var);
                                break;
                            } else {
                                id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                break;
                            }
                    }
                }
            });
            w3c w3cVar33 = new w3c(context2);
            id2Var.v0 = w3cVar33;
            f8c.Q(w3cVar33, d7c.L0(false), b8cVar, f8c.M(i12));
            id2Var.v0.o(R.drawable.msg_bot, uo6.L0(2131753056), true);
            id2Var.W.addView(id2Var.v0, eff.o(-1, i2));
            final byte b26 = 13;
            id2Var.v0.setOnClickListener(new View.OnClickListener(id2Var) { // from class: uc2
                public final /* synthetic */ id2 b;

                {
                    this.b = id2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b26;
                    tz5 tz5Var = null;
                    byte b42 = 4;
                    id2 id2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = hd9.i(9, "chatMode");
                            i92.putLong("chat_id", id2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                            id2Var3.presentFragment(new wx1(i92));
                            break;
                        case 1:
                            ed2 ed2Var = id2Var3.V0;
                            long j32 = id2Var3.G0;
                            if (!id2Var3.s.g()) {
                                TLRPC.User b222 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", id2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ok2 ok2Var = new ok2(bundle);
                            ok2Var.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", id2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ok2 ok2Var2 = new ok2(bundle2);
                            ok2Var2.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var2);
                            break;
                        case 4:
                            id2Var3.presentFragment(new lx0(id2Var3.A0));
                            break;
                        case 5:
                            id2Var3.presentFragment(new pj1(-id2Var3.A0));
                            break;
                        case 6:
                            id2Var3.presentFragment(new yi1(id2Var3.B0));
                            break;
                        case 7:
                            id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", id2Var3.G0);
                            id2Var3.presentFragment(new yh1(bundle3));
                            break;
                        case 9:
                            id2Var3.presentFragment(new fc(id2Var3.G0));
                            break;
                        case 10:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                            break;
                        case 11:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                            break;
                        case 12:
                            id2Var3.v0();
                            break;
                        case 13:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                            break;
                        case 14:
                            id2Var3.p0();
                            break;
                        case 15:
                            id2 id2Var4 = this.b;
                            el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(id2Var3)) {
                                bq6 bq6Var = new bq6(4);
                                bq6Var.p0 = -id2Var3.A0;
                                TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                id2Var3.presentFragment(bq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = id2Var3.A0;
                            w3c w3cVar72 = id2Var3.L;
                            xd2 xd2Var = new xd2(j42, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = id2Var3.C0;
                            xd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xd2Var.k0(false);
                                }
                            }
                            id2Var3.presentFragment(xd2Var);
                            break;
                        case 18:
                            xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                            xd2Var2.u0 = true;
                            id2Var3.presentFragment(xd2Var2);
                            break;
                        case 19:
                            long j5 = id2Var3.A0;
                            se2 se2Var = new se2(null);
                            se2Var.w = new ArrayList();
                            se2Var.S = false;
                            se2Var.T = false;
                            se2Var.I = j5;
                            TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                            se2Var.f = O02;
                            se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                            se2Var.h = id2Var3.C0;
                            id2Var3.presentFragment(se2Var);
                            break;
                        case 20:
                            kz8 kz8Var = new kz8(id2Var3.A0);
                            kz8Var.s = new ad2(id2Var3, b42);
                            id2Var3.presentFragment(kz8Var);
                            break;
                        case 21:
                            id2Var3.m0();
                            break;
                        case 22:
                            mo5 mo5Var = new mo5(-id2Var3.B0.id);
                            mo5Var.c = id2Var3.Q0;
                            mo5Var.p0 = id2Var3;
                            id2Var3.presentFragment(mo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", id2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                            ok2 ok2Var3 = new ok2(bundle4);
                            ok2Var3.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var3);
                            break;
                        case 24:
                            nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = id2Var3.C0;
                            nx6Var.t0(chatFull7, chatFull7.exported_invite);
                            id2Var3.presentFragment(nx6Var);
                            break;
                        default:
                            if (!fh2.V(id2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", id2Var3.A0);
                                ph2 ph2Var = new ph2(bundle5);
                                TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                ph2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ph2Var.a == null) {
                                        ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                    }
                                    ph2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ph2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ph2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ph2Var.w = (byte) 1;
                                    }
                                }
                                id2Var3.presentFragment(ph2Var);
                                break;
                            } else {
                                id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                break;
                            }
                    }
                }
            });
        }
        TLRPC.Chat chat7 = id2Var.B0;
        final byte b27 = 14;
        if (chat7 != null) {
            if (!fh2.N(chat7)) {
                id2Var.W.setVisibility(8);
                id2Var.K.setVisibility(8);
            }
            t1Var.addView(new qua(context2), eff.o(-1, i2));
        } else if (id2Var.H0 != null) {
            id2Var.w0 = new m4c(12, id2Var.resourceProvider, context2);
            String L03 = uo6.L0(2131752998);
            SpannableString valueOf = SpannableString.valueOf(L03);
            int indexOf = L03.indexOf("@BotFather");
            if (indexOf != -1) {
                valueOf.setSpan(new hd2((byte) 0), indexOf, indexOf + 10, 33);
            }
            id2Var.w0.setText(valueOf);
            t1Var.addView(id2Var.w0, eff.o(-1, i2));
            w3c w3cVar34 = new w3c(context2);
            id2Var.y0 = w3cVar34;
            k3a L04 = d7c.L0(true);
            b8c M = f8c.M(i);
            int i13 = d7c.c6;
            f8c.Q(w3cVar34, L04, M, f8c.M(i13));
            id2Var.y0.o(R.drawable.menu_factcheck, uo6.L0(2131752872), false);
            w3c w3cVar35 = id2Var.y0;
            int i14 = d7c.k6;
            w3cVar35.g(i14, i14);
            t1Var.addView(id2Var.y0, eff.o(-1, i2));
            id2Var.y0.setOnClickListener(new View.OnClickListener(id2Var) { // from class: uc2
                public final /* synthetic */ id2 b;

                {
                    this.b = id2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b27;
                    tz5 tz5Var = null;
                    byte b42 = 4;
                    id2 id2Var3 = this.b;
                    switch (b32) {
                        case 0:
                            Bundle i92 = hd9.i(9, "chatMode");
                            i92.putLong("chat_id", id2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                            id2Var3.presentFragment(new wx1(i92));
                            break;
                        case 1:
                            ed2 ed2Var = id2Var3.V0;
                            long j32 = id2Var3.G0;
                            if (!id2Var3.s.g()) {
                                TLRPC.User b222 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", id2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ok2 ok2Var = new ok2(bundle);
                            ok2Var.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", id2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ok2 ok2Var2 = new ok2(bundle2);
                            ok2Var2.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var2);
                            break;
                        case 4:
                            id2Var3.presentFragment(new lx0(id2Var3.A0));
                            break;
                        case 5:
                            id2Var3.presentFragment(new pj1(-id2Var3.A0));
                            break;
                        case 6:
                            id2Var3.presentFragment(new yi1(id2Var3.B0));
                            break;
                        case 7:
                            id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", id2Var3.G0);
                            id2Var3.presentFragment(new yh1(bundle3));
                            break;
                        case 9:
                            id2Var3.presentFragment(new fc(id2Var3.G0));
                            break;
                        case 10:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                            break;
                        case 11:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                            break;
                        case 12:
                            id2Var3.v0();
                            break;
                        case 13:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                            break;
                        case 14:
                            id2Var3.p0();
                            break;
                        case 15:
                            id2 id2Var4 = this.b;
                            el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(id2Var3)) {
                                bq6 bq6Var = new bq6(4);
                                bq6Var.p0 = -id2Var3.A0;
                                TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                id2Var3.presentFragment(bq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = id2Var3.A0;
                            w3c w3cVar72 = id2Var3.L;
                            xd2 xd2Var = new xd2(j42, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = id2Var3.C0;
                            xd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xd2Var.k0(false);
                                }
                            }
                            id2Var3.presentFragment(xd2Var);
                            break;
                        case 18:
                            xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                            xd2Var2.u0 = true;
                            id2Var3.presentFragment(xd2Var2);
                            break;
                        case 19:
                            long j5 = id2Var3.A0;
                            se2 se2Var = new se2(null);
                            se2Var.w = new ArrayList();
                            se2Var.S = false;
                            se2Var.T = false;
                            se2Var.I = j5;
                            TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j5));
                            se2Var.f = O02;
                            se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                            se2Var.h = id2Var3.C0;
                            id2Var3.presentFragment(se2Var);
                            break;
                        case 20:
                            kz8 kz8Var = new kz8(id2Var3.A0);
                            kz8Var.s = new ad2(id2Var3, b42);
                            id2Var3.presentFragment(kz8Var);
                            break;
                        case 21:
                            id2Var3.m0();
                            break;
                        case 22:
                            mo5 mo5Var = new mo5(-id2Var3.B0.id);
                            mo5Var.c = id2Var3.Q0;
                            mo5Var.p0 = id2Var3;
                            id2Var3.presentFragment(mo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", id2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                            ok2 ok2Var3 = new ok2(bundle4);
                            ok2Var3.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var3);
                            break;
                        case 24:
                            nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = id2Var3.C0;
                            nx6Var.t0(chatFull7, chatFull7.exported_invite);
                            id2Var3.presentFragment(nx6Var);
                            break;
                        default:
                            if (!fh2.V(id2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", id2Var3.A0);
                                ph2 ph2Var = new ph2(bundle5);
                                TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                ph2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ph2Var.a == null) {
                                        ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                    }
                                    ph2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ph2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ph2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ph2Var.w = (byte) 1;
                                    }
                                }
                                id2Var3.presentFragment(ph2Var);
                                break;
                            } else {
                                id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                break;
                            }
                    }
                }
            });
            m4c m4cVar2 = new m4c(12, id2Var.resourceProvider, context2);
            id2Var.x0 = m4cVar2;
            m4cVar2.setFixedSize(12);
            t1Var.addView(id2Var.x0, eff.o(-1, i2));
            w3c w3cVar36 = id2Var.y0;
            TLRPC.UserFull userFull2 = id2Var.I0;
            w3cVar36.setVisibility((userFull2 == null || (botInfo2 = userFull2.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            m4c m4cVar3 = id2Var.x0;
            TLRPC.UserFull userFull3 = id2Var.I0;
            m4cVar3.setVisibility((userFull3 == null || (botInfo = userFull3.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            TLRPC.User user2 = id2Var.H0;
            if (user2.bot && user2.bot_can_edit) {
                LinearLayout linearLayout7 = new LinearLayout(context2);
                id2Var.X = linearLayout7;
                linearLayout7.setOrientation(1);
                t1Var.addView(id2Var.X, eff.o(-1, i2));
                tr5 tr5Var = new tr5(context2);
                tr5Var.setText(uo6.L0(2131753067));
                id2Var.X.addView(tr5Var, eff.o(-1, i2));
                w3c w3cVar37 = new w3c(context2);
                id2Var.q0 = w3cVar37;
                f8c.Q(w3cVar37, d7c.L0(false), b8cVar, f8c.M(i13));
                id2Var.q0.setPrioritizeTitleOverValue(true);
                id2Var.X.addView(id2Var.q0, eff.o(-1, i2));
                final fw0 g = fw0.g(id2Var.currentAccount);
                final byte b28 = 0;
                id2Var.q0.setOnClickListener(new View.OnClickListener(id2Var) { // from class: wc2
                    public final /* synthetic */ id2 b;

                    {
                        this.b = id2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b29 = b28;
                        fw0 fw0Var = g;
                        id2 id2Var3 = this.b;
                        switch (b29) {
                            case 0:
                                long j5 = id2Var3.G0;
                                if (fw0Var.h(j5, false) != null) {
                                    id2Var3.presentFragment(new vv0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = id2Var3.G0;
                                if (fw0Var.h(j6, false) != null) {
                                    id2Var3.presentFragment(new vv0(0, j6));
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
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) cn.p0((int) d, 0));
                        } else {
                            DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                            decimalFormatSymbols.setDecimalSeparator('.');
                            i4 = i13;
                            DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                            decimalFormat.setMinimumFractionDigits(2);
                            decimalFormat.setMaximumFractionDigits(3);
                            decimalFormat.setGroupingUsed(false);
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) decimalFormat.format(d));
                            id2Var.q0.s(uo6.L0(2131753065), spannableStringBuilder, R.drawable.outline_gram_24, true);
                        }
                    }
                    i4 = i13;
                    id2Var.q0.s(uo6.L0(2131753065), spannableStringBuilder, R.drawable.outline_gram_24, true);
                } else {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
                    spannableStringBuilder2.setSpan(new do6(cn.M(30.0f), id2Var.q0.c), 0, spannableStringBuilder2.length(), 33);
                    id2Var.q0.s(uo6.L0(2131753065), spannableStringBuilder2, R.drawable.outline_gram_24, false);
                    i4 = i13;
                }
                id2Var.q0.setVisibility(g.b(j3) ? 0 : 8);
                w3c w3cVar38 = new w3c(context2);
                id2Var.r0 = w3cVar38;
                f8c.Q(w3cVar38, d7c.L0(false), null, f8c.M(i4));
                final byte b29 = 1;
                id2Var.r0.setPrioritizeTitleOverValue(true);
                id2Var.X.addView(id2Var.r0, eff.o(-1, -2));
                id2Var.r0.setOnClickListener(new View.OnClickListener(id2Var) { // from class: wc2
                    public final /* synthetic */ id2 b;

                    {
                        this.b = id2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b292 = b29;
                        fw0 fw0Var = g;
                        id2 id2Var3 = this.b;
                        switch (b292) {
                            case 0:
                                long j5 = id2Var3.G0;
                                if (fw0Var.h(j5, false) != null) {
                                    id2Var3.presentFragment(new vv0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = id2Var3.G0;
                                if (fw0Var.h(j6, false) != null) {
                                    id2Var3.presentFragment(new vv0(0, j6));
                                    break;
                                }
                                break;
                        }
                    }
                });
                if (g.h(j3, false) != null) {
                    w3c w3cVar39 = id2Var.r0;
                    String L05 = uo6.L0(2131753066);
                    if (g.c(j3).amount <= 0) {
                        j1 = "";
                        z = false;
                    } else {
                        z = false;
                        j1 = eib.j1(false, TextUtils.concat("XTR", eib.Q0(g.c(j3), 0.85f, ' ')), 0.85f, null);
                    }
                    w3cVar39.s(L05, j1, R.drawable.menu_premium_main, z);
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x");
                    spannableStringBuilder3.setSpan(new do6(cn.M(30.0f), id2Var.r0.c), 0, spannableStringBuilder3.length(), 33);
                    id2Var.r0.s(uo6.L0(2131753066), spannableStringBuilder3, R.drawable.menu_premium_main, false);
                }
                id2Var.r0.setVisibility(g.a(j3) ? 0 : 8);
                m4c m4cVar4 = new m4c(12, id2Var.getResourceProvider(), context2);
                m4cVar4.setFixedSize(12);
                num2 = num;
                m4cVar4.setTag(R.id.fit_width_tag, num2);
                t1Var.addView(m4cVar4, eff.o(-1, 12));
                id2Var.X.setVisibility((id2Var.r0.getVisibility() == 0 || id2Var.q0.getVisibility() == 0) ? 0 : 8);
                chat = id2Var.B0;
                if ((chat == null && chat.creator) || ((user = id2Var.H0) != null && user.bot && user.bot_can_edit)) {
                    if (chat != null) {
                        j = chat.linked_community_id;
                        j2 = -chat.id;
                    } else {
                        TLRPC.User user3 = id2Var.H0;
                        j = user3.linked_community_id;
                        j2 = user3.id;
                    }
                    final long j5 = j2;
                    final long j6 = j;
                    final boolean z10 = id2Var.H0 != null;
                    if (j6 != 0) {
                        qs2 qs2Var = new qs2(context2, id2Var.resourceProvider);
                        id2Var.l0 = qs2Var;
                        qs2Var.a(id2Var.currentAccount, id2Var.getMessagesController().O0(Long.valueOf(j6)));
                        qs2 qs2Var2 = id2Var.l0;
                        final byte b30 = 0;
                        k3a L06 = d7c.L0(false);
                        int i16 = d7c.c6;
                        f8c.Q(qs2Var2, L06, null, f8c.M(i16));
                        id2Var.l0.setOnClickListener(new View.OnClickListener(id2Var) { // from class: xc2
                            public final /* synthetic */ id2 b;

                            {
                                this.b = id2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (b30) {
                                    case 0:
                                        id2 id2Var3 = this.b;
                                        cq7 messagesController = id2Var3.getMessagesController();
                                        long j7 = j6;
                                        if (!fh2.N(messagesController.O0(Long.valueOf(j7)))) {
                                            id2Var3.showDialog(new ot2(id2Var3, j7, null, null));
                                            break;
                                        } else {
                                            id2Var3.presentFragment(new os2(jz6.j(j7, "community_id")));
                                            break;
                                        }
                                    default:
                                        this.b.presentFragment(new hs2(jz6.j(j6, "dialog_id")));
                                        break;
                                }
                            }
                        });
                        t1Var.addView(id2Var.l0, eff.o(-1, -2));
                        w3c w3cVar40 = new w3c(context2);
                        id2Var.n0 = w3cVar40;
                        w3cVar40.o(R.drawable.outline_community_remove_24, uo6.L0(z10 ? 2131751807 : id2Var.N0 ? 2131751806 : 2131751805), false);
                        w3c w3cVar41 = id2Var.n0;
                        int i17 = d7c.j7;
                        w3cVar41.g(i17, i17);
                        f8c.Q(id2Var.n0, d7c.L0(false), null, f8c.M(i16));
                        id2Var2 = id2Var;
                        id2Var.n0.setOnClickListener(new View.OnClickListener() { // from class: yc2
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                String M0 = uo6.M0(2131751838, null);
                                id2 id2Var3 = id2.this;
                                el.s0(id2Var3, M0, uo6.M0(z10 ? 2131751840 : id2Var3.N0 ? 2131751839 : 2131751837, null), uo6.M0(2131745885, null), true, new o50(id2Var3, j5, j6, (byte) 2));
                            }
                        });
                        t1Var.addView(id2Var2.n0, eff.o(-1, -2));
                        m4c m4cVar5 = new m4c(12, id2Var2.getResourceProvider(), context2);
                        id2Var2.o0 = m4cVar5;
                        m4cVar5.setFixedSize(14);
                        id2Var2.o0.setTag(R.id.fit_width_tag, num2);
                        t1Var.addView(id2Var2.o0, eff.o(-1, 14));
                    } else {
                        id2Var2 = id2Var;
                        w3c w3cVar42 = new w3c(context2);
                        id2Var2.k0 = w3cVar42;
                        w3cVar42.g(d7c.p6, d7c.o6);
                        f8c.V(id2Var2.k0.getTextView(), d7c.Rl);
                        f8c.Q(id2Var2.k0, d7c.L0(false), null, f8c.M(d7c.c6));
                        id2Var2.k0.o(R.drawable.msg_groups, uo6.L0(z10 ? 2131751904 : id2Var2.N0 ? 2131751902 : 2131751899), false);
                        final byte b31 = 1;
                        id2Var2.k0.setOnClickListener(new View.OnClickListener(id2Var2) { // from class: xc2
                            public final /* synthetic */ id2 b;

                            {
                                this.b = id2Var2;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (b31) {
                                    case 0:
                                        id2 id2Var3 = this.b;
                                        cq7 messagesController = id2Var3.getMessagesController();
                                        long j7 = j5;
                                        if (!fh2.N(messagesController.O0(Long.valueOf(j7)))) {
                                            id2Var3.showDialog(new ot2(id2Var3, j7, null, null));
                                            break;
                                        } else {
                                            id2Var3.presentFragment(new os2(jz6.j(j7, "community_id")));
                                            break;
                                        }
                                    default:
                                        this.b.presentFragment(new hs2(jz6.j(j5, "dialog_id")));
                                        break;
                                }
                            }
                        });
                        m4c m4cVar6 = new m4c(12, id2Var2.resourceProvider, context2);
                        id2Var2.m0 = m4cVar6;
                        m4cVar6.setText(uo6.L0(z10 ? 2131751903 : id2Var2.N0 ? 2131751901 : 2131751898));
                        t1Var.addView(id2Var2.k0, eff.o(-1, -2));
                        t1Var.addView(id2Var2.m0, eff.o(-1, -2));
                    }
                } else {
                    id2Var2 = id2Var;
                }
                chat2 = id2Var2.B0;
                if (chat2 != null && chat2.creator) {
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    id2Var2.h0 = frameLayout3;
                    t1Var.addView(frameLayout3, eff.o(-1, -2));
                    u5c u5cVar = new u5c(context2);
                    id2Var2.i0 = u5cVar;
                    f8c.X(u5cVar.getTextView(), d7c.j7, null);
                    f8c.Q(id2Var2.i0, d7c.L0(false), null, f8c.M(d7c.c6));
                    if (id2Var2.H0 == null) {
                        id2Var2.i0.b(uo6.L0(2131751489), false);
                    } else {
                        boolean z11 = id2Var2.N0;
                        u5c u5cVar2 = id2Var2.i0;
                        if (z11) {
                            u5cVar2.b(uo6.L0(2131752355), false);
                        } else {
                            u5cVar2.b(uo6.L0(2131751495), false);
                        }
                    }
                    id2Var2.h0.addView(id2Var2.i0, eff.c(-2.0f, -1));
                    final byte b32 = 15;
                    id2Var2.i0.setOnClickListener(new View.OnClickListener(id2Var2) { // from class: uc2
                        public final /* synthetic */ id2 b;

                        {
                            this.b = id2Var2;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b322 = b32;
                            tz5 tz5Var = null;
                            byte b42 = 4;
                            id2 id2Var3 = this.b;
                            switch (b322) {
                                case 0:
                                    Bundle i92 = hd9.i(9, "chatMode");
                                    i92.putLong("chat_id", id2Var3.A0);
                                    i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                                    id2Var3.presentFragment(new wx1(i92));
                                    break;
                                case 1:
                                    ed2 ed2Var = id2Var3.V0;
                                    long j32 = id2Var3.G0;
                                    if (!id2Var3.s.g()) {
                                        TLRPC.User b222 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                        if (b222 == null) {
                                            TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, id2Var3, null);
                                                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                                int i102 = chatPhoto2.dc_id;
                                                if (i102 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i102;
                                                }
                                                TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                                if (chatFull42 != null) {
                                                    TLRPC.Photo photo = chatFull42.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().U1(null, id2Var3, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                                int i112 = userProfilePhoto2.dc_id;
                                                if (i112 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i112;
                                                }
                                                PhotoViewer.r0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", id2Var3.A0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    ok2 ok2Var = new ok2(bundle);
                                    ok2Var.J0(id2Var3.C0);
                                    id2Var3.presentFragment(ok2Var);
                                    break;
                                case 3:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", id2Var3.A0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    ok2 ok2Var2 = new ok2(bundle2);
                                    ok2Var2.J0(id2Var3.C0);
                                    id2Var3.presentFragment(ok2Var2);
                                    break;
                                case 4:
                                    id2Var3.presentFragment(new lx0(id2Var3.A0));
                                    break;
                                case 5:
                                    id2Var3.presentFragment(new pj1(-id2Var3.A0));
                                    break;
                                case 6:
                                    id2Var3.presentFragment(new yi1(id2Var3.B0));
                                    break;
                                case 7:
                                    id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                                    break;
                                case 8:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", id2Var3.G0);
                                    id2Var3.presentFragment(new yh1(bundle3));
                                    break;
                                case 9:
                                    id2Var3.presentFragment(new fc(id2Var3.G0));
                                    break;
                                case 10:
                                    k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                                    break;
                                case 11:
                                    k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                                    break;
                                case 12:
                                    id2Var3.v0();
                                    break;
                                case 13:
                                    k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                                    break;
                                case 14:
                                    id2Var3.p0();
                                    break;
                                case 15:
                                    id2 id2Var4 = this.b;
                                    el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                                    break;
                                case 16:
                                    if (cn.L1(id2Var3)) {
                                        bq6 bq6Var = new bq6(4);
                                        bq6Var.p0 = -id2Var3.A0;
                                        TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                        id2Var3.presentFragment(bq6Var);
                                        break;
                                    }
                                    break;
                                case 17:
                                    long j42 = id2Var3.A0;
                                    w3c w3cVar72 = id2Var3.L;
                                    xd2 xd2Var = new xd2(j42, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                                    TLRPC.ChatFull chatFull6 = id2Var3.C0;
                                    xd2Var.c0 = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            xd2Var.p0 = tL_chatInviteExported;
                                        } else {
                                            xd2Var.k0(false);
                                        }
                                    }
                                    id2Var3.presentFragment(xd2Var);
                                    break;
                                case 18:
                                    xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                                    xd2Var2.u0 = true;
                                    id2Var3.presentFragment(xd2Var2);
                                    break;
                                case 19:
                                    long j52 = id2Var3.A0;
                                    se2 se2Var = new se2(null);
                                    se2Var.w = new ArrayList();
                                    se2Var.S = false;
                                    se2Var.T = false;
                                    se2Var.I = j52;
                                    TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j52));
                                    se2Var.f = O02;
                                    se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                                    se2Var.h = id2Var3.C0;
                                    id2Var3.presentFragment(se2Var);
                                    break;
                                case 20:
                                    kz8 kz8Var = new kz8(id2Var3.A0);
                                    kz8Var.s = new ad2(id2Var3, b42);
                                    id2Var3.presentFragment(kz8Var);
                                    break;
                                case 21:
                                    id2Var3.m0();
                                    break;
                                case 22:
                                    mo5 mo5Var = new mo5(-id2Var3.B0.id);
                                    mo5Var.c = id2Var3.Q0;
                                    mo5Var.p0 = id2Var3;
                                    id2Var3.presentFragment(mo5Var);
                                    break;
                                case 23:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", id2Var3.A0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                                    ok2 ok2Var3 = new ok2(bundle4);
                                    ok2Var3.J0(id2Var3.C0);
                                    id2Var3.presentFragment(ok2Var3);
                                    break;
                                case 24:
                                    nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = id2Var3.C0;
                                    nx6Var.t0(chatFull7, chatFull7.exported_invite);
                                    id2Var3.presentFragment(nx6Var);
                                    break;
                                default:
                                    if (!fh2.V(id2Var3.B0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", id2Var3.A0);
                                        ph2 ph2Var = new ph2(bundle5);
                                        TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                        ph2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ph2Var.a == null) {
                                                ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                            }
                                            ph2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ph2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ph2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ph2Var.w = (byte) 1;
                                            }
                                        }
                                        id2Var3.presentFragment(ph2Var);
                                        break;
                                    } else {
                                        id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                        break;
                                    }
                            }
                        }
                    });
                    t1Var.addView(new qua(context2), eff.o(-1, -2));
                }
                UndoView undoView = new UndoView(context2);
                id2Var2.c = undoView;
                e11Var.addView(undoView, eff.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
                e14 e14Var6 = id2Var2.w;
                TLRPC.User user4 = id2Var2.H0;
                e14Var6.setText(s24.l(user4 == null ? h03.p(user4) : id2Var2.B0.title, id2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
                e14 e14Var7 = id2Var2.w;
                e14Var7.setSelection(e14Var7.p());
                chatFull = id2Var2.C0;
                if (chatFull == null) {
                    id2Var2.I.setText(chatFull.about);
                } else {
                    TLRPC.UserFull userFull4 = id2Var2.I0;
                    if (userFull4 != null) {
                        id2Var2.I.setText(userFull4.about);
                    }
                }
                id2Var2.x0();
                id2Var2.C0(true, false);
                return id2Var2.fragmentView;
            }
        }
        num2 = num;
        chat = id2Var.B0;
        if (chat == null) {
        }
        id2Var2 = id2Var;
        chat2 = id2Var2.B0;
        if (chat2 != null) {
            FrameLayout frameLayout32 = new FrameLayout(context2);
            id2Var2.h0 = frameLayout32;
            t1Var.addView(frameLayout32, eff.o(-1, -2));
            u5c u5cVar3 = new u5c(context2);
            id2Var2.i0 = u5cVar3;
            f8c.X(u5cVar3.getTextView(), d7c.j7, null);
            f8c.Q(id2Var2.i0, d7c.L0(false), null, f8c.M(d7c.c6));
            if (id2Var2.H0 == null) {
            }
            id2Var2.h0.addView(id2Var2.i0, eff.c(-2.0f, -1));
            final byte b322 = 15;
            id2Var2.i0.setOnClickListener(new View.OnClickListener(id2Var2) { // from class: uc2
                public final /* synthetic */ id2 b;

                {
                    this.b = id2Var2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3222 = b322;
                    tz5 tz5Var = null;
                    byte b42 = 4;
                    id2 id2Var3 = this.b;
                    switch (b3222) {
                        case 0:
                            Bundle i92 = hd9.i(9, "chatMode");
                            i92.putLong("chat_id", id2Var3.A0);
                            i92.putLong("welcome_messages_chat_id", id2Var3.A0);
                            id2Var3.presentFragment(new wx1(i92));
                            break;
                        case 1:
                            ed2 ed2Var = id2Var3.V0;
                            long j32 = id2Var3.G0;
                            if (!id2Var3.s.g()) {
                                TLRPC.User b222 = j32 == 0 ? null : id2Var3.getMessagesController().b2(Long.valueOf(j32));
                                if (b222 == null) {
                                    TLRPC.Chat O0 = id2Var3.getMessagesController().O0(Long.valueOf(id2Var3.A0));
                                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                                        int i102 = chatPhoto2.dc_id;
                                        if (i102 != 0) {
                                            chatPhoto2.photo_big.dc_id = i102;
                                        }
                                        TLRPC.ChatFull chatFull42 = id2Var3.C0;
                                        if (chatFull42 != null) {
                                            TLRPC.Photo photo = chatFull42.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                tz5Var = tz5.j(id2Var3.C0.chat_photo.video_sizes.get(0), id2Var3.C0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().n1(null, O0.photo.photo_big, null, tz5Var, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = b222.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().U1(null, id2Var3, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = b222.photo;
                                        int i112 = userProfilePhoto2.dc_id;
                                        if (i112 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i112;
                                        }
                                        PhotoViewer.r0().n1(null, b222.photo.photo_big, null, null, null, null, null, 0, ed2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", id2Var3.A0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            ok2 ok2Var = new ok2(bundle);
                            ok2Var.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var);
                            break;
                        case 3:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", id2Var3.A0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            ok2 ok2Var2 = new ok2(bundle2);
                            ok2Var2.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var2);
                            break;
                        case 4:
                            id2Var3.presentFragment(new lx0(id2Var3.A0));
                            break;
                        case 5:
                            id2Var3.presentFragment(new pj1(-id2Var3.A0));
                            break;
                        case 6:
                            id2Var3.presentFragment(new yi1(id2Var3.B0));
                            break;
                        case 7:
                            id2Var3.presentFragment(mkb.l0(id2Var3.B0, false));
                            break;
                        case 8:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", id2Var3.G0);
                            id2Var3.presentFragment(new yh1(bundle3));
                            break;
                        case 9:
                            id2Var3.presentFragment(new fc(id2Var3.G0));
                            break;
                        case 10:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-intro");
                            break;
                        case 11:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0) + "-commands");
                            break;
                        case 12:
                            id2Var3.v0();
                            break;
                        case 13:
                            k31.u(view.getContext(), "https://t.me/BotFather?start=" + id2.l0(id2Var3.H0));
                            break;
                        case 14:
                            id2Var3.p0();
                            break;
                        case 15:
                            id2 id2Var4 = this.b;
                            el.r(id2Var4, false, id2Var4.B0, null, false, true, true, false, new ad2(id2Var4, (byte) 5));
                            break;
                        case 16:
                            if (cn.L1(id2Var3)) {
                                bq6 bq6Var = new bq6(4);
                                bq6Var.p0 = -id2Var3.A0;
                                TLRPC.ChatFull chatFull5 = id2Var3.C0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        bq6Var.L0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                bq6Var.P0 = new ad2(id2Var3, (byte) 7);
                                id2Var3.presentFragment(bq6Var);
                                break;
                            }
                            break;
                        case 17:
                            long j42 = id2Var3.A0;
                            w3c w3cVar72 = id2Var3.L;
                            xd2 xd2Var = new xd2(j42, w3cVar72 != null && w3cVar72.getVisibility() == 0);
                            TLRPC.ChatFull chatFull6 = id2Var3.C0;
                            xd2Var.c0 = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    xd2Var.p0 = tL_chatInviteExported;
                                } else {
                                    xd2Var.k0(false);
                                }
                            }
                            id2Var3.presentFragment(xd2Var);
                            break;
                        case 18:
                            xd2 xd2Var2 = new xd2(id2Var3.A0, false);
                            xd2Var2.u0 = true;
                            id2Var3.presentFragment(xd2Var2);
                            break;
                        case 19:
                            long j52 = id2Var3.A0;
                            se2 se2Var = new se2(null);
                            se2Var.w = new ArrayList();
                            se2Var.S = false;
                            se2Var.T = false;
                            se2Var.I = j52;
                            TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(j52));
                            se2Var.f = O02;
                            se2Var.s = fh2.T(O02) && !se2Var.f.megagroup;
                            se2Var.h = id2Var3.C0;
                            id2Var3.presentFragment(se2Var);
                            break;
                        case 20:
                            kz8 kz8Var = new kz8(id2Var3.A0);
                            kz8Var.s = new ad2(id2Var3, b42);
                            id2Var3.presentFragment(kz8Var);
                            break;
                        case 21:
                            id2Var3.m0();
                            break;
                        case 22:
                            mo5 mo5Var = new mo5(-id2Var3.B0.id);
                            mo5Var.c = id2Var3.Q0;
                            mo5Var.p0 = id2Var3;
                            id2Var3.presentFragment(mo5Var);
                            break;
                        case 23:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", id2Var3.A0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(id2Var3.N0 || id2Var3.B0.gigagroup) || fh2.Y(id2Var3.B0)) ? 3 : 0);
                            ok2 ok2Var3 = new ok2(bundle4);
                            ok2Var3.J0(id2Var3.C0);
                            id2Var3.presentFragment(ok2Var3);
                            break;
                        case 24:
                            nx6 nx6Var = new nx6(id2Var3.A0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = id2Var3.C0;
                            nx6Var.t0(chatFull7, chatFull7.exported_invite);
                            id2Var3.presentFragment(nx6Var);
                            break;
                        default:
                            if (!fh2.V(id2Var3.B0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", id2Var3.A0);
                                ph2 ph2Var = new ph2(bundle5);
                                TLRPC.ChatFull chatFull8 = id2Var3.C0;
                                ph2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ph2Var.a == null) {
                                        ph2Var.a = ph2Var.getMessagesController().O0(Long.valueOf(ph2Var.c));
                                    }
                                    ph2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ph2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ph2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ph2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ph2Var.w = (byte) 1;
                                    }
                                }
                                id2Var3.presentFragment(ph2Var);
                                break;
                            } else {
                                id2Var3.presentFragment(new tc2(id2Var3.A0, id2Var3.C0));
                                break;
                            }
                    }
                }
            });
            t1Var.addView(new qua(context2), eff.o(-1, -2));
        }
        UndoView undoView2 = new UndoView(context2);
        id2Var2.c = undoView2;
        e11Var.addView(undoView2, eff.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        e14 e14Var62 = id2Var2.w;
        TLRPC.User user42 = id2Var2.H0;
        e14Var62.setText(s24.l(user42 == null ? h03.p(user42) : id2Var2.B0.title, id2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
        e14 e14Var72 = id2Var2.w;
        e14Var72.setSelection(e14Var72.p());
        chatFull = id2Var2.C0;
        if (chatFull == null) {
        }
        id2Var2.x0();
        id2Var2.C0(true, false);
        return id2Var2.fragmentView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        if (java.lang.Math.max(r13 == null ? 0 : r13.participants_count, r12.B0.participants_count) >= getMessagesController().r4.D1.f()) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    @Override // r28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        boolean z;
        w3c w3cVar;
        EditTextBoldCursor editTextBoldCursor;
        int i3 = v28.V;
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
                k0();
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
                        w3cVar = this.V;
                        if (w3cVar != null) {
                            w3cVar.getCheckBox().setIcon(this.K0 ? 0 : R.drawable.permission_locked);
                        }
                    }
                    z = false;
                    this.K0 = z;
                    w3cVar = this.V;
                    if (w3cVar != null) {
                    }
                }
                if (fh2.T(this.B0) && !this.C0.hidden_prehistory) {
                    z2 = false;
                }
                this.O0 = z2;
                C0(false, false);
                if (z3) {
                    t0();
                    return;
                }
                return;
            }
            return;
        }
        if (i == v28.A5) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            boolean booleanValue2 = ((Boolean) objArr[2]).booleanValue();
            if (this.A0 == longValue) {
                this.J0 = booleanValue;
                this.L0 = booleanValue2;
                if (objArr.length > 3) {
                    this.M0 = ((Boolean) objArr[3]).booleanValue();
                }
                w3c w3cVar2 = this.V;
                if (w3cVar2 != null) {
                    w3cVar2.setChecked(this.J0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i5 = cq7.A5;
            if ((intValue & 2) != 0) {
                x0();
            }
            if ((intValue & 1) != 0) {
                E0();
                return;
            }
            return;
        }
        if (i == v28.d1) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            if (chat == null || chat.id != this.A0) {
                return;
            }
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.D0;
            if ((tL_chatAdminRights == null || tL_chatAdminRights.equals(chat.admin_rights)) && (((tL_chatBannedRights = this.E0) == null || tL_chatBannedRights.equals(chat.banned_rights)) && ((tL_chatBannedRights2 = this.F0) == null || tL_chatBannedRights2.equals(chat.default_banned_rights)))) {
                return;
            }
            dx5 dx5Var = this.parentLayout;
            if (dx5Var == null || dx5Var.getLastFragment() != this) {
                removeSelfFromStack();
                return;
            } else {
                finishFragment();
                return;
            }
        }
        if (i == v28.g5) {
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
        if (i != v28.I3) {
            if (i == v28.G0) {
                if (((Long) objArr[0]).longValue() == j) {
                    z0(getMessagesController().c2(j));
                    return;
                }
                return;
            } else {
                if (i == v28.S3) {
                    ((Long) objArr[0]).getClass();
                    return;
                }
                if (i == v28.A1 && (-this.A0) == ((Long) objArr[0]).longValue()) {
                    dx5 dx5Var2 = this.parentLayout;
                    if (dx5Var2 == null || dx5Var2.getLastFragment() != this) {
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
                fw0 g = fw0.g(this.currentAccount);
                this.r0.setVisibility(g.a(j) ? 0 : 8);
                this.r0.w(eib.j1(false, TextUtils.concat("XTR", eib.P0(g.c(j), 0.8f, ' ')), 0.85f, null), true);
                w3c w3cVar3 = this.p0;
                if (w3cVar3 != null) {
                    w3cVar3.setNeedDivider(g.a(j) || g.b(j));
                }
                this.X.setVisibility((this.r0.getVisibility() == 0 || this.q0.getVisibility() == 0) ? 0 : 8);
            }
            if (this.q0 != null) {
                fw0 g2 = fw0.g(this.currentAccount);
                this.q0.setVisibility(g2.b(j) ? 0 : 8);
                long i6 = g2.i(j);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (i6 > 0) {
                    double d = i6 / 1.0E9d;
                    if (d > 1000.0d) {
                        spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) cn.p0((int) d, 0));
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
                w3c w3cVar4 = this.p0;
                if (w3cVar4 != null) {
                    if (!g2.a(j) && !g2.b(j)) {
                        z2 = false;
                    }
                    w3cVar4.setNeedDivider(z2);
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

    @Override // h06
    public final boolean f() {
        return true;
    }

    @Override // h06
    public final dt8 getCloseIntoObject() {
        return null;
    }

    @Override // h06
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final tfa getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fd2 fd2Var = this.g0;
        int i = d7c.c6;
        arrayList.add(new h8c(fd2Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.g0, 4, new Class[]{w3c.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, d7c.o6));
        arrayList.add(new h8c(this.g0, 0, new Class[]{w3c.class}, new String[]{"imageView"}, (Drawable[]) null, (g8c) null, d7c.p6));
        arrayList.add(new h8c(this.Y, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.b0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.a0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        w3c w3cVar = this.Z;
        if (w3cVar != null) {
            arrayList.add(new h8c(w3cVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        }
        arrayList.add(new h8c(this.c0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.d0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.M, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.S, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.L, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.e6));
        arrayList.add(new h8c(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.f6));
        LinearLayout linearLayout = this.H;
        int i2 = d7c.X5;
        arrayList.add(new h8c(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(this.J, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(this.h0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(this.W, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(this.i0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.i0, 4, new Class[]{u5c.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, d7c.j7));
        arrayList.add(new h8c((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.T, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        w3c w3cVar2 = this.P;
        if (w3cVar2 != null) {
            arrayList.add(new h8c(w3cVar2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        }
        w3c w3cVar3 = this.f0;
        if (w3cVar3 != null) {
            arrayList.add(new h8c(w3cVar3, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0(boolean z) {
        e14 e14Var;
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
            e14 e14Var2 = this.w;
            if ((e14Var2 != null && !this.H0.first_name.equals(e14Var2.getText().toString())) || ((editTextBoldCursor2 = this.I) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = uo6.M0(2131743175, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = uo6.M0(2131752926, null);
                    alertDialog$Builder.j(uo6.M0(2131754169, null), new ad2(this, b2));
                    alertDialog$Builder.g(uo6.M0(2131747145, null), new ad2(this, b));
                    showDialog(efVar);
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
        if ((chatFull != null && fh2.T(this.B0) && this.C0.hidden_prehistory != this.O0) || (((e14Var = this.w) != null && !this.B0.title.equals(e14Var.getText().toString())) || (((editTextBoldCursor = this.I) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.J0 != this.B0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = uo6.M0(2131743175, "UserRestrictionsApplyChanges");
                ef efVar2 = alertDialog$Builder2.a;
                efVar2.V = M02;
                if (this.N0) {
                    efVar2.X = uo6.M0(2131752230, "ChannelSettingsChangedAlert");
                } else {
                    efVar2.X = uo6.M0(2131749043, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(uo6.M0(2131754169, "ApplyTheme"), new ad2(this, (byte) 2));
                alertDialog$Builder2.g(uo6.M0(2131747145, "PassportDiscard"), new ad2(this, (byte) 3));
                showDialog(efVar2);
            }
            return false;
        }
        return true;
    }

    public final void k0() {
        String str;
        if (this.j0 == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) getMessagesController().M2.f(-this.A0);
        if (arrayList == null || arrayList.isEmpty()) {
            str = null;
        } else {
            qh7 qh7Var = (qh7) y50.g(1, arrayList);
            str = !TextUtils.isEmpty(qh7Var.z) ? qh7Var.z.toString() : !TextUtils.isEmpty(qh7Var.v) ? qh7Var.v.toString() : "";
        }
        TLRPC.ChatFull chatFull = this.C0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = uo6.M0(2131742238, null);
        }
        this.j0.u(uo6.M0(2131742244, null), str, false, R.drawable.menu_welcome_messages, true);
    }

    public final void m0() {
        yk1 yk1Var = new yk1(-this.B0.id);
        yk1Var.p0 = this;
        presentFragment(yk1Var);
        cq7.w1(this.currentAccount).d4.edit().putInt("boostingappearance", cq7.w1(this.currentAccount).d4.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void n0(ef efVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, yj1 yj1Var) {
        efVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        ph6 ph6Var = new ph6(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        ph6Var.n1(yj1Var);
        ph6Var.m1(tL_premium_boostsStatus, true);
        ph6Var.o1(j);
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-j));
        if (O0 != null) {
            ph6Var.K2 = new a12(this, O0, (byte) 25);
        }
        showDialog(ph6Var);
    }

    public final void o0(FrameLayout frameLayout, View view) {
        if (!this.K0) {
            TLRPC.ChatFull chatFull = this.C0;
            b61.b0(this).Q(R.raw.topics, 36, (chatFull == null || chatFull.linked_chat_id == 0) ? cn.W2(uo6.G(getMessagesController().r4.D1.f(), "ChannelTopicsForbidden", new Object[0])) : cn.W2(uo6.M0(2131752205, "ChannelTopicsDiscussionForbidden"))).j();
            try {
                frameLayout.performHapticFeedback(3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        long j = -this.A0;
        ga4 ga4Var = new ga4(null);
        ga4Var.a = j;
        ga4Var.setResourceProvider(this.resourceProvider);
        boolean z = this.J0;
        boolean z2 = this.L0;
        boolean z3 = this.M0;
        or0 or0Var = new or0(this, view, (byte) 1);
        ga4Var.c = z;
        ga4Var.d = z2;
        ga4Var.e = z3;
        ga4Var.h = or0Var;
        presentFragment(ga4Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        e14 e14Var = this.w;
        if (e14Var == null || !e14Var.e) {
            return j0(z);
        }
        if (!z) {
            return false;
        }
        e14Var.m(true);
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
    
        if (java.lang.Math.max(r5 == null ? 0 : r5.participants_count, r1.participants_count) >= getMessagesController().r4.D1.f()) goto L44;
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
                TLRPC.User j0 = qs7.a0(this.currentAccount).j0(j2);
                this.H0 = j0;
                if (j0 != null) {
                    getMessagesController().o4(this.H0, true, false);
                    if (this.I0 == null) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(j2));
                        ArrayList O0 = qs7.a0(this.currentAccount).O0(hashSet);
                        if (!O0.isEmpty()) {
                            this.I0 = (TLRPC.UserFull) O0.get(0);
                        }
                    }
                }
                return false;
            }
            chat = this.B0;
            le0 le0Var = this.r;
            if (chat == null) {
            }
            i06 i06Var = this.s;
            i06Var.a = this;
            i06Var.b = this;
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, v28.A1);
            getNotificationCenter().b(this, v28.d1);
            if (this.C0 != null) {
            }
            return super.onFragmentCreate();
        }
        TLRPC.Chat O02 = getMessagesController().O0(Long.valueOf(this.A0));
        this.B0 = O02;
        if (O02 == null) {
            TLRPC.Chat Q = qs7.a0(this.currentAccount).Q(this.A0);
            this.B0 = Q;
            if (Q != null) {
                getMessagesController().g4(this.B0, true);
                if (this.C0 == null) {
                    TLRPC.ChatFull H0 = qs7.a0(this.currentAccount).H0(this.A0, fh2.T(this.B0), new CountDownLatch(1), false, false, 0);
                    this.C0 = H0;
                }
            }
            return false;
        }
        chat = this.B0;
        le0 le0Var2 = this.r;
        if (chat == null) {
            this.D0 = TLRPC.TL_chatAdminRights.clone(chat.admin_rights);
            this.E0 = TLRPC.TL_chatBannedRights.clone(this.B0.banned_rights);
            this.F0 = TLRPC.TL_chatBannedRights.clone(this.B0.default_banned_rights);
            le0Var2.j(5L, this.B0.title, null, null);
            this.N0 = fh2.T(this.B0) && !this.B0.megagroup;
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
                getNotificationCenter().b(this, v28.V);
                getNotificationCenter().b(this, v28.A5);
                getNotificationCenter().b(this, v28.g5);
                getNotificationCenter().b(this, v28.S3);
            }
            z = false;
            this.K0 = z;
            getNotificationCenter().b(this, v28.V);
            getNotificationCenter().b(this, v28.A5);
            getNotificationCenter().b(this, v28.g5);
            getNotificationCenter().b(this, v28.S3);
        } else {
            le0Var2.j(5L, this.H0.first_name, null, null);
            this.N0 = false;
            this.J0 = false;
            this.L0 = false;
            this.M0 = false;
            this.K0 = false;
            getNotificationCenter().b(this, v28.G0);
            if (this.H0.bot) {
                getNotificationCenter().b(this, v28.I3);
            }
        }
        i06 i06Var2 = this.s;
        i06Var2.a = this;
        i06Var2.b = this;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, v28.A1);
        getNotificationCenter().b(this, v28.d1);
        if (this.C0 != null) {
            t0();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        i06 i06Var = this.s;
        if (i06Var != null) {
            i06Var.c();
        }
        if (this.B0 != null) {
            getNotificationCenter().n(this, v28.V);
            getNotificationCenter().n(this, v28.A5);
            getNotificationCenter().n(this, v28.g5);
            getNotificationCenter().n(this, v28.S3);
        } else {
            getNotificationCenter().n(this, v28.G0);
            if (this.H0.bot) {
                getNotificationCenter().n(this, v28.I3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, v28.A1);
        getNotificationCenter().n(this, v28.d1);
        e14 e14Var = this.w;
        if (e14Var != null) {
            e14Var.q();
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
            ((rn) obj).n(null);
        }
        e14 e14Var = this.w;
        if (e14Var != null) {
            e14Var.u();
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
        e14 e14Var = this.w;
        if (e14Var != null) {
            e14Var.v();
            this.w.getEditText().requestFocus();
        }
        B0();
        cn.Z2(getParentActivity(), this.classGuid);
        C0(true, true);
        this.s.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.I;
            if (editTextBoldCursor != null) {
                f8c.l(editTextBoldCursor, 30, d7c.A6, null);
            }
            ge0 ge0Var = this.e;
            if (ge0Var != null) {
                ge0Var.invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void p0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.I0.bot_info.verifier_settings;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        Bundle k = pl4.k(16, "onlySelect", "dialogsType", true);
        k.putBoolean("resetDelegate", false);
        eq3 eq3Var = new eq3(k);
        eq3Var.setCurrentAccount(i);
        eq3Var.H2 = new bh(eq3Var, i, this.G0, botVerifierSettings);
        T.presentFragment(eq3Var);
    }

    public final void q0(long j, long j2) {
        cq7.w1(this.currentAccount).d3(j, j2, true, false, new nc2(this, (byte) 1));
    }

    public final /* synthetic */ void r0() {
        this.T0 = true;
        v28 f = v28.f(this.currentAccount);
        int i = cq7.A5;
        f.k(2, 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        i06 i06Var = this.s;
        if (i06Var != null) {
            i06Var.f = bundle.getString("path");
        }
    }

    public final /* synthetic */ void s0() {
        this.z0 = null;
        long j = this.G0;
        if (j == 0) {
            cq7.w1(this.currentAccount).z(this.A0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLMethod_photos_updateProfilePhoto tLMethod_photos_updateProfilePhoto = new TLMethod_photos_updateProfilePhoto();
            tLMethod_photos_updateProfilePhoto.bot = getMessagesController().s1(j);
            tLMethod_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tLMethod_photos_updateProfilePhoto, new zc2(this, (byte) 2));
        }
        A0(false, true);
        ge0 ge0Var = this.e;
        Object obj = this.H0;
        if (obj == null) {
            obj = this.B0;
        }
        ge0Var.m(null, null, this.r, obj);
        this.W0.I(0);
        this.g0.e.d();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        i06 i06Var = this.s;
        if (i06Var != null && (str = i06Var.f) != null) {
            bundle.putString("path", str);
        }
        e14 e14Var = this.w;
        if (e14Var != null) {
            String obj = e14Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        TLMethod_messages_getExportedChatInvites tLMethod_messages_getExportedChatInvites = new TLMethod_messages_getExportedChatInvites();
        tLMethod_messages_getExportedChatInvites.peer = getMessagesController().n1(-this.A0);
        tLMethod_messages_getExportedChatInvites.admin_id = getMessagesController().u1(getUserConfig().f());
        tLMethod_messages_getExportedChatInvites.limit = 0;
        getConnectionsManager().sendRequest(tLMethod_messages_getExportedChatInvites, new zc2(this, (byte) 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        this.s.n(this.z0 != null, new bd2(this, (byte) 0), new n1(this, (byte) 18), 0);
        this.W0.I(0);
        this.W0.L(43);
        this.g0.e.d();
    }

    public final void w0() {
        e14 e14Var;
        String str;
        String str2;
        if (this.S0 || (e14Var = this.w) == null) {
            return;
        }
        if (e14Var.a.length() == 0) {
            Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
            if (vibrator != null) {
                vibrator.vibrate(200L);
            }
            cn.D3(this.w);
            return;
        }
        this.S0 = true;
        byte b = 20;
        String str3 = "";
        if (this.H0 != null) {
            TLMethod_bots_setBotInfo tLMethod_bots_setBotInfo = new TLMethod_bots_setBotInfo();
            tLMethod_bots_setBotInfo.bot = getMessagesController().u1(this.H0);
            tLMethod_bots_setBotInfo.lang_code = "";
            if (!this.H0.first_name.equals(this.w.getText().toString())) {
                tLMethod_bots_setBotInfo.name = this.w.getText().toString();
            }
            TLRPC.UserFull userFull = this.I0;
            if (userFull != null && (str2 = userFull.about) != null) {
                str3 = str2;
            }
            EditTextBoldCursor editTextBoldCursor = this.I;
            if (editTextBoldCursor != null && !str3.equals(editTextBoldCursor.getText().toString())) {
                tLMethod_bots_setBotInfo.about = this.I.getText().toString();
            }
            this.b = new ef(3, null, getParentActivity());
            this.b.setOnCancelListener(new bw0(this, getConnectionsManager().sendRequest(tLMethod_bots_setBotInfo, new ln(this, tLMethod_bots_setBotInfo, b)), (byte) 4));
            this.b.show();
            return;
        }
        byte b2 = 6;
        if (!fh2.T(this.B0) && (!this.O0 || this.J0)) {
            getMessagesController().R(getParentActivity(), this.A0, this, new ad2(this, b2), null);
            return;
        }
        if (this.C0 != null && fh2.T(this.B0)) {
            TLRPC.ChatFull chatFull = this.C0;
            boolean z = chatFull.hidden_prehistory;
            boolean z2 = this.O0;
            if (z != z2) {
                chatFull.hidden_prehistory = z2;
                getMessagesController().v5(this.A0, this.O0);
            }
        }
        if (this.s.g()) {
            this.R0 = true;
            ef efVar = new ef(3, null, getParentActivity());
            this.b = efVar;
            efVar.setOnCancelListener(new yu0(this, b2));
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
            cq7 messagesController = getMessagesController();
            long j = this.A0;
            String obj = this.I.getText().toString();
            TLRPC.ChatFull chatFull3 = this.C0;
            messagesController.getClass();
            TLMethod_messages_editChatAbout tLMethod_messages_editChatAbout = new TLMethod_messages_editChatAbout();
            tLMethod_messages_editChatAbout.peer = messagesController.n1(-j);
            tLMethod_messages_editChatAbout.about = obj;
            messagesController.getConnectionsManager().sendRequest(tLMethod_messages_editChatAbout, new vi5(messagesController, chatFull3, obj, b), 64);
        }
        boolean z3 = this.J0;
        TLRPC.Chat chat = this.B0;
        boolean z4 = chat.forum;
        if (z3 != z4 || this.L0 != chat.forum_tabs || this.M0 != chat.forum_sidebar) {
            boolean z5 = this.L0 != chat.forum_tabs;
            boolean z6 = this.M0 != chat.forum_sidebar;
            boolean z7 = z3 != z4;
            getMessagesController().u5(this.A0, this.J0, this.L0, this.M0);
            if (this.J0 && !this.L0 && (z7 || z5)) {
                List fragmentStack = getParentLayout().getFragmentStack();
                for (int i = 0; i < fragmentStack.size(); i++) {
                    if ((fragmentStack.get(i) instanceof wx1) && ((wx1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.A0) {
                        ((ActionBarLayout) getParentLayout()).a0(i);
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.A0);
                        dx5 parentLayout = getParentLayout();
                        HashSet hashSet = gjc.v1;
                        ((ActionBarLayout) parentLayout).b(i, gjc.N0(getMessagesController(), getMessagesStorage(), bundle));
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
        tz5 m;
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
                m = tz5.m(this.currentAccount, 1, b2);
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
                m = tz5.m(this.currentAccount, 1, b2);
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
                this.g0.o(R.drawable.msg_addphoto, uo6.M0(2131752137, "ChatSetNewPhoto"), true);
            } else {
                this.g0.o(R.drawable.msg_addphoto, uo6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
            }
            if (this.W0 == null) {
                this.W0 = new vi9(R.raw.camera_outline, cn.M(50.0f), cn.M(50.0f), false, null);
            }
            this.g0.e.setTranslationX(-cn.M(8.0f));
            this.g0.e.setAnimation(this.W0);
        }
        if (PhotoViewer.D0() && PhotoViewer.r0().W0()) {
            PhotoViewer.r0().t();
        }
        if (this.e0 != null && getMessagesController().r4.R2.f && fh2.V(this.B0)) {
            this.e0.setVisibility(0);
        }
    }

    public final void y0(TLRPC.ChatFull chatFull) {
        rn m;
        this.C0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.B0;
            if (chat == null) {
                chat = getMessagesController().O0(Long.valueOf(this.A0));
                this.B0 = chat;
            }
            this.O0 = !fh2.T(chat) || this.C0.hidden_prehistory;
            this.P0 = this.C0.available_reactions;
            this.U0.clear();
            ArrayList arrayList = this.U0;
            TLRPC.Chat chat2 = this.B0;
            TLRPC.ChatFull chatFull2 = this.C0;
            ArrayList arrayList2 = new ArrayList();
            if (chatFull2 != null && fh2.V(chat2)) {
                TLRPC.ChatReactions chatReactions = chatFull2.available_reactions;
                if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                    ArrayList<TLRPC.Reaction> arrayList3 = ((TLRPC.TL_chatReactionsSome) chatReactions).reactions;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        TLRPC.Reaction reaction = arrayList3.get(i);
                        i++;
                        TLRPC.Reaction reaction2 = reaction;
                        if (reaction2 instanceof TLRPC.TL_reactionEmoji) {
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) i57.e0(yuc.w0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                m = rn.l(yuc.w0, rn.f(), tL_availableReaction.activate_animation);
                            }
                        } else {
                            m = reaction2 instanceof TLRPC.TL_reactionCustomEmoji ? rn.m(yuc.w0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, rn.f()) : null;
                        }
                        if (m != null) {
                            arrayList2.add(m);
                            m.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = i57.e0(yuc.w0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            rn l = rn.l(yuc.w0, rn.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.e0 != null && getMessagesController().r4.R2.f && fh2.V(this.B0)) {
                this.e0.setVisibility(0);
            }
        }
        k0();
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
            w3c w3cVar = this.s0;
            if (w3cVar != null) {
                w3cVar.h(45, this.I0 == null, true);
                TLRPC.UserFull userFull2 = this.I0;
                if (userFull2 != null) {
                    this.s0.w(userFull2.starref_program == null ? uo6.M0(2131754330, null) : String.format(Locale.US, "%.1f%%", Float.valueOf(r6.commission_permille / 10.0f)), false);
                }
            }
            w3c w3cVar2 = this.y0;
            if (w3cVar2 != null) {
                TLRPC.UserFull userFull3 = this.I0;
                w3cVar2.setVisibility((userFull3 == null || (botInfo2 = userFull3.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            }
            m4c m4cVar = this.x0;
            if (m4cVar != null) {
                TLRPC.UserFull userFull4 = this.I0;
                m4cVar.setVisibility((userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            }
        }
    }

    @Override // h06
    public final void a0() {
    }
}
